/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches/pull/6158
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to this code.
 */

package app.morphe.extension.assistant;

import android.content.Context;

import androidx.annotation.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import app.morphe.extension.shared.Utils;

/** Supplies the unavailable-model fallback for lyrics in builds without Settings Assistant. */
public final class LyricsEmbeddingBridge {
    /** The kind of text a seed represents. Categories are scored independently. */
    public enum Category {
        /** Provider noise that should be dropped from the lyric body. */
        LYRIC_JUNK,
        /** Decoration inside a track title, such as "Official Video" or "Remaster". */
        TITLE_DECORATION,
        /** Credit labels that belong at the bottom instead of in place. */
        CREDIT,
        /** Names that must never be removed from a lyric line. Protection only. */
        PROPER_NOUN,
        /** Filler words. Protection and word-cloud exclusion only, never deletion. */
        STOPWORD
    }

    /** One user-derived example. {@code builtIn} marks values that came from a default. */
    public record Seed(String id, Category category, String text, boolean builtIn) {
    }

    /** Best cosine similarity per category; a missing category is NaN and must fail open. */
    public record Scores(float junk, float decoration, float credit, float properNoun, float stopword) {
        public static final Scores EMPTY =
                new Scores(Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN);

        public float of(Category category) {
            return switch (category) {
                case LYRIC_JUNK -> junk;
                case TITLE_DECORATION -> decoration;
                case CREDIT -> credit;
                case PROPER_NOUN -> properNoun;
                case STOPWORD -> stopword;
            };
        }

        /** Highest score among the categories that are present. */
        public float max() {
            float best = Float.NaN;
            for (float value : new float[]{junk, decoration, credit, properNoun, stopword}) {
                if (!Float.isNaN(value) && (Float.isNaN(best) || value > best)) {
                    best = value;
                }
            }
            return best;
        }
    }

    private LyricsEmbeddingBridge() {
    }

    public static boolean isAvailable(Context context) {
        return false;
    }

    public static boolean hasCategory(Category category) {
        return false;
    }

    public static List<String> seeds(Category category) {
        return List.of();
    }

    public static void prepare(Context context, List<Seed> seeds, Set<Category> buildCategories,
                               @Nullable Runnable onReady, @Nullable Runnable onFailed) {
        if (onFailed != null) {
            Utils.runOnMainThread(onFailed);
        }
    }

    public static Scores score(Context context, String line) {
        return Scores.EMPTY;
    }

    public static List<Scores> scoreBatch(Context context, List<String> lines) {
        return Collections.nCopies(lines.size(), Scores.EMPTY);
    }

    public static String indexState() {
        return "unavailable";
    }

    public static void reset() {
    }
}
