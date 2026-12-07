package com.loc;

/* JADX INFO: compiled from: RootTUploadData.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dh extends gg {
    private static int a(gf gfVar) {
        return gfVar.b();
    }

    public static int b(gf gfVar, byte[] bArr) {
        gfVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            gfVar.a(bArr[length]);
        }
        return gfVar.a();
    }

    private static void c(gf gfVar, int i10) {
        gfVar.b(2, i10);
    }

    public static int a(gf gfVar, int i10, int i11, int i12) {
        gfVar.b(3);
        c(gfVar, i12);
        b(gfVar, i11);
        a(gfVar, i10);
        return a(gfVar);
    }

    private static void b(gf gfVar, int i10) {
        gfVar.b(1, i10);
    }

    public static int a(gf gfVar, byte[] bArr) {
        gfVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            gfVar.a(bArr[length]);
        }
        return gfVar.a();
    }

    public static int a(gf gfVar, int[] iArr) {
        gfVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            gfVar.a(iArr[length]);
        }
        return gfVar.a();
    }

    private static void a(gf gfVar, int i10) {
        gfVar.b(0, i10);
    }
}