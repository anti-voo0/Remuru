package com.loc;

import java.util.List;

/* JADX INFO: compiled from: UploadBufferBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class da extends cx {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static da f91957b = new da();

    private da() {
        super(5120);
    }

    private static String a(String str) {
        return str == null ? "" : str;
    }

    public static da b() {
        return f91957b;
    }

    public final byte[] c() {
        a();
        try {
            this.f91923a.c(ek.a(this.f91923a, ej.a(), this.f91923a.a(ej.f()), this.f91923a.a(ej.c()), (byte) ej.m(), this.f91923a.a(ej.i()), this.f91923a.a(ej.h()), this.f91923a.a(a(ej.g())), this.f91923a.a(a(ej.j())), ei.a(ej.n()), this.f91923a.a(ej.l()), this.f91923a.a(ej.k()), this.f91923a.a(ej.d()), this.f91923a.a(ej.e())));
            return this.f91923a.c();
        } catch (Exception e10) {
            el.a(e10);
            return null;
        }
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, List<? extends de> list) {
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size > 0 && bArr != null) {
                a();
                int iA = dh.a((gf) this.f91923a, bArr);
                int[] iArr = new int[size];
                for (int i10 = 0; i10 < size; i10++) {
                    de deVar = list.get(i10);
                    iArr[i10] = dm.a(this.f91923a, (byte) deVar.a(), dm.a(this.f91923a, deVar.b()));
                }
                this.f91923a.c(dh.a(this.f91923a, iA, bArr2 != null ? dh.b(this.f91923a, bArr2) : 0, dh.a(this.f91923a, iArr)));
                return this.f91923a.c();
            }
        } catch (Throwable th) {
            el.a(th);
        }
        return null;
    }
}