package app.grapheneos.gmscompat

import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavType
import androidx.navigation.createGraph
import androidx.navigation.fragment.fragment
import app.grapheneos.gmscompat.configui.aauto.AndroidAutoConfigWrapperFragment
import app.grapheneos.gmscompat.configui.gmscore.GmsCoreConfigWrapperFragment

object GmsCompatNavGraph {
    fun create(controller: NavController): NavGraph {
        val ctx = App.ctx()
        return controller.createGraph(startDestination = NavRoute.Main.route) {
            fragment<MainWrapperFragment>(NavRoute.Main.route) {
                label = ctx.getString(R.string.activity_name)
            }
            fragment<AndroidAutoConfigWrapperFragment>(NavRoute.AndroidAutoConfig.route) {
                label = ctx.getString(R.string.android_auto)
            }
            fragment<GmsCoreConfigWrapperFragment>(NavRoute.PlayServicesConfig.destination) {
                label = ctx.getString(R.string.gmscore_settings)
                argument(NavRoute.PlayServicesConfig.ARG_ICC_AUTH_ISSUE) {
                    type = NavType.BoolType
                    defaultValue = false
                }
            }
        }
    }
}
