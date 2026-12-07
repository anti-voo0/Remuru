package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: TimeUpdateStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class w2 extends x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f71522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f71523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f71525e;

    public w2(Context context, int i10, String str, x2 x2Var) {
        super(x2Var);
        this.f71522b = i10;
        this.f71524d = str;
        this.f71525e = context;
    }

    @Override // com.amap.api.col.s.x2
    public final void b(boolean z10) {
        super.b(z10);
        if (z10) {
            String str = this.f71524d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f71523c = jCurrentTimeMillis;
            g1.d(this.f71525e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // com.amap.api.col.s.x2
    protected final boolean c() {
        if (this.f71523c == 0) {
            String strA = g1.a(this.f71525e, this.f71524d);
            this.f71523c = TextUtils.isEmpty(strA) ? 0L : Long.parseLong(strA);
        }
        return System.currentTimeMillis() - this.f71523c >= ((long) this.f71522b);
    }
}