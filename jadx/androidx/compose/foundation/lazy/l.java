package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.l;
import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.lazy.layout.c2;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/b2;", "a", "(Landroidx/compose/foundation/lazy/o1;Z)Landroidx/compose/foundation/lazy/layout/b2;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000e\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0017\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\r¨\u0006\u0018"}, d2 = {"androidx/compose/foundation/lazy/l$a", "Landroidx/compose/foundation/lazy/layout/b2;", "", "index", "", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/semantics/d;", "e", "()Landroidx/compose/ui/semantics/d;", "a", "Landroidx/compose/runtime/d9;", "h", "()I", "totalItemsCount", "", "b", "()F", "scrollOffset", "d", "maxScrollOffset", "f", "viewport", "contentPadding", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutSemanticState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,73:1\n85#2:74\n59#3:75\n54#3:77\n90#4:76\n85#4:78\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/lazy/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n*L\n34#1:74\n65#1:75\n67#1:77\n65#1:76\n67#1:78\n*E\n"})
    public static final class a implements b2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d9 f11304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1 f11305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f11306c;

        a(final o1 o1Var, boolean z10) {
            this.f11305b = o1Var;
            this.f11306c = z10;
            this.f11304a = t8.e(new Function0() { // from class: androidx.compose.foundation.lazy.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(l.a.i(o1Var));
                }
            });
        }

        private final int h() {
            return ((Number) this.f11304a.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int i(o1 o1Var) {
            return o1Var.O().d();
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int a() {
            return this.f11305b.O().c() + this.f11305b.O().g();
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float b() {
            return c2.b(this.f11305b.I(), this.f11305b.J());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public Object c(int i10, Continuation<? super Unit> continuation) {
            Object objK0 = o1.k0(this.f11305b, i10, 0, continuation, 2, null);
            return objK0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK0 : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float d() {
            return c2.a(this.f11305b.I(), this.f11305b.J(), this.f11305b.g());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public androidx.compose.ui.semantics.d e() {
            return this.f11306c ? new androidx.compose.ui.semantics.d(h(), 1) : new androidx.compose.ui.semantics.d(1, h());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int f() {
            return (int) (this.f11305b.O().a() == u3.Vertical ? this.f11305b.O().b() & 4294967295L : this.f11305b.O().b() >> 32);
        }
    }

    @qd.l
    public static final b2 a(@qd.l o1 o1Var, boolean z10) {
        return new a(o1Var, z10);
    }
}