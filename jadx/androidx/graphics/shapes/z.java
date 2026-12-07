package androidx.graphics.shapes;

import androidx.annotation.g0;
import androidx.graphics.shapes.x;
import androidx.media3.extractor.ts.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a;\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001ak\u0010\u0015\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aE\u0010\u0018\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008b\u0001\u0010\u001d\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0003\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\b\b\u0003\u0010\u001b\u001a\u00020\u00032\b\b\u0003\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aO\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b \u0010!\u001a7\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/graphics/shapes/x$a;", "", "numVertices", "", "radius", "centerX", "centerY", "Landroidx/graphics/shapes/x;", "e", "(Landroidx/graphics/shapes/x$a;IFFF)Landroidx/graphics/shapes/x;", "width", "height", "Landroidx/graphics/shapes/c;", "rounding", "", "perVertexRounding", "B", "(Landroidx/graphics/shapes/x$a;FFLandroidx/graphics/shapes/c;Ljava/util/List;FF)Landroidx/graphics/shapes/x;", "numVerticesPerRadius", "innerRadius", "innerRounding", "K", "(Landroidx/graphics/shapes/x$a;IFFLandroidx/graphics/shapes/c;Landroidx/graphics/shapes/c;Ljava/util/List;FF)Landroidx/graphics/shapes/x;", "smoothing", "l", "(Landroidx/graphics/shapes/x$a;FFFFF)Landroidx/graphics/shapes/x;", "innerRadiusRatio", "vertexSpacing", "startLocation", "y", "(Landroidx/graphics/shapes/x$a;FFIFLandroidx/graphics/shapes/c;Landroidx/graphics/shapes/c;Ljava/util/List;FFFF)Landroidx/graphics/shapes/x;", "", "A", "(IFFFFFFF)[F", "M", "(IFFFF)[F", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShapes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shapes.kt\nandroidx/graphics/shapes/ShapesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,459:1\n1360#2:460\n1446#2,5:461\n1360#2:466\n1446#2,5:467\n*S KotlinDebug\n*F\n+ 1 Shapes.kt\nandroidx/graphics/shapes/ShapesKt\n*L\n155#1:460\n155#1:461,5\n294#1:466\n294#1:467,5\n*E\n"})
public final class z {
    private static final float[] A(int i10, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        int i11;
        float f17;
        float f18;
        float f19;
        long jD;
        float fMin = Math.min(f10, f11);
        float f20 = f11 - f10;
        if (f20 < 0.0f) {
            f20 = 0.0f;
        }
        float f21 = f10 - f11;
        if (f21 < 0.0f) {
            f21 = 0.0f;
        }
        float f22 = 2;
        float f23 = f20 / f22;
        float f24 = f21 / f22;
        float fL = b0.l(f12, 1.0f, f13) * b0.j() * fMin;
        float f25 = (f22 * f20) + (f22 * f21) + fL;
        float f26 = fL / 4;
        float f27 = f23 + f26;
        float f28 = f27 + f21;
        float f29 = f28 + f26;
        float f30 = f29 + f20;
        float f31 = f30 + f26;
        float f32 = f31 + f21;
        float f33 = f32 + f26;
        float[] fArr = {0.0f, f23, f27, f28, f29, f30, f31, f32, f33, f33 + f23, f25};
        int i12 = i10 * 2;
        float f34 = f25 / i12;
        float f35 = f14 * f25;
        float[] fArr2 = new float[i10 * 4];
        float f36 = f21;
        long jD2 = androidx.collection.t.d(f24, f23);
        float f37 = -f24;
        long jD3 = androidx.collection.t.d(f37, f23);
        float f38 = -f23;
        long jD4 = androidx.collection.t.d(f37, f38);
        long jD5 = androidx.collection.t.d(f24, f38);
        float f39 = f20;
        float f40 = f23;
        int i13 = 0;
        float f41 = 0.0f;
        boolean z10 = false;
        int i14 = 0;
        int i15 = 0;
        while (i13 < i12) {
            float f42 = f35 % f25;
            if (f42 < f41) {
                i14 = 0;
            }
            while (true) {
                int i16 = (i14 + 1) % 11;
                float f43 = fArr[i16];
                if (f42 >= f43) {
                    f40 = fArr[(i16 + 1) % 11];
                    i14 = i16;
                    f41 = f43;
                } else {
                    float f44 = (f42 - f41) / (f40 - f41);
                    if (z10) {
                        i11 = i13;
                        f17 = fMin * f12;
                    } else {
                        i11 = i13;
                        f17 = fMin;
                    }
                    switch (i14) {
                        case 0:
                            f18 = f23;
                            float f45 = f17;
                            f19 = f24;
                            jD = androidx.collection.t.d(f45, f44 * f18);
                            break;
                        case 1:
                            f18 = f23;
                            float f46 = f17;
                            f19 = f24;
                            jD = r.n(b0.o(f46, (b0.i() * f44) / f22, 0L, 4, null), jD2);
                            break;
                        case 2:
                            f18 = f23;
                            float f47 = f17;
                            f19 = f24;
                            jD = androidx.collection.t.d(f19 - (f44 * f36), f47);
                            break;
                        case 3:
                            f18 = f23;
                            float f48 = f17;
                            f19 = f24;
                            jD = r.n(b0.o(f48, ((b0.i() * f44) / f22) + (b0.i() / f22), 0L, 4, null), jD3);
                            break;
                        case 4:
                            f18 = f23;
                            float f49 = f17;
                            f19 = f24;
                            jD = androidx.collection.t.d(-f49, f18 - (f44 * f39));
                            break;
                        case 5:
                            f18 = f23;
                            float f50 = f17;
                            f19 = f24;
                            jD = r.n(b0.o(f50, ((b0.i() * f44) / f22) + b0.i(), 0L, 4, null), jD4);
                            break;
                        case 6:
                            f18 = f23;
                            float f51 = f17;
                            f19 = f24;
                            jD = androidx.collection.t.d((f44 * f36) + f37, -f51);
                            break;
                        case 7:
                            f18 = f23;
                            float f52 = f17;
                            f19 = f24;
                            jD = r.n(b0.o(f52, ((b0.i() * f44) / f22) + (b0.i() * 1.5f), 0L, 4, null), jD5);
                            break;
                        default:
                            f18 = f23;
                            jD = androidx.collection.t.d(f17, (f44 * f23) + f38);
                            f19 = f24;
                            break;
                    }
                    int i17 = i15 + 1;
                    fArr2[i15] = r.j(jD) + f15;
                    i15 += 2;
                    fArr2[i17] = r.k(jD) + f16;
                    f35 += f34;
                    z10 = !z10;
                    f24 = f19;
                    i13 = i11 + 1;
                    f23 = f18;
                }
            }
        }
        return fArr2;
    }

