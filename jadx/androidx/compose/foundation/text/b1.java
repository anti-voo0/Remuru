package androidx.compose.foundation.text;

import androidx.compose.foundation.text.b1;
import androidx.compose.foundation.text.input.internal.selection.a0;
import androidx.compose.foundation.text.input.p;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÝ\u0001\u0010%\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f28\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u0012\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001aó\u0001\u0010*\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f28\b\u0002\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\u0012\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0011¢\u0006\u0002\b\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010)\u001a\u00020\u0004H\u0001¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010.\u001a\u00020\u0002*\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/\u001a#\u00104\u001a\u00020\u0002*\u00020\u00022\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00107\u001a\u00020\u00182\u0006\u00106\u001a\u000200H\u0001¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u00020\u00182\u0006\u00106\u001a\u000200H\u0001¢\u0006\u0004\b9\u00108\u001að\u0001\u0010I\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020\u00042\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010C\u001a\u00020A2\b\b\u0002\u0010E\u001a\u00020D2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180<2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d23\b\u0002\u0010H\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0002\bF¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0002\bFH\u0007¢\u0006\u0004\bI\u0010J\u001að\u0001\u0010L\u001a\u00020\u00182\u0006\u0010;\u001a\u00020K2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020\u00042\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010C\u001a\u00020A2\b\b\u0002\u0010E\u001a\u00020D2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180<2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d23\b\u0002\u0010H\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0002\bF¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0002\bFH\u0007¢\u0006\u0004\bL\u0010M\u001aä\u0001\u0010N\u001a\u00020\u00182\u0006\u0010;\u001a\u00020:2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020\u00042\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010E\u001a\u00020D2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d23\b\u0002\u0010H\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0002\bF¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0002\bFH\u0007¢\u0006\u0004\bN\u0010O\u001aä\u0001\u0010P\u001a\u00020\u00182\u0006\u0010;\u001a\u00020K2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020\u00042\b\b\u0002\u0010B\u001a\u00020A2\b\b\u0002\u0010E\u001a\u00020D2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180<2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d23\b\u0002\u0010H\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0002\bF¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020\u00180<¢\u0006\u0002\bFH\u0007¢\u0006\u0004\bP\u0010Q\"\u0014\u0010T\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S\"\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006_²\u0006\f\u0010Y\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010[\u001a\u00020Z8\nX\u008a\u0084\u0002²\u0006\f\u0010\\\u001a\u00020Z8\nX\u008a\u0084\u0002²\u0006\u000e\u0010]\u001a\u00020K8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010^\u001a\u00020:8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/input/o;", "decorator", "Landroidx/compose/foundation/m6;", "scrollState", "C", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/o;Landroidx/compose/foundation/m6;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/foundation/text/input/internal/s;", "codepointTransformation", "isPassword", "D", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/o;Landroidx/compose/foundation/m6;ZLandroidx/compose/runtime/h0;III)V", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "s0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/input/internal/d7;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Lkotlinx/coroutines/r0;", "coroutineScope", "r0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;", "selectionState", "h0", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/runtime/h0;I)V", "l0", "", "value", "Lkotlin/Function1;", "onValueChange", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/runtime/q;", "innerTextField", "decorationBox", "G", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/text/input/y0;", "E", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "H", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "F", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/ui/text/input/j1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "a", "Landroidx/compose/foundation/text/input/o;", "DefaultTextFieldDecorator", "Landroidx/compose/ui/unit/m;", "b", "J", "MinTouchTargetSizeForHandles", "cursorHandleVisible", "Landroidx/compose/foundation/text/input/internal/selection/g;", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 ClipboardEventsHandler.jvmAndAndroid.kt\nandroidx/compose/foundation/text/ClipboardEventsHandler_jvmAndAndroidKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1038:1\n75#2:1039\n75#2:1040\n75#2:1047\n75#2:1087\n75#2:1094\n75#2:1095\n1047#3,6:1041\n1047#3,6:1048\n1047#3,3:1054\n1050#3,3:1058\n1047#3,6:1061\n1047#3,3:1074\n1050#3,3:1078\n1047#3,6:1081\n1047#3,6:1088\n1047#3,6:1096\n1047#3,6:1105\n1047#3,6:1111\n1047#3,6:1117\n1047#3,6:1159\n1047#3,6:1165\n1047#3,6:1171\n1047#3,6:1177\n1047#3,6:1183\n1047#3,6:1189\n1047#3,6:1195\n1047#3,6:1201\n1047#3,6:1207\n1047#3,6:1213\n1047#3,6:1219\n1047#3,6:1225\n1047#3,6:1231\n1047#3,6:1237\n1047#3,6:1243\n1047#3,6:1249\n1047#3,6:1255\n1047#3,6:1261\n1047#3,6:1267\n1047#3,6:1273\n1#4:1057\n615#5:1067\n612#5,6:1068\n613#6:1077\n29#7,3:1102\n70#8:1123\n67#8,9:1124\n77#8:1158\n70#8:1284\n67#8,9:1285\n77#8:1319\n81#9,6:1133\n88#9,6:1148\n96#9:1157\n81#9,6:1294\n88#9,6:1309\n96#9:1318\n402#10,9:1139\n411#10,3:1154\n402#10,9:1300\n411#10,3:1315\n68#11,5:1279\n85#12:1320\n85#12:1321\n85#12:1322\n85#12:1323\n117#12,2:1324\n85#12:1326\n117#12,2:1327\n118#13:1329\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n*L\n256#1:1039\n257#1:1040\n267#1:1047\n308#1:1087\n325#1:1094\n326#1:1095\n261#1:1041,6\n268#1:1048,6\n273#1:1054,3\n273#1:1058,3\n291#1:1061,6\n298#1:1074,3\n298#1:1078,3\n307#1:1081,6\n310#1:1088,6\n329#1:1096,6\n383#1:1105,6\n399#1:1111,6\n409#1:1117,6\n568#1:1159,6\n573#1:1165,6\n577#1:1171,6\n589#1:1177,6\n601#1:1183,6\n610#1:1189,6\n620#1:1195,6\n632#1:1201,6\n641#1:1207,6\n772#1:1213,6\n780#1:1219,6\n786#1:1225,6\n797#1:1231,6\n801#1:1237,6\n929#1:1243,6\n937#1:1249,6\n973#1:1255,6\n974#1:1261,6\n1013#1:1267,6\n1014#1:1273,6\n298#1:1067\n298#1:1068,6\n298#1:1077\n376#1:1102,3\n466#1:1123\n466#1:1124,9\n466#1:1158\n480#1:1284\n480#1:1285,9\n480#1:1319\n466#1:1133,6\n466#1:1148,6\n466#1:1157\n480#1:1294,6\n480#1:1309,6\n480#1:1318\n466#1:1139,9\n466#1:1154,3\n480#1:1300,9\n480#1:1315,3\n399#1:1279,5\n568#1:1320\n589#1:1321\n620#1:1322\n780#1:1323\n780#1:1324,2\n797#1:1326\n797#1:1327,2\n661#1:1329\n*E\n"})
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.text.input.o f13126a = c.f13162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f13127b;

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt\n*L\n1#1,629:1\n399#2:630\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13128a;

        public a(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13128a = a0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f13128a.f0();
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/foundation/text/b1$b", "Landroidx/compose/foundation/text/input/internal/selection/q0;", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "selectionState", "Lo0/j;", "rect", "", "a", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,1038:1\n1906#2,7:1039\n1906#2,7:1046\n1906#2,7:1053\n1906#2,7:1060\n1906#2,7:1067\n*S KotlinDebug\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n340#1:1039,7\n346#1:1046,7\n352#1:1053,7\n358#1:1060,7\n362#1:1067,7\n*E\n"})
    public static final class b implements androidx.compose.foundation.text.input.internal.selection.q0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.b5 f13129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f13130b;

        /* JADX INFO: compiled from: BasicTextField.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1", f = "BasicTextField.kt", i = {0, 0}, l = {336}, m = "showTextToolbar", n = {"rect", "$this$showTextToolbar_u24lambda_u240"}, s = {"L$0", "L$3"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f13131a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f13132b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f13133c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f13134d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f13135e;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f13137g;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f13135e = obj;
                this.f13137g |= Integer.MIN_VALUE;
                return b.this.a(null, null, this);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.b1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BasicTextField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$1$1", f = "BasicTextField.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0101b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13139b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0101b(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super C0101b> continuation) {
                super(2, continuation);
                this.f13139b = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0101b(this.f13139b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13138a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f13139b;
                    this.f13138a = 1;
                    if (androidx.compose.foundation.text.input.internal.selection.a0.J(a0Var, false, this, 1, null) == coroutineSingletons) {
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
                return ((C0101b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: BasicTextField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$2$1", f = "BasicTextField.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13140a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13141b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f13141b = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f13141b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13140a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f13141b;
                    this.f13140a = 1;
                    if (a0Var.X0(this) == coroutineSingletons) {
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

        /* JADX INFO: compiled from: BasicTextField.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$3$1", f = "BasicTextField.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13143b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f13143b = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f13143b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13142a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.text.input.internal.selection.a0 a0Var = this.f13143b;
                    this.f13142a = 1;
                    if (a0Var.N(this) == coroutineSingletons) {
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

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n341#2,4:1978\n*E\n"})
        public static final class e implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13144a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.r0 f13145b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f13146c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13147d;

            public e(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.internal.selection.r0 r0Var, kotlinx.coroutines.r0 r0Var2, androidx.compose.foundation.text.input.internal.selection.a0 a0Var2) {
                this.f13144a = a0Var;
                this.f13145b = r0Var;
                this.f13146c = r0Var2;
                this.f13147d = a0Var2;
            }

            public final void d() {
                kotlinx.coroutines.k.f(this.f13146c, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0101b(this.f13147d, null), 1, null);
                this.f13144a.x1(this.f13145b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n347#2,4:1978\n*E\n"})
        public static final class f implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.r0 f13149b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f13150c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13151d;

            public f(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.internal.selection.r0 r0Var, kotlinx.coroutines.r0 r0Var2, androidx.compose.foundation.text.input.internal.selection.a0 a0Var2) {
                this.f13148a = a0Var;
                this.f13149b = r0Var;
                this.f13150c = r0Var2;
                this.f13151d = a0Var2;
            }

            public final void d() {
                kotlinx.coroutines.k.f(this.f13150c, null, kotlinx.coroutines.t0.UNDISPATCHED, new c(this.f13151d, null), 1, null);
                this.f13148a.x1(this.f13149b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n353#2,4:1978\n*E\n"})
        public static final class g implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13152a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.r0 f13153b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f13154c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13155d;

            public g(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.internal.selection.r0 r0Var, kotlinx.coroutines.r0 r0Var2, androidx.compose.foundation.text.input.internal.selection.a0 a0Var2) {
                this.f13152a = a0Var;
                this.f13153b = r0Var;
                this.f13154c = r0Var2;
                this.f13155d = a0Var2;
            }

            public final void d() {
                kotlinx.coroutines.k.f(this.f13154c, null, kotlinx.coroutines.t0.UNDISPATCHED, new d(this.f13155d, null), 1, null);
                this.f13152a.x1(this.f13153b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n359#2,2:1978\n*E\n"})
        public static final class h implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.r0 f13157b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13158c;

            public h(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.internal.selection.r0 r0Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var2) {
                this.f13156a = a0Var;
                this.f13157b = r0Var;
                this.f13158c = a0Var2;
            }

            public final void d() {
                this.f13158c.a1();
                this.f13156a.x1(this.f13157b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n+ 2 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1\n*L\n1#1,1977:1\n363#2,2:1978\n*E\n"})
        public static final class i implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13159a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.r0 f13160b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13161c;

            public i(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.foundation.text.input.internal.selection.r0 r0Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var2) {
                this.f13159a = a0Var;
                this.f13160b = r0Var;
                this.f13161c = a0Var2;
            }

            public final void d() {
                this.f13161c.z();
                this.f13159a.x1(this.f13160b);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        b(androidx.compose.ui.platform.b5 b5Var, kotlinx.coroutines.r0 r0Var) {
            this.f13129a = b5Var;
            this.f13130b = r0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.foundation.text.input.internal.selection.q0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, o0.j jVar, Continuation<? super Unit> continuation) {
            a aVar;
            o0.j jVar2;
            androidx.compose.ui.platform.b5 b5Var;
            kotlinx.coroutines.r0 r0Var;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f13137g;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f13137g = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f13135e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f13137g;
            if (i11 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.platform.b5 b5Var2 = this.f13129a;
                kotlinx.coroutines.r0 r0Var2 = this.f13130b;
                aVar.f13131a = jVar;
                aVar.f13132b = b5Var2;
                aVar.f13133c = r0Var2;
                aVar.f13134d = a0Var;
                aVar.f13137g = 1;
                if (a0Var.t1(aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar2 = jVar;
                b5Var = b5Var2;
                r0Var = r0Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                a0Var = (androidx.compose.foundation.text.input.internal.selection.a0) aVar.f13134d;
                r0Var = (kotlinx.coroutines.r0) aVar.f13133c;
                androidx.compose.ui.platform.b5 b5Var3 = (androidx.compose.ui.platform.b5) aVar.f13132b;
                o0.j jVar3 = (o0.j) aVar.f13131a;
                ResultKt.n(obj);
                jVar2 = jVar3;
                b5Var = b5Var3;
            }
            boolean zD = a0Var.D();
            androidx.compose.foundation.text.input.internal.selection.r0 r0Var3 = androidx.compose.foundation.text.input.internal.selection.r0.None;
            b5Var.d(jVar2, !zD ? null : new e(a0Var, r0Var3, r0Var, a0Var), !a0Var.F() ? null : new f(a0Var, r0Var3, r0Var, a0Var), !a0Var.E() ? null : new g(a0Var, r0Var3, r0Var, a0Var), !a0Var.G() ? null : new h(a0Var, androidx.compose.foundation.text.input.internal.selection.r0.Selection, a0Var), a0Var.C() ? new i(a0Var, r0Var3, a0Var) : null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.internal.selection.q0
        public void b() {
            if (this.f13129a.getStatus() == androidx.compose.ui.platform.d5.Shown) {
                this.f13129a.c();
            }
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "it", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    static final class c implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f13162a = new c();

        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(c cVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            cVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.internal.k0(endOffset = 32336, key = -2101003086, startOffset = 32328)
        @androidx.compose.runtime.r(scheme = "[0[0]]")
        @androidx.compose.runtime.q
        public final void a(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
            int i11;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2101003086);
            if ((i10 & 6) == 0) {
                i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-2101003086, i11, -1, "androidx.compose.foundation.text.DefaultTextFieldDecorator.<no name provided>.Decoration (BasicTextField.kt:649)");
                }
                if (androidx.compose.foundation.s0.a(i11 & 14, function2, h0VarA0)) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0VarA0.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.c1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return b1.c.c(this.f13200a, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements androidx.compose.foundation.text.selection.a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13163a;

        d(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13163a = a0Var;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final long a() {
            return this.f13163a.i0(true).l();
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$TextFieldCursorHandle$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13164a;

        e(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13164a = a0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objM = this.f13164a.M(n0Var, continuation);
            return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements androidx.compose.foundation.text.selection.a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13165a;

        f(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13165a = a0Var;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final long a() {
            return this.f13165a.z0(true, true).l();
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$TextFieldSelectionHandles$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13166a;

        g(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13166a = a0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objB1 = this.f13166a.b1(n0Var, true, continuation);
            return objB1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objB1 : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class h implements androidx.compose.foundation.text.selection.a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13167a;

        h(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13167a = a0Var;
        }

        @Override // androidx.compose.foundation.text.selection.a0
        public final long a() {
            return this.f13167a.z0(false, true).l();
        }
    }

    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextField.kt\nandroidx/compose/foundation/text/BasicTextFieldKt$TextFieldSelectionHandles$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1038:1\n1#2:1039\n*E\n"})
    static final class i implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.a0 f13168a;

        i(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
            this.f13168a = a0Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Object objB1 = this.f13168a.b1(n0Var, false, continuation);
            return objB1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objB1 : Unit.f107790a;
        }
    }

    static {
        float f10 = 40;
        f13127b = androidx.compose.ui.unit.j.b(f10, f10);
    }

    public static Unit B(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    @androidx.compose.runtime.internal.k0(endOffset = 13073, key = 469439921, startOffset = 11559)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.input.o oVar, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        int i16;
        androidx.compose.foundation.text.input.c cVar2;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.text.input.p pVar2;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function22;
        final androidx.compose.foundation.text.input.o oVar2;
        final boolean z14;
        final boolean z15;
        final androidx.compose.foundation.text.input.c cVar3;
        final androidx.compose.ui.text.v4 v4Var3;
        final androidx.compose.ui.g0 g0Var3;
        final m5 m5Var3;
        final androidx.compose.foundation.text.input.f fVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.m6 m6Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.foundation.text.input.f fVar3;
        androidx.compose.foundation.text.input.p pVarA;
        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function23;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.text.input.o oVar3;
        androidx.compose.foundation.text.input.h hVar3;
        androidx.compose.ui.graphics.x1 x1Var3;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(469439921);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i33 = i12 & 2;
        if (i33 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i13 |= h0VarA0.P(z12) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        i13 |= h0VarA0.P(z13) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    int i34 = 8192;
                    if (i16 == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            cVar2 = cVar;
                            i13 |= h0VarA0.M(cVar2) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                            v4Var2 = v4Var;
                        } else {
                            v4Var2 = v4Var;
                            if ((i10 & n.c.f61245m) == 0) {
                                i13 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                            }
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                            m5Var2 = m5Var;
                        } else {
                            m5Var2 = m5Var;
                            if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                            }
                        }
                        i19 = i12 & 128;
                        if (i19 != 0) {
                            i13 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                        }
                        i20 = i12 & 256;
                        if (i20 != 0) {
                            i13 |= 100663296;
                        } else {
                            if ((i10 & 100663296) == 0) {
                                i21 = i20;
                                i13 |= h0VarA0.M(pVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i22 = i12 & 512;
                            if (i22 != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i23 = i22;
                                    i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                                }
                                i24 = i12 & 1024;
                                if (i24 != 0) {
                                    i26 = i11 | 6;
                                    i25 = i24;
                                } else if ((i11 & 6) == 0) {
                                    i25 = i24;
                                    i26 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                                } else {
                                    i25 = i24;
                                    i26 = i11;
                                }
                                i27 = i12 & 2048;
                                if (i27 != 0) {
                                    i26 |= 48;
                                    i28 = i27;
                                } else if ((i11 & 48) == 0) {
                                    i28 = i27;
                                    i26 |= h0VarA0.M(x1Var) ? 32 : 16;
                                } else {
                                    i28 = i27;
                                }
                                int i35 = i26;
                                i29 = i12 & 4096;
                                if (i29 != 0) {
                                    i30 = i35 | androidx.media3.exoplayer.i5.R0;
                                } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i30 = i35 | (h0VarA0.M(hVar) ? 256 : 128);
                                } else {
                                    i30 = i35;
                                }
                                i31 = i12 & 8192;
                                if (i31 != 0) {
                                    i32 = i30 | 3072;
                                } else {
                                    int i36 = i30;
                                    if ((i11 & 3072) == 0) {
                                        i32 = i36 | ((i11 & 4096) == 0 ? h0VarA0.M(oVar) : h0VarA0.t0(oVar) ? 2048 : 1024);
                                    } else {
                                        i32 = i36;
                                    }
                                }
                                if ((i11 & 24576) == 0) {
                                    if ((i12 & 16384) == 0 && h0VarA0.M(m6Var)) {
                                        i34 = 16384;
                                    }
                                    i32 |= i34;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i33 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i14 != 0) {
                                            z12 = true;
                                        }
                                        if (i15 != 0) {
                                            z13 = false;
                                        }
                                        if (i16 != 0) {
                                            cVar2 = null;
                                        }
                                        if (i17 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        if (i18 != 0) {
                                            m5.f14781h.getClass();
                                            m5Var2 = m5.f14783j;
                                        }
                                        fVar3 = i19 != 0 ? null : fVar;
                                        pVarA = i21 != 0 ? androidx.compose.foundation.text.input.p.f14624a.a() : pVar;
                                        function23 = i23 != 0 ? null : function2;
                                        jVar3 = i25 != 0 ? null : jVar;
                                        androidx.compose.ui.graphics.x1 x1VarA = i28 != 0 ? z.f16068a.a() : x1Var;
                                        androidx.compose.foundation.text.input.h hVar4 = i29 != 0 ? null : hVar;
                                        oVar3 = i31 == 0 ? oVar : null;
                                        if ((i12 & 16384) != 0) {
                                            i32 &= -57345;
                                            hVar3 = hVar4;
                                            x1Var3 = x1VarA;
                                            m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                        } else {
                                            hVar3 = hVar4;
                                            x1Var3 = x1VarA;
                                            m6VarF = m6Var;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 16384) != 0) {
                                            i32 &= -57345;
                                        }
                                        pVarA = pVar;
                                        function23 = function2;
                                        jVar3 = jVar;
                                        x1Var3 = x1Var;
                                        hVar3 = hVar;
                                        oVar3 = oVar;
                                        m6VarF = m6Var;
                                        v4Var4 = v4Var2;
                                        fVar3 = fVar;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(469439921, i13, i32, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:204)");
                                    }
                                    int i37 = (i32 & 14) | androidx.media3.exoplayer.i5.R0 | (i32 & org.objectweb.asm.w.Y1);
                                    int i38 = i32 << 3;
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    androidx.compose.foundation.text.input.p pVar3 = pVarA;
                                    Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function24 = function23;
                                    h0Var2 = h0VarA0;
                                    androidx.compose.foundation.text.input.c cVar4 = cVar2;
                                    m5 m5Var4 = m5Var2;
                                    androidx.compose.foundation.interaction.j jVar4 = jVar3;
                                    androidx.compose.foundation.text.input.o oVar4 = oVar3;
                                    D(qVar, g0Var4, z12, z13, cVar4, v4Var4, m5Var4, fVar3, pVar3, function24, jVar4, x1Var3, null, hVar3, oVar4, m6VarF, false, h0Var2, i13 & 2147483646, i37 | (i38 & 7168) | (57344 & i38) | (i38 & org.objectweb.asm.w.f117652d), 65536);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z14 = z12;
                                    z15 = z13;
                                    cVar3 = cVar4;
                                    v4Var3 = v4Var4;
                                    m5Var3 = m5Var4;
                                    fVar2 = fVar3;
                                    pVar2 = pVar3;
                                    function22 = function24;
                                    jVar2 = jVar4;
                                    x1Var2 = x1Var3;
                                    hVar2 = hVar3;
                                    oVar2 = oVar4;
                                    m6Var2 = m6VarF;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    pVar2 = pVar;
                                    function22 = function2;
                                    oVar2 = oVar;
                                    z14 = z12;
                                    z15 = z13;
                                    cVar3 = cVar2;
                                    v4Var3 = v4Var2;
                                    g0Var3 = g0Var2;
                                    m5Var3 = m5Var2;
                                    fVar2 = fVar;
                                    jVar2 = jVar;
                                    x1Var2 = x1Var;
                                    hVar2 = hVar;
                                    m6Var2 = m6Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.l0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return b1.I(qVar, g0Var3, z14, z15, cVar3, v4Var3, m5Var3, fVar2, pVar2, function22, jVar2, x1Var2, hVar2, oVar2, m6Var2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i13 |= 805306368;
                            i23 = i22;
                            i24 = i12 & 1024;
                            if (i24 != 0) {
                            }
                            i27 = i12 & 2048;
                            if (i27 != 0) {
                            }
                            int i352 = i26;
                            i29 = i12 & 4096;
                            if (i29 != 0) {
                            }
                            i31 = i12 & 8192;
                            if (i31 != 0) {
                            }
                            if ((i11 & 24576) == 0) {
                            }
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i21 = i20;
                        i22 = i12 & 512;
                        if (i22 != 0) {
                        }
                        i23 = i22;
                        i24 = i12 & 1024;
                        if (i24 != 0) {
                        }
                        i27 = i12 & 2048;
                        if (i27 != 0) {
                        }
                        int i3522 = i26;
                        i29 = i12 & 4096;
                        if (i29 != 0) {
                        }
                        i31 = i12 & 8192;
                        if (i31 != 0) {
                        }
                        if ((i11 & 24576) == 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    cVar2 = cVar;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    i19 = i12 & 128;
                    if (i19 != 0) {
                    }
                    i20 = i12 & 256;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    i22 = i12 & 512;
                    if (i22 != 0) {
                    }
                    i23 = i22;
                    i24 = i12 & 1024;
                    if (i24 != 0) {
                    }
                    i27 = i12 & 2048;
                    if (i27 != 0) {
                    }
                    int i35222 = i26;
                    i29 = i12 & 4096;
                    if (i29 != 0) {
                    }
                    i31 = i12 & 8192;
                    if (i31 != 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z13 = z11;
                i16 = i12 & 16;
                int i342 = 8192;
                if (i16 == 0) {
                }
                cVar2 = cVar;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                i19 = i12 & 128;
                if (i19 != 0) {
                }
                i20 = i12 & 256;
                if (i20 != 0) {
                }
                i21 = i20;
                i22 = i12 & 512;
                if (i22 != 0) {
                }
                i23 = i22;
                i24 = i12 & 1024;
                if (i24 != 0) {
                }
                i27 = i12 & 2048;
                if (i27 != 0) {
                }
                int i352222 = i26;
                i29 = i12 & 4096;
                if (i29 != 0) {
                }
                i31 = i12 & 8192;
                if (i31 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            z13 = z11;
            i16 = i12 & 16;
            int i3422 = 8192;
            if (i16 == 0) {
            }
            cVar2 = cVar;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            i19 = i12 & 128;
            if (i19 != 0) {
            }
            i20 = i12 & 256;
            if (i20 != 0) {
            }
            i21 = i20;
            i22 = i12 & 512;
            if (i22 != 0) {
            }
            i23 = i22;
            i24 = i12 & 1024;
            if (i24 != 0) {
            }
            i27 = i12 & 2048;
            if (i27 != 0) {
            }
            int i3522222 = i26;
            i29 = i12 & 4096;
            if (i29 != 0) {
            }
            i31 = i12 & 8192;
            if (i31 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        z12 = z10;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        z13 = z11;
        i16 = i12 & 16;
        int i34222 = 8192;
        if (i16 == 0) {
        }
        cVar2 = cVar;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        i19 = i12 & 128;
        if (i19 != 0) {
        }
        i20 = i12 & 256;
        if (i20 != 0) {
        }
        i21 = i20;
        i22 = i12 & 512;
        if (i22 != 0) {
        }
        i23 = i22;
        i24 = i12 & 1024;
        if (i24 != 0) {
        }
        i27 = i12 & 2048;
        if (i27 != 0) {
        }
        int i35222222 = i26;
        i29 = i12 & 4096;
        if (i29 != 0) {
        }
        i31 = i12 & 8192;
        if (i31 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i32 & 9363) == 9362) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:396:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    @androidx.compose.runtime.internal.k0(endOffset = 27893, key = 965149429, startOffset = 13413)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, @qd.m androidx.compose.foundation.text.input.internal.s sVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.input.o oVar, @qd.m androidx.compose.foundation.m6 m6Var, boolean z12, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        int i16;
        androidx.compose.foundation.text.input.c cVar2;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function22;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.m6 m6Var2;
        final boolean z15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final boolean z16;
        final boolean z17;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.text.input.c cVar3;
        final androidx.compose.foundation.text.input.f fVar2;
        final androidx.compose.foundation.text.input.p pVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final androidx.compose.foundation.text.input.internal.s sVar2;
        final androidx.compose.foundation.text.input.o oVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5Var4;
        androidx.compose.foundation.text.input.f fVar3;
        androidx.compose.foundation.text.input.p pVarA;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.text.input.internal.s sVar3;
        androidx.compose.foundation.m6 m6VarF;
        int i37;
        final androidx.compose.ui.text.v4 v4Var5;
        final androidx.compose.foundation.text.input.o oVar3;
        boolean z18;
        final boolean z19;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function23;
        final androidx.compose.ui.graphics.x1 x1Var3;
        androidx.compose.foundation.text.input.h hVar3;
        final androidx.compose.foundation.m6 m6Var3;
        int i38;
        boolean z20;
        androidx.compose.foundation.interaction.j jVar4;
        final boolean z21;
        androidx.compose.foundation.text.input.f fVar4;
        final androidx.compose.foundation.text.input.p pVar3;
        androidx.compose.ui.unit.e eVar;
        androidx.compose.foundation.text.input.internal.s sVar4;
        androidx.compose.foundation.text.input.h hVar4;
        final androidx.compose.foundation.text.selection.b0 b0Var;
        androidx.compose.ui.unit.e eVar2;
        kotlinx.coroutines.r0 r0Var;
        androidx.compose.foundation.interaction.j jVar5;
        final b bVar;
        boolean zM;
        Object objR0;
        final androidx.compose.foundation.text.input.internal.n7 n7Var;
        final androidx.compose.foundation.text.input.internal.selection.a0 a0Var;
        boolean z22;
        boolean z23;
        boolean zT0;
        Object objR02;
        final boolean z24;
        boolean zP;
        Object objR03;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(965149429);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i39 = i12 & 2;
        if (i39 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z13 = z10;
                    i13 |= h0VarA0.P(z13) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z14 = z11;
                        i13 |= h0VarA0.P(z14) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            cVar2 = cVar;
                            i13 |= h0VarA0.M(cVar2) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                            v4Var2 = v4Var;
                        } else {
                            v4Var2 = v4Var;
                            if ((i10 & n.c.f61245m) == 0) {
                                i13 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                            }
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                            m5Var2 = m5Var;
                        } else {
                            m5Var2 = m5Var;
                            if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                            }
                        }
                        i19 = i12 & 128;
                        if (i19 != 0) {
                            i13 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                        }
                        i20 = i12 & 256;
                        if (i20 != 0) {
                            i13 |= 100663296;
                        } else {
                            if ((i10 & 100663296) == 0) {
                                i21 = i20;
                                i13 |= h0VarA0.M(pVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i22 = i12 & 512;
                            if (i22 != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i23 = i22;
                                    i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                                }
                                i24 = i12 & 1024;
                                if (i24 != 0) {
                                    i26 = i11 | 6;
                                    i25 = i24;
                                } else if ((i11 & 6) == 0) {
                                    i25 = i24;
                                    i26 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                                } else {
                                    i25 = i24;
                                    i26 = i11;
                                }
                                i27 = i12 & 2048;
                                if (i27 != 0) {
                                    i26 |= 48;
                                    i28 = i27;
                                } else if ((i11 & 48) == 0) {
                                    i28 = i27;
                                    i26 |= h0VarA0.M(x1Var) ? 32 : 16;
                                } else {
                                    i28 = i27;
                                }
                                int i40 = i26;
                                i29 = i12 & 4096;
                                if (i29 != 0) {
                                    i30 = i40 | androidx.media3.exoplayer.i5.R0;
                                } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i30 = i40 | (h0VarA0.M(sVar) ? 256 : 128);
                                } else {
                                    i30 = i40;
                                }
                                i31 = i12 & 8192;
                                if (i31 != 0) {
                                    i32 = i30 | 3072;
                                } else {
                                    int i41 = i30;
                                    if ((i11 & 3072) == 0) {
                                        i32 = i41 | (h0VarA0.M(hVar) ? 2048 : 1024);
                                    } else {
                                        i32 = i41;
                                    }
                                }
                                i33 = i12 & 16384;
                                if (i33 != 0) {
                                    i34 = i32 | 24576;
                                } else {
                                    int i42 = i32;
                                    if ((i11 & 24576) == 0) {
                                        i34 = i42 | ((i11 & 32768) == 0 ? h0VarA0.M(oVar) : h0VarA0.t0(oVar) ? 16384 : 8192);
                                    } else {
                                        i34 = i42;
                                    }
                                }
                                if ((i11 & n.c.f61245m) == 0) {
                                    i34 |= ((i12 & 32768) == 0 && h0VarA0.M(m6Var)) ? 131072 : 65536;
                                }
                                i35 = i12 & 65536;
                                if (i35 != 0) {
                                    i34 |= 1572864;
                                } else if ((i11 & 1572864) == 0) {
                                    i34 |= h0VarA0.P(z12) ? 1048576 : 524288;
                                }
                                i36 = i34;
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i39 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i14 != 0) {
                                            z13 = true;
                                        }
                                        if (i15 != 0) {
                                            z14 = false;
                                        }
                                        if (i16 != 0) {
                                            cVar2 = null;
                                        }
                                        if (i17 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        if (i18 != 0) {
                                            m5.f14781h.getClass();
                                            m5Var4 = m5.f14783j;
                                        } else {
                                            m5Var4 = m5Var2;
                                        }
                                        fVar3 = i19 != 0 ? null : fVar;
                                        pVarA = i21 != 0 ? androidx.compose.foundation.text.input.p.f14624a.a() : pVar;
                                        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function24 = i23 != 0 ? null : function2;
                                        jVar3 = i25 != 0 ? null : jVar;
                                        androidx.compose.ui.graphics.x1 x1VarA = i28 != 0 ? z.f16068a.a() : x1Var;
                                        sVar3 = i29 != 0 ? null : sVar;
                                        androidx.compose.foundation.text.input.h hVar5 = i31 != 0 ? null : hVar;
                                        androidx.compose.foundation.text.input.o oVar4 = i33 != 0 ? null : oVar;
                                        if ((i12 & 32768) != 0) {
                                            m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                            i37 = i36 & (-458753);
                                        } else {
                                            m6VarF = m6Var;
                                            i37 = i36;
                                        }
                                        v4Var5 = v4Var4;
                                        oVar3 = oVar4;
                                        z18 = z13;
                                        z19 = z14;
                                        function23 = function24;
                                        x1Var3 = x1VarA;
                                        hVar3 = hVar5;
                                        m6Var3 = m6VarF;
                                        i38 = i37;
                                        z20 = i35 != 0 ? false : z12;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 32768) != 0) {
                                            pVarA = pVar;
                                            function23 = function2;
                                            jVar3 = jVar;
                                            x1Var3 = x1Var;
                                            sVar3 = sVar;
                                            oVar3 = oVar;
                                            m6Var3 = m6Var;
                                            z20 = z12;
                                            i38 = i36 & (-458753);
                                            v4Var5 = v4Var2;
                                            m5Var4 = m5Var2;
                                            z18 = z13;
                                            z19 = z14;
                                            fVar3 = fVar;
                                            hVar3 = hVar;
                                        } else {
                                            pVarA = pVar;
                                            function23 = function2;
                                            jVar3 = jVar;
                                            x1Var3 = x1Var;
                                            sVar3 = sVar;
                                            hVar3 = hVar;
                                            oVar3 = oVar;
                                            m6Var3 = m6Var;
                                            z20 = z12;
                                            i38 = i36;
                                            v4Var5 = v4Var2;
                                            m5Var4 = m5Var2;
                                            z18 = z13;
                                            z19 = z14;
                                            fVar3 = fVar;
                                        }
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(965149429, i13, i38, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:254)");
                                    }
                                    androidx.compose.ui.unit.e eVar3 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                    androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
                                    final boolean zG = Intrinsics.g(pVarA, p.c.f14630b);
                                    if (jVar3 == null) {
                                        h0VarA0.N(-2038132442);
                                        Object objR04 = h0VarA0.r0();
                                        if (objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR04 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR04);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR04;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(-204294191);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    androidx.compose.foundation.gestures.u3 u3Var = zG ? androidx.compose.foundation.gestures.u3.Horizontal : androidx.compose.foundation.gestures.u3.Vertical;
                                    final boolean z25 = z20;
                                    boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, 0).getValue()).booleanValue();
                                    final boolean zBooleanValue2 = androidx.compose.foundation.text.input.internal.k1.a(jVar4, h0VarA0, 0).getValue().booleanValue();
                                    if (zBooleanValue) {
                                        h0VarA0.N(-204276188);
                                        boolean zD = ((androidx.compose.ui.platform.s5) h0VarA0.f0(androidx.compose.ui.platform.o1.H())).d();
                                        h0VarA0.J();
                                        z21 = zD;
                                    } else {
                                        h0VarA0.N(-2037593295);
                                        h0VarA0.J();
                                        z21 = false;
                                    }
                                    Object objR05 = h0VarA0.r0();
                                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                                    if (objR05 == aVar.a()) {
                                        fVar4 = fVar3;
                                        pVar3 = pVarA;
                                        eVar = eVar3;
                                        objR05 = kotlinx.coroutines.flow.o0.b(1, 0, kotlinx.coroutines.channels.j.DROP_LATEST, 2, null);
                                        h0VarA0.h0(objR05);
                                    } else {
                                        fVar4 = fVar3;
                                        pVar3 = pVarA;
                                        eVar = eVar3;
                                    }
                                    final kotlinx.coroutines.flow.h0 h0Var3 = (kotlinx.coroutines.flow.h0) objR05;
                                    boolean z26 = ((i13 & 14) == 4) | ((i38 & 896) == 256) | ((i38 & 7168) == 2048);
                                    Object objR06 = h0VarA0.r0();
                                    if (z26 || objR06 == aVar.a()) {
                                        if (sVar3 == null) {
                                            sVar4 = androidx.compose.foundation.text.input.internal.v4.f14523b;
                                            if (!zG) {
                                                sVar4 = null;
                                            }
                                        } else {
                                            sVar4 = sVar3;
                                        }
                                        objR06 = new androidx.compose.foundation.text.input.internal.n7(qVar, cVar2, sVar4, hVar3);
                                        h0VarA0.h0(objR06);
                                    }
                                    final androidx.compose.foundation.text.input.internal.n7 n7Var2 = (androidx.compose.foundation.text.input.internal.n7) objR06;
                                    boolean zM2 = h0VarA0.M(n7Var2);
                                    Object objR07 = h0VarA0.r0();
                                    if (zM2 || objR07 == aVar.a()) {
                                        objR07 = new androidx.compose.foundation.text.input.internal.d7();
                                        h0VarA0.h0(objR07);
                                    }
                                    final androidx.compose.foundation.text.input.internal.d7 d7Var = (androidx.compose.foundation.text.input.internal.d7) objR07;
                                    final m5 m5VarK = m5Var4.k(cVar2 != null ? cVar2.y0() : null);
                                    Object objR08 = h0VarA0.r0();
                                    if (objR08 == aVar.a()) {
                                        objR08 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                        h0VarA0.h0(objR08);
                                    }
                                    kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR08;
                                    if (androidx.compose.foundation.k2.f9691c) {
                                        h0VarA0.N(-2035821392);
                                        a1.e eVarK = v4Var5.K();
                                        if (eVarK == null) {
                                            eVarK = a1.e.f39c.a();
                                        }
                                        hVar4 = hVar3;
                                        androidx.compose.foundation.text.selection.b0 b0VarK = androidx.compose.foundation.text.selection.s0.k(androidx.compose.foundation.text.selection.v0.EditableText, eVarK, h0VarA0, 6);
                                        h0VarA0.J();
                                        b0Var = b0VarK;
                                    } else {
                                        hVar4 = hVar3;
                                        h0VarA0.N(-2035632943);
                                        h0VarA0.J();
                                        b0Var = null;
                                    }
                                    Object objR09 = h0VarA0.r0();
                                    if (objR09 == aVar.a()) {
                                        objR09 = new androidx.compose.foundation.text.contextmenu.modifier.v();
                                        h0VarA0.h0(objR09);
                                    }
                                    final androidx.compose.foundation.text.contextmenu.modifier.v vVar = (androidx.compose.foundation.text.contextmenu.modifier.v) objR09;
                                    final androidx.compose.ui.platform.h1 h1Var = (androidx.compose.ui.platform.h1) h0VarA0.f0(androidx.compose.ui.platform.o1.i());
                                    boolean zM3 = h0VarA0.M(n7Var2);
                                    Object objR010 = h0VarA0.r0();
                                    if (zM3 || objR010 == aVar.a()) {
                                        objR010 = new androidx.compose.foundation.text.input.internal.selection.a0(n7Var2, d7Var, eVar, z18, z19, z21, z25, vVar, r0Var2, b0Var, h1Var);
                                        eVar2 = eVar;
                                        r0Var = r0Var2;
                                        h0VarA0.h0(objR010);
                                    } else {
                                        r0Var = r0Var2;
                                        eVar2 = eVar;
                                    }
                                    final androidx.compose.foundation.text.input.internal.selection.a0 a0Var2 = (androidx.compose.foundation.text.input.internal.selection.a0) objR010;
                                    final q0.a aVar2 = (q0.a) h0VarA0.f0(androidx.compose.ui.platform.o1.s());
                                    int i43 = i38;
                                    androidx.compose.ui.platform.b5 b5Var = (androidx.compose.ui.platform.b5) h0VarA0.f0(androidx.compose.ui.platform.o1.E());
                                    boolean zM4 = h0VarA0.M(r0Var) | h0VarA0.M(b5Var);
                                    m5 m5Var5 = m5Var4;
                                    Object objR011 = h0VarA0.r0();
                                    if (zM4) {
                                        jVar5 = jVar4;
                                    } else {
                                        jVar5 = jVar4;
                                        if (objR011 == aVar.a()) {
                                        }
                                        bVar = (b) objR011;
                                        zM = ((i13 & 896) != 256) | h0VarA0.M(n7Var2) | ((57344 & i13) != 16384) | h0VarA0.t0(a0Var2) | h0VarA0.t0(aVar2) | h0VarA0.t0(h1Var) | h0VarA0.M(bVar) | h0VarA0.M(eVar2) | ((i13 & 7168) != 2048) | ((i43 & 3670016) != 1048576);
                                        objR0 = h0VarA0.r0();
                                        if (!zM || objR0 == aVar.a()) {
                                            final androidx.compose.ui.unit.e eVar4 = eVar2;
                                            final androidx.compose.foundation.text.input.c cVar4 = cVar2;
                                            final boolean z27 = z18;
                                            final boolean z28 = z19;
                                            objR0 = new Function0() { // from class: androidx.compose.foundation.text.m0
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return b1.K(n7Var2, cVar4, a0Var2, aVar2, h1Var, bVar, eVar4, z27, z28, z25);
                                                }
                                            };
                                            n7Var = n7Var2;
                                            a0Var = a0Var2;
                                            z22 = z27;
                                            z23 = z25;
                                            h0VarA0.h0(objR0);
                                        } else {
                                            z23 = z25;
                                            n7Var = n7Var2;
                                            a0Var = a0Var2;
                                            z22 = z18;
                                        }
                                        androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                                        zT0 = h0VarA0.t0(a0Var);
                                        objR02 = h0VarA0.r0();
                                        if (!zT0 || objR02 == aVar.a()) {
                                            objR02 = new Function1() { // from class: androidx.compose.foundation.text.n0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return b1.h(a0Var, (androidx.compose.runtime.s1) obj);
                                                }
                                            };
                                            h0VarA0.h0(objR02);
                                        }
                                        androidx.compose.runtime.y1.d(a0Var, (Function1) objR02, h0VarA0, 0);
                                        e8.a(h0VarA0, 0);
                                        if (z23) {
                                            int iV = m5Var5.v();
                                            androidx.compose.ui.text.input.b0.f36631b.getClass();
                                            if (iV == androidx.compose.ui.text.input.b0.f36639j) {
                                                z24 = false;
                                                zP = h0VarA0.P(z24) | h0VarA0.t0(h0Var3);
                                                objR03 = h0VarA0.r0();
                                                if (!zP || objR03 == aVar.a()) {
                                                    objR03 = new Function0() { // from class: androidx.compose.foundation.text.o0
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return b1.M(z24, h0Var3);
                                                        }
                                                    };
                                                    h0VarA0.h0(objR03);
                                                }
                                                androidx.compose.foundation.text.input.f fVar5 = fVar4;
                                                final boolean z29 = z22;
                                                final androidx.compose.foundation.gestures.u3 u3Var2 = u3Var;
                                                androidx.compose.ui.g0 g0VarR0 = r0(androidx.compose.ui.input.pointer.b0.b(androidx.compose.foundation.gestures.t4.l(androidx.compose.foundation.text.handwriting.k.d(g0Var2, z22, z24, (Function0) objR03).w3(new androidx.compose.foundation.text.input.internal.g5(n7Var, d7Var, a0Var, cVar2, z29, z19, m5VarK, fVar5, zG, jVar5, z23, h0Var3)), m6Var3, u3Var2, null, !z29 && a0Var.l0() == a0.a.None, androidx.compose.foundation.gestures.q4.f8984a.c(xVar, u3Var, false), null, jVar5, null, 160, null), androidx.compose.ui.input.pointer.a0.f33773a.d(), false, 2, null), a0Var, r0Var);
                                                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                                                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarR0);
                                                g.a aVar3 = androidx.compose.ui.node.g.S;
                                                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                                                if (h0VarA0.b0() != null) {
                                                    androidx.compose.runtime.a0.r();
                                                    throw null;
                                                }
                                                h0VarA0.A();
                                                if (h0VarA0.Y()) {
                                                    h0VarA0.z0(function0B);
                                                } else {
                                                    h0VarA0.v();
                                                }
                                                androidx.compose.animation.h0.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar3, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                                                final androidx.compose.foundation.text.input.internal.selection.a0 a0Var3 = a0Var;
                                                h3.d(a0Var, z29, androidx.compose.runtime.internal.a0.e(-673241599, true, new Function2() { // from class: androidx.compose.foundation.text.p0
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return b1.N(oVar3, pVar3, d7Var, v4Var5, z21, zBooleanValue2, n7Var, a0Var3, x1Var3, z29, z19, m6Var3, u3Var2, vVar, b0Var, zG, function23, m5VarK, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                    }
                                                }, h0VarA0, 54), h0VarA0, ((i13 >> 3) & org.objectweb.asm.w.Y1) | androidx.media3.exoplayer.i5.R0);
                                                h0VarA0.y();
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.P();
                                                }
                                                fVar2 = fVar5;
                                                z16 = z29;
                                                g0Var3 = g0Var2;
                                                cVar3 = cVar2;
                                                sVar2 = sVar3;
                                                jVar2 = jVar3;
                                                hVar2 = hVar4;
                                                m5Var3 = m5Var5;
                                                oVar2 = oVar3;
                                                pVar2 = pVar3;
                                                x1Var2 = x1Var3;
                                                z17 = z19;
                                                m6Var2 = m6Var3;
                                                function22 = function23;
                                                z15 = z23;
                                                h0Var2 = h0VarA0;
                                                v4Var3 = v4Var5;
                                            } else {
                                                if (!(m5Var5.v() == androidx.compose.ui.text.input.b0.f36640k)) {
                                                    z24 = true;
                                                }
                                                zP = h0VarA0.P(z24) | h0VarA0.t0(h0Var3);
                                                objR03 = h0VarA0.r0();
                                                if (!zP) {
                                                    objR03 = new Function0() { // from class: androidx.compose.foundation.text.o0
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return b1.M(z24, h0Var3);
                                                        }
                                                    };
                                                    h0VarA0.h0(objR03);
                                                    androidx.compose.foundation.text.input.f fVar52 = fVar4;
                                                    final boolean z292 = z22;
                                                    if (z292) {
                                                        final androidx.compose.foundation.gestures.u3 u3Var22 = u3Var;
                                                        androidx.compose.ui.g0 g0VarR02 = r0(androidx.compose.ui.input.pointer.b0.b(androidx.compose.foundation.gestures.t4.l(androidx.compose.foundation.text.handwriting.k.d(g0Var2, z22, z24, (Function0) objR03).w3(new androidx.compose.foundation.text.input.internal.g5(n7Var, d7Var, a0Var, cVar2, z292, z19, m5VarK, fVar52, zG, jVar5, z23, h0Var3)), m6Var3, u3Var22, null, !z292 && a0Var.l0() == a0.a.None, androidx.compose.foundation.gestures.q4.f8984a.c(xVar, u3Var, false), null, jVar5, null, 160, null), androidx.compose.ui.input.pointer.a0.f33773a.d(), false, 2, null), a0Var, r0Var);
                                                        androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                                                        int iHashCode2 = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                                        androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                                                        androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarR02);
                                                        g.a aVar32 = androidx.compose.ui.node.g.S;
                                                        Function0<androidx.compose.ui.node.g> function0B2 = aVar32.b();
                                                        if (h0VarA0.b0() != null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    objR011 = new b(b5Var, r0Var);
                                    h0VarA0.h0(objR011);
                                    bVar = (b) objR011;
                                    zM = ((i13 & 896) != 256) | h0VarA0.M(n7Var2) | ((57344 & i13) != 16384) | h0VarA0.t0(a0Var2) | h0VarA0.t0(aVar2) | h0VarA0.t0(h1Var) | h0VarA0.M(bVar) | h0VarA0.M(eVar2) | ((i13 & 7168) != 2048) | ((i43 & 3670016) != 1048576);
                                    objR0 = h0VarA0.r0();
                                    if (zM) {
                                        final androidx.compose.ui.unit.e eVar42 = eVar2;
                                        final androidx.compose.foundation.text.input.c cVar42 = cVar2;
                                        final boolean z272 = z18;
                                        final boolean z282 = z19;
                                        objR0 = new Function0() { // from class: androidx.compose.foundation.text.m0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return b1.K(n7Var2, cVar42, a0Var2, aVar2, h1Var, bVar, eVar42, z272, z282, z25);
                                            }
                                        };
                                        n7Var = n7Var2;
                                        a0Var = a0Var2;
                                        z22 = z272;
                                        z23 = z25;
                                        h0VarA0.h0(objR0);
                                        androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                                        zT0 = h0VarA0.t0(a0Var);
                                        objR02 = h0VarA0.r0();
                                        if (!zT0) {
                                            objR02 = new Function1() { // from class: androidx.compose.foundation.text.n0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return b1.h(a0Var, (androidx.compose.runtime.s1) obj);
                                                }
                                            };
                                            h0VarA0.h0(objR02);
                                            androidx.compose.runtime.y1.d(a0Var, (Function1) objR02, h0VarA0, 0);
                                            e8.a(h0VarA0, 0);
                                            if (z23) {
                                            }
                                        }
                                    }
                                } else {
                                    h0VarA0.E();
                                    function22 = function2;
                                    hVar2 = hVar;
                                    m6Var2 = m6Var;
                                    z15 = z12;
                                    h0Var2 = h0VarA0;
                                    v4Var3 = v4Var2;
                                    m5Var3 = m5Var2;
                                    z16 = z13;
                                    z17 = z14;
                                    g0Var3 = g0Var2;
                                    cVar3 = cVar2;
                                    fVar2 = fVar;
                                    pVar2 = pVar;
                                    jVar2 = jVar;
                                    x1Var2 = x1Var;
                                    sVar2 = sVar;
                                    oVar2 = oVar;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.q0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return b1.P(qVar, g0Var3, z16, z17, cVar3, v4Var3, m5Var3, fVar2, pVar2, function22, jVar2, x1Var2, sVar2, hVar2, oVar2, m6Var2, z15, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i13 |= 805306368;
                            i23 = i22;
                            i24 = i12 & 1024;
                            if (i24 != 0) {
                            }
                            i27 = i12 & 2048;
                            if (i27 != 0) {
                            }
                            int i402 = i26;
                            i29 = i12 & 4096;
                            if (i29 != 0) {
                            }
                            i31 = i12 & 8192;
                            if (i31 != 0) {
                            }
                            i33 = i12 & 16384;
                            if (i33 != 0) {
                            }
                            if ((i11 & n.c.f61245m) == 0) {
                            }
                            i35 = i12 & 65536;
                            if (i35 != 0) {
                            }
                            i36 = i34;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i21 = i20;
                        i22 = i12 & 512;
                        if (i22 != 0) {
                        }
                        i23 = i22;
                        i24 = i12 & 1024;
                        if (i24 != 0) {
                        }
                        i27 = i12 & 2048;
                        if (i27 != 0) {
                        }
                        int i4022 = i26;
                        i29 = i12 & 4096;
                        if (i29 != 0) {
                        }
                        i31 = i12 & 8192;
                        if (i31 != 0) {
                        }
                        i33 = i12 & 16384;
                        if (i33 != 0) {
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                        }
                        i35 = i12 & 65536;
                        if (i35 != 0) {
                        }
                        i36 = i34;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    cVar2 = cVar;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    i19 = i12 & 128;
                    if (i19 != 0) {
                    }
                    i20 = i12 & 256;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    i22 = i12 & 512;
                    if (i22 != 0) {
                    }
                    i23 = i22;
                    i24 = i12 & 1024;
                    if (i24 != 0) {
                    }
                    i27 = i12 & 2048;
                    if (i27 != 0) {
                    }
                    int i40222 = i26;
                    i29 = i12 & 4096;
                    if (i29 != 0) {
                    }
                    i31 = i12 & 8192;
                    if (i31 != 0) {
                    }
                    i33 = i12 & 16384;
                    if (i33 != 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    i35 = i12 & 65536;
                    if (i35 != 0) {
                    }
                    i36 = i34;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                i16 = i12 & 16;
                if (i16 == 0) {
                }
                cVar2 = cVar;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                i19 = i12 & 128;
                if (i19 != 0) {
                }
                i20 = i12 & 256;
                if (i20 != 0) {
                }
                i21 = i20;
                i22 = i12 & 512;
                if (i22 != 0) {
                }
                i23 = i22;
                i24 = i12 & 1024;
                if (i24 != 0) {
                }
                i27 = i12 & 2048;
                if (i27 != 0) {
                }
                int i402222 = i26;
                i29 = i12 & 4096;
                if (i29 != 0) {
                }
                i31 = i12 & 8192;
                if (i31 != 0) {
                }
                i33 = i12 & 16384;
                if (i33 != 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                i35 = i12 & 65536;
                if (i35 != 0) {
                }
                i36 = i34;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            z14 = z11;
            i16 = i12 & 16;
            if (i16 == 0) {
            }
            cVar2 = cVar;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            i19 = i12 & 128;
            if (i19 != 0) {
            }
            i20 = i12 & 256;
            if (i20 != 0) {
            }
            i21 = i20;
            i22 = i12 & 512;
            if (i22 != 0) {
            }
            i23 = i22;
            i24 = i12 & 1024;
            if (i24 != 0) {
            }
            i27 = i12 & 2048;
            if (i27 != 0) {
            }
            int i4022222 = i26;
            i29 = i12 & 4096;
            if (i29 != 0) {
            }
            i31 = i12 & 8192;
            if (i31 != 0) {
            }
            i33 = i12 & 16384;
            if (i33 != 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            i35 = i12 & 65536;
            if (i35 != 0) {
            }
            i36 = i34;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        z13 = z10;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        z14 = z11;
        i16 = i12 & 16;
        if (i16 == 0) {
        }
        cVar2 = cVar;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        i19 = i12 & 128;
        if (i19 != 0) {
        }
        i20 = i12 & 256;
        if (i20 != 0) {
        }
        i21 = i20;
        i22 = i12 & 512;
        if (i22 != 0) {
        }
        i23 = i22;
        i24 = i12 & 1024;
        if (i24 != 0) {
        }
        i27 = i12 & 2048;
        if (i27 != 0) {
        }
        int i40222222 = i26;
        i29 = i12 & 4096;
        if (i29 != 0) {
        }
        i31 = i12 & 8192;
        if (i31 != 0) {
        }
        i33 = i12 & 16384;
        if (i33 != 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        i35 = i12 & 65536;
        if (i35 != 0) {
        }
        i36 = i34;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i36 & 599187) == 599186) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:265:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    @androidx.compose.runtime.internal.k0(endOffset = 49816, key = -971111025, startOffset = 48214)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m m5 m5Var, @qd.m k5 k5Var, boolean z12, int i10, int i11, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function12, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, @qd.m Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        boolean z13;
        int i17;
        boolean z14;
        int i18;
        androidx.compose.ui.text.v4 v4Var2;
        int i19;
        m5 m5Var2;
        int i20;
        k5 k5Var2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        androidx.compose.runtime.h0 h0Var2;
        final int i35;
        final int i36;
        final Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final boolean z15;
        final k5 k5Var3;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z17;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        k5 k5Var4;
        int i37;
        androidx.compose.ui.text.input.j1 j1VarC;
        Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        androidx.compose.foundation.interaction.j jVar3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function15;
        int i38;
        boolean z18;
        androidx.compose.ui.graphics.x1 l5Var;
        Function1<? super androidx.compose.ui.text.m4, Unit> function16;
        androidx.compose.ui.graphics.x1 x1Var3;
        int i39;
        boolean z19;
        int i40;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5Var4;
        int i41;
        Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3G;
        boolean z20;
        boolean z21;
        k5 k5Var5;
        Function1<? super androidx.compose.ui.text.m4, Unit> function17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-971111025);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(y0Var) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i42 = i14 & 4;
        if (i42 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            if (i16 == 0) {
                i15 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    z13 = z10;
                    i15 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                i17 = i14 & 16;
                if (i17 != 0) {
                    i15 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z14 = z11;
                        i15 |= h0VarA0.P(z14) ? 16384 : 8192;
                    }
                    i18 = i14 & 32;
                    if (i18 == 0) {
                        i15 |= n.c.f61245m;
                        v4Var2 = v4Var;
                    } else {
                        v4Var2 = v4Var;
                        if ((i12 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                        }
                    }
                    i19 = i14 & 64;
                    if (i19 == 0) {
                        i15 |= 1572864;
                        m5Var2 = m5Var;
                    } else {
                        m5Var2 = m5Var;
                        if ((i12 & 1572864) == 0) {
                            i15 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                        }
                    }
                    i20 = i14 & 128;
                    if (i20 == 0) {
                        i15 |= 12582912;
                        k5Var2 = k5Var;
                    } else {
                        k5Var2 = k5Var;
                        if ((i12 & 12582912) == 0) {
                            i15 |= h0VarA0.M(k5Var2) ? 8388608 : 4194304;
                        }
                    }
                    i21 = i14 & 256;
                    if (i21 == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= h0VarA0.P(z12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i12 & 805306368) == 0) {
                        i15 |= ((i14 & 512) == 0 && h0VarA0.T(i10)) ? 536870912 : 268435456;
                    }
                    i22 = i14 & 1024;
                    if (i22 == 0) {
                        i24 = i13 | 6;
                        i23 = i22;
                    } else if ((i13 & 6) == 0) {
                        i23 = i22;
                        i24 = i13 | (h0VarA0.T(i11) ? 4 : 2);
                    } else {
                        i23 = i22;
                        i24 = i13;
                    }
                    i25 = i14 & 2048;
                    if (i25 == 0) {
                        i24 |= 48;
                        i26 = i25;
                    } else if ((i13 & 48) == 0) {
                        i26 = i25;
                        i24 |= h0VarA0.M(j1Var) ? 32 : 16;
                    } else {
                        i26 = i25;
                    }
                    int i43 = i24;
                    i27 = i14 & 4096;
                    if (i27 == 0) {
                        i28 = i43 | androidx.media3.exoplayer.i5.R0;
                    } else if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                        i28 = i43 | (h0VarA0.t0(function12) ? 256 : 128);
                    } else {
                        i28 = i43;
                    }
                    i29 = i14 & 8192;
                    if (i29 == 0) {
                        i30 = i28 | 3072;
                    } else {
                        int i44 = i28;
                        if ((i13 & 3072) == 0) {
                            i30 = i44 | (h0VarA0.M(jVar) ? 2048 : 1024);
                        } else {
                            i30 = i44;
                        }
                    }
                    i31 = i14 & 16384;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i13 & 24576) == 0) {
                            i32 |= h0VarA0.M(x1Var) ? 16384 : 8192;
                        }
                        i33 = i14 & 32768;
                        if (i33 != 0) {
                            i32 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i32 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        i34 = i32;
                        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i12 & 1) == 0 || h0VarA0.H()) {
                                if (i42 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i16 != 0) {
                                    z13 = true;
                                }
                                if (i17 != 0) {
                                    z14 = false;
                                }
                                if (i18 != 0) {
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                }
                                if (i19 != 0) {
                                    m5.f14781h.getClass();
                                    m5Var2 = m5.f14783j;
                                }
                                if (i20 != 0) {
                                    k5.f14699g.getClass();
                                    k5Var4 = k5.f14701i;
                                } else {
                                    k5Var4 = k5Var2;
                                }
                                boolean z22 = i21 != 0 ? false : z12;
                                if ((i14 & 512) != 0) {
                                    i37 = z22 ? 1 : Integer.MAX_VALUE;
                                    i15 &= -1879048193;
                                } else {
                                    i37 = i10;
                                }
                                int i45 = i23 != 0 ? 1 : i11;
                                j1VarC = i26 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                k5 k5Var6 = k5Var4;
                                if (i27 != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new t0();
                                        h0VarA0.h0(objR0);
                                    }
                                    function14 = (Function1) objR0;
                                } else {
                                    function14 = function12;
                                }
                                jVar3 = i29 != 0 ? null : jVar;
                                if (i31 != 0) {
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    i38 = i15;
                                    z18 = z13;
                                    function15 = function14;
                                    l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, null);
                                } else {
                                    function15 = function14;
                                    i38 = i15;
                                    z18 = z13;
                                    l5Var = x1Var;
                                }
                                if (i33 != 0) {
                                    function16 = function15;
                                    x1Var3 = l5Var;
                                    i39 = i45;
                                    z19 = z22;
                                    i40 = i37;
                                    m5Var4 = m5Var2;
                                    i41 = i38;
                                    function3G = x2.f15996a.g();
                                    z21 = z14;
                                    v4Var4 = v4Var2;
                                    k5Var5 = k5Var6;
                                    z20 = z18;
                                } else {
                                    function16 = function15;
                                    x1Var3 = l5Var;
                                    i39 = i45;
                                    z19 = z22;
                                    i40 = i37;
                                    v4Var4 = v4Var2;
                                    m5Var4 = m5Var2;
                                    i41 = i38;
                                    function3G = function3;
                                    z20 = z18;
                                    z21 = z14;
                                    k5Var5 = k5Var6;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i14 & 512) != 0) {
                                    i15 &= -1879048193;
                                }
                                z19 = z12;
                                i40 = i10;
                                i39 = i11;
                                j1VarC = j1Var;
                                jVar3 = jVar;
                                i41 = i15;
                                v4Var4 = v4Var2;
                                m5Var4 = m5Var2;
                                function16 = function12;
                                z20 = z13;
                                z21 = z14;
                                x1Var3 = x1Var;
                                k5Var5 = k5Var2;
                                function3G = function3;
                            }
                            h0VarA0.i0();
                            androidx.compose.ui.text.v4 v4Var5 = v4Var4;
                            if (androidx.compose.runtime.j0.G()) {
                                function17 = function16;
                                androidx.compose.runtime.j0.Q(-971111025, i41, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:933)");
                            } else {
                                function17 = function16;
                            }
                            androidx.compose.ui.text.input.j1 j1Var3 = j1VarC;
                            androidx.compose.ui.text.input.u uVarE = m5Var4.E(z19);
                            androidx.compose.ui.graphics.x1 x1Var4 = x1Var3;
                            boolean z23 = !z19;
                            int i46 = z19 ? 1 : i39;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function3G;
                            int i47 = z19 ? 1 : i40;
                            boolean z24 = ((i41 & 14) == 4) | ((i41 & org.objectweb.asm.w.Y1) == 32);
                            Object objR02 = h0VarA0.r0();
                            if (z24 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = new Function1() { // from class: androidx.compose.foundation.text.u0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return b1.Z(y0Var, function1, (androidx.compose.ui.text.input.y0) obj);
                                    }
                                };
                                h0VarA0.h0(objR02);
                            }
                            int i48 = i34 << 9;
                            int i49 = ((i41 >> 6) & 7168) | (i41 & 910) | (i48 & 57344) | (i48 & org.objectweb.asm.w.f117652d) | (i48 & 3670016) | (i48 & 29360128);
                            int i50 = ((i41 >> 15) & 896) | (i41 & 7168) | (57344 & i41) | (i34 & org.objectweb.asm.w.f117652d);
                            int i51 = i46;
                            h0Var2 = h0VarA0;
                            androidx.compose.foundation.interaction.j jVar4 = jVar3;
                            m5 m5Var5 = m5Var4;
                            boolean z25 = z19;
                            Function1<? super androidx.compose.ui.text.m4, Unit> function18 = function17;
                            f4.w(y0Var, (Function1) objR02, g0Var4, v4Var5, j1Var3, function18, jVar4, x1Var4, z23, i47, i51, uVarE, k5Var5, z20, z21, function33, null, h0Var2, i49, i50, 65536);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            k5Var3 = k5Var5;
                            function32 = function33;
                            i35 = i40;
                            i36 = i39;
                            z17 = z25;
                            j1Var2 = j1Var3;
                            x1Var2 = x1Var4;
                            z15 = z20;
                            m5Var3 = m5Var5;
                            function13 = function18;
                            z16 = z21;
                            jVar2 = jVar4;
                            v4Var3 = v4Var5;
                            g0Var3 = g0Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            i35 = i10;
                            i36 = i11;
                            function32 = function3;
                            z15 = z13;
                            k5Var3 = k5Var2;
                            z16 = z14;
                            v4Var3 = v4Var2;
                            m5Var3 = m5Var2;
                            g0Var3 = g0Var2;
                            z17 = z12;
                            j1Var2 = j1Var;
                            function13 = function12;
                            jVar2 = jVar;
                            x1Var2 = x1Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.v0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b1.a0(y0Var, function1, g0Var3, z15, z16, v4Var3, m5Var3, k5Var3, z17, i35, i36, j1Var2, function13, jVar2, x1Var2, function32, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i32 = i30 | 24576;
                    i33 = i14 & 32768;
                    if (i33 != 0) {
                    }
                    i34 = i32;
                    if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                i18 = i14 & 32;
                if (i18 == 0) {
                }
                i19 = i14 & 64;
                if (i19 == 0) {
                }
                i20 = i14 & 128;
                if (i20 == 0) {
                }
                i21 = i14 & 256;
                if (i21 == 0) {
                }
                if ((i12 & 805306368) == 0) {
                }
                i22 = i14 & 1024;
                if (i22 == 0) {
                }
                i25 = i14 & 2048;
                if (i25 == 0) {
                }
                int i432 = i24;
                i27 = i14 & 4096;
                if (i27 == 0) {
                }
                i29 = i14 & 8192;
                if (i29 == 0) {
                }
                i31 = i14 & 16384;
                if (i31 != 0) {
                }
                i33 = i14 & 32768;
                if (i33 != 0) {
                }
                i34 = i32;
                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            i17 = i14 & 16;
            if (i17 != 0) {
            }
            z14 = z11;
            i18 = i14 & 32;
            if (i18 == 0) {
            }
            i19 = i14 & 64;
            if (i19 == 0) {
            }
            i20 = i14 & 128;
            if (i20 == 0) {
            }
            i21 = i14 & 256;
            if (i21 == 0) {
            }
            if ((i12 & 805306368) == 0) {
            }
            i22 = i14 & 1024;
            if (i22 == 0) {
            }
            i25 = i14 & 2048;
            if (i25 == 0) {
            }
            int i4322 = i24;
            i27 = i14 & 4096;
            if (i27 == 0) {
            }
            i29 = i14 & 8192;
            if (i29 == 0) {
            }
            i31 = i14 & 16384;
            if (i31 != 0) {
            }
            i33 = i14 & 32768;
            if (i33 != 0) {
            }
            i34 = i32;
            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
        if (i16 == 0) {
        }
        z13 = z10;
        i17 = i14 & 16;
        if (i17 != 0) {
        }
        z14 = z11;
        i18 = i14 & 32;
        if (i18 == 0) {
        }
        i19 = i14 & 64;
        if (i19 == 0) {
        }
        i20 = i14 & 128;
        if (i20 == 0) {
        }
        i21 = i14 & 256;
        if (i21 == 0) {
        }
        if ((i12 & 805306368) == 0) {
        }
        i22 = i14 & 1024;
        if (i22 == 0) {
        }
        i25 = i14 & 2048;
        if (i25 == 0) {
        }
        int i43222 = i24;
        i27 = i14 & 4096;
        if (i27 == 0) {
        }
        i29 = i14 & 8192;
        if (i29 == 0) {
        }
        i31 = i14 & 16384;
        if (i31 != 0) {
        }
        i33 = i14 & 32768;
        if (i33 != 0) {
        }
        i34 = i32;
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    @androidx.compose.runtime.internal.k0(endOffset = 52854, key = 1742344466, startOffset = 51425)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(final androidx.compose.ui.text.input.y0 y0Var, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        androidx.compose.ui.text.input.y0 y0Var2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        k5 k5Var2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final boolean z14;
        final boolean z15;
        final Function1 function13;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final k5 k5Var3;
        final androidx.compose.ui.g0 g0Var3;
        final int i34;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final Function3 function32;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5Var4;
        k5 k5Var4;
        Function1 function14;
        int i35;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.x1 l5Var;
        int i36;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1742344466);
        if ((i11 & 6) == 0) {
            y0Var2 = y0Var;
            i14 = (h0VarA0.M(y0Var2) ? 4 : 2) | i11;
        } else {
            y0Var2 = y0Var;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i37 = i13 & 4;
        if (i37 != 0) {
            i14 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    i14 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        i14 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        v4Var2 = v4Var;
                    } else {
                        v4Var2 = v4Var;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        m5Var2 = m5Var;
                    } else {
                        m5Var2 = m5Var;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                        k5Var2 = k5Var;
                    } else {
                        k5Var2 = k5Var;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.M(k5Var2) ? 8388608 : 4194304;
                        }
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i14 |= h0VarA0.P(z12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i21 = i13 & 512;
                    if (i21 != 0) {
                        if ((i11 & 805306368) == 0) {
                            i22 = i21;
                            i14 |= h0VarA0.T(i10) ? 536870912 : 268435456;
                        }
                        i23 = i13 & 1024;
                        if (i23 != 0) {
                            i25 = i12 | 6;
                            i24 = i23;
                        } else if ((i12 & 6) == 0) {
                            i24 = i23;
                            i25 = i12 | (h0VarA0.M(j1Var) ? 4 : 2);
                        } else {
                            i24 = i23;
                            i25 = i12;
                        }
                        i26 = i13 & 2048;
                        if (i26 != 0) {
                            i25 |= 48;
                            i27 = i26;
                        } else if ((i12 & 48) == 0) {
                            i27 = i26;
                            i25 |= h0VarA0.t0(function12) ? 32 : 16;
                        } else {
                            i27 = i26;
                        }
                        int i38 = i25;
                        i28 = i13 & 4096;
                        if (i28 != 0) {
                            i29 = i38 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i39 = i38;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i39 |= h0VarA0.M(jVar) ? 256 : 128;
                            }
                            i29 = i39;
                        }
                        i30 = i13 & 8192;
                        if (i30 != 0) {
                            i31 = i29 | 3072;
                        } else {
                            int i40 = i29;
                            if ((i12 & 3072) == 0) {
                                i31 = i40 | (h0VarA0.M(x1Var) ? 2048 : 1024);
                            } else {
                                i31 = i40;
                            }
                        }
                        i32 = i13 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                        } else {
                            int i41 = i31;
                            if ((i12 & 24576) == 0) {
                                i41 |= h0VarA0.t0(function3) ? 16384 : 8192;
                            }
                            i33 = i41;
                        }
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z16 = i15 != 0 ? true : z10;
                            boolean z17 = i16 != 0 ? false : z11;
                            if (i17 != 0) {
                                androidx.compose.ui.text.v4.f37127d.getClass();
                                v4Var4 = androidx.compose.ui.text.v4.f37129f;
                            } else {
                                v4Var4 = v4Var2;
                            }
                            if (i18 != 0) {
                                m5.f14781h.getClass();
                                m5Var4 = m5.f14783j;
                            } else {
                                m5Var4 = m5Var2;
                            }
                            if (i19 != 0) {
                                k5.f14699g.getClass();
                                k5Var4 = k5.f14701i;
                            } else {
                                k5Var4 = k5Var2;
                            }
                            boolean z18 = i20 != 0 ? false : z12;
                            int i42 = i22 != 0 ? Integer.MAX_VALUE : i10;
                            androidx.compose.ui.text.input.j1 j1VarC = i24 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                            if (i27 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new c0();
                                    h0VarA0.h0(objR0);
                                }
                                function14 = (Function1) objR0;
                            } else {
                                function14 = function12;
                            }
                            if (i28 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR02);
                                }
                                jVar3 = (androidx.compose.foundation.interaction.j) objR02;
                                i35 = i30;
                            } else {
                                i35 = i30;
                                jVar3 = jVar;
                            }
                            if (i35 != 0) {
                                androidx.compose.ui.graphics.h2.f32494b.getClass();
                                h0Var2 = h0VarA0;
                                l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, null);
                                i36 = i32;
                            } else {
                                h0Var2 = h0VarA0;
                                l5Var = x1Var;
                                i36 = i32;
                            }
                            Function3 function3E = i36 != 0 ? x2.f15996a.e() : function3;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1742344466, i14, i33, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:1017)");
                            }
                            int i43 = i33 << 3;
                            boolean z19 = z17;
                            E(y0Var2, function1, g0Var4, z16, z19, v4Var4, m5Var4, k5Var4, z18, i42, 1, j1VarC, function14, jVar3, l5Var, function3E, h0Var2, i14 & 2147483646, (i43 & org.objectweb.asm.w.Y1) | 6 | (i43 & 896) | (i43 & 7168) | (57344 & i43) | (i43 & org.objectweb.asm.w.f117652d), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z13 = z16;
                            z14 = z19;
                            v4Var3 = v4Var4;
                            m5Var3 = m5Var4;
                            k5Var3 = k5Var4;
                            z15 = z18;
                            i34 = i42;
                            j1Var2 = j1VarC;
                            function13 = function14;
                            jVar2 = jVar3;
                            x1Var2 = l5Var;
                            function32 = function3E;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            z13 = z10;
                            z14 = z11;
                            z15 = z12;
                            function13 = function12;
                            jVar2 = jVar;
                            v4Var3 = v4Var2;
                            m5Var3 = m5Var2;
                            k5Var3 = k5Var2;
                            g0Var3 = g0Var2;
                            i34 = i10;
                            j1Var2 = j1Var;
                            x1Var2 = x1Var;
                            function32 = function3;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.d0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b1.e0(y0Var, function1, g0Var3, z13, z14, v4Var3, m5Var3, k5Var3, z15, i34, j1Var2, function13, jVar2, x1Var2, function32, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i14 |= 805306368;
                    i22 = i21;
                    i23 = i13 & 1024;
                    if (i23 != 0) {
                    }
                    i26 = i13 & 2048;
                    if (i26 != 0) {
                    }
                    int i382 = i25;
                    i28 = i13 & 4096;
                    if (i28 != 0) {
                    }
                    i30 = i13 & 8192;
                    if (i30 != 0) {
                    }
                    i32 = i13 & 16384;
                    if (i32 != 0) {
                    }
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i13 & 512;
                if (i21 != 0) {
                }
                i22 = i21;
                i23 = i13 & 1024;
                if (i23 != 0) {
                }
                i26 = i13 & 2048;
                if (i26 != 0) {
                }
                int i3822 = i25;
                i28 = i13 & 4096;
                if (i28 != 0) {
                }
                i30 = i13 & 8192;
                if (i30 != 0) {
                }
                i32 = i13 & 16384;
                if (i32 != 0) {
                }
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i13 & 512;
            if (i21 != 0) {
            }
            i22 = i21;
            i23 = i13 & 1024;
            if (i23 != 0) {
            }
            i26 = i13 & 2048;
            if (i26 != 0) {
            }
            int i38222 = i25;
            i28 = i13 & 4096;
            if (i28 != 0) {
            }
            i30 = i13 & 8192;
            if (i30 != 0) {
            }
            i32 = i13 & 16384;
            if (i32 != 0) {
            }
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i13 & 512;
        if (i21 != 0) {
        }
        i22 = i21;
        i23 = i13 & 1024;
        if (i23 != 0) {
        }
        i26 = i13 & 2048;
        if (i26 != 0) {
        }
        int i382222 = i25;
        i28 = i13 & 4096;
        if (i28 != 0) {
        }
        i30 = i13 & 8192;
        if (i30 != 0) {
        }
        i32 = i13 & 16384;
        if (i32 != 0) {
        }
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:278:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    @androidx.compose.runtime.internal.k0(endOffset = 42244, key = 2026950908, startOffset = 39249)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m m5 m5Var, @qd.m k5 k5Var, boolean z12, int i10, int i11, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function12, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, @qd.m Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        boolean z13;
        int i17;
        boolean z14;
        int i18;
        androidx.compose.ui.text.v4 v4Var2;
        int i19;
        m5 m5Var2;
        int i20;
        final k5 k5Var2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final int i35;
        final Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final m5 m5Var3;
        final boolean z16;
        final boolean z17;
        final androidx.compose.ui.text.v4 v4Var3;
        final androidx.compose.ui.g0 g0Var3;
        final int i36;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        m5 m5Var4;
        int i37;
        Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        Function1<? super androidx.compose.ui.text.m4, Unit> function15;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.x1 l5Var;
        Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3H;
        boolean z18;
        int i38;
        int i39;
        boolean z19;
        boolean z20;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.ui.text.input.j1 j1Var3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function16;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.x1 x1Var3;
        k5 k5Var3;
        androidx.compose.ui.g0 g0Var4;
        m5 m5Var5;
        int i40;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2026950908);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i41 = i14 & 4;
        if (i41 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            if (i16 == 0) {
                i15 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    z13 = z10;
                    i15 |= h0VarA0.P(z13) ? 2048 : 1024;
                }
                i17 = i14 & 16;
                if (i17 != 0) {
                    i15 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z14 = z11;
                        i15 |= h0VarA0.P(z14) ? 16384 : 8192;
                    }
                    i18 = i14 & 32;
                    if (i18 == 0) {
                        i15 |= n.c.f61245m;
                        v4Var2 = v4Var;
                    } else {
                        v4Var2 = v4Var;
                        if ((i12 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                        }
                    }
                    i19 = i14 & 64;
                    if (i19 == 0) {
                        i15 |= 1572864;
                        m5Var2 = m5Var;
                    } else {
                        m5Var2 = m5Var;
                        if ((i12 & 1572864) == 0) {
                            i15 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                        }
                    }
                    i20 = i14 & 128;
                    if (i20 == 0) {
                        i15 |= 12582912;
                        k5Var2 = k5Var;
                    } else {
                        k5Var2 = k5Var;
                        if ((i12 & 12582912) == 0) {
                            i15 |= h0VarA0.M(k5Var2) ? 8388608 : 4194304;
                        }
                    }
                    i21 = i14 & 256;
                    if (i21 == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= h0VarA0.P(z12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i12 & 805306368) == 0) {
                        i15 |= ((i14 & 512) == 0 && h0VarA0.T(i10)) ? 536870912 : 268435456;
                    }
                    i22 = i14 & 1024;
                    if (i22 == 0) {
                        i24 = i13 | 6;
                        i23 = i22;
                    } else if ((i13 & 6) == 0) {
                        i23 = i22;
                        i24 = i13 | (h0VarA0.T(i11) ? 4 : 2);
                    } else {
                        i23 = i22;
                        i24 = i13;
                    }
                    i25 = i14 & 2048;
                    if (i25 == 0) {
                        i24 |= 48;
                        i26 = i25;
                    } else if ((i13 & 48) == 0) {
                        i26 = i25;
                        i24 |= h0VarA0.M(j1Var) ? 32 : 16;
                    } else {
                        i26 = i25;
                    }
                    int i42 = i24;
                    i27 = i14 & 4096;
                    if (i27 == 0) {
                        i28 = i42 | androidx.media3.exoplayer.i5.R0;
                    } else if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                        i28 = i42 | (h0VarA0.t0(function12) ? 256 : 128);
                    } else {
                        i28 = i42;
                    }
                    i29 = i14 & 8192;
                    if (i29 == 0) {
                        i30 = i28 | 3072;
                    } else {
                        int i43 = i28;
                        if ((i13 & 3072) == 0) {
                            i30 = i43 | (h0VarA0.M(jVar) ? 2048 : 1024);
                        } else {
                            i30 = i43;
                        }
                    }
                    i31 = i14 & 16384;
                    if (i31 != 0) {
                        i32 = i30;
                        if ((i13 & 24576) == 0) {
                            i32 |= h0VarA0.M(x1Var) ? 16384 : 8192;
                        }
                        i33 = i14 & 32768;
                        if (i33 != 0) {
                            i32 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i32 |= h0VarA0.t0(function3) ? 131072 : 65536;
                        }
                        i34 = i32;
                        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                            h0VarA0.u0();
                            if ((i12 & 1) == 0 || h0VarA0.H()) {
                                if (i41 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i16 != 0) {
                                    z13 = true;
                                }
                                if (i17 != 0) {
                                    z14 = false;
                                }
                                if (i18 != 0) {
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                }
                                if (i19 != 0) {
                                    m5.f14781h.getClass();
                                    m5Var4 = m5.f14783j;
                                } else {
                                    m5Var4 = m5Var2;
                                }
                                if (i20 != 0) {
                                    k5.f14699g.getClass();
                                    k5Var2 = k5.f14701i;
                                }
                                boolean z21 = i21 != 0 ? false : z12;
                                if ((i14 & 512) != 0) {
                                    i37 = z21 ? 1 : Integer.MAX_VALUE;
                                    i15 &= -1879048193;
                                } else {
                                    i37 = i10;
                                }
                                int i44 = i23 != 0 ? 1 : i11;
                                androidx.compose.ui.text.input.j1 j1VarC = i26 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                if (i27 != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new f0();
                                        h0VarA0.h0(objR0);
                                    }
                                    function14 = (Function1) objR0;
                                } else {
                                    function14 = function12;
                                }
                                androidx.compose.foundation.interaction.j jVar5 = i29 != 0 ? null : jVar;
                                m5 m5Var6 = m5Var4;
                                if (i31 != 0) {
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    function15 = function14;
                                    jVar3 = jVar5;
                                    l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, null);
                                } else {
                                    function15 = function14;
                                    jVar3 = jVar5;
                                    l5Var = x1Var;
                                }
                                function3H = i33 != 0 ? x2.f15996a.h() : function3;
                                z18 = z21;
                                i38 = i37;
                                i39 = i44;
                                z19 = z13;
                                z20 = z14;
                                v4Var4 = v4Var2;
                                j1Var3 = j1VarC;
                                function16 = function15;
                                jVar4 = jVar3;
                                x1Var3 = l5Var;
                                k5Var3 = k5Var2;
                                g0Var4 = g0Var2;
                                m5Var5 = m5Var6;
                            } else {
                                h0VarA0.E();
                                if ((i14 & 512) != 0) {
                                    i15 &= -1879048193;
                                }
                                z18 = z12;
                                i38 = i10;
                                i39 = i11;
                                j1Var3 = j1Var;
                                function3H = function3;
                                m5Var5 = m5Var2;
                                z19 = z13;
                                z20 = z14;
                                v4Var4 = v4Var2;
                                function16 = function12;
                                jVar4 = jVar;
                                x1Var3 = x1Var;
                                k5Var3 = k5Var2;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(2026950908, i15, i34, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:776)");
                            }
                            Object objR02 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR02 == aVar.a()) {
                                i40 = i38;
                                androidx.compose.runtime.e5 e5VarG = androidx.compose.runtime.y8.g(new androidx.compose.ui.text.input.y0(str, 0L, (androidx.compose.ui.text.t4) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                                h0VarA0.h0(e5VarG);
                                objR02 = e5VarG;
                            } else {
                                i40 = i38;
                            }
                            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                            final androidx.compose.ui.text.input.y0 y0VarI = androidx.compose.ui.text.input.y0.i((androidx.compose.ui.text.input.y0) e5Var.getValue(), str, 0L, null, 6, null);
                            boolean zM = h0VarA0.M(y0VarI);
                            int i45 = i39;
                            Object objR03 = h0VarA0.r0();
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            if (zM || objR03 == aVar.a()) {
                                objR03 = new Function0() { // from class: androidx.compose.foundation.text.g0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return b1.T(y0VarI, e5Var);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.runtime.y1.m((Function0) objR03, h0VarA0, 0);
                            boolean z22 = (i15 & 14) == 4;
                            Object objR04 = h0VarA0.r0();
                            if (z22 || objR04 == aVar.a()) {
                                objR04 = androidx.compose.runtime.y8.g(str, null, 2, null);
                                h0VarA0.h0(objR04);
                            }
                            final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR04;
                            androidx.compose.ui.text.input.u uVarE = m5Var5.E(z18);
                            boolean z23 = !z18;
                            int i46 = z18 ? 1 : i45;
                            int i47 = z18 ? 1 : i40;
                            m5 m5Var7 = m5Var5;
                            boolean zM2 = h0VarA0.M(e5Var2) | ((i15 & org.objectweb.asm.w.Y1) == 32);
                            Object objR05 = h0VarA0.r0();
                            if (zM2 || objR05 == aVar.a()) {
                                objR05 = new Function1() { // from class: androidx.compose.foundation.text.h0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return b1.W(function1, e5Var, e5Var2, (androidx.compose.ui.text.input.y0) obj);
                                    }
                                };
                                h0VarA0.h0(objR05);
                            }
                            int i48 = i34 << 9;
                            h0Var2 = h0VarA0;
                            f4.w(y0VarI, (Function1) objR05, g0Var5, v4Var4, j1Var3, function16, jVar4, x1Var3, z23, i47, i46, uVarE, k5Var3, z19, z20, function3H, null, h0Var2, (i15 & 896) | ((i15 >> 6) & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (i48 & 29360128), ((i15 >> 15) & 896) | (i15 & 7168) | (i15 & 57344) | (i34 & org.objectweb.asm.w.f117652d), 65536);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            v4Var3 = v4Var4;
                            jVar2 = jVar4;
                            x1Var2 = x1Var3;
                            z16 = z19;
                            z17 = z20;
                            function32 = function3H;
                            m5Var3 = m5Var7;
                            z15 = z18;
                            g0Var3 = g0Var5;
                            j1Var2 = j1Var3;
                            function13 = function16;
                            k5Var2 = k5Var3;
                            i36 = i45;
                            i35 = i40;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            z15 = z12;
                            i35 = i10;
                            function32 = function3;
                            m5Var3 = m5Var2;
                            z16 = z13;
                            z17 = z14;
                            v4Var3 = v4Var2;
                            g0Var3 = g0Var2;
                            i36 = i11;
                            j1Var2 = j1Var;
                            function13 = function12;
                            jVar2 = jVar;
                            x1Var2 = x1Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.i0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b1.X(str, function1, g0Var3, z16, z17, v4Var3, m5Var3, k5Var2, z15, i35, i36, j1Var2, function13, jVar2, x1Var2, function32, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i32 = i30 | 24576;
                    i33 = i14 & 32768;
                    if (i33 != 0) {
                    }
                    i34 = i32;
                    if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                i18 = i14 & 32;
                if (i18 == 0) {
                }
                i19 = i14 & 64;
                if (i19 == 0) {
                }
                i20 = i14 & 128;
                if (i20 == 0) {
                }
                i21 = i14 & 256;
                if (i21 == 0) {
                }
                if ((i12 & 805306368) == 0) {
                }
                i22 = i14 & 1024;
                if (i22 == 0) {
                }
                i25 = i14 & 2048;
                if (i25 == 0) {
                }
                int i422 = i24;
                i27 = i14 & 4096;
                if (i27 == 0) {
                }
                i29 = i14 & 8192;
                if (i29 == 0) {
                }
                i31 = i14 & 16384;
                if (i31 != 0) {
                }
                i33 = i14 & 32768;
                if (i33 != 0) {
                }
                i34 = i32;
                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            i17 = i14 & 16;
            if (i17 != 0) {
            }
            z14 = z11;
            i18 = i14 & 32;
            if (i18 == 0) {
            }
            i19 = i14 & 64;
            if (i19 == 0) {
            }
            i20 = i14 & 128;
            if (i20 == 0) {
            }
            i21 = i14 & 256;
            if (i21 == 0) {
            }
            if ((i12 & 805306368) == 0) {
            }
            i22 = i14 & 1024;
            if (i22 == 0) {
            }
            i25 = i14 & 2048;
            if (i25 == 0) {
            }
            int i4222 = i24;
            i27 = i14 & 4096;
            if (i27 == 0) {
            }
            i29 = i14 & 8192;
            if (i29 == 0) {
            }
            i31 = i14 & 16384;
            if (i31 != 0) {
            }
            i33 = i14 & 32768;
            if (i33 != 0) {
            }
            i34 = i32;
            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
        if (i16 == 0) {
        }
        z13 = z10;
        i17 = i14 & 16;
        if (i17 != 0) {
        }
        z14 = z11;
        i18 = i14 & 32;
        if (i18 == 0) {
        }
        i19 = i14 & 64;
        if (i19 == 0) {
        }
        i20 = i14 & 128;
        if (i20 == 0) {
        }
        i21 = i14 & 256;
        if (i21 == 0) {
        }
        if ((i12 & 805306368) == 0) {
        }
        i22 = i14 & 1024;
        if (i22 == 0) {
        }
        i25 = i14 & 2048;
        if (i25 == 0) {
        }
        int i42222 = i24;
        i27 = i14 & 4096;
        if (i27 == 0) {
        }
        i29 = i14 & 8192;
        if (i29 == 0) {
        }
        i31 = i14 & 16384;
        if (i31 != 0) {
        }
        i33 = i14 & 32768;
        if (i33 != 0) {
        }
        i34 = i32;
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (74899 & i34) == 74898) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    @androidx.compose.runtime.internal.k0(endOffset = 51327, key = 74291967, startOffset = 49914)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(final String str, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        String str2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        k5 k5Var2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final boolean z14;
        final boolean z15;
        final Function1 function13;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final k5 k5Var3;
        final androidx.compose.ui.g0 g0Var3;
        final int i34;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final Function3 function32;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5Var4;
        k5 k5Var4;
        Function1 function14;
        int i35;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.x1 l5Var;
        int i36;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(74291967);
        if ((i11 & 6) == 0) {
            str2 = str;
            i14 = (h0VarA0.M(str2) ? 4 : 2) | i11;
        } else {
            str2 = str;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i37 = i13 & 4;
        if (i37 != 0) {
            i14 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    i14 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        i14 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        v4Var2 = v4Var;
                    } else {
                        v4Var2 = v4Var;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        m5Var2 = m5Var;
                    } else {
                        m5Var2 = m5Var;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                        k5Var2 = k5Var;
                    } else {
                        k5Var2 = k5Var;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.M(k5Var2) ? 8388608 : 4194304;
                        }
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i14 |= h0VarA0.P(z12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i21 = i13 & 512;
                    if (i21 != 0) {
                        if ((i11 & 805306368) == 0) {
                            i22 = i21;
                            i14 |= h0VarA0.T(i10) ? 536870912 : 268435456;
                        }
                        i23 = i13 & 1024;
                        if (i23 != 0) {
                            i25 = i12 | 6;
                            i24 = i23;
                        } else if ((i12 & 6) == 0) {
                            i24 = i23;
                            i25 = i12 | (h0VarA0.M(j1Var) ? 4 : 2);
                        } else {
                            i24 = i23;
                            i25 = i12;
                        }
                        i26 = i13 & 2048;
                        if (i26 != 0) {
                            i25 |= 48;
                            i27 = i26;
                        } else if ((i12 & 48) == 0) {
                            i27 = i26;
                            i25 |= h0VarA0.t0(function12) ? 32 : 16;
                        } else {
                            i27 = i26;
                        }
                        int i38 = i25;
                        i28 = i13 & 4096;
                        if (i28 != 0) {
                            i29 = i38 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i39 = i38;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i39 |= h0VarA0.M(jVar) ? 256 : 128;
                            }
                            i29 = i39;
                        }
                        i30 = i13 & 8192;
                        if (i30 != 0) {
                            i31 = i29 | 3072;
                        } else {
                            int i40 = i29;
                            if ((i12 & 3072) == 0) {
                                i31 = i40 | (h0VarA0.M(x1Var) ? 2048 : 1024);
                            } else {
                                i31 = i40;
                            }
                        }
                        i32 = i13 & 16384;
                        if (i32 != 0) {
                            i33 = i31 | 24576;
                        } else {
                            int i41 = i31;
                            if ((i12 & 24576) == 0) {
                                i41 |= h0VarA0.t0(function3) ? 16384 : 8192;
                            }
                            i33 = i41;
                        }
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z16 = i15 != 0 ? true : z10;
                            boolean z17 = i16 != 0 ? false : z11;
                            if (i17 != 0) {
                                androidx.compose.ui.text.v4.f37127d.getClass();
                                v4Var4 = androidx.compose.ui.text.v4.f37129f;
                            } else {
                                v4Var4 = v4Var2;
                            }
                            if (i18 != 0) {
                                m5.f14781h.getClass();
                                m5Var4 = m5.f14783j;
                            } else {
                                m5Var4 = m5Var2;
                            }
                            if (i19 != 0) {
                                k5.f14699g.getClass();
                                k5Var4 = k5.f14701i;
                            } else {
                                k5Var4 = k5Var2;
                            }
                            boolean z18 = i20 != 0 ? false : z12;
                            int i42 = i22 != 0 ? Integer.MAX_VALUE : i10;
                            androidx.compose.ui.text.input.j1 j1VarC = i24 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                            if (i27 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new w0();
                                    h0VarA0.h0(objR0);
                                }
                                function14 = (Function1) objR0;
                            } else {
                                function14 = function12;
                            }
                            if (i28 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR02);
                                }
                                jVar3 = (androidx.compose.foundation.interaction.j) objR02;
                                i35 = i30;
                            } else {
                                i35 = i30;
                                jVar3 = jVar;
                            }
                            if (i35 != 0) {
                                androidx.compose.ui.graphics.h2.f32494b.getClass();
                                h0Var2 = h0VarA0;
                                l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, null);
                                i36 = i32;
                            } else {
                                h0Var2 = h0VarA0;
                                l5Var = x1Var;
                                i36 = i32;
                            }
                            Function3 function3F = i36 != 0 ? x2.f15996a.f() : function3;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(74291967, i14, i33, "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:977)");
                            }
                            int i43 = i33 << 3;
                            boolean z19 = z17;
                            G(str2, function1, g0Var4, z16, z19, v4Var4, m5Var4, k5Var4, z18, i42, 1, j1VarC, function14, jVar3, l5Var, function3F, h0Var2, i14 & 2147483646, (i43 & org.objectweb.asm.w.Y1) | 6 | (i43 & 896) | (i43 & 7168) | (57344 & i43) | (i43 & org.objectweb.asm.w.f117652d), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            z13 = z16;
                            z14 = z19;
                            v4Var3 = v4Var4;
                            m5Var3 = m5Var4;
                            k5Var3 = k5Var4;
                            z15 = z18;
                            i34 = i42;
                            j1Var2 = j1VarC;
                            function13 = function14;
                            jVar2 = jVar3;
                            x1Var2 = l5Var;
                            function32 = function3F;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            z13 = z10;
                            z14 = z11;
                            z15 = z12;
                            function13 = function12;
                            jVar2 = jVar;
                            v4Var3 = v4Var2;
                            m5Var3 = m5Var2;
                            k5Var3 = k5Var2;
                            g0Var3 = g0Var2;
                            i34 = i10;
                            j1Var2 = j1Var;
                            x1Var2 = x1Var;
                            function32 = function3;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.x0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b1.c0(str, function1, g0Var3, z13, z14, v4Var3, m5Var3, k5Var3, z15, i34, j1Var2, function13, jVar2, x1Var2, function32, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i14 |= 805306368;
                    i22 = i21;
                    i23 = i13 & 1024;
                    if (i23 != 0) {
                    }
                    i26 = i13 & 2048;
                    if (i26 != 0) {
                    }
                    int i382 = i25;
                    i28 = i13 & 4096;
                    if (i28 != 0) {
                    }
                    i30 = i13 & 8192;
                    if (i30 != 0) {
                    }
                    i32 = i13 & 16384;
                    if (i32 != 0) {
                    }
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i13 & 512;
                if (i21 != 0) {
                }
                i22 = i21;
                i23 = i13 & 1024;
                if (i23 != 0) {
                }
                i26 = i13 & 2048;
                if (i26 != 0) {
                }
                int i3822 = i25;
                i28 = i13 & 4096;
                if (i28 != 0) {
                }
                i30 = i13 & 8192;
                if (i30 != 0) {
                }
                i32 = i13 & 16384;
                if (i32 != 0) {
                }
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i13 & 512;
            if (i21 != 0) {
            }
            i22 = i21;
            i23 = i13 & 1024;
            if (i23 != 0) {
            }
            i26 = i13 & 2048;
            if (i26 != 0) {
            }
            int i38222 = i25;
            i28 = i13 & 4096;
            if (i28 != 0) {
            }
            i30 = i13 & 8192;
            if (i30 != 0) {
            }
            i32 = i13 & 16384;
            if (i32 != 0) {
            }
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i13 & 512;
        if (i21 != 0) {
        }
        i22 = i21;
        i23 = i13 & 1024;
        if (i23 != 0) {
        }
        i26 = i13 & 2048;
        if (i26 != 0) {
        }
        int i382222 = i25;
        i28 = i13 & 4096;
        if (i28 != 0) {
        }
        i30 = i13 & 8192;
        if (i30 != 0) {
        }
        i32 = i13 & 16384;
        if (i32 != 0) {
        }
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 9363) == 9362) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.o oVar, androidx.compose.foundation.m6 m6Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        C(qVar, g0Var, z10, z11, cVar, v4Var, m5Var, fVar, pVar, function2, jVar, x1Var, hVar, oVar, m6Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.f J(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.foundation.text.input.internal.n7 n7Var, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, q0.a aVar, androidx.compose.ui.platform.h1 h1Var, b bVar, androidx.compose.ui.unit.e eVar, boolean z10, boolean z11, boolean z12) {
        n7Var.S(cVar);
        a0Var.s1(aVar, h1Var, bVar, eVar, z10, z11, z12);
        return Unit.f107790a;
    }

    private static final androidx.compose.runtime.r1 L(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.runtime.s1 s1Var) {
        return new a(a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(boolean z10, kotlinx.coroutines.flow.h0 h0Var) {
        if (z10) {
            h0Var.e(Unit.f107790a);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 27885, key = -673241599, startOffset = 24858)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit N(androidx.compose.foundation.text.input.o oVar, final androidx.compose.foundation.text.input.p pVar, final androidx.compose.foundation.text.input.internal.d7 d7Var, final androidx.compose.ui.text.v4 v4Var, final boolean z10, final boolean z11, final androidx.compose.foundation.text.input.internal.n7 n7Var, final androidx.compose.foundation.text.input.internal.selection.a0 a0Var, final androidx.compose.ui.graphics.x1 x1Var, final boolean z12, final boolean z13, final androidx.compose.foundation.m6 m6Var, final androidx.compose.foundation.gestures.u3 u3Var, final androidx.compose.foundation.text.contextmenu.modifier.v vVar, final androidx.compose.foundation.text.selection.b0 b0Var, final boolean z14, final Function2 function2, final m5 m5Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-673241599, i10, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous> (BasicTextField.kt:467)");
            }
            (oVar == null ? f13126a : oVar).a(androidx.compose.runtime.internal.a0.e(1969169726, true, new Function2() { // from class: androidx.compose.foundation.text.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b1.O(pVar, d7Var, v4Var, z10, z11, n7Var, a0Var, x1Var, z12, z13, m6Var, u3Var, vVar, b0Var, z14, function2, m5Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 27875, key = 1969169726, startOffset = 24974)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit O(androidx.compose.foundation.text.input.p pVar, androidx.compose.foundation.text.input.internal.d7 d7Var, androidx.compose.ui.text.v4 v4Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.internal.n7 n7Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.graphics.x1 x1Var, boolean z12, boolean z13, androidx.compose.foundation.m6 m6Var, androidx.compose.foundation.gestures.u3 u3Var, androidx.compose.foundation.text.contextmenu.modifier.v vVar, androidx.compose.foundation.text.selection.b0 b0Var, boolean z14, Function2 function2, m5 m5Var, androidx.compose.runtime.h0 h0Var, int i10) {
        int iA;
        int iB;
        boolean z15;
        boolean z16;
        androidx.compose.foundation.text.input.internal.n7 n7Var2;
        androidx.compose.foundation.text.input.internal.selection.a0 a0Var2;
        androidx.compose.ui.graphics.x1 x1Var2;
        androidx.compose.foundation.m6 m6Var2;
        androidx.compose.foundation.gestures.u3 u3Var2;
        androidx.compose.foundation.text.contextmenu.modifier.v vVar2;
        androidx.compose.foundation.text.selection.b0 b0Var2;
        boolean z17;
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1969169726, i10, -1, "androidx.compose.foundation.text.BasicTextField.<anonymous>.<anonymous>.<anonymous> (BasicTextField.kt:469)");
            }
            if (pVar instanceof p.b) {
                p.b bVar = (p.b) pVar;
                iB = bVar.b();
                iA = bVar.a();
            } else {
                iA = 1;
                iB = 1;
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.l.b(n8.i(q4.b(s0(androidx.compose.ui.g0.O, d7Var), v4Var, iB, iA), v4Var));
            if (!z12 || z13) {
                z15 = false;
                z16 = true;
                n7Var2 = n7Var;
                a0Var2 = a0Var;
                x1Var2 = x1Var;
                m6Var2 = m6Var;
                u3Var2 = u3Var;
                vVar2 = vVar;
                b0Var2 = b0Var;
                z17 = z11;
            } else {
                z16 = true;
                z15 = true;
                z17 = z11;
                n7Var2 = n7Var;
                a0Var2 = a0Var;
                x1Var2 = x1Var;
                m6Var2 = m6Var;
                u3Var2 = u3Var;
                vVar2 = vVar;
                b0Var2 = b0Var;
            }
            androidx.compose.ui.g0 g0VarW3 = g0VarB.w3(new androidx.compose.foundation.text.input.internal.y4(z10, z17, d7Var, n7Var2, a0Var2, x1Var2, z15, m6Var2, u3Var2, vVar2, b0Var2));
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), z16);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW3);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.animation.h0.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
            androidx.compose.foundation.layout.c0.b(new androidx.compose.foundation.text.input.internal.y6(d7Var, n7Var, v4Var, z14, function2, m5Var), h0Var, 0);
            if (z12 && z10 && a0Var2.N0()) {
                h0Var.N(-810654004);
                l0(a0Var2, h0Var, 0);
                if (z13) {
                    h0Var.N(-810412514);
                    h0Var.J();
                } else {
                    h0Var.N(-810526873);
                    h0(a0Var2, h0Var, 0);
                    h0Var.J();
                }
                h0Var.J();
            } else {
                h0Var.N(-810390690);
                h0Var.J();
            }
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.internal.s sVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.o oVar, androidx.compose.foundation.m6 m6Var, boolean z12, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        D(qVar, g0Var, z10, z11, cVar, v4Var, m5Var, fVar, pVar, function2, jVar, x1Var, sVar, hVar, oVar, m6Var, z12, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    private static final Unit Q(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.input.y0 R(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
        return e5Var.getValue();
    }

    private static final void S(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T(androidx.compose.ui.text.input.y0 y0Var, androidx.compose.runtime.e5 e5Var) {
        if (!androidx.compose.ui.text.t4.g(y0Var.l(), ((androidx.compose.ui.text.input.y0) e5Var.getValue()).l()) || !Intrinsics.g(y0Var.k(), ((androidx.compose.ui.text.input.y0) e5Var.getValue()).k())) {
            e5Var.setValue(y0Var);
        }
        return Unit.f107790a;
    }

    private static final String U(androidx.compose.runtime.e5<String> e5Var) {
        return e5Var.getValue();
    }

    private static final void V(androidx.compose.runtime.e5<String> e5Var, String str) {
        e5Var.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit W(Function1 function1, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
        boolean zG = Intrinsics.g((String) e5Var2.getValue(), y0Var.m());
        e5Var2.setValue(y0Var.m());
        if (!zG) {
            function1.invoke(y0Var.m());
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        G(str, function1, g0Var, z10, z11, v4Var, m5Var, k5Var, z12, i10, i11, j1Var, function12, jVar, x1Var, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final Unit Y(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.text.input.y0 y0Var2) {
        if (!Intrinsics.g(y0Var, y0Var2)) {
            function1.invoke(y0Var2);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        E(y0Var, function1, g0Var, z10, z11, v4Var, m5Var, k5Var, z12, i10, i11, j1Var, function12, jVar, x1Var, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final Unit b0(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit c(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        H(str, function1, g0Var, z10, z11, v4Var, m5Var, k5Var, z12, i10, j1Var, function12, jVar, x1Var, function3, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    private static final Unit d0(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, m5 m5Var, k5 k5Var, boolean z12, int i10, androidx.compose.ui.text.input.j1 j1Var, Function1 function12, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, Function3 function3, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        F(y0Var, function1, g0Var, z10, z11, v4Var, m5Var, k5Var, z12, i10, j1Var, function12, jVar, x1Var, function3, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    private static final Unit f0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.text.f fVar) {
        a0Var.W0(fVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.f g0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return androidx.compose.foundation.text.input.internal.selection.a0.L(a0Var, false, 1, null);
    }

    public static androidx.compose.runtime.r1 h(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.runtime.s1 s1Var) {
        return new a(a0Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 29907, key = 1991581797, startOffset = 29166)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void h0(@qd.l final androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1991581797);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1991581797, i11, -1, "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:564)");
            }
            boolean zM = h0VarA0.M(a0Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.foundation.text.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(b1.i0(a0Var));
                    }
                });
                h0VarA0.h0(objR0);
            }
            if (j0((androidx.compose.runtime.d9) objR0)) {
                h0VarA0.N(535437134);
                boolean zT0 = h0VarA0.t0(a0Var);
                Object objR02 = h0VarA0.r0();
                if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new d(a0Var);
                    h0VarA0.h0(objR02);
                }
                androidx.compose.foundation.text.selection.a0 a0Var2 = (androidx.compose.foundation.text.selection.a0) objR02;
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zT02 = h0VarA0.t0(a0Var);
                Object objR03 = h0VarA0.r0();
                if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new e(a0Var);
                    h0VarA0.h0(objR03);
                }
                androidx.compose.foundation.text.g.g(a0Var2, androidx.compose.ui.input.pointer.a1.e(aVar, a0Var, (PointerInputEventHandler) objR03), f13127b, h0VarA0, androidx.media3.exoplayer.i5.R0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(535820573);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b1.k0(a0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.i0(false).m();
    }

    public static Unit j(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, androidx.compose.ui.text.f fVar) {
        a0Var.W0(fVar);
        return Unit.f107790a;
    }

    private static final boolean j0(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h0(a0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 32267, key = 2025287684, startOffset = 29930)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void l0(@qd.l final androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2025287684);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2025287684, i11, -1, "androidx.compose.foundation.text.TextFieldSelectionHandles (BasicTextField.kt:585)");
            }
            boolean zM = h0VarA0.M(a0Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.foundation.text.y0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b1.n(a0Var);
                    }
                });
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.text.input.internal.selection.g gVar = (androidx.compose.foundation.text.input.internal.selection.g) ((androidx.compose.runtime.d9) objR0).getValue();
            if (gVar.m()) {
                h0VarA0.N(-354609545);
                boolean zT0 = h0VarA0.t0(a0Var);
                Object objR02 = h0VarA0.r0();
                if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new f(a0Var);
                    h0VarA0.h0(objR02);
                }
                androidx.compose.foundation.text.selection.a0 a0Var2 = (androidx.compose.foundation.text.selection.a0) objR02;
                androidx.compose.ui.text.style.k kVarI = gVar.i();
                boolean zJ = gVar.j();
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zT02 = h0VarA0.t0(a0Var);
                Object objR03 = h0VarA0.r0();
                if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new g(a0Var);
                    h0VarA0.h0(objR03);
                }
                androidx.compose.foundation.text.selection.l.n(a0Var2, true, kVarI, zJ, f13127b, gVar.k(), androidx.compose.ui.input.pointer.a1.e(aVar, a0Var, (PointerInputEventHandler) objR03), h0VarA0, 24624, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-353981826);
                h0VarA0.J();
            }
            boolean zM2 = h0VarA0.M(a0Var);
            Object objR04 = h0VarA0.r0();
            if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.foundation.text.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b1.p(a0Var);
                    }
                });
                h0VarA0.h0(objR04);
            }
            androidx.compose.foundation.text.input.internal.selection.g gVar2 = (androidx.compose.foundation.text.input.internal.selection.g) ((androidx.compose.runtime.d9) objR04).getValue();
            if (gVar2.m()) {
                h0VarA0.N(-353488678);
                boolean zT03 = h0VarA0.t0(a0Var);
                Object objR05 = h0VarA0.r0();
                if (zT03 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR05 = new h(a0Var);
                    h0VarA0.h0(objR05);
                }
                androidx.compose.foundation.text.selection.a0 a0Var3 = (androidx.compose.foundation.text.selection.a0) objR05;
                androidx.compose.ui.text.style.k kVarI2 = gVar2.i();
                boolean zJ2 = gVar2.j();
                g0.a aVar2 = androidx.compose.ui.g0.O;
                boolean zT04 = h0VarA0.t0(a0Var);
                Object objR06 = h0VarA0.r0();
                if (zT04 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR06 = new i(a0Var);
                    h0VarA0.h0(objR06);
                }
                androidx.compose.foundation.text.selection.l.n(a0Var3, false, kVarI2, zJ2, f13127b, gVar2.k(), androidx.compose.ui.input.pointer.a1.e(aVar2, a0Var, (PointerInputEventHandler) objR06), h0VarA0, 24624, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-352863842);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b1.q0(a0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final androidx.compose.foundation.text.input.internal.selection.g m0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.z0(true, false);
    }

    public static androidx.compose.foundation.text.input.internal.selection.g n(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.z0(true, false);
    }

    private static final androidx.compose.foundation.text.input.internal.selection.g n0(androidx.compose.runtime.d9<androidx.compose.foundation.text.input.internal.selection.g> d9Var) {
        return d9Var.getValue();
    }

    private static final androidx.compose.foundation.text.input.internal.selection.g o0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.z0(false, false);
    }

    public static androidx.compose.foundation.text.input.internal.selection.g p(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.z0(false, false);
    }

    private static final androidx.compose.foundation.text.input.internal.selection.g p0(androidx.compose.runtime.d9<androidx.compose.foundation.text.input.internal.selection.g> d9Var) {
        return d9Var.getValue();
    }

    public static Unit q(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(androidx.compose.foundation.text.input.internal.selection.a0 a0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l0(a0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 r0(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.text.input.internal.selection.a0 a0Var, kotlinx.coroutines.r0 r0Var) {
        return androidx.compose.foundation.k2.f9690b ? androidx.compose.foundation.text.input.internal.selection.o0.h(g0Var, a0Var, r0Var) : g0Var;
    }

    public static androidx.compose.ui.text.f s(androidx.compose.foundation.text.input.internal.selection.a0 a0Var) {
        return a0Var.O();
    }

    private static final androidx.compose.ui.g0 s0(androidx.compose.ui.g0 g0Var, final androidx.compose.foundation.text.input.internal.d7 d7Var) {
        return androidx.compose.foundation.k2.f9702n ? androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.foundation.text.a0
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return b1.t0(d7Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        }) : androidx.compose.foundation.layout.u9.k(g0Var, d7Var.g(), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 t0(androidx.compose.foundation.text.input.internal.d7 d7Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.g(cVar.x(), androidx.compose.ui.unit.d.a(0, Integer.MAX_VALUE, h1Var.f8(d7Var.g()), Integer.MAX_VALUE)));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b1.u0(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    public static Unit w(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }
}