package com.loc;

import java.io.File;

/* JADX INFO: compiled from: FileNumUpdateStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cm extends cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f91874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91875b;

    public cm(String str, cq cqVar) {
        super(cqVar);
        this.f91874a = 30;
        this.f91875b = str;
    }

    private static int a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            aw.b(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.loc.cq
    protected final boolean a() {
        return a(this.f91875b) >= this.f91874a;
    }
}