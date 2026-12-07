package androidx.compose.foundation.style;

import androidx.collection.y1;
import androidx.compose.animation.core.s2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.l5;
import androidx.compose.ui.graphics.p3;
import androidx.compose.ui.graphics.s5;
import androidx.compose.ui.graphics.t5;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ResolvedStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\u001a/\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a(\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0004\u0010\t\u001a/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\b\u001a-\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\b\u001a/\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\b\u001a/\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\b\u001a7\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0016*\u00020\u0016H\u0082\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010\"\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010$\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0001\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%\u001a'\u0010'\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001c\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020)H\u0080\b¢\u0006\u0004\b+\u0010,\u001a\u001c\u0010.\u001a\u00020-*\u00020-2\u0006\u0010*\u001a\u00020-H\u0080\b¢\u0006\u0004\b.\u0010/\u001a\u001c\u00101\u001a\u000200*\u0002002\u0006\u0010*\u001a\u000200H\u0080\b¢\u0006\u0004\b1\u00102\u001a\u001c\u00103\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010*\u001a\u00020\u001eH\u0080\b¢\u0006\u0004\b3\u00102\u001a \u00106\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u0016H\u0080\b¢\u0006\u0004\b6\u0010,\u001a(\u00108\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u0016H\u0080\b¢\u0006\u0004\b8\u00109\u001a$\u0010;\u001a\u00020\u0016*\u00020\u00162\u0006\u00107\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0016H\u0080\b¢\u0006\u0004\b;\u00109\u001a,\u0010=\u001a\u00020\u0016*\u00020\u00162\u0006\u00107\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\u0016H\u0080\b¢\u0006\u0004\b=\u0010>\u001a\u001f\u0010A\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u0016H\u0002¢\u0006\u0004\bA\u0010,\u001a\u001f\u0010B\u001a\u00020\u00162\u0006\u0010?\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u0016H\u0002¢\u0006\u0004\bB\u0010,\u001a\u001c\u0010E\u001a\u00020D*\u00020C2\u0006\u0010<\u001a\u00020\u0016H\u0082\b¢\u0006\u0004\bE\u0010F\u001a\u0014\u0010G\u001a\u00020\u0016*\u00020CH\u0082\b¢\u0006\u0004\bG\u0010H\u001a\u0013\u0010J\u001a\u00020I*\u00020\u0000H\u0000¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010L\u001a\u00020I2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\bL\u0010M\"\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00030N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010O\"\u0014\u0010R\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010Q\"\u001a\u0010W\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0014\u0010Y\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bX\u0010A\"\u0014\u0010[\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bZ\u0010A\"\u0014\u0010]\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\\\u0010A\"\u0014\u0010^\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010A\"\u0014\u0010_\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010A\"\u0014\u0010`\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010A\"\u0014\u0010a\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010A\"\u0014\u0010b\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010A\"\u0014\u0010c\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010A\"\u0014\u0010d\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010A\"\u0014\u0010e\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010A\"\u0014\u0010f\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010A\"\u0014\u0010g\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010A\"\u0014\u0010h\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010A\"\u0014\u0010i\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010A\"\u0014\u0010j\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010A\"\u0014\u0010k\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010A\"\u0014\u0010l\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010A\"\u0014\u0010m\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010A\"\u0014\u0010n\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010A\"\u0014\u0010o\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010A\"\u0014\u0010p\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\bG\u0010A\"\u0014\u0010q\u001a\u00020\u00168\u0000X\u0080T¢\u0006\u0006\n\u0004\bE\u0010A¨\u0006r"}, d2 = {"Landroidx/compose/foundation/style/h;", "a", "b", "", "t", "result", "", "u", "(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/h;FLandroidx/compose/foundation/style/h;)V", "(FFF)F", "r", "q", "", "v", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "", "Landroidx/compose/ui/graphics/shadow/l;", "p", "([Landroidx/compose/ui/graphics/shadow/l;[Landroidx/compose/ui/graphics/shadow/l;F)[Landroidx/compose/ui/graphics/shadow/l;", "s", "w", "x", "", "flags", "n", "(Landroidx/compose/foundation/style/h;Landroidx/compose/foundation/style/h;FILandroidx/compose/foundation/style/h;)V", "i", "(I)I", "Landroidx/compose/ui/graphics/x1;", "leftBrush", "Landroidx/compose/ui/graphics/h2;", "leftColor", "rightBrush", "rightColor", "o", "(Landroidx/compose/ui/graphics/x1;JLandroidx/compose/ui/graphics/x1;JF)Landroidx/compose/ui/graphics/x1;", "l", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;F)Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/j5;", "m", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;F)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/ui/text/style/g;", "other", "G", "(II)I", "Landroidx/compose/ui/text/style/a;", "H", "(FF)F", "Landroidx/compose/ui/unit/a0;", "F", "(JJ)J", "E", "left", "right", "g", "mask", "D", "(III)I", "shift", "j", "value", "C", "(IIII)I", "hash", "key", "I", "J", "Landroidx/collection/y1;", "", "z", "(Landroidx/collection/y1;I)Z", "y", "(Landroidx/collection/y1;)I", "", "h", "(Landroidx/compose/foundation/style/h;)Ljava/lang/String;", "A", "(I)Ljava/lang/String;", "Landroidx/compose/animation/core/s2;", "Landroidx/compose/animation/core/s2;", "DefaultSpringSpec", "Landroidx/compose/foundation/style/h;", "EmptyResolvedStyle", "c", "Lkotlin/Unit;", "k", "()Lkotlin/Unit;", "TextDefaultsResolvedStyle", "d", "FontStyleShift", "e", "TextAlignShift", "f", "TextDirectionShift", "HyphensShift", "FontSynthesisShift", "TextDecorationShift", "FontWeightShift", "FontStyleMask", "TextAlignMask", "TextDirectionMask", "HyphensMask", "FontSynthesisMask", "TextDecorationMask", "FontWeightMask", "InnerLayoutFlag", "DrawFlag", "LayerFlag", "OuterLayoutFlag", "AnimatedFlag", "TextLayoutFlag", "TextDrawFlag", "InheritedFlags", "AnimateGroup", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResolvedStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolvedStyle.kt\nandroidx/compose/foundation/style/ResolvedStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 LineBreak.kt\nandroidx/compose/ui/text/style/LineBreakKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1452:1\n1166#1,4:1453\n1166#1,4:1457\n1166#1,4:1461\n1166#1,4:1465\n1166#1,4:1469\n1166#1,4:1473\n1166#1,4:1477\n1166#1,4:1481\n1166#1,4:1485\n1166#1,4:1489\n1166#1,4:1493\n1166#1,4:1497\n1166#1,4:1501\n1166#1,4:1505\n1166#1,4:1509\n1166#1,4:1513\n1369#1:1535\n1369#1:1536\n1301#1:1537\n1373#1:1538\n1364#1,2:1547\n1364#1,2:1549\n1364#1,2:1551\n1364#1,2:1553\n1364#1,2:1555\n1364#1,2:1557\n247#2,6:1517\n247#2,6:1523\n247#2,6:1529\n247#2,6:1540\n83#3:1539\n635#4:1546\n65#5:1559\n*S KotlinDebug\n*F\n+ 1 ResolvedStyle.kt\nandroidx/compose/foundation/style/ResolvedStyleKt\n*L\n1146#1:1453,4\n1147#1:1457,4\n1148#1:1461,4\n1149#1:1465,4\n1150#1:1469,4\n1151#1:1473,4\n1152#1:1477,4\n1153#1:1481,4\n1154#1:1485,4\n1155#1:1489,4\n1156#1:1493,4\n1157#1:1497,4\n1158#1:1501,4\n1159#1:1505,4\n1160#1:1509,4\n1161#1:1513,4\n1278#1:1535\n1279#1:1536\n1281#1:1537\n1282#1:1538\n1354#1:1547,2\n1355#1:1549,2\n1356#1:1551,2\n1357#1:1553,2\n1358#1:1555,2\n1359#1:1557,2\n1262#1:1517,6\n1265#1:1523,6\n1268#1:1529,6\n1343#1:1540,6\n1335#1:1539\n1347#1:1546\n1382#1:1559\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final s2<Float> f12932a = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final h f12933b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Unit f12934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f12935d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f12936e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f12937f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f12938g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f12939h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f12940i = 14;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f12941j = 17;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f12942k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f12943l = 28;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f12944m = 112;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f12945n = 768;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f12946o = 15360;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f12947p = 114688;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f12948q = 134086656;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f12949r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f12950s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f12951t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f12952u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f12953v = 16;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f12954w = 32;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f12955x = 64;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f12956y = 96;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f12957z = 1318433304;

    static {
        new i().a(new h());
        f12934c = Unit.f107790a;
    }

    @qd.l
    public static final String A(int i10) {
        StringBuilder sb2 = new StringBuilder();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f108329a = true;
        if ((i10 & 1) != 0) {
            B(booleanRef, sb2, "InnerLayoutFlag");
        }
        if ((i10 & 2) != 0) {
            B(booleanRef, sb2, "DrawFlag");
        }
        if ((i10 & 4) != 0) {
            B(booleanRef, sb2, "LayerFlag");
        }
        if ((i10 & 8) != 0) {
            B(booleanRef, sb2, "OuterLayoutFlag");
        }
        if ((i10 & 16) != 0) {
            B(booleanRef, sb2, "AnimatedFlag");
        }
        if ((i10 & 32) != 0) {
            B(booleanRef, sb2, "TextLayoutFlag");
        }
        if ((i10 & 64) != 0) {
            B(booleanRef, sb2, "TextDrawFlag");
        }
        return sb2.toString();
    }

    private static final void B(Ref.BooleanRef booleanRef, StringBuilder sb2, String str) {
        if (!booleanRef.f108329a) {
            sb2.append(", ");
        }
        booleanRef.f108329a = false;
        sb2.append(str);
    }

    public static final int C(int i10, int i11, int i12, int i13) {
        return (i10 & (~i11)) | (i11 & (i13 << i12));
    }

    public static final int D(int i10, int i11, int i12) {
        int i13 = i11 & i12;
        int i14 = (~i12) & i10;
        if (i13 != 0) {
            i10 = i13;
        }
        return i10 | i14;
    }

    public static final long E(long j10, long j11) {
        return j10 != 16 ? j10 : j11;
    }

    public static final long F(long j10, long j11) {
        return !((androidx.compose.ui.unit.a0.l(j10) > 0L ? 1 : (androidx.compose.ui.unit.a0.l(j10) == 0L ? 0 : -1)) == 0) ? j10 : j11;
    }

    public static final int G(int i10, int i11) {
        androidx.compose.ui.text.style.g.f36998b.getClass();
        return !(i10 == androidx.compose.ui.text.style.g.f37002f) ? i10 : i11;
    }

    public static final float H(float f10, float f11) {
        androidx.compose.ui.text.style.a.f36984b.getClass();
        return androidx.compose.ui.text.style.a.h(f10, androidx.compose.ui.text.style.a.f36988f) ? f10 : f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int I(int i10, int i11) {
        return Integer.rotateLeft(i10, 3) ^ i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int J(int i10, int i11) {
        return Integer.rotateRight(i10 ^ i11, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(a0 a0Var) {
        a0Var.s1(androidx.compose.ui.unit.b0.m(14));
        a0Var.y1(androidx.compose.ui.unit.b0.m(0));
        h2.f32494b.getClass();
        a0Var.Y3(h2.f32495c);
        v0.f36556b.getClass();
        a0Var.N7(v0.f36570p);
        q0.f36507b.getClass();
        a0Var.E9(q0.f36508c);
        r0.f36516b.getClass();
        a0Var.D6(r0.f36520f);
        androidx.compose.ui.text.font.y.f36592b.getClass();
        a0Var.I7(androidx.compose.ui.text.font.y.f36594d);
        androidx.compose.ui.text.style.a.f36984b.getClass();
        a0Var.j7(androidx.compose.ui.text.style.a.f36987e);
        androidx.compose.ui.text.style.n.f37056b.getClass();
        a0Var.l1(androidx.compose.ui.text.style.n.f37058d);
    }

    public static final int g(int i10, int i11) {
        int i12 = i11 & 3;
        int i13 = i10 & (-4);
        if (i12 != 0) {
            i10 = i12;
        }
        int i14 = i10 | i13;
        int i15 = i11 & 28;
        int i16 = i14 & (-29);
        if (i15 != 0) {
            i14 = i15;
        }
        int i17 = i14 | i16;
        int i18 = i11 & 112;
        int i19 = i17 & (-113);
        if (i18 != 0) {
            i17 = i18;
        }
        int i20 = i17 | i19;
        int i21 = i11 & 768;
        int i22 = i20 & (-769);
        if (i21 != 0) {
            i20 = i21;
        }
        int i23 = i20 | i22;
        int i24 = i11 & f12946o;
        int i25 = i23 & (-15361);
        if (i24 != 0) {
            i23 = i24;
        }
        int i26 = i23 | i25;
        int i27 = i11 & f12948q;
        int i28 = (-134086657) & i26;
        if (i27 != 0) {
            i26 = i27;
        }
        return i26 | i28;
    }

    @qd.l
    public static final String h(@qd.l h hVar) {
        return A(hVar.f12902d);
    }

    private static final int i(int i10) {
        return (i10 / 100) * 100;
    }

    public static final int j(int i10, int i11, int i12) {
        return (i10 & i11) >> i12;
    }

    @qd.l
    public static final Unit k() {
        return f12934c;
    }

    private static final x1 l(x1 x1Var, x1 x1Var2, float f10) {
        Object objA = p3.f32825a.a(x1Var, x1Var2, f10);
        if (objA instanceof x1) {
            return (x1) objA;
        }
        return null;
    }

    private static final j5 m(j5 j5Var, j5 j5Var2, float f10) {
        Object objA = p3.f32825a.a(j5Var, j5Var2, f10);
        j5 j5Var3 = objA instanceof j5 ? (j5) objA : null;
        return j5Var3 == null ? w4.a() : j5Var3;
    }

    public static final void n(@qd.l h hVar, @qd.l h hVar2, float f10, int i10, @qd.l h hVar3) {
        int i11 = hVar.f12902d | hVar2.f12902d;
        hVar3.f12902d = i11;
        int i12 = i10 & i11;
        if ((i12 & 8) != 0) {
            u(hVar, hVar2, f10, hVar3);
        }
        if ((i12 & 1) != 0) {
            r(hVar, hVar2, f10, hVar3);
        }
        if ((i12 & 2) != 0) {
            q(hVar, hVar2, f10, hVar3);
        }
        if ((i12 & 4) != 0) {
            s(hVar, hVar2, f10, hVar3);
        }
        if ((i12 & 64) != 0) {
            w(hVar, hVar2, f10, hVar3);
        }
        if ((i12 & 32) != 0) {
            x(hVar, hVar2, f10, hVar3);
        }
    }

    private static final x1 o(x1 x1Var, long j10, x1 x1Var2, long j11, float f10) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (x1Var == null && x1Var2 == null) {
            return null;
        }
        if (x1Var == null) {
            x1Var = new l5(j10, defaultConstructorMarker);
        } else if (x1Var2 == null) {
            x1Var2 = new l5(j11, defaultConstructorMarker);
        }
        Object objA = p3.f32825a.a(x1Var, x1Var2, f10);
        if (objA instanceof x1) {
            return (x1) objA;
        }
        return null;
    }

    @qd.l
    public static final androidx.compose.ui.graphics.shadow.l[] p(@qd.l androidx.compose.ui.graphics.shadow.l[] lVarArr, @qd.l androidx.compose.ui.graphics.shadow.l[] lVarArr2, float f10) {
        int iMax = Math.max(lVarArr.length, lVarArr2.length);
        androidx.compose.ui.graphics.shadow.l[] lVarArr3 = new androidx.compose.ui.graphics.shadow.l[iMax];
        for (int i10 = 0; i10 < iMax; i10++) {
            lVarArr3[i10] = null;
        }
        for (int i11 = 0; i11 < iMax; i11++) {
            lVarArr3[i11] = androidx.compose.ui.graphics.shadow.n.a((androidx.compose.ui.graphics.shadow.l) ArraysKt.hf(lVarArr, i11), (androidx.compose.ui.graphics.shadow.l) ArraysKt.hf(lVarArr2, i11), f10);
        }
        return lVarArr3;
    }

    public static final void q(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        hVar3.e4(androidx.compose.ui.util.f.r(hVar.t0(), hVar2.t0(), f10));
        hVar3.b4(j2.q(hVar.r0(), hVar2.r0(), f10));
        hVar3.a4(o(hVar.q0(), hVar.r0(), hVar2.q0(), hVar2.r0(), f10));
        hVar3.X3(j2.q(hVar.h0(), hVar2.h0(), f10));
        hVar3.W3(o(hVar.e0(), hVar.h0(), hVar2.e0(), hVar2.h0(), f10));
        x1 x1VarP1 = hVar.p1();
        h2.a aVar = h2.f32494b;
        aVar.getClass();
        long j10 = h2.f32507o;
        x1 x1VarP12 = hVar2.p1();
        aVar.getClass();
        hVar3.b5(o(x1VarP1, j10, x1VarP12, h2.f32507o, f10));
        hVar3.k5(v(hVar.w1(), hVar2.w1(), f10));
        hVar3.E4(v(hVar.P0(), hVar2.P0(), f10));
    }

    public static final void r(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        hVar3.y4(androidx.compose.ui.util.f.r(hVar.H0(), hVar2.H0(), f10));
        hVar3.v4(androidx.compose.ui.util.f.r(hVar.F0(), hVar2.F0(), f10));
        hVar3.C4(androidx.compose.ui.util.f.r(hVar.L0(), hVar2.L0(), f10));
        hVar3.s4(androidx.compose.ui.util.f.r(hVar.E0(), hVar2.E0(), f10));
    }

    public static final void s(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        hVar3.L3(androidx.compose.ui.util.f.r(hVar.c0(), hVar2.c0(), f10));
        hVar3.k6(androidx.compose.ui.util.f.r(hVar.g2(), hVar2.g2(), f10));
        hVar3.n6(androidx.compose.ui.util.f.r(hVar.j2(), hVar2.j2(), f10));
        hVar3.F6(androidx.compose.ui.util.f.r(hVar.b3(), hVar2.b3(), f10));
        hVar3.I6(androidx.compose.ui.util.f.r(hVar.g3(), hVar2.g3(), f10));
        hVar3.Y5(androidx.compose.ui.util.f.r(hVar.S1(), hVar2.S1(), f10));
        hVar3.g6(androidx.compose.ui.util.f.r(hVar.V1(), hVar2.V1(), f10));
        hVar3.j6(androidx.compose.ui.util.f.r(hVar.c2(), hVar2.c2(), f10));
        hVar3.A6(t5.a(androidx.compose.ui.util.f.r(s5.k(hVar.L2()), s5.k(hVar2.L2()), f10), androidx.compose.ui.util.f.r(s5.l(hVar.L2()), s5.l(hVar2.L2()), f10)));
        hVar3.X6(androidx.compose.ui.util.f.r(hVar.n3(), hVar2.n3(), f10));
        hVar3.q6(m(hVar.k2(), hVar2.k2(), f10));
        hVar3.p4(f10 < 0.5f ? hVar.y0() : hVar2.y0());
    }

    public static final float t(float f10, float f11, float f12) {
        return Float.isNaN(f10) ? f11 : Float.isNaN(f11) ? f10 : (f12 * f11) + ((1 - f12) * f10);
    }

    public static final void u(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        float fY0 = hVar.Y0();
        float fY02 = hVar2.Y0();
        boolean zIsNaN = Float.isNaN(fY0);
        boolean zIsNaN2 = Float.isNaN(fY02);
        float f11 = 1 - f10;
        float f12 = (f10 * fY02) + (f11 * fY0);
        if (zIsNaN) {
            fY0 = fY02;
        } else if (!zIsNaN2) {
            fY0 = f12;
        }
        hVar3.J4(fY0);
        float fU0 = hVar.U0();
        float fU02 = hVar2.U0();
        boolean zIsNaN3 = Float.isNaN(fU0);
        boolean zIsNaN4 = Float.isNaN(fU02);
        float f13 = (f10 * fU02) + (f11 * fU0);
        if (zIsNaN3) {
            fU0 = fU02;
        } else if (!zIsNaN4) {
            fU0 = f13;
        }
        hVar3.G4(fU0);
        float fZ0 = hVar.Z0();
        float fZ02 = hVar2.Z0();
        boolean zIsNaN5 = Float.isNaN(fZ0);
        boolean zIsNaN6 = Float.isNaN(fZ02);
        float f14 = (f10 * fZ02) + (f11 * fZ0);
        if (zIsNaN5) {
            fZ0 = fZ02;
        } else if (!zIsNaN6) {
            fZ0 = f14;
        }
        hVar3.L4(fZ0);
        float fQ0 = hVar.Q0();
        float fQ02 = hVar2.Q0();
        boolean zIsNaN7 = Float.isNaN(fQ0);
        boolean zIsNaN8 = Float.isNaN(fQ02);
        float f15 = (f10 * fQ02) + (f11 * fQ0);
        if (zIsNaN7) {
            fQ0 = fQ02;
        } else if (!zIsNaN8) {
            fQ0 = f15;
        }
        hVar3.F4(fQ0);
        float fA1 = hVar.A1();
        float fA12 = hVar2.A1();
        boolean zIsNaN9 = Float.isNaN(fA1);
        boolean zIsNaN10 = Float.isNaN(fA12);
        float f16 = (f10 * fA12) + (f11 * fA1);
        if (zIsNaN9) {
            fA1 = fA12;
        } else if (!zIsNaN10) {
            fA1 = f16;
        }
        hVar3.l5(fA1);
        float fF2 = hVar.F2();
        float fF22 = hVar2.F2();
        boolean zIsNaN11 = Float.isNaN(fF2);
        boolean zIsNaN12 = Float.isNaN(fF22);
        float f17 = (f10 * fF22) + (f11 * fF2);
        if (zIsNaN11) {
            fF2 = fF22;
        } else if (!zIsNaN12) {
            fF2 = f17;
        }
        hVar3.y6(fF2);
        float fR1 = hVar.R1();
        float fR12 = hVar2.R1();
        boolean zIsNaN13 = Float.isNaN(fR1);
        boolean zIsNaN14 = Float.isNaN(fR12);
        float f18 = (f10 * fR12) + (f11 * fR1);
        if (zIsNaN13) {
            fR1 = fR12;
        } else if (!zIsNaN14) {
            fR1 = f18;
        }
        hVar3.W5(fR1);
        float fW0 = hVar.w0();
        float fW02 = hVar2.w0();
        boolean zIsNaN15 = Float.isNaN(fW0);
        boolean zIsNaN16 = Float.isNaN(fW02);
        float f19 = (f10 * fW02) + (f11 * fW0);
        if (zIsNaN15) {
            fW0 = fW02;
        } else if (!zIsNaN16) {
            fW0 = f19;
        }
        hVar3.l4(fW0);
        float fK3 = hVar.k3();
        float fK32 = hVar2.k3();
        boolean zIsNaN17 = Float.isNaN(fK3);
        boolean zIsNaN18 = Float.isNaN(fK32);
        float f20 = (f10 * fK32) + (f11 * fK3);
        if (zIsNaN17) {
            fK3 = fK32;
        } else if (!zIsNaN18) {
            fK3 = f20;
        }
        hVar3.K6(fK3);
        float fT1 = hVar.t1();
        float fT12 = hVar2.t1();
        boolean zIsNaN19 = Float.isNaN(fT1);
        boolean zIsNaN20 = Float.isNaN(fT12);
        float f21 = (f10 * fT12) + (f11 * fT1);
        if (zIsNaN19) {
            fT1 = fT12;
        } else if (!zIsNaN20) {
            fT1 = f21;
        }
        hVar3.g5(fT1);
        float fM3 = hVar.m3();
        float fM32 = hVar2.m3();
        boolean zIsNaN21 = Float.isNaN(fM3);
        boolean zIsNaN22 = Float.isNaN(fM32);
        float f22 = (f10 * fM32) + (f11 * fM3);
        if (zIsNaN21) {
            fM3 = fM32;
        } else if (!zIsNaN22) {
            fM3 = f22;
        }
        hVar3.P6(fM3);
        float fU1 = hVar.u1();
        float fU12 = hVar2.u1();
        boolean zIsNaN23 = Float.isNaN(fU1);
        boolean zIsNaN24 = Float.isNaN(fU12);
        float f23 = (f10 * fU12) + (f11 * fU1);
        if (zIsNaN23) {
            fU1 = fU12;
        } else if (!zIsNaN24) {
            fU1 = f23;
        }
        hVar3.h5(fU1);
        float fP1 = hVar.P1();
        float fP12 = hVar2.P1();
        boolean zIsNaN25 = Float.isNaN(fP1);
        boolean zIsNaN26 = Float.isNaN(fP12);
        float f24 = (f10 * fP12) + (f11 * fP1);
        if (zIsNaN25) {
            fP1 = fP12;
        } else if (!zIsNaN26) {
            fP1 = f24;
        }
        hVar3.Q5(fP1);
        float fL1 = hVar.L1();
        float fL12 = hVar2.L1();
        boolean zIsNaN27 = Float.isNaN(fL1);
        boolean zIsNaN28 = Float.isNaN(fL12);
        float f25 = (f10 * fL12) + (f11 * fL1);
        if (zIsNaN27) {
            fL1 = fL12;
        } else if (!zIsNaN28) {
            fL1 = f25;
        }
        hVar3.H5(fL1);
        float fN1 = hVar.N1();
        float fN12 = hVar2.N1();
        boolean zIsNaN29 = Float.isNaN(fN1);
        boolean zIsNaN30 = Float.isNaN(fN12);
        float f26 = (f10 * fN12) + (f11 * fN1);
        if (zIsNaN29) {
            fN1 = fN12;
        } else if (!zIsNaN30) {
            fN1 = f26;
        }
        hVar3.I5(fN1);
        float fJ1 = hVar.J1();
        float fJ12 = hVar2.J1();
        boolean zIsNaN31 = Float.isNaN(fJ1);
        boolean zIsNaN32 = Float.isNaN(fJ12);
        float f27 = (f10 * fJ12) + (f11 * fJ1);
        if (zIsNaN31) {
            fJ1 = fJ12;
        } else if (!zIsNaN32) {
            fJ1 = f27;
        }
        hVar3.v5(fJ1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public static final Object v(@qd.m Object obj, @qd.m Object obj2, float f10) {
        androidx.compose.ui.graphics.shadow.l[] lVarArr;
        androidx.compose.ui.graphics.shadow.l[] lVarArr2;
        if (obj == null && obj2 == null) {
            return null;
        }
        boolean z10 = obj instanceof Object[];
        boolean z11 = obj2 instanceof Object[];
        if (!z10 && !z11) {
            return androidx.compose.ui.graphics.shadow.n.a(obj instanceof androidx.compose.ui.graphics.shadow.l ? (androidx.compose.ui.graphics.shadow.l) obj : null, obj2 instanceof androidx.compose.ui.graphics.shadow.l ? (androidx.compose.ui.graphics.shadow.l) obj2 : null, f10);
        }
        if (z10) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<androidx.compose.ui.graphics.shadow.Shadow>");
            lVarArr = (androidx.compose.ui.graphics.shadow.l[]) obj;
        } else {
            Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.ui.graphics.shadow.Shadow");
            lVarArr = new androidx.compose.ui.graphics.shadow.l[]{obj};
        }
        if (z11) {
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Array<androidx.compose.ui.graphics.shadow.Shadow>");
            lVarArr2 = (androidx.compose.ui.graphics.shadow.l[]) obj2;
        } else {
            Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.graphics.shadow.Shadow");
            lVarArr2 = new androidx.compose.ui.graphics.shadow.l[]{obj2};
        }
        return p(lVarArr, lVarArr2, f10);
    }

    public static final void w(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        hVar3.r4(j2.q(hVar.C0(), hVar2.C0(), f10));
        hVar3.q4(o(hVar.z0(), hVar.C0(), hVar2.z0(), hVar2.C0(), f10));
    }

    public static final void x(@qd.l h hVar, @qd.l h hVar2, float f10, @qd.l h hVar3) {
        if (!(androidx.compose.ui.unit.a0.l(hVar.b1()) == 0)) {
            if (!((hVar2.b1() & 1095216660480L) == 0)) {
                hVar3.Z4(androidx.compose.ui.unit.b0.u(hVar.b1(), hVar2.b1(), f10));
            }
        }
        if (!((hVar.H1() & 1095216660480L) == 0)) {
            if (!((hVar2.H1() & 1095216660480L) == 0)) {
                hVar3.s5(androidx.compose.ui.unit.b0.u(hVar.H1(), hVar2.H1(), f10));
            }
        }
        if (!((hVar.B1() & 1095216660480L) == 0)) {
            if (!((1095216660480L & hVar2.B1()) == 0)) {
                hVar3.m5(androidx.compose.ui.unit.b0.u(hVar.B1(), hVar2.B1(), f10));
            }
        }
        hVar3.N4(f10 < 0.5f ? hVar.a1() : hVar2.a1());
        hVar3.v6(f10 < 0.5f ? hVar.A2() : hVar2.A2());
        hVar3.Z3(f10 < 0.5f ? hVar.j0() : hVar2.j0());
        hVar3.q5(f10 < 0.5f ? hVar.C1() : hVar2.C1());
        hVar3.u6(f10 < 0.5f ? hVar.z2() : hVar2.z2());
        int iZ2 = (hVar.z2() & f12948q) >> 17;
        int iZ22 = (hVar2.z2() & f12948q) >> 17;
        if (iZ2 <= 0 || iZ22 <= 0) {
            return;
        }
        hVar3.u6(((((androidx.compose.ui.util.f.s(iZ2, iZ22, f10) / 100) * 100) << 17) & f12948q) | (hVar3.z2() & (-134086657)));
    }

    private static final int y(y1 y1Var) {
        return y1Var.s0(y1Var.f6066b - 1);
    }

    private static final boolean z(y1 y1Var, int i10) {
        y1Var.b0(i10);
        return true;
    }
}