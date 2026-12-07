package com.hivemq.client.internal.util;

import androidx.camera.core.k;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class StringUtil {
    private StringUtil() {
    }

    @NotNull
    public static String prepend(@NotNull String str, @NotNull String str2) {
        return str2.isEmpty() ? "" : k.a(str, str2);
    }
}