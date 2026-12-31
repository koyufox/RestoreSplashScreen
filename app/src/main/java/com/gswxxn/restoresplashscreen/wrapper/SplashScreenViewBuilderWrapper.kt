package com.gswxxn.restoresplashscreen.wrapper

import android.graphics.drawable.Drawable
import com.gswxxn.restoresplashscreen.hook.utils.ReflectCache

/**
 * SplashScreenView.Builder 的包装类
 */
class SplashScreenViewBuilderWrapper private constructor(private val builder: Any) {

    companion object {
        /**
         * 为给定 SplashScreenView.Builder 创建包装实例
         *
         * 不缓存包装实例，避免静态持有 Builder 及其关联的 SplashScreenView / Drawable 导致内存泄漏。
         *
         * @throws IllegalArgumentException 传入的 builder 不是 SplashScreenView.Builder 实例时
         */
        fun getInstance(builder: Any): SplashScreenViewBuilderWrapper {
            if (builder.javaClass.name != $$"android.window.SplashScreenView$Builder") {
                throw IllegalArgumentException("Builder must be of type SplashScreenViewBuilder")
            }

            return SplashScreenViewBuilderWrapper(builder)
        }
    }

    /** 设置整体背景颜色 */
    fun setBackgroundColor(backgroundColor: Int) {
        ReflectCache.invokeMethod<Any>(builder, "setBackgroundColor", backgroundColor)
    }

    /** 设置 branding view 的 Drawable 与尺寸 */
    fun setBrandingDrawable(branding: Drawable?, width: Int, height: Int) {
        ReflectCache.invokeMethod<Any>(builder, "setBrandingDrawable", branding, width, height)
    }
}
