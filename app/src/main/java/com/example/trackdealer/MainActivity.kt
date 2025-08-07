package com.example.trackdealer

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.findNavController
import com.example.utils.NavCommand
import com.example.utils.NavCommands
import com.example.utils.NavigationProvider
import androidx.core.net.toUri

class MainActivity : AppCompatActivity(), NavigationProvider {

    private val navController: NavController
        get() = findNavController(R.id.containerView)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
    }

    override fun launch(navCommand: NavCommand) {
        when(val target = navCommand.target) {
            is NavCommands.DeepLink -> openDeepLink(
                url = target.url,
                isModal = target.isModal,
                isSingleTop = target.isSingleTop
            )
            is NavCommands.Browser -> openBrowser(url = target.url)
        }
    }

    private fun openDeepLink(
        url: Uri,
        isModal: Boolean,
        isSingleTop: Boolean,
    ) {
        val navOptions = if (isModal) {
            NavOptions.Builder()
                .setEnterAnim(com.example.utils.R.anim.slide_in_up_enter)
                .setExitAnim(com.example.utils.R.anim.slide_out_up_enter)
                .setPopEnterAnim(com.example.utils.R.anim.slide_in_up_exit)
                .setPopExitAnim(com.example.utils.R.anim.slide_out_up_exit)
                .setLaunchSingleTop(isSingleTop)
                .setPopUpTo(if (isSingleTop) R.id.nav_graph else -1, inclusive = isSingleTop)
                .build()
        } else {
            NavOptions.Builder()
                .setEnterAnim(com.example.utils.R.anim.slide_in_left)
                .setExitAnim(com.example.utils.R.anim.slide_out_left)
                .setPopEnterAnim(com.example.utils.R.anim.slide_in_left)
                .setPopExitAnim(com.example.utils.R.anim.slide_out_right)
                .setLaunchSingleTop(isSingleTop)
                .setPopUpTo(if (isSingleTop) R.id.nav_graph else -1, inclusive = isSingleTop)
                .build()
        }

        navController.navigate(url, navOptions)
    }

    private fun openBrowser(url: String) {
        val browserIntent = Intent(Intent.ACTION_VIEW, url.toUri())
        browserIntent.setPackage("com.android.chrome")
        try {
            this.startActivity(browserIntent)
        } catch (ex: ActivityNotFoundException) {
            browserIntent.setPackage(null)
            this.startActivity(browserIntent)
        }
    }
}