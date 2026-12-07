package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/b2;", "a", "(Landroidx/compose/foundation/pager/o1;Z)Landroidx/compose/foundation/lazy/layout/b2;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: compiled from: LazyLayoutSemanticState.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/pager/l$a", "Landroidx/compose/foundation/lazy/layout/b2;", "", "index", "", "c", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/semantics/d;", "e", "()Landroidx/compose/ui/semantics/d;", "", "b", "()F", "scrollOffset", "d", "maxScrollOffset", "f", "()I", "viewport", "a", "contentPadding", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutSemanticState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/pager/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,56:1\n59#2:57\n54#2:59\n90#3:58\n85#3:60\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemanticState.kt\nandroidx/compose/foundation/pager/LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1\n*L\n48#1:57\n50#1:59\n48#1:58\n50#1:60\n*E\n"})
    public static final class a implements b2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1 f12472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12473b;

        a(o1 o1Var, boolean z10) {
            this.f12472a = o1Var;
            this.f12473b = z10;
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int a() {
            return this.f12472a.U().c() + this.f12472a.U().g();
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float b() {
            return d1.a(this.f12472a);
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public Object c(int i10, Continuation<? super Unit> continuation) {
            Object objF0 = o1.F0(this.f12472a, i10, 0.0f, continuation, 2, null);
            return objF0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objF0 : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public float d() {
            return s1.l(this.f12472a.U(), this.f12472a.d0());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public androidx.compose.ui.semantics.d e() {
            return this.f12473b ? new androidx.compose.ui.semantics.d(this.f12472a.d0(), 1) : new androidx.compose.ui.semantics.d(1, this.f12472a.d0());
        }

        @Override // androidx.compose.foundation.lazy.layout.b2
        public int f() {
            return (int) (this.f12472a.U().a() == u3.Vertical ? this.f12472a.U().b() & 4294967295L : this.f12472a.U().b() >> 32);
        }
    }

    @qd.l
    public static final b2 a(@qd.l o1 o1Var, boolean z10) {
        return new a(o1Var, z10);
    }
}