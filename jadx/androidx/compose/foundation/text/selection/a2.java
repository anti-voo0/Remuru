package androidx.compose.foundation.text.selection;

import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionGestures.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "", "b", "(Landroidx/compose/ui/input/pointer/s;)Z", "Landroidx/compose/foundation/text/selection/c1;", "a", "Landroidx/compose/foundation/text/selection/c1;", "()Landroidx/compose/foundation/text/selection/c1;", "FirstLongPressSelectionAdjustment", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionGestures.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,38:1\n88#2:39\n35#2,5:40\n89#2:45\n*S KotlinDebug\n*F\n+ 1 SelectionGestures.android.kt\nandroidx/compose/foundation/text/selection/SelectionGestures_androidKt\n*L\n31#1:39\n31#1:40,5\n31#1:45\n*E\n"})
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final c1 f15289a = c1.f15314a.o();

    @qd.l
    public static final c1 a() {
        return f15289a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(@qd.l androidx.compose.ui.input.pointer.s sVar) {
        MotionEvent motionEventI;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            int iG = listE.get(i10).G();
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            if (iG == androidx.compose.ui.input.pointer.t0.f33967e) {
                i10++;
            } else {
                MotionEvent motionEventI2 = sVar.i();
                if ((motionEventI2 == null || !motionEventI2.isFromSource(8194)) && ((motionEventI = sVar.i()) == null || !motionEventI.isFromSource(androidx.core.view.h0.f43958p))) {
                    return false;
                }
            }
        }
    }
}