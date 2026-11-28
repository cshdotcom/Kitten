package me.wjz.kitten.ui.component

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi

/**
 * AGSL（`RuntimeShader`）是 Android 13（API 33）才有的。
 *
 * 0.2.0 起 minSdk 降到 28，着色器画的光雾、背景雾在老系统上要能降级：系统能跑就照常
 * 编译着色器；不能跑就返回 null，调用方画各自的便宜替代（径向渐变）或者干脆不画。
 * 版本判断集中在这一个文件里，组件不各自写一遍。
 */
internal object AgslCompat {

    /** 当前系统能不能跑 AGSL 着色器。 */
    val supported: Boolean
        get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    /** 能跑就编译一份 [source]，不能跑返回 null（不抛异常、不占内存）。 */
    fun newShader(source: String): RuntimeShader? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) create(source) else null

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun create(source: String): RuntimeShader = RuntimeShader(source)
}
