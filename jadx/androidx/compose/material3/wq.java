package androidx.compose.material3;

import androidx.compose.material3.v40;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.i0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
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
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¥\u0003\u00104\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!28\b\u0002\u0010)\u001a2\u0012\u0004\u0012\u00020$\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010%0\u0011¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\r\u0018\u00010#¢\u0006\u0002\b\u000f2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b4\u00105\u001aÚ\u0002\u0010A\u001a\u00020\r2\u0006\u00107\u001a\u0002062\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\bA\u0010B\u001aÚ\u0002\u0010D\u001a\u00020\r2\u0006\u00107\u001a\u00020C2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\bD\u0010E\u001a\u008a\u0002\u0010P\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010F\u001a\r\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\r0\u000b2\u0011\u0010M\u001a\r\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0013\u0010N\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0006\u0010O\u001a\u000200H\u0001¢\u0006\u0004\bP\u0010Q\u001a1\u0010U\u001a\u00020\u0002*\u00020\u00022\f\u0010R\u001a\b\u0012\u0004\u0012\u00020K0\u00112\u0006\u0010T\u001a\u00020S2\u0006\u0010O\u001a\u000200H\u0000¢\u0006\u0004\bU\u0010V\"\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "onTextLayout", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "g", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V", "", "value", "onValueChange", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "i", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)V", "Landroidx/compose/ui/text/input/y0;", "h", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)V", "textField", "leading", "trailing", "Landroidx/compose/material3/internal/o2;", "labelProgress", "Lo0/n;", "onLabelMeasured", "container", "supporting", "paddingValues", "m", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/v40;Landroidx/compose/material3/internal/o2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)V", "labelSize", "Landroidx/compose/ui/e$b;", "alignment", "p", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e$b;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "a", "F", "OutlinedTextFieldInnerPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1438:1\n75#2:1439\n75#2:1448\n75#2:1457\n75#2:1472\n1282#3,6:1440\n1282#3,6:1449\n1282#3,6:1458\n1282#3,6:1466\n1282#3,6:1711\n646#4:1446\n635#4:1447\n646#4:1455\n635#4:1456\n646#4:1464\n635#4:1465\n79#5,6:1473\n86#5,3:1488\n89#5,2:1497\n79#5,6:1509\n86#5,3:1524\n89#5,2:1533\n93#5:1538\n79#5,6:1549\n86#5,3:1564\n89#5,2:1573\n93#5:1578\n79#5,6:1596\n86#5,3:1611\n89#5,2:1620\n93#5:1625\n79#5,6:1637\n86#5,3:1652\n89#5,2:1661\n93#5:1666\n79#5,6:1680\n86#5,3:1695\n89#5,2:1704\n93#5:1709\n79#5,6:1727\n86#5,3:1742\n89#5,2:1751\n93#5:1756\n79#5,6:1768\n86#5,3:1783\n89#5,2:1792\n93#5:1797\n93#5:1801\n347#6,9:1479\n356#6:1499\n347#6,9:1515\n356#6,3:1535\n347#6,9:1555\n356#6,3:1575\n347#6,9:1602\n356#6,3:1622\n347#6,9:1643\n356#6,3:1663\n347#6,9:1686\n356#6,3:1706\n347#6,9:1733\n356#6,3:1753\n347#6,9:1774\n356#6,3:1794\n357#6,2:1799\n4206#7,6:1491\n4206#7,6:1527\n4206#7,6:1567\n4206#7,6:1614\n4206#7,6:1655\n4206#7,6:1698\n4206#7,6:1745\n4206#7,6:1786\n70#8:1500\n68#8,8:1501\n77#8:1539\n70#8:1540\n68#8,8:1541\n77#8:1579\n70#8:1586\n67#8,9:1587\n77#8:1626\n70#8:1627\n67#8,9:1628\n77#8:1667\n70#8:1670\n67#8,9:1671\n77#8:1710\n70#8:1717\n67#8,9:1718\n77#8:1757\n70#8:1758\n67#8,9:1759\n77#8:1798\n52#9:1580\n52#9:1583\n113#10:1581\n152#10:1582\n113#10:1584\n152#10:1585\n113#10:1668\n113#10:1669\n113#10:1829\n57#11:1802\n57#11:1805\n57#11:1808\n61#11:1811\n60#12:1803\n60#12:1806\n60#12:1809\n70#12:1812\n22#13:1804\n22#13:1807\n22#13:1810\n22#13:1813\n209#14:1814\n249#14,14:1815\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt\n*L\n208#1:1439\n376#1:1448\n543#1:1457\n680#1:1472\n231#1:1440,6\n396#1:1449,6\n563#1:1458,6\n663#1:1466,6\n772#1:1711,6\n234#1:1446\n234#1:1447\n399#1:1455\n399#1:1456\n566#1:1464\n566#1:1465\n681#1:1473,6\n681#1:1488,3\n681#1:1497,2\n687#1:1509,6\n687#1:1524,3\n687#1:1533,2\n687#1:1538\n695#1:1549,6\n695#1:1564,3\n695#1:1573,2\n695#1:1578\n720#1:1596,6\n720#1:1611,3\n720#1:1620,2\n720#1:1625\n730#1:1637,6\n730#1:1652,3\n730#1:1661,2\n730#1:1666\n752#1:1680,6\n752#1:1695,3\n752#1:1704,2\n752#1:1709\n771#1:1727,6\n771#1:1742,3\n771#1:1751,2\n771#1:1756\n784#1:1768,6\n784#1:1783,3\n784#1:1792,2\n784#1:1797\n681#1:1801\n681#1:1479,9\n681#1:1499\n687#1:1515,9\n687#1:1535,3\n695#1:1555,9\n695#1:1575,3\n720#1:1602,9\n720#1:1622,3\n730#1:1643,9\n730#1:1663,3\n752#1:1686,9\n752#1:1706,3\n771#1:1733,9\n771#1:1753,3\n784#1:1774,9\n784#1:1794,3\n681#1:1799,2\n681#1:1491,6\n687#1:1527,6\n695#1:1567,6\n720#1:1614,6\n730#1:1655,6\n752#1:1698,6\n771#1:1745,6\n784#1:1786,6\n687#1:1500\n687#1:1501,8\n687#1:1539\n695#1:1540\n695#1:1541,8\n695#1:1579\n720#1:1586\n720#1:1587,9\n720#1:1626\n730#1:1627\n730#1:1628,9\n730#1:1667\n752#1:1670\n752#1:1671,9\n752#1:1710\n771#1:1717\n771#1:1718,9\n771#1:1757\n784#1:1758\n784#1:1759,9\n784#1:1798\n708#1:1580\n714#1:1583\n708#1:1581\n708#1:1582\n714#1:1584\n714#1:1585\n744#1:1668\n745#1:1669\n1437#1:1829\n1413#1:1802\n1421#1:1805\n1425#1:1808\n1426#1:1811\n1413#1:1803\n1421#1:1806\n1425#1:1809\n1426#1:1812\n1413#1:1804\n1421#1:1807\n1425#1:1810\n1426#1:1813\n1429#1:1814\n1429#1:1815,14\n*E\n"})
public final class wq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f28536a = 4;

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1438:1\n1282#2,6:1439\n51#3:1445\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$1\n*L\n250#1:1439,6\n256#1:1445\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f28537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f28538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v40 f28539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f28540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j40 f28541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f28542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f28543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f28544h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f28545i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f28546j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28547k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28548l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28549m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28550n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28551o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28552p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28553q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f28554r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.c f28555s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28556t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f28557u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.f f28558v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> f28559w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f28560x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f28561y;

        /* JADX INFO: renamed from: androidx.compose.material3.wq$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OutlinedTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0203a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f28562a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f28563b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f28564c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ j40 f28565d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f28566e;

            C0203a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f28562a = z10;
                this.f28563b = z11;
                this.f28564c = jVar;
                this.f28565d = j40Var;
                this.f28566e = j5Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-98391231, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:291)");
                }
                nq.f25238a.d(this.f28562a, this.f28563b, this.f28564c, null, this.f28565d, this.f28566e, 0.0f, 0.0f, h0Var, 100663296, 200);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, v40 v40Var, boolean z10, j40 j40Var, androidx.compose.foundation.text.input.q qVar, boolean z11, androidx.compose.foundation.text.input.p pVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, androidx.compose.foundation.layout.g8 g8Var, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var) {
            this.f28537a = g0Var;
            this.f28538b = function3;
            this.f28539c = v40Var;
            this.f28540d = z10;
            this.f28541e = j40Var;
            this.f28542f = qVar;
            this.f28543g = z11;
            this.f28544h = pVar;
            this.f28545i = hVar;
            this.f28546j = jVar;
            this.f28547k = function2;
            this.f28548l = function22;
            this.f28549m = function23;
            this.f28550n = function24;
            this.f28551o = function25;
            this.f28552p = function26;
            this.f28553q = g8Var;
            this.f28554r = z12;
            this.f28555s = cVar;
            this.f28556t = v4Var;
            this.f28557u = m5Var;
            this.f28558v = fVar;
            this.f28559w = function27;
            this.f28560x = m6Var;
            this.f28561y = j5Var;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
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
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarW;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-416142558, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:240)");
            }
            androidx.compose.ui.g0 g0Var = this.f28537a;
            if (this.f28538b == null || (this.f28539c instanceof v40.a)) {
                h0Var.N(-2026714080);
                h0Var.J();
                g0VarW = androidx.compose.ui.g0.O;
            } else {
                h0Var.N(-2027097767);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new vq();
                    h0Var.h0(objR0);
                }
                g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR0), 0.0f, androidx.compose.material3.internal.b4.N(h0Var, 0), 0.0f, 0.0f, 13, null);
                h0Var.J();
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(g0Var.w3(g0VarW), this.f28540d, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            nq nqVar = nq.f25238a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, nqVar.r(), nqVar.q());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f28541e.f(this.f28540d), null);
            androidx.compose.foundation.text.input.q qVar = this.f28542f;
            boolean z10 = this.f28543g;
            androidx.compose.foundation.text.input.p pVar = this.f28544h;
            androidx.compose.foundation.text.input.h hVar = this.f28545i;
            androidx.compose.foundation.interaction.j jVar = this.f28546j;
            v40 v40Var = this.f28539c;
            Function3<w40, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f28538b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28547k;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28548l;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f28549m;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f28550n;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f28551o;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f28552p;
            boolean z11 = this.f28540d;
            j40 j40Var = this.f28541e;
            androidx.compose.foundation.text.b1.C(this.f28542f, g0VarA2, this.f28543g, this.f28554r, this.f28555s, this.f28556t, this.f28557u, this.f28558v, this.f28544h, this.f28559w, this.f28546j, l5Var, this.f28545i, nqVar.n(qVar, z10, pVar, hVar, jVar, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, j40Var, this.f28553q, androidx.compose.runtime.internal.a0.e(-98391231, true, new C0203a(z10, z11, jVar, j40Var, this.f28561y), h0Var, 54), h0Var, 0, 14155776, 0), this.f28560x, h0Var, 0, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1438:1\n1282#2,6:1439\n51#3:1445\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$3\n*L\n415#1:1439,6\n421#1:1445\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f28567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f28570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f28571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f28572f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f28573g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f28574h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28575i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f28576j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.k5 f28577k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f28578l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f28579m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f28580n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.j1 f28581o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f28582p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28583q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28584r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28585s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28586t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28587u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28588v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f28589w;

        /* JADX INFO: compiled from: OutlinedTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f28590a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f28591b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f28592c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.j1 f28593d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f28594e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f28595f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28596g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28597h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28598i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28599j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28600k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28601l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28602m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ j40 f28603n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f28604o;

            /* JADX INFO: renamed from: androidx.compose.material3.wq$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OutlinedTextField.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0204a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f28605a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f28606b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.j f28607c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ j40 f28608d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.graphics.j5 f28609e;

                C0204a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                    this.f28605a = z10;
                    this.f28606b = z11;
                    this.f28607c = jVar;
                    this.f28608d = j40Var;
                    this.f28609e = j5Var;
                }

                @androidx.compose.runtime.q
                @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                    if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                        h0Var.E();
                        return;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-656940872, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:456)");
                    }
                    nq.f25238a.d(this.f28605a, this.f28606b, this.f28607c, null, this.f28608d, this.f28609e, 0.0f, 0.0f, h0Var, 100663296, 200);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                    d(h0Var, num.intValue());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(String str, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f28590a = str;
                this.f28591b = z10;
                this.f28592c = z11;
                this.f28593d = j1Var;
                this.f28594e = jVar;
                this.f28595f = z12;
                this.f28596g = function2;
                this.f28597h = function22;
                this.f28598i = function23;
                this.f28599j = function24;
                this.f28600k = function25;
                this.f28601l = function26;
                this.f28602m = function27;
                this.f28603n = j40Var;
                this.f28604o = j5Var;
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
            @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
            @androidx.compose.runtime.q
            public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) {
                int i11;
                if ((i10 & 6) == 0) {
                    i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
                } else {
                    i11 = i10;
                }
                if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1189274459, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:439)");
                }
                nq nqVar = nq.f25238a;
                int i12 = i11;
                String str = this.f28590a;
                boolean z10 = this.f28591b;
                boolean z11 = this.f28592c;
                androidx.compose.ui.text.input.j1 j1Var = this.f28593d;
                androidx.compose.foundation.interaction.j jVar = this.f28594e;
                boolean z12 = this.f28595f;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28596g;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f28597h;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f28598i;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f28599j;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f28600k;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function27 = this.f28601l;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function28 = this.f28602m;
                j40 j40Var = this.f28603n;
                nqVar.h(str, function2, z10, z11, j1Var, jVar, z12, function22, function23, function24, function25, function26, function27, function28, j40Var, null, androidx.compose.runtime.internal.a0.e(-656940872, true, new C0204a(z10, z12, jVar, j40Var, this.f28604o), h0Var, 54), h0Var, (i12 << 3) & org.objectweb.asm.w.Y1, 14155776, 32768);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(function2, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, j40 j40Var, String str, Function1<? super String, Unit> function1, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var) {
            this.f28567a = g0Var;
            this.f28568b = function2;
            this.f28569c = z10;
            this.f28570d = j40Var;
            this.f28571e = str;
            this.f28572f = function1;
            this.f28573g = z11;
            this.f28574h = z12;
            this.f28575i = v4Var;
            this.f28576j = m5Var;
            this.f28577k = k5Var;
            this.f28578l = z13;
            this.f28579m = i10;
            this.f28580n = i11;
            this.f28581o = j1Var;
            this.f28582p = jVar;
            this.f28583q = function22;
            this.f28584r = function23;
            this.f28585s = function24;
            this.f28586t = function25;
            this.f28587u = function26;
            this.f28588v = function27;
            this.f28589w = j5Var;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarW;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1874034984, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:405)");
            }
            androidx.compose.ui.g0 g0Var = this.f28567a;
            if (this.f28568b != null) {
                h0Var.N(-903490605);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new xq();
                    h0Var.h0(objR0);
                }
                g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR0), 0.0f, androidx.compose.material3.internal.b4.N(h0Var, 0), 0.0f, 0.0f, 13, null);
                h0Var.J();
            } else {
                h0Var.N(-903106918);
                h0Var.J();
                g0VarW = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(g0Var.w3(g0VarW), this.f28569c, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            nq nqVar = nq.f25238a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, nqVar.r(), nqVar.q());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f28570d.f(this.f28569c), null);
            String str = this.f28571e;
            Function1<String, Unit> function1 = this.f28572f;
            boolean z10 = this.f28573g;
            boolean z11 = this.f28574h;
            androidx.compose.ui.text.v4 v4Var = this.f28575i;
            androidx.compose.foundation.text.m5 m5Var = this.f28576j;
            androidx.compose.foundation.text.k5 k5Var = this.f28577k;
            boolean z12 = this.f28578l;
            int i11 = this.f28579m;
            int i12 = this.f28580n;
            androidx.compose.ui.text.input.j1 j1Var = this.f28581o;
            androidx.compose.foundation.interaction.j jVar = this.f28582p;
            androidx.compose.foundation.text.b1.G(str, function1, g0VarA2, z10, z11, v4Var, m5Var, k5Var, z12, i11, i12, j1Var, null, jVar, l5Var, androidx.compose.runtime.internal.a0.e(-1189274459, true, new a(str, z10, z12, j1Var, jVar, this.f28569c, this.f28568b, this.f28583q, this.f28584r, this.f28585s, this.f28586t, this.f28587u, this.f28588v, this.f28570d, this.f28589w), h0Var, 54), h0Var, 0, n.c.f61245m, 4096);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OutlinedTextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1438:1\n1282#2,6:1439\n51#3:1445\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldKt$OutlinedTextField$5\n*L\n582#1:1439,6\n588#1:1445\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f28610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28612c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f28613d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.y0 f28614e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.text.input.y0, Unit> f28615f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f28616g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f28617h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28618i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f28619j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.k5 f28620k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f28621l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f28622m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f28623n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.j1 f28624o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f28625p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28626q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28627r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28628s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28629t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28630u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28631v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f28632w;

        /* JADX INFO: compiled from: OutlinedTextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.y0 f28633a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f28634b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f28635c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.j1 f28636d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f28637e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f28638f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28639g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28640h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28641i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28642j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28643k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28644l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28645m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ j40 f28646n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f28647o;

            /* JADX INFO: renamed from: androidx.compose.material3.wq$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OutlinedTextField.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0205a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f28648a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f28649b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.j f28650c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ j40 f28651d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.ui.graphics.j5 f28652e;

                C0205a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                    this.f28648a = z10;
                    this.f28649b = z11;
                    this.f28650c = jVar;
                    this.f28651d = j40Var;
                    this.f28652e = j5Var;
                }

                @androidx.compose.runtime.q
                @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
                public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                    if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                        h0Var.E();
                        return;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(1409265477, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:623)");
                    }
                    nq.f25238a.d(this.f28648a, this.f28649b, this.f28650c, null, this.f28651d, this.f28652e, 0.0f, 0.0f, h0Var, 100663296, 200);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                    d(h0Var, num.intValue());
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f28633a = y0Var;
                this.f28634b = z10;
                this.f28635c = z11;
                this.f28636d = j1Var;
                this.f28637e = jVar;
                this.f28638f = z12;
                this.f28639g = function2;
                this.f28640h = function22;
                this.f28641i = function23;
                this.f28642j = function24;
                this.f28643k = function25;
                this.f28644l = function26;
                this.f28645m = function27;
                this.f28646n = j40Var;
                this.f28647o = j5Var;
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
            @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
            @androidx.compose.runtime.q
            public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) {
                int i11;
                if ((i10 & 6) == 0) {
                    i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
                } else {
                    i11 = i10;
                }
                if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(674541106, i11, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:606)");
                }
                nq nqVar = nq.f25238a;
                String strM = this.f28633a.m();
                boolean z10 = this.f28634b;
                boolean z11 = this.f28635c;
                androidx.compose.ui.text.input.j1 j1Var = this.f28636d;
                androidx.compose.foundation.interaction.j jVar = this.f28637e;
                boolean z12 = this.f28638f;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28639g;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f28640h;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f28641i;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f28642j;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f28643k;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function27 = this.f28644l;
                Function2<androidx.compose.runtime.h0, Integer, Unit> function28 = this.f28645m;
                j40 j40Var = this.f28646n;
                nqVar.h(strM, function2, z10, z11, j1Var, jVar, z12, function22, function23, function24, function25, function26, function27, function28, j40Var, null, androidx.compose.runtime.internal.a0.e(1409265477, true, new C0205a(z10, z12, jVar, j40Var, this.f28647o), h0Var, 54), h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 14155776, 32768);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(function2, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, j40 j40Var, androidx.compose.ui.text.input.y0 y0Var, Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var) {
            this.f28610a = g0Var;
            this.f28611b = function2;
            this.f28612c = z10;
            this.f28613d = j40Var;
            this.f28614e = y0Var;
            this.f28615f = function1;
            this.f28616g = z11;
            this.f28617h = z12;
            this.f28618i = v4Var;
            this.f28619j = m5Var;
            this.f28620k = k5Var;
            this.f28621l = z13;
            this.f28622m = i10;
            this.f28623n = i11;
            this.f28624o = j1Var;
            this.f28625p = jVar;
            this.f28626q = function22;
            this.f28627r = function23;
            this.f28628s = function24;
            this.f28629t = function25;
            this.f28630u = function26;
            this.f28631v = function27;
            this.f28632w = j5Var;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarW;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2094276683, i10, -1, "androidx.compose.material3.OutlinedTextField.<anonymous> (OutlinedTextField.kt:572)");
            }
            androidx.compose.ui.g0 g0Var = this.f28610a;
            if (this.f28611b != null) {
                h0Var.N(-1901539802);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new yq();
                    h0Var.h0(objR0);
                }
                g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.semantics.y.e(aVar, true, (Function1) objR0), 0.0f, androidx.compose.material3.internal.b4.N(h0Var, 0), 0.0f, 0.0f, 13, null);
                h0Var.J();
            } else {
                h0Var.N(-1901156115);
                h0Var.J();
                g0VarW = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(g0Var.w3(g0VarW), this.f28612c, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            nq nqVar = nq.f25238a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, nqVar.r(), nqVar.q());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f28613d.f(this.f28612c), null);
            androidx.compose.ui.text.input.y0 y0Var = this.f28614e;
            Function1<androidx.compose.ui.text.input.y0, Unit> function1 = this.f28615f;
            boolean z10 = this.f28616g;
            boolean z11 = this.f28617h;
            androidx.compose.ui.text.v4 v4Var = this.f28618i;
            androidx.compose.foundation.text.m5 m5Var = this.f28619j;
            androidx.compose.foundation.text.k5 k5Var = this.f28620k;
            boolean z12 = this.f28621l;
            int i11 = this.f28622m;
            int i12 = this.f28623n;
            androidx.compose.ui.text.input.j1 j1Var = this.f28624o;
            androidx.compose.foundation.interaction.j jVar = this.f28625p;
            androidx.compose.foundation.text.b1.E(y0Var, function1, g0VarA2, z10, z11, v4Var, m5Var, k5Var, z12, i11, i12, j1Var, null, jVar, l5Var, androidx.compose.runtime.internal.a0.e(674541106, true, new a(y0Var, z10, z12, j1Var, jVar, this.f28612c, this.f28611b, this.f28626q, this.f28627r, this.f28628s, this.f28629t, this.f28630u, this.f28631v, this.f28613d, this.f28632w), h0Var, 54), h0Var, 0, n.c.f61245m, 4096);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:392:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z12, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12, final int i13) {
        androidx.compose.foundation.text.input.q qVar2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z13;
        int i16;
        boolean z14;
        androidx.compose.ui.text.v4 v4Var2;
        v40 bVar;
        int i17;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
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
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final androidx.compose.foundation.text.input.c cVar2;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.input.f fVar2;
        final androidx.compose.foundation.text.input.p pVar2;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function210;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final v40 v40Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final boolean z17;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.input.p pVarA;
        j40 j40VarJ;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.ui.g0 g0Var4;
        v40 v40Var3;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.layout.g8 g8VarM;
        androidx.compose.foundation.text.input.c cVar3;
        boolean z18;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.input.f fVar3;
        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function215;
        androidx.compose.foundation.m6 m6Var3;
        int i41;
        int i42;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        androidx.compose.foundation.text.input.h hVar3;
        androidx.compose.foundation.text.input.p pVar3;
        int i43;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        boolean z19;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        int i44;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2007078942);
        if ((i13 & 1) != 0) {
            i14 = i10 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            if ((i10 & 6) == 0) {
                i14 = (h0VarA0.M(qVar2) ? 4 : 2) | i10;
            } else {
                i14 = i10;
            }
        }
        int i45 = i13 & 2;
        if (i45 != 0) {
            i14 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z13 = z10;
                    i14 |= h0VarA0.P(z13) ? 256 : 128;
                }
                i16 = i13 & 8;
                int i46 = 1024;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z14 = z11;
                        i14 |= h0VarA0.P(z14) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i13 & 16) == 0) {
                            v4Var2 = v4Var;
                            if (h0VarA0.M(v4Var2)) {
                                i44 = 16384;
                            }
                            i14 |= i44;
                        } else {
                            v4Var2 = v4Var;
                        }
                        i44 = 8192;
                        i14 |= i44;
                    } else {
                        v4Var2 = v4Var;
                    }
                    if ((i10 & n.c.f61245m) != 0) {
                        bVar = v40Var;
                        i14 |= ((i13 & 32) == 0 && h0VarA0.M(bVar)) ? 131072 : 65536;
                    } else {
                        bVar = v40Var;
                    }
                    i17 = i13 & 64;
                    if (i17 == 0) {
                        i14 |= 1572864;
                        function32 = function3;
                    } else {
                        function32 = function3;
                        if ((i10 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function32) ? 1048576 : 524288;
                        }
                    }
                    i18 = i13 & 128;
                    if (i18 == 0) {
                        i14 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i14 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                    }
                    i19 = i13 & 256;
                    if (i19 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i20 = i19;
                            i14 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i21 = i13 & 512;
                        if (i21 != 0) {
                            i14 |= 805306368;
                        } else {
                            if ((i10 & 805306368) == 0) {
                                i22 = i21;
                                i14 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                            }
                            i23 = i13 & 1024;
                            if (i23 == 0) {
                                i25 = i11 | 6;
                                i24 = i23;
                            } else if ((i11 & 6) == 0) {
                                i24 = i23;
                                i25 = i11 | (h0VarA0.t0(function24) ? 4 : 2);
                            } else {
                                i24 = i23;
                                i25 = i11;
                            }
                            i26 = i13 & 2048;
                            if (i26 == 0) {
                                i25 |= 48;
                                i27 = i26;
                            } else if ((i11 & 48) == 0) {
                                i27 = i26;
                                i25 |= h0VarA0.t0(function25) ? 32 : 16;
                            } else {
                                i27 = i26;
                            }
                            int i47 = i25;
                            i28 = i13 & 4096;
                            if (i28 == 0) {
                                i29 = i47 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i48 = i47;
                                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i48 |= h0VarA0.t0(function26) ? 256 : 128;
                                }
                                i29 = i48;
                            }
                            i30 = i13 & 8192;
                            if (i30 == 0) {
                                i31 = i29 | 3072;
                            } else {
                                int i49 = i29;
                                if ((i11 & 3072) == 0) {
                                    i49 |= h0VarA0.P(z12) ? 2048 : 1024;
                                }
                                i31 = i49;
                            }
                            i32 = i13 & 16384;
                            if (i32 != 0) {
                                i33 = i31;
                                if ((i11 & 24576) == 0) {
                                    i33 |= h0VarA0.M(cVar) ? 16384 : 8192;
                                }
                                i34 = i13 & 32768;
                                if (i34 != 0) {
                                    i33 |= n.c.f61245m;
                                } else if ((i11 & n.c.f61245m) == 0) {
                                    i33 |= h0VarA0.M(hVar) ? 131072 : 65536;
                                }
                                i35 = i13 & 65536;
                                if (i35 != 0) {
                                    i33 |= 1572864;
                                } else if ((i11 & 1572864) == 0) {
                                    i33 |= h0VarA0.M(m5Var) ? 1048576 : 524288;
                                }
                                i36 = i13 & 131072;
                                if (i36 != 0) {
                                    i33 |= 12582912;
                                } else if ((i11 & 12582912) == 0) {
                                    i33 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                                }
                                if ((i11 & 100663296) == 0) {
                                    i33 |= ((i13 & 262144) == 0 && h0VarA0.M(pVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i37 = i13 & 524288;
                                if (i37 != 0) {
                                    i33 |= 805306368;
                                } else if ((i11 & 805306368) == 0) {
                                    i33 |= h0VarA0.t0(function27) ? 536870912 : 268435456;
                                }
                                if ((i12 & 6) == 0) {
                                    i38 = i12 | (((i13 & 1048576) == 0 && h0VarA0.M(m6Var)) ? 4 : 2);
                                } else {
                                    i38 = i12;
                                }
                                if ((i12 & 48) == 0) {
                                    i38 |= ((i13 & 2097152) == 0 && h0VarA0.M(j5Var)) ? 32 : 16;
                                }
                                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i38 |= ((i13 & 4194304) == 0 && h0VarA0.M(j40Var)) ? 256 : 128;
                                }
                                if ((i12 & 3072) == 0) {
                                    if ((i13 & 8388608) == 0 && h0VarA0.M(g8Var)) {
                                        i46 = 2048;
                                    }
                                    i38 |= i46;
                                }
                                int i50 = i38;
                                i39 = i13 & 16777216;
                                if (i39 != 0) {
                                    i40 = i50 | 24576;
                                } else {
                                    int i51 = i50;
                                    if ((i12 & 24576) == 0) {
                                        i51 |= h0VarA0.M(jVar) ? 16384 : 8192;
                                    }
                                    i40 = i51;
                                }
                                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i45 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i15 != 0) {
                                            z13 = true;
                                        }
                                        if (i16 != 0) {
                                            z14 = false;
                                        }
                                        if ((i13 & 16) != 0) {
                                            i14 &= -57345;
                                            v4Var2 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                        }
                                        if ((i13 & 32) != 0) {
                                            i14 = (-458753) & i14;
                                            bVar = new v40.b(false, null, null, 7, null);
                                        }
                                        if (i17 != 0) {
                                            function32 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222 = i18 != 0 ? null : function2;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = i20 != 0 ? null : function22;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = i22 != 0 ? null : function23;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = i24 != 0 ? null : function24;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i27 != 0 ? null : function25;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function227 = i28 != 0 ? null : function26;
                                        boolean z20 = i30 != 0 ? false : z12;
                                        androidx.compose.foundation.text.input.c cVar4 = i32 != 0 ? null : cVar;
                                        androidx.compose.foundation.text.input.h hVar4 = i34 != 0 ? null : hVar;
                                        if (i35 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        androidx.compose.foundation.text.input.f fVar4 = i36 != 0 ? null : fVar;
                                        if ((i13 & 262144) != 0) {
                                            pVarA = androidx.compose.foundation.text.input.p.f14624a.a();
                                            i33 &= -234881025;
                                        } else {
                                            pVarA = pVar;
                                        }
                                        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function228 = i37 != 0 ? null : function27;
                                        androidx.compose.foundation.m6 m6VarF = (i13 & 1048576) != 0 ? androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1) : m6Var;
                                        androidx.compose.ui.graphics.j5 j5VarS = (i13 & 2097152) != 0 ? nq.f25238a.s(h0VarA0, 6) : j5Var;
                                        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function32;
                                        j40VarJ = (i13 & 4194304) != 0 ? nq.f25238a.j(h0VarA0, 6) : j40Var;
                                        v4Var4 = v4Var2;
                                        g0Var4 = g0Var2;
                                        v40Var3 = bVar;
                                        function34 = function35;
                                        j5Var3 = j5VarS;
                                        g8VarM = (i13 & 8388608) != 0 ? nq.m(nq.f25238a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : g8Var;
                                        cVar3 = cVar4;
                                        z18 = z14;
                                        m5Var3 = m5VarA;
                                        fVar3 = fVar4;
                                        function215 = function228;
                                        m6Var3 = m6VarF;
                                        i41 = -2007078942;
                                        i42 = 0;
                                        function216 = function223;
                                        function217 = function224;
                                        function218 = function226;
                                        function219 = function227;
                                        hVar3 = hVar4;
                                        pVar3 = pVarA;
                                        i43 = i33;
                                        function220 = function222;
                                        function221 = function225;
                                        z19 = z20;
                                        jVar3 = i39 != 0 ? null : jVar;
                                    } else {
                                        h0VarA0.E();
                                        if ((i13 & 16) != 0) {
                                            i14 &= -57345;
                                        }
                                        if ((i13 & 32) != 0) {
                                            i14 &= -458753;
                                        }
                                        if ((i13 & 262144) != 0) {
                                            i33 &= -234881025;
                                        }
                                        function220 = function2;
                                        function216 = function22;
                                        function217 = function23;
                                        function221 = function24;
                                        function218 = function25;
                                        function219 = function26;
                                        z19 = z12;
                                        cVar3 = cVar;
                                        hVar3 = hVar;
                                        m5Var3 = m5Var;
                                        fVar3 = fVar;
                                        pVar3 = pVar;
                                        function215 = function27;
                                        m6Var3 = m6Var;
                                        j5Var3 = j5Var;
                                        g8VarM = g8Var;
                                        jVar3 = jVar;
                                        i42 = 0;
                                        z18 = z14;
                                        v4Var4 = v4Var2;
                                        g0Var4 = g0Var2;
                                        i43 = i33;
                                        i41 = -2007078942;
                                        v40Var3 = bVar;
                                        function34 = function32;
                                        j40VarJ = j40Var;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i41, i14, i43, "androidx.compose.material3.OutlinedTextField (OutlinedTextField.kt:228)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(1647415065);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(-362500226);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(-362494116);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40VarJ.f0(z13, z19, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i42).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    boolean z21 = z13;
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(-416142558, true, new a(g0Var4, function34, v40Var3, z19, j40VarJ, qVar2, z21, pVar3, hVar3, jVar4, function220, function216, function217, function221, function218, function219, g8VarM, z18, cVar3, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, fVar3, function215, m6Var3, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    function33 = function34;
                                    v40Var2 = v40Var3;
                                    z15 = z21;
                                    pVar2 = pVar3;
                                    hVar2 = hVar3;
                                    function211 = function220;
                                    function28 = function216;
                                    function212 = function217;
                                    function213 = function221;
                                    function214 = function218;
                                    g8Var2 = g8VarM;
                                    z16 = z18;
                                    cVar2 = cVar3;
                                    m5Var2 = m5Var3;
                                    fVar2 = fVar3;
                                    function210 = function215;
                                    m6Var2 = m6Var3;
                                    j5Var2 = j5Var3;
                                    j40Var2 = j40VarJ;
                                    z17 = z19;
                                    function29 = function219;
                                    jVar2 = jVar3;
                                } else {
                                    h0VarA0.E();
                                    function28 = function22;
                                    function29 = function26;
                                    cVar2 = cVar;
                                    hVar2 = hVar;
                                    m5Var2 = m5Var;
                                    fVar2 = fVar;
                                    pVar2 = pVar;
                                    function210 = function27;
                                    m6Var2 = m6Var;
                                    j5Var2 = j5Var;
                                    j40Var2 = j40Var;
                                    g8Var2 = g8Var;
                                    jVar2 = jVar;
                                    h0Var2 = h0VarA0;
                                    z15 = z13;
                                    z16 = z14;
                                    v4Var3 = v4Var2;
                                    v40Var2 = bVar;
                                    g0Var3 = g0Var2;
                                    function33 = function32;
                                    function211 = function2;
                                    function212 = function23;
                                    function213 = function24;
                                    function214 = function25;
                                    z17 = z12;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return wq.j(qVar, g0Var3, z15, z16, v4Var3, v40Var2, function33, function211, function28, function212, function213, function214, function29, z17, cVar2, hVar2, m5Var2, fVar2, pVar2, function210, m6Var2, j5Var2, j40Var2, g8Var2, jVar2, i10, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i33 = i31 | 24576;
                            i34 = i13 & 32768;
                            if (i34 != 0) {
                            }
                            i35 = i13 & 65536;
                            if (i35 != 0) {
                            }
                            i36 = i13 & 131072;
                            if (i36 != 0) {
                            }
                            if ((i11 & 100663296) == 0) {
                            }
                            i37 = i13 & 524288;
                            if (i37 != 0) {
                            }
                            if ((i12 & 6) == 0) {
                            }
                            if ((i12 & 48) == 0) {
                            }
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            if ((i12 & 3072) == 0) {
                            }
                            int i502 = i38;
                            i39 = i13 & 16777216;
                            if (i39 != 0) {
                            }
                            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i22 = i21;
                        i23 = i13 & 1024;
                        if (i23 == 0) {
                        }
                        i26 = i13 & 2048;
                        if (i26 == 0) {
                        }
                        int i472 = i25;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                        }
                        i30 = i13 & 8192;
                        if (i30 == 0) {
                        }
                        i32 = i13 & 16384;
                        if (i32 != 0) {
                        }
                        i34 = i13 & 32768;
                        if (i34 != 0) {
                        }
                        i35 = i13 & 65536;
                        if (i35 != 0) {
                        }
                        i36 = i13 & 131072;
                        if (i36 != 0) {
                        }
                        if ((i11 & 100663296) == 0) {
                        }
                        i37 = i13 & 524288;
                        if (i37 != 0) {
                        }
                        if ((i12 & 6) == 0) {
                        }
                        if ((i12 & 48) == 0) {
                        }
                        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        if ((i12 & 3072) == 0) {
                        }
                        int i5022 = i38;
                        i39 = i13 & 16777216;
                        if (i39 != 0) {
                        }
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i20 = i19;
                    i21 = i13 & 512;
                    if (i21 != 0) {
                    }
                    i22 = i21;
                    i23 = i13 & 1024;
                    if (i23 == 0) {
                    }
                    i26 = i13 & 2048;
                    if (i26 == 0) {
                    }
                    int i4722 = i25;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    i30 = i13 & 8192;
                    if (i30 == 0) {
                    }
                    i32 = i13 & 16384;
                    if (i32 != 0) {
                    }
                    i34 = i13 & 32768;
                    if (i34 != 0) {
                    }
                    i35 = i13 & 65536;
                    if (i35 != 0) {
                    }
                    i36 = i13 & 131072;
                    if (i36 != 0) {
                    }
                    if ((i11 & 100663296) == 0) {
                    }
                    i37 = i13 & 524288;
                    if (i37 != 0) {
                    }
                    if ((i12 & 6) == 0) {
                    }
                    if ((i12 & 48) == 0) {
                    }
                    if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    if ((i12 & 3072) == 0) {
                    }
                    int i50222 = i38;
                    i39 = i13 & 16777216;
                    if (i39 != 0) {
                    }
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z14 = z11;
                if ((i10 & 24576) != 0) {
                }
                if ((i10 & n.c.f61245m) != 0) {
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
                i20 = i19;
                i21 = i13 & 512;
                if (i21 != 0) {
                }
                i22 = i21;
                i23 = i13 & 1024;
                if (i23 == 0) {
                }
                i26 = i13 & 2048;
                if (i26 == 0) {
                }
                int i47222 = i25;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                i30 = i13 & 8192;
                if (i30 == 0) {
                }
                i32 = i13 & 16384;
                if (i32 != 0) {
                }
                i34 = i13 & 32768;
                if (i34 != 0) {
                }
                i35 = i13 & 65536;
                if (i35 != 0) {
                }
                i36 = i13 & 131072;
                if (i36 != 0) {
                }
                if ((i11 & 100663296) == 0) {
                }
                i37 = i13 & 524288;
                if (i37 != 0) {
                }
                if ((i12 & 6) == 0) {
                }
                if ((i12 & 48) == 0) {
                }
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                if ((i12 & 3072) == 0) {
                }
                int i502222 = i38;
                i39 = i13 & 16777216;
                if (i39 != 0) {
                }
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            i16 = i13 & 8;
            int i462 = 1024;
            if (i16 != 0) {
            }
            z14 = z11;
            if ((i10 & 24576) != 0) {
            }
            if ((i10 & n.c.f61245m) != 0) {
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
            i20 = i19;
            i21 = i13 & 512;
            if (i21 != 0) {
            }
            i22 = i21;
            i23 = i13 & 1024;
            if (i23 == 0) {
            }
            i26 = i13 & 2048;
            if (i26 == 0) {
            }
            int i472222 = i25;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            i30 = i13 & 8192;
            if (i30 == 0) {
            }
            i32 = i13 & 16384;
            if (i32 != 0) {
            }
            i34 = i13 & 32768;
            if (i34 != 0) {
            }
            i35 = i13 & 65536;
            if (i35 != 0) {
            }
            i36 = i13 & 131072;
            if (i36 != 0) {
            }
            if ((i11 & 100663296) == 0) {
            }
            i37 = i13 & 524288;
            if (i37 != 0) {
            }
            if ((i12 & 6) == 0) {
            }
            if ((i12 & 48) == 0) {
            }
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            if ((i12 & 3072) == 0) {
            }
            int i5022222 = i38;
            i39 = i13 & 16777216;
            if (i39 != 0) {
            }
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        z13 = z10;
        i16 = i13 & 8;
        int i4622 = 1024;
        if (i16 != 0) {
        }
        z14 = z11;
        if ((i10 & 24576) != 0) {
        }
        if ((i10 & n.c.f61245m) != 0) {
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
        i20 = i19;
        i21 = i13 & 512;
        if (i21 != 0) {
        }
        i22 = i21;
        i23 = i13 & 1024;
        if (i23 == 0) {
        }
        i26 = i13 & 2048;
        if (i26 == 0) {
        }
        int i4722222 = i25;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        i30 = i13 & 8192;
        if (i30 == 0) {
        }
        i32 = i13 & 16384;
        if (i32 != 0) {
        }
        i34 = i13 & 32768;
        if (i34 != 0) {
        }
        i35 = i13 & 65536;
        if (i35 != 0) {
        }
        i36 = i13 & 131072;
        if (i36 != 0) {
        }
        if ((i11 & 100663296) == 0) {
        }
        i37 = i13 & 524288;
        if (i37 != 0) {
        }
        if ((i12 & 6) == 0) {
        }
        if ((i12 & 48) == 0) {
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i12 & 3072) == 0) {
        }
        int i50222222 = i38;
        i39 = i13 & 16777216;
        if (i39 != 0) {
        }
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i33 & 306783379) == 306783378 && (i40 & 9363) == 9362) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14, final int i15) {
        androidx.compose.ui.text.input.y0 y0Var2;
        int i16;
        Function1<? super androidx.compose.ui.text.input.y0, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i17;
        boolean z14;
        int i18;
        boolean z15;
        androidx.compose.ui.text.v4 v4Var2;
        int i19;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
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
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z16;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z17;
        final int i42;
        final int i43;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z18;
        final boolean z19;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.k5 k5VarA;
        int i44;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        boolean z20;
        int i45;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.k5 k5Var3;
        boolean z21;
        int i46;
        int i47;
        int i48;
        androidx.compose.foundation.interaction.j jVar3;
        j40 j40VarJ;
        androidx.compose.ui.text.input.j1 j1Var3;
        boolean z22;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2057288437);
        if ((i15 & 1) != 0) {
            i16 = i12 | 6;
            y0Var2 = y0Var;
        } else {
            y0Var2 = y0Var;
            if ((i12 & 6) == 0) {
                i16 = (h0VarA0.M(y0Var2) ? 4 : 2) | i12;
            } else {
                i16 = i12;
            }
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i12 & 48) == 0) {
                i16 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i49 = i15 & 4;
        if (i49 != 0) {
            i16 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i17 = i15 & 8;
            if (i17 == 0) {
                i16 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    z14 = z10;
                    i16 |= h0VarA0.P(z14) ? 2048 : 1024;
                }
                i18 = i15 & 16;
                if (i18 != 0) {
                    i16 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z15 = z11;
                        i16 |= h0VarA0.P(z15) ? 16384 : 8192;
                    }
                    if ((i12 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i16 |= ((i15 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i19 = i15 & 64;
                    if (i19 == 0) {
                        i16 |= 1572864;
                        function28 = function2;
                    } else {
                        function28 = function2;
                        if ((i12 & 1572864) == 0) {
                            i16 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                        }
                    }
                    i20 = i15 & 128;
                    if (i20 == 0) {
                        i16 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        i16 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                    }
                    i21 = i15 & 256;
                    if (i21 == 0) {
                        i16 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i22 = i21;
                            i16 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i23 = i15 & 512;
                        if (i23 != 0) {
                            i16 |= 805306368;
                        } else {
                            if ((i12 & 805306368) == 0) {
                                i24 = i23;
                                i16 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                            }
                            i25 = i15 & 1024;
                            if (i25 == 0) {
                                i27 = i13 | 6;
                                i26 = i25;
                            } else if ((i13 & 6) == 0) {
                                i26 = i25;
                                i27 = i13 | (h0VarA0.t0(function25) ? 4 : 2);
                            } else {
                                i26 = i25;
                                i27 = i13;
                            }
                            i28 = i15 & 2048;
                            if (i28 == 0) {
                                i27 |= 48;
                                i29 = i28;
                            } else if ((i13 & 48) == 0) {
                                i29 = i28;
                                i27 |= h0VarA0.t0(function26) ? 32 : 16;
                            } else {
                                i29 = i28;
                            }
                            int i50 = i27;
                            i30 = i15 & 4096;
                            if (i30 == 0) {
                                i31 = i50 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i51 = i50;
                                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i51 |= h0VarA0.t0(function27) ? 256 : 128;
                                }
                                i31 = i51;
                            }
                            i32 = i15 & 8192;
                            if (i32 == 0) {
                                i33 = i31 | 3072;
                            } else {
                                int i52 = i31;
                                if ((i13 & 3072) == 0) {
                                    i33 = i52 | (h0VarA0.P(z12) ? 2048 : 1024);
                                } else {
                                    i33 = i52;
                                }
                            }
                            i34 = i15 & 16384;
                            if (i34 != 0) {
                                i35 = i33;
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.M(j1Var) ? 16384 : 8192;
                                }
                                i36 = i15 & 32768;
                                if (i36 != 0) {
                                    i35 |= n.c.f61245m;
                                } else if ((i13 & n.c.f61245m) == 0) {
                                    i35 |= h0VarA0.M(m5Var) ? 131072 : 65536;
                                }
                                i37 = i15 & 65536;
                                if (i37 != 0) {
                                    i35 |= 1572864;
                                } else if ((i13 & 1572864) == 0) {
                                    i35 |= h0VarA0.M(k5Var) ? 1048576 : 524288;
                                }
                                i38 = i15 & 131072;
                                if (i38 != 0) {
                                    i35 |= 12582912;
                                } else if ((i13 & 12582912) == 0) {
                                    i35 |= h0VarA0.P(z13) ? 8388608 : 4194304;
                                }
                                if ((i13 & 100663296) == 0) {
                                    i35 |= ((i15 & 262144) == 0 && h0VarA0.T(i10)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i39 = i15 & 524288;
                                if (i39 != 0) {
                                    i35 |= 805306368;
                                } else if ((i13 & 805306368) == 0) {
                                    i35 |= h0VarA0.T(i11) ? 536870912 : 268435456;
                                }
                                i40 = i15 & 1048576;
                                if (i40 != 0) {
                                    i41 = i14 | 6;
                                } else if ((i14 & 6) == 0) {
                                    i41 = i14 | (h0VarA0.M(jVar) ? 4 : 2);
                                } else {
                                    i41 = i14;
                                }
                                if ((i14 & 48) == 0) {
                                    i41 |= ((i15 & 2097152) == 0 && h0VarA0.M(j5Var)) ? 32 : 16;
                                }
                                if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i41 |= ((i15 & 4194304) == 0 && h0VarA0.M(j40Var)) ? 256 : 128;
                                }
                                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        if (i49 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i17 != 0) {
                                            z14 = true;
                                        }
                                        if (i18 != 0) {
                                            z15 = false;
                                        }
                                        if ((i15 & 32) != 0) {
                                            i16 &= -458753;
                                            v4Var2 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                        }
                                        if (i19 != 0) {
                                            function28 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = i20 != 0 ? null : function22;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = i22 != 0 ? null : function23;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = i24 != 0 ? null : function24;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i26 != 0 ? null : function25;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function227 = i29 != 0 ? null : function26;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function228 = i30 != 0 ? null : function27;
                                        boolean z23 = i32 != 0 ? false : z12;
                                        androidx.compose.ui.text.input.j1 j1VarC = i34 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i36 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if (i37 != 0) {
                                            androidx.compose.foundation.text.k5.f14699g.getClass();
                                            k5VarA = androidx.compose.foundation.text.k5.a();
                                        } else {
                                            k5VarA = k5Var;
                                        }
                                        boolean z24 = i38 != 0 ? false : z13;
                                        if ((i15 & 262144) != 0) {
                                            i44 = z24 ? 1 : Integer.MAX_VALUE;
                                            i35 &= -234881025;
                                        } else {
                                            i44 = i10;
                                        }
                                        int i53 = i39 != 0 ? 1 : i11;
                                        androidx.compose.foundation.interaction.j jVar5 = i40 == 0 ? jVar : null;
                                        androidx.compose.ui.graphics.j5 j5VarS = (i15 & 2097152) != 0 ? nq.f25238a.s(h0VarA0, 6) : j5Var;
                                        if ((i15 & 4194304) != 0) {
                                            j5Var3 = j5VarS;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            function220 = function226;
                                            function221 = function227;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z24;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = nq.f25238a.j(h0VarA0, 6);
                                            j1Var3 = j1VarC;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            z20 = z23;
                                        } else {
                                            j5Var3 = j5VarS;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            z20 = z23;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z24;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = j40Var;
                                            j1Var3 = j1VarC;
                                        }
                                        z22 = z15;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 32) != 0) {
                                            i16 &= -458753;
                                        }
                                        if ((i15 & 262144) != 0) {
                                            i35 &= -234881025;
                                        }
                                        function216 = function22;
                                        function217 = function23;
                                        function218 = function24;
                                        function220 = function25;
                                        function221 = function26;
                                        function222 = function27;
                                        j1Var3 = j1Var;
                                        m5Var3 = m5Var;
                                        k5Var3 = k5Var;
                                        z21 = z13;
                                        i46 = i10;
                                        i47 = i11;
                                        jVar3 = jVar;
                                        j5Var3 = j5Var;
                                        j40VarJ = j40Var;
                                        z22 = z15;
                                        v4Var4 = v4Var2;
                                        function219 = function28;
                                        i45 = i35;
                                        i48 = 0;
                                        z20 = z12;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(2057288437, i16, i45, "androidx.compose.material3.OutlinedTextField (OutlinedTextField.kt:560)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(-502250010);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(1369271057);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(1369277167);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40VarJ.f0(z14, z20, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i48).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    boolean z25 = z14;
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(-2094276683, true, new c(g0Var4, function219, z20, j40VarJ, y0Var2, function12, z25, z22, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, k5Var3, z21, i46, i47, j1Var3, jVar4, function216, function217, function218, function220, function221, function222, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    function211 = function219;
                                    z16 = z20;
                                    z18 = z25;
                                    z19 = z22;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var3;
                                    z17 = z21;
                                    i42 = i46;
                                    i43 = i47;
                                    j1Var2 = j1Var3;
                                    function212 = function216;
                                    function29 = function217;
                                    function213 = function218;
                                    function214 = function220;
                                    function215 = function221;
                                    j5Var2 = j5Var3;
                                    jVar2 = jVar3;
                                    j40Var2 = j40VarJ;
                                    function210 = function222;
                                } else {
                                    h0VarA0.E();
                                    function29 = function23;
                                    function210 = function27;
                                    z16 = z12;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    k5Var2 = k5Var;
                                    z17 = z13;
                                    i42 = i10;
                                    i43 = i11;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    j40Var2 = j40Var;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var2;
                                    z18 = z14;
                                    z19 = z15;
                                    v4Var3 = v4Var2;
                                    function211 = function28;
                                    function212 = function22;
                                    function213 = function24;
                                    function214 = function25;
                                    function215 = function26;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return wq.l(y0Var, function1, g0Var3, z18, z19, v4Var3, function211, function212, function29, function213, function214, function215, function210, z16, j1Var2, m5Var2, k5Var2, z17, i42, i43, jVar2, j5Var2, j40Var2, i12, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 = i33 | 24576;
                            i36 = i15 & 32768;
                            if (i36 != 0) {
                            }
                            i37 = i15 & 65536;
                            if (i37 != 0) {
                            }
                            i38 = i15 & 131072;
                            if (i38 != 0) {
                            }
                            if ((i13 & 100663296) == 0) {
                            }
                            i39 = i15 & 524288;
                            if (i39 != 0) {
                            }
                            i40 = i15 & 1048576;
                            if (i40 != 0) {
                            }
                            if ((i14 & 48) == 0) {
                            }
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i24 = i23;
                        i25 = i15 & 1024;
                        if (i25 == 0) {
                        }
                        i28 = i15 & 2048;
                        if (i28 == 0) {
                        }
                        int i502 = i27;
                        i30 = i15 & 4096;
                        if (i30 == 0) {
                        }
                        i32 = i15 & 8192;
                        if (i32 == 0) {
                        }
                        i34 = i15 & 16384;
                        if (i34 != 0) {
                        }
                        i36 = i15 & 32768;
                        if (i36 != 0) {
                        }
                        i37 = i15 & 65536;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 131072;
                        if (i38 != 0) {
                        }
                        if ((i13 & 100663296) == 0) {
                        }
                        i39 = i15 & 524288;
                        if (i39 != 0) {
                        }
                        i40 = i15 & 1048576;
                        if (i40 != 0) {
                        }
                        if ((i14 & 48) == 0) {
                        }
                        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i22 = i21;
                    i23 = i15 & 512;
                    if (i23 != 0) {
                    }
                    i24 = i23;
                    i25 = i15 & 1024;
                    if (i25 == 0) {
                    }
                    i28 = i15 & 2048;
                    if (i28 == 0) {
                    }
                    int i5022 = i27;
                    i30 = i15 & 4096;
                    if (i30 == 0) {
                    }
                    i32 = i15 & 8192;
                    if (i32 == 0) {
                    }
                    i34 = i15 & 16384;
                    if (i34 != 0) {
                    }
                    i36 = i15 & 32768;
                    if (i36 != 0) {
                    }
                    i37 = i15 & 65536;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 131072;
                    if (i38 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    i39 = i15 & 524288;
                    if (i39 != 0) {
                    }
                    i40 = i15 & 1048576;
                    if (i40 != 0) {
                    }
                    if ((i14 & 48) == 0) {
                    }
                    if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z15 = z11;
                if ((i12 & n.c.f61245m) != 0) {
                }
                i19 = i15 & 64;
                if (i19 == 0) {
                }
                i20 = i15 & 128;
                if (i20 == 0) {
                }
                i21 = i15 & 256;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i15 & 512;
                if (i23 != 0) {
                }
                i24 = i23;
                i25 = i15 & 1024;
                if (i25 == 0) {
                }
                i28 = i15 & 2048;
                if (i28 == 0) {
                }
                int i50222 = i27;
                i30 = i15 & 4096;
                if (i30 == 0) {
                }
                i32 = i15 & 8192;
                if (i32 == 0) {
                }
                i34 = i15 & 16384;
                if (i34 != 0) {
                }
                i36 = i15 & 32768;
                if (i36 != 0) {
                }
                i37 = i15 & 65536;
                if (i37 != 0) {
                }
                i38 = i15 & 131072;
                if (i38 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                i39 = i15 & 524288;
                if (i39 != 0) {
                }
                i40 = i15 & 1048576;
                if (i40 != 0) {
                }
                if ((i14 & 48) == 0) {
                }
                if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z14 = z10;
            i18 = i15 & 16;
            if (i18 != 0) {
            }
            z15 = z11;
            if ((i12 & n.c.f61245m) != 0) {
            }
            i19 = i15 & 64;
            if (i19 == 0) {
            }
            i20 = i15 & 128;
            if (i20 == 0) {
            }
            i21 = i15 & 256;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i15 & 512;
            if (i23 != 0) {
            }
            i24 = i23;
            i25 = i15 & 1024;
            if (i25 == 0) {
            }
            i28 = i15 & 2048;
            if (i28 == 0) {
            }
            int i502222 = i27;
            i30 = i15 & 4096;
            if (i30 == 0) {
            }
            i32 = i15 & 8192;
            if (i32 == 0) {
            }
            i34 = i15 & 16384;
            if (i34 != 0) {
            }
            i36 = i15 & 32768;
            if (i36 != 0) {
            }
            i37 = i15 & 65536;
            if (i37 != 0) {
            }
            i38 = i15 & 131072;
            if (i38 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            i39 = i15 & 524288;
            if (i39 != 0) {
            }
            i40 = i15 & 1048576;
            if (i40 != 0) {
            }
            if ((i14 & 48) == 0) {
            }
            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i17 = i15 & 8;
        if (i17 == 0) {
        }
        z14 = z10;
        i18 = i15 & 16;
        if (i18 != 0) {
        }
        z15 = z11;
        if ((i12 & n.c.f61245m) != 0) {
        }
        i19 = i15 & 64;
        if (i19 == 0) {
        }
        i20 = i15 & 128;
        if (i20 == 0) {
        }
        i21 = i15 & 256;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i15 & 512;
        if (i23 != 0) {
        }
        i24 = i23;
        i25 = i15 & 1024;
        if (i25 == 0) {
        }
        i28 = i15 & 2048;
        if (i28 == 0) {
        }
        int i5022222 = i27;
        i30 = i15 & 4096;
        if (i30 == 0) {
        }
        i32 = i15 & 8192;
        if (i32 == 0) {
        }
        i34 = i15 & 16384;
        if (i34 != 0) {
        }
        i36 = i15 & 32768;
        if (i36 != 0) {
        }
        i37 = i15 & 65536;
        if (i37 != 0) {
        }
        i38 = i15 & 131072;
        if (i38 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        i39 = i15 & 524288;
        if (i39 != 0) {
        }
        i40 = i15 & 1048576;
        if (i40 != 0) {
        }
        if ((i14 & 48) == 0) {
        }
        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14, final int i15) {
        String str2;
        int i16;
        Function1<? super String, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i17;
        boolean z14;
        int i18;
        boolean z15;
        androidx.compose.ui.text.v4 v4Var2;
        int i19;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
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
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final boolean z16;
        final androidx.compose.ui.text.input.j1 j1Var2;
        final androidx.compose.foundation.text.m5 m5Var2;
        final androidx.compose.foundation.text.k5 k5Var2;
        final boolean z17;
        final int i42;
        final int i43;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z18;
        final boolean z19;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.k5 k5VarA;
        int i44;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218;
        androidx.compose.ui.text.v4 v4Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        boolean z20;
        int i45;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        androidx.compose.foundation.text.m5 m5Var3;
        androidx.compose.foundation.text.k5 k5Var3;
        boolean z21;
        int i46;
        int i47;
        int i48;
        androidx.compose.foundation.interaction.j jVar3;
        j40 j40VarJ;
        androidx.compose.ui.text.input.j1 j1Var3;
        boolean z22;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1901501544);
        if ((i15 & 1) != 0) {
            i16 = i12 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i12 & 6) == 0) {
                i16 = (h0VarA0.M(str2) ? 4 : 2) | i12;
            } else {
                i16 = i12;
            }
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i12 & 48) == 0) {
                i16 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i49 = i15 & 4;
        if (i49 != 0) {
            i16 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i17 = i15 & 8;
            if (i17 == 0) {
                i16 |= 3072;
            } else {
                if ((i12 & 3072) == 0) {
                    z14 = z10;
                    i16 |= h0VarA0.P(z14) ? 2048 : 1024;
                }
                i18 = i15 & 16;
                if (i18 != 0) {
                    i16 |= 24576;
                } else {
                    if ((i12 & 24576) == 0) {
                        z15 = z11;
                        i16 |= h0VarA0.P(z15) ? 16384 : 8192;
                    }
                    if ((i12 & n.c.f61245m) != 0) {
                        v4Var2 = v4Var;
                        i16 |= ((i15 & 32) == 0 && h0VarA0.M(v4Var2)) ? 131072 : 65536;
                    } else {
                        v4Var2 = v4Var;
                    }
                    i19 = i15 & 64;
                    if (i19 == 0) {
                        i16 |= 1572864;
                        function28 = function2;
                    } else {
                        function28 = function2;
                        if ((i12 & 1572864) == 0) {
                            i16 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                        }
                    }
                    i20 = i15 & 128;
                    if (i20 == 0) {
                        i16 |= 12582912;
                    } else if ((i12 & 12582912) == 0) {
                        i16 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                    }
                    i21 = i15 & 256;
                    if (i21 == 0) {
                        i16 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i22 = i21;
                            i16 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i23 = i15 & 512;
                        if (i23 != 0) {
                            i16 |= 805306368;
                        } else {
                            if ((i12 & 805306368) == 0) {
                                i24 = i23;
                                i16 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                            }
                            i25 = i15 & 1024;
                            if (i25 == 0) {
                                i27 = i13 | 6;
                                i26 = i25;
                            } else if ((i13 & 6) == 0) {
                                i26 = i25;
                                i27 = i13 | (h0VarA0.t0(function25) ? 4 : 2);
                            } else {
                                i26 = i25;
                                i27 = i13;
                            }
                            i28 = i15 & 2048;
                            if (i28 == 0) {
                                i27 |= 48;
                                i29 = i28;
                            } else if ((i13 & 48) == 0) {
                                i29 = i28;
                                i27 |= h0VarA0.t0(function26) ? 32 : 16;
                            } else {
                                i29 = i28;
                            }
                            int i50 = i27;
                            i30 = i15 & 4096;
                            if (i30 == 0) {
                                i31 = i50 | androidx.media3.exoplayer.i5.R0;
                            } else {
                                int i51 = i50;
                                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i51 |= h0VarA0.t0(function27) ? 256 : 128;
                                }
                                i31 = i51;
                            }
                            i32 = i15 & 8192;
                            if (i32 == 0) {
                                i33 = i31 | 3072;
                            } else {
                                int i52 = i31;
                                if ((i13 & 3072) == 0) {
                                    i33 = i52 | (h0VarA0.P(z12) ? 2048 : 1024);
                                } else {
                                    i33 = i52;
                                }
                            }
                            i34 = i15 & 16384;
                            if (i34 != 0) {
                                i35 = i33;
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.M(j1Var) ? 16384 : 8192;
                                }
                                i36 = i15 & 32768;
                                if (i36 != 0) {
                                    i35 |= n.c.f61245m;
                                } else if ((i13 & n.c.f61245m) == 0) {
                                    i35 |= h0VarA0.M(m5Var) ? 131072 : 65536;
                                }
                                i37 = i15 & 65536;
                                if (i37 != 0) {
                                    i35 |= 1572864;
                                } else if ((i13 & 1572864) == 0) {
                                    i35 |= h0VarA0.M(k5Var) ? 1048576 : 524288;
                                }
                                i38 = i15 & 131072;
                                if (i38 != 0) {
                                    i35 |= 12582912;
                                } else if ((i13 & 12582912) == 0) {
                                    i35 |= h0VarA0.P(z13) ? 8388608 : 4194304;
                                }
                                if ((i13 & 100663296) == 0) {
                                    i35 |= ((i15 & 262144) == 0 && h0VarA0.T(i10)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i39 = i15 & 524288;
                                if (i39 != 0) {
                                    i35 |= 805306368;
                                } else if ((i13 & 805306368) == 0) {
                                    i35 |= h0VarA0.T(i11) ? 536870912 : 268435456;
                                }
                                i40 = i15 & 1048576;
                                if (i40 != 0) {
                                    i41 = i14 | 6;
                                } else if ((i14 & 6) == 0) {
                                    i41 = i14 | (h0VarA0.M(jVar) ? 4 : 2);
                                } else {
                                    i41 = i14;
                                }
                                if ((i14 & 48) == 0) {
                                    i41 |= ((i15 & 2097152) == 0 && h0VarA0.M(j5Var)) ? 32 : 16;
                                }
                                if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    i41 |= ((i15 & 4194304) == 0 && h0VarA0.M(j40Var)) ? 256 : 128;
                                }
                                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        if (i49 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i17 != 0) {
                                            z14 = true;
                                        }
                                        if (i18 != 0) {
                                            z15 = false;
                                        }
                                        if ((i15 & 32) != 0) {
                                            i16 &= -458753;
                                            v4Var2 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                        }
                                        if (i19 != 0) {
                                            function28 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = i20 != 0 ? null : function22;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = i22 != 0 ? null : function23;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = i24 != 0 ? null : function24;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = i26 != 0 ? null : function25;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function227 = i29 != 0 ? null : function26;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function228 = i30 != 0 ? null : function27;
                                        boolean z23 = i32 != 0 ? false : z12;
                                        androidx.compose.ui.text.input.j1 j1VarC = i34 != 0 ? androidx.compose.ui.text.input.j1.f36709a.c() : j1Var;
                                        if (i36 != 0) {
                                            androidx.compose.foundation.text.m5.f14781h.getClass();
                                            m5VarA = androidx.compose.foundation.text.m5.a();
                                        } else {
                                            m5VarA = m5Var;
                                        }
                                        if (i37 != 0) {
                                            androidx.compose.foundation.text.k5.f14699g.getClass();
                                            k5VarA = androidx.compose.foundation.text.k5.a();
                                        } else {
                                            k5VarA = k5Var;
                                        }
                                        boolean z24 = i38 != 0 ? false : z13;
                                        if ((i15 & 262144) != 0) {
                                            i44 = z24 ? 1 : Integer.MAX_VALUE;
                                            i35 &= -234881025;
                                        } else {
                                            i44 = i10;
                                        }
                                        int i53 = i39 != 0 ? 1 : i11;
                                        androidx.compose.foundation.interaction.j jVar5 = i40 == 0 ? jVar : null;
                                        androidx.compose.ui.graphics.j5 j5VarS = (i15 & 2097152) != 0 ? nq.f25238a.s(h0VarA0, 6) : j5Var;
                                        if ((i15 & 4194304) != 0) {
                                            j5Var3 = j5VarS;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            function220 = function226;
                                            function221 = function227;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z24;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = nq.f25238a.j(h0VarA0, 6);
                                            j1Var3 = j1VarC;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            z20 = z23;
                                        } else {
                                            j5Var3 = j5VarS;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            z20 = z23;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z24;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = j40Var;
                                            j1Var3 = j1VarC;
                                        }
                                        z22 = z15;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 32) != 0) {
                                            i16 &= -458753;
                                        }
                                        if ((i15 & 262144) != 0) {
                                            i35 &= -234881025;
                                        }
                                        function216 = function22;
                                        function217 = function23;
                                        function218 = function24;
                                        function220 = function25;
                                        function221 = function26;
                                        function222 = function27;
                                        j1Var3 = j1Var;
                                        m5Var3 = m5Var;
                                        k5Var3 = k5Var;
                                        z21 = z13;
                                        i46 = i10;
                                        i47 = i11;
                                        jVar3 = jVar;
                                        j5Var3 = j5Var;
                                        j40VarJ = j40Var;
                                        z22 = z15;
                                        v4Var4 = v4Var2;
                                        function219 = function28;
                                        i45 = i35;
                                        i48 = 0;
                                        z20 = z12;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1901501544, i16, i45, "androidx.compose.material3.OutlinedTextField (OutlinedTextField.kt:393)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(1310051731);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(1981921732);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(1981927842);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40VarJ.f0(z14, z20, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i48).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    boolean z25 = z14;
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(1874034984, true, new b(g0Var4, function219, z20, j40VarJ, str2, function12, z25, z22, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, k5Var3, z21, i46, i47, j1Var3, jVar4, function216, function217, function218, function220, function221, function222, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    function211 = function219;
                                    z16 = z20;
                                    z18 = z25;
                                    z19 = z22;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var3;
                                    z17 = z21;
                                    i42 = i46;
                                    i43 = i47;
                                    j1Var2 = j1Var3;
                                    function212 = function216;
                                    function29 = function217;
                                    function213 = function218;
                                    function214 = function220;
                                    function215 = function221;
                                    j5Var2 = j5Var3;
                                    jVar2 = jVar3;
                                    j40Var2 = j40VarJ;
                                    function210 = function222;
                                } else {
                                    h0VarA0.E();
                                    function29 = function23;
                                    function210 = function27;
                                    z16 = z12;
                                    j1Var2 = j1Var;
                                    m5Var2 = m5Var;
                                    k5Var2 = k5Var;
                                    z17 = z13;
                                    i42 = i10;
                                    i43 = i11;
                                    jVar2 = jVar;
                                    j5Var2 = j5Var;
                                    j40Var2 = j40Var;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var2;
                                    z18 = z14;
                                    z19 = z15;
                                    v4Var3 = v4Var2;
                                    function211 = function28;
                                    function212 = function22;
                                    function213 = function24;
                                    function214 = function25;
                                    function215 = function26;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return wq.k(str, function1, g0Var3, z18, z19, v4Var3, function211, function212, function29, function213, function214, function215, function210, z16, j1Var2, m5Var2, k5Var2, z17, i42, i43, jVar2, j5Var2, j40Var2, i12, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 = i33 | 24576;
                            i36 = i15 & 32768;
                            if (i36 != 0) {
                            }
                            i37 = i15 & 65536;
                            if (i37 != 0) {
                            }
                            i38 = i15 & 131072;
                            if (i38 != 0) {
                            }
                            if ((i13 & 100663296) == 0) {
                            }
                            i39 = i15 & 524288;
                            if (i39 != 0) {
                            }
                            i40 = i15 & 1048576;
                            if (i40 != 0) {
                            }
                            if ((i14 & 48) == 0) {
                            }
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i24 = i23;
                        i25 = i15 & 1024;
                        if (i25 == 0) {
                        }
                        i28 = i15 & 2048;
                        if (i28 == 0) {
                        }
                        int i502 = i27;
                        i30 = i15 & 4096;
                        if (i30 == 0) {
                        }
                        i32 = i15 & 8192;
                        if (i32 == 0) {
                        }
                        i34 = i15 & 16384;
                        if (i34 != 0) {
                        }
                        i36 = i15 & 32768;
                        if (i36 != 0) {
                        }
                        i37 = i15 & 65536;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 131072;
                        if (i38 != 0) {
                        }
                        if ((i13 & 100663296) == 0) {
                        }
                        i39 = i15 & 524288;
                        if (i39 != 0) {
                        }
                        i40 = i15 & 1048576;
                        if (i40 != 0) {
                        }
                        if ((i14 & 48) == 0) {
                        }
                        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i22 = i21;
                    i23 = i15 & 512;
                    if (i23 != 0) {
                    }
                    i24 = i23;
                    i25 = i15 & 1024;
                    if (i25 == 0) {
                    }
                    i28 = i15 & 2048;
                    if (i28 == 0) {
                    }
                    int i5022 = i27;
                    i30 = i15 & 4096;
                    if (i30 == 0) {
                    }
                    i32 = i15 & 8192;
                    if (i32 == 0) {
                    }
                    i34 = i15 & 16384;
                    if (i34 != 0) {
                    }
                    i36 = i15 & 32768;
                    if (i36 != 0) {
                    }
                    i37 = i15 & 65536;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 131072;
                    if (i38 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    i39 = i15 & 524288;
                    if (i39 != 0) {
                    }
                    i40 = i15 & 1048576;
                    if (i40 != 0) {
                    }
                    if ((i14 & 48) == 0) {
                    }
                    if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z15 = z11;
                if ((i12 & n.c.f61245m) != 0) {
                }
                i19 = i15 & 64;
                if (i19 == 0) {
                }
                i20 = i15 & 128;
                if (i20 == 0) {
                }
                i21 = i15 & 256;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i15 & 512;
                if (i23 != 0) {
                }
                i24 = i23;
                i25 = i15 & 1024;
                if (i25 == 0) {
                }
                i28 = i15 & 2048;
                if (i28 == 0) {
                }
                int i50222 = i27;
                i30 = i15 & 4096;
                if (i30 == 0) {
                }
                i32 = i15 & 8192;
                if (i32 == 0) {
                }
                i34 = i15 & 16384;
                if (i34 != 0) {
                }
                i36 = i15 & 32768;
                if (i36 != 0) {
                }
                i37 = i15 & 65536;
                if (i37 != 0) {
                }
                i38 = i15 & 131072;
                if (i38 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                i39 = i15 & 524288;
                if (i39 != 0) {
                }
                i40 = i15 & 1048576;
                if (i40 != 0) {
                }
                if ((i14 & 48) == 0) {
                }
                if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z14 = z10;
            i18 = i15 & 16;
            if (i18 != 0) {
            }
            z15 = z11;
            if ((i12 & n.c.f61245m) != 0) {
            }
            i19 = i15 & 64;
            if (i19 == 0) {
            }
            i20 = i15 & 128;
            if (i20 == 0) {
            }
            i21 = i15 & 256;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i15 & 512;
            if (i23 != 0) {
            }
            i24 = i23;
            i25 = i15 & 1024;
            if (i25 == 0) {
            }
            i28 = i15 & 2048;
            if (i28 == 0) {
            }
            int i502222 = i27;
            i30 = i15 & 4096;
            if (i30 == 0) {
            }
            i32 = i15 & 8192;
            if (i32 == 0) {
            }
            i34 = i15 & 16384;
            if (i34 != 0) {
            }
            i36 = i15 & 32768;
            if (i36 != 0) {
            }
            i37 = i15 & 65536;
            if (i37 != 0) {
            }
            i38 = i15 & 131072;
            if (i38 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            i39 = i15 & 524288;
            if (i39 != 0) {
            }
            i40 = i15 & 1048576;
            if (i40 != 0) {
            }
            if ((i14 & 48) == 0) {
            }
            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i17 = i15 & 8;
        if (i17 == 0) {
        }
        z14 = z10;
        i18 = i15 & 16;
        if (i18 != 0) {
        }
        z15 = z11;
        if ((i12 & n.c.f61245m) != 0) {
        }
        i19 = i15 & 64;
        if (i19 == 0) {
        }
        i20 = i15 & 128;
        if (i20 == 0) {
        }
        i21 = i15 & 256;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i15 & 512;
        if (i23 != 0) {
        }
        i24 = i23;
        i25 = i15 & 1024;
        if (i25 == 0) {
        }
        i28 = i15 & 2048;
        if (i28 == 0) {
        }
        int i5022222 = i27;
        i30 = i15 & 4096;
        if (i30 == 0) {
        }
        i32 = i15 & 8192;
        if (i32 == 0) {
        }
        i34 = i15 & 16384;
        if (i34 != 0) {
        }
        i36 = i15 & 32768;
        if (i36 != 0) {
        }
        i37 = i15 & 65536;
        if (i37 != 0) {
        }
        i38 = i15 & 131072;
        if (i38 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        i39 = i15 & 524288;
        if (i39 != 0) {
        }
        i40 = i15 & 1048576;
        if (i40 != 0) {
        }
        if ((i14 & 48) == 0) {
        }
        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i35 & 306783379) == 306783378 && (i41 & org.objectweb.asm.w.H2) == 146) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, v40 v40Var, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, Function2 function27, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        g(qVar, g0Var, z10, z11, v4Var, v40Var, function3, function2, function22, function23, function24, function25, function26, z12, cVar, hVar, m5Var, fVar, pVar, function27, m6Var, j5Var, j40Var, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, int i12, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        i(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, function25, function26, function27, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, j40Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, int i12, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        h(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, function25, function26, function27, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, j40Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:283:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x065c  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, final boolean z10, @qd.l v40 v40Var, @qd.l androidx.compose.material3.internal.o2 o2Var, @qd.l final Function1<? super o0.n, Unit> function1, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28, @qd.l androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.foundation.layout.g8 g8Var2;
        Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.foundation.layout.g8 g8Var3;
        final v40 v40Var2;
        int i14;
        int i15;
        int i16;
        e.c cVar;
        float f10;
        e.c cVar2;
        androidx.compose.ui.g0 g0Var2;
        e.c cVar3;
        boolean z11;
        Object objR0;
        final androidx.compose.material3.internal.o2 o2Var2 = o2Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(753699262);
        if ((i10 & 6) == 0) {
            i12 = i10 | (h0VarA0.M(g0Var) ? 4 : 2);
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
        if ((i10 & n.c.f61245m) == 0) {
            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function25) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.M(v40Var) ? 536870912 : 268435456;
        }
        int i17 = i12;
        if ((i11 & 6) == 0) {
            i13 = i11 | ((i11 & 8) == 0 ? h0VarA0.M(o2Var2) : h0VarA0.t0(o2Var2) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function27) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.t0(function28) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            g8Var2 = g8Var;
            i13 |= h0VarA0.M(g8Var2) ? 16384 : 8192;
        } else {
            g8Var2 = g8Var;
        }
        int i18 = i13;
        if (h0VarA0.r(((i17 & 306783379) == 306783378 && (i18 & 9363) == 9362) ? false : true, i17 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(753699262, i17, i18, "androidx.compose.material3.OutlinedTextFieldLayout (OutlinedTextField.kt:659)");
            }
            float fR = androidx.compose.material3.internal.b4.R(h0VarA0, 0);
            int i19 = i18 & 14;
            boolean zR = ((i18 & org.objectweb.asm.w.Y1) == 32) | ((234881024 & i17) == 67108864) | ((1879048192 & i17) == 536870912) | (i19 == 4 || ((i18 & 8) != 0 && h0VarA0.M(o2Var2))) | ((i18 & 57344) == 16384) | h0VarA0.R(fR);
            Object objR02 = h0VarA0.r0();
            if (zR || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                i14 = i18;
                i15 = i17;
                h0Var2 = h0VarA0;
                g8Var3 = g8Var2;
                objR02 = new er(function1, z10, v40Var, o2Var2, g8Var3, fR, null);
                v40Var2 = v40Var;
                h0Var2.h0(objR02);
            } else {
                i14 = i18;
                i15 = i17;
                h0Var2 = h0VarA0;
                g8Var3 = g8Var2;
                v40Var2 = v40Var;
            }
            er erVar = (er) objR02;
            androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var2.f0(androidx.compose.ui.platform.o1.u());
            int iJ = androidx.compose.runtime.a0.j(h0Var2, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var2.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var2, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var2.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var2.A();
            if (h0Var2.Y()) {
                h0Var2.z0(function0B);
            } else {
                h0Var2.v();
            }
            androidx.compose.runtime.q9.o(h0Var2, erVar, aVar.f());
            androidx.compose.runtime.q9.o(h0Var2, z0VarU, aVar.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar.c();
            if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var2, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0Var2, g0VarN, aVar.g());
            function27.invoke(h0Var2, Integer.valueOf((i14 >> 6) & 14));
            if (function23 != null) {
                h0Var2.N(2145628269);
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Leading").w3(dk.f21437c);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var2, g0VarW3);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B2);
                } else {
                    h0Var2.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var2, f1VarK, h0Var2, z0VarU2);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var2, iJ2, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN2, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i15 >> 12) & 14, function23, h0Var2);
            } else {
                h0Var2.N(2145874285);
                h0Var2.J();
            }
            if (function24 != null) {
                h0Var2.N(2145917003);
                androidx.compose.ui.g0 g0VarW32 = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Trailing").w3(dk.f21437c);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var2, g0VarW32);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B3);
                } else {
                    h0Var2.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK2, h0Var2, z0VarU3);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0Var2, iJ3, function2A2);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN3, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i15 >> 15) & 14, function24, h0Var2);
            } else {
                h0Var2.N(2146164941);
                h0Var2.J();
            }
            float fO = androidx.compose.foundation.layout.d8.o(g8Var3, xVar);
            float fN = androidx.compose.foundation.layout.d8.n(g8Var3, xVar);
            if (function23 != null) {
                fO -= fR;
                i16 = 0;
                float f11 = 0;
                if (fO < f11) {
                    fO = f11;
                }
            } else {
                i16 = 0;
            }
            float f12 = fO;
            if (function24 != null) {
                fN -= fR;
                float f13 = i16;
                if (fN < f13) {
                    fN = f13;
                }
            }
            if (function25 != null) {
                h0Var2.N(2146868920);
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Prefix"), androidx.compose.material3.internal.b4.H(), 0.0f, 2, null), null, false, 3, null), f12, 0.0f, androidx.compose.material3.internal.b4.J(), 0.0f, 10, null);
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0Var2, g0VarW);
                cVar = null;
                Function0<androidx.compose.ui.node.g> function0B4 = aVar.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B4);
                } else {
                    h0Var2.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK3, h0Var2, z0VarU4);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0Var2, iJ4, function2A3);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN4, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i15 >> 18) & 14, function25, h0Var2);
            } else {
                cVar = null;
                h0Var2.N(2147196621);
                h0Var2.J();
            }
            if (function26 != null) {
                h0Var2.N(2147239866);
                e.c cVar4 = cVar;
                f10 = fN;
                androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Suffix"), androidx.compose.material3.internal.b4.H(), 0.0f, 2, cVar4), cVar4, false, 3, cVar4), androidx.compose.material3.internal.b4.J(), 0.0f, f10, 0.0f, 10, null);
                androidx.compose.ui.layout.f1 f1VarK4 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ5 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU5 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0Var2, g0VarW2);
                Function0<androidx.compose.ui.node.g> function0B5 = aVar.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B5);
                } else {
                    h0Var2.v();
                }
                Function2 function2A4 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK4, h0Var2, z0VarU5);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ5))) {
                    androidx.compose.material.o.a(iJ5, h0Var2, iJ5, function2A4);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN5, aVar.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i15 >> 21) & 14, function26, h0Var2);
                cVar2 = null;
            } else {
                f10 = fN;
                cVar2 = cVar;
                h0Var2.N(-2147401651);
                h0Var2.J();
            }
            androidx.compose.ui.g0 g0VarW4 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW5 = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(g0VarW4, androidx.compose.material3.internal.b4.H(), 0.0f, 2, cVar2), cVar2, false, 3, cVar2), function25 == null ? f12 : 0, 0.0f, function26 == null ? f10 : 0, 0.0f, 10, null);
            if (function3 != null) {
                h0Var2.N(-2147031666);
                function32 = function3;
                function32.r(androidx.compose.ui.layout.n0.b(g0VarW4, "Hint").w3(g0VarW5), h0Var2, Integer.valueOf((i15 >> 3) & org.objectweb.asm.w.Y1));
                h0Var2.J();
            } else {
                function32 = function3;
                h0Var2.N(-2146940371);
                h0Var2.J();
            }
            androidx.compose.ui.g0 g0VarW33 = androidx.compose.ui.layout.n0.b(g0VarW4, "TextField").w3(g0VarW5);
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK5 = androidx.compose.foundation.layout.c0.k(aVar2.C(), true);
            int iJ6 = androidx.compose.runtime.a0.j(h0Var2, 0);
            androidx.compose.runtime.z0 z0VarU6 = h0Var2.u();
            androidx.compose.ui.g0 g0VarN6 = androidx.compose.ui.n.n(h0Var2, g0VarW33);
            Function0<androidx.compose.ui.node.g> function0B6 = aVar.b();
            if (h0Var2.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var2.A();
            if (h0Var2.Y()) {
                h0Var2.z0(function0B6);
            } else {
                h0Var2.v();
            }
            Function2 function2A5 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK5, h0Var2, z0VarU6);
            if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ6))) {
                androidx.compose.material.o.a(iJ6, h0Var2, iJ6, function2A5);
            }
            androidx.compose.runtime.q9.o(h0Var2, g0VarN6, aVar.g());
            function2.invoke(h0Var2, Integer.valueOf((i15 >> 3) & 14));
            h0Var2.y();
            if (v40Var2 instanceof v40.a) {
                g0VarW4 = androidx.compose.foundation.layout.d8.w(g0VarW4, androidx.compose.material3.internal.b4.D(), 0.0f, androidx.compose.material3.internal.b4.D(), androidx.compose.material3.internal.b4.C(), 2, null);
                g0Var2 = g0VarW4;
            } else {
                g0Var2 = g0VarW4;
            }
            if (function22 != null) {
                h0Var2.N(-2146287790);
                if (i19 != 4) {
                    if ((i14 & 8) != 0) {
                        o2Var2 = o2Var;
                        if (h0Var2.t0(o2Var2)) {
                        }
                        objR0 = h0Var2.r0();
                        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function0() { // from class: androidx.compose.material3.tq
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return wq.n(o2Var2);
                                }
                            };
                            h0Var2.h0(objR0);
                        }
                        androidx.compose.ui.g0 g0VarW34 = androidx.compose.ui.layout.n0.b(androidx.compose.foundation.layout.u9.F(androidx.compose.material3.internal.b4.S(g0Var2, (Function0) objR0), null, false, 3, null), "Label").w3(g0VarW4);
                        androidx.compose.ui.layout.f1 f1VarK6 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                        int iJ7 = androidx.compose.runtime.a0.j(h0Var2, 0);
                        androidx.compose.runtime.z0 z0VarU7 = h0Var2.u();
                        androidx.compose.ui.g0 g0VarN7 = androidx.compose.ui.n.n(h0Var2, g0VarW34);
                        Function0<androidx.compose.ui.node.g> function0B7 = aVar.b();
                        if (h0Var2.b0() != null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0Var2.A();
                        if (h0Var2.Y()) {
                            h0Var2.z0(function0B7);
                        } else {
                            h0Var2.v();
                        }
                        Function2 function2A6 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK6, h0Var2, z0VarU7);
                        if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ7))) {
                            androidx.compose.material.o.a(iJ7, h0Var2, iJ7, function2A6);
                        }
                        androidx.compose.runtime.q9.o(h0Var2, g0VarN7, aVar.g());
                        function29 = function22;
                        androidx.compose.foundation.text.contextmenu.internal.s0.a((i15 >> 9) & 14, function29, h0Var2);
                        cVar3 = null;
                    } else {
                        o2Var2 = o2Var;
                    }
                    z11 = false;
                    objR0 = h0Var2.r0();
                    if (z11) {
                        objR0 = new Function0() { // from class: androidx.compose.material3.tq
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return wq.n(o2Var2);
                            }
                        };
                        h0Var2.h0(objR0);
                        androidx.compose.ui.g0 g0VarW342 = androidx.compose.ui.layout.n0.b(androidx.compose.foundation.layout.u9.F(androidx.compose.material3.internal.b4.S(g0Var2, (Function0) objR0), null, false, 3, null), "Label").w3(g0VarW4);
                        androidx.compose.ui.layout.f1 f1VarK62 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                        int iJ72 = androidx.compose.runtime.a0.j(h0Var2, 0);
                        androidx.compose.runtime.z0 z0VarU72 = h0Var2.u();
                        androidx.compose.ui.g0 g0VarN72 = androidx.compose.ui.n.n(h0Var2, g0VarW342);
                        Function0<androidx.compose.ui.node.g> function0B72 = aVar.b();
                        if (h0Var2.b0() != null) {
                        }
                    }
                } else {
                    o2Var2 = o2Var;
                }
                z11 = true;
                objR0 = h0Var2.r0();
                if (z11) {
                }
            } else {
                function29 = function22;
                o2Var2 = o2Var;
                cVar3 = null;
                h0Var2.N(-2145892819);
                h0Var2.J();
            }
            if (function28 != null) {
                h0Var2.N(-2145844304);
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.layout.n0.b(g0Var2, "Supporting"), androidx.compose.material3.internal.b4.G(), 0.0f, 2, cVar3), cVar3, false, 3, cVar3), n40.L(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                androidx.compose.ui.layout.f1 f1VarK7 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ8 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU8 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN8 = androidx.compose.ui.n.n(h0Var2, g0VarQ);
                Function0<androidx.compose.ui.node.g> function0B8 = aVar.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B8);
                } else {
                    h0Var2.v();
                }
                Function2 function2A7 = androidx.compose.material.n.a(aVar, h0Var2, f1VarK7, h0Var2, z0VarU8);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ8))) {
                    androidx.compose.material.o.a(iJ8, h0Var2, iJ8, function2A7);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN8, aVar.g());
                function210 = function28;
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 9) & 14, function210, h0Var2);
            } else {
                function210 = function28;
                h0Var2.N(-2145508915);
                h0Var2.J();
            }
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function32 = function3;
            function29 = function22;
            function210 = function28;
            h0Var2 = h0VarA0;
            g8Var3 = g8Var2;
            v40Var2 = v40Var;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = function29;
            final Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
            final androidx.compose.foundation.layout.g8 g8Var4 = g8Var3;
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function210;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.uq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return wq.o(g0Var, function2, function33, function211, function23, function24, function25, function26, z10, v40Var2, o2Var2, function1, function27, function212, g8Var4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.i n(androidx.compose.material3.internal.o2 o2Var) {
        return androidx.compose.ui.unit.i.d(androidx.compose.ui.util.f.r(androidx.compose.material3.internal.b4.H(), androidx.compose.material3.internal.b4.F(), o2Var.invoke()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.g0 g0Var, Function2 function2, Function3 function3, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, Function1 function1, Function2 function27, Function2 function28, androidx.compose.foundation.layout.g8 g8Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(g0Var, function2, function3, function22, function23, function24, function25, function26, z10, v40Var, o2Var, function1, function27, function28, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function0<o0.n> function0, @qd.l final e.b bVar, @qd.l final androidx.compose.foundation.layout.g8 g8Var) {
        return androidx.compose.ui.draw.q.d(g0Var, new Function1() { // from class: androidx.compose.material3.qq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return wq.q(function0, g8Var, bVar, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Function0 function0, androidx.compose.foundation.layout.g8 g8Var, e.b bVar, androidx.compose.ui.graphics.drawscope.c cVar) {
        long jY = ((o0.n) function0.invoke()).y();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
        if (fIntBitsToFloat > 0.0f) {
            float fVa = cVar.va(f28536a);
            float fA = bVar.a(MathKt.L0(fIntBitsToFloat), MathKt.L0((Float.intBitsToFloat((int) (cVar.e() >> 32)) - r8) - cVar.va(g8Var.c(cVar.getLayoutDirection()))), cVar.getLayoutDirection()) + cVar.va(g8Var.b(cVar.getLayoutDirection()));
            float f10 = 2;
            float f11 = fIntBitsToFloat / f10;
            float f12 = fA + f11;
            float f13 = (f12 - f11) - fVa;
            float f14 = f13 < 0.0f ? 0.0f : f13;
            float f15 = f12 + f11 + fVa;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() >> 32));
            float f16 = f15 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f15;
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jY & 4294967295L));
            float f17 = (-fIntBitsToFloat3) / f10;
            float f18 = fIntBitsToFloat3 / f10;
            androidx.compose.ui.graphics.g2.f32486b.getClass();
            int i10 = androidx.compose.ui.graphics.g2.f32487c;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().b(f14, f17, f16, f18, i10);
                cVar.d6();
            } finally {
                androidx.compose.animation.f1.a(dVarJ5, jE);
            }
        } else {
            cVar.d6();
        }
        return Unit.f107790a;
    }
}