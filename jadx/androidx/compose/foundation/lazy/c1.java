package androidx.compose.foundation.lazy;

import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListScrollPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u001d\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u0010R+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u0010R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0017\u0010&\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/lazy/c1;", "", "", "initialIndex", "initialScrollOffset", "<init>", "(II)V", "index", "scrollOffset", "", "g", "Landroidx/compose/foundation/lazy/p0;", "measureResult", "h", "(Landroidx/compose/foundation/lazy/p0;)V", "i", "(I)V", "d", "Landroidx/compose/foundation/lazy/y;", "itemProvider", "j", "(Landroidx/compose/foundation/lazy/y;I)I", "<set-?>", "a", "Landroidx/compose/runtime/c5;", "()I", "e", "b", "c", "f", "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/n1;", "Landroidx/compose/foundation/lazy/layout/n1;", "()Landroidx/compose/foundation/lazy/layout/n1;", "nearestRangeState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyListScrollPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListScrollPosition.kt\nandroidx/compose/foundation/lazy/LazyListScrollPosition\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,123:1\n78#2:124\n111#2,2:125\n78#2:127\n111#2,2:128\n51#3,4:130\n51#3,4:134\n97#3,4:138\n*S KotlinDebug\n*F\n+ 1 LazyListScrollPosition.kt\nandroidx/compose/foundation/lazy/LazyListScrollPosition\n*L\n33#1:124\n33#1:125,2\n35#1:127\n35#1:128,2\n59#1:130,4\n67#1:134,4\n108#1:138,4\n*E\n"})
public final class c1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10787f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c5 f10788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c5 f10789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Object f10791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.n1 f10792e;

    /* JADX WARN: Illegal instructions before constructor call */
    public c1() {
        int i10 = 0;
        this(i10, i10, 3, null);
    }

    private final void f(int i10) {
        this.f10789b.o(i10);
    }

    private final void g(int i10, int i11) {
        if (!(((float) i10) >= 0.0f)) {
            androidx.compose.foundation.internal.g.g("Index should be non-negative (" + i10 + ')');
        }
        e(i10);
        this.f10792e.z(i10);
        f(i11);
    }

    public final int a() {
        return this.f10788a.h();
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.n1 b() {
        return this.f10792e;
    }

    public final int c() {
        return this.f10789b.h();
    }

    public final void d(int i10, int i11) {
        g(i10, i11);
        this.f10791d = null;
    }

    public final void e(int i10) {
        this.f10788a.o(i10);
    }

    public final void h(@qd.l p0 p0Var) {
        q0 q0VarA = p0Var.A();
        this.f10791d = q0VarA != null ? q0VarA.getKey() : null;
        if (this.f10790c || p0Var.d() > 0) {
            this.f10790c = true;
            int iB = p0Var.B();
            if (!(((float) iB) >= 0.0f)) {
                androidx.compose.foundation.internal.g.i("scrollOffset should be non-negative");
            }
            q0 q0VarA2 = p0Var.A();
            g(q0VarA2 != null ? q0VarA2.getIndex() : 0, iB);
        }
    }

    public final void i(int i10) {
        if (!(((float) i10) >= 0.0f)) {
            androidx.compose.foundation.internal.g.i("scrollOffset should be non-negative");
        }
        f(i10);
    }

    public final int j(@qd.l y yVar, int i10) {
        int iA = androidx.compose.foundation.lazy.layout.u0.a(yVar, this.f10791d, i10);
        if (i10 != iA) {
            e(iA);
            this.f10792e.z(i10);
        }
        return iA;
    }

    public c1(int i10, int i11) {
        this.f10788a = b8.b(i10);
        this.f10789b = b8.b(i11);
        this.f10792e = new androidx.compose.foundation.lazy.layout.n1(i10, 30, 100);
    }

    public /* synthetic */ c1(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }
}