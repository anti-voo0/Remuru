package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.lazy.layout.c2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "", "reverseScrolling", "Landroidx/compose/foundation/lazy/layout/b2;", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/b2;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,67:1\n1047#2,6:68\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt\n*L\n32#1:68,6\n*E\n"})
public final class t0 {

    /* JADX INFO: compiled from: LazyStaggeredGridSemantics.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/t0$a", "Landroidx/compose/foundation/lazy/layout/b2;", "", "index", "", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/semantics/d;", "e", "()Landroidx/compose/ui/semantics/d;", "", "b", "()F", "scrollOffset", "d", "maxScrollOffset", "f", "()I", "viewport", "a", "contentPadding", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyStaggeredGridSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,67:1\n59#2:68\n54#2:70\n90#3:69\n85#3:71\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridSemantics.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSemanticsKt$rememberLazyStaggeredGridSemanticState$1$1\n*L\n58#1:68\n60#1:70\n58#1:69\n60#1:71\n*E\n"})
    public static final class a implements b2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a1 f12155a;

        a(a1 a1Var) {
            this.f12155a = a1Var;
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int a() {
            return this.f12155a.P().c() + this.f12155a.P().g();
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float b() {
            return c2.b(this.f12155a.I(), this.f12155a.J());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public Object c(int i10, Continuation<? super Unit> continuation) {
            Object objK0 = a1.k0(this.f12155a, i10, 0, continuation, 2, null);
            return objK0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK0 : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float d() {
            return c2.a(this.f12155a.I(), this.f12155a.J(), this.f12155a.g());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public androidx.compose.ui.semantics.d e() {
            return new androidx.compose.ui.semantics.d(-1, -1);
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int f() {
            return (int) (this.f12155a.P().a() == u3.Vertical ? this.f12155a.P().b() & 4294967295L : this.f12155a.P().b() >> 32);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2565, key = 1629354903, startOffset = 1107)
    @qd.l
    @androidx.compose.runtime.q
    public static final b2 a(@qd.l a1 a1Var, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1629354903, i10, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridSemanticState (LazyStaggeredGridSemantics.kt:31)");
        }
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(a1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z10)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new a(a1Var);
            h0Var.h0(objR0);
        }
        a aVar = (a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }
}