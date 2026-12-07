package com.qiniu.android.http.serverRegion;

import com.qiniu.android.utils.z;

/* JADX INFO: compiled from: UploadServerFreezeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f94016a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f94017b = new d();

    private f() {
    }

    public static String a(String str, String str2) {
        return String.format("%s-%s", str, z.m(str2, str));
    }

    public static d b() {
        return f94017b;
    }

    public static d c() {
        return f94016a;
    }

    public static boolean d(String str, d[] dVarArr) {
        if (str == null || str.length() == 0) {
            return true;
        }
        if (dVarArr == null || dVarArr.length == 0) {
            return false;
        }
        boolean zC = false;
        for (d dVar : dVarArr) {
            zC = dVar.c(str);
            if (zC) {
                return zC;
            }
        }
        return zC;
    }
}