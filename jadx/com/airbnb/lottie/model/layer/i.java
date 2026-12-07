package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.q0;
import androidx.collection.i1;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.animation.keyframe.q;
import com.airbnb.lottie.b1;
import com.airbnb.lottie.k;
import com.airbnb.lottie.l1;
import com.airbnb.lottie.model.b;
import com.airbnb.lottie.model.content.p;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TextLayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.airbnb.lottie.model.layer.b {
    private final StringBuilder H;
    private final RectF I;
    private final Matrix J;
    private final Paint K;
    private final Paint L;
    private final Map<com.airbnb.lottie.model.d, List<com.airbnb.lottie.animation.content.d>> M;
    private final i1<String> N;
    private final List<d> O;
    private final o P;
    private final w0 Q;
    private final k R;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> S;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> T;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> U;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Integer, Integer> V;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> W;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> X;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> Y;

    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Float, Float> f70593a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.animation.keyframe.a<Typeface, Typeface> f70594b0;

    /* JADX INFO: compiled from: TextLayer.java */
    class a extends Paint {
        a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    class b extends Paint {
        b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: compiled from: TextLayer.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70597a;

        static {
            int[] iArr = new int[b.a.values().length];
            f70597a = iArr;
            try {
                iArr[b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70597a[b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70597a[b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    i(w0 w0Var, e eVar) {
        com.airbnb.lottie.model.animatable.b bVar;
        com.airbnb.lottie.model.animatable.b bVar2;
        com.airbnb.lottie.model.animatable.a aVar;
        com.airbnb.lottie.model.animatable.a aVar2;
        super(w0Var, eVar);
        this.H = new StringBuilder(2);
        this.I = new RectF();
        this.J = new Matrix();
        this.K = new a(1);
        this.L = new b(1);
        this.M = new HashMap();
        this.N = new i1<>();
        this.O = new ArrayList();
        this.Q = w0Var;
        this.R = eVar.b();
        o oVarA = eVar.s().a();
        this.P = oVarA;
        oVarA.a(this);
        i(oVarA);
        com.airbnb.lottie.model.animatable.k kVarT = eVar.t();
        if (kVarT != null && (aVar2 = kVarT.f70395a) != null) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA = aVar2.a();
            this.S = aVarA;
            aVarA.a(this);
            i(this.S);
        }
        if (kVarT != null && (aVar = kVarT.f70396b) != null) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVarA2 = aVar.a();
            this.U = aVarA2;
            aVarA2.a(this);
            i(this.U);
        }
        if (kVarT != null && (bVar2 = kVarT.f70397c) != null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA3 = bVar2.a();
            this.W = aVarA3;
            aVarA3.a(this);
            i(this.W);
        }
        if (kVarT == null || (bVar = kVarT.f70398d) == null) {
            return;
        }
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA4 = bVar.a();
        this.Y = aVarA4;
        aVarA4.a(this);
        i(this.Y);
    }

    private String N(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!b0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.N.d(j10)) {
            return (String) this.N.g(j10);
        }
        this.H.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.H.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.H.toString();
        this.N.m(j10, string);
        return string;
    }

    private void O(com.airbnb.lottie.model.b bVar, int i10) {
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar = this.T;
        if (aVar != null) {
            this.K.setColor(((Integer) aVar.h()).intValue());
        } else {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 = this.S;
            if (aVar2 != null) {
                this.K.setColor(((Integer) aVar2.h()).intValue());
            } else {
                this.K.setColor(bVar.f70416h);
            }
        }
        com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar3 = this.V;
        if (aVar3 != null) {
            this.L.setColor(((Integer) aVar3.h()).intValue());
        } else {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar4 = this.U;
            if (aVar4 != null) {
                this.L.setColor(((Integer) aVar4.h()).intValue());
            } else {
                this.L.setColor(bVar.f70417i);
            }
        }
        int iIntValue = ((((this.f70563x.h() == null ? 100 : ((Integer) this.f70563x.h().h()).intValue()) * 255) / 100) * i10) / 255;
        this.K.setAlpha(iIntValue);
        this.L.setAlpha(iIntValue);
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar5 = this.X;
        if (aVar5 != null) {
            this.L.setStrokeWidth(((Float) aVar5.h()).floatValue());
            return;
        }
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar6 = this.W;
        if (aVar6 != null) {
            this.L.setStrokeWidth(((Float) aVar6.h()).floatValue());
        } else {
            this.L.setStrokeWidth(com.airbnb.lottie.utils.j.e() * bVar.f70418j);
        }
    }

    private void P(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private void Q(com.airbnb.lottie.model.d dVar, float f10, com.airbnb.lottie.model.b bVar, Canvas canvas) {
        List<com.airbnb.lottie.animation.content.d> listY = Y(dVar);
        for (int i10 = 0; i10 < listY.size(); i10++) {
            Path path = listY.get(i10).getPath();
            path.computeBounds(this.I, false);
            this.J.reset();
            this.J.preTranslate(0.0f, com.airbnb.lottie.utils.j.e() * (-bVar.f70415g));
            this.J.preScale(f10, f10);
            path.transform(this.J);
            if (bVar.f70419k) {
                T(path, this.K, canvas);
                T(path, this.L, canvas);
            } else {
                T(path, this.L, canvas);
                T(path, this.K, canvas);
            }
        }
    }

    private void R(String str, com.airbnb.lottie.model.b bVar, Canvas canvas) {
        if (bVar.f70419k) {
            P(str, this.K, canvas);
            P(str, this.L, canvas);
        } else {
            P(str, this.L, canvas);
            P(str, this.K, canvas);
        }
    }

    private void S(String str, com.airbnb.lottie.model.b bVar, Canvas canvas, float f10) {
        int length = 0;
        while (length < str.length()) {
            String strN = N(str, length);
            length += strN.length();
            R(strN, bVar, canvas);
            canvas.translate(this.K.measureText(strN) + f10, 0.0f);
        }
    }

    private void T(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void U(String str, com.airbnb.lottie.model.b bVar, com.airbnb.lottie.model.c cVar, Canvas canvas, float f10, float f11, float f12) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            com.airbnb.lottie.model.d dVar = (com.airbnb.lottie.model.d) this.R.c().g(com.airbnb.lottie.model.d.c(str.charAt(i10), cVar.b(), cVar.d()));
            if (dVar != null) {
                Q(dVar, f11, bVar, canvas);
                canvas.translate((com.airbnb.lottie.utils.j.e() * ((float) dVar.b()) * f11) + f12, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void V(com.airbnb.lottie.model.b bVar, com.airbnb.lottie.model.c cVar, Canvas canvas) {
        float fFloatValue;
        int size;
        int i10;
        Typeface typefaceA0 = a0(cVar);
        if (typefaceA0 != null) {
            String strC = bVar.f70409a;
            l1 l1VarJ0 = this.Q.j0();
            if (l1VarJ0 != null) {
                strC = l1VarJ0.c(getName(), strC);
            }
            this.K.setTypeface(typefaceA0);
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar = this.f70593a0;
            float fFloatValue2 = aVar != null ? ((Float) aVar.h()).floatValue() : bVar.f70411c;
            this.K.setTextSize(com.airbnb.lottie.utils.j.e() * fFloatValue2);
            this.L.setTypeface(this.K.getTypeface());
            this.L.setTextSize(this.K.getTextSize());
            float f10 = bVar.f70413e / 10.0f;
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = this.Z;
            if (aVar2 != null) {
                fFloatValue = ((Float) aVar2.h()).floatValue();
            } else {
                com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar3 = this.Y;
                if (aVar3 != null) {
                    fFloatValue = ((Float) aVar3.h()).floatValue();
                }
                float fE = ((com.airbnb.lottie.utils.j.e() * f10) * fFloatValue2) / 100.0f;
                List<String> listZ = Z(strC);
                size = listZ.size();
                int i11 = -1;
                i10 = 0;
                while (i10 < size) {
                    String str = listZ.get(i10);
                    PointF pointF = bVar.f70421m;
                    com.airbnb.lottie.model.c cVar2 = cVar;
                    List<d> listD0 = d0(str, pointF == null ? 0.0f : pointF.x, cVar2, 0.0f, fE, false);
                    for (int i12 = 0; i12 < listD0.size(); i12++) {
                        d dVar = listD0.get(i12);
                        i11++;
                        canvas.save();
                        c0(canvas, bVar, i11, dVar.f70599b);
                        S(dVar.f70598a, bVar, canvas, fE);
                        canvas.restore();
                    }
                    i10++;
                    cVar = cVar2;
                }
            }
            f10 += fFloatValue;
            float fE2 = ((com.airbnb.lottie.utils.j.e() * f10) * fFloatValue2) / 100.0f;
            List<String> listZ2 = Z(strC);
            size = listZ2.size();
            int i112 = -1;
            i10 = 0;
            while (i10 < size) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void W(com.airbnb.lottie.model.b bVar, Matrix matrix, com.airbnb.lottie.model.c cVar, Canvas canvas) {
        float fFloatValue;
        int i10;
        i iVar = this;
        com.airbnb.lottie.model.b bVar2 = bVar;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar = iVar.f70593a0;
        float fFloatValue2 = (aVar != null ? ((Float) aVar.h()).floatValue() : bVar2.f70411c) / 100.0f;
        float fG = com.airbnb.lottie.utils.j.g(matrix);
        List<String> listZ = iVar.Z(bVar2.f70409a);
        int size = listZ.size();
        float f10 = bVar2.f70413e / 10.0f;
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar2 = iVar.Z;
        if (aVar2 == null) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar3 = iVar.Y;
            if (aVar3 != null) {
                fFloatValue = ((Float) aVar3.h()).floatValue();
            }
            float f11 = f10;
            int i11 = -1;
            i10 = 0;
            while (i10 < size) {
                String str = listZ.get(i10);
                PointF pointF = bVar2.f70421m;
                List<d> listD0 = iVar.d0(str, pointF == null ? 0.0f : pointF.x, cVar, fFloatValue2, f11, true);
                int i12 = 0;
                while (i12 < listD0.size()) {
                    d dVar = listD0.get(i12);
                    i11++;
                    canvas.save();
                    iVar.c0(canvas, bVar2, i11, dVar.f70599b);
                    float f12 = fFloatValue2;
                    com.airbnb.lottie.model.b bVar3 = bVar2;
                    float f13 = f11;
                    iVar.U(dVar.f70598a, bVar3, cVar, canvas, fG, f12, f13);
                    fFloatValue2 = f12;
                    canvas.restore();
                    i12++;
                    iVar = this;
                    f11 = f13;
                    bVar2 = bVar;
                }
                i10++;
                iVar = this;
                f11 = f11;
                bVar2 = bVar;
            }
        }
        fFloatValue = ((Float) aVar2.h()).floatValue();
        f10 += fFloatValue;
        float f112 = f10;
        int i112 = -1;
        i10 = 0;
        while (i10 < size) {
        }
    }

    private d X(int i10) {
        for (int size = this.O.size(); size < i10; size++) {
            this.O.add(new d(null));
        }
        return this.O.get(i10 - 1);
    }

    private List<com.airbnb.lottie.animation.content.d> Y(com.airbnb.lottie.model.d dVar) {
        if (this.M.containsKey(dVar)) {
            return this.M.get(dVar);
        }
        List listA = dVar.a();
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new com.airbnb.lottie.animation.content.d(this.Q, this, (p) listA.get(i10), this.R));
        }
        this.M.put(dVar, arrayList);
        return arrayList;
    }

    private List<String> Z(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @q0
    private Typeface a0(com.airbnb.lottie.model.c cVar) {
        Typeface typeface;
        com.airbnb.lottie.animation.keyframe.a<Typeface, Typeface> aVar = this.f70594b0;
        if (aVar != null && (typeface = (Typeface) aVar.h()) != null) {
            return typeface;
        }
        Typeface typefaceK0 = this.Q.k0(cVar);
        return typefaceK0 != null ? typefaceK0 : cVar.e();
    }

    private boolean b0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    private void c0(Canvas canvas, com.airbnb.lottie.model.b bVar, int i10, float f10) {
        PointF pointF = bVar.f70420l;
        PointF pointF2 = bVar.f70421m;
        float fE = com.airbnb.lottie.utils.j.e();
        float f11 = (i10 * bVar.f70414f * fE) + (pointF == null ? 0.0f : (bVar.f70414f * fE) + pointF.y);
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = c.f70597a[bVar.f70412d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else {
            if (i11 != 3) {
                return;
            }
            canvas.translate(((f13 / 2.0f) + f12) - (f10 / 2.0f), f11);
        }
    }

    private List<d> d0(String str, float f10, com.airbnb.lottie.model.c cVar, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                com.airbnb.lottie.model.d dVar = (com.airbnb.lottie.model.d) this.R.c().g(com.airbnb.lottie.model.d.c(cCharAt, cVar.b(), cVar.d()));
                if (dVar != null) {
                    fMeasureText = (com.airbnb.lottie.utils.j.e() * ((float) dVar.b()) * f11) + f12;
                }
            } else {
                fMeasureText = this.K.measureText(str.substring(i13, i13 + 1)) + f12;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f15 = fMeasureText;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = fMeasureText;
            } else {
                f14 += fMeasureText;
            }
            f13 += fMeasureText;
            if (f10 > 0.0f && f13 >= f10 && cCharAt != ' ') {
                i10++;
                d dVarX = X(i10);
                if (i12 == i11) {
                    dVarX.c(str.substring(i11, i13).trim(), (f13 - fMeasureText) - ((r9.length() - r7.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = fMeasureText;
                    f14 = f13;
                } else {
                    dVarX.c(str.substring(i11, i12 - 1).trim(), ((f13 - f14) - ((r7.length() - r13.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            X(i10).c(str.substring(i11), f13);
        }
        return this.O.subList(0, i10);
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.e
    public void a(RectF rectF, Matrix matrix, boolean z10) {
        super.a(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.R.b().width(), this.R.b().height());
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public <T> void g(T t10, @q0 com.airbnb.lottie.value.j<T> jVar) {
        super.g(t10, jVar);
        if (t10 == b1.f69967a) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar = this.T;
            if (aVar != null) {
                F(aVar);
            }
            if (jVar == null) {
                this.T = null;
                return;
            }
            q qVar = new q(jVar, null);
            this.T = qVar;
            qVar.a(this);
            i(this.T);
            return;
        }
        if (t10 == b1.f69968b) {
            com.airbnb.lottie.animation.keyframe.a<Integer, Integer> aVar2 = this.V;
            if (aVar2 != null) {
                F(aVar2);
            }
            if (jVar == null) {
                this.V = null;
                return;
            }
            q qVar2 = new q(jVar, null);
            this.V = qVar2;
            qVar2.a(this);
            i(this.V);
            return;
        }
        if (t10 == b1.f69985s) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar3 = this.X;
            if (aVar3 != null) {
                F(aVar3);
            }
            if (jVar == null) {
                this.X = null;
                return;
            }
            q qVar3 = new q(jVar, null);
            this.X = qVar3;
            qVar3.a(this);
            i(this.X);
            return;
        }
        if (t10 == b1.f69986t) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar4 = this.Z;
            if (aVar4 != null) {
                F(aVar4);
            }
            if (jVar == null) {
                this.Z = null;
                return;
            }
            q qVar4 = new q(jVar, null);
            this.Z = qVar4;
            qVar4.a(this);
            i(this.Z);
            return;
        }
        if (t10 == b1.F) {
            com.airbnb.lottie.animation.keyframe.a<Float, Float> aVar5 = this.f70593a0;
            if (aVar5 != null) {
                F(aVar5);
            }
            if (jVar == null) {
                this.f70593a0 = null;
                return;
            }
            q qVar5 = new q(jVar, null);
            this.f70593a0 = qVar5;
            qVar5.a(this);
            i(this.f70593a0);
            return;
        }
        if (t10 != b1.M) {
            if (t10 == b1.O) {
                this.P.q(jVar);
                return;
            }
            return;
        }
        com.airbnb.lottie.animation.keyframe.a<Typeface, Typeface> aVar6 = this.f70594b0;
        if (aVar6 != null) {
            F(aVar6);
        }
        if (jVar == null) {
            this.f70594b0 = null;
            return;
        }
        q qVar6 = new q(jVar, null);
        this.f70594b0 = qVar6;
        qVar6.a(this);
        i(this.f70594b0);
    }

    @Override // com.airbnb.lottie.model.layer.b
    void t(Canvas canvas, Matrix matrix, int i10) {
        com.airbnb.lottie.model.b bVar = (com.airbnb.lottie.model.b) this.P.h();
        com.airbnb.lottie.model.c cVar = (com.airbnb.lottie.model.c) this.R.g().get(bVar.f70410b);
        if (cVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        O(bVar, i10);
        if (this.Q.p1()) {
            W(bVar, matrix, cVar, canvas);
        } else {
            V(bVar, cVar, canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: compiled from: TextLayer.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f70598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f70599b;

        private d() {
            this.f70598a = "";
            this.f70599b = 0.0f;
        }

        void c(String str, float f10) {
            this.f70598a = str;
            this.f70599b = f10;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }
}