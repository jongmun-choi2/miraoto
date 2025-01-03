package com.illuminarean.miraoto.view.project

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
import com.illuminarean.miraoto.R
import com.illuminarean.miraoto.adapter.ProjectListAdapter
import com.illuminarean.miraoto.databinding.ProjectFragmentBinding
import com.illuminarean.miraoto.view.decoration.RecyclerDecorationDivideHeight
import com.illuminarean.miraoto.viewmodel.ProjectViewModel
import kotlinx.coroutines.launch

class ProjectListFragment : Fragment() {

    private val binding by lazy(LazyThreadSafetyMode.NONE) {
        ProjectFragmentBinding.inflate(layoutInflater)
    }
    private lateinit var adapter : ProjectListAdapter
    private val viewModel : ProjectViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding.header.title = getString(R.string.project_list_title)
        binding.header.btnLeftBtn.visibility = View.GONE
        binding.lifecycleOwner = this

        adapter = ProjectListAdapter(object : ProjectListAdapter.OnItemClickListener {
            override fun onItemClick(id: Int) {
                val intent = Intent(requireContext(), ProjectDetailActivity::class.java)
                intent.putExtra("projectId", id)
                startActivity(intent)
            }
        })

        setFlow()
        setProjectList()
        return binding.root
    }

    private fun setProjectList() {
        binding.rvProjectList.adapter = adapter
        binding.rvProjectList.addItemDecoration(RecyclerDecorationDivideHeight(80))
        binding.rvProjectList.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val rvPosition =
                    (recyclerView.layoutManager as LinearLayoutManager?)!!.findLastCompletelyVisibleItemPosition()

                val totalCount = recyclerView.adapter?.itemCount?.minus(1)

                if (rvPosition == totalCount) {
                    viewModel.getProjectList()
                }
            }
        })

    }

    private fun setFlow() {
        lifecycleScope.launch {
            viewModel.projectList.collect {
                binding.tvProjectTotalCount.text = String.format(getString(R.string.project_total_count_desc), viewModel.getTotalProjectCount())

                binding.rvProjectList.adapter?.let { _ ->
                    adapter.submitList(it)
                }

            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getProjectList()
    }
}