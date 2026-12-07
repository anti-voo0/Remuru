package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.graphics.shapes.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MaterialShapes.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.graphics.shapes.c f80576a = new androidx.graphics.shapes.c(0.15f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final androidx.graphics.shapes.c f80577b = new androidx.graphics.shapes.c(0.2f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final androidx.graphics.shapes.c f80578c = new androidx.graphics.shapes.c(0.3f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final androidx.graphics.shapes.c f80579d = new androidx.graphics.shapes.c(0.5f, 0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final androidx.graphics.shapes.c f80580e = new androidx.graphics.shapes.c(1.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80581f = R(k(), true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80582g = R(M(), true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80583h = R(J(), true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80584i = R(f(), true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80585j = R(u(), true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80586k = R(g(), true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80587l = R(I(), true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80588m = R(B(-45.0f), true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80589n = R(D(), true);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80590o = R(P(-90.0f), true);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80591p = R(t(), true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80592q = R(l(), true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80593r = R(C(), true);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80594s = R(x(-90.0f), true);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80595t = R(N(), true);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80596u = R(Q(), true);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80597v = R(p(), true);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80598w = R(q(), true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80599x = R(r(), true);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80600y = R(s(), true);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final androidx.graphics.shapes.x f80601z = R(o(), true);
    public static final androidx.graphics.shapes.x A = R(y(), true);
    public static final androidx.graphics.shapes.x B = R(m(), true);
    public static final androidx.graphics.shapes.x C = R(n(), true);
    public static final androidx.graphics.shapes.x D = R(j(), true);
    public static final androidx.graphics.shapes.x E = R(L(), true);
    public static final androidx.graphics.shapes.x F = R(h(), true);
    public static final androidx.graphics.shapes.x G = R(K(), true);
    public static final androidx.graphics.shapes.x H = R(v(), true);
    public static final androidx.graphics.shapes.x I = R(G(), true);
    public static final androidx.graphics.shapes.x J = R(H(), true);
    public static final androidx.graphics.shapes.x K = R(E(), true);
    public static final androidx.graphics.shapes.x L = R(F(), true);
    public static final androidx.graphics.shapes.x M = R(i(), true);
    public static final androidx.graphics.shapes.x N = R(z(), true);

    private m() {
    }

    @o0
    private static androidx.graphics.shapes.x A() {
        return androidx.graphics.shapes.a0.g(androidx.graphics.shapes.z.a(androidx.graphics.shapes.x.f46547e), b(1.0f, 0.64f));
    }

    @o0
    private static androidx.graphics.shapes.x B(float f10) {
        return androidx.graphics.shapes.a0.g(A(), a(f10));
    }

    @o0
    private static androidx.graphics.shapes.x C() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, -0.009f), new androidx.graphics.shapes.c(0.172f, 0.0f)));
        return e(arrayList, 5, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x D() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.961f, 0.039f), new androidx.graphics.shapes.c(0.426f, 0.0f)));
        arrayList.add(new b(new PointF(1.001f, 0.428f)));
        arrayList.add(new b(new PointF(1.0f, 0.609f), f80580e));
        return e(arrayList, 2, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x E() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.0f)));
        arrayList.add(new b(new PointF(0.704f, 0.0f)));
        arrayList.add(new b(new PointF(0.704f, 0.065f)));
        arrayList.add(new b(new PointF(0.843f, 0.065f)));
        arrayList.add(new b(new PointF(0.843f, 0.148f)));
        arrayList.add(new b(new PointF(0.926f, 0.148f)));
        arrayList.add(new b(new PointF(0.926f, 0.296f)));
        arrayList.add(new b(new PointF(1.0f, 0.296f)));
        return e(arrayList, 2, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x F() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.11f, 0.5f)));
        arrayList.add(new b(new PointF(0.113f, 0.0f)));
        arrayList.add(new b(new PointF(0.287f, 0.0f)));
        arrayList.add(new b(new PointF(0.287f, 0.087f)));
        arrayList.add(new b(new PointF(0.421f, 0.087f)));
        arrayList.add(new b(new PointF(0.421f, 0.17f)));
        arrayList.add(new b(new PointF(0.56f, 0.17f)));
        arrayList.add(new b(new PointF(0.56f, 0.265f)));
        arrayList.add(new b(new PointF(0.674f, 0.265f)));
        arrayList.add(new b(new PointF(0.675f, 0.344f)));
        arrayList.add(new b(new PointF(0.789f, 0.344f)));
        arrayList.add(new b(new PointF(0.789f, 0.439f)));
        arrayList.add(new b(new PointF(0.888f, 0.439f)));
        return e(arrayList, 1, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.053f)));
        arrayList.add(new b(new PointF(0.545f, -0.04f), new androidx.graphics.shapes.c(0.405f, 0.0f)));
        arrayList.add(new b(new PointF(0.67f, -0.035f), new androidx.graphics.shapes.c(0.426f, 0.0f)));
        arrayList.add(new b(new PointF(0.717f, 0.066f), new androidx.graphics.shapes.c(0.574f, 0.0f)));
        arrayList.add(new b(new PointF(0.722f, 0.128f)));
        arrayList.add(new b(new PointF(0.777f, 0.002f), new androidx.graphics.shapes.c(0.36f, 0.0f)));
        arrayList.add(new b(new PointF(0.914f, 0.149f), new androidx.graphics.shapes.c(0.66f, 0.0f)));
        arrayList.add(new b(new PointF(0.926f, 0.289f), new androidx.graphics.shapes.c(0.66f, 0.0f)));
        arrayList.add(new b(new PointF(0.881f, 0.346f)));
        arrayList.add(new b(new PointF(0.94f, 0.344f), new androidx.graphics.shapes.c(0.126f, 0.0f)));
        arrayList.add(new b(new PointF(1.003f, 0.437f), new androidx.graphics.shapes.c(0.255f, 0.0f)));
        return androidx.graphics.shapes.a0.g(e(arrayList, 2, 0.5f, 0.5f, true), b(1.0f, 0.742f));
    }

    @o0
    private static androidx.graphics.shapes.x H() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.87f, 0.13f), new androidx.graphics.shapes.c(0.146f, 0.0f)));
        arrayList.add(new b(new PointF(0.818f, 0.357f)));
        arrayList.add(new b(new PointF(1.0f, 0.332f), new androidx.graphics.shapes.c(0.853f, 0.0f)));
        return e(arrayList, 4, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x I() {
        x.a aVar = androidx.graphics.shapes.x.f46547e;
        androidx.graphics.shapes.c cVar = androidx.graphics.shapes.c.f46499d;
        androidx.graphics.shapes.c cVar2 = f80577b;
        androidx.graphics.shapes.c cVar3 = f80580e;
        return androidx.graphics.shapes.z.B(aVar, 1.6f, 1.0f, cVar, Arrays.asList(cVar2, cVar2, cVar3, cVar3), 0.0f, 0.0f);
    }

    @o0
    private static androidx.graphics.shapes.x J() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.926f, 0.97f), new androidx.graphics.shapes.c(0.189f, 0.811f)));
        arrayList.add(new b(new PointF(-0.021f, 0.967f), new androidx.graphics.shapes.c(0.187f, 0.057f)));
        return e(arrayList, 2, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x K() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.733f, 0.454f)));
        arrayList.add(new b(new PointF(0.839f, 0.437f), new androidx.graphics.shapes.c(0.532f, 0.0f)));
        arrayList.add(new b(new PointF(0.949f, 0.449f), new androidx.graphics.shapes.c(0.439f, 1.0f)));
        arrayList.add(new b(new PointF(0.998f, 0.478f), new androidx.graphics.shapes.c(0.174f, 0.0f)));
        return e(arrayList, 16, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x L() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.193f, 0.277f), new androidx.graphics.shapes.c(0.053f, 0.0f)));
        arrayList.add(new b(new PointF(0.176f, 0.055f), new androidx.graphics.shapes.c(0.053f, 0.0f)));
        return e(arrayList, 10, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x M() {
        return androidx.graphics.shapes.z.B(androidx.graphics.shapes.x.f46547e, 1.0f, 1.0f, f80578c, null, 0.0f, 0.0f);
    }

    @o0
    private static androidx.graphics.shapes.x N() {
        return androidx.graphics.shapes.z.G(androidx.graphics.shapes.x.f46547e, 8, 1.0f, 0.8f, f80576a);
    }

    @o0
    private static androidx.graphics.shapes.x O() {
        return androidx.graphics.shapes.y.e(3, 1.0f, 0.0f, 0.0f, f80577b);
    }

    @o0
    private static androidx.graphics.shapes.x P(float f10) {
        return androidx.graphics.shapes.a0.g(O(), a(f10));
    }

    @o0
    private static androidx.graphics.shapes.x Q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 1.08f), new androidx.graphics.shapes.c(0.085f, 0.0f)));
        arrayList.add(new b(new PointF(0.358f, 0.843f), new androidx.graphics.shapes.c(0.085f, 0.0f)));
        return e(arrayList, 8, 0.5f, 0.5f, false);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static androidx.graphics.shapes.x R(@o0 androidx.graphics.shapes.x xVar, boolean z10) {
        return S(xVar, z10, new RectF(0.0f, 0.0f, 1.0f, 1.0f));
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static androidx.graphics.shapes.x S(@o0 androidx.graphics.shapes.x xVar, boolean z10, @o0 RectF rectF) {
        float[] fArr = new float[4];
        if (z10) {
            xVar.e(fArr);
        } else {
            xVar.b(fArr);
        }
        RectF rectF2 = new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
        float fMin = Math.min(rectF.width() / rectF2.width(), rectF.height() / rectF2.height());
        Matrix matrixB = b(fMin, fMin);
        matrixB.preTranslate(-rectF2.centerX(), -rectF2.centerY());
        matrixB.postTranslate(rectF.centerX(), rectF.centerY());
        return androidx.graphics.shapes.a0.g(xVar, matrixB);
    }

    private static void T(@o0 List<b> list, @o0 List<b> list2, int i10, float f10, float f11, boolean z10) {
        list2.clear();
        V(list, f10, f11);
        float f12 = (float) (6.283185307179586d / ((double) i10));
        if (z10) {
            int i11 = i10 * 2;
            float f13 = f12 / 2.0f;
            for (int i12 = 0; i12 < i11; i12++) {
                for (int i13 = 0; i13 < list.size(); i13++) {
                    boolean z11 = i12 % 2 != 0;
                    int size = z11 ? (list.size() - 1) - i13 : i13;
                    b bVar = list.get(size);
                    if (size > 0 || !z11) {
                        list2.add(new b(new PointF((i12 * f13) + (z11 ? (list.get(0).f80602a.x * 2.0f) + (f13 - bVar.f80602a.x) : bVar.f80602a.x), bVar.f80602a.y), bVar.f80603b));
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < i10; i14++) {
                for (b bVar2 : list) {
                    list2.add(new b(new PointF((i14 * f12) + bVar2.f80602a.x, bVar2.f80602a.y), bVar2.f80603b));
                }
            }
        }
        U(list2, f10, f11);
    }

    private static void U(@o0 List<b> list, float f10, float f11) {
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            it.next().e(f10, f11);
        }
    }

    private static void V(@o0 List<b> list, float f10, float f11) {
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            it.next().f(f10, f11);
        }
    }

    @o0
    private static List<androidx.graphics.shapes.c> W(@o0 List<b> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            arrayList.add(list.get(i10).f80603b);
        }
        return arrayList;
    }

    @o0
    private static float[] X(@o0 List<b> list) {
        float[] fArr = new float[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            int i11 = i10 * 2;
            fArr[i11] = list.get(i10).f80602a.x;
            fArr[i11 + 1] = list.get(i10).f80602a.y;
        }
        return fArr;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    static Matrix a(float f10) {
        Matrix matrix = new Matrix();
        matrix.setRotate(f10);
        return matrix;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    static Matrix b(float f10, float f11) {
        Matrix matrix = new Matrix();
        matrix.setScale(f10, f11);
        return matrix;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static ShapeDrawable c(@o0 androidx.graphics.shapes.x xVar) {
        return new ShapeDrawable(new PathShape(androidx.graphics.shapes.a0.c(xVar), 1.0f, 1.0f));
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    static Matrix d(float f10, float f11) {
        Matrix matrix = new Matrix();
        matrix.setSkew(f10, f11);
        return matrix;
    }

    @o0
    private static androidx.graphics.shapes.x e(@o0 List<b> list, int i10, float f10, float f11, boolean z10) {
        ArrayList arrayList = new ArrayList();
        T(list, arrayList, i10, f10, f11, z10);
        return androidx.graphics.shapes.y.l(X(arrayList), androidx.graphics.shapes.c.f46499d, W(arrayList), f10, f11);
    }

    @o0
    private static androidx.graphics.shapes.x f() {
        androidx.graphics.shapes.c cVar = androidx.graphics.shapes.c.f46499d;
        androidx.graphics.shapes.c cVar2 = f80580e;
        androidx.graphics.shapes.c cVar3 = f80577b;
        return androidx.graphics.shapes.a0.g(androidx.graphics.shapes.y.f(4, 1.0f, 0.0f, 0.0f, cVar, Arrays.asList(cVar2, cVar2, cVar3, cVar3)), a(-135.0f));
    }

    @o0
    private static androidx.graphics.shapes.x g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.892f), new androidx.graphics.shapes.c(0.313f, 0.0f)));
        arrayList.add(new b(new PointF(-0.216f, 1.05f), new androidx.graphics.shapes.c(0.207f, 0.0f)));
        arrayList.add(new b(new PointF(0.499f, -0.16f), new androidx.graphics.shapes.c(0.215f, 1.0f)));
        arrayList.add(new b(new PointF(1.225f, 1.06f), new androidx.graphics.shapes.c(0.211f, 0.0f)));
        return e(arrayList, 1, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.457f, 0.296f), new androidx.graphics.shapes.c(0.007f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, -0.051f), new androidx.graphics.shapes.c(0.007f, 0.0f)));
        return e(arrayList, 15, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.796f, 0.5f)));
        PointF pointF = new PointF(0.853f, 0.518f);
        androidx.graphics.shapes.c cVar = f80580e;
        arrayList.add(new b(pointF, cVar));
        arrayList.add(new b(new PointF(0.992f, 0.631f), cVar));
        arrayList.add(new b(new PointF(0.968f, 1.0f), cVar));
        return e(arrayList, 2, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, -0.006f), new androidx.graphics.shapes.c(0.006f, 0.0f)));
        arrayList.add(new b(new PointF(0.592f, 0.158f), new androidx.graphics.shapes.c(0.006f, 0.0f)));
        return e(arrayList, 12, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x k() {
        return androidx.graphics.shapes.z.b(androidx.graphics.shapes.x.f46547e, 10);
    }

    @o0
    private static androidx.graphics.shapes.x l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.171f, 0.841f), new androidx.graphics.shapes.c(0.159f, 0.0f)));
        arrayList.add(new b(new PointF(-0.02f, 0.5f), new androidx.graphics.shapes.c(0.14f, 0.0f)));
        arrayList.add(new b(new PointF(0.17f, 0.159f), new androidx.graphics.shapes.c(0.159f, 0.0f)));
        return e(arrayList, 2, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.074f)));
        arrayList.add(new b(new PointF(0.725f, -0.099f), new androidx.graphics.shapes.c(0.476f, 0.0f)));
        return e(arrayList, 4, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x n() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.036f)));
        arrayList.add(new b(new PointF(0.758f, -0.101f), new androidx.graphics.shapes.c(0.209f, 0.0f)));
        return e(arrayList, 8, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x o() {
        return androidx.graphics.shapes.a0.g(androidx.graphics.shapes.z.G(androidx.graphics.shapes.x.f46547e, 12, 1.0f, 0.8f, f80579d), a(-90.0f));
    }

    @o0
    private static androidx.graphics.shapes.x p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(1.237f, 1.236f), new androidx.graphics.shapes.c(0.258f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, 0.918f), new androidx.graphics.shapes.c(0.233f, 0.0f)));
        return e(arrayList, 4, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.723f, 0.884f), new androidx.graphics.shapes.c(0.394f, 0.0f)));
        arrayList.add(new b(new PointF(0.5f, 1.099f), new androidx.graphics.shapes.c(0.398f, 0.0f)));
        return e(arrayList, 6, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x r() {
        return androidx.graphics.shapes.a0.g(androidx.graphics.shapes.z.G(androidx.graphics.shapes.x.f46547e, 7, 1.0f, 0.75f, f80579d), a(-90.0f));
    }

    @o0
    private static androidx.graphics.shapes.x s() {
        return androidx.graphics.shapes.a0.g(androidx.graphics.shapes.z.G(androidx.graphics.shapes.x.f46547e, 9, 1.0f, 0.8f, f80579d), a(-90.0f));
    }

    @o0
    private static androidx.graphics.shapes.x t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 1.096f), new androidx.graphics.shapes.c(0.151f, 0.524f)));
        arrayList.add(new b(new PointF(0.04f, 0.5f), new androidx.graphics.shapes.c(0.159f, 0.0f)));
        return e(arrayList, 2, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x u() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(1.0f, 1.0f), new androidx.graphics.shapes.c(0.148f, 0.417f)));
        arrayList.add(new b(new PointF(0.0f, 1.0f), new androidx.graphics.shapes.c(0.151f, 0.0f)));
        arrayList.add(new b(new PointF(0.0f, 0.0f), new androidx.graphics.shapes.c(0.148f, 0.0f)));
        arrayList.add(new b(new PointF(0.978f, 0.02f), new androidx.graphics.shapes.c(0.803f, 0.0f)));
        return e(arrayList, 1, 0.5f, 0.5f, false);
    }

    @o0
    private static androidx.graphics.shapes.x v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.37f, 0.187f)));
        arrayList.add(new b(new PointF(0.416f, 0.049f), new androidx.graphics.shapes.c(0.381f, 0.0f)));
        arrayList.add(new b(new PointF(0.479f, 0.0f), new androidx.graphics.shapes.c(0.095f, 0.0f)));
        return e(arrayList, 8, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.499f, 1.023f), new androidx.graphics.shapes.c(0.241f, 0.778f)));
        arrayList.add(new b(new PointF(-0.005f, 0.792f), new androidx.graphics.shapes.c(0.208f, 0.0f)));
        arrayList.add(new b(new PointF(0.073f, 0.258f), new androidx.graphics.shapes.c(0.228f, 0.0f)));
        arrayList.add(new b(new PointF(0.433f, -0.0f), new androidx.graphics.shapes.c(0.491f, 0.0f)));
        return e(arrayList, 1, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x x(float f10) {
        return androidx.graphics.shapes.a0.g(w(), a(f10));
    }

    @o0
    private static androidx.graphics.shapes.x y() {
        ArrayList arrayList = new ArrayList();
        PointF pointF = new PointF(0.5f, 0.0f);
        androidx.graphics.shapes.c cVar = f80580e;
        arrayList.add(new b(pointF, cVar));
        arrayList.add(new b(new PointF(1.0f, 0.0f), cVar));
        arrayList.add(new b(new PointF(1.0f, 1.14f), new androidx.graphics.shapes.c(0.254f, 0.106f)));
        arrayList.add(new b(new PointF(0.575f, 0.906f), new androidx.graphics.shapes.c(0.253f, 0.0f)));
        return e(arrayList, 1, 0.5f, 0.5f, true);
    }

    @o0
    private static androidx.graphics.shapes.x z() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(new PointF(0.5f, 0.268f), new androidx.graphics.shapes.c(0.016f, 0.0f)));
        arrayList.add(new b(new PointF(0.792f, -0.066f), new androidx.graphics.shapes.c(0.958f, 0.0f)));
        arrayList.add(new b(new PointF(1.064f, 0.276f), f80580e));
        arrayList.add(new b(new PointF(0.501f, 0.946f), new androidx.graphics.shapes.c(0.129f, 0.0f)));
        return e(arrayList, 1, 0.5f, 0.5f, true);
    }

    /* JADX INFO: compiled from: MaterialShapes.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PointF f80602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.graphics.shapes.c f80603b;

        /* JADX INFO: Access modifiers changed from: private */
        public void e(float f10, float f11) {
            float fCos = (float) ((Math.cos(r0.x) * ((double) this.f80602a.y)) + ((double) f10));
            float fSin = (float) ((Math.sin(r0.x) * ((double) this.f80602a.y)) + ((double) f11));
            PointF pointF = this.f80602a;
            pointF.x = fCos;
            pointF.y = fSin;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(float f10, float f11) {
            this.f80602a.offset(-f10, -f11);
            PointF pointF = this.f80602a;
            float fAtan2 = (float) Math.atan2(pointF.y, pointF.x);
            PointF pointF2 = this.f80602a;
            float fHypot = (float) Math.hypot(pointF2.x, pointF2.y);
            PointF pointF3 = this.f80602a;
            pointF3.x = fAtan2;
            pointF3.y = fHypot;
        }

        private b(@o0 PointF pointF) {
            this(pointF, androidx.graphics.shapes.c.f46499d);
        }

        private b(@o0 PointF pointF, @o0 androidx.graphics.shapes.c cVar) {
            this.f80602a = pointF;
            this.f80603b = cVar;
        }
    }
}