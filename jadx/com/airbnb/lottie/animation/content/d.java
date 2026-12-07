package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ContentGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements e, n, a.b, com.airbnb.lottie.model.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f69766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f69767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f69768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f69769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f69770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f69771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f69772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<c> f69773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w0 f69774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private List<n> f69775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.p f69776k;

    public d(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.p pVar, com.airbnb.lottie.k kVar) {
        this(w0Var, bVar, pVar.c(), pVar.d(), b(w0Var, kVar, bVar, pVar.b()), i(pVar.b()));
    }

    private static List<c> b(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar, List<com.airbnb.lottie.model.content.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            c cVarA = list.get(i10).a(w0Var, kVar, bVar);
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return arrayList;
    }

    @q0
    static com.airbnb.lottie.model.animatable.l i(List<com.airbnb.lottie.model.content.c> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.airbnb.lottie.model.content.c cVar = list.get(i10);
            if (cVar instanceof com.airbnb.lottie.model.animatable.l) {
                return (com.airbnb.lottie.model.animatable.l) cVar;
            }
        }
        return null;
    }

    private boolean m() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f69773h.size(); i11++) {
            if ((this.f69773h.get(i11) instanceof e) && (i10 = i10 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f69768c.set(matrix);
        com.airbnb.lottie.animation.keyframe.p pVar = this.f69776k;
        if (pVar != null) {
            this.f69768c.preConcat(pVar.f());
        }
        this.f69770e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f69773h.size() - 1; size >= 0; size--) {
            c cVar = this.f69773h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).a(this.f69770e, this.f69768c, z10);
                rectF.union(this.f69770e);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f69772g) {
            return;
        }
        this.f69768c.set(matrix);
        com.airbnb.lottie.animation.keyframe.p pVar = this.f69776k;
        if (pVar != null) {
            this.f69768c.preConcat(pVar.f());
            i10 = (int) (((((this.f69776k.h() == null ? 100 : this.f69776k.h().h().intValue()) / 100.0f) * i10) / 255.0f) * 255.0f);
        }
        boolean z10 = this.f69774i.q0() && m() && i10 != 255;
        if (z10) {
            this.f69767b.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(this.f69767b, this.f69768c, true);
            this.f69766a.setAlpha(i10);
            com.airbnb.lottie.utils.j.n(canvas, this.f69767b, this.f69766a);
        }
        if (z10) {
            i10 = 255;
        }
        for (int size = this.f69773h.size() - 1; size >= 0; size--) {
            c cVar = this.f69773h.get(size);
            if (cVar instanceof e) {
                ((e) cVar).c(canvas, this.f69768c, i10);
            }
        }
        if (z10) {
            canvas.restore();
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69774i.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        ArrayList arrayList = new ArrayList(this.f69773h.size() + list.size());
        arrayList.addAll(list);
        for (int size = this.f69773h.size() - 1; size >= 0; size--) {
            c cVar = this.f69773h.get(size);
            cVar.e(arrayList, this.f69773h.subList(0, size));
            arrayList.add(cVar);
        }
    }

    @Override // com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        com.airbnb.lottie.animation.keyframe.p pVar = this.f69776k;
        if (pVar != null) {
            pVar.c(t10, jVar);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69771f;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        this.f69768c.reset();
        com.airbnb.lottie.animation.keyframe.p pVar = this.f69776k;
        if (pVar != null) {
            this.f69768c.set(pVar.f());
        }
        this.f69769d.reset();
        if (this.f69772g) {
            return this.f69769d;
        }
        for (int size = this.f69773h.size() - 1; size >= 0; size--) {
            c cVar = this.f69773h.get(size);
            if (cVar instanceof n) {
                this.f69769d.addPath(((n) cVar).getPath(), this.f69768c);
            }
        }
        return this.f69769d;
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        if (eVar.h(getName(), i10) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.j(this));
                }
            }
            if (eVar.i(getName(), i10)) {
                int iE = eVar.e(getName(), i10) + i10;
                for (int i11 = 0; i11 < this.f69773h.size(); i11++) {
                    c cVar = this.f69773h.get(i11);
                    if (cVar instanceof com.airbnb.lottie.model.f) {
                        ((com.airbnb.lottie.model.f) cVar).h(eVar, iE, list, eVar2);
                    }
                }
            }
        }
    }

    public List<c> j() {
        return this.f69773h;
    }

    List<n> k() {
        if (this.f69775j == null) {
            this.f69775j = new ArrayList();
            for (int i10 = 0; i10 < this.f69773h.size(); i10++) {
                c cVar = this.f69773h.get(i10);
                if (cVar instanceof n) {
                    this.f69775j.add((n) cVar);
                }
            }
        }
        return this.f69775j;
    }

    Matrix l() {
        com.airbnb.lottie.animation.keyframe.p pVar = this.f69776k;
        if (pVar != null) {
            return pVar.f();
        }
        this.f69768c.reset();
        return this.f69768c;
    }

    d(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, String str, boolean z10, List<c> list, @q0 com.airbnb.lottie.model.animatable.l lVar) {
        this.f69766a = new com.airbnb.lottie.animation.a();
        this.f69767b = new RectF();
        this.f69768c = new Matrix();
        this.f69769d = new Path();
        this.f69770e = new RectF();
        this.f69771f = str;
        this.f69774i = w0Var;
        this.f69772g = z10;
        this.f69773h = list;
        if (lVar != null) {
            com.airbnb.lottie.animation.keyframe.p pVarB = lVar.b();
            this.f69776k = pVarB;
            pVarB.a(bVar);
            this.f69776k.b(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            c cVar = list.get(size);
            if (cVar instanceof j) {
                arrayList.add((j) cVar);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((j) arrayList.get(size2)).b(list.listIterator(list.size()));
        }
    }
}