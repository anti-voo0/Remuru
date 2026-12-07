package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnLayoutRectChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R.\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/layout/b2;", "Landroidx/compose/ui/g0$d;", "", "throttleMillis", "debounceMillis", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "", "callback", "<init>", "(JJLkotlin/jvm/functions/Function1;)V", "gc", "()V", "Pb", "Qb", "p", "J", "kc", "()J", "oc", "(J)V", "q", "ic", "mc", "r", "Lkotlin/jvm/functions/Function1;", "hc", "()Lkotlin/jvm/functions/Function1;", "lc", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/j$a;", "s", "Landroidx/compose/ui/node/j$a;", "jc", "()Landroidx/compose/ui/node/j$a;", "nc", "(Landroidx/compose/ui/node/j$a;)V", "handle", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class b2 extends g0.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f34050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.spatial.l, Unit> f34052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private j.a f34053s;

    public b2(long j10, long j11, @qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        this.f34050p = j10;
        this.f34051q = j11;
        this.f34052r = function1;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        gc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        j.a aVar = this.f34053s;
        if (aVar != null) {
            aVar.a();
        }
        this.f34053s = null;
    }

    public final void gc() {
        j.a aVar = this.f34053s;
        if (aVar != null) {
            aVar.a();
        }
        this.f34053s = a2.c(this, this.f34050p, this.f34051q, this.f34052r);
    }

    @qd.l
    public final Function1<androidx.compose.ui.spatial.l, Unit> hc() {
        return this.f34052r;
    }

    public final long ic() {
        return this.f34051q;
    }

    @qd.m
    public final j.a jc() {
        return this.f34053s;
    }

    public final long kc() {
        return this.f34050p;
    }

    public final void lc(@qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        this.f34052r = function1;
    }

    public final void mc(long j10) {
        this.f34051q = j10;
    }

    public final void nc(@qd.m j.a aVar) {
        this.f34053s = aVar;
    }

    public final void oc(long j10) {
        this.f34050p = j10;
    }
}