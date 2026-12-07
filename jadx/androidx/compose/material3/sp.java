package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NavigationItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\u001aµ\u0001\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00002\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aÕ\u0001\u0010(\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00002\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b(\u0010)\u001a\u008d\u0001\u0010/\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020*2\u0006\u0010,\u001a\u00020+2\u0006\u0010\n\u001a\u00020\t2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0019\u001a\u00020\u00182\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00022\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0003¢\u0006\u0004\b/\u00100\u001a³\u0001\u00102\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020*2\u0006\u0010,\u001a\u00020+2\u0006\u0010\n\u001a\u00020\t2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u0019\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020-0\u00022\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0003¢\u0006\u0004\b2\u00103\u001a3\u0010<\u001a\u00020;*\u0002042\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u0002052\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=\u001aS\u0010?\u001a\u00020;*\u0002042\u0006\u0010>\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u0002052\u0006\u0010:\u001a\u0002092\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010@\u001aC\u0010A\u001a\u00020;*\u0002042\u0006\u0010>\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u0002052\u0006\u0010:\u001a\u0002092\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010B\u001a\u0091\u0001\u0010D\u001a\u00020;*\u0002042\u0006\u0010\u0019\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020-0\u00022\u0006\u0010>\u001a\u0002052\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\u0006\u00108\u001a\u0002052\u0006\u0010\u001e\u001a\u00020C2\u0006\u0010:\u001a\u0002092\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010E\u001aB\u0010G\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00002\u0011\u0010F\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0005H\u0003¢\u0006\u0004\bG\u0010H\u001a\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020-0I2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\bJ\u0010K\u001a\u001f\u0010L\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020*2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\bL\u0010M\u001a-\u0010N\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+2\u0006\u0010\n\u001a\u00020\t2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0002H\u0003¢\u0006\u0004\bN\u0010O\"\u0014\u0010S\u001a\u00020P8\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u0010R\"\u0014\u0010U\u001a\u00020P8\u0002X\u0082T¢\u0006\u0006\n\u0004\bT\u0010R\"\u0014\u0010W\u001a\u00020P8\u0002X\u0082T¢\u0006\u0006\n\u0004\bV\u0010R\"\u0014\u0010Y\u001a\u00020P8\u0002X\u0082T¢\u0006\u0006\n\u0004\bX\u0010R\"\u0014\u0010[\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010N¨\u0006^²\u0006\u000e\u0010\\\u001a\u00020C8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\\\u001a\u00020C8\n@\nX\u008a\u008e\u0002²\u0006\f\u00101\u001a\u00020-8\nX\u008a\u0084\u0002²\u0006\f\u0010]\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/q;", "icon", "Landroidx/compose/ui/text/v4;", "labelTextStyle", "Landroidx/compose/ui/graphics/j5;", "indicatorShape", "Landroidx/compose/ui/unit/i;", "indicatorWidth", "indicatorHorizontalPadding", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "startIconToLabelHorizontalPadding", "topIconItemVerticalPadding", "Landroidx/compose/material3/xo;", "colors", "Landroidx/compose/ui/g0;", "modifier", "enabled", "label", "Landroidx/compose/material3/yo;", "iconPosition", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "K", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/graphics/j5;FFFFFFLandroidx/compose/material3/xo;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "topIconIndicatorWidth", "topIconLabelTextStyle", "startIconLabelTextStyle", "topIconIndicatorHorizontalPadding", "topIconIndicatorVerticalPadding", "topIconIndicatorToLabelVerticalPadding", "startIconIndicatorHorizontalPadding", "startIconIndicatorVerticalPadding", "noLabelIndicatorPadding", "itemHorizontalPadding", "t", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;FFFFFFFFLandroidx/compose/material3/xo;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/foundation/interaction/h;", "Landroidx/compose/ui/graphics/h2;", "indicatorColor", "", "indicatorAnimationProgress", "L", "(Landroidx/compose/foundation/interaction/h;JLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;FFFFFLandroidx/compose/runtime/h0;II)V", "iconPositionProgress", "u", "(Landroidx/compose/foundation/interaction/h;JLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;FFFFFFFFLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/t2;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "e0", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;", "labelPlaceable", "i0", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JFFF)Landroidx/compose/ui/layout/g1;", "g0", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;", "", "b0", "(Landroidx/compose/ui/layout/h1;ILkotlin/jvm/functions/Function0;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IJFFFFFFF)Landroidx/compose/ui/layout/g1;", "content", "S", "(ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/xo;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/d9;", "a0", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "G", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V", "F", "(JLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "", "a", "Ljava/lang/String;", "IndicatorRippleLayoutIdTag", "b", "IndicatorLayoutIdTag", "c", "IconLayoutIdTag", "d", "LabelLayoutIdTag", "e", "IndicatorVerticalOffset", "itemWidth", "textStyle", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/NavigationItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 13 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1129:1\n1282#2,6:1130\n1282#2,6:1138\n1282#2,6:1182\n1282#2,6:1188\n1282#2,6:1198\n1282#2,6:1206\n1282#2,6:1245\n1282#2,6:1256\n1282#2,6:1262\n1282#2,6:1268\n1282#2,6:1510\n75#3:1136\n75#3:1137\n75#3:1177\n75#3:1204\n75#3:1205\n75#3:1251\n70#4,6:1144\n77#4:1197\n70#4,6:1212\n77#4:1277\n70#4:1305\n67#4,9:1306\n77#4:1345\n70#4:1346\n67#4,9:1347\n77#4:1386\n70#4:1419\n67#4,9:1420\n77#4:1459\n70#4:1460\n67#4,9:1461\n77#4:1500\n79#5,6:1150\n86#5,3:1165\n89#5,2:1174\n93#5:1196\n79#5,6:1218\n86#5,3:1233\n89#5,2:1242\n93#5:1276\n79#5,6:1278\n86#5,3:1293\n89#5,2:1302\n79#5,6:1315\n86#5,3:1330\n89#5,2:1339\n93#5:1344\n79#5,6:1356\n86#5,3:1371\n89#5,2:1380\n93#5:1385\n93#5:1389\n79#5,6:1392\n86#5,3:1407\n89#5,2:1416\n79#5,6:1429\n86#5,3:1444\n89#5,2:1453\n93#5:1458\n79#5,6:1470\n86#5,3:1485\n89#5,2:1494\n93#5:1499\n93#5:1503\n347#6,9:1156\n356#6:1176\n357#6,2:1194\n347#6,9:1224\n356#6:1244\n357#6,2:1274\n347#6,9:1284\n356#6:1304\n347#6,9:1321\n356#6,3:1341\n347#6,9:1362\n356#6,3:1382\n357#6,2:1387\n347#6,9:1398\n356#6:1418\n347#6,9:1435\n356#6,3:1455\n347#6,9:1476\n356#6,3:1496\n357#6,2:1501\n4206#7,6:1168\n4206#7,6:1236\n4206#7,6:1296\n4206#7,6:1333\n4206#7,6:1374\n4206#7,6:1410\n4206#7,6:1447\n4206#7,6:1488\n30#8:1178\n30#8:1252\n53#9,3:1179\n53#9,3:1253\n85#9:1520\n85#9:1525\n113#10:1390\n113#10:1391\n113#10:1528\n49#11:1504\n49#11:1505\n68#11:1506\n68#11:1507\n49#11:1508\n49#11:1509\n78#12:1516\n111#12,2:1517\n78#12:1521\n111#12,2:1522\n54#13:1519\n54#13:1524\n85#14:1526\n85#14:1527\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/NavigationItemKt\n*L\n258#1:1130,6\n274#1:1138,6\n293#1:1182,6\n305#1:1188,6\n350#1:1198,6\n366#1:1206,6\n379#1:1245,6\n414#1:1256,6\n423#1:1262,6\n426#1:1268,6\n1118#1:1510,6\n271#1:1136\n272#1:1137\n285#1:1177\n363#1:1204\n364#1:1205\n406#1:1251\n260#1:1144,6\n260#1:1197\n352#1:1212,6\n352#1:1277\n464#1:1305\n464#1:1306,9\n464#1:1345\n467#1:1346\n467#1:1347,9\n467#1:1386\n519#1:1419\n519#1:1420,9\n519#1:1459\n522#1:1460\n522#1:1461,9\n522#1:1500\n260#1:1150,6\n260#1:1165,3\n260#1:1174,2\n260#1:1196\n352#1:1218,6\n352#1:1233,3\n352#1:1242,2\n352#1:1276\n455#1:1278,6\n455#1:1293,3\n455#1:1302,2\n464#1:1315,6\n464#1:1330,3\n464#1:1339,2\n464#1:1344\n467#1:1356,6\n467#1:1371,3\n467#1:1380,2\n467#1:1385\n455#1:1389\n510#1:1392,6\n510#1:1407,3\n510#1:1416,2\n519#1:1429,6\n519#1:1444,3\n519#1:1453,2\n519#1:1458\n522#1:1470,6\n522#1:1485,3\n522#1:1494,2\n522#1:1499\n510#1:1503\n260#1:1156,9\n260#1:1176\n260#1:1194,2\n352#1:1224,9\n352#1:1244\n352#1:1274,2\n455#1:1284,9\n455#1:1304\n464#1:1321,9\n464#1:1341,3\n467#1:1362,9\n467#1:1382,3\n455#1:1387,2\n510#1:1398,9\n510#1:1418\n519#1:1435,9\n519#1:1455,3\n522#1:1476,9\n522#1:1496,3\n510#1:1501,2\n260#1:1168,6\n352#1:1236,6\n455#1:1296,6\n464#1:1333,6\n467#1:1374,6\n510#1:1410,6\n519#1:1447,6\n522#1:1488,6\n287#1:1178\n408#1:1252\n287#1:1179,3\n408#1:1253,3\n274#1:1520\n366#1:1525\n546#1:1390\n547#1:1391\n1128#1:1528\n916#1:1504\n925#1:1505\n1001#1:1506\n1042#1:1507\n1042#1:1508\n1047#1:1509\n258#1:1516\n258#1:1517,2\n350#1:1521\n350#1:1522,2\n274#1:1519\n366#1:1524\n373#1:1526\n379#1:1527\n*E\n"})
public final class sp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f27183a = "indicatorRipple";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f27184b = "indicator";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f27185c = "icon";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f27186d = "label";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f27187e = 12;

    /* JADX INFO: compiled from: NavigationItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xo f27189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.text.v4> f27192e;

        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z10, xo xoVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.d9<androidx.compose.ui.text.v4> d9Var) {
            this.f27188a = z10;
            this.f27189b = xoVar;
            this.f27190c = z11;
            this.f27191d = function2;
            this.f27192e = d9Var;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(22475789, i10, -1, "androidx.compose.material3.AnimatedNavigationItem.<anonymous>.<anonymous> (NavigationItem.kt:387)");
            }
            sp.S(this.f27188a, sp.U(this.f27192e), this.f27189b, this.f27190c, this.f27191d, h0Var, 0);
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

    /* JADX INFO: compiled from: NavigationItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f27193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27194b;

        /* JADX WARN: Multi-variable type inference failed */
        b(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27193a = j10;
            this.f27194b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(851124593, i10, -1, "androidx.compose.material3.AnimatedNavigationItem.<anonymous> (NavigationItem.kt:346)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f27193a)), this.f27194b, h0Var, androidx.compose.runtime.h6.f30453i);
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

    /* JADX INFO: compiled from: NavigationItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f27195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27196b;

        /* JADX WARN: Multi-variable type inference failed */
        c(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27195a = j10;
            this.f27196b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1119868672, i10, -1, "androidx.compose.material3.NavigationItem.<anonymous> (NavigationItem.kt:248)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f27195a)), this.f27196b, h0Var, androidx.compose.runtime.h6.f30453i);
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

    /* JADX INFO: compiled from: NavigationItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f27198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ xo f27199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f27201e;

        /* JADX WARN: Multi-variable type inference failed */
        d(boolean z10, androidx.compose.ui.text.v4 v4Var, xo xoVar, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f27197a = z10;
            this.f27198b = v4Var;
            this.f27199c = xoVar;
            this.f27200d = z11;
            this.f27201e = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1062206119, i10, -1, "androidx.compose.material3.NavigationItem.<anonymous> (NavigationItem.kt:254)");
            }
            sp.S(this.f27197a, this.f27198b, this.f27199c, this.f27200d, this.f27201e, h0Var, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.v4 A(boolean z10, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.runtime.d9 d9Var) {
        return (!z10 || z(d9Var) >= 0.5f) ? v4Var2 : v4Var;
    }

    private static final androidx.compose.ui.text.v4 B(androidx.compose.runtime.d9<androidx.compose.ui.text.v4> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C(androidx.compose.runtime.d9 d9Var) {
        float fFloatValue = ((Number) d9Var.getValue()).floatValue();
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float D(androidx.compose.runtime.d9 d9Var) {
        float fZ = z(d9Var);
        if (fZ < 0.0f) {
            return 0.0f;
        }
        return fZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.graphics.j5 j5Var, float f10, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, xo xoVar, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, int i10, androidx.compose.foundation.interaction.j jVar, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        t(z10, function0, function2, j5Var, f10, v4Var, v4Var2, f11, f12, f13, f14, f15, f16, f17, f18, xoVar, g0Var, z11, function22, i10, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), androidx.compose.runtime.n6.a(i13));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void F(final long j10, final androidx.compose.ui.graphics.j5 j5Var, final Function0<Float> function0, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-273382589);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-273382589, i11, -1, "androidx.compose.material3.Indicator (NavigationItem.kt:1114)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicator");
            boolean z10 = (i11 & 896) == 256;
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.lp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return sp.I(function0, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.c(androidx.compose.ui.graphics.i3.c(g0VarB, (Function1) objR0), j10, j5Var), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.J(j10, j5Var, function0, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void G(final androidx.compose.foundation.interaction.h hVar, final androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-629069867);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-629069867, i11, -1, "androidx.compose.material3.IndicatorRipple (NavigationItem.kt:1101)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.a4.e(androidx.compose.ui.draw.l.a(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicatorRipple"), j5Var), hVar, ht.e(false, 0.0f, 0L, 7, null)), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.H(hVar, j5Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.graphics.j5 j5Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        G(hVar, j5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Function0 function0, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.setAlpha(((Number) function0.invoke()).floatValue());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(long j10, androidx.compose.ui.graphics.j5 j5Var, Function0 function0, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        F(j10, j5Var, function0, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    public static final void K(boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final androidx.compose.ui.graphics.j5 j5Var, final float f10, final float f11, final float f12, final float f13, final float f14, final float f15, @qd.l final xo xoVar, @qd.l final androidx.compose.ui.g0 g0Var, final boolean z11, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final int i10, @qd.l androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        int i15;
        androidx.compose.foundation.interaction.h hVar;
        final boolean z12 = z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2075155418);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.P(z12) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.M(v4Var) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i13 |= h0VarA0.R(f10) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.R(f11) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.R(f12) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.R(f13) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.R(f14) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.R(f15) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= h0VarA0.M(xoVar) ? 32 : 16;
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            i14 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i14 |= h0VarA0.t0(function22) ? 16384 : 8192;
        }
        if ((i12 & n.c.f61245m) == 0) {
            i14 |= h0VarA0.T(i10) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i14 |= h0VarA0.M(jVar) ? 1048576 : 524288;
        }
        int i16 = i14;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (599187 & i16) == 599186) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2075155418, i13, i16, "androidx.compose.material3.NavigationItem (NavigationItem.kt:245)");
            }
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(1119868672, true, new c(xoVar.j(z12, z11), function2), h0VarA0, 54);
            androidx.compose.runtime.internal.g gVarE2 = null;
            if (function22 == null) {
                h0VarA0.N(-803302356);
                h0VarA0.J();
                i15 = i13;
            } else {
                h0VarA0.N(-803266737);
                i15 = i13;
                gVarE2 = androidx.compose.runtime.internal.a0.e(1062206119, true, new d(z12, v4Var, xoVar, z11, function22), h0VarA0, 54);
                h0VarA0.J();
            }
            androidx.compose.runtime.internal.g gVar = gVarE2;
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.b8.b(0);
                h0VarA0.h0(objR0);
            }
            final androidx.compose.runtime.c5 c5Var = (androidx.compose.runtime.c5) objR0;
            androidx.compose.ui.semantics.n.f35988b.getClass();
            z12 = z10;
            jVar2 = jVar;
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(androidx.compose.foundation.selection.e.b(g0Var, z12, jVar2, null, z11, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function0), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u(), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u());
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.zo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return sp.Q(c5Var, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.layout.h2.a(g0VarA, (Function1) objR02);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), true);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA2);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            final androidx.compose.runtime.d9<Float> d9VarA0 = a0(z12, h0VarA0, i15 & 14);
            yo.f29214b.getClass();
            if (i10 == yo.f29215c) {
                h0VarA0.N(484755993);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((c5Var.h() - r3.f8(f10)) / 2)) << 32) | (((long) Float.floatToRawIntBits(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f27187e))) & 4294967295L);
                Unit unit = Unit.f107790a;
                boolean zU = ((i16 & 3670016) == 1048576) | h0VarA0.U(jFloatToRawIntBits);
                Object objR03 = h0VarA0.r0();
                if (zU || objR03 == aVar.a()) {
                    objR03 = new androidx.compose.material3.internal.z2(jVar2, jFloatToRawIntBits, null);
                    h0VarA0.h0(objR03);
                }
                hVar = (androidx.compose.material3.internal.z2) objR03;
                h0VarA0.J();
            } else {
                h0VarA0.N(485471938);
                h0VarA0.J();
                hVar = null;
            }
            if (hVar == null) {
                hVar = jVar2;
            }
            int i17 = i15;
            long jF = xoVar.f();
            boolean zM = h0VarA0.M(d9VarA0);
            Object objR04 = h0VarA0.r0();
            if (zM || objR04 == aVar.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material3.jp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(sp.R(d9VarA0));
                    }
                };
                h0VarA0.h0(objR04);
            }
            int i18 = i17 << 3;
            L(hVar, jF, j5Var, gVarE, i10, gVar, (Function0) objR04, f11, f12, f13, f14, f15, h0VarA0, ((i17 >> 6) & 896) | 3072 | ((i16 >> 3) & 57344) | (29360128 & i18) | (234881024 & i18) | (i18 & androidx.media3.common.z.J), ((i17 >> 27) & 14) | ((i16 << 3) & org.objectweb.asm.w.Y1));
            h0Var2 = h0VarA0;
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            jVar2 = jVar;
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final androidx.compose.foundation.interaction.j jVar3 = jVar2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.kp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.O(z12, function0, function2, v4Var, j5Var, f10, f11, f12, f13, f14, f15, xoVar, g0Var, z11, function22, i10, jVar3, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014c  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void L(final androidx.compose.foundation.interaction.h hVar, final long j10, final androidx.compose.ui.graphics.j5 j5Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final int i10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function0<Float> function0, final float f10, final float f11, final float f12, final float f13, final float f14, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        Function0<Float> function02;
        int i14;
        androidx.compose.ui.layout.f1 ha0Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1473868071);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(hVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.M(j5Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.T(i10) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            function02 = function0;
            i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
        } else {
            function02 = function0;
        }
        if ((12582912 & i11) == 0) {
            i13 |= h0VarA0.R(f10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.R(f12) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.R(f13) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= h0VarA0.R(f14) ? 32 : 16;
        }
        int i15 = i14;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1473868071, i13, i15, "androidx.compose.material3.NavigationItemLayout (NavigationItem.kt:453)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarJ = k2.j(aVar);
            if (function22 != null) {
                yo.f29214b.getClass();
                if (i10 == yo.f29215c) {
                    ha0Var = new ha0(function22 != null, function0, f10, f11, f12, f14, null);
                } else {
                    ha0Var = new p10(function02, f10, f11, f13, null);
                }
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarJ);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, ha0Var, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                int i16 = i13 >> 3;
                G(hVar, j5Var, h0VarA0, (i13 & 14) | (i16 & org.objectweb.asm.w.Y1));
                int i17 = i13;
                F(j10, j5Var, function0, h0VarA0, (i16 & 126) | ((i13 >> 12) & 896));
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
                e.a aVar3 = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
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
                Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
                function2.invoke(h0VarA0, Integer.valueOf((i17 >> 9) & 14));
                h0VarA0.y();
                if (function22 != null) {
                    h0VarA0.N(-2087200706);
                    androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "label");
                    androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                    int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
                    Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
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
                    Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                        androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                    androidx.compose.foundation.text.contextmenu.internal.s0.a((i17 >> 15) & 14, function22, h0VarA0);
                } else {
                    h0VarA0.N(-2087119982);
                    h0VarA0.J();
                }
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.M(hVar, j10, j5Var, function2, i10, function22, function0, f10, f11, f12, f13, f14, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(androidx.compose.foundation.interaction.h hVar, long j10, androidx.compose.ui.graphics.j5 j5Var, Function2 function2, int i10, Function2 function22, Function0 function0, float f10, float f11, float f12, float f13, float f14, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        L(hVar, j10, j5Var, function2, i10, function22, function0, f10, f11, f12, f13, f14, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    private static final int N(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, float f12, float f13, float f14, float f15, xo xoVar, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, int i10, androidx.compose.foundation.interaction.j jVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        K(z10, function0, function2, v4Var, j5Var, f10, f11, f12, f13, f14, f15, xoVar, g0Var, z11, function22, i10, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    private static final void P(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(androidx.compose.runtime.c5 c5Var, androidx.compose.ui.unit.v vVar) {
        c5Var.o((int) (vVar.q() >> 32));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(androidx.compose.runtime.d9 d9Var) {
        float fFloatValue = ((Number) d9Var.getValue()).floatValue();
        if (fFloatValue < 0.0f) {
            return 0.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void S(final boolean z10, androidx.compose.ui.text.v4 v4Var, final xo xoVar, final boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.text.v4 v4Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2136267443);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(xoVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2136267443, i11, -1, "androidx.compose.material3.StyledLabel (NavigationItem.kt:1083)");
            }
            v4Var2 = v4Var;
            androidx.compose.material3.internal.k3.b(xoVar.k(z10, z11), v4Var2, function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | ((i11 >> 6) & 896));
            function22 = function2;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            v4Var2 = v4Var;
            function22 = function2;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.text.v4 v4Var3 = v4Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ip
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.T(z10, v4Var3, xoVar, z11, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(boolean z10, androidx.compose.ui.text.v4 v4Var, xo xoVar, boolean z11, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        S(z10, v4Var, xoVar, z11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final androidx.compose.ui.text.v4 U(androidx.compose.runtime.d9 d9Var) {
        return (androidx.compose.ui.text.v4) d9Var.getValue();
    }

    @androidx.compose.runtime.q
    private static final androidx.compose.runtime.d9<Float> a0(boolean z10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1105658511, i10, -1, "androidx.compose.material3.animateIndicatorProgressAsState (NavigationItem.kt:1094)");
        }
        androidx.compose.runtime.d9<Float> d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(c0.h1.DefaultSpatial, h0Var, 6), 0.0f, null, null, h0Var, 0, 28);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 b0(androidx.compose.ui.layout.h1 h1Var, int i10, Function0<Float> function0, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, int i11, long j10, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        final float fFloatValue = function0.invoke().floatValue();
        yo.f29214b.getClass();
        boolean z10 = i10 == yo.f29215c;
        float f17 = 2;
        float f18 = f16 * f17;
        float fI = ((androidx.compose.ui.unit.d.i(j10, h1Var.f8(f16) + t2Var3.w1()) - r8) * fFloatValue) + androidx.compose.ui.unit.d.i(j10, Math.max(t2Var.w1(), h1Var.f8(f18) + i11));
        int iS = androidx.compose.ui.util.f.s(androidx.compose.ui.unit.d.h(j10, MathKt.L0(h1Var.va(f10) + t2Var3.t1() + t2Var.t1())), androidx.compose.ui.unit.d.h(j10, t2Var3.t1()), fFloatValue);
        final int iF8 = h1Var.f8(f16);
        int iS2 = (fFloatValue == 0.0f || fFloatValue == 1.0f) ? androidx.compose.ui.util.f.s(MathKt.L0((fI - t2Var4.w1()) / f17), MathKt.L0(((iF8 + fI) - t2Var4.w1()) / f17), fFloatValue) : h1Var.f8(f16);
        int iF82 = h1Var.f8(f12) + iF8;
        int iF83 = h1Var.f8(f13) + iF8;
        int iF84 = h1Var.f8(f11);
        int iF85 = h1Var.f8(f14);
        final int iS3 = androidx.compose.ui.util.f.s(iF82, iF83, fFloatValue);
        final int iS4 = androidx.compose.ui.util.f.s(iF84, iF85, fFloatValue);
        int iA = androidx.compose.material.o3.a(t2Var, h1Var.f8((f12 * f17) + f18) + t2Var2.w1(), 2);
        int iF86 = h1Var.f8(f10 + f10) + t2Var2.t1() + iS4;
        float fF8 = (h1Var.f8(f15) + (t2Var2.w1() + iS3)) - ((!z10 || fFloatValue <= 0.0f) ? (1.0f - fFloatValue) * h1Var.f8(f16) : 0.0f);
        int iA2 = androidx.compose.material.p3.a(t2Var, iS, 2);
        Object objValueOf = fFloatValue < 0.5f ? Integer.valueOf(iA) : Float.valueOf(fF8 * fFloatValue);
        final int i12 = fFloatValue < 0.5f ? iF86 : iA2;
        int iL0 = MathKt.L0(fI);
        final int i13 = iS2;
        final Object obj = objValueOf;
        return androidx.compose.ui.layout.h1.h8(h1Var, iL0, iS, null, new Function1() { // from class: androidx.compose.material3.rp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return sp.c0(t2Var4, i13, t2Var2, iS3, iS4, t2Var, obj, i12, t2Var3, iF8, fFloatValue, (t2.a) obj2);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(androidx.compose.ui.layout.t2 t2Var, int i10, androidx.compose.ui.layout.t2 t2Var2, int i11, int i12, androidx.compose.ui.layout.t2 t2Var3, Object obj, int i13, androidx.compose.ui.layout.t2 t2Var4, int i14, final float f10, t2.a aVar) {
        t2.a.r0(aVar, t2Var, i10, 0, 0.0f, null, 12, null);
        t2.a.r0(aVar, t2Var2, i11, i12, 0.0f, null, 12, null);
        t2.a.r0(aVar, t2Var3, ((Number) obj).intValue(), i13, 0.0f, new Function1() { // from class: androidx.compose.material3.op
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return sp.d0(f10, (androidx.compose.ui.graphics.j3) obj2);
            }
        }, 4, null);
        t2.a.r0(aVar, t2Var4, i14, 0, 0.0f, null, 12, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(float f10, androidx.compose.ui.graphics.j3 j3Var) {
        float f11 = f10 - 0.5f;
        j3Var.setAlpha(4 * f11 * f11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 e0(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, long j10) {
        int i10 = androidx.compose.ui.unit.d.i(j10, t2Var2.w1());
        int iH = androidx.compose.ui.unit.d.h(j10, t2Var2.t1());
        final int iA = androidx.compose.material.o3.a(t2Var3, i10, 2);
        final int iA2 = androidx.compose.material.p3.a(t2Var3, iH, 2);
        final int iA3 = androidx.compose.material.o3.a(t2Var, i10, 2);
        final int iA4 = androidx.compose.material.p3.a(t2Var, iH, 2);
        final int iA5 = androidx.compose.material.o3.a(t2Var2, i10, 2);
        final int iA6 = androidx.compose.material.p3.a(t2Var2, iH, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, iH, null, new Function1() { // from class: androidx.compose.material3.ap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sp.f0(t2Var3, iA, iA2, t2Var, iA3, iA4, t2Var2, iA5, iA6, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, int i13, androidx.compose.ui.layout.t2 t2Var3, int i14, int i15, t2.a aVar) {
        t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var2, i12, i13, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, i14, i15, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 g0(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, long j10, float f10) {
        int i10 = androidx.compose.ui.unit.d.i(j10, t2Var3.w1());
        int iH = androidx.compose.ui.unit.d.h(j10, t2Var3.t1());
        final int iA = androidx.compose.material.o3.a(t2Var4, i10, 2);
        final int iA2 = androidx.compose.material.p3.a(t2Var4, iH, 2);
        final int iA3 = androidx.compose.material.p3.a(t2Var2, iH, 2);
        final int iA4 = androidx.compose.material.p3.a(t2Var, iH, 2);
        final int iW1 = (i10 - (t2Var.w1() + (h1Var.f8(f10) + t2Var2.w1()))) / 2;
        final int iF8 = h1Var.f8(f10) + t2Var2.w1() + iW1;
        final int iA5 = androidx.compose.material.o3.a(t2Var3, i10, 2);
        final int iA6 = androidx.compose.material.p3.a(t2Var3, iH, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, iH, null, new Function1() { // from class: androidx.compose.material3.hp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sp.h0(t2Var4, iA, iA2, t2Var, iF8, iA4, t2Var2, iW1, iA3, t2Var3, iA5, iA6, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, int i13, androidx.compose.ui.layout.t2 t2Var3, int i14, int i15, androidx.compose.ui.layout.t2 t2Var4, int i16, int i17, t2.a aVar) {
        t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var2, i12, i13, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, i14, i15, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var4, i16, i17, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 i0(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, long j10, float f10, float f11, float f12) {
        int i10 = androidx.compose.ui.unit.d.i(j10, Math.max(t2Var.w1(), t2Var3.w1()));
        int iH = androidx.compose.ui.unit.d.h(j10, MathKt.L0((h1Var.va(f12) * 2) + h1Var.va(f10) + t2Var3.t1() + t2Var.t1()));
        final int iF8 = h1Var.f8(f12 + f11);
        final int iA = androidx.compose.material.o3.a(t2Var2, i10, 2);
        final int iA2 = androidx.compose.material.o3.a(t2Var4, i10, 2);
        final int iF82 = iF8 - h1Var.f8(f11);
        final int iA3 = androidx.compose.material.o3.a(t2Var, i10, 2);
        final int iF83 = h1Var.f8(f10 + f11) + t2Var2.t1() + iF8;
        final int iA4 = androidx.compose.material.o3.a(t2Var3, i10, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, iH, null, new Function1() { // from class: androidx.compose.material3.bp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sp.j0(t2Var4, iA2, iF82, t2Var, iA3, iF83, t2Var2, iA, iF8, t2Var3, iA4, iF82, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, int i13, androidx.compose.ui.layout.t2 t2Var3, int i14, int i15, androidx.compose.ui.layout.t2 t2Var4, int i16, int i17, t2.a aVar) {
        t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var2, i12, i13, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, i14, i15, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var4, i16, i17, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final androidx.compose.ui.graphics.j5 j5Var, final float f10, @qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final androidx.compose.ui.text.v4 v4Var2, final float f11, final float f12, final float f13, final float f14, final float f15, final float f16, final float f17, final float f18, @qd.l final xo xoVar, @qd.l final androidx.compose.ui.g0 g0Var, final boolean z11, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final int i10, @qd.l androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        boolean z12;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        final androidx.compose.runtime.d9<Float> d9Var;
        androidx.compose.runtime.h0 h0Var3;
        boolean z13;
        boolean z14;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.material3.internal.z2 z2Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1114086313);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.P(z10) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i14 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= h0VarA0.M(j5Var) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.R(f10) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i14 |= h0VarA0.M(v4Var) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= h0VarA0.M(v4Var2) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= h0VarA0.R(f11) ? 8388608 : 4194304;
        }
        int i17 = i11 & 100663296;
        int i18 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        if (i17 == 0) {
            i14 |= h0VarA0.R(f12) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= h0VarA0.R(f13) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (h0VarA0.R(f14) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.R(f15) ? 32 : 16;
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            i15 |= h0VarA0.R(f16) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i15 |= h0VarA0.R(f17) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i15 |= h0VarA0.R(f18) ? 16384 : 8192;
        }
        if ((i12 & n.c.f61245m) == 0) {
            i15 |= h0VarA0.M(xoVar) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i15 |= h0VarA0.M(g0Var) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i15 |= h0VarA0.P(z11) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            if (h0VarA0.t0(function22)) {
                i18 = 67108864;
            }
            i15 |= i18;
        }
        if ((i12 & 805306368) == 0) {
            i15 |= h0VarA0.T(i10) ? 536870912 : 268435456;
        }
        int i19 = i15;
        if ((i13 & 6) == 0) {
            i16 = i13 | (h0VarA0.M(jVar) ? 4 : 2);
        } else {
            i16 = i13;
        }
        if ((i14 & 306783379) == 306783378 && (i19 & 306783379) == 306783378) {
            if ((i16 & 3) == 2) {
                z12 = false;
            }
            if (h0VarA0.r(z12, i14 & 1)) {
                jVar2 = jVar;
                h0Var2 = h0VarA0;
                h0Var2.E();
            } else {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1114086313, i14, i19, "androidx.compose.material3.AnimatedNavigationItem (NavigationItem.kt:343)");
                }
                androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(851124593, true, new b(xoVar.j(z10, z11), function2), h0VarA0, 54);
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = androidx.compose.runtime.b8.b(0);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.runtime.c5 c5Var = (androidx.compose.runtime.c5) objR0;
                androidx.compose.ui.semantics.n.f35988b.getClass();
                int i20 = i14;
                jVar2 = jVar;
                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(androidx.compose.foundation.selection.e.b(g0Var, z10, jVar, null, z11, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function0), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u(), ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u());
                Object objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.cp
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return sp.y(c5Var, (androidx.compose.ui.unit.v) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.layout.h2.a(g0VarA, (Function1) objR02);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), true);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA2);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                yo.f29214b.getClass();
                final boolean z15 = i10 == yo.f29215c;
                androidx.compose.runtime.d9<Float> d9VarA0 = a0(z10, h0VarA0, i20 & 14);
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z15 ? 0.0f : 1.0f, jm.b(c0.h1.DefaultSpatial, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                Object objR03 = h0VarA0.r0();
                if (objR03 == aVar.a()) {
                    objR03 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.dp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return sp.A(z15, v4Var, v4Var2, d9VarF);
                        }
                    });
                    h0VarA0.h0(objR03);
                }
                androidx.compose.runtime.d9 d9Var2 = (androidx.compose.runtime.d9) objR03;
                if (function22 != null) {
                    h0VarA0.N(680212713);
                    h0Var3 = h0VarA0;
                    d9Var = d9VarA0;
                    z14 = false;
                    z13 = true;
                    androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(22475789, true, new a(z10, xoVar, z11, function22, d9Var2), h0Var3, 54);
                    h0Var3.J();
                    gVar = gVarE2;
                } else {
                    d9Var = d9VarA0;
                    h0Var3 = h0VarA0;
                    z13 = true;
                    z14 = false;
                    h0Var3.N(680534989);
                    h0Var3.J();
                    gVar = null;
                }
                if (z15) {
                    h0Var3.N(680694081);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((c5Var.h() - r0.f8(f10)) / 2)) << 32) | (((long) Float.floatToRawIntBits(((androidx.compose.ui.unit.e) h0Var3.f0(androidx.compose.ui.platform.o1.m())).va(f27187e))) & 4294967295L);
                    Unit unit = Unit.f107790a;
                    if ((i16 & 14) == 4) {
                        z14 = z13;
                    }
                    boolean zU = z14 | h0Var3.U(jFloatToRawIntBits);
                    Object objR04 = h0Var3.r0();
                    if (zU || objR04 == aVar.a()) {
                        objR04 = new androidx.compose.material3.internal.z2(jVar2, jFloatToRawIntBits, null);
                        h0Var3.h0(objR04);
                    }
                    h0Var3.J();
                    z2Var = (androidx.compose.material3.internal.z2) objR04;
                } else {
                    z2Var = null;
                    h0Var3.N(681416753);
                    h0Var3.J();
                }
                androidx.compose.foundation.interaction.h hVar = z2Var != null ? z2Var : jVar2;
                long jF = xoVar.f();
                boolean zM = h0Var3.M(d9Var);
                Object objR05 = h0Var3.r0();
                if (zM || objR05 == aVar.a()) {
                    objR05 = new Function0() { // from class: androidx.compose.material3.ep
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(sp.C(d9Var));
                        }
                    };
                    h0Var3.h0(objR05);
                }
                Function0 function02 = (Function0) objR05;
                boolean zM2 = h0Var3.M(d9VarF);
                Object objR06 = h0Var3.r0();
                if (zM2 || objR06 == aVar.a()) {
                    objR06 = new Function0() { // from class: androidx.compose.material3.fp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(sp.D(d9VarF));
                        }
                    };
                    h0Var3.h0(objR06);
                }
                Function0 function03 = (Function0) objR06;
                int i21 = i20 << 3;
                int i22 = ((i20 >> 3) & 896) | 24576 | ((i19 >> 12) & org.objectweb.asm.w.f117652d) | (234881024 & i21) | (i21 & androidx.media3.common.z.J);
                int i23 = i19 << 3;
                int i24 = ((i20 >> 27) & 14) | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (i23 & org.objectweb.asm.w.f117652d);
                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                u(hVar, jF, j5Var, function02, gVarE, i10, function03, gVar, f11, f12, f13, f14, f15, f16, f17, f18, h0Var4, i22, i24);
                h0Var2 = h0Var4;
                h0Var2.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                final androidx.compose.foundation.interaction.j jVar3 = jVar2;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.gp
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return sp.E(z10, function0, function2, j5Var, f10, v4Var, v4Var2, f11, f12, f13, f14, f15, f16, f17, f18, xoVar, g0Var, z11, function22, i10, jVar3, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        z12 = true;
        if (h0VarA0.r(z12, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void u(final androidx.compose.foundation.interaction.h hVar, final long j10, final androidx.compose.ui.graphics.j5 j5Var, final Function0<Float> function0, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final int i10, final Function0<Float> function02, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final float f10, final float f11, final float f12, final float f13, final float f14, final float f15, final float f16, final float f17, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        Function0<Float> function03;
        int i14;
        int i15;
        androidx.compose.ui.layout.f1 ha0Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(94433406);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(hVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.M(j5Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            function03 = function0;
            i13 |= h0VarA0.t0(function03) ? 2048 : 1024;
        } else {
            function03 = function0;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i14 = 196608;
            i13 |= h0VarA0.T(i10) ? 131072 : 65536;
        } else {
            i14 = 196608;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.R(f11) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i15 = i12 | (h0VarA0.R(f12) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= h0VarA0.R(f13) ? 32 : 16;
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            i15 |= h0VarA0.R(f14) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i15 |= h0VarA0.R(f15) ? 2048 : 1024;
        }
        if ((i12 & 24576) == 0) {
            i15 |= h0VarA0.R(f16) ? 16384 : 8192;
        }
        if ((i12 & i14) == 0) {
            i15 |= h0VarA0.R(f17) ? 131072 : 65536;
        }
        int i16 = i15;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (74899 & i16) == 74898) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(94433406, i13, i16, "androidx.compose.material3.AnimatedNavigationItemLayout (NavigationItem.kt:508)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarJ = k2.j(aVar);
            if (function22 != null) {
                ha0Var = new t(i10, function02, function03, f10, f11, f12, f13, f14, f16, f17, null);
            } else {
                float f18 = 0;
                ha0Var = new ha0(false, function0, f15, f15, f18, f18, null);
            }
            androidx.compose.ui.layout.f1 f1Var = ha0Var;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarJ);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            int i17 = i13 >> 3;
            G(hVar, j5Var, h0VarA0, (i13 & 14) | (i17 & org.objectweb.asm.w.Y1));
            int i18 = i13;
            F(j10, j5Var, function0, h0VarA0, i17 & androidx.media3.exoplayer.analytics.b.f50371b0);
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            function2.invoke(h0VarA0, Integer.valueOf((i18 >> 12) & 14));
            h0VarA0.y();
            if (function22 != null) {
                h0VarA0.N(-987944825);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "label");
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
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
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i18 >> 21) & 14, function22, h0VarA0);
            } else {
                h0VarA0.N(-987864101);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.np
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return sp.v(hVar, j10, j5Var, function0, function2, i10, function02, function22, f10, f11, f12, f13, f14, f15, f16, f17, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(androidx.compose.foundation.interaction.h hVar, long j10, androidx.compose.ui.graphics.j5 j5Var, Function0 function0, Function2 function2, int i10, Function0 function02, Function2 function22, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        u(hVar, j10, j5Var, function0, function2, i10, function02, function22, f10, f11, f12, f13, f14, f15, f16, f17, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    private static final int w(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void x(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.runtime.c5 c5Var, androidx.compose.ui.unit.v vVar) {
        c5Var.o((int) (vVar.q() >> 32));
        return Unit.f107790a;
    }

    private static final float z(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }
}