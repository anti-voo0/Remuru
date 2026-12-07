package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.n1;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.snapshots.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b$\u0010%RD\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R$\u0010\u000e\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R+\u0010\u001e\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R$\u0010\u001b\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b1\u0010*R+\u0010\u001f\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00108R\u0017\u0010=\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b \u0010;\u001a\u0004\b2\u0010<¨\u0006>"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/q0;", "", "", "initialIndices", "initialOffsets", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "targetIndex", "laneCount", "fillIndices", "<init>", "([I[ILkotlin/jvm/functions/Function2;)V", "indices", "a", "([I)I", "offsets", "b", "([I[I)I", "", "k", "([I[I)V", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "measureResult", "l", "(Landroidx/compose/foundation/lazy/staggeredgrid/k0;)V", "scrollOffsets", "m", "([I)V", "index", "scrollOffset", "h", "(II)V", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "n", "(Landroidx/compose/foundation/lazy/layout/t0;[I)[I", "Lkotlin/jvm/functions/Function2;", "value", "[I", "d", "()[I", "<set-?>", "c", "Landroidx/compose/runtime/c5;", "()I", "i", "(I)V", "g", "e", "f", "j", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/n1;", "Landroidx/compose/foundation/lazy/layout/n1;", "()Landroidx/compose/foundation/lazy/layout/n1;", "nearestRangeState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridScrollPosition.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,170:1\n78#2:171\n111#2,2:172\n78#2:174\n111#2,2:175\n13493#3,2:177\n118#4:179\n35#4,5:180\n119#4:185\n614#5,7:186\n614#5,7:193\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridScrollPosition.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScrollPosition\n*L\n37#1:171\n37#1:172,2\n44#1:174\n44#1:175,2\n49#1:177,2\n86#1:179\n86#1:180,5\n86#1:185\n93#1:186,7\n145#1:193,7\n*E\n"})
public final class q0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f12133i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function2<Integer, Integer, int[]> f12134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private int[] f12135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c5 f12136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private int[] f12137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final c5 f12138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Object f12140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final n1 f12141h;

    /* JADX WARN: Multi-variable type inference failed */
    public q0(@qd.l int[] iArr, @qd.l int[] iArr2, @qd.l Function2<? super Integer, ? super Integer, int[]> function2) {
        this.f12134a = function2;
        this.f12135b = iArr;
        this.f12136c = b8.b(a(iArr));
        this.f12137d = iArr2;
        this.f12138e = b8.b(b(iArr, iArr2));
        Integer numEn = ArraysKt.En(iArr);
        this.f12141h = new n1(numEn != null ? numEn.intValue() : 0, 90, 200);
    }

    private final int a(int[] iArr) {
        int i10 = Integer.MAX_VALUE;
        for (int i11 : iArr) {
            if (i11 <= 0) {
                return 0;
            }
            if (i10 > i11) {
                i10 = i11;
            }
        }
        if (i10 == Integer.MAX_VALUE) {
            return 0;
        }
        return i10;
    }

    private final int b(int[] iArr, int[] iArr2) {
        int iA = a(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < length; i10++) {
            if (iArr[i10] == iA) {
                iMin = Math.min(iMin, iArr2[i10]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    private final void i(int i10) {
        this.f12136c.o(i10);
    }

    private final void j(int i10) {
        this.f12138e.o(i10);
    }

    private final void k(int[] iArr, int[] iArr2) {
        this.f12135b = iArr;
        i(a(iArr));
        this.f12137d = iArr2;
        j(b(iArr, iArr2));
    }

    public final int c() {
        return this.f12136c.h();
    }

    @qd.l
    public final int[] d() {
        return this.f12135b;
    }

    @qd.l
    public final n1 e() {
        return this.f12141h;
    }

    public final int f() {
        return this.f12138e.h();
    }

    @qd.l
    public final int[] g() {
        return this.f12137d;
    }

    public final void h(int i10, int i11) {
        int[] iArrInvoke = this.f12134a.invoke(Integer.valueOf(i10), Integer.valueOf(this.f12135b.length));
        int length = iArrInvoke.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = i11;
        }
        k(iArrInvoke, iArr);
        this.f12141h.z(i10);
        this.f12140g = null;
    }

    public final void l(@qd.l k0 k0Var) {
        n0 n0Var;
        int iA = a(k0Var.p());
        List<n0> listI = k0Var.i();
        int size = listI.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                n0Var = null;
                break;
            }
            n0Var = listI.get(i10);
            if (n0Var.getIndex() == iA) {
                break;
            } else {
                i10++;
            }
        }
        n0 n0Var2 = n0Var;
        this.f12140g = n0Var2 != null ? n0Var2.getKey() : null;
        this.f12141h.z(iA);
        if (this.f12139f || k0Var.d() > 0) {
            this.f12139f = true;
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                k(k0Var.p(), k0Var.q());
                Unit unit = Unit.f107790a;
            } finally {
                aVar.z(mVarG, mVarM, function1L);
            }
        }
    }

    public final void m(@qd.l int[] iArr) {
        this.f12137d = iArr;
        j(b(this.f12135b, iArr));
    }

    @qd.l
    public final int[] n(@qd.l androidx.compose.foundation.lazy.layout.t0 t0Var, @qd.l int[] iArr) {
        Object obj = this.f12140g;
        Integer numFf = ArraysKt.ff(iArr, 0);
        int iA = androidx.compose.foundation.lazy.layout.u0.a(t0Var, obj, numFf != null ? numFf.intValue() : 0);
        if (ArraysKt.z8(iArr, iA)) {
            return iArr;
        }
        this.f12141h.z(iA);
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            int[] iArrInvoke = this.f12134a.invoke(Integer.valueOf(iA), Integer.valueOf(iArr.length));
            aVar.z(mVarG, mVarM, function1L);
            this.f12135b = iArrInvoke;
            i(a(iArrInvoke));
            return iArrInvoke;
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }
}