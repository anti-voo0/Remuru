package com.loc;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: StatisticsHeaderDataStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ci extends ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f91869a = 13;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f91870b = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f91871e;

    public ci(Context context, ck ckVar) {
        super(ckVar);
        this.f91871e = context;
    }

    private static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                y.a(byteArrayOutputStream, "1.2." + f91869a + "." + f91870b);
                y.a(byteArrayOutputStream, "Android");
                y.a(byteArrayOutputStream, p.k());
                y.a(byteArrayOutputStream, p.h());
                y.a(byteArrayOutputStream, p.f(context));
                y.a(byteArrayOutputStream, Build.MANUFACTURER);
                y.a(byteArrayOutputStream, Build.MODEL);
                y.a(byteArrayOutputStream, Build.DEVICE);
                y.a(byteArrayOutputStream, p.n());
                y.a(byteArrayOutputStream, m.c(context));
                y.a(byteArrayOutputStream, m.d(context));
                y.a(byteArrayOutputStream, m.f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                aw.b(th2, "sm", "gh");
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                throw th3;
            }
        }
        return byteArray;
    }

    @Override // com.loc.ck
    protected final byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.f91871e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }
}