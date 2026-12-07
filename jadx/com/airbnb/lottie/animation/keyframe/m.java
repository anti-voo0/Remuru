package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.content.t;
import java.util.List;

/* JADX INFO: compiled from: ShapeKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class m extends a<com.airbnb.lottie.model.content.n, Path> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.airbnb.lottie.model.content.n f69937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f69938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<t> f69939k;

    public m(List<com.airbnb.lottie.value.a<com.airbnb.lottie.model.content.n>> list) {
        super(list);
        this.f69937i = new com.airbnb.lottie.model.content.n();
        this.f69938j = new Path();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Path i(com.airbnb.lottie.value.a<com.airbnb.lottie.model.content.n> aVar, float f10) {
        this.f69937i.c(aVar.f70816b, aVar.f70817c, f10);
        com.airbnb.lottie.model.content.n nVarF = this.f69937i;
        List<t> list = this.f69939k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                nVarF = this.f69939k.get(size).f(nVarF);
            }
        }
        com.airbnb.lottie.utils.i.i(nVarF, this.f69938j);
        return this.f69938j;
    }

    public void q(@q0 List<t> list) {
        this.f69939k = list;
    }
}