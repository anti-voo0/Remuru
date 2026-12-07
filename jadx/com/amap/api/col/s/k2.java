package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.s1;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k2 {
    public static e2 a(WeakReference<e2> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new e2());
        }
        return weakReference.get();
    }

    public static String b(Context context, t0 t0Var) {
        StringBuilder sb2 = new StringBuilder();
        try {
            String strG = o0.G(context);
            sb2.append("\"sim\":\"");
            sb2.append(strG);
            sb2.append("\",\"sdkversion\":\"");
            sb2.append(t0Var.f());
            sb2.append("\",\"product\":\"");
            sb2.append(t0Var.d());
            sb2.append("\",\"ed\":\"");
            sb2.append(t0Var.g());
            sb2.append("\",\"nt\":\"");
            sb2.append(o0.B(context));
            sb2.append("\",\"np\":\"");
            sb2.append(o0.x(context));
            sb2.append("\",\"mnc\":\"");
            sb2.append(o0.A(context));
            sb2.append("\",\"ant\":\"");
            sb2.append(o0.D(context));
            sb2.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb2.toString();
    }

    public static void c(Context context, e2 e2Var, String str, int i10, int i11, String str2) {
        e2Var.f71020a = g1.i(context, str);
        e2Var.f71023d = i10;
        e2Var.f71021b = i11;
        e2Var.f71022c = str2;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x001f -> B:77:0x0044). Please report as a decompilation issue!!! */
    static byte[] d(s1 s1Var, String str) {
        s1.e eVarA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            eVarA = s1Var.a(str);
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (eVarA == null) {
                if (eVarA != null) {
                    eVarA.close();
                }
                return bArr;
            }
            try {
                InputStream inputStreamA = eVarA.a();
                if (inputStreamA != null) {
                    bArr = new byte[inputStreamA.available()];
                    inputStreamA.read(bArr);
                    try {
                        inputStreamA.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        eVarA.close();
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    return bArr;
                }
                if (inputStreamA != null) {
                    try {
                        inputStreamA.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                eVarA.close();
            } catch (Throwable th5) {
                th = th5;
                try {
                    i1.o(th, "sui", "rdS");
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    if (eVarA != null) {
                        try {
                            eVarA.close();
                        } catch (Throwable th7) {
                            th7.printStackTrace();
                        }
                    }
                    return bArr;
                } finally {
                }
            }
            return bArr;
        } catch (Throwable th8) {
            th = th8;
            eVarA = null;
        }
    }
}