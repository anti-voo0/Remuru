package androidx.compose.ui.layout;

import androidx.compose.foundation.h4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnLayoutRectChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/ui/layout/z1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/b2;", "", "throttleMillis", "debounceMillis", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "", "callback", "<init>", "(JJLkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/ui/layout/b2;", "node", "j", "(Landroidx/compose/ui/layout/b2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "h", "()J", "d", "g", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z1 extends androidx.compose.ui.node.g1<b2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f34444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.spatial.l, Unit> f34445e;

    /* JADX WARN: Multi-variable type inference failed */
    public z1(long j10, long j11, @qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        this.f34443c = j10;
        this.f34444d = j11;
        this.f34445e = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("onRectChanged");
        n2Var.b().c("throttleMillis", Long.valueOf(this.f34443c));
        n2Var.b().c("debounceMillis", Long.valueOf(this.f34444d));
        n2Var.b().c("callback", this.f34445e);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b2 a() {
        return new b2(this.f34443c, this.f34444d, this.f34445e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f34443c == z1Var.f34443c && this.f34444d == z1Var.f34444d && this.f34445e == z1Var.f34445e;
    }

    @qd.l
    public final Function1<androidx.compose.ui.spatial.l, Unit> f() {
        return this.f34445e;
    }

    public final long g() {
        return this.f34444d;
    }

    public final long h() {
        return this.f34443c;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f34445e.hashCode() + h4.a(this.f34444d, Long.hashCode(this.f34443c) * 31, 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l b2 b2Var) {
        b2Var.oc(this.f34443c);
        b2Var.mc(this.f34444d);
        b2Var.lc(this.f34445e);
        b2Var.gc();
    }
}