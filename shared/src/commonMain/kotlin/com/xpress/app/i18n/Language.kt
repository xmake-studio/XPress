package com.xpress.app.i18n

import java.util.Locale

enum class LanguagePreference {
    SYSTEM, ENGLISH, RUSSIAN;

    fun resolve(systemLanguage: String?): AppLanguage = when (this) {
        SYSTEM -> if (systemLanguage.equals("ru", ignoreCase = true)) AppLanguage.RUSSIAN else AppLanguage.ENGLISH
        ENGLISH -> AppLanguage.ENGLISH
        RUSSIAN -> AppLanguage.RUSSIAN
    }

    companion object {
        fun fromStored(value: String?): LanguagePreference = entries.firstOrNull { it.name == value } ?: SYSTEM
    }
}

enum class AppLanguage(val locale: Locale) {
    ENGLISH(Locale.US),
    RUSSIAN(Locale.forLanguageTag("ru"));

    operator fun get(message: Message): String = if (this == RUSSIAN) message.russian else message.english

    fun format(message: Message, vararg args: Any): String = String.format(locale, this[message], *args)
}

enum class Message(val english: String, val russian: String) {
    LANGUAGE("Language", "Язык"),
    SYSTEM_LANGUAGE("System default", "Язык системы"),
    HOME_DESCRIPTION(
        "Compress video to a target file size, such as 20 MB for Discord.",
        "Сожмёт видео ровно под нужный размер, например до 20 МБ для Discord.",
    ),
    READING_VIDEO("Reading video…", "Читаю видео…"),
    CHOOSE_VIDEO("Choose video", "Выбрать видео"),
    OPEN_FILE("Open file", "Открыть файл"),
    ANDROID_HOME_HINT("Or choose Share → XPress in your gallery", "Или в галерее: «Поделиться» → XPress"),
    DESKTOP_HOME_HINT("Or drag a video into this window", "Или перетащите видео в это окно"),

    CLOSE("Close", "Закрыть"),
    CHOOSE_ANOTHER_VIDEO("Choose another video", "Другое видео"),
    COMPRESS("Compress", "Сжать"),
    PREVIEW_UNAVAILABLE(
        "Preview is unavailable on this device. You can still compress the video.",
        "Предпросмотр недоступен на этом устройстве. Сжатие при этом работает.",
    ),
    PLAY("Play", "Играть"),
    PLAY_IN_SYSTEM_PLAYER("Open in player", "Открыть в плеере"),
    DURATION("Duration %s", "Длительность %s"),
    SET_START("Set start here", "Начало здесь"),
    SET_END("Set end here", "Конец здесь"),
    RESET("Reset", "Сброс"),

    SIZE_MODE("Size", "Размер"),
    BITRATE_MODE("Bitrate", "Битрейт"),
    QUALITY_MODE("Quality", "Качество"),
    MB("MB", "МБ"),
    KB("KB", "КБ"),
    FPS("fps", "к/с"),
    KBPS("kbps", "кбит/с"),
    FILE_SIZE("File size, MB", "Размер файла, МБ"),
    VIDEO_BITRATE("Video bitrate, kbps", "Битрейт видео, кбит/с"),
    CRF("CRF %d · Lower means better quality and a larger file", "CRF %d · меньше — лучше и тяжелее"),
    UNKNOWN_SIZE("The output size depends on the video", "Итоговый размер заранее неизвестен"),
    REMOVE_AUDIO("Remove audio", "Удалить звук"),
    AUDIO_BUDGET("Use the full size budget for video", "Весь объём уйдёт в картинку"),
    SOURCE_NO_AUDIO("The source has no audio", "В исходнике нет звука"),
    ADVANCED("Advanced", "Дополнительно"),
    OUTPUT_LIMIT("Output: up to %s", "Итог: не больше %s"),
    OUTPUT_ESTIMATE("Output: about %s", "Итог: около %s"),
    OUTPUT_QUALITY("Output: constant quality", "Итог: постоянное качество"),
    CODEC("Codec", "Кодек"),
    H264_HINT(
        "Works with Discord's inline player and has the widest compatibility.",
        "Играет везде, в том числе встроенным плеером Discord. Лучший выбор по умолчанию.",
    ),
    HEVC_HINT(
        "About 30% more efficient. Discord on desktop and in browsers often can't preview it.",
        "На ~30% эффективнее, но Discord на ПК и в браузере часто не показывает превью.",
    ),
    AV1_HINT(
        "Offers the best compression and takes the longest to encode. Older iPhones can't play it.",
        "Самое сильное сжатие, но кодирует очень медленно. Старые iPhone не воспроизведут.",
    ),
    RESOLUTION("Resolution", "Разрешение"),
    AUTO_RESOLUTION("Auto (based on bitrate)", "Авто — по битрейту"),
    ORIGINAL_RESOLUTION("Original (%dp)", "Исходное (%dp)"),
    FRAME_RATE("Frame rate", "Частота кадров"),
    AUTO("Auto", "Авто"),
    ORIGINAL_FPS("Original", "Исходная"),
    AAC_AUDIO("Audio (AAC)", "Звук (AAC)"),
    AUTO_AUDIO("Auto (128 or less)", "Авто (128 или меньше)"),
    ENCODE_SPEED("Encoding speed", "Скорость кодирования"),
    FAST("Fast", "Быстро"),
    BALANCED("Balanced", "Баланс"),
    BEST("Best", "Максимум"),
    SPEED_HINT(
        "Best gives slightly higher quality and takes 2–3 times as long to encode.",
        "«Максимум» выжимает ещё немного качества, но кодирует в 2–3 раза дольше.",
    ),
    NO_AUDIO("No audio", "без звука"),

