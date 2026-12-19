package app.linksheet.patches.samsung

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val SAMSUNG_SMART_THINGS = Compatibility(
        name = "SmartThings",
        packageName = "com.samsung.android.oneconnect",
        apkFileType = ApkFileType.APK,
        targets = listOf(
            AppTarget(
                version = "1.8.54.23"
            )
        )
    )
    val SAMSUNG_HEALTH = Compatibility(
        name = "Samsung Health",
        packageName = "com.sec.android.app.shealth",
        apkFileType = ApkFileType.APK,
        targets = listOf(
            AppTarget(
                version = "7.2.0.063"
            )
        )
    )
}
