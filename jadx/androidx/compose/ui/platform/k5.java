package androidx.compose.ui.platform;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "view", "Landroidx/lifecycle/d0;", "lifecycle", "Lkotlin/Function0;", "", "c", "(Landroidx/compose/ui/platform/AbstractComposeView;Landroidx/lifecycle/d0;)Lkotlin/jvm/functions/Function0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k5 {

    /* JADX INFO: compiled from: ViewCompositionStrategy.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.d0 f35417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.j0 f35418c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.lifecycle.d0 d0Var, androidx.lifecycle.j0 j0Var) {
            super(0);
            this.f35417b = d0Var;
            this.f35418c = j0Var;
        }

        public final void d() {
            this.f35417b.g(this.f35418c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> c(final AbstractComposeView abstractComposeView, androidx.lifecycle.d0 d0Var) {
        if (d0Var.d().compareTo(d0.b.DESTROYED) > 0) {
            androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0() { // from class: androidx.compose.ui.platform.j5
                @Override // androidx.lifecycle.j0
                public final void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
                    k5.d(abstractComposeView, o0Var, aVar);
                }
            };
            d0Var.c(j0Var);
            return new a(d0Var, j0Var);
        }
        throw new IllegalStateException(("Cannot configure " + abstractComposeView + " to disposeComposition at Lifecycle ON_DESTROY: " + d0Var + "is already destroyed").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(AbstractComposeView abstractComposeView, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        if (aVar == d0.a.ON_DESTROY) {
            abstractComposeView.l();
        }
    }
}