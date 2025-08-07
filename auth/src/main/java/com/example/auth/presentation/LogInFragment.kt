package com.example.auth.presentation

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.core.app.ActivityCompat.recreate
import androidx.core.net.toUri
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.example.auth.R
import com.example.auth.databinding.FragmentLogInBinding
import com.example.utils.NavCommand
import com.example.utils.NavCommands
import com.example.utils.navigate
import java.util.Locale

class LogInFragment : Fragment() {

    private var _binding: FragmentLogInBinding? = null
    private val binding
        get() = _binding

    private var isPasswordVisible = false
    private var isErrorInputData = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        _binding = FragmentLogInBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        clickShowPasswordIcon()

        binding?.loginButton?.setOnClickListener {
            isErrorInputData = !isErrorInputData
            validateLogIn()
        }
        binding?.signupTextView?.setOnClickListener {
            navigateToSignUp()
        }
        binding?.continueUnauthorizedTextView?.setOnClickListener {
            navigateToContinueUnauthorized()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun validateLogIn() {
        val loginField = binding?.loginField
        val passwordField = binding?.passwordField
        val passwordText = binding?.passwordTextField

        if (loginField != null && passwordField != null && passwordText != null) {
            showErrorInputData(loginField, passwordField)
            resetInputError(loginField, passwordField, passwordText)
        }
    }

    private fun clickShowPasswordIcon() {
        val password = binding?.passwordTextField
        val showPasswordIcon = binding?.passwordIcon

        if (password != null && showPasswordIcon != null) {
            processingShowPassword(password, showPasswordIcon)
        }
    }

    private fun processingShowPassword(
        password: EditText,
        showPasswordIcon: ImageButton,
    ) {
        showPasswordIcon.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                password.inputType = InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                showPasswordIcon.setImageResource(com.example.design.R.drawable.visibility_off)
            } else {
                password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                showPasswordIcon.setImageResource(com.example.design.R.drawable.visibility)
            }
            password.setSelection(password.text.length)
        }
    }

    private fun showErrorInputData(
        loginField: EditText,
        passwordField: LinearLayout,
    ) {
        if (isErrorInputData) {
            loginField.setBackgroundResource(com.example.design.R.drawable.edittext_error)
            passwordField.setBackgroundResource(com.example.design.R.drawable.edittext_error)
        } else {
            loginField.setBackgroundResource(com.example.design.R.drawable.edittext_background_default)
            passwordField.setBackgroundResource(com.example.design.R.drawable.edittext_background_default)
        }
    }

    private fun resetInputError(
        loginField: EditText,
        passwordField: LinearLayout,
        passwordTextField: EditText,
    ) {
        loginField.addTextChangedListener {
            loginField.setBackgroundResource(com.example.design.R.drawable.edittext_background_default)
        }
        passwordTextField.addTextChangedListener {
            passwordField.setBackgroundResource(com.example.design.R.drawable.edittext_background_default)
        }
        isErrorInputData = !isErrorInputData
    }

    private fun navigateToSignUp() {
        val navOptions = NavOptions.Builder()
            .setEnterAnim(com.example.utils.R.anim.slide_in_up_enter)
            .setExitAnim(com.example.utils.R.anim.slide_out_up_enter)
            .setPopEnterAnim(com.example.utils.R.anim.slide_in_up_exit)
            .setPopExitAnim(com.example.utils.R.anim.slide_out_up_exit)
            .setPopUpTo(R.id.logInFragment, inclusive = false)
            .setLaunchSingleTop(true)
            .build()

        findNavController().navigate(R.id.action_logInFragment_to_signUpFragment, null, navOptions)
    }

    private fun navigateToContinueUnauthorized() {
        navigate(
            NavCommand(
                NavCommands.DeepLink(
                    url = "trackdealerapp://main".toUri(),
                    isModal = true,
                    isSingleTop = true
                )
            )
        )
    }
}