package app.grapheneos.gmscompat

import android.content.Intent
import android.os.Bundle

/**
 * Use this with a NavController to navigate
 */
sealed class NavRoute {
    abstract val route: String

    sealed interface DeepLink {
        fun createIntent(): Intent
    }

    data object Main : NavRoute() {
        override val route = "gmscompat://main"
    }

    data object AndroidAutoConfig : NavRoute() {
        override val route = basePath
        const val basePath = "gmscompat://aautoconfig"
    }

    data class PlayServicesConfig(
        val isIccAuthPotentialIssue: Boolean = false
    ) : NavRoute(), DeepLink {
        override val route = "$basePath?$ARG_ICC_AUTH_ISSUE=$isIccAuthPotentialIssue"

        override fun createIntent() = Intent().apply {
            setClass(App.ctx(), MainActivity::class.java)
            putExtra(EXTRA_KEY_ROUTE, basePath)
            putExtra(EXTRA_KEY_ICC_AUTH_ISSUE, isIccAuthPotentialIssue)
        }

        companion object {
            const val basePath = "gmscompat://playservicesconfig"
            const val destination = "$basePath?$ARG_ICC_AUTH_ISSUE={$ARG_ICC_AUTH_ISSUE}"
            const val ARG_ICC_AUTH_ISSUE = "icc_auth_issue"
            private const val EXTRA_KEY_ICC_AUTH_ISSUE = "key_icc_auth_show_issue"

            fun parseRoute(extras: Bundle?): PlayServicesConfig? {
                return if (extras?.getString(EXTRA_KEY_ROUTE, "") == basePath) {
                    PlayServicesConfig(extras.getBoolean(EXTRA_KEY_ICC_AUTH_ISSUE, false))
                } else {
                    null
                }
            }
        }
    }

    companion object {
        private const val EXTRA_KEY_ROUTE = "gmscompat.route"

        fun findRoute(extras: Bundle?): NavRoute? {
            extras ?: return null

            PlayServicesConfig.parseRoute(extras)?.let { return it }

            return null
        }
    }
}
