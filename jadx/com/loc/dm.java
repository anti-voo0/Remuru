package com.loc;

/* JADX INFO: compiled from: TData.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dm extends gg {
    private static int a(gf gfVar) {
        return gfVar.b();
    }

    public static int a(gf gfVar, byte b10, int i10) {
        gfVar.b(2);
        a(gfVar, i10);
        a(gfVar, b10);
        return a(gfVar);
    }

    public static int a(gf gfVar, byte[] bArr) {
        gfVar.a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            gfVar.a(bArr[length]);
        }
        return gfVar.a();
    }

    private static void a(gf gfVar, byte b10) {
        gfVar.a(0, b10);
    }

    private static void a(gf gfVar, int i10) {
        gfVar.b(1, i10);
    }
}