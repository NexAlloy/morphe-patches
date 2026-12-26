/*
 * Copyright 2026 Morphe.
 * https://github.com/MorpheApp/morphe-patches/pull/7098
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to this code.
 */

package app.morphe.extension.music.patches.subscriptions;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/**
 * The client the app requests its pages with, such as Home and the Library.
 * Adapts the host browse client to the module class loader.
 */
public interface SubscriptionsClient {

    // The host has separate Guava and protobuf classes. Only Future and bytes cross the boundary.
    byte[] patch_getResponse(Object response);

    Object patch_createResponse(byte[] page);

    void patch_deliverRows(Object reader, Object callback, Object response);

    Future<?> patch_requestBrowse(String browseId, Executor executor);

    Future<?> patch_requestBrowseContinuation(String continuation, Executor executor);
}
