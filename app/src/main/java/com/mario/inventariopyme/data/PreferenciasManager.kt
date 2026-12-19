
package com.mario.inventariopyme.data

import android.content.Context

class PreferenciasManager(context: Context) {

    private val preferencias = context.getSharedPreferences(
        "inventario_pyme_preferences",
        Context.MODE_PRIVATE
    )

    fun onboardingCompletado(): Boolean {
        return preferencias.getBoolean("onboarding_completado", false)
    }

    fun guardarOnboardingCompletado() {
        preferencias.edit()
            .putBoolean("onboarding_completado", true)
            .apply()
    }
}
