package com.google.android.datatransport;

import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77404a;

    private e(@o0 String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f77404a = str;
    }

    public static e b(@o0 String str) {
        return new e(str);
    }

    public String a() {
        return this.f77404a;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f77404a.equals(((e) obj).f77404a);
        }
        return false;
    }

    public int hashCode() {
        return this.f77404a.hashCode() ^ 1000003;
    }

    @o0
    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("Encoding{name=\""), this.f77404a, "\"}");
    }
}