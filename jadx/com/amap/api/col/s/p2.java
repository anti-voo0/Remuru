package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: StatisticsHeaderDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p2 extends r2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f71382d = 13;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f71383e = 6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f71384c;

    public p2(Context context, r2 r2Var) {
        super(r2Var);
        this.f71384c = context;
    }

    private static byte[] d(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                u0.l(byteArrayOutputStream, "1.2." + f71382d + "." + f71383e);
                u0.l(byteArrayOutputStream, "Android");
                u0.l(byteArrayOutputStream, o0.V(context));
                u0.l(byteArrayOutputStream, o0.O(context));
                u0.l(byteArrayOutputStream, o0.J(context));
                u0.l(byteArrayOutputStream, Build.MANUFACTURER);
                u0.l(byteArrayOutputStream, Build.MODEL);
                u0.l(byteArrayOutputStream, Build.DEVICE);
                u0.l(byteArrayOutputStream, o0.X(context));
                u0.l(byteArrayOutputStream, k0.f(context));
                u0.l(byteArrayOutputStream, k0.g(context));
                u0.l(byteArrayOutputStream, k0.i(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            try {
                i1.o(th2, "sm", "gh");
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

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) {
        byte[] bArrD = d(this.f71384c);
        byte[] bArr2 = new byte[bArrD.length + bArr.length];
        System.arraycopy(bArrD, 0, bArr2, 0, bArrD.length);
        System.arraycopy(bArr, 0, bArr2, bArrD.length, bArr.length);
        return bArr2;
    }
}