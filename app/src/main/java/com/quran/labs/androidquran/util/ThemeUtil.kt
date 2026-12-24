package com.quran.labs.androidquran.util

import androidx.appcompat.app.AppCompatDelegate
import com.quran.labs.androidquran.data.Constants

object ThemeUtil {

  fun setTheme(theme: String) {
    val mappedTheme = when (theme) {
      Constants.THEME_LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
      Constants.THEME_DARK -> AppCompatDelegate.MODE_NIGHT_YES
      // Rawah: the app ships dark. "Follow system" now means dark as well.
      Constants.THEME_DEFAULT -> AppCompatDelegate.MODE_NIGHT_YES
      else -> AppCompatDelegate.MODE_NIGHT_YES
    }
    AppCompatDelegate.setDefaultNightMode(mappedTheme)
  }

  @JvmStatic
  fun isDarkAppearance(appTheme: String, systemNight: Boolean): Boolean = when (appTheme) {
    Constants.THEME_LIGHT -> false
    Constants.THEME_DARK -> true
    else -> systemNight
  }
}
