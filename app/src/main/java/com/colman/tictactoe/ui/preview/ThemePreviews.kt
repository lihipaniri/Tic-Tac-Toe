package com.colman.tictactoe.ui.preview

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.content.res.Configuration.UI_MODE_TYPE_NORMAL
import androidx.compose.ui.tooling.preview.Preview

/** Seven configurations for every component: light, dark, Hebrew, font 200%, small phone, tablet, phone in landscape. */
@Preview(name = "Light")
@Preview(name = "Dark", uiMode = UI_MODE_NIGHT_YES or UI_MODE_TYPE_NORMAL)
@Preview(name = "Hebrew", locale = "he")
@Preview(name = "Font 200%", fontScale = 2f)
@Preview(name = "Small phone", widthDp = 320)
@Preview(name = "Tablet", device = "spec:width=1280dp,height=800dp,dpi=240")
@Preview(name = "Landscape phone", device = "spec:width=891dp,height=411dp,orientation=landscape")
annotation class ThemePreviews
