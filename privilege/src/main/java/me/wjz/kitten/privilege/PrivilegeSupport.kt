package me.wjz.kitten.privilege

import android.os.Build

/**
 * 增强模式对系统版本的要求，给界面判断用。
 *
 * 无线调试（含配对码那条链路）是 Android 11（API 30）才有的系统功能；我们刻意不支持
 * root、也不接电脑，手机内无线 ADB 是唯一的提权路径，所以 Android 9/10 上增强模式
 * 整体不可用——不是 Kitten 不做，是系统没有这个门。界面据此提示用户，其余功能
 * （对话、模型、提醒、日历、读屏……）照常。
 */
object PrivilegeSupport {

    /** 这台设备能不能用增强模式（无线调试）。 */
    val available: Boolean
        get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
}
