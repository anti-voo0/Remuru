package com.airbnb.lottie.parser;

import java.io.IOException;

/* JADX INFO: compiled from: FloatParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements n0<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f70654a = new l();

    private l() {
    }

    @Override // com.airbnb.lottie.parser.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        return Float.valueOf(s.g(cVar) * f10);
    }
}