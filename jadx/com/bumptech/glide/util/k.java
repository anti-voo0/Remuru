package com.bumptech.glide.util;

import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Collection;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    private k() {
    }

    public static void a(boolean z10, @o0 String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    @o0
    public static String b(@q0 String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    @o0
    public static <T extends Collection<Y>, Y> T c(@o0 T t10) {
        if (t10.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return t10;
    }

    @o0
    public static <T> T d(@q0 T t10) {
        e(t10, "Argument must not be null");
        return t10;
    }

    @o0
    public static <T> T e(@q0 T t10, @o0 String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }
}