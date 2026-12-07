package androidx.graphics.shapes;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedPolygon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001!B'\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b)\u0010(R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010$¨\u0006."}, d2 = {"Landroidx/graphics/shapes/x;", "", "", "Landroidx/graphics/shapes/g;", "features", "", "centerX", "centerY", "<init>", "(Ljava/util/List;FF)V", "Landroidx/graphics/shapes/s;", "f", "l", "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/x;", "k", "()Landroidx/graphics/shapes/x;", "", "toString", "()Ljava/lang/String;", "", "bounds", "e", "([F)[F", "", "approximate", "c", "([FZ)[F", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/util/List;", "j", "()Ljava/util/List;", "b", "F", "g", "()F", "h", "Landroidx/graphics/shapes/d;", "d", "i", "cubics", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundedPolygon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedPolygon.kt\nandroidx/graphics/shapes/RoundedPolygon\n+ 2 Utils.kt\nandroidx/graphics/shapes/Utils\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,686:1\n108#2,4:687\n108#2,4:691\n108#2,4:695\n1#3:699\n*S KotlinDebug\n*F\n+ 1 RoundedPolygon.kt\nandroidx/graphics/shapes/RoundedPolygon\n*L\n93#1:687,4\n96#1:691,4\n101#1:695,4\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f46547e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<g> f46548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f46549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f46550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<d> f46551d;

    /* JADX INFO: compiled from: RoundedPolygon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/graphics/shapes/x$a;", "", "<init>", "()V", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RoundedPolygon.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "x", "y", "Landroidx/collection/t;", "Landroidx/graphics/shapes/TransformResult;", "<anonymous>", "(FF)Landroidx/collection/t;"}, k = 3, mv = {1, 8, 0})
    static final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f46552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f46553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f46554c;

        b(float f10, float f11, float f12) {
            this.f46552a = f10;
            this.f46553b = f11;
            this.f46554c = f12;
        }

        @Override // androidx.graphics.shapes.s
        public final long a(float f10, float f11) {
            float f12 = f10 + this.f46552a;
            float f13 = this.f46553b;
            return androidx.collection.t.d(f12 / f13, (f11 + this.f46554c) / f13);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(@qd.l List<? extends g> features, float f10, float f11) {
        List<d> listU;
        List<d> listU2;
        d dVar;
        List<d> listA;
        Intrinsics.p(features, "features");
        this.f46548a = features;
        this.f46549b = f10;
        this.f46550c = f11;
        List listJ = CollectionsKt.j();
        int i10 = 0;
        d dVar2 = null;
        if (features.size() <= 0 || ((g) features.get(0)).a().size() != 3) {
            listU = null;
            listU2 = null;
        } else {
            Pair<d, d> pairR = ((g) features.get(0)).a().get(1).r(0.5f);
            d dVarA = pairR.a();
            d dVarB = pairR.b();
            listU2 = CollectionsKt.U(((g) features.get(0)).a().get(0), dVarA);
            listU = CollectionsKt.U(dVarB, ((g) features.get(0)).a().get(2));
        }
        int size = features.size();
        if (size >= 0) {
            int i11 = 0;
            d dVar3 = null;
            while (true) {
                if (i11 == 0 && listU != null) {
                    listA = listU;
                } else if (i11 != this.f46548a.size()) {
                    listA = this.f46548a.get(i11).a();
                } else if (listU2 == null) {
                    break;
                } else {
                    listA = listU2;
                }
                int size2 = listA.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    d dVar4 = listA.get(i12);
                    if (!dVar4.x()) {
                        if (dVar3 != null) {
                            ((ListBuilder) listJ).add(dVar3);
                        }
                        if (dVar2 == null) {
                            dVar2 = dVar4;
                            dVar3 = dVar2;
                        } else {
                            dVar3 = dVar4;
                        }
                    } else if (dVar3 != null) {
                        dVar3.n()[6] = dVar4.h();
                        dVar3.n()[7] = dVar4.i();
                    }
                }
                if (i11 == size) {
                    break;
                } else {
                    i11++;
                }
            }
            dVar = dVar2;
            dVar2 = dVar3;
        } else {
            dVar = null;
        }
        if (dVar2 != null && dVar != null) {
            ((ListBuilder) listJ).add(e.a(dVar2.f(), dVar2.g(), dVar2.j(), dVar2.k(), dVar2.l(), dVar2.m(), dVar.f(), dVar.g()));
        }
        List<d> listB = CollectionsKt.b(listJ);
        this.f46551d = listB;
        Object objA = androidx.appcompat.view.menu.d.a(listB, 1);
        int size3 = listB.size();
        while (i10 < size3) {
            d dVar5 = this.f46551d.get(i10);
            d dVar6 = (d) objA;
            if (Math.abs(dVar5.f() - dVar6.h()) > 1.0E-4f || Math.abs(dVar5.g() - dVar6.i()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i10++;
            objA = dVar5;
        }
    }

    public static /* synthetic */ float[] d(x xVar, float[] fArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        xVar.c(fArr, z10);
        return fArr;
    }

    public static /* synthetic */ float[] f(x xVar, float[] fArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fArr = new float[4];
        }
        xVar.e(fArr);
        return fArr;
    }

    @JvmOverloads
    @qd.l
    public final float[] a() {
        return d(this, null, false, 3, null);
    }

    @JvmOverloads
    @qd.l
    public final float[] b(@qd.l float[] bounds) {
        Intrinsics.p(bounds, "bounds");
        return d(this, bounds, false, 2, null);
    }

    @JvmOverloads
    @qd.l
    public final float[] c(@qd.l float[] bounds, boolean z10) {
        Intrinsics.p(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.f46551d.size();
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            this.f46551d.get(i10).a(bounds, z10);
            fMin = Math.min(fMin, bounds[0]);
            fMin2 = Math.min(fMin2, bounds[1]);
            fMax = Math.max(fMax, bounds[2]);
            fMax2 = Math.max(fMax2, bounds[3]);
        }
        bounds[0] = fMin;
        bounds[1] = fMin2;
        bounds[2] = fMax;
        bounds[3] = fMax2;
        return bounds;
    }

    @qd.l
    public final float[] e(@qd.l float[] bounds) {
        Intrinsics.p(bounds, "bounds");
        if (bounds.length < 4) {
            throw new IllegalArgumentException("Required bounds size of 4");
        }
        int size = this.f46551d.size();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = this.f46551d.get(i10);
            float f10 = b0.f(dVar.f() - this.f46549b, dVar.g() - this.f46550c);
            long jP = dVar.p(0.5f);
            fMax = Math.max(fMax, Math.max(f10, b0.f(r.j(jP) - this.f46549b, r.k(jP) - this.f46550c)));
        }
        float fSqrt = (float) Math.sqrt(fMax);
        float f11 = this.f46549b;
        bounds[0] = f11 - fSqrt;
        float f12 = this.f46550c;
        bounds[1] = f12 - fSqrt;
        bounds[2] = f11 + fSqrt;
        bounds[3] = f12 + fSqrt;
        return bounds;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return Intrinsics.g(this.f46548a, ((x) obj).f46548a);
        }
        return false;
    }

    public final float g() {
        return this.f46549b;
    }

    public final float h() {
        return this.f46550c;
    }

    public int hashCode() {
        return this.f46548a.hashCode();
    }

    @qd.l
    public final List<d> i() {
        return this.f46551d;
    }

    @qd.l
    public final List<g> j() {
        return this.f46548a;
    }

    @qd.l
    public final x k() {
        float[] fArrD = d(this, null, false, 3, null);
        float f10 = fArrD[2] - fArrD[0];
        float f11 = fArrD[3] - fArrD[1];
        float fMax = Math.max(f10, f11);
        float f12 = 2;
        return l(new b(((fMax - f10) / f12) - fArrD[0], fMax, ((fMax - f11) / f12) - fArrD[1]));
    }

    @qd.l
    public final x l(@qd.l s f10) {
        Intrinsics.p(f10, "f");
        long jQ = r.q(androidx.collection.t.d(this.f46549b, this.f46550c), f10);
        List listJ = CollectionsKt.j();
        int size = this.f46548a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ListBuilder) listJ).add(this.f46548a.get(i10).b(f10));
        }
        return new x(CollectionsKt.b(listJ), r.j(jQ), r.k(jQ));
    }

    @qd.l
    public String toString() {
        return "[RoundedPolygon. Cubics = " + CollectionsKt.r3(this.f46551d, null, null, null, 0, null, null, 63, null) + " || Features = " + CollectionsKt.r3(this.f46548a, null, null, null, 0, null, null, 63, null) + " || Center = (" + this.f46549b + ", " + this.f46550c + ")]";
    }
}