package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DragAndDropTarget.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\n\u001a\u00020\u0000*\u00020\u00002!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "Lkotlin/ParameterName;", "name", "startEvent", "", "shouldStartDragAndDrop", "Landroidx/compose/ui/draganddrop/j;", "target", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u {
    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l androidx.compose.ui.draganddrop.j jVar) {
        return g0Var.w3(new z(function1, jVar));
    }
}