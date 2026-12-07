package androidx.compose.material3;

import androidx.compose.animation.core.n3;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.h0;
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
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\u001an\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0080\u0001\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u008a\u0001\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001av\u0010$\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b$\u0010%\u001ax\u0010'\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b'\u0010(\u001a\u009a\u0001\u0010.\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b.\u0010/\u001a\u009c\u0001\u00100\u001a\u00020\u0004*\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b0\u00101\u001a-\u00106\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\f2\b\b\u0002\u00103\u001a\u00020\f2\b\b\u0002\u00105\u001a\u000204H\u0007¢\u0006\u0004\b6\u00107\u001a-\u00108\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\f2\b\b\u0002\u00103\u001a\u00020\f2\b\b\u0002\u00105\u001a\u000204H\u0007¢\u0006\u0004\b8\u00109\u001a#\u0010<\u001a\u00020\n*\u00020\n2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\fH\u0001¢\u0006\u0004\b<\u0010=\u001a!\u0010@\u001a\u00020\n*\u00020\n2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0>H\u0000¢\u0006\u0004\b@\u0010A\u001a'\u0010H\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0000¢\u0006\u0004\bH\u0010I\u001aT\u0010T\u001a\u00020\n*\u00020\n2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020O2\u0019\u0010S\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0006\u0012\u0004\u0018\u00010R0\u0002¢\u0006\u0002\b\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\bT\u0010U\"\u001a\u0010Y\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010@\u001a\u0004\bW\u0010X\"\u001a\u0010\\\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010@\u001a\u0004\b[\u0010X\"\u001a\u0010_\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010@\u001a\u0004\b^\u0010X\"\u0014\u0010a\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010@\"\u0014\u0010c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010@\"\u001a\u0010i\u001a\u00020d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u001a\u0010l\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010@\u001a\u0004\bk\u0010X\"\u001a\u0010o\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010@\u001a\u0004\bn\u0010X\"\u0014\u0010q\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010@\"\u0014\u0010s\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010@\"\u001a\u0010v\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010@\u001a\u0004\bu\u0010X\"\u001a\u0010y\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010@\u001a\u0004\bx\u0010X¨\u0006|²\u0006\f\u0010z\u001a\u00020B8\nX\u008a\u0084\u0002²\u0006\f\u0010{\u001a\u00020B8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/window/v;", "positionProvider", "Lkotlin/Function1;", "Landroidx/compose/material3/l90;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "tooltip", "Landroidx/compose/material3/o90;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "focusable", "enableUserInput", "Lkotlin/Function0;", "content", "y", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "onDismissRequest", "w", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "hasAction", "x", "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/o90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/m;", "caretSize", "Landroidx/compose/ui/unit/i;", "maxWidth", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "contentColor", "containerColor", "tonalElevation", "shadowElevation", "n", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JFLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "caretShape", "m", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "title", "action", "Landroidx/compose/material3/dt;", "colors", "text", "s", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JFLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "r", "(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/dt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "initialIsVisible", "isPersistent", "Landroidx/compose/foundation/a5;", "mutatorMutex", "S", "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/o90;", "D", "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/material3/o90;", "subheadExists", "actionExists", "T", "(Landroidx/compose/ui/g0;ZZ)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/n3;", "transition", "F", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/n3;)Landroidx/compose/ui/g0;", "", "tooltipWidth", "", "screenWidthPx", "Lo0/j;", "anchorBounds", "G", "(FILo0/j;)F", "Landroidx/compose/runtime/e5;", "Landroidx/compose/ui/graphics/v3;", "transformationMatrix", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/v;", "windowContainerSize", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/j0;", "getAnchorLayoutCoordinates", "P", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/unit/e;JLkotlin/jvm/functions/Function1;Landroidx/compose/ui/window/v;)Landroidx/compose/ui/g0;", "a", "M", "()F", "SpacingBetweenTooltipAndAnchor", "b", "N", "TooltipMinHeight", "c", "O", "TooltipMinWidth", "d", "PlainTooltipVerticalPadding", "e", "PlainTooltipHorizontalPadding", "Landroidx/compose/foundation/layout/g8;", "f", "Landroidx/compose/foundation/layout/g8;", "K", "()Landroidx/compose/foundation/layout/g8;", "PlainTooltipContentPadding", "g", "L", "RichTooltipHorizontalPadding", "h", "J", "HeightToSubheadFirstLine", "i", "HeightFromSubheadToTextFirstLine", "j", "TextBottomPadding", "k", "I", "ActionLabelMinHeight", "l", "H", "ActionLabelBottomPadding", "scale", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1654:1\n1282#2,6:1655\n1282#2,6:1661\n1282#2,6:1671\n1282#2,6:1679\n1282#2,6:1685\n1282#2,6:1691\n1282#2,6:1699\n1282#2,6:1705\n1282#2,6:1711\n113#3:1667\n113#3:1668\n113#3:1669\n113#3:1670\n113#3:1751\n113#3:1752\n113#3:1753\n113#3:1754\n113#3:1755\n113#3:1756\n113#3:1757\n113#3:1758\n113#3:1759\n113#3:1760\n113#3:1761\n75#4:1677\n75#4:1678\n75#4:1697\n75#4:1698\n110#5:1717\n54#6:1718\n59#6:1720\n85#7:1719\n90#7:1721\n53#7,3:1723\n53#7,3:1727\n53#7,3:1731\n53#7,3:1735\n53#7,3:1739\n53#7,3:1743\n60#7:1747\n70#7:1750\n30#8:1722\n30#8:1726\n30#8:1730\n30#8:1734\n30#8:1738\n30#8:1742\n65#9:1746\n69#9:1749\n22#10:1748\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n313#1:1655,6\n314#1:1661,6\n435#1:1671,6\n443#1:1679,6\n448#1:1685,6\n547#1:1691,6\n555#1:1699,6\n560#1:1705,6\n963#1:1711,6\n386#1:1667\n387#1:1668\n428#1:1669\n429#1:1670\n1641#1:1751\n1642#1:1752\n1643#1:1753\n1644#1:1754\n1645#1:1755\n1648#1:1756\n1649#1:1757\n1650#1:1758\n1651#1:1759\n1652#1:1760\n1653#1:1761\n436#1:1677\n437#1:1678\n548#1:1697\n549#1:1698\n1263#1:1717\n1330#1:1718\n1331#1:1720\n1330#1:1719\n1331#1:1721\n1405#1:1723,3\n1418#1:1727,3\n1440#1:1731,3\n1462#1:1735,3\n1465#1:1739,3\n1472#1:1743,3\n1477#1:1747\n1477#1:1750\n1405#1:1722\n1418#1:1726\n1440#1:1730\n1462#1:1734\n1465#1:1738\n1472#1:1742\n1477#1:1746\n1477#1:1749\n1477#1:1748\n*E\n"})
public final class i90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f22866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f22867b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f22869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f22870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f22871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f22872g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f22874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f22875j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f22877l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f22868c = 40;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f22873h = 28;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f22876k = 36;

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$PlainTooltip$4\n*L\n463#1:1655\n463#1:1656,9\n463#1:1695\n463#1:1665,6\n463#1:1680,3\n463#1:1689,2\n463#1:1694\n463#1:1671,9\n463#1:1691,3\n463#1:1683,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f22878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f22879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22880c;

        /* JADX WARN: Multi-variable type inference failed */
        a(float f10, long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f22878a = f10;
            this.f22879b = j10;
            this.f22880c = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1573998995, i10, -1, "androidx.compose.material3.PlainTooltip.<anonymous> (Tooltip.kt:462)");
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.A(androidx.compose.ui.g0.O, i90.O(), i90.N(), this.f22878a, 0.0f, 8, null), i90.K());
            long j10 = this.f22879b;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22880c;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(ma0.e(c0.a2.f66664a.d(), h0Var, 6))}, function2, h0Var, androidx.compose.runtime.h6.f30453i);
            h0Var.y();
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

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$RichTooltip$4\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,1654:1\n87#2:1655\n84#2,9:1656\n94#2:1818\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n79#3,6:1702\n86#3,3:1717\n89#3,2:1726\n93#3:1731\n79#3,6:1743\n86#3,3:1758\n89#3,2:1767\n93#3:1772\n79#3,6:1784\n86#3,3:1799\n89#3,2:1808\n93#3:1813\n93#3:1817\n347#4,9:1671\n356#4:1691\n347#4,9:1708\n356#4,3:1728\n347#4,9:1749\n356#4,3:1769\n347#4,9:1790\n356#4,3:1810\n357#4,2:1815\n4206#5,6:1683\n4206#5,6:1720\n4206#5,6:1761\n4206#5,6:1802\n70#6:1692\n67#6,9:1693\n77#6:1732\n70#6:1733\n67#6,9:1734\n77#6:1773\n70#6:1774\n67#6,9:1775\n77#6:1814\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$RichTooltip$4\n*L\n584#1:1655\n584#1:1656,9\n584#1:1818\n584#1:1665,6\n584#1:1680,3\n584#1:1689,2\n586#1:1702,6\n586#1:1717,3\n586#1:1726,2\n586#1:1731\n594#1:1743,6\n594#1:1758,3\n594#1:1767,2\n594#1:1772\n602#1:1784,6\n602#1:1799,3\n602#1:1808,2\n602#1:1813\n584#1:1817\n584#1:1671,9\n584#1:1691\n586#1:1708,9\n586#1:1728,3\n594#1:1749,9\n594#1:1769,3\n602#1:1790,9\n602#1:1810,3\n584#1:1815,2\n584#1:1683,6\n586#1:1720,6\n594#1:1761,6\n602#1:1802,6\n586#1:1692\n586#1:1693,9\n586#1:1732\n594#1:1733\n594#1:1734,9\n594#1:1773\n602#1:1774\n602#1:1775,9\n602#1:1814\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ dt f22883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22884d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, dt dtVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23) {
            this.f22881a = function2;
            this.f22882b = function22;
            this.f22883c = dtVar;
            this.f22884d = function23;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1249811482, i10, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:579)");
            }
            c0.e2 e2Var = c0.e2.f67034a;
            androidx.compose.ui.text.v4 v4VarE = ma0.e(e2Var.d(), h0Var, 6);
            androidx.compose.ui.text.v4 v4VarE2 = ma0.e(e2Var.j(), h0Var, 6);
            androidx.compose.ui.text.v4 v4VarE3 = ma0.e(e2Var.l(), h0Var, 6);
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(aVar, i90.L(), 0.0f, 2, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22881a;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f22882b;
            dt dtVar = this.f22883c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f22884d;
            t.n nVarY = androidx.compose.foundation.layout.t.f10416a.y();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(nVarY, aVar2.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarU);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            if (function2 == null) {
                h0Var.N(112051624);
            } else {
                h0Var.N(112051625);
                androidx.compose.ui.g0 g0VarK = androidx.compose.foundation.layout.c.k(aVar, i90.J(), 0.0f, 2, null);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarK);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B2);
                } else {
                    h0Var.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(dtVar.f())), q50.I().e(v4VarE2)}, function2, h0Var, androidx.compose.runtime.h6.f30453i);
                h0Var.y();
                Unit unit = Unit.f107790a;
            }
            h0Var.J();
            androidx.compose.ui.g0 g0VarT = i90.T(aVar, function2 != null, function22 != null);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarT);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B3);
            } else {
                h0Var.v();
            }
            Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK2, h0Var, z0VarU3);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0Var, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN3, aVar3.g());
            androidx.compose.runtime.h6[] h6VarArr = {f7.a().e(androidx.compose.ui.graphics.h2.n(dtVar.e())), q50.I().e(v4VarE3)};
            int i11 = androidx.compose.runtime.h6.f30453i;
            androidx.compose.runtime.y0.g(h6VarArr, function23, h0Var, i11);
            h0Var.y();
            if (function22 == null) {
                h0Var.N(112784836);
            } else {
                h0Var.N(112784837);
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.n(aVar, i90.I(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, i90.H(), 7, null);
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0Var.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0Var, g0VarW);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B4);
                } else {
                    h0Var.v();
                }
                Function2 function2A4 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK3, h0Var, z0VarU4);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0Var, iJ4, function2A4);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN4, aVar3.g());
                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(dtVar.c())), q50.I().e(v4VarE)}, function22, h0Var, i11);
                h0Var.y();
                Unit unit2 = Unit.f107790a;
            }
            h0Var.J();
            h0Var.y();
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

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n70#2:1655\n67#2,9:1656\n77#2:1695\n79#3,6:1665\n86#3,3:1680\n89#3,2:1689\n93#3:1694\n347#4,9:1671\n356#4,3:1691\n4206#5,6:1683\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$3\n*L\n322#1:1655\n322#1:1656,9\n322#1:1695\n322#1:1665,6\n322#1:1680,3\n322#1:1689,2\n322#1:1694\n322#1:1671,9\n322#1:1691,3\n322#1:1683,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n3<Boolean> f22885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<l90, androidx.compose.runtime.h0, Integer, Unit> f22886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n90 f22887c;

        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.animation.core.n3<Boolean> n3Var, Function3<? super l90, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, n90 n90Var) {
            this.f22885a = n3Var;
            this.f22886b = function3;
            this.f22887c = n90Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-527401546, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:321)");
            }
            androidx.compose.ui.g0 g0VarF = i90.F(androidx.compose.ui.g0.O, this.f22885a);
            Function3<l90, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f22886b;
            n90 n90Var = this.f22887c;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            function3.r(n90Var, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 6));
            h0Var.y();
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

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1654:1\n1282#2,6:1655\n70#3:1661\n67#3,9:1662\n77#3:1701\n79#4,6:1671\n86#4,3:1686\n89#4,2:1695\n93#4:1700\n347#5,9:1677\n356#5,3:1697\n4206#6,6:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$TooltipBox$wrappedContent$1\n*L\n317#1:1655,6\n317#1:1661\n317#1:1662,9\n317#1:1701\n317#1:1671,6\n317#1:1686,3\n317#1:1695,2\n317#1:1700\n317#1:1677,9\n317#1:1697,3\n317#1:1689,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.layout.j0> f22888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22889b;

        /* JADX WARN: Multi-variable type inference failed */
        d(androidx.compose.runtime.e5<androidx.compose.ui.layout.j0> e5Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f22888a = e5Var;
            this.f22889b = function2;
        }

        public static Unit d(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
            e5Var.setValue(j0Var);
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
            e5Var.setValue(j0Var);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-23901870, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:316)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            final androidx.compose.runtime.e5<androidx.compose.ui.layout.j0> e5Var = this.f22888a;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.j90
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        e5Var.setValue((androidx.compose.ui.layout.j0) obj);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.x1.a(aVar, (Function1) objR0);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22889b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Tooltip.kt\nandroidx/compose/material3/TooltipKt\n*L\n1#1,110:1\n1264#2,3:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n3 f22890b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(androidx.compose.animation.core.n3 n3Var) {
            super(1);
            this.f22890b = n3Var;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("animateTooltip");
            n2Var.b().c("transition", this.f22890b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1654:1\n1925#2:1655\n1832#2,7:1656\n1925#2:1663\n1832#2,7:1664\n85#3:1671\n85#3:1672\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n*L\n1272#1:1655\n1272#1:1656,7\n1280#1:1663\n1280#1:1664,7\n1272#1:1671\n1280#1:1672\n*E\n"})
    static final class f implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n3<Boolean> f22891a;

        /* JADX INFO: compiled from: Tooltip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function3<n3.b<Boolean>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<Float> f22892a;

            a(androidx.compose.animation.core.z0<Float> z0Var) {
                this.f22892a = z0Var;
            }

            @androidx.compose.runtime.q
            public final androidx.compose.animation.core.z0<Float> d(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
                h0Var.N(-281714272);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-281714272, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1280)");
                }
                androidx.compose.animation.core.z0<Float> z0Var = this.f22892a;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return z0Var;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                return d(bVar, h0Var, num.intValue());
            }
        }

        /* JADX INFO: compiled from: Tooltip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b implements Function3<n3.b<Boolean>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.z0<Float> f22893a;

            b(androidx.compose.animation.core.z0<Float> z0Var) {
                this.f22893a = z0Var;
            }

            @androidx.compose.runtime.q
            public final androidx.compose.animation.core.z0<Float> d(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
                h0Var.N(386845748);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(386845748, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1272)");
                }
                androidx.compose.animation.core.z0<Float> z0Var = this.f22893a;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var.J();
                return z0Var;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<Boolean> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                return d(bVar, h0Var, num.intValue());
            }
        }

        f(androidx.compose.animation.core.n3<Boolean> n3Var) {
            this.f22891a = n3Var;
        }

        private static final float e(androidx.compose.runtime.d9<Float> d9Var) {
            return d9Var.getValue().floatValue();
        }

        private static final float h(androidx.compose.runtime.d9<Float> d9Var) {
            return d9Var.getValue().floatValue();
        }

        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            h0Var.N(-1498516085);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1498516085, i10, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:1268)");
            }
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastSpatial, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0Var, 6);
            androidx.compose.animation.core.n3<Boolean> n3Var = this.f22891a;
            b bVar = new b(z0VarB);
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            boolean zBooleanValue = ((Boolean) n3Var.p()).booleanValue();
            h0Var.N(-1553362193);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f10 = zBooleanValue ? 1.0f : 0.8f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf = Float.valueOf(f10);
            boolean zBooleanValue2 = ((Boolean) n3Var.y()).booleanValue();
            h0Var.N(-1553362193);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)");
            }
            float f11 = zBooleanValue2 ? 1.0f : 0.8f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            androidx.compose.runtime.d9 d9VarB = androidx.compose.animation.core.y3.B(n3Var, fValueOf, Float.valueOf(f11), bVar.r(n3Var.w(), h0Var, 0), b4VarP, "tooltip transition: scaling", h0Var, n.c.f61245m);
            androidx.compose.animation.core.n3<Boolean> n3Var2 = this.f22891a;
            a aVar = new a(z0VarB2);
            androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
            boolean zBooleanValue3 = ((Boolean) n3Var2.p()).booleanValue();
            h0Var.N(2073045083);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f12 = zBooleanValue3 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            Float fValueOf2 = Float.valueOf(f12);
            boolean zBooleanValue4 = ((Boolean) n3Var2.y()).booleanValue();
            h0Var.N(2073045083);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)");
            }
            float f13 = zBooleanValue4 ? 1.0f : 0.0f;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            androidx.compose.ui.g0 g0VarG = androidx.compose.ui.graphics.i3.g(g0Var, e(d9VarB), ((Number) ((n3.d) d9VarB).getValue()).floatValue(), h(androidx.compose.animation.core.y3.B(n3Var2, fValueOf2, Float.valueOf(f13), aVar.r(n3Var2.w(), h0Var, 0), b4VarP2, "tooltip transition: alpha", h0Var, n.c.f61245m)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarG;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    static {
        float f10 = 4;
        f22866a = f10;
        float f11 = 24;
        f22867b = f11;
        f22869d = f10;
        float f12 = 8;
        f22870e = f12;
        f22871f = androidx.compose.foundation.layout.d8.g(f12, f10);
        float f13 = 16;
        f22872g = f13;
        f22874i = f11;
        f22875j = f13;
        f22877l = f12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.ui.window.v vVar, Function3 function3, o90 o90Var, androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, boolean z11, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        w(vVar, function3, o90Var, g0Var, function0, z10, z11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.layout.j0 B(androidx.compose.runtime.e5 e5Var) {
        return (androidx.compose.ui.layout.j0) e5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.window.v vVar, Function3 function3, o90 o90Var, androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, boolean z11, boolean z12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(vVar, function3, o90Var, g0Var, function0, z10, z11, z12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    @af
    public static final o90 D(boolean z10, boolean z11, @qd.l androidx.compose.foundation.a5 a5Var) {
        return new p90(z10, z11, a5Var);
    }

    public static o90 E(boolean z10, boolean z11, androidx.compose.foundation.a5 a5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            a5Var = androidx.compose.material3.internal.t0.f23489a.a();
        }
        return new p90(z10, z11, a5Var);
    }

    @qd.l
    public static final androidx.compose.ui.g0 F(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.animation.core.n3<Boolean> n3Var) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new e(n3Var) : androidx.compose.ui.platform.l2.b(), new f(n3Var));
    }

    public static final float G(float f10, int i10, @qd.l o0.j jVar) {
        float fMin;
        float fT = jVar.t();
        float fX = jVar.x();
        float f11 = 2;
        float f12 = (fT + fX) / f11;
        float f13 = i10;
        if (f10 >= f13) {
            return f12;
        }
        float f14 = f10 / f11;
        if (f12 - f14 < 0.0f) {
            fMin = Math.max(f10 - f13, -fT);
        } else {
            if (f12 + f14 <= f13) {
                return f14;
            }
            fMin = Math.min(f10 - fX, 0.0f);
        }
        return fMin + f12;
    }

    public static final float H() {
        return f22877l;
    }

    public static final float I() {
        return f22876k;
    }

    public static final float J() {
        return f22873h;
    }

    @qd.l
    public static final androidx.compose.foundation.layout.g8 K() {
        return f22871f;
    }

    public static final float L() {
        return f22872g;
    }

    public static final float M() {
        return f22866a;
    }

    public static final float N() {
        return f22867b;
    }

    public static final float O() {
        return f22868c;
    }

    private static final androidx.compose.ui.g0 P(androidx.compose.ui.g0 g0Var, final androidx.compose.runtime.e5<androidx.compose.ui.graphics.v3> e5Var, final androidx.compose.ui.unit.e eVar, final long j10, final Function1<? super androidx.compose.ui.layout.h1, ? extends androidx.compose.ui.layout.j0> function1, final androidx.compose.ui.window.v vVar) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.b90
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return i90.Q(j10, function1, eVar, vVar, e5Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0128, code lost:
    
        r7 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[PHI: r25 r26
      0x0090: PHI (r25v3 float) = (r25v1 float), (r25v4 float), (r25v4 float), (r25v4 float) binds: [B:32:0x00b5, B:29:0x00a9, B:26:0x00a1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r26v2 char) = (r26v0 char), (r26v3 char), (r26v3 char), (r26v3 char) binds: [B:32:0x00b5, B:29:0x00a9, B:26:0x00a1, B:21:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.ui.layout.g1 Q(long j10, Function1 function1, androidx.compose.ui.unit.e eVar, androidx.compose.ui.window.v vVar, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        char c10;
        float f10;
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        int iW1 = t2VarZ0.w1();
        int iT1 = t2VarZ0.t1();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        float f11 = iW1;
        float f12 = iT1;
        androidx.compose.ui.layout.j0 j0Var = (androidx.compose.ui.layout.j0) function1.invoke(h1Var);
        if (j0Var != null) {
            int iF8 = eVar.f8(f22866a);
            o0.j jVarD = androidx.compose.ui.layout.k0.d(j0Var, true);
            float fB = jVarD.B();
            float fJ = jVarD.j();
            float fX = jVarD.x();
            float fT = jVarD.t();
            boolean z10 = vVar instanceof k90;
            if (z10) {
                f10 = 0.0f;
                int iF = ((k90) vVar).f();
                t80.f27559b.getClass();
                c10 = ' ';
                if (iF == t80.f27562e || iF == t80.f27563f || iF == t80.f27564g || iF == t80.f27565h) {
                    f12 /= 2;
                } else if (iF != t80.f27560c ? !(iF != t80.f27561d ? (fB - f12) - iF8 >= 0.0f : fJ + f12 + iF8 > i11) : (fB - f12) - iF8 < 0.0f) {
                    f12 = f10;
                }
                if (z10) {
                    jFloatToRawIntBits = Float.floatToRawIntBits(G(f11, i10, jVarD));
                    iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                } else {
                    int iF2 = ((k90) vVar).f();
                    t80.f27559b.getClass();
                    if (iF2 == t80.f27562e) {
                        jFloatToRawIntBits = Float.floatToRawIntBits((fT - ((float) iF8)) - f11 < f10 ? f10 : f11);
                        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    } else if (iF2 == t80.f27563f) {
                        jFloatToRawIntBits = Float.floatToRawIntBits((fX + ((float) iF8)) + f11 > ((float) i10) ? f11 : f10);
                        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    } else if (iF2 == t80.f27564g) {
                        float f13 = h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr ? f10 : f10;
                        jFloatToRawIntBits = Float.floatToRawIntBits(f13);
                        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    } else if (iF2 == t80.f27565h) {
                        jFloatToRawIntBits = Float.floatToRawIntBits((h1Var.getLayoutDirection() != androidx.compose.ui.unit.x.Ltr ? (fT - ((float) iF8)) - f11 >= f10 : (fX + ((float) iF8)) + f11 > ((float) i10)) ? f11 : f10);
                        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    } else {
                        jFloatToRawIntBits = Float.floatToRawIntBits(G(f11, i10, jVarD));
                        iFloatToRawIntBits = Float.floatToRawIntBits(f12);
                    }
                }
                long j11 = (jFloatToRawIntBits << c10) | (((long) iFloatToRawIntBits) & 4294967295L);
                float[] fArrC = androidx.compose.ui.graphics.v3.c(null, 1, null);
                androidx.compose.ui.graphics.v3.z(fArrC, Float.intBitsToFloat((int) (j11 >> c10)), Float.intBitsToFloat((int) (j11 & 4294967295L)), 0.0f, 4, null);
                if (!z10) {
                    int iF3 = ((k90) vVar).f();
                    t80.f27559b.getClass();
                    if (iF3 == t80.f27562e) {
                        if ((fT - iF8) - f11 < f10) {
                            androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                        } else {
                            androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                        }
                    } else if (iF3 == t80.f27563f) {
                        if (fX + iF8 + f11 > i10) {
                            androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                        } else {
                            androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                        }
                    } else if (iF3 == t80.f27564g) {
                        if (h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                            if ((fT - iF8) - f11 < f10) {
                                androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                            } else {
                                androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                            }
                        } else if (fX + iF8 + f11 > i10) {
                            androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                        } else {
                            androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                        }
                    } else if (iF3 == t80.f27565h) {
                        if (h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
                            if (fX + iF8 + f11 > i10) {
                                androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                            } else {
                                androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                            }
                        } else if ((fT - iF8) - f11 < f10) {
                            androidx.compose.ui.graphics.v3.r(fArrC, 90.0f);
                        } else {
                            androidx.compose.ui.graphics.v3.r(fArrC, -90.0f);
                        }
                    } else if (f12 == f10) {
                        androidx.compose.ui.graphics.v3.p(fArrC, 180.0f);
                    }
                } else if (f12 == f10) {
                    androidx.compose.ui.graphics.v3.p(fArrC, 180.0f);
                }
                e5Var.setValue(androidx.compose.ui.graphics.v3.a(fArrC));
            } else {
                c10 = ' ';
                f10 = 0.0f;
                if ((fB - f12) - iF8 < 0.0f) {
                }
                if (z10) {
                }
                long j112 = (jFloatToRawIntBits << c10) | (((long) iFloatToRawIntBits) & 4294967295L);
                float[] fArrC2 = androidx.compose.ui.graphics.v3.c(null, 1, null);
                androidx.compose.ui.graphics.v3.z(fArrC2, Float.intBitsToFloat((int) (j112 >> c10)), Float.intBitsToFloat((int) (j112 & 4294967295L)), 0.0f, 4, null);
                if (!z10) {
                }
                e5Var.setValue(androidx.compose.ui.graphics.v3.a(fArrC2));
            }
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new Function1() { // from class: androidx.compose.material3.g90
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i90.R(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final o90 S(boolean z10, boolean z11, @qd.m androidx.compose.foundation.a5 a5Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            a5Var = androidx.compose.material3.internal.t0.f23489a.a();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1413230530, i10, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:962)");
        }
        boolean z12 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z11)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(a5Var)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new p90(z10, z11, a5Var);
            h0Var.h0(objR0);
        }
        p90 p90Var = (p90) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return p90Var;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 T(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, boolean z11) {
        return (z10 || z11) ? androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.c.k(g0Var, f22874i, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, f22875j, 7, null) : androidx.compose.foundation.layout.d8.u(g0Var, 0.0f, f22869d, 1, null);
    }

    public static androidx.compose.ui.layout.j0 b(l90 l90Var, androidx.compose.ui.layout.h1 h1Var) {
        return l90Var.c(h1Var);
    }

    public static androidx.compose.ui.layout.j0 e(l90 l90Var, androidx.compose.ui.layout.h1 h1Var) {
        return l90Var.c(h1Var);
    }

    public static androidx.compose.ui.layout.j0 j(androidx.compose.runtime.e5 e5Var) {
        return (androidx.compose.ui.layout.j0) e5Var.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final l90 l90Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, @qd.m androidx.compose.ui.graphics.j5 j5Var2, long j10, long j11, float f11, float f12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i14;
        float fJ;
        androidx.compose.ui.graphics.j5 j5VarH;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final float f13;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final androidx.compose.ui.graphics.j5 j5Var5;
        final float f14;
        final long j12;
        final long j13;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        long jI;
        long jG;
        float f16;
        float f17;
        float f18;
        int i20;
        long j14;
        long j15;
        int i21;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var6;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-343758958);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 1;
        if (i22 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 2;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    j5Var3 = j5Var;
                    i12 |= h0VarA0.M(j5Var3) ? 256 : 128;
                }
                i14 = i11 & 4;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        fJ = f10;
                        i12 |= h0VarA0.R(fJ) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 8) == 0) {
                            j5VarH = j5Var2;
                            int i23 = h0VarA0.M(j5VarH) ? 16384 : 8192;
                            i12 |= i23;
                        } else {
                            j5VarH = j5Var2;
                        }
                        i12 |= i23;
                    } else {
                        j5VarH = j5Var2;
                    }
                    if ((i10 & n.c.f61245m) != 0) {
                        if ((i11 & 16) == 0) {
                            i15 = i22;
                            int i24 = h0VarA0.U(j10) ? 131072 : 65536;
                            i12 |= i24;
                        } else {
                            i15 = i22;
                        }
                        i12 |= i24;
                    } else {
                        i15 = i22;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= ((i11 & 32) == 0 && h0VarA0.U(j11)) ? 1048576 : 524288;
                    }
                    i16 = i11 & 64;
                    if (i16 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                    }
                    i17 = i11 & 128;
                    if (i17 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 256) != 0) {
                            i12 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                        }
                        i19 = i12;
                        if (h0VarA0.r((306783379 & i12) != 306783378, i19 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i15 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    j5Var3 = null;
                                }
                                if (i14 != 0) {
                                    fJ = v80.f28161a.j();
                                }
                                if ((i11 & 8) != 0) {
                                    i19 &= -57345;
                                    j5VarH = v80.f28161a.h(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    jI = v80.f28161a.i(h0VarA0, 6);
                                    i19 &= -458753;
                                } else {
                                    jI = j10;
                                }
                                if ((i11 & 32) != 0) {
                                    jG = v80.f28161a.g(h0VarA0, 6);
                                    i19 &= -3670017;
                                } else {
                                    jG = j11;
                                }
                                float f19 = i16 != 0 ? 0 : f11;
                                if (i18 != 0) {
                                    f17 = f19;
                                    f16 = 0;
                                } else {
                                    f16 = f12;
                                    f17 = f19;
                                }
                                f18 = fJ;
                                i20 = i19;
                                j14 = jI;
                                j15 = jG;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i19 &= -57345;
                                }
                                if ((i11 & 16) != 0) {
                                    i19 &= -458753;
                                }
                                if ((i11 & 32) != 0) {
                                    i19 &= -3670017;
                                }
                                j14 = j10;
                                j15 = j11;
                                f17 = f11;
                                f16 = f12;
                                f18 = fJ;
                                i20 = i19;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-343758958, i20, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:430)");
                            }
                            if (j5Var3 != null) {
                                h0VarA0.N(-1720477287);
                                Object objR0 = h0VarA0.r0();
                                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                                i21 = 57344;
                                if (objR0 == aVar.a()) {
                                    objR0 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.v3.a(androidx.compose.ui.graphics.v3.c(null, 1, null)), null, 2, null);
                                    h0VarA0.h0(objR0);
                                }
                                androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                long jC = ((androidx.compose.ui.platform.s5) h0VarA0.f0(androidx.compose.ui.platform.o1.H())).c();
                                g0.a aVar2 = androidx.compose.ui.g0.O;
                                boolean z10 = (i20 & 14) == 4 || ((i20 & 8) != 0 && h0VarA0.t0(l90Var));
                                Object objR02 = h0VarA0.r0();
                                if (z10 || objR02 == aVar.a()) {
                                    objR02 = new Function1() { // from class: androidx.compose.material3.w80
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return i90.e(l90Var, (androidx.compose.ui.layout.h1) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR02);
                                }
                                androidx.compose.ui.g0 g0VarW3 = P(aVar2, e5Var, eVar, jC, (Function1) objR02, l90Var.a()).w3(g0Var2);
                                boolean z11 = ((((i20 & 57344) ^ 24576) > 16384 && h0VarA0.M(j5VarH)) || (i20 & 24576) == 16384) | ((i20 & 896) == 256);
                                Object objR03 = h0VarA0.r0();
                                if (z11 || objR03 == aVar.a()) {
                                    objR03 = new u80(e5Var, j5VarH, j5Var3);
                                    h0VarA0.h0(objR03);
                                }
                                h0VarA0.J();
                                g0Var4 = g0VarW3;
                                j5Var6 = (u80) objR03;
                            } else {
                                i21 = 57344;
                                h0VarA0.N(-1719831991);
                                h0VarA0.J();
                                g0Var4 = g0Var2;
                                j5Var6 = j5VarH;
                            }
                            int i25 = i20 >> 9;
                            h0Var2 = h0VarA0;
                            t10.c(g0Var4, j5Var6, j15, 0L, f17, f16, null, androidx.compose.runtime.internal.a0.e(-1573998995, true, new a(f18, j14, function2), h0VarA0, 54), h0Var2, ((i20 >> 12) & 896) | 12582912 | (i25 & i21) | (i25 & org.objectweb.asm.w.f117652d), 72);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f14 = f18;
                            g0Var3 = g0Var2;
                            j5Var5 = j5Var3;
                            f15 = f17;
                            f13 = f16;
                            j12 = j14;
                            j5Var4 = j5VarH;
                            j13 = j15;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            f13 = f12;
                            g0Var3 = g0Var2;
                            j5Var4 = j5VarH;
                            j5Var5 = j5Var3;
                            f14 = fJ;
                            j12 = j10;
                            j13 = j11;
                            f15 = f11;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z80
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return i90.o(l90Var, g0Var3, j5Var5, f14, j5Var4, j12, j13, f15, f13, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i18 = i17;
                    if ((i11 & 256) != 0) {
                    }
                    i19 = i12;
                    if (h0VarA0.r((306783379 & i12) != 306783378, i19 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                fJ = f10;
                if ((i10 & 24576) != 0) {
                }
                if ((i10 & n.c.f61245m) != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                i17 = i11 & 128;
                if (i17 != 0) {
                }
                i18 = i17;
                if ((i11 & 256) != 0) {
                }
                i19 = i12;
                if (h0VarA0.r((306783379 & i12) != 306783378, i19 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            j5Var3 = j5Var;
            i14 = i11 & 4;
            if (i14 != 0) {
            }
            fJ = f10;
            if ((i10 & 24576) != 0) {
            }
            if ((i10 & n.c.f61245m) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            i17 = i11 & 128;
            if (i17 != 0) {
            }
            i18 = i17;
            if ((i11 & 256) != 0) {
            }
            i19 = i12;
            if (h0VarA0.r((306783379 & i12) != 306783378, i19 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 2;
        if (i13 == 0) {
        }
        j5Var3 = j5Var;
        i14 = i11 & 4;
        if (i14 != 0) {
        }
        fJ = f10;
        if ((i10 & 24576) != 0) {
        }
        if ((i10 & n.c.f61245m) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        i17 = i11 & 128;
        if (i17 != 0) {
        }
        i18 = i17;
        if ((i11 & 256) != 0) {
        }
        i19 = i12;
        if (h0VarA0.r((306783379 & i12) != 306783378, i19 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011d A[PHI: r19
      0x011d: PHI (r19v9 int) = (r19v4 int), (r19v6 int), (r19v7 int) binds: [B:102:0x011b, B:110:0x0131, B:109:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f11, float f12, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j13;
        int i13;
        float f13;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j14;
        int i14;
        int i15;
        final float f14;
        int i16;
        int i17;
        int i18;
        final androidx.compose.ui.g0 g0Var3;
        final long j15;
        final float f15;
        final androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.runtime.h0 h0Var2;
        final long j16;
        final long j17;
        final float f16;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j18;
        float fJ;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jI;
        long jG;
        long j19;
        androidx.compose.ui.graphics.j5 j5Var4;
        long j20;
        int i19;
        float f17;
        float f18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1881241092);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 2) == 0) {
                    j13 = j10;
                    int i21 = h0VarA0.U(j13) ? 256 : 128;
                    i12 |= i21;
                } else {
                    j13 = j10;
                }
                i12 |= i21;
            } else {
                j13 = j10;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f13 = f10;
                    i12 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 8) == 0) {
                        j5Var2 = j5Var;
                        int i22 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                        i12 |= i22;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i22;
                } else {
                    j5Var2 = j5Var;
                }
                if ((196608 & i10) == 0) {
                    j14 = j11;
                    i12 |= ((i11 & 16) == 0 && h0VarA0.U(j14)) ? 131072 : 65536;
                } else {
                    j14 = j11;
                }
                if ((1572864 & i10) == 0) {
                    i14 = i12 | (((i11 & 32) == 0 && h0VarA0.U(j12)) ? 1048576 : 524288);
                } else {
                    i14 = i12;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    i14 |= 12582912;
                    f14 = f11;
                } else {
                    f14 = f11;
                    if ((i10 & 12582912) == 0) {
                        i14 |= h0VarA0.R(f14) ? 8388608 : 4194304;
                    }
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                    if ((i10 & 100663296) == 0) {
                        i17 = i16;
                        i14 |= h0VarA0.R(f12) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    int i23 = 805306368;
                    if ((i11 & 256) != 0) {
                        i14 |= i23;
                    } else if ((i10 & 805306368) == 0) {
                        i23 = h0VarA0.t0(function2) ? 536870912 : 268435456;
                        i14 |= i23;
                    }
                    i18 = i14;
                    if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j15 = j13;
                        f15 = f13;
                        j5Var3 = j5Var2;
                        h0Var2 = h0VarA0;
                        j16 = j14;
                        j17 = j12;
                        f16 = f12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 2) != 0) {
                                androidx.compose.ui.unit.m.f37250b.getClass();
                                j18 = androidx.compose.ui.unit.m.f37252d;
                                i18 &= -897;
                            } else {
                                j18 = j13;
                            }
                            fJ = i13 != 0 ? v80.f28161a.j() : f13;
                            if ((i11 & 8) != 0) {
                                j5VarH = v80.f28161a.h(h0VarA0, 6);
                                i18 &= -57345;
                            } else {
                                j5VarH = j5Var2;
                            }
                            if ((i11 & 16) != 0) {
                                jI = v80.f28161a.i(h0VarA0, 6);
                                i18 &= -458753;
                            } else {
                                jI = j14;
                            }
                            if ((i11 & 32) != 0) {
                                jG = v80.f28161a.g(h0VarA0, 6);
                                i18 &= -3670017;
                            } else {
                                jG = j12;
                            }
                            float f19 = i15 != 0 ? 0 : f14;
                            if (i17 != 0) {
                                f14 = f19;
                                i19 = i18;
                                f17 = 0;
                                j19 = j18;
                                j5Var4 = j5VarH;
                                j20 = jG;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    f18 = f17;
                                } else {
                                    f18 = f17;
                                    androidx.compose.runtime.j0.Q(-1881241092, i19, -1, "androidx.compose.material3.PlainTooltip (Tooltip.kt:389)");
                                }
                                int i24 = 2147482750 & i19;
                                long j21 = j19;
                                float f20 = fJ;
                                long j22 = jI;
                                float f21 = f14;
                                float f22 = f18;
                                m(l90Var, g0Var4, v80.f28161a.b(j19), f20, j5Var4, j22, j20, f21, f22, function2, h0VarA0, i24, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                f14 = f21;
                                h0Var2 = h0VarA0;
                                f16 = f22;
                                j17 = j20;
                                j16 = j22;
                                f15 = f20;
                                j5Var3 = j5Var4;
                                j15 = j21;
                            } else {
                                f14 = f19;
                                j19 = j18;
                                j5Var4 = j5VarH;
                                j20 = jG;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i18 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i18 &= -57345;
                            }
                            if ((i11 & 16) != 0) {
                                i18 &= -458753;
                            }
                            if ((i11 & 32) != 0) {
                                i18 &= -3670017;
                            }
                            g0Var4 = g0Var2;
                            j19 = j13;
                            fJ = f13;
                            j5Var4 = j5Var2;
                            jI = j14;
                            j20 = j12;
                        }
                        i19 = i18;
                        f17 = f12;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i242 = 2147482750 & i19;
                        long j212 = j19;
                        float f202 = fJ;
                        long j222 = jI;
                        float f212 = f14;
                        float f222 = f18;
                        m(l90Var, g0Var4, v80.f28161a.b(j19), f202, j5Var4, j222, j20, f212, f222, function2, h0VarA0, i242, 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var4;
                        f14 = f212;
                        h0Var2 = h0VarA0;
                        f16 = f222;
                        j17 = j20;
                        j16 = j222;
                        f15 = f202;
                        j5Var3 = j5Var4;
                        j15 = j212;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f90
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return i90.q(l90Var, g0Var3, j15, f15, j5Var3, j16, j17, f14, f16, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i14 |= 100663296;
                i17 = i16;
                int i232 = 805306368;
                if ((i11 & 256) != 0) {
                }
                i18 = i14;
                if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f13 = f10;
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i16;
            int i2322 = 805306368;
            if ((i11 & 256) != 0) {
            }
            i18 = i14;
            if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        f13 = f10;
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i16;
        int i23222 = 805306368;
        if ((i11 & 256) != 0) {
        }
        i18 = i14;
        if (h0VarA0.r((i18 & 306783379) == 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(l90 l90Var, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, float f10, androidx.compose.ui.graphics.j5 j5Var2, long j10, long j11, float f11, float f12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(l90Var, g0Var, j5Var, f10, j5Var2, j10, j11, f11, f12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.layout.j0 p(l90 l90Var, androidx.compose.ui.layout.h1 h1Var) {
        return l90Var.c(h1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(l90 l90Var, androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f11, float f12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(l90Var, g0Var, j10, f10, j5Var, j11, j12, f11, f12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0102  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final l90 l90Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, @qd.m androidx.compose.ui.graphics.j5 j5Var2, @qd.m dt dtVar, float f11, float f12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i16;
        int i17;
        androidx.compose.ui.graphics.j5 j5VarK;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0Var2;
        final float f13;
        final dt dtVar2;
        final float f14;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final float f15;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var5;
        float fL;
        int i24;
        dt dtVarQ;
        float f16;
        int i25;
        float fG;
        float f17;
        int i26;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.ui.graphics.j5 j5Var6;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(236290785);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i27 = i12 & 1;
        if (i27 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 2;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function2;
                    i13 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i15 = i12 & 4;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    i16 = i12 & 8;
                    if (i16 == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            i13 |= h0VarA0.M(j5Var) ? 16384 : 8192;
                        }
                        i17 = i12 & 16;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.R(f10) ? 131072 : 65536;
                        }
                        if ((i10 & 1572864) == 0) {
                            j5VarK = j5Var2;
                            i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5VarK)) ? 1048576 : 524288;
                        } else {
                            j5VarK = j5Var2;
                        }
                        if ((i10 & 12582912) == 0) {
                            i13 |= ((i12 & 64) == 0 && h0VarA0.M(dtVar)) ? 8388608 : 4194304;
                        }
                        i18 = i12 & 128;
                        if (i18 != 0) {
                            i13 |= 100663296;
                        } else {
                            if ((i10 & 100663296) == 0) {
                                i19 = i18;
                                i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i20 = i12 & 256;
                            if (i20 != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i21 = i20;
                                    i13 |= h0VarA0.R(f12) ? 536870912 : 268435456;
                                }
                                if ((i12 & 512) != 0) {
                                    i22 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    i22 = i11 | (h0VarA0.t0(function23) ? 4 : 2);
                                } else {
                                    i22 = i11;
                                }
                                i23 = i13;
                                if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        g0Var4 = i27 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if (i14 != 0) {
                                            function24 = null;
                                        }
                                        if (i15 != 0) {
                                            function25 = null;
                                        }
                                        j5Var5 = i16 != 0 ? null : j5Var;
                                        fL = i17 != 0 ? v80.f28161a.l() : f10;
                                        if ((i12 & 32) != 0) {
                                            j5VarK = v80.f28161a.k(h0VarA0, 6);
                                            i24 = i23 & (-3670017);
                                        } else {
                                            i24 = i23;
                                        }
                                        if ((i12 & 64) != 0) {
                                            dtVarQ = v80.f28161a.q(h0VarA0, 6);
                                            i24 &= -29360129;
                                        } else {
                                            dtVarQ = dtVar;
                                        }
                                        float fA = i19 != 0 ? c0.e0.f67017a.a() : f11;
                                        if (i21 != 0) {
                                            fG = c0.e2.f67034a.g();
                                            i25 = 12582912;
                                            f16 = fA;
                                            h0VarA0.i0();
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.Q(236290785, i24, i22, "androidx.compose.material3.RichTooltip (Tooltip.kt:542)");
                                            }
                                            if (j5Var5 == null) {
                                                h0VarA0.N(-111951894);
                                                Object objR0 = h0VarA0.r0();
                                                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                                                i26 = 57344;
                                                if (objR0 == aVar.a()) {
                                                    f17 = fL;
                                                    objR0 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.v3.a(androidx.compose.ui.graphics.v3.c(null, 1, null)), null, 2, null);
                                                    h0VarA0.h0(objR0);
                                                } else {
                                                    f17 = fL;
                                                }
                                                androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                                                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                                long jC = ((androidx.compose.ui.platform.s5) h0VarA0.f0(androidx.compose.ui.platform.o1.H())).c();
                                                g0.a aVar2 = androidx.compose.ui.g0.O;
                                                boolean z10 = (i24 & 14) == 4 || ((i24 & 8) != 0 && h0VarA0.t0(l90Var));
                                                Object objR02 = h0VarA0.r0();
                                                if (z10 || objR02 == aVar.a()) {
                                                    objR02 = new Function1() { // from class: androidx.compose.material3.d90
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return i90.b(l90Var, (androidx.compose.ui.layout.h1) obj);
                                                        }
                                                    };
                                                    h0VarA0.h0(objR02);
                                                }
                                                androidx.compose.ui.g0 g0VarW3 = P(aVar2, e5Var, eVar, jC, (Function1) objR02, l90Var.a()).w3(g0Var4);
                                                boolean z11 = ((((3670016 & i24) ^ 1572864) > 1048576 && h0VarA0.M(j5VarK)) || (i24 & 1572864) == 1048576) | ((i24 & 57344) == 16384);
                                                Object objR03 = h0VarA0.r0();
                                                if (z11 || objR03 == aVar.a()) {
                                                    objR03 = new u80(e5Var, j5VarK, j5Var5);
                                                    h0VarA0.h0(objR03);
                                                }
                                                h0VarA0.J();
                                                g0Var5 = g0VarW3;
                                                j5Var6 = (u80) objR03;
                                            } else {
                                                f17 = fL;
                                                i26 = 57344;
                                                h0VarA0.N(-111306598);
                                                h0VarA0.J();
                                                g0Var5 = g0Var4;
                                                j5Var6 = j5VarK;
                                            }
                                            float f18 = f17;
                                            androidx.compose.ui.g0 g0Var6 = g0Var4;
                                            int i28 = i24 >> 12;
                                            h0Var2 = h0VarA0;
                                            t10.c(androidx.compose.foundation.layout.u9.A(g0Var5, f22868c, f22867b, f17, 0.0f, 8, null), j5Var6, dtVarQ.d(), 0L, f16, fG, null, androidx.compose.runtime.internal.a0.e(-1249811482, true, new b(function24, function25, dtVarQ, function23), h0VarA0, 54), h0Var2, (i28 & i26) | i25 | (i28 & org.objectweb.asm.w.f117652d), 72);
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.P();
                                            }
                                            j5Var3 = j5VarK;
                                            j5Var4 = j5Var5;
                                            f13 = f18;
                                            function26 = function24;
                                            dtVar2 = dtVarQ;
                                            f15 = f16;
                                            f14 = fG;
                                            g0Var3 = g0Var6;
                                        } else {
                                            f16 = fA;
                                            i25 = 12582912;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        int i29 = (i12 & 32) != 0 ? i23 & (-3670017) : i23;
                                        if ((i12 & 64) != 0) {
                                            i29 &= -29360129;
                                        }
                                        j5Var5 = j5Var;
                                        dtVarQ = dtVar;
                                        f16 = f11;
                                        i24 = i29;
                                        g0Var4 = g0Var2;
                                        i25 = 12582912;
                                        fL = f10;
                                    }
                                    fG = f12;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (j5Var5 == null) {
                                    }
                                    float f182 = f17;
                                    androidx.compose.ui.g0 g0Var62 = g0Var4;
                                    int i282 = i24 >> 12;
                                    h0Var2 = h0VarA0;
                                    t10.c(androidx.compose.foundation.layout.u9.A(g0Var5, f22868c, f22867b, f17, 0.0f, 8, null), j5Var6, dtVarQ.d(), 0L, f16, fG, null, androidx.compose.runtime.internal.a0.e(-1249811482, true, new b(function24, function25, dtVarQ, function23), h0VarA0, 54), h0Var2, (i282 & i26) | i25 | (i282 & org.objectweb.asm.w.f117652d), 72);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    j5Var3 = j5VarK;
                                    j5Var4 = j5Var5;
                                    f13 = f182;
                                    function26 = function24;
                                    dtVar2 = dtVarQ;
                                    f15 = f16;
                                    f14 = fG;
                                    g0Var3 = g0Var62;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    f13 = f10;
                                    dtVar2 = dtVar;
                                    f14 = f12;
                                    g0Var3 = g0Var2;
                                    function26 = function24;
                                    f15 = f11;
                                    j5Var3 = j5VarK;
                                    j5Var4 = j5Var;
                                }
                                final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = function25;
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e90
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return i90.u(l90Var, g0Var3, function26, function27, j5Var4, f13, j5Var3, dtVar2, f15, f14, function23, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i13 |= 805306368;
                            i21 = i20;
                            if ((i12 & 512) != 0) {
                            }
                            i23 = i13;
                            if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                            }
                            final Function2 function272 = function25;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i19 = i18;
                        i20 = i12 & 256;
                        if (i20 != 0) {
                        }
                        i21 = i20;
                        if ((i12 & 512) != 0) {
                        }
                        i23 = i13;
                        if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                        }
                        final Function2 function2722 = function25;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i17 = i12 & 16;
                    if (i17 != 0) {
                    }
                    if ((i10 & 1572864) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i18 = i12 & 128;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i12 & 256;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    if ((i12 & 512) != 0) {
                    }
                    i23 = i13;
                    if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                    }
                    final Function2 function27222 = function25;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function22;
                i16 = i12 & 8;
                if (i16 == 0) {
                }
                i17 = i12 & 16;
                if (i17 != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i18 = i12 & 128;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12 & 256;
                if (i20 != 0) {
                }
                i21 = i20;
                if ((i12 & 512) != 0) {
                }
                i23 = i13;
                if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                }
                final Function2 function272222 = function25;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function24 = function2;
            i15 = i12 & 4;
            if (i15 != 0) {
            }
            function25 = function22;
            i16 = i12 & 8;
            if (i16 == 0) {
            }
            i17 = i12 & 16;
            if (i17 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i18 = i12 & 128;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 256;
            if (i20 != 0) {
            }
            i21 = i20;
            if ((i12 & 512) != 0) {
            }
            i23 = i13;
            if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
            }
            final Function2 function2722222 = function25;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 2;
        if (i14 == 0) {
        }
        function24 = function2;
        i15 = i12 & 4;
        if (i15 != 0) {
        }
        function25 = function22;
        i16 = i12 & 8;
        if (i16 == 0) {
        }
        i17 = i12 & 16;
        if (i17 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i18 = i12 & 128;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 256;
        if (i20 != 0) {
        }
        i21 = i20;
        if ((i12 & 512) != 0) {
        }
        i23 = i13;
        if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
        }
        final Function2 function27222222 = function25;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0100  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(final l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f11, float f12, final Function2 function23, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2 function24;
        int i15;
        Function2 function25;
        long j11;
        int i16;
        float fL;
        dt dtVarQ;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f13;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function26;
        androidx.compose.runtime.h0 h0Var2;
        final float f14;
        final float f15;
        final dt dtVar2;
        final Function2 function27;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j13;
        androidx.compose.ui.graphics.j5 j5VarK;
        int i22;
        Function2 function28;
        float f16;
        float fG;
        float f17;
        dt dtVar3;
        long j14;
        Function2 function29;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2125725529);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = ((i10 & 8) == 0 ? h0VarA0.M(l90Var) : h0VarA0.t0(l90Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i23 = i12 & 1;
        if (i23 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 2;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function2;
                    i13 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i15 = i12 & 4;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i12 & 8) == 0) {
                            j11 = j10;
                            int i24 = h0VarA0.U(j11) ? 16384 : 8192;
                            i13 |= i24;
                        } else {
                            j11 = j10;
                        }
                        i13 |= i24;
                    } else {
                        j11 = j10;
                    }
                    i16 = i12 & 16;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        fL = f10;
                    } else {
                        fL = f10;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.R(fL) ? 131072 : 65536;
                        }
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        dtVarQ = dtVar;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(dtVarQ)) ? 8388608 : 4194304;
                    } else {
                        dtVarQ = dtVar;
                    }
                    i17 = i12 & 128;
                    if (i17 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i12 & 256;
                        if (i19 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i20 = i19;
                                i13 |= h0VarA0.R(f12) ? 536870912 : 268435456;
                            }
                            if ((i12 & 512) == 0) {
                                i21 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i21 = i11 | (h0VarA0.t0(function23) ? 4 : 2);
                            } else {
                                i21 = i11;
                            }
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                                h0VarA0.E();
                                j5Var2 = j5Var;
                                f13 = f11;
                                g0Var3 = g0Var2;
                                function26 = function24;
                                h0Var2 = h0VarA0;
                                f14 = f12;
                                f15 = fL;
                                dtVar2 = dtVarQ;
                                function27 = function25;
                                j12 = j11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    g0Var4 = i23 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i14 != 0) {
                                        function24 = null;
                                    }
                                    Function2 function210 = i15 == 0 ? function25 : null;
                                    if ((i12 & 8) != 0) {
                                        androidx.compose.ui.unit.m.f37250b.getClass();
                                        j13 = androidx.compose.ui.unit.m.f37252d;
                                        i13 &= -57345;
                                    } else {
                                        j13 = j11;
                                    }
                                    if (i16 != 0) {
                                        fL = v80.f28161a.l();
                                    }
                                    if ((i12 & 32) != 0) {
                                        j5VarK = v80.f28161a.k(h0VarA0, 6);
                                        i13 &= -3670017;
                                    } else {
                                        j5VarK = j5Var;
                                    }
                                    if ((i12 & 64) != 0) {
                                        dtVarQ = v80.f28161a.q(h0VarA0, 6);
                                        i13 = (-29360129) & i13;
                                    }
                                    float fA = i18 != 0 ? c0.e0.f67017a.a() : f11;
                                    if (i20 != 0) {
                                        long j15 = j13;
                                        f17 = fA;
                                        dtVar3 = dtVarQ;
                                        function29 = function24;
                                        fG = c0.e2.f67034a.g();
                                        i22 = i13;
                                        function28 = function210;
                                        f16 = fL;
                                        j14 = j15;
                                    } else {
                                        i22 = i13;
                                        function28 = function210;
                                        f16 = fL;
                                        Function2 function211 = function24;
                                        fG = f12;
                                        long j16 = j13;
                                        f17 = fA;
                                        dtVar3 = dtVarQ;
                                        j14 = j16;
                                        function29 = function211;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i12 & 8) != 0) {
                                        i13 &= -57345;
                                    }
                                    if ((i12 & 32) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i13 &= -29360129;
                                    }
                                    Function2 function212 = function25;
                                    i22 = i13;
                                    function28 = function212;
                                    j5VarK = j5Var;
                                    f17 = f11;
                                    f16 = fL;
                                    g0Var4 = g0Var2;
                                    function29 = function24;
                                    fG = f12;
                                    dtVar3 = dtVarQ;
                                    j14 = j11;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-2125725529, i22, i21, "androidx.compose.material3.RichTooltip (Tooltip.kt:497)");
                                }
                                long j17 = j14;
                                float f18 = f16;
                                androidx.compose.ui.graphics.j5 j5Var3 = j5VarK;
                                r(l90Var, g0Var4, function29, function28, v80.f28161a.b(j14), f18, j5Var3, dtVar3, f17, fG, function23, h0VarA0, i22 & 2147426302, i21 & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function27 = function28;
                                f13 = f17;
                                h0Var2 = h0VarA0;
                                function26 = function29;
                                j5Var2 = j5Var3;
                                f14 = fG;
                                g0Var3 = g0Var4;
                                dtVar2 = dtVar3;
                                f15 = f18;
                                j12 = j17;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y80
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i90.v(l90Var, g0Var3, function26, function27, j12, f15, j5Var2, dtVar2, f13, f14, function23, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i20 = i19;
                        if ((i12 & 512) == 0) {
                        }
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i17;
                    i19 = i12 & 256;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    if ((i12 & 512) == 0) {
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function25 = function22;
                if ((i10 & 24576) != 0) {
                }
                i16 = i12 & 16;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i17 = i12 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i12 & 256;
                if (i19 == 0) {
                }
                i20 = i19;
                if ((i12 & 512) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function24 = function2;
            i15 = i12 & 4;
            if (i15 != 0) {
            }
            function25 = function22;
            if ((i10 & 24576) != 0) {
            }
            i16 = i12 & 16;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i17 = i12 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12 & 256;
            if (i19 == 0) {
            }
            i20 = i19;
            if ((i12 & 512) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 2;
        if (i14 == 0) {
        }
        function24 = function2;
        i15 = i12 & 4;
        if (i15 != 0) {
        }
        function25 = function22;
        if ((i10 & 24576) != 0) {
        }
        i16 = i12 & 16;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i17 = i12 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 256;
        if (i19 == 0) {
        }
        i20 = i19;
        if ((i12 & 512) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i21 & 3) != 2, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final androidx.compose.ui.layout.j0 t(l90 l90Var, androidx.compose.ui.layout.h1 h1Var) {
        return l90Var.c(h1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, float f10, androidx.compose.ui.graphics.j5 j5Var2, dt dtVar, float f11, float f12, Function2 function23, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        r(l90Var, g0Var, function2, function22, j5Var, f10, j5Var2, dtVar, f11, f12, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(l90 l90Var, androidx.compose.ui.g0 g0Var, Function2 function2, Function2 function22, long j10, float f10, androidx.compose.ui.graphics.j5 j5Var, dt dtVar, float f11, float f12, Function2 function23, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        s(l90Var, g0Var, function2, function22, j10, f10, j5Var, dtVar, f11, f12, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of TooltipBox API that contains hasAction param.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void w(final androidx.compose.ui.window.v vVar, final Function3 function3, final o90 o90Var, androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, boolean z11, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.window.v vVar2;
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        Function2 function22;
        final Function0 function02;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final boolean z15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2055306788);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            vVar2 = vVar;
        } else if ((i10 & 6) == 0) {
            vVar2 = vVar;
            i12 = (h0VarA0.M(vVar2) ? 4 : 2) | i10;
        } else {
            vVar2 = vVar;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function3) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= (i10 & 512) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        z12 = z10;
                        i12 |= h0VarA0.P(z12) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else {
                        if ((1572864 & i10) == 0) {
                            z13 = z11;
                            i12 |= h0VarA0.P(z13) ? 1048576 : 524288;
                        }
                        if ((i11 & 128) == 0) {
                            if ((i10 & 12582912) == 0) {
                                function22 = function2;
                                i12 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                            }
                            if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
                                h0VarA0.E();
                                function02 = function0;
                                g0Var3 = g0Var2;
                                z14 = z12;
                                z15 = z13;
                            } else {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                Function0 function03 = (i11 & 16) != 0 ? null : function0;
                                boolean z16 = i14 != 0 ? true : z12;
                                androidx.compose.ui.g0 g0Var4 = g0Var2;
                                boolean z17 = i15 != 0 ? true : z13;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(2055306788, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:208)");
                                }
                                x(vVar2, function3, o90Var, g0Var4, null, z16, z17, false, function22, h0VarA0, (i12 & 14) | 12607488 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (458752 & i12) | (3670016 & i12) | ((i12 << 3) & 234881024), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z15 = z17;
                                z14 = z16;
                                function02 = function03;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.a90
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i90.A(vVar, function3, o90Var, g0Var3, function02, z14, z15, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        function22 = function2;
                        if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z13 = z11;
                    if ((i11 & 128) == 0) {
                    }
                    function22 = function2;
                    if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                z13 = z11;
                if ((i11 & 128) == 0) {
                }
                function22 = function2;
                if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            z12 = z10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            z13 = z11;
            if ((i11 & 128) == 0) {
            }
            function22 = function2;
            if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & 4) == 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        z12 = z10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        z13 = z11;
        if ((i11 & 128) == 0) {
        }
        function22 = function2;
        if (h0VarA0.r((4785299 & i12) == 4785298, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fe  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(@qd.l final androidx.compose.ui.window.v vVar, @qd.l final Function3<? super l90, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final o90 o90Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function0<Unit> function0, boolean z10, boolean z11, boolean z12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function0<Unit> function02;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        final boolean z14;
        final androidx.compose.ui.g0 g0Var3;
        final Function0<Unit> function03;
        final boolean z15;
        final boolean z16;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-293753984);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(vVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function3) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= (i10 & 512) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 256 : 128;
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    function02 = function0;
                    i12 |= h0VarA0.t0(function02) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        z13 = z10;
                        i12 |= h0VarA0.P(z13) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.P(z11) ? 1048576 : 524288;
                    }
                    i16 = i11 & 128;
                    if (i16 != 0) {
                        if ((i10 & 12582912) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                        }
                        if ((i11 & 256) != 0) {
                            i12 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function02 = null;
                            }
                            boolean z17 = i14 != 0 ? false : z13;
                            androidx.compose.ui.g0 g0Var5 = g0Var2;
                            boolean z18 = i15 != 0 ? true : z11;
                            boolean z19 = i17 != 0 ? false : z12;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-293753984, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:309)");
                            }
                            androidx.compose.animation.core.n3 n3VarH = androidx.compose.animation.core.y3.H(o90Var.b(), "tooltip transition", h0VarA0, androidx.compose.animation.core.y1.f7022e | 48, 0);
                            Object objR0 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                g0Var4 = g0Var5;
                                objR0 = androidx.compose.runtime.y8.g(null, null, 2, null);
                                h0VarA0.h0(objR0);
                            } else {
                                g0Var4 = g0Var5;
                            }
                            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                                objR02 = new n90(new Function0() { // from class: androidx.compose.material3.h90
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return i90.j(e5Var);
                                    }
                                }, vVar);
                                h0VarA0.h0(objR02);
                            }
                            int i19 = (i12 & 14) | 100663344 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (29360128 & i12);
                            Function0<Unit> function04 = function02;
                            androidx.compose.ui.g0 g0Var6 = g0Var4;
                            androidx.compose.material3.internal.c1.i(vVar, androidx.compose.runtime.internal.a0.e(-527401546, true, new c(n3VarH, function3, (n90) objR02), h0VarA0, 54), o90Var, g0Var6, function04, z17, z18, z19, androidx.compose.runtime.internal.a0.e(-23901870, true, new d(e5Var, function2), h0VarA0, 54), h0VarA0, i19, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z16 = z19;
                            z14 = z18;
                            z15 = z17;
                            function03 = function04;
                            g0Var3 = g0Var6;
                        } else {
                            h0VarA0.E();
                            z14 = z11;
                            g0Var3 = g0Var2;
                            function03 = function02;
                            z15 = z13;
                            z16 = z12;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x80
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return i90.C(vVar, function3, o90Var, g0Var3, function03, z15, z14, z16, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i17 = i16;
                    if ((i11 & 256) != 0) {
                    }
                    if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z13 = z10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i16 = i11 & 128;
                if (i16 != 0) {
                }
                i17 = i16;
                if ((i11 & 256) != 0) {
                }
                if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            function02 = function0;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            z13 = z10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i16 = i11 & 128;
            if (i16 != 0) {
            }
            i17 = i16;
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        function02 = function0;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        z13 = z10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i16 = i11 & 128;
        if (i16 != 0) {
        }
        i17 = i16;
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ea  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of TooltipBox API that contains onDismissRequest and hasAction params.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void y(final androidx.compose.ui.window.v vVar, final Function3 function3, final o90 o90Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.window.v vVar2;
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        Function2 function22;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final boolean z15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-375963176);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            vVar2 = vVar;
        } else if ((i10 & 6) == 0) {
            vVar2 = vVar;
            i12 = (h0VarA0.M(vVar2) ? 4 : 2) | i10;
        } else {
            vVar2 = vVar;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function3) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= (i10 & 512) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z10;
                        i12 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z13 = z11;
                            i12 |= h0VarA0.P(z13) ? 131072 : 65536;
                        }
                        if ((i11 & 64) == 0) {
                            if ((i10 & 1572864) == 0) {
                                function22 = function2;
                                i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                                h0VarA0.E();
                                g0Var3 = g0Var2;
                                z14 = z12;
                                z15 = z13;
                            } else {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                z14 = i14 != 0 ? true : z12;
                                androidx.compose.ui.g0 g0Var4 = g0Var2;
                                z15 = i15 != 0 ? true : z13;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-375963176, i12, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                                }
                                int i16 = i12 << 3;
                                x(vVar2, function3, o90Var, g0Var4, null, z14, z15, false, function22, h0VarA0, (i12 & 14) | 12607488 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (458752 & i16) | (i16 & 3670016) | ((i12 << 6) & 234881024), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.c90
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i90.z(vVar, function3, o90Var, g0Var3, z14, z15, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 1572864;
                        function22 = function2;
                        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z13 = z11;
                    if ((i11 & 64) == 0) {
                    }
                    function22 = function2;
                    if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z12 = z10;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                z13 = z11;
                if ((i11 & 64) == 0) {
                }
                function22 = function2;
                if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            z12 = z10;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            z13 = z11;
            if ((i11 & 64) == 0) {
            }
            function22 = function2;
            if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & 4) == 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        z12 = z10;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        z13 = z11;
        if ((i11 & 64) == 0) {
        }
        function22 = function2;
        if (h0VarA0.r((599187 & i12) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.compose.ui.window.v vVar, Function3 function3, o90 o90Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(vVar, function3, o90Var, g0Var, z10, z11, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}