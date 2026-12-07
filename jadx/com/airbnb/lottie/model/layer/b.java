package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.q0;
import androidx.annotation.x;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.k;
import com.airbnb.lottie.model.content.h;
import com.airbnb.lottie.model.content.n;
import com.airbnb.lottie.model.layer.e;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BaseLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements com.airbnb.lottie.animation.content.e, a.b, com.airbnb.lottie.model.f {
    private static final int D = 2;
    private static final int E = 16;
    private static final int F = 1;
    private static final int G = 19;

    @q0
    private Paint A;
    float B;

    @q0
    BlurMaskFilter C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f70540a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f70541b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f70542c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f70543d = new com.airbnb.lottie.animation.a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f70544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f70545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f70546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f70547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f70548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f70549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f70550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f70551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final RectF f70552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f70553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final Matrix f70554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final w0 f70555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final e f70556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.h f70557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.d f70558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @q0
    private b f70559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private b f70560u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<b> f70561v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List<com.airbnb.lottie.animation.keyframe.a<?, ?>> f70562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final p f70563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f70564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f70565z;

    /* JADX INFO: compiled from: BaseLayer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f70567b;

        static {
            int[] iArr = new int[h.a.values().length];
            f70567b = iArr;
            try {
                iArr[h.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70567b[h.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70567b[h.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70567b[h.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f70566a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70566a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70566a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f70566a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f70566a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f70566a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f70566a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    b(w0 w0Var, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f70544e = new com.airbnb.lottie.animation.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f70545f = new com.airbnb.lottie.animation.a(1, mode2);
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a(1);
        this.f70546g = aVar;
        this.f70547h = new com.airbnb.lottie.animation.a(PorterDuff.Mode.CLEAR);
        this.f70548i = new RectF();
        this.f70549j = new RectF();
        this.f70550k = new RectF();
        this.f70551l = new RectF();
        this.f70552m = new RectF();
        this.f70554o = new Matrix();
        this.f70562w = new ArrayList();
        this.f70564y = true;
        this.B = 0.0f;
        this.f70555p = w0Var;
        this.f70556q = eVar;
        this.f70553n = eVar.i() + "#draw";
        if (eVar.h() == e.b.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        p pVarB = eVar.w().b();
        this.f70563x = pVarB;
        pVarB.b(this);
        if (eVar.g() != null && !eVar.g().isEmpty()) {
            com.airbnb.lottie.animation.keyframe.h hVar = new com.airbnb.lottie.animation.keyframe.h(eVar.g());
            this.f70557r = hVar;
            Iterator<com.airbnb.lottie.animation.keyframe.a<n, Path>> it = hVar.a().iterator();
            while (it.hasNext()) {
                it.next().a(this);
            }
            for (com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 : this.f70557r.c()) {
                i(aVar2);
                aVar2.a(this);
            }
        }
        M();
    }

    private void B(RectF rectF, Matrix matrix) {
        this.f70550k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (z()) {
            int size = this.f70557r.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                com.airbnb.lottie.model.content.h hVar = this.f70557r.b().get(i10);
                Path pathH = this.f70557r.a().get(i10).h();
                if (pathH != null) {
                    this.f70540a.set(pathH);
                    this.f70540a.transform(matrix);
                    int i11 = a.f70567b[hVar.a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && hVar.d()) {
                        return;
                    }
                    this.f70540a.computeBounds(this.f70552m, false);
                    if (i10 == 0) {
                        this.f70550k.set(this.f70552m);
                    } else {
                        RectF rectF2 = this.f70550k;
                        rectF2.set(Math.min(rectF2.left, this.f70552m.left), Math.min(this.f70550k.top, this.f70552m.top), Math.max(this.f70550k.right, this.f70552m.right), Math.max(this.f70550k.bottom, this.f70552m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f70550k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void C(RectF rectF, Matrix matrix) {
        if (A() && this.f70556q.h() != e.b.INVERT) {
            this.f70551l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f70559t.a(this.f70551l, matrix, true);
            if (rectF.intersect(this.f70551l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void D() {
        this.f70555p.invalidateSelf();
    }

    private void E(float f10) {
        this.f70555p.S().o().e(this.f70556q.i(), f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(boolean z10) {
        if (z10 != this.f70564y) {
            this.f70564y = z10;
            D();
        }
    }

    private void M() {
        if (this.f70556q.e().isEmpty()) {
            L(true);
            return;
        }
        com.airbnb.lottie.animation.keyframe.d dVar = new com.airbnb.lottie.animation.keyframe.d(this.f70556q.e());
        this.f70558s = dVar;
        dVar.l();
        this.f70558s.a(new a.b() { // from class: com.airbnb.lottie.model.layer.a
            @Override // com.airbnb.lottie.animation.keyframe.a.b
            public final void d() {
                b bVar = this.f70539a;
                bVar.L(bVar.f70558s.p() == 1.0f);
            }
        });
        L(this.f70558s.h().floatValue() == 1.0f);
        i(this.f70558s);
    }

    private void j(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        this.f70543d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f70540a, this.f70543d);
    }

    private void k(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        com.airbnb.lottie.utils.j.n(canvas, this.f70548i, this.f70544e);
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        this.f70543d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f70540a, this.f70543d);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        com.airbnb.lottie.utils.j.n(canvas, this.f70548i, this.f70543d);
        canvas.drawRect(this.f70548i, this.f70543d);
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        this.f70543d.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        canvas.drawPath(this.f70540a, this.f70545f);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        com.airbnb.lottie.utils.j.n(canvas, this.f70548i, this.f70544e);
        canvas.drawRect(this.f70548i, this.f70543d);
        this.f70545f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        canvas.drawPath(this.f70540a, this.f70545f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar, com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2) {
        com.airbnb.lottie.utils.j.n(canvas, this.f70548i, this.f70545f);
        canvas.drawRect(this.f70548i, this.f70543d);
        this.f70545f.setAlpha((int) (aVar2.h().intValue() * 2.55f));
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        canvas.drawPath(this.f70540a, this.f70545f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        com.airbnb.lottie.f.b("Layer#saveLayer");
        com.airbnb.lottie.utils.j.o(canvas, this.f70548i, this.f70544e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        com.airbnb.lottie.f.c("Layer#saveLayer");
        for (int i10 = 0; i10 < this.f70557r.b().size(); i10++) {
            com.airbnb.lottie.model.content.h hVar = this.f70557r.b().get(i10);
            com.airbnb.lottie.animation.keyframe.a<n, Path> aVar = this.f70557r.a().get(i10);
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 = this.f70557r.c().get(i10);
            int i11 = a.f70567b[hVar.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f70543d.setColor(-16777216);
                        this.f70543d.setAlpha(255);
                        canvas.drawRect(this.f70548i, this.f70543d);
                    }
                    if (hVar.d()) {
                        n(canvas, matrix, aVar, aVar2);
                    } else {
                        p(canvas, matrix, aVar);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (hVar.d()) {
                            l(canvas, matrix, aVar, aVar2);
                        } else {
                            j(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (hVar.d()) {
                    m(canvas, matrix, aVar, aVar2);
                } else {
                    k(canvas, matrix, aVar, aVar2);
                }
            } else if (q()) {
                this.f70543d.setAlpha(255);
                canvas.drawRect(this.f70548i, this.f70543d);
            }
        }
        com.airbnb.lottie.f.b("Layer#restoreLayer");
        canvas.restore();
        com.airbnb.lottie.f.c("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, com.airbnb.lottie.animation.keyframe.a<n, Path> aVar) {
        this.f70540a.set(aVar.h());
        this.f70540a.transform(matrix);
        canvas.drawPath(this.f70540a, this.f70545f);
    }

    private boolean q() {
        if (!this.f70557r.a().isEmpty()) {
            for (int i10 = 0; i10 < this.f70557r.b().size(); i10++) {
                if (this.f70557r.b().get(i10).a() == h.a.MASK_MODE_NONE) {
                }
            }
            return true;
        }
        return false;
    }

    private void r() {
        if (this.f70561v != null) {
            return;
        }
        if (this.f70560u == null) {
            this.f70561v = Collections.EMPTY_LIST;
            return;
        }
        this.f70561v = new ArrayList();
        for (b bVar = this.f70560u; bVar != null; bVar = bVar.f70560u) {
            this.f70561v.add(bVar);
        }
    }

    private void s(Canvas canvas) {
        com.airbnb.lottie.f.b("Layer#clearLayer");
        RectF rectF = this.f70548i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f70547h);
        com.airbnb.lottie.f.c("Layer#clearLayer");
    }

    @q0
    static b u(c cVar, e eVar, w0 w0Var, k kVar) {
        switch (a.f70566a[eVar.f().ordinal()]) {
            case 1:
                return new g(w0Var, eVar, cVar, kVar);
            case 2:
                return new c(w0Var, eVar, kVar.p(eVar.m()), kVar);
            case 3:
                return new h(w0Var, eVar);
            case 4:
                return new d(w0Var, eVar);
            case 5:
                return new f(w0Var, eVar);
            case 6:
                return new i(w0Var, eVar);
            default:
                com.airbnb.lottie.utils.d.e("Unknown layer type " + eVar.f());
                return null;
        }
    }

    boolean A() {
        return this.f70559t != null;
    }

    public void F(com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        this.f70562w.remove(aVar);
    }

    void G(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
    }

    void H(@q0 b bVar) {
        this.f70559t = bVar;
    }

    void I(boolean z10) {
        if (z10 && this.A == null) {
            this.A = new com.airbnb.lottie.animation.a();
        }
        this.f70565z = z10;
    }

    void J(@q0 b bVar) {
        this.f70560u = bVar;
    }

    void K(@x(from = 0.0d, to = 1.0d) float f10) {
        com.airbnb.lottie.f.b("BaseLayer#setProgress");
        com.airbnb.lottie.f.b("BaseLayer#setProgress.transform");
        this.f70563x.j(f10);
        com.airbnb.lottie.f.c("BaseLayer#setProgress.transform");
        if (this.f70557r != null) {
            com.airbnb.lottie.f.b("BaseLayer#setProgress.mask");
            for (int i10 = 0; i10 < this.f70557r.a().size(); i10++) {
                this.f70557r.a().get(i10).m(f10);
            }
            com.airbnb.lottie.f.c("BaseLayer#setProgress.mask");
        }
        if (this.f70558s != null) {
            com.airbnb.lottie.f.b("BaseLayer#setProgress.inout");
            this.f70558s.m(f10);
            com.airbnb.lottie.f.c("BaseLayer#setProgress.inout");
        }
        if (this.f70559t != null) {
            com.airbnb.lottie.f.b("BaseLayer#setProgress.matte");
            this.f70559t.K(f10);
            com.airbnb.lottie.f.c("BaseLayer#setProgress.matte");
        }
        com.airbnb.lottie.f.b("BaseLayer#setProgress.animations." + this.f70562w.size());
        for (int i11 = 0; i11 < this.f70562w.size(); i11++) {
            this.f70562w.get(i11).m(f10);
        }
        com.airbnb.lottie.f.c("BaseLayer#setProgress.animations." + this.f70562w.size());
        com.airbnb.lottie.f.c("BaseLayer#setProgress");
    }

    @Override // com.airbnb.lottie.animation.content.e
    @androidx.annotation.i
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        this.f70548i.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f70554o.set(matrix);
        if (z10) {
            List<b> list = this.f70561v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f70554o.preConcat(this.f70561v.get(size).f70563x.f());
                }
            } else {
                b bVar = this.f70560u;
                if (bVar != null) {
                    this.f70554o.preConcat(bVar.f70563x.f());
                }
            }
        }
        this.f70554o.preConcat(this.f70563x.f());
    }

    @Override // com.airbnb.lottie.animation.content.e
    public void c(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        Integer numH;
        com.airbnb.lottie.f.b(this.f70553n);
        if (!this.f70564y || this.f70556q.x()) {
            com.airbnb.lottie.f.c(this.f70553n);
            return;
        }
        r();
        com.airbnb.lottie.f.b("Layer#parentMatrix");
        this.f70541b.reset();
        this.f70541b.set(matrix);
        for (int size = this.f70561v.size() - 1; size >= 0; size--) {
            this.f70541b.preConcat(this.f70561v.get(size).f70563x.f());
        }
        com.airbnb.lottie.f.c("Layer#parentMatrix");
        com.airbnb.lottie.animation.keyframe.a<?, Integer> aVarH = this.f70563x.h();
        int iIntValue = (int) ((((i10 / 255.0f) * ((aVarH == null || (numH = aVarH.h()) == null) ? 100 : numH.intValue())) / 100.0f) * 255.0f);
        if (!A() && !z()) {
            this.f70541b.preConcat(this.f70563x.f());
            com.airbnb.lottie.f.b("Layer#drawLayer");
            t(canvas, this.f70541b, iIntValue);
            com.airbnb.lottie.f.c("Layer#drawLayer");
            E(com.airbnb.lottie.f.c(this.f70553n));
            return;
        }
        com.airbnb.lottie.f.b("Layer#computeBounds");
        a(this.f70548i, this.f70541b, false);
        C(this.f70548i, matrix);
        this.f70541b.preConcat(this.f70563x.f());
        B(this.f70548i, this.f70541b);
        this.f70549j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f70542c);
        if (!this.f70542c.isIdentity()) {
            Matrix matrix2 = this.f70542c;
            matrix2.invert(matrix2);
            this.f70542c.mapRect(this.f70549j);
        }
        if (!this.f70548i.intersect(this.f70549j)) {
            this.f70548i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        com.airbnb.lottie.f.c("Layer#computeBounds");
        if (this.f70548i.width() >= 1.0f && this.f70548i.height() >= 1.0f) {
            com.airbnb.lottie.f.b("Layer#saveLayer");
            this.f70543d.setAlpha(255);
            com.airbnb.lottie.utils.j.n(canvas, this.f70548i, this.f70543d);
            com.airbnb.lottie.f.c("Layer#saveLayer");
            s(canvas);
            com.airbnb.lottie.f.b("Layer#drawLayer");
            t(canvas, this.f70541b, iIntValue);
            com.airbnb.lottie.f.c("Layer#drawLayer");
            if (z()) {
                o(canvas, this.f70541b);
            }
            if (A()) {
                com.airbnb.lottie.f.b("Layer#drawMatte");
                com.airbnb.lottie.f.b("Layer#saveLayer");
                com.airbnb.lottie.utils.j.o(canvas, this.f70548i, this.f70546g, 19);
                com.airbnb.lottie.f.c("Layer#saveLayer");
                s(canvas);
                this.f70559t.c(canvas, matrix, iIntValue);
                com.airbnb.lottie.f.b("Layer#restoreLayer");
                canvas.restore();
                com.airbnb.lottie.f.c("Layer#restoreLayer");
                com.airbnb.lottie.f.c("Layer#drawMatte");
            }
            com.airbnb.lottie.f.b("Layer#restoreLayer");
            canvas.restore();
            com.airbnb.lottie.f.c("Layer#restoreLayer");
        }
        if (this.f70565z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f70548i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.f70548i, this.A);
        }
        E(com.airbnb.lottie.f.c(this.f70553n));
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        D();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<com.airbnb.lottie.animation.content.c> list, List<com.airbnb.lottie.animation.content.c> list2) {
    }

    @Override // com.airbnb.lottie.model.f
    @androidx.annotation.i
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        this.f70563x.c(t10, jVar);
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f70556q.i();
    }

    @Override // com.airbnb.lottie.model.f
    public void h(com.airbnb.lottie.model.e eVar, int i10, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2) {
        b bVar = this.f70559t;
        if (bVar != null) {
            com.airbnb.lottie.model.e eVarA = eVar2.a(bVar.getName());
            if (eVar.c(this.f70559t.getName(), i10)) {
                list.add(eVarA.j(this.f70559t));
            }
            if (eVar.i(getName(), i10)) {
                this.f70559t.G(eVar, eVar.e(this.f70559t.getName(), i10) + i10, list, eVarA);
            }
        }
        if (eVar.h(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.j(this));
                }
            }
            if (eVar.i(getName(), i10)) {
                G(eVar, eVar.e(getName(), i10) + i10, list, eVar2);
            }
        }
    }

    public void i(@q0 com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        if (aVar == null) {
            return;
        }
        this.f70562w.add(aVar);
    }

    abstract void t(Canvas canvas, Matrix matrix, int i10);

    @q0
    public com.airbnb.lottie.model.content.a v() {
        return this.f70556q.a();
    }

    public BlurMaskFilter w(float f10) {
        if (this.B == f10) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f10;
        return blurMaskFilter;
    }

    @q0
    public com.airbnb.lottie.parser.j x() {
        return this.f70556q.c();
    }

    e y() {
        return this.f70556q;
    }

    boolean z() {
        com.airbnb.lottie.animation.keyframe.h hVar = this.f70557r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }
}