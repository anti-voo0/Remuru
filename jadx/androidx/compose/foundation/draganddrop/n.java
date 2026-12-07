package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DragAndDropSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a@\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0002\b\t2\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u000b\u0010\f*N\b\u0000\u0010\u0011\"#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r¢\u0006\u0002\b\t2#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r¢\u0006\u0002\b\t¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Lo0/g;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/t;", "Lkotlin/coroutines/Continuation;", "", "DragAndDropStartDetector", "foundation"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/foundation/draganddrop/DragAndDropSourceKt")
final /* synthetic */ class n {
    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        return g0Var.w3(new s(k.f8099a.a(), function1));
    }

    @qd.l
    public static final g0 b(@qd.l g0 g0Var, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function12) {
        return g0Var.w3(new l(function1, k.f8099a.a(), function12));
    }
}