package com.bumptech.glide.request.target;

import androidx.annotation.o0;

/* JADX INFO: compiled from: SimpleTarget.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class n<Z> extends b<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f76074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76075b;

    public n() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.p
    public final void getSize(@o0 o oVar) {
        if (com.bumptech.glide.util.m.v(this.f76074a, this.f76075b)) {
            oVar.e(this.f76074a, this.f76075b);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ");
        sb2.append(this.f76074a);
        sb2.append(" and height: ");
        throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, this.f76075b, ", either provide dimensions in the constructor or call override()"));
    }

    @Override // com.bumptech.glide.request.target.p
    public void removeCallback(@o0 o oVar) {
    }

    public n(int i10, int i11) {
        this.f76074a = i10;
        this.f76075b = i11;
    }
}