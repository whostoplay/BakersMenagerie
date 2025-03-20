package com.menagerie.bakers

import com.russhwolf.settings.BuildConfig

actual val isDebug: Boolean
    get() = BuildConfig.DEBUG