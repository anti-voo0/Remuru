package com.loc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.v0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: compiled from: ClientInfo.java */
    private static class a {
        String A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f92707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f92708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f92709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f92710d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f92711e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f92712f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f92713g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f92714h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f92715i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        String f92716j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f92717k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f92718l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        String f92719m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f92720n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f92721o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f92722p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f92723q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        String f92724r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        String f92725s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        String f92726t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        String f92727u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        String f92728v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        String f92729w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f92730x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        String f92731y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f92732z;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = m.a() ? "1" : "0";
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            at.a(th, "CI", "TS");
            return null;
        }
    }

    private static a b(Context context, boolean z10, boolean z11) {
        a aVar = new a((byte) 0);
        aVar.f92707a = p.k();
        aVar.f92708b = p.h();
        String strF = p.f(context);
        if (strF == null) {
            strF = "";
        }
        aVar.f92709c = strF;
        aVar.f92710d = m.c(context);
        aVar.f92711e = Build.MODEL;
        aVar.f92712f = Build.MANUFACTURER;
        aVar.f92713g = Build.DEVICE;
        aVar.f92714h = m.b(context);
        aVar.f92715i = m.d(context);
        aVar.f92716j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f92717k = p.n();
        aVar.f92718l = p.m(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p.j(context));
        aVar.f92719m = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(p.i(context));
        aVar.f92720n = sb3.toString();
        aVar.f92721o = p.s(context);
        aVar.f92722p = p.h(context);
        aVar.f92723q = "";
        aVar.f92724r = "";
        if (z10) {
            aVar.f92725s = "";
            aVar.f92726t = "";
        } else {
            String[] strArrI = p.i();
            aVar.f92725s = strArrI[0];
            aVar.f92726t = strArrI[1];
        }
        aVar.f92729w = p.a();
        String strA = p.a(context);
        if (TextUtils.isEmpty(strA)) {
            aVar.f92730x = "";
        } else {
            aVar.f92730x = strA;
        }
        aVar.f92731y = "aid=" + p.g();
        if ((z11 && ah.f91521d) || ah.f91522e) {
            String strE = p.e(context);
            if (!TextUtils.isEmpty(strE)) {
                aVar.f92731y = v0.a(new StringBuilder(), aVar.f92731y, "|oaid=", strE);
            }
        }
        String strJ = p.j();
        if (!TextUtils.isEmpty(strJ)) {
            aVar.f92731y = v0.a(new StringBuilder(), aVar.f92731y, "|multiImeis=", strJ);
        }
        String strM = p.m();
        if (!TextUtils.isEmpty(strM)) {
            aVar.f92731y = v0.a(new StringBuilder(), aVar.f92731y, "|meid=", strM);
        }
        aVar.f92731y += "|serial=" + p.f();
        String strB = p.b();
        if (!TextUtils.isEmpty(strB)) {
            aVar.f92731y = v0.a(new StringBuilder(), aVar.f92731y, "|adiuExtras=", strB);
        }
        aVar.f92731y += "|storage=" + p.o() + "|ram=" + p.r(context) + "|arch=" + p.p();
        String strB2 = as.a().b();
        if (TextUtils.isEmpty(strB2)) {
            aVar.f92732z = "";
        } else {
            aVar.f92732z = strB2;
        }
        if (z10) {
            String strA2 = ad.a(context).a();
            if (!TextUtils.isEmpty(strA2)) {
                aVar.A = strA2;
            }
        }
        return aVar;
    }

    public static String a(Context context) {
        return b(context);
    }

    public static String a(Context context, String str, String str2) {
        try {
            return t.a(m.e(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            at.a(th, "CI", "Sco");
            return null;
        }
    }

    private static String a(a aVar) {
        return q.b(b(aVar));
    }

    private static void a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            y.a(byteArrayOutputStream, (byte) 0, new byte[0]);
        } else {
            y.a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, y.a(str));
        }
    }

    public static byte[] a(Context context, boolean z10, boolean z11) {
        try {
            return b(b(context, z10, z11));
        } catch (Throwable th) {
            at.a(th, "CI", "gz");
            return null;
        }
    }

    public static byte[] a(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        return q.a(bArr);
    }

    private static String b(Context context) {
        try {
            return a(b(context, false, false));
        } catch (Throwable th) {
            at.a(th, "CI", "gCXi");
            return null;
        }
    }

    private static byte[] b(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(byteArrayOutputStream, aVar.f92707a);
                a(byteArrayOutputStream, aVar.f92708b);
                a(byteArrayOutputStream, aVar.f92709c);
                a(byteArrayOutputStream, aVar.f92710d);
                a(byteArrayOutputStream, aVar.f92711e);
                a(byteArrayOutputStream, aVar.f92712f);
                a(byteArrayOutputStream, aVar.f92713g);
                a(byteArrayOutputStream, aVar.f92714h);
                a(byteArrayOutputStream, aVar.f92715i);
                a(byteArrayOutputStream, aVar.f92716j);
                a(byteArrayOutputStream, aVar.f92717k);
                a(byteArrayOutputStream, aVar.f92718l);
                a(byteArrayOutputStream, aVar.f92719m);
                a(byteArrayOutputStream, aVar.f92720n);
                a(byteArrayOutputStream, aVar.f92721o);
                a(byteArrayOutputStream, aVar.f92722p);
                a(byteArrayOutputStream, aVar.f92723q);
                a(byteArrayOutputStream, aVar.f92724r);
                a(byteArrayOutputStream, aVar.f92725s);
                a(byteArrayOutputStream, aVar.f92726t);
                a(byteArrayOutputStream, aVar.f92727u);
                a(byteArrayOutputStream, aVar.f92728v);
                a(byteArrayOutputStream, aVar.f92729w);
                a(byteArrayOutputStream, aVar.f92730x);
                a(byteArrayOutputStream, aVar.f92731y);
                a(byteArrayOutputStream, aVar.f92732z);
                a(byteArrayOutputStream, aVar.A);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                new String(byteArray);
                byte[] bArrB = b(y.b(byteArray));
                try {
                    byteArrayOutputStream.close();
                    return bArrB;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return bArrB;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    at.a(th, "CI", "gzx");
                    return null;
                } finally {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    private static byte[] b(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        PublicKey publicKeyD = y.d();
        if (bArr.length <= 117) {
            return q.a(bArr, publicKeyD);
        }
        byte[] bArr2 = new byte[org.objectweb.asm.w.f117655d2];
        System.arraycopy(bArr, 0, bArr2, 0, org.objectweb.asm.w.f117655d2);
        byte[] bArrA = q.a(bArr2, publicKeyD);
        byte[] bArr3 = new byte[bArr.length + 11];
        System.arraycopy(bArrA, 0, bArr3, 0, 128);
        System.arraycopy(bArr, org.objectweb.asm.w.f117655d2, bArr3, 128, bArr.length - org.objectweb.asm.w.f117655d2);
        return bArr3;
    }
}