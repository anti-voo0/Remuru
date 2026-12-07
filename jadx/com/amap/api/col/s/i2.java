package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: StatisticsEntity.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71161e;

    public i2(Context context, String str, String str2, String str3) throws bh {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new bh("无效的参数 - IllegalArgumentException");
        }
        this.f71157a = context.getApplicationContext();
        this.f71159c = str;
        this.f71160d = str2;
        this.f71158b = str3;
    }

    public final void a(String str) throws bh {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new bh("无效的参数 - IllegalArgumentException");
        }
        this.f71161e = str;
    }

    public final byte[] b() {
        ByteArrayOutputStream byteArrayOutputStream;
        int iCurrentTimeMillis;
        byte[] bArrP;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            u0.l(byteArrayOutputStream, this.f71159c);
            u0.l(byteArrayOutputStream, this.f71160d);
            u0.l(byteArrayOutputStream, this.f71158b);
            u0.l(byteArrayOutputStream, String.valueOf(o0.R(this.f71157a)));
            try {
                iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            } catch (Throwable unused) {
                iCurrentTimeMillis = 0;
            }
            byteArrayOutputStream.write(new byte[]{(byte) ((iCurrentTimeMillis >> 24) & 255), (byte) ((iCurrentTimeMillis >> 16) & 255), (byte) ((iCurrentTimeMillis >> 8) & 255), (byte) (iCurrentTimeMillis & 255)});
            byte[] bArrO = (TextUtils.isEmpty(this.f71161e) || (bArrP = u0.p(this.f71161e)) == null) ? new byte[]{0, 0} : u0.o(bArrP.length);
            byteArrayOutputStream.write(bArrO);
            byteArrayOutputStream.write(u0.p(this.f71161e));
            byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            try {
                i1.o(th, "se", "tds");
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                return byteArray;
            } catch (Throwable th4) {
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                }
                throw th4;
            }
        }
        return byteArray;
    }
}