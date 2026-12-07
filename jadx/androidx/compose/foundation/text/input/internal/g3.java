package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import androidx.compose.foundation.text.input.internal.h3;
import androidx.compose.foundation.text.r8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: compiled from: HandwritingGesture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\n*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\n*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0017\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\n*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\n*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J-\u0010&\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b&\u0010'J-\u0010)\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020(2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b)\u0010*J#\u0010/\u001a\u00020\n*\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u000201H\u0002¢\u0006\u0004\b2\u00103J#\u00107\u001a\u00020\n*\u00020\u00042\u0006\u00104\u001a\u00020+2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J9\u0010?\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010:2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\b?\u0010@J%\u0010B\u001a\u00020\n*\u0002092\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bB\u0010CJ7\u0010F\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010E\u001a\u00020D2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bF\u0010GJ%\u0010H\u001a\u00020\n*\u0002092\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010A\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bH\u0010IJ9\u0010J\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020\u00162\b\u0010;\u001a\u0004\u0018\u00010:2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u00020\n*\u0002092\u0006\u0010\u0006\u001a\u00020\u00162\b\u0010A\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bL\u0010MJ7\u0010N\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020D2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bN\u0010OJ%\u0010P\u001a\u00020\n*\u0002092\u0006\u0010\u0006\u001a\u00020\u001b2\b\u0010A\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bP\u0010QJA\u0010R\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020 2\u0006\u0010E\u001a\u00020D2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bR\u0010SJ9\u0010T\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020%2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bT\u0010UJA\u0010V\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u00020(2\u0006\u0010E\u001a\u00020D2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bV\u0010WJ3\u0010Z\u001a\u00020\n2\u0006\u0010X\u001a\u00020\f2\u0006\u0010E\u001a\u00020Y2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\bZ\u0010[J5\u0010\\\u001a\u00020\n2\u0006\u00104\u001a\u00020+2\b\u0010;\u001a\u0004\u0018\u00010:2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\b\\\u0010]J;\u0010^\u001a\u00020\n2\u0006\u00104\u001a\u00020+2\u0006\u0010E\u001a\u00020D2\u0006\u0010.\u001a\u00020-2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\b^\u0010_J+\u0010`\u001a\u00020\f2\u0006\u0010\u0006\u001a\u0002012\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0002¢\u0006\u0004\b`\u0010aJ\u0013\u0010c\u001a\u00020b*\u00020\fH\u0002¢\u0006\u0004\bc\u0010dJ=\u0010f\u001a\u00020\f*\u00020\u00042\u0006\u0010e\u001a\u0002012\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\bf\u0010gJ-\u0010k\u001a\u00020-*\u00020\u00042\u0006\u0010e\u001a\u00020h2\u0006\u0010\b\u001a\u00020\u00072\b\u0010j\u001a\u0004\u0018\u00010iH\u0000¢\u0006\u0004\bk\u0010lJC\u0010m\u001a\u00020\f*\u0002092\u0006\u0010\u0006\u001a\u0002012\b\u0010A\u001a\u0004\u0018\u00010:2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n0<H\u0000¢\u0006\u0004\bm\u0010nJ/\u0010o\u001a\u00020-*\u0002092\u0006\u0010\u0006\u001a\u00020h2\b\u0010A\u001a\u0004\u0018\u00010:2\b\u0010j\u001a\u0004\u0018\u00010iH\u0000¢\u0006\u0004\bo\u0010p¨\u0006q"}, d2 = {"Landroidx/compose/foundation/text/input/internal/g3;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/n7;", "Landroid/view/inputmethod/SelectGesture;", "gesture", "Landroidx/compose/foundation/text/input/internal/d7;", "layoutState", "Lkotlin/Function0;", "", "updateSelectionState", "", "z", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;)I", "M", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/input/internal/d7;)V", "Landroid/view/inputmethod/DeleteGesture;", "i", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/d7;)I", "E", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/input/internal/d7;)V", "Landroid/view/inputmethod/SelectRangeGesture;", "B", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;)I", "O", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/input/internal/d7;)V", "Landroid/view/inputmethod/DeleteRangeGesture;", "k", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/d7;)I", "G", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/input/internal/d7;)V", "Landroid/view/inputmethod/JoinOrSplitGesture;", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "t", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/JoinOrSplitGesture;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/platform/l5;)I", "Landroid/view/inputmethod/InsertGesture;", "q", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/platform/l5;)I", "Landroid/view/inputmethod/RemoveSpaceGesture;", "v", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/RemoveSpaceGesture;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/platform/l5;)I", "Landroidx/compose/ui/text/t4;", "rangeInTransformedText", "", "adjustRange", "l", "(Landroidx/compose/foundation/text/input/internal/n7;JZ)V", "Landroid/view/inputmethod/HandwritingGesture;", "e", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/HandwritingGesture;)I", "range", "Landroidx/compose/foundation/text/input/t;", "type", "g", "(Landroidx/compose/foundation/text/input/internal/n7;JI)V", "Landroidx/compose/foundation/text/s5;", "Landroidx/compose/foundation/text/selection/s4;", "textSelectionManager", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/j;", "editCommandConsumer", "y", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/s4;Lkotlin/jvm/functions/Function1;)I", "textFieldSelectionManager", "L", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/SelectGesture;Landroidx/compose/foundation/text/selection/s4;)V", "Landroidx/compose/ui/text/f;", "text", "h", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;)I", "D", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/DeleteGesture;Landroidx/compose/foundation/text/selection/s4;)V", "A", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/s4;Lkotlin/jvm/functions/Function1;)I", "N", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/SelectRangeGesture;Landroidx/compose/foundation/text/selection/s4;)V", "j", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;)I", "F", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/DeleteRangeGesture;Landroidx/compose/foundation/text/selection/s4;)V", "s", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/JoinOrSplitGesture;Landroidx/compose/ui/text/f;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)I", "p", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/InsertGesture;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)I", "u", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/RemoveSpaceGesture;Landroidx/compose/ui/text/f;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)I", "offset", "", "r", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "C", "(JLandroidx/compose/foundation/text/selection/s4;Lkotlin/jvm/functions/Function1;)V", "m", "(JLandroidx/compose/ui/text/f;ZLkotlin/jvm/functions/Function1;)V", "f", "(Landroid/view/inputmethod/HandwritingGesture;Lkotlin/jvm/functions/Function1;)I", "Landroidx/compose/ui/text/f4;", "P", "(I)I", "handwritingGesture", "o", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/l5;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "I", "(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/input/internal/d7;Landroid/os/CancellationSignal;)Z", "n", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)I", "H", "(Landroidx/compose/foundation/text/s5;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/selection/s4;Landroid/os/CancellationSignal;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@androidx.annotation.x0(34)
@SourceDebugExtension({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 4 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,1099:1\n1#2:1100\n333#3,7:1101\n341#3,3:1116\n344#3:1126\n333#3,7:1127\n341#3,3:1142\n344#3:1152\n333#3,7:1153\n341#3,3:1168\n344#3:1178\n280#4,8:1108\n289#4,7:1119\n280#4,8:1134\n289#4,7:1145\n280#4,8:1160\n289#4,7:1171\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGestureApi34\n*L\n353#1:1101,7\n353#1:1116,3\n353#1:1126\n367#1:1127,7\n367#1:1142,3\n367#1:1152\n92#1:1153,7\n92#1:1168,3\n92#1:1178\n353#1:1108,8\n353#1:1119,7\n367#1:1134,8\n367#1:1145,7\n92#1:1160,8\n92#1:1171,7\n*E\n"})
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final g3 f13955a = new g3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13956b = 0;

    private g3() {
    }

    private final int A(androidx.compose.foundation.text.s5 s5Var, SelectRangeGesture selectRangeGesture, androidx.compose.foundation.text.selection.s4 s4Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        long jX = h3.x(s5Var, androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionEndArea()), P(selectRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jX)) {
            return f13955a.f(z2.a(selectRangeGesture), function1);
        }
        C(jX, s4Var, function1);
        return 1;
    }

    private final int B(n7 n7Var, SelectRangeGesture selectRangeGesture, d7 d7Var, Function0<Unit> function0) {
        long jY = h3.y(d7Var, androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionEndArea()), P(selectRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jY)) {
            return f13955a.e(n7Var, z2.a(selectRangeGesture));
        }
        n7Var.O(jY);
        if (function0 == null) {
            return 1;
        }
        function0.invoke();
        return 1;
    }

    private final void C(long j10, androidx.compose.foundation.text.selection.s4 s4Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        function1.invoke(new androidx.compose.ui.text.input.v0(androidx.compose.ui.text.t4.n(j10), (int) (j10 & 4294967295L)));
        if (s4Var != null) {
            s4Var.M(true);
        }
    }

    private final void D(androidx.compose.foundation.text.s5 s5Var, DeleteGesture deleteGesture, androidx.compose.foundation.text.selection.s4 s4Var) {
        if (s4Var != null) {
            s4Var.N0(h3.v(s5Var, androidx.compose.ui.graphics.v4.f(a3.a(deleteGesture)), P(b3.a(deleteGesture)), androidx.compose.ui.text.j4.f36805a.i()));
        }
    }

    private final void E(n7 n7Var, DeleteGesture deleteGesture, d7 d7Var) {
        long jW = h3.w(d7Var, androidx.compose.ui.graphics.v4.f(a3.a(deleteGesture)), P(b3.a(deleteGesture)), androidx.compose.ui.text.j4.f36805a.i());
        androidx.compose.foundation.text.input.t.f14645b.getClass();
        g(n7Var, jW, androidx.compose.foundation.text.input.t.f14647d);
    }

    private final void F(androidx.compose.foundation.text.s5 s5Var, DeleteRangeGesture deleteRangeGesture, androidx.compose.foundation.text.selection.s4 s4Var) {
        if (s4Var != null) {
            s4Var.N0(h3.x(s5Var, androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionEndArea()), P(deleteRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i()));
        }
    }

    private final void G(n7 n7Var, DeleteRangeGesture deleteRangeGesture, d7 d7Var) {
        long jY = h3.y(d7Var, androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionEndArea()), P(deleteRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        androidx.compose.foundation.text.input.t.f14645b.getClass();
        g(n7Var, jY, androidx.compose.foundation.text.input.t.f14647d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(n7 n7Var) {
        androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
        androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        kVarN.h();
        n7Var.T(kVarN);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(androidx.compose.foundation.text.selection.s4 s4Var) {
        if (s4Var != null) {
            s4Var.B();
        }
    }

    private final void L(androidx.compose.foundation.text.s5 s5Var, SelectGesture selectGesture, androidx.compose.foundation.text.selection.s4 s4Var) {
        if (s4Var != null) {
            s4Var.a1(h3.v(s5Var, androidx.compose.ui.graphics.v4.f(selectGesture.getSelectionArea()), P(selectGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i()));
        }
    }

    private final void M(n7 n7Var, SelectGesture selectGesture, d7 d7Var) {
        long jW = h3.w(d7Var, androidx.compose.ui.graphics.v4.f(selectGesture.getSelectionArea()), P(selectGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        androidx.compose.foundation.text.input.t.f14645b.getClass();
        g(n7Var, jW, androidx.compose.foundation.text.input.t.f14646c);
    }

    private final void N(androidx.compose.foundation.text.s5 s5Var, SelectRangeGesture selectRangeGesture, androidx.compose.foundation.text.selection.s4 s4Var) {
        if (s4Var != null) {
            s4Var.a1(h3.x(s5Var, androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionEndArea()), P(selectRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i()));
        }
    }

    private final void O(n7 n7Var, SelectRangeGesture selectRangeGesture, d7 d7Var) {
        long jY = h3.y(d7Var, androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionStartArea()), androidx.compose.ui.graphics.v4.f(selectRangeGesture.getSelectionEndArea()), P(selectRangeGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        androidx.compose.foundation.text.input.t.f14645b.getClass();
        g(n7Var, jY, androidx.compose.foundation.text.input.t.f14646c);
    }

    private final int P(int i10) {
        if (i10 == 1) {
            androidx.compose.ui.text.f4.f36363b.getClass();
            return androidx.compose.ui.text.f4.f36365d;
        }
        if (i10 != 2) {
            androidx.compose.ui.text.f4.f36363b.getClass();
            return androidx.compose.ui.text.f4.f36364c;
        }
        androidx.compose.ui.text.f4.f36363b.getClass();
        return androidx.compose.ui.text.f4.f36364c;
    }

    public static /* synthetic */ CharSequence a(Ref.IntRef intRef, Ref.IntRef intRef2, MatchResult matchResult) {
        w(intRef, intRef2, matchResult);
        return "";
    }

    public static /* synthetic */ CharSequence b(Ref.IntRef intRef, Ref.IntRef intRef2, MatchResult matchResult) {
        x(intRef, intRef2, matchResult);
        return "";
    }

    private final int e(n7 n7Var, HandwritingGesture handwritingGesture) {
        androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
        androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        kVarN.h();
        n7Var.T(kVarN);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        n7.K(n7Var, fallbackText, true, null, false, 12, null);
        return 5;
    }

    private final int f(HandwritingGesture handwritingGesture, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        function1.invoke(new androidx.compose.ui.text.input.b(fallbackText, 1));
        return 5;
    }

    private final void g(n7 n7Var, long j10, int i10) {
        if (!androidx.compose.ui.text.t4.h(j10)) {
            n7Var.x(i10, j10);
            return;
        }
        androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
        androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        kVarN.h();
        n7Var.T(kVarN);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    private final int h(androidx.compose.foundation.text.s5 s5Var, DeleteGesture deleteGesture, androidx.compose.ui.text.f fVar, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        int iP = P(b3.a(deleteGesture));
        long jV = h3.v(s5Var, androidx.compose.ui.graphics.v4.f(a3.a(deleteGesture)), iP, androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jV)) {
            return f13955a.f(z2.a(deleteGesture), function1);
        }
        androidx.compose.ui.text.f4.f36363b.getClass();
        m(jV, fVar, iP == androidx.compose.ui.text.f4.f36365d, function1);
        return 1;
    }

    private final int i(n7 n7Var, DeleteGesture deleteGesture, d7 d7Var) {
        int iP = P(b3.a(deleteGesture));
        long jW = h3.w(d7Var, androidx.compose.ui.graphics.v4.f(a3.a(deleteGesture)), iP, androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jW)) {
            return f13955a.e(n7Var, z2.a(deleteGesture));
        }
        androidx.compose.ui.text.f4.f36363b.getClass();
        l(n7Var, jW, iP == androidx.compose.ui.text.f4.f36365d);
        return 1;
    }

    private final int j(androidx.compose.foundation.text.s5 s5Var, DeleteRangeGesture deleteRangeGesture, androidx.compose.ui.text.f fVar, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        int iP = P(deleteRangeGesture.getGranularity());
        long jX = h3.x(s5Var, androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionEndArea()), iP, androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jX)) {
            return f13955a.f(z2.a(deleteRangeGesture), function1);
        }
        androidx.compose.ui.text.f4.f36363b.getClass();
        m(jX, fVar, iP == androidx.compose.ui.text.f4.f36365d, function1);
        return 1;
    }

    private final int k(n7 n7Var, DeleteRangeGesture deleteRangeGesture, d7 d7Var) {
        int iP = P(deleteRangeGesture.getGranularity());
        long jY = h3.y(d7Var, androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionStartArea()), androidx.compose.ui.graphics.v4.f(deleteRangeGesture.getDeletionEndArea()), iP, androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jY)) {
            return f13955a.e(n7Var, z2.a(deleteRangeGesture));
        }
        androidx.compose.ui.text.f4.f36363b.getClass();
        l(n7Var, jY, iP == androidx.compose.ui.text.f4.f36365d);
        return 1;
    }

    private final void l(n7 n7Var, long j10, boolean z10) {
        if (z10) {
            j10 = h3.m(j10, n7Var.w());
        }
        n7.M(n7Var, "", j10, null, false, 12, null);
    }

    private final void m(long j10, androidx.compose.ui.text.f fVar, boolean z10, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        if (z10) {
            j10 = h3.m(j10, fVar);
        }
        function1.invoke(new h3.a(new androidx.compose.ui.text.input.j[]{new androidx.compose.ui.text.input.v0(androidx.compose.ui.text.t4.i(j10), (int) (4294967295L & j10)), new androidx.compose.ui.text.input.h(androidx.compose.ui.text.t4.j(j10), 0)}));
    }

    private final int p(androidx.compose.foundation.text.s5 s5Var, InsertGesture insertGesture, androidx.compose.ui.platform.l5 l5Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        r8 r8VarN;
        androidx.compose.ui.text.m4 m4VarI;
        if (l5Var == null) {
            return f(z2.a(insertGesture), function1);
        }
        int iQ = h3.q(s5Var, h3.F(insertGesture.getInsertionPoint()), l5Var);
        if (iQ == -1 || !((r8VarN = s5Var.n()) == null || (m4VarI = r8VarN.i()) == null || !h3.z(m4VarI, iQ))) {
            return f(z2.a(insertGesture), function1);
        }
        r(iQ, insertGesture.getTextToInsert(), function1);
        return 1;
    }

    private final int q(n7 n7Var, InsertGesture insertGesture, d7 d7Var, androidx.compose.ui.platform.l5 l5Var) {
        int iR = h3.r(d7Var, h3.F(insertGesture.getInsertionPoint()), l5Var);
        if (iR == -1) {
            return e(n7Var, z2.a(insertGesture));
        }
        n7.M(n7Var, insertGesture.getTextToInsert(), androidx.compose.ui.text.u4.b(iR, iR), null, false, 12, null);
        return 1;
    }

    private final void r(int i10, String str, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        function1.invoke(new h3.a(new androidx.compose.ui.text.input.j[]{new androidx.compose.ui.text.input.v0(i10, i10), new androidx.compose.ui.text.input.b(str, 1)}));
    }

    private final int s(androidx.compose.foundation.text.s5 s5Var, JoinOrSplitGesture joinOrSplitGesture, androidx.compose.ui.text.f fVar, androidx.compose.ui.platform.l5 l5Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        r8 r8VarN;
        androidx.compose.ui.text.m4 m4VarI;
        if (l5Var == null) {
            return f(z2.a(joinOrSplitGesture), function1);
        }
        int iQ = h3.q(s5Var, h3.F(joinOrSplitGesture.getJoinOrSplitPoint()), l5Var);
        if (iQ == -1 || !((r8VarN = s5Var.n()) == null || (m4VarI = r8VarN.i()) == null || !h3.z(m4VarI, iQ))) {
            return f(z2.a(joinOrSplitGesture), function1);
        }
        long jE = h3.E(fVar, iQ);
        if (androidx.compose.ui.text.t4.h(jE)) {
            r((int) (jE >> 32), " ", function1);
        } else {
            m(jE, fVar, false, function1);
        }
        return 1;
    }

    private final int t(n7 n7Var, JoinOrSplitGesture joinOrSplitGesture, d7 d7Var, androidx.compose.ui.platform.l5 l5Var) {
        androidx.compose.ui.text.m4 m4VarF;
        if (n7Var.r() != n7Var.u()) {
            return 3;
        }
        int iR = h3.r(d7Var, h3.F(joinOrSplitGesture.getJoinOrSplitPoint()), l5Var);
        if (iR == -1 || ((m4VarF = d7Var.f()) != null && h3.z(m4VarF, iR))) {
            return e(n7Var, z2.a(joinOrSplitGesture));
        }
        long jE = h3.E(n7Var.w(), iR);
        if (androidx.compose.ui.text.t4.h(jE)) {
            n7.M(n7Var, " ", jE, null, false, 12, null);
            return 1;
        }
        n7.M(n7Var, "", jE, null, false, 12, null);
        return 1;
    }

    private final int u(androidx.compose.foundation.text.s5 s5Var, RemoveSpaceGesture removeSpaceGesture, androidx.compose.ui.text.f fVar, androidx.compose.ui.platform.l5 l5Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        int i10;
        r8 r8VarN = s5Var.n();
        long jT = h3.t(r8VarN != null ? r8VarN.i() : null, h3.F(removeSpaceGesture.getStartPoint()), h3.F(removeSpaceGesture.getEndPoint()), s5Var.m(), l5Var);
        if (androidx.compose.ui.text.t4.h(jT)) {
            return f13955a.f(z2.a(removeSpaceGesture), function1);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f108334a = -1;
        String strQ = new Regex("\\s+").q(androidx.compose.ui.text.u4.e(fVar, jT), new Function1() { // from class: androidx.compose.foundation.text.input.internal.e3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                g3.b(intRef, intRef2, (MatchResult) obj);
                return "";
            }
        });
        int i11 = intRef.f108334a;
        if (i11 == -1 || (i10 = intRef2.f108334a) == -1) {
            return f(z2.a(removeSpaceGesture), function1);
        }
        int i12 = (int) (jT >> 32);
        String strSubstring = strQ.substring(i11, strQ.length() - (androidx.compose.ui.text.t4.j(jT) - intRef2.f108334a));
        Intrinsics.o(strSubstring, "substring(...)");
        function1.invoke(new h3.a(new androidx.compose.ui.text.input.j[]{new androidx.compose.ui.text.input.v0(i12 + i11, i12 + i10), new androidx.compose.ui.text.input.b(strSubstring, 1)}));
        return 1;
    }

    private final int v(n7 n7Var, RemoveSpaceGesture removeSpaceGesture, d7 d7Var, androidx.compose.ui.platform.l5 l5Var) {
        int i10;
        long jT = h3.t(d7Var.f(), h3.F(removeSpaceGesture.getStartPoint()), h3.F(removeSpaceGesture.getEndPoint()), d7Var.k(), l5Var);
        if (androidx.compose.ui.text.t4.h(jT)) {
            return f13955a.e(n7Var, z2.a(removeSpaceGesture));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f108334a = -1;
        String strQ = new Regex("\\s+").q(androidx.compose.ui.text.u4.e(n7Var.w(), jT), new Function1() { // from class: androidx.compose.foundation.text.input.internal.c3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                g3.a(intRef, intRef2, (MatchResult) obj);
                return "";
            }
        });
        int i11 = intRef.f108334a;
        if (i11 == -1 || (i10 = intRef2.f108334a) == -1) {
            return e(n7Var, z2.a(removeSpaceGesture));
        }
        int i12 = (int) (jT >> 32);
        long jB = androidx.compose.ui.text.u4.b(i11 + i12, i12 + i10);
        String strSubstring = strQ.substring(intRef.f108334a, strQ.length() - (androidx.compose.ui.text.t4.j(jT) - intRef2.f108334a));
        Intrinsics.o(strSubstring, "substring(...)");
        n7.M(n7Var, strSubstring, jB, null, false, 12, null);
        return 1;
    }

    private static final CharSequence w(Ref.IntRef intRef, Ref.IntRef intRef2, MatchResult matchResult) {
        if (intRef.f108334a == -1) {
            intRef.f108334a = matchResult.d().j();
        }
        intRef2.f108334a = matchResult.d().l() + 1;
        return "";
    }

    private static final CharSequence x(Ref.IntRef intRef, Ref.IntRef intRef2, MatchResult matchResult) {
        if (intRef.f108334a == -1) {
            intRef.f108334a = matchResult.d().j();
        }
        intRef2.f108334a = matchResult.d().l() + 1;
        return "";
    }

    private final int y(androidx.compose.foundation.text.s5 s5Var, SelectGesture selectGesture, androidx.compose.foundation.text.selection.s4 s4Var, Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        long jV = h3.v(s5Var, androidx.compose.ui.graphics.v4.f(selectGesture.getSelectionArea()), P(selectGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jV)) {
            return f13955a.f(z2.a(selectGesture), function1);
        }
        C(jV, s4Var, function1);
        return 1;
    }

    private final int z(n7 n7Var, SelectGesture selectGesture, d7 d7Var, Function0<Unit> function0) {
        long jW = h3.w(d7Var, androidx.compose.ui.graphics.v4.f(selectGesture.getSelectionArea()), P(selectGesture.getGranularity()), androidx.compose.ui.text.j4.f36805a.i());
        if (androidx.compose.ui.text.t4.h(jW)) {
            return f13955a.e(n7Var, z2.a(selectGesture));
        }
        n7Var.O(jW);
        if (function0 == null) {
            return 1;
        }
        function0.invoke();
        return 1;
    }

    public final boolean H(@qd.l androidx.compose.foundation.text.s5 s5Var, @qd.l PreviewableHandwritingGesture previewableHandwritingGesture, @qd.m final androidx.compose.foundation.text.selection.s4 s4Var, @qd.m CancellationSignal cancellationSignal) {
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.ui.text.l4 l4VarL;
        androidx.compose.ui.text.f fVarB = s5Var.B();
        if (fVarB == null) {
            return false;
        }
        r8 r8VarN = s5Var.n();
        if (!fVarB.equals((r8VarN == null || (m4VarI = r8VarN.i()) == null || (l4VarL = m4VarI.l()) == null) ? null : l4VarL.n())) {
            return false;
        }
        if (a2.a(previewableHandwritingGesture)) {
            L(s5Var, f2.a(previewableHandwritingGesture), s4Var);
        } else if (g2.a(previewableHandwritingGesture)) {
            D(s5Var, h2.a(previewableHandwritingGesture), s4Var);
        } else if (j2.a(previewableHandwritingGesture)) {
            N(s5Var, k2.a(previewableHandwritingGesture), s4Var);
        } else {
            if (!l2.a(previewableHandwritingGesture)) {
                return false;
            }
            F(s5Var, m2.a(previewableHandwritingGesture), s4Var);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.f3
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                g3.K(s4Var);
            }
        });
        return true;
    }

    public final boolean I(@qd.l final n7 n7Var, @qd.l PreviewableHandwritingGesture previewableHandwritingGesture, @qd.l d7 d7Var, @qd.m CancellationSignal cancellationSignal) {
        if (a2.a(previewableHandwritingGesture)) {
            M(n7Var, f2.a(previewableHandwritingGesture), d7Var);
        } else if (g2.a(previewableHandwritingGesture)) {
            E(n7Var, h2.a(previewableHandwritingGesture), d7Var);
        } else if (j2.a(previewableHandwritingGesture)) {
            O(n7Var, k2.a(previewableHandwritingGesture), d7Var);
        } else {
            if (!l2.a(previewableHandwritingGesture)) {
                return false;
            }
            G(n7Var, m2.a(previewableHandwritingGesture), d7Var);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.foundation.text.input.internal.d3
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                g3.J(n7Var);
            }
        });
        return true;
    }

    public final int n(@qd.l androidx.compose.foundation.text.s5 s5Var, @qd.l HandwritingGesture handwritingGesture, @qd.m androidx.compose.foundation.text.selection.s4 s4Var, @qd.m androidx.compose.ui.platform.l5 l5Var, @qd.l Function1<? super androidx.compose.ui.text.input.j, Unit> function1) {
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.ui.text.l4 l4VarL;
        androidx.compose.ui.text.f fVarB = s5Var.B();
        if (fVarB == null) {
            return 3;
        }
        r8 r8VarN = s5Var.n();
        if (!fVarB.equals((r8VarN == null || (m4VarI = r8VarN.i()) == null || (l4VarL = m4VarI.l()) == null) ? null : l4VarL.n())) {
            return 3;
        }
        if (a2.a(handwritingGesture)) {
            return y(s5Var, f2.a(handwritingGesture), s4Var, function1);
        }
        if (g2.a(handwritingGesture)) {
            return h(s5Var, h2.a(handwritingGesture), fVarB, function1);
        }
        if (j2.a(handwritingGesture)) {
            return A(s5Var, k2.a(handwritingGesture), s4Var, function1);
        }
        if (l2.a(handwritingGesture)) {
            return j(s5Var, m2.a(handwritingGesture), fVarB, function1);
        }
        if (n2.a(handwritingGesture)) {
            return s(s5Var, o2.a(handwritingGesture), fVarB, l5Var, function1);
        }
        if (b2.a(handwritingGesture)) {
            return p(s5Var, c2.a(handwritingGesture), l5Var, function1);
        }
        if (d2.a(handwritingGesture)) {
            return u(s5Var, e2.a(handwritingGesture), fVarB, l5Var, function1);
        }
        return 2;
    }

    public final int o(@qd.l n7 n7Var, @qd.l HandwritingGesture handwritingGesture, @qd.l d7 d7Var, @qd.m Function0<Unit> function0, @qd.m androidx.compose.ui.platform.l5 l5Var) {
        if (a2.a(handwritingGesture)) {
            return z(n7Var, f2.a(handwritingGesture), d7Var, function0);
        }
        if (g2.a(handwritingGesture)) {
            return i(n7Var, h2.a(handwritingGesture), d7Var);
        }
        if (j2.a(handwritingGesture)) {
            return B(n7Var, k2.a(handwritingGesture), d7Var, function0);
        }
        if (l2.a(handwritingGesture)) {
            return k(n7Var, m2.a(handwritingGesture), d7Var);
        }
        if (n2.a(handwritingGesture)) {
            return t(n7Var, o2.a(handwritingGesture), d7Var, l5Var);
        }
        if (b2.a(handwritingGesture)) {
            return q(n7Var, c2.a(handwritingGesture), d7Var, l5Var);
        }
        if (d2.a(handwritingGesture)) {
            return v(n7Var, e2.a(handwritingGesture), d7Var, l5Var);
        }
        return 2;
    }
}