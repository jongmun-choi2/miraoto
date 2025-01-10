package com.illuminarean.miraoto.view.mypage

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.illuminarean.miraoto.MiraotoEncryptedSharedPreferencesHelper
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.adapter.OnItemClickListener
import com.illuminarean.miraoto.adapter.RecentProjectListAdapter
import com.illuminarean.miraoto.databinding.MypageFragmentBinding
import com.illuminarean.miraoto.utils.Utils.dpToPx
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivide
import com.illuminarean.miraoto.view.login.LoginActivity
import com.illuminarean.miraoto.view.main.MainActivity
import com.illuminarean.miraoto.view.project.ProjectDetailActivity
import com.illuminarean.miraoto.viewmodel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MyPageFragment : Fragment() {

    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        MypageFragmentBinding.inflate(layoutInflater)
    }
    private val viewModel : UserViewModel by activityViewModels()

    private lateinit var loginLauncher : ActivityResultLauncher<Intent?>
    private lateinit var adapter: RecentProjectListAdapter
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding.header.isClose = false
        binding.header.isBtnHidden = true
        binding.header.title = getString(R.string.my_page_title)

        binding.lifecycleOwner = this

        adapter = RecentProjectListAdapter(object : OnItemClickListener{
            override fun onItemClick(id: Int) {
                val intent = Intent(context, ProjectDetailActivity::class.java)
                intent.putExtra("projectId", id)
                startActivity(intent)
            }
        })

        setMenuList()
        setRecentProjectList()
        setClickListener()
        setFlow()

        if(MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) {
            viewModel.getUserData()
        } else {
            binding.layoutRecentProject.root.visibility = View.GONE
            binding.recentProjectDivider.visibility = View.GONE
        }

        loginLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                viewModel.getUserData()
            }
        }

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        if (MiraotoEncryptedSharedPreferencesHelper.getString("accessToken").isNotEmpty()) {
            viewModel.getRecentProjectList()
        }
    }

    private fun setFlow() {
        viewLifecycleOwner.lifecycleScope.launch {
            launch {
                viewModel.userData.collect {
                    binding.layoutUserInfo.user = it
                    drawRecentProjectList()
                }
            }

            launch {
                viewModel.recentProjectList.collect { recentList ->
                    if (recentList.isEmpty()) {
                        binding.layoutRecentProject.btnProjectList.visibility = View.VISIBLE
                        binding.layoutRecentProject.listRecentProject.visibility = View.GONE
                    } else {
                        binding.layoutRecentProject.btnProjectList.visibility = View.GONE
                        binding.layoutRecentProject.listRecentProject.visibility = View.VISIBLE
                        binding.layoutRecentProject.listRecentProject.adapter?.let {
                            adapter.submitList(recentList)
                        }
                        binding.layoutRecentProject.listRecentProject.smoothScrollToPosition(0)
                    }
                }
            }
        }
    }

    private fun setMenuList() {
        val menuUnitArray = arrayListOf<Pair<String,(() -> Unit)>>()
        resources.getStringArray(R.array.my_page_menu_list).forEach {
            when(it) {
                getString(R.string.event_list_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.notice_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.faq_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.contact_title) -> {
                    menuUnitArray.add(Pair(it) {})
                }
                getString(R.string.app_info_title) -> {
                    menuUnitArray.add(Pair(it)
                    {
                        startActivity(Intent(context, AppInfoActivity::class.java))
                    })
                }
            }
        }

        val adapter =  MyPageMenuAdapter()
        binding.rvMenuList.adapter = adapter
        binding.rvMenuList.addItemDecoration(RecyclerDecorationDivide(dpToPx(requireActivity(), 24F)))
        adapter.submitList(menuUnitArray)
    }

    private fun setRecentProjectList() {
        binding.layoutRecentProject.listRecentProject.adapter = adapter
        binding.layoutRecentProject.listRecentProject.addItemDecoration(RecyclerDecorationDivide(dpToPx(requireActivity(), 8F), true))

        binding.layoutRecentProject.listRecentProject.addOnItemTouchListener(object : RecyclerView.OnItemTouchListener {

            override fun onTouchEvent(view: RecyclerView, event: MotionEvent) {}

            override fun onInterceptTouchEvent(view: RecyclerView, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        binding.layoutRecentProject.listRecentProject.parent?.requestDisallowInterceptTouchEvent(true)
                    }
                }
                return false
            }

            override fun onRequestDisallowInterceptTouchEvent(disallowIntercept: Boolean) {}
        })
    }

    private fun setClickListener() {
        binding.layoutUserInfo.layoutUserInfo.setOnClickListener {
            if(viewModel.isLogin()) {
                (activity as MainActivity).moveManageAccountActivity()
            }else {
                val intent = Intent(context, LoginActivity::class.java)
                loginLauncher.launch(intent)
            }
        }
        binding.layoutUserHistory.btnProjectHistory.setOnClickListener {
            if(viewModel.isLogin()) {
                // 추후 개발 예정
            }else {
                val intent = Intent(context, LoginActivity::class.java)
                loginLauncher.launch(intent)
            }
        }
        binding.layoutUserHistory.btnEventHistory.setOnClickListener {
            if(viewModel.isLogin()) {
                // 추후 개발 예정
            }else {
                val intent = Intent(context, LoginActivity::class.java)
                loginLauncher.launch(intent)
            }
        }
        binding.layoutRecentProject.btnProjectList.setOnClickListener {
            (activity as MainActivity).moveViewPager(1)
        }
    }

    fun getUserData() {
        viewModel.getUserData()
    }

    fun updateUserData() {
        viewModel.loadUserData()
    }

    fun drawRecentProjectList() {
        if (!viewModel.isLogin()) {
            binding.layoutRecentProject.root.visibility = View.GONE
            binding.recentProjectDivider.visibility = View.GONE
        } else {
            binding.layoutRecentProject.root.visibility = View.VISIBLE
            binding.recentProjectDivider.visibility = View.VISIBLE
        }
    }
}