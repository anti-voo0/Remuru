package com.airbnb.lottie.model.content;

/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f70458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.h f70459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.d f70460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f70461d;

    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public h(a aVar, com.airbnb.lottie.model.animatable.h hVar, com.airbnb.lottie.model.animatable.d dVar, boolean z10) {
        this.f70458a = aVar;
        this.f70459b = hVar;
        this.f70460c = dVar;
        this.f70461d = z10;
    }

    public a a() {
        return this.f70458a;
    }

    public com.airbnb.lottie.model.animatable.h b() {
        return this.f70459b;
    }

    public com.airbnb.lottie.model.animatable.d c() {
        return this.f70460c;
    }

    public boolean d() {
        return this.f70461d;
    }
}