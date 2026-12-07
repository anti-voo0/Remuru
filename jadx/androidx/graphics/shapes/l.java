package androidx.graphics.shapes;

import androidx.collection.s1;
import androidx.graphics.shapes.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PolygonMeasure.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0000\u0018\u0000 \u001f2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002 !B5\b\u0012\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\t\u001a\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001d¨\u0006\""}, d2 = {"Landroidx/graphics/shapes/l;", "Lkotlin/collections/AbstractList;", "Landroidx/graphics/shapes/l$b;", "Landroidx/graphics/shapes/m;", "measurer", "", "Landroidx/graphics/shapes/u;", "features", "Landroidx/graphics/shapes/d;", "cubics", "Landroidx/collection/w;", "outlineProgress", "<init>", "(Landroidx/graphics/shapes/m;Ljava/util/List;Ljava/util/List;Landroidx/collection/w;)V", "", "cuttingPoint", "l", "(F)Landroidx/graphics/shapes/l;", "", "index", "m", "(I)Landroidx/graphics/shapes/l$b;", "c", "Landroidx/graphics/shapes/m;", "d", "Ljava/util/List;", "e", "n", "()Ljava/util/List;", "()I", "size", "f", "a", "b", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPolygonMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,353:1\n1#2:354\n350#3,7:355\n108#4,4:362\n*S KotlinDebug\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon\n*L\n169#1:355,7\n182#1:362,4\n*E\n"})
public final class l extends AbstractList<b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f46518f = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f46519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<b> f46520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<u> f46521e;

    /* JADX INFO: compiled from: PolygonMeasure.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/graphics/shapes/l$a;", "", "<init>", "()V", "Landroidx/graphics/shapes/m;", "measurer", "Landroidx/graphics/shapes/x;", "polygon", "Landroidx/graphics/shapes/l;", "a", "(Landroidx/graphics/shapes/m;Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/l;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPolygonMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,353:1\n2949#2:354\n2847#2,3:355\n2850#2,6:359\n1#3:358\n108#4,4:365\n*S KotlinDebug\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n*L\n259#1:354\n259#1:355,3\n259#1:359,6\n259#1:358\n275#1:365,4\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final l a(@qd.l m measurer, @qd.l x polygon) {
            List listL;
            Intrinsics.p(measurer, "measurer");
            Intrinsics.p(polygon, "polygon");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = polygon.j().size();
            for (int i10 = 0; i10 < size; i10++) {
                g gVar = polygon.j().get(i10);
                int size2 = gVar.a().size();
                for (int i11 = 0; i11 < size2; i11++) {
                    if ((gVar instanceof g.a) && i11 == gVar.a().size() / 2) {
                        arrayList2.add(new Pair(gVar, Integer.valueOf(arrayList.size())));
                    }
                    arrayList.add(gVar.a().get(i11));
                }
            }
            Float fValueOf = Float.valueOf(0.0f);
            int iD0 = CollectionsKt.d0(arrayList, 9);
            if (iD0 == 0) {
                listL = CollectionsKt.l(fValueOf);
            } else {
                ArrayList arrayList3 = new ArrayList(iD0 + 1);
                arrayList3.add(fValueOf);
                int size3 = arrayList.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    float fFloatValue = fValueOf.floatValue();
                    float fB = measurer.b((d) obj);
                    if (fB < 0.0f) {
                        throw new IllegalArgumentException("Measured cubic is expected to be greater or equal to zero");
                    }
                    Unit unit = Unit.f107790a;
                    fValueOf = Float.valueOf(fFloatValue + fB);
                    arrayList3.add(fValueOf);
                }
                listL = arrayList3;
            }
            float fFloatValue2 = ((Number) CollectionsKt.u3(listL)).floatValue();
            s1 s1Var = new s1(listL.size(), null);
            int size4 = listL.size();
            for (int i13 = 0; i13 < size4; i13++) {
                s1Var.b0(((Number) listL.get(i13)).floatValue() / fFloatValue2);
            }
            List listJ = CollectionsKt.j();
            int size5 = arrayList2.size();
            for (int i14 = 0; i14 < size5; i14++) {
                int iIntValue = ((Number) ((Pair) arrayList2.get(i14)).f()).intValue();
                ((ListBuilder) listJ).add(new u((s1Var.w(iIntValue + 1) + s1Var.w(iIntValue)) / 2, (g) ((Pair) arrayList2.get(i14)).e()));
            }
            return new l(measurer, CollectionsKt.b(listJ), arrayList, s1Var, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: PolygonMeasure.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u000f\u001a\u0016\u0012\b\u0012\u00060\u0000R\u00020\u000e\u0012\b\u0012\u00060\u0000R\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/graphics/shapes/l$b;", "", "Landroidx/graphics/shapes/d;", "cubic", "", "startOutlineProgress", "endOutlineProgress", "<init>", "(Landroidx/graphics/shapes/l;Landroidx/graphics/shapes/d;FF)V", "", "f", "(FF)V", "cutOutlineProgress", "Lkotlin/Pair;", "Landroidx/graphics/shapes/l;", "a", "(F)Lkotlin/Pair;", "", "toString", "()Ljava/lang/String;", "Landroidx/graphics/shapes/d;", "b", "()Landroidx/graphics/shapes/d;", "F", "d", "()F", "measuredSize", "<set-?>", "c", "e", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPolygonMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$MeasuredCubic\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,353:1\n1#2:354\n108#3,4:355\n*S KotlinDebug\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$MeasuredCubic\n*L\n128#1:355,4\n*E\n"})
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final d f46522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f46523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f46524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f46525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l f46526e;

        public b(@qd.l l lVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) d cubic, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, float f11) {
            Intrinsics.p(cubic, "cubic");
            this.f46526e = lVar;
            this.f46522a = cubic;
            if (f11 < f10) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.f46523b = lVar.f46519c.b(cubic);
            this.f46524c = f10;
            this.f46525d = f11;
        }

        public static /* synthetic */ void g(b bVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = bVar.f46524c;
            }
            if ((i10 & 2) != 0) {
                f11 = bVar.f46525d;
            }
            bVar.f(f10, f11);
        }

        @qd.l
        public final Pair<b, b> a(float f10) {
            float fH = RangesKt.H(f10, this.f46524c, this.f46525d);
            float f11 = this.f46525d;
            float f12 = this.f46524c;
            float fA = this.f46526e.f46519c.a(this.f46522a, ((fH - f12) / (f11 - f12)) * this.f46523b);
            if (0.0f > fA || fA > 1.0f) {
                throw new IllegalArgumentException("Cubic cut point is expected to be between 0 and 1");
            }
            Pair pairR = this.f46522a.r(fA);
            return new Pair<>(new b(this.f46526e, (d) pairR.a(), this.f46524c, fH), new b(this.f46526e, (d) pairR.b(), fH, this.f46525d));
        }

        @qd.l
        public final d b() {
            return this.f46522a;
        }

        public final float c() {
            return this.f46525d;
        }

        public final float d() {
            return this.f46523b;
        }

        public final float e() {
            return this.f46524c;
        }

        public final void f(float f10, float f11) {
            if (f11 < f10) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            this.f46524c = f10;
            this.f46525d = f11;
        }

        @qd.l
        public String toString() {
            return "MeasuredCubic(outlineProgress=[" + this.f46524c + " .. " + this.f46525d + "], size=" + this.f46523b + ", cubic=" + this.f46522a + ')';
        }
    }

    public /* synthetic */ l(m mVar, List list, List list2, androidx.collection.w wVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, list, list2, wVar);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f46520d.size();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof b) {
            return super.contains((b) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof b) {
            return super.indexOf((b) obj);
        }
        return -1;
    }

    public /* bridge */ boolean j(b bVar) {
        return super.contains(bVar);
    }

    @qd.l
    public final l l(float f10) {
        float fM;
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException("Cutting point is expected to be between 0 and 1");
        }
        if (f10 < 1.0E-4f) {
            return this;
        }
        Iterator<b> it = this.f46520d.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            b next = it.next();
            float fE = next.e();
            if (f10 <= next.c() && fE <= f10) {
                break;
            }
            i10++;
        }
        Pair<b, b> pairA = this.f46520d.get(i10).a(f10);
        b bVarA = pairA.a();
        List listU = CollectionsKt.U(pairA.b().b());
        int size = this.f46520d.size();
        for (int i11 = 1; i11 < size; i11++) {
            List<b> list = this.f46520d;
            ((ArrayList) listU).add(list.get((i11 + i10) % list.size()).b());
        }
        ((ArrayList) listU).add(bVarA.b());
        s1 s1Var = new s1(this.f46520d.size() + 2, null);
        int size2 = this.f46520d.size() + 2;
        for (int i12 = 0; i12 < size2; i12++) {
            if (i12 == 0) {
                fM = 0.0f;
            } else if (i12 == this.f46520d.size() + 1) {
                fM = 1.0f;
            } else {
                fM = b0.m(this.f46520d.get(((i10 + i12) - 1) % this.f46520d.size()).c() - f10, 1.0f);
            }
            s1Var.b0(fM);
        }
        List listJ = CollectionsKt.j();
        int size3 = this.f46521e.size();
        for (int i13 = 0; i13 < size3; i13++) {
            ((ListBuilder) listJ).add(new u(b0.m(this.f46521e.get(i13).f() - f10, 1.0f), this.f46521e.get(i13).e()));
        }
        return new l(this.f46519c, CollectionsKt.b(listJ), listU, s1Var);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof b) {
            return super.lastIndexOf((b) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @qd.l
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public b get(int i10) {
        return this.f46520d.get(i10);
    }

    @qd.l
    public final List<u> n() {
        return this.f46521e;
    }

    public /* bridge */ int o(b bVar) {
        return super.indexOf(bVar);
    }

    public /* bridge */ int q(b bVar) {
        return super.lastIndexOf(bVar);
    }

    private l(m mVar, List<u> list, List<? extends d> list2, androidx.collection.w wVar) {
        if (wVar.f6270b != list2.size() + 1) {
            throw new IllegalArgumentException("Outline progress size is expected to be the cubics size + 1");
        }
        if (wVar.m() != 0.0f) {
            throw new IllegalArgumentException("First outline progress value is expected to be zero");
        }
        if (wVar.V() != 1.0f) {
            throw new IllegalArgumentException("Last outline progress value is expected to be one");
        }
        this.f46519c = mVar;
        this.f46521e = list;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i10 = 0;
        float fW = 0.0f;
        while (i10 < size) {
            int i11 = i10 + 1;
            if (wVar.w(i11) - wVar.w(i10) > 1.0E-4f) {
                arrayList.add(new b(this, list2.get(i10), fW, wVar.w(i11)));
                fW = wVar.w(i11);
            }
            i10 = i11;
        }
        b.g((b) arrayList.get(CollectionsKt.L(arrayList)), 0.0f, 1.0f, 1, null);
        this.f46520d = arrayList;
    }
}