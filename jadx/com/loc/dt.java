package com.loc;

/* JADX INFO: compiled from: TWifi.java */
/* JADX INFO: loaded from: classes5.dex */
public final class dt extends gg {
    private static int a(gf gfVar) {
        return gfVar.b();
    }

    private static void b(gf gfVar, int i10) {
        gfVar.b(0, i10);
    }

    public static int a(gf gfVar, int i10) {
        gfVar.b(1);
        b(gfVar, i10);
        return a(gfVar);
    }

    public static int a(gf gfVar, int[] iArr) {
        gfVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            gfVar.a(iArr[length]);
        }
        return gfVar.a();
    }
}