package com.squareup.okhttp;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: Credentials.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private m() {
    }

    public static String a(String str, String str2) {
        try {
            return "Basic " + okio.o.P((str + ":" + str2).getBytes("ISO-8859-1")).d();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}