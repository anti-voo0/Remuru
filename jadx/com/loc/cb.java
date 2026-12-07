package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: StatisticsEntity.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f91844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f91846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f91847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f91848e;

    public cb(Context context, String str, String str2, String str3) throws l {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new l("无效的参数 - IllegalArgumentException");
        }
        this.f91844a = context.getApplicationContext();
        this.f91846c = str;
        this.f91847d = str2;
        this.f91845b = str3;
    }

    private byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrA = y.a(this.f91848e);
        return bArrA == null ? new byte[]{0, 0} : y.a(bArrA.length);
    }

    public final void a(String str) throws l {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new l("无效的参数 - IllegalArgumentException");
        }
        this.f91848e = str;
    }

    public final byte[] a() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    y.a(byteArrayOutputStream2, this.f91846c);
                    y.a(byteArrayOutputStream2, this.f91847d);
                    y.a(byteArrayOutputStream2, this.f91845b);
                    y.a(byteArrayOutputStream2, String.valueOf(p.j(this.f91844a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(b(this.f91848e));
                    byteArrayOutputStream2.write(y.a(this.f91848e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        aw.b(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return byteArray;
    }

    private static byte[] a(int i10) {
        return new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }
}