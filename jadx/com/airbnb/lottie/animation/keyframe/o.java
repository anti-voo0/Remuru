package com.airbnb.lottie.animation.keyframe;

import java.util.List;

/* JADX INFO: compiled from: TextKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends g<com.airbnb.lottie.model.b> {

    /* JADX INFO: compiled from: TextKeyframeAnimation.java */
    class a extends com.airbnb.lottie.value.j<com.airbnb.lottie.model.b> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.b f69946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.j f69947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.model.b f69948f;

        a(com.airbnb.lottie.value.b bVar, com.airbnb.lottie.value.j jVar, com.airbnb.lottie.model.b bVar2) {
            this.f69946d = bVar;
            this.f69947e = jVar;
            this.f69948f = bVar2;
        }

        @Override // com.airbnb.lottie.value.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.airbnb.lottie.model.b a(com.airbnb.lottie.value.b<com.airbnb.lottie.model.b> bVar) {
            this.f69946d.h(bVar.f(), bVar.a(), bVar.g().f70409a, bVar.b().f70409a, bVar.d(), bVar.c(), bVar.e());
            String str = (String) this.f69947e.a(this.f69946d);
            com.airbnb.lottie.model.b bVarB = bVar.c() == 1.0f ? bVar.b() : bVar.g();
            this.f69948f.a(str, bVarB.f70410b, bVarB.f70411c, bVarB.f70412d, bVarB.f70413e, bVarB.f70414f, bVarB.f70415g, bVarB.f70416h, bVarB.f70417i, bVarB.f70418j, bVarB.f70419k, bVarB.f70420l, bVarB.f70421m);
            return this.f69948f;
        }
    }

    public o(List<com.airbnb.lottie.value.a<com.airbnb.lottie.model.b>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.model.b i(com.airbnb.lottie.value.a<com.airbnb.lottie.model.b> aVar, float f10) {
        com.airbnb.lottie.model.b bVar;
        com.airbnb.lottie.value.j jVar = this.f69905e;
        if (jVar == null) {
            return (f10 != 1.0f || (bVar = aVar.f70817c) == null) ? aVar.f70816b : bVar;
        }
        float f11 = aVar.f70821g;
        Float f12 = aVar.f70822h;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        com.airbnb.lottie.model.b bVar2 = aVar.f70816b;
        com.airbnb.lottie.model.b bVar3 = aVar.f70817c;
        return (com.airbnb.lottie.model.b) jVar.b(f11, fFloatValue, bVar2, bVar3 == null ? bVar2 : bVar3, f10, d(), f());
    }

    public void q(com.airbnb.lottie.value.j<String> jVar) {
        super.n(new a(new com.airbnb.lottie.value.b(), jVar, new com.airbnb.lottie.model.b()));
    }
}