package org.apache.tools.zip;

import androidx.camera.camera2.internal.y4;
import java.util.Hashtable;
import java.util.Vector;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: ExtraFieldUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Hashtable f116349a = new Hashtable();

    static {
        e(a.class);
        e(c.class);
    }

    public static g a(k kVar) throws IllegalAccessException, InstantiationException {
        Class cls = (Class) f116349a.get(kVar);
        if (cls != null) {
            return (g) cls.newInstance();
        }
        e eVar = new e();
        eVar.h(kVar);
        return eVar;
    }

    public static byte[] b(g[] gVarArr) {
        int length = gVarArr.length * 4;
        for (g gVar : gVarArr) {
            length += gVar.e().b();
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < gVarArr.length; i10++) {
            System.arraycopy(gVarArr[i10].c().a(), 0, bArr, length2, 2);
            System.arraycopy(gVarArr[i10].e().a(), 0, bArr, length2 + 2, 2);
            byte[] bArrA = gVarArr[i10].a();
            System.arraycopy(bArrA, 0, bArr, length2 + 4, bArrA.length);
            length2 += bArrA.length + 4;
        }
        return bArr;
    }

    public static byte[] c(g[] gVarArr) {
        int length = gVarArr.length * 4;
        for (g gVar : gVarArr) {
            length += gVar.b().b();
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < gVarArr.length; i10++) {
            System.arraycopy(gVarArr[i10].c().a(), 0, bArr, length2, 2);
            System.arraycopy(gVarArr[i10].b().a(), 0, bArr, length2 + 2, 2);
            byte[] bArrD = gVarArr[i10].d();
            System.arraycopy(bArrD, 0, bArr, length2 + 4, bArrD.length);
            length2 += bArrD.length + 4;
        }
        return bArr;
    }

    public static g[] d(byte[] bArr) throws ZipException {
        Vector vector = new Vector();
        int i10 = 0;
        while (i10 <= bArr.length - 4) {
            k kVar = new k(bArr, i10);
            int iB = new k(bArr, i10 + 2).b();
            int i11 = i10 + 4;
            if (i11 + iB > bArr.length) {
                throw new ZipException(y4.a("data starting at ", i10, " is in unknown format"));
            }
            try {
                g gVarA = a(kVar);
                gVarA.f(bArr, i11, iB);
                vector.addElement(gVarA);
                i10 += iB + 4;
            } catch (IllegalAccessException e10) {
                throw new ZipException(e10.getMessage());
            } catch (InstantiationException e11) {
                throw new ZipException(e11.getMessage());
            }
        }
        if (i10 != bArr.length) {
            throw new ZipException(y4.a("data starting at ", i10, " is in unknown format"));
        }
        g[] gVarArr = new g[vector.size()];
        vector.copyInto(gVarArr);
        return gVarArr;
    }

    public static void e(Class cls) {
        try {
            f116349a.put(((g) cls.newInstance()).c(), cls);
        } catch (ClassCastException unused) {
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException unused3) {
            throw new RuntimeException(cls + " is not a concrete class");
        }
    }
}