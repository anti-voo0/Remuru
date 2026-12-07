package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.a9;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutMeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0015*\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0014*\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0014*\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010!\u001a\u00020\u0014*\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0013\u0010$\u001a\u00020#*\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\"*\u00020#H\u0016¢\u0006\u0004\b&\u0010%JM\u00102\u001a\u0002012\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0)2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,¢\u0006\u0002\b/H\u0096\u0001¢\u0006\u0004\b2\u00103Jh\u00106\u001a\u0002012\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0)2\u0019\u00105\u001a\u0015\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020.\u0018\u00010,¢\u0006\u0002\b/2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0,¢\u0006\u0002\b/H\u0096\u0001¢\u0006\u0004\b6\u00107J\u0014\u00108\u001a\u00020\u001a*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b8\u0010\u001cJ\u0014\u00109\u001a\u00020\u001a*\u00020\u0014H\u0097\u0001¢\u0006\u0004\b9\u0010\u0017J\u0014\u0010:\u001a\u00020\t*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b:\u0010;J\u0014\u0010<\u001a\u00020\t*\u00020\u0014H\u0097\u0001¢\u0006\u0004\b<\u0010=J\u0014\u0010@\u001a\u00020?*\u00020>H\u0097\u0001¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR \u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0014\u0010S\u001a\u00020P8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010Y\u001a\u00020\u001a8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bB\u0010XR\u0014\u0010[\u001a\u00020\u001a8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010X¨\u0006\\"}, d2 = {"Landroidx/compose/foundation/lazy/layout/i1;", "Landroidx/compose/foundation/lazy/layout/g1;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/foundation/lazy/layout/p0;", "itemContentFactory", "Landroidx/compose/ui/layout/n3;", "subcomposeMeasureScope", "<init>", "(Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/n3;)V", "", "index", "", "Landroidx/compose/ui/layout/e1;", "Na", "(I)Ljava/util/List;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Q1", "(IJ)Ljava/util/List;", "Landroidx/compose/ui/unit/a0;", "Landroidx/compose/ui/unit/i;", "H", "(J)F", "I4", "(I)F", "", "K4", "(F)F", "I1", "(F)J", "F1", "(I)J", "i0", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "k9", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/f3;", "rulers", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "va", "s8", "f8", "(F)I", "Ha", "(J)I", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "a", "Landroidx/compose/foundation/lazy/layout/p0;", "b", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/foundation/lazy/layout/t0;", "c", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "Landroidx/collection/a2;", "d", "Landroidx/collection/a2;", "placeablesCache", "e", "measurablesCache", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "", "M7", "()Z", "isLookingAhead", "()F", "density", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLazyLayoutMeasureScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutMeasureScope.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class i1 implements g1, androidx.compose.ui.layout.h1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11493f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f11494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.n3 f11495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t0 f11496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<List<androidx.compose.ui.layout.t2>> f11497d = androidx.collection.r0.j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<List<androidx.compose.ui.layout.e1>> f11498e = androidx.collection.r0.j();

    public i1(@qd.l p0 p0Var, @qd.l androidx.compose.ui.layout.n3 n3Var) {
        this.f11494a = p0Var;
        this.f11495b = n3Var;
        this.f11496c = p0Var.d().invoke();
    }

    @Override // androidx.compose.ui.unit.e
    public long E5(long j10) {
        return this.f11495b.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    public long F1(int i10) {
        return this.f11495b.F1(i10);
    }

    @Override // androidx.compose.ui.unit.o
    public float H(long j10) {
        return this.f11495b.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int Ha(long j10) {
        return this.f11495b.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    public long I1(float f10) {
        return this.f11495b.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    public float I4(int i10) {
        return this.f11495b.I4(i10);
    }

    @Override // androidx.compose.ui.unit.e
    public float K4(float f10) {
        return this.f11495b.K4(f10);
    }

    @Override // androidx.compose.ui.layout.b0
    public boolean M7() {
        return this.f11495b.M7();
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public androidx.compose.ui.layout.g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super androidx.compose.ui.layout.f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
        return this.f11495b.Ma(i10, i11, map, function1, function12);
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    @qd.l
    public List<androidx.compose.ui.layout.e1> Na(int i10) {
        List<androidx.compose.ui.layout.e1> list = (List) this.f11498e.n(i10);
        if (list != null) {
            return list;
        }
        Object objG0 = this.f11496c.g0(i10);
        List<androidx.compose.ui.layout.e1> listW6 = this.f11495b.w6(objG0, this.f11494a.b(i10, objG0, this.f11496c.i0(i10)));
        this.f11498e.j0(i10, listW6);
        return listW6;
    }

    @Override // androidx.compose.ui.unit.e
    public long O0(long j10) {
        return this.f11495b.O0(j10);
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    @Deprecated(message = "Please use compose and measure")
    @qd.l
    public List<androidx.compose.ui.layout.t2> Q1(int i10, long j10) {
        List<androidx.compose.ui.layout.t2> list = (List) this.f11497d.n(i10);
        if (list != null) {
            return list;
        }
        Object objG0 = this.f11496c.g0(i10);
        List<androidx.compose.ui.layout.e1> listW6 = this.f11495b.w6(objG0, this.f11494a.b(i10, objG0, this.f11496c.i0(i10)));
        int size = listW6.size();
        ArrayList arrayList = new ArrayList(size);
        int iA = 0;
        while (iA < size) {
            iA = h1.a(listW6.get(iA), j10, arrayList, iA, 1);
        }
        this.f11497d.j0(i10, arrayList);
        return arrayList;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f11495b.U4(lVar);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f11495b.a();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int f8(float f10) {
        return this.f11495b.f8(f10);
    }

    @Override // androidx.compose.ui.layout.b0
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return this.f11495b.getLayoutDirection();
    }

    @Override // androidx.compose.ui.unit.o
    public long i0(float f10) {
        return this.f11495b.i0(f10);
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public androidx.compose.ui.layout.g1 k9(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.l Function1<? super t2.a, Unit> function1) {
        return this.f11495b.k9(i10, i11, map, function1);
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f11495b.s0();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float s8(long j10) {
        return this.f11495b.s8(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float va(float f10) {
        return this.f11495b.va(f10);
    }
}