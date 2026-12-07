package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.contextmenu.u;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import androidx.compose.ui.input.pointer.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ContextMenuGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/contextmenu/u;", "state", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/u;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Lo0/g;", "", "onOpenGesture", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: compiled from: ContextMenuGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f7922a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super o0.g, Unit> function1) {
            this.f7922a = function1;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            Object objC = androidx.compose.foundation.text.contextmenu.gestures.a.c(n0Var, this.f7922a, continuation);
            return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final u uVar) {
        return c(g0Var, new Function1() { // from class: androidx.compose.foundation.contextmenu.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l.d(uVar, (o0.g) obj);
            }
        });
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super o0.g, Unit> function1) {
        return a1.e(g0Var, m.f7923a, new a(function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(u uVar, o0.g gVar) {
        uVar.b(new u.a.b(gVar.B(), null));
        return Unit.f107790a;
    }
}