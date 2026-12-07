package com.qiniu.android.utils;

/* JADX INFO: compiled from: UrlUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class y {
    private y() {
    }

    public static String a(String str) {
        if (str == null || w.d(str)) {
            return null;
        }
        return str.replace("http://", "").replace("https://", "");
    }

    public static String b(String str, boolean z10) {
        if (w.d(str)) {
            return null;
        }
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return str;
        }
        return (z10 ? "https://" : "http://").concat(str);
    }
}