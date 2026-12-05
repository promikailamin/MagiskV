package su.android.ui.theme

import su.android.R

enum class Theme(
    val themeName: String,
    val themeRes: Int
) {

    Cupertino(
        themeName = "Cupertino",
        themeRes = R.style.ThemeFoundationMD2_Cupertino
    );

    companion object {
        val selected get() = Cupertino
    }

}
