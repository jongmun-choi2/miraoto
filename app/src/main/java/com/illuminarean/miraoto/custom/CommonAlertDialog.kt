import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.databinding.CommonAlertDialogBinding

class CommonAlertDialog(
    context: Context,
    private val header: Int? = null,
    private val textResource: Int?,
    private val isShowCancelBtn: Boolean = false,
    private val onClickLister: View.OnClickListener?
) : Dialog(context, R.style.Dialog) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = DataBindingUtil.inflate<CommonAlertDialogBinding>(this.layoutInflater, R.layout.common_alert_dialog, null, false)
        setContentView(binding.root)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        if (header != null) binding.title.setText(header) else binding.title.visibility = View.GONE
        if (textResource != null) binding.content.setText(textResource)
        if (!isShowCancelBtn) binding.btnCancel.visibility = View.GONE

        binding.btnCancel.setOnClickListener { dismiss() }
        binding.btnConfirm.setOnClickListener(onClickLister ?: View.OnClickListener { dismiss() })
    }
}