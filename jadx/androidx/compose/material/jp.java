package androidx.compose.material;

import androidx.compose.foundation.text.input.p;
import androidx.compose.material.jp;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0087\u0002\u0010#\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0095\u0002\u00101\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b1\u00102\u001a\u0089\u0002\u00103\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b3\u00104\u001a\u0095\u0002\u00106\u001a\u00020\n2\u0006\u0010&\u001a\u0002052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b6\u00107\u001a\u0089\u0002\u00108\u001a\u00020\n2\u0006\u0010&\u001a\u0002052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b8\u00109\u001a\u009c\u0001\u0010A\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010:\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010'¢\u0006\u0002\b\u000b2\u0013\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0013\u0010<\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0001¢\u0006\u0004\bA\u0010B\u001a?\u0010J\u001a\u00020.2\u0006\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020.2\u0006\u0010E\u001a\u00020.2\u0006\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020.2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010K\u001aW\u0010S\u001a\u00020.2\u0006\u0010L\u001a\u00020.2\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020.2\u0006\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u00020.2\u0006\u0010Q\u001a\u00020.2\u0006\u0010I\u001a\u00020H2\u0006\u0010R\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bS\u0010T\u001a{\u0010`\u001a\u00020\n*\u00020U2\u0006\u0010V\u001a\u00020.2\u0006\u0010W\u001a\u00020.2\u0006\u0010Y\u001a\u00020X2\b\u0010Z\u001a\u0004\u0018\u00010X2\b\u0010[\u001a\u0004\u0018\u00010X2\b\u0010\\\u001a\u0004\u0018\u00010X2\b\u0010]\u001a\u0004\u0018\u00010X2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010^\u001a\u00020.2\u0006\u0010_\u001a\u00020.2\u0006\u0010>\u001a\u00020=2\u0006\u0010R\u001a\u00020=H\u0002¢\u0006\u0004\b`\u0010a\u001aa\u0010c\u001a\u00020\n*\u00020U2\u0006\u0010V\u001a\u00020.2\u0006\u0010W\u001a\u00020.2\u0006\u0010b\u001a\u00020X2\b\u0010[\u001a\u0004\u0018\u00010X2\b\u0010\\\u001a\u0004\u0018\u00010X2\b\u0010]\u001a\u0004\u0018\u00010X2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010R\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bc\u0010d\u001a\u001b\u0010g\u001a\u00020\u0002*\u00020\u00022\u0006\u0010f\u001a\u00020eH\u0000¢\u0006\u0004\bg\u0010h\"\u001a\u0010m\u001a\u00020i8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bk\u0010l\"\u001a\u0010p\u001a\u00020i8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010k\u001a\u0004\bo\u0010l\"\u001a\u0010s\u001a\u00020i8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010k\u001a\u0004\br\u0010l¨\u0006t"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/ui/text/v4;", "textStyle", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "label", "placeholder", "leadingIcon", "trailingIcon", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material/zn;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "j", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "", "value", "Lkotlin/Function1;", "onValueChange", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "n", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/text/input/y0;", "k", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "l", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "textField", "leading", "trailing", "", "animationProgress", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "v", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Landroidx/compose/ui/unit/c;", "constraints", "C", "(IIIIIJ)I", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "density", "B", "(IZIIIIJFLandroidx/compose/foundation/layout/g8;)I", "Landroidx/compose/ui/layout/t2$a;", "width", "height", "Landroidx/compose/ui/layout/t2;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "I", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZIIFF)V", "textPlaceable", "J", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/foundation/layout/g8;)V", "Landroidx/compose/foundation/l1;", "indicatorBorder", "D", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/l1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "a", "F", "()F", "FirstBaselineOffset", "b", "G", "TextFieldBottomPadding", "c", "H", "TextFieldTopPadding", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1114:1\n75#2:1115\n75#2:1124\n75#2:1133\n75#2:1140\n75#2:1149\n75#2:1162\n1047#3,6:1116\n1047#3,6:1125\n1047#3,6:1134\n1047#3,6:1141\n1047#3,6:1150\n1047#3,6:1156\n646#4:1122\n635#4:1123\n646#4:1131\n635#4:1132\n646#4:1147\n635#4:1148\n79#5,6:1163\n86#5,3:1178\n89#5,2:1187\n79#5,6:1199\n86#5,3:1214\n89#5,2:1223\n93#5:1228\n79#5,6:1239\n86#5,3:1254\n89#5,2:1263\n93#5:1268\n79#5,6:1286\n86#5,3:1301\n89#5,2:1310\n93#5:1315\n79#5,6:1327\n86#5,3:1342\n89#5,2:1351\n93#5:1356\n93#5:1360\n347#6,9:1169\n356#6:1189\n347#6,9:1205\n356#6,3:1225\n347#6,9:1245\n356#6,3:1265\n347#6,9:1292\n356#6,3:1312\n347#6,9:1333\n356#6,3:1353\n357#6,2:1358\n4206#7,6:1181\n4206#7,6:1217\n4206#7,6:1257\n4206#7,6:1304\n4206#7,6:1345\n70#8:1190\n68#8,8:1191\n77#8:1229\n70#8:1230\n68#8,8:1231\n77#8:1269\n70#8:1276\n67#8,9:1277\n77#8:1316\n70#8:1317\n67#8,9:1318\n77#8:1357\n52#9:1270\n52#9:1273\n113#10:1271\n152#10:1272\n113#10:1274\n152#10:1275\n113#10:1374\n113#10:1375\n113#10:1376\n61#11:1361\n57#11:1368\n70#12:1362\n53#12,3:1365\n60#12:1369\n53#12,3:1371\n22#13:1363\n22#13:1370\n30#14:1364\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n*L\n183#1:1115\n330#1:1124\n407#1:1133\n520#1:1140\n597#1:1149\n656#1:1162\n200#1:1116,6\n347#1:1125,6\n418#1:1134,6\n537#1:1141,6\n608#1:1150,6\n653#1:1156,6\n202#1:1122\n202#1:1123\n349#1:1131\n349#1:1132\n539#1:1147\n539#1:1148\n657#1:1163,6\n657#1:1178,3\n657#1:1187,2\n661#1:1199,6\n661#1:1214,3\n661#1:1223,2\n661#1:1228\n669#1:1239,6\n669#1:1254,3\n669#1:1263,2\n669#1:1268\n698#1:1286,6\n698#1:1301,3\n698#1:1310,2\n698#1:1315\n700#1:1327,6\n700#1:1342,3\n700#1:1351,2\n700#1:1356\n657#1:1360\n657#1:1169,9\n657#1:1189\n661#1:1205,9\n661#1:1225,3\n669#1:1245,9\n669#1:1265,3\n698#1:1292,9\n698#1:1312,3\n700#1:1333,9\n700#1:1353,3\n657#1:1358,2\n657#1:1181,6\n661#1:1217,6\n669#1:1257,6\n698#1:1304,6\n700#1:1345,6\n661#1:1190\n661#1:1191,8\n661#1:1229\n669#1:1230\n669#1:1231,8\n669#1:1269\n698#1:1276\n698#1:1277,9\n698#1:1316\n700#1:1317\n700#1:1318,9\n700#1:1357\n683#1:1270\n689#1:1273\n683#1:1271\n683#1:1272\n689#1:1274\n689#1:1275\n1106#1:1374\n1109#1:1375\n1113#1:1376\n1100#1:1361\n1101#1:1368\n1100#1:1362\n1101#1:1365,3\n1101#1:1369\n1101#1:1371,3\n1100#1:1363\n1101#1:1370\n1101#1:1364\n*E\n"})
public final class jp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f17869a = 20;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f17870b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17871c = 2;

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt$TextField$1\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1114:1\n170#2,8:1115\n1#3:1123\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt$TextField$1\n*L\n234#1:1115,8\n*E\n"})
    static final class a implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f17872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f17873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f17874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f17876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f17877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17878g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17879h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17880i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f17881j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f17882k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ zn f17883l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.q qVar, androidx.compose.foundation.text.input.p pVar, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar) {
            this.f17872a = hVar;
            this.f17873b = qVar;
            this.f17874c = pVar;
            this.f17875d = z10;
            this.f17876e = jVar;
            this.f17877f = z11;
            this.f17878g = function2;
            this.f17879h = function22;
            this.f17880i = function23;
            this.f17881j = function24;
            this.f17882k = j5Var;
            this.f17883l = znVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(a aVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            aVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.internal.k0(endOffset = 13140, key = -1516988351, startOffset = 11848)
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            String string;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1516988351);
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
                    androidx.compose.runtime.j0.Q(-1516988351, i11, -1, "androidx.compose.material.TextField.<no name provided>.Decoration (TextField.kt:226)");
                }
                if (this.f17872a == null) {
                    string = this.f17873b.q().toString();
                } else {
                    androidx.compose.foundation.text.input.q qVar = this.f17873b;
                    androidx.compose.foundation.text.input.k kVarD = qVar.D();
                    try {
                        qVar.e(kVarD);
                        qVar.l();
                        this.f17872a.a(kVarD);
                        string = kVarD.e().toString();
                    } catch (Throwable th) {
                        qVar.l();
                        throw th;
                    }
                }
                h0Var2 = h0VarA0;
                String str = string;
                ko.f17959a.r(str, function2, this.f17875d, Intrinsics.g(this.f17874c, p.c.f14630b), androidx.compose.ui.text.input.j1.f36709a.c(), this.f17876e, this.f17877f, this.f17878g, this.f17879h, this.f17880i, this.f17881j, this.f17882k, this.f17883l, null, h0Var2, ((i11 << 3) & org.objectweb.asm.w.Y1) | 24576, 24576, 8192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ip
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return jp.a.c(this.f17731a, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B(int i10, boolean z10, int i11, int i12, int i13, int i14, long j10, float f10, androidx.compose.foundation.layout.g8 g8Var) {
        float f11 = f17871c * f10;
        float fD = g8Var.d() * f10;
        float fA = g8Var.a() * f10;
        int iMax = Math.max(i10, i14);
        return androidx.compose.ui.unit.d.h(j10, Math.max(MathKt.L0(z10 ? i11 + f11 + iMax + fA : fD + iMax + fA), Math.max(i12, i13)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int C(int i10, int i11, int i12, int i13, int i14, long j10) {
        return androidx.compose.ui.unit.d.i(j10, Math.max(i12, Math.max(i13, i14)) + i10 + i11);
    }

    @qd.l
    public static final androidx.compose.ui.g0 D(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.foundation.l1 l1Var) {
        final float fD = l1Var.d();
        return androidx.compose.ui.draw.q.d(g0Var, new Function1() { // from class: androidx.compose.material.zo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jp.E(fD, l1Var, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(float f10, androidx.compose.foundation.l1 l1Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        androidx.compose.ui.unit.i.f37235b.getClass();
        if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37236c)) {
            return Unit.f107790a;
        }
        float fA = cVar.a() * f10;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() & 4294967295L)) - (fA / 2);
        androidx.compose.ui.graphics.drawscope.f.nb(cVar, l1Var.c(), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.e() >> 32)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat))), fA, 0, null, 0.0f, null, 0, 496, null);
        return Unit.f107790a;
    }

    public static final float F() {
        return f17869a;
    }

    public static final float G() {
        return f17870b;
    }

    public static final float H() {
        return f17871c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, boolean z10, int i12, int i13, float f10, float f11) {
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, 0, androidx.compose.ui.e.f31990a.q().a(t2Var4.t1(), i11), 0.0f, 4, null);
        }
        if (t2Var5 != null) {
            t2.a.e0(aVar, t2Var5, i10 - t2Var5.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var5.t1(), i11), 0.0f, 4, null);
        }
        if (t2Var2 != null) {
            t2.a.e0(aVar, t2Var2, yo.r(t2Var4), (z10 ? androidx.compose.ui.e.f31990a.q().a(t2Var2.t1(), i11) : MathKt.L0(yo.p() * f11)) - MathKt.L0((r0 - i12) * f10), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var, yo.r(t2Var4), i13, 0.0f, 4, null);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, yo.r(t2Var4), i13, 0.0f, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, boolean z10, float f10, androidx.compose.foundation.layout.g8 g8Var) {
        int iL0 = MathKt.L0(g8Var.d() * f10);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, 0, androidx.compose.ui.e.f31990a.q().a(t2Var3.t1(), i11), 0.0f, 4, null);
        }
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, i10 - t2Var4.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var4.t1(), i11), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var, yo.r(t2Var3), z10 ? androidx.compose.ui.e.f31990a.q().a(t2Var.t1(), i11) : iL0, 0.0f, 4, null);
        if (t2Var2 != null) {
            if (z10) {
                iL0 = androidx.compose.ui.e.f31990a.q().a(t2Var2.t1(), i11);
            }
            t2.a.e0(aVar, t2Var2, yo.r(t2Var3), iL0, 0.0f, 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:315:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012b  */
    @androidx.compose.runtime.internal.k0(endOffset = 13149, key = -345138714, startOffset = 9634)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i18;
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
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.input.p pVar2;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z15;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z17;
        final androidx.compose.foundation.text.input.c cVar2;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.text.input.f fVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        boolean z18;
        androidx.compose.foundation.text.input.c cVar3;
        androidx.compose.foundation.text.input.h hVar3;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.input.f fVar3;
        androidx.compose.foundation.text.input.p pVarA;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.ui.graphics.j5 j5VarY;
        androidx.compose.runtime.h0 h0Var3;
        zn znVarG;
        int i33;
        int i34;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        int i35;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-345138714);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i36 = i12 & 2;
        if (i36 != 0) {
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
                    int i37 = 8192;
                    if ((i10 & 24576) != 0) {
                        if ((i12 & 16) == 0) {
                            v4Var2 = v4Var;
                            if (h0VarA0.M(v4Var2)) {
                                i35 = 16384;
                            }
                            i13 |= i35;
                        } else {
                            v4Var2 = v4Var;
                        }
                        i35 = 8192;
                        i13 |= i35;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.t0(function25) ? 131072 : 65536;
                        }
                    }
                    i17 = i12 & 64;
                    int i38 = 524288;
                    if (i17 == 0) {
                        i13 |= 1572864;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function26) ? 1048576 : 524288;
                        }
                    }
                    i18 = i12 & 128;
                    if (i18 == 0) {
                        i13 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.t0(function23) ? 8388608 : 4194304;
                    }
                    i19 = i12 & 256;
                    if (i19 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i20 = i19;
                            i13 |= h0VarA0.t0(function24) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i21 = i12 & 512;
                        if (i21 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i22 = i21;
                                i13 |= h0VarA0.P(z12) ? 536870912 : 268435456;
                            }
                            i23 = i12 & 1024;
                            if (i23 == 0) {
                                i25 = i11 | 6;
                                i24 = i23;
                            } else if ((i11 & 6) == 0) {
                                i24 = i23;
                                i25 = i11 | (h0VarA0.M(cVar) ? 4 : 2);
                            } else {
                                i24 = i23;
                                i25 = i11;
                            }
                            i26 = i12 & 2048;
                            if (i26 == 0) {
                                i25 |= 48;
                                i27 = i26;
                            } else if ((i11 & 48) == 0) {
                                i27 = i26;
                                i25 |= h0VarA0.M(hVar) ? 32 : 16;
                            } else {
                                i27 = i26;
                            }
                            int i39 = i25;
                            i28 = i12 & 4096;
                            if (i28 == 0) {
                                i29 = i39 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i40 = i39;
                                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i40 |= h0VarA0.M(m5Var) ? 256 : 128;
                                }
                                i29 = i40;
                            }
                            i30 = i12 & 8192;
                            if (i30 == 0) {
                                i31 = i29 | 3072;
                            } else {
                                int i41 = i29;
                                if ((i11 & 3072) == 0) {
                                    i31 = i41 | (h0VarA0.M(fVar) ? 2048 : 1024);
                                } else {
                                    i31 = i41;
                                }
                            }
                            if ((i11 & 24576) == 0) {
                                if ((i12 & 16384) == 0 && h0VarA0.M(pVar)) {
                                    i37 = 16384;
                                }
                                i31 |= i37;
                            }
                            if ((i11 & n.c.f61245m) == 0) {
                                i31 |= ((i12 & 32768) == 0 && h0VarA0.M(m6Var)) ? 131072 : 65536;
                            }
                            if ((i11 & 1572864) == 0) {
                                if ((i12 & 65536) == 0 && h0VarA0.M(j5Var)) {
                                    i38 = 1048576;
                                }
                                i31 |= i38;
                            }
                            if ((i11 & 12582912) == 0) {
                                i31 |= ((i12 & 131072) == 0 && h0VarA0.M(znVar)) ? 8388608 : 4194304;
                            }
                            i32 = i12 & 262144;
                            if (i32 == 0) {
                                i31 |= 100663296;
                            } else if ((i11 & 100663296) == 0) {
                                i31 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function27 = function23;
                                function28 = function24;
                                m5Var2 = m5Var;
                                pVar2 = pVar;
                                m6Var2 = m6Var;
                                j5Var2 = j5Var;
                                znVar2 = znVar;
                                jVar2 = jVar;
                                z15 = z13;
                                z16 = z14;
                                v4Var3 = v4Var2;
                                function29 = function25;
                                g0Var3 = g0Var2;
                                function210 = function26;
                                z17 = z12;
                                cVar2 = cVar;
                                hVar2 = hVar;
                                fVar2 = fVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i36 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z19 = i14 != 0 ? true : z13;
                                    boolean z20 = i15 != 0 ? false : z14;
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i42 = i13;
                                    function211 = i16 != 0 ? null : function25;
                                    function212 = i17 != 0 ? null : function26;
                                    function213 = i18 != 0 ? null : function23;
                                    function214 = i20 != 0 ? null : function24;
                                    z18 = i22 != 0 ? false : z12;
                                    cVar3 = i24 != 0 ? null : cVar;
                                    hVar3 = i27 != 0 ? null : hVar;
                                    if (i28 != 0) {
                                        androidx.compose.foundation.text.m5.f14781h.getClass();
                                        m5VarA = androidx.compose.foundation.text.m5.a();
                                    } else {
                                        m5VarA = m5Var;
                                    }
                                    fVar3 = i30 != 0 ? null : fVar;
                                    if ((i12 & 16384) != 0) {
                                        i31 &= -57345;
                                        pVarA = androidx.compose.foundation.text.input.p.f14624a.a();
                                    } else {
                                        pVarA = pVar;
                                    }
                                    if ((i12 & 32768) != 0) {
                                        m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                        i31 &= -458753;
                                    } else {
                                        m6VarF = m6Var;
                                    }
                                    if ((i12 & 65536) != 0) {
                                        i31 &= -3670017;
                                        j5VarY = ko.f17959a.y(h0VarA0, 6);
                                    } else {
                                        j5VarY = j5Var;
                                    }
                                    int i43 = i31;
                                    if ((i12 & 131072) != 0) {
                                        znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                        h0Var3 = h0VarA0;
                                        i33 = i43 & (-29360129);
                                    } else {
                                        h0Var3 = h0VarA0;
                                        znVarG = znVar;
                                        i33 = i43;
                                    }
                                    g0Var2 = g0Var4;
                                    i34 = i33;
                                    z13 = z19;
                                    z14 = z20;
                                    v4Var2 = v4Var4;
                                    i13 = i42;
                                    jVar3 = i32 != 0 ? null : jVar;
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                    }
                                    if ((i12 & 16384) != 0) {
                                        i31 &= -57345;
                                    }
                                    if ((i12 & 32768) != 0) {
                                        i31 &= -458753;
                                    }
                                    if ((i12 & 65536) != 0) {
                                        i31 &= -3670017;
                                    }
                                    if ((i12 & 131072) != 0) {
                                        i31 &= -29360129;
                                    }
                                    function213 = function23;
                                    function214 = function24;
                                    z18 = z12;
                                    cVar3 = cVar;
                                    hVar3 = hVar;
                                    m5VarA = m5Var;
                                    fVar3 = fVar;
                                    pVarA = pVar;
                                    m6VarF = m6Var;
                                    j5VarY = j5Var;
                                    jVar3 = jVar;
                                    h0Var3 = h0VarA0;
                                    function211 = function25;
                                    function212 = function26;
                                    i34 = i31;
                                    znVarG = znVar;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-345138714, i13, i34, "androidx.compose.material.TextField (TextField.kt:197)");
                                }
                                if (jVar3 == null) {
                                    h0Var3.N(125297845);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0Var3.J();
                                } else {
                                    h0Var3.N(-965790110);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var3.N(-965784364);
                                long jT = v4Var2.t();
                                if (jT == 16) {
                                    jT = znVarG.c(z13, h0Var3, ((i13 >> 6) & 14) | ((i34 >> 18) & org.objectweb.asm.w.Y1)).getValue().M();
                                }
                                long j10 = jT;
                                h0Var3.J();
                                androidx.compose.ui.text.v4 v4VarE0 = v4Var2.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                ko koVar = ko.f17959a;
                                zn znVar3 = znVarG;
                                boolean z21 = z13;
                                androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                boolean z22 = z18;
                                androidx.compose.ui.g0 g0VarB = ko.B(koVar, g0Var2, z21, z22, jVar5, znVar3, 0.0f, 0.0f, 48, null);
                                xk.f19830b.getClass();
                                androidx.compose.foundation.interaction.j jVar6 = jVar3;
                                androidx.compose.foundation.m6 m6Var3 = m6VarF;
                                int i44 = i34 << 12;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.foundation.text.b1.C(qVar, androidx.compose.foundation.layout.u9.a(yo.l(g0VarB, z22, yk.a(xk.f19834f, h0Var3, 6)), koVar.w(), koVar.v()), z21, z14, cVar3, v4VarE0, m5VarA, fVar3, pVarA, null, jVar5, new androidx.compose.ui.graphics.l5(znVar3.i(z22, h0Var3, ((i13 >> 27) & 14) | ((i34 >> 18) & org.objectweb.asm.w.Y1)).getValue().M(), null), hVar3, new a(hVar3, qVar, pVarA, z21, jVar5, z22, function211, function212, function213, function214, j5VarY, znVar3), m6Var3, h0Var4, (i13 & 8078) | (57344 & i44) | (3670016 & i44) | (29360128 & i44) | (i44 & 234881024), ((i34 << 3) & 896) | ((i34 >> 3) & 57344), 512);
                                h0Var2 = h0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                znVar2 = znVar3;
                                z16 = z14;
                                v4Var3 = v4Var2;
                                z17 = z22;
                                g0Var3 = g0Var2;
                                jVar2 = jVar6;
                                function29 = function211;
                                function210 = function212;
                                function27 = function213;
                                function28 = function214;
                                cVar2 = cVar3;
                                hVar2 = hVar3;
                                m5Var2 = m5VarA;
                                fVar2 = fVar3;
                                pVar2 = pVarA;
                                j5Var2 = j5VarY;
                                m6Var2 = m6Var3;
                                z15 = z21;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.gp
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return jp.r(qVar, g0Var3, z15, z16, v4Var3, function29, function210, function27, function28, z17, cVar2, hVar2, m5Var2, fVar2, pVar2, m6Var2, j5Var2, znVar2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i22 = i21;
                        i23 = i12 & 1024;
                        if (i23 == 0) {
                        }
                        i26 = i12 & 2048;
                        if (i26 == 0) {
                        }
                        int i392 = i25;
                        i28 = i12 & 4096;
                        if (i28 == 0) {
                        }
                        i30 = i12 & 8192;
                        if (i30 == 0) {
                        }
                        if ((i11 & 24576) == 0) {
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                        }
                        if ((i11 & 1572864) == 0) {
                        }
                        if ((i11 & 12582912) == 0) {
                        }
                        i32 = i12 & 262144;
                        if (i32 == 0) {
                        }
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i20 = i19;
                    i21 = i12 & 512;
                    if (i21 == 0) {
                    }
                    i22 = i21;
                    i23 = i12 & 1024;
                    if (i23 == 0) {
                    }
                    i26 = i12 & 2048;
                    if (i26 == 0) {
                    }
                    int i3922 = i25;
                    i28 = i12 & 4096;
                    if (i28 == 0) {
                    }
                    i30 = i12 & 8192;
                    if (i30 == 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    if ((i11 & 1572864) == 0) {
                    }
                    if ((i11 & 12582912) == 0) {
                    }
                    i32 = i12 & 262144;
                    if (i32 == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z14 = z11;
                int i372 = 8192;
                if ((i10 & 24576) != 0) {
                }
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                int i382 = 524288;
                if (i17 == 0) {
                }
                i18 = i12 & 128;
                if (i18 == 0) {
                }
                i19 = i12 & 256;
                if (i19 == 0) {
                }
                i20 = i19;
                i21 = i12 & 512;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i12 & 1024;
                if (i23 == 0) {
                }
                i26 = i12 & 2048;
                if (i26 == 0) {
                }
                int i39222 = i25;
                i28 = i12 & 4096;
                if (i28 == 0) {
                }
                i30 = i12 & 8192;
                if (i30 == 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                if ((i11 & 1572864) == 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i32 = i12 & 262144;
                if (i32 == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z10;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            z14 = z11;
            int i3722 = 8192;
            if ((i10 & 24576) != 0) {
            }
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            int i3822 = 524288;
            if (i17 == 0) {
            }
            i18 = i12 & 128;
            if (i18 == 0) {
            }
            i19 = i12 & 256;
            if (i19 == 0) {
            }
            i20 = i19;
            i21 = i12 & 512;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i12 & 1024;
            if (i23 == 0) {
            }
            i26 = i12 & 2048;
            if (i26 == 0) {
            }
            int i392222 = i25;
            i28 = i12 & 4096;
            if (i28 == 0) {
            }
            i30 = i12 & 8192;
            if (i30 == 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i32 = i12 & 262144;
            if (i32 == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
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
        int i37222 = 8192;
        if ((i10 & 24576) != 0) {
        }
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        int i38222 = 524288;
        if (i17 == 0) {
        }
        i18 = i12 & 128;
        if (i18 == 0) {
        }
        i19 = i12 & 256;
        if (i19 == 0) {
        }
        i20 = i19;
        i21 = i12 & 512;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i12 & 1024;
        if (i23 == 0) {
        }
        i26 = i12 & 2048;
        if (i26 == 0) {
        }
        int i3922222 = i25;
        i28 = i12 & 4096;
        if (i28 == 0) {
        }
        i30 = i12 & 8192;
        if (i30 == 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i32 = i12 & 262144;
        if (i32 == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i31 & 38347923) != 38347922, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011d  */
    @androidx.compose.runtime.internal.k0(endOffset = 30004, key = -1470183117, startOffset = 26943)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        int i17;
        boolean z14;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i19;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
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
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i35;
        final int i36;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z17;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z18;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        boolean z19;
        androidx.compose.ui.text.input.j1 j1VarC;
        androidx.compose.foundation.text.m5 m5VarA;
        int i37;
        androidx.compose.foundation.text.k5 k5Var3;
        int i38;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarY;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.foundation.text.k5 k5Var4;
        zn znVarG;
        boolean z20;
        boolean z21;
        boolean z22;
        androidx.compose.ui.text.v4 v4Var5;
        int i39;
        androidx.compose.foundation.text.m5 m5Var3;
        int i40;
        int i41;
        int i42;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1470183117);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(y0Var) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i43 = i14 & 4;
        if (i43 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            int i44 = 1024;
            if (i16 == 0) {
                i15 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    i15 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                i17 = i14 & 16;
                if (i17 != 0) {
                    i15 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z14 = z11;
                        i15 |= h0VarA0.P(z14) ? 16384 : 8192;
                    }
                    if ((i12 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i15 |= ((i14 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i18 = i14 & 64;
                    if (i18 == 0) {
                        i15 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i12 & 1572864) == 0) {
                            i15 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                    }
                    i19 = i14 & 128;
                    if (i19 == 0) {
                        i15 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i12 & 12582912) == 0) {
                            i15 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
                        }
                    }
                    i20 = i14 & 256;
                    if (i20 == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i21 = i14 & 512;
                    if (i21 == 0) {
                        i15 |= 805306368;
                    } else {
                        if ((i12 & 805306368) == 0) {
                            i22 = i21;
                            i15 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i23 = i14 & 1024;
                        if (i23 != 0) {
                            i25 = i13 | 6;
                            i24 = i23;
                        } else if ((i13 & 6) == 0) {
                            i24 = i23;
                            i25 = i13 | (h0VarA0.P(z12) ? 4 : 2);
                        } else {
                            i24 = i23;
                            i25 = i13;
                        }
                        i26 = i14 & 2048;
                        if (i26 != 0) {
                            i25 |= 48;
                            i27 = i26;
                        } else if ((i13 & 48) == 0) {
                            i27 = i26;
                            i25 |= h0VarA0.M(j1Var) ? 32 : 16;
                        } else {
                            i27 = i26;
                        }
                        int i45 = i25;
                        i28 = i14 & 4096;
                        if (i28 != 0) {
                            i29 = i45 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            i29 = i45;
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i29 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            if ((i13 & 3072) == 0) {
                                if ((i14 & 8192) == 0 && h0VarA0.M(k5Var)) {
                                    i44 = 2048;
                                }
                                i29 |= i44;
                            }
                            int i46 = i29;
                            i30 = i14 & 16384;
                            if (i30 != 0) {
                                i31 = i46;
                                if ((i13 & 24576) == 0) {
                                    i31 |= h0VarA0.P(z13) ? 16384 : 8192;
                                }
                                if ((i13 & n.c.f61245m) == 0) {
                                    i31 |= ((i14 & 32768) == 0 && h0VarA0.T(i10)) ? 131072 : 65536;
                                }
                                i32 = i14 & 65536;
                                if (i32 != 0) {
                                    i31 |= 1572864;
                                } else if ((i13 & 1572864) == 0) {
                                    i31 |= h0VarA0.T(i11) ? 1048576 : 524288;
                                }
                                i33 = i14 & 131072;
                                if (i33 != 0) {
                                    i31 |= 12582912;
                                } else if ((i13 & 12582912) == 0) {
                                    i31 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                                }
                                if ((i13 & 100663296) == 0) {
                                    i31 |= ((i14 & 262144) == 0 && h0VarA0.M(j5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                if ((i13 & 805306368) == 0) {
                                    i31 |= ((i14 & 524288) == 0 && h0VarA0.M(znVar)) ? 536870912 : 268435456;
                                }
                                i34 = i31;
                                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i43 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z23 = i16 != 0 ? true : z10;
                                        boolean z24 = i17 != 0 ? false : z14;
                                        if ((i14 & 32) != 0) {
                                            i15 &= -458753;
                                            v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        int i47 = i15;
                                        function211 = i18 != 0 ? null : function25;
                                        function212 = i19 != 0 ? null : function26;
                                        function213 = i20 != 0 ? null : function23;
                                        function214 = i22 != 0 ? null : function24;
                                        z19 = i24 != 0 ? false : z12;
                                        j1VarC = i27 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i28 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if ((i14 & 8192) != 0) {
                                            i37 = i34 & (-7169);
                                            k5Var3 = new androidx.compose.foundation.text.k5(null, null, null, null, null, null, 63, null);
                                        } else {
                                            i37 = i34;
                                            k5Var3 = k5Var;
                                        }
                                        boolean z25 = i30 != 0 ? false : z13;
                                        if ((i14 & 32768) != 0) {
                                            i37 &= -458753;
                                            i38 = z25 ? 1 : Integer.MAX_VALUE;
                                        } else {
                                            i38 = i10;
                                        }
                                        int i48 = i32 != 0 ? 1 : i11;
                                        jVar3 = i33 != 0 ? null : jVar;
                                        if ((i14 & 262144) != 0) {
                                            i37 &= -234881025;
                                            j5VarY = ko.f17959a.y(h0VarA0, 6);
                                        } else {
                                            j5VarY = j5Var;
                                        }
                                        int i49 = i37;
                                        if ((i14 & 524288) != 0) {
                                            znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                            h0Var3 = h0VarA0;
                                            i42 = i49 & (-1879048193);
                                            k5Var4 = k5Var3;
                                            g0Var2 = g0Var4;
                                            z20 = z25;
                                            z21 = z23;
                                            z22 = z24;
                                            v4Var5 = v4Var4;
                                            i39 = i47;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i48;
                                        } else {
                                            h0Var3 = h0VarA0;
                                            k5Var4 = k5Var3;
                                            znVarG = znVar;
                                            g0Var2 = g0Var4;
                                            z20 = z25;
                                            z21 = z23;
                                            z22 = z24;
                                            v4Var5 = v4Var4;
                                            i39 = i47;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i48;
                                            i42 = i49;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 32) != 0) {
                                            i15 &= -458753;
                                        }
                                        if ((i14 & 8192) != 0) {
                                            i34 &= -7169;
                                        }
                                        if ((i14 & 32768) != 0) {
                                            i34 &= -458753;
                                        }
                                        if ((i14 & 262144) != 0) {
                                            i34 &= -234881025;
                                        }
                                        if ((i14 & 524288) != 0) {
                                            i34 &= -1879048193;
                                        }
                                        function213 = function23;
                                        function214 = function24;
                                        z19 = z12;
                                        j1VarC = j1Var;
                                        z20 = z13;
                                        i40 = i10;
                                        jVar3 = jVar;
                                        j5VarY = j5Var;
                                        i42 = i34;
                                        i39 = i15;
                                        v4Var5 = v4Var2;
                                        function211 = function25;
                                        function212 = function26;
                                        m5Var3 = m5Var;
                                        k5Var4 = k5Var;
                                        i41 = i11;
                                        h0Var3 = h0VarA0;
                                        z22 = z14;
                                        z21 = z10;
                                        znVarG = znVar;
                                    }
                                    h0Var3.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1470183117, i39, i42, "androidx.compose.material.TextField (TextField.kt:534)");
                                    }
                                    if (jVar3 == null) {
                                        h0Var3.N(1852274984);
                                        Object objR0 = h0Var3.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0Var3.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0Var3.J();
                                    } else {
                                        h0Var3.N(198297487);
                                        h0Var3.J();
                                        jVar4 = jVar3;
                                    }
                                    h0Var3.N(198303233);
                                    long jT = v4Var5.t();
                                    if (jT == 16) {
                                        jT = znVarG.c(z21, h0Var3, ((i39 >> 9) & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue().M();
                                    }
                                    long j10 = jT;
                                    h0Var3.J();
                                    androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                    ko koVar = ko.f17959a;
                                    final androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                    androidx.compose.ui.g0 g0Var5 = g0Var2;
                                    final boolean z26 = z19;
                                    androidx.compose.ui.g0 g0VarB = ko.B(koVar, g0Var5, z21, z26, jVar5, znVarG, 0.0f, 0.0f, 48, null);
                                    xk.f19830b.getClass();
                                    androidx.compose.ui.text.v4 v4Var6 = v4Var5;
                                    androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(yo.l(g0VarB, z26, yk.a(xk.f19834f, h0Var3, 6)), koVar.w(), koVar.v());
                                    androidx.compose.ui.graphics.h2 value = znVarG.i(z26, h0Var3, (i42 & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue();
                                    final zn znVar3 = znVarG;
                                    final boolean z27 = z21;
                                    final boolean z28 = z20;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function211;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function212;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = function213;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = function214;
                                    final androidx.compose.ui.text.input.j1 j1Var3 = j1VarC;
                                    final androidx.compose.ui.graphics.j5 j5Var3 = j5VarY;
                                    int i50 = i42 << 12;
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    androidx.compose.foundation.text.b1.E(y0Var, function1, g0VarA, z21, z22, v4VarE0, m5Var3, k5Var4, z20, i40, i41, j1Var3, null, jVar5, new androidx.compose.ui.graphics.l5(value.M(), null), androidx.compose.runtime.internal.a0.e(1565379926, true, new Function3() { // from class: androidx.compose.material.dp
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object r(Object obj, Object obj2, Object obj3) {
                                            return jp.o(y0Var, z27, z28, j1Var3, jVar5, z26, function215, function216, function217, function218, j5Var3, znVar3, (Function2) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, h0Var3, 54), h0Var4, (i39 & 64638) | (3670016 & i50) | (29360128 & i50) | (234881024 & i50) | (i50 & androidx.media3.common.z.J), ((i42 >> 18) & 14) | n.c.f61245m | (i42 & org.objectweb.asm.w.Y1), 4096);
                                    h0Var2 = h0Var4;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    z18 = z20;
                                    j1Var2 = j1Var3;
                                    znVar2 = znVar3;
                                    v4Var3 = v4Var6;
                                    z15 = z21;
                                    z16 = z22;
                                    i35 = i40;
                                    i36 = i41;
                                    g0Var3 = g0Var5;
                                    function28 = function211;
                                    function29 = function212;
                                    function27 = function213;
                                    jVar2 = jVar3;
                                    j5Var2 = j5VarY;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var4;
                                    function210 = function214;
                                    z17 = z26;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    z15 = z10;
                                    function27 = function23;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    i35 = i10;
                                    i36 = i11;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    znVar2 = znVar;
                                    z16 = z14;
                                    v4Var3 = v4Var2;
                                    function28 = function25;
                                    function29 = function26;
                                    g0Var3 = g0Var2;
                                    function210 = function24;
                                    z17 = z12;
                                    k5Var2 = k5Var;
                                    z18 = z13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ep
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return jp.p(y0Var, function1, g0Var3, z15, z16, v4Var3, function28, function29, function27, function210, z17, j1Var2, m5Var2, k5Var2, z18, i35, i36, jVar2, j5Var2, znVar2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i31 = i46 | 24576;
                            if ((i13 & n.c.f61245m) == 0) {
                            }
                            i32 = i14 & 65536;
                            if (i32 != 0) {
                            }
                            i33 = i14 & 131072;
                            if (i33 != 0) {
                            }
                            if ((i13 & 100663296) == 0) {
                            }
                            if ((i13 & 805306368) == 0) {
                            }
                            i34 = i31;
                            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i13 & 3072) == 0) {
                        }
                        int i462 = i29;
                        i30 = i14 & 16384;
                        if (i30 != 0) {
                        }
                        if ((i13 & n.c.f61245m) == 0) {
                        }
                        i32 = i14 & 65536;
                        if (i32 != 0) {
                        }
                        i33 = i14 & 131072;
                        if (i33 != 0) {
                        }
                        if ((i13 & 100663296) == 0) {
                        }
                        if ((i13 & 805306368) == 0) {
                        }
                        i34 = i31;
                        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i22 = i21;
                    i23 = i14 & 1024;
                    if (i23 != 0) {
                    }
                    i26 = i14 & 2048;
                    if (i26 != 0) {
                    }
                    int i452 = i25;
                    i28 = i14 & 4096;
                    if (i28 != 0) {
                    }
                    if ((i13 & 3072) == 0) {
                    }
                    int i4622 = i29;
                    i30 = i14 & 16384;
                    if (i30 != 0) {
                    }
                    if ((i13 & n.c.f61245m) == 0) {
                    }
                    i32 = i14 & 65536;
                    if (i32 != 0) {
                    }
                    i33 = i14 & 131072;
                    if (i33 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    if ((i13 & 805306368) == 0) {
                    }
                    i34 = i31;
                    if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                if ((i12 & n.c.f61245m) != 0) {
                }
                i18 = i14 & 64;
                if (i18 == 0) {
                }
                i19 = i14 & 128;
                if (i19 == 0) {
                }
                i20 = i14 & 256;
                if (i20 == 0) {
                }
                i21 = i14 & 512;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i14 & 1024;
                if (i23 != 0) {
                }
                i26 = i14 & 2048;
                if (i26 != 0) {
                }
                int i4522 = i25;
                i28 = i14 & 4096;
                if (i28 != 0) {
                }
                if ((i13 & 3072) == 0) {
                }
                int i46222 = i29;
                i30 = i14 & 16384;
                if (i30 != 0) {
                }
                if ((i13 & n.c.f61245m) == 0) {
                }
                i32 = i14 & 65536;
                if (i32 != 0) {
                }
                i33 = i14 & 131072;
                if (i33 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                if ((i13 & 805306368) == 0) {
                }
                i34 = i31;
                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i17 = i14 & 16;
            if (i17 != 0) {
            }
            z14 = z11;
            if ((i12 & n.c.f61245m) != 0) {
            }
            i18 = i14 & 64;
            if (i18 == 0) {
            }
            i19 = i14 & 128;
            if (i19 == 0) {
            }
            i20 = i14 & 256;
            if (i20 == 0) {
            }
            i21 = i14 & 512;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i14 & 1024;
            if (i23 != 0) {
            }
            i26 = i14 & 2048;
            if (i26 != 0) {
            }
            int i45222 = i25;
            i28 = i14 & 4096;
            if (i28 != 0) {
            }
            if ((i13 & 3072) == 0) {
            }
            int i462222 = i29;
            i30 = i14 & 16384;
            if (i30 != 0) {
            }
            if ((i13 & n.c.f61245m) == 0) {
            }
            i32 = i14 & 65536;
            if (i32 != 0) {
            }
            i33 = i14 & 131072;
            if (i33 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            if ((i13 & 805306368) == 0) {
            }
            i34 = i31;
            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
        int i442 = 1024;
        if (i16 == 0) {
        }
        i17 = i14 & 16;
        if (i17 != 0) {
        }
        z14 = z11;
        if ((i12 & n.c.f61245m) != 0) {
        }
        i18 = i14 & 64;
        if (i18 == 0) {
        }
        i19 = i14 & 128;
        if (i19 == 0) {
        }
        i20 = i14 & 256;
        if (i20 == 0) {
        }
        i21 = i14 & 512;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i14 & 1024;
        if (i23 != 0) {
        }
        i26 = i14 & 2048;
        if (i26 != 0) {
        }
        int i452222 = i25;
        i28 = i14 & 4096;
        if (i28 != 0) {
        }
        if ((i13 & 3072) == 0) {
        }
        int i4622222 = i29;
        i30 = i14 & 16384;
        if (i30 != 0) {
        }
        if ((i13 & n.c.f61245m) == 0) {
        }
        i32 = i14 & 65536;
        if (i32 != 0) {
        }
        i33 = i14 & 131072;
        if (i33 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if ((i13 & 805306368) == 0) {
        }
        i34 = i31;
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    @androidx.compose.runtime.internal.k0(endOffset = 31506, key = 1181426320, startOffset = 30148)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final androidx.compose.ui.text.input.y0 y0Var, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z14;
        int i16;
        boolean z15;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function2 function25;
        int i18;
        Function2 function26;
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
        androidx.compose.runtime.h0 h0Var2;
        final Function2 function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i34;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final boolean z16;
        final boolean z17;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2 function28;
        final Function2 function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function210;
        final boolean z18;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z19;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.foundation.text.m5 m5VarA;
        int i35;
        androidx.compose.foundation.text.k5 k5Var3;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarY;
        zn znVarG;
        androidx.compose.foundation.text.k5 k5Var4;
        androidx.compose.ui.g0 g0Var4;
        boolean z20;
        boolean z21;
        androidx.compose.ui.text.v4 v4Var5;
        int i36;
        Function2 function211;
        Function2 function212;
        Function2 function213;
        Function2 function214;
        boolean z22;
        androidx.compose.ui.text.input.j1 j1Var3;
        androidx.compose.foundation.text.m5 m5Var3;
        boolean z23;
        int i37;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1181426320);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(y0Var) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i38 = i13 & 4;
        if (i38 != 0) {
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
                    z14 = z10;
                    i14 |= h0VarA0.P(z14) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        z15 = z11;
                        i14 |= h0VarA0.P(z15) ? 16384 : 8192;
                    }
                    if ((i11 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i14 |= ((i13 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i17 = i13 & 64;
                    if (i17 == 0) {
                        i14 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                    }
                    i18 = i13 & 128;
                    if (i18 == 0) {
                        i14 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
                        }
                    }
                    i19 = i13 & 256;
                    if (i19 == 0) {
                        i14 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i14 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i20 = i13 & 512;
                    if (i20 == 0) {
                        i14 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i22 = i13 & 1024;
                        if (i22 != 0) {
                            i24 = i12 | 6;
                            i23 = i22;
                        } else if ((i12 & 6) == 0) {
                            i23 = i22;
                            i24 = i12 | (h0VarA0.P(z12) ? 4 : 2);
                        } else {
                            i23 = i22;
                            i24 = i12;
                        }
                        i25 = i13 & 2048;
                        if (i25 != 0) {
                            i24 |= 48;
                            i26 = i25;
                        } else if ((i12 & 48) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.M(j1Var) ? 32 : 16;
                        } else {
                            i26 = i25;
                        }
                        int i39 = i24;
                        i27 = i13 & 4096;
                        if (i27 != 0) {
                            i28 = i39 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            i28 = i39;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i28 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                i28 |= ((i13 & 8192) == 0 && h0VarA0.M(k5Var)) ? 2048 : 1024;
                            }
                            int i40 = i28;
                            i29 = i13 & 16384;
                            if (i29 != 0) {
                                i30 = i40;
                                if ((i12 & 24576) == 0) {
                                    i30 |= h0VarA0.P(z13) ? 16384 : 8192;
                                }
                                i31 = i13 & 32768;
                                if (i31 != 0) {
                                    i30 |= n.c.f61245m;
                                } else if ((i12 & n.c.f61245m) == 0) {
                                    i30 |= h0VarA0.T(i10) ? 131072 : 65536;
                                }
                                i32 = i13 & 65536;
                                if (i32 != 0) {
                                    i30 |= 1572864;
                                } else if ((i12 & 1572864) == 0) {
                                    i30 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                                }
                                if ((i12 & 12582912) == 0) {
                                    i30 |= ((i13 & 131072) == 0 && h0VarA0.M(j5Var)) ? 8388608 : 4194304;
                                }
                                if ((i12 & 100663296) == 0) {
                                    i30 |= ((i13 & 262144) == 0 && h0VarA0.M(znVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i33 = i30;
                                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                                    h0VarA0.u0();
                                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i38 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z24 = i15 != 0 ? true : z14;
                                        boolean z25 = i16 != 0 ? false : z15;
                                        if ((i13 & 32) != 0) {
                                            i14 &= -458753;
                                            v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        int i41 = i14;
                                        Function2 function215 = i17 != 0 ? null : function25;
                                        Function2 function216 = i18 != 0 ? null : function26;
                                        Function2 function217 = i19 != 0 ? null : function23;
                                        Function2 function218 = i21 != 0 ? null : function24;
                                        boolean z26 = i23 != 0 ? false : z12;
                                        androidx.compose.ui.text.input.j1 j1VarC = i26 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i27 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            i35 = i33 & (-7169);
                                            k5Var3 = new androidx.compose.foundation.text.k5(null, null, null, null, null, null, 63, null);
                                        } else {
                                            i35 = i33;
                                            k5Var3 = k5Var;
                                        }
                                        boolean z27 = i29 != 0 ? false : z13;
                                        int i42 = i31 != 0 ? Integer.MAX_VALUE : i10;
                                        if (i32 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = androidx.compose.foundation.interaction.i.a();
                                                h0VarA0.h0(objR0);
                                            }
                                            jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                                        } else {
                                            jVar3 = jVar;
                                        }
                                        if ((i13 & 131072) != 0) {
                                            i35 &= -29360129;
                                            j5VarY = ko.f17959a.y(h0VarA0, 6);
                                        } else {
                                            j5VarY = j5Var;
                                        }
                                        int i43 = i35;
                                        h0Var2 = h0VarA0;
                                        if ((i13 & 262144) != 0) {
                                            k5Var4 = k5Var3;
                                            g0Var4 = g0Var5;
                                            z20 = z24;
                                            znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0Var2, 0, 0, 48, 2097151);
                                            i33 = i43 & (-234881025);
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i36 = i41;
                                            function211 = function215;
                                            function212 = function216;
                                            function213 = function217;
                                            function214 = function218;
                                            z22 = z26;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            z23 = z27;
                                            i37 = i42;
                                            jVar4 = jVar3;
                                            j5Var3 = j5VarY;
                                        } else {
                                            znVarG = znVar;
                                            k5Var4 = k5Var3;
                                            g0Var4 = g0Var5;
                                            z20 = z24;
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i36 = i41;
                                            function211 = function215;
                                            function212 = function216;
                                            function213 = function217;
                                            function214 = function218;
                                            z22 = z26;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            z23 = z27;
                                            i37 = i42;
                                            jVar4 = jVar3;
                                            j5Var3 = j5VarY;
                                            i33 = i43;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i13 & 32) != 0) {
                                            i14 &= -458753;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            i33 &= -7169;
                                        }
                                        if ((i13 & 131072) != 0) {
                                            i33 &= -29360129;
                                        }
                                        if ((i13 & 262144) != 0) {
                                            i33 &= -234881025;
                                        }
                                        function213 = function23;
                                        function214 = function24;
                                        m5Var3 = m5Var;
                                        k5Var4 = k5Var;
                                        z23 = z13;
                                        i37 = i10;
                                        jVar4 = jVar;
                                        j5Var3 = j5Var;
                                        znVarG = znVar;
                                        h0Var2 = h0VarA0;
                                        i36 = i14;
                                        v4Var5 = v4Var2;
                                        function211 = function25;
                                        function212 = function26;
                                        z22 = z12;
                                        z21 = z15;
                                        z20 = z14;
                                        g0Var4 = g0Var2;
                                        j1Var3 = j1Var;
                                    }
                                    h0Var2.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1181426320, i36, i33, "androidx.compose.material.TextField (TextField.kt:610)");
                                    }
                                    int i44 = i36 & 2147483646;
                                    int i45 = (i33 & 14) | 1572864 | (i33 & org.objectweb.asm.w.Y1) | (i33 & 896) | (i33 & 7168) | (57344 & i33) | (458752 & i33);
                                    int i46 = i33 << 3;
                                    k(y0Var, function1, g0Var4, z20, z21, v4Var5, function211, function212, function213, function214, z22, j1Var3, m5Var3, k5Var4, z23, i37, 1, jVar4, j5Var3, znVarG, h0Var2, i44, i45 | (29360128 & i46) | (234881024 & i46) | (i46 & androidx.media3.common.z.J), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z16 = z20;
                                    z17 = z21;
                                    v4Var3 = v4Var5;
                                    function28 = function211;
                                    function29 = function212;
                                    function27 = function213;
                                    function210 = function214;
                                    z18 = z22;
                                    j1Var2 = j1Var3;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var4;
                                    z19 = z23;
                                    i34 = i37;
                                    jVar2 = jVar4;
                                    j5Var2 = j5Var3;
                                    znVar2 = znVarG;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    function27 = function23;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    i34 = i10;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    znVar2 = znVar;
                                    z16 = z14;
                                    z17 = z15;
                                    v4Var3 = v4Var2;
                                    function28 = function25;
                                    function29 = function26;
                                    g0Var3 = g0Var2;
                                    function210 = function24;
                                    z18 = z12;
                                    k5Var2 = k5Var;
                                    z19 = z13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cp
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return jp.q(y0Var, function1, g0Var3, z16, z17, v4Var3, function28, function29, function27, function210, z18, j1Var2, m5Var2, k5Var2, z19, i34, jVar2, j5Var2, znVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i30 = i40 | 24576;
                            i31 = i13 & 32768;
                            if (i31 != 0) {
                            }
                            i32 = i13 & 65536;
                            if (i32 != 0) {
                            }
                            if ((i12 & 12582912) == 0) {
                            }
                            if ((i12 & 100663296) == 0) {
                            }
                            i33 = i30;
                            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i12 & 3072) == 0) {
                        }
                        int i402 = i28;
                        i29 = i13 & 16384;
                        if (i29 != 0) {
                        }
                        i31 = i13 & 32768;
                        if (i31 != 0) {
                        }
                        i32 = i13 & 65536;
                        if (i32 != 0) {
                        }
                        if ((i12 & 12582912) == 0) {
                        }
                        if ((i12 & 100663296) == 0) {
                        }
                        i33 = i30;
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 1024;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 != 0) {
                    }
                    int i392 = i24;
                    i27 = i13 & 4096;
                    if (i27 != 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    int i4022 = i28;
                    i29 = i13 & 16384;
                    if (i29 != 0) {
                    }
                    i31 = i13 & 32768;
                    if (i31 != 0) {
                    }
                    i32 = i13 & 65536;
                    if (i32 != 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if ((i12 & 100663296) == 0) {
                    }
                    i33 = i30;
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z15 = z11;
                if ((i11 & n.c.f61245m) != 0) {
                }
                i17 = i13 & 64;
                if (i17 == 0) {
                }
                i18 = i13 & 128;
                if (i18 == 0) {
                }
                i19 = i13 & 256;
                if (i19 == 0) {
                }
                i20 = i13 & 512;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 1024;
                if (i22 != 0) {
                }
                i25 = i13 & 2048;
                if (i25 != 0) {
                }
                int i3922 = i24;
                i27 = i13 & 4096;
                if (i27 != 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                int i40222 = i28;
                i29 = i13 & 16384;
                if (i29 != 0) {
                }
                i31 = i13 & 32768;
                if (i31 != 0) {
                }
                i32 = i13 & 65536;
                if (i32 != 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if ((i12 & 100663296) == 0) {
                }
                i33 = i30;
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z14 = z10;
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            z15 = z11;
            if ((i11 & n.c.f61245m) != 0) {
            }
            i17 = i13 & 64;
            if (i17 == 0) {
            }
            i18 = i13 & 128;
            if (i18 == 0) {
            }
            i19 = i13 & 256;
            if (i19 == 0) {
            }
            i20 = i13 & 512;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 1024;
            if (i22 != 0) {
            }
            i25 = i13 & 2048;
            if (i25 != 0) {
            }
            int i39222 = i24;
            i27 = i13 & 4096;
            if (i27 != 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            int i402222 = i28;
            i29 = i13 & 16384;
            if (i29 != 0) {
            }
            i31 = i13 & 32768;
            if (i31 != 0) {
            }
            i32 = i13 & 65536;
            if (i32 != 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if ((i12 & 100663296) == 0) {
            }
            i33 = i30;
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        z14 = z10;
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        z15 = z11;
        if ((i11 & n.c.f61245m) != 0) {
        }
        i17 = i13 & 64;
        if (i17 == 0) {
        }
        i18 = i13 & 128;
        if (i18 == 0) {
        }
        i19 = i13 & 256;
        if (i19 == 0) {
        }
        i20 = i13 & 512;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 1024;
        if (i22 != 0) {
        }
        i25 = i13 & 2048;
        if (i25 != 0) {
        }
        int i392222 = i24;
        i27 = i13 & 4096;
        if (i27 != 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        int i4022222 = i28;
        i29 = i13 & 16384;
        if (i29 != 0) {
        }
        i31 = i13 & 32768;
        if (i31 != 0) {
        }
        i32 = i13 & 65536;
        if (i32 != 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if ((i12 & 100663296) == 0) {
        }
        i33 = i30;
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011d  */
    @androidx.compose.runtime.internal.k0(endOffset = 20697, key = 179130848, startOffset = 17657)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        int i17;
        boolean z14;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i19;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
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
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i35;
        final int i36;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z17;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z18;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        boolean z19;
        androidx.compose.ui.text.input.j1 j1VarC;
        androidx.compose.foundation.text.m5 m5VarA;
        int i37;
        androidx.compose.foundation.text.k5 k5Var3;
        int i38;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarY;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.foundation.text.k5 k5Var4;
        zn znVarG;
        boolean z20;
        boolean z21;
        boolean z22;
        androidx.compose.ui.text.v4 v4Var5;
        int i39;
        androidx.compose.foundation.text.m5 m5Var3;
        int i40;
        int i41;
        int i42;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(179130848);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i43 = i14 & 4;
        if (i43 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            int i44 = 1024;
            if (i16 == 0) {
                i15 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    i15 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                i17 = i14 & 16;
                if (i17 != 0) {
                    i15 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z14 = z11;
                        i15 |= h0VarA0.P(z14) ? 16384 : 8192;
                    }
                    if ((i12 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i15 |= ((i14 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i18 = i14 & 64;
                    if (i18 == 0) {
                        i15 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i12 & 1572864) == 0) {
                            i15 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                    }
                    i19 = i14 & 128;
                    if (i19 == 0) {
                        i15 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i12 & 12582912) == 0) {
                            i15 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
                        }
                    }
                    i20 = i14 & 256;
                    if (i20 == 0) {
                        i15 |= 100663296;
                    } else if ((i12 & 100663296) == 0) {
                        i15 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i21 = i14 & 512;
                    if (i21 == 0) {
                        i15 |= 805306368;
                    } else {
                        if ((i12 & 805306368) == 0) {
                            i22 = i21;
                            i15 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i23 = i14 & 1024;
                        if (i23 != 0) {
                            i25 = i13 | 6;
                            i24 = i23;
                        } else if ((i13 & 6) == 0) {
                            i24 = i23;
                            i25 = i13 | (h0VarA0.P(z12) ? 4 : 2);
                        } else {
                            i24 = i23;
                            i25 = i13;
                        }
                        i26 = i14 & 2048;
                        if (i26 != 0) {
                            i25 |= 48;
                            i27 = i26;
                        } else if ((i13 & 48) == 0) {
                            i27 = i26;
                            i25 |= h0VarA0.M(j1Var) ? 32 : 16;
                        } else {
                            i27 = i26;
                        }
                        int i45 = i25;
                        i28 = i14 & 4096;
                        if (i28 != 0) {
                            i29 = i45 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            i29 = i45;
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i29 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            if ((i13 & 3072) == 0) {
                                if ((i14 & 8192) == 0 && h0VarA0.M(k5Var)) {
                                    i44 = 2048;
                                }
                                i29 |= i44;
                            }
                            int i46 = i29;
                            i30 = i14 & 16384;
                            if (i30 != 0) {
                                i31 = i46;
                                if ((i13 & 24576) == 0) {
                                    i31 |= h0VarA0.P(z13) ? 16384 : 8192;
                                }
                                if ((i13 & n.c.f61245m) == 0) {
                                    i31 |= ((i14 & 32768) == 0 && h0VarA0.T(i10)) ? 131072 : 65536;
                                }
                                i32 = i14 & 65536;
                                if (i32 != 0) {
                                    i31 |= 1572864;
                                } else if ((i13 & 1572864) == 0) {
                                    i31 |= h0VarA0.T(i11) ? 1048576 : 524288;
                                }
                                i33 = i14 & 131072;
                                if (i33 != 0) {
                                    i31 |= 12582912;
                                } else if ((i13 & 12582912) == 0) {
                                    i31 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                                }
                                if ((i13 & 100663296) == 0) {
                                    i31 |= ((i14 & 262144) == 0 && h0VarA0.M(j5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                if ((i13 & 805306368) == 0) {
                                    i31 |= ((i14 & 524288) == 0 && h0VarA0.M(znVar)) ? 536870912 : 268435456;
                                }
                                i34 = i31;
                                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i43 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z23 = i16 != 0 ? true : z10;
                                        boolean z24 = i17 != 0 ? false : z14;
                                        if ((i14 & 32) != 0) {
                                            i15 &= -458753;
                                            v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        int i47 = i15;
                                        function211 = i18 != 0 ? null : function25;
                                        function212 = i19 != 0 ? null : function26;
                                        function213 = i20 != 0 ? null : function23;
                                        function214 = i22 != 0 ? null : function24;
                                        z19 = i24 != 0 ? false : z12;
                                        j1VarC = i27 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i28 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if ((i14 & 8192) != 0) {
                                            i37 = i34 & (-7169);
                                            k5Var3 = new androidx.compose.foundation.text.k5(null, null, null, null, null, null, 63, null);
                                        } else {
                                            i37 = i34;
                                            k5Var3 = k5Var;
                                        }
                                        boolean z25 = i30 != 0 ? false : z13;
                                        if ((i14 & 32768) != 0) {
                                            i37 &= -458753;
                                            i38 = z25 ? 1 : Integer.MAX_VALUE;
                                        } else {
                                            i38 = i10;
                                        }
                                        int i48 = i32 != 0 ? 1 : i11;
                                        jVar3 = i33 != 0 ? null : jVar;
                                        if ((i14 & 262144) != 0) {
                                            i37 &= -234881025;
                                            j5VarY = ko.f17959a.y(h0VarA0, 6);
                                        } else {
                                            j5VarY = j5Var;
                                        }
                                        int i49 = i37;
                                        if ((i14 & 524288) != 0) {
                                            znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                            h0Var3 = h0VarA0;
                                            i42 = i49 & (-1879048193);
                                            k5Var4 = k5Var3;
                                            g0Var2 = g0Var4;
                                            z20 = z25;
                                            z21 = z23;
                                            z22 = z24;
                                            v4Var5 = v4Var4;
                                            i39 = i47;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i48;
                                        } else {
                                            h0Var3 = h0VarA0;
                                            k5Var4 = k5Var3;
                                            znVarG = znVar;
                                            g0Var2 = g0Var4;
                                            z20 = z25;
                                            z21 = z23;
                                            z22 = z24;
                                            v4Var5 = v4Var4;
                                            i39 = i47;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i48;
                                            i42 = i49;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 32) != 0) {
                                            i15 &= -458753;
                                        }
                                        if ((i14 & 8192) != 0) {
                                            i34 &= -7169;
                                        }
                                        if ((i14 & 32768) != 0) {
                                            i34 &= -458753;
                                        }
                                        if ((i14 & 262144) != 0) {
                                            i34 &= -234881025;
                                        }
                                        if ((i14 & 524288) != 0) {
                                            i34 &= -1879048193;
                                        }
                                        function213 = function23;
                                        function214 = function24;
                                        z19 = z12;
                                        j1VarC = j1Var;
                                        z20 = z13;
                                        i40 = i10;
                                        jVar3 = jVar;
                                        j5VarY = j5Var;
                                        i42 = i34;
                                        i39 = i15;
                                        v4Var5 = v4Var2;
                                        function211 = function25;
                                        function212 = function26;
                                        m5Var3 = m5Var;
                                        k5Var4 = k5Var;
                                        i41 = i11;
                                        h0Var3 = h0VarA0;
                                        z22 = z14;
                                        z21 = z10;
                                        znVarG = znVar;
                                    }
                                    h0Var3.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(179130848, i39, i42, "androidx.compose.material.TextField (TextField.kt:344)");
                                    }
                                    if (jVar3 == null) {
                                        h0Var3.N(2138724187);
                                        Object objR0 = h0Var3.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0Var3.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0Var3.J();
                                    } else {
                                        h0Var3.N(346085116);
                                        h0Var3.J();
                                        jVar4 = jVar3;
                                    }
                                    h0Var3.N(346090862);
                                    long jT = v4Var5.t();
                                    if (jT == 16) {
                                        jT = znVarG.c(z21, h0Var3, ((i39 >> 9) & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue().M();
                                    }
                                    long j10 = jT;
                                    h0Var3.J();
                                    androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                    ko koVar = ko.f17959a;
                                    final androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                    androidx.compose.ui.g0 g0Var5 = g0Var2;
                                    final boolean z26 = z19;
                                    androidx.compose.ui.g0 g0VarB = ko.B(koVar, g0Var5, z21, z26, jVar5, znVarG, 0.0f, 0.0f, 48, null);
                                    xk.f19830b.getClass();
                                    androidx.compose.ui.text.v4 v4Var6 = v4Var5;
                                    androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(yo.l(g0VarB, z26, yk.a(xk.f19834f, h0Var3, 6)), koVar.w(), koVar.v());
                                    androidx.compose.ui.graphics.h2 value = znVarG.i(z26, h0Var3, (i42 & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue();
                                    final zn znVar3 = znVarG;
                                    final boolean z27 = z21;
                                    final boolean z28 = z20;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function211;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function212;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = function213;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = function214;
                                    final androidx.compose.ui.text.input.j1 j1Var3 = j1VarC;
                                    final androidx.compose.ui.graphics.j5 j5Var3 = j5VarY;
                                    int i50 = i42 << 12;
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    androidx.compose.foundation.text.b1.G(str, function1, g0VarA, z21, z22, v4VarE0, m5Var3, k5Var4, z20, i40, i41, j1Var3, null, jVar5, new androidx.compose.ui.graphics.l5(value.M(), null), androidx.compose.runtime.internal.a0.e(-83351293, true, new Function3() { // from class: androidx.compose.material.ap
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object r(Object obj, Object obj2, Object obj3) {
                                            return jp.s(str, z27, z28, j1Var3, jVar5, z26, function215, function216, function217, function218, j5Var3, znVar3, (Function2) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, h0Var3, 54), h0Var4, (i39 & 64638) | (3670016 & i50) | (29360128 & i50) | (234881024 & i50) | (i50 & androidx.media3.common.z.J), ((i42 >> 18) & 14) | n.c.f61245m | (i42 & org.objectweb.asm.w.Y1), 4096);
                                    h0Var2 = h0Var4;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    z18 = z20;
                                    j1Var2 = j1Var3;
                                    znVar2 = znVar3;
                                    v4Var3 = v4Var6;
                                    z15 = z21;
                                    z16 = z22;
                                    i35 = i40;
                                    i36 = i41;
                                    g0Var3 = g0Var5;
                                    function28 = function211;
                                    function29 = function212;
                                    function27 = function213;
                                    jVar2 = jVar3;
                                    j5Var2 = j5VarY;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var4;
                                    function210 = function214;
                                    z17 = z26;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    z15 = z10;
                                    function27 = function23;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    i35 = i10;
                                    i36 = i11;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    znVar2 = znVar;
                                    z16 = z14;
                                    v4Var3 = v4Var2;
                                    function28 = function25;
                                    function29 = function26;
                                    g0Var3 = g0Var2;
                                    function210 = function24;
                                    z17 = z12;
                                    k5Var2 = k5Var;
                                    z18 = z13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.bp
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return jp.t(str, function1, g0Var3, z15, z16, v4Var3, function28, function29, function27, function210, z17, j1Var2, m5Var2, k5Var2, z18, i35, i36, jVar2, j5Var2, znVar2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i31 = i46 | 24576;
                            if ((i13 & n.c.f61245m) == 0) {
                            }
                            i32 = i14 & 65536;
                            if (i32 != 0) {
                            }
                            i33 = i14 & 131072;
                            if (i33 != 0) {
                            }
                            if ((i13 & 100663296) == 0) {
                            }
                            if ((i13 & 805306368) == 0) {
                            }
                            i34 = i31;
                            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i13 & 3072) == 0) {
                        }
                        int i462 = i29;
                        i30 = i14 & 16384;
                        if (i30 != 0) {
                        }
                        if ((i13 & n.c.f61245m) == 0) {
                        }
                        i32 = i14 & 65536;
                        if (i32 != 0) {
                        }
                        i33 = i14 & 131072;
                        if (i33 != 0) {
                        }
                        if ((i13 & 100663296) == 0) {
                        }
                        if ((i13 & 805306368) == 0) {
                        }
                        i34 = i31;
                        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i22 = i21;
                    i23 = i14 & 1024;
                    if (i23 != 0) {
                    }
                    i26 = i14 & 2048;
                    if (i26 != 0) {
                    }
                    int i452 = i25;
                    i28 = i14 & 4096;
                    if (i28 != 0) {
                    }
                    if ((i13 & 3072) == 0) {
                    }
                    int i4622 = i29;
                    i30 = i14 & 16384;
                    if (i30 != 0) {
                    }
                    if ((i13 & n.c.f61245m) == 0) {
                    }
                    i32 = i14 & 65536;
                    if (i32 != 0) {
                    }
                    i33 = i14 & 131072;
                    if (i33 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    if ((i13 & 805306368) == 0) {
                    }
                    i34 = i31;
                    if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                if ((i12 & n.c.f61245m) != 0) {
                }
                i18 = i14 & 64;
                if (i18 == 0) {
                }
                i19 = i14 & 128;
                if (i19 == 0) {
                }
                i20 = i14 & 256;
                if (i20 == 0) {
                }
                i21 = i14 & 512;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i14 & 1024;
                if (i23 != 0) {
                }
                i26 = i14 & 2048;
                if (i26 != 0) {
                }
                int i4522 = i25;
                i28 = i14 & 4096;
                if (i28 != 0) {
                }
                if ((i13 & 3072) == 0) {
                }
                int i46222 = i29;
                i30 = i14 & 16384;
                if (i30 != 0) {
                }
                if ((i13 & n.c.f61245m) == 0) {
                }
                i32 = i14 & 65536;
                if (i32 != 0) {
                }
                i33 = i14 & 131072;
                if (i33 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                if ((i13 & 805306368) == 0) {
                }
                i34 = i31;
                if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i17 = i14 & 16;
            if (i17 != 0) {
            }
            z14 = z11;
            if ((i12 & n.c.f61245m) != 0) {
            }
            i18 = i14 & 64;
            if (i18 == 0) {
            }
            i19 = i14 & 128;
            if (i19 == 0) {
            }
            i20 = i14 & 256;
            if (i20 == 0) {
            }
            i21 = i14 & 512;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i14 & 1024;
            if (i23 != 0) {
            }
            i26 = i14 & 2048;
            if (i26 != 0) {
            }
            int i45222 = i25;
            i28 = i14 & 4096;
            if (i28 != 0) {
            }
            if ((i13 & 3072) == 0) {
            }
            int i462222 = i29;
            i30 = i14 & 16384;
            if (i30 != 0) {
            }
            if ((i13 & n.c.f61245m) == 0) {
            }
            i32 = i14 & 65536;
            if (i32 != 0) {
            }
            i33 = i14 & 131072;
            if (i33 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            if ((i13 & 805306368) == 0) {
            }
            i34 = i31;
            if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
        int i442 = 1024;
        if (i16 == 0) {
        }
        i17 = i14 & 16;
        if (i17 != 0) {
        }
        z14 = z11;
        if ((i12 & n.c.f61245m) != 0) {
        }
        i18 = i14 & 64;
        if (i18 == 0) {
        }
        i19 = i14 & 128;
        if (i19 == 0) {
        }
        i20 = i14 & 256;
        if (i20 == 0) {
        }
        i21 = i14 & 512;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i14 & 1024;
        if (i23 != 0) {
        }
        i26 = i14 & 2048;
        if (i26 != 0) {
        }
        int i452222 = i25;
        i28 = i14 & 4096;
        if (i28 != 0) {
        }
        if ((i13 & 3072) == 0) {
        }
        int i4622222 = i29;
        i30 = i14 & 16384;
        if (i30 != 0) {
        }
        if ((i13 & n.c.f61245m) == 0) {
        }
        i32 = i14 & 65536;
        if (i32 != 0) {
        }
        i33 = i14 & 131072;
        if (i33 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if ((i13 & 805306368) == 0) {
        }
        i34 = i31;
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (306783379 & i34) == 306783378) ? false : true, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121  */
    @androidx.compose.runtime.internal.k0(endOffset = 22248, key = 378210749, startOffset = 20841)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final String str, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z14;
        int i16;
        boolean z15;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function2 function25;
        int i18;
        Function2 function26;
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
        androidx.compose.runtime.h0 h0Var2;
        final Function2 function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i34;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final boolean z16;
        final boolean z17;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2 function28;
        final Function2 function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function210;
        final boolean z18;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z19;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.foundation.text.m5 m5VarA;
        int i35;
        androidx.compose.foundation.text.k5 k5Var3;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarE;
        zn znVarG;
        androidx.compose.foundation.text.k5 k5Var4;
        androidx.compose.ui.g0 g0Var4;
        boolean z20;
        boolean z21;
        androidx.compose.ui.text.v4 v4Var5;
        int i36;
        Function2 function211;
        Function2 function212;
        Function2 function213;
        Function2 function214;
        boolean z22;
        androidx.compose.ui.text.input.j1 j1Var3;
        androidx.compose.foundation.text.m5 m5Var3;
        boolean z23;
        int i37;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(378210749);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(str) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i38 = i13 & 4;
        if (i38 != 0) {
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
                    z14 = z10;
                    i14 |= h0VarA0.P(z14) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        z15 = z11;
                        i14 |= h0VarA0.P(z15) ? 16384 : 8192;
                    }
                    if ((i11 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i14 |= ((i13 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i17 = i13 & 64;
                    if (i17 == 0) {
                        i14 |= 1572864;
                        function25 = function2;
                    } else {
                        function25 = function2;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                        }
                    }
                    i18 = i13 & 128;
                    if (i18 == 0) {
                        i14 |= 12582912;
                        function26 = function22;
                    } else {
                        function26 = function22;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
                        }
                    }
                    i19 = i13 & 256;
                    if (i19 == 0) {
                        i14 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i14 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i20 = i13 & 512;
                    if (i20 == 0) {
                        i14 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                        }
                        i22 = i13 & 1024;
                        if (i22 != 0) {
                            i24 = i12 | 6;
                            i23 = i22;
                        } else if ((i12 & 6) == 0) {
                            i23 = i22;
                            i24 = i12 | (h0VarA0.P(z12) ? 4 : 2);
                        } else {
                            i23 = i22;
                            i24 = i12;
                        }
                        i25 = i13 & 2048;
                        if (i25 != 0) {
                            i24 |= 48;
                            i26 = i25;
                        } else if ((i12 & 48) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.M(j1Var) ? 32 : 16;
                        } else {
                            i26 = i25;
                        }
                        int i39 = i24;
                        i27 = i13 & 4096;
                        if (i27 != 0) {
                            i28 = i39 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            i28 = i39;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i28 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            if ((i12 & 3072) == 0) {
                                i28 |= ((i13 & 8192) == 0 && h0VarA0.M(k5Var)) ? 2048 : 1024;
                            }
                            int i40 = i28;
                            i29 = i13 & 16384;
                            if (i29 != 0) {
                                i30 = i40;
                                if ((i12 & 24576) == 0) {
                                    i30 |= h0VarA0.P(z13) ? 16384 : 8192;
                                }
                                i31 = i13 & 32768;
                                if (i31 != 0) {
                                    i30 |= n.c.f61245m;
                                } else if ((i12 & n.c.f61245m) == 0) {
                                    i30 |= h0VarA0.T(i10) ? 131072 : 65536;
                                }
                                i32 = i13 & 65536;
                                if (i32 != 0) {
                                    i30 |= 1572864;
                                } else if ((i12 & 1572864) == 0) {
                                    i30 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                                }
                                if ((i12 & 12582912) == 0) {
                                    i30 |= ((i13 & 131072) == 0 && h0VarA0.M(j5Var)) ? 8388608 : 4194304;
                                }
                                if ((i12 & 100663296) == 0) {
                                    i30 |= ((i13 & 262144) == 0 && h0VarA0.M(znVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i33 = i30;
                                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                                    h0VarA0.u0();
                                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i38 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z24 = i15 != 0 ? true : z14;
                                        boolean z25 = i16 != 0 ? false : z15;
                                        if ((i13 & 32) != 0) {
                                            i14 &= -458753;
                                            v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        int i41 = i14;
                                        Function2 function215 = i17 != 0 ? null : function25;
                                        Function2 function216 = i18 != 0 ? null : function26;
                                        Function2 function217 = i19 != 0 ? null : function23;
                                        Function2 function218 = i21 != 0 ? null : function24;
                                        boolean z26 = i23 != 0 ? false : z12;
                                        androidx.compose.ui.text.input.j1 j1VarC = i26 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i27 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            i35 = i33 & (-7169);
                                            k5Var3 = new androidx.compose.foundation.text.k5(null, null, null, null, null, null, 63, null);
                                        } else {
                                            i35 = i33;
                                            k5Var3 = k5Var;
                                        }
                                        boolean z27 = i29 != 0 ? false : z13;
                                        int i42 = i31 != 0 ? Integer.MAX_VALUE : i10;
                                        if (i32 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = androidx.compose.foundation.interaction.i.a();
                                                h0VarA0.h0(objR0);
                                            }
                                            jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                                        } else {
                                            jVar3 = jVar;
                                        }
                                        if ((i13 & 131072) != 0) {
                                            i35 &= -29360129;
                                            j5VarE = androidx.compose.foundation.shape.e.e(sc.f19294a.b(h0VarA0, 6).e(), null, null, androidx.compose.foundation.shape.g.d(), androidx.compose.foundation.shape.g.d(), 3, null);
                                        } else {
                                            j5VarE = j5Var;
                                        }
                                        int i43 = i35;
                                        h0Var2 = h0VarA0;
                                        if ((i13 & 262144) != 0) {
                                            k5Var4 = k5Var3;
                                            g0Var4 = g0Var5;
                                            z20 = z24;
                                            znVarG = ko.f17959a.G(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0Var2, 0, 0, 48, 2097151);
                                            i33 = i43 & (-234881025);
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i36 = i41;
                                            function211 = function215;
                                            function212 = function216;
                                            function213 = function217;
                                            function214 = function218;
                                            z22 = z26;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            z23 = z27;
                                            i37 = i42;
                                            jVar4 = jVar3;
                                            j5Var3 = j5VarE;
                                        } else {
                                            znVarG = znVar;
                                            k5Var4 = k5Var3;
                                            g0Var4 = g0Var5;
                                            z20 = z24;
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i36 = i41;
                                            function211 = function215;
                                            function212 = function216;
                                            function213 = function217;
                                            function214 = function218;
                                            z22 = z26;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            z23 = z27;
                                            i37 = i42;
                                            jVar4 = jVar3;
                                            j5Var3 = j5VarE;
                                            i33 = i43;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i13 & 32) != 0) {
                                            i14 &= -458753;
                                        }
                                        if ((i13 & 8192) != 0) {
                                            i33 &= -7169;
                                        }
                                        if ((i13 & 131072) != 0) {
                                            i33 &= -29360129;
                                        }
                                        if ((i13 & 262144) != 0) {
                                            i33 &= -234881025;
                                        }
                                        function213 = function23;
                                        function214 = function24;
                                        m5Var3 = m5Var;
                                        k5Var4 = k5Var;
                                        z23 = z13;
                                        i37 = i10;
                                        jVar4 = jVar;
                                        j5Var3 = j5Var;
                                        znVarG = znVar;
                                        h0Var2 = h0VarA0;
                                        i36 = i14;
                                        v4Var5 = v4Var2;
                                        function211 = function25;
                                        function212 = function26;
                                        z22 = z12;
                                        z21 = z15;
                                        z20 = z14;
                                        g0Var4 = g0Var2;
                                        j1Var3 = j1Var;
                                    }
                                    h0Var2.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(378210749, i36, i33, "androidx.compose.material.TextField (TextField.kt:421)");
                                    }
                                    int i44 = i36 & 2147483646;
                                    int i45 = (i33 & 14) | 1572864 | (i33 & org.objectweb.asm.w.Y1) | (i33 & 896) | (i33 & 7168) | (57344 & i33) | (458752 & i33);
                                    int i46 = i33 << 3;
                                    m(str, function1, g0Var4, z20, z21, v4Var5, function211, function212, function213, function214, z22, j1Var3, m5Var3, k5Var4, z23, i37, 1, jVar4, j5Var3, znVarG, h0Var2, i44, i45 | (29360128 & i46) | (234881024 & i46) | (i46 & androidx.media3.common.z.J), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z16 = z20;
                                    z17 = z21;
                                    v4Var3 = v4Var5;
                                    function28 = function211;
                                    function29 = function212;
                                    function27 = function213;
                                    function210 = function214;
                                    z18 = z22;
                                    j1Var2 = j1Var3;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var4;
                                    z19 = z23;
                                    i34 = i37;
                                    jVar2 = jVar4;
                                    j5Var2 = j5Var3;
                                    znVar2 = znVarG;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    function27 = function23;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    i34 = i10;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    znVar2 = znVar;
                                    z16 = z14;
                                    z17 = z15;
                                    v4Var3 = v4Var2;
                                    function28 = function25;
                                    function29 = function26;
                                    g0Var3 = g0Var2;
                                    function210 = function24;
                                    z18 = z12;
                                    k5Var2 = k5Var;
                                    z19 = z13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.fp
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return jp.u(str, function1, g0Var3, z16, z17, v4Var3, function28, function29, function27, function210, z18, j1Var2, m5Var2, k5Var2, z19, i34, jVar2, j5Var2, znVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i30 = i40 | 24576;
                            i31 = i13 & 32768;
                            if (i31 != 0) {
                            }
                            i32 = i13 & 65536;
                            if (i32 != 0) {
                            }
                            if ((i12 & 12582912) == 0) {
                            }
                            if ((i12 & 100663296) == 0) {
                            }
                            i33 = i30;
                            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i12 & 3072) == 0) {
                        }
                        int i402 = i28;
                        i29 = i13 & 16384;
                        if (i29 != 0) {
                        }
                        i31 = i13 & 32768;
                        if (i31 != 0) {
                        }
                        i32 = i13 & 65536;
                        if (i32 != 0) {
                        }
                        if ((i12 & 12582912) == 0) {
                        }
                        if ((i12 & 100663296) == 0) {
                        }
                        i33 = i30;
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 1024;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 != 0) {
                    }
                    int i392 = i24;
                    i27 = i13 & 4096;
                    if (i27 != 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    int i4022 = i28;
                    i29 = i13 & 16384;
                    if (i29 != 0) {
                    }
                    i31 = i13 & 32768;
                    if (i31 != 0) {
                    }
                    i32 = i13 & 65536;
                    if (i32 != 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if ((i12 & 100663296) == 0) {
                    }
                    i33 = i30;
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z15 = z11;
                if ((i11 & n.c.f61245m) != 0) {
                }
                i17 = i13 & 64;
                if (i17 == 0) {
                }
                i18 = i13 & 128;
                if (i18 == 0) {
                }
                i19 = i13 & 256;
                if (i19 == 0) {
                }
                i20 = i13 & 512;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 1024;
                if (i22 != 0) {
                }
                i25 = i13 & 2048;
                if (i25 != 0) {
                }
                int i3922 = i24;
                i27 = i13 & 4096;
                if (i27 != 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                int i40222 = i28;
                i29 = i13 & 16384;
                if (i29 != 0) {
                }
                i31 = i13 & 32768;
                if (i31 != 0) {
                }
                i32 = i13 & 65536;
                if (i32 != 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if ((i12 & 100663296) == 0) {
                }
                i33 = i30;
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z14 = z10;
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            z15 = z11;
            if ((i11 & n.c.f61245m) != 0) {
            }
            i17 = i13 & 64;
            if (i17 == 0) {
            }
            i18 = i13 & 128;
            if (i18 == 0) {
            }
            i19 = i13 & 256;
            if (i19 == 0) {
            }
            i20 = i13 & 512;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 1024;
            if (i22 != 0) {
            }
            i25 = i13 & 2048;
            if (i25 != 0) {
            }
            int i39222 = i24;
            i27 = i13 & 4096;
            if (i27 != 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            int i402222 = i28;
            i29 = i13 & 16384;
            if (i29 != 0) {
            }
            i31 = i13 & 32768;
            if (i31 != 0) {
            }
            i32 = i13 & 65536;
            if (i32 != 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if ((i12 & 100663296) == 0) {
            }
            i33 = i30;
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        z14 = z10;
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        z15 = z11;
        if ((i11 & n.c.f61245m) != 0) {
        }
        i17 = i13 & 64;
        if (i17 == 0) {
        }
        i18 = i13 & 128;
        if (i18 == 0) {
        }
        i19 = i13 & 256;
        if (i19 == 0) {
        }
        i20 = i13 & 512;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 1024;
        if (i22 != 0) {
        }
        i25 = i13 & 2048;
        if (i25 != 0) {
        }
        int i392222 = i24;
        i27 = i13 & 4096;
        if (i27 != 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        int i4022222 = i28;
        i29 = i13 & 16384;
        if (i29 != 0) {
        }
        i31 = i13 & 32768;
        if (i31 != 0) {
        }
        i32 = i13 & 65536;
        if (i32 != 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if ((i12 & 100663296) == 0) {
        }
        i33 = i30;
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (38347923 & i33) == 38347922) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 29995, key = 1565379926, startOffset = 29203)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit o(androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2 function2, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar, Function2 function25, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.t0(function25) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1565379926, i11, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:566)");
            }
            ko.f17959a.r(y0Var.m(), function25, z10, z11, j1Var, jVar, z12, function2, function22, function23, function24, j5Var, znVar, null, h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 24576, 8192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        k(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        l(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        j(qVar, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, cVar, hVar, m5Var, fVar, pVar, m6Var, j5Var, znVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 20688, key = -83351293, startOffset = 19901)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit s(String str, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2 function2, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar, Function2 function25, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.t0(function25) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-83351293, i11, -1, "androidx.compose.material.TextField.<anonymous> (TextField.kt:376)");
            }
            ko.f17959a.r(str, function25, z10, z11, j1Var, jVar, z12, function2, function22, function23, function24, j5Var, znVar, null, h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 24576, 8192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        m(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        n(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 34211, key = -1595074580, startOffset = 31663)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void v(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final boolean z10, final float f10, @qd.l final androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1595074580);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function22) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function23) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function24) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.P(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.M(g8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1595074580, i11, -1, "androidx.compose.material.TextFieldLayout (TextField.kt:650)");
            }
            boolean z11 = ((3670016 & i11) == 1048576) | ((29360128 & i11) == 8388608) | ((234881024 & i11) == 67108864);
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new pp(z10, f10, g8Var);
                h0VarA0.h0(objR0);
            }
            pp ppVar = (pp) objR0;
            androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            androidx.compose.runtime.q9.o(h0VarA0, ppVar, aVar.f());
            androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar.c();
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            if (function23 != null) {
                h0VarA0.N(-1444611617);
                androidx.compose.ui.g0 g0VarH = ec.h(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Leading"));
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarH);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0VarA0, iJ2, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 12) & 14, function23, h0VarA0);
            } else {
                h0VarA0.N(-1444365601);
                h0VarA0.J();
            }
            if (function24 != null) {
                h0VarA0.N(-1444322883);
                androidx.compose.ui.g0 g0VarH2 = ec.h(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Trailing"));
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarH2);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = n.a(aVar, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    o.a(iJ3, h0VarA0, iJ3, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 15) & 14, function24, h0VarA0);
            } else {
                h0VarA0.N(-1444074945);
                h0VarA0.J();
            }
            float fO = androidx.compose.foundation.layout.d8.o(g8Var, xVar);
            float fN = androidx.compose.foundation.layout.d8.n(g8Var, xVar);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            if (function23 != null) {
                fO -= yo.n();
                float f11 = 0;
                if (fO < f11) {
                    fO = f11;
                }
            }
            float f12 = fO;
            if (function24 != null) {
                fN -= yo.n();
                float f13 = 0;
                if (fN < f13) {
                    fN = f13;
                }
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar2, f12, 0.0f, fN, 0.0f, 10, null);
            if (function3 != null) {
                h0VarA0.N(-1443222972);
                function3.r(androidx.compose.ui.layout.n0.b(aVar2, "Hint").w3(g0VarW), h0VarA0, Integer.valueOf((i11 >> 6) & org.objectweb.asm.w.Y1));
                h0VarA0.J();
            } else {
                h0VarA0.N(-1443135521);
                h0VarA0.J();
            }
            if (function22 != null) {
                h0VarA0.N(-1443101018);
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.ui.layout.n0.b(aVar2, "Label").w3(g0VarW);
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B4);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A3 = n.a(aVar, h0VarA0, f1VarK3, h0VarA0, z0VarU4);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                    o.a(iJ4, h0VarA0, iJ4, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 6) & 14, function22, h0VarA0);
            } else {
                h0VarA0.N(-1443015489);
                h0VarA0.J();
            }
            androidx.compose.ui.g0 g0VarW32 = androidx.compose.ui.layout.n0.b(aVar2, "TextField").w3(g0VarW);
            androidx.compose.ui.layout.f1 f1VarK4 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ5 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU5 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0VarA0, g0VarW32);
            Function0<androidx.compose.ui.node.g> function0B5 = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B5);
            } else {
                h0VarA0.v();
            }
            Function2 function2A4 = n.a(aVar, h0VarA0, f1VarK4, h0VarA0, z0VarU5);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ5))) {
                o.a(iJ5, h0VarA0, iJ5, function2A4);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN5, aVar.g());
            function2.invoke(h0VarA0, Integer.valueOf((i11 >> 3) & 14));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jp.w(g0Var, function2, function22, function3, function23, function24, z10, f10, g8Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function3 function3, Function2 function23, Function2 function24, boolean z10, float f10, androidx.compose.foundation.layout.g8 g8Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        v(g0Var, function2, function22, function3, function23, function24, z10, f10, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}