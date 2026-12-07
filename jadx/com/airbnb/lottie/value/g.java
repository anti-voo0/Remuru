package com.airbnb.lottie.value;

import androidx.annotation.o0;

/* JADX INFO: compiled from: LottieRelativeFloatValueCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends j<Float> {
    public g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Float e(b<Float> bVar) {
        T t10 = this.f70845c;
        if (t10 != 0) {
            return (Float) t10;
        }
        throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
    }

    @Override // com.airbnb.lottie.value.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Float a(b<Float> bVar) {
        return Float.valueOf(e(bVar).floatValue() + com.airbnb.lottie.utils.i.k(((Float) bVar.g()).floatValue(), ((Float) bVar.b()).floatValue(), bVar.c()));
    }

    public g(@o0 Float f10) {
        super(f10);
    }
}