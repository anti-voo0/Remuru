package com.airbnb.lottie.model.content;

import androidx.annotation.q0;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: Repeater.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.b f70483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.airbnb.lottie.model.animatable.l f70484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f70485e;

    public l(String str, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.b bVar2, com.airbnb.lottie.model.animatable.l lVar, boolean z10) {
        this.f70481a = str;
        this.f70482b = bVar;
        this.f70483c = bVar2;
        this.f70484d = lVar;
        this.f70485e = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    @q0
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.q(w0Var, bVar, this);
    }

    public com.airbnb.lottie.model.animatable.b b() {
        return this.f70482b;
    }

    public String c() {
        return this.f70481a;
    }

    public com.airbnb.lottie.model.animatable.b d() {
        return this.f70483c;
    }

    public com.airbnb.lottie.model.animatable.l e() {
        return this.f70484d;
    }

    public boolean f() {
        return this.f70485e;
    }
}