package androidx.compose.material;

import androidx.compose.animation.core.s1;
import androidx.compose.runtime.h0;
import androidx.compose.ui.layout.t2;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001f\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001aA\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0018\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aK\u0010\u001d\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001c2\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aA\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001c2\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a5\u0010!\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001cH\u0007¢\u0006\u0004\b!\u0010\"\u001a-\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010$\u001a3\u0010)\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001a#\u0010+\u001a\u00020\u000b*\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010,\u001a3\u0010-\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010*\u001a;\u0010.\u001a\u00020\u000b*\u00020\u00142\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00104\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101\"\u0014\u00106\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101\"\u0014\u0010:\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010<\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00109\"\u0014\u0010>\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00109\"\u0014\u0010@\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00109\"\u0014\u0010B\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u00109\"\u0014\u0010D\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u00109\"\u0014\u0010F\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u00109\"\u0014\u0010H\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u00109\"\u0014\u0010J\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u00109\"\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M\"\u0014\u0010P\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010M\"\u0014\u0010R\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010M\"\u0014\u0010T\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010M\"\u0014\u0010V\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u00109\"\u0014\u0010X\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u00109\"\u0014\u0010Z\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\bY\u00101\"\u0014\u0010\\\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b[\u00101\"\u0014\u0010^\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b]\u00101\"\u0014\u0010_\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u00101\"\u0014\u0010`\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u00109\"\u0014\u0010a\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u00109\"\u0014\u0010b\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010M¨\u0006j²\u0006\f\u0010c\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010d\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010e\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010f\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010g\u001a\u0002078\nX\u008a\u0084\u0002²\u0006\f\u0010h\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010i\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "j0", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "", "progress", "modifier", "Landroidx/compose/ui/graphics/h2;", "color", "backgroundColor", "Landroidx/compose/ui/graphics/n5;", "strokeCap", "", "N", "(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V", "L", "(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V", "O", "(FLandroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V", "M", "(Landroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/drawscope/f;", "startFraction", "endFraction", "strokeWidth", "h0", "(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V", "i0", "(Landroidx/compose/ui/graphics/drawscope/f;JFI)V", "Landroidx/compose/ui/unit/i;", "v", "(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V", "w", "(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V", "x", "(FLandroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V", "y", "(Landroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V", "startAngle", "sweep", "Landroidx/compose/ui/graphics/drawscope/n;", "stroke", "d0", "(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V", "e0", "(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V", "f0", "g0", "(Landroidx/compose/ui/graphics/drawscope/f;FFFJLandroidx/compose/ui/graphics/drawscope/n;)V", "a", "F", "LinearIndicatorHeight", "b", "LinearIndicatorWidth", "c", "CircularIndicatorDiameter", "", "d", "I", "LinearAnimationDuration", "e", "FirstLineHeadDuration", "f", "FirstLineTailDuration", "g", "SecondLineHeadDuration", "h", "SecondLineTailDuration", "i", "FirstLineHeadDelay", "j", "FirstLineTailDelay", "k", "SecondLineHeadDelay", "l", "SecondLineTailDelay", "Landroidx/compose/animation/core/e0;", "m", "Landroidx/compose/animation/core/e0;", "FirstLineHeadEasing", "n", "FirstLineTailEasing", "o", "SecondLineHeadEasing", "p", "SecondLineTailEasing", "q", "RotationsPerCycle", "r", "RotationDuration", "s", "StartAngleOffset", "t", "BaseRotationAngle", "u", "JumpRotationAngle", "RotationAngleOffset", "HeadAndTailAnimationDuration", "HeadAndTailDelayDuration", "CircularEasing", "firstLineHead", "firstLineTail", "secondLineHead", "secondLineTail", "currentRotation", "baseRotation", "endAngle", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,608:1\n113#2:609\n113#2:740\n113#2:741\n65#3,10:610\n65#3,10:675\n1#4:620\n1047#5,6:621\n1047#5,6:627\n1047#5,6:633\n1047#5,6:639\n1047#5,6:645\n1047#5,6:651\n1047#5,6:686\n1047#5,6:693\n1047#5,6:699\n1047#5,6:705\n57#6:657\n61#6:660\n57#6:711\n61#6:726\n61#6:729\n60#7:658\n70#7:661\n53#7,3:664\n53#7,3:668\n53#7,3:672\n60#7:712\n53#7,3:715\n53#7,3:719\n70#7:727\n70#7:730\n22#8:659\n22#8:662\n22#8:713\n22#8:728\n22#8:731\n30#9:663\n30#9:667\n30#9:671\n30#9:714\n75#10:685\n75#10:692\n33#11:718\n60#12,4:722\n85#13:732\n85#13:733\n85#13:734\n85#13:735\n85#13:736\n85#13:737\n85#13:738\n85#13:739\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material/ProgressIndicatorKt\n*L\n58#1:609\n551#1:740\n555#1:741\n110#1:610,10\n315#1:675,10\n116#1:621,6\n156#1:627,6\n169#1:633,6\n182#1:639,6\n195#1:645,6\n207#1:651,6\n321#1:686,6\n388#1:693,6\n402#1:699,6\n409#1:705,6\n243#1:657\n244#1:660\n464#1:711\n117#1:726\n208#1:729\n243#1:658\n244#1:661\n255#1:664,3\n267#1:668,3\n268#1:672,3\n464#1:712\n470#1:715,3\n471#1:719,3\n117#1:727\n208#1:730\n243#1:659\n244#1:662\n464#1:713\n117#1:728\n208#1:731\n255#1:663\n267#1:667\n268#1:671\n470#1:714\n316#1:685\n355#1:692\n471#1:718\n533#1:722,4\n151#1:732\n164#1:733\n177#1:734\n190#1:735\n360#1:736\n374#1:737\n383#1:738\n397#1:739\n*E\n"})
public final class xg {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f19802d = 1800;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f19803e = 750;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19804f = 850;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19805g = 567;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f19806h = 533;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f19807i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f19808j = 333;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f19809k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f19810l = 1267;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f19815q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f19816r = 1332;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f19817s = -90.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f19818t = 286.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f19819u = 290.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f19820v = 216.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f19821w = 666;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f19822x = 666;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19799a = bg.f16379a.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19800b = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19801c = 40;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f19811m = new androidx.compose.animation.core.e0(0.2f, 0.0f, 0.8f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f19812n = new androidx.compose.animation.core.e0(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f19813o = new androidx.compose.animation.core.e0(0.0f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f19814p = new androidx.compose.animation.core.e0(0.1f, 0.0f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f19823y = new androidx.compose.animation.core.e0(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        v(f10, g0Var, j10, f11, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    private static final int B(androidx.compose.runtime.d9<Integer> d9Var) {
        return d9Var.getValue().intValue();
    }

    private static final float C(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(s1.b bVar) {
        bVar.h(f19816r);
        bVar.a(Float.valueOf(0.0f), 0).c(f19823y);
        bVar.a(Float.valueOf(f19819u), 666);
        return Unit.f107790a;
    }

    private static final float E(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(s1.b bVar) {
        bVar.h(f19816r);
        bVar.a(Float.valueOf(0.0f), 666).c(f19823y);
        bVar.a(Float.valueOf(f19819u), bVar.e());
        return Unit.f107790a;
    }

    private static final float G(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(long j10, androidx.compose.ui.graphics.drawscope.n nVar, float f10, long j11, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.ui.graphics.drawscope.f fVar) {
        e0(fVar, j10, nVar);
        g0(fVar, ((Number) d9Var3.getValue()).floatValue() + ((B(d9Var) * f19820v) % 360.0f) + f19817s + C(d9Var4), f10, Math.abs(E(d9Var2) - G(d9Var3)), j11, nVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        w(g0Var, j10, f10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(f10, g0Var, j10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.g0 g0Var, long j10, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(g0Var, j10, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.internal.k0(endOffset = 9344, key = 1501635280, startOffset = 6424)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void L(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long j12;
        long j13;
        int i14;
        final androidx.compose.ui.g0 g0Var3;
        final int i15;
        final long j14;
        final long j15;
        androidx.compose.ui.g0 g0Var4;
        long jW;
        int i16;
        long j16;
        long j17;
        final long j18;
        final int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1501635280);
        int i18 = i12 & 1;
        if (i18 != 0) {
            i13 = i11 | 6;
            g0Var2 = g0Var;
        } else if ((i11 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i11;
        } else {
            g0Var2 = g0Var;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            j12 = j10;
            i13 |= ((i12 & 2) == 0 && h0VarA0.U(j12)) ? 32 : 16;
        } else {
            j12 = j10;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            j13 = j11;
            i13 |= ((i12 & 4) == 0 && h0VarA0.U(j13)) ? 256 : 128;
        } else {
            j13 = j11;
        }
        if ((i11 & 3072) == 0) {
            if ((i12 & 8) == 0) {
                i14 = i10;
                int i19 = h0VarA0.T(i14) ? 2048 : 1024;
                i13 |= i19;
            } else {
                i14 = i10;
            }
            i13 |= i19;
        } else {
            i14 = i10;
        }
        if (h0VarA0.r((i13 & 1171) != 1170, i13 & 1)) {
            h0VarA0.u0();
            if ((i11 & 1) == 0 || h0VarA0.H()) {
                g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if ((i12 & 2) != 0) {
                    j12 = sc.f19294a.a(h0VarA0, 6).j();
                    i13 &= -113;
                }
                long j19 = j12;
                if ((i12 & 4) != 0) {
                    jW = androidx.compose.ui.graphics.h2.w(j19, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    i13 &= -897;
                } else {
                    jW = j13;
                }
                if ((i12 & 8) != 0) {
                    androidx.compose.ui.graphics.n5.f32807b.getClass();
                    i13 &= -7169;
                    i14 = androidx.compose.ui.graphics.n5.f32808c;
                }
                long j20 = jW;
                i16 = i13;
                j16 = j19;
                j17 = j20;
            } else {
                h0VarA0.E();
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                }
                if ((i12 & 4) != 0) {
                    i13 &= -897;
                }
                if ((i12 & 8) != 0) {
                    i13 &= -7169;
                }
                g0Var4 = g0Var2;
                j17 = j13;
                long j21 = j12;
                i16 = i13;
                j16 = j21;
            }
            h0VarA0.i0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1501635280, i16, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:144)");
            }
            androidx.compose.animation.core.j1 j1VarJ = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new fg();
                h0VarA0.h0(objR0);
            }
            androidx.compose.animation.core.h1 h1VarG = androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR0), null, 0L, 6, null);
            int i20 = androidx.compose.animation.core.j1.f6673f | 432 | (androidx.compose.animation.core.h1.f6627d << 9);
            androidx.compose.ui.g0 g0Var5 = g0Var4;
            int i21 = i16;
            final long j22 = j17;
            final androidx.compose.runtime.d9 d9VarD = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, h1VarG, null, h0VarA0, i20, 8);
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new gg();
                h0VarA0.h0(objR02);
            }
            final androidx.compose.runtime.d9 d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR02), null, 0L, 6, null), null, h0VarA0, i20, 8);
            Object objR03 = h0VarA0.r0();
            if (objR03 == aVar.a()) {
                objR03 = new hg();
                h0VarA0.h0(objR03);
            }
            final androidx.compose.runtime.d9 d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR03), null, 0L, 6, null), null, h0VarA0, i20, 8);
            Object objR04 = h0VarA0.r0();
            if (objR04 == aVar.a()) {
                objR04 = new ig();
                h0VarA0.h0(objR04);
            }
            final androidx.compose.runtime.d9 d9VarD4 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR04), null, 0L, 6, null), null, h0VarA0, i20, 8);
            androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.w5.c(j0(g0Var5)), f19800b, f19799a);
            boolean zM = ((((i21 & 7168) ^ 3072) > 2048 && h0VarA0.T(i14)) || (i21 & 3072) == 2048) | ((((i21 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(j22)) || (i21 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.M(d9VarD) | h0VarA0.M(d9VarD2) | ((((i21 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0VarA0.U(j16)) || (i21 & 48) == 32) | h0VarA0.M(d9VarD3) | h0VarA0.M(d9VarD4);
            Object objR05 = h0VarA0.r0();
            if (zM || objR05 == aVar.a()) {
                j18 = j16;
                i17 = i14;
                objR05 = new Function1() { // from class: androidx.compose.material.jg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return xg.X(j22, i17, j18, d9VarD, d9VarD2, d9VarD3, d9VarD4, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR05);
            } else {
                j18 = j16;
                i17 = i14;
            }
            androidx.compose.foundation.q1.e(g0VarY, (Function1) objR05, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            j15 = j22;
            i15 = i17;
            j14 = j18;
            g0Var3 = g0Var5;
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
            i15 = i14;
            j14 = j12;
            j15 = j13;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.kg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xg.Y(g0Var3, j14, j15, i15, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10129, key = -819397058, startOffset = 9850)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void M(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long j12;
        long j13;
        final androidx.compose.ui.g0 g0Var3;
        final long j14;
        final long j15;
        long jW;
        long j16;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-819397058);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                j12 = j10;
                int i14 = h0VarA0.U(j12) ? 32 : 16;
                i12 |= i14;
            } else {
                j12 = j10;
            }
            i12 |= i14;
        } else {
            j12 = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                j13 = j11;
                int i15 = h0VarA0.U(j13) ? 256 : 128;
                i12 |= i15;
            } else {
                j13 = j11;
            }
            i12 |= i15;
        } else {
            j13 = j11;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if ((i11 & 2) != 0) {
                    j12 = sc.f19294a.a(h0VarA0, 6).j();
                    i12 &= -113;
                }
                long j17 = j12;
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                    g0Var4 = g0Var5;
                    jW = androidx.compose.ui.graphics.h2.w(j17, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                    j16 = j17;
                } else {
                    jW = j13;
                    j16 = j17;
                    g0Var4 = g0Var5;
                }
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                jW = j13;
                g0Var4 = g0Var2;
                j16 = j12;
            }
            h0VarA0.i0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-819397058, i12, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:233)");
            }
            androidx.compose.ui.graphics.n5.f32807b.getClass();
            L(g0Var4, j16, jW, androidx.compose.ui.graphics.n5.f32808c, h0VarA0, i12 & androidx.media3.exoplayer.analytics.b.f50371b0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var3 = g0Var4;
            j14 = j16;
            j15 = jW;
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
            j14 = j12;
            j15 = j13;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.eg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return xg.Z(g0Var3, j14, j15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    @androidx.compose.runtime.internal.k0(endOffset = 5596, key = -531984864, startOffset = 4825)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(@androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        long j13;
        int i14;
        androidx.compose.ui.g0 g0Var3;
        final int i15;
        final long j14;
        final long j15;
        androidx.compose.runtime.o7 o7VarC0;
        long jW;
        final int i16;
        final long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-531984864);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.R(f10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 == 0) {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                j12 = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(j12)) ? 256 : 128;
            } else {
                j12 = j10;
            }
            if ((i11 & 3072) != 0) {
                j13 = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(j13)) ? 2048 : 1024;
            } else {
                j13 = j11;
            }
            if ((i11 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    i14 = i10;
                    int i18 = h0VarA0.T(i14) ? 16384 : 8192;
                    i13 |= i18;
                } else {
                    i14 = i10;
                }
                i13 |= i18;
            } else {
                i14 = i10;
            }
            boolean z10 = true;
            if (h0VarA0.r((i13 & 9363) == 9362, i13 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                i15 = i14;
                j14 = j12;
                j15 = j13;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 4) != 0) {
                        j12 = sc.f19294a.a(h0VarA0, 6).j();
                        i13 &= -897;
                    }
                    long j17 = j12;
                    if ((i12 & 8) != 0) {
                        jW = androidx.compose.ui.graphics.h2.w(j17, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                        i13 &= -7169;
                    } else {
                        jW = j13;
                    }
                    if ((i12 & 16) != 0) {
                        androidx.compose.ui.graphics.n5.f32807b.getClass();
                        i13 &= -57345;
                        i14 = androidx.compose.ui.graphics.n5.f32808c;
                    }
                    j13 = jW;
                    j12 = j17;
                } else {
                    h0VarA0.E();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                    g0Var3 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-531984864, i13, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:108)");
                }
                float f11 = f10 < 0.0f ? 0.0f : f10;
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                androidx.compose.ui.g0 g0VarJ0 = j0(g0Var3);
                Float fValueOf = Float.valueOf(f11);
                if (Float.isNaN(f11)) {
                    fValueOf = null;
                }
                androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.w5.e(g0VarJ0, fValueOf != null ? fValueOf.floatValue() : 0.0f, null, 0, 6, null), f19800b, f19799a);
                boolean zR = ((((i13 & 7168) ^ 3072) > 2048 && h0VarA0.U(j13)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && h0VarA0.T(i14)) || (i13 & 24576) == 16384) | h0VarA0.R(f11);
                if ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0VarA0.U(j12)) && (i13 & androidx.media3.exoplayer.i5.R0) != 256) {
                    z10 = false;
                }
                boolean z11 = zR | z10;
                Object objR0 = h0VarA0.r0();
                if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    final float f12 = f11;
                    i16 = i14;
                    j14 = j12;
                    j16 = j13;
                    objR0 = new Function1() { // from class: androidx.compose.material.mg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return xg.a0(j16, i16, f12, j14, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                } else {
                    i16 = i14;
                    j14 = j12;
                    j16 = j13;
                }
                androidx.compose.foundation.q1.e(g0VarY, (Function1) objR0, h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                j15 = j16;
                i15 = i16;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                final long j18 = j14;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.og
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xg.b0(f10, g0Var4, j18, j15, i15, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 48;
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        if ((i11 & 24576) != 0) {
        }
        boolean z102 = true;
        if (h0VarA0.r((i13 & 9363) == 9362, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 9752, key = -850309746, startOffset = 9442)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O(final float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        long j13;
        final androidx.compose.ui.g0 g0Var3;
        final long j14;
        final long j15;
        androidx.compose.runtime.o7 o7VarC0;
        long j16;
        long jW;
        long j17;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-850309746);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.R(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j12 = j10;
                    int i14 = h0VarA0.U(j12) ? 256 : 128;
                    i12 |= i14;
                } else {
                    j12 = j10;
                }
                i12 |= i14;
            } else {
                j12 = j10;
            }
            if ((i10 & 3072) != 0) {
                j13 = j11;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(j13)) ? 2048 : 1024;
            } else {
                j13 = j11;
            }
            if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j14 = j12;
                j15 = j13;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                        j16 = sc.f19294a.a(h0VarA0, 6).j();
                    } else {
                        j16 = j12;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        g0Var4 = g0Var5;
                        jW = androidx.compose.ui.graphics.h2.w(j16, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
                        j17 = j16;
                    } else {
                        jW = j13;
                        j17 = j16;
                        g0Var4 = g0Var5;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    jW = j13;
                    g0Var4 = g0Var2;
                    j17 = j12;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-850309746, i12, -1, "androidx.compose.material.LinearProgressIndicator (ProgressIndicator.kt:225)");
                }
                androidx.compose.ui.graphics.n5.f32807b.getClass();
                N(f10, g0Var4, j17, jW, androidx.compose.ui.graphics.n5.f32808c, h0VarA0, i12 & 8190, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j14 = j17;
                j15 = jW;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xg.c0(f10, g0Var3, j14, j15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if (h0VarA0.r((i12 & 1171) == 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(s1.b bVar) {
        bVar.h(1800);
        bVar.a(Float.valueOf(0.0f), 0).c(f19811m);
        bVar.a(Float.valueOf(1.0f), f19803e);
        return Unit.f107790a;
    }

    private static final float Q(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(s1.b bVar) {
        bVar.h(1800);
        bVar.a(Float.valueOf(0.0f), f19808j).c(f19812n);
        bVar.a(Float.valueOf(1.0f), 1183);
        return Unit.f107790a;
    }

    private static final float S(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(s1.b bVar) {
        bVar.h(1800);
        bVar.a(Float.valueOf(0.0f), 1000).c(f19813o);
        bVar.a(Float.valueOf(1.0f), 1567);
        return Unit.f107790a;
    }

    private static final float U(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(s1.b bVar) {
        bVar.h(1800);
        bVar.a(Float.valueOf(0.0f), f19810l).c(f19814p);
        bVar.a(Float.valueOf(1.0f), 1800);
        return Unit.f107790a;
    }

    private static final float W(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(long j10, int i10, long j11, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        h0(fVar, 0.0f, 1.0f, j10, fIntBitsToFloat, i10);
        if (Q(d9Var) - S(d9Var2) > 0.0f) {
            h0(fVar, ((Number) d9Var.getValue()).floatValue(), ((Number) d9Var2.getValue()).floatValue(), j11, fIntBitsToFloat, i10);
        }
        if (U(d9Var3) - W(d9Var4) > 0.0f) {
            h0(fVar, ((Number) d9Var3.getValue()).floatValue(), ((Number) d9Var4.getValue()).floatValue(), j11, fIntBitsToFloat, i10);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        L(g0Var, j10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        M(g0Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(long j10, int i10, float f10, long j11, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        h0(fVar, 0.0f, 1.0f, j10, fIntBitsToFloat, i10);
        h0(fVar, 0.0f, f10, j11, fIntBitsToFloat, i10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        N(f10, g0Var, j10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        O(f10, g0Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void d0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        float f12 = 2;
        float fG = nVar.g() / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32)) - (f12 * fG);
        androidx.compose.ui.graphics.drawscope.f.K2(fVar, j10, f10, f11, false, (((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, nVar, null, 0, 832, null);
    }

    private static final void e0(androidx.compose.ui.graphics.drawscope.f fVar, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        d0(fVar, 0.0f, 360.0f, j10, nVar);
    }

    private static final void f0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        d0(fVar, f10, f11, j10, nVar);
    }

    public static Unit g(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    private static final void g0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, float f12, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        int iC = nVar.c();
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        d0(fVar, f10 + (iC == androidx.compose.ui.graphics.n5.f32808c ? 0.0f : ((f11 / (f19801c / 2)) * 57.29578f) / 2.0f), Math.max(f12, 0.1f), j10, nVar);
    }

    private static final void h0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, float f12, int i10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        float f13 = 2;
        float f14 = fIntBitsToFloat2 / f13;
        boolean z10 = fVar.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr;
        float f15 = (z10 ? f10 : 1.0f - f11) * fIntBitsToFloat;
        float f16 = (z10 ? f11 : 1.0f - f10) * fIntBitsToFloat;
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 == androidx.compose.ui.graphics.n5.f32808c || fIntBitsToFloat2 > fIntBitsToFloat) {
            androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), f12, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f17 = f12 / f13;
        ClosedFloatingPointRange closedFloatingPointRangeE = RangesKt.e(f17, fIntBitsToFloat - f17);
        float fFloatValue = ((Number) RangesKt.N(Float.valueOf(f15), closedFloatingPointRangeE)).floatValue();
        float fFloatValue2 = ((Number) RangesKt.N(Float.valueOf(f16), closedFloatingPointRangeE)).floatValue();
        if (Math.abs(f11 - f10) > 0.0f) {
            androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), f12, i10, null, 0.0f, null, 0, g4.b.f96925h, null);
        }
    }

    private static final void i0(androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, int i10) {
        h0(fVar, 0.0f, 1.0f, j10, f10, i10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 j0(@qd.l androidx.compose.ui.g0 g0Var) {
        final float f10 = 10;
        return androidx.compose.foundation.layout.d8.u(androidx.compose.ui.semantics.y.e(androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material.sg
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return xg.k0(f10, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        }), true, new tg()), 0.0f, f10, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 k0(float f10, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final int iF8 = h1Var.f8(f10);
        long jX = cVar.x();
        int i10 = iF8 * 2;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(jX, 0, i10));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1() - i10, null, new Function1() { // from class: androidx.compose.material.wg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xg.l0(t2VarZ0, iF8, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, -i10, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private static final Unit m0(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0132  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.internal.k0(endOffset = 14018, key = 1746618448, startOffset = 13123)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(@androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, @qd.m androidx.compose.ui.g0 g0Var, long j10, float f11, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        int i14;
        float fB;
        int i15;
        long j13;
        int i16;
        int i17;
        androidx.compose.runtime.o7 o7VarC0;
        float f12;
        final androidx.compose.ui.graphics.drawscope.n nVar;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1746618448);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.R(f10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i18 = i12 & 2;
        if (i18 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                j12 = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(j12)) ? 256 : 128;
            } else {
                j12 = j10;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    fB = f11;
                    i13 |= h0VarA0.R(fB) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i11 & 24576) == 0) {
                        j13 = j11;
                        i13 |= h0VarA0.U(j13) ? 16384 : 8192;
                    }
                    if ((i11 & n.c.f61245m) != 0) {
                        i16 = i10;
                        i13 |= ((i12 & 32) == 0 && h0VarA0.T(i16)) ? 131072 : 65536;
                    } else {
                        i16 = i10;
                    }
                    boolean z11 = true;
                    if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                        h0VarA0.E();
                        i17 = i16;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i12 & 4) != 0) {
                                j12 = sc.f19294a.a(h0VarA0, 6).j();
                                i13 &= -897;
                            }
                            if (i14 != 0) {
                                fB = bg.f16379a.b();
                            }
                            if (i15 != 0) {
                                androidx.compose.ui.graphics.h2.f32494b.getClass();
                                j13 = androidx.compose.ui.graphics.h2.f32506n;
                            }
                            if ((i12 & 32) != 0) {
                                androidx.compose.ui.graphics.n5.f32807b.getClass();
                                i13 &= -458753;
                                i17 = androidx.compose.ui.graphics.n5.f32808c;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1746618448, i13, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:313)");
                            }
                            f12 = f10 >= 0.0f ? 0.0f : f10;
                            if (f12 > 1.0f) {
                                f12 = 1.0f;
                            }
                            nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fB), 0.0f, i17, 0, null, 26, null);
                            Float fValueOf = Float.valueOf(f12);
                            if (Float.isNaN(f12)) {
                                fValueOf = null;
                            }
                            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.w5.e(g0Var2, fValueOf != null ? fValueOf.floatValue() : 0.0f, null, 0, 6, null), f19801c);
                            boolean zR = h0VarA0.R(f12) | ((57344 & i13) != 16384) | h0VarA0.t0(nVar);
                            if ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 || !h0VarA0.U(j12)) && (i13 & androidx.media3.exoplayer.i5.R0) != 256) {
                                z11 = false;
                            }
                            z10 = zR | z11;
                            objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                final float f13 = f12;
                                final long j14 = j12;
                                final long j15 = j13;
                                objR0 = new Function1() { // from class: androidx.compose.material.ug
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return xg.z(f13, j15, nVar, j14, (androidx.compose.ui.graphics.drawscope.f) obj);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.foundation.q1.e(g0VarW, (Function1) objR0, h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 32) != 0) {
                                i13 &= -458753;
                            }
                        }
                        i17 = i16;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        if (f10 >= 0.0f) {
                        }
                        if (f12 > 1.0f) {
                        }
                        nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fB), 0.0f, i17, 0, null, 26, null);
                        Float fValueOf2 = Float.valueOf(f12);
                        if (Float.isNaN(f12)) {
                        }
                        androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.w5.e(g0Var2, fValueOf2 != null ? fValueOf2.floatValue() : 0.0f, null, 0, 6, null), f19801c);
                        boolean zR2 = h0VarA0.R(f12) | ((57344 & i13) != 16384) | h0VarA0.t0(nVar);
                        if (((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256) {
                            z11 = false;
                            z10 = zR2 | z11;
                            objR0 = h0VarA0.r0();
                            if (z10) {
                                final float f132 = f12;
                                final long j142 = j12;
                                final long j152 = j13;
                                objR0 = new Function1() { // from class: androidx.compose.material.ug
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return xg.z(f132, j152, nVar, j142, (androidx.compose.ui.graphics.drawscope.f) obj);
                                    }
                                };
                                h0VarA0.h0(objR0);
                                androidx.compose.foundation.q1.e(g0VarW2, (Function1) objR0, h0VarA0, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                            }
                        } else {
                            z11 = false;
                            z10 = zR2 | z11;
                            objR0 = h0VarA0.r0();
                            if (z10) {
                            }
                        }
                    }
                    final long j16 = j12;
                    final long j17 = j13;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        final float f14 = fB;
                        final int i19 = i17;
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.vg
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xg.A(f10, g0Var3, j16, f14, j17, i19, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                j13 = j11;
                if ((i11 & n.c.f61245m) != 0) {
                }
                boolean z112 = true;
                if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                }
                final long j162 = j12;
                final long j172 = j13;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            fB = f11;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            j13 = j11;
            if ((i11 & n.c.f61245m) != 0) {
            }
            boolean z1122 = true;
            if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
            }
            final long j1622 = j12;
            final long j1722 = j13;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        fB = f11;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        j13 = j11;
        if ((i11 & n.c.f61245m) != 0) {
        }
        boolean z11222 = true;
        if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
        }
        final long j16222 = j12;
        final long j17222 = j13;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.internal.k0(endOffset = 17804, key = -1119119072, startOffset = 14921)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(@qd.m androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long j12;
        float fB;
        int i14;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        final int i16;
        final long j13;
        final float f11;
        final long j14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        int i17;
        float f12;
        final long j16;
        int i18;
        long j17;
        final androidx.compose.ui.graphics.drawscope.n nVar;
        final androidx.compose.runtime.d9 d9VarF;
        final androidx.compose.runtime.d9 d9VarD;
        Object objR0;
        h0.a aVar;
        final androidx.compose.runtime.d9 d9VarD2;
        Object objR02;
        final androidx.compose.runtime.d9 d9VarD3;
        boolean zT0;
        Object objR03;
        final long j18;
        final float f13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1119119072);
        int i19 = i12 & 1;
        if (i19 != 0) {
            i13 = i11 | 6;
            g0Var2 = g0Var;
        } else if ((i11 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i11;
        } else {
            g0Var2 = g0Var;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            j12 = j10;
            i13 |= ((i12 & 2) == 0 && h0VarA0.U(j12)) ? 32 : 16;
        } else {
            j12 = j10;
        }
        int i20 = i12 & 4;
        if (i20 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                fB = f10;
                i13 |= h0VarA0.R(fB) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    i13 |= h0VarA0.U(j11) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        i15 = i10;
                        int i21 = h0VarA0.T(i15) ? 16384 : 8192;
                        i13 |= i21;
                    } else {
                        i15 = i10;
                    }
                    i13 |= i21;
                } else {
                    i15 = i10;
                }
                if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 2) != 0) {
                            j12 = sc.f19294a.a(h0VarA0, 6).j();
                            i13 &= -113;
                        }
                        if (i20 != 0) {
                            fB = bg.f16379a.b();
                        }
                        if (i14 != 0) {
                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                            j15 = androidx.compose.ui.graphics.h2.f32506n;
                        } else {
                            j15 = j11;
                        }
                        if ((i12 & 16) != 0) {
                            androidx.compose.ui.graphics.n5.f32807b.getClass();
                            i17 = androidx.compose.ui.graphics.n5.f32810e;
                            i18 = i13 & (-57345);
                            j17 = j12;
                            f12 = fB;
                            j16 = j15;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1119119072, i18, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:353)");
                            }
                            nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f12), 0.0f, i17, 0, null, 26, null);
                            int i22 = i17;
                            androidx.compose.animation.core.j1 j1VarJ = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
                            androidx.compose.animation.core.b4 b4VarQ = androidx.compose.animation.core.v4.Q(IntCompanionObject.f108310a);
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            androidx.compose.animation.core.h1 h1VarG = androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(6660, 0, androidx.compose.animation.core.v0.e(), 2, null), null, 0L, 6, null);
                            int i23 = androidx.compose.animation.core.j1.f6673f | 432;
                            int i24 = androidx.compose.animation.core.h1.f6627d;
                            d9VarF = androidx.compose.animation.core.o1.f(j1VarJ, 0, 5, b4VarQ, h1VarG, null, h0VarA0, (i24 << 12) | i23, 16);
                            int i25 = i23 | (i24 << 9);
                            d9VarD = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, f19818t, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(f19816r, 0, androidx.compose.animation.core.v0.e(), 2, null), null, 0L, 6, null), null, h0VarA0, i25, 8);
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = new ng();
                                h0VarA0.h0(objR0);
                            }
                            d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, f19819u, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR0), null, 0L, 6, null), null, h0VarA0, i25, 8);
                            objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                                objR02 = new pg();
                                h0VarA0.h0(objR02);
                            }
                            d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, f19819u, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR02), null, 0L, 6, null), null, h0VarA0, i25, 8);
                            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.w5.c(g0Var5), f19801c);
                            zT0 = h0VarA0.t0(nVar) | ((i18 & 7168) != 2048) | h0VarA0.M(d9VarF) | h0VarA0.M(d9VarD2) | h0VarA0.M(d9VarD3) | h0VarA0.M(d9VarD) | ((i18 & 896) != 256) | ((((i18 & org.objectweb.asm.w.Y1) ^ 48) <= 32 && h0VarA0.U(j17)) || (i18 & 48) == 32);
                            objR03 = h0VarA0.r0();
                            if (zT0 || objR03 == aVar.a()) {
                                j18 = j17;
                                f13 = f12;
                                objR03 = new Function1() { // from class: androidx.compose.material.qg
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return xg.H(j16, nVar, f13, j18, d9VarF, d9VarD2, d9VarD3, d9VarD, (androidx.compose.ui.graphics.drawscope.f) obj);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            } else {
                                j18 = j17;
                                f13 = f12;
                            }
                            androidx.compose.foundation.q1.e(g0VarW, (Function1) objR03, h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j14 = j16;
                            f11 = f13;
                            j13 = j18;
                            i16 = i22;
                            g0Var3 = g0Var5;
                        } else {
                            i17 = i15;
                            f12 = fB;
                            j16 = j15;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 16) != 0) {
                            i13 &= -57345;
                        }
                        j16 = j11;
                        g0Var4 = g0Var2;
                        i17 = i15;
                        f12 = fB;
                    }
                    i18 = i13;
                    j17 = j12;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f12), 0.0f, i17, 0, null, 26, null);
                    int i222 = i17;
                    androidx.compose.animation.core.j1 j1VarJ2 = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
                    androidx.compose.animation.core.b4 b4VarQ2 = androidx.compose.animation.core.v4.Q(IntCompanionObject.f108310a);
                    androidx.compose.ui.g0 g0Var52 = g0Var4;
                    androidx.compose.animation.core.h1 h1VarG2 = androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(6660, 0, androidx.compose.animation.core.v0.e(), 2, null), null, 0L, 6, null);
                    int i232 = androidx.compose.animation.core.j1.f6673f | 432;
                    int i242 = androidx.compose.animation.core.h1.f6627d;
                    d9VarF = androidx.compose.animation.core.o1.f(j1VarJ2, 0, 5, b4VarQ2, h1VarG2, null, h0VarA0, (i242 << 12) | i232, 16);
                    int i252 = i232 | (i242 << 9);
                    d9VarD = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, f19818t, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(f19816r, 0, androidx.compose.animation.core.v0.e(), 2, null), null, 0L, 6, null), null, h0VarA0, i252, 8);
                    objR0 = h0VarA0.r0();
                    aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                    }
                    d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, f19819u, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR0), null, 0L, 6, null), null, h0VarA0, i252, 8);
                    objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                    }
                    d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, f19819u, androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h((Function1) objR02), null, 0L, 6, null), null, h0VarA0, i252, 8);
                    androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.w5.c(g0Var52), f19801c);
                    if (((i18 & org.objectweb.asm.w.Y1) ^ 48) <= 32) {
                        zT0 = h0VarA0.t0(nVar) | ((i18 & 7168) != 2048) | h0VarA0.M(d9VarF) | h0VarA0.M(d9VarD2) | h0VarA0.M(d9VarD3) | h0VarA0.M(d9VarD) | ((i18 & 896) != 256) | ((((i18 & org.objectweb.asm.w.Y1) ^ 48) <= 32 && h0VarA0.U(j17)) || (i18 & 48) == 32);
                        objR03 = h0VarA0.r0();
                        if (zT0) {
                            j18 = j17;
                            f13 = f12;
                            objR03 = new Function1() { // from class: androidx.compose.material.qg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return xg.H(j16, nVar, f13, j18, d9VarF, d9VarD2, d9VarD3, d9VarD, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(objR03);
                            androidx.compose.foundation.q1.e(g0VarW2, (Function1) objR03, h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            j14 = j16;
                            f11 = f13;
                            j13 = j18;
                            i16 = i222;
                            g0Var3 = g0Var52;
                        }
                    } else {
                        zT0 = h0VarA0.t0(nVar) | ((i18 & 7168) != 2048) | h0VarA0.M(d9VarF) | h0VarA0.M(d9VarD2) | h0VarA0.M(d9VarD3) | h0VarA0.M(d9VarD) | ((i18 & 896) != 256) | ((((i18 & org.objectweb.asm.w.Y1) ^ 48) <= 32 && h0VarA0.U(j17)) || (i18 & 48) == 32);
                        objR03 = h0VarA0.r0();
                        if (zT0) {
                        }
                    }
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    i16 = i15;
                    j13 = j12;
                    f11 = fB;
                    j14 = j11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.rg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return xg.I(g0Var3, j13, f11, j14, i16, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 3072;
            if ((i11 & 24576) == 0) {
            }
            if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        fB = f10;
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 18292, key = -409649739, startOffset = 17902)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(final float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        float f12;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j11;
        int i13;
        float f13;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        float fB;
        long j13;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-409649739);
        if ((i10 & 6) == 0) {
            f12 = f10;
            i12 = (h0VarA0.R(f12) ? 4 : 2) | i10;
        } else {
            f12 = f10;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                j11 = j10;
                i12 |= ((i11 & 4) == 0 && h0VarA0.U(j11)) ? 256 : 128;
            } else {
                j11 = j10;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f13 = f11;
                    i12 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            j11 = sc.f19294a.a(h0VarA0, 6).j();
                            i12 &= -897;
                        }
                        fB = i13 != 0 ? bg.f16379a.b() : f13;
                        j13 = j11;
                        g0Var4 = g0Var5;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        fB = f13;
                        j13 = j11;
                        g0Var4 = g0Var2;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-409649739, i12, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:430)");
                    }
                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                    long j14 = androidx.compose.ui.graphics.h2.f32506n;
                    androidx.compose.ui.graphics.n5.f32807b.getClass();
                    v(f12, g0Var4, j13, fB, j14, androidx.compose.ui.graphics.n5.f32808c, h0VarA0, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    j12 = j13;
                    f14 = fB;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    j12 = j11;
                    f14 = f13;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.lg
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return xg.J(f10, g0Var3, j12, f14, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            f13 = f11;
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        f13 = f11;
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 18743, key = -392089979, startOffset = 18390)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long j11;
        float f11;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        float fB;
        long j13;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-392089979);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            j11 = j10;
            i12 |= ((i11 & 2) == 0 && h0VarA0.U(j11)) ? 32 : 16;
        } else {
            j11 = j10;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j12 = j11;
                f12 = f11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        j11 = sc.f19294a.a(h0VarA0, 6).j();
                        i12 &= -113;
                    }
                    fB = i14 != 0 ? bg.f16379a.b() : f11;
                    j13 = j11;
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    fB = f11;
                    j13 = j11;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-392089979, i12, -1, "androidx.compose.material.CircularProgressIndicator (ProgressIndicator.kt:446)");
                }
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                long j14 = androidx.compose.ui.graphics.h2.f32506n;
                androidx.compose.ui.graphics.n5.f32807b.getClass();
                w(g0Var4, j13, fB, j14, androidx.compose.ui.graphics.n5.f32810e, h0VarA0, (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j12 = j13;
                f12 = fB;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.dg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xg.K(g0Var3, j12, f12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= androidx.media3.exoplayer.i5.R0;
        f11 = f10;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(float f10, long j10, androidx.compose.ui.graphics.drawscope.n nVar, long j11, androidx.compose.ui.graphics.drawscope.f fVar) {
        e0(fVar, j10, nVar);
        d0(fVar, 270.0f, f10 * 360.0f, j11, nVar);
        return Unit.f107790a;
    }
}