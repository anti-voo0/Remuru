package androidx.graphics.shapes;

import androidx.graphics.shapes.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Morph.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR&\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001e0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R,\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u001e0\u00118@X\u0081\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"Landroidx/graphics/shapes/n;", "", "Landroidx/graphics/shapes/x;", "start", "end", "<init>", "(Landroidx/graphics/shapes/x;Landroidx/graphics/shapes/x;)V", "", "bounds", "", "approximate", "d", "([FZ)[F", "f", "([F)[F", "", "progress", "", "Landroidx/graphics/shapes/d;", "a", "(F)Ljava/util/List;", "Landroidx/graphics/shapes/p;", "mutableCubic", "Lkotlin/Function1;", "", "callback", "h", "(FLandroidx/graphics/shapes/p;Lkotlin/jvm/functions/Function1;)V", "Landroidx/graphics/shapes/x;", "b", "Lkotlin/Pair;", "c", "Ljava/util/List;", "_morphMatch", "k", "()Ljava/util/List;", "l", "()V", "morphMatch", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMorph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph\n*L\n1#1,342:1\n173#1,10:343\n*S KotlinDebug\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph\n*L\n-1#1:343,10\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f46527d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x f46528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f46529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<Pair<d, d>> f46530c;

    /* JADX INFO: compiled from: Morph.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/graphics/shapes/n$a;", "", "<init>", "()V", "Landroidx/graphics/shapes/x;", "p1", "p2", "", "Lkotlin/Pair;", "Landroidx/graphics/shapes/d;", "a", "(Landroidx/graphics/shapes/x;Landroidx/graphics/shapes/x;)Ljava/util/List;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMorph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n+ 2 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,342:1\n108#2,4:343\n108#2,4:347\n108#2,4:351\n108#2,4:355\n108#2,4:359\n*S KotlinDebug\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n*L\n239#1:343,4\n284#1:347,4\n290#1:351,4\n297#1:355,4\n304#1:359,4\n*E\n"})
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        public final List<Pair<d, d>> a(@qd.l x p12, @qd.l x p22) {
            Pair<l.b, l.b> pairA;
            Pair<l.b, l.b> pairA2;
            Intrinsics.p(p12, "p1");
            Intrinsics.p(p22, "p2");
            l.a aVar = l.f46518f;
            l lVarA = aVar.a(new b(p12.g(), p12.h()), p12);
            l lVarA2 = aVar.a(new b(p22.g(), p22.h()), p22);
            f fVarC = h.c(lVarA.n(), lVarA2.n());
            float fA = fVarC.a(0.0f);
            l lVarL = lVarA2.l(fA);
            ArrayList arrayList = new ArrayList();
            l.b bVarB = (l.b) CollectionsKt.b3(lVarA, 0);
            l.b bVarB2 = (l.b) CollectionsKt.b3(lVarL, 0);
            int i10 = 1;
            int i11 = 1;
            while (bVarB != null && bVarB2 != null) {
                float fC = i10 == lVarA.c() ? 1.0f : bVarB.c();
                float fB = i11 == lVarL.c() ? 1.0f : fVarC.b(b0.m(bVarB2.c() + fA, 1.0f));
                float fMin = Math.min(fC, fB);
                float f10 = 1.0E-6f + fMin;
                if (fC > f10) {
                    pairA = bVarB.a(fMin);
                } else {
                    Pair<l.b, l.b> pair = new Pair<>(bVarB, CollectionsKt.b3(lVarA, i10));
                    i10++;
                    pairA = pair;
                }
                l.b bVarA = pairA.a();
                bVarB = pairA.b();
                if (fB > f10) {
                    pairA2 = bVarB2.a(b0.m(fVarC.a(fMin) - fA, 1.0f));
                } else {
                    Pair<l.b, l.b> pair2 = new Pair<>(bVarB2, CollectionsKt.b3(lVarL, i11));
                    i11++;
                    pairA2 = pair2;
                }
                l.b bVarA2 = pairA2.a();
                bVarB2 = pairA2.b();
                arrayList.add(new Pair(bVarA.b(), bVarA2.b()));
            }
            if (bVarB == null && bVarB2 == null) {
                return arrayList;
            }
            throw new IllegalArgumentException("Expected both Polygon's Cubic to be fully matched");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n(@qd.l x start, @qd.l x end) {
        Intrinsics.p(start, "start");
        Intrinsics.p(end, "end");
        this.f46528a = start;
        this.f46529b = end;
        this.f46530c = f46527d.a(start, end);
    }

    public static /* synthetic */ float[] e(n nVar, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        nVar.d(fArr, z10);
        return fArr;
    }

    public static /* synthetic */ float[] g(n nVar, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        nVar.f(fArr);
        return fArr;
    }

    public static void j(n nVar, float f10, p mutableCubic, Function1 callback, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            mutableCubic = new p();
        }
        Intrinsics.p(mutableCubic, "mutableCubic");
        Intrinsics.p(callback, "callback");
        int size = nVar.f46530c.size();
        for (int i11 = 0; i11 < size; i11++) {
            mutableCubic.y(nVar.f46530c.get(i11).e(), nVar.f46530c.get(i11).f(), f10);
            callback.invoke(mutableCubic);
        }
    }

    @PublishedApi
    public static /* synthetic */ void l() {
    }

    @JvmStatic
    @qd.l
    public static final List<Pair<d, d>> m(@qd.l x xVar, @qd.l x xVar2) {
        return f46527d.a(xVar, xVar2);
    }

    @qd.l
    public final List<d> a(float f10) {
        List listJ = CollectionsKt.j();
        int size = this.f46530c.size();
        d dVar = null;
        d dVar2 = null;
        int i10 = 0;
        while (i10 < size) {
            float[] fArr = new float[8];
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = b0.l(this.f46530c.get(i10).e().n()[i11], this.f46530c.get(i10).f().n()[i11], f10);
            }
            d dVar3 = new d(fArr);
            if (dVar2 == null) {
                dVar2 = dVar3;
            }
            if (dVar != null) {
                ((ListBuilder) listJ).add(dVar);
            }
            i10++;
            dVar = dVar3;
        }
        if (dVar != null && dVar2 != null) {
            ((ListBuilder) listJ).add(e.a(dVar.f(), dVar.g(), dVar.j(), dVar.k(), dVar.l(), dVar.m(), dVar2.f(), dVar2.g()));
        }
        return CollectionsKt.b(listJ);
    }

    @JvmOverloads
    @qd.l
    public final float[] b() {
        return e(this, null, false, 3, null);
    }

    @JvmOverloads
    @qd.l
    public final float[] c(@qd.l float[] bounds) {
        Intrinsics.p(bounds, "bounds");
        return e(this, bounds, false, 2, null);
    }

    @JvmOverloads
    @qd.l
    public final float[] d(@qd.l float[] bounds, boolean z10) {
        Intrinsics.p(bounds, "bounds");
        this.f46528a.c(bounds, z10);
        float f10 = bounds[0];
        float f11 = bounds[1];
        float f12 = bounds[2];
        float f13 = bounds[3];
        this.f46529b.c(bounds, z10);
        bounds[0] = Math.min(f10, bounds[0]);
        bounds[1] = Math.min(f11, bounds[1]);
        bounds[2] = Math.max(f12, bounds[2]);
        bounds[3] = Math.max(f13, bounds[3]);
        return bounds;
    }

    @qd.l
    public final float[] f(@qd.l float[] bounds) {
        Intrinsics.p(bounds, "bounds");
        this.f46528a.e(bounds);
        float f10 = bounds[0];
        float f11 = bounds[1];
        float f12 = bounds[2];
        float f13 = bounds[3];
        this.f46529b.e(bounds);
        bounds[0] = Math.min(f10, bounds[0]);
        bounds[1] = Math.min(f11, bounds[1]);
        bounds[2] = Math.max(f12, bounds[2]);
        bounds[3] = Math.max(f13, bounds[3]);
        return bounds;
    }

    @JvmOverloads
    public final void h(float f10, @qd.l p mutableCubic, @qd.l Function1<? super p, Unit> callback) {
        Intrinsics.p(mutableCubic, "mutableCubic");
        Intrinsics.p(callback, "callback");
        int size = this.f46530c.size();
        for (int i10 = 0; i10 < size; i10++) {
            mutableCubic.y(this.f46530c.get(i10).e(), this.f46530c.get(i10).f(), f10);
            callback.invoke(mutableCubic);
        }
    }

    @JvmOverloads
    public final void i(float f10, @qd.l Function1<? super p, Unit> callback) {
        Intrinsics.p(callback, "callback");
        p pVar = new p();
        int size = this.f46530c.size();
        for (int i10 = 0; i10 < size; i10++) {
            pVar.y(this.f46530c.get(i10).e(), this.f46530c.get(i10).f(), f10);
            callback.invoke(pVar);
        }
    }

    @qd.l
    public final List<Pair<d, d>> k() {
        return this.f46530c;
    }
}