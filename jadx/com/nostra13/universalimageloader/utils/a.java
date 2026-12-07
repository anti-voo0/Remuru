package com.nostra13.universalimageloader.utils;

import java.io.File;

/* JADX INFO: compiled from: DiskCacheUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private a() {
    }

    public static File a(String str, c8.a aVar) {
        File file = aVar.get(str);
        if (file == null || !file.exists()) {
            return null;
        }
        return file;
    }

    public static boolean b(String str, c8.a aVar) {
        File file = aVar.get(str);
        return file != null && file.exists() && file.delete();
    }
}