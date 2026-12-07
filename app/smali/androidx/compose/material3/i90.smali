.class public final Landroidx/compose/material3/i90;
.super Ljava/lang/Object;
.source "Tooltip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1654:1\n1282#2,6:1655\n1282#2,6:1661\n1282#2,6:1671\n1282#2,6:1679\n1282#2,6:1685\n1282#2,6:1691\n1282#2,6:1699\n1282#2,6:1705\n1282#2,6:1711\n113#3:1667\n113#3:1668\n113#3:1669\n113#3:1670\n113#3:1751\n113#3:1752\n113#3:1753\n113#3:1754\n113#3:1755\n113#3:1756\n113#3:1757\n113#3:1758\n113#3:1759\n113#3:1760\n113#3:1761\n75#4:1677\n75#4:1678\n75#4:1697\n75#4:1698\n110#5:1717\n54#6:1718\n59#6:1720\n85#7:1719\n90#7:1721\n53#7,3:1723\n53#7,3:1727\n53#7,3:1731\n53#7,3:1735\n53#7,3:1739\n53#7,3:1743\n60#7:1747\n70#7:1750\n30#8:1722\n30#8:1726\n30#8:1730\n30#8:1734\n30#8:1738\n30#8:1742\n65#9:1746\n69#9:1749\n22#10:1748\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n313#1:1655,6\n314#1:1661,6\n435#1:1671,6\n443#1:1679,6\n448#1:1685,6\n547#1:1691,6\n555#1:1699,6\n560#1:1705,6\n963#1:1711,6\n386#1:1667\n387#1:1668\n428#1:1669\n429#1:1670\n1641#1:1751\n1642#1:1752\n1643#1:1753\n1644#1:1754\n1645#1:1755\n1648#1:1756\n1649#1:1757\n1650#1:1758\n1651#1:1759\n1652#1:1760\n1653#1:1761\n436#1:1677\n437#1:1678\n548#1:1697\n549#1:1698\n1263#1:1717\n1330#1:1718\n1331#1:1720\n1330#1:1719\n1331#1:1721\n1405#1:1723,3\n1418#1:1727,3\n1440#1:1731,3\n1462#1:1735,3\n1465#1:1739,3\n1472#1:1743,3\n1477#1:1747\n1477#1:1750\n1405#1:1722\n1418#1:1726\n1440#1:1730\n1462#1:1734\n1465#1:1738\n1472#1:1742\n1477#1:1746\n1477#1:1749\n1477#1:1748\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u001an\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0002\u0008\u0005\u00a2\u0006\u0002\u0008\u00062\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000c2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0080\u0001\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0002\u0008\u0005\u00a2\u0006\u0002\u0008\u00062\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0010\u0008\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000c2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u008a\u0001\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0002\u0008\u0005\u00a2\u0006\u0002\u0008\u00062\u0006\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0010\u0008\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u000c2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001av\u0010$\u001a\u00020\u0004*\u00020\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\u0008\u0008\u0002\u0010!\u001a\u00020\u001f2\u0008\u0008\u0002\u0010\"\u001a\u00020\u001b2\u0008\u0008\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008$\u0010%\u001ax\u0010\'\u001a\u00020\u0004*\u00020\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\n\u0008\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\u0008\u0008\u0002\u0010!\u001a\u00020\u001f2\u0008\u0008\u0002\u0010\"\u001a\u00020\u001b2\u0008\u0008\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008\'\u0010(\u001a\u009a\u0001\u0010.\u001a\u00020\u0004*\u00020\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0015\u0008\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0008\u00052\u0015\u0008\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0008\u00052\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010\"\u001a\u00020\u001b2\u0008\u0008\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008.\u0010/\u001a\u009c\u0001\u00100\u001a\u00020\u0004*\u00020\u00032\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0015\u0008\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0008\u00052\u0015\u0008\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0008\u00052\n\u0008\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010\"\u001a\u00020\u001b2\u0008\u0008\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u00080\u00101\u001a-\u00106\u001a\u00020\u00082\u0008\u0008\u0002\u00102\u001a\u00020\u000c2\u0008\u0008\u0002\u00103\u001a\u00020\u000c2\u0008\u0008\u0002\u00105\u001a\u000204H\u0007\u00a2\u0006\u0004\u00086\u00107\u001a-\u00108\u001a\u00020\u00082\u0008\u0008\u0002\u00102\u001a\u00020\u000c2\u0008\u0008\u0002\u00103\u001a\u00020\u000c2\u0008\u0008\u0002\u00105\u001a\u000204H\u0007\u00a2\u0006\u0004\u00088\u00109\u001a#\u0010<\u001a\u00020\n*\u00020\n2\u0006\u0010:\u001a\u00020\u000c2\u0006\u0010;\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008<\u0010=\u001a!\u0010@\u001a\u00020\n*\u00020\n2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u000c0>H\u0000\u00a2\u0006\u0004\u0008@\u0010A\u001a\'\u0010H\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0000\u00a2\u0006\u0004\u0008H\u0010I\u001aT\u0010T\u001a\u00020\n*\u00020\n2\u000c\u0010L\u001a\u0008\u0012\u0004\u0012\u00020K0J2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0019\u0010S\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0006\u0012\u0004\u0018\u00010R0\u0002\u00a2\u0006\u0002\u0008\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008T\u0010U\"\u001a\u0010Y\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008V\u0010@\u001a\u0004\u0008W\u0010X\"\u001a\u0010\\\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008Z\u0010@\u001a\u0004\u0008[\u0010X\"\u001a\u0010_\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008]\u0010@\u001a\u0004\u0008^\u0010X\"\u0014\u0010a\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010@\"\u0014\u0010c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010@\"\u001a\u0010i\u001a\u00020d8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008e\u0010f\u001a\u0004\u0008g\u0010h\"\u001a\u0010l\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008j\u0010@\u001a\u0004\u0008k\u0010X\"\u001a\u0010o\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008m\u0010@\u001a\u0004\u0008n\u0010X\"\u0014\u0010q\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008p\u0010@\"\u0014\u0010s\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010@\"\u001a\u0010v\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008t\u0010@\u001a\u0004\u0008u\u0010X\"\u001a\u0010y\u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008w\u0010@\u001a\u0004\u0008x\u0010X\u00a8\u0006|\u00b2\u0006\u000c\u0010z\u001a\u00020B8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010{\u001a\u00020B8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/window/v;",
        "positionProvider",
        "Lkotlin/Function1;",
        "Landroidx/compose/material3/l90;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "tooltip",
        "Landroidx/compose/material3/o90;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "focusable",
        "enableUserInput",
        "Lkotlin/Function0;",
        "content",
        "y",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "onDismissRequest",
        "w",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "hasAction",
        "x",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/m;",
        "caretSize",
        "Landroidx/compose/ui/unit/i;",
        "maxWidth",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "contentColor",
        "containerColor",
        "tonalElevation",
        "shadowElevation",
        "n",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "caretShape",
        "m",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "title",
        "action",
        "Landroidx/compose/material3/dt;",
        "colors",
        "text",
        "s",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "r",
        "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V",
        "initialIsVisible",
        "isPersistent",
        "Landroidx/compose/foundation/a5;",
        "mutatorMutex",
        "S",
        "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;",
        "D",
        "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;",
        "subheadExists",
        "actionExists",
        "T",
        "(Landroidx/compose/ui/g0;ZZ)Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/core/n3;",
        "transition",
        "F",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/n3;)Landroidx/compose/ui/g0;",
        "",
        "tooltipWidth",
        "",
        "screenWidthPx",
        "Lo0/j;",
        "anchorBounds",
        "G",
        "(FILo0/j;)F",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/ui/graphics/v3;",
        "transformationMatrix",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/v;",
        "windowContainerSize",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/j0;",
        "getAnchorLayoutCoordinates",
        "P",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/e;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/v;)Landroidx/compose/ui/g0;",
        "a",
        "M",
        "()F",
        "SpacingBetweenTooltipAndAnchor",
        "b",
        "N",
        "TooltipMinHeight",
        "c",
        "O",
        "TooltipMinWidth",
        "d",
        "PlainTooltipVerticalPadding",
        "e",
        "PlainTooltipHorizontalPadding",
        "Landroidx/compose/foundation/layout/g8;",
        "f",
        "Landroidx/compose/foundation/layout/g8;",
        "K",
        "()Landroidx/compose/foundation/layout/g8;",
        "PlainTooltipContentPadding",
        "g",
        "L",
        "RichTooltipHorizontalPadding",
        "h",
        "J",
        "HeightToSubheadFirstLine",
        "i",
        "HeightFromSubheadToTextFirstLine",
        "j",
        "TextBottomPadding",
        "k",
        "I",
        "ActionLabelMinHeight",
        "l",
        "H",
        "ActionLabelBottomPadding",
        "scale",
        "alpha",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1654:1\n1282#2,6:1655\n1282#2,6:1661\n1282#2,6:1671\n1282#2,6:1679\n1282#2,6:1685\n1282#2,6:1691\n1282#2,6:1699\n1282#2,6:1705\n1282#2,6:1711\n113#3:1667\n113#3:1668\n113#3:1669\n113#3:1670\n113#3:1751\n113#3:1752\n113#3:1753\n113#3:1754\n113#3:1755\n113#3:1756\n113#3:1757\n113#3:1758\n113#3:1759\n113#3:1760\n113#3:1761\n75#4:1677\n75#4:1678\n75#4:1697\n75#4:1698\n110#5:1717\n54#6:1718\n59#6:1720\n85#7:1719\n90#7:1721\n53#7,3:1723\n53#7,3:1727\n53#7,3:1731\n53#7,3:1735\n53#7,3:1739\n53#7,3:1743\n60#7:1747\n70#7:1750\n30#8:1722\n30#8:1726\n30#8:1730\n30#8:1734\n30#8:1738\n30#8:1742\n65#9:1746\n69#9:1749\n22#10:1748\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n313#1:1655,6\n314#1:1661,6\n435#1:1671,6\n443#1:1679,6\n448#1:1685,6\n547#1:1691,6\n555#1:1699,6\n560#1:1705,6\n963#1:1711,6\n386#1:1667\n387#1:1668\n428#1:1669\n429#1:1670\n1641#1:1751\n1642#1:1752\n1643#1:1753\n1644#1:1754\n1645#1:1755\n1648#1:1756\n1649#1:1757\n1650#1:1758\n1651#1:1759\n1652#1:1760\n1653#1:1761\n436#1:1677\n437#1:1678\n548#1:1697\n549#1:1698\n1263#1:1717\n1330#1:1718\n1331#1:1720\n1330#1:1719\n1331#1:1721\n1405#1:1723,3\n1418#1:1727,3\n1440#1:1731,3\n1462#1:1735,3\n1465#1:1739,3\n1472#1:1743,3\n1477#1:1747\n1477#1:1750\n1405#1:1722\n1418#1:1726\n1440#1:1730\n1462#1:1734\n1465#1:1738\n1472#1:1742\n1477#1:1746\n1477#1:1749\n1477#1:1748\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:F

.field private static final h:F

.field private static final i:F

.field private static final j:F

.field private static final k:F

.field private static final l:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Landroidx/compose/material3/i90;->a:F

    .line 5
    const/16 v1, 0x18

    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Landroidx/compose/material3/i90;->b:F

    .line 10
    const/16 v2, 0x28

    .line 12
    int-to-float v2, v2

    .line 13
    sput v2, Landroidx/compose/material3/i90;->c:F

    .line 15
    sput v0, Landroidx/compose/material3/i90;->d:F

    .line 17
    const/16 v2, 0x8

    .line 19
    int-to-float v2, v2

    .line 20
    sput v2, Landroidx/compose/material3/i90;->e:F

    .line 22
    invoke-static {v2, v0}, Landroidx/compose/foundation/layout/d8;->g(FF)Landroidx/compose/foundation/layout/g8;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Landroidx/compose/material3/i90;->f:Landroidx/compose/foundation/layout/g8;

    .line 28
    const/16 v0, 0x10

    .line 30
    int-to-float v0, v0

    .line 31
    sput v0, Landroidx/compose/material3/i90;->g:F

    .line 33
    const/16 v3, 0x1c

    .line 35
    int-to-float v3, v3

    .line 36
    sput v3, Landroidx/compose/material3/i90;->h:F

    .line 38
    sput v1, Landroidx/compose/material3/i90;->i:F

    .line 40
    sput v0, Landroidx/compose/material3/i90;->j:F

    .line 42
    const/16 v0, 0x24

    .line 44
    int-to-float v0, v0

    .line 45
    sput v0, Landroidx/compose/material3/i90;->k:F

    .line 47
    sput v2, Landroidx/compose/material3/i90;->l:F

    .line 49
    return-void
.end method

