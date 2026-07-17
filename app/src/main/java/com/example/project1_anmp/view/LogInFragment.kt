package com.example.project1_anmp.view

import android.content.Context

import android.os.Bundle
import android.widget.Toast
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import com.example.project1_anmp.databinding.FragmentLogInBinding
import com.example.project1_anmp.viewmodel.UserViewModel

class LogInFragment : Fragment() {
    private lateinit var binding: FragmentLogInBinding
    private lateinit var viewModel: UserViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLogInBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)
            .get(UserViewModel::class.java)

        val sharedPref = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE)
        if (sharedPref.getBoolean("is_logged_in", false)) {
            val action = LogInFragmentDirections.actionDashboardFragment()
            Navigation.findNavController(requireView()).navigate(action)
            return
        }

        viewModel.populateUser()
        binding.buttonLogin.setOnClickListener {
            val username = binding.txtUsername.text.toString()
            val password = binding.txtPass.text.toString()
            viewModel.login(username, password)

            if (username == "student" && password == "123") {
                val sharedPref = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE)
                sharedPref.edit().putBoolean("is_logged_in", true).apply()
                val action = LogInFragmentDirections.actionDashboardFragment()
                Navigation.findNavController(it).navigate(action)
            } else {
                Toast.makeText(context, "Username atau password salah!", Toast.LENGTH_SHORT).show()
            }
        }
        observeViewModel()

    }
    private fun observeViewModel() {
        viewModel.userLD.observe(viewLifecycleOwner) { user ->
            if (user != null) {
                val sharedPref = requireActivity().getSharedPreferences("user_session", Context.MODE_PRIVATE)
                sharedPref.edit().putBoolean("is_logged_in", true).apply()

                val action = LogInFragmentDirections.actionDashboardFragment()
                Navigation.findNavController(requireView()).navigate(action)
            } else {
                Toast.makeText(
                    context,
                    "Username atau password salah!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}