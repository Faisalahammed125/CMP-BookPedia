package com.faisal.bookpedia.util

import coil3.ImageLoader
import coil3.PlatformContext
import coil3.request.crossfade

private var imageLoader: ImageLoader? = null

actual fun getImageLoader(context: PlatformContext): ImageLoader {
    return imageLoader ?: ImageLoader.Builder(context)
        .crossfade(true)
        .build().also { imageLoader = it }
}
