package com.electrolytej

import android.content.Context
import androidx.startup.Initializer
import com.didichuxing.doraemonkit.DoKit
import com.electrolytej.util.Util

class ToolInitializer : Initializer<Unit> {
    override fun create(context: Context) {
//        DoKit.Builder(Util.getApp())
//            .productId("需要使用平台功能的话，需要到dokit.cn平台申请id")
//            .build()
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        return emptyList()
    }
}