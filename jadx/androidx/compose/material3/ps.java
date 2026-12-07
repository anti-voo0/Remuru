package androidx.compose.material3;

import androidx.compose.animation.core.s1;
import androidx.profileinstaller.n;
import com.amap.api.services.core.AMapException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aE\u0010\u000b\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aj\u0010\u0013\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a?\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010\"\u001a\u00020\n*\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#\u001aO\u0010$\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b$\u0010%\u001aY\u0010&\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b&\u0010'\u001aA\u0010(\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b(\u0010)\u001aK\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b*\u0010+\u001aI\u0010,\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b,\u0010-\u001a5\u0010.\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\rH\u0007¢\u0006\u0004\b.\u0010/\u001a-\u00100\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\rH\u0007¢\u0006\u0004\b0\u00101\u001a3\u00106\u001a\u00020\n*\u00020\u00102\u0006\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\n*\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b8\u00109\u001a3\u0010:\u001a\u00020\n*\u00020\u00102\u0006\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b:\u00107\u001a;\u0010;\u001a\u00020\n*\u00020\u00102\u0006\u00102\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b;\u0010<\"\u001a\u0010@\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010?\"\u001a\u0010C\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010*\u001a\u0004\bB\u0010?\"\u001a\u0010F\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010*\u001a\u0004\bE\u0010?\"\u001a\u0010I\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010*\u001a\u0004\bH\u0010?\"\u0014\u0010L\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bK\u0010&\"\u0014\u0010N\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bM\u0010&\"\u0014\u0010P\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bO\u0010&\"\u0014\u0010R\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bQ\u0010&\"\u0014\u0010T\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bS\u0010&\"\u0014\u0010V\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bU\u0010&\"\u0014\u0010X\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bW\u0010&\"\u0014\u0010Z\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bY\u0010&\"\u0014\u0010\\\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\b[\u0010&\"\u001a\u0010b\u001a\u00020]8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u001a\u0010e\u001a\u00020]8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bc\u0010_\u001a\u0004\bd\u0010a\"\u0014\u0010g\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bf\u0010*\"\u0014\u0010i\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bh\u0010*\"\u0014\u0010k\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bj\u0010&\"\u0014\u0010m\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bl\u0010&\"\u0014\u0010o\u001a\u00020J8\u0000X\u0080T¢\u0006\u0006\n\u0004\bn\u0010&\"\u0014\u0010q\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\bp\u0010*\"\u0014\u0010s\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\br\u0010*\"\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v\"\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bx\u0010v\"\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010v\"\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b|\u0010v\"\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b~\u0010v\"\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010v\"\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010v¨\u0006\u0084\u0001"}, d2 = {"Lkotlin/Function0;", "", "progress", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "color", "trackColor", "Landroidx/compose/ui/graphics/n5;", "strokeCap", "", "c0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "gapSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "Z", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JJIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Y", "(Landroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V", "e0", "(Landroidx/compose/ui/g0;JJIFLandroidx/compose/runtime/h0;II)V", "b0", "(FLandroidx/compose/ui/g0;JJILandroidx/compose/runtime/h0;II)V", "d0", "(FLandroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V", "a0", "(Landroidx/compose/ui/g0;JJLandroidx/compose/runtime/h0;II)V", "startFraction", "endFraction", "strokeWidth", "C0", "(Landroidx/compose/ui/graphics/drawscope/f;FFJFI)V", "H", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V", "I", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJIFLandroidx/compose/runtime/h0;II)V", "J", "(Landroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V", "F", "(Landroidx/compose/ui/g0;JFJIFLandroidx/compose/runtime/h0;II)V", "G", "(FLandroidx/compose/ui/g0;JFJILandroidx/compose/runtime/h0;II)V", "K", "(FLandroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V", "L", "(Landroidx/compose/ui/g0;JFLandroidx/compose/runtime/h0;II)V", "startAngle", "sweep", "Landroidx/compose/ui/graphics/drawscope/n;", "stroke", "y0", "(Landroidx/compose/ui/graphics/drawscope/f;FFJLandroidx/compose/ui/graphics/drawscope/n;)V", "z0", "(Landroidx/compose/ui/graphics/drawscope/f;JLandroidx/compose/ui/graphics/drawscope/n;)V", "A0", "B0", "(Landroidx/compose/ui/graphics/drawscope/f;FFFJLandroidx/compose/ui/graphics/drawscope/n;)V", "a", "O0", "()F", "LinearIndicatorWidth", "b", "N0", "LinearIndicatorHeight", "c", "P0", "StopIndicatorTrailingSpace", "d", "G0", "CircularIndicatorDiameter", "", "e", "LinearAnimationDuration", "f", "FirstLineHeadDuration", "g", "FirstLineTailDuration", "h", "SecondLineHeadDuration", "i", "SecondLineTailDuration", "j", "FirstLineHeadDelay", "k", "FirstLineTailDelay", "l", "SecondLineHeadDelay", "m", "SecondLineTailDelay", "Landroidx/compose/animation/core/e0;", "n", "Landroidx/compose/animation/core/e0;", "K0", "()Landroidx/compose/animation/core/e0;", "LinearIndeterminateProgressEasing", "o", "H0", "CircularProgressEasing", "p", "CircularIndeterminateMinProgress", "q", "CircularIndeterminateMaxProgress", "r", "CircularAnimationProgressDuration", "s", "CircularAnimationAdditionalRotationDelay", "t", "CircularAnimationAdditionalRotationDuration", "u", "CircularAdditionalRotationDegreesTarget", "v", "CircularGlobalRotationDegreesTarget", "Landroidx/compose/animation/core/h1;", "D0", "()Landroidx/compose/animation/core/h1;", "circularIndeterminateGlobalRotationAnimationSpec", "F0", "circularIndeterminateRotationAnimationSpec", "E0", "circularIndeterminateProgressAnimationSpec", "I0", "linearIndeterminateFirstLineHeadAnimationSpec", "J0", "linearIndeterminateFirstLineTailAnimationSpec", "L0", "linearIndeterminateSecondLineHeadAnimationSpec", "M0", "linearIndeterminateSecondLineTailAnimationSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1075:1\n1282#2,6:1076\n1282#2,6:1082\n1282#2,6:1088\n1282#2,6:1094\n1282#2,6:1100\n1282#2,6:1106\n1282#2,6:1150\n1282#2,6:1158\n1282#2,6:1164\n1282#2,6:1171\n1282#2,6:1177\n57#3:1112\n61#3:1115\n57#3:1183\n61#3:1208\n61#3:1211\n57#3:1214\n57#3:1217\n61#3:1221\n61#3:1224\n57#3:1227\n57#3:1230\n61#3:1244\n57#3:1247\n57#3:1250\n61#3:1253\n57#3:1256\n57#3:1259\n60#4:1113\n70#4:1116\n53#4,3:1119\n53#4,3:1143\n53#4,3:1147\n60#4:1184\n53#4,3:1187\n53#4,3:1191\n70#4:1209\n70#4:1212\n60#4:1215\n60#4:1218\n70#4:1222\n70#4:1225\n60#4:1228\n60#4:1231\n70#4:1245\n60#4:1248\n60#4:1251\n70#4:1254\n60#4:1257\n60#4:1260\n22#5:1114\n22#5:1117\n22#5:1185\n22#5:1210\n22#5:1213\n22#5:1219\n22#5:1223\n22#5:1226\n22#5:1232\n22#5:1246\n22#5:1252\n22#5:1255\n22#5:1261\n30#6:1118\n30#6:1142\n30#6:1146\n30#6:1186\n65#7,10:1122\n65#7,10:1132\n65#7,10:1198\n65#7,10:1234\n75#8:1156\n75#8:1170\n1#9:1157\n33#10:1190\n60#11,4:1194\n49#11:1216\n63#11:1220\n49#11:1229\n63#11:1233\n49#11:1249\n49#11:1258\n137#12,2:1262\n249#12,14:1264\n113#13:1278\n113#13:1279\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorKt\n*L\n146#1:1076,6\n155#1:1082,6\n159#1:1088,6\n165#1:1094,6\n286#1:1100,6\n361#1:1106,6\n528#1:1150,6\n532#1:1158,6\n538#1:1164,6\n660#1:1171,6\n707#1:1177,6\n406#1:1112\n407#1:1115\n758#1:1183\n166#1:1208\n168#1:1211\n168#1:1214\n173#1:1217\n287#1:1221\n289#1:1224\n289#1:1227\n294#1:1230\n543#1:1244\n543#1:1247\n548#1:1250\n663#1:1253\n663#1:1256\n668#1:1259\n406#1:1113\n407#1:1116\n418#1:1119,3\n429#1:1143,3\n430#1:1147,3\n758#1:1184\n764#1:1187,3\n765#1:1191,3\n166#1:1209\n168#1:1212\n168#1:1215\n173#1:1218\n287#1:1222\n289#1:1225\n289#1:1228\n294#1:1231\n543#1:1245\n543#1:1248\n548#1:1251\n663#1:1254\n663#1:1257\n668#1:1260\n406#1:1114\n407#1:1117\n758#1:1185\n166#1:1210\n168#1:1213\n173#1:1219\n287#1:1223\n289#1:1226\n294#1:1232\n543#1:1246\n548#1:1252\n663#1:1255\n668#1:1261\n418#1:1118\n429#1:1142\n430#1:1146\n764#1:1186\n422#1:1122,10\n423#1:1132,10\n155#1:1198,10\n528#1:1234,10\n529#1:1156\n632#1:1170\n765#1:1190\n794#1:1194,4\n171#1:1216\n173#1:1220\n292#1:1229\n294#1:1233\n546#1:1249\n666#1:1258\n670#1:1262,2\n670#1:1264,14\n1032#1:1278\n1037#1:1279\n*E\n"})
public final class ps {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f26060a = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26061b = c0.c1.f66821a.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f26062c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f26063d = c0.r.f67748a.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f26064e = 1750;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f26065f = 1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f26066g = 1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f26067h = 850;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f26068i = 850;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f26069j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f26070k = 250;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f26071l = 650;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f26072m = 900;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f26073n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f26074o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final float f26075p = 0.1f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final float f26076q = 0.87f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f26077r = 6000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f26078s = 1500;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f26079t = 300;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final float f26080u = 360.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final float f26081v = 1080.0f;

    static {
        c0.i1 i1Var = c0.i1.f67275a;
        f26073n = i1Var.a();
        f26074o = i1Var.i();
    }

    private static final void A0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        y0(fVar, f10, f11, j10, nVar);
    }

    private static final void B0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, float f12, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        int iC = nVar.c();
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        y0(fVar, f10 + (iC == androidx.compose.ui.graphics.n5.f32808c ? 0.0f : ((f11 / (f26063d / 2)) * 57.29578f) / 2.0f), Math.max(f12, 0.1f), j10, nVar);
    }

    private static final void C0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, float f12, int i10) {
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
        float f18 = fIntBitsToFloat - f17;
        if (f15 < f17) {
            f15 = f17;
        }
        if (f15 > f18) {
            f15 = f18;
        }
        if (f16 < f17) {
            f16 = f17;
        }
        if (f16 <= f18) {
            f18 = f16;
        }
        if (Math.abs(f11 - f10) > 0.0f) {
            androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), f12, i10, null, 0.0f, null, 0, g4.b.f96925h, null);
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> D0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(6000, 0, androidx.compose.animation.core.v0.e(), 2, null), null, 0L, 6, null);
    }

    public static float E(float f10) {
        return f10;
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> E0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new xr()), null, 0L, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(@qd.m androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jC;
        float fJ;
        long j12;
        int i14;
        int iF;
        int i15;
        float f12;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j13;
        final float f13;
        final float f14;
        final int i16;
        final long j14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long jG;
        final float fH;
        final int i17;
        final long j15;
        final long j16;
        final float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(333154241);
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
            jC = j10;
            i13 |= ((i12 & 2) == 0 && h0VarA0.U(jC)) ? 32 : 16;
        } else {
            jC = j10;
        }
        int i19 = i12 & 4;
        if (i19 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                fJ = f10;
                i13 |= h0VarA0.R(fJ) ? 256 : 128;
            }
            if ((i11 & 3072) != 0) {
                j12 = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(j12)) ? 2048 : 1024;
            } else {
                j12 = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    iF = i10;
                    i13 |= h0VarA0.T(iF) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                    f12 = f11;
                } else {
                    f12 = f11;
                    if ((i11 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.R(f12) ? 131072 : 65536;
                    }
                }
                if (h0VarA0.r((i13 & 74899) != 74898, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 2) != 0) {
                            jC = jr.f23901a.c(h0VarA0, 6);
                            i13 &= -113;
                        }
                        if (i19 != 0) {
                            fJ = jr.f23901a.j();
                        }
                        if ((i12 & 8) != 0) {
                            jG = jr.f23901a.g(h0VarA0, 6);
                            i13 &= -7169;
                        } else {
                            jG = j12;
                        }
                        if (i14 != 0) {
                            iF = jr.f23901a.f();
                        }
                        fH = i15 != 0 ? jr.f23901a.h() : f12;
                        i17 = iF;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        g0Var4 = g0Var2;
                        fH = f12;
                        i17 = iF;
                        jG = j12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(333154241, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
                    }
                    final androidx.compose.ui.graphics.drawscope.n nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fJ), 0.0f, i17, 0, null, 26, null);
                    androidx.compose.animation.core.j1 j1VarJ = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
                    androidx.compose.animation.core.h1<Float> h1VarD0 = D0();
                    int i20 = androidx.compose.animation.core.j1.f6673f | 432 | (androidx.compose.animation.core.h1.f6627d << 9);
                    final androidx.compose.runtime.d9 d9VarD = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1080.0f, h1VarD0, null, h0VarA0, i20, 8);
                    final androidx.compose.runtime.d9 d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 360.0f, F0(), null, h0VarA0, i20, 8);
                    final androidx.compose.runtime.d9 d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ, 0.1f, 0.87f, E0(), null, h0VarA0, i20, 8);
                    androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.foundation.w5.c(g0Var4), f26063d);
                    androidx.compose.ui.g0 g0Var5 = g0Var4;
                    boolean zM = ((i13 & 57344) == 16384) | h0VarA0.M(d9VarD3) | ((458752 & i13) == 131072) | ((i13 & 896) == 256) | h0VarA0.M(d9VarD) | h0VarA0.M(d9VarD2) | ((((i13 & 7168) ^ 3072) > 2048 && h0VarA0.U(jG)) || (i13 & 3072) == 2048) | h0VarA0.t0(nVar) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0VarA0.U(jC)) || (i13 & 48) == 32);
                    Object objR0 = h0VarA0.r0();
                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        j15 = jG;
                        j16 = jC;
                        f15 = fJ;
                        objR0 = new Function1() { // from class: androidx.compose.material3.ms
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ps.M(d9VarD3, i17, fH, f15, d9VarD, d9VarD2, j15, nVar, j16, (androidx.compose.ui.graphics.drawscope.f) obj);
                            }
                        };
                        h0VarA0.h0(objR0);
                    } else {
                        j15 = jG;
                        j16 = jC;
                        f15 = fJ;
                    }
                    androidx.compose.foundation.q1.e(g0VarW, (Function1) objR0, h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var5;
                    h0Var2 = h0VarA0;
                    i16 = i17;
                    f13 = fH;
                    f14 = f15;
                    j14 = j15;
                    j13 = j16;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j13 = jC;
                    f13 = f12;
                    f14 = fJ;
                    i16 = iF;
                    j14 = j12;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ns
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.N(g0Var3, j13, f14, j14, i16, f13, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            iF = i10;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            if (h0VarA0.r((i13 & 74899) != 74898, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        fJ = f10;
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        iF = i10;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        if (h0VarA0.r((i13 & 74899) != 74898, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> F0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new zr()), null, 0L, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    @Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @ReplaceWith(expression = "CircularProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\nstrokeWidth = strokeWidth,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(final float f10, @qd.m androidx.compose.ui.g0 g0Var, long j10, float f11, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jC;
        int i14;
        float fJ;
        long jK;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final float f12;
        final long j13;
        final int i17;
        androidx.compose.runtime.o7 o7VarC0;
        int iD;
        float f13;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1472321743);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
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
                if ((i12 & 4) == 0) {
                    jC = j10;
                    int i19 = h0VarA0.U(jC) ? 256 : 128;
                    i13 |= i19;
                } else {
                    jC = j10;
                }
                i13 |= i19;
            } else {
                jC = j10;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    fJ = f11;
                    i13 |= h0VarA0.R(fJ) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jK = j11;
                        int i20 = h0VarA0.U(jK) ? 16384 : 8192;
                        i13 |= i20;
                    } else {
                        jK = j11;
                    }
                    i13 |= i20;
                } else {
                    jK = j11;
                }
                i15 = i12 & 32;
                if (i15 == 0) {
                    if ((196608 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j12 = jC;
                        f12 = fJ;
                        j13 = jK;
                        i17 = i16;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            if (i18 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i12 & 4) != 0) {
                                jC = jr.f23901a.c(h0VarA0, 6);
                                i13 &= -897;
                            }
                            if (i14 != 0) {
                                fJ = jr.f23901a.j();
                            }
                            if ((i12 & 16) != 0) {
                                jK = jr.f23901a.k(h0VarA0, 6);
                                i13 &= -57345;
                            }
                            if (i15 != 0) {
                                iD = jr.f23901a.d();
                                f13 = fJ;
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            long j14 = jK;
                            long j15 = jC;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1472321743, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:705)");
                            }
                            z10 = (i13 & 14) == 4;
                            objR0 = h0VarA0.r0();
                            if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function0() { // from class: androidx.compose.material3.fs
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        float f14 = f10;
                                        ps.E(f14);
                                        return Float.valueOf(f14);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            h0Var2 = h0VarA0;
                            I((Function0) objR0, g0Var4, j15, f13, j14, iD, 0.0f, h0Var2, i13 & 524272, 64);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            j12 = j15;
                            f12 = f13;
                            j13 = j14;
                            i17 = iD;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                            }
                        }
                        f13 = fJ;
                        iD = i16;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        long j142 = jK;
                        long j152 = jC;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        if ((i13 & 14) == 4) {
                        }
                        objR0 = h0VarA0.r0();
                        if (!z10) {
                            objR0 = new Function0() { // from class: androidx.compose.material3.fs
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    float f14 = f10;
                                    ps.E(f14);
                                    return Float.valueOf(f14);
                                }
                            };
                            h0VarA0.h0(objR0);
                            h0Var2 = h0VarA0;
                            I((Function0) objR0, g0Var42, j152, f13, j142, iD, 0.0f, h0Var2, i13 & 524272, 64);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var42;
                            j12 = j152;
                            f12 = f13;
                            j13 = j142;
                            i17 = iD;
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.hs
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ps.Q(f10, g0Var3, j12, f12, j13, i17, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= n.c.f61245m;
                i16 = i10;
                if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            fJ = f11;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 == 0) {
            }
            i16 = i10;
            if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        fJ = f11;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 == 0) {
        }
        i16 = i10;
        if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    public static final float G0() {
        return f26063d;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c1  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`, see `LegacyCircularProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "CircularProgressIndicator(progress, modifier, color, strokeWidth, trackColor, strokeCap, gapSize)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void H(final Function0 function0, androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        Function0 function02;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jC;
        int i14;
        float fJ;
        long jE;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final float f11;
        final long j13;
        final int i17;
        androidx.compose.runtime.o7 o7VarC0;
        long j14;
        int iD;
        androidx.compose.ui.g0 g0Var4;
        long j15;
        float f12;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-761680467);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.t0(function02) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jC = j10;
                    int i20 = h0VarA0.U(jC) ? 256 : 128;
                    i13 |= i20;
                } else {
                    jC = j10;
                }
                i13 |= i20;
            } else {
                jC = j10;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    fJ = f10;
                    i13 |= h0VarA0.R(fJ) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jE = j11;
                        int i21 = h0VarA0.U(jE) ? 16384 : 8192;
                        i13 |= i21;
                    } else {
                        jE = j11;
                    }
                    i13 |= i21;
                } else {
                    jE = j11;
                }
                i15 = i12 & 32;
                if (i15 == 0) {
                    if ((196608 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j12 = jC;
                        f11 = fJ;
                        j13 = jE;
                        i17 = i16;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i12 & 4) != 0) {
                                jC = jr.f23901a.c(h0VarA0, 6);
                                i13 &= -897;
                            }
                            if (i14 != 0) {
                                fJ = jr.f23901a.j();
                            }
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                                jE = jr.f23901a.e(h0VarA0, 6);
                            }
                            if (i15 != 0) {
                                iD = jr.f23901a.d();
                                f12 = fJ;
                                j14 = jE;
                                g0Var4 = g0Var5;
                                j15 = jC;
                            } else {
                                j14 = jE;
                                iD = i16;
                                g0Var4 = g0Var5;
                                j15 = jC;
                                f12 = fJ;
                            }
                            i18 = -761680467;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                            }
                            j14 = jE;
                            iD = i16;
                            i18 = -761680467;
                            g0Var4 = g0Var2;
                            j15 = jC;
                            f12 = fJ;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i18, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:480)");
                        }
                        h0Var2 = h0VarA0;
                        I(function02, g0Var4, j15, f12, j14, iD, jr.f23901a.h(), h0Var2, (i13 & 14) | 1572864 | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (i13 & org.objectweb.asm.w.f117652d), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j12 = j15;
                        f11 = f12;
                        j13 = j14;
                        i17 = iD;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ps.O(function0, g0Var3, j12, f11, j13, i17, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= n.c.f61245m;
                i16 = i10;
                if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            fJ = f10;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 == 0) {
            }
            i16 = i10;
            if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        fJ = f10;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 == 0) {
        }
        i16 = i10;
        if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.e0 H0() {
        return f26074o;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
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
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(@qd.l final Function0<Float> function0, @qd.m androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jC;
        int i14;
        float fJ;
        long j12;
        int i15;
        int iD;
        int i16;
        float f12;
        final long j13;
        final float f13;
        final float fH;
        final int i17;
        androidx.compose.runtime.o7 o7VarC0;
        long jE;
        boolean z10;
        Object objR0;
        final Function0 function02;
        final androidx.compose.ui.graphics.drawscope.n nVar;
        boolean zM;
        Object objR02;
        boolean zM2;
        Object objR03;
        final long j14;
        final long j15;
        final float f14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1798883595);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i11;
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
                jC = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(jC)) ? 256 : 128;
            } else {
                jC = j10;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    fJ = f10;
                    i13 |= h0VarA0.R(fJ) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    j12 = j11;
                    i13 |= ((i12 & 16) == 0 && h0VarA0.U(j12)) ? 16384 : 8192;
                } else {
                    j12 = j11;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                    iD = i10;
                } else {
                    iD = i10;
                    if ((i11 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.T(iD) ? 131072 : 65536;
                    }
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                    i13 |= 1572864;
                    f12 = f11;
                } else {
                    f12 = f11;
                    if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.R(f12) ? 1048576 : 524288;
                    }
                }
                if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        if (i18 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i12 & 4) != 0) {
                            jC = jr.f23901a.c(h0VarA0, 6);
                            i13 &= -897;
                        }
                        if (i14 != 0) {
                            fJ = jr.f23901a.j();
                        }
                        if ((i12 & 16) != 0) {
                            jE = jr.f23901a.e(h0VarA0, 6);
                            i13 &= -57345;
                        } else {
                            jE = j12;
                        }
                        if (i15 != 0) {
                            iD = jr.f23901a.d();
                        }
                        if (i16 != 0) {
                            fH = jr.f23901a.h();
                        }
                        i17 = iD;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1798883595, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:526)");
                        }
                        z10 = (i13 & 14) != 4;
                        objR0 = h0VarA0.r0();
                        if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function0() { // from class: androidx.compose.material3.is
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(ps.R(function0));
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        function02 = (Function0) objR0;
                        nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fJ), 0.0f, i17, 0, null, 26, null);
                        zM = h0VarA0.M(function02);
                        objR02 = h0VarA0.r0();
                        if (!zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR02 = new Function1() { // from class: androidx.compose.material3.js
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ps.S(function02, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.u9.w(androidx.compose.ui.semantics.y.e(g0Var2, true, (Function1) objR02), f26063d);
                        zM2 = ((i13 & org.objectweb.asm.w.f117652d) != 131072) | h0VarA0.M(function02) | ((3670016 & i13) != 1048576) | ((i13 & 7168) != 2048) | ((((57344 & i13) ^ 24576) <= 16384 && h0VarA0.U(jE)) || (i13 & 24576) == 16384) | h0VarA0.t0(nVar) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(jC)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256);
                        objR03 = h0VarA0.r0();
                        if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                            j14 = jE;
                            j15 = jC;
                            f14 = fJ;
                            objR03 = new Function1() { // from class: androidx.compose.material3.ks
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ps.T(function02, i17, fH, f14, j14, nVar, j15, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0VarA0.h0(objR03);
                        } else {
                            j14 = jE;
                            j15 = jC;
                            f14 = fJ;
                        }
                        androidx.compose.foundation.q1.e(g0VarW, (Function1) objR03, h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        f13 = f14;
                        j12 = j14;
                        j13 = j15;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 16) != 0) {
                            i13 &= -57345;
                        }
                        jE = j12;
                    }
                    fH = f12;
                    i17 = iD;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    if ((i13 & 14) != 4) {
                    }
                    objR0 = h0VarA0.r0();
                    if (!z10) {
                        objR0 = new Function0() { // from class: androidx.compose.material3.is
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(ps.R(function0));
                            }
                        };
                        h0VarA0.h0(objR0);
                        function02 = (Function0) objR0;
                        nVar = new androidx.compose.ui.graphics.drawscope.n(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fJ), 0.0f, i17, 0, null, 26, null);
                        zM = h0VarA0.M(function02);
                        objR02 = h0VarA0.r0();
                        if (!zM) {
                            objR02 = new Function1() { // from class: androidx.compose.material3.js
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ps.S(function02, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0VarA0.h0(objR02);
                            androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.u9.w(androidx.compose.ui.semantics.y.e(g0Var2, true, (Function1) objR02), f26063d);
                            if (((57344 & i13) ^ 24576) <= 16384) {
                                if (((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256) {
                                    zM2 = ((i13 & org.objectweb.asm.w.f117652d) != 131072) | h0VarA0.M(function02) | ((3670016 & i13) != 1048576) | ((i13 & 7168) != 2048) | ((((57344 & i13) ^ 24576) <= 16384 && h0VarA0.U(jE)) || (i13 & 24576) == 16384) | h0VarA0.t0(nVar) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(jC)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256);
                                    objR03 = h0VarA0.r0();
                                    if (zM2) {
                                        j14 = jE;
                                        j15 = jC;
                                        f14 = fJ;
                                        objR03 = new Function1() { // from class: androidx.compose.material3.ks
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ps.T(function02, i17, fH, f14, j14, nVar, j15, (androidx.compose.ui.graphics.drawscope.f) obj);
                                            }
                                        };
                                        h0VarA0.h0(objR03);
                                        androidx.compose.foundation.q1.e(g0VarW2, (Function1) objR03, h0VarA0, 0);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        f13 = f14;
                                        j12 = j14;
                                        j13 = j15;
                                    }
                                } else {
                                    zM2 = ((i13 & org.objectweb.asm.w.f117652d) != 131072) | h0VarA0.M(function02) | ((3670016 & i13) != 1048576) | ((i13 & 7168) != 2048) | ((((57344 & i13) ^ 24576) <= 16384 && h0VarA0.U(jE)) || (i13 & 24576) == 16384) | h0VarA0.t0(nVar) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(jC)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256);
                                    objR03 = h0VarA0.r0();
                                    if (zM2) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    h0VarA0.E();
                    j13 = jC;
                    f13 = fJ;
                    fH = f12;
                    i17 = iD;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var3 = g0Var2;
                    final long j16 = j12;
                    final int i19 = i17;
                    final float f15 = fH;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ls
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.U(function0, g0Var3, j13, f13, j16, i19, f15, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 3072;
            fJ = f10;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        fJ = f10;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> I0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new kr()), null, 0L, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0142  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`", replaceWith = @ReplaceWith(expression = "CircularProgressIndicator(modifier, color, strokeWidth, trackColor, strokeCap, gapSize)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void J(androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jC;
        float fJ;
        long jG;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final float f11;
        final long j13;
        final int i16;
        androidx.compose.runtime.o7 o7VarC0;
        float f12;
        int iF;
        androidx.compose.ui.g0 g0Var4;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-115871647);
        int i17 = i12 & 1;
        if (i17 != 0) {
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
            if ((i12 & 2) == 0) {
                jC = j10;
                int i18 = h0VarA0.U(jC) ? 32 : 16;
                i13 |= i18;
            } else {
                jC = j10;
            }
            i13 |= i18;
        } else {
            jC = j10;
        }
        int i19 = i12 & 4;
        if (i19 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                fJ = f10;
                i13 |= h0VarA0.R(fJ) ? 256 : 128;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jG = j11;
                    int i20 = h0VarA0.U(jG) ? 2048 : 1024;
                    i13 |= i20;
                } else {
                    jG = j11;
                }
                i13 |= i20;
            } else {
                jG = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    i13 |= h0VarA0.T(i15) ? 16384 : 8192;
                }
                if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 2) != 0) {
                            jC = jr.f23901a.c(h0VarA0, 6);
                            i13 &= -113;
                        }
                        if (i19 != 0) {
                            fJ = jr.f23901a.j();
                        }
                        if ((i12 & 8) != 0) {
                            jG = jr.f23901a.g(h0VarA0, 6);
                            i13 &= -7169;
                        }
                        if (i14 != 0) {
                            iF = jr.f23901a.f();
                            f12 = fJ;
                            j14 = jG;
                            g0Var4 = g0Var5;
                            long j15 = jC;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-115871647, i13, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:594)");
                            }
                            h0Var2 = h0VarA0;
                            F(g0Var4, j15, f12, j14, iF, jr.f23901a.h(), h0Var2, (i13 & 14) | n.c.f61245m | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (57344 & i13), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            j12 = j15;
                            f11 = f12;
                            j13 = j14;
                            i16 = iF;
                        } else {
                            f12 = fJ;
                            iF = i15;
                            g0Var4 = g0Var5;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        f12 = fJ;
                        iF = i15;
                        g0Var4 = g0Var2;
                    }
                    j14 = jG;
                    long j152 = jC;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0Var2 = h0VarA0;
                    F(g0Var4, j152, f12, j14, iF, jr.f23901a.h(), h0Var2, (i13 & 14) | n.c.f61245m | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (57344 & i13), 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    g0Var3 = g0Var4;
                    j12 = j152;
                    f11 = f12;
                    j13 = j14;
                    i16 = iF;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j12 = jC;
                    f11 = fJ;
                    j13 = jG;
                    i16 = i15;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.os
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.V(g0Var3, j12, f11, j13, i16, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            i15 = i10;
            if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        fJ = f10;
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        i15 = i10;
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> J0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new tr()), null, 0L, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void K(final float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        float f12;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long jC;
        int i13;
        float f13;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        float fJ;
        long j12;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(402841196);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            f12 = f10;
        } else if ((i10 & 6) == 0) {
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
                jC = j10;
                i12 |= ((i11 & 4) == 0 && h0VarA0.U(jC)) ? 256 : 128;
            } else {
                jC = j10;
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
                            jC = jr.f23901a.c(h0VarA0, 6);
                            i12 &= -897;
                        }
                        fJ = i13 != 0 ? jr.f23901a.j() : f13;
                        j12 = jC;
                        g0Var4 = g0Var5;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        g0Var4 = g0Var2;
                        fJ = f13;
                        j12 = jC;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(402841196, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:723)");
                    }
                    jr jrVar = jr.f23901a;
                    float f15 = fJ;
                    G(f12, g0Var4, j12, f15, jrVar.k(h0VarA0, 6), jrVar.d(), h0VarA0, (i12 & 14) | n.c.f61245m | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    j11 = j12;
                    f14 = f15;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    j11 = jC;
                    f14 = f13;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.W(f10, g0Var3, j11, f14, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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

    @qd.l
    public static final androidx.compose.animation.core.e0 K0() {
        return f26073n;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void L(androidx.compose.ui.g0 g0Var, long j10, float f10, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jC;
        float f11;
        final androidx.compose.ui.g0 g0Var3;
        final long j11;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        float fJ;
        long j12;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(947193756);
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
            jC = j10;
            i12 |= ((i11 & 2) == 0 && h0VarA0.U(jC)) ? 32 : 16;
        } else {
            jC = j10;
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
                j11 = jC;
                f12 = f11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i11 & 2) != 0) {
                        jC = jr.f23901a.c(h0VarA0, 6);
                        i12 &= -113;
                    }
                    fJ = i14 != 0 ? jr.f23901a.j() : f11;
                    j12 = jC;
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    fJ = f11;
                    j12 = jC;
                    g0Var4 = g0Var2;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(947193756, i12, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:740)");
                }
                jr jrVar = jr.f23901a;
                F(g0Var4, j12, fJ, jrVar.k(h0VarA0, 6), jrVar.f(), 0.0f, h0VarA0, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896), 32);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j11 = j12;
                f12 = fJ;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.es
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ps.X(g0Var3, j11, f12, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> L0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new bs()), null, 0L, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(androidx.compose.runtime.d9 d9Var, int i10, float f10, float f11, androidx.compose.runtime.d9 d9Var2, androidx.compose.runtime.d9 d9Var3, long j10, androidx.compose.ui.graphics.drawscope.n nVar, long j11, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fFloatValue = ((Number) d9Var.getValue()).floatValue() * 360.0f;
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 != androidx.compose.ui.graphics.n5.f32808c && Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) <= Float.intBitsToFloat((int) (fVar.e() >> 32))) {
            f10 += f11;
        }
        float fK4 = (f10 / ((float) (((double) fVar.K4(Float.intBitsToFloat((int) (fVar.e() >> 32)))) * 3.141592653589793d))) * 360.0f;
        float fFloatValue2 = ((Number) d9Var3.getValue()).floatValue() + ((Number) d9Var2.getValue()).floatValue();
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().h(fFloatValue2, jD0);
            y0(fVar, fFloatValue + Math.min(fFloatValue, fK4), (360.0f - fFloatValue) - (Math.min(fFloatValue, fK4) * 2), j10, nVar);
            y0(fVar, 0.0f, fFloatValue, j11, nVar);
            androidx.compose.animation.f1.a(dVarJ5, jE);
            return Unit.f107790a;
        } catch (Throwable th) {
            androidx.compose.animation.f1.a(dVarJ5, jE);
            throw th;
        }
    }

    @qd.l
    public static final androidx.compose.animation.core.h1<Float> M0() {
        return androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.h(new ds()), null, 0L, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, float f11, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        F(g0Var, j10, f10, j11, i10, f11, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    public static final float N0() {
        return f26061b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(Function0 function0, androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        H(function0, g0Var, j10, f10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    public static final float O0() {
        return f26060a;
    }

    private static final float P(float f10) {
        return f10;
    }

    public static final float P0() {
        return f26062c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        G(f10, g0Var, j10, f11, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(Function0 function0) {
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        if (fFloatValue > 1.0f) {
            return 1.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        Object objInvoke = function0.invoke();
        if (Float.isNaN(((Number) objInvoke).floatValue())) {
            objInvoke = null;
        }
        Float f10 = (Float) objInvoke;
        androidx.compose.ui.semantics.h0.T1(k0Var, new androidx.compose.ui.semantics.m(f10 != null ? f10.floatValue() : 0.0f, RangesKt.e(0.0f, 1.0f), 0, 4, null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(Function0 function0, int i10, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.n nVar, long j11, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fFloatValue = ((Number) function0.invoke()).floatValue() * 360.0f;
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 != androidx.compose.ui.graphics.n5.f32808c && Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) <= Float.intBitsToFloat((int) (fVar.e() >> 32))) {
            f10 += f11;
        }
        float fK4 = (f10 / ((float) (((double) fVar.K4(Float.intBitsToFloat((int) (fVar.e() >> 32)))) * 3.141592653589793d))) * 360.0f;
        y0(fVar, Math.min(fFloatValue, fK4) + 270.0f + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fK4) * 2), j10, nVar);
        y0(fVar, 270.0f, fFloatValue, j11, nVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(Function0 function0, androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, float f11, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        I(function0, g0Var, j10, f10, j11, i10, f11, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(androidx.compose.ui.g0 g0Var, long j10, float f10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        J(g0Var, j10, f10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(float f10, androidx.compose.ui.g0 g0Var, long j10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        K(f10, g0Var, j10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(androidx.compose.ui.g0 g0Var, long j10, float f10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        L(g0Var, j10, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize`, see `LegacyIndeterminateLinearProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "LinearProgressIndicator(modifier, color, trackColor, strokeCap, gapSize)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void Y(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jM;
        long jQ;
        int i14;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final int i15;
        androidx.compose.runtime.o7 o7VarC0;
        long j14;
        int iP;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-476865359);
        int i16 = i12 & 1;
        if (i16 != 0) {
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
            if ((i12 & 2) == 0) {
                jM = j10;
                int i17 = h0VarA0.U(jM) ? 32 : 16;
                i13 |= i17;
            } else {
                jM = j10;
            }
            i13 |= i17;
        } else {
            jM = j10;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            jQ = j11;
            i13 |= ((i12 & 4) == 0 && h0VarA0.U(jQ)) ? 256 : 128;
        } else {
            jQ = j11;
        }
        int i18 = i12 & 8;
        if (i18 == 0) {
            if ((i11 & 3072) == 0) {
                i14 = i10;
                i13 |= h0VarA0.T(i14) ? 2048 : 1024;
            }
            if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j12 = jM;
                j13 = jQ;
                i15 = i14;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 2) != 0) {
                        jM = jr.f23901a.m(h0VarA0, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jQ = jr.f23901a.q(h0VarA0, 6);
                        i13 &= -897;
                    }
                    if (i18 != 0) {
                        iP = jr.f23901a.p();
                        j14 = jQ;
                    } else {
                        j14 = jQ;
                        iP = i14;
                    }
                    g0Var4 = g0Var5;
                } else {
                    h0VarA0.E();
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    j14 = jQ;
                    iP = i14;
                    g0Var4 = g0Var2;
                }
                long j15 = jM;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-476865359, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:219)");
                }
                e0(g0Var4, j15, j14, iP, jr.f23901a.n(), h0VarA0, (i13 & 14) | 24576 | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j12 = j15;
                j13 = j14;
                i15 = iP;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ps.f0(g0Var3, j12, j13, i15, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 3072;
        i14 = i10;
        if (h0VarA0.r((i13 & 1171) == 1170, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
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
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Z(@qd.l final Function0<Float> function0, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, float f10, @qd.m Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        final long jM;
        long jQ;
        int i14;
        int i15;
        int i16;
        float fN;
        final float f11;
        androidx.compose.ui.g0 g0Var3;
        final int i17;
        final long j12;
        final long j13;
        final Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function12;
        androidx.compose.runtime.o7 o7VarC0;
        Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function13;
        final float f12;
        final int i18;
        final Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function14;
        final long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-339970038);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                jM = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(jM)) ? 256 : 128;
            } else {
                jM = j10;
            }
            if ((i11 & 3072) != 0) {
                jQ = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(jQ)) ? 2048 : 1024;
            } else {
                jQ = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    i13 |= h0VarA0.T(i15) ? 16384 : 8192;
                }
                i16 = i12 & 32;
                if (i16 != 0) {
                    i13 |= n.c.f61245m;
                    fN = f10;
                } else {
                    fN = f10;
                    if ((i11 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.R(fN) ? 131072 : 65536;
                    }
                }
                if ((i11 & 1572864) == 0) {
                    i13 |= ((i12 & 64) == 0 && h0VarA0.t0(function1)) ? 1048576 : 524288;
                }
                if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        g0Var3 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 4) != 0) {
                            jM = jr.f23901a.m(h0VarA0, 6);
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            jQ = jr.f23901a.q(h0VarA0, 6);
                            i13 &= -7169;
                        }
                        final int iP = i14 != 0 ? jr.f23901a.p() : i15;
                        if (i16 != 0) {
                            fN = jr.f23901a.n();
                        }
                        if ((i12 & 64) != 0) {
                            boolean z10 = ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(jM)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | ((i13 & 57344) == 16384);
                            Object objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function1() { // from class: androidx.compose.material3.lr
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ps.h0(jM, iP, (androidx.compose.ui.graphics.drawscope.f) obj);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            function13 = (Function1) objR0;
                            i13 &= -3670017;
                        } else {
                            function13 = function1;
                        }
                        f12 = fN;
                        i18 = iP;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        if ((i12 & 64) != 0) {
                            i13 &= -3670017;
                        }
                        function13 = function1;
                        f12 = fN;
                        g0Var3 = g0Var2;
                        i18 = i15;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-339970038, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:153)");
                    }
                    boolean z11 = (i13 & 14) == 4;
                    Object objR02 = h0VarA0.r0();
                    if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function0() { // from class: androidx.compose.material3.mr
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(ps.i0(function0));
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    final Function0 function02 = (Function0) objR02;
                    androidx.compose.ui.g0 g0VarW3 = g0Var3.w3(androidx.compose.material3.internal.o.p());
                    boolean zM = h0VarA0.M(function02);
                    Object objR03 = h0VarA0.r0();
                    if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR03 = new Function1() { // from class: androidx.compose.material3.nr
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ps.j0(function02, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(androidx.compose.ui.semantics.y.e(g0VarW3, true, (Function1) objR03), f26060a, f26061b);
                    boolean zM2 = ((i13 & 57344) == 16384) | ((458752 & i13) == 131072) | h0VarA0.M(function02) | ((((i13 & 7168) ^ 3072) > 2048 && h0VarA0.U(jQ)) || (i13 & 3072) == 2048) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(jM)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | ((((3670016 & i13) ^ 1572864) > 1048576 && h0VarA0.M(function13)) || (i13 & 1572864) == 1048576);
                    Object objR04 = h0VarA0.r0();
                    if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                        function14 = function13;
                        j14 = jM;
                        j13 = jQ;
                        objR04 = new Function1() { // from class: androidx.compose.material3.or
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ps.k0(i18, f12, function02, j13, j14, function14, (androidx.compose.ui.graphics.drawscope.f) obj);
                            }
                        };
                        h0VarA0.h0(objR04);
                    } else {
                        function14 = function13;
                        j14 = jM;
                        j13 = jQ;
                    }
                    androidx.compose.foundation.q1.e(g0VarY, (Function1) objR04, h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    i17 = i18;
                    f11 = f12;
                    j12 = j14;
                    function12 = function14;
                } else {
                    h0VarA0.E();
                    f11 = fN;
                    g0Var3 = g0Var2;
                    i17 = i15;
                    j12 = jM;
                    j13 = jQ;
                    function12 = function1;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var4 = g0Var3;
                    final long j15 = j13;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.g0(function0, g0Var4, j12, j15, i17, f11, function12, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            i15 = i10;
            i16 = i12 & 32;
            if (i16 != 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        i15 = i10;
        i16 = i12 & 32;
        if (i16 != 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        if (h0VarA0.r((i13 & 599187) != 599186, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final /* synthetic */ void a0(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jM;
        long jQ;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        long j14;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(585576195);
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
                jM = j10;
                int i14 = h0VarA0.U(jM) ? 32 : 16;
                i12 |= i14;
            } else {
                jM = j10;
            }
            i12 |= i14;
        } else {
            jM = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jQ = j11;
                int i15 = h0VarA0.U(jQ) ? 256 : 128;
                i12 |= i15;
            } else {
                jQ = j11;
            }
            i12 |= i15;
        } else {
            jQ = j11;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                androidx.compose.ui.g0 g0Var5 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if ((i11 & 2) != 0) {
                    jM = jr.f23901a.m(h0VarA0, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    jQ = jr.f23901a.q(h0VarA0, 6);
                    i12 &= -897;
                }
                j14 = jQ;
                g0Var4 = g0Var5;
            } else {
                h0VarA0.E();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                j14 = jQ;
                g0Var4 = g0Var2;
            }
            long j15 = jM;
            h0VarA0.i0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(585576195, i12, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:391)");
            }
            e0(g0Var4, j15, j14, jr.f23901a.p(), 0.0f, h0VarA0, (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896), 16);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var3 = g0Var4;
            j12 = j15;
            j13 = j14;
        } else {
            h0VarA0.E();
            g0Var3 = g0Var2;
            j12 = jM;
            j13 = jQ;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.as
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ps.l0(g0Var3, j12, j13, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    @Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @ReplaceWith(expression = "LinearProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b0(final float f10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long jM;
        long jQ;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final int i16;
        androidx.compose.runtime.o7 o7VarC0;
        int iP;
        boolean z10;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(905419617);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.R(f10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                jM = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(jM)) ? 256 : 128;
            } else {
                jM = j10;
            }
            if ((i11 & 3072) != 0) {
                jQ = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(jQ)) ? 2048 : 1024;
            } else {
                jQ = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    i13 |= h0VarA0.T(i15) ? 16384 : 8192;
                }
                if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        if (i17 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i12 & 4) != 0) {
                            jM = jr.f23901a.m(h0VarA0, 6);
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            jQ = jr.f23901a.q(h0VarA0, 6);
                            i13 &= -7169;
                        }
                        if (i14 != 0) {
                            iP = jr.f23901a.p();
                        }
                        long j14 = jQ;
                        long j15 = jM;
                        androidx.compose.ui.g0 g0Var4 = g0Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(905419617, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:359)");
                        }
                        z10 = (i13 & 14) == 4;
                        objR0 = h0VarA0.r0();
                        if (!z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function0() { // from class: androidx.compose.material3.ur
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    float f11 = f10;
                                    ps.o(f11);
                                    return Float.valueOf(f11);
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        h0Var2 = h0VarA0;
                        Z((Function0) objR0, g0Var4, j15, j14, iP, 0.0f, null, h0Var2, i13 & 65520, 96);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j12 = j15;
                        j13 = j14;
                        i16 = iP;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                    }
                    iP = i15;
                    long j142 = jQ;
                    long j152 = jM;
                    androidx.compose.ui.g0 g0Var42 = g0Var2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    if ((i13 & 14) == 4) {
                    }
                    objR0 = h0VarA0.r0();
                    if (!z10) {
                        objR0 = new Function0() { // from class: androidx.compose.material3.ur
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                float f11 = f10;
                                ps.o(f11);
                                return Float.valueOf(f11);
                            }
                        };
                        h0VarA0.h0(objR0);
                        h0Var2 = h0VarA0;
                        Z((Function0) objR0, g0Var42, j152, j142, iP, 0.0f, null, h0Var2, i13 & 65520, 96);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var42;
                        j12 = j152;
                        j13 = j142;
                        i16 = iP;
                    }
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j12 = jM;
                    j13 = jQ;
                    i16 = i15;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.o0(f10, g0Var3, j12, j13, i16, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            i15 = i10;
            if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        i15 = i10;
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0143  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the overload that takes `gapSize` and `drawStopIndicator`, see `LegacyLinearProgressIndicatorSample` on how to restore the previous behavior", replaceWith = @ReplaceWith(expression = "LinearProgressIndicator(progress, modifier, color, trackColor, strokeCap, gapSize, drawStopIndicator)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void c0(final Function0 function0, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        Function0 function02;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        long jQ;
        int i14;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j13;
        final long j14;
        final int i16;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        long j15;
        int iP;
        androidx.compose.ui.g0 g0Var4;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1796992155);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.t0(function02) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    j12 = j10;
                    int i18 = h0VarA0.U(j12) ? 256 : 128;
                    i13 |= i18;
                } else {
                    j12 = j10;
                }
                i13 |= i18;
            } else {
                j12 = j10;
            }
            if ((i11 & 3072) != 0) {
                jQ = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(jQ)) ? 2048 : 1024;
            } else {
                jQ = j11;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    i15 = i10;
                    i13 |= h0VarA0.T(i15) ? 16384 : 8192;
                }
                if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 4) != 0) {
                            jM = jr.f23901a.m(h0VarA0, 6);
                            i13 &= -897;
                        } else {
                            jM = j12;
                        }
                        if ((i12 & 8) != 0) {
                            jQ = jr.f23901a.q(h0VarA0, 6);
                            i13 &= -7169;
                        }
                        if (i14 != 0) {
                            iP = jr.f23901a.p();
                            j15 = jQ;
                        } else {
                            j15 = jQ;
                            iP = i15;
                        }
                        g0Var4 = g0Var5;
                        j16 = jM;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        if ((i12 & 8) != 0) {
                            i13 &= -7169;
                        }
                        j15 = jQ;
                        iP = i15;
                        g0Var4 = g0Var2;
                        j16 = j12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1796992155, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:100)");
                    }
                    h0Var2 = h0VarA0;
                    Z(function02, g0Var4, j16, j15, iP, jr.f23901a.n(), null, h0Var2, (i13 & 14) | n.c.f61245m | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (i13 & 57344), 64);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var4;
                    j13 = j16;
                    j14 = j15;
                    i16 = iP;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j13 = j12;
                    j14 = jQ;
                    i16 = i15;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.gs
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.m0(function0, g0Var3, j13, j14, i16, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            i15 = i10;
            if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        i15 = i10;
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void d0(final float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        float f11;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        long j13;
        final androidx.compose.ui.g0 g0Var3;
        final long j14;
        final long j15;
        androidx.compose.runtime.o7 o7VarC0;
        long jM;
        long jQ;
        androidx.compose.ui.g0 g0Var4;
        long j16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-372717133);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            f11 = f10;
        } else {
            f11 = f10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.R(f11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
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
                        jM = jr.f23901a.m(h0VarA0, 6);
                        i12 &= -897;
                    } else {
                        jM = j12;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        g0Var4 = g0Var5;
                        j16 = jM;
                        jQ = jr.f23901a.q(h0VarA0, 6);
                    } else {
                        jQ = j13;
                        g0Var4 = g0Var5;
                        j16 = jM;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    jQ = j13;
                    g0Var4 = g0Var2;
                    j16 = j12;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-372717133, i12, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:376)");
                }
                b0(f11, g0Var4, j16, jQ, jr.f23901a.p(), h0VarA0, (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var3 = g0Var4;
                j14 = j16;
                j15 = jQ;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cs
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ps.p0(f10, g0Var3, j14, j15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c0  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e0(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, float f10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jM;
        long jQ;
        int iP;
        int i14;
        final float f11;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final int i15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        final float fN;
        final int i16;
        final androidx.compose.runtime.d9 d9VarD;
        final androidx.compose.runtime.d9 d9VarD2;
        final androidx.compose.runtime.d9 d9VarD3;
        final androidx.compose.runtime.d9 d9VarD4;
        boolean zM;
        Object objR0;
        final long j14;
        final long j15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(567589233);
        int i17 = i12 & 1;
        if (i17 != 0) {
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
            jM = j10;
            i13 |= ((i12 & 2) == 0 && h0VarA0.U(jM)) ? 32 : 16;
        } else {
            jM = j10;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            jQ = j11;
            i13 |= ((i12 & 4) == 0 && h0VarA0.U(jQ)) ? 256 : 128;
        } else {
            jQ = j11;
        }
        int i18 = i12 & 8;
        if (i18 != 0) {
            i13 |= 3072;
        } else {
            if ((i11 & 3072) == 0) {
                iP = i10;
                i13 |= h0VarA0.T(iP) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i11 & 24576) == 0) {
                    f11 = f10;
                    i13 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i12 & 2) != 0) {
                            jM = jr.f23901a.m(h0VarA0, 6);
                            i13 &= -113;
                        }
                        if ((i12 & 4) != 0) {
                            jQ = jr.f23901a.q(h0VarA0, 6);
                            i13 &= -897;
                        }
                        if (i18 != 0) {
                            iP = jr.f23901a.p();
                        }
                        if (i14 != 0) {
                            fN = jr.f23901a.n();
                        }
                        i16 = iP;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(567589233, i13, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:254)");
                        }
                        androidx.compose.animation.core.j1 j1VarJ = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
                        androidx.compose.animation.core.h1<Float> h1VarI0 = I0();
                        int i19 = androidx.compose.animation.core.j1.f6673f | 432 | (androidx.compose.animation.core.h1.f6627d << 9);
                        d9VarD = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, h1VarI0, null, h0VarA0, i19, 8);
                        d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, J0(), null, h0VarA0, i19, 8);
                        d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, L0(), null, h0VarA0, i19, 8);
                        d9VarD4 = androidx.compose.animation.core.o1.d(j1VarJ, 0.0f, 1.0f, M0(), null, h0VarA0, i19, 8);
                        h0Var2 = h0VarA0;
                        androidx.compose.ui.g0 g0VarY = androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.w5.c(g0Var4.w3(androidx.compose.material3.internal.o.p())), f26060a, f26061b);
                        zM = ((57344 & i13) != 16384) | ((i13 & 7168) != 2048) | h0Var2.M(d9VarD) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0Var2.U(jQ)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var2.M(d9VarD2) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.U(jM)) || (i13 & 48) == 32) | h0Var2.M(d9VarD3) | h0Var2.M(d9VarD4);
                        objR0 = h0Var2.r0();
                        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            j14 = jM;
                            j15 = jQ;
                            objR0 = new Function1() { // from class: androidx.compose.material3.rr
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ps.q0(i16, fN, d9VarD, j15, d9VarD2, j14, d9VarD3, d9VarD4, (androidx.compose.ui.graphics.drawscope.f) obj);
                                }
                            };
                            h0Var2.h0(objR0);
                        } else {
                            j14 = jM;
                            j15 = jQ;
                        }
                        androidx.compose.foundation.q1.e(g0VarY, (Function1) objR0, h0Var2, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        i15 = i16;
                        f11 = fN;
                        j13 = j15;
                        j12 = j14;
                    } else {
                        h0VarA0.E();
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                        }
                        if ((i12 & 4) != 0) {
                            i13 &= -897;
                        }
                        g0Var4 = g0Var2;
                    }
                    fN = f11;
                    i16 = iP;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    androidx.compose.animation.core.j1 j1VarJ2 = androidx.compose.animation.core.o1.j(null, h0VarA0, 0, 1);
                    androidx.compose.animation.core.h1<Float> h1VarI02 = I0();
                    int i192 = androidx.compose.animation.core.j1.f6673f | 432 | (androidx.compose.animation.core.h1.f6627d << 9);
                    d9VarD = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, 1.0f, h1VarI02, null, h0VarA0, i192, 8);
                    d9VarD2 = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, 1.0f, J0(), null, h0VarA0, i192, 8);
                    d9VarD3 = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, 1.0f, L0(), null, h0VarA0, i192, 8);
                    d9VarD4 = androidx.compose.animation.core.o1.d(j1VarJ2, 0.0f, 1.0f, M0(), null, h0VarA0, i192, 8);
                    h0Var2 = h0VarA0;
                    androidx.compose.ui.g0 g0VarY2 = androidx.compose.foundation.layout.u9.y(androidx.compose.foundation.w5.c(g0Var4.w3(androidx.compose.material3.internal.o.p())), f26060a, f26061b);
                    if ((i13 & 7168) != 2048) {
                    }
                    if (((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256) {
                        if (((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32) {
                            zM = ((57344 & i13) != 16384) | ((i13 & 7168) != 2048) | h0Var2.M(d9VarD) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0Var2.U(jQ)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var2.M(d9VarD2) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.U(jM)) || (i13 & 48) == 32) | h0Var2.M(d9VarD3) | h0Var2.M(d9VarD4);
                            objR0 = h0Var2.r0();
                            if (zM) {
                                j14 = jM;
                                j15 = jQ;
                                objR0 = new Function1() { // from class: androidx.compose.material3.rr
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ps.q0(i16, fN, d9VarD, j15, d9VarD2, j14, d9VarD3, d9VarD4, (androidx.compose.ui.graphics.drawscope.f) obj);
                                    }
                                };
                                h0Var2.h0(objR0);
                                androidx.compose.foundation.q1.e(g0VarY2, (Function1) objR0, h0Var2, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                g0Var3 = g0Var4;
                                i15 = i16;
                                f11 = fN;
                                j13 = j15;
                                j12 = j14;
                            }
                        } else {
                            zM = ((57344 & i13) != 16384) | ((i13 & 7168) != 2048) | h0Var2.M(d9VarD) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0Var2.U(jQ)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var2.M(d9VarD2) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.U(jM)) || (i13 & 48) == 32) | h0Var2.M(d9VarD3) | h0Var2.M(d9VarD4);
                            objR0 = h0Var2.r0();
                            if (zM) {
                            }
                        }
                    }
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j12 = jM;
                    j13 = jQ;
                    i15 = iP;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ps.r0(g0Var3, j12, j13, i15, f11, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            f11 = f10;
            if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        iP = i10;
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        f11 = f10;
        if (h0VarA0.r((i13 & 9363) != 9362, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        Y(g0Var, j10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(Function0 function0, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, float f10, Function1 function1, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        Z(function0, g0Var, j10, j11, i10, f10, function1, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(long j10, int i10, androidx.compose.ui.graphics.drawscope.f fVar) {
        jr jrVar = jr.f23901a;
        jrVar.a(fVar, jrVar.r(), j10, i10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i0(Function0 function0) {
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        if (fFloatValue > 1.0f) {
            return 1.0f;
        }
        return fFloatValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        Object objInvoke = function0.invoke();
        if (Float.isNaN(((Number) objInvoke).floatValue())) {
            objInvoke = null;
        }
        Float f10 = (Float) objInvoke;
        androidx.compose.ui.semantics.h0.T1(k0Var, new androidx.compose.ui.semantics.m(f10 != null ? f10.floatValue() : 0.0f, RangesKt.e(0.0f, 1.0f), 0, 4, null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(int i10, float f10, Function0 function0, long j10, long j11, Function1 function1, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 != androidx.compose.ui.graphics.n5.f32808c && Float.intBitsToFloat((int) (4294967295L & fVar.e())) <= Float.intBitsToFloat((int) (fVar.e() >> 32))) {
            f10 += fVar.K4(fIntBitsToFloat);
        }
        float fK4 = f10 / fVar.K4(Float.intBitsToFloat((int) (fVar.e() >> 32)));
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float fMin = Math.min(fFloatValue, fK4) + fFloatValue;
        if (fMin <= 1.0f) {
            C0(fVar, fMin, 1.0f, j10, fIntBitsToFloat, i10);
        }
        C0(fVar, 0.0f, fFloatValue, j11, fIntBitsToFloat, i10);
        function1.invoke(fVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        a0(g0Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(Function0 function0, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        c0(function0, g0Var, j10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    private static final float n0(float f10) {
        return f10;
    }

    public static float o(float f10) {
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        b0(f10, g0Var, j10, j11, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(float f10, androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d0(f10, g0Var, j10, j11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(int i10, float f10, androidx.compose.runtime.d9 d9Var, long j10, androidx.compose.runtime.d9 d9Var2, long j11, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.ui.graphics.drawscope.f fVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 != androidx.compose.ui.graphics.n5.f32808c && Float.intBitsToFloat((int) (4294967295L & fVar.e())) <= Float.intBitsToFloat((int) (fVar.e() >> 32))) {
            f10 += fVar.K4(fIntBitsToFloat);
        }
        float fK4 = f10 / fVar.K4(Float.intBitsToFloat((int) (fVar.e() >> 32)));
        if (((Number) d9Var.getValue()).floatValue() < 1.0f - fK4) {
            C0(fVar, ((Number) d9Var.getValue()).floatValue() > 0.0f ? ((Number) d9Var.getValue()).floatValue() + fK4 : 0.0f, 1.0f, j10, fIntBitsToFloat, i10);
        }
        if (((Number) d9Var.getValue()).floatValue() - ((Number) d9Var2.getValue()).floatValue() > 0.0f) {
            C0(fVar, ((Number) d9Var.getValue()).floatValue(), ((Number) d9Var2.getValue()).floatValue(), j11, fIntBitsToFloat, i10);
        }
        if (((Number) d9Var2.getValue()).floatValue() > fK4) {
            C0(fVar, ((Number) d9Var3.getValue()).floatValue() > 0.0f ? ((Number) d9Var3.getValue()).floatValue() + fK4 : 0.0f, ((Number) d9Var2.getValue()).floatValue() < 1.0f ? ((Number) d9Var2.getValue()).floatValue() - fK4 : 1.0f, j10, fIntBitsToFloat, i10);
        }
        if (((Number) d9Var3.getValue()).floatValue() - ((Number) d9Var4.getValue()).floatValue() > 0.0f) {
            C0(fVar, ((Number) d9Var3.getValue()).floatValue(), ((Number) d9Var4.getValue()).floatValue(), j11, fIntBitsToFloat, i10);
        }
        if (((Number) d9Var4.getValue()).floatValue() > fK4) {
            C0(fVar, 0.0f, ((Number) d9Var4.getValue()).floatValue() < 1.0f ? ((Number) d9Var4.getValue()).floatValue() - fK4 : 1.0f, j10, fIntBitsToFloat, i10);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, float f10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        e0(g0Var, j10, j11, i10, f10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(s1.b bVar) {
        bVar.h(6000);
        bVar.a(Float.valueOf(0.87f), 3000).c(f26074o);
        bVar.a(Float.valueOf(0.1f), 6000);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(s1.b bVar) {
        bVar.h(6000);
        Float fValueOf = Float.valueOf(90.0f);
        bVar.a(fValueOf, 300).c(c0.i1.f67275a.c());
        bVar.a(fValueOf, 1500);
        bVar.a(Float.valueOf(180.0f), AMapException.f71874h3);
        bVar.a(Float.valueOf(180.0f), 3000);
        bVar.a(Float.valueOf(270.0f), 3300);
        bVar.a(Float.valueOf(270.0f), 4500);
        bVar.a(Float.valueOf(360.0f), 4800);
        bVar.a(Float.valueOf(360.0f), 6000);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(s1.b bVar) {
        bVar.h(f26064e);
        bVar.a(Float.valueOf(0.0f), 0).c(f26073n);
        bVar.a(Float.valueOf(1.0f), 1000);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(s1.b bVar) {
        bVar.h(f26064e);
        bVar.a(Float.valueOf(0.0f), 250).c(f26073n);
        bVar.a(Float.valueOf(1.0f), 1250);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(s1.b bVar) {
        bVar.h(f26064e);
        bVar.a(Float.valueOf(0.0f), f26071l).c(f26073n);
        bVar.a(Float.valueOf(1.0f), 1500);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(s1.b bVar) {
        bVar.h(f26064e);
        bVar.a(Float.valueOf(0.0f), 900).c(f26073n);
        bVar.a(Float.valueOf(1.0f), f26064e);
        return Unit.f107790a;
    }

    private static final void y0(androidx.compose.ui.graphics.drawscope.f fVar, float f10, float f11, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        float f12 = 2;
        float fG = nVar.g() / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32)) - (f12 * fG);
        androidx.compose.ui.graphics.drawscope.f.K2(fVar, j10, f10, f11, false, (((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, nVar, null, 0, 832, null);
    }

    private static final void z0(androidx.compose.ui.graphics.drawscope.f fVar, long j10, androidx.compose.ui.graphics.drawscope.n nVar) {
        y0(fVar, 0.0f, 360.0f, j10, nVar);
    }
}