    PREPARING("Preparing…", "Подготовка…"),
    ANALYZING("Analyzing video (pass 1 of 2)", "Анализ видео (проход 1 из 2)"),
    ENCODING("Encoding", "Кодирование"),
    REFINING("Adjusting to target size (attempt %d)", "Подгонка под размер (попытка %d)"),
    SAVING("Saving…", "Сохранение…"),
    SAVING_TO_GALLERY("Saving to gallery…", "Сохранение в галерею…"),
    DESKTOP_BACKGROUND(
        "You can minimize the window and see progress in the taskbar.",
        "Можно свернуть окно — прогресс виден на панели задач.",
    ),
    ANDROID_BACKGROUND(
        "You can minimize the app while compression runs in the background.",
        "Можно свернуть приложение — сжатие продолжится в фоне.",
    ),
    ETA_SECONDS("%d s", "%d с"),
    ETA_MINUTES("%d min %d s", "%d мин %d с"),
    ETA_HOURS("%d h %d min", "%d ч %d мин"),
    TIME_LEFT("%s left", "осталось %s"),
    CANCEL("Cancel", "Отменить"),

    DONE("Done", "Готово"),
    RESULT_STATS("%.1f%% of limit used · Passes: %d · %s", "Заполнено %.1f%% лимита · проходов: %d · %s"),
    SAVED_TO_FOLDER("Saved to folder", "Сохранено в папку"),
    SAVED_TO_GALLERY("Saved to gallery", "Сохранено в галерею"),
    EDIT("Edit", "Изменить"),
    NEW_VIDEO("New video", "Новое видео"),
    FAILED("Compression failed", "Не получилось"),
    DETAILS("Details", "Подробности"),
    HIDE_DETAILS("Hide details", "Скрыть подробности"),
    BACK("Back", "Назад"),

    SHARE("Share", "Поделиться"),
    SHARE_VIDEO("Share video", "Отправить видео"),
    COMPRESSING_VIDEO("Compressing video", "Сжатие видео"),
    FINISHED_VIDEOS("Finished videos", "Готовые видео"),
    COMPRESSING_PERCENT("Compressing video · %d%%", "Сжатие видео · %d%%"),
    DONE_WITH_SIZE("Done: %s", "Готово: %s"),
    COMPRESS_FAILED("Could not compress video", "Не удалось сжать видео"),
    COMPRESSION_IN_PROGRESS("Compression is still running", "Сжатие ещё идёт"),
    CONFIRM_CLOSE("Close XPress and stop compression?", "Закрыть XPress и прервать сжатие?"),
    STOP_AND_CLOSE("Stop and close", "Прервать и закрыть"),
    CONTINUE("Continue", "Продолжить"),
    COPIED("Copied", "Скопировано"),
    COPY_FILE("Copy file", "Скопировать файл"),
    PASTE_HINT("Paste into Discord or Telegram with Ctrl+V", "Вставьте в Discord или Telegram через Ctrl+V"),
    SHOW_IN_FOLDER("Show in folder", "Показать в папке"),
    DROP_VIDEO("Drop to open the video", "Отпустите, чтобы открыть видео"),

    SIZE_TOO_SMALL(
        "The target size is too small for this duration. Trim the video or raise the limit.",
        "Размер слишком мал для такой длительности. Обрежьте видео или увеличьте размер.",
    ),
    LOW_BITS_PER_FRAME(
        "Very few bits per frame will result in low quality. Try trimming the video.",
        "Очень мало бит на кадр — качество будет низким. Попробуйте обрезать видео.",
    ),
    DOLBY_VISION_WARNING("Dolby Vision profile 5 may produce distorted colors.", "Dolby Vision профиля 5 может сжаться с искажёнными цветами."),
    SIZE_LIMIT_EXCEEDED(
        "Could not fit the video within the target size. Try trimming it.",
        "Не удалось уложиться в заданный размер. Попробуйте обрезать видео.",
    ),
    UNSUPPORTED_FORMAT("Unsupported file format", "Формат файла не поддерживается"),
    NO_VIDEO_TRACK("The file has no video track", "В файле нет видеодорожки"),
    UNKNOWN_FRAME_SIZE("Could not determine frame size", "Не удалось определить размер кадра"),
    UNKNOWN_DURATION("Could not determine video duration", "Не удалось определить длительность"),
    FILE_NOT_FOUND("File not found", "Файл не найден"),
    OPEN_FILE_ERROR("Could not open the file", "Не удалось открыть файл"),
    OPEN_VIDEO_ERROR("Could not open the video", "Не удалось открыть видео"),
    FILE_ACCESS_ERROR("Could not access the file. Open it again.", "Нет доступа к файлу. Откройте его ещё раз."),
    SOURCE_ACCESS_ERROR("Could not access the source video", "Нет доступа к исходному видео"),
    ENCODE_ERROR("Encoding failed", "Ошибка кодирования"),
    GALLERY_SAVE_ERROR("Could not save to the gallery", "Не удалось сохранить в галерею"),
    FFMPEG_NOT_FOUND("FFmpeg was not found. Reinstall XPress.", "FFmpeg не найден. Переустановите XPress."),
    UNEXPECTED_ERROR("An unexpected error occurred", "Непредвиденная ошибка"),
}
