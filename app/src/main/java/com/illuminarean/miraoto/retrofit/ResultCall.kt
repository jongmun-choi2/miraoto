package com.illuminarean.miraoto.retrofit

import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers
import com.google.firebase.crashlytics.ktx.crashlytics
import com.google.firebase.ktx.Firebase
import com.illuminarean.miraoto.model.MiraotoResponse
import okhttp3.Request
import okio.Timeout
import retrofit2.Call
import retrofit2.Callback
import retrofit2.HttpException
import retrofit2.Response
import retrofit2.Retrofit
import java.io.IOException
import java.lang.Exception

// 에러 처리 관련 로직 수정 요함
class ResultCall<T>(private val call: Call<T>, private val retrofit: Retrofit) : Call<Result<T>> {
    override fun enqueue(callback: Callback<Result<T>>) {
        call.enqueue(object : Callback<T> {
            override fun onResponse(call: Call<T>, response: Response<T>) {
                if (response.isSuccessful) {
                    callback.onResponse(
                        this@ResultCall,
                        Response.success(response.code(), Result.success(response.body()!!))
                    )
                } else {
                    if(response.code() == 500) {
                        Firebase.crashlytics.log("서버 에러 발생 : ${response.raw().request.url}")
                    }
                    val errorBody = response.errorBody()

                    if (errorBody == null) {
                        callback.onResponse(this@ResultCall, Response.success(Result.failure(Throwable(response.code().toString(), HttpException(response)))))
                    } else {
                        val convertedErrorBody = retrofit.responseBodyConverter<MiraotoResponse>(
                            MiraotoResponse::class.java,
                            MiraotoResponse::class.java.annotations
                        ).convert(errorBody)

                        val message: String = convertedErrorBody?.message ?: "errorBody가 비었습니다"
                        val code = convertedErrorBody?.code ?: response.code().toString()
                        callback.onResponse(this@ResultCall, Response.success(Result.failure(NetworkException(code, message))))
                    }
                }
            }
            override fun onFailure(call: Call<T>, t: Throwable) {
                val message = when (t) {
                    is IOException -> t.localizedMessage
                    is HttpException -> t.localizedMessage
                    else -> t.localizedMessage
                }
                callback.onResponse(
                    this@ResultCall,
                    Response.success(Result.failure(Throwable(message, t)))
                )
            }
        })
    }

    override fun isExecuted(): Boolean {
        return call.isExecuted
    }

    override fun execute(): Response<Result<T>> {
        return Response.success(Result.success(call.execute().body()!!))
    }

    override fun cancel() {
        call.cancel()
    }

    override fun isCanceled(): Boolean {
        return call.isCanceled
    }

    override fun clone(): Call<Result<T>> {
        return ResultCall(call.clone(), retrofit)
    }

    override fun request(): Request {
        return call.request()
    }

    override fun timeout(): Timeout {
        return call.timeout()
    }
}

class NetworkException(
    val code: String,
    override  val message: String
) : Exception(message)