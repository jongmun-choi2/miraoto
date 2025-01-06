package com.illuminarean.miraoto.view.mypage

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.MyPageMenuAdapter
import com.illuminarean.miraoto.databinding.MypageFragmentBinding
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivideHeight
import com.illuminarean.miraoto.viewmodel.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.illuminarean.miraoto.adapter.OnItemClickListener
import com.illuminarean.miraoto.adapter.RecentProjectListAdapter
import com.illuminarean.miraoto.utils.Utils
import com.illuminarean.miraoto.view.login.LoginActivity
import com.illuminarean.miraoto.view.main.MainActivity
import com.illuminarean.miraoto.view.project.ProjectDetailActivity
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
    ): View? {
        binding.header.isClose = false
        binding.header.isBtnHidden = true
        binding.header.title = getString(R.string.my_page_title)

        setClickListener()
        setFlow()

        viewModel.getUserData()
        viewModel.getRecentProjectList()

        setMenuList()
        setRecentProjectList()

        loginLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { _ ->
            viewModel.loadUserData()
        }

        return binding.root
    }

    private fun setFlow() {
        lifecycleScope.launch {
            launch {
                viewModel.userData.collect {
                    binding.layoutUserInfo.user = it
                }
            }

            launch {
                viewModel.recentProjectList.collect { recentList ->
                    if(recentList.items.isEmpty()) {
                        binding.layoutRecentProject.btnProjectList.visibility = View.VISIBLE
                        binding.layoutRecentProject.listRecentProject.visibility = View.GONE
                    }else {

                        binding.layoutRecentProject.btnProjectList.visibility = View.GONE
                        binding.layoutRecentProject.listRecentProject.visibility = View.VISIBLE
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
        adapter.submitList(menuUnitArray)

        binding.rvMenuList.adapter = adapter
        binding.rvMenuList.addItemDecoration(RecyclerDecorationDivideHeight(24))
    }

    private fun setRecentProjectList() {
        adapter = RecentProjectListAdapter(object : OnItemClickListener{
            override fun onItemClick(id: Int) {
                val intent = Intent(context, ProjectDetailActivity::class.java)
                intent.putExtra("projectId", id)
                startActivity(intent)
            }
        })

        binding.layoutRecentProject.listRecentProject.adapter = adapter
        binding.layoutRecentProject.listRecentProject.addItemDecoration(RecyclerDecorationDivideHeight(
            Utils.dpToPx(requireActivity(), 8)))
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
    }
}