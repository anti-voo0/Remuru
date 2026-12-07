package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Overscroll.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J3\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH¦@¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/f5;", "", "Lo0/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "Lkotlin/Function1;", "performScroll", "C", "(JILkotlin/jvm/functions/Function1;)J", "Landroidx/compose/ui/unit/d0;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "performFling", "", "D", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/g0;", "B", "()Landroidx/compose/ui/g0;", "E", "()V", "effectModifier", "", "A", "()Z", "isInProgress", "Landroidx/compose/ui/node/j;", "z", "()Landroidx/compose/ui/node/j;", "node", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f5 {

    /* JADX INFO: compiled from: Overscroll.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/f5$a", "Landroidx/compose/ui/g0$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends g0.d {
        a() {
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This has been replaced with `node`. If you are calling this property to render overscroll, use Modifier.overscroll() instead. If you are implementing OverscrollEffect, override `node` instead to render your overscroll.", replaceWith = @ReplaceWith(expression = "Modifier.overscroll(this)", imports = {"androidx.compose.foundation.overscroll"}))
    static /* synthetic */ void E() {
    }

    boolean A();

    @qd.l
    default androidx.compose.ui.g0 B() {
        return androidx.compose.ui.g0.O;
    }

    long C(long j10, int i10, @qd.l Function1<? super o0.g, o0.g> function1);

    @qd.m
    Object D(long j10, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super androidx.compose.ui.unit.d0>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation);

    @qd.l
    default androidx.compose.ui.node.j z() {
        return new a();
    }
}