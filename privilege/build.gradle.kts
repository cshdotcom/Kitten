plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "me.wjz.kitten.privilege"
    compileSdk = 37

    defaultConfig {
        // 0.2.0 起与 app 模块一起降到 28：库本身只是编译产物，跑不跑得起来由运行时的版本守卫决定
        // （见 PrivilegeManager / WirelessDebugController / PairingGate：低于 API 30 直接提示
        // 「此系统不支持增强模式」，不进入任何 ADB 流程）。对本模块最关键的仍是 API 31：
        // BinderSender 只实现了 AttributionSource 那条交回 binder 的路径，Android 11
        // 上走旧签名的退路。
        minSdk = 28

        // 打 release 包时跟着 app 一起生效的 R8 规则：特权进程的入口、几个按名字找类的加密库。
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        // 需要 AIDL 来定义跨进程接口；AGP 9 默认关闭，这里手动打开。
        aidl = true
    }
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.libadb.android)
    implementation(libs.sun.security.android)
    implementation(libs.conscrypt.android)
    // 只用它的 @RequiresApi 给 lint 标注 API 版本约束，不进运行时。
    compileOnly(libs.androidx.annotation)
}
