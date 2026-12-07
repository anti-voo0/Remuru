package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: compiled from: ScaleKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends g<com.airbnb.lottie.value.k> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.value.k f69936i;

    public l(List<com.airbnb.lottie.value.a<com.airbnb.lottie.value.k>> list) {
        super(list);
        this.f69936i = new com.airbnb.lottie.value.k();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.value.k i(com.airbnb.lottie.value.a<com.airbnb.lottie.value.k> aVar, float f10) {
        com.airbnb.lottie.value.k kVar;
        float f11;
        com.airbnb.lottie.value.k kVar2 = aVar.f70816b;
        if (kVar2 == null || (kVar = aVar.f70817c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.airbnb.lottie.value.k kVar3 = kVar2;
        com.airbnb.lottie.value.k kVar4 = kVar;
        com.airbnb.lottie.value.j jVar = this.f69905e;
        if (jVar != null) {
            f11 = f10;
            com.airbnb.lottie.value.k kVar5 = (com.airbnb.lottie.value.k) jVar.b(aVar.f70821g, aVar.f70822h.floatValue(), kVar3, kVar4, f11, e(), f());
            if (kVar5 != null) {
                return kVar5;
            }
        } else {
            f11 = f10;
        }
        this.f69936i.d(com.airbnb.lottie.utils.i.k(kVar3.b(), kVar4.b(), f11), com.airbnb.lottie.utils.i.k(kVar3.c(), kVar4.c(), f11));
        return this.f69936i;
    }
}