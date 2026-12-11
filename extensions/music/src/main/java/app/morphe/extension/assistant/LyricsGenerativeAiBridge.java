/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches/pull/6158
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to this code.
 */

package app.morphe.extension.assistant;

import android.content.Context;

import androidx.annotation.Nullable;

/** Supplies the unavailable-model fallback for lyrics in builds without Settings Assistant. */
public final class LyricsGenerativeAiBridge {
    private LyricsGenerativeAiBridge() {
    }

    public static boolean isAvailable(Context context) {
        return false;
    }

    @Nullable
    public static String generate(Context context, String prompt) {
        return null;
    }

    public static String modelName() {
        return "Gemini Nano";
    }
}
