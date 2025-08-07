package com.example.trackdealer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.example.trackdealer.databinding.FragmentSplashBinding
import com.example.utils.NavCommand
import com.example.utils.NavCommands
import com.example.utils.navigate

class SplashFragment : Fragment() {

    private var _binding: FragmentSplashBinding? = null
    private val binding
        get() = _binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //        val token = null

        //        if (token.isNullOrBlank()) {
        navigate(
            NavCommand(
                NavCommands.DeepLink(
                    url = "trackdealerapp://login".toUri(),
                    isModal = true,
                    isSingleTop = true
                )
            )
        )
        //        } else {
        //            navigate(
        //                NavCommand(
        //                    NavCommands.DeepLink(
        //                        url = "jetnavapp://main/AlexGladkov/Moscow".toUri(),
        //                        isModal = true,
        //                        isSingleTop = true
        //                    )
        //                )
        //            )
        //        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}