package com.airbnb.lottie.model.content;

import android.graphics.Path;
import androidx.annotation.q0;
import androidx.camera.core.impl.r3;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: classes3.dex */
public class o implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f70491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f70492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.a f70494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.model.animatable.d f70495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f70496f;

    public o(String str, boolean z10, Path.FillType fillType, @q0 com.airbnb.lottie.model.animatable.a aVar, @q0 com.airbnb.lottie.model.animatable.d dVar, boolean z11) {
        this.f70493c = str;
        this.f70491a = z10;
        this.f70492b = fillType;
        this.f70494d = aVar;
        this.f70495e = dVar;
        this.f70496f = z11;
    }

    @Override // com.airbnb.lottie.model.content.c
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.g(w0Var, bVar, this);
    }

    @q0
    public com.airbnb.lottie.model.animatable.a b() {
        return this.f70494d;
    }

    public Path.FillType c() {
        return this.f70492b;
    }

    public String d() {
        return this.f70493c;
    }

    @q0
    public com.airbnb.lottie.model.animatable.d e() {
        return this.f70495e;
    }

    public boolean f() {
        return this.f70496f;
    }

    public String toString() {
        return r3.a(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f70491a, '}');
    }
}