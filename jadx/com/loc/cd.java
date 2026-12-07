package com.loc;

import android.content.Context;
import com.loc.bm;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cd {
    public static bx a(WeakReference<bx> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new bx());
        }
        return weakReference.get();
    }

    public static String a() {
        return y.a(System.currentTimeMillis());
    }

    public static String a(Context context, x xVar) {
        StringBuilder sb2 = new StringBuilder();
        try {
            String strE = p.e();
            sb2.append("\"sim\":\"");
            sb2.append(strE);
            sb2.append("\",\"sdkversion\":\"");
            sb2.append(xVar.c());
            sb2.append("\",\"product\":\"");
            sb2.append(xVar.a());
            sb2.append("\",\"ed\":\"");
            sb2.append(xVar.d());
            sb2.append("\",\"nt\":\"");
            sb2.append(p.c(context));
            sb2.append("\",\"np\":\"");
            sb2.append(p.b(context));
            sb2.append("\",\"mnc\":\"");
            sb2.append(p.d());
            sb2.append("\",\"ant\":\"");
            sb2.append(p.d(context));
            sb2.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb2.toString();
    }

    public static String a(String str, String str2, int i10, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i10);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static void a(Context context, bx bxVar, String str, int i10, int i11, String str2) {
        bxVar.f91822a = au.c(context, str);
        bxVar.f91825d = i10;
        bxVar.f91823b = i11;
        bxVar.f91824c = str2;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x001f -> B:77:0x0044). Please report as a decompilation issue!!! */
    static byte[] a(bm bmVar, String str) {
        bm.b bVarA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            bVarA = bmVar.a(str);
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (bVarA == null) {
                if (bVarA != null) {
                    bVarA.close();
                }
                return bArr;
            }
            try {
                InputStream inputStreamA = bVarA.a();
                if (inputStreamA != null) {
                    bArr = new byte[inputStreamA.available()];
                    inputStreamA.read(bArr);
                    try {
                        inputStreamA.close();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    try {
                        bVarA.close();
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
                bVarA.close();
            } catch (Throwable th5) {
                th = th5;
                try {
                    aw.b(th, "sui", "rdS");
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Throwable th6) {
                            th6.printStackTrace();
                        }
                    }
                    if (bVarA != null) {
                        try {
                            bVarA.close();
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
            bVarA = null;
        }
    }
}