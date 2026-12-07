package androidx.compose.material;

import androidx.compose.foundation.text.input.p;
import androidx.compose.material.uf;
import androidx.compose.ui.e;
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

/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0087\u0002\u0010#\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0095\u0002\u00101\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b1\u00102\u001a\u0089\u0002\u00103\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b3\u00104\u001a\u0095\u0002\u00106\u001a\u00020\n2\u0006\u0010&\u001a\u0002052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b6\u00107\u001a\u0089\u0002\u00108\u001a\u00020\n2\u0006\u0010&\u001a\u0002052\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\n0'2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b8\u00109\u001aÃ\u0001\u0010D\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010:\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b2\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010'¢\u0006\u0002\b\u000b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0013\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0013\u0010<\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\n0'2\u0011\u0010A\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b2\u0006\u0010C\u001a\u00020BH\u0001¢\u0006\u0004\bD\u0010E\u001aW\u0010N\u001a\u00020.2\u0006\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020.2\u0006\u0010H\u001a\u00020.2\u0006\u0010I\u001a\u00020.2\u0006\u0010J\u001a\u00020.2\u0006\u0010>\u001a\u00020=2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bN\u0010O\u001aW\u0010U\u001a\u00020.2\u0006\u0010P\u001a\u00020.2\u0006\u0010Q\u001a\u00020.2\u0006\u0010R\u001a\u00020.2\u0006\u0010S\u001a\u00020.2\u0006\u0010T\u001a\u00020.2\u0006\u0010>\u001a\u00020=2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020=2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bU\u0010O\u001a\u0083\u0001\u0010b\u001a\u00020\n*\u00020V2\u0006\u0010W\u001a\u00020.2\u0006\u0010X\u001a\u00020.2\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010[\u001a\u0004\u0018\u00010Y2\u0006\u0010\\\u001a\u00020Y2\b\u0010]\u001a\u0004\u0018\u00010Y2\b\u0010^\u001a\u0004\u0018\u00010Y2\u0006\u0010_\u001a\u00020Y2\u0006\u0010>\u001a\u00020=2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010M\u001a\u00020=2\u0006\u0010a\u001a\u00020`2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bb\u0010c\u001a#\u0010e\u001a\u00020\u0002*\u00020\u00022\u0006\u0010d\u001a\u00020?2\u0006\u0010C\u001a\u00020BH\u0000¢\u0006\u0004\be\u0010f\"\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010D\"\u001a\u0010o\u001a\u00020j8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0014\u0010r\u001a\u00020%8\u0000X\u0080T¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006s"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/ui/text/v4;", "textStyle", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "label", "placeholder", "leadingIcon", "trailingIcon", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material/zn;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "o", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "", "value", "Lkotlin/Function1;", "onValueChange", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "s", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/text/input/y0;", "p", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "q", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Landroidx/compose/runtime/h0;III)V", "textField", "leading", "trailing", "", "animationProgress", "Lo0/n;", "onLabelMeasured", "border", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "F", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)V", "leadingPlaceableWidth", "trailingPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "Landroidx/compose/ui/unit/c;", "constraints", "density", "L", "(IIIIIFJFLandroidx/compose/foundation/layout/g8;)I", "leadingPlaceableHeight", "trailingPlaceableHeight", "textFieldPlaceableHeight", "labelPlaceableHeight", "placeholderPlaceableHeight", "K", "Landroidx/compose/ui/layout/t2$a;", "height", "width", "Landroidx/compose/ui/layout/t2;", "leadingPlaceable", "trailingPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "borderPlaceable", "Landroidx/compose/ui/unit/x;", "layoutDirection", "P", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;FZFLandroidx/compose/ui/unit/x;Landroidx/compose/foundation/layout/g8;)V", "labelSize", "N", "(Landroidx/compose/ui/g0;JLandroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "a", "OutlinedTextFieldInnerPadding", "Landroidx/compose/ui/unit/a0;", "b", "J", "M", "()J", "OutlinedTextFieldTopPadding", "c", "Ljava/lang/String;", "BorderId", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 12 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 15 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1200:1\n75#2:1201\n75#2:1210\n75#2:1218\n75#2:1227\n75#2:1234\n75#2:1241\n75#2:1250\n75#2:1257\n75#2:1270\n1047#3,6:1202\n1047#3,6:1211\n1047#3,6:1219\n1047#3,6:1228\n1047#3,6:1235\n1047#3,6:1242\n1047#3,6:1251\n1047#3,6:1258\n1047#3,6:1264\n646#4:1208\n635#4:1209\n646#4:1225\n635#4:1226\n646#4:1248\n635#4:1249\n1#5:1217\n79#6,6:1271\n86#6,3:1286\n89#6,2:1295\n79#6,6:1307\n86#6,3:1322\n89#6,2:1331\n93#6:1336\n79#6,6:1347\n86#6,3:1362\n89#6,2:1371\n93#6:1376\n79#6,6:1394\n86#6,3:1409\n89#6,2:1418\n93#6:1423\n79#6,6:1435\n86#6,3:1450\n89#6,2:1459\n93#6:1464\n93#6:1468\n347#7,9:1277\n356#7:1297\n347#7,9:1313\n356#7,3:1333\n347#7,9:1353\n356#7,3:1373\n347#7,9:1400\n356#7,3:1420\n347#7,9:1441\n356#7,3:1461\n357#7,2:1466\n4206#8,6:1289\n4206#8,6:1325\n4206#8,6:1365\n4206#8,6:1412\n4206#8,6:1453\n70#9:1298\n68#9,8:1299\n77#9:1337\n70#9:1338\n68#9,8:1339\n77#9:1377\n70#9:1384\n67#9,9:1385\n77#9:1424\n70#9:1425\n67#9,9:1426\n77#9:1465\n52#10:1378\n52#10:1381\n49#10:1469\n113#11:1379\n152#11:1380\n113#11:1382\n152#11:1383\n113#11:1497\n57#12:1470\n57#12:1473\n57#12:1476\n61#12:1479\n60#13:1471\n60#13:1474\n60#13:1477\n70#13:1480\n22#14:1472\n22#14:1475\n22#14:1478\n22#14:1481\n209#15:1482\n249#15,14:1483\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt\n*L\n164#1:1201\n186#1:1210\n325#1:1218\n347#1:1227\n422#1:1234\n532#1:1241\n554#1:1250\n629#1:1257\n696#1:1270\n181#1:1202,6\n197#1:1211,6\n342#1:1219,6\n358#1:1228,6\n433#1:1235,6\n549#1:1242,6\n565#1:1251,6\n640#1:1258,6\n688#1:1264,6\n183#1:1208\n183#1:1209\n344#1:1225\n344#1:1226\n551#1:1248\n551#1:1249\n697#1:1271,6\n697#1:1286,3\n697#1:1295,2\n708#1:1307,6\n708#1:1322,3\n708#1:1331,2\n708#1:1336\n716#1:1347,6\n716#1:1362,3\n716#1:1371,2\n716#1:1376\n745#1:1394,6\n745#1:1409,3\n745#1:1418,2\n745#1:1423\n753#1:1435,6\n753#1:1450,3\n753#1:1459,2\n753#1:1464\n697#1:1468\n697#1:1277,9\n697#1:1297\n708#1:1313,9\n708#1:1333,3\n716#1:1353,9\n716#1:1373,3\n745#1:1400,9\n745#1:1420,3\n753#1:1441,9\n753#1:1461,3\n697#1:1466,2\n697#1:1289,6\n708#1:1325,6\n716#1:1365,6\n745#1:1412,6\n753#1:1453,6\n708#1:1298\n708#1:1299,8\n708#1:1337\n716#1:1338\n716#1:1339,8\n716#1:1377\n745#1:1384\n745#1:1385,9\n745#1:1424\n753#1:1425\n753#1:1426,9\n753#1:1465\n730#1:1378\n736#1:1381\n1033#1:1469\n730#1:1379\n730#1:1380\n736#1:1382\n736#1:1383\n1189#1:1497\n1163#1:1470\n1170#1:1473\n1175#1:1476\n1178#1:1479\n1163#1:1471\n1170#1:1474\n1175#1:1477\n1178#1:1480\n1163#1:1472\n1170#1:1475\n1175#1:1478\n1178#1:1481\n1181#1:1482\n1181#1:1483,14\n*E\n"})
public final class uf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f19482c = "border";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19480a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f19481b = androidx.compose.ui.unit.b0.m(8);

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt$OutlinedTextField$3\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1200:1\n170#2,8:1201\n1#3:1209\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldKt$OutlinedTextField$3\n*L\n227#1:1201,8\n*E\n"})
    static final class a implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f19483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f19484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f19485c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f19486d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f19487e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f19488f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19489g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19490h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19491i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f19492j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f19493k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ zn f19494l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.q qVar, androidx.compose.foundation.text.input.p pVar, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, androidx.compose.ui.graphics.j5 j5Var, zn znVar) {
            this.f19483a = hVar;
            this.f19484b = qVar;
            this.f19485c = pVar;
            this.f19486d = z10;
            this.f19487e = jVar;
            this.f19488f = z11;
            this.f19489g = function2;
            this.f19490h = function22;
            this.f19491i = function23;
            this.f19492j = function24;
            this.f19493k = j5Var;
            this.f19494l = znVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.compose.runtime.internal.k0(endOffset = 13302, key = 413830957, startOffset = 13183)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public static final Unit d(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, zn znVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(413830957, i10, -1, "androidx.compose.material.OutlinedTextField.<no name provided>.Decoration.<anonymous> (OutlinedTextField.kt:247)");
                }
                ko.f17959a.i(z10, z11, jVar, znVar, j5Var, 0.0f, 0.0f, h0Var, 12582912, 96);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var.E();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(a aVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            aVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.internal.k0(endOffset = 13327, key = 1251830469, startOffset = 11881)
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            String string;
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22 = function2;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1251830469);
            if ((i10 & 6) == 0) {
                i11 = (h0VarA0.t0(function22) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1251830469, i11, -1, "androidx.compose.material.OutlinedTextField.<no name provided>.Decoration (OutlinedTextField.kt:219)");
                }
                if (this.f19483a == null) {
                    string = this.f19484b.q().toString();
                } else {
                    androidx.compose.foundation.text.input.q qVar = this.f19484b;
                    androidx.compose.foundation.text.input.k kVarD = qVar.D();
                    try {
                        qVar.e(kVarD);
                        qVar.l();
                        this.f19483a.a(kVarD);
                        string = kVarD.e().toString();
                    } catch (Throwable th) {
                        qVar.l();
                        throw th;
                    }
                }
                ko koVar = ko.f17959a;
                androidx.compose.ui.text.input.j1 j1VarC = androidx.compose.ui.text.input.j1.f36709a.c();
                boolean zG = Intrinsics.g(this.f19485c, p.c.f14630b);
                final boolean z10 = this.f19486d;
                final androidx.compose.foundation.interaction.j jVar = this.f19487e;
                final boolean z11 = this.f19488f;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f19489g;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f19490h;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f19491i;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f19492j;
                final androidx.compose.ui.graphics.j5 j5Var = this.f19493k;
                final zn znVar = this.f19494l;
                h0Var2 = h0VarA0;
                function22 = function2;
                koVar.l(string, function22, z10, zG, j1VarC, jVar, z11, function23, function24, function25, function26, j5Var, znVar, null, androidx.compose.runtime.internal.a0.e(413830957, true, new Function2() { // from class: androidx.compose.material.sf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return uf.a.d(z10, z11, jVar, znVar, j5Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0Var2, ((i11 << 3) & org.objectweb.asm.w.Y1) | 24576, 221184, 8192);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.tf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return uf.a.e(this.f19400a, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19495a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f19495a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        q(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        o(qVar, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, cVar, hVar, m5Var, fVar, pVar, m6Var, j5Var, znVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    private static final Unit C(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21649, key = -591103097, startOffset = 20622)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit D(String str, final boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, final androidx.compose.foundation.interaction.j jVar, final boolean z12, Function2 function2, Function2 function22, Function2 function23, Function2 function24, final androidx.compose.ui.graphics.j5 j5Var, final zn znVar, Function2 function25, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.t0(function25) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-591103097, i11, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:382)");
            }
            ko.f17959a.l(str, function25, z10, z11, j1Var, jVar, z12, function2, function22, function23, function24, j5Var, znVar, null, androidx.compose.runtime.internal.a0.e(-1118701585, true, new Function2() { // from class: androidx.compose.material.mf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uf.E(z10, z12, jVar, znVar, j5Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 221184, 8192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21616, key = -1118701585, startOffset = 21322)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit E(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, zn znVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1118701585, i10, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:397)");
            }
            ko.f17959a.i(z10, z11, jVar, znVar, j5Var, 0.0f, 0.0f, h0Var, 12582912, 96);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 36609, key = 36320288, startOffset = 33403)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void F(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final boolean z10, final float f10, @qd.l final Function1<? super o0.n, Unit> function1, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.l final androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(36320288);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function22) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.P(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= h0VarA0.R(f10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= h0VarA0.t0(function1) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((805306368 & i10) == 0) {
            i12 |= h0VarA0.t0(function25) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.M(g8Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(36320288, i12, i13, "androidx.compose.material.OutlinedTextFieldLayout (OutlinedTextField.kt:685)");
            }
            boolean z11 = ((i13 & 14) == 4) | ((3670016 & i12) == 1048576) | ((234881024 & i12) == 67108864) | ((29360128 & i12) == 8388608);
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new ag(function1, z10, f10, g8Var);
                h0VarA0.h0(objR0);
            }
            ag agVar = (ag) objR0;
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
            androidx.compose.runtime.q9.o(h0VarA0, agVar, aVar.f());
            androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar.c();
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            function25.invoke(h0VarA0, Integer.valueOf((i12 >> 27) & 14));
            if (function23 != null) {
                h0VarA0.N(1336978507);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 12) & 14, function23, h0VarA0);
            } else {
                h0VarA0.N(1337224523);
                h0VarA0.J();
            }
            if (function24 != null) {
                h0VarA0.N(1337267241);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 15) & 14, function24, h0VarA0);
            } else {
                h0VarA0.N(1337515179);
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
                h0VarA0.N(1338367152);
                function3.r(androidx.compose.ui.layout.n0.b(aVar2, "Hint").w3(g0VarW), h0VarA0, Integer.valueOf((i12 >> 3) & org.objectweb.asm.w.Y1));
                h0VarA0.J();
            } else {
                h0VarA0.N(1338454603);
                h0VarA0.J();
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.ui.layout.n0.b(aVar2, "TextField").w3(g0VarW);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar3.C(), true);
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
            function2.invoke(h0VarA0, Integer.valueOf((i12 >> 3) & 14));
            h0VarA0.y();
            if (function22 != null) {
                h0VarA0.N(1338685429);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar2, "Label");
                androidx.compose.ui.layout.f1 f1VarK4 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ5 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU5 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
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
                function26 = function22;
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i12 >> 9) & 14, function26, h0VarA0);
            } else {
                function26 = function22;
                h0VarA0.N(1338768075);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function26 = function22;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.rf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uf.G(g0Var, function2, function3, function26, function23, function24, z10, f10, function1, function25, g8Var, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(androidx.compose.ui.g0 g0Var, Function2 function2, Function3 function3, Function2 function22, Function2 function23, Function2 function24, boolean z10, float f10, Function1 function1, Function2 function25, androidx.compose.foundation.layout.g8 g8Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        F(g0Var, function2, function3, function22, function23, function24, z10, f10, function1, function25, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int K(int i10, int i11, int i12, int i13, int i14, float f10, long j10, float f11, androidx.compose.foundation.layout.g8 g8Var) {
        int iMax = Math.max(i12, Math.max(i14, androidx.compose.ui.util.f.s(i13, 0, f10)));
        float fD = g8Var.d() * f11;
        return androidx.compose.ui.unit.d.h(j10, Math.max(i10, Math.max(i11, MathKt.L0(androidx.compose.ui.util.f.r(fD, Math.max(fD, i13 / 2.0f), f10) + iMax + (g8Var.a() * f11)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int L(int i10, int i11, int i12, int i13, int i14, float f10, long j10, float f11, androidx.compose.foundation.layout.g8 g8Var) {
        int iMax = Math.max(i12, Math.max(androidx.compose.ui.util.f.s(i13, 0, f10), i14)) + i10 + i11;
        androidx.compose.ui.unit.x xVar = androidx.compose.ui.unit.x.Ltr;
        return androidx.compose.ui.unit.d.i(j10, Math.max(iMax, MathKt.L0((i13 + ((g8Var.c(xVar) + g8Var.b(xVar)) * f11)) * f10)));
    }

    public static final long M() {
        return f19481b;
    }

    @qd.l
    public static final androidx.compose.ui.g0 N(@qd.l androidx.compose.ui.g0 g0Var, final long j10, @qd.l final androidx.compose.foundation.layout.g8 g8Var) {
        return androidx.compose.ui.draw.q.d(g0Var, new Function1() { // from class: androidx.compose.material.ef
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return uf.O(j10, g8Var, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(long j10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat > 0.0f) {
            float fVa = cVar.va(f19480a);
            float fVa2 = cVar.va(g8Var.b(cVar.getLayoutDirection())) - fVa;
            float f10 = 2;
            float fIntBitsToFloat2 = (fVa * f10) + fIntBitsToFloat + fVa2;
            androidx.compose.ui.unit.x layoutDirection = cVar.getLayoutDirection();
            int[] iArr = b.f19495a;
            float fIntBitsToFloat3 = iArr[layoutDirection.ordinal()] == 1 ? Float.intBitsToFloat((int) (cVar.e() >> 32)) - fIntBitsToFloat2 : fVa2 < 0.0f ? 0.0f : fVa2;
            if (iArr[cVar.getLayoutDirection().ordinal()] == 1) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() >> 32)) - (fVa2 >= 0.0f ? fVa2 : 0.0f);
            }
            float f11 = fIntBitsToFloat2;
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (4294967295L & j10));
            float f12 = (-fIntBitsToFloat4) / f10;
            float f13 = fIntBitsToFloat4 / f10;
            androidx.compose.ui.graphics.g2.f32486b.getClass();
            int i10 = androidx.compose.ui.graphics.g2.f32487c;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().b(fIntBitsToFloat3, f12, f11, f13, i10);
                cVar.d6();
            } finally {
                androidx.compose.animation.f1.a(dVarJ5, jE);
            }
        } else {
            cVar.d6();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, float f10, boolean z10, float f11, androidx.compose.ui.unit.x xVar, androidx.compose.foundation.layout.g8 g8Var) {
        int iL0 = MathKt.L0(g8Var.d() * f11);
        int iL02 = MathKt.L0(androidx.compose.foundation.layout.d8.o(g8Var, xVar) * f11);
        float fN = yo.n() * f11;
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, 0, androidx.compose.ui.e.f31990a.q().a(t2Var.t1(), i10), 0.0f, 4, null);
        }
        if (t2Var2 != null) {
            t2.a.e0(aVar, t2Var2, i11 - t2Var2.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var2.t1(), i10), 0.0f, 4, null);
        }
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, MathKt.L0(t2Var == null ? 0.0f : (1 - f10) * (t2Var.w1() - fN)) + iL02, androidx.compose.ui.util.f.s(z10 ? androidx.compose.ui.e.f31990a.q().a(t2Var4.t1(), i10) : iL0, -(t2Var4.t1() / 2), f10), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var3, yo.r(t2Var), Math.max(z10 ? androidx.compose.ui.e.f31990a.q().a(t2Var3.t1(), i10) : iL0, yo.q(t2Var4) / 2), 0.0f, 4, null);
        if (t2Var5 != null) {
            if (z10) {
                iL0 = androidx.compose.ui.e.f31990a.q().a(t2Var5.t1(), i10);
            }
            t2.a.e0(aVar, t2Var5, yo.r(t2Var), Math.max(iL0, yo.q(t2Var4) / 2), 0.0f, 4, null);
        }
        androidx.compose.ui.unit.r.f37255b.getClass();
        t2.a.T(aVar, t2Var6, androidx.compose.ui.unit.r.f37256c, 0.0f, 2, null);
    }

    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static Unit e(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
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
    /* JADX WARN: Removed duplicated region for block: B:203:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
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
    @androidx.compose.runtime.internal.k0(endOffset = 13336, key = 1708163690, startOffset = 9143)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        int i15;
        boolean z13;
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
        final boolean z14;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.input.p pVar2;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final zn znVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z15;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z16;
        final androidx.compose.foundation.text.input.c cVar2;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.text.input.f fVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        androidx.compose.foundation.text.input.c cVar3;
        androidx.compose.foundation.text.input.h hVar3;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.input.p pVarA;
        boolean z17;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.ui.graphics.j5 j5VarX;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0Var3;
        zn znVarD;
        int i33;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.m6 m6Var3;
        zn znVar3;
        int i34;
        boolean z18;
        int i35;
        androidx.compose.foundation.text.input.f fVar3;
        boolean z19;
        androidx.compose.foundation.interaction.j jVar4;
        boolean z20;
        androidx.compose.foundation.text.input.f fVar4;
        androidx.compose.ui.g0 g0VarW;
        int i36;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1708163690);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i37 = i12 & 2;
        if (i37 != 0) {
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
                    i13 |= h0VarA0.P(z10) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        i13 |= h0VarA0.P(z13) ? 2048 : 1024;
                    }
                    int i38 = 8192;
                    if ((i10 & 24576) != 0) {
                        if ((i12 & 16) == 0) {
                            v4Var2 = v4Var;
                            if (h0VarA0.M(v4Var2)) {
                                i36 = 16384;
                            }
                            i13 |= i36;
                        } else {
                            v4Var2 = v4Var;
                        }
                        i36 = 8192;
                        i13 |= i36;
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
                    int i39 = 524288;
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
                            int i40 = i25;
                            i28 = i12 & 4096;
                            if (i28 == 0) {
                                i29 = i40 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i41 = i40;
                                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i41 |= h0VarA0.M(m5Var) ? 256 : 128;
                                }
                                i29 = i41;
                            }
                            i30 = i12 & 8192;
                            if (i30 == 0) {
                                i31 = i29 | 3072;
                            } else {
                                int i42 = i29;
                                if ((i11 & 3072) == 0) {
                                    i31 = i42 | (h0VarA0.M(fVar) ? 2048 : 1024);
                                } else {
                                    i31 = i42;
                                }
                            }
                            if ((i11 & 24576) == 0) {
                                if ((i12 & 16384) == 0 && h0VarA0.M(pVar)) {
                                    i38 = 16384;
                                }
                                i31 |= i38;
                            }
                            if ((i11 & n.c.f61245m) == 0) {
                                i31 |= ((i12 & 32768) == 0 && h0VarA0.M(m6Var)) ? 131072 : 65536;
                            }
                            if ((i11 & 1572864) == 0) {
                                if ((i12 & 65536) == 0 && h0VarA0.M(j5Var)) {
                                    i39 = 1048576;
                                }
                                i31 |= i39;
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
                                z14 = z10;
                                function27 = function23;
                                function28 = function24;
                                m5Var2 = m5Var;
                                pVar2 = pVar;
                                m6Var2 = m6Var;
                                j5Var2 = j5Var;
                                znVar2 = znVar;
                                jVar2 = jVar;
                                z15 = z13;
                                v4Var3 = v4Var2;
                                function29 = function25;
                                g0Var3 = g0Var2;
                                function210 = function26;
                                z16 = z12;
                                cVar2 = cVar;
                                hVar2 = hVar;
                                fVar2 = fVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z21 = i14 != 0 ? true : z10;
                                    boolean z22 = i15 != 0 ? false : z13;
                                    if ((i12 & 16) != 0) {
                                        i13 &= -57345;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i43 = i13;
                                    function211 = i16 != 0 ? null : function25;
                                    function212 = i17 != 0 ? null : function26;
                                    function213 = i18 != 0 ? null : function23;
                                    function214 = i20 != 0 ? null : function24;
                                    boolean z23 = i22 != 0 ? false : z12;
                                    cVar3 = i24 != 0 ? null : cVar;
                                    hVar3 = i27 != 0 ? null : hVar;
                                    if (i28 != 0) {
                                        androidx.compose.foundation.text.m5.f14781h.getClass();
                                        m5VarA = androidx.compose.foundation.text.m5.a();
                                    } else {
                                        m5VarA = m5Var;
                                    }
                                    androidx.compose.foundation.text.input.f fVar5 = i30 != 0 ? null : fVar;
                                    if ((i12 & 16384) != 0) {
                                        i31 &= -57345;
                                        pVarA = androidx.compose.foundation.text.input.p.f14624a.a();
                                    } else {
                                        pVarA = pVar;
                                    }
                                    if ((i12 & 32768) != 0) {
                                        z17 = true;
                                        m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                        i31 &= -458753;
                                    } else {
                                        z17 = true;
                                        m6VarF = m6Var;
                                    }
                                    if ((i12 & 65536) != 0) {
                                        i31 &= -3670017;
                                        j5VarX = ko.f17959a.x(h0VarA0, 6);
                                    } else {
                                        j5VarX = j5Var;
                                    }
                                    int i44 = i31;
                                    if ((i12 & 131072) != 0) {
                                        g0Var4 = g0Var5;
                                        znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                        h0Var3 = h0VarA0;
                                        i33 = i44 & (-29360129);
                                    } else {
                                        g0Var4 = g0Var5;
                                        h0Var3 = h0VarA0;
                                        znVarD = znVar;
                                        i33 = i44;
                                    }
                                    g0Var2 = g0Var4;
                                    if (i32 != 0) {
                                        m6Var3 = m6VarF;
                                        znVar3 = znVarD;
                                        i34 = i33;
                                        z18 = z21;
                                        z13 = z22;
                                        v4Var2 = v4Var4;
                                        i35 = i43;
                                        jVar3 = null;
                                    } else {
                                        jVar3 = jVar;
                                        m6Var3 = m6VarF;
                                        znVar3 = znVarD;
                                        i34 = i33;
                                        z18 = z21;
                                        z13 = z22;
                                        v4Var2 = v4Var4;
                                        i35 = i43;
                                    }
                                    fVar3 = fVar5;
                                    z19 = z23;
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
                                    z18 = z10;
                                    function213 = function23;
                                    function214 = function24;
                                    z19 = z12;
                                    cVar3 = cVar;
                                    hVar3 = hVar;
                                    m5VarA = m5Var;
                                    pVarA = pVar;
                                    m6Var3 = m6Var;
                                    j5VarX = j5Var;
                                    jVar3 = jVar;
                                    h0Var3 = h0VarA0;
                                    function211 = function25;
                                    function212 = function26;
                                    i34 = i31;
                                    fVar3 = fVar;
                                    i35 = i13;
                                    znVar3 = znVar;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1708163690, i35, i34, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:178)");
                                }
                                if (jVar3 == null) {
                                    h0Var3.N(1133009585);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    h0Var3.J();
                                } else {
                                    h0Var3.N(867832038);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var3.N(867837784);
                                long jT = v4Var2.t();
                                if (jT == 16) {
                                    jT = znVar3.c(z18, h0Var3, ((i35 >> 6) & 14) | ((i34 >> 18) & org.objectweb.asm.w.Y1)).getValue().M();
                                }
                                long j10 = jT;
                                h0Var3.J();
                                androidx.compose.ui.text.v4 v4VarE0 = v4Var2.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var3.f0(androidx.compose.ui.platform.o1.m());
                                if (function211 != null) {
                                    z20 = z18;
                                    h0Var3.N(1133480847);
                                    g0.a aVar = androidx.compose.ui.g0.O;
                                    Object objR02 = h0Var3.r0();
                                    fVar4 = fVar3;
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new kf();
                                        h0Var3.h0(objR02);
                                    }
                                    g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR02), 0.0f, eVar.H(f19481b), 0.0f, 0.0f, 13, null);
                                    h0Var3.J();
                                } else {
                                    z20 = z18;
                                    fVar4 = fVar3;
                                    h0Var3.N(1133866208);
                                    h0Var3.J();
                                    g0VarW = androidx.compose.ui.g0.O;
                                }
                                androidx.compose.ui.g0 g0VarW3 = g0Var2.w3(g0VarW);
                                xk.f19830b.getClass();
                                androidx.compose.ui.g0 g0VarL = yo.l(g0VarW3, z19, yk.a(xk.f19834f, h0Var3, 6));
                                ko koVar = ko.f17959a;
                                boolean z24 = z19;
                                zn znVar4 = znVar3;
                                boolean z25 = z20;
                                int i45 = i34 << 12;
                                androidx.compose.foundation.text.input.f fVar6 = fVar4;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.foundation.m6 m6Var4 = m6Var3;
                                androidx.compose.foundation.text.b1.C(qVar, androidx.compose.foundation.layout.u9.a(g0VarL, koVar.w(), koVar.v()), z25, z13, cVar3, v4VarE0, m5VarA, fVar6, pVarA, null, jVar4, new androidx.compose.ui.graphics.l5(znVar3.i(z19, h0Var3, ((i35 >> 27) & 14) | ((i34 >> 18) & org.objectweb.asm.w.Y1)).getValue().M(), null), hVar3, new a(hVar3, qVar, pVarA, z20, jVar4, z24, function211, function212, function213, function214, j5VarX, znVar4), m6Var4, h0Var4, (i35 & 8078) | (57344 & i45) | (3670016 & i45) | (29360128 & i45) | (i45 & 234881024), ((i34 << 3) & 896) | ((i34 >> 3) & 57344), 512);
                                h0Var2 = h0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                m6Var2 = m6Var4;
                                fVar2 = fVar6;
                                znVar2 = znVar4;
                                z15 = z13;
                                jVar2 = jVar3;
                                v4Var3 = v4Var2;
                                g0Var3 = g0Var2;
                                z14 = z25;
                                function29 = function211;
                                function210 = function212;
                                function27 = function213;
                                function28 = function214;
                                z16 = z24;
                                cVar2 = cVar3;
                                hVar2 = hVar3;
                                m5Var2 = m5VarA;
                                pVar2 = pVarA;
                                j5Var2 = j5VarX;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.lf
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return uf.B(qVar, g0Var3, z14, z15, v4Var3, function29, function210, function27, function28, z16, cVar2, hVar2, m5Var2, fVar2, pVar2, m6Var2, j5Var2, znVar2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
                        int i402 = i25;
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
                    int i4022 = i25;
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
                z13 = z11;
                int i382 = 8192;
                if ((i10 & 24576) != 0) {
                }
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                int i392 = 524288;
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
                int i40222 = i25;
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
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            z13 = z11;
            int i3822 = 8192;
            if ((i10 & 24576) != 0) {
            }
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            int i3922 = 524288;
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
            int i402222 = i25;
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
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        z13 = z11;
        int i38222 = 8192;
        if ((i10 & 24576) != 0) {
        }
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        int i39222 = 524288;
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
        int i4022222 = i25;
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
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:332:? A[RETURN, SYNTHETIC] */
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
    @androidx.compose.runtime.internal.k0(endOffset = 31604, key = -365650761, startOffset = 27779)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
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
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        androidx.compose.foundation.text.m5 m5VarA;
        int i37;
        androidx.compose.foundation.text.k5 k5Var3;
        int i38;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarX;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.foundation.text.k5 k5Var4;
        zn znVarD;
        boolean z19;
        boolean z20;
        boolean z21;
        androidx.compose.ui.text.v4 v4Var5;
        int i39;
        boolean z22;
        androidx.compose.ui.text.input.j1 j1Var3;
        androidx.compose.foundation.text.m5 m5Var3;
        int i40;
        int i41;
        int i42;
        boolean z23;
        androidx.compose.foundation.interaction.j jVar4;
        int i43;
        androidx.compose.ui.text.v4 v4Var6;
        androidx.compose.ui.text.v4 v4Var7;
        androidx.compose.ui.g0 g0VarW;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-365650761);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(y0Var) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i44 = i14 & 4;
        if (i44 != 0) {
            i15 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i16 = i14 & 8;
            int i45 = 1024;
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
                        int i46 = i25;
                        i28 = i14 & 4096;
                        if (i28 != 0) {
                            i29 = i46 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            i29 = i46;
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i29 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            if ((i13 & 3072) == 0) {
                                if ((i14 & 8192) == 0 && h0VarA0.M(k5Var)) {
                                    i45 = 2048;
                                }
                                i29 |= i45;
                            }
                            int i47 = i29;
                            i30 = i14 & 16384;
                            if (i30 != 0) {
                                i31 = i47;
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
                                        g0Var4 = i44 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z24 = i16 != 0 ? true : z10;
                                        boolean z25 = i17 != 0 ? false : z14;
                                        if ((i14 & 32) != 0) {
                                            i15 &= -458753;
                                            v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        int i48 = i15;
                                        function211 = i18 != 0 ? null : function25;
                                        function212 = i19 != 0 ? null : function26;
                                        function213 = i20 != 0 ? null : function23;
                                        function214 = i22 != 0 ? null : function24;
                                        boolean z26 = i24 != 0 ? false : z12;
                                        androidx.compose.ui.text.input.j1 j1VarC = i27 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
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
                                        boolean z27 = i30 != 0 ? false : z13;
                                        if ((i14 & 32768) != 0) {
                                            i37 &= -458753;
                                            i38 = z27 ? 1 : Integer.MAX_VALUE;
                                        } else {
                                            i38 = i10;
                                        }
                                        int i49 = i32 != 0 ? 1 : i11;
                                        jVar3 = i33 != 0 ? null : jVar;
                                        if ((i14 & 262144) != 0) {
                                            i37 &= -234881025;
                                            j5VarX = ko.f17959a.x(h0VarA0, 6);
                                        } else {
                                            j5VarX = j5Var;
                                        }
                                        int i50 = i37;
                                        if ((i14 & 524288) != 0) {
                                            h0Var3 = h0VarA0;
                                            k5Var4 = k5Var3;
                                            z19 = z27;
                                            i42 = i50 & (-1879048193);
                                            z20 = z24;
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i39 = i48;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i49;
                                            znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                            z22 = z26;
                                        } else {
                                            h0Var3 = h0VarA0;
                                            k5Var4 = k5Var3;
                                            znVarD = znVar;
                                            z19 = z27;
                                            z20 = z24;
                                            z21 = z25;
                                            v4Var5 = v4Var4;
                                            i39 = i48;
                                            z22 = z26;
                                            j1Var3 = j1VarC;
                                            m5Var3 = m5VarA;
                                            i40 = i38;
                                            i41 = i49;
                                            i42 = i50;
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
                                        z19 = z13;
                                        i40 = i10;
                                        jVar3 = jVar;
                                        j5VarX = j5Var;
                                        znVarD = znVar;
                                        i42 = i34;
                                        h0Var3 = h0VarA0;
                                        i39 = i15;
                                        v4Var5 = v4Var2;
                                        function211 = function25;
                                        function212 = function26;
                                        g0Var4 = g0Var2;
                                        z22 = z12;
                                        j1Var3 = j1Var;
                                        m5Var3 = m5Var;
                                        k5Var4 = k5Var;
                                        i41 = i11;
                                        z21 = z14;
                                        z20 = z10;
                                    }
                                    h0Var3.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        z23 = z21;
                                        androidx.compose.runtime.j0.Q(-365650761, i39, i42, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:546)");
                                    } else {
                                        z23 = z21;
                                    }
                                    if (jVar3 == null) {
                                        h0Var3.N(-1063705564);
                                        Object objR0 = h0Var3.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0Var3.h0(objR0);
                                        }
                                        h0Var3.J();
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        h0Var3.N(796970259);
                                        h0Var3.J();
                                        jVar4 = jVar3;
                                    }
                                    h0Var3.N(796976005);
                                    long jT = v4Var5.t();
                                    if (jT == 16) {
                                        jT = znVarD.c(z20, h0Var3, ((i39 >> 9) & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue().M();
                                    }
                                    long j10 = jT;
                                    h0Var3.J();
                                    androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                    androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var3.f0(androidx.compose.ui.platform.o1.m());
                                    if (function211 != null) {
                                        i43 = i39;
                                        h0Var3.N(-1063234302);
                                        g0.a aVar = androidx.compose.ui.g0.O;
                                        v4Var6 = v4VarE0;
                                        Object objR02 = h0Var3.r0();
                                        v4Var7 = v4Var5;
                                        if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = new gf();
                                            h0Var3.h0(objR02);
                                        }
                                        g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR02), 0.0f, eVar.H(f19481b), 0.0f, 0.0f, 13, null);
                                        h0Var3.J();
                                    } else {
                                        i43 = i39;
                                        v4Var6 = v4VarE0;
                                        v4Var7 = v4Var5;
                                        h0Var3.N(-1062848941);
                                        h0Var3.J();
                                        g0VarW = androidx.compose.ui.g0.O;
                                    }
                                    androidx.compose.ui.g0 g0VarW3 = g0Var4.w3(g0VarW);
                                    xk.f19830b.getClass();
                                    androidx.compose.ui.g0 g0VarL = yo.l(g0VarW3, z22, yk.a(xk.f19834f, h0Var3, 6));
                                    ko koVar = ko.f17959a;
                                    androidx.compose.ui.g0 g0Var5 = g0Var4;
                                    final boolean z28 = z22;
                                    final zn znVar3 = znVarD;
                                    final boolean z29 = z20;
                                    final boolean z30 = z19;
                                    final androidx.compose.ui.text.input.j1 j1Var4 = j1Var3;
                                    final androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function211;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function212;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = function213;
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = function214;
                                    final androidx.compose.ui.graphics.j5 j5Var3 = j5VarX;
                                    int i51 = i42 << 12;
                                    boolean z31 = z23;
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    androidx.compose.foundation.text.b1.E(y0Var, function1, androidx.compose.foundation.layout.u9.a(g0VarL, koVar.w(), koVar.v()), z20, z31, v4Var6, m5Var3, k5Var4, z19, i40, i41, j1Var3, null, jVar4, new androidx.compose.ui.graphics.l5(znVarD.i(z22, h0Var3, (i42 & 14) | ((i42 >> 24) & org.objectweb.asm.w.Y1)).getValue().M(), null), androidx.compose.runtime.internal.a0.e(-1881867558, true, new Function3() { // from class: androidx.compose.material.hf
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object r(Object obj, Object obj2, Object obj3) {
                                            return uf.w(y0Var, z29, z30, j1Var4, jVar5, z28, function215, function216, function217, function218, j5Var3, znVar3, (Function2) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }, h0Var3, 54), h0Var4, (i43 & 64638) | (3670016 & i51) | (29360128 & i51) | (234881024 & i51) | (i51 & androidx.media3.common.z.J), ((i42 >> 18) & 14) | n.c.f61245m | (i42 & org.objectweb.asm.w.Y1), 4096);
                                    h0Var2 = h0Var4;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    androidx.compose.ui.text.input.j1 j1Var5 = j1Var3;
                                    z18 = z19;
                                    j1Var2 = j1Var5;
                                    v4Var3 = v4Var7;
                                    znVar2 = znVar3;
                                    z15 = z20;
                                    z16 = z31;
                                    i35 = i40;
                                    i36 = i41;
                                    g0Var3 = g0Var5;
                                    function28 = function211;
                                    function29 = function212;
                                    function27 = function213;
                                    jVar2 = jVar3;
                                    j5Var2 = j5VarX;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var4;
                                    function210 = function214;
                                    z17 = z28;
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
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.if
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return uf.y(y0Var, function1, g0Var3, z15, z16, v4Var3, function28, function29, function27, function210, z17, j1Var2, m5Var2, k5Var2, z18, i35, i36, jVar2, j5Var2, znVar2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i31 = i47 | 24576;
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
                        int i472 = i29;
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
                    int i462 = i25;
                    i28 = i14 & 4096;
                    if (i28 != 0) {
                    }
                    if ((i13 & 3072) == 0) {
                    }
                    int i4722 = i29;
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
                int i4622 = i25;
                i28 = i14 & 4096;
                if (i28 != 0) {
                }
                if ((i13 & 3072) == 0) {
                }
                int i47222 = i29;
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
            int i46222 = i25;
            i28 = i14 & 4096;
            if (i28 != 0) {
            }
            if ((i13 & 3072) == 0) {
            }
            int i472222 = i29;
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
        int i452 = 1024;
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
        int i462222 = i25;
        i28 = i14 & 4096;
        if (i28 != 0) {
        }
        if ((i13 & 3072) == 0) {
        }
        int i4722222 = i29;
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
    @androidx.compose.runtime.internal.k0(endOffset = 33138, key = 1710103060, startOffset = 31748)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final androidx.compose.ui.text.input.y0 y0Var, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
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
        androidx.compose.ui.graphics.j5 j5VarX;
        zn znVarD;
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
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1710103060);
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
                                            j5VarX = ko.f17959a.x(h0VarA0, 6);
                                        } else {
                                            j5VarX = j5Var;
                                        }
                                        int i43 = i35;
                                        h0Var2 = h0VarA0;
                                        if ((i13 & 262144) != 0) {
                                            k5Var4 = k5Var3;
                                            g0Var4 = g0Var5;
                                            z20 = z24;
                                            znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0Var2, 0, 0, 48, 2097151);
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
                                            j5Var3 = j5VarX;
                                        } else {
                                            znVarD = znVar;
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
                                            j5Var3 = j5VarX;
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
                                        znVarD = znVar;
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
                                        androidx.compose.runtime.j0.Q(1710103060, i36, i33, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:642)");
                                    }
                                    int i44 = i36 & 2147483646;
                                    int i45 = (i33 & 14) | 1572864 | (i33 & org.objectweb.asm.w.Y1) | (i33 & 896) | (i33 & 7168) | (57344 & i33) | (458752 & i33);
                                    int i46 = i33 << 3;
                                    p(y0Var, function1, g0Var4, z20, z21, v4Var5, function211, function212, function213, function214, z22, j1Var3, m5Var3, k5Var4, z23, i37, 1, jVar4, j5Var3, znVarD, h0Var2, i44, i45 | (29360128 & i46) | (234881024 & i46) | (i46 & androidx.media3.common.z.J), 0);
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
                                    znVar2 = znVarD;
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
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ff
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return uf.A(y0Var, function1, g0Var3, z16, z17, v4Var3, function28, function29, function27, function210, z18, j1Var2, m5Var2, k5Var2, z19, i34, jVar2, j5Var2, znVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:327:? A[RETURN, SYNTHETIC] */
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
    @androidx.compose.runtime.internal.k0(endOffset = 21658, key = 801000036, startOffset = 17848)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m zn znVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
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
        int i35;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i36;
        final int i37;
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
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.k5 k5VarA;
        int i38;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarX;
        int i39;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0Var3;
        zn znVarD;
        boolean z19;
        boolean z20;
        boolean z21;
        androidx.compose.ui.text.v4 v4Var5;
        int i40;
        boolean z22;
        androidx.compose.ui.text.input.j1 j1Var3;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.k5 k5Var3;
        int i41;
        int i42;
        int i43;
        androidx.compose.ui.g0 g0Var5;
        boolean z23;
        androidx.compose.foundation.interaction.j jVar4;
        int i44;
        int i45;
        androidx.compose.ui.text.v4 v4Var6;
        androidx.compose.ui.g0 g0VarW;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(801000036);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i46 = i14 & 4;
        if (i46 != 0) {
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
                        int i47 = i25;
                        i28 = i14 & 4096;
                        if (i28 != 0) {
                            i29 = i47 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i48 = i47;
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i48 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            i29 = i48;
                        }
                        i30 = i14 & 8192;
                        if (i30 != 0) {
                            i31 = i29 | 3072;
                        } else {
                            int i49 = i29;
                            if ((i13 & 3072) == 0) {
                                i31 = i49 | (h0VarA0.M(k5Var) ? 2048 : 1024);
                            } else {
                                i31 = i49;
                            }
                        }
                        i32 = i14 & 16384;
                        if (i32 == 0) {
                            i33 = i31;
                            if ((i13 & 24576) == 0) {
                                i33 |= h0VarA0.P(z13) ? 16384 : 8192;
                            }
                            if ((i13 & n.c.f61245m) == 0) {
                                i33 |= ((i14 & 32768) == 0 && h0VarA0.T(i10)) ? 131072 : 65536;
                            }
                            i34 = i14 & 65536;
                            if (i34 == 0) {
                                i33 |= 1572864;
                            } else if ((i13 & 1572864) == 0) {
                                i33 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i35 = i14 & 131072;
                            if (i35 == 0) {
                                i33 |= 12582912;
                            } else if ((i13 & 12582912) == 0) {
                                i33 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                            }
                            if ((i13 & 100663296) == 0) {
                                i33 |= ((i14 & 262144) == 0 && h0VarA0.M(j5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i13 & 805306368) == 0) {
                                i33 |= ((i14 & 524288) == 0 && h0VarA0.M(znVar)) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                z15 = z10;
                                function27 = function23;
                                j1Var2 = j1Var;
                                m5Var2 = m5Var;
                                i36 = i10;
                                i37 = i11;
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
                            } else {
                                h0VarA0.u0();
                                if ((i12 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var6 = i46 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z24 = i16 != 0 ? true : z10;
                                    boolean z25 = i17 != 0 ? false : z14;
                                    if ((i14 & 32) != 0) {
                                        i15 &= -458753;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i50 = i15;
                                    function211 = i18 != 0 ? null : function25;
                                    function212 = i19 != 0 ? null : function26;
                                    function213 = i20 != 0 ? null : function23;
                                    function214 = i22 != 0 ? null : function24;
                                    boolean z26 = i24 != 0 ? false : z12;
                                    androidx.compose.ui.text.input.j1 j1VarC = i27 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                    if (i28 != 0) {
                                        androidx.compose.foundation.text.m5.f14781h.getClass();
                                        m5VarA = androidx.compose.foundation.text.m5.a();
                                    } else {
                                        m5VarA = m5Var;
                                    }
                                    if (i30 != 0) {
                                        androidx.compose.foundation.text.k5.f14699g.getClass();
                                        k5VarA = androidx.compose.foundation.text.k5.a();
                                    } else {
                                        k5VarA = k5Var;
                                    }
                                    boolean z27 = i32 != 0 ? false : z13;
                                    if ((i14 & 32768) != 0) {
                                        i33 &= -458753;
                                        i38 = z27 ? 1 : Integer.MAX_VALUE;
                                    } else {
                                        i38 = i10;
                                    }
                                    int i51 = i34 != 0 ? 1 : i11;
                                    jVar3 = i35 != 0 ? null : jVar;
                                    if ((i14 & 262144) != 0) {
                                        j5VarX = ko.f17959a.x(h0VarA0, 6);
                                        i39 = i33 & (-234881025);
                                    } else {
                                        j5VarX = j5Var;
                                        i39 = i33;
                                    }
                                    if ((i14 & 524288) != 0) {
                                        g0Var4 = g0Var6;
                                        h0Var3 = h0VarA0;
                                        z19 = z27;
                                        znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, 48, 2097151);
                                        i43 = i39 & (-1879048193);
                                        z20 = z24;
                                        z21 = z25;
                                        v4Var5 = v4Var4;
                                        i40 = i50;
                                        z22 = z26;
                                        j1Var3 = j1VarC;
                                        m5Var3 = m5VarA;
                                        k5Var3 = k5VarA;
                                        i41 = i38;
                                        i42 = i51;
                                    } else {
                                        g0Var4 = g0Var6;
                                        h0Var3 = h0VarA0;
                                        znVarD = znVar;
                                        z19 = z27;
                                        z20 = z24;
                                        z21 = z25;
                                        v4Var5 = v4Var4;
                                        i40 = i50;
                                        z22 = z26;
                                        j1Var3 = j1VarC;
                                        m5Var3 = m5VarA;
                                        k5Var3 = k5VarA;
                                        i41 = i38;
                                        i42 = i51;
                                        i43 = i39;
                                    }
                                    g0Var5 = g0Var4;
                                } else {
                                    h0VarA0.E();
                                    if ((i14 & 32) != 0) {
                                        i15 &= -458753;
                                    }
                                    if ((i14 & 32768) != 0) {
                                        i33 &= -458753;
                                    }
                                    if ((i14 & 262144) != 0) {
                                        i33 &= -234881025;
                                    }
                                    if ((i14 & 524288) != 0) {
                                        i33 &= -1879048193;
                                    }
                                    function213 = function23;
                                    function214 = function24;
                                    z22 = z12;
                                    z19 = z13;
                                    i41 = i10;
                                    jVar3 = jVar;
                                    j5VarX = j5Var;
                                    znVarD = znVar;
                                    h0Var3 = h0VarA0;
                                    i40 = i15;
                                    v4Var5 = v4Var2;
                                    function211 = function25;
                                    function212 = function26;
                                    g0Var5 = g0Var2;
                                    i43 = i33;
                                    j1Var3 = j1Var;
                                    m5Var3 = m5Var;
                                    k5Var3 = k5Var;
                                    i42 = i11;
                                    z21 = z14;
                                    z20 = z10;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    z23 = z21;
                                    androidx.compose.runtime.j0.Q(801000036, i40, i43, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:339)");
                                } else {
                                    z23 = z21;
                                }
                                if (jVar3 == null) {
                                    h0Var3.N(-245181289);
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    h0Var3.J();
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                } else {
                                    h0Var3.N(961921600);
                                    h0Var3.J();
                                    jVar4 = jVar3;
                                }
                                h0Var3.N(961927346);
                                long jT = v4Var5.t();
                                if (jT == 16) {
                                    jT = znVarD.c(z20, h0Var3, ((i40 >> 9) & 14) | ((i43 >> 24) & org.objectweb.asm.w.Y1)).getValue().M();
                                }
                                long j10 = jT;
                                h0Var3.J();
                                androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var3.f0(androidx.compose.ui.platform.o1.m());
                                if (function211 != null) {
                                    i44 = i40;
                                    h0Var3.N(-244710027);
                                    g0.a aVar = androidx.compose.ui.g0.O;
                                    i45 = i43;
                                    Object objR02 = h0Var3.r0();
                                    v4Var6 = v4VarE0;
                                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new nf();
                                        h0Var3.h0(objR02);
                                    }
                                    g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR02), 0.0f, eVar.H(f19481b), 0.0f, 0.0f, 13, null);
                                    h0Var3.J();
                                } else {
                                    i44 = i40;
                                    i45 = i43;
                                    v4Var6 = v4VarE0;
                                    h0Var3.N(-244324666);
                                    h0Var3.J();
                                    g0VarW = androidx.compose.ui.g0.O;
                                }
                                androidx.compose.ui.g0 g0VarW3 = g0Var5.w3(g0VarW);
                                xk.f19830b.getClass();
                                androidx.compose.ui.g0 g0VarL = yo.l(g0VarW3, z22, yk.a(xk.f19834f, h0Var3, 6));
                                ko koVar = ko.f17959a;
                                androidx.compose.ui.g0 g0Var7 = g0Var5;
                                final boolean z28 = z22;
                                final boolean z29 = z20;
                                final zn znVar3 = znVarD;
                                final boolean z30 = z19;
                                final androidx.compose.ui.text.input.j1 j1Var4 = j1Var3;
                                final androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function211;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216 = function212;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = function213;
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = function214;
                                final androidx.compose.ui.graphics.j5 j5Var3 = j5VarX;
                                int i52 = i45 << 12;
                                boolean z31 = z23;
                                androidx.compose.ui.text.v4 v4Var7 = v4Var5;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.foundation.text.b1.G(str, function1, androidx.compose.foundation.layout.u9.a(g0VarL, koVar.w(), koVar.v()), z20, z31, v4Var6, m5Var3, k5Var3, z19, i41, i42, j1Var3, null, jVar4, new androidx.compose.ui.graphics.l5(znVarD.i(z22, h0Var3, (i45 & 14) | ((i45 >> 24) & org.objectweb.asm.w.Y1)).getValue().M(), null), androidx.compose.runtime.internal.a0.e(-591103097, true, new Function3() { // from class: androidx.compose.material.of
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object r(Object obj, Object obj2, Object obj3) {
                                        return uf.D(str, z29, z30, j1Var4, jVar5, z28, function215, function216, function217, function218, j5Var3, znVar3, (Function2) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                    }
                                }, h0Var3, 54), h0Var4, (i44 & 64638) | (3670016 & i52) | (29360128 & i52) | (234881024 & i52) | (i52 & androidx.media3.common.z.J), ((i45 >> 18) & 14) | n.c.f61245m | (i45 & org.objectweb.asm.w.Y1), 4096);
                                h0Var2 = h0Var4;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                androidx.compose.ui.text.input.j1 j1Var5 = j1Var3;
                                z18 = z19;
                                j1Var2 = j1Var5;
                                znVar2 = znVar3;
                                z15 = z20;
                                z16 = z31;
                                i36 = i41;
                                i37 = i42;
                                g0Var3 = g0Var7;
                                v4Var3 = v4Var7;
                                function28 = function211;
                                function29 = function212;
                                function27 = function213;
                                jVar2 = jVar3;
                                j5Var2 = j5VarX;
                                m5Var2 = m5Var3;
                                k5Var2 = k5Var3;
                                function210 = function214;
                                z17 = z28;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pf
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return uf.t(str, function1, g0Var3, z15, z16, v4Var3, function28, function29, function27, function210, z17, j1Var2, m5Var2, k5Var2, z18, i36, i37, jVar2, j5Var2, znVar2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i33 = i31 | 24576;
                        if ((i13 & n.c.f61245m) == 0) {
                        }
                        i34 = i14 & 65536;
                        if (i34 == 0) {
                        }
                        i35 = i14 & 131072;
                        if (i35 == 0) {
                        }
                        if ((i13 & 100663296) == 0) {
                        }
                        if ((i13 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i22 = i21;
                    i23 = i14 & 1024;
                    if (i23 != 0) {
                    }
                    i26 = i14 & 2048;
                    if (i26 != 0) {
                    }
                    int i472 = i25;
                    i28 = i14 & 4096;
                    if (i28 != 0) {
                    }
                    i30 = i14 & 8192;
                    if (i30 != 0) {
                    }
                    i32 = i14 & 16384;
                    if (i32 == 0) {
                    }
                    if ((i13 & n.c.f61245m) == 0) {
                    }
                    i34 = i14 & 65536;
                    if (i34 == 0) {
                    }
                    i35 = i14 & 131072;
                    if (i35 == 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    if ((i13 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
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
                int i4722 = i25;
                i28 = i14 & 4096;
                if (i28 != 0) {
                }
                i30 = i14 & 8192;
                if (i30 != 0) {
                }
                i32 = i14 & 16384;
                if (i32 == 0) {
                }
                if ((i13 & n.c.f61245m) == 0) {
                }
                i34 = i14 & 65536;
                if (i34 == 0) {
                }
                i35 = i14 & 131072;
                if (i35 == 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                if ((i13 & 805306368) == 0) {
                }
                if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            int i47222 = i25;
            i28 = i14 & 4096;
            if (i28 != 0) {
            }
            i30 = i14 & 8192;
            if (i30 != 0) {
            }
            i32 = i14 & 16384;
            if (i32 == 0) {
            }
            if ((i13 & n.c.f61245m) == 0) {
            }
            i34 = i14 & 65536;
            if (i34 == 0) {
            }
            i35 = i14 & 131072;
            if (i35 == 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            if ((i13 & 805306368) == 0) {
            }
            if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 8;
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
        int i472222 = i25;
        i28 = i14 & 4096;
        if (i28 != 0) {
        }
        i30 = i14 & 8192;
        if (i30 != 0) {
        }
        i32 = i14 & 16384;
        if (i32 == 0) {
        }
        if ((i13 & n.c.f61245m) == 0) {
        }
        i34 = i14 & 65536;
        if (i34 == 0) {
        }
        i35 = i14 & 131072;
        if (i35 == 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if ((i13 & 805306368) == 0) {
        }
        if (h0VarA0.r((i15 & 306783379) == 306783378 || (i33 & 306783379) != 306783378, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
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
    @androidx.compose.runtime.internal.k0(endOffset = 23182, key = 1453565505, startOffset = 21802)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(final String str, final Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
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
        int i34;
        androidx.compose.runtime.h0 h0Var2;
        final Function2 function27;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final int i35;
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
        androidx.compose.foundation.text.k5 k5VarA;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.graphics.j5 j5VarX;
        zn znVarD;
        androidx.compose.ui.g0 g0Var4;
        boolean z20;
        boolean z21;
        boolean z22;
        androidx.compose.ui.text.v4 v4Var5;
        int i36;
        Function2 function211;
        Function2 function212;
        Function2 function213;
        Function2 function214;
        boolean z23;
        androidx.compose.ui.text.input.j1 j1Var3;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.k5 k5Var3;
        int i37;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i38;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1453565505);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(str) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i39 = i13 & 4;
        if (i39 != 0) {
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
                        int i40 = i24;
                        i27 = i13 & 4096;
                        if (i27 != 0) {
                            i28 = i40 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i41 = i40;
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i41 |= h0VarA0.M(m5Var) ? 256 : 128;
                            }
                            i28 = i41;
                        }
                        i29 = i13 & 8192;
                        if (i29 != 0) {
                            i30 = i28 | 3072;
                        } else {
                            int i42 = i28;
                            if ((i12 & 3072) == 0) {
                                i30 = i42 | (h0VarA0.M(k5Var) ? 2048 : 1024);
                            } else {
                                i30 = i42;
                            }
                        }
                        i31 = i13 & 16384;
                        if (i31 == 0) {
                            i32 = i30;
                            if ((i12 & 24576) == 0) {
                                i32 |= h0VarA0.P(z13) ? 16384 : 8192;
                            }
                            i33 = i13 & 32768;
                            if (i33 == 0) {
                                i32 |= n.c.f61245m;
                            } else if ((i12 & n.c.f61245m) == 0) {
                                i32 |= h0VarA0.T(i10) ? 131072 : 65536;
                            }
                            i34 = i13 & 65536;
                            if (i34 == 0) {
                                i32 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i32 |= h0VarA0.M(jVar) ? 1048576 : 524288;
                            }
                            if ((i12 & 12582912) == 0) {
                                i32 |= ((i13 & 131072) == 0 && h0VarA0.M(j5Var)) ? 8388608 : 4194304;
                            }
                            if ((i12 & 100663296) == 0) {
                                i32 |= ((i13 & 262144) == 0 && h0VarA0.M(znVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function27 = function23;
                                j1Var2 = j1Var;
                                m5Var2 = m5Var;
                                i35 = i10;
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
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i39 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z24 = i15 != 0 ? true : z14;
                                    boolean z25 = i16 != 0 ? false : z15;
                                    if ((i13 & 32) != 0) {
                                        i14 &= -458753;
                                        v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(hq.A());
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    int i43 = i14;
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
                                    if (i29 != 0) {
                                        androidx.compose.foundation.text.k5.f14699g.getClass();
                                        k5VarA = androidx.compose.foundation.text.k5.a();
                                    } else {
                                        k5VarA = k5Var;
                                    }
                                    boolean z27 = i31 != 0 ? false : z13;
                                    int i44 = i33 != 0 ? Integer.MAX_VALUE : i10;
                                    if (i34 != 0) {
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
                                        i32 &= -29360129;
                                        j5VarX = ko.f17959a.x(h0VarA0, 6);
                                    } else {
                                        j5VarX = j5Var;
                                    }
                                    int i45 = i32;
                                    h0Var2 = h0VarA0;
                                    if ((i13 & 262144) != 0) {
                                        g0Var4 = g0Var5;
                                        z20 = z24;
                                        znVarD = ko.f17959a.D(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0Var2, 0, 0, 48, 2097151);
                                        i38 = i45 & (-234881025);
                                        z22 = z25;
                                        v4Var5 = v4Var4;
                                        i36 = i43;
                                        function211 = function215;
                                        function212 = function216;
                                        function213 = function217;
                                        function214 = function218;
                                        z23 = z26;
                                        j1Var3 = j1VarC;
                                        m5Var3 = m5VarA;
                                        k5Var3 = k5VarA;
                                        i37 = i44;
                                        jVar4 = jVar3;
                                        j5Var3 = j5VarX;
                                        z21 = z27;
                                    } else {
                                        znVarD = znVar;
                                        g0Var4 = g0Var5;
                                        z20 = z24;
                                        z21 = z27;
                                        z22 = z25;
                                        v4Var5 = v4Var4;
                                        i36 = i43;
                                        function211 = function215;
                                        function212 = function216;
                                        function213 = function217;
                                        function214 = function218;
                                        z23 = z26;
                                        j1Var3 = j1VarC;
                                        m5Var3 = m5VarA;
                                        k5Var3 = k5VarA;
                                        i37 = i44;
                                        jVar4 = jVar3;
                                        j5Var3 = j5VarX;
                                        i38 = i45;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 32) != 0) {
                                        i14 &= -458753;
                                    }
                                    if ((i13 & 131072) != 0) {
                                        i32 &= -29360129;
                                    }
                                    if ((i13 & 262144) != 0) {
                                        i32 &= -234881025;
                                    }
                                    function213 = function23;
                                    function214 = function24;
                                    m5Var3 = m5Var;
                                    k5Var3 = k5Var;
                                    i37 = i10;
                                    jVar4 = jVar;
                                    j5Var3 = j5Var;
                                    znVarD = znVar;
                                    h0Var2 = h0VarA0;
                                    i36 = i14;
                                    v4Var5 = v4Var2;
                                    function211 = function25;
                                    function212 = function26;
                                    i38 = i32;
                                    z23 = z12;
                                    z21 = z13;
                                    z22 = z15;
                                    z20 = z14;
                                    g0Var4 = g0Var2;
                                    j1Var3 = j1Var;
                                }
                                h0Var2.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1453565505, i36, i38, "androidx.compose.material.OutlinedTextField (OutlinedTextField.kt:435)");
                                }
                                int i46 = i36 & 2147483646;
                                int i47 = (i38 & 14) | 1572864 | (i38 & org.objectweb.asm.w.Y1) | (i38 & 896) | (i38 & 7168) | (57344 & i38) | (458752 & i38);
                                int i48 = i38 << 3;
                                r(str, function1, g0Var4, z20, z22, v4Var5, function211, function212, function213, function214, z23, j1Var3, m5Var3, k5Var3, z21, i37, 1, jVar4, j5Var3, znVarD, h0Var2, i46, i47 | (29360128 & i48) | (234881024 & i48) | (i48 & androidx.media3.common.z.J), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z16 = z20;
                                z17 = z22;
                                v4Var3 = v4Var5;
                                function28 = function211;
                                function29 = function212;
                                function27 = function213;
                                function210 = function214;
                                z18 = z23;
                                j1Var2 = j1Var3;
                                m5Var2 = m5Var3;
                                k5Var2 = k5Var3;
                                z19 = z21;
                                i35 = i37;
                                jVar2 = jVar4;
                                j5Var2 = j5Var3;
                                znVar2 = znVarD;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.jf
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return uf.u(str, function1, g0Var3, z16, z17, v4Var3, function28, function29, function27, function210, z18, j1Var2, m5Var2, k5Var2, z19, i35, jVar2, j5Var2, znVar2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i32 = i30 | 24576;
                        i33 = i13 & 32768;
                        if (i33 == 0) {
                        }
                        i34 = i13 & 65536;
                        if (i34 == 0) {
                        }
                        if ((i12 & 12582912) == 0) {
                        }
                        if ((i12 & 100663296) == 0) {
                        }
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 1024;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 != 0) {
                    }
                    int i402 = i24;
                    i27 = i13 & 4096;
                    if (i27 != 0) {
                    }
                    i29 = i13 & 8192;
                    if (i29 != 0) {
                    }
                    i31 = i13 & 16384;
                    if (i31 == 0) {
                    }
                    i33 = i13 & 32768;
                    if (i33 == 0) {
                    }
                    i34 = i13 & 65536;
                    if (i34 == 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if ((i12 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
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
                int i4022 = i24;
                i27 = i13 & 4096;
                if (i27 != 0) {
                }
                i29 = i13 & 8192;
                if (i29 != 0) {
                }
                i31 = i13 & 16384;
                if (i31 == 0) {
                }
                i33 = i13 & 32768;
                if (i33 == 0) {
                }
                i34 = i13 & 65536;
                if (i34 == 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if ((i12 & 100663296) == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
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
            int i40222 = i24;
            i27 = i13 & 4096;
            if (i27 != 0) {
            }
            i29 = i13 & 8192;
            if (i29 != 0) {
            }
            i31 = i13 & 16384;
            if (i31 == 0) {
            }
            i33 = i13 & 32768;
            if (i33 == 0) {
            }
            i34 = i13 & 65536;
            if (i34 == 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if ((i12 & 100663296) == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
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
        int i402222 = i24;
        i27 = i13 & 4096;
        if (i27 != 0) {
        }
        i29 = i13 & 8192;
        if (i29 != 0) {
        }
        i31 = i13 & 16384;
        if (i31 == 0) {
        }
        i33 = i13 & 32768;
        if (i33 == 0) {
        }
        i34 = i13 & 65536;
        if (i34 == 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if ((i12 & 100663296) == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i32 & 38347923) != 38347922, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        r(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        s(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    private static final Unit v(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 31595, key = -1881867558, startOffset = 30563)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final Unit w(androidx.compose.ui.text.input.y0 y0Var, final boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, final androidx.compose.foundation.interaction.j jVar, final boolean z12, Function2 function2, Function2 function22, Function2 function23, Function2 function24, final androidx.compose.ui.graphics.j5 j5Var, final zn znVar, Function2 function25, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.t0(function25) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1881867558, i11, -1, "androidx.compose.material.OutlinedTextField.<anonymous> (OutlinedTextField.kt:589)");
            }
            ko.f17959a.l(y0Var.m(), function25, z10, z11, j1Var, jVar, z12, function2, function22, function23, function24, j5Var, znVar, null, androidx.compose.runtime.internal.a0.e(-185364670, true, new Function2() { // from class: androidx.compose.material.qf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return uf.x(z10, z12, jVar, znVar, j5Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 221184, 8192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 31562, key = -185364670, startOffset = 31268)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit x(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, zn znVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-185364670, i10, -1, "androidx.compose.material.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:604)");
            }
            ko.f17959a.i(z10, z11, jVar, znVar, j5Var, 0.0f, 0.0f, h0Var, 12582912, 96);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, zn znVar, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        p(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, znVar, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final Unit z(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }
}