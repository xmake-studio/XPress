package com.xpress.app.ui

import com.xpress.app.engine.EncodePlan
import com.xpress.app.engine.EncodePlanner
import com.xpress.app.engine.Stage
import com.xpress.app.engine.VideoCodec
import com.xpress.app.i18n.AppLanguage
import com.xpress.app.i18n.Message
import java.util.Locale
import kotlin.math.roundToInt

/** Decimal units, the same ones the target size is entered in. */
fun AppLanguage.formatBytes(bytes: Long): String {
    val mb = bytes.toDouble() / EncodePlanner.BYTES_PER_MB
    return when {
        mb >= 100 -> String.format(locale, "%.0f %s", mb, this[Message.MB])
        mb >= 1 -> String.format(locale, "%.2f %s", mb, this[Message.MB])
        else -> String.format(locale, "%.0f %s", bytes / 1000.0, this[Message.KB])
    }
}

/** m:ss.d — tenths matter when trimming. */
fun AppLanguage.formatTimePrecise(ms: Long): String {
    val tenths = (ms.coerceAtLeast(0) + 50) / 100
    val s = tenths / 10
    val separator = java.text.DecimalFormatSymbols.getInstance(locale).decimalSeparator
    return String.format(locale, "%d:%02d%c%d", s / 60, s % 60, separator, tenths % 10)
}

fun formatTime(ms: Long): String {
    val s = (ms.coerceAtLeast(0) + 500) / 1000
    return if (s >= 3600) String.format(Locale.ROOT, "%d:%02d:%02d", s / 3600, s / 60 % 60, s % 60)
    else String.format(Locale.ROOT, "%d:%02d", s / 60, s % 60)
}

fun AppLanguage.formatEta(seconds: Long): String = when {
    seconds < 60 -> format(Message.ETA_SECONDS, seconds)
    seconds < 3600 -> format(Message.ETA_MINUTES, seconds / 60, seconds % 60)
    else -> format(Message.ETA_HOURS, seconds / 3600, seconds / 60 % 60)
}

fun AppLanguage.formatFps(fps: Double): String =
    if (kotlin.math.abs(fps - fps.roundToInt()) < 0.05) fps.roundToInt().toString()
    else String.format(locale, "%.2f", fps)

fun codecLabel(codec: VideoCodec) = when (codec) {
    VideoCodec.H264 -> "H.264"
    VideoCodec.HEVC -> "H.265"
    VideoCodec.AV1 -> "AV1"
}

fun AppLanguage.stageLabel(stage: Stage, attempt: Int = 1): String = when (stage) {
    Stage.PREPARING -> this[Message.PREPARING]
    Stage.ANALYSIS -> this[Message.ANALYZING]
    Stage.ENCODING -> this[Message.ENCODING]
    Stage.REFINING -> format(Message.REFINING, attempt)
    Stage.SAVING -> this[PlatformText.saving]
}

fun AppLanguage.planSummary(plan: EncodePlan, videoKbps: Int? = plan.videoKbps): String = buildString {
    append("${plan.width}×${plan.height} · ${formatFps(plan.fps)} ${this@planSummary[Message.FPS]} · ${codecLabel(plan.codec)}")
    if (videoKbps != null) append(String.format(locale, " %,d %s", videoKbps, this@planSummary[Message.KBPS]))
    else append(" CRF ${plan.crf}")
    if (plan.hasAudio) append(" · AAC ${plan.audioKbps}") else append(" · ${this@planSummary[Message.NO_AUDIO]}")
    if (plan.tonemap) append(" · HDR→SDR")
}

fun codecName(ffmpegName: String): String = when (ffmpegName.lowercase(Locale.ROOT)) {
    "h264", "video/avc" -> "H.264"
    "hevc", "video/hevc" -> "HEVC"
    "av1", "video/av01" -> "AV1"
    "vp9", "video/x-vnd.on2.vp9" -> "VP9"
    "vp8" -> "VP8"
    "mpeg4" -> "MPEG-4"
    "prores" -> "ProRes"
    else -> ffmpegName.uppercase(Locale.ROOT)
}
