package com.airbnb.lottie.model.content;

import com.airbnb.lottie.animation.content.v;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class s implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f70517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f70521f;

    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a b(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown trim path type ", i10));
        }
    }

    public s(String str, a aVar, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.b bVar2, com.airbnb.lottie.model.animatable.b bVar3, boolean z10) {
        this.f70516a = str;
        this.f70517b = aVar;
        this.f70518c = bVar;
        this.f70519d = bVar2;
        this.f70520e = bVar3;
        this.f70521f = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new v(bVar, this);
    }

    public com.airbnb.lottie.model.animatable.b b() {
        return this.f70519d;
    }

    public String c() {
        return this.f70516a;
    }

    public com.airbnb.lottie.model.animatable.b d() {
        return this.f70520e;
    }

    public com.airbnb.lottie.model.animatable.b e() {
        return this.f70518c;
    }

    public a f() {
        return this.f70517b;
    }

    public boolean g() {
        return this.f70521f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f70518c + ", end: " + this.f70519d + ", offset: " + this.f70520e + "}";
    }
}