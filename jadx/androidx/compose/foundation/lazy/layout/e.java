package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00052\n\u0010\n\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\b\u0018\u00010\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/e$a;", "<init>", "()V", "", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "()Landroidx/compose/foundation/lazy/layout/e$a;", "node", "k", "(Landroidx/compose/foundation/lazy/layout/e$a;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/e$a;", "attachedNode", "Lkotlinx/coroutines/x;", "d", "Lkotlinx/coroutines/x;", "lock", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class e extends androidx.compose.ui.node.g1<a> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f11404e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a f11405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.x<Unit> f11406d;

    /* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/layout/e$a;", "Landroidx/compose/ui/g0$d;", "<init>", "(Landroidx/compose/foundation/lazy/layout/e;)V", "", "Pb", "()V", "hc", "Qb", "Landroidx/compose/ui/node/j$a;", "p", "Landroidx/compose/ui/node/j$a;", "handle", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends g0.d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.m
        private j.a f11407p;

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ic(a aVar, e eVar, androidx.compose.ui.spatial.l lVar) {
            j.a aVar2 = aVar.f11407p;
            if (aVar2 != null) {
                aVar2.a();
            }
            aVar.f11407p = null;
            kotlinx.coroutines.x xVar = eVar.f11406d;
            if (xVar != null) {
                xVar.h(Unit.f107790a);
            }
            eVar.f11406d = null;
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.g0.d
        public void Pb() {
            e.this.f11405c = this;
            if (e.this.f11406d != null) {
                hc();
            }
        }

        @Override // androidx.compose.ui.g0.d
        public void Qb() {
            if (e.this.f11405c == this) {
                e.this.f11405c = null;
            }
            j.a aVar = this.f11407p;
            if (aVar != null) {
                aVar.a();
            }
            this.f11407p = null;
        }

        public final void hc() {
            final e eVar = e.this;
            this.f11407p = androidx.compose.ui.layout.a2.c(this, 0L, 0L, new Function1() { // from class: androidx.compose.foundation.lazy.layout.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e.a.ic(this.f11362a, eVar, (androidx.compose.ui.spatial.l) obj);
                }
            });
        }
    }

    @Override // androidx.compose.ui.node.g1
    public g0.d a() {
        return new a();
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("AwaitFirstLayoutModifier");
    }

    @Override // androidx.compose.ui.node.g1
    public /* bridge */ /* synthetic */ void d(g0.d dVar) {
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return obj == this;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return 234;
    }

    @qd.l
    public a j() {
        return new a();
    }

    public void k(@qd.l a aVar) {
    }

    @qd.m
    public final Object l(@qd.l Continuation<? super Unit> continuation) {
        kotlinx.coroutines.x<Unit> xVarC = this.f11406d;
        if (xVarC == null) {
            xVarC = kotlinx.coroutines.z.c(null, 1, null);
            this.f11406d = xVarC;
            a aVar = this.f11405c;
            if (aVar != null && aVar.Lb()) {
                aVar.hc();
            }
        }
        Object objF = xVarC.f(continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }
}