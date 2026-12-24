package app.marlboroadvance.mpvex.ui.preferences

import androidx.compose.runtime.Composable
import me.zhanghai.compose.preference.PreferenceTheme
import me.zhanghai.compose.preference.ProvidePreferenceLocals
import me.zhanghai.compose.preference.ProvidePreferenceTheme
import me.zhanghai.compose.preference.preferenceTheme

@Composable
fun PreferenceThemeContent(
  theme: PreferenceTheme = preferenceTheme(),
  content: @Composable () -> Unit,
) {
  ProvidePreferenceTheme(theme = theme) {
    ProvidePreferenceLocals(theme = theme, content = content)
  }
}
