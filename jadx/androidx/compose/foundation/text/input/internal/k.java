package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RecordingInputConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0014\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/input/internal/k;", "", "<init>", "()V", "Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/function/IntConsumer;", "consumer", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/j;", "", "editCommandConsumer", "b", "(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/ui/platform/l5;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "", "d", "(Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(34)
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f14070a = new k();

    private k() {
    }

    public static void a(IntConsumer intConsumer, int i10) {
        intConsumer.accept(i10);
    }

    private static final void c(IntConsumer intConsumer, int i10) {
        intConsumer.accept(i10);
    }

    public final void b(@qd.m androidx.compose.foundation.text.s5 s5Var, @qd.m androidx.compose.foundation.text.selection.s4 s4Var, @qd.l HandwritingGesture handwritingGesture, @qd.m androidx.compose.ui.platform.l5 l5Var, @qd.m Executor executor, @qd.m final IntConsumer intConsumer, @qd.l Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        final int iN = s5Var != null ? g3.f13955a.n(s5Var, handwritingGesture, s4Var, l5Var, function1) : 3;
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: androidx.compose.foundation.text.input.internal.j
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(iN);
                }
            });
        } else {
            intConsumer.accept(iN);
        }
    }

    public final boolean d(@qd.m androidx.compose.foundation.text.s5 s5Var, @qd.m androidx.compose.foundation.text.selection.s4 s4Var, @qd.l PreviewableHandwritingGesture previewableHandwritingGesture, @qd.m CancellationSignal cancellationSignal) {
        if (s5Var != null) {
            return g3.f13955a.H(s5Var, previewableHandwritingGesture, s4Var, cancellationSignal);
        }
        return false;
    }
}