.method private static final A(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/i90;->w(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final B(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 7
    return-object p0
.end method

.method private static final C(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move/from16 v7, p6

    .line 18
    move/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/i90;->x(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static final D(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;
    .locals 1
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/p90;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/material3/p90;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 6
    return-object v0
.end method

.method public static E(ZZLandroidx/compose/foundation/a5;ILjava/lang/Object;)Landroidx/compose/material3/o90;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p3, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p1, 0x1

    .line 11
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 13
    if-eqz p3, :cond_2

    .line 15
    sget-object p2, Landroidx/compose/material3/internal/t0;->a:Landroidx/compose/material3/internal/t0;

    .line 17
    invoke-virtual {p2}, Landroidx/compose/material3/internal/t0;->a()Landroidx/compose/foundation/a5;

    .line 20
    move-result-object p2

    .line 21
    :cond_2
    new-instance p3, Landroidx/compose/material3/p90;

    .line 23
    invoke-direct {p3, p0, p1, p2}, Landroidx/compose/material3/p90;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 26
    return-object p3
.end method

.method public static final F(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/n3;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Landroidx/compose/material3/i90$e;

    .line 9
    invoke-direct {v0, p1}, Landroidx/compose/material3/i90$e;-><init>(Landroidx/compose/animation/core/n3;)V

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/l2;->b()Lkotlin/jvm/functions/Function1;

    .line 16
    move-result-object v0

    .line 17
    :goto_0
    new-instance v1, Landroidx/compose/material3/i90$f;

    .line 19
    invoke-direct {v1, p1}, Landroidx/compose/material3/i90$f;-><init>(Landroidx/compose/animation/core/n3;)V

    .line 22
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/n;->f(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final G(FILo0/j;)F
    .locals 5
    .param p2    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 8
    move-result p2

    .line 9
    add-float v1, v0, p2

    .line 11
    const/4 v2, 0x2

    .line 12
    int-to-float v2, v2

    .line 13
    div-float/2addr v1, v2

    .line 14
    int-to-float p1, p1

    .line 15
    cmpl-float v3, p0, p1

    .line 17
    if-ltz v3, :cond_0

    .line 19
    return v1

    .line 20
    :cond_0
    div-float v2, p0, v2

    .line 22
    sub-float v3, v1, v2

    .line 24
    const/4 v4, 0x0

    .line 25
    cmpg-float v3, v3, v4

    .line 27
    if-gez v3, :cond_1

    .line 29
    sub-float/2addr p0, p1

    .line 30
    neg-float p1, v0

    .line 31
    invoke-static {p0, p1}, Ljava/lang/Math;->max(FF)F

    .line 34
    move-result p0

    .line 35
    :goto_0
    add-float/2addr p0, v1

    .line 36
    return p0

    .line 37
    :cond_1
    add-float v0, v1, v2

    .line 39
    cmpl-float p1, v0, p1

    .line 41
    if-lez p1, :cond_2

    .line 43
    sub-float/2addr p0, p2

    .line 44
    invoke-static {p0, v4}, Ljava/lang/Math;->min(FF)F

    .line 47
    move-result p0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return v2
.end method

.method public static final H()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->l:F

    .line 3
    return v0
.end method

.method public static final I()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->k:F

    .line 3
    return v0
.end method

.method public static final J()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->h:F

    .line 3
    return v0
.end method

.method public static final K()Landroidx/compose/foundation/layout/g8;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/i90;->f:Landroidx/compose/foundation/layout/g8;

    .line 3
    return-object v0
.end method

.method public static final L()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->g:F

    .line 3
    return v0
.end method

.method public static final M()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->a:F

    .line 3
    return v0
.end method

.method public static final N()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->b:F

    .line 3
    return v0
.end method

.method public static final O()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/i90;->c:F

    .line 3
    return v0
.end method

.method private static final P(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/e;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/v;)Landroidx/compose/ui/g0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/v3;",
            ">;",
            "Landroidx/compose/ui/unit/e;",
            "J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/layout/h1;",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/ui/window/v;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/b90;

    .line 3
    move-object v6, p1

    .line 4
    move-object v4, p2

    .line 5
    move-wide v1, p3

    .line 6
    move-object v3, p5

    .line 7
    move-object v5, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/b90;-><init>(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;)V

    .line 11
    invoke-static {p0, v0}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final Q(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 25

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    invoke-virtual/range {p8 .. p8}, Landroidx/compose/ui/unit/c;->x()J

    .line 6
    move-result-wide v1

    .line 7
    move-object/from16 v3, p7

    .line 9
    invoke-interface {v3, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 16
    move-result v3

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 20
    move-result v4

    .line 21
    const/16 v2, 0x20

    .line 23
    shr-long v5, p0, v2

    .line 25
    long-to-int v5, v5

    .line 26
    const-wide v6, 0xffffffffL

    .line 31
    and-long v8, p0, v6

    .line 33
    long-to-int v8, v8

    .line 34
    int-to-float v9, v3

    .line 35
    int-to-float v10, v4

    .line 36
    move-object/from16 v11, p2

    .line 38
    move v12, v2

    .line 39
    move-object/from16 v2, p6

    .line 41
    invoke-interface {v11, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    move-result-object v11

    .line 45
    check-cast v11, Landroidx/compose/ui/layout/j0;

    .line 47
    if-eqz v11, :cond_24

    .line 49
    sget v13, Landroidx/compose/material3/i90;->a:F

    .line 51
    move-object/from16 v14, p3

    .line 53
    invoke-interface {v14, v13}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 56
    move-result v13

    .line 57
    const/4 v14, 0x1

    .line 58
    invoke-static {v11, v14}, Landroidx/compose/ui/layout/k0;->d(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 61
    move-result-object v11

    .line 62
    invoke-virtual {v11}, Lo0/j;->B()F

    .line 65
    move-result v15

    .line 66
    invoke-virtual {v11}, Lo0/j;->j()F

    .line 69
    move-result v16

    .line 70
    invoke-virtual {v11}, Lo0/j;->x()F

    .line 73
    move-result v17

    .line 74
    invoke-virtual {v11}, Lo0/j;->t()F

    .line 77
    move-result v18

    .line 78
    move-wide/from16 p7, v6

    .line 80
    instance-of v6, v0, Landroidx/compose/material3/k90;

    .line 82
    if-eqz v6, :cond_7

    .line 84
    move-object/from16 v19, v0

    .line 86
    check-cast v19, Landroidx/compose/material3/k90;

    .line 88
    const/16 p0, 0x0

    .line 90
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/material3/k90;->f()I

    .line 93
    move-result v7

    .line 94
    sget-object v19, Landroidx/compose/material3/t80;->b:Landroidx/compose/material3/t80$a;

    .line 96
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    move/from16 p1, v12

    .line 101
    invoke-static {}, Landroidx/compose/material3/t80;->d()I

    .line 104
    move-result v12

    .line 105
    if-ne v7, v12, :cond_0

    .line 107
    goto :goto_0

    .line 108
    :cond_0
    invoke-static {}, Landroidx/compose/material3/t80;->e()I

    .line 111
    move-result v12

    .line 112
    if-ne v7, v12, :cond_1

    .line 114
    goto :goto_0

    .line 115
    :cond_1
    invoke-static {}, Landroidx/compose/material3/t80;->f()I

    .line 118
    move-result v12

    .line 119
    if-ne v7, v12, :cond_2

    .line 121
    goto :goto_0

    .line 122
    :cond_2
    invoke-static {}, Landroidx/compose/material3/t80;->c()I

    .line 125
    move-result v12

    .line 126
    if-ne v7, v12, :cond_3

    .line 128
    :goto_0
    const/4 v7, 0x2

    .line 129
    int-to-float v7, v7

    .line 130
    div-float/2addr v10, v7

    .line 131
    goto :goto_2

    .line 132
    :cond_3
    invoke-static {}, Landroidx/compose/material3/t80;->a()I

    .line 135
    move-result v12

    .line 136
    if-ne v7, v12, :cond_5

    .line 138
    sub-float/2addr v15, v10

    .line 139
    int-to-float v7, v13

    .line 140
    sub-float/2addr v15, v7

    .line 141
    cmpg-float v7, v15, p0

    .line 143
    if-gez v7, :cond_8

    .line 145
    :cond_4
    :goto_1
    move/from16 v10, p0

    .line 147
    goto :goto_2

    .line 148
    :cond_5
    invoke-static {}, Landroidx/compose/material3/t80;->b()I

    .line 151
    move-result v12

    .line 152
    if-ne v7, v12, :cond_6

    .line 154
    add-float v16, v16, v10

    .line 156
    int-to-float v7, v13

    .line 157
    add-float v16, v16, v7

    .line 159
    int-to-float v7, v8

    .line 160
    cmpl-float v7, v16, v7

    .line 162
    if-lez v7, :cond_4

    .line 164
    goto :goto_2

    .line 165
    :cond_6
    sub-float/2addr v15, v10

    .line 166
    int-to-float v7, v13

    .line 167
    sub-float/2addr v15, v7

    .line 168
    cmpg-float v7, v15, p0

    .line 170
    if-gez v7, :cond_8

    .line 172
    goto :goto_1

    .line 173
    :cond_7
    move/from16 p1, v12

    .line 175
    const/16 p0, 0x0

    .line 177
    sub-float/2addr v15, v10

    .line 178
    int-to-float v7, v13

    .line 179
    sub-float/2addr v15, v7

    .line 180
    cmpg-float v7, v15, p0

    .line 182
    if-gez v7, :cond_8

    .line 184
    goto :goto_1

    .line 185
    :cond_8
    :goto_2
    if-eqz v6, :cond_15

    .line 187
    move-object v7, v0

    .line 188
    check-cast v7, Landroidx/compose/material3/k90;

    .line 190
    invoke-virtual {v7}, Landroidx/compose/material3/k90;->f()I

    .line 193
    move-result v7

    .line 194
    sget-object v8, Landroidx/compose/material3/t80;->b:Landroidx/compose/material3/t80$a;

    .line 196
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    invoke-static {}, Landroidx/compose/material3/t80;->d()I

    .line 202
    move-result v8

    .line 203
    if-ne v7, v8, :cond_a

    .line 205
    int-to-float v7, v13

    .line 206
    sub-float v7, v18, v7

    .line 208
    sub-float/2addr v7, v9

    .line 209
    cmpg-float v7, v7, p0

    .line 211
    if-gez v7, :cond_9

    .line 213
    move/from16 v7, p0

    .line 215
    goto :goto_3

    .line 216
    :cond_9
    move v7, v9

    .line 217
    :goto_3
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 220
    move-result v7

    .line 221
    int-to-long v7, v7

    .line 222
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 225
    move-result v11

    .line 226
    :goto_4
    int-to-long v11, v11

    .line 227
    shl-long v7, v7, p1

    .line 229
    and-long v11, v11, p7

    .line 231
    or-long/2addr v7, v11

    .line 232
    goto/16 :goto_a

    .line 234
    :cond_a
    invoke-static {}, Landroidx/compose/material3/t80;->e()I

    .line 237
    move-result v8

    .line 238
    if-ne v7, v8, :cond_c

    .line 240
    int-to-float v7, v13

    .line 241
    add-float v7, v17, v7

    .line 243
    add-float/2addr v7, v9

    .line 244
    int-to-float v8, v5

    .line 245
    cmpl-float v7, v7, v8

    .line 247
    if-lez v7, :cond_b

    .line 249
    move v7, v9

    .line 250
    goto :goto_5

    .line 251
    :cond_b
    move/from16 v7, p0

    .line 253
    :goto_5
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 256
    move-result v7

    .line 257
    int-to-long v7, v7

    .line 258
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 261
    move-result v11

    .line 262
    goto :goto_4

    .line 263
    :cond_c
    invoke-static {}, Landroidx/compose/material3/t80;->f()I

    .line 266
    move-result v8

    .line 267
    if-ne v7, v8, :cond_10

    .line 269
    invoke-interface {v2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 272
    move-result-object v7

    .line 273
    sget-object v8, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 275
    if-ne v7, v8, :cond_e

    .line 277
    int-to-float v7, v13

    .line 278
    sub-float v7, v18, v7

    .line 280
    sub-float/2addr v7, v9

    .line 281
    cmpg-float v7, v7, p0

    .line 283
    if-gez v7, :cond_f

    .line 285
    :cond_d
    move/from16 v7, p0

    .line 287
    goto :goto_6

    .line 288
    :cond_e
    int-to-float v7, v13

    .line 289
    add-float v7, v17, v7

    .line 291
    add-float/2addr v7, v9

    .line 292
    int-to-float v8, v5

    .line 293
    cmpl-float v7, v7, v8

    .line 295
    if-lez v7, :cond_d

    .line 297
    :cond_f
    move v7, v9

    .line 298
    :goto_6
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 301
    move-result v7

    .line 302
    int-to-long v7, v7

    .line 303
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 306
    move-result v11

    .line 307
    goto :goto_4

    .line 308
    :cond_10
    invoke-static {}, Landroidx/compose/material3/t80;->c()I

    .line 311
    move-result v8

    .line 312
    if-ne v7, v8, :cond_14

    .line 314
    invoke-interface {v2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 317
    move-result-object v7

    .line 318
    sget-object v8, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 320
    if-ne v7, v8, :cond_12

    .line 322
    int-to-float v7, v13

    .line 323
    add-float v7, v17, v7

    .line 325
    add-float/2addr v7, v9

    .line 326
    int-to-float v8, v5

    .line 327
    cmpl-float v7, v7, v8

    .line 329
    if-lez v7, :cond_11

    .line 331
    goto :goto_8

    .line 332
    :cond_11
    :goto_7
    move/from16 v7, p0

    .line 334
    goto :goto_9

    .line 335
    :cond_12
    int-to-float v7, v13

    .line 336
    sub-float v7, v18, v7

    .line 338
    sub-float/2addr v7, v9

    .line 339
    cmpg-float v7, v7, p0

    .line 341
    if-gez v7, :cond_13

    .line 343
    goto :goto_7

    .line 344
    :cond_13
    :goto_8
    move v7, v9

    .line 345
    :goto_9
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 348
    move-result v7

    .line 349
    int-to-long v7, v7

    .line 350
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 353
    move-result v11

    .line 354
    goto/16 :goto_4

    .line 356
    :cond_14
    invoke-static {v9, v5, v11}, Landroidx/compose/material3/i90;->G(FILo0/j;)F

    .line 359
    move-result v7

    .line 360
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 363
    move-result v7

    .line 364
    int-to-long v7, v7

    .line 365
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 368
    move-result v11

    .line 369
    goto/16 :goto_4

    .line 371
    :cond_15
    invoke-static {v9, v5, v11}, Landroidx/compose/material3/i90;->G(FILo0/j;)F

    .line 374
    move-result v7

    .line 375
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 378
    move-result v7

    .line 379
    int-to-long v7, v7

    .line 380
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 383
    move-result v11

    .line 384
    goto/16 :goto_4

    .line 386
    :goto_a
    const/4 v11, 0x0

    .line 387
    invoke-static {v11, v14, v11}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 390
    move-result-object v19

    .line 391
    shr-long v11, v7, p1

    .line 393
    long-to-int v11, v11

    .line 394
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 397
    move-result v20

    .line 398
    and-long v7, v7, p7

    .line 400
    long-to-int v7, v7

    .line 401
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 404
    move-result v21

    .line 405
    const/16 v24, 0x0

    .line 407
    const/16 v22, 0x0

    .line 409
    const/16 v23, 0x4

    .line 411
    invoke-static/range {v19 .. v24}, Landroidx/compose/ui/graphics/v3;->z([FFFFILjava/lang/Object;)V

    .line 414
    move-object/from16 v7, v19

    .line 416
    const/high16 v8, 0x43340000    # 180.0f

    .line 418
    if-eqz v6, :cond_22

    .line 420
    check-cast v0, Landroidx/compose/material3/k90;

    .line 422
    invoke-virtual {v0}, Landroidx/compose/material3/k90;->f()I

    .line 425
    move-result v0

    .line 426
    sget-object v6, Landroidx/compose/material3/t80;->b:Landroidx/compose/material3/t80$a;

    .line 428
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    invoke-static {}, Landroidx/compose/material3/t80;->d()I

    .line 434
    move-result v6

    .line 435
    const/high16 v11, -0x3d4c0000    # -90.0f

    .line 437
    const/high16 v12, 0x42b40000    # 90.0f

    .line 439
    if-ne v0, v6, :cond_17

    .line 441
    int-to-float v0, v13

    .line 442
    sub-float v18, v18, v0

    .line 444
    sub-float v18, v18, v9

    .line 446
    cmpg-float v0, v18, p0

    .line 448
    if-gez v0, :cond_16

    .line 450
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 453
    goto/16 :goto_b

    .line 455
    :cond_16
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 458
    goto/16 :goto_b

    .line 460
    :cond_17
    invoke-static {}, Landroidx/compose/material3/t80;->e()I

    .line 463
    move-result v6

    .line 464
    if-ne v0, v6, :cond_19

    .line 466
    int-to-float v0, v13

    .line 467
    add-float v17, v17, v0

    .line 469
    add-float v17, v17, v9

    .line 471
    int-to-float v0, v5

    .line 472
    cmpl-float v0, v17, v0

    .line 474
    if-lez v0, :cond_18

    .line 476
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 479
    goto/16 :goto_b

    .line 481
    :cond_18
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 484
    goto/16 :goto_b

    .line 486
    :cond_19
    invoke-static {}, Landroidx/compose/material3/t80;->f()I

    .line 489
    move-result v6

    .line 490
    if-ne v0, v6, :cond_1d

    .line 492
    invoke-interface {v2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 495
    move-result-object v0

    .line 496
    sget-object v6, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 498
    if-ne v0, v6, :cond_1b

    .line 500
    int-to-float v0, v13

    .line 501
    sub-float v18, v18, v0

    .line 503
    sub-float v18, v18, v9

    .line 505
    cmpg-float v0, v18, p0

    .line 507
    if-gez v0, :cond_1a

    .line 509
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 512
    goto :goto_b

    .line 513
    :cond_1a
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 516
    goto :goto_b

    .line 517
    :cond_1b
    int-to-float v0, v13

    .line 518
    add-float v17, v17, v0

    .line 520
    add-float v17, v17, v9

    .line 522
    int-to-float v0, v5

    .line 523
    cmpl-float v0, v17, v0

    .line 525
    if-lez v0, :cond_1c

    .line 527
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 530
    goto :goto_b

    .line 531
    :cond_1c
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 534
    goto :goto_b

    .line 535
    :cond_1d
    invoke-static {}, Landroidx/compose/material3/t80;->c()I

    .line 538
    move-result v6

    .line 539
    if-ne v0, v6, :cond_21

    .line 541
    invoke-interface {v2}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 544
    move-result-object v0

    .line 545
    sget-object v6, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 547
    if-ne v0, v6, :cond_1f

    .line 549
    int-to-float v0, v13

    .line 550
    add-float v17, v17, v0

    .line 552
    add-float v17, v17, v9

    .line 554
    int-to-float v0, v5

    .line 555
    cmpl-float v0, v17, v0

    .line 557
    if-lez v0, :cond_1e

    .line 559
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 562
    goto :goto_b

    .line 563
    :cond_1e
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 566
    goto :goto_b

    .line 567
    :cond_1f
    int-to-float v0, v13

    .line 568
    sub-float v18, v18, v0

    .line 570
    sub-float v18, v18, v9

    .line 572
    cmpg-float v0, v18, p0

    .line 574
    if-gez v0, :cond_20

    .line 576
    invoke-static {v7, v12}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 579
    goto :goto_b

    .line 580
    :cond_20
    invoke-static {v7, v11}, Landroidx/compose/ui/graphics/v3;->r([FF)V

    .line 583
    goto :goto_b

    .line 584
    :cond_21
    cmpg-float v0, v10, p0

    .line 586
    if-nez v0, :cond_23

    .line 588
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/v3;->p([FF)V

    .line 591
    goto :goto_b

    .line 592
    :cond_22
    cmpg-float v0, v10, p0

    .line 594
    if-nez v0, :cond_23

    .line 596
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/v3;->p([FF)V

    .line 599
    :cond_23
    :goto_b
    invoke-static {v7}, Landroidx/compose/ui/graphics/v3;->a([F)Landroidx/compose/ui/graphics/v3;

    .line 602
    move-result-object v0

    .line 603
    move-object/from16 v5, p5

    .line 605
    invoke-interface {v5, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 608
    :cond_24
    new-instance v6, Landroidx/compose/material3/g90;

    .line 610
    invoke-direct {v6, v1}, Landroidx/compose/material3/g90;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 613
    const/4 v8, 0x0

    .line 614
    const/4 v5, 0x0

    .line 615
    const/4 v7, 0x4

    .line 616
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 619
    move-result-object v0

    .line 620
    return-object v0
.end method

.method private static final R(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method public static final S(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;
    .locals 4
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    if-eqz v0, :cond_1

    .line 11
    move p1, v1

    .line 12
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 14
    if-eqz p5, :cond_2

    .line 16
    sget-object p2, Landroidx/compose/material3/internal/t0;->a:Landroidx/compose/material3/internal/t0;

    .line 18
    invoke-virtual {p2}, Landroidx/compose/material3/internal/t0;->a()Landroidx/compose/foundation/a5;

    .line 21
    move-result-object p2

    .line 22
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result p5

    .line 26
    if-eqz p5, :cond_3

    .line 28
    const-string p5, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:962)"

    .line 30
    const v0, -0x543c2fc2

    .line 33
    const/4 v2, -0x1

    .line 34
    invoke-static {v0, p4, v2, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_3
    and-int/lit8 p5, p4, 0x70

    .line 39
    xor-int/lit8 p5, p5, 0x30

    .line 41
    const/4 v0, 0x1

    .line 42
    const/16 v2, 0x20

    .line 44
    if-le p5, v2, :cond_4

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 49
    move-result p5

    .line 50
    if-nez p5, :cond_5

    .line 52
    :cond_4
    and-int/lit8 p5, p4, 0x30

    .line 54
    if-ne p5, v2, :cond_6

    .line 56
    :cond_5
    move p5, v0

    .line 57
    goto :goto_0

    .line 58
    :cond_6
    move p5, v1

    .line 59
    :goto_0
    and-int/lit16 v2, p4, 0x380

    .line 61
    xor-int/lit16 v2, v2, 0x180

    .line 63
    const/16 v3, 0x100

    .line 65
    if-le v2, v3, :cond_7

    .line 67
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_8

    .line 73
    :cond_7
    and-int/lit16 p4, p4, 0x180

    .line 75
    if-ne p4, v3, :cond_9

    .line 77
    :cond_8
    move v1, v0

    .line 78
    :cond_9
    or-int p4, p5, v1

    .line 80
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 83
    move-result-object p5

    .line 84
    if-nez p4, :cond_a

    .line 86
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 88
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 91
    move-result-object p4

    .line 92
    if-ne p5, p4, :cond_b

    .line 94
    :cond_a
    new-instance p5, Landroidx/compose/material3/p90;

    .line 96
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/material3/p90;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 99
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 102
    :cond_b
    check-cast p5, Landroidx/compose/material3/p90;

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_c

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 113
    :cond_c
    return-object p5
.end method

.method public static final T(Landroidx/compose/ui/g0;ZZ)Landroidx/compose/ui/g0;
    .locals 9
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez p1, :cond_0

    .line 5
    if-nez p2, :cond_0

    .line 7
    sget p1, Landroidx/compose/material3/i90;->d:F

    .line 9
    const/4 p2, 0x1

    .line 10
    invoke-static {p0, v1, p1, p2, v0}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    sget p1, Landroidx/compose/material3/i90;->i:F

    .line 17
    const/4 p2, 0x2

    .line 18
    invoke-static {p0, p1, v1, p2, v0}, Landroidx/compose/foundation/layout/c;->k(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object v2

    .line 22
    sget v6, Landroidx/compose/material3/i90;->j:F

    .line 24
    const/4 v7, 0x7

    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-static/range {v2 .. v8}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static synthetic a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/i90;->C(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/material3/l90;Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/material3/l90;->c(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/i90;->v(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/i90;->R(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroidx/compose/material3/l90;Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/material3/l90;->c(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/i90;->u(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/i90;->Q(JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/i90;->z(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/i90;->o(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static j(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/layout/j0;

    .line 7
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p16}, Landroidx/compose/material3/i90;->q(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/i90;->A(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 31
    .param p0    # Landroidx/compose/material3/l90;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p11    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/l90;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/ui/graphics/j5;",
            "F",
            "Landroidx/compose/ui/graphics/j5;",
            "JJFF",
            "Lkotlin/jvm/functions/Function2<",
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v12, p11

    .line 5
    move/from16 v13, p13

    .line 7
    move/from16 v14, p14

    .line 9
    const v0, -0x147d586e

    .line 12
    move-object/from16 v2, p12

    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v2

    .line 18
    const/high16 v3, -0x80000000

    .line 20
    and-int/2addr v3, v14

    .line 21
    if-eqz v3, :cond_0

    .line 23
    or-int/lit8 v3, v13, 0x6

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    and-int/lit8 v3, v13, 0x6

    .line 28
    if-nez v3, :cond_3

    .line 30
    and-int/lit8 v3, v13, 0x8

    .line 32
    if-nez v3, :cond_1

    .line 34
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 37
    move-result v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 42
    move-result v3

    .line 43
    :goto_0
    if-eqz v3, :cond_2

    .line 45
    const/4 v3, 0x4

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v3, 0x2

    .line 48
    :goto_1
    or-int/2addr v3, v13

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move v3, v13

    .line 51
    :goto_2
    and-int/lit8 v6, v14, 0x1

    .line 53
    if-eqz v6, :cond_5

    .line 55
    or-int/lit8 v3, v3, 0x30

    .line 57
    :cond_4
    move-object/from16 v7, p1

    .line 59
    goto :goto_4

    .line 60
    :cond_5
    and-int/lit8 v7, v13, 0x30

    .line 62
    if-nez v7, :cond_4

    .line 64
    move-object/from16 v7, p1

    .line 66
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_6

    .line 72
    const/16 v8, 0x20

    .line 74
    goto :goto_3

    .line 75
    :cond_6
    const/16 v8, 0x10

    .line 77
    :goto_3
    or-int/2addr v3, v8

    .line 78
    :goto_4
    and-int/lit8 v8, v14, 0x2

    .line 80
    if-eqz v8, :cond_8

    .line 82
    or-int/lit16 v3, v3, 0x180

    .line 84
    :cond_7
    move-object/from16 v10, p2

    .line 86
    goto :goto_6

    .line 87
    :cond_8
    and-int/lit16 v10, v13, 0x180

    .line 89
    if-nez v10, :cond_7

    .line 91
    move-object/from16 v10, p2

    .line 93
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_9

    .line 99
    const/16 v11, 0x100

    .line 101
    goto :goto_5

    .line 102
    :cond_9
    const/16 v11, 0x80

    .line 104
    :goto_5
    or-int/2addr v3, v11

    .line 105
    :goto_6
    and-int/lit8 v11, v14, 0x4

    .line 107
    if-eqz v11, :cond_b

    .line 109
    or-int/lit16 v3, v3, 0xc00

    .line 111
    :cond_a
    move/from16 v15, p3

    .line 113
    goto :goto_8

    .line 114
    :cond_b
    and-int/lit16 v15, v13, 0xc00

    .line 116
    if-nez v15, :cond_a

    .line 118
    move/from16 v15, p3

    .line 120
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 123
    move-result v16

    .line 124
    if-eqz v16, :cond_c

    .line 126
    const/16 v16, 0x800

    .line 128
    goto :goto_7

    .line 129
    :cond_c
    const/16 v16, 0x400

    .line 131
    :goto_7
    or-int v3, v3, v16

    .line 133
    :goto_8
    and-int/lit16 v9, v13, 0x6000

    .line 135
    if-nez v9, :cond_f

    .line 137
    and-int/lit8 v9, v14, 0x8

    .line 139
    if-nez v9, :cond_d

    .line 141
    move-object/from16 v9, p4

    .line 143
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 146
    move-result v17

    .line 147
    if-eqz v17, :cond_e

    .line 149
    const/16 v17, 0x4000

    .line 151
    goto :goto_9

    .line 152
    :cond_d
    move-object/from16 v9, p4

    .line 154
    :cond_e
    const/16 v17, 0x2000

    .line 156
    :goto_9
    or-int v3, v3, v17

    .line 158
    goto :goto_a

    .line 159
    :cond_f
    move-object/from16 v9, p4

    .line 161
    :goto_a
    const/high16 v17, 0x30000

    .line 163
    and-int v17, v13, v17

    .line 165
    if-nez v17, :cond_12

    .line 167
    and-int/lit8 v17, v14, 0x10

    .line 169
    if-nez v17, :cond_10

    .line 171
    move/from16 v17, v6

    .line 173
    move-wide/from16 v5, p5

    .line 175
    invoke-interface {v2, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 178
    move-result v19

    .line 179
    if-eqz v19, :cond_11

    .line 181
    const/high16 v19, 0x20000

    .line 183
    goto :goto_b

    .line 184
    :cond_10
    move/from16 v17, v6

    .line 186
    move-wide/from16 v5, p5

    .line 188
    :cond_11
    const/high16 v19, 0x10000

    .line 190
    :goto_b
    or-int v3, v3, v19

    .line 192
    goto :goto_c

    .line 193
    :cond_12
    move/from16 v17, v6

    .line 195
    move-wide/from16 v5, p5

    .line 197
    :goto_c
    const/high16 v19, 0x180000

    .line 199
    and-int v19, v13, v19

    .line 201
    if-nez v19, :cond_14

    .line 203
    and-int/lit8 v19, v14, 0x20

    .line 205
    move-wide/from16 v4, p7

    .line 207
    if-nez v19, :cond_13

    .line 209
    invoke-interface {v2, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 212
    move-result v6

    .line 213
    if-eqz v6, :cond_13

    .line 215
    const/high16 v6, 0x100000

    .line 217
    goto :goto_d

    .line 218
    :cond_13
    const/high16 v6, 0x80000

    .line 220
    :goto_d
    or-int/2addr v3, v6

    .line 221
    goto :goto_e

    .line 222
    :cond_14
    move-wide/from16 v4, p7

    .line 224
    :goto_e
    and-int/lit8 v6, v14, 0x40

    .line 226
    const/high16 v20, 0xc00000

    .line 228
    if-eqz v6, :cond_15

    .line 230
    or-int v3, v3, v20

    .line 232
    move/from16 v0, p9

    .line 234
    goto :goto_10

    .line 235
    :cond_15
    and-int v21, v13, v20

    .line 237
    move/from16 v0, p9

    .line 239
    if-nez v21, :cond_17

    .line 241
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 244
    move-result v22

    .line 245
    if-eqz v22, :cond_16

    .line 247
    const/high16 v22, 0x800000

    .line 249
    goto :goto_f

    .line 250
    :cond_16
    const/high16 v22, 0x400000

    .line 252
    :goto_f
    or-int v3, v3, v22

    .line 254
    :cond_17
    :goto_10
    and-int/lit16 v0, v14, 0x80

    .line 256
    const/high16 v22, 0x6000000

    .line 258
    if-eqz v0, :cond_19

    .line 260
    or-int v3, v3, v22

    .line 262
    :cond_18
    move/from16 v22, v0

    .line 264
    move/from16 v0, p10

    .line 266
    goto :goto_12

    .line 267
    :cond_19
    and-int v22, v13, v22

    .line 269
    if-nez v22, :cond_18

    .line 271
    move/from16 v22, v0

    .line 273
    move/from16 v0, p10

    .line 275
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 278
    move-result v23

    .line 279
    if-eqz v23, :cond_1a

    .line 281
    const/high16 v23, 0x4000000

    .line 283
    goto :goto_11

    .line 284
    :cond_1a
    const/high16 v23, 0x2000000

    .line 286
    :goto_11
    or-int v3, v3, v23

    .line 288
    :goto_12
    and-int/lit16 v0, v14, 0x100

    .line 290
    const/high16 v23, 0x30000000

    .line 292
    if-eqz v0, :cond_1b

    .line 294
    or-int v3, v3, v23

    .line 296
    goto :goto_14

    .line 297
    :cond_1b
    and-int v0, v13, v23

    .line 299
    if-nez v0, :cond_1d

    .line 301
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 304
    move-result v0

    .line 305
    if-eqz v0, :cond_1c

    .line 307
    const/high16 v0, 0x20000000

    .line 309
    goto :goto_13

    .line 310
    :cond_1c
    const/high16 v0, 0x10000000

    .line 312
    :goto_13
    or-int/2addr v3, v0

    .line 313
    :cond_1d
    :goto_14
    const v0, 0x12492493

    .line 316
    and-int/2addr v0, v3

    .line 317
    move/from16 v23, v3

    .line 319
    const v3, 0x12492492

    .line 322
    const/4 v4, 0x0

    .line 323
    if-eq v0, v3, :cond_1e

    .line 325
    const/4 v0, 0x1

    .line 326
    goto :goto_15

    .line 327
    :cond_1e
    move v0, v4

    .line 328
    :goto_15
    and-int/lit8 v3, v23, 0x1

    .line 330
    invoke-interface {v2, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 333
    move-result v0

    .line 334
    if-eqz v0, :cond_3a

    .line 336
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 339
    and-int/lit8 v0, v13, 0x1

    .line 341
    const v5, -0x70001

    .line 344
    const v25, -0xe001

    .line 347
    const v26, -0x380001

    .line 350
    const/4 v3, 0x0

    .line 351
    if-eqz v0, :cond_23

    .line 353
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 356
    move-result v0

    .line 357
    if-eqz v0, :cond_1f

    .line 359
    goto :goto_17

    .line 360
    :cond_1f
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 363
    and-int/lit8 v0, v14, 0x8

    .line 365
    if-eqz v0, :cond_20

    .line 367
    and-int v0, v23, v25

    .line 369
    move/from16 v23, v0

    .line 371
    :cond_20
    and-int/lit8 v0, v14, 0x10

    .line 373
    if-eqz v0, :cond_21

    .line 375
    and-int v23, v23, v5

    .line 377
    :cond_21
    and-int/lit8 v0, v14, 0x20

    .line 379
    if-eqz v0, :cond_22

    .line 381
    and-int v23, v23, v26

    .line 383
    :cond_22
    move-wide/from16 v5, p5

    .line 385
    move-wide/from16 v17, p7

    .line 387
    move/from16 v21, p9

    .line 389
    move/from16 v22, p10

    .line 391
    move v0, v15

    .line 392
    move/from16 v8, v23

    .line 394
    :goto_16
    const v11, -0x147d586e

    .line 397
    const/16 v15, 0x4000

    .line 399
    goto/16 :goto_1c

    .line 401
    :cond_23
    :goto_17
    if-eqz v17, :cond_24

    .line 403
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 405
    move-object v7, v0

    .line 406
    :cond_24
    if-eqz v8, :cond_25

    .line 408
    move-object v10, v3

    .line 409
    :cond_25
    if-eqz v11, :cond_26

    .line 411
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 413
    invoke-virtual {v0}, Landroidx/compose/material3/v80;->j()F

    .line 416
    move-result v0

    .line 417
    move v15, v0

    .line 418
    :cond_26
    and-int/lit8 v0, v14, 0x8

    .line 420
    const/4 v8, 0x6

    .line 421
    if-eqz v0, :cond_27

    .line 423
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 425
    invoke-virtual {v0, v2, v8}, Landroidx/compose/material3/v80;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 428
    move-result-object v0

    .line 429
    and-int v9, v23, v25

    .line 431
    move/from16 v23, v9

    .line 433
    move-object v9, v0

    .line 434
    :cond_27
    and-int/lit8 v0, v14, 0x10

    .line 436
    if-eqz v0, :cond_28

    .line 438
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 440
    invoke-virtual {v0, v2, v8}, Landroidx/compose/material3/v80;->i(Landroidx/compose/runtime/h0;I)J

    .line 443
    move-result-wide v27

    .line 444
    and-int v23, v23, v5

    .line 446
    goto :goto_18

    .line 447
    :cond_28
    move-wide/from16 v27, p5

    .line 449
    :goto_18
    and-int/lit8 v0, v14, 0x20

    .line 451
    if-eqz v0, :cond_29

    .line 453
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 455
    invoke-virtual {v0, v2, v8}, Landroidx/compose/material3/v80;->g(Landroidx/compose/runtime/h0;I)J

    .line 458
    move-result-wide v29

    .line 459
    and-int v0, v23, v26

    .line 461
    move/from16 v23, v0

    .line 463
    goto :goto_19

    .line 464
    :cond_29
    move-wide/from16 v29, p7

    .line 466
    :goto_19
    if-eqz v6, :cond_2a

    .line 468
    int-to-float v0, v4

    .line 469
    goto :goto_1a

    .line 470
    :cond_2a
    move/from16 v0, p9

    .line 472
    :goto_1a
    if-eqz v22, :cond_2b

    .line 474
    int-to-float v5, v4

    .line 475
    move/from16 v21, v0

    .line 477
    move/from16 v22, v5

    .line 479
    :goto_1b
    move v0, v15

    .line 480
    move/from16 v8, v23

    .line 482
    move-wide/from16 v5, v27

    .line 484
    move-wide/from16 v17, v29

    .line 486
    goto :goto_16

    .line 487
    :cond_2b
    move/from16 v22, p10

    .line 489
    move/from16 v21, v0

    .line 491
    goto :goto_1b

    .line 492
    :goto_1c
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 495
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 498
    move-result v23

    .line 499
    if-eqz v23, :cond_2c

    .line 501
    const/4 v4, -0x1

    .line 502
    const-string v11, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)"

    .line 504
    const v15, -0x147d586e

    .line 507
    invoke-static {v15, v8, v4, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 510
    :cond_2c
    if-eqz v10, :cond_38

    .line 512
    const v11, -0x668c6667

    .line 515
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->N(I)V

    .line 518
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 521
    move-result-object v11

    .line 522
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 524
    const p1, 0xe000

    .line 527
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 530
    move-result-object v4

    .line 531
    if-ne v11, v4, :cond_2d

    .line 533
    const/4 v4, 0x1

    .line 534
    invoke-static {v3, v4, v3}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 537
    move-result-object v11

    .line 538
    invoke-static {v11}, Landroidx/compose/ui/graphics/v3;->a([F)Landroidx/compose/ui/graphics/v3;

    .line 541
    move-result-object v4

    .line 542
    const/4 v11, 0x2

    .line 543
    invoke-static {v4, v3, v11, v3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 546
    move-result-object v11

    .line 547
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 550
    :cond_2d
    check-cast v11, Landroidx/compose/runtime/e5;

    .line 552
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 555
    move-result-object v3

    .line 556
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 559
    move-result-object v3

    .line 560
    check-cast v3, Landroidx/compose/ui/unit/e;

    .line 562
    invoke-static {}, Landroidx/compose/ui/platform/o1;->H()Landroidx/compose/runtime/g6;

    .line 565
    move-result-object v4

    .line 566
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 569
    move-result-object v4

    .line 570
    check-cast v4, Landroidx/compose/ui/platform/s5;

    .line 572
    invoke-interface {v4}, Landroidx/compose/ui/platform/s5;->c()J

    .line 575
    move-result-wide v25

    .line 576
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 578
    move-object/from16 p5, v3

    .line 580
    and-int/lit8 v3, v8, 0xe

    .line 582
    move-object/from16 p3, v4

    .line 584
    const/4 v4, 0x4

    .line 585
    if-eq v3, v4, :cond_2f

    .line 587
    and-int/lit8 v3, v8, 0x8

    .line 589
    if-eqz v3, :cond_2e

    .line 591
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 594
    move-result v3

    .line 595
    if-eqz v3, :cond_2e

    .line 597
    goto :goto_1d

    .line 598
    :cond_2e
    const/4 v4, 0x0

    .line 599
    goto :goto_1e

    .line 600
    :cond_2f
    :goto_1d
    const/4 v4, 0x1

    .line 601
    :goto_1e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 604
    move-result-object v3

    .line 605
    if-nez v4, :cond_30

    .line 607
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 610
    move-result-object v4

    .line 611
    if-ne v3, v4, :cond_31

    .line 613
    :cond_30
    new-instance v3, Landroidx/compose/material3/w80;

    .line 615
    invoke-direct {v3, v1}, Landroidx/compose/material3/w80;-><init>(Landroidx/compose/material3/l90;)V

    .line 618
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 621
    :cond_31
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 623
    invoke-interface {v1}, Landroidx/compose/material3/l90;->a()Landroidx/compose/ui/window/v;

    .line 626
    move-result-object v4

    .line 627
    move-object/from16 p8, v3

    .line 629
    move-object/from16 p9, v4

    .line 631
    move-object/from16 p4, v11

    .line 633
    move-wide/from16 p6, v25

    .line 635
    invoke-static/range {p3 .. p9}, Landroidx/compose/material3/i90;->P(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/e;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/v;)Landroidx/compose/ui/g0;

    .line 638
    move-result-object v3

    .line 639
    invoke-interface {v3, v7}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 642
    move-result-object v3

    .line 643
    and-int v4, v8, p1

    .line 645
    xor-int/lit16 v4, v4, 0x6000

    .line 647
    const/16 v1, 0x4000

    .line 649
    if-le v4, v1, :cond_32

    .line 651
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 654
    move-result v4

    .line 655
    if-nez v4, :cond_33

    .line 657
    :cond_32
    and-int/lit16 v4, v8, 0x6000

    .line 659
    if-ne v4, v1, :cond_34

    .line 661
    :cond_33
    const/4 v4, 0x1

    .line 662
    goto :goto_1f

    .line 663
    :cond_34
    const/4 v4, 0x0

    .line 664
    :goto_1f
    and-int/lit16 v1, v8, 0x380

    .line 666
    move-object/from16 p2, v3

    .line 668
    const/16 v3, 0x100

    .line 670
    if-ne v1, v3, :cond_35

    .line 672
    const/16 v23, 0x1

    .line 674
    goto :goto_20

    .line 675
    :cond_35
    const/16 v23, 0x0

    .line 677
    :goto_20
    or-int v1, v4, v23

    .line 679
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 682
    move-result-object v3

    .line 683
    if-nez v1, :cond_36

    .line 685
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 688
    move-result-object v1

    .line 689
    if-ne v3, v1, :cond_37

    .line 691
    :cond_36
    new-instance v3, Landroidx/compose/material3/u80;

    .line 693
    invoke-direct {v3, v11, v9, v10}, Landroidx/compose/material3/u80;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V

    .line 696
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 699
    :cond_37
    check-cast v3, Landroidx/compose/material3/u80;

    .line 701
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 704
    move-object/from16 v15, p2

    .line 706
    move-object/from16 v16, v3

    .line 708
    goto :goto_21

    .line 709
    :cond_38
    const p1, 0xe000

    .line 712
    const v1, -0x66828db7

    .line 715
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 718
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 721
    move-object v15, v7

    .line 722
    move-object/from16 v16, v9

    .line 724
    :goto_21
    new-instance v1, Landroidx/compose/material3/i90$a;

    .line 726
    invoke-direct {v1, v0, v5, v6, v12}, Landroidx/compose/material3/i90$a;-><init>(FJLkotlin/jvm/functions/Function2;)V

    .line 729
    const/16 v3, 0x36

    .line 731
    const v4, -0x5dd15193

    .line 734
    const/4 v11, 0x1

    .line 735
    invoke-static {v4, v11, v1, v2, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 738
    move-result-object v24

    .line 739
    shr-int/lit8 v1, v8, 0xc

    .line 741
    and-int/lit16 v1, v1, 0x380

    .line 743
    or-int v1, v1, v20

    .line 745
    shr-int/lit8 v3, v8, 0x9

    .line 747
    and-int v4, v3, p1

    .line 749
    or-int/2addr v1, v4

    .line 750
    const/high16 v4, 0x70000

    .line 752
    and-int/2addr v3, v4

    .line 753
    or-int v26, v1, v3

    .line 755
    const-wide/16 v19, 0x0

    .line 757
    const/16 v23, 0x0

    .line 759
    const/16 v27, 0x48

    .line 761
    move-object/from16 v25, v2

    .line 763
    invoke-static/range {v15 .. v27}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 766
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 769
    move-result v1

    .line 770
    if-eqz v1, :cond_39

    .line 772
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 775
    :cond_39
    move v4, v0

    .line 776
    move-object v2, v7

    .line 777
    move-object v3, v10

    .line 778
    move/from16 v10, v21

    .line 780
    move/from16 v11, v22

    .line 782
    move-wide v6, v5

    .line 783
    move-object v5, v9

    .line 784
    move-wide/from16 v8, v17

    .line 786
    goto :goto_22

    .line 787
    :cond_3a
    move-object/from16 v25, v2

    .line 789
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->E()V

    .line 792
    move/from16 v11, p10

    .line 794
    move-object v2, v7

    .line 795
    move-object v5, v9

    .line 796
    move-object v3, v10

    .line 797
    move v4, v15

    .line 798
    move-wide/from16 v6, p5

    .line 800
    move-wide/from16 v8, p7

    .line 802
    move/from16 v10, p9

    .line 804
    :goto_22
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 807
    move-result-object v15

    .line 808
    if-eqz v15, :cond_3b

    .line 810
    new-instance v0, Landroidx/compose/material3/z80;

    .line 812
    move-object/from16 v1, p0

    .line 814
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/z80;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V

    .line 817
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 819
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 822
    :cond_3b
    return-void
.end method

.method public static final n(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v15, p14

    .line 5
    move/from16 v1, p15

    .line 7
    const v2, -0x70217604

    .line 10
    move-object/from16 v3, p13

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v4, v1, 0x1

    .line 51
    if-eqz v4, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v5, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v5, v15, 0x30

    .line 60
    if-nez v5, :cond_4

    .line 62
    move-object/from16 v5, p1

    .line 64
    invoke-interface {v12, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_6

    .line 70
    const/16 v6, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v6, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v6

    .line 76
    :goto_4
    and-int/lit16 v6, v15, 0x180

    .line 78
    if-nez v6, :cond_9

    .line 80
    and-int/lit8 v6, v1, 0x2

    .line 82
    if-nez v6, :cond_7

    .line 84
    move-wide/from16 v6, p2

    .line 86
    invoke-interface {v12, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_8

    .line 92
    const/16 v8, 0x100

    .line 94
    goto :goto_5

    .line 95
    :cond_7
    move-wide/from16 v6, p2

    .line 97
    :cond_8
    const/16 v8, 0x80

    .line 99
    :goto_5
    or-int/2addr v3, v8

    .line 100
    goto :goto_6

    .line 101
    :cond_9
    move-wide/from16 v6, p2

    .line 103
    :goto_6
    and-int/lit8 v8, v1, 0x4

    .line 105
    if-eqz v8, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move/from16 v9, p4

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v9, v15, 0xc00

    .line 114
    if-nez v9, :cond_a

    .line 116
    move/from16 v9, p4

    .line 118
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 121
    move-result v10

    .line 122
    if-eqz v10, :cond_c

    .line 124
    const/16 v10, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v10, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v10

    .line 130
    :goto_8
    and-int/lit16 v10, v15, 0x6000

    .line 132
    if-nez v10, :cond_f

    .line 134
    and-int/lit8 v10, v1, 0x8

    .line 136
    if-nez v10, :cond_d

    .line 138
    move-object/from16 v10, p5

    .line 140
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_e

    .line 146
    const/16 v11, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move-object/from16 v10, p5

    .line 151
    :cond_e
    const/16 v11, 0x2000

    .line 153
    :goto_9
    or-int/2addr v3, v11

    .line 154
    goto :goto_a

    .line 155
    :cond_f
    move-object/from16 v10, p5

    .line 157
    :goto_a
    const/high16 v11, 0x30000

    .line 159
    and-int/2addr v11, v15

    .line 160
    if-nez v11, :cond_11

    .line 162
    and-int/lit8 v11, v1, 0x10

    .line 164
    move-wide/from16 v13, p6

    .line 166
    if-nez v11, :cond_10

    .line 168
    invoke-interface {v12, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_10

    .line 174
    const/high16 v11, 0x20000

    .line 176
    goto :goto_b

    .line 177
    :cond_10
    const/high16 v11, 0x10000

    .line 179
    :goto_b
    or-int/2addr v3, v11

    .line 180
    goto :goto_c

    .line 181
    :cond_11
    move-wide/from16 v13, p6

    .line 183
    :goto_c
    const/high16 v11, 0x180000

    .line 185
    and-int/2addr v11, v15

    .line 186
    if-nez v11, :cond_13

    .line 188
    and-int/lit8 v11, v1, 0x20

    .line 190
    move/from16 p13, v3

    .line 192
    move-wide/from16 v2, p8

    .line 194
    if-nez v11, :cond_12

    .line 196
    invoke-interface {v12, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 199
    move-result v16

    .line 200
    if-eqz v16, :cond_12

    .line 202
    const/high16 v16, 0x100000

    .line 204
    goto :goto_d

    .line 205
    :cond_12
    const/high16 v16, 0x80000

    .line 207
    :goto_d
    or-int v16, p13, v16

    .line 209
    goto :goto_e

    .line 210
    :cond_13
    move/from16 p13, v3

    .line 212
    move-wide/from16 v2, p8

    .line 214
    move/from16 v16, p13

    .line 216
    :goto_e
    and-int/lit8 v17, v1, 0x40

    .line 218
    const/high16 v18, 0xc00000

    .line 220
    if-eqz v17, :cond_14

    .line 222
    or-int v16, v16, v18

    .line 224
    move/from16 v11, p10

    .line 226
    goto :goto_10

    .line 227
    :cond_14
    and-int v18, v15, v18

    .line 229
    move/from16 v11, p10

    .line 231
    if-nez v18, :cond_16

    .line 233
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 236
    move-result v18

    .line 237
    if-eqz v18, :cond_15

    .line 239
    const/high16 v18, 0x800000

    .line 241
    goto :goto_f

    .line 242
    :cond_15
    const/high16 v18, 0x400000

    .line 244
    :goto_f
    or-int v16, v16, v18

    .line 246
    :cond_16
    :goto_10
    and-int/lit16 v0, v1, 0x80

    .line 248
    const/high16 v18, 0x6000000

    .line 250
    if-eqz v0, :cond_18

    .line 252
    or-int v16, v16, v18

    .line 254
    :cond_17
    move/from16 v18, v0

    .line 256
    move/from16 v0, p11

    .line 258
    goto :goto_12

    .line 259
    :cond_18
    and-int v18, v15, v18

    .line 261
    if-nez v18, :cond_17

    .line 263
    move/from16 v18, v0

    .line 265
    move/from16 v0, p11

    .line 267
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 270
    move-result v19

    .line 271
    if-eqz v19, :cond_19

    .line 273
    const/high16 v19, 0x4000000

    .line 275
    goto :goto_11

    .line 276
    :cond_19
    const/high16 v19, 0x2000000

    .line 278
    :goto_11
    or-int v16, v16, v19

    .line 280
    :goto_12
    and-int/lit16 v0, v1, 0x100

    .line 282
    const/high16 v19, 0x30000000

    .line 284
    if-eqz v0, :cond_1a

    .line 286
    :goto_13
    or-int v16, v16, v19

    .line 288
    :goto_14
    move/from16 v0, v16

    .line 290
    goto :goto_15

    .line 291
    :cond_1a
    and-int v0, v15, v19

    .line 293
    if-nez v0, :cond_1c

    .line 295
    move-object/from16 v0, p12

    .line 297
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 300
    move-result v19

    .line 301
    if-eqz v19, :cond_1b

    .line 303
    const/high16 v19, 0x20000000

    .line 305
    goto :goto_13

    .line 306
    :cond_1b
    const/high16 v19, 0x10000000

    .line 308
    goto :goto_13

    .line 309
    :cond_1c
    move-object/from16 v0, p12

    .line 311
    goto :goto_14

    .line 312
    :goto_15
    const v16, 0x12492493

    .line 315
    and-int v1, v0, v16

    .line 317
    const v2, 0x12492492

    .line 320
    const/4 v3, 0x0

    .line 321
    if-eq v1, v2, :cond_1d

    .line 323
    const/4 v1, 0x1

    .line 324
    goto :goto_16

    .line 325
    :cond_1d
    move v1, v3

    .line 326
    :goto_16
    and-int/lit8 v2, v0, 0x1

    .line 328
    invoke-interface {v12, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 331
    move-result v1

    .line 332
    if-eqz v1, :cond_2e

    .line 334
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u0()V

    .line 337
    and-int/lit8 v1, v15, 0x1

    .line 339
    const v2, -0x380001

    .line 342
    const v16, -0x70001

    .line 345
    const v19, -0xe001

    .line 348
    if-eqz v1, :cond_23

    .line 350
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->H()Z

    .line 353
    move-result v1

    .line 354
    if-eqz v1, :cond_1e

    .line 356
    goto :goto_18

    .line 357
    :cond_1e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 360
    and-int/lit8 v1, p15, 0x2

    .line 362
    if-eqz v1, :cond_1f

    .line 364
    and-int/lit16 v0, v0, -0x381

    .line 366
    :cond_1f
    and-int/lit8 v1, p15, 0x8

    .line 368
    if-eqz v1, :cond_20

    .line 370
    and-int v0, v0, v19

    .line 372
    :cond_20
    and-int/lit8 v1, p15, 0x10

    .line 374
    if-eqz v1, :cond_21

    .line 376
    and-int v0, v0, v16

    .line 378
    :cond_21
    and-int/lit8 v1, p15, 0x20

    .line 380
    if-eqz v1, :cond_22

    .line 382
    and-int/2addr v0, v2

    .line 383
    :cond_22
    move-object v1, v5

    .line 384
    move-wide v2, v6

    .line 385
    move v6, v9

    .line 386
    move-object v4, v10

    .line 387
    move-wide v9, v13

    .line 388
    move-wide/from16 v7, p8

    .line 390
    :goto_17
    move v5, v0

    .line 391
    move/from16 v0, p11

    .line 393
    goto/16 :goto_20

    .line 395
    :cond_23
    :goto_18
    if-eqz v4, :cond_24

    .line 397
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 399
    goto :goto_19

    .line 400
    :cond_24
    move-object v1, v5

    .line 401
    :goto_19
    and-int/lit8 v4, p15, 0x2

    .line 403
    if-eqz v4, :cond_25

    .line 405
    sget-object v4, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 407
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 410
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 413
    move-result-wide v4

    .line 414
    and-int/lit16 v0, v0, -0x381

    .line 416
    goto :goto_1a

    .line 417
    :cond_25
    move-wide v4, v6

    .line 418
    :goto_1a
    if-eqz v8, :cond_26

    .line 420
    sget-object v6, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 422
    invoke-virtual {v6}, Landroidx/compose/material3/v80;->j()F

    .line 425
    move-result v6

    .line 426
    goto :goto_1b

    .line 427
    :cond_26
    move v6, v9

    .line 428
    :goto_1b
    and-int/lit8 v7, p15, 0x8

    .line 430
    const/4 v8, 0x6

    .line 431
    if-eqz v7, :cond_27

    .line 433
    sget-object v7, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 435
    invoke-virtual {v7, v12, v8}, Landroidx/compose/material3/v80;->h(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 438
    move-result-object v7

    .line 439
    and-int v0, v0, v19

    .line 441
    goto :goto_1c

    .line 442
    :cond_27
    move-object v7, v10

    .line 443
    :goto_1c
    and-int/lit8 v9, p15, 0x10

    .line 445
    if-eqz v9, :cond_28

    .line 447
    sget-object v9, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 449
    invoke-virtual {v9, v12, v8}, Landroidx/compose/material3/v80;->i(Landroidx/compose/runtime/h0;I)J

    .line 452
    move-result-wide v9

    .line 453
    and-int v0, v0, v16

    .line 455
    goto :goto_1d

    .line 456
    :cond_28
    move-wide v9, v13

    .line 457
    :goto_1d
    and-int/lit8 v13, p15, 0x20

    .line 459
    if-eqz v13, :cond_29

    .line 461
    sget-object v13, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 463
    invoke-virtual {v13, v12, v8}, Landroidx/compose/material3/v80;->g(Landroidx/compose/runtime/h0;I)J

    .line 466
    move-result-wide v13

    .line 467
    and-int/2addr v0, v2

    .line 468
    goto :goto_1e

    .line 469
    :cond_29
    move-wide/from16 v13, p8

    .line 471
    :goto_1e
    if-eqz v17, :cond_2a

    .line 473
    int-to-float v2, v3

    .line 474
    goto :goto_1f

    .line 475
    :cond_2a
    move v2, v11

    .line 476
    :goto_1f
    if-eqz v18, :cond_2b

    .line 478
    int-to-float v3, v3

    .line 479
    move v11, v2

    .line 480
    move-wide/from16 v20, v4

    .line 482
    move v5, v0

    .line 483
    move v0, v3

    .line 484
    move-wide/from16 v2, v20

    .line 486
    move-object v4, v7

    .line 487
    move-wide v7, v13

    .line 488
    goto :goto_20

    .line 489
    :cond_2b
    move v11, v2

    .line 490
    move-wide v2, v4

    .line 491
    move-object v4, v7

    .line 492
    move-wide v7, v13

    .line 493
    goto :goto_17

    .line 494
    :goto_20
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->i0()V

    .line 497
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 500
    move-result v13

    .line 501
    if-eqz v13, :cond_2c

    .line 503
    const/4 v13, -0x1

    .line 504
    const-string v14, "androidx.compose.material3.PlainTooltip (Tooltip.kt:389)"

    .line 506
    move/from16 p1, v0

    .line 508
    const v0, -0x70217604

    .line 511
    invoke-static {v0, v5, v13, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 514
    goto :goto_21

    .line 515
    :cond_2c
    move/from16 p1, v0

    .line 517
    :goto_21
    sget-object v0, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 519
    invoke-virtual {v0, v2, v3}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 522
    move-result-object v0

    .line 523
    const v13, 0x7ffffc7e

    .line 526
    and-int/2addr v13, v5

    .line 527
    const/4 v14, 0x0

    .line 528
    move-wide/from16 v16, v2

    .line 530
    move v3, v6

    .line 531
    move-wide v5, v9

    .line 532
    move v9, v11

    .line 533
    move/from16 v10, p1

    .line 535
    move-object/from16 v11, p12

    .line 537
    move-object v2, v0

    .line 538
    move-object/from16 v0, p0

    .line 540
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 543
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 546
    move-result v0

    .line 547
    if-eqz v0, :cond_2d

    .line 549
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 552
    :cond_2d
    move-object v2, v1

    .line 553
    move v11, v9

    .line 554
    move-object v0, v12

    .line 555
    move v12, v10

    .line 556
    move-wide v9, v7

    .line 557
    move-wide v7, v5

    .line 558
    move v5, v3

    .line 559
    move-object v6, v4

    .line 560
    move-wide/from16 v3, v16

    .line 562
    goto :goto_22

    .line 563
    :cond_2e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 566
    move-object v2, v5

    .line 567
    move-wide v3, v6

    .line 568
    move v5, v9

    .line 569
    move-object v6, v10

    .line 570
    move-object v0, v12

    .line 571
    move-wide v7, v13

    .line 572
    move-wide/from16 v9, p8

    .line 574
    move/from16 v12, p11

    .line 576
    :goto_22
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 579
    move-result-object v16

    .line 580
    if-eqz v16, :cond_2f

    .line 582
    new-instance v0, Landroidx/compose/material3/f90;

    .line 584
    move-object/from16 v1, p0

    .line 586
    move-object/from16 v13, p12

    .line 588
    move v14, v15

    .line 589
    move/from16 v15, p15

    .line 591
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/f90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V

    .line 594
    move-object/from16 v1, v16

    .line 596
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 598
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 601
    :cond_2f
    return-void
.end method

.method private static final o(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    move-object/from16 v1, p0

    .line 9
    move-object/from16 v2, p1

    .line 11
    move-object/from16 v3, p2

    .line 13
    move/from16 v4, p3

    .line 15
    move-object/from16 v5, p4

    .line 17
    move-wide/from16 v6, p5

    .line 19
    move-wide/from16 v8, p7

    .line 21
    move/from16 v10, p9

    .line 23
    move/from16 v11, p10

    .line 25
    move-object/from16 v12, p11

    .line 27
    move/from16 v15, p13

    .line 29
    move-object/from16 v13, p14

    .line 31
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/i90;->m(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object v0
.end method

.method private static final p(Landroidx/compose/material3/l90;Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/material3/l90;->c(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final q(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p13, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v15

    .line 7
    move-object/from16 v1, p0

    .line 9
    move-object/from16 v2, p1

    .line 11
    move-wide/from16 v3, p2

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move-wide/from16 v7, p6

    .line 19
    move-wide/from16 v9, p8

    .line 21
    move/from16 v11, p10

    .line 23
    move/from16 v12, p11

    .line 25
    move-object/from16 v13, p12

    .line 27
    move/from16 v16, p14

    .line 29
    move-object/from16 v14, p15

    .line 31
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/i90;->n(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 34
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object v0
.end method

.method public static final r(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 35
    .param p0    # Landroidx/compose/material3/l90;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/material3/dt;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/l90;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/j5;",
            "F",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/material3/dt;",
            "FF",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v11, p10

    .line 5
    move/from16 v12, p12

    .line 7
    move/from16 v14, p14

    .line 9
    const v0, 0xe1582e1

    .line 12
    move-object/from16 v2, p11

    .line 14
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v2

    .line 18
    const/high16 v3, -0x80000000

    .line 20
    and-int/2addr v3, v14

    .line 21
    if-eqz v3, :cond_0

    .line 23
    or-int/lit8 v3, v12, 0x6

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    and-int/lit8 v3, v12, 0x6

    .line 28
    if-nez v3, :cond_3

    .line 30
    and-int/lit8 v3, v12, 0x8

    .line 32
    if-nez v3, :cond_1

    .line 34
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 37
    move-result v3

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 42
    move-result v3

    .line 43
    :goto_0
    if-eqz v3, :cond_2

    .line 45
    const/4 v3, 0x4

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    const/4 v3, 0x2

    .line 48
    :goto_1
    or-int/2addr v3, v12

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    move v3, v12

    .line 51
    :goto_2
    and-int/lit8 v6, v14, 0x1

    .line 53
    if-eqz v6, :cond_5

    .line 55
    or-int/lit8 v3, v3, 0x30

    .line 57
    :cond_4
    move-object/from16 v7, p1

    .line 59
    goto :goto_4

    .line 60
    :cond_5
    and-int/lit8 v7, v12, 0x30

    .line 62
    if-nez v7, :cond_4

    .line 64
    move-object/from16 v7, p1

    .line 66
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_6

    .line 72
    const/16 v8, 0x20

    .line 74
    goto :goto_3

    .line 75
    :cond_6
    const/16 v8, 0x10

    .line 77
    :goto_3
    or-int/2addr v3, v8

    .line 78
    :goto_4
    and-int/lit8 v8, v14, 0x2

    .line 80
    if-eqz v8, :cond_8

    .line 82
    or-int/lit16 v3, v3, 0x180

    .line 84
    :cond_7
    move-object/from16 v9, p2

    .line 86
    goto :goto_6

    .line 87
    :cond_8
    and-int/lit16 v9, v12, 0x180

    .line 89
    if-nez v9, :cond_7

    .line 91
    move-object/from16 v9, p2

    .line 93
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 96
    move-result v10

    .line 97
    if-eqz v10, :cond_9

    .line 99
    const/16 v10, 0x100

    .line 101
    goto :goto_5

    .line 102
    :cond_9
    const/16 v10, 0x80

    .line 104
    :goto_5
    or-int/2addr v3, v10

    .line 105
    :goto_6
    and-int/lit8 v10, v14, 0x4

    .line 107
    if-eqz v10, :cond_b

    .line 109
    or-int/lit16 v3, v3, 0xc00

    .line 111
    :cond_a
    move-object/from16 v13, p3

    .line 113
    goto :goto_8

    .line 114
    :cond_b
    and-int/lit16 v13, v12, 0xc00

    .line 116
    if-nez v13, :cond_a

    .line 118
    move-object/from16 v13, p3

    .line 120
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 123
    move-result v15

    .line 124
    if-eqz v15, :cond_c

    .line 126
    const/16 v15, 0x800

    .line 128
    goto :goto_7

    .line 129
    :cond_c
    const/16 v15, 0x400

    .line 131
    :goto_7
    or-int/2addr v3, v15

    .line 132
    :goto_8
    and-int/lit8 v15, v14, 0x8

    .line 134
    if-eqz v15, :cond_e

    .line 136
    or-int/lit16 v3, v3, 0x6000

    .line 138
    :cond_d
    move-object/from16 v4, p4

    .line 140
    goto :goto_a

    .line 141
    :cond_e
    and-int/lit16 v4, v12, 0x6000

    .line 143
    if-nez v4, :cond_d

    .line 145
    move-object/from16 v4, p4

    .line 147
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 150
    move-result v17

    .line 151
    if-eqz v17, :cond_f

    .line 153
    const/16 v17, 0x4000

    .line 155
    goto :goto_9

    .line 156
    :cond_f
    const/16 v17, 0x2000

    .line 158
    :goto_9
    or-int v3, v3, v17

    .line 160
    :goto_a
    and-int/lit8 v17, v14, 0x10

    .line 162
    const/high16 v18, 0x30000

    .line 164
    if-eqz v17, :cond_10

    .line 166
    or-int v3, v3, v18

    .line 168
    move/from16 v0, p5

    .line 170
    goto :goto_c

    .line 171
    :cond_10
    and-int v18, v12, v18

    .line 173
    move/from16 v0, p5

    .line 175
    if-nez v18, :cond_12

    .line 177
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 180
    move-result v19

    .line 181
    if-eqz v19, :cond_11

    .line 183
    const/high16 v19, 0x20000

    .line 185
    goto :goto_b

    .line 186
    :cond_11
    const/high16 v19, 0x10000

    .line 188
    :goto_b
    or-int v3, v3, v19

    .line 190
    :cond_12
    :goto_c
    const/high16 v19, 0x180000

    .line 192
    and-int v20, v12, v19

    .line 194
    if-nez v20, :cond_14

    .line 196
    and-int/lit8 v20, v14, 0x20

    .line 198
    move-object/from16 v5, p6

    .line 200
    if-nez v20, :cond_13

    .line 202
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 205
    move-result v22

    .line 206
    if-eqz v22, :cond_13

    .line 208
    const/high16 v22, 0x100000

    .line 210
    goto :goto_d

    .line 211
    :cond_13
    const/high16 v22, 0x80000

    .line 213
    :goto_d
    or-int v3, v3, v22

    .line 215
    goto :goto_e

    .line 216
    :cond_14
    move-object/from16 v5, p6

    .line 218
    :goto_e
    const/high16 v22, 0xc00000

    .line 220
    and-int v23, v12, v22

    .line 222
    if-nez v23, :cond_16

    .line 224
    and-int/lit8 v23, v14, 0x40

    .line 226
    move-object/from16 v0, p7

    .line 228
    if-nez v23, :cond_15

    .line 230
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 233
    move-result v23

    .line 234
    if-eqz v23, :cond_15

    .line 236
    const/high16 v23, 0x800000

    .line 238
    goto :goto_f

    .line 239
    :cond_15
    const/high16 v23, 0x400000

    .line 241
    :goto_f
    or-int v3, v3, v23

    .line 243
    goto :goto_10

    .line 244
    :cond_16
    move-object/from16 v0, p7

    .line 246
    :goto_10
    and-int/lit16 v0, v14, 0x80

    .line 248
    const/high16 v23, 0x6000000

    .line 250
    if-eqz v0, :cond_18

    .line 252
    or-int v3, v3, v23

    .line 254
    :cond_17
    move/from16 v23, v0

    .line 256
    move/from16 v0, p8

    .line 258
    goto :goto_12

    .line 259
    :cond_18
    and-int v23, v12, v23

    .line 261
    if-nez v23, :cond_17

    .line 263
    move/from16 v23, v0

    .line 265
    move/from16 v0, p8

    .line 267
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 270
    move-result v24

    .line 271
    if-eqz v24, :cond_19

    .line 273
    const/high16 v24, 0x4000000

    .line 275
    goto :goto_11

    .line 276
    :cond_19
    const/high16 v24, 0x2000000

    .line 278
    :goto_11
    or-int v3, v3, v24

    .line 280
    :goto_12
    and-int/lit16 v0, v14, 0x100

    .line 282
    const/high16 v24, 0x30000000

    .line 284
    if-eqz v0, :cond_1b

    .line 286
    or-int v3, v3, v24

    .line 288
    :cond_1a
    move/from16 v24, v0

    .line 290
    move/from16 v0, p9

    .line 292
    goto :goto_14

    .line 293
    :cond_1b
    and-int v24, v12, v24

    .line 295
    if-nez v24, :cond_1a

    .line 297
    move/from16 v24, v0

    .line 299
    move/from16 v0, p9

    .line 301
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 304
    move-result v25

    .line 305
    if-eqz v25, :cond_1c

    .line 307
    const/high16 v25, 0x20000000

    .line 309
    goto :goto_13

    .line 310
    :cond_1c
    const/high16 v25, 0x10000000

    .line 312
    :goto_13
    or-int v3, v3, v25

    .line 314
    :goto_14
    and-int/lit16 v0, v14, 0x200

    .line 316
    if-eqz v0, :cond_1d

    .line 318
    or-int/lit8 v0, p13, 0x6

    .line 320
    goto :goto_16

    .line 321
    :cond_1d
    and-int/lit8 v0, p13, 0x6

    .line 323
    if-nez v0, :cond_1f

    .line 325
    invoke-interface {v2, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 328
    move-result v0

    .line 329
    if-eqz v0, :cond_1e

    .line 331
    const/4 v0, 0x4

    .line 332
    goto :goto_15

    .line 333
    :cond_1e
    const/4 v0, 0x2

    .line 334
    :goto_15
    or-int v0, p13, v0

    .line 336
    goto :goto_16

    .line 337
    :cond_1f
    move/from16 v0, p13

    .line 339
    :goto_16
    const v25, 0x12492493

    .line 342
    move/from16 v26, v3

    .line 344
    and-int v3, v26, v25

    .line 346
    const v4, 0x12492492

    .line 349
    const/16 v27, 0x0

    .line 351
    if-ne v3, v4, :cond_21

    .line 353
    and-int/lit8 v3, v0, 0x3

    .line 355
    const/4 v4, 0x2

    .line 356
    if-eq v3, v4, :cond_20

    .line 358
    goto :goto_17

    .line 359
    :cond_20
    move/from16 v3, v27

    .line 361
    goto :goto_18

    .line 362
    :cond_21
    :goto_17
    const/4 v3, 0x1

    .line 363
    :goto_18
    and-int/lit8 v4, v26, 0x1

    .line 365
    invoke-interface {v2, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 368
    move-result v3

    .line 369
    if-eqz v3, :cond_3d

    .line 371
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 374
    and-int/lit8 v3, v12, 0x1

    .line 376
    const v28, -0x380001

    .line 379
    const v29, -0x1c00001

    .line 382
    if-eqz v3, :cond_25

    .line 384
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 387
    move-result v3

    .line 388
    if-eqz v3, :cond_22

    .line 390
    goto :goto_1b

    .line 391
    :cond_22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 394
    and-int/lit8 v3, v14, 0x20

    .line 396
    if-eqz v3, :cond_23

    .line 398
    and-int v3, v26, v28

    .line 400
    goto :goto_19

    .line 401
    :cond_23
    move/from16 v3, v26

    .line 403
    :goto_19
    and-int/lit8 v6, v14, 0x40

    .line 405
    if-eqz v6, :cond_24

    .line 407
    and-int v3, v3, v29

    .line 409
    :cond_24
    move-object/from16 v6, p4

    .line 411
    move-object/from16 v10, p7

    .line 413
    move/from16 v21, p8

    .line 415
    move v8, v3

    .line 416
    move-object v3, v7

    .line 417
    move/from16 v17, v22

    .line 419
    const/4 v15, 0x2

    .line 420
    move/from16 v7, p5

    .line 422
    :goto_1a
    move/from16 v22, p9

    .line 424
    goto/16 :goto_22

    .line 426
    :cond_25
    :goto_1b
    if-eqz v6, :cond_26

    .line 428
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 430
    goto :goto_1c

    .line 431
    :cond_26
    move-object v3, v7

    .line 432
    :goto_1c
    if-eqz v8, :cond_27

    .line 434
    const/4 v9, 0x0

    .line 435
    :cond_27
    if-eqz v10, :cond_28

    .line 437
    const/4 v13, 0x0

    .line 438
    :cond_28
    if-eqz v15, :cond_29

    .line 440
    const/4 v6, 0x0

    .line 441
    goto :goto_1d

    .line 442
    :cond_29
    move-object/from16 v6, p4

    .line 444
    :goto_1d
    if-eqz v17, :cond_2a

    .line 446
    sget-object v7, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 448
    invoke-virtual {v7}, Landroidx/compose/material3/v80;->l()F

    .line 451
    move-result v7

    .line 452
    goto :goto_1e

    .line 453
    :cond_2a
    move/from16 v7, p5

    .line 455
    :goto_1e
    and-int/lit8 v8, v14, 0x20

    .line 457
    const/4 v10, 0x6

    .line 458
    if-eqz v8, :cond_2b

    .line 460
    sget-object v5, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 462
    invoke-virtual {v5, v2, v10}, Landroidx/compose/material3/v80;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 465
    move-result-object v5

    .line 466
    and-int v8, v26, v28

    .line 468
    goto :goto_1f

    .line 469
    :cond_2b
    move/from16 v8, v26

    .line 471
    :goto_1f
    and-int/lit8 v15, v14, 0x40

    .line 473
    if-eqz v15, :cond_2c

    .line 475
    sget-object v15, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 477
    invoke-virtual {v15, v2, v10}, Landroidx/compose/material3/v80;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;

    .line 480
    move-result-object v10

    .line 481
    and-int v8, v8, v29

    .line 483
    goto :goto_20

    .line 484
    :cond_2c
    move-object/from16 v10, p7

    .line 486
    :goto_20
    if-eqz v23, :cond_2d

    .line 488
    sget-object v15, Lc0/e0;->a:Lc0/e0;

    .line 490
    invoke-virtual {v15}, Lc0/e0;->a()F

    .line 493
    move-result v15

    .line 494
    goto :goto_21

    .line 495
    :cond_2d
    move/from16 v15, p8

    .line 497
    :goto_21
    if-eqz v24, :cond_2e

    .line 499
    sget-object v17, Lc0/e2;->a:Lc0/e2;

    .line 501
    invoke-virtual/range {v17 .. v17}, Lc0/e2;->g()F

    .line 504
    move-result v17

    .line 505
    move/from16 v21, v22

    .line 507
    move/from16 v22, v17

    .line 509
    move/from16 v17, v21

    .line 511
    move/from16 v21, v15

    .line 513
    const/4 v15, 0x2

    .line 514
    goto :goto_22

    .line 515
    :cond_2e
    move/from16 v21, v15

    .line 517
    move/from16 v17, v22

    .line 519
    const/4 v15, 0x2

    .line 520
    goto :goto_1a

    .line 521
    :goto_22
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 524
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 527
    move-result v23

    .line 528
    if-eqz v23, :cond_2f

    .line 530
    const-string v15, "androidx.compose.material3.RichTooltip (Tooltip.kt:542)"

    .line 532
    const v4, 0xe1582e1

    .line 535
    invoke-static {v4, v8, v0, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 538
    :cond_2f
    if-eqz v6, :cond_3b

    .line 540
    const v4, -0x6ac4016

    .line 543
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 546
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 549
    move-result-object v4

    .line 550
    sget-object v15, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 552
    const p8, 0xe000

    .line 555
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 558
    move-result-object v0

    .line 559
    if-ne v4, v0, :cond_30

    .line 561
    const/4 v0, 0x1

    .line 562
    const/4 v4, 0x0

    .line 563
    invoke-static {v4, v0, v4}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 566
    move-result-object v18

    .line 567
    invoke-static/range {v18 .. v18}, Landroidx/compose/ui/graphics/v3;->a([F)Landroidx/compose/ui/graphics/v3;

    .line 570
    move-result-object v0

    .line 571
    move/from16 p4, v7

    .line 573
    const/4 v7, 0x2

    .line 574
    invoke-static {v0, v4, v7, v4}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 577
    move-result-object v4

    .line 578
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 581
    goto :goto_23

    .line 582
    :cond_30
    move-object/from16 p2, v4

    .line 584
    move/from16 p4, v7

    .line 586
    :goto_23
    move-object/from16 v29, v4

    .line 588
    check-cast v29, Landroidx/compose/runtime/e5;

    .line 590
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 593
    move-result-object v0

    .line 594
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 597
    move-result-object v0

    .line 598
    move-object/from16 v30, v0

    .line 600
    check-cast v30, Landroidx/compose/ui/unit/e;

    .line 602
    invoke-static {}, Landroidx/compose/ui/platform/o1;->H()Landroidx/compose/runtime/g6;

    .line 605
    move-result-object v0

    .line 606
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 609
    move-result-object v0

    .line 610
    check-cast v0, Landroidx/compose/ui/platform/s5;

    .line 612
    invoke-interface {v0}, Landroidx/compose/ui/platform/s5;->c()J

    .line 615
    move-result-wide v31

    .line 616
    sget-object v28, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 618
    and-int/lit8 v0, v8, 0xe

    .line 620
    const/4 v4, 0x4

    .line 621
    if-eq v0, v4, :cond_32

    .line 623
    and-int/lit8 v0, v8, 0x8

    .line 625
    if-eqz v0, :cond_31

    .line 627
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 630
    move-result v0

    .line 631
    if-eqz v0, :cond_31

    .line 633
    goto :goto_24

    .line 634
    :cond_31
    move/from16 v0, v27

    .line 636
    goto :goto_25

    .line 637
    :cond_32
    :goto_24
    const/4 v0, 0x1

    .line 638
    :goto_25
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 641
    move-result-object v4

    .line 642
    if-nez v0, :cond_33

    .line 644
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 647
    move-result-object v0

    .line 648
    if-ne v4, v0, :cond_34

    .line 650
    :cond_33
    new-instance v4, Landroidx/compose/material3/d90;

    .line 652
    invoke-direct {v4, v1}, Landroidx/compose/material3/d90;-><init>(Landroidx/compose/material3/l90;)V

    .line 655
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 658
    :cond_34
    move-object/from16 v33, v4

    .line 660
    check-cast v33, Lkotlin/jvm/functions/Function1;

    .line 662
    invoke-interface {v1}, Landroidx/compose/material3/l90;->a()Landroidx/compose/ui/window/v;

    .line 665
    move-result-object v34

    .line 666
    invoke-static/range {v28 .. v34}, Landroidx/compose/material3/i90;->P(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/e;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/v;)Landroidx/compose/ui/g0;

    .line 669
    move-result-object v0

    .line 670
    move-object/from16 v4, v29

    .line 672
    invoke-interface {v0, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 675
    move-result-object v0

    .line 676
    const/high16 v7, 0x380000

    .line 678
    and-int/2addr v7, v8

    .line 679
    xor-int v7, v7, v19

    .line 681
    move-object/from16 p1, v0

    .line 683
    const/high16 v0, 0x100000

    .line 685
    if-le v7, v0, :cond_35

    .line 687
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 690
    move-result v7

    .line 691
    if-nez v7, :cond_36

    .line 693
    :cond_35
    and-int v7, v8, v19

    .line 695
    if-ne v7, v0, :cond_37

    .line 697
    :cond_36
    const/4 v0, 0x1

    .line 698
    goto :goto_26

    .line 699
    :cond_37
    move/from16 v0, v27

    .line 701
    :goto_26
    and-int v7, v8, p8

    .line 703
    move/from16 p2, v0

    .line 705
    const/16 v0, 0x4000

    .line 707
    if-ne v7, v0, :cond_38

    .line 709
    const/16 v27, 0x1

    .line 711
    :cond_38
    or-int v0, p2, v27

    .line 713
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 716
    move-result-object v7

    .line 717
    if-nez v0, :cond_39

    .line 719
    invoke-virtual {v15}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 722
    move-result-object v0

    .line 723
    if-ne v7, v0, :cond_3a

    .line 725
    :cond_39
    new-instance v7, Landroidx/compose/material3/u80;

    .line 727
    invoke-direct {v7, v4, v5, v6}, Landroidx/compose/material3/u80;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)V

    .line 730
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 733
    :cond_3a
    check-cast v7, Landroidx/compose/material3/u80;

    .line 735
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 738
    move-object/from16 v0, p1

    .line 740
    move-object/from16 v16, v7

    .line 742
    goto :goto_27

    .line 743
    :cond_3b
    move/from16 p4, v7

    .line 745
    const p8, 0xe000

    .line 748
    const v0, -0x6a26766

    .line 751
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 754
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 757
    move-object v0, v3

    .line 758
    move-object/from16 v16, v5

    .line 760
    :goto_27
    sget v4, Landroidx/compose/material3/i90;->c:F

    .line 762
    sget v7, Landroidx/compose/material3/i90;->b:F

    .line 764
    const/4 v15, 0x0

    .line 765
    const/16 v18, 0x0

    .line 767
    const/16 v19, 0x8

    .line 769
    move-object/from16 p1, v0

    .line 771
    move/from16 p2, v4

    .line 773
    move/from16 p3, v7

    .line 775
    move-object/from16 p7, v15

    .line 777
    move/from16 p5, v18

    .line 779
    move/from16 p6, v19

    .line 781
    invoke-static/range {p1 .. p7}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 784
    move-result-object v15

    .line 785
    move/from16 v7, p4

    .line 787
    move/from16 v0, v17

    .line 789
    invoke-virtual {v10}, Landroidx/compose/material3/dt;->d()J

    .line 792
    move-result-wide v17

    .line 793
    new-instance v4, Landroidx/compose/material3/i90$b;

    .line 795
    invoke-direct {v4, v9, v13, v10, v11}, Landroidx/compose/material3/i90$b;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/dt;Lkotlin/jvm/functions/Function2;)V

    .line 798
    move/from16 p1, v0

    .line 800
    const/16 v0, 0x36

    .line 802
    const v1, -0x4a7e9c1a

    .line 805
    move-object/from16 v28, v3

    .line 807
    const/4 v3, 0x1

    .line 808
    invoke-static {v1, v3, v4, v2, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 811
    move-result-object v24

    .line 812
    shr-int/lit8 v0, v8, 0xc

    .line 814
    and-int v1, v0, p8

    .line 816
    or-int v1, v1, p1

    .line 818
    const/high16 v3, 0x70000

    .line 820
    and-int/2addr v0, v3

    .line 821
    or-int v26, v1, v0

    .line 823
    const-wide/16 v19, 0x0

    .line 825
    const/16 v23, 0x0

    .line 827
    const/16 v27, 0x48

    .line 829
    move-object/from16 v25, v2

    .line 831
    invoke-static/range {v15 .. v27}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 834
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 837
    move-result v0

    .line 838
    if-eqz v0, :cond_3c

    .line 840
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 843
    :cond_3c
    move v2, v7

    .line 844
    move-object v7, v5

    .line 845
    move-object v5, v6

    .line 846
    move v6, v2

    .line 847
    move-object v3, v9

    .line 848
    move-object v8, v10

    .line 849
    move/from16 v9, v21

    .line 851
    move/from16 v10, v22

    .line 853
    move-object/from16 v2, v28

    .line 855
    :goto_28
    move-object v4, v13

    .line 856
    goto :goto_29

    .line 857
    :cond_3d
    move-object/from16 v25, v2

    .line 859
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->E()V

    .line 862
    move/from16 v6, p5

    .line 864
    move-object/from16 v8, p7

    .line 866
    move/from16 v10, p9

    .line 868
    move-object v2, v7

    .line 869
    move-object v3, v9

    .line 870
    move/from16 v9, p8

    .line 872
    move-object v7, v5

    .line 873
    move-object/from16 v5, p4

    .line 875
    goto :goto_28

    .line 876
    :goto_29
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 879
    move-result-object v15

    .line 880
    if-eqz v15, :cond_3e

    .line 882
    new-instance v0, Landroidx/compose/material3/e90;

    .line 884
    move-object/from16 v1, p0

    .line 886
    move/from16 v13, p13

    .line 888
    invoke-direct/range {v0 .. v14}, Landroidx/compose/material3/e90;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;III)V

    .line 891
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 893
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 896
    :cond_3e
    return-void
.end method

.method public static final s(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
    .locals 25
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v15, p13

    .line 5
    move/from16 v1, p15

    .line 7
    const v2, -0x7eb3ff59

    .line 10
    move-object/from16 v3, p12

    .line 12
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v11

    .line 16
    const/high16 v3, -0x80000000

    .line 18
    and-int/2addr v3, v1

    .line 19
    if-eqz v3, :cond_0

    .line 21
    or-int/lit8 v3, v15, 0x6

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    and-int/lit8 v3, v15, 0x6

    .line 26
    if-nez v3, :cond_3

    .line 28
    and-int/lit8 v3, v15, 0x8

    .line 30
    if-nez v3, :cond_1

    .line 32
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 40
    move-result v3

    .line 41
    :goto_0
    if-eqz v3, :cond_2

    .line 43
    const/4 v3, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v3, 0x2

    .line 46
    :goto_1
    or-int/2addr v3, v15

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move v3, v15

    .line 49
    :goto_2
    and-int/lit8 v6, v1, 0x1

    .line 51
    if-eqz v6, :cond_5

    .line 53
    or-int/lit8 v3, v3, 0x30

    .line 55
    :cond_4
    move-object/from16 v7, p1

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit8 v7, v15, 0x30

    .line 60
    if-nez v7, :cond_4

    .line 62
    move-object/from16 v7, p1

    .line 64
    invoke-interface {v11, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v8

    .line 68
    if-eqz v8, :cond_6

    .line 70
    const/16 v8, 0x20

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v8, 0x10

    .line 75
    :goto_3
    or-int/2addr v3, v8

    .line 76
    :goto_4
    and-int/lit8 v8, v1, 0x2

    .line 78
    if-eqz v8, :cond_8

    .line 80
    or-int/lit16 v3, v3, 0x180

    .line 82
    :cond_7
    move-object/from16 v9, p2

    .line 84
    goto :goto_6

    .line 85
    :cond_8
    and-int/lit16 v9, v15, 0x180

    .line 87
    if-nez v9, :cond_7

    .line 89
    move-object/from16 v9, p2

    .line 91
    invoke-interface {v11, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_9

    .line 97
    const/16 v10, 0x100

    .line 99
    goto :goto_5

    .line 100
    :cond_9
    const/16 v10, 0x80

    .line 102
    :goto_5
    or-int/2addr v3, v10

    .line 103
    :goto_6
    and-int/lit8 v10, v1, 0x4

    .line 105
    if-eqz v10, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move-object/from16 v12, p3

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v12, v15, 0xc00

    .line 114
    if-nez v12, :cond_a

    .line 116
    move-object/from16 v12, p3

    .line 118
    invoke-interface {v11, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_c

    .line 124
    const/16 v13, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v13, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v13

    .line 130
    :goto_8
    and-int/lit16 v13, v15, 0x6000

    .line 132
    if-nez v13, :cond_f

    .line 134
    and-int/lit8 v13, v1, 0x8

    .line 136
    if-nez v13, :cond_d

    .line 138
    move-wide/from16 v13, p4

    .line 140
    invoke-interface {v11, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 143
    move-result v16

    .line 144
    if-eqz v16, :cond_e

    .line 146
    const/16 v16, 0x4000

    .line 148
    goto :goto_9

    .line 149
    :cond_d
    move-wide/from16 v13, p4

    .line 151
    :cond_e
    const/16 v16, 0x2000

    .line 153
    :goto_9
    or-int v3, v3, v16

    .line 155
    goto :goto_a

    .line 156
    :cond_f
    move-wide/from16 v13, p4

    .line 158
    :goto_a
    and-int/lit8 v16, v1, 0x10

    .line 160
    const/high16 v17, 0x30000

    .line 162
    if-eqz v16, :cond_10

    .line 164
    or-int v3, v3, v17

    .line 166
    move/from16 v4, p6

    .line 168
    goto :goto_c

    .line 169
    :cond_10
    and-int v17, v15, v17

    .line 171
    move/from16 v4, p6

    .line 173
    if-nez v17, :cond_12

    .line 175
    invoke-interface {v11, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 178
    move-result v17

    .line 179
    if-eqz v17, :cond_11

    .line 181
    const/high16 v17, 0x20000

    .line 183
    goto :goto_b

    .line 184
    :cond_11
    const/high16 v17, 0x10000

    .line 186
    :goto_b
    or-int v3, v3, v17

    .line 188
    :cond_12
    :goto_c
    const/high16 v17, 0x180000

    .line 190
    and-int v17, v15, v17

    .line 192
    if-nez v17, :cond_14

    .line 194
    and-int/lit8 v17, v1, 0x20

    .line 196
    move-object/from16 v2, p7

    .line 198
    if-nez v17, :cond_13

    .line 200
    invoke-interface {v11, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 203
    move-result v18

    .line 204
    if-eqz v18, :cond_13

    .line 206
    const/high16 v18, 0x100000

    .line 208
    goto :goto_d

    .line 209
    :cond_13
    const/high16 v18, 0x80000

    .line 211
    :goto_d
    or-int v3, v3, v18

    .line 213
    goto :goto_e

    .line 214
    :cond_14
    move-object/from16 v2, p7

    .line 216
    :goto_e
    const/high16 v18, 0xc00000

    .line 218
    and-int v18, v15, v18

    .line 220
    if-nez v18, :cond_16

    .line 222
    and-int/lit8 v18, v1, 0x40

    .line 224
    move-object/from16 v5, p8

    .line 226
    if-nez v18, :cond_15

    .line 228
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 231
    move-result v19

    .line 232
    if-eqz v19, :cond_15

    .line 234
    const/high16 v19, 0x800000

    .line 236
    goto :goto_f

    .line 237
    :cond_15
    const/high16 v19, 0x400000

    .line 239
    :goto_f
    or-int v3, v3, v19

    .line 241
    goto :goto_10

    .line 242
    :cond_16
    move-object/from16 v5, p8

    .line 244
    :goto_10
    and-int/lit16 v0, v1, 0x80

    .line 246
    const/high16 v19, 0x6000000

    .line 248
    if-eqz v0, :cond_18

    .line 250
    or-int v3, v3, v19

    .line 252
    :cond_17
    move/from16 v19, v0

    .line 254
    move/from16 v0, p9

    .line 256
    goto :goto_12

    .line 257
    :cond_18
    and-int v19, v15, v19

    .line 259
    if-nez v19, :cond_17

    .line 261
    move/from16 v19, v0

    .line 263
    move/from16 v0, p9

    .line 265
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 268
    move-result v20

    .line 269
    if-eqz v20, :cond_19

    .line 271
    const/high16 v20, 0x4000000

    .line 273
    goto :goto_11

    .line 274
    :cond_19
    const/high16 v20, 0x2000000

    .line 276
    :goto_11
    or-int v3, v3, v20

    .line 278
    :goto_12
    and-int/lit16 v0, v1, 0x100

    .line 280
    const/high16 v20, 0x30000000

    .line 282
    if-eqz v0, :cond_1b

    .line 284
    or-int v3, v3, v20

    .line 286
    :cond_1a
    move/from16 v20, v0

    .line 288
    move/from16 v0, p10

    .line 290
    goto :goto_14

    .line 291
    :cond_1b
    and-int v20, v15, v20

    .line 293
    if-nez v20, :cond_1a

    .line 295
    move/from16 v20, v0

    .line 297
    move/from16 v0, p10

    .line 299
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 302
    move-result v21

    .line 303
    if-eqz v21, :cond_1c

    .line 305
    const/high16 v21, 0x20000000

    .line 307
    goto :goto_13

    .line 308
    :cond_1c
    const/high16 v21, 0x10000000

    .line 310
    :goto_13
    or-int v3, v3, v21

    .line 312
    :goto_14
    and-int/lit16 v0, v1, 0x200

    .line 314
    if-eqz v0, :cond_1d

    .line 316
    or-int/lit8 v0, p14, 0x6

    .line 318
    goto :goto_16

    .line 319
    :cond_1d
    and-int/lit8 v0, p14, 0x6

    .line 321
    if-nez v0, :cond_1f

    .line 323
    move-object/from16 v0, p11

    .line 325
    invoke-interface {v11, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 328
    move-result v21

    .line 329
    if-eqz v21, :cond_1e

    .line 331
    const/16 v21, 0x4

    .line 333
    goto :goto_15

    .line 334
    :cond_1e
    const/16 v21, 0x2

    .line 336
    :goto_15
    or-int v21, p14, v21

    .line 338
    move/from16 v0, v21

    .line 340
    goto :goto_16

    .line 341
    :cond_1f
    move-object/from16 v0, p11

    .line 343
    move/from16 v0, p14

    .line 345
    :goto_16
    const v21, 0x12492493

    .line 348
    and-int v1, v3, v21

    .line 350
    const v2, 0x12492492

    .line 353
    if-ne v1, v2, :cond_21

    .line 355
    and-int/lit8 v1, v0, 0x3

    .line 357
    const/4 v2, 0x2

    .line 358
    if-eq v1, v2, :cond_20

    .line 360
    goto :goto_17

    .line 361
    :cond_20
    const/4 v1, 0x0

    .line 362
    goto :goto_18

    .line 363
    :cond_21
    :goto_17
    const/4 v1, 0x1

    .line 364
    :goto_18
    and-int/lit8 v2, v3, 0x1

    .line 366
    invoke-interface {v11, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 369
    move-result v1

    .line 370
    if-eqz v1, :cond_32

    .line 372
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->u0()V

    .line 375
    and-int/lit8 v1, v15, 0x1

    .line 377
    const v2, -0x1c00001

    .line 380
    const v18, -0x380001

    .line 383
    const v21, -0xe001

    .line 386
    if-eqz v1, :cond_26

    .line 388
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->H()Z

    .line 391
    move-result v1

    .line 392
    if-eqz v1, :cond_22

    .line 394
    goto :goto_19

    .line 395
    :cond_22
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 398
    and-int/lit8 v1, p15, 0x8

    .line 400
    if-eqz v1, :cond_23

    .line 402
    and-int v3, v3, v21

    .line 404
    :cond_23
    and-int/lit8 v1, p15, 0x20

    .line 406
    if-eqz v1, :cond_24

    .line 408
    and-int v3, v3, v18

    .line 410
    :cond_24
    and-int/lit8 v1, p15, 0x40

    .line 412
    if-eqz v1, :cond_25

    .line 414
    and-int/2addr v3, v2

    .line 415
    :cond_25
    move-object v1, v12

    .line 416
    move v12, v3

    .line 417
    move-object v3, v1

    .line 418
    move-object/from16 v10, p7

    .line 420
    move/from16 v8, p9

    .line 422
    move v6, v4

    .line 423
    move-object v1, v7

    .line 424
    move-object v2, v9

    .line 425
    move/from16 v9, p10

    .line 427
    move-object v7, v5

    .line 428
    move-wide v4, v13

    .line 429
    goto/16 :goto_1f

    .line 431
    :cond_26
    :goto_19
    if-eqz v6, :cond_27

    .line 433
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 435
    goto :goto_1a

    .line 436
    :cond_27
    move-object v1, v7

    .line 437
    :goto_1a
    const/4 v6, 0x0

    .line 438
    if-eqz v8, :cond_28

    .line 440
    move-object v9, v6

    .line 441
    :cond_28
    if-eqz v10, :cond_29

    .line 443
    goto :goto_1b

    .line 444
    :cond_29
    move-object v6, v12

    .line 445
    :goto_1b
    and-int/lit8 v7, p15, 0x8

    .line 447
    if-eqz v7, :cond_2a

    .line 449
    sget-object v7, Landroidx/compose/ui/unit/m;->b:Landroidx/compose/ui/unit/m$a;

    .line 451
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 454
    invoke-static {}, Landroidx/compose/ui/unit/m;->a()J

    .line 457
    move-result-wide v7

    .line 458
    and-int v3, v3, v21

    .line 460
    goto :goto_1c

    .line 461
    :cond_2a
    move-wide v7, v13

    .line 462
    :goto_1c
    if-eqz v16, :cond_2b

    .line 464
    sget-object v4, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 466
    invoke-virtual {v4}, Landroidx/compose/material3/v80;->l()F

    .line 469
    move-result v4

    .line 470
    :cond_2b
    and-int/lit8 v10, p15, 0x20

    .line 472
    const/4 v12, 0x6

    .line 473
    if-eqz v10, :cond_2c

    .line 475
    sget-object v10, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 477
    invoke-virtual {v10, v11, v12}, Landroidx/compose/material3/v80;->k(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 480
    move-result-object v10

    .line 481
    and-int v3, v3, v18

    .line 483
    goto :goto_1d

    .line 484
    :cond_2c
    move-object/from16 v10, p7

    .line 486
    :goto_1d
    and-int/lit8 v13, p15, 0x40

    .line 488
    if-eqz v13, :cond_2d

    .line 490
    sget-object v5, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 492
    invoke-virtual {v5, v11, v12}, Landroidx/compose/material3/v80;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/dt;

    .line 495
    move-result-object v5

    .line 496
    and-int/2addr v2, v3

    .line 497
    move v3, v2

    .line 498
    :cond_2d
    if-eqz v19, :cond_2e

    .line 500
    sget-object v2, Lc0/e0;->a:Lc0/e0;

    .line 502
    invoke-virtual {v2}, Lc0/e0;->a()F

    .line 505
    move-result v2

    .line 506
    goto :goto_1e

    .line 507
    :cond_2e
    move/from16 v2, p9

    .line 509
    :goto_1e
    if-eqz v20, :cond_2f

    .line 511
    sget-object v12, Lc0/e2;->a:Lc0/e2;

    .line 513
    invoke-virtual {v12}, Lc0/e2;->g()F

    .line 516
    move-result v12

    .line 517
    move-wide/from16 v22, v7

    .line 519
    move v8, v2

    .line 520
    move-object v7, v5

    .line 521
    move-object v2, v9

    .line 522
    move v9, v12

    .line 523
    move v12, v3

    .line 524
    move-object v3, v6

    .line 525
    move v6, v4

    .line 526
    move-wide/from16 v4, v22

    .line 528
    goto :goto_1f

    .line 529
    :cond_2f
    move v12, v3

    .line 530
    move-object v3, v6

    .line 531
    move v6, v4

    .line 532
    move-object/from16 v22, v9

    .line 534
    move/from16 v9, p10

    .line 536
    move-wide/from16 v23, v7

    .line 538
    move v8, v2

    .line 539
    move-object v7, v5

    .line 540
    move-wide/from16 v4, v23

    .line 542
    move-object/from16 v2, v22

    .line 544
    :goto_1f
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->i0()V

    .line 547
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 550
    move-result v13

    .line 551
    if-eqz v13, :cond_30

    .line 553
    const-string v13, "androidx.compose.material3.RichTooltip (Tooltip.kt:497)"

    .line 555
    const v14, -0x7eb3ff59

    .line 558
    invoke-static {v14, v12, v0, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 561
    :cond_30
    sget-object v13, Landroidx/compose/material3/v80;->a:Landroidx/compose/material3/v80;

    .line 563
    invoke-virtual {v13, v4, v5}, Landroidx/compose/material3/v80;->b(J)Landroidx/compose/ui/graphics/j5;

    .line 566
    move-result-object v13

    .line 567
    const v14, 0x7fff1ffe

    .line 570
    and-int/2addr v12, v14

    .line 571
    and-int/lit8 v0, v0, 0xe

    .line 573
    const/4 v14, 0x0

    .line 574
    move-wide/from16 v16, v4

    .line 576
    move v5, v6

    .line 577
    move-object v6, v10

    .line 578
    move-object v4, v13

    .line 579
    move-object/from16 v10, p11

    .line 581
    move v13, v0

    .line 582
    move-object/from16 v0, p0

    .line 584
    invoke-static/range {v0 .. v14}, Landroidx/compose/material3/i90;->r(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 587
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 590
    move-result v0

    .line 591
    if-eqz v0, :cond_31

    .line 593
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 596
    :cond_31
    move-object v4, v3

    .line 597
    move v10, v8

    .line 598
    move-object v0, v11

    .line 599
    move-object v3, v2

    .line 600
    move-object v8, v6

    .line 601
    move v11, v9

    .line 602
    move-object v2, v1

    .line 603
    move-object v9, v7

    .line 604
    move v7, v5

    .line 605
    move-wide/from16 v5, v16

    .line 607
    goto :goto_20

    .line 608
    :cond_32
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 611
    move-object/from16 v8, p7

    .line 613
    move/from16 v10, p9

    .line 615
    move-object v2, v7

    .line 616
    move-object v3, v9

    .line 617
    move-object v0, v11

    .line 618
    move/from16 v11, p10

    .line 620
    move v7, v4

    .line 621
    move-object v9, v5

    .line 622
    move-object v4, v12

    .line 623
    move-wide v5, v13

    .line 624
    :goto_20
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 627
    move-result-object v16

    .line 628
    if-eqz v16, :cond_33

    .line 630
    new-instance v0, Landroidx/compose/material3/y80;

    .line 632
    move-object/from16 v1, p0

    .line 634
    move-object/from16 v12, p11

    .line 636
    move/from16 v14, p14

    .line 638
    move v13, v15

    .line 639
    move/from16 v15, p15

    .line 641
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/y80;-><init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;III)V

    .line 644
    move-object/from16 v1, v16

    .line 646
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 648
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 651
    :cond_33
    return-void
.end method

.method private static final t(Landroidx/compose/material3/l90;Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/material3/l90;->c(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final u(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    invoke-static/range {p12 .. p12}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v14

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move/from16 v6, p5

    .line 23
    move-object/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move/from16 v15, p13

    .line 35
    move-object/from16 v12, p14

    .line 37
    invoke-static/range {v1 .. v15}, Landroidx/compose/material3/i90;->r(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method private static final v(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    or-int/lit8 v0, p12, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v14

    .line 7
    invoke-static/range {p13 .. p13}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v15

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move-object/from16 v4, p3

    .line 19
    move-wide/from16 v5, p4

    .line 21
    move/from16 v7, p6

    .line 23
    move-object/from16 v8, p7

    .line 25
    move-object/from16 v9, p8

    .line 27
    move/from16 v10, p9

    .line 29
    move/from16 v11, p10

    .line 31
    move-object/from16 v12, p11

    .line 33
    move/from16 v16, p14

    .line 35
    move-object/from16 v13, p15

    .line 37
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/i90;->s(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 40
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    return-object v0
.end method

.method public static final synthetic w(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 17
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of TooltipBox API that contains hasAction param."
    .end annotation

    .prologue
    .line 1
    move-object/from16 v2, p2

    .line 3
    move/from16 v12, p9

    .line 5
    move/from16 v13, p10

    .line 7
    const v0, 0x7a817e24

    .line 10
    move-object/from16 v1, p8

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v1, v13, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    or-int/lit8 v1, v12, 0x6

    .line 22
    move v3, v1

    .line 23
    move-object/from16 v1, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v1, v12, 0x6

    .line 28
    if-nez v1, :cond_2

    .line 30
    move-object/from16 v1, p0

    .line 32
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_1

    .line 38
    const/4 v3, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v3, 0x2

    .line 41
    :goto_0
    or-int/2addr v3, v12

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v1, p0

    .line 45
    move v3, v12

    .line 46
    :goto_1
    and-int/lit8 v4, v13, 0x2

    .line 48
    if-eqz v4, :cond_4

    .line 50
    or-int/lit8 v3, v3, 0x30

    .line 52
    :cond_3
    move-object/from16 v4, p1

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    and-int/lit8 v4, v12, 0x30

    .line 57
    if-nez v4, :cond_3

    .line 59
    move-object/from16 v4, p1

    .line 61
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_5

    .line 67
    const/16 v5, 0x20

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v5, 0x10

    .line 72
    :goto_2
    or-int/2addr v3, v5

    .line 73
    :goto_3
    and-int/lit8 v5, v13, 0x4

    .line 75
    if-eqz v5, :cond_6

    .line 77
    or-int/lit16 v3, v3, 0x180

    .line 79
    goto :goto_6

    .line 80
    :cond_6
    and-int/lit16 v5, v12, 0x180

    .line 82
    if-nez v5, :cond_9

    .line 84
    and-int/lit16 v5, v12, 0x200

    .line 86
    if-nez v5, :cond_7

    .line 88
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 91
    move-result v5

    .line 92
    goto :goto_4

    .line 93
    :cond_7
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 96
    move-result v5

    .line 97
    :goto_4
    if-eqz v5, :cond_8

    .line 99
    const/16 v5, 0x100

    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v5, 0x80

    .line 104
    :goto_5
    or-int/2addr v3, v5

    .line 105
    :cond_9
    :goto_6
    and-int/lit8 v5, v13, 0x8

    .line 107
    if-eqz v5, :cond_b

    .line 109
    or-int/lit16 v3, v3, 0xc00

    .line 111
    :cond_a
    move-object/from16 v6, p3

    .line 113
    goto :goto_8

    .line 114
    :cond_b
    and-int/lit16 v6, v12, 0xc00

    .line 116
    if-nez v6, :cond_a

    .line 118
    move-object/from16 v6, p3

    .line 120
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 123
    move-result v7

    .line 124
    if-eqz v7, :cond_c

    .line 126
    const/16 v7, 0x800

    .line 128
    goto :goto_7

    .line 129
    :cond_c
    const/16 v7, 0x400

    .line 131
    :goto_7
    or-int/2addr v3, v7

    .line 132
    :goto_8
    and-int/lit8 v7, v13, 0x20

    .line 134
    const/high16 v8, 0x30000

    .line 136
    if-eqz v7, :cond_e

    .line 138
    or-int/2addr v3, v8

    .line 139
    :cond_d
    move/from16 v8, p5

    .line 141
    goto :goto_a

    .line 142
    :cond_e
    and-int/2addr v8, v12

    .line 143
    if-nez v8, :cond_d

    .line 145
    move/from16 v8, p5

    .line 147
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 150
    move-result v10

    .line 151
    if-eqz v10, :cond_f

    .line 153
    const/high16 v10, 0x20000

    .line 155
    goto :goto_9

    .line 156
    :cond_f
    const/high16 v10, 0x10000

    .line 158
    :goto_9
    or-int/2addr v3, v10

    .line 159
    :goto_a
    and-int/lit8 v10, v13, 0x40

    .line 161
    const/high16 v11, 0x180000

    .line 163
    if-eqz v10, :cond_11

    .line 165
    or-int/2addr v3, v11

    .line 166
    :cond_10
    move/from16 v11, p6

    .line 168
    goto :goto_c

    .line 169
    :cond_11
    and-int/2addr v11, v12

    .line 170
    if-nez v11, :cond_10

    .line 172
    move/from16 v11, p6

    .line 174
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 177
    move-result v14

    .line 178
    if-eqz v14, :cond_12

    .line 180
    const/high16 v14, 0x100000

    .line 182
    goto :goto_b

    .line 183
    :cond_12
    const/high16 v14, 0x80000

    .line 185
    :goto_b
    or-int/2addr v3, v14

    .line 186
    :goto_c
    and-int/lit16 v14, v13, 0x80

    .line 188
    const/high16 v15, 0xc00000

    .line 190
    if-eqz v14, :cond_14

    .line 192
    or-int/2addr v3, v15

    .line 193
    :cond_13
    move-object/from16 v14, p7

    .line 195
    goto :goto_e

    .line 196
    :cond_14
    and-int v14, v12, v15

    .line 198
    if-nez v14, :cond_13

    .line 200
    move-object/from16 v14, p7

    .line 202
    invoke-interface {v9, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 205
    move-result v15

    .line 206
    if-eqz v15, :cond_15

    .line 208
    const/high16 v15, 0x800000

    .line 210
    goto :goto_d

    .line 211
    :cond_15
    const/high16 v15, 0x400000

    .line 213
    :goto_d
    or-int/2addr v3, v15

    .line 214
    :goto_e
    const v15, 0x490493

    .line 217
    and-int/2addr v15, v3

    .line 218
    const v0, 0x490492

    .line 221
    const/16 v16, 0x1

    .line 223
    if-eq v15, v0, :cond_16

    .line 225
    move/from16 v0, v16

    .line 227
    goto :goto_f

    .line 228
    :cond_16
    const/4 v0, 0x0

    .line 229
    :goto_f
    and-int/lit8 v15, v3, 0x1

    .line 231
    invoke-interface {v9, v0, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_1d

    .line 237
    if-eqz v5, :cond_17

    .line 239
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 241
    move-object v6, v0

    .line 242
    :cond_17
    and-int/lit8 v0, v13, 0x10

    .line 244
    if-eqz v0, :cond_18

    .line 246
    const/4 v0, 0x0

    .line 247
    move-object v15, v0

    .line 248
    goto :goto_10

    .line 249
    :cond_18
    move-object/from16 v15, p4

    .line 251
    :goto_10
    if-eqz v7, :cond_19

    .line 253
    move/from16 v5, v16

    .line 255
    goto :goto_11

    .line 256
    :cond_19
    move v5, v8

    .line 257
    :goto_11
    move-object v0, v6

    .line 258
    if-eqz v10, :cond_1a

    .line 260
    move/from16 v6, v16

    .line 262
    goto :goto_12

    .line 263
    :cond_1a
    move v6, v11

    .line 264
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 267
    move-result v7

    .line 268
    if-eqz v7, :cond_1b

    .line 270
    const/4 v7, -0x1

    .line 271
    const-string v8, "androidx.compose.material3.TooltipBox (Tooltip.kt:208)"

    .line 273
    const v10, 0x7a817e24

    .line 276
    invoke-static {v10, v3, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 279
    :cond_1b
    and-int/lit8 v7, v3, 0xe

    .line 281
    const v8, 0xc06000

    .line 284
    or-int/2addr v7, v8

    .line 285
    and-int/lit8 v8, v3, 0x70

    .line 287
    or-int/2addr v7, v8

    .line 288
    and-int/lit16 v8, v3, 0x380

    .line 290
    or-int/2addr v7, v8

    .line 291
    and-int/lit16 v8, v3, 0x1c00

    .line 293
    or-int/2addr v7, v8

    .line 294
    const/high16 v8, 0x70000

    .line 296
    and-int/2addr v8, v3

    .line 297
    or-int/2addr v7, v8

    .line 298
    const/high16 v8, 0x380000

    .line 300
    and-int/2addr v8, v3

    .line 301
    or-int/2addr v7, v8

    .line 302
    shl-int/lit8 v3, v3, 0x3

    .line 304
    const/high16 v8, 0xe000000

    .line 306
    and-int/2addr v3, v8

    .line 307
    or-int v10, v7, v3

    .line 309
    const/4 v4, 0x0

    .line 310
    const/4 v7, 0x0

    .line 311
    const/4 v11, 0x0

    .line 312
    move-object v3, v0

    .line 313
    move-object v0, v1

    .line 314
    move-object v8, v14

    .line 315
    move-object/from16 v1, p1

    .line 317
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/i90;->x(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 320
    move-object v0, v3

    .line 321
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_1c

    .line 327
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 330
    :cond_1c
    move-object v4, v0

    .line 331
    move v7, v6

    .line 332
    move v6, v5

    .line 333
    move-object v5, v15

    .line 334
    goto :goto_13

    .line 335
    :cond_1d
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 338
    move-object/from16 v5, p4

    .line 340
    move-object v4, v6

    .line 341
    move v6, v8

    .line 342
    move v7, v11

    .line 343
    :goto_13
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 346
    move-result-object v11

    .line 347
    if-eqz v11, :cond_1e

    .line 349
    new-instance v0, Landroidx/compose/material3/a90;

    .line 351
    move-object/from16 v1, p0

    .line 353
    move-object/from16 v2, p1

    .line 355
    move-object/from16 v3, p2

    .line 357
    move-object/from16 v8, p7

    .line 359
    move v9, v12

    .line 360
    move v10, v13

    .line 361
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/a90;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;II)V

    .line 364
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 366
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 369
    :cond_1e
    return-void
.end method

.method public static final x(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/o90;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/l90;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/o90;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;ZZZ",
            "Lkotlin/jvm/functions/Function2<",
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
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v12, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v13, p8

    .line 9
    move/from16 v14, p10

    .line 11
    move/from16 v15, p11

    .line 13
    const v1, -0x11825480

    .line 16
    move-object/from16 v3, p9

    .line 18
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 21
    move-result-object v9

    .line 22
    and-int/lit8 v3, v15, 0x1

    .line 24
    if-eqz v3, :cond_0

    .line 26
    or-int/lit8 v3, v14, 0x6

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    and-int/lit8 v3, v14, 0x6

    .line 31
    if-nez v3, :cond_2

    .line 33
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_1

    .line 39
    const/4 v3, 0x4

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 v3, 0x2

    .line 42
    :goto_0
    or-int/2addr v3, v14

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move v3, v14

    .line 45
    :goto_1
    and-int/lit8 v5, v15, 0x2

    .line 47
    if-eqz v5, :cond_3

    .line 49
    or-int/lit8 v3, v3, 0x30

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    and-int/lit8 v5, v14, 0x30

    .line 54
    if-nez v5, :cond_5

    .line 56
    invoke-interface {v9, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 62
    const/16 v5, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v5, 0x10

    .line 67
    :goto_2
    or-int/2addr v3, v5

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v5, v15, 0x4

    .line 70
    if-eqz v5, :cond_6

    .line 72
    or-int/lit16 v3, v3, 0x180

    .line 74
    goto :goto_6

    .line 75
    :cond_6
    and-int/lit16 v5, v14, 0x180

    .line 77
    if-nez v5, :cond_9

    .line 79
    and-int/lit16 v5, v14, 0x200

    .line 81
    if-nez v5, :cond_7

    .line 83
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    goto :goto_4

    .line 88
    :cond_7
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result v5

    .line 92
    :goto_4
    if-eqz v5, :cond_8

    .line 94
    const/16 v5, 0x100

    .line 96
    goto :goto_5

    .line 97
    :cond_8
    const/16 v5, 0x80

    .line 99
    :goto_5
    or-int/2addr v3, v5

    .line 100
    :cond_9
    :goto_6
    and-int/lit8 v5, v15, 0x8

    .line 102
    if-eqz v5, :cond_b

    .line 104
    or-int/lit16 v3, v3, 0xc00

    .line 106
    :cond_a
    move-object/from16 v6, p3

    .line 108
    goto :goto_8

    .line 109
    :cond_b
    and-int/lit16 v6, v14, 0xc00

    .line 111
    if-nez v6, :cond_a

    .line 113
    move-object/from16 v6, p3

    .line 115
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 118
    move-result v7

    .line 119
    if-eqz v7, :cond_c

    .line 121
    const/16 v7, 0x800

    .line 123
    goto :goto_7

    .line 124
    :cond_c
    const/16 v7, 0x400

    .line 126
    :goto_7
    or-int/2addr v3, v7

    .line 127
    :goto_8
    and-int/lit8 v7, v15, 0x10

    .line 129
    if-eqz v7, :cond_e

    .line 131
    or-int/lit16 v3, v3, 0x6000

    .line 133
    :cond_d
    move-object/from16 v8, p4

    .line 135
    goto :goto_a

    .line 136
    :cond_e
    and-int/lit16 v8, v14, 0x6000

    .line 138
    if-nez v8, :cond_d

    .line 140
    move-object/from16 v8, p4

    .line 142
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 145
    move-result v10

    .line 146
    if-eqz v10, :cond_f

    .line 148
    const/16 v10, 0x4000

    .line 150
    goto :goto_9

    .line 151
    :cond_f
    const/16 v10, 0x2000

    .line 153
    :goto_9
    or-int/2addr v3, v10

    .line 154
    :goto_a
    and-int/lit8 v10, v15, 0x20

    .line 156
    const/high16 v11, 0x30000

    .line 158
    if-eqz v10, :cond_11

    .line 160
    or-int/2addr v3, v11

    .line 161
    :cond_10
    move/from16 v11, p5

    .line 163
    goto :goto_c

    .line 164
    :cond_11
    and-int/2addr v11, v14

    .line 165
    if-nez v11, :cond_10

    .line 167
    move/from16 v11, p5

    .line 169
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 172
    move-result v16

    .line 173
    if-eqz v16, :cond_12

    .line 175
    const/high16 v16, 0x20000

    .line 177
    goto :goto_b

    .line 178
    :cond_12
    const/high16 v16, 0x10000

    .line 180
    :goto_b
    or-int v3, v3, v16

    .line 182
    :goto_c
    and-int/lit8 v16, v15, 0x40

    .line 184
    const/high16 v17, 0x180000

    .line 186
    if-eqz v16, :cond_13

    .line 188
    or-int v3, v3, v17

    .line 190
    move/from16 v4, p6

    .line 192
    goto :goto_e

    .line 193
    :cond_13
    and-int v17, v14, v17

    .line 195
    move/from16 v4, p6

    .line 197
    if-nez v17, :cond_15

    .line 199
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 202
    move-result v17

    .line 203
    if-eqz v17, :cond_14

    .line 205
    const/high16 v17, 0x100000

    .line 207
    goto :goto_d

    .line 208
    :cond_14
    const/high16 v17, 0x80000

    .line 210
    :goto_d
    or-int v3, v3, v17

    .line 212
    :cond_15
    :goto_e
    and-int/lit16 v1, v15, 0x80

    .line 214
    const/high16 v18, 0xc00000

    .line 216
    if-eqz v1, :cond_17

    .line 218
    or-int v3, v3, v18

    .line 220
    :cond_16
    move/from16 v18, v1

    .line 222
    move/from16 v1, p7

    .line 224
    goto :goto_10

    .line 225
    :cond_17
    and-int v18, v14, v18

    .line 227
    if-nez v18, :cond_16

    .line 229
    move/from16 v18, v1

    .line 231
    move/from16 v1, p7

    .line 233
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 236
    move-result v19

    .line 237
    if-eqz v19, :cond_18

    .line 239
    const/high16 v19, 0x800000

    .line 241
    goto :goto_f

    .line 242
    :cond_18
    const/high16 v19, 0x400000

    .line 244
    :goto_f
    or-int v3, v3, v19

    .line 246
    :goto_10
    and-int/lit16 v1, v15, 0x100

    .line 248
    const/high16 v19, 0x6000000

    .line 250
    if-eqz v1, :cond_19

    .line 252
    or-int v3, v3, v19

    .line 254
    goto :goto_12

    .line 255
    :cond_19
    and-int v1, v14, v19

    .line 257
    if-nez v1, :cond_1b

    .line 259
    invoke-interface {v9, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 262
    move-result v1

    .line 263
    if-eqz v1, :cond_1a

    .line 265
    const/high16 v1, 0x4000000

    .line 267
    goto :goto_11

    .line 268
    :cond_1a
    const/high16 v1, 0x2000000

    .line 270
    :goto_11
    or-int/2addr v3, v1

    .line 271
    :cond_1b
    :goto_12
    const v1, 0x2492493

    .line 274
    and-int/2addr v1, v3

    .line 275
    const v2, 0x2492492

    .line 278
    const/4 v4, 0x0

    .line 279
    if-eq v1, v2, :cond_1c

    .line 281
    const/4 v1, 0x1

    .line 282
    goto :goto_13

    .line 283
    :cond_1c
    move v1, v4

    .line 284
    :goto_13
    and-int/lit8 v2, v3, 0x1

    .line 286
    invoke-interface {v9, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_26

    .line 292
    if-eqz v5, :cond_1d

    .line 294
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 296
    move-object v6, v1

    .line 297
    :cond_1d
    if-eqz v7, :cond_1e

    .line 299
    const/4 v8, 0x0

    .line 300
    :cond_1e
    if-eqz v10, :cond_1f

    .line 302
    move v5, v4

    .line 303
    goto :goto_14

    .line 304
    :cond_1f
    move v5, v11

    .line 305
    :goto_14
    move-object v2, v6

    .line 306
    if-eqz v16, :cond_20

    .line 308
    const/4 v6, 0x1

    .line 309
    goto :goto_15

    .line 310
    :cond_20
    move/from16 v6, p6

    .line 312
    :goto_15
    if-eqz v18, :cond_21

    .line 314
    move v7, v4

    .line 315
    goto :goto_16

    .line 316
    :cond_21
    move/from16 v7, p7

    .line 318
    :goto_16
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 321
    move-result v10

    .line 322
    if-eqz v10, :cond_22

    .line 324
    const/4 v10, -0x1

    .line 325
    const-string v11, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)"

    .line 327
    const v1, -0x11825480

    .line 330
    invoke-static {v1, v3, v10, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 333
    :cond_22
    invoke-interface/range {p2 .. p2}, Landroidx/compose/material3/o90;->b()Landroidx/compose/animation/core/y1;

    .line 336
    move-result-object v1

    .line 337
    sget v10, Landroidx/compose/animation/core/y1;->e:I

    .line 339
    or-int/lit8 v10, v10, 0x30

    .line 341
    const-string v11, "tooltip transition"

    .line 343
    invoke-static {v1, v11, v9, v10, v4}, Landroidx/compose/animation/core/y3;->H(Landroidx/compose/animation/core/y1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 346
    move-result-object v1

    .line 347
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 350
    move-result-object v4

    .line 351
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 353
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 356
    move-result-object v11

    .line 357
    if-ne v4, v11, :cond_23

    .line 359
    move-object/from16 p3, v2

    .line 361
    const/4 v2, 0x0

    .line 362
    const/4 v11, 0x2

    .line 363
    invoke-static {v2, v2, v11, v2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 366
    move-result-object v4

    .line 367
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 370
    goto :goto_17

    .line 371
    :cond_23
    move-object/from16 p3, v2

    .line 373
    :goto_17
    check-cast v4, Landroidx/compose/runtime/e5;

    .line 375
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 378
    move-result-object v2

    .line 379
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 382
    move-result-object v10

    .line 383
    if-ne v2, v10, :cond_24

    .line 385
    new-instance v2, Landroidx/compose/material3/n90;

    .line 387
    new-instance v10, Landroidx/compose/material3/h90;

    .line 389
    invoke-direct {v10, v4}, Landroidx/compose/material3/h90;-><init>(Landroidx/compose/runtime/e5;)V

    .line 392
    invoke-direct {v2, v10, v0}, Landroidx/compose/material3/n90;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;)V

    .line 395
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 398
    :cond_24
    check-cast v2, Landroidx/compose/material3/n90;

    .line 400
    new-instance v10, Landroidx/compose/material3/i90$d;

    .line 402
    invoke-direct {v10, v4, v13}, Landroidx/compose/material3/i90$d;-><init>(Landroidx/compose/runtime/e5;Lkotlin/jvm/functions/Function2;)V

    .line 405
    const v4, -0x16cb6ae

    .line 408
    const/16 v11, 0x36

    .line 410
    const/4 v0, 0x1

    .line 411
    invoke-static {v4, v0, v10, v9, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 414
    move-result-object v4

    .line 415
    new-instance v10, Landroidx/compose/material3/i90$c;

    .line 417
    invoke-direct {v10, v1, v12, v2}, Landroidx/compose/material3/i90$c;-><init>(Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/n90;)V

    .line 420
    const v1, -0x1f6f824a

    .line 423
    invoke-static {v1, v0, v10, v9, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 426
    move-result-object v1

    .line 427
    and-int/lit8 v0, v3, 0xe

    .line 429
    const v2, 0x6000030

    .line 432
    or-int/2addr v0, v2

    .line 433
    and-int/lit16 v2, v3, 0x380

    .line 435
    or-int/2addr v0, v2

    .line 436
    and-int/lit16 v2, v3, 0x1c00

    .line 438
    or-int/2addr v0, v2

    .line 439
    const v2, 0xe000

    .line 442
    and-int/2addr v2, v3

    .line 443
    or-int/2addr v0, v2

    .line 444
    const/high16 v2, 0x70000

    .line 446
    and-int/2addr v2, v3

    .line 447
    or-int/2addr v0, v2

    .line 448
    const/high16 v2, 0x380000

    .line 450
    and-int/2addr v2, v3

    .line 451
    or-int/2addr v0, v2

    .line 452
    const/high16 v2, 0x1c00000

    .line 454
    and-int/2addr v2, v3

    .line 455
    or-int v10, v0, v2

    .line 457
    const/4 v11, 0x0

    .line 458
    move-object v0, v8

    .line 459
    move-object v8, v4

    .line 460
    move-object v4, v0

    .line 461
    move-object/from16 v0, p0

    .line 463
    move-object/from16 v2, p2

    .line 465
    move-object/from16 v3, p3

    .line 467
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/internal/c1;->i(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 470
    move-object v2, v3

    .line 471
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 474
    move-result v0

    .line 475
    if-eqz v0, :cond_25

    .line 477
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 480
    :cond_25
    move v8, v7

    .line 481
    move v7, v6

    .line 482
    move v6, v5

    .line 483
    move-object v5, v4

    .line 484
    move-object v4, v2

    .line 485
    goto :goto_18

    .line 486
    :cond_26
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 489
    move/from16 v7, p6

    .line 491
    move-object v4, v6

    .line 492
    move-object v5, v8

    .line 493
    move v6, v11

    .line 494
    move/from16 v8, p7

    .line 496
    :goto_18
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 499
    move-result-object v16

    .line 500
    if-eqz v16, :cond_27

    .line 502
    new-instance v0, Landroidx/compose/material3/x80;

    .line 504
    move-object/from16 v1, p0

    .line 506
    move-object/from16 v3, p2

    .line 508
    move-object v2, v12

    .line 509
    move-object v9, v13

    .line 510
    move v10, v14

    .line 511
    move v11, v15

    .line 512
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/x80;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;II)V

    .line 515
    move-object/from16 v1, v16

    .line 517
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 519
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 522
    :cond_27
    return-void
.end method

.method public static final synthetic y(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 17
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of TooltipBox API that contains onDismissRequest and hasAction params."
    .end annotation

    .prologue
    .line 1
    move-object/from16 v2, p2

    .line 3
    move/from16 v12, p8

    .line 5
    const v0, -0x1668be28

    .line 8
    move-object/from16 v1, p7

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v9

    .line 14
    and-int/lit8 v1, p9, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    or-int/lit8 v1, v12, 0x6

    .line 20
    move v3, v1

    .line 21
    move-object/from16 v1, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v1, v12, 0x6

    .line 26
    if-nez v1, :cond_2

    .line 28
    move-object/from16 v1, p0

    .line 30
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int/2addr v3, v12

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v1, p0

    .line 43
    move v3, v12

    .line 44
    :goto_1
    and-int/lit8 v4, p9, 0x2

    .line 46
    if-eqz v4, :cond_4

    .line 48
    or-int/lit8 v3, v3, 0x30

    .line 50
    :cond_3
    move-object/from16 v4, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v4, v12, 0x30

    .line 55
    if-nez v4, :cond_3

    .line 57
    move-object/from16 v4, p1

    .line 59
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_5

    .line 65
    const/16 v5, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v5, 0x10

    .line 70
    :goto_2
    or-int/2addr v3, v5

    .line 71
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 73
    if-eqz v5, :cond_6

    .line 75
    or-int/lit16 v3, v3, 0x180

    .line 77
    goto :goto_6

    .line 78
    :cond_6
    and-int/lit16 v5, v12, 0x180

    .line 80
    if-nez v5, :cond_9

    .line 82
    and-int/lit16 v5, v12, 0x200

    .line 84
    if-nez v5, :cond_7

    .line 86
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 89
    move-result v5

    .line 90
    goto :goto_4

    .line 91
    :cond_7
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 94
    move-result v5

    .line 95
    :goto_4
    if-eqz v5, :cond_8

    .line 97
    const/16 v5, 0x100

    .line 99
    goto :goto_5

    .line 100
    :cond_8
    const/16 v5, 0x80

    .line 102
    :goto_5
    or-int/2addr v3, v5

    .line 103
    :cond_9
    :goto_6
    and-int/lit8 v5, p9, 0x8

    .line 105
    if-eqz v5, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0xc00

    .line 109
    :cond_a
    move-object/from16 v6, p3

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v6, v12, 0xc00

    .line 114
    if-nez v6, :cond_a

    .line 116
    move-object/from16 v6, p3

    .line 118
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 121
    move-result v7

    .line 122
    if-eqz v7, :cond_c

    .line 124
    const/16 v7, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v7, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v7

    .line 130
    :goto_8
    and-int/lit8 v7, p9, 0x10

    .line 132
    if-eqz v7, :cond_e

    .line 134
    or-int/lit16 v3, v3, 0x6000

    .line 136
    :cond_d
    move/from16 v8, p4

    .line 138
    goto :goto_a

    .line 139
    :cond_e
    and-int/lit16 v8, v12, 0x6000

    .line 141
    if-nez v8, :cond_d

    .line 143
    move/from16 v8, p4

    .line 145
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 148
    move-result v10

    .line 149
    if-eqz v10, :cond_f

    .line 151
    const/16 v10, 0x4000

    .line 153
    goto :goto_9

    .line 154
    :cond_f
    const/16 v10, 0x2000

    .line 156
    :goto_9
    or-int/2addr v3, v10

    .line 157
    :goto_a
    and-int/lit8 v10, p9, 0x20

    .line 159
    const/high16 v11, 0x30000

    .line 161
    if-eqz v10, :cond_11

    .line 163
    or-int/2addr v3, v11

    .line 164
    :cond_10
    move/from16 v11, p5

    .line 166
    goto :goto_c

    .line 167
    :cond_11
    and-int/2addr v11, v12

    .line 168
    if-nez v11, :cond_10

    .line 170
    move/from16 v11, p5

    .line 172
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 175
    move-result v13

    .line 176
    if-eqz v13, :cond_12

    .line 178
    const/high16 v13, 0x20000

    .line 180
    goto :goto_b

    .line 181
    :cond_12
    const/high16 v13, 0x10000

    .line 183
    :goto_b
    or-int/2addr v3, v13

    .line 184
    :goto_c
    and-int/lit8 v13, p9, 0x40

    .line 186
    const/high16 v14, 0x180000

    .line 188
    if-eqz v13, :cond_14

    .line 190
    or-int/2addr v3, v14

    .line 191
    :cond_13
    move-object/from16 v13, p6

    .line 193
    goto :goto_e

    .line 194
    :cond_14
    and-int v13, v12, v14

    .line 196
    if-nez v13, :cond_13

    .line 198
    move-object/from16 v13, p6

    .line 200
    invoke-interface {v9, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 203
    move-result v14

    .line 204
    if-eqz v14, :cond_15

    .line 206
    const/high16 v14, 0x100000

    .line 208
    goto :goto_d

    .line 209
    :cond_15
    const/high16 v14, 0x80000

    .line 211
    :goto_d
    or-int/2addr v3, v14

    .line 212
    :goto_e
    const v14, 0x92493

    .line 215
    and-int/2addr v14, v3

    .line 216
    const v15, 0x92492

    .line 219
    const/16 v16, 0x1

    .line 221
    if-eq v14, v15, :cond_16

    .line 223
    move/from16 v14, v16

    .line 225
    goto :goto_f

    .line 226
    :cond_16
    const/4 v14, 0x0

    .line 227
    :goto_f
    and-int/lit8 v15, v3, 0x1

    .line 229
    invoke-interface {v9, v14, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 232
    move-result v14

    .line 233
    if-eqz v14, :cond_1c

    .line 235
    if-eqz v5, :cond_17

    .line 237
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 239
    move-object v6, v5

    .line 240
    :cond_17
    if-eqz v7, :cond_18

    .line 242
    move/from16 v5, v16

    .line 244
    goto :goto_10

    .line 245
    :cond_18
    move v5, v8

    .line 246
    :goto_10
    move-object v7, v6

    .line 247
    if-eqz v10, :cond_19

    .line 249
    move/from16 v6, v16

    .line 251
    goto :goto_11

    .line 252
    :cond_19
    move v6, v11

    .line 253
    :goto_11
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 256
    move-result v8

    .line 257
    if-eqz v8, :cond_1a

    .line 259
    const/4 v8, -0x1

    .line 260
    const-string v10, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)"

    .line 262
    invoke-static {v0, v3, v8, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 265
    :cond_1a
    and-int/lit8 v0, v3, 0xe

    .line 267
    const v8, 0xc06000

    .line 270
    or-int/2addr v0, v8

    .line 271
    and-int/lit8 v8, v3, 0x70

    .line 273
    or-int/2addr v0, v8

    .line 274
    and-int/lit16 v8, v3, 0x380

    .line 276
    or-int/2addr v0, v8

    .line 277
    and-int/lit16 v8, v3, 0x1c00

    .line 279
    or-int/2addr v0, v8

    .line 280
    shl-int/lit8 v8, v3, 0x3

    .line 282
    const/high16 v10, 0x70000

    .line 284
    and-int/2addr v10, v8

    .line 285
    or-int/2addr v0, v10

    .line 286
    const/high16 v10, 0x380000

    .line 288
    and-int/2addr v8, v10

    .line 289
    or-int/2addr v0, v8

    .line 290
    const/high16 v8, 0xe000000

    .line 292
    shl-int/lit8 v3, v3, 0x6

    .line 294
    and-int/2addr v3, v8

    .line 295
    or-int v10, v0, v3

    .line 297
    const/4 v4, 0x0

    .line 298
    move-object v3, v7

    .line 299
    const/4 v7, 0x0

    .line 300
    const/4 v11, 0x0

    .line 301
    move-object v0, v1

    .line 302
    move-object v8, v13

    .line 303
    move-object/from16 v1, p1

    .line 305
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/i90;->x(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 308
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_1b

    .line 314
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 317
    :cond_1b
    move-object v4, v3

    .line 318
    goto :goto_12

    .line 319
    :cond_1c
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 322
    move-object v4, v6

    .line 323
    move v5, v8

    .line 324
    move v6, v11

    .line 325
    :goto_12
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 328
    move-result-object v10

    .line 329
    if-eqz v10, :cond_1d

    .line 331
    new-instance v0, Landroidx/compose/material3/c90;

    .line 333
    move-object/from16 v1, p0

    .line 335
    move-object/from16 v2, p1

    .line 337
    move-object/from16 v3, p2

    .line 339
    move-object/from16 v7, p6

    .line 341
    move/from16 v9, p9

    .line 343
    move v8, v12

    .line 344
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/c90;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;II)V

    .line 347
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 349
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 352
    :cond_1d
    return-void
.end method

.method private static final z(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/i90;->y(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method
