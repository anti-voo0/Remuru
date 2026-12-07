package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0084\u0001\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012 \b\u0002\u0010\u0007\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032 \b\u0002\u0010\b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onShow", "onHide", "Landroidx/compose/ui/layout/j0;", "Lkotlin/ParameterName;", "name", "destinationCoordinates", "Lo0/j;", "computeContentBounds", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "rootContentBounds", "localCoordinates", "c", "(Lo0/j;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)Lo0/j;", "", "Ljava/lang/String;", "ToolbarRequesterNotInitialized", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f13394a = "ToolbarRequester is not initialized.";

    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l u uVar, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function12, @qd.l Function1<? super j0, o0.j> function13) {
        return g0Var.w3(new p(uVar, function1, function12, function13));
    }

    public static /* synthetic */ g0 b(g0 g0Var, u uVar, Function1 function1, Function1 function12, Function1 function13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            function12 = null;
        }
        return a(g0Var, uVar, function1, function12, function13);
    }

    @qd.l
    public static final o0.j c(@qd.l o0.j jVar, @qd.l j0 j0Var, @qd.l j0 j0Var2) {
        if (j0Var.z() && j0Var2.z()) {
            return o0.k.c(j0Var2.w0(k0.f(j0Var), jVar.E()), jVar.z());
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }
}