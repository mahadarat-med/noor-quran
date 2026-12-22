package com.quran.labs.androidquran.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File

/**
 * Rawah builds ship the mushaf images inside the apk (assets/pages/pageNNN.png), so the pages
 * show up without the first-run download.
 */
object BundledPages {
  // used by the Rawah bundled build

  private const val PAGES_DIR = "pages"
  private const val MIN_PAGES = 600

  @Volatile
  private var available: Boolean? = null

  fun isAvailable(context: Context): Boolean {
    available?.let { return it }
    val count = try {
      context.assets.list(PAGES_DIR)?.size ?: 0
    } catch (e: Exception) {
      0
    }
    val result = count >= MIN_PAGES
    available = result
    return result
  }

  fun openBitmap(
    context: Context,
    filename: String,
    options: BitmapFactory.Options? = null
  ): Bitmap? {
    return try {
      context.assets.open("$PAGES_DIR/$filename").use { stream ->
        BitmapFactory.decodeStream(stream, null, options)
      }
    } catch (e: Exception) {
      null
    }
  }

  /** copies the bundled ayah info database to [target] the first time it is needed */
  fun ensureAyahInfo(context: Context, target: File) {
    if (target.exists()) return
    try {
      val dbName = listOf("", PAGES_DIR).asSequence().mapNotNull { dir ->
        val name = context.assets.list(dir)?.firstOrNull {
          it.startsWith("ayahinfo") && it.endsWith(".db")
        } ?: return@mapNotNull null
        if (dir.isEmpty()) name else "$dir/$name"
      }.firstOrNull() ?: return
      target.parentFile?.mkdirs()
      context.assets.open(dbName).use { input ->
        target.outputStream().use { output -> input.copyTo(output, DEFAULT_BUFFER_SIZE) }
      }
    } catch (e: Exception) {
      // ignore: the app falls back to downloading the file
    }
  }
}
