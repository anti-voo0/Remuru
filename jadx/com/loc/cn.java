package com.loc;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: MobileUpdateStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cn extends cq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f91877b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f91878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f91879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f91880f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f91876a = "iKey";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f91881g = 0;

    public cn(Context context, boolean z10, int i10, int i11, String str) {
        a(context, z10, i10, i11, str, 0);
    }

    @Override // com.loc.cq
    public final void a(int i10) {
        if (p.j(this.f91877b) == 1) {
            return;
        }
        String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = au.a(this.f91877b, this.f91876a);
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit == null || strArrSplit.length < 2) {
                au.b(this.f91877b, this.f91876a);
            } else if (strA.equals(strArrSplit[0])) {
                i10 += Integer.parseInt(strArrSplit[1]);
            }
        }
        au.a(this.f91877b, this.f91876a, strA + "|" + i10);
    }

    @Override // com.loc.cq
    public final int b() {
        int i10;
        if ((p.j(this.f91877b) == 1 || (i10 = this.f91879e) <= 0) && ((i10 = this.f91881g) <= 0 || i10 >= Integer.MAX_VALUE)) {
            i10 = Integer.MAX_VALUE;
        }
        cq cqVar = this.f91887c;
        return cqVar != null ? Math.max(i10, cqVar.b()) : i10;
    }

    public cn(Context context, boolean z10, int i10, int i11, String str, int i12) {
        a(context, z10, i10, i11, str, i12);
    }

    private void a(Context context, boolean z10, int i10, int i11, String str, int i12) {
        this.f91877b = context;
        this.f91878d = z10;
        this.f91879e = i10;
        this.f91880f = i11;
        this.f91876a = str;
        this.f91881g = i12;
    }

    @Override // com.loc.cq
    protected final boolean a() {
        if (p.j(this.f91877b) == 1) {
            return true;
        }
        if (!this.f91878d) {
            return false;
        }
        String strA = au.a(this.f91877b, this.f91876a);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            return !y.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f91880f;
        }
        au.b(this.f91877b, this.f91876a);
        return true;
    }
}