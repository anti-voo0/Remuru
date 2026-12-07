package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.selection.c1;
import androidx.compose.foundation.text.selection.e4;
import androidx.compose.foundation.text.selection.w3;
import androidx.compose.foundation.text.selection.y1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import o0.g;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/selection/w3;", "", "selectableId", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Landroidx/compose/ui/g0;", "a", "(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f14953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f14954b;

        a(c cVar, b bVar) {
            this.f14953a = cVar;
            this.f14954b = bVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objI = y1.i(n0Var, this.f14953a, this.f14954b, continuation);
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bR\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0006R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0006R\"\u0010\u001f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"androidx/compose/foundation/text/modifiers/q$b", "Landroidx/compose/foundation/text/r6;", "Lo0/g;", "point", "", "a", "(J)V", "d", "()V", "startPoint", "Landroidx/compose/foundation/text/selection/c1;", "selectionAdjustment", "c", "(JLandroidx/compose/foundation/text/selection/c1;)V", "delta", "b", "onStop", "onCancel", "J", "f", "()J", "i", "lastPosition", "e", "h", "dragTotalDistance", "Landroidx/compose/foundation/text/selection/c1;", "g", "()Landroidx/compose/foundation/text/selection/c1;", "j", "(Landroidx/compose/foundation/text/selection/c1;)V", "selectionAdjustmentMode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements r6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f14955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f14956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c1 f14957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<androidx.compose.ui.layout.j0> f14958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ w3 f14959e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f14960f;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends androidx.compose.ui.layout.j0> function0, w3 w3Var, long j10) {
            this.f14958d = function0;
            this.f14959e = w3Var;
            this.f14960f = j10;
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            this.f14955a = o0.g.f114491c;
            aVar.getClass();
            this.f14956b = o0.g.f114491c;
            this.f14957c = c1.f15314a.m();
        }

        @Override // androidx.compose.foundation.text.r6
        public void a(long j10) {
        }

        @Override // androidx.compose.foundation.text.r6
        public void b(long j10) {
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14958d.invoke();
            if (j0VarInvoke != null) {
                w3 w3Var = this.f14959e;
                long j11 = this.f14960f;
                if (j0VarInvoke.z() && e4.d(w3Var, j11)) {
                    long jW = o0.g.w(this.f14956b, j10);
                    this.f14956b = jW;
                    long jW2 = o0.g.w(this.f14955a, jW);
                    if (w3Var.c(j0VarInvoke, jW2, this.f14955a, false, this.f14957c, true)) {
                        this.f14955a = jW2;
                        o0.g.f114490b.getClass();
                        this.f14956b = o0.g.f114491c;
                    }
                }
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void c(long j10, c1 c1Var) {
            this.f14957c = c1Var;
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14958d.invoke();
            if (j0VarInvoke != null) {
                w3 w3Var = this.f14959e;
                if (!j0VarInvoke.z()) {
                    return;
                }
                w3Var.i(j0VarInvoke, j10, this.f14957c, true);
                this.f14955a = j10;
            }
            if (e4.d(this.f14959e, this.f14960f)) {
                o0.g.f114490b.getClass();
                this.f14956b = o0.g.f114491c;
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void d() {
        }

        public final long e() {
            return this.f14956b;
        }

        public final long f() {
            return this.f14955a;
        }

        public final c1 g() {
            return this.f14957c;
        }

        public final void h(long j10) {
            this.f14956b = j10;
        }

        public final void i(long j10) {
            this.f14955a = j10;
        }

        public final void j(c1 c1Var) {
            this.f14957c = c1Var;
        }

        @Override // androidx.compose.foundation.text.r6
        public void onCancel() {
            if (e4.d(this.f14959e, this.f14960f)) {
                this.f14959e.d();
            }
        }

        @Override // androidx.compose.foundation.text.r6
        public void onStop() {
            if (e4.d(this.f14959e, this.f14960f)) {
                this.f14959e.d();
            }
        }
    }

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J'\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"androidx/compose/foundation/text/modifiers/q$c", "Landroidx/compose/foundation/text/selection/v;", "Lo0/g;", "downPosition", "", "e", "(J)Z", "dragPosition", "d", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "", "clickCount", "b", "(JLandroidx/compose/foundation/text/selection/c1;I)Z", "a", "(JLandroidx/compose/foundation/text/selection/c1;)Z", "", "c", "()V", "J", "f", "()J", "g", "(J)V", "lastPosition", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements androidx.compose.foundation.text.selection.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f14961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<androidx.compose.ui.layout.j0> f14962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w3 f14963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f14964d;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function0<? extends androidx.compose.ui.layout.j0> function0, w3 w3Var, long j10) {
            this.f14962b = function0;
            this.f14963c = w3Var;
            this.f14964d = j10;
            o0.g.f114490b.getClass();
            this.f14961a = o0.g.f114491c;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean a(long j10, c1 c1Var) {
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14962b.invoke();
            if (j0VarInvoke == null) {
                return true;
            }
            w3 w3Var = this.f14963c;
            long j11 = this.f14964d;
            if (!j0VarInvoke.z() || !e4.d(w3Var, j11)) {
                return false;
            }
            if (!w3Var.c(j0VarInvoke, j10, this.f14961a, false, c1Var, false)) {
                return true;
            }
            this.f14961a = j10;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean b(long j10, c1 c1Var, int i10) {
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14962b.invoke();
            if (j0VarInvoke == null) {
                return false;
            }
            w3 w3Var = this.f14963c;
            long j11 = this.f14964d;
            if (!j0VarInvoke.z()) {
                return false;
            }
            w3Var.i(j0VarInvoke, j10, c1Var, false);
            this.f14961a = j10;
            return e4.d(w3Var, j11);
        }

        @Override // androidx.compose.foundation.text.selection.v
        public void c() {
            this.f14963c.d();
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean d(long j10) {
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14962b.invoke();
            if (j0VarInvoke == null) {
                return true;
            }
            w3 w3Var = this.f14963c;
            long j11 = this.f14964d;
            if (!j0VarInvoke.z() || !e4.d(w3Var, j11)) {
                return false;
            }
            if (!w3Var.c(j0VarInvoke, j10, this.f14961a, false, c1.f15314a.m(), false)) {
                return true;
            }
            this.f14961a = j10;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.v
        public boolean e(long j10) {
            androidx.compose.ui.layout.j0 j0VarInvoke = this.f14962b.invoke();
            if (j0VarInvoke == null) {
                return false;
            }
            w3 w3Var = this.f14963c;
            long j11 = this.f14964d;
            if (!j0VarInvoke.z()) {
                return false;
            }
            if (w3Var.c(j0VarInvoke, j10, this.f14961a, false, c1.f15314a.m(), false)) {
                this.f14961a = j10;
            }
            return e4.d(w3Var, j11);
        }

        public final long f() {
            return this.f14961a;
        }

        public final void g(long j10) {
            this.f14961a = j10;
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l w3 w3Var, long j10, @qd.l Function0<? extends androidx.compose.ui.layout.j0> function0) {
        b bVar = new b(function0, w3Var, j10);
        c cVar = new c(function0, w3Var, j10);
        return a1.f(androidx.compose.ui.g0.O, cVar, bVar, new a(cVar, bVar));
    }
}