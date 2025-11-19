package com.mvvm.mvvmapp

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.widget.SearchView
import androidx.navigation.fragment.findNavController
import com.mvvm.mvvmapp.adapters.UniversityAdapter
import com.mvvm.mvvmapp.databinding.FragmentUniversitiesBinding
import com.mvvm.mvvmapp.models.UniversityModel
import com.mvvm.mvvmapp.networks.ApiServices
import com.mvvm.mvvmapp.networks.NetworkResult
import com.mvvm.mvvmapp.networks.RestClient
import com.mvvm.mvvmapp.repository.UniversityRepository
import com.mvvm.mvvmapp.viewmodel.UniViewModel

class UniversitiesFragment : Fragment() {

    lateinit var binding : FragmentUniversitiesBinding

    private lateinit var viewModel: UniViewModel
    lateinit var adapter: UniversityAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentUniversitiesBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val repository = UniversityRepository(RestClient.retroInstance().create(ApiServices::class.java))
        viewModel = UniViewModel(repository)

        adapter = UniversityAdapter { university ->
            val action = UniversitiesFragmentDirections
                .actionUniListToDetail(university)
            findNavController().navigate(action)
        }

        binding.listRV.adapter = adapter
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextChange(newText: String): Boolean {
                if(newText.isNullOrEmpty()){
                    binding.searchView.clearFocus()
                    val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(binding.searchView.windowToken, 0)
                    adapter.clearItems()
                    binding.noDataFoundTV.visibility = View.GONE
                }
                return true
            }

            override fun onQueryTextSubmit(query: String): Boolean {
                viewModel.fetchUniversities(query)
                return true
            }

        })

        viewModel.universitiesState.observe(viewLifecycleOwner){
            state -> when(state){
                is NetworkResult.Loading -> {
                    binding.progress.visibility = View.VISIBLE
                }
                is NetworkResult.Success -> {
                    binding.progress.visibility = View.GONE
                    binding.noDataFoundTV.visibility = View.GONE
                    binding.listRV.visibility = View.VISIBLE
                    adapter.items = state.data
                }
                is NetworkResult.Error -> {
                    binding.progress.visibility = View.GONE
                    binding.listRV.visibility = View.GONE
                    binding.noDataFoundTV.visibility = View.VISIBLE
                }

        }

        }


    }


}