package androidx.compose.ui.input.pointer;

import androidx.camera.camera2.internal.q2;
import androidx.compose.ui.node.f2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004RC\u0010\u000f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t8&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u000e\u0010\u0004\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0001\u0001\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/input/pointer/c1;", "Landroidx/compose/ui/node/f2;", "", "L8", "()V", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Ya", "()Lkotlin/jvm/functions/Function2;", "c5", "(Lkotlin/jvm/functions/Function2;)V", "L3", "pointerInputHandler", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "value", "q1", "()Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "J7", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V", "pointerInputEventHandler", "Landroidx/compose/ui/input/pointer/d1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c1 extends f2 {
    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is deprecated. Use 'pointerInputEventHandler' instead.", replaceWith = @ReplaceWith(expression = "pointerInputEventHandler", imports = {"androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode.pointerInputEventHandler"}))
    static /* synthetic */ void L3() {
    }

    default void J7(@qd.l PointerInputEventHandler pointerInputEventHandler) {
        throw new NotImplementedError(q2.a("An operation is not implemented: ", "pointerInputEventHandler must be implemented (set(" + pointerInputEventHandler + "))."));
    }

    void L8();

    @qd.l
    Function2<n0, Continuation<? super Unit>, Object> Ya();

    void c5(@qd.l Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> function2);

    @qd.l
    default PointerInputEventHandler q1() {
        throw new NotImplementedError("An operation is not implemented: pointerInputEventHandler must be implemented (get()).");
    }
}