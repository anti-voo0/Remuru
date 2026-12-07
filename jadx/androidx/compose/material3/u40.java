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

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¥\u0003\u00104\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010\"\u001a\u00020!28\b\u0002\u0010)\u001a2\u0012\u0004\u0012\u00020$\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010%0\u0011¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\r\u0018\u00010#¢\u0006\u0002\b\u000f2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b4\u00105\u001aÚ\u0002\u0010A\u001a\u00020\r2\u0006\u00107\u001a\u0002062\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\bA\u0010B\u001aÚ\u0002\u0010D\u001a\u00020\r2\u0006\u00107\u001a\u00020C2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u0002092\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020>2\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.H\u0007¢\u0006\u0004\bD\u0010E\u001aö\u0001\u0010N\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010F\u001a\r\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0019\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e2\u0013\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\u0011\u0010K\u001a\r\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e2\u0013\u0010L\u001a\u000f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0002\b\u000e2\u0006\u0010M\u001a\u000200H\u0001¢\u0006\u0004\bN\u0010O\"\u001a\u0010U\u001a\u00020P8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "onTextLayout", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "f", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Landroidx/compose/foundation/text/input/p;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;IIII)V", "", "value", "onValueChange", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "Landroidx/compose/foundation/text/k5;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)V", "Landroidx/compose/ui/text/input/y0;", "g", "(Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;ZIILandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/runtime/h0;IIII)V", "textField", "leading", "trailing", "Landroidx/compose/material3/internal/o2;", "labelProgress", "container", "supporting", "paddingValues", "l", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/v40;Landroidx/compose/material3/internal/o2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "o", "()F", "TextFieldWithLabelVerticalPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1663:1\n75#2:1664\n75#2:1673\n75#2:1682\n75#2:1697\n1282#3,6:1665\n1282#3,6:1674\n1282#3,6:1683\n1282#3,6:1691\n1282#3,6:1893\n646#4:1671\n635#4:1672\n646#4:1680\n635#4:1681\n646#4:1689\n635#4:1690\n79#5,6:1698\n86#5,3:1713\n89#5,2:1722\n79#5,6:1734\n86#5,3:1749\n89#5,2:1758\n93#5:1763\n79#5,6:1774\n86#5,3:1789\n89#5,2:1798\n93#5:1803\n79#5,6:1821\n86#5,3:1836\n89#5,2:1845\n93#5:1850\n79#5,6:1862\n86#5,3:1877\n89#5,2:1886\n93#5:1891\n79#5,6:1909\n86#5,3:1924\n89#5,2:1933\n93#5:1938\n79#5,6:1952\n86#5,3:1967\n89#5,2:1976\n93#5:1981\n79#5,6:1993\n86#5,3:2008\n89#5,2:2017\n93#5:2022\n93#5:2026\n347#6,9:1704\n356#6:1724\n347#6,9:1740\n356#6,3:1760\n347#6,9:1780\n356#6,3:1800\n347#6,9:1827\n356#6,3:1847\n347#6,9:1868\n356#6,3:1888\n347#6,9:1915\n356#6,3:1935\n347#6,9:1958\n356#6,3:1978\n347#6,9:1999\n356#6,3:2019\n357#6,2:2024\n4206#7,6:1716\n4206#7,6:1752\n4206#7,6:1792\n4206#7,6:1839\n4206#7,6:1880\n4206#7,6:1927\n4206#7,6:1970\n4206#7,6:2011\n70#8:1725\n68#8,8:1726\n77#8:1764\n70#8:1765\n68#8,8:1766\n77#8:1804\n70#8:1811\n67#8,9:1812\n77#8:1851\n70#8:1852\n67#8,9:1853\n77#8:1892\n70#8:1899\n67#8,9:1900\n77#8:1939\n70#8:1942\n67#8,9:1943\n77#8:1982\n70#8:1983\n67#8,9:1984\n77#8:2023\n52#9:1805\n52#9:1808\n113#10:1806\n152#10:1807\n113#10:1809\n152#10:1810\n113#10:1940\n113#10:1941\n113#10:2027\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt\n*L\n262#1:1664\n425#1:1673\n575#1:1682\n690#1:1697\n290#1:1665,6\n445#1:1674,6\n595#1:1683,6\n675#1:1691,6\n767#1:1893,6\n293#1:1671\n293#1:1672\n448#1:1680\n448#1:1681\n598#1:1689\n598#1:1690\n691#1:1698,6\n691#1:1713,3\n691#1:1722,2\n700#1:1734,6\n700#1:1749,3\n700#1:1758,2\n700#1:1763\n708#1:1774,6\n708#1:1789,3\n708#1:1798,2\n708#1:1803\n734#1:1821,6\n734#1:1836,3\n734#1:1845,2\n734#1:1850\n744#1:1862,6\n744#1:1877,3\n744#1:1886,2\n744#1:1891\n765#1:1909,6\n765#1:1924,3\n765#1:1933,2\n765#1:1938\n788#1:1952,6\n788#1:1967,3\n788#1:1976,2\n788#1:1981\n797#1:1993,6\n797#1:2008,3\n797#1:2017,2\n797#1:2022\n691#1:2026\n691#1:1704,9\n691#1:1724\n700#1:1740,9\n700#1:1760,3\n708#1:1780,9\n708#1:1800,3\n734#1:1827,9\n734#1:1847,3\n744#1:1868,9\n744#1:1888,3\n765#1:1915,9\n765#1:1935,3\n788#1:1958,9\n788#1:1978,3\n797#1:1999,9\n797#1:2019,3\n691#1:2024,2\n691#1:1716,6\n700#1:1752,6\n708#1:1792,6\n734#1:1839,6\n744#1:1880,6\n765#1:1927,6\n788#1:1970,6\n797#1:2011,6\n700#1:1725\n700#1:1726,8\n700#1:1764\n708#1:1765\n708#1:1766,8\n708#1:1804\n734#1:1811\n734#1:1812,9\n734#1:1851\n744#1:1852\n744#1:1853,9\n744#1:1892\n765#1:1899\n765#1:1900,9\n765#1:1939\n788#1:1942\n788#1:1943,9\n788#1:1982\n797#1:1983\n797#1:1984,9\n797#1:2023\n722#1:1805\n728#1:1808\n722#1:1806\n722#1:1807\n728#1:1809\n728#1:1810\n781#1:1940\n782#1:1941\n1662#1:2027\n*E\n"})
public final class u40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f27722a = 8;

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1663:1\n51#2:1664\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$1\n*L\n304#1:1664\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j40 f27725c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f27726d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f27727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f27728f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f27729g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27730h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ v40 f27731i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f27732j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27733k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27734l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27735m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27736n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27737o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27738p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f27739q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f27740r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.c f27741s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f27742t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f27743u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.f f27744v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> f27745w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f27746x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27747y;

        /* JADX INFO: renamed from: androidx.compose.material3.u40$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0202a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f27748a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f27749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f27750c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ j40 f27751d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f27752e;

            C0202a(boolean z10, boolean z11, androidx.compose.foundation.interaction.j jVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
                this.f27748a = z10;
                this.f27749b = z11;
                this.f27750c = jVar;
                this.f27751d = j40Var;
                this.f27752e = j5Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-2009308227, i10, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:339)");
                }
                n40.f25086a.d(this.f27748a, this.f27749b, this.f27750c, null, this.f27751d, this.f27752e, 0.0f, 0.0f, h0Var, 100663296, 200);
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
        a(androidx.compose.ui.g0 g0Var, boolean z10, j40 j40Var, androidx.compose.foundation.text.input.q qVar, boolean z11, androidx.compose.foundation.text.input.p pVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.interaction.j jVar, v40 v40Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, androidx.compose.foundation.layout.g8 g8Var, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var) {
            this.f27723a = g0Var;
            this.f27724b = z10;
            this.f27725c = j40Var;
            this.f27726d = qVar;
            this.f27727e = z11;
            this.f27728f = pVar;
            this.f27729g = hVar;
            this.f27730h = jVar;
            this.f27731i = v40Var;
            this.f27732j = function3;
            this.f27733k = function2;
            this.f27734l = function22;
            this.f27735m = function23;
            this.f27736n = function24;
            this.f27737o = function25;
            this.f27738p = function26;
            this.f27739q = g8Var;
            this.f27740r = z12;
            this.f27741s = cVar;
            this.f27742t = v4Var;
            this.f27743u = m5Var;
            this.f27744v = fVar;
            this.f27745w = function27;
            this.f27746x = m6Var;
            this.f27747y = j5Var;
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
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(484558238, i10, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:299)");
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(this.f27723a, this.f27724b, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            n40 n40Var = n40.f25086a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, n40Var.x(), n40Var.w());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f27725c.f(this.f27724b), null);
            androidx.compose.foundation.text.input.q qVar = this.f27726d;
            boolean z10 = this.f27727e;
            androidx.compose.foundation.text.input.p pVar = this.f27728f;
            androidx.compose.foundation.text.input.h hVar = this.f27729g;
            androidx.compose.foundation.interaction.j jVar = this.f27730h;
            v40 v40Var = this.f27731i;
            Function3<w40, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f27732j;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f27733k;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f27734l;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f27735m;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f27736n;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function25 = this.f27737o;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function26 = this.f27738p;
            boolean z11 = this.f27724b;
            j40 j40Var = this.f27725c;
            androidx.compose.foundation.text.b1.C(this.f27726d, g0VarA2, this.f27727e, this.f27740r, this.f27741s, this.f27742t, this.f27743u, this.f27744v, this.f27728f, this.f27745w, this.f27730h, l5Var, this.f27729g, n40Var.p(qVar, z10, pVar, hVar, jVar, v40Var, function3, function2, function22, function23, function24, function25, function26, z11, j40Var, this.f27739q, androidx.compose.runtime.internal.a0.e(-2009308227, true, new C0202a(z10, z11, jVar, j40Var, this.f27747y), h0Var, 54), h0Var, 0, 14155776, 0), this.f27746x, h0Var, 0, 0, 0);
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

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$3\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1663:1\n51#2:1664\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$3\n*L\n459#1:1664\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j40 f27755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f27756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f27757e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f27758f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f27759g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f27760h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f27761i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.k5 f27762j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f27763k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f27764l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f27765m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.j1 f27766n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27767o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27768p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27769q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27770r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27771s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27772t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27773u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27774v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27775w;

        /* JADX INFO: compiled from: TextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f27776a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f27777b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f27778c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.j1 f27779d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f27780e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f27781f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27782g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27783h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27784i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27785j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27786k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27787l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27788m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f27789n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ j40 f27790o;

            /* JADX WARN: Multi-variable type inference failed */
            a(String str, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var) {
                this.f27776a = str;
                this.f27777b = z10;
                this.f27778c = z11;
                this.f27779d = j1Var;
                this.f27780e = jVar;
                this.f27781f = z12;
                this.f27782g = function2;
                this.f27783h = function22;
                this.f27784i = function23;
                this.f27785j = function24;
                this.f27786k = function25;
                this.f27787l = function26;
                this.f27788m = function27;
                this.f27789n = j5Var;
                this.f27790o = j40Var;
            }

            @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
            @androidx.compose.runtime.q
            public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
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
                    androidx.compose.runtime.j0.Q(1451491557, i11, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:478)");
                }
                n40.f25086a.h(this.f27776a, function2, this.f27777b, this.f27778c, this.f27779d, this.f27780e, this.f27781f, this.f27782g, this.f27783h, this.f27784i, this.f27785j, this.f27786k, this.f27787l, this.f27788m, this.f27789n, this.f27790o, null, null, h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 100663296, n.c.f61245m);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
                d(function2, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, boolean z10, j40 j40Var, String str, Function1<? super String, Unit> function1, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var) {
            this.f27753a = g0Var;
            this.f27754b = z10;
            this.f27755c = j40Var;
            this.f27756d = str;
            this.f27757e = function1;
            this.f27758f = z11;
            this.f27759g = z12;
            this.f27760h = v4Var;
            this.f27761i = m5Var;
            this.f27762j = k5Var;
            this.f27763k = z13;
            this.f27764l = i10;
            this.f27765m = i11;
            this.f27766n = j1Var;
            this.f27767o = jVar;
            this.f27768p = function2;
            this.f27769q = function22;
            this.f27770r = function23;
            this.f27771s = function24;
            this.f27772t = function25;
            this.f27773u = function26;
            this.f27774v = function27;
            this.f27775w = j5Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1459735400, i10, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:454)");
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(this.f27753a, this.f27754b, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            n40 n40Var = n40.f25086a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, n40Var.x(), n40Var.w());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f27755c.f(this.f27754b), null);
            String str = this.f27756d;
            Function1<String, Unit> function1 = this.f27757e;
            boolean z10 = this.f27758f;
            boolean z11 = this.f27759g;
            androidx.compose.ui.text.v4 v4Var = this.f27760h;
            androidx.compose.foundation.text.m5 m5Var = this.f27761i;
            androidx.compose.foundation.text.k5 k5Var = this.f27762j;
            boolean z12 = this.f27763k;
            int i11 = this.f27764l;
            int i12 = this.f27765m;
            androidx.compose.ui.text.input.j1 j1Var = this.f27766n;
            androidx.compose.foundation.interaction.j jVar = this.f27767o;
            androidx.compose.foundation.text.b1.G(str, function1, g0VarA2, z10, z11, v4Var, m5Var, k5Var, z12, i11, i12, j1Var, null, jVar, l5Var, androidx.compose.runtime.internal.a0.e(1451491557, true, new a(str, z10, z12, j1Var, jVar, this.f27754b, this.f27768p, this.f27769q, this.f27770r, this.f27771s, this.f27772t, this.f27773u, this.f27774v, this.f27775w, this.f27755c), h0Var, 54), h0Var, 0, n.c.f61245m, 4096);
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

    /* JADX INFO: compiled from: TextField.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$5\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,1663:1\n51#2:1664\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldKt$TextField$5\n*L\n609#1:1664\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f27791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f27792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j40 f27793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.y0 f27794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.text.input.y0, Unit> f27795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f27796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f27797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f27798h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.m5 f27799i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.k5 f27800j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f27801k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f27802l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f27803m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.j1 f27804n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f27805o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27806p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27807q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27808r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27809s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27810t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27811u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27812v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f27813w;

        /* JADX INFO: compiled from: TextField.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.y0 f27814a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f27815b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f27816c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.text.input.j1 f27817d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f27818e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f27819f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27820g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27821h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27822i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27823j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27824k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27825l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27826m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.graphics.j5 f27827n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ j40 f27828o;

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.ui.text.input.y0 y0Var, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var) {
                this.f27814a = y0Var;
                this.f27815b = z10;
                this.f27816c = z11;
                this.f27817d = j1Var;
                this.f27818e = jVar;
                this.f27819f = z12;
                this.f27820g = function2;
                this.f27821h = function22;
                this.f27822i = function23;
                this.f27823j = function24;
                this.f27824k = function25;
                this.f27825l = function26;
                this.f27826m = function27;
                this.f27827n = j5Var;
                this.f27828o = j40Var;
            }

            @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
            @androidx.compose.runtime.q
            public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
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
                    androidx.compose.runtime.j0.Q(-609710734, i11, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:628)");
                }
                n40.f25086a.h(this.f27814a.m(), function2, this.f27815b, this.f27816c, this.f27817d, this.f27818e, this.f27819f, this.f27820g, this.f27821h, this.f27822i, this.f27823j, this.f27824k, this.f27825l, this.f27826m, this.f27827n, this.f27828o, null, null, h0Var, (i11 << 3) & org.objectweb.asm.w.Y1, 100663296, n.c.f61245m);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
                d(function2, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.g0 g0Var, boolean z10, j40 j40Var, androidx.compose.ui.text.input.y0 y0Var, Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, androidx.compose.ui.graphics.j5 j5Var) {
            this.f27791a = g0Var;
            this.f27792b = z10;
            this.f27793c = j40Var;
            this.f27794d = y0Var;
            this.f27795e = function1;
            this.f27796f = z11;
            this.f27797g = z12;
            this.f27798h = v4Var;
            this.f27799i = m5Var;
            this.f27800j = k5Var;
            this.f27801k = z13;
            this.f27802l = i10;
            this.f27803m = i11;
            this.f27804n = j1Var;
            this.f27805o = jVar;
            this.f27806p = function2;
            this.f27807q = function22;
            this.f27808r = function23;
            this.f27809s = function24;
            this.f27810t = function25;
            this.f27811u = function26;
            this.f27812v = function27;
            this.f27813w = j5Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-306109195, i10, -1, "androidx.compose.material3.TextField.<anonymous> (TextField.kt:604)");
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.material3.internal.b4.A(this.f27791a, this.f27792b, androidx.compose.material3.internal.m3.b(i0.c.f33540d, h0Var, 0));
            n40 n40Var = n40.f25086a;
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.foundation.layout.u9.a(g0VarA, n40Var.x(), n40Var.w());
            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(this.f27793c.f(this.f27792b), null);
            androidx.compose.ui.text.input.y0 y0Var = this.f27794d;
            Function1<androidx.compose.ui.text.input.y0, Unit> function1 = this.f27795e;
            boolean z10 = this.f27796f;
            boolean z11 = this.f27797g;
            androidx.compose.ui.text.v4 v4Var = this.f27798h;
            androidx.compose.foundation.text.m5 m5Var = this.f27799i;
            androidx.compose.foundation.text.k5 k5Var = this.f27800j;
            boolean z12 = this.f27801k;
            int i11 = this.f27802l;
            int i12 = this.f27803m;
            androidx.compose.ui.text.input.j1 j1Var = this.f27804n;
            androidx.compose.foundation.interaction.j jVar = this.f27805o;
            androidx.compose.foundation.text.b1.E(y0Var, function1, g0VarA2, z10, z11, v4Var, m5Var, k5Var, z12, i11, i12, j1Var, null, jVar, l5Var, androidx.compose.runtime.internal.a0.e(-609710734, true, new a(y0Var, z10, z12, j1Var, jVar, this.f27792b, this.f27806p, this.f27807q, this.f27808r, this.f27809s, this.f27810t, this.f27811u, this.f27812v, this.f27813w, this.f27793c), h0Var, 54), h0Var, 0, n.c.f61245m, 4096);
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
    /* JADX WARN: Removed duplicated region for block: B:392:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:397:? A[RETURN, SYNTHETIC] */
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
    public static final void f(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z12, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m androidx.compose.foundation.text.input.p pVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function27, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12, final int i13) {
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
        final boolean z15;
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
        final boolean z16;
        final boolean z17;
        final androidx.compose.ui.text.v4 v4Var3;
        final v40 v40Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final androidx.compose.foundation.text.input.c cVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.text.m5 m5VarA;
        androidx.compose.foundation.text.input.p pVarA;
        j40 j40Var3;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.layout.g8 g8Var3;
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
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        int i43;
        androidx.compose.foundation.interaction.j jVar3;
        v40 v40Var3;
        boolean z19;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.foundation.text.input.p pVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        boolean z20;
        androidx.compose.foundation.interaction.j jVar4;
        int i44;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1717599650);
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
                                        boolean z21 = i30 != 0 ? false : z12;
                                        androidx.compose.foundation.text.input.c cVar4 = i32 != 0 ? null : cVar;
                                        androidx.compose.foundation.text.input.h hVar3 = i34 != 0 ? null : hVar;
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
                                        androidx.compose.ui.graphics.j5 j5VarA = (i13 & 2097152) != 0 ? n40.f25086a.A(h0VarA0, 6) : j5Var;
                                        j40 j40VarJ = (i13 & 4194304) != 0 ? n40.f25086a.j(h0VarA0, 6) : j40Var;
                                        androidx.compose.foundation.layout.g8 g8VarO = (i13 & 8388608) != 0 ? (function32 == null || (bVar instanceof v40.a)) ? n40.o(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : n40.m(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : g8Var;
                                        if (i39 != 0) {
                                            androidx.compose.ui.g0 g0Var5 = g0Var2;
                                            j40Var3 = j40VarJ;
                                            v4Var4 = v4Var2;
                                            g0Var4 = g0Var5;
                                            j5Var3 = j5VarA;
                                            g8Var3 = g8VarO;
                                            cVar3 = cVar4;
                                            z18 = z14;
                                            hVar2 = hVar3;
                                            m5Var3 = m5VarA;
                                            fVar3 = fVar4;
                                            function215 = function228;
                                            m6Var3 = m6VarF;
                                            i41 = -1717599650;
                                            i42 = 0;
                                            function216 = function222;
                                            function217 = function223;
                                            function218 = function224;
                                            function219 = function226;
                                            function220 = function227;
                                            i43 = i33;
                                            jVar3 = null;
                                        } else {
                                            androidx.compose.ui.g0 g0Var6 = g0Var2;
                                            j40Var3 = j40VarJ;
                                            v4Var4 = v4Var2;
                                            g0Var4 = g0Var6;
                                            j5Var3 = j5VarA;
                                            g8Var3 = g8VarO;
                                            cVar3 = cVar4;
                                            z18 = z14;
                                            hVar2 = hVar3;
                                            m5Var3 = m5VarA;
                                            fVar3 = fVar4;
                                            function215 = function228;
                                            m6Var3 = m6VarF;
                                            i41 = -1717599650;
                                            i42 = 0;
                                            function216 = function222;
                                            function217 = function223;
                                            function218 = function224;
                                            function219 = function226;
                                            function220 = function227;
                                            i43 = i33;
                                            jVar3 = jVar;
                                        }
                                        v40Var3 = bVar;
                                        z19 = z21;
                                        function34 = function32;
                                        pVar3 = pVarA;
                                        function221 = function225;
                                        z20 = z13;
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
                                        function216 = function2;
                                        function217 = function22;
                                        function218 = function23;
                                        function221 = function24;
                                        function219 = function25;
                                        function220 = function26;
                                        cVar3 = cVar;
                                        hVar2 = hVar;
                                        m5Var3 = m5Var;
                                        fVar3 = fVar;
                                        function215 = function27;
                                        m6Var3 = m6Var;
                                        j5Var3 = j5Var;
                                        g8Var3 = g8Var;
                                        jVar3 = jVar;
                                        i42 = 0;
                                        z20 = z13;
                                        z18 = z14;
                                        v4Var4 = v4Var2;
                                        v40Var3 = bVar;
                                        g0Var4 = g0Var2;
                                        function34 = function32;
                                        i43 = i33;
                                        i41 = -1717599650;
                                        z19 = z12;
                                        pVar3 = pVar;
                                        j40Var3 = j40Var;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i41, i14, i43, "androidx.compose.material3.TextField (TextField.kt:287)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(1230824445);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(-1345769958);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(-1345763848);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40Var3.f0(z20, z19, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i42).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40Var3.M()), androidx.compose.runtime.internal.a0.e(484558238, true, new a(g0Var4, z19, j40Var3, qVar2, z20, pVar3, hVar2, jVar4, v40Var3, function34, function216, function217, function218, function221, function219, function220, g8Var3, z18, cVar3, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, fVar3, function215, m6Var3, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    z16 = z20;
                                    v40Var2 = v40Var3;
                                    function33 = function34;
                                    function211 = function216;
                                    function28 = function217;
                                    function212 = function218;
                                    function29 = function220;
                                    z17 = z18;
                                    m5Var2 = m5Var3;
                                    fVar2 = fVar3;
                                    function210 = function215;
                                    m6Var2 = m6Var3;
                                    j5Var2 = j5Var3;
                                    jVar2 = jVar3;
                                    z15 = z19;
                                    pVar2 = pVar3;
                                    function213 = function221;
                                    cVar2 = cVar3;
                                    j40Var2 = j40Var3;
                                    function214 = function219;
                                    g8Var2 = g8Var3;
                                } else {
                                    h0VarA0.E();
                                    function28 = function22;
                                    function29 = function26;
                                    z15 = z12;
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
                                    z16 = z13;
                                    z17 = z14;
                                    v4Var3 = v4Var2;
                                    v40Var2 = bVar;
                                    g0Var3 = g0Var2;
                                    function33 = function32;
                                    function211 = function2;
                                    function212 = function23;
                                    function213 = function24;
                                    function214 = function25;
                                    cVar2 = cVar;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t40
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return u40.i(qVar, g0Var3, z16, z17, v4Var3, v40Var2, function33, function211, function28, function212, function213, function214, function29, z15, cVar2, hVar2, m5Var2, fVar2, pVar2, function210, m6Var2, j5Var2, j40Var2, g8Var2, jVar2, i10, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    /* JADX WARN: Removed duplicated region for block: B:354:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:359:? A[RETURN, SYNTHETIC] */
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
    public static final void g(@qd.l final androidx.compose.ui.text.input.y0 y0Var, @qd.l final Function1<? super androidx.compose.ui.text.input.y0, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14, final int i15) {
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
        boolean z23;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1126989771);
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
                                        boolean z24 = i32 != 0 ? false : z12;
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
                                        boolean z25 = i38 != 0 ? false : z13;
                                        if ((i15 & 262144) != 0) {
                                            i44 = z25 ? 1 : Integer.MAX_VALUE;
                                            i35 &= -234881025;
                                        } else {
                                            i44 = i10;
                                        }
                                        int i53 = i39 != 0 ? 1 : i11;
                                        androidx.compose.foundation.interaction.j jVar5 = i40 == 0 ? jVar : null;
                                        androidx.compose.ui.graphics.j5 j5VarA = (i15 & 2097152) != 0 ? n40.f25086a.A(h0VarA0, 6) : j5Var;
                                        if ((i15 & 4194304) != 0) {
                                            j5Var3 = j5VarA;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z25;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = n40.f25086a.j(h0VarA0, 6);
                                            j1Var3 = j1VarC;
                                            z22 = z14;
                                            z23 = z15;
                                            v4Var4 = v4Var2;
                                            z20 = z24;
                                        } else {
                                            j5Var3 = j5VarA;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            z20 = z24;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z25;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = j40Var;
                                            j1Var3 = j1VarC;
                                            z22 = z14;
                                            z23 = z15;
                                        }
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
                                        k5Var3 = k5Var;
                                        z21 = z13;
                                        i46 = i10;
                                        i47 = i11;
                                        jVar3 = jVar;
                                        j5Var3 = j5Var;
                                        z22 = z14;
                                        z23 = z15;
                                        v4Var4 = v4Var2;
                                        function219 = function28;
                                        i45 = i35;
                                        i48 = 0;
                                        z20 = z12;
                                        m5Var3 = m5Var;
                                        j40VarJ = j40Var;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1126989771, i16, i45, "androidx.compose.material3.TextField (TextField.kt:592)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(-391701594);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(-705372847);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(-705366737);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40VarJ.f0(z22, z20, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i48).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(-306109195, true, new c(g0Var4, z20, j40VarJ, y0Var2, function12, z22, z23, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, k5Var3, z21, i46, i47, j1Var3, jVar4, function219, function216, function217, function218, function220, function221, function222, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    z16 = z20;
                                    z18 = z22;
                                    z19 = z23;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var3;
                                    z17 = z21;
                                    i42 = i46;
                                    i43 = i47;
                                    j1Var2 = j1Var3;
                                    function211 = function219;
                                    function212 = function216;
                                    function29 = function217;
                                    function213 = function218;
                                    function214 = function220;
                                    function210 = function222;
                                    j5Var2 = j5Var3;
                                    jVar2 = jVar3;
                                    j40Var2 = j40VarJ;
                                    function215 = function221;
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
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p40
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return u40.k(y0Var, function1, g0Var3, z18, z19, v4Var3, function211, function212, function29, function213, function214, function215, function210, z16, j1Var2, m5Var2, k5Var2, z17, i42, i43, jVar2, j5Var2, j40Var2, i12, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    /* JADX WARN: Removed duplicated region for block: B:354:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:359:? A[RETURN, SYNTHETIC] */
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
    public static final void h(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, boolean z12, @qd.m androidx.compose.ui.text.input.j1 j1Var, @qd.m androidx.compose.foundation.text.m5 m5Var, @qd.m androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14, final int i15) {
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
        boolean z23;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-154966360);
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
                                        boolean z24 = i32 != 0 ? false : z12;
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
                                        boolean z25 = i38 != 0 ? false : z13;
                                        if ((i15 & 262144) != 0) {
                                            i44 = z25 ? 1 : Integer.MAX_VALUE;
                                            i35 &= -234881025;
                                        } else {
                                            i44 = i10;
                                        }
                                        int i53 = i39 != 0 ? 1 : i11;
                                        androidx.compose.foundation.interaction.j jVar5 = i40 == 0 ? jVar : null;
                                        androidx.compose.ui.graphics.j5 j5VarA = (i15 & 2097152) != 0 ? n40.f25086a.A(h0VarA0, 6) : j5Var;
                                        if ((i15 & 4194304) != 0) {
                                            j5Var3 = j5VarA;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z25;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = n40.f25086a.j(h0VarA0, 6);
                                            j1Var3 = j1VarC;
                                            z22 = z14;
                                            z23 = z15;
                                            v4Var4 = v4Var2;
                                            z20 = z24;
                                        } else {
                                            j5Var3 = j5VarA;
                                            function216 = function223;
                                            function217 = function224;
                                            function218 = function225;
                                            v4Var4 = v4Var2;
                                            function219 = function28;
                                            function220 = function226;
                                            function221 = function227;
                                            z20 = z24;
                                            i45 = i35;
                                            function222 = function228;
                                            m5Var3 = m5VarA;
                                            k5Var3 = k5VarA;
                                            z21 = z25;
                                            i46 = i44;
                                            i47 = i53;
                                            i48 = 0;
                                            jVar3 = jVar5;
                                            j40VarJ = j40Var;
                                            j1Var3 = j1VarC;
                                            z22 = z14;
                                            z23 = z15;
                                        }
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
                                        k5Var3 = k5Var;
                                        z21 = z13;
                                        i46 = i10;
                                        i47 = i11;
                                        jVar3 = jVar;
                                        j5Var3 = j5Var;
                                        z22 = z14;
                                        z23 = z15;
                                        v4Var4 = v4Var2;
                                        function219 = function28;
                                        i45 = i35;
                                        i48 = 0;
                                        z20 = z12;
                                        m5Var3 = m5Var;
                                        j40VarJ = j40Var;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-154966360, i16, i45, "androidx.compose.material3.TextField (TextField.kt:442)");
                                    }
                                    if (jVar3 == null) {
                                        h0VarA0.N(488210003);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(1401221380);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    h0VarA0.N(1401227490);
                                    long jT = v4Var4.t();
                                    if (jT == 16) {
                                        jT = j40VarJ.f0(z22, z20, ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, i48).getValue()).booleanValue());
                                    }
                                    long j10 = jT;
                                    h0VarA0.J();
                                    androidx.compose.runtime.y0.f(androidx.compose.foundation.text.selection.x5.c().e(j40VarJ.M()), androidx.compose.runtime.internal.a0.e(1459735400, true, new b(g0Var4, z20, j40VarJ, str2, function12, z22, z23, v4Var4.e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null)), m5Var3, k5Var3, z21, i46, i47, j1Var3, jVar4, function219, function216, function217, function218, function220, function221, function222, j5Var3), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    v4Var3 = v4Var4;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    z16 = z20;
                                    z18 = z22;
                                    z19 = z23;
                                    m5Var2 = m5Var3;
                                    k5Var2 = k5Var3;
                                    z17 = z21;
                                    i42 = i46;
                                    i43 = i47;
                                    j1Var2 = j1Var3;
                                    function211 = function219;
                                    function212 = function216;
                                    function29 = function217;
                                    function213 = function218;
                                    function214 = function220;
                                    function210 = function222;
                                    j5Var2 = j5Var3;
                                    jVar2 = jVar3;
                                    j40Var2 = j40VarJ;
                                    function215 = function221;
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
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q40
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return u40.j(str, function1, g0Var3, z18, z19, v4Var3, function211, function212, function29, function213, function214, function215, function210, z16, j1Var2, m5Var2, k5Var2, z17, i42, i43, jVar2, j5Var2, j40Var2, i12, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
    public static final Unit i(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, v40 v40Var, Function3 function3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z12, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.input.f fVar, androidx.compose.foundation.text.input.p pVar, Function2 function27, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        f(qVar, g0Var, z10, z11, v4Var, v40Var, function3, function2, function22, function23, function24, function25, function26, z12, cVar, hVar, m5Var, fVar, pVar, function27, m6Var, j5Var, j40Var, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(String str, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, int i12, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        h(str, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, function25, function26, function27, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, j40Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.text.input.y0 y0Var, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, boolean z12, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.text.m5 m5Var, androidx.compose.foundation.text.k5 k5Var, boolean z13, int i10, int i11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, int i12, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        g(y0Var, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, function25, function26, function27, z12, j1Var, m5Var, k5Var, z13, i10, i11, jVar, j5Var, j40Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x056d  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, final boolean z10, @qd.l v40 v40Var, @qd.l androidx.compose.material3.internal.o2 o2Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28, @qd.l androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.foundation.layout.g8 g8Var2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.foundation.layout.g8 g8Var3;
        final androidx.compose.material3.internal.o2 o2Var2;
        Object c50Var;
        int i14;
        e.c cVar;
        float f10;
        e.c cVar2;
        boolean z11;
        Object objR0;
        final v40 v40Var2 = v40Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1086465551);
        if ((i10 & 6) == 0) {
            i12 = i10 | (h0VarA0.M(g0Var) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function22) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.t0(function25) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.M(v40Var2) ? 536870912 : 268435456;
        }
        int i15 = i12;
        if ((i11 & 6) == 0) {
            i13 = i11 | ((i11 & 8) == 0 ? h0VarA0.M(o2Var) : h0VarA0.t0(o2Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.t0(function27) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function28) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            g8Var2 = g8Var;
            i13 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
        } else {
            g8Var2 = g8Var;
        }
        int i16 = i13;
        if (h0VarA0.r(((i15 & 306783379) == 306783378 && (i16 & 1171) == 1170) ? false : true, i15 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1086465551, i15, i16, "androidx.compose.material3.TextFieldLayout (TextField.kt:671)");
            }
            float fN = androidx.compose.material3.internal.b4.N(h0VarA0, 0);
            int i17 = i16 & 14;
            boolean zR = ((i16 & 7168) == 2048) | ((1879048192 & i15) == 536870912) | ((234881024 & i15) == 67108864) | (i17 == 4 || ((i16 & 8) != 0 && h0VarA0.M(o2Var))) | h0VarA0.R(fN);
            Object objR02 = h0VarA0.r0();
            if (zR || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                i14 = i15;
                h0Var2 = h0VarA0;
                g8Var3 = g8Var2;
                c50Var = new c50(z10, v40Var2, o2Var, g8Var3, fN, null);
                v40Var2 = v40Var2;
                h0Var2.h0(c50Var);
            } else {
                c50Var = objR02;
                h0Var2 = h0VarA0;
                i14 = i15;
                g8Var3 = g8Var2;
            }
            c50 c50Var2 = (c50) c50Var;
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
            androidx.compose.runtime.q9.o(h0Var2, c50Var2, aVar.f());
            androidx.compose.runtime.q9.o(h0Var2, z0VarU, aVar.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar.c();
            if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var2, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0Var2, g0VarN, aVar.g());
            function27.invoke(h0Var2, Integer.valueOf((i16 >> 3) & 14));
            if (function23 != null) {
                h0Var2.N(-1445181094);
                androidx.compose.ui.g0 g0VarJ = xi.j(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Leading"));
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var2, g0VarJ);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 12) & 14, function23, h0Var2);
            } else {
                h0Var2.N(-1444935078);
                h0Var2.J();
            }
            if (function24 != null) {
                h0Var2.N(-1444892360);
                androidx.compose.ui.g0 g0VarJ2 = xi.j(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Trailing"));
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var2, g0VarJ2);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 15) & 14, function24, h0Var2);
            } else {
                h0Var2.N(-1444644422);
                h0Var2.J();
            }
            float fO = androidx.compose.foundation.layout.d8.o(g8Var3, xVar);
            float fN2 = androidx.compose.foundation.layout.d8.n(g8Var3, xVar);
            float fR = androidx.compose.material3.internal.b4.R(h0Var2, 0);
            if (function23 != null) {
                fO -= fR;
                float f11 = 0;
                if (fO < f11) {
                    fO = f11;
                }
            }
            float f12 = fO;
            if (function24 != null) {
                fN2 -= fR;
                float f13 = 0;
                if (fN2 < f13) {
                    fN2 = f13;
                }
            }
            if (function25 != null) {
                h0Var2.N(-1443868027);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 18) & 14, function25, h0Var2);
            } else {
                cVar = null;
                h0Var2.N(-1443540326);
                h0Var2.J();
            }
            if (function26 != null) {
                h0Var2.N(-1443497081);
                e.c cVar3 = cVar;
                float f14 = fN2;
                androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Suffix"), androidx.compose.material3.internal.b4.H(), 0.0f, 2, cVar3), cVar3, false, 3, cVar3), androidx.compose.material3.internal.b4.J(), 0.0f, f14, 0.0f, 10, null);
                f10 = f14;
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 21) & 14, function26, h0Var2);
            } else {
                f10 = fN2;
                h0Var2.N(-1443171302);
                h0Var2.J();
            }
            androidx.compose.ui.g0 g0VarW3 = v40Var2 instanceof v40.a ? androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, androidx.compose.material3.internal.b4.D(), 0.0f, androidx.compose.material3.internal.b4.D(), androidx.compose.material3.internal.b4.C(), 2, null) : androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, f12, 0.0f, f10, 0.0f, 10, null);
            if (function22 != null) {
                h0Var2.N(-1442671489);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Label");
                if (i17 != 4) {
                    o2Var2 = o2Var;
                    z11 = (i16 & 8) != 0 && h0Var2.t0(o2Var2);
                    objR0 = h0Var2.r0();
                    if (!z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new Function0() { // from class: androidx.compose.material3.r40
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return u40.m(o2Var2);
                            }
                        };
                        h0Var2.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarW32 = androidx.compose.foundation.layout.u9.F(androidx.compose.material3.internal.b4.S(g0VarB, (Function0) objR0), null, false, 3, null).w3(g0VarW3);
                    androidx.compose.ui.layout.f1 f1VarK5 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                    int iJ6 = androidx.compose.runtime.a0.j(h0Var2, 0);
                    androidx.compose.runtime.z0 z0VarU6 = h0Var2.u();
                    androidx.compose.ui.g0 g0VarN6 = androidx.compose.ui.n.n(h0Var2, g0VarW32);
                    Function0<androidx.compose.ui.node.g> function0B6 = aVar.b();
                    if (h0Var2.b0() != null) {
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
                    androidx.compose.foundation.text.contextmenu.internal.s0.a((i14 >> 6) & 14, function22, h0Var2);
                    cVar2 = null;
                } else {
                    o2Var2 = o2Var;
                }
                objR0 = h0Var2.r0();
                if (!z11) {
                    objR0 = new Function0() { // from class: androidx.compose.material3.r40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return u40.m(o2Var2);
                        }
                    };
                    h0Var2.h0(objR0);
                    androidx.compose.ui.g0 g0VarW322 = androidx.compose.foundation.layout.u9.F(androidx.compose.material3.internal.b4.S(g0VarB, (Function0) objR0), null, false, 3, null).w3(g0VarW3);
                    androidx.compose.ui.layout.f1 f1VarK52 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                    int iJ62 = androidx.compose.runtime.a0.j(h0Var2, 0);
                    androidx.compose.runtime.z0 z0VarU62 = h0Var2.u();
                    androidx.compose.ui.g0 g0VarN62 = androidx.compose.ui.n.n(h0Var2, g0VarW322);
                    Function0<androidx.compose.ui.node.g> function0B62 = aVar.b();
                    if (h0Var2.b0() != null) {
                    }
                }
            } else {
                o2Var2 = o2Var;
                cVar2 = null;
                h0Var2.N(-1442276518);
                h0Var2.J();
            }
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW4 = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(aVar2, androidx.compose.material3.internal.b4.H(), 0.0f, 2, cVar2), cVar2, false, 3, cVar2), function25 == null ? f12 : 0, 0.0f, function26 == null ? f10 : 0, 0.0f, 10, null);
            if (function3 != null) {
                h0Var2.N(-1441906533);
                function32 = function3;
                function32.r(androidx.compose.ui.layout.n0.b(aVar2, "Hint").w3(g0VarW4), h0Var2, Integer.valueOf((i14 >> 6) & org.objectweb.asm.w.Y1));
                h0Var2.J();
            } else {
                function32 = function3;
                h0Var2.N(-1441815238);
                h0Var2.J();
            }
            androidx.compose.ui.g0 g0VarW33 = androidx.compose.ui.layout.n0.b(aVar2, "TextField").w3(g0VarW4);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK6 = androidx.compose.foundation.layout.c0.k(aVar3.C(), true);
            int iJ7 = androidx.compose.runtime.a0.j(h0Var2, 0);
            androidx.compose.runtime.z0 z0VarU7 = h0Var2.u();
            androidx.compose.ui.g0 g0VarN7 = androidx.compose.ui.n.n(h0Var2, g0VarW33);
            Function0<androidx.compose.ui.node.g> function0B7 = aVar.b();
            if (h0Var2.b0() == null) {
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
            function29 = function2;
            function29.invoke(h0Var2, Integer.valueOf((i14 >> 3) & 14));
            h0Var2.y();
            if (function28 != null) {
                h0Var2.N(-1441566587);
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.F(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.layout.n0.b(aVar2, "Supporting"), androidx.compose.material3.internal.b4.G(), 0.0f, 2, null), null, false, 3, null), n40.L(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                androidx.compose.ui.layout.f1 f1VarK7 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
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
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i16 >> 6) & 14, function210, h0Var2);
            } else {
                function210 = function28;
                h0Var2.N(-1441177382);
                h0Var2.J();
            }
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function29 = function2;
            function32 = function3;
            function210 = function28;
            h0Var2 = h0VarA0;
            g8Var3 = g8Var2;
            o2Var2 = o2Var;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = function29;
            final androidx.compose.material3.internal.o2 o2Var3 = o2Var2;
            final androidx.compose.foundation.layout.g8 g8Var4 = g8Var3;
            final Function3<? super androidx.compose.ui.g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
            final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function210;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u40.n(g0Var, function211, function22, function33, function23, function24, function25, function26, z10, v40Var2, o2Var3, function27, function212, g8Var4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.i m(androidx.compose.material3.internal.o2 o2Var) {
        return androidx.compose.ui.unit.i.d(androidx.compose.ui.util.f.r(androidx.compose.material3.internal.b4.H(), androidx.compose.material3.internal.b4.F(), o2Var.invoke()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, Function3 function3, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, Function2 function27, Function2 function28, androidx.compose.foundation.layout.g8 g8Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(g0Var, function2, function22, function3, function23, function24, function25, function26, z10, v40Var, o2Var, function27, function28, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    public static final float o() {
        return f27722a;
    }
}