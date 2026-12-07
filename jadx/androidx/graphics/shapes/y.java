package androidx.graphics.shapes;

import androidx.annotation.g0;
import androidx.collection.s1;
import androidx.graphics.shapes.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RoundedPolygon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aS\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "numVertices", "", "radius", "centerX", "centerY", "Landroidx/graphics/shapes/c;", "rounding", "", "perVertexRounding", "Landroidx/graphics/shapes/x;", "f", "(IFFFLandroidx/graphics/shapes/c;Ljava/util/List;)Landroidx/graphics/shapes/x;", "source", "g", "(Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/x;", "", "vertices", "l", "([FLandroidx/graphics/shapes/c;Ljava/util/List;FF)Landroidx/graphics/shapes/x;", "Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "o", "([F)J", "p", "(IFFF)[F", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundedPolygon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedPolygon.kt\nandroidx/graphics/shapes/RoundedPolygonKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,686:1\n1549#2:687\n1620#2,3:688\n67#3:691\n81#3:693\n22#4:692\n22#4:694\n*S KotlinDebug\n*F\n+ 1 RoundedPolygon.kt\nandroidx/graphics/shapes/RoundedPolygonKt\n*L\n356#1:687\n356#1:688,3\n426#1:691\n425#1:693\n426#1:692\n425#1:694\n*E\n"})
public final class y {
    @JvmOverloads
    @qd.l
    public static final x a(@g0(from = 3) int i10) {
        return m(i10, 0.0f, 0.0f, 0.0f, null, null, 62, null);
    }

    @JvmOverloads
    @qd.l
    public static final x b(@g0(from = 3) int i10, float f10) {
        return m(i10, f10, 0.0f, 0.0f, null, null, 60, null);
    }

    @JvmOverloads
    @qd.l
    public static final x c(@g0(from = 3) int i10, float f10, float f11) {
        return m(i10, f10, f11, 0.0f, null, null, 56, null);
    }

    @JvmOverloads
    @qd.l
    public static final x d(@g0(from = 3) int i10, float f10, float f11, float f12) {
        return m(i10, f10, f11, f12, null, null, 48, null);
    }

    @JvmOverloads
    @qd.l
    public static final x e(@g0(from = 3) int i10, float f10, float f11, float f12, @qd.l c rounding) {
        Intrinsics.p(rounding, "rounding");
        return m(i10, f10, f11, f12, rounding, null, 32, null);
    }

    @JvmOverloads
    @qd.l
    public static final x f(@g0(from = 3) int i10, float f10, float f11, float f12, @qd.l c rounding, @qd.m List<c> list) {
        Intrinsics.p(rounding, "rounding");
        return l(p(i10, f10, f11, f12), rounding, list, f11, f12);
    }

    @qd.l
    public static final x g(@qd.l x source) {
        Intrinsics.p(source, "source");
        return new x(source.j(), source.g(), source.h());
    }

    @JvmOverloads
    @qd.l
    public static final x h(@qd.l float[] vertices) {
        Intrinsics.p(vertices, "vertices");
        return n(vertices, null, null, 0.0f, 0.0f, 30, null);
    }

    @JvmOverloads
    @qd.l
    public static final x i(@qd.l float[] vertices, @qd.l c rounding) {
        Intrinsics.p(vertices, "vertices");
        Intrinsics.p(rounding, "rounding");
        return n(vertices, rounding, null, 0.0f, 0.0f, 28, null);
    }

    @JvmOverloads
    @qd.l
    public static final x j(@qd.l float[] vertices, @qd.l c rounding, @qd.m List<c> list) {
        Intrinsics.p(vertices, "vertices");
        Intrinsics.p(rounding, "rounding");
        return n(vertices, rounding, list, 0.0f, 0.0f, 24, null);
    }

    @JvmOverloads
    @qd.l
    public static final x k(@qd.l float[] vertices, @qd.l c rounding, @qd.m List<c> list, float f10) {
        Intrinsics.p(vertices, "vertices");
        Intrinsics.p(rounding, "rounding");
        return n(vertices, rounding, list, f10, 0.0f, 16, null);
    }

