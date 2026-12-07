package androidx.compose.ui.node;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntrinsicsPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR+\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010\u000b¨\u0006!"}, d2 = {"Landroidx/compose/ui/node/c0;", "", "Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/layout/f1;", "policy", "<init>", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/f1;)V", "measurePolicy", "", "l", "(Landroidx/compose/ui/layout/f1;)V", "", "height", "h", "(I)I", "width", "g", "d", "c", "j", "i", "f", "e", "a", "Landroidx/compose/ui/node/l0;", "()Landroidx/compose/ui/node/l0;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/layout/f1;", "k", "measurePolicyState", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nIntrinsicsPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,88:1\n85#2:89\n117#2,2:90\n*S KotlinDebug\n*F\n+ 1 IntrinsicsPolicy.kt\nandroidx/compose/ui/node/IntrinsicsPolicy\n*L\n30#1:89\n30#1:90,2\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34553c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f34554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f34555b;

    public c0(@qd.l l0 l0Var, @qd.l androidx.compose.ui.layout.f1 f1Var) {
        this.f34554a = l0Var;
        this.f34555b = t8.l(f1Var, null, 2, null);
    }

    private final androidx.compose.ui.layout.f1 b() {
        return (androidx.compose.ui.layout.f1) this.f34555b.getValue();
    }

    private final void k(androidx.compose.ui.layout.f1 f1Var) {
        this.f34555b.setValue(f1Var);
    }

    @qd.l
    public final l0 a() {
        return this.f34554a;
    }

    public final int c(int i10) {
        return b().d(this.f34554a.H0(), this.f34554a.V(), i10);
    }

    public final int d(int i10) {
        return b().e(this.f34554a.H0(), this.f34554a.V(), i10);
    }

    public final int e(int i10) {
        return b().d(this.f34554a.H0(), this.f34554a.U(), i10);
    }

    public final int f(int i10) {
        return b().e(this.f34554a.H0(), this.f34554a.U(), i10);
    }

    public final int g(int i10) {
        return b().b(this.f34554a.H0(), this.f34554a.V(), i10);
    }

    public final int h(int i10) {
        return b().c(this.f34554a.H0(), this.f34554a.V(), i10);
    }

    public final int i(int i10) {
        return b().b(this.f34554a.H0(), this.f34554a.U(), i10);
    }

    public final int j(int i10) {
        return b().c(this.f34554a.H0(), this.f34554a.U(), i10);
    }

    public final void l(@qd.l androidx.compose.ui.layout.f1 f1Var) {
        k(f1Var);
    }
}