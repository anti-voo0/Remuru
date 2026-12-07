package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: MobileUpdateStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class u2 extends x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f71479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f71480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f71482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f71483g;

    public u2(Context context, boolean z10, int i10, int i11, String str, int i12) {
        this.f71479c = context;
        this.f71480d = z10;
        this.f71481e = i10;
        this.f71482f = i11;
        this.f71478b = str;
        this.f71483g = i12;
    }

    @Override // com.amap.api.col.s.x2
    public final void a(int i10) {
        if (o0.R(this.f71479c) == 1) {
            return;
        }
        String strC = u0.c(System.currentTimeMillis(), "yyyyMMdd");
        String strA = g1.a(this.f71479c, this.f71478b);
        if (!TextUtils.isEmpty(strA)) {
            String[] strArrSplit = strA.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                g1.g(this.f71479c, this.f71478b);
            } else if (strC.equals(strArrSplit[0])) {
                i10 += Integer.parseInt(strArrSplit[1]);
            }
        }
        g1.d(this.f71479c, this.f71478b, strC + "|" + i10);
    }

    @Override // com.amap.api.col.s.x2
    protected final boolean c() {
        if (o0.R(this.f71479c) == 1) {
            return true;
        }
        if (!this.f71480d) {
            return false;
        }
        String strA = g1.a(this.f71479c, this.f71478b);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !u0.c(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f71482f;
        }
        g1.g(this.f71479c, this.f71478b);
        return true;
    }

    @Override // com.amap.api.col.s.x2
    public final int d() {
        int i10;
        if ((o0.R(this.f71479c) == 1 || (i10 = this.f71481e) <= 0) && ((i10 = this.f71483g) <= 0 || i10 >= Integer.MAX_VALUE)) {
            i10 = Integer.MAX_VALUE;
        }
        x2 x2Var = this.f71557a;
        return x2Var != null ? Math.max(i10, x2Var.d()) : i10;
    }
}