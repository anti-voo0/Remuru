package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.security.PublicKey;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: compiled from: ClientInfo.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f71284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f71285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f71286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f71287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f71288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f71289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f71290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f71291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f71292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f71293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f71294k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f71295l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        String f71296m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f71297n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f71298o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f71299p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f71300q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        String f71301r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        String f71302s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        String f71303t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        String f71304u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        String f71305v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f71306w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f71307x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f71308y;

        private a() {
        }

        a(byte b10) {
        }
    }

    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = k0.c() ? "1" : "0";
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            f1.e(th, "CI", "TS");
            return null;
        }
    }

    public static String b(Context context) {
        try {
            return p0.f(f(g(context, false)));
        } catch (Throwable th) {
            f1.e(th, "CI", "gCXi");
            return null;
        }
    }

    public static String c(Context context, String str, String str2) {
        try {
            return s0.a(k0.h(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            f1.e(th, "CI", "Sco");
            return null;
        }
    }

    private static void d(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            u0.k(byteArrayOutputStream, (byte) 0, new byte[0]);
        } else {
            u0.k(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, u0.p(str));
        }
    }

    public static byte[] e(Context context, boolean z10) {
        try {
            return f(g(context, z10));
        } catch (Throwable th) {
            f1.e(th, "CI", "gz");
            return null;
        }
    }

    private static byte[] f(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArrC;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
        }
        try {
            d(byteArrayOutputStream, aVar.f71284a);
            d(byteArrayOutputStream, aVar.f71285b);
            d(byteArrayOutputStream, aVar.f71286c);
            d(byteArrayOutputStream, aVar.f71287d);
            d(byteArrayOutputStream, aVar.f71288e);
            d(byteArrayOutputStream, aVar.f71289f);
            d(byteArrayOutputStream, aVar.f71290g);
            d(byteArrayOutputStream, aVar.f71291h);
            d(byteArrayOutputStream, aVar.f71292i);
            d(byteArrayOutputStream, aVar.f71293j);
            d(byteArrayOutputStream, aVar.f71294k);
            d(byteArrayOutputStream, aVar.f71295l);
            d(byteArrayOutputStream, aVar.f71296m);
            d(byteArrayOutputStream, aVar.f71297n);
            d(byteArrayOutputStream, aVar.f71298o);
            d(byteArrayOutputStream, aVar.f71299p);
            d(byteArrayOutputStream, aVar.f71300q);
            d(byteArrayOutputStream, aVar.f71301r);
            d(byteArrayOutputStream, aVar.f71302s);
            d(byteArrayOutputStream, aVar.f71303t);
            d(byteArrayOutputStream, aVar.f71304u);
            d(byteArrayOutputStream, aVar.f71305v);
            d(byteArrayOutputStream, aVar.f71306w);
            d(byteArrayOutputStream, aVar.f71307x);
            d(byteArrayOutputStream, aVar.f71308y);
            byte[] bArrT = u0.t(byteArrayOutputStream.toByteArray());
            PublicKey publicKeyX = u0.x();
            if (bArrT.length > 117) {
                byte[] bArr = new byte[org.objectweb.asm.w.f117655d2];
                System.arraycopy(bArrT, 0, bArr, 0, org.objectweb.asm.w.f117655d2);
                byte[] bArrC2 = p0.c(bArr, publicKeyX);
                bArrC = new byte[bArrT.length + 11];
                System.arraycopy(bArrC2, 0, bArrC, 0, 128);
                System.arraycopy(bArrT, org.objectweb.asm.w.f117655d2, bArrC, 128, bArrT.length - org.objectweb.asm.w.f117655d2);
            } else {
                bArrC = p0.c(bArrT, publicKeyX);
            }
            try {
                byteArrayOutputStream.close();
                return bArrC;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return bArrC;
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                f1.e(th, "CI", "gzx");
                return null;
            } finally {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
            }
        }
    }

    private static a g(Context context, boolean z10) {
        a aVar = new a();
        aVar.f71284a = o0.V(context);
        aVar.f71285b = o0.O(context);
        String strJ = o0.J(context);
        if (strJ == null) {
            strJ = "";
        }
        aVar.f71286c = strJ;
        aVar.f71287d = k0.f(context);
        aVar.f71288e = Build.MODEL;
        aVar.f71289f = Build.MANUFACTURER;
        aVar.f71290g = Build.DEVICE;
        aVar.f71291h = k0.d(context);
        aVar.f71292i = k0.g(context);
        aVar.f71293j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f71294k = o0.X(context);
        aVar.f71295l = o0.S(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o0.R(context));
        aVar.f71296m = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(o0.Q(context));
        aVar.f71297n = sb3.toString();
        aVar.f71298o = o0.Z(context);
        aVar.f71299p = o0.P(context);
        aVar.f71300q = o0.N(context);
        aVar.f71301r = o0.M(context);
        String[] strArr = {"", ""};
        aVar.f71302s = strArr[0];
        aVar.f71303t = strArr[1];
        aVar.f71306w = o0.o();
        String strP = o0.p(context);
        if (TextUtils.isEmpty(strP)) {
            aVar.f71307x = "";
        } else {
            aVar.f71307x = strP;
        }
        aVar.f71308y = "aid=" + o0.L(context);
        if ((z10 && e1.f71012e) || e1.f71013f) {
            String strI = o0.I(context);
            if (!TextUtils.isEmpty(strI)) {
                aVar.f71308y = androidx.fragment.app.v0.a(new StringBuilder(), aVar.f71308y, "|oaid=", strI);
            }
        }
        String strR = o0.r(context, ",");
        if (!TextUtils.isEmpty(strR)) {
            aVar.f71308y = androidx.fragment.app.v0.a(new StringBuilder(), aVar.f71308y, "|multiImeis=", strR);
        }
        String strW = o0.W(context);
        if (!TextUtils.isEmpty(strW)) {
            aVar.f71308y = androidx.fragment.app.v0.a(new StringBuilder(), aVar.f71308y, "|meid=", strW);
        }
        aVar.f71308y += "|serial=" + o0.K(context);
        String strW2 = o0.w();
        if (!TextUtils.isEmpty(strW2)) {
            aVar.f71308y = androidx.fragment.app.v0.a(new StringBuilder(), aVar.f71308y, "|adiuExtras=", strW2);
        }
        aVar.f71308y += "|storage=" + o0.E() + "|ram=" + o0.Y(context) + "|arch=" + o0.F();
        return aVar;
    }
}