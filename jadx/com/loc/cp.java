package com.loc;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: TimeUpdateStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class cp extends cq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f91883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f91884b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f91885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f91886e;

    public cp(Context context, int i10, String str, cq cqVar) {
        super(cqVar);
        this.f91883a = i10;
        this.f91885d = str;
        this.f91886e = context;
    }

    @Override // com.loc.cq
    public final void a(boolean z10) {
        super.a(z10);
        if (z10) {
            String str = this.f91885d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f91884b = jCurrentTimeMillis;
            au.a(this.f91886e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    @Override // com.loc.cq
    protected final boolean a() {
        if (this.f91884b == 0) {
            String strA = au.a(this.f91886e, this.f91885d);
            this.f91884b = TextUtils.isEmpty(strA) ? 0L : Long.parseLong(strA);
        }
        return System.currentTimeMillis() - this.f91884b >= ((long) this.f91883a);
    }
}