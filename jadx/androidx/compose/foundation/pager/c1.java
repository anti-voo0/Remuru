package androidx.compose.foundation.pager;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u001dR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010.R\u0017\u00103\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Landroidx/compose/foundation/pager/c1;", "", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/pager/o1;", "state", "<init>", "(IFLandroidx/compose/foundation/pager/o1;)V", "page", "offsetFraction", "", "j", "(IF)V", "Landroidx/compose/foundation/pager/z0;", "measureResult", "l", "(Landroidx/compose/foundation/pager/z0;)V", "index", "g", "Landroidx/compose/foundation/pager/q0;", "itemProvider", "f", "(Landroidx/compose/foundation/pager/q0;I)I", "k", "(F)V", "delta", "a", "(I)V", "Landroidx/compose/foundation/pager/o1;", "e", "()Landroidx/compose/foundation/pager/o1;", "<set-?>", "b", "Landroidx/compose/runtime/c5;", "()I", "h", "c", "Landroidx/compose/runtime/b5;", "()F", "i", "", "d", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownCurrentPageKey", "Landroidx/compose/foundation/lazy/layout/n1;", "Landroidx/compose/foundation/lazy/layout/n1;", "()Landroidx/compose/foundation/lazy/layout/n1;", "nearestRangeState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPagerScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPositionKt\n*L\n1#1,137:1\n78#2:138\n111#2,2:139\n80#3:141\n113#3,2:142\n127#4,4:144\n*S KotlinDebug\n*F\n+ 1 PagerScrollPosition.kt\nandroidx/compose/foundation/pager/PagerScrollPosition\n*L\n37#1:138\n37#1:139,2\n40#1:141\n40#1:142,2\n106#1:144,4\n*E\n"})
public final class c1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12353g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f12354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c5 f12355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b5 f12356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Object f12358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.n1 f12359f;

    public c1(int i10, float f10, @qd.l o1 o1Var) {
        this.f12354a = o1Var;
        this.f12355b = b8.b(i10);
        this.f12356c = a6.b(f10);
        this.f12359f = new androidx.compose.foundation.lazy.layout.n1(i10, 30, 100);
    }

    private final void h(int i10) {
        this.f12355b.o(i10);
    }

    private final void i(float f10) {
        this.f12356c.A(f10);
    }

    private final void j(int i10, float f10) {
        h(i10);
        this.f12359f.z(i10);
        i(f10);
    }

    public final void a(int i10) {
        i(this.f12356c.d() + (this.f12354a.f0() == 0 ? 0.0f : i10 / this.f12354a.f0()));
    }

    public final int b() {
        return this.f12355b.h();
    }

    public final float c() {
        return this.f12356c.d();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.n1 d() {
        return this.f12359f;
    }

    @qd.l
    public final o1 e() {
        return this.f12354a;
    }

    public final int f(@qd.l q0 q0Var, int i10) {
        int iA = androidx.compose.foundation.lazy.layout.u0.a(q0Var, this.f12358e, i10);
        if (i10 != iA) {
            h(iA);
            this.f12359f.z(i10);
        }
        return iA;
    }

    public final void g(int i10, float f10) {
        j(i10, f10);
        this.f12358e = null;
    }

    public final void k(float f10) {
        i(f10);
    }

    public final void l(@qd.l z0 z0Var) {
        n nVarM = z0Var.m();
        this.f12358e = nVarM != null ? nVarM.getKey() : null;
        if (this.f12357d || !z0Var.X().isEmpty()) {
            this.f12357d = true;
            n nVarM2 = z0Var.m();
            j(nVarM2 != null ? nVarM2.getIndex() : 0, z0Var.n());
        }
    }

    public /* synthetic */ c1(int i10, float f10, o1 o1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, o1Var);
    }
}