    @qd.l
    public static final x B(@qd.l x.a aVar, float f10, float f11, @qd.l c rounding, @qd.m List<c> list, float f12, float f13) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        float f14 = 2;
        float f15 = f10 / f14;
        float f16 = f12 - f15;
        float f17 = f11 / f14;
        float f18 = f13 - f17;
        float f19 = f15 + f12;
        float f20 = f17 + f13;
        return y.l(new float[]{f19, f20, f16, f20, f16, f18, f19, f18}, rounding, list, f12, f13);
    }

    public static /* synthetic */ x C(x.a aVar, float f10, float f11, c cVar, List list, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 2.0f;
        }
        if ((i10 & 4) != 0) {
            cVar = c.f46499d;
        }
        if ((i10 & 8) != 0) {
            list = null;
        }
        if ((i10 & 16) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 32) != 0) {
            f13 = 0.0f;
        }
        return B(aVar, f10, f11, cVar, list, f12, f13);
    }

    @JvmOverloads
    @qd.l
    public static final x D(@qd.l x.a aVar, int i10) {
        Intrinsics.p(aVar, "<this>");
        return L(aVar, i10, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 254, null);
    }

    @JvmOverloads
    @qd.l
    public static final x E(@qd.l x.a aVar, int i10, float f10) {
        Intrinsics.p(aVar, "<this>");
        return L(aVar, i10, f10, 0.0f, null, null, null, 0.0f, 0.0f, 252, null);
    }

    @JvmOverloads
    @qd.l
    public static final x F(@qd.l x.a aVar, int i10, float f10, float f11) {
        Intrinsics.p(aVar, "<this>");
        return L(aVar, i10, f10, f11, null, null, null, 0.0f, 0.0f, 248, null);
    }

    @JvmOverloads
    @qd.l
    public static final x G(@qd.l x.a aVar, int i10, float f10, float f11, @qd.l c rounding) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return L(aVar, i10, f10, f11, rounding, null, null, 0.0f, 0.0f, c0.A, null);
    }

    @JvmOverloads
    @qd.l
    public static final x H(@qd.l x.a aVar, int i10, float f10, float f11, @qd.l c rounding, @qd.m c cVar) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return L(aVar, i10, f10, f11, rounding, cVar, null, 0.0f, 0.0f, 224, null);
    }

    @JvmOverloads
    @qd.l
    public static final x I(@qd.l x.a aVar, int i10, float f10, float f11, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return L(aVar, i10, f10, f11, rounding, cVar, list, 0.0f, 0.0f, 192, null);
    }

    @JvmOverloads
    @qd.l
    public static final x J(@qd.l x.a aVar, int i10, float f10, float f11, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, float f12) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return L(aVar, i10, f10, f11, rounding, cVar, list, f12, 0.0f, 128, null);
    }

    @JvmOverloads
    @qd.l
    public static final x K(@qd.l x.a aVar, int i10, float f10, float f11, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, float f12, float f13) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Star radii must both be greater than 0");
        }
        if (f11 >= f10) {
            throw new IllegalArgumentException("innerRadius must be less than radius");
        }
        if (list == null && cVar != null) {
            IntRange intRangeW1 = RangesKt.W1(0, i10);
            list = new ArrayList<>();
            Iterator<Integer> it = intRangeW1.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).b();
                CollectionsKt.s0(list, CollectionsKt.Q(rounding, cVar));
            }
        }
        return y.l(M(i10, f10, f11, f12, f13), rounding, list, f12, f13);
    }

    public static /* synthetic */ x L(x.a aVar, int i10, float f10, float f11, c cVar, c cVar2, List list, float f12, float f13, int i11, Object obj) {
        return K(aVar, i10, (i11 & 2) != 0 ? 1.0f : f10, (i11 & 4) != 0 ? 0.5f : f11, (i11 & 8) != 0 ? c.f46499d : cVar, (i11 & 16) != 0 ? null : cVar2, (i11 & 32) == 0 ? list : null, (i11 & 64) != 0 ? 0.0f : f12, (i11 & 128) != 0 ? 0.0f : f13);
    }

    private static final float[] M(int i10, float f10, float f11, float f12, float f13) {
        float[] fArr = new float[i10 * 4];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f14 = i10;
            long jO = b0.o(f10, (b0.i() / f14) * 2 * i12, 0L, 4, null);
            fArr[i11] = r.j(jO) + f12;
            fArr[i11 + 1] = r.k(jO) + f13;
            long jO2 = b0.o(f11, (b0.i() / f14) * ((i12 * 2) + 1), 0L, 4, null);
            int i13 = i11 + 3;
            fArr[i11 + 2] = r.j(jO2) + f12;
            i11 += 4;
            fArr[i13] = r.k(jO2) + f13;
        }
        return fArr;
    }

    @JvmOverloads
    @qd.l
    public static final x a(@qd.l x.a aVar) {
        Intrinsics.p(aVar, "<this>");
        return f(aVar, 0, 0.0f, 0.0f, 0.0f, 15, null);
    }

    @JvmOverloads
    @qd.l
    public static final x b(@qd.l x.a aVar, @g0(from = 3) int i10) {
        Intrinsics.p(aVar, "<this>");
        return f(aVar, i10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    @JvmOverloads
    @qd.l
    public static final x c(@qd.l x.a aVar, @g0(from = 3) int i10, float f10) {
        Intrinsics.p(aVar, "<this>");
        return f(aVar, i10, f10, 0.0f, 0.0f, 12, null);
    }

    @JvmOverloads
    @qd.l
    public static final x d(@qd.l x.a aVar, @g0(from = 3) int i10, float f10, float f11) {
        Intrinsics.p(aVar, "<this>");
        return f(aVar, i10, f10, f11, 0.0f, 8, null);
    }

    @JvmOverloads
    @qd.l
    public static final x e(@qd.l x.a aVar, @g0(from = 3) int i10, float f10, float f11, float f12) {
        Intrinsics.p(aVar, "<this>");
        if (i10 >= 3) {
            return y.m(i10, f10 / ((float) Math.cos(b0.i() / i10)), f11, f12, new c(f10, 0.0f, 2, null), null, 32, null);
        }
        throw new IllegalArgumentException("Circle must have at least three vertices");
    }

    public static /* synthetic */ x f(x.a aVar, int i10, float f10, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8;
        }
        if ((i11 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 8) != 0) {
            f12 = 0.0f;
        }
        return e(aVar, i10, f10, f11, f12);
    }

    @JvmOverloads
    @qd.l
    public static final x g(@qd.l x.a aVar) {
        Intrinsics.p(aVar, "<this>");
        return m(aVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
    }

    @JvmOverloads
    @qd.l
    public static final x h(@qd.l x.a aVar, float f10) {
        Intrinsics.p(aVar, "<this>");
        return m(aVar, f10, 0.0f, 0.0f, 0.0f, 0.0f, 30, null);
    }

    @JvmOverloads
    @qd.l
    public static final x i(@qd.l x.a aVar, float f10, float f11) {
        Intrinsics.p(aVar, "<this>");
        return m(aVar, f10, f11, 0.0f, 0.0f, 0.0f, 28, null);
    }

    @JvmOverloads
    @qd.l
    public static final x j(@qd.l x.a aVar, float f10, float f11, float f12) {
        Intrinsics.p(aVar, "<this>");
        return m(aVar, f10, f11, f12, 0.0f, 0.0f, 24, null);
    }

    @JvmOverloads
    @qd.l
    public static final x k(@qd.l x.a aVar, float f10, float f11, float f12, float f13) {
        Intrinsics.p(aVar, "<this>");
        return m(aVar, f10, f11, f12, f13, 0.0f, 16, null);
    }

    @JvmOverloads
    @qd.l
    public static final x l(@qd.l x.a aVar, float f10, float f11, float f12, float f13, float f14) {
        Intrinsics.p(aVar, "<this>");
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Pill shapes must have positive width and height");
        }
        float f15 = 2;
        float f16 = f10 / f15;
        float f17 = f11 / f15;
        float f18 = f16 + f13;
        float f19 = f17 + f14;
        float f20 = (-f16) + f13;
        float f21 = (-f17) + f14;
        return y.n(new float[]{f18, f19, f20, f19, f20, f21, f18, f21}, new c(Math.min(f16, f17), f12), null, f13, f14, 4, null);
    }

    public static /* synthetic */ x m(x.a aVar, float f10, float f11, float f12, float f13, float f14, int i10, Object obj) {
        float f15;
        float f16;
        float f17;
        float f18;
        x.a aVar2;
        float f19;
        if ((i10 & 1) != 0) {
            f10 = 2.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f13 = 0.0f;
        }
        if ((i10 & 16) != 0) {
            f15 = 0.0f;
            f18 = f12;
            f16 = f13;
            f19 = f10;
            f17 = f11;
            aVar2 = aVar;
        } else {
            f15 = f14;
            f16 = f13;
            f17 = f11;
            f18 = f12;
            aVar2 = aVar;
            f19 = f10;
        }
        return l(aVar2, f19, f17, f18, f16, f15);
    }

    @JvmOverloads
    @qd.l
    public static final x n(@qd.l x.a aVar) {
        Intrinsics.p(aVar, "<this>");
        return z(aVar, 0.0f, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2047, null);
    }

    @JvmOverloads
    @qd.l
    public static final x o(@qd.l x.a aVar, float f10) {
        Intrinsics.p(aVar, "<this>");
        return z(aVar, f10, 0.0f, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2046, null);
    }

    @JvmOverloads
    @qd.l
    public static final x p(@qd.l x.a aVar, float f10, float f11) {
        Intrinsics.p(aVar, "<this>");
        return z(aVar, f10, f11, 0, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2044, null);
    }

    @JvmOverloads
    @qd.l
    public static final x q(@qd.l x.a aVar, float f10, float f11, int i10) {
        Intrinsics.p(aVar, "<this>");
        return z(aVar, f10, f11, i10, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2040, null);
    }

    @JvmOverloads
    @qd.l
    public static final x r(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12) {
        Intrinsics.p(aVar, "<this>");
        return z(aVar, f10, f11, i10, f12, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2032, null);
    }

    @JvmOverloads
    @qd.l
    public static final x s(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 2016, null);
    }

    @JvmOverloads
    @qd.l
    public static final x t(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, cVar, null, 0.0f, 0.0f, 0.0f, 0.0f, 1984, null);
    }

    @JvmOverloads
    @qd.l
    public static final x u(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, cVar, list, 0.0f, 0.0f, 0.0f, 0.0f, 1920, null);
    }

    @JvmOverloads
    @qd.l
    public static final x v(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, cVar, list, f13, 0.0f, 0.0f, 0.0f, 1792, null);
    }

    @JvmOverloads
    @qd.l
    public static final x w(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, cVar, list, f13, f14, 0.0f, 0.0f, 1536, null);
    }

    @JvmOverloads
    @qd.l
    public static final x x(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14, float f15) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        return z(aVar, f10, f11, i10, f12, rounding, cVar, list, f13, f14, f15, 0.0f, 1024, null);
    }

    @JvmOverloads
    @qd.l
    public static final x y(@qd.l x.a aVar, float f10, float f11, int i10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f12, @qd.l c rounding, @qd.m c cVar, @qd.m List<c> list, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14, float f15, float f16) {
        List<c> arrayList;
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(rounding, "rounding");
        if (f10 <= 0.0f || f11 <= 0.0f) {
            throw new IllegalArgumentException("Pill shapes must have positive width and height");
        }
        if (f12 <= 0.0f || f12 > 1.0f) {
            throw new IllegalArgumentException("innerRadius must be between 0 and 1");
        }
        if (list != null || cVar == null) {
            arrayList = list;
        } else {
            IntRange intRangeW1 = RangesKt.W1(0, i10);
            arrayList = new ArrayList<>();
            Iterator<Integer> it = intRangeW1.iterator();
            while (it.hasNext()) {
                ((IntIterator) it).b();
                CollectionsKt.s0(arrayList, CollectionsKt.Q(rounding, cVar));
            }
        }
        return y.l(A(i10, f10, f11, f12, f13, f14, f15, f16), rounding, arrayList, f15, f16);
    }

    public static /* synthetic */ x z(x.a aVar, float f10, float f11, int i10, float f12, c cVar, c cVar2, List list, float f13, float f14, float f15, float f16, int i11, Object obj) {
        float f17;
        float f18;
        float f19;
        float f20;
        c cVar3;
        List list2;
        float f21;
        c cVar4;
        float f22;
        int i12;
        x.a aVar2;
        float f23;
        if ((i11 & 1) != 0) {
            f10 = 2.0f;
        }
        if ((i11 & 2) != 0) {
            f11 = 1.0f;
        }
        if ((i11 & 4) != 0) {
            i10 = 8;
        }
        if ((i11 & 8) != 0) {
            f12 = 0.5f;
        }
        if ((i11 & 16) != 0) {
            cVar = c.f46499d;
        }
        if ((i11 & 32) != 0) {
            cVar2 = null;
        }
        if ((i11 & 64) != 0) {
            list = null;
        }
        if ((i11 & 128) != 0) {
            f13 = 0.5f;
        }
        if ((i11 & 256) != 0) {
            f14 = 0.0f;
        }
        if ((i11 & 512) != 0) {
            f15 = 0.0f;
        }
        if ((i11 & 1024) != 0) {
            f17 = 0.0f;
            f20 = f14;
            f18 = f15;
            list2 = list;
            f19 = f13;
            cVar4 = cVar;
            cVar3 = cVar2;
            i12 = i10;
            f21 = f12;
            f23 = f10;
            f22 = f11;
            aVar2 = aVar;
        } else {
            f17 = f16;
            f18 = f15;
            f19 = f13;
            f20 = f14;
            cVar3 = cVar2;
            list2 = list;
            f21 = f12;
            cVar4 = cVar;
            f22 = f11;
            i12 = i10;
            aVar2 = aVar;
            f23 = f10;
        }
        return y(aVar2, f23, f22, i12, f21, cVar4, cVar3, list2, f19, f20, f18, f17);
    }
}