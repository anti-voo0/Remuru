package com.qiniu.utils;

import android.util.Base64;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(String str) {
        return Base64.encodeToString(str.getBytes(), 10);
    }
}