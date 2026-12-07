.class public final Landroidx/compose/foundation/layout/o4;
.super Ljava/lang/Object;
.source "FlowLayout.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 9 IntList.kt\nandroidx/collection/IntListKt\n+ 10 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1585:1\n1085#1,111:1714\n1047#2,6:1586\n1047#2,6:1592\n1047#2,6:1603\n1047#2,6:1635\n1047#2,6:1641\n1047#2,6:1652\n1047#2,6:1684\n1047#2,6:1690\n1047#2,6:1696\n1047#2,6:1702\n169#3,5:1598\n81#3,6:1609\n88#3,6:1624\n96#3:1633\n175#3:1634\n169#3,5:1647\n81#3,6:1658\n88#3,6:1673\n96#3:1682\n175#3:1683\n402#4,9:1615\n411#4,3:1630\n402#4,9:1664\n411#4,3:1679\n71#5,5:1708\n1#6:1713\n1107#7:1825\n1085#7,2:1826\n169#8:1828\n166#8:1829\n175#8:1830\n175#8:1843\n175#8:1844\n172#8:1845\n169#8:1846\n172#8,4:1849\n172#8,4:1863\n166#8,4:1877\n905#9:1831\n905#9:1832\n105#10:1833\n105#10:1834\n101#10,10:1853\n101#10,10:1867\n101#10,10:1881\n70#11:1835\n65#11:1836\n65#11:1837\n65#11:1838\n251#11,4:1839\n256#11:1847\n516#12:1848\n424#12,8:1891\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1057#1:1714,111\n101#1:1586,6\n112#1:1592,6\n119#1:1603,6\n215#1:1635,6\n226#1:1641,6\n232#1:1652,6\n441#1:1684,6\n472#1:1690,6\n502#1:1696,6\n530#1:1702,6\n119#1:1598,5\n119#1:1609,6\n119#1:1624,6\n119#1:1633\n119#1:1634\n232#1:1647,5\n232#1:1658,6\n232#1:1673,6\n232#1:1682\n232#1:1683\n119#1:1615,9\n119#1:1630,3\n232#1:1664,9\n232#1:1679,3\n936#1:1708,5\n1213#1:1825\n1213#1:1826,2\n1214#1:1828\n1215#1:1829\n1216#1:1830\n1429#1:1843\n1430#1:1844\n1435#1:1845\n1436#1:1846\n1555#1:1849,4\n1563#1:1863,4\n1569#1:1877,4\n1261#1:1831\n1262#1:1832\n1333#1:1833\n1343#1:1834\n1555#1:1853,10\n1563#1:1867,10\n1569#1:1881,10\n1406#1:1835\n1408#1:1836\n1419#1:1837\n1420#1:1838\n1424#1:1839,4\n1424#1:1847\n1462#1:1848\n1582#1:1891,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e0\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u001as\u0010\u0013\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0002\u0008\u0011H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001ai\u0010\u0015\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0002\u0008\u0011H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001as\u0010\u001c\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u001a2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\r\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0002\u0008\u0011H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001ai\u0010\u001e\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00172\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00082\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\r\u00a2\u0006\u0002\u0008\u0010\u00a2\u0006\u0002\u0008\u0011H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\'\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0008H\u0001\u00a2\u0006\u0004\u0008\"\u0010#\u001a?\u0010\'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010%\u001a\u00020$H\u0001\u00a2\u0006\u0004\u0008\'\u0010(\u001a\'\u0010)\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0008H\u0001\u00a2\u0006\u0004\u0008)\u0010*\u001a?\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010%\u001a\u00020$H\u0001\u00a2\u0006\u0004\u0008+\u0010,\u001a[\u00104\u001a\u00020\u00082\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u000800\u00a2\u0006\u0002\u0008\u00112\u0006\u00102\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u0008H\u0082\u0008\u00a2\u0006\u0004\u00084\u00105\u001a\u0098\u0001\u00108\u001a\u00020\u00082\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u000800\u00a2\u0006\u0002\u0008\u00112#\u00106\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u000800\u00a2\u0006\u0002\u0008\u00112\u0006\u00102\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00082\u0006\u00107\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020$H\u0083\u0008\u00a2\u0006\u0004\u00088\u00109\u001a]\u0010?\u001a\u00020>2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0-2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00082\u0006\u00107\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008?\u0010@\u001a\u0098\u0001\u0010A\u001a\u00020>2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u000800\u00a2\u0006\u0002\u0008\u00112#\u00106\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u000800\u00a2\u0006\u0002\u0008\u00112\u0006\u0010=\u001a\u00020\u00082\u0006\u00103\u001a\u00020\u00082\u0006\u00107\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020$H\u0082\u0008\u00a2\u0006\u0004\u0008A\u0010B\u001aY\u0010O\u001a\u00020N*\u00020C2\u0006\u0010E\u001a\u00020D2\u000c\u0010H\u001a\u0008\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020I2\u0006\u0010M\u001a\u00020L2\u0006\u0010 \u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020$H\u0000\u00a2\u0006\u0004\u0008O\u0010P\u001a%\u0010S\u001a\u0004\u0018\u00010G*\u0008\u0012\u0004\u0012\u00020G0F2\u0008\u0010R\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008S\u0010T\u001a#\u0010W\u001a\u00020\u0008*\u00020.2\u0006\u0010V\u001a\u00020U2\u0006\u00106\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008W\u0010X\u001a#\u0010Y\u001a\u00020\u0008*\u00020.2\u0006\u0010V\u001a\u00020U2\u0006\u00101\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008Y\u0010X\u001a9\u0010]\u001a\u00020>*\u00020G2\u0006\u0010E\u001a\u00020D2\u0006\u0010M\u001a\u00020Z2\u0014\u0010\\\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u000f0\rH\u0000\u00a2\u0006\u0004\u0008]\u0010^\u001aQ\u0010e\u001a\u00020N*\u00020C2\u0006\u0010M\u001a\u00020L2\u0006\u0010_\u001a\u00020\u00082\u0006\u0010`\u001a\u00020\u00082\u0006\u0010<\u001a\u00020:2\u000c\u0010b\u001a\u0008\u0012\u0004\u0012\u00020N0a2\u0006\u0010c\u001a\u00020D2\u0006\u0010d\u001a\u00020:H\u0000\u00a2\u0006\u0004\u0008e\u0010f\"\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008h\u0010i\u001a\u0004\u0008j\u0010k\"\u001a\u0010o\u001a\u00020g8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008m\u0010i\u001a\u0004\u0008n\u0010k\u00a8\u0006p"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/layout/t$e;",
        "horizontalArrangement",
        "Landroidx/compose/foundation/layout/t$n;",
        "verticalArrangement",
        "Landroidx/compose/ui/e$c;",
        "itemVerticalAlignment",
        "",
        "maxItemsInEachRow",
        "maxLines",
        "Landroidx/compose/foundation/layout/n5;",
        "overflow",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s5;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "o",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "p",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/e$b;",
        "itemHorizontalAlignment",
        "maxItemsInEachColumn",
        "Landroidx/compose/foundation/layout/w3;",
        "Landroidx/compose/foundation/layout/b4;",
        "j",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "k",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "maxItemsInMainAxis",
        "Landroidx/compose/ui/layout/f1;",
        "K",
        "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;",
        "Landroidx/compose/foundation/layout/t4;",
        "overflowState",
        "Landroidx/compose/ui/layout/m1;",
        "L",
        "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;",
        "x",
        "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;",
        "y",
        "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;",
        "",
        "Landroidx/compose/ui/layout/a0;",
        "children",
        "Lkotlin/Function3;",
        "mainAxisSize",
        "crossAxisAvailable",
        "mainAxisSpacing",
        "F",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function3;III)I",
        "crossAxisSize",
        "crossAxisSpacing",
        "H",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)I",
        "",
        "mainAxisSizes",
        "crossAxisSizes",
        "mainAxisAvailable",
        "Landroidx/collection/k0;",
        "D",
        "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J",
        "C",
        "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)J",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/foundation/layout/w4;",
        "measurePolicy",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurablesIterator",
        "Landroidx/compose/ui/unit/i;",
        "mainAxisSpacingDp",
        "crossAxisSpacingDp",
        "Landroidx/compose/foundation/layout/w7;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "u",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/w4;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/foundation/layout/u4;",
        "info",
        "M",
        "(Ljava/util/Iterator;Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;",
        "",
        "isHorizontal",
        "E",
        "(Landroidx/compose/ui/layout/a0;ZI)I",
        "z",
        "Landroidx/compose/ui/unit/c;",
        "Landroidx/compose/ui/layout/t2;",
        "storePlaceable",
        "G",
        "(Landroidx/compose/ui/layout/e1;Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function1;)J",
        "mainAxisTotalSize",
        "crossAxisTotalSize",
        "Landroidx/compose/runtime/collection/d;",
        "items",
        "measureHelper",
        "outPosition",
        "I",
        "(Landroidx/compose/ui/layout/h1;JII[ILandroidx/compose/runtime/collection/d;Landroidx/compose/foundation/layout/w4;[I)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/foundation/layout/a2;",
        "a",
        "Landroidx/compose/foundation/layout/a2;",
        "B",
        "()Landroidx/compose/foundation/layout/a2;",
        "CROSS_AXIS_ALIGNMENT_TOP",
        "b",
        "A",
        "CROSS_AXIS_ALIGNMENT_START",
        "foundation-layout"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 9 IntList.kt\nandroidx/collection/IntListKt\n+ 10 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1585:1\n1085#1,111:1714\n1047#2,6:1586\n1047#2,6:1592\n1047#2,6:1603\n1047#2,6:1635\n1047#2,6:1641\n1047#2,6:1652\n1047#2,6:1684\n1047#2,6:1690\n1047#2,6:1696\n1047#2,6:1702\n169#3,5:1598\n81#3,6:1609\n88#3,6:1624\n96#3:1633\n175#3:1634\n169#3,5:1647\n81#3,6:1658\n88#3,6:1673\n96#3:1682\n175#3:1683\n402#4,9:1615\n411#4,3:1630\n402#4,9:1664\n411#4,3:1679\n71#5,5:1708\n1#6:1713\n1107#7:1825\n1085#7,2:1826\n169#8:1828\n166#8:1829\n175#8:1830\n175#8:1843\n175#8:1844\n172#8:1845\n169#8:1846\n172#8,4:1849\n172#8,4:1863\n166#8,4:1877\n905#9:1831\n905#9:1832\n105#10:1833\n105#10:1834\n101#10,10:1853\n101#10,10:1867\n101#10,10:1881\n70#11:1835\n65#11:1836\n65#11:1837\n65#11:1838\n251#11,4:1839\n256#11:1847\n516#12:1848\n424#12,8:1891\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1057#1:1714,111\n101#1:1586,6\n112#1:1592,6\n119#1:1603,6\n215#1:1635,6\n226#1:1641,6\n232#1:1652,6\n441#1:1684,6\n472#1:1690,6\n502#1:1696,6\n530#1:1702,6\n119#1:1598,5\n119#1:1609,6\n119#1:1624,6\n119#1:1633\n119#1:1634\n232#1:1647,5\n232#1:1658,6\n232#1:1673,6\n232#1:1682\n232#1:1683\n119#1:1615,9\n119#1:1630,3\n232#1:1664,9\n232#1:1679,3\n936#1:1708,5\n1213#1:1825\n1213#1:1826,2\n1214#1:1828\n1215#1:1829\n1216#1:1830\n1429#1:1843\n1430#1:1844\n1435#1:1845\n1436#1:1846\n1555#1:1849,4\n1563#1:1863,4\n1569#1:1877,4\n1261#1:1831\n1262#1:1832\n1333#1:1833\n1343#1:1834\n1555#1:1853,10\n1563#1:1867,10\n1569#1:1881,10\n1406#1:1835\n1408#1:1836\n1419#1:1837\n1420#1:1838\n1424#1:1839,4\n1424#1:1847\n1462#1:1848\n1582#1:1891,8\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/layout/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/foundation/layout/a2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/a2;->a:Landroidx/compose/foundation/layout/a2$b;

    .line 3
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    new-instance v3, Landroidx/compose/foundation/layout/a2$d;

    .line 14
    invoke-direct {v3, v2}, Landroidx/compose/foundation/layout/a2$d;-><init>(Landroidx/compose/ui/e$c;)V

    .line 17
    sput-object v3, Landroidx/compose/foundation/layout/o4;->a:Landroidx/compose/foundation/layout/a2;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    new-instance v0, Landroidx/compose/foundation/layout/a2$c;

    .line 28
    invoke-direct {v0, v1}, Landroidx/compose/foundation/layout/a2$c;-><init>(Landroidx/compose/ui/e$b;)V

    .line 31
    sput-object v0, Landroidx/compose/foundation/layout/o4;->b:Landroidx/compose/foundation/layout/a2;

    .line 33
    return-void
.end method

.method public static final A()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/o4;->b:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

.method public static final B()Landroidx/compose/foundation/layout/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/layout/o4;->a:Landroidx/compose/foundation/layout/a2;

    .line 3
    return-object v0
.end method

