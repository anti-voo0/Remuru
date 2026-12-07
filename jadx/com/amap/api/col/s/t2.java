package com.amap.api.col.s;

import java.io.File;

/* JADX INFO: compiled from: FileNumUpdateStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t2 extends x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71467c;

    public t2(String str, x2 x2Var) {
        super(x2Var);
        this.f71466b = 30;
        this.f71467c = str;
    }

    private static int f(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            i1.o(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.amap.api.col.s.x2
    protected final boolean c() {
        return f(this.f71467c) >= this.f71466b;
    }
}