    @JvmOverloads
    @qd.l
    public static final x l(@qd.l float[] vertices, @qd.l c rounding, @qd.m List<c> list, float f10, float f11) {
        c cVar;
        Intrinsics.p(vertices, "vertices");
        Intrinsics.p(rounding, "rounding");
        if (vertices.length < 6) {
            throw new IllegalArgumentException("Polygons must have at least 3 vertices");
        }
        int i10 = 2;
        int i11 = 1;
        if (vertices.length % 2 == 1) {
            throw new IllegalArgumentException("The vertices array should have even size");
        }
        if (list != null && list.size() * 2 != vertices.length) {
            throw new IllegalArgumentException("perVertexRounding list should be either null or the same size as the number of vertices (vertices.size / 2)");
        }
        ArrayList arrayList = new ArrayList();
        int length = vertices.length / 2;
        ArrayList arrayList2 = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        while (i13 < length) {
            c cVar2 = (list == null || (cVar = list.get(i13)) == null) ? rounding : cVar;
            int i14 = (((i13 + length) - 1) % length) * 2;
            int i15 = i13 + 1;
            int i16 = (i15 % length) * 2;
            int i17 = i13 * 2;
            arrayList2.add(new w(androidx.collection.t.d(vertices[i14], vertices[i14 + 1]), androidx.collection.t.d(vertices[i17], vertices[i17 + 1]), androidx.collection.t.d(vertices[i16], vertices[i16 + 1]), cVar2, null));
            i13 = i15;
        }
        IntRange intRangeW1 = RangesKt.W1(0, length);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
        Iterator<Integer> it = intRangeW1.iterator();
        while (it.hasNext()) {
            int iB = ((IntIterator) it).b();
            int i18 = (iB + 1) % length;
            float fL = ((w) arrayList2.get(iB)).l() + ((w) arrayList2.get(i18)).l();
            float fK = ((w) arrayList2.get(iB)).k() + ((w) arrayList2.get(i18)).k();
            int i19 = iB * 2;
            int i20 = i18 * 2;
            float fE = b0.e(vertices[i19] - vertices[i20], vertices[i19 + 1] - vertices[i20 + 1]);
            arrayList3.add(fL > fE ? new Pair(Float.valueOf(fE / fL), Float.valueOf(0.0f)) : fK > fE ? new Pair(Float.valueOf(1.0f), Float.valueOf((fE - fL) / (fK - fL))) : new Pair(Float.valueOf(1.0f), Float.valueOf(1.0f)));
        }
        for (int i21 = 0; i21 < length; i21++) {
            s1 s1Var = new s1(2, null);
            for (int i22 = 0; i22 < 2; i22++) {
                Pair pair = (Pair) arrayList3.get((((i21 + length) - 1) + i22) % length);
                s1Var.b0(((((w) arrayList2.get(i21)).k() - ((w) arrayList2.get(i21)).l()) * ((Number) pair.b()).floatValue()) + (((w) arrayList2.get(i21)).l() * ((Number) pair.a()).floatValue()));
            }
            arrayList.add(((w) arrayList2.get(i21)).g(s1Var.w(0), s1Var.w(1)));
        }
        ArrayList arrayList4 = new ArrayList();
        while (i12 < length) {
            int i23 = i12 + 1;
            int i24 = i23 % length;
            int i25 = i12 * 2;
            long jD = androidx.collection.t.d(vertices[i25], vertices[i25 + i11]);
            int i26 = (((i12 + length) - i11) % length) * i10;
            long jD2 = androidx.collection.t.d(vertices[i26], vertices[i26 + i11]);
            int i27 = i24 * 2;
            arrayList4.add(new g.a((List) arrayList.get(i12), jD, ((w) arrayList2.get(i12)).c(), r.a(r.m(jD, jD2), r.m(androidx.collection.t.d(vertices[i27], vertices[i27 + i11]), jD)), null));
            arrayList4.add(new g.b(CollectionsKt.l(d.f46502b.b(((d) CollectionsKt.u3((List) arrayList.get(i12))).h(), ((d) CollectionsKt.u3((List) arrayList.get(i12))).i(), ((d) CollectionsKt.G2((List) arrayList.get(i24))).f(), ((d) CollectionsKt.G2((List) arrayList.get(i24))).g()))));
            i12 = i23;
            i10 = 2;
            i11 = 1;
        }
        long jO = (f10 == Float.MIN_VALUE || f11 == Float.MIN_VALUE) ? o(vertices) : androidx.collection.t.d(f10, f11);
        return new x(arrayList4, Float.intBitsToFloat((int) (jO >> 32)), Float.intBitsToFloat((int) (jO & 4294967295L)));
    }

    public static /* synthetic */ x m(int i10, float f10, float f11, float f12, c cVar, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f12 = 0.0f;
        }
        if ((i11 & 16) != 0) {
            cVar = c.f46499d;
        }
        if ((i11 & 32) != 0) {
            list = null;
        }
        List list2 = list;
        return f(i10, f10, f11, f12, cVar, list2);
    }

    public static /* synthetic */ x n(float[] fArr, c cVar, List list, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = c.f46499d;
        }
        if ((i10 & 4) != 0) {
            list = null;
        }
        if ((i10 & 8) != 0) {
            f10 = Float.MIN_VALUE;
        }
        if ((i10 & 16) != 0) {
            f11 = Float.MIN_VALUE;
        }
        return l(fArr, cVar, list, f10, f11);
    }

    private static final long o(float[] fArr) {
        float f10 = 0.0f;
        int i10 = 0;
        float f11 = 0.0f;
        while (i10 < fArr.length) {
            int i11 = i10 + 1;
            f10 += fArr[i10];
            i10 += 2;
            f11 += fArr[i11];
        }
        float f12 = 2;
        return androidx.collection.t.d((f10 / fArr.length) / f12, (f11 / fArr.length) / f12);
    }

    private static final float[] p(int i10, float f10, float f11, float f12) {
        float[] fArr = new float[i10 * 2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            float f13 = f10;
            long jN = r.n(b0.o(f13, (b0.i() / i10) * 2 * i11, 0L, 4, null), androidx.collection.t.d(f11, f12));
            int i13 = i12 + 1;
            fArr[i12] = r.j(jN);
            i12 += 2;
            fArr[i13] = r.k(jN);
            i11++;
            f10 = f13;
        }
        return fArr;
    }
}