.method private static final C(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)J
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;IIIII",
            "Landroidx/compose/foundation/layout/t4;",
            ")J"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move/from16 v3, p3

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v6

    .line 18
    if-eqz v4, :cond_0

    .line 20
    invoke-static {v5, v5}, Landroidx/collection/k0;->d(II)J

    .line 23
    move-result-wide v0

    .line 24
    return-wide v0

    .line 25
    :cond_0
    const v4, 0x7fffffff

    .line 28
    invoke-static {v5, v3, v5, v4}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 31
    move-result-wide v10

    .line 32
    new-instance v12, Landroidx/compose/foundation/layout/d4;

    .line 34
    const/4 v15, 0x0

    .line 35
    move/from16 v13, p4

    .line 37
    move/from16 v14, p5

    .line 39
    move/from16 v8, p6

    .line 41
    move-object/from16 v9, p8

    .line 43
    move-object v7, v12

    .line 44
    move/from16 v12, p7

    .line 46
    invoke-direct/range {v7 .. v15}, Landroidx/compose/foundation/layout/d4;-><init>(ILandroidx/compose/foundation/layout/t4;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 49
    move-object v12, v7

    .line 50
    invoke-static {v0, v5}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 53
    move-result-object v7

    .line 54
    check-cast v7, Landroidx/compose/ui/layout/a0;

    .line 56
    if-eqz v7, :cond_1

    .line 58
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    move-result-object v8

    .line 62
    invoke-interface {v2, v7, v6, v8}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object v8

    .line 66
    check-cast v8, Ljava/lang/Number;

    .line 68
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 71
    move-result v8

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move v8, v5

    .line 74
    :goto_0
    if-eqz v7, :cond_2

    .line 76
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    move-result-object v9

    .line 80
    invoke-interface {v1, v7, v6, v9}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    move-result-object v6

    .line 84
    check-cast v6, Ljava/lang/Number;

    .line 86
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 89
    move-result v6

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    move v6, v5

    .line 92
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 95
    move-result v9

    .line 96
    const/4 v10, 0x1

    .line 97
    if-le v9, v10, :cond_3

    .line 99
    move v13, v10

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    move v13, v5

    .line 102
    :goto_2
    invoke-static {v3, v4}, Landroidx/collection/k0;->d(II)J

    .line 105
    move-result-wide v15

    .line 106
    if-nez v7, :cond_4

    .line 108
    const/16 v17, 0x0

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    invoke-static {v6, v8}, Landroidx/collection/k0;->d(II)J

    .line 114
    move-result-wide v17

    .line 115
    invoke-static/range {v17 .. v18}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 118
    move-result-object v11

    .line 119
    move-object/from16 v17, v11

    .line 121
    :goto_3
    const/16 v21, 0x0

    .line 123
    const/16 v22, 0x0

    .line 125
    const/4 v14, 0x0

    .line 126
    const/16 v18, 0x0

    .line 128
    const/16 v19, 0x0

    .line 130
    const/16 v20, 0x0

    .line 132
    invoke-virtual/range {v12 .. v22}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 135
    move-result-object v11

    .line 136
    invoke-virtual {v11}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 139
    move-result v11

    .line 140
    const-wide v23, 0xffffffffL

    .line 145
    if-eqz v11, :cond_7

    .line 147
    if-eqz v7, :cond_5

    .line 149
    :goto_4
    move-object/from16 v9, p8

    .line 151
    goto :goto_5

    .line 152
    :cond_5
    move v10, v5

    .line 153
    goto :goto_4

    .line 154
    :goto_5
    invoke-virtual {v9, v10, v5, v5}, Landroidx/compose/foundation/layout/t4;->i(ZII)Landroidx/collection/k0;

    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_6

    .line 160
    iget-wide v0, v0, Landroidx/collection/k0;->a:J

    .line 162
    and-long v0, v0, v23

    .line 164
    long-to-int v0, v0

    .line 165
    goto :goto_6

    .line 166
    :cond_6
    move v0, v5

    .line 167
    :goto_6
    invoke-static {v0, v5}, Landroidx/collection/k0;->d(II)J

    .line 170
    move-result-wide v0

    .line 171
    return-wide v0

    .line 172
    :cond_7
    move-object v7, v0

    .line 173
    check-cast v7, Ljava/util/Collection;

    .line 175
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 178
    move-result v7

    .line 179
    move v14, v3

    .line 180
    move v13, v5

    .line 181
    move/from16 v16, v13

    .line 183
    move/from16 v25, v16

    .line 185
    move/from16 v15, v18

    .line 187
    :goto_7
    move/from16 v11, v20

    .line 189
    if-ge v13, v7, :cond_10

    .line 191
    sub-int v6, v14, v6

    .line 193
    add-int/lit8 v14, v13, 0x1

    .line 195
    invoke-static {v11, v8}, Ljava/lang/Math;->max(II)I

    .line 198
    move-result v20

    .line 199
    invoke-static {v0, v14}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 202
    move-result-object v8

    .line 203
    check-cast v8, Landroidx/compose/ui/layout/a0;

    .line 205
    if-eqz v8, :cond_8

    .line 207
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    move-result-object v11

    .line 211
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 214
    move-result-object v5

    .line 215
    invoke-interface {v2, v8, v11, v5}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    move-result-object v5

    .line 219
    check-cast v5, Ljava/lang/Number;

    .line 221
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 224
    move-result v5

    .line 225
    goto :goto_8

    .line 226
    :cond_8
    const/4 v5, 0x0

    .line 227
    :goto_8
    if-eqz v8, :cond_9

    .line 229
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 232
    move-result-object v11

    .line 233
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    move-result-object v9

    .line 237
    invoke-interface {v1, v8, v11, v9}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    move-result-object v9

    .line 241
    check-cast v9, Ljava/lang/Number;

    .line 243
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 246
    move-result v9

    .line 247
    add-int v9, v9, p4

    .line 249
    goto :goto_9

    .line 250
    :cond_9
    const/4 v9, 0x0

    .line 251
    :goto_9
    add-int/lit8 v13, v13, 0x2

    .line 253
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 256
    move-result v11

    .line 257
    if-ge v13, v11, :cond_a

    .line 259
    move v13, v10

    .line 260
    goto :goto_a

    .line 261
    :cond_a
    const/4 v13, 0x0

    .line 262
    :goto_a
    sub-int v18, v14, v25

    .line 264
    move v11, v14

    .line 265
    move/from16 v14, v18

    .line 267
    move/from16 v18, v15

    .line 269
    invoke-static {v6, v4}, Landroidx/collection/k0;->d(II)J

    .line 272
    move-result-wide v15

    .line 273
    if-nez v8, :cond_b

    .line 275
    const/16 v17, 0x0

    .line 277
    goto :goto_b

    .line 278
    :cond_b
    invoke-static {v9, v5}, Landroidx/collection/k0;->d(II)J

    .line 281
    move-result-wide v21

    .line 282
    invoke-static/range {v21 .. v22}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 285
    move-result-object v17

    .line 286
    :goto_b
    const/16 v21, 0x0

    .line 288
    const/16 v22, 0x0

    .line 290
    invoke-virtual/range {v12 .. v22}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 293
    move-result-object v13

    .line 294
    invoke-virtual {v13}, Landroidx/compose/foundation/layout/d4$b;->b()Z

    .line 297
    move-result v15

    .line 298
    if-eqz v15, :cond_f

    .line 300
    add-int v20, v20, p5

    .line 302
    add-int v16, v20, v19

    .line 304
    move/from16 v15, v18

    .line 306
    move/from16 v18, v14

    .line 308
    if-eqz v8, :cond_c

    .line 310
    move v14, v10

    .line 311
    :goto_c
    move/from16 v17, v6

    .line 313
    goto :goto_d

    .line 314
    :cond_c
    const/4 v14, 0x0

    .line 315
    goto :goto_c

    .line 316
    :goto_d
    invoke-virtual/range {v12 .. v18}, Landroidx/compose/foundation/layout/d4;->a(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;

    .line 319
    move-result-object v6

    .line 320
    move/from16 v18, v15

    .line 322
    sub-int v9, v9, p4

    .line 324
    add-int/lit8 v15, v18, 0x1

    .line 326
    invoke-virtual {v13}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 329
    move-result v8

    .line 330
    if-eqz v8, :cond_e

    .line 332
    if-eqz v6, :cond_d

    .line 334
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/d4$a;->b()J

    .line 337
    move-result-wide v0

    .line 338
    invoke-virtual {v6}, Landroidx/compose/foundation/layout/d4$a;->c()Z

    .line 341
    move-result v2

    .line 342
    if-nez v2, :cond_d

    .line 344
    and-long v0, v0, v23

    .line 346
    long-to-int v0, v0

    .line 347
    add-int v0, v0, p5

    .line 349
    add-int v16, v0, v16

    .line 351
    :cond_d
    move/from16 v19, v16

    .line 353
    goto :goto_10

    .line 354
    :cond_e
    move v14, v3

    .line 355
    move/from16 v25, v11

    .line 357
    move/from16 v19, v16

    .line 359
    const/16 v20, 0x0

    .line 361
    :goto_e
    move v6, v9

    .line 362
    goto :goto_f

    .line 363
    :cond_f
    move/from16 v17, v6

    .line 365
    move/from16 v14, v17

    .line 367
    move/from16 v15, v18

    .line 369
    goto :goto_e

    .line 370
    :goto_f
    move v8, v5

    .line 371
    move v13, v11

    .line 372
    move/from16 v16, v13

    .line 374
    const/4 v5, 0x0

    .line 375
    goto/16 :goto_7

    .line 377
    :cond_10
    move/from16 v11, v16

    .line 379
    :goto_10
    sub-int v0, v19, p5

    .line 381
    invoke-static {v0, v11}, Landroidx/collection/k0;->d(II)J

    .line 384
    move-result-wide v0

    .line 385
    return-wide v0
.end method

.method private static final D(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;[I[IIIIII",
            "Landroidx/compose/foundation/layout/t4;",
            ")J"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p3

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 12
    invoke-static {v3, v3}, Landroidx/collection/k0;->d(II)J

    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const v2, 0x7fffffff

    .line 20
    invoke-static {v3, v1, v3, v2}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 23
    move-result-wide v7

    .line 24
    new-instance v9, Landroidx/compose/foundation/layout/d4;

    .line 26
    const/4 v12, 0x0

    .line 27
    move/from16 v10, p4

    .line 29
    move/from16 v11, p5

    .line 31
    move/from16 v5, p6

    .line 33
    move-object/from16 v6, p8

    .line 35
    move-object v4, v9

    .line 36
    move/from16 v9, p7

    .line 38
    invoke-direct/range {v4 .. v12}, Landroidx/compose/foundation/layout/d4;-><init>(ILandroidx/compose/foundation/layout/t4;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    move-object v9, v4

    .line 42
    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Landroidx/compose/ui/layout/a0;

    .line 48
    if-eqz v4, :cond_1

    .line 50
    aget v5, p2, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move v5, v3

    .line 54
    :goto_0
    if-eqz v4, :cond_2

    .line 56
    aget v6, p1, v3

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move v6, v3

    .line 60
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 63
    move-result v7

    .line 64
    const/4 v8, 0x1

    .line 65
    if-le v7, v8, :cond_3

    .line 67
    move v10, v8

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    move v10, v3

    .line 70
    :goto_2
    invoke-static {v1, v2}, Landroidx/collection/k0;->d(II)J

    .line 73
    move-result-wide v12

    .line 74
    const/4 v7, 0x0

    .line 75
    if-nez v4, :cond_4

    .line 77
    move-object v14, v7

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    invoke-static {v6, v5}, Landroidx/collection/k0;->d(II)J

    .line 82
    move-result-wide v14

    .line 83
    invoke-static {v14, v15}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 86
    move-result-object v11

    .line 87
    move-object v14, v11

    .line 88
    :goto_3
    const/16 v18, 0x0

    .line 90
    const/16 v19, 0x0

    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 96
    const/16 v17, 0x0

    .line 98
    invoke-virtual/range {v9 .. v19}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 101
    move-result-object v10

    .line 102
    invoke-virtual {v10}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 105
    move-result v10

    .line 106
    const-wide v20, 0xffffffffL

    .line 111
    if-eqz v10, :cond_7

    .line 113
    if-eqz v4, :cond_5

    .line 115
    :goto_4
    move-object/from16 v6, p8

    .line 117
    goto :goto_5

    .line 118
    :cond_5
    move v8, v3

    .line 119
    goto :goto_4

    .line 120
    :goto_5
    invoke-virtual {v6, v8, v3, v3}, Landroidx/compose/foundation/layout/t4;->i(ZII)Landroidx/collection/k0;

    .line 123
    move-result-object v0

    .line 124
    if-eqz v0, :cond_6

    .line 126
    iget-wide v0, v0, Landroidx/collection/k0;->a:J

    .line 128
    and-long v0, v0, v20

    .line 130
    long-to-int v0, v0

    .line 131
    goto :goto_6

    .line 132
    :cond_6
    move v0, v3

    .line 133
    :goto_6
    invoke-static {v0, v3}, Landroidx/collection/k0;->d(II)J

    .line 136
    move-result-wide v0

    .line 137
    return-wide v0

    .line 138
    :cond_7
    move-object v4, v0

    .line 139
    check-cast v4, Ljava/util/Collection;

    .line 141
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 144
    move-result v4

    .line 145
    move v13, v1

    .line 146
    move v11, v3

    .line 147
    move v14, v11

    .line 148
    move/from16 v22, v14

    .line 150
    move v12, v15

    .line 151
    move/from16 v10, v17

    .line 153
    :goto_7
    if-ge v11, v4, :cond_10

    .line 155
    sub-int v6, v13, v6

    .line 157
    add-int/lit8 v13, v11, 0x1

    .line 159
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 162
    move-result v17

    .line 163
    invoke-static {v0, v13}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 166
    move-result-object v5

    .line 167
    check-cast v5, Landroidx/compose/ui/layout/a0;

    .line 169
    if-eqz v5, :cond_8

    .line 171
    aget v10, p2, v13

    .line 173
    goto :goto_8

    .line 174
    :cond_8
    move v10, v3

    .line 175
    :goto_8
    if-eqz v5, :cond_9

    .line 177
    aget v14, p1, v13

    .line 179
    add-int v14, v14, p4

    .line 181
    goto :goto_9

    .line 182
    :cond_9
    move v14, v3

    .line 183
    :goto_9
    add-int/lit8 v11, v11, 0x2

    .line 185
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 188
    move-result v15

    .line 189
    if-ge v11, v15, :cond_a

    .line 191
    move v11, v8

    .line 192
    goto :goto_a

    .line 193
    :cond_a
    move v11, v3

    .line 194
    :goto_a
    sub-int v15, v13, v22

    .line 196
    move/from16 v19, v11

    .line 198
    move/from16 v18, v13

    .line 200
    move v11, v15

    .line 201
    move v15, v12

    .line 202
    invoke-static {v6, v2}, Landroidx/collection/k0;->d(II)J

    .line 205
    move-result-wide v12

    .line 206
    if-nez v5, :cond_b

    .line 208
    move-object/from16 v23, v7

    .line 210
    :goto_b
    move/from16 v24, v18

    .line 212
    goto :goto_c

    .line 213
    :cond_b
    invoke-static {v14, v10}, Landroidx/collection/k0;->d(II)J

    .line 216
    move-result-wide v23

    .line 217
    invoke-static/range {v23 .. v24}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 220
    move-result-object v23

    .line 221
    goto :goto_b

    .line 222
    :goto_c
    const/16 v18, 0x0

    .line 224
    move/from16 v25, v10

    .line 226
    move/from16 v10, v19

    .line 228
    const/16 v19, 0x0

    .line 230
    move-object/from16 v26, v23

    .line 232
    move/from16 v23, v14

    .line 234
    move-object/from16 v14, v26

    .line 236
    invoke-virtual/range {v9 .. v19}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 239
    move-result-object v10

    .line 240
    invoke-virtual {v10}, Landroidx/compose/foundation/layout/d4$b;->b()Z

    .line 243
    move-result v12

    .line 244
    if-eqz v12, :cond_f

    .line 246
    add-int v17, v17, p5

    .line 248
    add-int v13, v17, v16

    .line 250
    move v12, v15

    .line 251
    move v15, v11

    .line 252
    if-eqz v5, :cond_c

    .line 254
    move v11, v8

    .line 255
    :goto_d
    move v14, v6

    .line 256
    goto :goto_e

    .line 257
    :cond_c
    move v11, v3

    .line 258
    goto :goto_d

    .line 259
    :goto_e
    invoke-virtual/range {v9 .. v15}, Landroidx/compose/foundation/layout/d4;->a(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;

    .line 262
    move-result-object v5

    .line 263
    move v15, v12

    .line 264
    sub-int v14, v23, p4

    .line 266
    add-int/lit8 v12, v15, 0x1

    .line 268
    invoke-virtual {v10}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 271
    move-result v6

    .line 272
    if-eqz v6, :cond_e

    .line 274
    if-eqz v5, :cond_d

    .line 276
    invoke-virtual {v5}, Landroidx/compose/foundation/layout/d4$a;->b()J

    .line 279
    move-result-wide v0

    .line 280
    invoke-virtual {v5}, Landroidx/compose/foundation/layout/d4$a;->c()Z

    .line 283
    move-result v2

    .line 284
    if-nez v2, :cond_d

    .line 286
    and-long v0, v0, v20

    .line 288
    long-to-int v0, v0

    .line 289
    add-int v0, v0, p5

    .line 291
    add-int/2addr v13, v0

    .line 292
    :cond_d
    move/from16 v16, v13

    .line 294
    move/from16 v14, v24

    .line 296
    goto :goto_10

    .line 297
    :cond_e
    move v10, v3

    .line 298
    move/from16 v16, v13

    .line 300
    move v6, v14

    .line 301
    move/from16 v22, v24

    .line 303
    move v13, v1

    .line 304
    goto :goto_f

    .line 305
    :cond_f
    move v14, v6

    .line 306
    move v13, v14

    .line 307
    move v12, v15

    .line 308
    move/from16 v10, v17

    .line 310
    move/from16 v6, v23

    .line 312
    :goto_f
    move/from16 v11, v24

    .line 314
    move v14, v11

    .line 315
    move/from16 v5, v25

    .line 317
    goto/16 :goto_7

    .line 319
    :cond_10
    :goto_10
    sub-int v0, v16, p5

    .line 321
    invoke-static {v0, v14}, Landroidx/collection/k0;->d(II)J

    .line 324
    move-result-wide v0

    .line 325
    return-wide v0
.end method

.method public static final E(Landroidx/compose/ui/layout/a0;ZI)I
    .locals 0
    .param p0    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private static final F(Ljava/util/List;Lkotlin/jvm/functions/Function3;III)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;III)I"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    move v3, v2

    .line 11
    move v4, v3

    .line 12
    move v5, v4

    .line 13
    :goto_0
    if-ge v2, v0, :cond_2

    .line 15
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v6

    .line 19
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v7

    .line 25
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v8

    .line 29
    invoke-interface {p1, v6, v7, v8}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    check-cast v6, Ljava/lang/Number;

    .line 35
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 38
    move-result v6

    .line 39
    add-int/2addr v6, p3

    .line 40
    add-int/lit8 v7, v2, 0x1

    .line 42
    sub-int v8, v7, v4

    .line 44
    if-eq v8, p4, :cond_1

    .line 46
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 49
    move-result v8

    .line 50
    if-ne v7, v8, :cond_0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    add-int/2addr v5, v6

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    :goto_1
    add-int/2addr v5, v6

    .line 56
    sub-int/2addr v5, p3

    .line 57
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v3

    .line 61
    move v5, v1

    .line 62
    move v4, v2

    .line 63
    :goto_2
    move v2, v7

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    return v3
.end method

.method public static final G(Landroidx/compose/ui/layout/e1;Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function1;)J
    .locals 2
    .param p0    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/w4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/e1;",
            "Landroidx/compose/foundation/layout/w4;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/t2;",
            "Lkotlin/Unit;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpg-float v0, v0, v1

    .line 12
    if-nez v0, :cond_1

    .line 14
    invoke-static {p0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/b9;->i()Landroidx/compose/foundation/layout/e4;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/e4;->d()F

    .line 29
    move-result v0

    .line 30
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :goto_0
    if-nez v0, :cond_1

    .line 38
    invoke-interface {p0, p2, p3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p4, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-interface {p1, p0}, Landroidx/compose/foundation/layout/w4;->k(Landroidx/compose/ui/layout/t2;)I

    .line 48
    move-result p2

    .line 49
    invoke-interface {p1, p0}, Landroidx/compose/foundation/layout/w4;->h(Landroidx/compose/ui/layout/t2;)I

    .line 52
    move-result p0

    .line 53
    invoke-static {p2, p0}, Landroidx/collection/k0;->d(II)J

    .line 56
    move-result-wide p0

    .line 57
    return-wide p0

    .line 58
    :cond_1
    invoke-interface {p1}, Landroidx/compose/foundation/layout/w4;->i()Z

    .line 61
    move-result p2

    .line 62
    const p3, 0x7fffffff

    .line 65
    if-eqz p2, :cond_2

    .line 67
    invoke-interface {p0, p3}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 70
    move-result p2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-interface {p0, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 75
    move-result p2

    .line 76
    :goto_1
    invoke-interface {p1}, Landroidx/compose/foundation/layout/w4;->i()Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_3

    .line 82
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 85
    move-result p0

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 90
    move-result p0

    .line 91
    :goto_2
    invoke-static {p2, p0}, Landroidx/collection/k0;->d(II)J

    .line 94
    move-result-wide p0

    .line 95
    return-wide p0
.end method

.method private static final H(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)I
    .locals 16
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/layout/a0;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;IIIII",
            "Landroidx/compose/foundation/layout/t4;",
            ")I"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v9, p3

    .line 5
    move/from16 v6, p6

    .line 7
    move/from16 v7, p7

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 16
    return v2

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    move-result v1

    .line 21
    move v3, v1

    .line 22
    new-array v1, v3, [I

    .line 24
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 27
    move-result v4

    .line 28
    move v5, v2

    .line 29
    new-array v2, v4, [I

    .line 31
    move-object v8, v0

    .line 32
    check-cast v8, Ljava/util/Collection;

    .line 34
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 37
    move-result v8

    .line 38
    move v10, v5

    .line 39
    :goto_0
    if-ge v10, v8, :cond_1

    .line 41
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v11

    .line 45
    check-cast v11, Landroidx/compose/ui/layout/a0;

    .line 47
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v12

    .line 51
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    move-result-object v13

    .line 55
    move-object/from16 v14, p1

    .line 57
    invoke-interface {v14, v11, v12, v13}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object v12

    .line 61
    check-cast v12, Ljava/lang/Number;

    .line 63
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 66
    move-result v12

    .line 67
    aput v12, v1, v10

    .line 69
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    move-result-object v13

    .line 73
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    move-result-object v12

    .line 77
    move-object/from16 v15, p2

    .line 79
    invoke-interface {v15, v11, v13, v12}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object v11

    .line 83
    check-cast v11, Ljava/lang/Number;

    .line 85
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 88
    move-result v11

    .line 89
    aput v11, v2, v10

    .line 91
    add-int/lit8 v10, v10, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    const v8, 0x7fffffff

    .line 97
    if-eq v7, v8, :cond_2

    .line 99
    if-eq v6, v8, :cond_2

    .line 101
    mul-int v8, v6, v7

    .line 103
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 106
    move-result v10

    .line 107
    const/4 v11, 0x1

    .line 108
    if-ge v8, v10, :cond_4

    .line 110
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 113
    move-result-object v10

    .line 114
    sget-object v12, Landroidx/compose/foundation/layout/p4$a;->ExpandIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 116
    if-eq v10, v12, :cond_3

    .line 118
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 121
    move-result-object v10

    .line 122
    sget-object v12, Landroidx/compose/foundation/layout/p4$a;->ExpandOrCollapseIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 124
    if-ne v10, v12, :cond_4

    .line 126
    :cond_3
    :goto_1
    move v10, v11

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 131
    move-result v10

    .line 132
    if-lt v8, v10, :cond_5

    .line 134
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/foundation/layout/t4;->m()I

    .line 137
    move-result v10

    .line 138
    if-lt v7, v10, :cond_5

    .line 140
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/foundation/layout/t4;->p()Landroidx/compose/foundation/layout/p4$a;

    .line 143
    move-result-object v10

    .line 144
    sget-object v12, Landroidx/compose/foundation/layout/p4$a;->ExpandOrCollapseIndicator:Landroidx/compose/foundation/layout/p4$a;

    .line 146
    if-ne v10, v12, :cond_5

    .line 148
    goto :goto_1

    .line 149
    :cond_5
    move v10, v5

    .line 150
    :goto_2
    sub-int/2addr v8, v10

    .line 151
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 154
    move-result v10

    .line 155
    invoke-static {v8, v10}, Ljava/lang/Math;->min(II)I

    .line 158
    move-result v10

    .line 159
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->tw([I)I

    .line 162
    move-result v8

    .line 163
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 166
    move-result v12

    .line 167
    sub-int/2addr v12, v11

    .line 168
    mul-int v12, v12, p4

    .line 170
    add-int/2addr v12, v8

    .line 171
    if-eqz v4, :cond_11

    .line 173
    aget v4, v2, v5

    .line 175
    invoke-static {v2}, Lkotlin/collections/ArraysKt;->Me([I)I

    .line 178
    move-result v8

    .line 179
    if-gt v11, v8, :cond_7

    .line 181
    move v13, v11

    .line 182
    :goto_3
    aget v14, v2, v13

    .line 184
    if-ge v4, v14, :cond_6

    .line 186
    move v4, v14

    .line 187
    :cond_6
    if-eq v13, v8, :cond_7

    .line 189
    add-int/lit8 v13, v13, 0x1

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    if-eqz v3, :cond_10

    .line 194
    aget v3, v1, v5

    .line 196
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->Me([I)I

    .line 199
    move-result v5

    .line 200
    if-gt v11, v5, :cond_9

    .line 202
    :goto_4
    aget v8, v1, v11

    .line 204
    if-ge v3, v8, :cond_8

    .line 206
    move v3, v8

    .line 207
    :cond_8
    if-eq v11, v5, :cond_9

    .line 209
    add-int/lit8 v11, v11, 0x1

    .line 211
    goto :goto_4

    .line 212
    :cond_9
    move v11, v3

    .line 213
    move v3, v12

    .line 214
    :goto_5
    if-gt v11, v12, :cond_f

    .line 216
    if-ne v4, v9, :cond_a

    .line 218
    goto :goto_7

    .line 219
    :cond_a
    add-int v3, v11, v12

    .line 221
    div-int/lit8 v3, v3, 0x2

    .line 223
    move/from16 v4, p4

    .line 225
    move/from16 v5, p5

    .line 227
    move-object/from16 v8, p8

    .line 229
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/layout/o4;->D(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J

    .line 232
    move-result-wide v13

    .line 233
    const/16 v0, 0x20

    .line 235
    shr-long v4, v13, v0

    .line 237
    long-to-int v4, v4

    .line 238
    const-wide v5, 0xffffffffL

    .line 243
    and-long/2addr v5, v13

    .line 244
    long-to-int v0, v5

    .line 245
    if-gt v4, v9, :cond_e

    .line 247
    if-ge v0, v10, :cond_b

    .line 249
    goto :goto_6

    .line 250
    :cond_b
    if-ge v4, v9, :cond_d

    .line 252
    add-int/lit8 v12, v3, -0x1

    .line 254
    :cond_c
    move-object/from16 v0, p0

    .line 256
    move/from16 v6, p6

    .line 258
    move/from16 v7, p7

    .line 260
    goto :goto_5

    .line 261
    :cond_d
    return v3

    .line 262
    :cond_e
    :goto_6
    add-int/lit8 v11, v3, 0x1

    .line 264
    if-le v11, v12, :cond_c

    .line 266
    return v11

    .line 267
    :cond_f
    :goto_7
    return v3

    .line 268
    :cond_10
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 270
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 273
    throw v0

    .line 274
    :cond_11
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 276
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 279
    throw v0
.end method

.method public static final I(Landroidx/compose/ui/layout/h1;JII[ILandroidx/compose/runtime/collection/d;Landroidx/compose/foundation/layout/w4;[I)Landroidx/compose/ui/layout/g1;
    .locals 8
    .param p0    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/collection/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/w4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "JII[I",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/ui/layout/g1;",
            ">;",
            "Landroidx/compose/foundation/layout/w4;",
            "[I)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p7}, Landroidx/compose/foundation/layout/w4;->i()Z

    .line 4
    move-result v0

    .line 5
    invoke-interface {p7}, Landroidx/compose/foundation/layout/w4;->q()Landroidx/compose/foundation/layout/t$n;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p7}, Landroidx/compose/foundation/layout/w4;->u()Landroidx/compose/foundation/layout/t$e;

    .line 12
    move-result-object v2

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-interface {v1}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 18
    move-result v2

    .line 19
    invoke-interface {p0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {p6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 26
    move-result v3

    .line 27
    add-int/lit8 v3, v3, -0x1

    .line 29
    mul-int/2addr v3, v2

    .line 30
    add-int/2addr v3, p4

    .line 31
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 34
    move-result p4

    .line 35
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 38
    move-result v2

    .line 39
    if-ge v3, p4, :cond_0

    .line 41
    move v3, p4

    .line 42
    :cond_0
    if-le v3, v2, :cond_1

    .line 44
    :goto_0
    move-object/from16 v7, p8

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v2, v3

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    invoke-interface {v1, p0, v2, p5, v7}, Landroidx/compose/foundation/layout/t$n;->f(Landroidx/compose/ui/unit/e;I[I[I)V

    .line 52
    goto :goto_3

    .line 53
    :cond_2
    move-object/from16 v7, p8

    .line 55
    invoke-interface {v2}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 58
    move-result v1

    .line 59
    invoke-interface {p0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 62
    move-result v1

    .line 63
    invoke-virtual {p6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 66
    move-result v3

    .line 67
    add-int/lit8 v3, v3, -0x1

    .line 69
    mul-int/2addr v3, v1

    .line 70
    add-int/2addr v3, p4

    .line 71
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 74
    move-result p4

    .line 75
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 78
    move-result v1

    .line 79
    if-ge v3, p4, :cond_3

    .line 81
    move v3, p4

    .line 82
    :cond_3
    if-le v3, v1, :cond_4

    .line 84
    move v4, v1

    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move v4, v3

    .line 87
    :goto_2
    invoke-interface {p0}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 90
    move-result-object v6

    .line 91
    move-object v3, p0

    .line 92
    move-object v5, p5

    .line 93
    invoke-interface/range {v2 .. v7}, Landroidx/compose/foundation/layout/t$e;->c(Landroidx/compose/ui/unit/e;I[ILandroidx/compose/ui/unit/x;[I)V

    .line 96
    move v2, v4

    .line 97
    :goto_3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 100
    move-result p4

    .line 101
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 104
    move-result p1

    .line 105
    if-ge p3, p4, :cond_5

    .line 107
    move p3, p4

    .line 108
    :cond_5
    if-le p3, p1, :cond_6

    .line 110
    goto :goto_4

    .line 111
    :cond_6
    move p1, p3

    .line 112
    :goto_4
    if-eqz v0, :cond_7

    .line 114
    move p2, p1

    .line 115
    move p3, v2

    .line 116
    goto :goto_5

    .line 117
    :cond_7
    move p3, p1

    .line 118
    move p2, v2

    .line 119
    :goto_5
    new-instance p5, Landroidx/compose/foundation/layout/i4;

    .line 121
    invoke-direct {p5, p6}, Landroidx/compose/foundation/layout/i4;-><init>(Landroidx/compose/runtime/collection/d;)V

    .line 124
    const/4 p1, 0x0

    .line 125
    const/4 p4, 0x0

    .line 126
    const/4 p6, 0x4

    .line 127
    move-object p7, p1

    .line 128
    move-object p1, p0

    .line 129
    invoke-static/range {p1 .. p7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 132
    move-result-object p0

    .line 133
    return-object p0
.end method

.method private static final J(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-ge v0, p0, :cond_0

    .line 10
    aget-object v1, p1, v0

    .line 12
    check-cast v1, Landroidx/compose/ui/layout/g1;

    .line 14
    invoke-interface {v1}, Landroidx/compose/ui/layout/g1;->y()V

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method public static final K(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;
    .locals 17
    .param p0    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x48a0
        key = 0x582ba447
        startOffset = 0x446a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    move/from16 v1, p4

    .line 5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    const-string v2, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:439)"

    .line 13
    const v3, 0x582ba447

    .line 16
    const/4 v4, -0x1

    .line 17
    invoke-static {v3, v1, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 20
    :cond_0
    and-int/lit8 v2, v1, 0xe

    .line 22
    xor-int/lit8 v2, v2, 0x6

    .line 24
    const/4 v3, 0x4

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    move-object/from16 v8, p0

    .line 29
    if-le v2, v3, :cond_1

    .line 31
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 37
    :cond_1
    and-int/lit8 v2, v1, 0x6

    .line 39
    if-ne v2, v3, :cond_3

    .line 41
    :cond_2
    move v2, v5

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    move v2, v4

    .line 44
    :goto_0
    and-int/lit8 v3, v1, 0x70

    .line 46
    xor-int/lit8 v3, v3, 0x30

    .line 48
    const/16 v6, 0x20

    .line 50
    move-object/from16 v9, p1

    .line 52
    if-le v3, v6, :cond_4

    .line 54
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_5

    .line 60
    :cond_4
    and-int/lit8 v3, v1, 0x30

    .line 62
    if-ne v3, v6, :cond_6

    .line 64
    :cond_5
    move v3, v5

    .line 65
    goto :goto_1

    .line 66
    :cond_6
    move v3, v4

    .line 67
    :goto_1
    or-int/2addr v2, v3

    .line 68
    and-int/lit16 v3, v1, 0x380

    .line 70
    xor-int/lit16 v3, v3, 0x180

    .line 72
    const/16 v6, 0x100

    .line 74
    move/from16 v13, p2

    .line 76
    if-le v3, v6, :cond_7

    .line 78
    invoke-interface {v0, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_8

    .line 84
    :cond_7
    and-int/lit16 v1, v1, 0x180

    .line 86
    if-ne v1, v6, :cond_9

    .line 88
    :cond_8
    move v4, v5

    .line 89
    :cond_9
    or-int v1, v2, v4

    .line 91
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v2

    .line 95
    if-nez v1, :cond_a

    .line 97
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 99
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 102
    move-result-object v1

    .line 103
    if-ne v2, v1, :cond_b

    .line 105
    :cond_a
    invoke-interface {v8}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 108
    move-result v10

    .line 109
    sget-object v11, Landroidx/compose/foundation/layout/o4;->a:Landroidx/compose/foundation/layout/a2;

    .line 111
    invoke-interface {v9}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 114
    move-result v12

    .line 115
    sget-object v1, Landroidx/compose/foundation/layout/n5;->g:Landroidx/compose/foundation/layout/n5$a;

    .line 117
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Landroidx/compose/foundation/layout/n5;->e()Landroidx/compose/foundation/layout/n5;

    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/p4;->b()Landroidx/compose/foundation/layout/t4;

    .line 127
    move-result-object v15

    .line 128
    new-instance v6, Landroidx/compose/foundation/layout/g5;

    .line 130
    const/16 v16, 0x0

    .line 132
    const/4 v7, 0x1

    .line 133
    const v14, 0x7fffffff

    .line 136
    invoke-direct/range {v6 .. v16}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 139
    new-instance v2, Landroidx/compose/foundation/layout/o4$b;

    .line 141
    invoke-direct {v2, v6}, Landroidx/compose/foundation/layout/o4$b;-><init>(Landroidx/compose/ui/layout/m1;)V

    .line 144
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 147
    :cond_b
    check-cast v2, Landroidx/compose/ui/layout/f1;

    .line 149
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_c

    .line 155
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 158
    :cond_c
    return-object v2
.end method

.method public static final L(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;
    .locals 18
    .param p0    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4cdf
        key = -0x77d057b1
        startOffset = 0x48dc
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    move-object/from16 v1, p6

    .line 5
    move/from16 v2, p7

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    const-string v3, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)"

    .line 15
    const v4, -0x77d057b1    # -5.2859993E-34f

    .line 18
    const/4 v5, -0x1

    .line 19
    invoke-static {v4, v2, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_0
    and-int/lit8 v3, v2, 0xe

    .line 24
    xor-int/lit8 v3, v3, 0x6

    .line 26
    const/4 v4, 0x4

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x1

    .line 29
    move-object/from16 v9, p0

    .line 31
    if-le v3, v4, :cond_1

    .line 33
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_2

    .line 39
    :cond_1
    and-int/lit8 v3, v2, 0x6

    .line 41
    if-ne v3, v4, :cond_3

    .line 43
    :cond_2
    move v3, v6

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move v3, v5

    .line 46
    :goto_0
    and-int/lit8 v4, v2, 0x70

    .line 48
    xor-int/lit8 v4, v4, 0x30

    .line 50
    const/16 v7, 0x20

    .line 52
    move-object/from16 v10, p1

    .line 54
    if-le v4, v7, :cond_4

    .line 56
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_5

    .line 62
    :cond_4
    and-int/lit8 v4, v2, 0x30

    .line 64
    if-ne v4, v7, :cond_6

    .line 66
    :cond_5
    move v4, v6

    .line 67
    goto :goto_1

    .line 68
    :cond_6
    move v4, v5

    .line 69
    :goto_1
    or-int/2addr v3, v4

    .line 70
    and-int/lit16 v4, v2, 0x380

    .line 72
    xor-int/lit16 v4, v4, 0x180

    .line 74
    const/16 v7, 0x100

    .line 76
    if-le v4, v7, :cond_7

    .line 78
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_8

    .line 84
    :cond_7
    and-int/lit16 v4, v2, 0x180

    .line 86
    if-ne v4, v7, :cond_9

    .line 88
    :cond_8
    move v4, v6

    .line 89
    goto :goto_2

    .line 90
    :cond_9
    move v4, v5

    .line 91
    :goto_2
    or-int/2addr v3, v4

    .line 92
    and-int/lit16 v4, v2, 0x1c00

    .line 94
    xor-int/lit16 v4, v4, 0xc00

    .line 96
    const/16 v7, 0x800

    .line 98
    move/from16 v14, p3

    .line 100
    if-le v4, v7, :cond_a

    .line 102
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_b

    .line 108
    :cond_a
    and-int/lit16 v4, v2, 0xc00

    .line 110
    if-ne v4, v7, :cond_c

    .line 112
    :cond_b
    move v4, v6

    .line 113
    goto :goto_3

    .line 114
    :cond_c
    move v4, v5

    .line 115
    :goto_3
    or-int/2addr v3, v4

    .line 116
    const v4, 0xe000

    .line 119
    and-int/2addr v4, v2

    .line 120
    xor-int/lit16 v4, v4, 0x6000

    .line 122
    const/16 v7, 0x4000

    .line 124
    move/from16 v15, p4

    .line 126
    if-le v4, v7, :cond_d

    .line 128
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v4

    .line 132
    if-nez v4, :cond_e

    .line 134
    :cond_d
    and-int/lit16 v2, v2, 0x6000

    .line 136
    if-ne v2, v7, :cond_f

    .line 138
    :cond_e
    move v5, v6

    .line 139
    :cond_f
    or-int v2, v3, v5

    .line 141
    move-object/from16 v3, p5

    .line 143
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 146
    move-result v4

    .line 147
    or-int/2addr v2, v4

    .line 148
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 151
    move-result-object v4

    .line 152
    if-nez v2, :cond_10

    .line 154
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 156
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 159
    move-result-object v2

    .line 160
    if-ne v4, v2, :cond_11

    .line 162
    :cond_10
    invoke-interface {v9}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 165
    move-result v11

    .line 166
    sget-object v2, Landroidx/compose/foundation/layout/a2;->a:Landroidx/compose/foundation/layout/a2$b;

    .line 168
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    new-instance v12, Landroidx/compose/foundation/layout/a2$d;

    .line 173
    invoke-direct {v12, v0}, Landroidx/compose/foundation/layout/a2$d;-><init>(Landroidx/compose/ui/e$c;)V

    .line 176
    invoke-interface {v10}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 179
    move-result v13

    .line 180
    new-instance v7, Landroidx/compose/foundation/layout/g5;

    .line 182
    const/4 v8, 0x1

    .line 183
    const/16 v17, 0x0

    .line 185
    move-object/from16 v16, v3

    .line 187
    invoke-direct/range {v7 .. v17}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 190
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 193
    move-object v4, v7

    .line 194
    :cond_11
    check-cast v4, Landroidx/compose/foundation/layout/g5;

    .line 196
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_12

    .line 202
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 205
    :cond_12
    return-object v4
.end method

.method private static final M(Ljava/util/Iterator;Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Iterator<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;",
            "Landroidx/compose/foundation/layout/u4;",
            ")",
            "Landroidx/compose/ui/layout/e1;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    instance-of v0, p0, Landroidx/compose/foundation/layout/j1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/compose/foundation/layout/j1;

    .line 7
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/layout/j1;->b(Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;

    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/compose/ui/layout/e1;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/o4;->q(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/layout/o4;->l(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/layout/o4;->m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/layout/t2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/o4;->J(Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/layout/t2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/foundation/layout/o4;->s(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/foundation/layout/o4;->n(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/layout/o4;->r(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/w3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x27e8
        key = -0x73e54481
        startOffset = 0x231b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/ui/e$b;",
            "II",
            "Landroidx/compose/foundation/layout/w3;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/b4;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "The overflow parameter has been deprecated"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p7

    .line 3
    move/from16 v9, p9

    .line 5
    const v0, -0x73e54481

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v3, v9, 0x6

    .line 20
    move v4, v3

    .line 21
    move-object/from16 v3, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 26
    if-nez v3, :cond_2

    .line 28
    move-object/from16 v3, p0

    .line 30
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v9

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 43
    move v4, v9

    .line 44
    :goto_1
    and-int/lit8 v5, p10, 0x2

    .line 46
    if-eqz v5, :cond_4

    .line 48
    or-int/lit8 v4, v4, 0x30

    .line 50
    :cond_3
    move-object/from16 v6, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v6, v9, 0x30

    .line 55
    if-nez v6, :cond_3

    .line 57
    move-object/from16 v6, p1

    .line 59
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_5

    .line 65
    const/16 v7, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v7, 0x10

    .line 70
    :goto_2
    or-int/2addr v4, v7

    .line 71
    :goto_3
    and-int/lit8 v7, p10, 0x4

    .line 73
    if-eqz v7, :cond_7

    .line 75
    or-int/lit16 v4, v4, 0x180

    .line 77
    :cond_6
    move-object/from16 v10, p2

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v10, v9, 0x180

    .line 82
    if-nez v10, :cond_6

    .line 84
    move-object/from16 v10, p2

    .line 86
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 89
    move-result v11

    .line 90
    if-eqz v11, :cond_8

    .line 92
    const/16 v11, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v11, 0x80

    .line 97
    :goto_4
    or-int/2addr v4, v11

    .line 98
    :goto_5
    and-int/lit8 v11, p10, 0x8

    .line 100
    if-eqz v11, :cond_a

    .line 102
    or-int/lit16 v4, v4, 0xc00

    .line 104
    :cond_9
    move-object/from16 v12, p3

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v12, v9, 0xc00

    .line 109
    if-nez v12, :cond_9

    .line 111
    move-object/from16 v12, p3

    .line 113
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v13

    .line 117
    if-eqz v13, :cond_b

    .line 119
    const/16 v13, 0x800

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v13, 0x400

    .line 124
    :goto_6
    or-int/2addr v4, v13

    .line 125
    :goto_7
    and-int/lit8 v13, p10, 0x10

    .line 127
    if-eqz v13, :cond_d

    .line 129
    or-int/lit16 v4, v4, 0x6000

    .line 131
    :cond_c
    move/from16 v14, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v14, v9, 0x6000

    .line 136
    if-nez v14, :cond_c

    .line 138
    move/from16 v14, p4

    .line 140
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 143
    move-result v15

    .line 144
    if-eqz v15, :cond_e

    .line 146
    const/16 v15, 0x4000

    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v15, 0x2000

    .line 151
    :goto_8
    or-int/2addr v4, v15

    .line 152
    :goto_9
    and-int/lit8 v15, p10, 0x20

    .line 154
    const/high16 v17, 0x30000

    .line 156
    if-eqz v15, :cond_f

    .line 158
    or-int v4, v4, v17

    .line 160
    move/from16 v0, p5

    .line 162
    goto :goto_b

    .line 163
    :cond_f
    and-int v17, v9, v17

    .line 165
    move/from16 v0, p5

    .line 167
    if-nez v17, :cond_11

    .line 169
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 172
    move-result v17

    .line 173
    if-eqz v17, :cond_10

    .line 175
    const/high16 v17, 0x20000

    .line 177
    goto :goto_a

    .line 178
    :cond_10
    const/high16 v17, 0x10000

    .line 180
    :goto_a
    or-int v4, v4, v17

    .line 182
    :cond_11
    :goto_b
    and-int/lit8 v17, p10, 0x40

    .line 184
    const/high16 v18, 0x180000

    .line 186
    if-eqz v17, :cond_12

    .line 188
    or-int v4, v4, v18

    .line 190
    move-object/from16 v0, p6

    .line 192
    goto :goto_d

    .line 193
    :cond_12
    and-int v18, v9, v18

    .line 195
    move-object/from16 v0, p6

    .line 197
    if-nez v18, :cond_14

    .line 199
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 202
    move-result v19

    .line 203
    if-eqz v19, :cond_13

    .line 205
    const/high16 v19, 0x100000

    .line 207
    goto :goto_c

    .line 208
    :cond_13
    const/high16 v19, 0x80000

    .line 210
    :goto_c
    or-int v4, v4, v19

    .line 212
    :cond_14
    :goto_d
    const/high16 v19, 0xc00000

    .line 214
    and-int v19, v9, v19

    .line 216
    if-nez v19, :cond_16

    .line 218
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 221
    move-result v19

    .line 222
    if-eqz v19, :cond_15

    .line 224
    const/high16 v19, 0x800000

    .line 226
    goto :goto_e

    .line 227
    :cond_15
    const/high16 v19, 0x400000

    .line 229
    :goto_e
    or-int v4, v4, v19

    .line 231
    :cond_16
    const v19, 0x492493

    .line 234
    and-int v0, v4, v19

    .line 236
    move/from16 v19, v2

    .line 238
    const v2, 0x492492

    .line 241
    if-eq v0, v2, :cond_17

    .line 243
    const/4 v0, 0x1

    .line 244
    goto :goto_f

    .line 245
    :cond_17
    const/4 v0, 0x0

    .line 246
    :goto_f
    and-int/lit8 v2, v4, 0x1

    .line 248
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_2d

    .line 254
    if-eqz v19, :cond_18

    .line 256
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 258
    goto :goto_10

    .line 259
    :cond_18
    move-object/from16 v0, p0

    .line 261
    :goto_10
    if-eqz v5, :cond_19

    .line 263
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 265
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 268
    move-result-object v2

    .line 269
    move-object v10, v2

    .line 270
    goto :goto_11

    .line 271
    :cond_19
    move-object v10, v6

    .line 272
    :goto_11
    if-eqz v7, :cond_1a

    .line 274
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 276
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 279
    move-result-object v2

    .line 280
    move/from16 v20, v11

    .line 282
    move-object v11, v2

    .line 283
    move/from16 v2, v20

    .line 285
    goto :goto_12

    .line 286
    :cond_1a
    move v2, v11

    .line 287
    move-object/from16 v11, p2

    .line 289
    :goto_12
    if-eqz v2, :cond_1b

    .line 291
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 293
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 296
    move-result-object v2

    .line 297
    move-object v12, v2

    .line 298
    :cond_1b
    const v2, 0x7fffffff

    .line 301
    if-eqz v13, :cond_1c

    .line 303
    move v13, v2

    .line 304
    goto :goto_13

    .line 305
    :cond_1c
    move v13, v14

    .line 306
    :goto_13
    if-eqz v15, :cond_1d

    .line 308
    move v14, v2

    .line 309
    goto :goto_14

    .line 310
    :cond_1d
    move/from16 v14, p5

    .line 312
    :goto_14
    if-eqz v17, :cond_1e

    .line 314
    sget-object v2, Landroidx/compose/foundation/layout/w3;->g:Landroidx/compose/foundation/layout/w3$a;

    .line 316
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    invoke-static {}, Landroidx/compose/foundation/layout/w3;->d()Landroidx/compose/foundation/layout/w3;

    .line 322
    move-result-object v2

    .line 323
    goto :goto_15

    .line 324
    :cond_1e
    move-object/from16 v2, p6

    .line 326
    :goto_15
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 329
    move-result v5

    .line 330
    if-eqz v5, :cond_1f

    .line 332
    const/4 v5, -0x1

    .line 333
    const-string v6, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:213)"

    .line 335
    const v7, -0x73e54481

    .line 338
    invoke-static {v7, v4, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 341
    :cond_1f
    const/high16 v5, 0x380000

    .line 343
    and-int/2addr v5, v4

    .line 344
    const/high16 v6, 0x100000

    .line 346
    if-ne v5, v6, :cond_20

    .line 348
    const/4 v6, 0x1

    .line 349
    goto :goto_16

    .line 350
    :cond_20
    const/4 v6, 0x0

    .line 351
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 354
    move-result-object v7

    .line 355
    if-nez v6, :cond_21

    .line 357
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 359
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 362
    move-result-object v6

    .line 363
    if-ne v7, v6, :cond_22

    .line 365
    :cond_21
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/p4;->b()Landroidx/compose/foundation/layout/t4;

    .line 368
    move-result-object v7

    .line 369
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 372
    :cond_22
    move-object v15, v7

    .line 373
    check-cast v15, Landroidx/compose/foundation/layout/t4;

    .line 375
    shr-int/lit8 v6, v4, 0x3

    .line 377
    const v7, 0xfffe

    .line 380
    and-int v17, v6, v7

    .line 382
    move-object/from16 v16, v1

    .line 384
    invoke-static/range {v10 .. v17}, Landroidx/compose/foundation/layout/o4;->y(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;

    .line 387
    move-result-object v1

    .line 388
    move-object/from16 v7, v16

    .line 390
    const/high16 v6, 0x100000

    .line 392
    if-ne v5, v6, :cond_23

    .line 394
    const/4 v5, 0x1

    .line 395
    goto :goto_17

    .line 396
    :cond_23
    const/4 v5, 0x0

    .line 397
    :goto_17
    const/high16 v6, 0x1c00000

    .line 399
    and-int/2addr v6, v4

    .line 400
    const/high16 v3, 0x800000

    .line 402
    if-ne v6, v3, :cond_24

    .line 404
    const/4 v3, 0x1

    .line 405
    goto :goto_18

    .line 406
    :cond_24
    const/4 v3, 0x0

    .line 407
    :goto_18
    or-int/2addr v3, v5

    .line 408
    const/high16 v5, 0x70000

    .line 410
    and-int/2addr v4, v5

    .line 411
    const/high16 v5, 0x20000

    .line 413
    if-ne v4, v5, :cond_25

    .line 415
    const/4 v4, 0x1

    .line 416
    goto :goto_19

    .line 417
    :cond_25
    const/4 v4, 0x0

    .line 418
    :goto_19
    or-int/2addr v3, v4

    .line 419
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 422
    move-result-object v4

    .line 423
    if-nez v3, :cond_26

    .line 425
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 427
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 430
    move-result-object v3

    .line 431
    if-ne v4, v3, :cond_27

    .line 433
    :cond_26
    new-instance v4, Ljava/util/ArrayList;

    .line 435
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 438
    new-instance v3, Landroidx/compose/foundation/layout/f4;

    .line 440
    invoke-direct {v3, v8}, Landroidx/compose/foundation/layout/f4;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 443
    new-instance v5, Landroidx/compose/runtime/internal/z;

    .line 445
    const v6, -0x668b5731

    .line 448
    const/4 v8, 0x1

    .line 449
    invoke-direct {v5, v6, v8, v3}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 452
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 455
    invoke-virtual {v2, v15, v4}, Landroidx/compose/foundation/layout/p4;->a(Landroidx/compose/foundation/layout/t4;Ljava/util/List;)V

    .line 458
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 461
    :cond_27
    check-cast v4, Ljava/util/List;

    .line 463
    invoke-static {v4}, Landroidx/compose/ui/layout/s0;->e(Ljava/util/List;)Lkotlin/jvm/functions/Function2;

    .line 466
    move-result-object v3

    .line 467
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 470
    move-result v4

    .line 471
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 474
    move-result-object v5

    .line 475
    if-nez v4, :cond_28

    .line 477
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 479
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 482
    move-result-object v4

    .line 483
    if-ne v5, v4, :cond_29

    .line 485
    :cond_28
    new-instance v5, Landroidx/compose/ui/layout/n1;

    .line 487
    invoke-direct {v5, v1}, Landroidx/compose/ui/layout/n1;-><init>(Landroidx/compose/ui/layout/m1;)V

    .line 490
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 493
    :cond_29
    check-cast v5, Landroidx/compose/ui/layout/f1;

    .line 495
    const/4 v1, 0x0

    .line 496
    invoke-static {v7, v1}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 499
    move-result-wide v17

    .line 500
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->hashCode(J)I

    .line 503
    move-result v1

    .line 504
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 507
    move-result-object v4

    .line 508
    invoke-static {v7, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 511
    move-result-object v6

    .line 512
    sget-object v8, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 514
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 517
    move-result-object v15

    .line 518
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 521
    move-result-object v17

    .line 522
    if-eqz v17, :cond_2c

    .line 524
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->A()V

    .line 527
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 530
    move-result v17

    .line 531
    if-eqz v17, :cond_2a

    .line 533
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 536
    goto :goto_1a

    .line 537
    :cond_2a
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 540
    :goto_1a
    invoke-static {v8, v7, v5, v7, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 543
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 546
    move-result-object v1

    .line 547
    invoke-static {v8, v7, v1, v7}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 550
    move-result-object v1

    .line 551
    invoke-static {v7, v6, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 554
    const/16 v16, 0x0

    .line 556
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 559
    move-result-object v1

    .line 560
    check-cast v3, Landroidx/compose/runtime/internal/z;

    .line 562
    invoke-virtual {v3, v7, v1}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->y()V

    .line 568
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 571
    move-result v1

    .line 572
    if-eqz v1, :cond_2b

    .line 574
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 577
    :cond_2b
    move-object v1, v0

    .line 578
    move-object/from16 v16, v7

    .line 580
    move-object v3, v11

    .line 581
    move v5, v13

    .line 582
    move v6, v14

    .line 583
    move-object v7, v2

    .line 584
    move-object v2, v10

    .line 585
    :goto_1b
    move-object v4, v12

    .line 586
    goto :goto_1c

    .line 587
    :cond_2c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 590
    const/4 v0, 0x0

    .line 591
    throw v0

    .line 592
    :cond_2d
    move-object v7, v1

    .line 593
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 596
    move-object/from16 v1, p0

    .line 598
    move-object/from16 v3, p2

    .line 600
    move-object v2, v6

    .line 601
    move-object/from16 v16, v7

    .line 603
    move v5, v14

    .line 604
    move/from16 v6, p5

    .line 606
    move-object/from16 v7, p6

    .line 608
    goto :goto_1b

    .line 609
    :goto_1c
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 612
    move-result-object v11

    .line 613
    if-eqz v11, :cond_2e

    .line 615
    new-instance v0, Landroidx/compose/foundation/layout/g4;

    .line 617
    move-object/from16 v8, p7

    .line 619
    move/from16 v10, p10

    .line 621
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/layout/g4;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;II)V

    .line 624
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 626
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 629
    :cond_2e
    return-void
.end method

.method public static final k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2f85
        key = 0x51c4b3fb
        startOffset = 0x2d14
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/ui/e$b;",
            "II",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/b4;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, 0x51c4b3fb

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v8, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v8, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v8

    .line 42
    :goto_1
    and-int/lit8 v5, p9, 0x2

    .line 44
    if-eqz v5, :cond_4

    .line 46
    or-int/lit8 v4, v4, 0x30

    .line 48
    :cond_3
    move-object/from16 v6, p1

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    and-int/lit8 v6, v8, 0x30

    .line 53
    if-nez v6, :cond_3

    .line 55
    move-object/from16 v6, p1

    .line 57
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_5

    .line 63
    const/16 v7, 0x20

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 v7, 0x10

    .line 68
    :goto_2
    or-int/2addr v4, v7

    .line 69
    :goto_3
    and-int/lit8 v7, p9, 0x4

    .line 71
    if-eqz v7, :cond_7

    .line 73
    or-int/lit16 v4, v4, 0x180

    .line 75
    :cond_6
    move-object/from16 v9, p2

    .line 77
    goto :goto_5

    .line 78
    :cond_7
    and-int/lit16 v9, v8, 0x180

    .line 80
    if-nez v9, :cond_6

    .line 82
    move-object/from16 v9, p2

    .line 84
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 87
    move-result v10

    .line 88
    if-eqz v10, :cond_8

    .line 90
    const/16 v10, 0x100

    .line 92
    goto :goto_4

    .line 93
    :cond_8
    const/16 v10, 0x80

    .line 95
    :goto_4
    or-int/2addr v4, v10

    .line 96
    :goto_5
    and-int/lit8 v10, p9, 0x8

    .line 98
    if-eqz v10, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move-object/from16 v11, p3

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v8, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move-object/from16 v11, p3

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_b

    .line 117
    const/16 v12, 0x800

    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v12, 0x400

    .line 122
    :goto_6
    or-int/2addr v4, v12

    .line 123
    :goto_7
    and-int/lit8 v12, p9, 0x10

    .line 125
    if-eqz v12, :cond_d

    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 129
    :cond_c
    move/from16 v13, p4

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v8, 0x6000

    .line 134
    if-nez v13, :cond_c

    .line 136
    move/from16 v13, p4

    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 144
    const/16 v14, 0x4000

    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    and-int/lit8 v14, p9, 0x20

    .line 152
    const/high16 v15, 0x30000

    .line 154
    if-eqz v14, :cond_10

    .line 156
    or-int/2addr v4, v15

    .line 157
    :cond_f
    move/from16 v15, p5

    .line 159
    goto :goto_b

    .line 160
    :cond_10
    and-int/2addr v15, v8

    .line 161
    if-nez v15, :cond_f

    .line 163
    move/from16 v15, p5

    .line 165
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 168
    move-result v16

    .line 169
    if-eqz v16, :cond_11

    .line 171
    const/high16 v16, 0x20000

    .line 173
    goto :goto_a

    .line 174
    :cond_11
    const/high16 v16, 0x10000

    .line 176
    :goto_a
    or-int v4, v4, v16

    .line 178
    :goto_b
    const/high16 v16, 0x180000

    .line 180
    and-int v17, v8, v16

    .line 182
    move-object/from16 v0, p6

    .line 184
    if-nez v17, :cond_13

    .line 186
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 189
    move-result v18

    .line 190
    if-eqz v18, :cond_12

    .line 192
    const/high16 v18, 0x100000

    .line 194
    goto :goto_c

    .line 195
    :cond_12
    const/high16 v18, 0x80000

    .line 197
    :goto_c
    or-int v4, v4, v18

    .line 199
    :cond_13
    const v18, 0x92493

    .line 202
    and-int v0, v4, v18

    .line 204
    move/from16 p7, v2

    .line 206
    const v2, 0x92492

    .line 209
    if-eq v0, v2, :cond_14

    .line 211
    const/4 v0, 0x1

    .line 212
    goto :goto_d

    .line 213
    :cond_14
    const/4 v0, 0x0

    .line 214
    :goto_d
    and-int/lit8 v2, v4, 0x1

    .line 216
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_1d

    .line 222
    if-eqz p7, :cond_15

    .line 224
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 226
    move-object v9, v0

    .line 227
    goto :goto_e

    .line 228
    :cond_15
    move-object v9, v3

    .line 229
    :goto_e
    if-eqz v5, :cond_16

    .line 231
    sget-object v0, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 233
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 236
    move-result-object v0

    .line 237
    move/from16 v20, v10

    .line 239
    move-object v10, v0

    .line 240
    move/from16 v0, v20

    .line 242
    goto :goto_f

    .line 243
    :cond_16
    move v0, v10

    .line 244
    move-object v10, v6

    .line 245
    :goto_f
    if-eqz v7, :cond_17

    .line 247
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 249
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 252
    move-result-object v2

    .line 253
    move-object v11, v2

    .line 254
    goto :goto_10

    .line 255
    :cond_17
    move-object/from16 v11, p2

    .line 257
    :goto_10
    if-eqz v0, :cond_18

    .line 259
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 261
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->u()Landroidx/compose/ui/e$b;

    .line 264
    move-result-object v0

    .line 265
    move/from16 v20, v12

    .line 267
    move-object v12, v0

    .line 268
    move/from16 v0, v20

    .line 270
    goto :goto_11

    .line 271
    :cond_18
    move v0, v12

    .line 272
    move-object/from16 v12, p3

    .line 274
    :goto_11
    const v2, 0x7fffffff

    .line 277
    if-eqz v0, :cond_19

    .line 279
    move v13, v2

    .line 280
    :cond_19
    if-eqz v14, :cond_1a

    .line 282
    move v14, v2

    .line 283
    goto :goto_12

    .line 284
    :cond_1a
    move v14, v15

    .line 285
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_1b

    .line 291
    const/4 v0, -0x1

    .line 292
    const-string v2, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:271)"

    .line 294
    const v3, 0x51c4b3fb

    .line 297
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 300
    :cond_1b
    sget-object v0, Landroidx/compose/foundation/layout/w3;->g:Landroidx/compose/foundation/layout/w3$a;

    .line 302
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    invoke-static {}, Landroidx/compose/foundation/layout/w3;->d()Landroidx/compose/foundation/layout/w3;

    .line 308
    move-result-object v15

    .line 309
    and-int/lit8 v0, v4, 0xe

    .line 311
    or-int v0, v0, v16

    .line 313
    and-int/lit8 v2, v4, 0x70

    .line 315
    or-int/2addr v0, v2

    .line 316
    and-int/lit16 v2, v4, 0x380

    .line 318
    or-int/2addr v0, v2

    .line 319
    and-int/lit16 v2, v4, 0x1c00

    .line 321
    or-int/2addr v0, v2

    .line 322
    const v2, 0xe000

    .line 325
    and-int/2addr v2, v4

    .line 326
    or-int/2addr v0, v2

    .line 327
    const/high16 v2, 0x70000

    .line 329
    and-int/2addr v2, v4

    .line 330
    or-int/2addr v0, v2

    .line 331
    shl-int/lit8 v2, v4, 0x3

    .line 333
    const/high16 v3, 0x1c00000

    .line 335
    and-int/2addr v2, v3

    .line 336
    or-int v18, v0, v2

    .line 338
    const/16 v19, 0x0

    .line 340
    move-object/from16 v16, p6

    .line 342
    move-object/from16 v17, v1

    .line 344
    invoke-static/range {v9 .. v19}, Landroidx/compose/foundation/layout/o4;->j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 347
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_1c

    .line 353
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 356
    :cond_1c
    move-object v1, v9

    .line 357
    move-object v2, v10

    .line 358
    move-object v3, v11

    .line 359
    move-object v4, v12

    .line 360
    move v6, v14

    .line 361
    :goto_13
    move v5, v13

    .line 362
    goto :goto_14

    .line 363
    :cond_1d
    move-object/from16 v17, v1

    .line 365
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 368
    move-object/from16 v4, p3

    .line 370
    move-object v1, v3

    .line 371
    move-object v2, v6

    .line 372
    move v6, v15

    .line 373
    move-object/from16 v3, p2

    .line 375
    goto :goto_13

    .line 376
    :goto_14
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 379
    move-result-object v10

    .line 380
    if-eqz v10, :cond_1e

    .line 382
    new-instance v0, Landroidx/compose/foundation/layout/h4;

    .line 384
    move-object/from16 v7, p6

    .line 386
    move/from16 v9, p9

    .line 388
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/layout/h4;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;II)V

    .line 391
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 393
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 396
    :cond_1e
    return-void
.end method

.method private static final l(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x272c
        key = -0x668b5731
        startOffset = 0x2707
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:227)"

    .line 26
    const v2, -0x668b5731

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p2, Landroidx/compose/foundation/layout/c4;->b:Landroidx/compose/foundation/layout/c4;

    .line 34
    const/4 v0, 0x6

    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p0, p2, p1, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_3

    .line 48
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 55
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.method private static final m(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/layout/o4;->j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final n(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/foundation/layout/o4;->k(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/n5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1483
        key = -0x749f38e1
        startOffset = 0xfd5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/ui/e$c;",
            "II",
            "Landroidx/compose/foundation/layout/n5;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s5;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "The overflow parameter has been deprecated"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p7

    .line 3
    move/from16 v9, p9

    .line 5
    const v0, -0x749f38e1

    .line 8
    move-object/from16 v1, p8

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v3, v9, 0x6

    .line 20
    move v4, v3

    .line 21
    move-object/from16 v3, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 26
    if-nez v3, :cond_2

    .line 28
    move-object/from16 v3, p0

    .line 30
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v9

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 43
    move v4, v9

    .line 44
    :goto_1
    and-int/lit8 v5, p10, 0x2

    .line 46
    if-eqz v5, :cond_4

    .line 48
    or-int/lit8 v4, v4, 0x30

    .line 50
    :cond_3
    move-object/from16 v6, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v6, v9, 0x30

    .line 55
    if-nez v6, :cond_3

    .line 57
    move-object/from16 v6, p1

    .line 59
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_5

    .line 65
    const/16 v7, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v7, 0x10

    .line 70
    :goto_2
    or-int/2addr v4, v7

    .line 71
    :goto_3
    and-int/lit8 v7, p10, 0x4

    .line 73
    if-eqz v7, :cond_7

    .line 75
    or-int/lit16 v4, v4, 0x180

    .line 77
    :cond_6
    move-object/from16 v10, p2

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v10, v9, 0x180

    .line 82
    if-nez v10, :cond_6

    .line 84
    move-object/from16 v10, p2

    .line 86
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 89
    move-result v11

    .line 90
    if-eqz v11, :cond_8

    .line 92
    const/16 v11, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v11, 0x80

    .line 97
    :goto_4
    or-int/2addr v4, v11

    .line 98
    :goto_5
    and-int/lit8 v11, p10, 0x8

    .line 100
    if-eqz v11, :cond_a

    .line 102
    or-int/lit16 v4, v4, 0xc00

    .line 104
    :cond_9
    move-object/from16 v12, p3

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v12, v9, 0xc00

    .line 109
    if-nez v12, :cond_9

    .line 111
    move-object/from16 v12, p3

    .line 113
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v13

    .line 117
    if-eqz v13, :cond_b

    .line 119
    const/16 v13, 0x800

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v13, 0x400

    .line 124
    :goto_6
    or-int/2addr v4, v13

    .line 125
    :goto_7
    and-int/lit8 v13, p10, 0x10

    .line 127
    if-eqz v13, :cond_d

    .line 129
    or-int/lit16 v4, v4, 0x6000

    .line 131
    :cond_c
    move/from16 v14, p4

    .line 133
    goto :goto_9

    .line 134
    :cond_d
    and-int/lit16 v14, v9, 0x6000

    .line 136
    if-nez v14, :cond_c

    .line 138
    move/from16 v14, p4

    .line 140
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 143
    move-result v15

    .line 144
    if-eqz v15, :cond_e

    .line 146
    const/16 v15, 0x4000

    .line 148
    goto :goto_8

    .line 149
    :cond_e
    const/16 v15, 0x2000

    .line 151
    :goto_8
    or-int/2addr v4, v15

    .line 152
    :goto_9
    and-int/lit8 v15, p10, 0x20

    .line 154
    const/high16 v17, 0x30000

    .line 156
    if-eqz v15, :cond_f

    .line 158
    or-int v4, v4, v17

    .line 160
    move/from16 v0, p5

    .line 162
    goto :goto_b

    .line 163
    :cond_f
    and-int v17, v9, v17

    .line 165
    move/from16 v0, p5

    .line 167
    if-nez v17, :cond_11

    .line 169
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 172
    move-result v17

    .line 173
    if-eqz v17, :cond_10

    .line 175
    const/high16 v17, 0x20000

    .line 177
    goto :goto_a

    .line 178
    :cond_10
    const/high16 v17, 0x10000

    .line 180
    :goto_a
    or-int v4, v4, v17

    .line 182
    :cond_11
    :goto_b
    and-int/lit8 v17, p10, 0x40

    .line 184
    const/high16 v18, 0x180000

    .line 186
    if-eqz v17, :cond_12

    .line 188
    or-int v4, v4, v18

    .line 190
    move-object/from16 v0, p6

    .line 192
    goto :goto_d

    .line 193
    :cond_12
    and-int v18, v9, v18

    .line 195
    move-object/from16 v0, p6

    .line 197
    if-nez v18, :cond_14

    .line 199
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 202
    move-result v19

    .line 203
    if-eqz v19, :cond_13

    .line 205
    const/high16 v19, 0x100000

    .line 207
    goto :goto_c

    .line 208
    :cond_13
    const/high16 v19, 0x80000

    .line 210
    :goto_c
    or-int v4, v4, v19

    .line 212
    :cond_14
    :goto_d
    const/high16 v19, 0xc00000

    .line 214
    and-int v19, v9, v19

    .line 216
    if-nez v19, :cond_16

    .line 218
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 221
    move-result v19

    .line 222
    if-eqz v19, :cond_15

    .line 224
    const/high16 v19, 0x800000

    .line 226
    goto :goto_e

    .line 227
    :cond_15
    const/high16 v19, 0x400000

    .line 229
    :goto_e
    or-int v4, v4, v19

    .line 231
    :cond_16
    const v19, 0x492493

    .line 234
    and-int v0, v4, v19

    .line 236
    move/from16 v19, v2

    .line 238
    const v2, 0x492492

    .line 241
    if-eq v0, v2, :cond_17

    .line 243
    const/4 v0, 0x1

    .line 244
    goto :goto_f

    .line 245
    :cond_17
    const/4 v0, 0x0

    .line 246
    :goto_f
    and-int/lit8 v2, v4, 0x1

    .line 248
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_2d

    .line 254
    if-eqz v19, :cond_18

    .line 256
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 258
    goto :goto_10

    .line 259
    :cond_18
    move-object/from16 v0, p0

    .line 261
    :goto_10
    if-eqz v5, :cond_19

    .line 263
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 265
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 268
    move-result-object v2

    .line 269
    move-object v10, v2

    .line 270
    goto :goto_11

    .line 271
    :cond_19
    move-object v10, v6

    .line 272
    :goto_11
    if-eqz v7, :cond_1a

    .line 274
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 276
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 279
    move-result-object v2

    .line 280
    move/from16 v20, v11

    .line 282
    move-object v11, v2

    .line 283
    move/from16 v2, v20

    .line 285
    goto :goto_12

    .line 286
    :cond_1a
    move v2, v11

    .line 287
    move-object/from16 v11, p2

    .line 289
    :goto_12
    if-eqz v2, :cond_1b

    .line 291
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 293
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 296
    move-result-object v2

    .line 297
    move-object v12, v2

    .line 298
    :cond_1b
    const v2, 0x7fffffff

    .line 301
    if-eqz v13, :cond_1c

    .line 303
    move v13, v2

    .line 304
    goto :goto_13

    .line 305
    :cond_1c
    move v13, v14

    .line 306
    :goto_13
    if-eqz v15, :cond_1d

    .line 308
    move v14, v2

    .line 309
    goto :goto_14

    .line 310
    :cond_1d
    move/from16 v14, p5

    .line 312
    :goto_14
    if-eqz v17, :cond_1e

    .line 314
    sget-object v2, Landroidx/compose/foundation/layout/n5;->g:Landroidx/compose/foundation/layout/n5$a;

    .line 316
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 319
    invoke-static {}, Landroidx/compose/foundation/layout/n5;->d()Landroidx/compose/foundation/layout/n5;

    .line 322
    move-result-object v2

    .line 323
    goto :goto_15

    .line 324
    :cond_1e
    move-object/from16 v2, p6

    .line 326
    :goto_15
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 329
    move-result v5

    .line 330
    if-eqz v5, :cond_1f

    .line 332
    const/4 v5, -0x1

    .line 333
    const-string v6, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)"

    .line 335
    const v7, -0x749f38e1

    .line 338
    invoke-static {v7, v4, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 341
    :cond_1f
    const/high16 v5, 0x380000

    .line 343
    and-int/2addr v5, v4

    .line 344
    const/high16 v6, 0x100000

    .line 346
    if-ne v5, v6, :cond_20

    .line 348
    const/4 v6, 0x1

    .line 349
    goto :goto_16

    .line 350
    :cond_20
    const/4 v6, 0x0

    .line 351
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 354
    move-result-object v7

    .line 355
    if-nez v6, :cond_21

    .line 357
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 359
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 362
    move-result-object v6

    .line 363
    if-ne v7, v6, :cond_22

    .line 365
    :cond_21
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/p4;->b()Landroidx/compose/foundation/layout/t4;

    .line 368
    move-result-object v7

    .line 369
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 372
    :cond_22
    move-object v15, v7

    .line 373
    check-cast v15, Landroidx/compose/foundation/layout/t4;

    .line 375
    shr-int/lit8 v6, v4, 0x3

    .line 377
    const v7, 0xfffe

    .line 380
    and-int v17, v6, v7

    .line 382
    move-object/from16 v16, v1

    .line 384
    invoke-static/range {v10 .. v17}, Landroidx/compose/foundation/layout/o4;->L(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;

    .line 387
    move-result-object v1

    .line 388
    move-object/from16 v7, v16

    .line 390
    const/high16 v6, 0x100000

    .line 392
    if-ne v5, v6, :cond_23

    .line 394
    const/4 v5, 0x1

    .line 395
    goto :goto_17

    .line 396
    :cond_23
    const/4 v5, 0x0

    .line 397
    :goto_17
    const/high16 v6, 0x1c00000

    .line 399
    and-int/2addr v6, v4

    .line 400
    const/high16 v3, 0x800000

    .line 402
    if-ne v6, v3, :cond_24

    .line 404
    const/4 v3, 0x1

    .line 405
    goto :goto_18

    .line 406
    :cond_24
    const/4 v3, 0x0

    .line 407
    :goto_18
    or-int/2addr v3, v5

    .line 408
    const/high16 v5, 0x70000

    .line 410
    and-int/2addr v4, v5

    .line 411
    const/high16 v5, 0x20000

    .line 413
    if-ne v4, v5, :cond_25

    .line 415
    const/4 v4, 0x1

    .line 416
    goto :goto_19

    .line 417
    :cond_25
    const/4 v4, 0x0

    .line 418
    :goto_19
    or-int/2addr v3, v4

    .line 419
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 422
    move-result-object v4

    .line 423
    if-nez v3, :cond_26

    .line 425
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 427
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 430
    move-result-object v3

    .line 431
    if-ne v4, v3, :cond_27

    .line 433
    :cond_26
    new-instance v4, Ljava/util/ArrayList;

    .line 435
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 438
    new-instance v3, Landroidx/compose/foundation/layout/l4;

    .line 440
    invoke-direct {v3, v8}, Landroidx/compose/foundation/layout/l4;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 443
    new-instance v5, Landroidx/compose/runtime/internal/z;

    .line 445
    const v6, -0x471afb91

    .line 448
    const/4 v8, 0x1

    .line 449
    invoke-direct {v5, v6, v8, v3}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 452
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 455
    invoke-virtual {v2, v15, v4}, Landroidx/compose/foundation/layout/p4;->a(Landroidx/compose/foundation/layout/t4;Ljava/util/List;)V

    .line 458
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 461
    :cond_27
    check-cast v4, Ljava/util/List;

    .line 463
    invoke-static {v4}, Landroidx/compose/ui/layout/s0;->e(Ljava/util/List;)Lkotlin/jvm/functions/Function2;

    .line 466
    move-result-object v3

    .line 467
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 470
    move-result v4

    .line 471
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 474
    move-result-object v5

    .line 475
    if-nez v4, :cond_28

    .line 477
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 479
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 482
    move-result-object v4

    .line 483
    if-ne v5, v4, :cond_29

    .line 485
    :cond_28
    new-instance v5, Landroidx/compose/ui/layout/n1;

    .line 487
    invoke-direct {v5, v1}, Landroidx/compose/ui/layout/n1;-><init>(Landroidx/compose/ui/layout/m1;)V

    .line 490
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 493
    :cond_29
    check-cast v5, Landroidx/compose/ui/layout/f1;

    .line 495
    const/4 v1, 0x0

    .line 496
    invoke-static {v7, v1}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 499
    move-result-wide v17

    .line 500
    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->hashCode(J)I

    .line 503
    move-result v1

    .line 504
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 507
    move-result-object v4

    .line 508
    invoke-static {v7, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 511
    move-result-object v6

    .line 512
    sget-object v8, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 514
    invoke-virtual {v8}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 517
    move-result-object v15

    .line 518
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 521
    move-result-object v17

    .line 522
    if-eqz v17, :cond_2c

    .line 524
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->A()V

    .line 527
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 530
    move-result v17

    .line 531
    if-eqz v17, :cond_2a

    .line 533
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 536
    goto :goto_1a

    .line 537
    :cond_2a
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 540
    :goto_1a
    invoke-static {v8, v7, v5, v7, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 543
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 546
    move-result-object v1

    .line 547
    invoke-static {v8, v7, v1, v7}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 550
    move-result-object v1

    .line 551
    invoke-static {v7, v6, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 554
    const/16 v16, 0x0

    .line 556
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 559
    move-result-object v1

    .line 560
    check-cast v3, Landroidx/compose/runtime/internal/z;

    .line 562
    invoke-virtual {v3, v7, v1}, Landroidx/compose/runtime/internal/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->y()V

    .line 568
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 571
    move-result v1

    .line 572
    if-eqz v1, :cond_2b

    .line 574
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 577
    :cond_2b
    move-object v1, v0

    .line 578
    move-object/from16 v16, v7

    .line 580
    move-object v3, v11

    .line 581
    move v5, v13

    .line 582
    move v6, v14

    .line 583
    move-object v7, v2

    .line 584
    move-object v2, v10

    .line 585
    :goto_1b
    move-object v4, v12

    .line 586
    goto :goto_1c

    .line 587
    :cond_2c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 590
    const/4 v0, 0x0

    .line 591
    throw v0

    .line 592
    :cond_2d
    move-object v7, v1

    .line 593
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 596
    move-object/from16 v1, p0

    .line 598
    move-object/from16 v3, p2

    .line 600
    move-object v2, v6

    .line 601
    move-object/from16 v16, v7

    .line 603
    move v5, v14

    .line 604
    move/from16 v6, p5

    .line 606
    move-object/from16 v7, p6

    .line 608
    goto :goto_1b

    .line 609
    :goto_1c
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 612
    move-result-object v11

    .line 613
    if-eqz v11, :cond_2e

    .line 615
    new-instance v0, Landroidx/compose/foundation/layout/m4;

    .line 617
    move-object/from16 v8, p7

    .line 619
    move/from16 v10, p10

    .line 621
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/layout/m4;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;II)V

    .line 624
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 626
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 629
    :cond_2e
    return-void
.end method

.method public static final p(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 21
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1d6a
        key = -0x4dacdb7f
        startOffset = 0x1b13
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/layout/t$e;",
            "Landroidx/compose/foundation/layout/t$n;",
            "Landroidx/compose/ui/e$c;",
            "II",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s5;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, -0x4dacdb7f

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v8, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v8, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v8

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v8

    .line 42
    :goto_1
    and-int/lit8 v5, p9, 0x2

    .line 44
    if-eqz v5, :cond_4

    .line 46
    or-int/lit8 v4, v4, 0x30

    .line 48
    :cond_3
    move-object/from16 v6, p1

    .line 50
    goto :goto_3

    .line 51
    :cond_4
    and-int/lit8 v6, v8, 0x30

    .line 53
    if-nez v6, :cond_3

    .line 55
    move-object/from16 v6, p1

    .line 57
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_5

    .line 63
    const/16 v7, 0x20

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    const/16 v7, 0x10

    .line 68
    :goto_2
    or-int/2addr v4, v7

    .line 69
    :goto_3
    and-int/lit8 v7, p9, 0x4

    .line 71
    if-eqz v7, :cond_7

    .line 73
    or-int/lit16 v4, v4, 0x180

    .line 75
    :cond_6
    move-object/from16 v9, p2

    .line 77
    goto :goto_5

    .line 78
    :cond_7
    and-int/lit16 v9, v8, 0x180

    .line 80
    if-nez v9, :cond_6

    .line 82
    move-object/from16 v9, p2

    .line 84
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 87
    move-result v10

    .line 88
    if-eqz v10, :cond_8

    .line 90
    const/16 v10, 0x100

    .line 92
    goto :goto_4

    .line 93
    :cond_8
    const/16 v10, 0x80

    .line 95
    :goto_4
    or-int/2addr v4, v10

    .line 96
    :goto_5
    and-int/lit8 v10, p9, 0x8

    .line 98
    if-eqz v10, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move-object/from16 v11, p3

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v8, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move-object/from16 v11, p3

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_b

    .line 117
    const/16 v12, 0x800

    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v12, 0x400

    .line 122
    :goto_6
    or-int/2addr v4, v12

    .line 123
    :goto_7
    and-int/lit8 v12, p9, 0x10

    .line 125
    if-eqz v12, :cond_d

    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 129
    :cond_c
    move/from16 v13, p4

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v8, 0x6000

    .line 134
    if-nez v13, :cond_c

    .line 136
    move/from16 v13, p4

    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 144
    const/16 v14, 0x4000

    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    and-int/lit8 v14, p9, 0x20

    .line 152
    const/high16 v15, 0x30000

    .line 154
    if-eqz v14, :cond_10

    .line 156
    or-int/2addr v4, v15

    .line 157
    :cond_f
    move/from16 v15, p5

    .line 159
    goto :goto_b

    .line 160
    :cond_10
    and-int/2addr v15, v8

    .line 161
    if-nez v15, :cond_f

    .line 163
    move/from16 v15, p5

    .line 165
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 168
    move-result v16

    .line 169
    if-eqz v16, :cond_11

    .line 171
    const/high16 v16, 0x20000

    .line 173
    goto :goto_a

    .line 174
    :cond_11
    const/high16 v16, 0x10000

    .line 176
    :goto_a
    or-int v4, v4, v16

    .line 178
    :goto_b
    const/high16 v16, 0x180000

    .line 180
    and-int v17, v8, v16

    .line 182
    move-object/from16 v0, p6

    .line 184
    if-nez v17, :cond_13

    .line 186
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 189
    move-result v18

    .line 190
    if-eqz v18, :cond_12

    .line 192
    const/high16 v18, 0x100000

    .line 194
    goto :goto_c

    .line 195
    :cond_12
    const/high16 v18, 0x80000

    .line 197
    :goto_c
    or-int v4, v4, v18

    .line 199
    :cond_13
    const v18, 0x92493

    .line 202
    and-int v0, v4, v18

    .line 204
    move/from16 p7, v2

    .line 206
    const v2, 0x92492

    .line 209
    if-eq v0, v2, :cond_14

    .line 211
    const/4 v0, 0x1

    .line 212
    goto :goto_d

    .line 213
    :cond_14
    const/4 v0, 0x0

    .line 214
    :goto_d
    and-int/lit8 v2, v4, 0x1

    .line 216
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_1d

    .line 222
    if-eqz p7, :cond_15

    .line 224
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 226
    move-object v9, v0

    .line 227
    goto :goto_e

    .line 228
    :cond_15
    move-object v9, v3

    .line 229
    :goto_e
    if-eqz v5, :cond_16

    .line 231
    sget-object v0, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 233
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 236
    move-result-object v0

    .line 237
    move/from16 v20, v10

    .line 239
    move-object v10, v0

    .line 240
    move/from16 v0, v20

    .line 242
    goto :goto_f

    .line 243
    :cond_16
    move v0, v10

    .line 244
    move-object v10, v6

    .line 245
    :goto_f
    if-eqz v7, :cond_17

    .line 247
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 249
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->y()Landroidx/compose/foundation/layout/t$n;

    .line 252
    move-result-object v2

    .line 253
    move-object v11, v2

    .line 254
    goto :goto_10

    .line 255
    :cond_17
    move-object/from16 v11, p2

    .line 257
    :goto_10
    if-eqz v0, :cond_18

    .line 259
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 261
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 264
    move-result-object v0

    .line 265
    move/from16 v20, v12

    .line 267
    move-object v12, v0

    .line 268
    move/from16 v0, v20

    .line 270
    goto :goto_11

    .line 271
    :cond_18
    move v0, v12

    .line 272
    move-object/from16 v12, p3

    .line 274
    :goto_11
    const v2, 0x7fffffff

    .line 277
    if-eqz v0, :cond_19

    .line 279
    move v13, v2

    .line 280
    :cond_19
    if-eqz v14, :cond_1a

    .line 282
    move v14, v2

    .line 283
    goto :goto_12

    .line 284
    :cond_1a
    move v14, v15

    .line 285
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 288
    move-result v0

    .line 289
    if-eqz v0, :cond_1b

    .line 291
    const/4 v0, -0x1

    .line 292
    const-string v2, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)"

    .line 294
    const v3, -0x4dacdb7f

    .line 297
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 300
    :cond_1b
    sget-object v0, Landroidx/compose/foundation/layout/n5;->g:Landroidx/compose/foundation/layout/n5$a;

    .line 302
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 305
    invoke-static {}, Landroidx/compose/foundation/layout/n5;->d()Landroidx/compose/foundation/layout/n5;

    .line 308
    move-result-object v15

    .line 309
    and-int/lit8 v0, v4, 0xe

    .line 311
    or-int v0, v0, v16

    .line 313
    and-int/lit8 v2, v4, 0x70

    .line 315
    or-int/2addr v0, v2

    .line 316
    and-int/lit16 v2, v4, 0x380

    .line 318
    or-int/2addr v0, v2

    .line 319
    and-int/lit16 v2, v4, 0x1c00

    .line 321
    or-int/2addr v0, v2

    .line 322
    const v2, 0xe000

    .line 325
    and-int/2addr v2, v4

    .line 326
    or-int/2addr v0, v2

    .line 327
    const/high16 v2, 0x70000

    .line 329
    and-int/2addr v2, v4

    .line 330
    or-int/2addr v0, v2

    .line 331
    shl-int/lit8 v2, v4, 0x3

    .line 333
    const/high16 v3, 0x1c00000

    .line 335
    and-int/2addr v2, v3

    .line 336
    or-int v18, v0, v2

    .line 338
    const/16 v19, 0x0

    .line 340
    move-object/from16 v16, p6

    .line 342
    move-object/from16 v17, v1

    .line 344
    invoke-static/range {v9 .. v19}, Landroidx/compose/foundation/layout/o4;->o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 347
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_1c

    .line 353
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 356
    :cond_1c
    move-object v1, v9

    .line 357
    move-object v2, v10

    .line 358
    move-object v3, v11

    .line 359
    move-object v4, v12

    .line 360
    move v6, v14

    .line 361
    :goto_13
    move v5, v13

    .line 362
    goto :goto_14

    .line 363
    :cond_1d
    move-object/from16 v17, v1

    .line 365
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 368
    move-object/from16 v4, p3

    .line 370
    move-object v1, v3

    .line 371
    move-object v2, v6

    .line 372
    move v6, v15

    .line 373
    move-object/from16 v3, p2

    .line 375
    goto :goto_13

    .line 376
    :goto_14
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 379
    move-result-object v10

    .line 380
    if-eqz v10, :cond_1e

    .line 382
    new-instance v0, Landroidx/compose/foundation/layout/n4;

    .line 384
    move-object/from16 v7, p6

    .line 386
    move/from16 v9, p9

    .line 388
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/layout/n4;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;II)V

    .line 391
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 393
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 396
    :cond_1e
    return-void
.end method

.method private static final q(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x13c6
        key = -0x471afb91
        startOffset = 0x13a4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:113)"

    .line 26
    const v2, -0x471afb91

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p2, Landroidx/compose/foundation/layout/t5;->b:Landroidx/compose/foundation/layout/t5;

    .line 34
    const/4 v0, 0x6

    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p0, p2, p1, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 45
    move-result p0

    .line 46
    if-eqz p0, :cond_3

    .line 48
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 55
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.method private static final r(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/layout/o4;->o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final s(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/foundation/layout/o4;->p(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final synthetic t(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/foundation/layout/o4;->D(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final u(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/w4;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/ui/layout/g1;
    .locals 57
    .param p0    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/w4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Iterator;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Landroidx/compose/foundation/layout/w4;",
            "Ljava/util/Iterator<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;FFJII",
            "Landroidx/compose/foundation/layout/t4;",
            ")",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p0

    .line 3
    move-object/from16 v7, p1

    .line 5
    move-object/from16 v0, p2

    .line 7
    new-instance v13, Landroidx/compose/runtime/collection/d;

    .line 9
    const/16 v1, 0x10

    .line 11
    new-array v1, v1, [Landroidx/compose/ui/layout/g1;

    .line 13
    const/4 v14, 0x0

    .line 14
    invoke-direct {v13, v1, v14}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 17
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 20
    move-result v1

    .line 21
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 24
    move-result v2

    .line 25
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 28
    move-result v3

    .line 29
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 32
    move-result-object v4

    .line 33
    new-instance v5, Ljava/util/ArrayList;

    .line 35
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 38
    move/from16 v8, p3

    .line 40
    invoke-interface {v6, v8}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 43
    move-result v8

    .line 44
    float-to-double v8, v8

    .line 45
    invoke-static {v8, v9}, Ljava/lang/Math;->ceil(D)D

    .line 48
    move-result-wide v8

    .line 49
    double-to-float v8, v8

    .line 50
    float-to-int v8, v8

    .line 51
    move/from16 v9, p4

    .line 53
    invoke-interface {v6, v9}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 56
    move-result v9

    .line 57
    float-to-double v9, v9

    .line 58
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 61
    move-result-wide v9

    .line 62
    double-to-float v9, v9

    .line 63
    float-to-int v9, v9

    .line 64
    invoke-static {v14, v1, v14, v3}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 67
    move-result-wide v15

    .line 68
    const/16 v19, 0x0

    .line 70
    const/16 v20, 0x0

    .line 72
    const/16 v17, 0x0

    .line 74
    const/16 v18, 0x0

    .line 76
    const/16 v21, 0xe

    .line 78
    const/16 v22, 0x0

    .line 80
    invoke-static/range {v15 .. v22}, Landroidx/compose/foundation/layout/w7;->f(JIIIIILjava/lang/Object;)J

    .line 83
    move-result-wide v10

    .line 84
    move-wide/from16 v24, v15

    .line 86
    invoke-interface {v7}, Landroidx/compose/foundation/layout/w4;->i()Z

    .line 89
    move-result v12

    .line 90
    if-eqz v12, :cond_0

    .line 92
    sget-object v12, Landroidx/compose/foundation/layout/e7;->Horizontal:Landroidx/compose/foundation/layout/e7;

    .line 94
    goto :goto_0

    .line 95
    :cond_0
    sget-object v12, Landroidx/compose/foundation/layout/e7;->Vertical:Landroidx/compose/foundation/layout/e7;

    .line 97
    :goto_0
    invoke-static {v10, v11, v12}, Landroidx/compose/foundation/layout/w7;->q(JLandroidx/compose/foundation/layout/e7;)J

    .line 100
    move-result-wide v10

    .line 101
    new-instance v12, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 103
    invoke-direct {v12}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 106
    instance-of v15, v0, Landroidx/compose/foundation/layout/j1;

    .line 108
    const/16 v17, 0x0

    .line 110
    if-eqz v15, :cond_1

    .line 112
    new-instance v16, Landroidx/compose/foundation/layout/u4;

    .line 114
    invoke-interface {v6, v1}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 117
    move-result v19

    .line 118
    invoke-interface {v6, v3}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 121
    move-result v20

    .line 122
    const/16 v21, 0x0

    .line 124
    const/16 v18, 0x0

    .line 126
    invoke-direct/range {v16 .. v21}, Landroidx/compose/foundation/layout/u4;-><init>(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 129
    move-object/from16 v15, v16

    .line 131
    :goto_1
    move/from16 v27, v17

    .line 133
    goto :goto_2

    .line 134
    :cond_1
    const/4 v15, 0x0

    .line 135
    goto :goto_1

    .line 136
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    move-result v16

    .line 140
    if-nez v16, :cond_2

    .line 142
    const/4 v14, 0x0

    .line 143
    goto :goto_3

    .line 144
    :cond_2
    invoke-static {v0, v15}, Landroidx/compose/foundation/layout/o4;->M(Ljava/util/Iterator;Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;

    .line 147
    move-result-object v16

    .line 148
    move-object/from16 v14, v16

    .line 150
    :goto_3
    move/from16 v28, v2

    .line 152
    if-eqz v14, :cond_3

    .line 154
    new-instance v2, Landroidx/compose/foundation/layout/j4;

    .line 156
    invoke-direct {v2, v12}, Landroidx/compose/foundation/layout/j4;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 159
    invoke-static {v14, v7, v10, v11, v2}, Landroidx/compose/foundation/layout/o4;->G(Landroidx/compose/ui/layout/e1;Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function1;)J

    .line 162
    move-result-wide v16

    .line 163
    invoke-static/range {v16 .. v17}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 166
    move-result-object v2

    .line 167
    goto :goto_4

    .line 168
    :cond_3
    const/4 v2, 0x0

    .line 169
    :goto_4
    const/16 v40, 0x20

    .line 171
    move/from16 v21, v8

    .line 173
    move/from16 v22, v9

    .line 175
    if-eqz v2, :cond_4

    .line 177
    iget-wide v8, v2, Landroidx/collection/k0;->a:J

    .line 179
    shr-long v8, v8, v40

    .line 181
    long-to-int v8, v8

    .line 182
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    move-result-object v8

    .line 186
    goto :goto_5

    .line 187
    :cond_4
    const/4 v8, 0x0

    .line 188
    :goto_5
    const-wide v41, 0xffffffffL

    .line 193
    move-object/from16 p4, v8

    .line 195
    if-eqz v2, :cond_5

    .line 197
    iget-wide v8, v2, Landroidx/collection/k0;->a:J

    .line 199
    and-long v8, v8, v41

    .line 201
    long-to-int v8, v8

    .line 202
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    move-result-object v8

    .line 206
    goto :goto_6

    .line 207
    :cond_5
    const/4 v8, 0x0

    .line 208
    :goto_6
    new-instance v9, Landroidx/collection/y1;

    .line 210
    move-object/from16 v34, v2

    .line 212
    const/4 v2, 0x1

    .line 213
    move-object/from16 v26, v8

    .line 215
    move-object/from16 v43, v14

    .line 217
    const/4 v8, 0x0

    .line 218
    const/4 v14, 0x0

    .line 219
    invoke-direct {v9, v14, v2, v8}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 222
    move-object/from16 v44, v13

    .line 224
    new-instance v13, Landroidx/collection/y1;

    .line 226
    invoke-direct {v13, v14, v2, v8}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 229
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 232
    move-result-object v8

    .line 233
    new-instance v45, Landroidx/compose/foundation/layout/d4;

    .line 235
    const/16 v23, 0x0

    .line 237
    move-wide/from16 v18, p5

    .line 239
    move/from16 v16, p7

    .line 241
    move/from16 v20, p8

    .line 243
    move-object/from16 v17, p9

    .line 245
    move/from16 v56, v2

    .line 247
    move-object v2, v15

    .line 248
    move-object/from16 v15, v45

    .line 250
    invoke-direct/range {v15 .. v23}, Landroidx/compose/foundation/layout/d4;-><init>(ILandroidx/compose/foundation/layout/t4;JIIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 253
    move/from16 v23, v22

    .line 255
    move/from16 v22, v21

    .line 257
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 260
    move-result v30

    .line 261
    invoke-static {v1, v3}, Landroidx/collection/k0;->d(II)J

    .line 264
    move-result-wide v32

    .line 265
    const/16 v36, 0x0

    .line 267
    const/16 v37, 0x0

    .line 269
    const/16 v31, 0x0

    .line 271
    const/16 v35, 0x0

    .line 273
    const/16 v38, 0x0

    .line 275
    const/16 v39, 0x0

    .line 277
    move-object/from16 v29, v45

    .line 279
    invoke-virtual/range {v29 .. v39}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 282
    move-result-object v16

    .line 283
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 286
    move-result v15

    .line 287
    if-eqz v15, :cond_7

    .line 289
    if-eqz v34, :cond_6

    .line 291
    move/from16 v17, v56

    .line 293
    goto :goto_7

    .line 294
    :cond_6
    move/from16 v17, v14

    .line 296
    :goto_7
    const/16 v21, 0x0

    .line 298
    const/16 v18, -0x1

    .line 300
    const/16 v19, 0x0

    .line 302
    move/from16 v20, v1

    .line 304
    move-object/from16 v15, v45

    .line 306
    invoke-virtual/range {v15 .. v21}, Landroidx/compose/foundation/layout/d4;->a(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;

    .line 309
    move-result-object v1

    .line 310
    move/from16 v15, v20

    .line 312
    goto :goto_8

    .line 313
    :cond_7
    move v15, v1

    .line 314
    const/4 v1, 0x0

    .line 315
    :goto_8
    move-object/from16 v17, p4

    .line 317
    move-object/from16 p4, v1

    .line 319
    move/from16 v21, v3

    .line 321
    move-object/from16 v29, v8

    .line 323
    move/from16 v20, v14

    .line 325
    move/from16 v30, v20

    .line 327
    move/from16 v52, v30

    .line 329
    move-object/from16 v19, v16

    .line 331
    move-object/from16 v18, v26

    .line 333
    move/from16 v48, v27

    .line 335
    move-object/from16 v1, v43

    .line 337
    move/from16 v8, v21

    .line 339
    move-object/from16 v27, v9

    .line 341
    move/from16 v3, v52

    .line 343
    move v9, v3

    .line 344
    move/from16 v16, v15

    .line 346
    move/from16 v14, v28

    .line 348
    move/from16 v28, v9

    .line 350
    :goto_9
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/foundation/layout/d4$b;->a()Z

    .line 353
    move-result v19

    .line 354
    if-nez v19, :cond_1c

    .line 356
    if-eqz v1, :cond_1c

    .line 358
    invoke-static/range {v17 .. v17}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 361
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 364
    move-result v17

    .line 365
    invoke-static/range {v18 .. v18}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 368
    move-object/from16 v19, v13

    .line 370
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Integer;->intValue()I

    .line 373
    move-result v13

    .line 374
    move/from16 v18, v15

    .line 376
    add-int v15, v20, v17

    .line 378
    invoke-static {v3, v13}, Ljava/lang/Math;->max(II)I

    .line 381
    move-result v53

    .line 382
    sub-int v3, v16, v17

    .line 384
    add-int/lit8 v13, v9, 0x1

    .line 386
    move/from16 v16, v14

    .line 388
    move-object/from16 v14, p9

    .line 390
    invoke-virtual {v14, v13}, Landroidx/compose/foundation/layout/t4;->r(I)V

    .line 393
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 396
    move-object/from16 p8, v1

    .line 398
    iget-object v1, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 400
    invoke-virtual {v4, v9, v1}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 403
    invoke-interface/range {p8 .. p8}, Landroidx/compose/ui/layout/a0;->i()Ljava/lang/Object;

    .line 406
    move-result-object v1

    .line 407
    instance-of v9, v1, Landroidx/compose/foundation/layout/b9;

    .line 409
    if-eqz v9, :cond_8

    .line 411
    check-cast v1, Landroidx/compose/foundation/layout/b9;

    .line 413
    goto :goto_a

    .line 414
    :cond_8
    const/4 v1, 0x0

    .line 415
    :goto_a
    if-eqz v1, :cond_9

    .line 417
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/b9;->i()Landroidx/compose/foundation/layout/e4;

    .line 420
    move-result-object v1

    .line 421
    if-eqz v1, :cond_9

    .line 423
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/e4;->d()F

    .line 426
    move-result v1

    .line 427
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 430
    move-result-object v1

    .line 431
    goto :goto_b

    .line 432
    :cond_9
    const/4 v1, 0x0

    .line 433
    :goto_b
    if-eqz v1, :cond_a

    .line 435
    move/from16 v30, v56

    .line 437
    :cond_a
    sub-int v1, v13, v28

    .line 439
    move/from16 v9, p7

    .line 441
    if-ge v1, v9, :cond_b

    .line 443
    move/from16 v17, v56

    .line 445
    goto :goto_c

    .line 446
    :cond_b
    const/16 v17, 0x0

    .line 448
    :goto_c
    if-eqz v2, :cond_12

    .line 450
    if-eqz v17, :cond_c

    .line 452
    move/from16 v47, v1

    .line 454
    move/from16 v1, v48

    .line 456
    goto :goto_d

    .line 457
    :cond_c
    add-int/lit8 v20, v48, 0x1

    .line 459
    move/from16 v47, v1

    .line 461
    move/from16 v1, v20

    .line 463
    :goto_d
    if-eqz v17, :cond_d

    .line 465
    move/from16 v9, v47

    .line 467
    goto :goto_e

    .line 468
    :cond_d
    const/4 v9, 0x0

    .line 469
    :goto_e
    if-eqz v17, :cond_f

    .line 471
    sub-int v20, v3, v22

    .line 473
    if-gez v20, :cond_e

    .line 475
    const/4 v14, 0x0

    .line 476
    goto :goto_f

    .line 477
    :cond_e
    move/from16 v14, v20

    .line 479
    goto :goto_f

    .line 480
    :cond_f
    move/from16 v14, v18

    .line 482
    :goto_f
    invoke-interface {v6, v14}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 485
    move-result v14

    .line 486
    if-eqz v17, :cond_10

    .line 488
    move-object/from16 v20, v4

    .line 490
    move v4, v8

    .line 491
    goto :goto_10

    .line 492
    :cond_10
    sub-int v17, v8, v53

    .line 494
    sub-int v17, v17, v23

    .line 496
    move-object/from16 v20, v4

    .line 498
    if-gez v17, :cond_11

    .line 500
    const/4 v4, 0x0

    .line 501
    goto :goto_10

    .line 502
    :cond_11
    move/from16 v4, v17

    .line 504
    :goto_10
    invoke-interface {v6, v4}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 507
    move-result v4

    .line 508
    invoke-virtual {v2, v1, v9, v14, v4}, Landroidx/compose/foundation/layout/u4;->i(IIFF)V

    .line 511
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 513
    goto :goto_11

    .line 514
    :cond_12
    move/from16 v47, v1

    .line 516
    move-object/from16 v20, v4

    .line 518
    :goto_11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    move-result v1

    .line 522
    if-nez v1, :cond_13

    .line 524
    const/4 v1, 0x0

    .line 525
    :goto_12
    const/4 v4, 0x0

    .line 526
    goto :goto_13

    .line 527
    :cond_13
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/o4;->M(Ljava/util/Iterator;Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;

    .line 530
    move-result-object v1

    .line 531
    goto :goto_12

    .line 532
    :goto_13
    iput-object v4, v12, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 534
    if-eqz v1, :cond_14

    .line 536
    new-instance v9, Landroidx/compose/foundation/layout/k4;

    .line 538
    invoke-direct {v9, v12}, Landroidx/compose/foundation/layout/k4;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V

    .line 541
    invoke-static {v1, v7, v10, v11, v9}, Landroidx/compose/foundation/layout/o4;->G(Landroidx/compose/ui/layout/e1;Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function1;)J

    .line 544
    move-result-wide v31

    .line 545
    invoke-static/range {v31 .. v32}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 548
    move-result-object v9

    .line 549
    goto :goto_14

    .line 550
    :cond_14
    move-object v9, v4

    .line 551
    :goto_14
    move-object v14, v5

    .line 552
    if-eqz v9, :cond_15

    .line 554
    iget-wide v4, v9, Landroidx/collection/k0;->a:J

    .line 556
    shr-long v4, v4, v40

    .line 558
    long-to-int v4, v4

    .line 559
    add-int v4, v4, v22

    .line 561
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 564
    move-result-object v4

    .line 565
    goto :goto_15

    .line 566
    :cond_15
    const/4 v4, 0x0

    .line 567
    :goto_15
    move-object/from16 p8, v1

    .line 569
    if-eqz v9, :cond_16

    .line 571
    iget-wide v0, v9, Landroidx/collection/k0;->a:J

    .line 573
    and-long v0, v0, v41

    .line 575
    long-to-int v0, v0

    .line 576
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 579
    move-result-object v0

    .line 580
    goto :goto_16

    .line 581
    :cond_16
    const/4 v0, 0x0

    .line 582
    :goto_16
    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->hasNext()Z

    .line 585
    move-result v46

    .line 586
    move/from16 v51, v48

    .line 588
    invoke-static {v3, v8}, Landroidx/collection/k0;->d(II)J

    .line 591
    move-result-wide v48

    .line 592
    if-nez v9, :cond_17

    .line 594
    const/16 v50, 0x0

    .line 596
    goto :goto_17

    .line 597
    :cond_17
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 600
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 603
    move-result v1

    .line 604
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 607
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 610
    move-result v5

    .line 611
    invoke-static {v1, v5}, Landroidx/collection/k0;->d(II)J

    .line 614
    move-result-wide v31

    .line 615
    invoke-static/range {v31 .. v32}, Landroidx/collection/k0;->a(J)Landroidx/collection/k0;

    .line 618
    move-result-object v1

    .line 619
    move-object/from16 v50, v1

    .line 621
    :goto_17
    const/16 v54, 0x0

    .line 623
    const/16 v55, 0x0

    .line 625
    invoke-virtual/range {v45 .. v55}, Landroidx/compose/foundation/layout/d4;->b(ZIJLandroidx/collection/k0;IIIZZ)Landroidx/compose/foundation/layout/d4$b;

    .line 628
    move-result-object v46

    .line 629
    move/from16 v1, v53

    .line 631
    invoke-virtual/range {v46 .. v46}, Landroidx/compose/foundation/layout/d4$b;->b()Z

    .line 634
    move-result v5

    .line 635
    if-eqz v5, :cond_1b

    .line 637
    move/from16 v5, v16

    .line 639
    invoke-static {v5, v15}, Ljava/lang/Math;->max(II)I

    .line 642
    move-result v5

    .line 643
    move/from16 v8, v18

    .line 645
    invoke-static {v5, v8}, Ljava/lang/Math;->min(II)I

    .line 648
    move-result v5

    .line 649
    add-int v49, v52, v1

    .line 651
    move/from16 v48, v51

    .line 653
    move/from16 v51, v47

    .line 655
    if-eqz v9, :cond_18

    .line 657
    move/from16 v47, v56

    .line 659
    :goto_18
    move/from16 v50, v3

    .line 661
    goto :goto_19

    .line 662
    :cond_18
    const/16 v47, 0x0

    .line 664
    goto :goto_18

    .line 665
    :goto_19
    invoke-virtual/range {v45 .. v51}, Landroidx/compose/foundation/layout/d4;->a(Landroidx/compose/foundation/layout/d4$b;ZIIII)Landroidx/compose/foundation/layout/d4$a;

    .line 668
    move-result-object v3

    .line 669
    move-object/from16 v9, v19

    .line 671
    move/from16 v15, v48

    .line 673
    invoke-virtual {v9, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 676
    move-object/from16 v1, v29

    .line 678
    if-eqz v30, :cond_19

    .line 680
    invoke-virtual {v1, v15}, Landroidx/collection/b2;->U(I)V

    .line 683
    :cond_19
    sub-int v16, v21, v49

    .line 685
    sub-int v16, v16, v23

    .line 687
    move-object/from16 v17, v0

    .line 689
    move-object/from16 v0, v27

    .line 691
    invoke-virtual {v0, v13}, Landroidx/collection/y1;->b0(I)Z

    .line 694
    if-eqz v4, :cond_1a

    .line 696
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 699
    move-result v4

    .line 700
    sub-int v4, v4, v22

    .line 702
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 705
    move-result-object v4

    .line 706
    goto :goto_1a

    .line 707
    :cond_1a
    const/4 v4, 0x0

    .line 708
    :goto_1a
    add-int/lit8 v48, v15, 0x1

    .line 710
    add-int v52, v49, v23

    .line 712
    move-object v15, v3

    .line 713
    move-object v3, v1

    .line 714
    move-object v1, v15

    .line 715
    move-object v15, v4

    .line 716
    move/from16 v18, v8

    .line 718
    move/from16 v28, v13

    .line 720
    const/4 v4, 0x0

    .line 721
    const/16 v19, 0x0

    .line 723
    const/16 v30, 0x0

    .line 725
    move/from16 v8, v16

    .line 727
    move/from16 v16, v18

    .line 729
    goto :goto_1b

    .line 730
    :cond_1b
    move-object/from16 v17, v0

    .line 732
    move/from16 v50, v3

    .line 734
    move/from16 v5, v16

    .line 736
    move-object/from16 v9, v19

    .line 738
    move-object/from16 v0, v27

    .line 740
    move-object/from16 v3, v29

    .line 742
    move/from16 v19, v15

    .line 744
    move/from16 v16, v50

    .line 746
    move/from16 v48, v51

    .line 748
    move-object v15, v4

    .line 749
    move v4, v1

    .line 750
    move-object/from16 v1, p4

    .line 752
    :goto_1b
    move-object/from16 p4, v14

    .line 754
    move v14, v5

    .line 755
    move-object/from16 v5, p4

    .line 757
    move/from16 p4, v13

    .line 759
    move-object v13, v9

    .line 760
    move/from16 v9, p4

    .line 762
    move-object/from16 p4, v17

    .line 764
    move-object/from16 v17, v15

    .line 766
    move/from16 v15, v18

    .line 768
    move-object/from16 v18, p4

    .line 770
    move-object/from16 v27, v0

    .line 772
    move-object/from16 p4, v1

    .line 774
    move-object/from16 v29, v3

    .line 776
    move v3, v4

    .line 777
    move-object/from16 v4, v20

    .line 779
    move-object/from16 v0, p2

    .line 781
    move-object/from16 v1, p8

    .line 783
    move/from16 v20, v19

    .line 785
    move-object/from16 v19, v46

    .line 787
    goto/16 :goto_9

    .line 789
    :cond_1c
    move v0, v14

    .line 790
    move-object v14, v5

    .line 791
    move v5, v0

    .line 792
    move-object/from16 v20, v4

    .line 794
    move-object v9, v13

    .line 795
    move-object/from16 v0, v27

    .line 797
    move-object/from16 v3, v29

    .line 799
    if-eqz p4, :cond_1e

    .line 801
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/layout/d4$a;->a()Landroidx/compose/ui/layout/e1;

    .line 804
    move-result-object v1

    .line 805
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 808
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 811
    move-result v1

    .line 812
    add-int/lit8 v1, v1, -0x1

    .line 814
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/layout/d4$a;->d()Landroidx/compose/ui/layout/t2;

    .line 817
    move-result-object v2

    .line 818
    move-object/from16 v4, v20

    .line 820
    invoke-virtual {v4, v1, v2}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 823
    iget v1, v0, Landroidx/collection/m0;->b:I

    .line 825
    add-int/lit8 v1, v1, -0x1

    .line 827
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/layout/d4$a;->c()Z

    .line 830
    move-result v2

    .line 831
    if-eqz v2, :cond_1d

    .line 833
    iget v2, v0, Landroidx/collection/m0;->b:I

    .line 835
    add-int/lit8 v2, v2, -0x1

    .line 837
    invoke-virtual {v9, v1}, Landroidx/collection/m0;->w(I)I

    .line 840
    move-result v8

    .line 841
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/layout/d4$a;->b()J

    .line 844
    move-result-wide v10

    .line 845
    and-long v10, v10, v41

    .line 847
    long-to-int v10, v10

    .line 848
    invoke-static {v8, v10}, Ljava/lang/Math;->max(II)I

    .line 851
    move-result v8

    .line 852
    invoke-virtual {v9, v1, v8}, Landroidx/collection/y1;->w0(II)I

    .line 855
    invoke-virtual {v0}, Landroidx/collection/m0;->V()I

    .line 858
    move-result v1

    .line 859
    add-int/lit8 v1, v1, 0x1

    .line 861
    invoke-virtual {v0, v2, v1}, Landroidx/collection/y1;->w0(II)I

    .line 864
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 866
    goto :goto_1c

    .line 867
    :cond_1d
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/foundation/layout/d4$a;->b()J

    .line 870
    move-result-wide v1

    .line 871
    and-long v1, v1, v41

    .line 873
    long-to-int v1, v1

    .line 874
    invoke-virtual {v9, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 877
    invoke-virtual {v0}, Landroidx/collection/m0;->V()I

    .line 880
    move-result v1

    .line 881
    add-int/lit8 v1, v1, 0x1

    .line 883
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 886
    goto :goto_1c

    .line 887
    :cond_1e
    move-object/from16 v4, v20

    .line 889
    :goto_1c
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 892
    move-result v1

    .line 893
    new-array v8, v1, [Landroidx/compose/ui/layout/t2;

    .line 895
    const/4 v2, 0x0

    .line 896
    :goto_1d
    if-ge v2, v1, :cond_1f

    .line 898
    invoke-virtual {v4, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 901
    move-result-object v10

    .line 902
    aput-object v10, v8, v2

    .line 904
    add-int/lit8 v2, v2, 0x1

    .line 906
    goto :goto_1d

    .line 907
    :cond_1f
    iget v13, v0, Landroidx/collection/m0;->b:I

    .line 909
    new-array v11, v13, [I

    .line 911
    new-array v15, v13, [I

    .line 913
    iget-object v0, v0, Landroidx/collection/m0;->a:[I

    .line 915
    move v1, v5

    .line 916
    const/4 v2, 0x0

    .line 917
    const/4 v12, 0x0

    .line 918
    const/16 v16, 0x0

    .line 920
    :goto_1e
    if-ge v12, v13, :cond_23

    .line 922
    aget v10, v0, v12

    .line 924
    invoke-virtual {v9, v12}, Landroidx/collection/m0;->w(I)I

    .line 927
    move-result v4

    .line 928
    invoke-virtual {v3, v12}, Landroidx/collection/s0;->d(I)Z

    .line 931
    move-result v5

    .line 932
    if-eqz v5, :cond_20

    .line 934
    :goto_1f
    move-object/from16 v19, v9

    .line 936
    move v9, v2

    .line 937
    goto :goto_20

    .line 938
    :cond_20
    invoke-static/range {v24 .. v25}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 941
    move-result v4

    .line 942
    const v5, 0x7fffffff

    .line 945
    if-ne v4, v5, :cond_21

    .line 947
    move v4, v5

    .line 948
    goto :goto_1f

    .line 949
    :cond_21
    invoke-static/range {v24 .. v25}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 952
    move-result v4

    .line 953
    sub-int v4, v4, v16

    .line 955
    goto :goto_1f

    .line 956
    :goto_20
    invoke-static/range {v24 .. v25}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 959
    move-result v2

    .line 960
    move-object/from16 v29, v3

    .line 962
    invoke-static/range {v24 .. v25}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 965
    move-result v3

    .line 966
    move-object v5, v14

    .line 967
    move-object v14, v0

    .line 968
    move-object v0, v7

    .line 969
    move-object v7, v5

    .line 970
    move/from16 v5, v22

    .line 972
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/layout/a9;->a(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[II)Landroidx/compose/ui/layout/g1;

    .line 975
    move-result-object v2

    .line 976
    move/from16 v21, v5

    .line 978
    invoke-interface/range {p1 .. p1}, Landroidx/compose/foundation/layout/w4;->i()Z

    .line 981
    move-result v0

    .line 982
    if-eqz v0, :cond_22

    .line 984
    invoke-interface {v2}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 987
    move-result v0

    .line 988
    invoke-interface {v2}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 991
    move-result v3

    .line 992
    goto :goto_21

    .line 993
    :cond_22
    invoke-interface {v2}, Landroidx/compose/ui/layout/g1;->getHeight()I

    .line 996
    move-result v0

    .line 997
    invoke-interface {v2}, Landroidx/compose/ui/layout/g1;->getWidth()I

    .line 1000
    move-result v3

    .line 1001
    :goto_21
    aput v3, v15, v12

    .line 1003
    add-int v16, v16, v3

    .line 1005
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 1008
    move-result v1

    .line 1009
    move-object/from16 v6, v44

    .line 1011
    invoke-virtual {v6, v2}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 1014
    add-int/lit8 v12, v12, 0x1

    .line 1016
    move v2, v10

    .line 1017
    move-object v0, v14

    .line 1018
    move-object/from16 v9, v19

    .line 1020
    move/from16 v22, v21

    .line 1022
    move-object/from16 v3, v29

    .line 1024
    move-object/from16 v6, p0

    .line 1026
    move-object v14, v7

    .line 1027
    move-object/from16 v7, p1

    .line 1029
    goto :goto_1e

    .line 1030
    :cond_23
    move-object/from16 v6, v44

    .line 1032
    invoke-virtual {v6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 1035
    move-result v0

    .line 1036
    if-nez v0, :cond_24

    .line 1038
    const/4 v3, 0x0

    .line 1039
    const/4 v4, 0x0

    .line 1040
    move-object/from16 v0, p0

    .line 1042
    move-object/from16 v7, p1

    .line 1044
    move-wide/from16 v1, p5

    .line 1046
    move-object v8, v11

    .line 1047
    move-object v5, v15

    .line 1048
    goto :goto_22

    .line 1049
    :cond_24
    move v3, v1

    .line 1050
    move/from16 v4, v16

    .line 1052
    move-object/from16 v0, p0

    .line 1054
    move-object/from16 v7, p1

    .line 1056
    move-object v8, v11

    .line 1057
    move-object v5, v15

    .line 1058
    move-wide/from16 v1, p5

    .line 1060
    :goto_22
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/layout/o4;->I(Landroidx/compose/ui/layout/h1;JII[ILandroidx/compose/runtime/collection/d;Landroidx/compose/foundation/layout/w4;[I)Landroidx/compose/ui/layout/g1;

    .line 1063
    move-result-object v0

    .line 1064
    return-object v0
.end method

.method private static final v(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/layout/t2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method private static final w(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/ui/layout/t2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method public static final x(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;
    .locals 17
    .param p0    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5137
        key = -0x77fd7175
        startOffset = 0x4d29
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    move/from16 v1, p4

    .line 5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    const-string v2, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:500)"

    .line 13
    const v3, -0x77fd7175

    .line 16
    const/4 v4, -0x1

    .line 17
    invoke-static {v3, v1, v4, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 20
    :cond_0
    and-int/lit8 v2, v1, 0xe

    .line 22
    xor-int/lit8 v2, v2, 0x6

    .line 24
    const/4 v3, 0x4

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    move-object/from16 v9, p0

    .line 29
    if-le v2, v3, :cond_1

    .line 31
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 37
    :cond_1
    and-int/lit8 v2, v1, 0x6

    .line 39
    if-ne v2, v3, :cond_3

    .line 41
    :cond_2
    move v2, v5

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    move v2, v4

    .line 44
    :goto_0
    and-int/lit8 v3, v1, 0x70

    .line 46
    xor-int/lit8 v3, v3, 0x30

    .line 48
    const/16 v6, 0x20

    .line 50
    move-object/from16 v8, p1

    .line 52
    if-le v3, v6, :cond_4

    .line 54
    invoke-interface {v0, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_5

    .line 60
    :cond_4
    and-int/lit8 v3, v1, 0x30

    .line 62
    if-ne v3, v6, :cond_6

    .line 64
    :cond_5
    move v3, v5

    .line 65
    goto :goto_1

    .line 66
    :cond_6
    move v3, v4

    .line 67
    :goto_1
    or-int/2addr v2, v3

    .line 68
    and-int/lit16 v3, v1, 0x380

    .line 70
    xor-int/lit16 v3, v3, 0x180

    .line 72
    const/16 v6, 0x100

    .line 74
    move/from16 v13, p2

    .line 76
    if-le v3, v6, :cond_7

    .line 78
    invoke-interface {v0, v13}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 81
    move-result v3

    .line 82
    if-nez v3, :cond_8

    .line 84
    :cond_7
    and-int/lit16 v1, v1, 0x180

    .line 86
    if-ne v1, v6, :cond_9

    .line 88
    :cond_8
    move v4, v5

    .line 89
    :cond_9
    or-int v1, v2, v4

    .line 91
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v2

    .line 95
    if-nez v1, :cond_a

    .line 97
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 99
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 102
    move-result-object v1

    .line 103
    if-ne v2, v1, :cond_b

    .line 105
    :cond_a
    invoke-interface {v9}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 108
    move-result v10

    .line 109
    sget-object v11, Landroidx/compose/foundation/layout/o4;->b:Landroidx/compose/foundation/layout/a2;

    .line 111
    invoke-interface {v8}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 114
    move-result v12

    .line 115
    sget-object v1, Landroidx/compose/foundation/layout/n5;->g:Landroidx/compose/foundation/layout/n5$a;

    .line 117
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Landroidx/compose/foundation/layout/n5;->e()Landroidx/compose/foundation/layout/n5;

    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Landroidx/compose/foundation/layout/p4;->b()Landroidx/compose/foundation/layout/t4;

    .line 127
    move-result-object v15

    .line 128
    new-instance v6, Landroidx/compose/foundation/layout/g5;

    .line 130
    const/16 v16, 0x0

    .line 132
    const/4 v7, 0x0

    .line 133
    const v14, 0x7fffffff

    .line 136
    invoke-direct/range {v6 .. v16}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 139
    new-instance v2, Landroidx/compose/foundation/layout/o4$a;

    .line 141
    invoke-direct {v2, v6}, Landroidx/compose/foundation/layout/o4$a;-><init>(Landroidx/compose/foundation/layout/g5;)V

    .line 144
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 147
    :cond_b
    check-cast v2, Landroidx/compose/ui/layout/f1;

    .line 149
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_c

    .line 155
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 158
    :cond_c
    return-object v2
.end method

.method public static final y(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;
    .locals 18
    .param p0    # Landroidx/compose/foundation/layout/t$n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/t$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/t4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x555f
        key = -0x126568c7
        startOffset = 0x514e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    move-object/from16 v1, p6

    .line 5
    move/from16 v2, p7

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    const-string v3, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:528)"

    .line 15
    const v4, -0x126568c7

    .line 18
    const/4 v5, -0x1

    .line 19
    invoke-static {v4, v2, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_0
    and-int/lit8 v3, v2, 0xe

    .line 24
    xor-int/lit8 v3, v3, 0x6

    .line 26
    const/4 v4, 0x4

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x1

    .line 29
    move-object/from16 v10, p0

    .line 31
    if-le v3, v4, :cond_1

    .line 33
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_2

    .line 39
    :cond_1
    and-int/lit8 v3, v2, 0x6

    .line 41
    if-ne v3, v4, :cond_3

    .line 43
    :cond_2
    move v3, v6

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    move v3, v5

    .line 46
    :goto_0
    and-int/lit8 v4, v2, 0x70

    .line 48
    xor-int/lit8 v4, v4, 0x30

    .line 50
    const/16 v7, 0x20

    .line 52
    move-object/from16 v9, p1

    .line 54
    if-le v4, v7, :cond_4

    .line 56
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_5

    .line 62
    :cond_4
    and-int/lit8 v4, v2, 0x30

    .line 64
    if-ne v4, v7, :cond_6

    .line 66
    :cond_5
    move v4, v6

    .line 67
    goto :goto_1

    .line 68
    :cond_6
    move v4, v5

    .line 69
    :goto_1
    or-int/2addr v3, v4

    .line 70
    and-int/lit16 v4, v2, 0x380

    .line 72
    xor-int/lit16 v4, v4, 0x180

    .line 74
    const/16 v7, 0x100

    .line 76
    if-le v4, v7, :cond_7

    .line 78
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_8

    .line 84
    :cond_7
    and-int/lit16 v4, v2, 0x180

    .line 86
    if-ne v4, v7, :cond_9

    .line 88
    :cond_8
    move v4, v6

    .line 89
    goto :goto_2

    .line 90
    :cond_9
    move v4, v5

    .line 91
    :goto_2
    or-int/2addr v3, v4

    .line 92
    and-int/lit16 v4, v2, 0x1c00

    .line 94
    xor-int/lit16 v4, v4, 0xc00

    .line 96
    const/16 v7, 0x800

    .line 98
    move/from16 v14, p3

    .line 100
    if-le v4, v7, :cond_a

    .line 102
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 105
    move-result v4

    .line 106
    if-nez v4, :cond_b

    .line 108
    :cond_a
    and-int/lit16 v4, v2, 0xc00

    .line 110
    if-ne v4, v7, :cond_c

    .line 112
    :cond_b
    move v4, v6

    .line 113
    goto :goto_3

    .line 114
    :cond_c
    move v4, v5

    .line 115
    :goto_3
    or-int/2addr v3, v4

    .line 116
    const v4, 0xe000

    .line 119
    and-int/2addr v4, v2

    .line 120
    xor-int/lit16 v4, v4, 0x6000

    .line 122
    const/16 v7, 0x4000

    .line 124
    move/from16 v15, p4

    .line 126
    if-le v4, v7, :cond_d

    .line 128
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 131
    move-result v4

    .line 132
    if-nez v4, :cond_e

    .line 134
    :cond_d
    and-int/lit16 v2, v2, 0x6000

    .line 136
    if-ne v2, v7, :cond_f

    .line 138
    :cond_e
    move v5, v6

    .line 139
    :cond_f
    or-int v2, v3, v5

    .line 141
    move-object/from16 v3, p5

    .line 143
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 146
    move-result v4

    .line 147
    or-int/2addr v2, v4

    .line 148
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 151
    move-result-object v4

    .line 152
    if-nez v2, :cond_10

    .line 154
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 156
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 159
    move-result-object v2

    .line 160
    if-ne v4, v2, :cond_11

    .line 162
    :cond_10
    invoke-interface {v10}, Landroidx/compose/foundation/layout/t$n;->a()F

    .line 165
    move-result v11

    .line 166
    sget-object v2, Landroidx/compose/foundation/layout/a2;->a:Landroidx/compose/foundation/layout/a2$b;

    .line 168
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    new-instance v12, Landroidx/compose/foundation/layout/a2$c;

    .line 173
    invoke-direct {v12, v0}, Landroidx/compose/foundation/layout/a2$c;-><init>(Landroidx/compose/ui/e$b;)V

    .line 176
    invoke-interface {v9}, Landroidx/compose/foundation/layout/t$e;->a()F

    .line 179
    move-result v13

    .line 180
    new-instance v7, Landroidx/compose/foundation/layout/g5;

    .line 182
    const/4 v8, 0x0

    .line 183
    const/16 v17, 0x0

    .line 185
    move-object/from16 v16, v3

    .line 187
    invoke-direct/range {v7 .. v17}, Landroidx/compose/foundation/layout/g5;-><init>(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 190
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 193
    move-object v4, v7

    .line 194
    :cond_11
    check-cast v4, Landroidx/compose/foundation/layout/g5;

    .line 196
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_12

    .line 202
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 205
    :cond_12
    return-object v4
.end method

.method public static final z(Landroidx/compose/ui/layout/a0;ZI)I
    .locals 0
    .param p0    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    invoke-interface {p0, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method
