package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.model.content.s;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShapeContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class s implements n, a.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w0 f69884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.m f69885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private List<t> f69886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f69887g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f69881a = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f69888h = new b();

    public s(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.q qVar) {
        this.f69882b = qVar.b();
        this.f69883c = qVar.d();
        this.f69884d = w0Var;
        com.airbnb.lottie.animation.keyframe.m mVarA = qVar.c().a();
        this.f69885e = mVarA;
        bVar.i(mVarA);
        mVarA.a(this);
    }

    private void b() {
        this.f69887g = false;
        this.f69884d.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // com.airbnb.lottie.animation.content.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<c> list, List<c> list2) {
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVar = list.get(i10);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.j() == s.a.SIMULTANEOUSLY) {
                    this.f69888h.a(vVar);
                    vVar.b(this);
                } else if (cVar instanceof t) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((t) cVar);
                }
            }
        }
        this.f69885e.q(arrayList);
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69882b;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        if (this.f69887g) {
            return this.f69881a;
        }
        this.f69881a.reset();
        if (this.f69883c) {
            this.f69887g = true;
            return this.f69881a;
        }
        Path pathH = this.f69885e.h();
        if (pathH == null) {
            return this.f69881a;
        }
        this.f69881a.set(pathH);
        this.f69881a.setFillType(Path.FillType.EVEN_ODD);
        this.f69888h.b(this.f69881a);
        this.f69887g = true;
        return this.f69881a;
    }
}