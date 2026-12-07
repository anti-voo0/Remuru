package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.input.internal.j1;
import androidx.compose.foundation.text.input.internal.j6;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.text.input.b0;
import androidx.compose.ui.text.input.t;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.m2;
import v.h;

/* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r*\u0002µ\u0001\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\fBs\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u0015\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 ¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020!H\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020!H\u0002¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010(J\u0017\u0010-\u001a\u00020!2\u0006\u0010,\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020!H\u0002¢\u0006\u0004\b/\u0010(J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020!H\u0002¢\u0006\u0004\b3\u0010(J\u0017\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00152\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b8\u00107J\u0013\u0010:\u001a\u00020!*\u000209H\u0016¢\u0006\u0004\b:\u0010;Jy\u0010<\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00152\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 ¢\u0006\u0004\b<\u0010$J\u0013\u0010>\u001a\u00020!*\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020!2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020!H\u0016¢\u0006\u0004\bD\u0010(J\u000f\u0010E\u001a\u00020!H\u0016¢\u0006\u0004\bE\u0010(J\u0017\u0010H\u001a\u00020!2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ'\u0010P\u001a\u00020!2\u0006\u0010K\u001a\u00020J2\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020!H\u0016¢\u0006\u0004\bR\u0010(J\u0017\u0010U\u001a\u00020\u00152\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u00152\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020!H\u0016¢\u0006\u0004\bX\u0010(J\u0017\u0010Y\u001a\u00020!2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bY\u0010IJ\u0017\u0010[\u001a\u00020!2\u0006\u0010Z\u001a\u00020NH\u0016¢\u0006\u0004\b[\u0010\\R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010.R\"\u0010\u0017\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010u\u001a\u0004\bz\u0010w\"\u0004\b{\u0010.R$\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R%\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010u\u001a\u0005\b\u0089\u0001\u0010w\"\u0005\b\u008a\u0001\u0010.R(\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R%\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010u\u001a\u0005\b\u0092\u0001\u0010w\"\u0005\b\u0093\u0001\u0010.R0\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u0010¤\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bY\u0010£\u0001R\u0018\u0010¨\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010´\u0001\u001a\u00030±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010¾\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¯\u0001R \u0010Â\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010À\u00010¿\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010Á\u0001R1\u0010È\u0001\u001a\u00020\u00152\u0007\u0010Ã\u0001\u001a\u00020\u00158B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0005\bÆ\u0001\u0010w\"\u0005\bÇ\u0001\u0010.R\u0016\u0010Ê\u0001\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010wR\u0016\u0010Ì\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010w¨\u0006Í\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/j6;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/platform/f3;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/input/key/h;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/ui/focus/g0;", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/c;", "filter", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "keyboardActionHandler", "singleLine", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "isPassword", "Lkotlinx/coroutines/flow/h0;", "", "stylusHandwritingTrigger", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V", "Nd", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ud", "()V", "Rd", "me", "bd", "fromTap", "je", "(Z)V", "pd", "Landroidx/compose/ui/platform/v4;", "Vd", "()Landroidx/compose/ui/platform/v4;", "xd", "Landroidx/compose/ui/text/input/t;", "imeAction", "Pd", "(I)Z", "od", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "ke", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "u9", "(Landroidx/compose/ui/focus/c0;)V", "Pb", "Qb", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "Landroidx/compose/ui/input/key/c;", "event", "p3", "(Landroid/view/KeyEvent;)Z", "G9", "X7", "G", "size", "w", "(J)V", "s", "Landroidx/compose/foundation/text/input/internal/n7;", "Jd", "()Landroidx/compose/foundation/text/input/internal/n7;", "he", "(Landroidx/compose/foundation/text/input/internal/n7;)V", "t", "Landroidx/compose/foundation/text/input/internal/d7;", "Kd", "()Landroidx/compose/foundation/text/input/internal/d7;", "ie", "(Landroidx/compose/foundation/text/input/internal/d7;)V", "u", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "Id", "()Landroidx/compose/foundation/text/input/internal/selection/a0;", "ge", "(Landroidx/compose/foundation/text/input/internal/selection/a0;)V", "v", "Landroidx/compose/foundation/text/input/c;", "Bd", "()Landroidx/compose/foundation/text/input/c;", "Yd", "(Landroidx/compose/foundation/text/input/c;)V", "Z", "Ad", "()Z", "Xd", "x", "Fd", "de", "y", "Landroidx/compose/foundation/text/m5;", "Ed", "()Landroidx/compose/foundation/text/m5;", "be", "(Landroidx/compose/foundation/text/m5;)V", "z", "Landroidx/compose/foundation/text/input/f;", "Dd", "()Landroidx/compose/foundation/text/input/f;", "ae", "(Landroidx/compose/foundation/text/input/f;)V", "A", "Gd", "ee", "B", "Landroidx/compose/foundation/interaction/j;", "Cd", "()Landroidx/compose/foundation/interaction/j;", "Zd", "(Landroidx/compose/foundation/interaction/j;)V", "C", "Md", "ce", "D", "Lkotlinx/coroutines/flow/h0;", "Hd", "()Lkotlinx/coroutines/flow/h0;", "fe", "(Lkotlinx/coroutines/flow/h0;)V", "Landroidx/compose/foundation/e3;", "E", "Landroidx/compose/foundation/e3;", "focusableNode", "Landroidx/compose/ui/input/pointer/c1;", "F", "Landroidx/compose/ui/input/pointer/c1;", "pointerInputNode", "Landroidx/compose/foundation/text/input/internal/j1$a;", "Landroidx/compose/foundation/text/input/internal/j1$a;", "dragEnterEvent", "Landroidx/compose/ui/draganddrop/k;", "H", "Landroidx/compose/ui/draganddrop/k;", "dragAndDropNode", "Landroidx/compose/ui/platform/s5;", "I", "Landroidx/compose/ui/platform/s5;", "windowInfo", "Lkotlinx/coroutines/m2;", "L", "Lkotlinx/coroutines/m2;", "toolbarAndHandlesVisibilityObserverJob", "Landroidx/compose/foundation/text/input/internal/s6;", "M", "Landroidx/compose/foundation/text/input/internal/s6;", "textFieldKeyEventHandler", "androidx/compose/foundation/text/input/internal/j6$f", "Q", "Landroidx/compose/foundation/text/input/internal/j6$f;", "keyboardActionScope", "Landroidx/compose/foundation/text/input/internal/q;", "X", "Lkotlin/jvm/functions/Function1;", "clipboardKeyCommandsHandler", "Y", "inputSessionJob", "Lkotlin/Function0;", "Landroidx/compose/foundation/content/internal/c;", "Lkotlin/jvm/functions/Function0;", "receiveContentConfigurationProvider", "<set-?>", "p0", "Landroidx/compose/runtime/e5;", "zd", "Wd", "autofillHighlightOn", "Ld", "isFocused", "W5", "shouldMergeDescendantSemantics", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 5 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,900:1\n85#2:901\n117#2,2:902\n1#3:904\n333#4,7:905\n341#4,3:920\n344#4:930\n280#5,8:912\n289#5,7:923\n*S KotlinDebug\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n*L\n411#1:901\n411#1:902,2\n235#1:905,7\n235#1:920,3\n235#1:930\n235#1:912,8\n235#1:923,7\n*E\n"})
public final class j6 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.t, androidx.compose.ui.platform.f3, androidx.compose.ui.node.k2, androidx.compose.ui.node.v, androidx.compose.ui.node.f2, androidx.compose.ui.input.key.h, androidx.compose.ui.node.h, androidx.compose.ui.modifier.j, androidx.compose.ui.node.s1, androidx.compose.ui.node.f0, androidx.compose.ui.focus.g0 {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f14018p1 = 8;
    private boolean A;

    @qd.l
    private androidx.compose.foundation.interaction.j B;
    private boolean C;

    @qd.m
    private kotlinx.coroutines.flow.h0<Unit> D;

    @qd.l
    private final androidx.compose.foundation.e3 E;

    @qd.l
    private final androidx.compose.ui.input.pointer.c1 F;

    @qd.m
    private j1.a G;

    @qd.l
    private final androidx.compose.ui.draganddrop.k H;

    @qd.m
    private androidx.compose.ui.platform.s5 I;

    @qd.m
    private kotlinx.coroutines.m2 L;

    @qd.l
    private final s6 M;

    @qd.l
    private final f Q;

    @qd.l
    private final Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> X;

    @qd.m
    private kotlinx.coroutines.m2 Y;

    @qd.l
    private final Function0<androidx.compose.foundation.content.internal.c> Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f14019p0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private n7 f14020s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private d7 f14021t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.input.internal.selection.a0 f14022u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.input.c f14023v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f14025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.m5 f14026y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.input.f f14027z;

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {667}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14028a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14028a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = j6.this.Id();
                this.f14028a = 1;
                if (androidx.compose.foundation.text.input.internal.selection.a0.J(a0VarId, false, this, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$11$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {672}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14030a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14030a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = j6.this.Id();
                this.f14030a = 1;
                if (a0VarId.N(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$12$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {679}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14032a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14032a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = j6.this.Id();
                this.f14032a = 1;
                if (a0VarId.X0(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2$2", f = "TextFieldDecoratorModifier.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14034a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14034a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j6 j6Var = j6.this;
                this.f14034a = 1;
                if (j6Var.Nd(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$clipboardKeyCommandsHandler$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {392, 393, 394}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.b5 f14037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j6 f14038c;

        /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14039a;

            static {
                int[] iArr = new int[androidx.compose.foundation.text.b5.values().length];
                try {
                    iArr[androidx.compose.foundation.text.b5.COPY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[androidx.compose.foundation.text.b5.CUT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[androidx.compose.foundation.text.b5.PASTE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14039a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.foundation.text.b5 b5Var, j6 j6Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f14037b = b5Var;
            this.f14038c = j6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f14037b, this.f14038c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        
            if (r6.X0(r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
        
            if (r6.N(r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        
            if (r6.I(false, r5) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14036a;
            if (i10 == 0) {
                ResultKt.n(obj);
                int i11 = a.f14039a[this.f14037b.ordinal()];
                if (i11 == 1) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = this.f14038c.Id();
                    this.f14036a = 1;
                } else if (i11 == 2) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0VarId2 = this.f14038c.Id();
                    this.f14036a = 2;
                } else if (i11 == 3) {
                    androidx.compose.foundation.text.input.internal.selection.a0 a0VarId3 = this.f14038c.Id();
                    this.f14036a = 3;
                }
            } else {
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/input/internal/j6$f", "Landroidx/compose/foundation/text/j5;", "Landroidx/compose/ui/text/input/t;", "imeAction", "", "a", "(I)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements androidx.compose.foundation.text.j5 {
        f() {
        }

        @Override // androidx.compose.foundation.text.j5
        public void a(int i10) {
            j6.this.od(i10);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g<T> implements kotlinx.coroutines.flow.j {
        g() {
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(String str, Continuation<? super Unit> continuation) {
            j6.this.Wd(false);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onIsFocusedUpdated$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14042a;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14042a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = j6.this.Id();
                this.f14042a = 1;
                if (a0VarId.q1(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class i implements PointerInputEventHandler {

        /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14045a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f14046b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j6 f14047c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14048d;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.j6$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0115a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f14049a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f14050b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14051c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0115a(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super C0115a> continuation) {
                    super(2, continuation);
                    this.f14050b = a0Var;
                    this.f14051c = n0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0115a(this.f14050b, this.f14051c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f14049a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f14050b;
                        androidx.compose.ui.input.pointer.n0 n0Var = this.f14051c;
                        this.f14049a = 1;
                        if (a0Var.e0(n0Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0115a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", f = "TextFieldDecoratorModifier.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f14052a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ j6 f14053b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f14054c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14055d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ Function0<Unit> f14056e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(j6 j6Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Function0<Unit> function0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f14053b = j6Var;
                    this.f14054c = a0Var;
                    this.f14055d = n0Var;
                    this.f14056e = function0;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit n(j6 j6Var) {
                    if (j6Var.Y != null) {
                        j6Var.Vd().a();
                    } else {
                        j6Var.je(true);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f14053b, this.f14054c, this.f14055d, this.f14056e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f14052a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.foundation.interaction.j jVarCd = this.f14053b.Cd();
                        androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f14054c;
                        androidx.compose.ui.input.pointer.n0 n0Var = this.f14055d;
                        Function0<Unit> function0 = this.f14056e;
                        final j6 j6Var = this.f14053b;
                        Function0<Unit> function02 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.l6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return j6.i.a.b.n(j6Var);
                            }
                        };
                        this.f14052a = 1;
                        if (a0Var.d0(n0Var, jVarCd, function0, function02, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", f = "TextFieldDecoratorModifier.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f14057a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f14058b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.input.pointer.n0 f14059c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Function0<Unit> f14060d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.input.pointer.n0 n0Var, Function0<Unit> function0, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f14058b = a0Var;
                    this.f14059c = n0Var;
                    this.f14060d = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f14058b, this.f14059c, this.f14060d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f14057a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f14058b;
                        androidx.compose.ui.input.pointer.n0 n0Var = this.f14059c;
                        Function0<Unit> function0 = this.f14060d;
                        this.f14057a = 1;
                        if (a0Var.r1(n0Var, function0, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j6 j6Var, androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14047c = j6Var;
                this.f14048d = n0Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, j6 j6Var) {
                if (!a0Var.M0()) {
                    j6Var.Ud();
                }
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14047c, this.f14048d, continuation);
                aVar.f14046b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f14045a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f14046b;
                final androidx.compose.foundation.text.input.internal.selection.a0 a0VarId = this.f14047c.Id();
                final j6 j6Var = this.f14047c;
                androidx.compose.ui.input.pointer.n0 n0Var = this.f14048d;
                Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.k6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return j6.i.a.n(a0VarId, j6Var);
                    }
                };
                kotlinx.coroutines.t0 t0Var = kotlinx.coroutines.t0.UNDISPATCHED;
                kotlinx.coroutines.k.f(r0Var, null, t0Var, new C0115a(a0VarId, n0Var, null), 1, null);
                kotlinx.coroutines.k.f(r0Var, null, t0Var, new b(j6Var, a0VarId, n0Var, function0, null), 1, null);
                kotlinx.coroutines.k.f(r0Var, null, t0Var, new c(a0VarId, n0Var, function0, null), 1, null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        i() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.s0.g(new a(j6.this, n0Var, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {817}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14061a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.content.internal.c f14063c;

        /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/i3;", "", "<anonymous>", "(Landroidx/compose/ui/platform/i3;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {818}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<androidx.compose.ui.platform.i3, Continuation<?>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14064a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f14065b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j6 f14066c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.content.internal.c f14067d;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.j6$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final /* synthetic */ class C0116a extends AdaptedFunctionReference implements Function1<androidx.compose.ui.text.input.t, Unit> {
                C0116a(Object obj) {
                    super(1, obj, j6.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)Z", 8);
                }

                public final void e(int i10) {
                    ((j6) this.f108257a).Pd(i10);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.text.input.t tVar) {
                    e(tVar.p());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j6 j6Var, androidx.compose.foundation.content.internal.c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14066c = j6Var;
                this.f14067d = cVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit q(j6 j6Var) {
                j6Var.Id().x1(androidx.compose.foundation.text.input.internal.selection.r0.Selection);
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit z(j6 j6Var, boolean z10) {
                j6Var.Id().g1(z10);
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14066c, this.f14067d, continuation);
                aVar.f14065b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14064a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.platform.i3 i3Var = (androidx.compose.ui.platform.i3) this.f14065b;
                    n7 n7VarJd = this.f14066c.Jd();
                    d7 d7VarKd = this.f14066c.Kd();
                    androidx.compose.ui.text.input.u uVarE = this.f14066c.Ed().E(this.f14066c.Gd());
                    androidx.compose.foundation.content.internal.c cVar = this.f14067d;
                    final j6 j6Var = this.f14066c;
                    C0116a c0116a = new C0116a(j6Var);
                    Function0 function0 = new Function0() { // from class: androidx.compose.foundation.text.input.internal.m6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return j6.j.a.q(j6Var);
                        }
                    };
                    kotlinx.coroutines.flow.h0<Unit> h0VarHd = j6Var.Hd();
                    androidx.compose.ui.platform.l5 l5Var = (androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this.f14066c, androidx.compose.ui.platform.o1.G());
                    final j6 j6Var2 = this.f14066c;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.input.internal.n6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return j6.j.a.z(j6Var2, ((Boolean) obj2).booleanValue());
                        }
                    };
                    this.f14064a = 1;
                    if (androidx.compose.foundation.text.input.internal.e.f(i3Var, n7VarJd, d7VarKd, uVarE, cVar, c0116a, function0, h0VarHd, l5Var, function1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.platform.i3 i3Var, Continuation<?> continuation) {
                return ((a) create(i3Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.foundation.content.internal.c cVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f14063c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j6.this.new j(this.f14063c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14061a;
            if (i10 == 0) {
                ResultKt.n(obj);
                j6 j6Var = j6.this;
                a aVar = new a(j6Var, this.f14063c, null);
                this.f14061a = 1;
                if (androidx.compose.ui.platform.g3.c(j6Var, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TextFieldDecoratorModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$updateNode$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {514}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f14069b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f14069b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f14069b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14068a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f14069b;
                this.f14068a = 1;
                if (a0Var.q1(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j6(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.foundation.text.input.c cVar, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, boolean z12, @qd.l androidx.compose.foundation.interaction.j jVar, boolean z13, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var) {
        this.f14020s = n7Var;
        this.f14021t = d7Var;
        this.f14022u = a0Var;
        this.f14023v = cVar;
        this.f14024w = z10;
        this.f14025x = z11;
        this.f14026y = m5Var;
        this.f14027z = fVar;
        this.A = z12;
        this.B = jVar;
        this.C = z13;
        this.D = h0Var;
        a0Var.k1(new Function0() { // from class: androidx.compose.foundation.text.input.internal.n5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.compose.ui.node.k.t(this.f14113a);
                return Unit.f107790a;
            }
        });
        this.E = new androidx.compose.foundation.e3(this.B, 0, new Function1() { // from class: androidx.compose.foundation.text.input.internal.p5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.yd(this.f14151a, ((Boolean) obj).booleanValue());
            }
        }, 2, null);
        androidx.compose.ui.input.pointer.c1 c1VarA = androidx.compose.ui.input.pointer.a1.a(new i());
        gc(c1VarA);
        this.F = c1VarA;
        androidx.compose.ui.draganddrop.k kVarC = p6.c(new Function0() { // from class: androidx.compose.foundation.text.input.internal.q5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j6.qd(this.f14171a);
            }
        }, new Function2() { // from class: androidx.compose.foundation.text.input.internal.r5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                j6.sc(this.f14181a, (androidx.compose.ui.platform.f1) obj, (androidx.compose.ui.platform.g1) obj2);
                return Boolean.TRUE;
            }
        }, new Function1() { // from class: androidx.compose.foundation.text.input.internal.s5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.sd(this.f14196a, (androidx.compose.ui.draganddrop.c) obj);
            }
        }, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.u5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.td(this.f14466a, (androidx.compose.ui.draganddrop.c) obj);
            }
        }, new Function1() { // from class: androidx.compose.foundation.text.input.internal.v5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.ud(this.f14529a, (o0.g) obj);
            }
        }, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.w5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.vd(this.f14556a, (androidx.compose.ui.draganddrop.c) obj);
            }
        }, new Function1() { // from class: androidx.compose.foundation.text.input.internal.x5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.uc(this.f14569a, (androidx.compose.ui.draganddrop.c) obj);
            }
        }, 72, null);
        gc(kVarC);
        this.H = kVarC;
        this.M = new androidx.compose.foundation.text.input.internal.d();
        this.Q = new f();
        this.X = new Function1() { // from class: androidx.compose.foundation.text.input.internal.y5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j6.nd(this.f14585a, (androidx.compose.foundation.text.b5) obj);
            }
        };
        this.Z = new Function0() { // from class: androidx.compose.foundation.text.input.internal.o5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return androidx.compose.foundation.content.internal.f.d(this.f14137a);
            }
        };
        this.f14019p0 = y8.g(Boolean.FALSE, null, 2, null);
    }

    public static /* synthetic */ boolean Bc(j6 j6Var) {
        ld(j6Var);
        return true;
    }

    public static androidx.compose.foundation.content.internal.c Dc(j6 j6Var) {
        return androidx.compose.foundation.content.internal.f.d(j6Var);
    }

    public static /* synthetic */ boolean Fc(j6 j6Var) {
        kd(j6Var);
        return true;
    }

    public static Unit Gc(j6 j6Var) {
        androidx.compose.ui.node.k.t(j6Var);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean Ic(j6 j6Var) {
        md(j6Var);
        return true;
    }

    public static /* synthetic */ boolean Jc(j6 j6Var) {
        ed(j6Var);
        return true;
    }

    public static Unit Kc(j6 j6Var) {
        androidx.compose.ui.node.k.t(j6Var);
        return Unit.f107790a;
    }

    private final boolean Ld() {
        androidx.compose.ui.platform.s5 s5Var;
        return ((androidx.compose.ui.focus.w0) this.E.K6()).a() && (s5Var = this.I) != null && s5Var.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Nd(Continuation<? super Unit> continuation) {
        Object objCollect = ((y.h) kotlinx.coroutines.flow.k.T1(kotlinx.coroutines.flow.k.j0(t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.i5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j6.Od(this.f14004a);
            }
        }), 1), 1)).collect(new g(), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Od(j6 j6Var) {
        return j6Var.f14020s.u().toString();
    }

    public static boolean Pc(j6 j6Var, int i10) {
        j6Var.Pd(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Pd(final int i10) {
        androidx.compose.foundation.text.input.f fVar;
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        if (i10 != androidx.compose.ui.text.input.t.f36761e) {
            aVar.getClass();
            if (i10 != androidx.compose.ui.text.input.t.f36760d && (fVar = this.f14027z) != null) {
                if (fVar == null) {
                    return true;
                }
                fVar.a(new Function0() { // from class: androidx.compose.foundation.text.input.internal.a6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return j6.Qd(this.f13750a, i10);
                    }
                });
                return true;
            }
        }
        return od(i10);
    }

    public static /* synthetic */ boolean Qc(j6 j6Var) {
        dd(j6Var);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Qd(j6 j6Var, int i10) {
        j6Var.Q.a(i10);
        return Unit.f107790a;
    }

    private final void Rd() {
        this.f14022u.e1(Ld());
        if (Ld() && this.L == null) {
            this.L = kotlinx.coroutines.k.f(Bb(), null, null, new h(null), 3, null);
        } else {
            if (Ld()) {
                return;
            }
            kotlinx.coroutines.m2 m2Var = this.L;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.L = null;
        }
    }

    private static final Unit Sc(j6 j6Var) {
        androidx.compose.ui.node.k.t(j6Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Sd(j6 j6Var) {
        return j6Var.Pd(j6Var.f14026y.u());
    }

    private static final androidx.compose.foundation.content.internal.c Td(j6 j6Var) {
        return androidx.compose.foundation.content.internal.f.d(j6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ud() {
        if (this.E.Lb()) {
            this.E.n4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.platform.v4 Vd() {
        androidx.compose.ui.platform.v4 v4Var = (androidx.compose.ui.platform.v4) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.B());
        if (v4Var != null) {
            return v4Var;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(boolean z10) {
        this.f14019p0.setValue(Boolean.valueOf(z10));
    }

    private final void bd() {
        int iB = ((r0.c) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.t())).b();
        r0.a.f118246b.getClass();
        if (iB == r0.a.f118247c) {
            return;
        }
        this.f14022u.g1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cd(boolean z10, j6 j6Var, androidx.compose.ui.autofill.b0 b0Var) {
        if (!z10) {
            return false;
        }
        CharSequence charSequenceC = b0Var.c();
        if (charSequenceC != null) {
            j6Var.f14020s.I(charSequenceC);
        }
        j6Var.Wd(true);
        kotlinx.coroutines.k.f(j6Var.Bb(), null, null, j6Var.new d(null), 3, null);
        return true;
    }

    private static final boolean dd(j6 j6Var) {
        kotlinx.coroutines.k.f(j6Var.Bb(), null, null, j6Var.new b(null), 3, null);
        return true;
    }

    private static final boolean ed(j6 j6Var) {
        kotlinx.coroutines.k.f(j6Var.Bb(), null, null, j6Var.new c(null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fd(j6 j6Var, List list) {
        androidx.compose.ui.text.m4 m4VarF = j6Var.f14021t.f();
        if (m4VarF != null) {
            return list.add(m4VarF);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean gd(boolean z10, j6 j6Var, androidx.compose.ui.text.f fVar) {
        if (!z10) {
            return false;
        }
        j6Var.f14020s.I(fVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hd(boolean z10, j6 j6Var, androidx.compose.ui.text.f fVar) {
        if (!z10) {
            return false;
        }
        n7.K(j6Var.f14020s, fVar, true, null, false, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean id(j6 j6Var, int i10, int i11, boolean z10) {
        androidx.compose.foundation.text.input.m mVarU = z10 ? j6Var.f14020s.u() : j6Var.f14020s.w();
        long jH = mVarU.h();
        if (!j6Var.f14024w || Math.min(i10, i11) < 0 || Math.max(i10, i11) > mVarU.length()) {
            return false;
        }
        if (i10 == androidx.compose.ui.text.t4.n(jH) && i11 == ((int) (jH & 4294967295L))) {
            return true;
        }
        long jB = androidx.compose.ui.text.u4.b(i10, i11);
        if (z10 || i10 == i11) {
            j6Var.f14022u.x1(androidx.compose.foundation.text.input.internal.selection.r0.None);
        } else {
            j6Var.f14022u.x1(androidx.compose.foundation.text.input.internal.selection.r0.Selection);
        }
        if (z10) {
            j6Var.f14020s.P(jB);
        } else {
            j6Var.f14020s.O(jB);
        }
        return true;
    }

    private static final boolean jd(j6 j6Var, int i10) {
        j6Var.Pd(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void je(boolean z10) {
        if (z10 || this.f14026y.B()) {
            this.Y = kotlinx.coroutines.k.f(Bb(), null, null, new j(androidx.compose.foundation.content.internal.f.d(this), null), 3, null);
        }
    }

    private static final boolean kd(j6 j6Var) {
        if (!j6Var.Ld()) {
            j6Var.Ud();
            return true;
        }
        if (j6Var.f14025x) {
            return true;
        }
        j6Var.Vd().a();
        return true;
    }

    private static final boolean ld(j6 j6Var) {
        if (!j6Var.Ld()) {
            j6Var.Ud();
        }
        j6Var.f14022u.x1(androidx.compose.foundation.text.input.internal.selection.r0.Selection);
        return true;
    }

    private static final Unit le(j6 j6Var) {
        androidx.compose.ui.node.k.t(j6Var);
        return Unit.f107790a;
    }

    private static final boolean md(j6 j6Var) {
        kotlinx.coroutines.k.f(j6Var.Bb(), null, null, j6Var.new a(null), 3, null);
        return true;
    }

    private final void me() {
        androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.text.input.internal.l5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j6.ne(this.f14092a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nd(j6 j6Var, androidx.compose.foundation.text.b5 b5Var) {
        kotlinx.coroutines.k.f(j6Var.Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new e(b5Var, j6Var, null), 1, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ne(j6 j6Var) {
        j6Var.I = (androidx.compose.ui.platform.s5) androidx.compose.ui.node.i.a(j6Var, androidx.compose.ui.platform.o1.H());
        j6Var.Rd();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean od(int i10) {
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.input.t.f36766j) {
            androidx.compose.ui.focus.s sVar = (androidx.compose.ui.focus.s) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.n());
            androidx.compose.ui.focus.h.f32076b.getClass();
            sVar.c(androidx.compose.ui.focus.h.f32077c);
            return true;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.input.t.f36765i) {
            androidx.compose.ui.focus.s sVar2 = (androidx.compose.ui.focus.s) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.n());
            androidx.compose.ui.focus.h.f32076b.getClass();
            sVar2.c(androidx.compose.ui.focus.h.f32078d);
            return true;
        }
        aVar.getClass();
        if (i10 != androidx.compose.ui.text.input.t.f36767k) {
            return false;
        }
        Vd().c();
        return true;
    }

    private final void pd() {
        kotlinx.coroutines.m2 m2Var = this.Y;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.Y = null;
        kotlinx.coroutines.flow.h0<Unit> h0Var = this.D;
        if (h0Var != null) {
            h0Var.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set qd(j6 j6Var) {
        return androidx.compose.foundation.content.internal.f.d(j6Var) != null ? h5.f13980b : h5.f13979a;
    }

    private static final boolean rd(j6 j6Var, androidx.compose.ui.platform.f1 f1Var, androidx.compose.ui.platform.g1 g1Var) {
        androidx.compose.ui.platform.f1 f1VarA;
        j6Var.xd();
        j6Var.f14022u.H();
        String strC = v.i.c(f1Var);
        androidx.compose.foundation.content.internal.c cVarD = androidx.compose.foundation.content.internal.f.d(j6Var);
        if (cVarD != null) {
            h.a.f119190b.getClass();
            v.h hVarC = cVarD.a().c(new v.h(f1Var, g1Var, h.a.f119192d, null, 8, null));
            strC = (hVarC == null || (f1VarA = hVarC.a()) == null) ? null : v.i.c(f1VarA);
        }
        String str = strC;
        if (str == null) {
            return true;
        }
        n7.K(j6Var.f14020s, str, false, null, false, 14, null);
        return true;
    }

    public static /* synthetic */ boolean sc(j6 j6Var, androidx.compose.ui.platform.f1 f1Var, androidx.compose.ui.platform.g1 g1Var) {
        rd(j6Var, f1Var, g1Var);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sd(j6 j6Var, androidx.compose.ui.draganddrop.c cVar) {
        if (androidx.compose.foundation.content.internal.f.d(j6Var) != null) {
            androidx.compose.foundation.content.internal.a.b(j6Var, cVar);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit td(j6 j6Var, androidx.compose.ui.draganddrop.c cVar) {
        v.e eVarA;
        j1.a aVar = new j1.a();
        j6Var.B.a(aVar);
        j6Var.G = aVar;
        androidx.compose.foundation.content.internal.c cVarD = androidx.compose.foundation.content.internal.f.d(j6Var);
        if (cVarD != null && (eVarA = cVarD.a()) != null) {
            eVarA.a();
        }
        return Unit.f107790a;
    }

    public static Unit uc(j6 j6Var, androidx.compose.ui.draganddrop.c cVar) {
        j6Var.xd();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ud(j6 j6Var, o0.g gVar) {
        long jE = e7.e(j6Var.f14021t, gVar.B());
        int i10 = d7.i(j6Var.f14021t, jE, false, 2, null);
        if (i10 >= 0) {
            j6Var.f14020s.O(androidx.compose.ui.text.u4.b(i10, i10));
        }
        j6Var.f14022u.u1(androidx.compose.foundation.text.m4.Cursor, jE);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit vd(j6 j6Var, androidx.compose.ui.draganddrop.c cVar) {
        v.e eVarA;
        j6Var.xd();
        j6Var.f14022u.H();
        androidx.compose.foundation.content.internal.c cVarD = androidx.compose.foundation.content.internal.f.d(j6Var);
        if (cVarD != null && (eVarA = cVarD.a()) != null) {
            eVarA.e();
        }
        return Unit.f107790a;
    }

    private static final Unit wd(j6 j6Var, androidx.compose.ui.draganddrop.c cVar) {
        j6Var.xd();
        return Unit.f107790a;
    }

    private final void xd() {
        j1.a aVar = this.G;
        if (aVar != null) {
            this.B.a(new j1.b(aVar));
            this.G = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit yd(j6 j6Var, boolean z10) {
        boolean z11 = j6Var.f14024w && !j6Var.f14025x;
        if (z10) {
            j6Var.bd();
            if (z11) {
                j6Var.je(false);
            }
        } else {
            j6Var.pd();
            n7 n7Var = j6Var.f14020s;
            androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
            androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
            androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
            qVar.n().l().e();
            androidx.compose.foundation.text.input.k kVarN = qVar.n();
            kVarN.i();
            n7Var.T(kVarN);
            qVar.f(cVar, true, cVar2);
            qVar.B(true);
            j6Var.f14020s.l();
        }
        j6Var.me();
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean zd() {
        return ((Boolean) this.f14019p0.getValue()).booleanValue();
    }

    public final boolean Ad() {
        return this.f14024w;
    }

    @qd.m
    public final androidx.compose.foundation.text.input.c Bd() {
        return this.f14023v;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j Cd() {
        return this.B;
    }

    @qd.m
    public final androidx.compose.foundation.text.input.f Dd() {
        return this.f14027z;
    }

    @qd.l
    public final androidx.compose.foundation.text.m5 Ed() {
        return this.f14026y;
    }

    public final boolean Fd() {
        return this.f14025x;
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.H.G(j0Var);
    }

    @Override // androidx.compose.ui.input.key.h
    public boolean G9(@qd.l KeyEvent keyEvent) {
        return this.M.d(keyEvent, this.f14020s, this.f14021t, this.f14022u, this.X, Vd(), this.f14024w && !this.f14025x, this.A, new Function0() { // from class: androidx.compose.foundation.text.input.internal.z5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(j6.Sd(this.f14604a));
            }
        });
    }

    public final boolean Gd() {
        return this.A;
    }

    @qd.m
    public final kotlinx.coroutines.flow.h0<Unit> Hd() {
        return this.D;
    }

    @qd.l
    public final androidx.compose.foundation.text.input.internal.selection.a0 Id() {
        return this.f14022u;
    }

    @qd.l
    public final n7 Jd() {
        return this.f14020s;
    }

    @qd.l
    public final d7 Kd() {
        return this.f14021t;
    }

    public final boolean Md() {
        return this.C;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        me();
        this.f14022u.j1(this.Z);
        if (this.f14024w) {
            gc(this.E);
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        pd();
        this.f14022u.j1(null);
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        if (zd()) {
            androidx.compose.ui.graphics.drawscope.f.d4(cVar, androidx.compose.foundation.text.m.f((androidx.compose.ui.graphics.x1) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.m.c()), ((androidx.compose.ui.graphics.h2) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.m.d())).M(), androidx.compose.ui.graphics.j2.b(1308617531)), 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
    }

    @Override // androidx.compose.ui.node.k2
    public boolean W5() {
        return true;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        me();
    }

    public final void Xd(boolean z10) {
        this.f14024w = z10;
    }

    public final void Yd(@qd.m androidx.compose.foundation.text.input.c cVar) {
        this.f14023v = cVar;
    }

    public final void Zd(@qd.l androidx.compose.foundation.interaction.j jVar) {
        this.B = jVar;
    }

    public final void ae(@qd.m androidx.compose.foundation.text.input.f fVar) {
        this.f14027z = fVar;
    }

    public final void be(@qd.l androidx.compose.foundation.text.m5 m5Var) {
        this.f14026y = m5Var;
    }

    public final void ce(boolean z10) {
        this.C = z10;
    }

    public final void de(boolean z10) {
        this.f14025x = z10;
    }

    public final void ee(boolean z10) {
        this.A = z10;
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        this.F.f7(sVar, uVar, j10);
    }

    public final void fe(@qd.m kotlinx.coroutines.flow.h0<Unit> h0Var) {
        this.D = h0Var;
    }

    public final void ge(@qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        this.f14022u = a0Var;
    }

    public final void he(@qd.l n7 n7Var) {
        this.f14020s = n7Var;
    }

    public final void ie(@qd.l d7 d7Var) {
        this.f14021t = d7Var;
    }

    public final void ke(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.foundation.text.input.c cVar, boolean z10, boolean z11, @qd.l androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, boolean z12, @qd.l androidx.compose.foundation.interaction.j jVar, boolean z13, @qd.m kotlinx.coroutines.flow.h0<Unit> h0Var) {
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var2;
        boolean z14;
        kotlinx.coroutines.m2 m2Var;
        boolean z15 = this.f14024w;
        boolean z16 = z15 && !this.f14025x;
        n7 n7Var2 = this.f14020s;
        androidx.compose.foundation.text.m5 m5Var2 = this.f14026y;
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var3 = this.f14022u;
        androidx.compose.foundation.interaction.j jVar2 = this.B;
        boolean z17 = this.C;
        kotlinx.coroutines.flow.h0<Unit> h0Var2 = this.D;
        if (!z10 || z11) {
            a0Var2 = a0Var3;
            z14 = false;
        } else {
            a0Var2 = a0Var3;
            z14 = true;
        }
        this.f14020s = n7Var;
        this.f14021t = d7Var;
        this.f14022u = a0Var;
        this.f14023v = cVar;
        this.f14024w = z10;
        this.f14025x = z11;
        this.f14026y = m5Var;
        this.f14027z = fVar;
        this.A = z12;
        this.B = jVar;
        this.C = z13;
        this.D = h0Var;
        if (z14 != z16 || !Intrinsics.g(n7Var, n7Var2) || !Intrinsics.g(m5Var, m5Var2) || !Intrinsics.g(h0Var, h0Var2)) {
            if (z14 && (Ld() || this.Y != null)) {
                je(false);
            } else if (!z14) {
                pd();
            }
        }
        if (z10 != z15 || z14 != z16 || m5Var.u() != m5Var2.u() || z13 != z17) {
            androidx.compose.ui.node.k.z(this).i1();
        }
        if (!Intrinsics.g(a0Var, a0Var2)) {
            this.F.L8();
            if (Lb()) {
                a0Var.j1(this.Z);
                if (Ld() && (m2Var = this.L) != null) {
                    if (m2Var != null) {
                        m2.a.b(m2Var, null, 1, null);
                    }
                    this.L = kotlinx.coroutines.k.f(Bb(), null, null, new k(a0Var, null), 3, null);
                }
            }
            a0Var.k1(new Function0() { // from class: androidx.compose.foundation.text.input.internal.m5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    androidx.compose.ui.node.k.t(this.f14101a);
                    return Unit.f107790a;
                }
            });
        }
        if (!Intrinsics.g(jVar, jVar2)) {
            this.F.L8();
            if (this.E.Lb()) {
                this.E.Dc(jVar);
            }
        }
        if (z10 != z15) {
            if (!z10) {
                nc(this.E);
            } else {
                gc(this.E);
                this.E.Dc(jVar);
            }
        }
    }

    @Override // androidx.compose.ui.input.key.h
    public boolean p3(@qd.l KeyEvent keyEvent) {
        return this.M.e(keyEvent, this.f14020s, this.f14022u, (androidx.compose.ui.focus.s) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.n()), Vd());
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        this.F.s4();
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f14021t.p(j0Var);
        if (this.f14024w) {
            this.E.t0(j0Var);
        }
    }

    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l androidx.compose.ui.focus.c0 c0Var) {
        c0Var.O(this.f14022u.p0());
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        this.H.w(j10);
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.foundation.text.input.m mVarR = this.f14020s.r();
        long jH = mVarR.h();
        androidx.compose.ui.semantics.h0.M1(k0Var, new androidx.compose.ui.text.f(this.f14020s.u().toString(), null, 2, null));
        androidx.compose.ui.semantics.h0.H1(k0Var, new androidx.compose.ui.text.f(mVarR.toString(), null, 2, null));
        androidx.compose.ui.semantics.h0.h2(k0Var, jH);
        androidx.compose.ui.semantics.h0.g2(k0Var, this.f14020s.t());
        androidx.compose.ui.semantics.h0.N1(k0Var, new androidx.compose.ui.semantics.j(this.f14020s.v()));
        if (!this.f14024w) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        if (this.C) {
            androidx.compose.ui.semantics.h0.l1(k0Var);
        }
        final boolean z10 = this.f14024w && !this.f14025x;
        androidx.compose.ui.semantics.h0.G1(k0Var, z10);
        androidx.compose.ui.semantics.h0.C1(k0Var, androidx.compose.ui.autofill.x.f31752a.d());
        androidx.compose.ui.semantics.h0.I1(k0Var, androidx.compose.ui.autofill.c0.e(androidx.compose.ui.autofill.b0.f31705a, mVarR));
        androidx.compose.ui.semantics.h0.Y0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.t5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(j6.cd(z10, this, (androidx.compose.ui.autofill.b0) obj));
            }
        }, 1, null);
        int iV = this.f14026y.v();
        b0.a aVar = androidx.compose.ui.text.input.b0.f36631b;
        aVar.getClass();
        if (iV == androidx.compose.ui.text.input.b0.f36638i) {
            androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.p());
        } else {
            aVar.getClass();
            if (iV == androidx.compose.ui.text.input.b0.f36639j) {
                androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.t());
            } else {
                aVar.getClass();
                if (iV == androidx.compose.ui.text.input.b0.f36640k) {
                    androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.t());
                } else {
                    aVar.getClass();
                    if (iV == androidx.compose.ui.text.input.b0.f36636g) {
                        androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.C());
                    }
                }
            }
        }
        androidx.compose.ui.semantics.h0.r0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.c6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(j6.fd(this.f13823a, (List) obj));
            }
        }, 1, null);
        if (z10) {
            androidx.compose.ui.semantics.h0.f2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.d6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(j6.gd(z10, this, (androidx.compose.ui.text.f) obj));
                }
            }, 1, null);
            androidx.compose.ui.semantics.h0.G0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.e6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(j6.hd(z10, this, (androidx.compose.ui.text.f) obj));
                }
            }, 1, null);
        }
        androidx.compose.ui.semantics.h0.X1(k0Var, null, new Function3() { // from class: androidx.compose.foundation.text.input.internal.f6
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(j6.id(this.f13949a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue()));
            }
        }, 1, null);
        final int iU = this.f14026y.u();
        androidx.compose.ui.semantics.h0.a1(k0Var, iU, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.g6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                j6.Pc(this.f13970a, iU);
                return Boolean.TRUE;
            }
        }, 2, null);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.h6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                j6.Fc(this.f13981a);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.c1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.i6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                j6.Bc(this.f14005a);
                return Boolean.TRUE;
            }
        }, 1, null);
        if (!androidx.compose.ui.text.t4.h(jH) && !this.C) {
            androidx.compose.ui.semantics.h0.j(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.j5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    j6.Ic(this.f14017a);
                    return Boolean.TRUE;
                }
            }, 1, null);
            if (this.f14024w && !this.f14025x) {
                androidx.compose.ui.semantics.h0.l(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.k5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        j6.Qc(this.f14081a);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }
        }
        if (z10) {
            androidx.compose.ui.semantics.h0.n1(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.input.internal.b6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    j6.Jc(this.f13759a);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        androidx.compose.foundation.text.input.c cVar = this.f14023v;
        if (cVar != null) {
            cVar.w0(k0Var);
        }
        if (this.f14024w) {
            this.E.w0(k0Var);
        }
    }
}