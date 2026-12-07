package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001d\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u0010R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u0010R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0017\u0010&\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/lazy/grid/i1;", "", "", "initialIndex", "initialScrollOffset", "<init>", "(II)V", "index", "scrollOffset", "", "g", "Landroidx/compose/foundation/lazy/grid/v0;", "measureResult", "h", "(Landroidx/compose/foundation/lazy/grid/v0;)V", "i", "(I)V", "d", "Landroidx/compose/foundation/lazy/grid/z;", "itemProvider", "j", "(Landroidx/compose/foundation/lazy/grid/z;I)I", "<set-?>", "a", "Landroidx/compose/runtime/c5;", "()I", "e", "b", "c", "f", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/n1;", "Landroidx/compose/foundation/lazy/layout/n1;", "()Landroidx/compose/foundation/lazy/layout/n1;", "nearestRangeState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridScrollPosition.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,126:1\n78#2:127\n111#2,2:128\n78#2:130\n111#2,2:131\n51#3,4:133\n51#3,4:137\n97#3,4:141\n*S KotlinDebug\n*F\n+ 1 LazyGridScrollPosition.kt\nandroidx/compose/foundation/lazy/grid/LazyGridScrollPosition\n*L\n33#1:127\n33#1:128,2\n36#1:130\n36#1:131,2\n60#1:133,4\n70#1:137,4\n111#1:141,4\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10929f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c5 f10930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c5 f10931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Object f10933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.n1 f10934e;

    /* JADX WARN: Illegal instructions before constructor call */
    public i1() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    private final void e(int i10) {
        this.f10930a.o(i10);
    }

    private final void f(int i10) {
        this.f10931b.o(i10);
    }

    private final void g(int i10, int i11) {
        if (!(((float) i10) >= 0.0f)) {
            androidx.compose.foundation.internal.g.g("Index should be non-negative");
        }
        e(i10);
        this.f10934e.z(i10);
        f(i11);
    }

    public final int a() {
        return this.f10930a.h();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.n1 b() {
        return this.f10934e;
    }

    public final int c() {
        return this.f10931b.h();
    }

    public final void d(int i10, int i11) {
        g(i10, i11);
        this.f10933d = null;
    }

    public final void h(@qd.l v0 v0Var) {
        w0[] w0VarArrB;
        w0 w0Var;
        w0[] w0VarArrB2;
        w0 w0Var2;
        z0 z0VarR = v0Var.r();
        this.f10933d = (z0VarR == null || (w0VarArrB2 = z0VarR.b()) == null || (w0Var2 = (w0) ArraysKt.Fc(w0VarArrB2)) == null) ? null : w0Var2.getKey();
        if (this.f10932c || v0Var.d() > 0) {
            this.f10932c = true;
            int iS = v0Var.s();
            int index = 0;
            if (!(((float) iS) >= 0.0f)) {
                androidx.compose.foundation.internal.g.i("scrollOffset should be non-negative (" + iS + ')');
            }
            z0 z0VarR2 = v0Var.r();
            if (z0VarR2 != null && (w0VarArrB = z0VarR2.b()) != null && (w0Var = (w0) ArraysKt.Fc(w0VarArrB)) != null) {
                index = w0Var.getIndex();
            }
            g(index, iS);
        }
    }

    public final void i(int i10) {
        if (!(((float) i10) >= 0.0f)) {
            androidx.compose.foundation.internal.g.i("scrollOffset should be non-negative");
        }
        f(i10);
    }

    public final int j(@qd.l z zVar, int i10) {
        int iA = androidx.compose.foundation.lazy.layout.u0.a(zVar, this.f10933d, i10);
        if (i10 != iA) {
            e(iA);
            this.f10934e.z(i10);
        }
        return iA;
    }

    public i1(int i10, int i11) {
        this.f10930a = b8.b(i10);
        this.f10931b = b8.b(i11);
        this.f10934e = new androidx.compose.foundation.lazy.layout.n1(i10, 90, 200);
    }

    public /* synthetic */ i1(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}