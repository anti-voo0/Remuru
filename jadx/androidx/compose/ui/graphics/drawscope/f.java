package androidx.compose.ui.graphics.drawscope;

import androidx.annotation.x;
import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.c3;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.r;
import androidx.compose.ui.unit.w;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.o;

/* JADX INFO: compiled from: DrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 j2\u00020\u0001:\u0001kJ\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006Jg\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018Jg\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001b\u0010\u001cJU\u0010!\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b!\u0010\"JU\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b#\u0010$JK\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b'\u0010(Ji\u0010/\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H'¢\u0006\u0004\b/\u00100Js\u00103\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J_\u00107\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u0002052\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b7\u00108J_\u00109\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b9\u0010:JU\u0010=\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010;\u001a\u00020\u000b2\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b=\u0010>JU\u0010?\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010;\u001a\u00020\u000b2\b\b\u0002\u0010<\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b?\u0010@JU\u0010A\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bA\u0010\"JU\u0010B\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bB\u0010$Jm\u0010G\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bG\u0010HJm\u0010I\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bI\u0010JJI\u0010M\u001a\u00020\u00162\u0006\u0010L\u001a\u00020K2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bM\u0010NJI\u0010O\u001a\u00020\u00162\u0006\u0010L\u001a\u00020K2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bO\u0010PJm\u0010U\u001a\u00020\u00162\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bU\u0010VJm\u0010W\u001a\u00020\u00162\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00030Q2\u0006\u0010T\u001a\u00020S2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\bW\u0010XJ6\u0010]\u001a\u00020\u0016*\u00020Y2\b\b\u0002\u0010\u001e\u001a\u00020+2\u0017\u0010\\\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160Z¢\u0006\u0002\b[H\u0016¢\u0006\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020_8&X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010<\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010dR\u0014\u0010i\u001a\u00020f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006lÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/unit/e;", "Lo0/n;", "Lo0/g;", "offset", "ea", "(JJ)J", "Landroidx/compose/ui/graphics/x1;", "brush", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/n5;", "cap", "Landroidx/compose/ui/graphics/e4;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "", "Fa", "(Landroidx/compose/ui/graphics/x1;JJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/h2;", "color", "P3", "(JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "topLeft", "size", "Landroidx/compose/ui/graphics/drawscope/i;", "style", "J3", "(Landroidx/compose/ui/graphics/x1;JJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "r9", "(JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/l3;", "image", "x3", "(Landroidx/compose/ui/graphics/l3;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "dstOffset", "dstSize", "R8", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "Ua", "(Landroidx/compose/ui/graphics/l3;JJJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;II)V", "Lo0/a;", "cornerRadius", "fa", "(Landroidx/compose/ui/graphics/x1;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "p8", "(JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;I)V", "radius", "center", "Ta", "(Landroidx/compose/ui/graphics/x1;FJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h4", "(JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "ra", "k4", "startAngle", "sweepAngle", "", "useCenter", "Q3", "(Landroidx/compose/ui/graphics/x1;FFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "u4", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/d4;", "path", "T3", "(Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "h2", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;I)V", "", "points", "Landroidx/compose/ui/graphics/s4;", "pointMode", "ya", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "K1", "(Ljava/util/List;ILandroidx/compose/ui/graphics/x1;FILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;I)V", "Landroidx/compose/ui/graphics/layer/c;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "M4", "(Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/d;", "j5", "()Landroidx/compose/ui/graphics/drawscope/d;", "drawContext", "d0", "()J", "e", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "R", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
@SourceDebugExtension({"SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1008:1\n30#2:1009\n30#2:1011\n80#3:1010\n80#3:1012\n60#3:1014\n70#3:1018\n53#3,3:1021\n57#4:1013\n61#4:1017\n23#5:1015\n65#6:1016\n69#6:1019\n33#7:1020\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope\n*L\n521#1:1009\n558#1:1011\n521#1:1010\n558#1:1012\n920#1:1014\n920#1:1018\n920#1:1021,3\n920#1:1013\n920#1:1017\n920#1:1015\n920#1:1016\n920#1:1019\n920#1:1020\n*E\n"})
public interface f extends androidx.compose.ui.unit.e {

    @qd.l
    public static final a R = a.f32406a;

    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/n1;", "b", "I", "a", "()I", "DefaultBlendMode", "Landroidx/compose/ui/graphics/c3;", "c", "DefaultFilterQuality", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32406a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f32407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f32408c;

        static {
            n1.f32781b.getClass();
            f32407b = n1.f32785f;
            c3.f32223b.getClass();
            f32408c = c3.f32225d;
        }

        private a() {
        }

        public final int a() {
            return f32407b;
        }

        public final int b() {
            return f32408c;
        }
    }

    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        @a9
        @Deprecated
        public static float A(@qd.l f fVar, long j10) {
            return f.super.H(j10);
        }

        @a9
        @Deprecated
        public static float B(@qd.l f fVar, float f10) {
            return f.h3(fVar, f10);
        }

        @a9
        @Deprecated
        public static float C(@qd.l f fVar, int i10) {
            return f.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long D(@qd.l f fVar, long j10) {
            return f.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float E(@qd.l f fVar, long j10) {
            return f.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float F(@qd.l f fVar, float f10) {
            return f.z6(fVar, f10);
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j G(@qd.l f fVar, @qd.l androidx.compose.ui.unit.l lVar) {
            return f.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long H(@qd.l f fVar, long j10) {
            return f.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long I(@qd.l f fVar, float f10) {
            return f.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long J(@qd.l f fVar, float f10) {
            return f.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long K(@qd.l f fVar, int i10) {
            return f.super.F1(i10);
        }

        @Deprecated
        public static void f(@qd.l f fVar, @qd.l l3 l3Var, long j10, long j11, long j12, long j13, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10, int i11) {
            f.super.Ua(l3Var, j10, j11, j12, j13, f10, iVar, i2Var, i10, i11);
        }

        @Deprecated
        public static long u(@qd.l f fVar) {
            return f.super.d0();
        }

        @Deprecated
        public static long v(@qd.l f fVar) {
            return f.super.e();
        }

        @Deprecated
        public static void w(@qd.l f fVar, @qd.l androidx.compose.ui.graphics.layer.c cVar, long j10, @qd.l Function1<? super f, Unit> function1) {
            f.super.M4(cVar, j10, function1);
        }

        @a9
        @Deprecated
        public static int y(@qd.l f fVar, long j10) {
            return f.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int z(@qd.l f fVar, float f10) {
            return f.super.f8(f10);
        }
    }

    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope$record$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1008:1\n305#2,26:1009\n*S KotlinDebug\n*F\n+ 1 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScope$record$1\n*L\n906#1:1009,26\n*E\n"})
    static final class c extends Lambda implements Function1<f, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<f, Unit> f32410c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super f, Unit> function1) {
            super(1);
            this.f32410c = function1;
        }

        public final void d(f fVar) {
            f fVar2 = f.this;
            androidx.compose.ui.unit.e eVarA = fVar.j5().a();
            androidx.compose.ui.unit.x layoutDirection = fVar.j5().getLayoutDirection();
            z1 z1VarG = fVar.j5().g();
            long jE = fVar.j5().e();
            androidx.compose.ui.graphics.layer.c cVarI = fVar.j5().i();
            Function1<f, Unit> function1 = this.f32410c;
            androidx.compose.ui.unit.e eVarA2 = fVar2.j5().a();
            androidx.compose.ui.unit.x layoutDirection2 = fVar2.j5().getLayoutDirection();
            z1 z1VarG2 = fVar2.j5().g();
            long jE2 = fVar2.j5().e();
            androidx.compose.ui.graphics.layer.c cVarI2 = fVar2.j5().i();
            d dVarJ5 = fVar2.j5();
            dVarJ5.f(eVarA);
            dVarJ5.d(layoutDirection);
            dVarJ5.l(z1VarG);
            dVarJ5.h(jE);
            dVarJ5.k(cVarI);
            z1VarG.I();
            try {
                function1.invoke(fVar2);
            } finally {
                z1VarG.x();
                d dVarJ52 = fVar2.j5();
                dVarJ52.f(eVarA2);
                dVarJ52.d(layoutDirection2);
                dVarJ52.l(z1VarG2);
                dVarJ52.h(jE2);
                dVarJ52.k(cVarI2);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    static /* synthetic */ void A4(f fVar, x1 x1Var, float f10, long j10, float f11, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        fVar.Ta(x1Var, (i11 & 2) != 0 ? o0.n.q(fVar.e()) / 2.0f : f10, (i11 & 4) != 0 ? fVar.d0() : j10, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    static void B3(f fVar, l3 l3Var, long j10, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j11;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        } else {
            j11 = j10;
        }
        fVar.x3(l3Var, j11, (i11 & 4) != 0 ? 1.0f : f10, (i11 & 8) != 0 ? m.f32414b : iVar, (i11 & 16) != 0 ? null : i2Var, (i11 & 32) != 0 ? R.a() : i10);
    }

    static /* synthetic */ void G5(f fVar, androidx.compose.ui.graphics.layer.c cVar, long j10, Function1 function1, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if ((i10 & 1) != 0) {
            j10 = w.g(fVar.e());
        }
        fVar.M4(cVar, j10, function1);
    }

    static void J0(f fVar, l3 l3Var, long j10, long j11, long j12, long j13, float f10, i iVar, i2 i2Var, int i10, int i11, int i12, Object obj) {
        long j14;
        long j15;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        if ((i12 & 2) != 0) {
            r.f37255b.getClass();
            j14 = r.f37256c;
        } else {
            j14 = j10;
        }
        long height = (i12 & 4) != 0 ? (((long) l3Var.getHeight()) & 4294967295L) | (((long) l3Var.getWidth()) << 32) : j11;
        if ((i12 & 8) != 0) {
            r.f37255b.getClass();
            j15 = r.f37256c;
        } else {
            j15 = j12;
        }
        fVar.Ua(l3Var, j14, height, j15, (i12 & 16) != 0 ? height : j13, (i12 & 32) != 0 ? 1.0f : f10, (i12 & 64) != 0 ? m.f32414b : iVar, (i12 & 128) != 0 ? null : i2Var, (i12 & 256) != 0 ? R.a() : i10, (i12 & 512) != 0 ? R.b() : i11);
    }

    static void K2(f fVar, long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j13;
        f fVar2;
        long jEa;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        if ((i11 & 16) != 0) {
            o0.g.f114490b.getClass();
            j13 = o0.g.f114491c;
        } else {
            j13 = j11;
        }
        if ((i11 & 32) != 0) {
            fVar2 = fVar;
            jEa = fVar2.ea(fVar.e(), j13);
        } else {
            fVar2 = fVar;
            jEa = j12;
        }
        fVar2.u4(j10, f10, f11, z10, j13, jEa, (i11 & 64) != 0 ? 1.0f : f12, (i11 & 128) != 0 ? m.f32414b : iVar, (i11 & 256) != 0 ? null : i2Var, (i11 & 512) != 0 ? R.a() : i10);
    }

    static void P4(f fVar, List list, int i10, long j10, float f10, int i11, e4 e4Var, float f11, i2 i2Var, int i12, int i13, Object obj) {
        int i14;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
        }
        float f12 = (i13 & 8) != 0 ? 0.0f : f10;
        if ((i13 & 16) != 0) {
            n5.f32807b.getClass();
            i14 = n5.f32808c;
        } else {
            i14 = i11;
        }
        fVar.ya(list, i10, j10, f12, i14, (i13 & 32) != 0 ? null : e4Var, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? null : i2Var, (i13 & 256) != 0 ? R.a() : i12);
    }

    static /* synthetic */ void Q4(f fVar, d4 d4Var, x1 x1Var, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            iVar = m.f32414b;
        }
        i iVar2 = iVar;
        if ((i11 & 16) != 0) {
            i2Var = null;
        }
        i2 i2Var2 = i2Var;
        if ((i11 & 32) != 0) {
            i10 = R.a();
        }
        fVar.h2(d4Var, x1Var, f11, iVar2, i2Var2, i10);
    }

    static /* synthetic */ void X5(f fVar, long j10, float f10, long j11, float f11, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i11 & 2) != 0) {
            f10 = o0.n.q(fVar.e()) / 2.0f;
        }
        fVar.h4(j10, f10, (i11 & 4) != 0 ? fVar.d0() : j11, (i11 & 8) != 0 ? 1.0f : f11, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    static void Y2(f fVar, long j10, long j11, long j12, float f10, int i10, e4 e4Var, float f11, i2 i2Var, int i11, int i12, Object obj) {
        int i13;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        float f12 = (i12 & 8) != 0 ? 0.0f : f10;
        if ((i12 & 16) != 0) {
            n.f32416g.getClass();
            i13 = n.f32420k;
        } else {
            i13 = i10;
        }
        fVar.P3(j10, j11, j12, f12, i13, (i12 & 32) != 0 ? null : e4Var, (i12 & 64) != 0 ? 1.0f : f11, (i12 & 128) != 0 ? null : i2Var, (i12 & 256) != 0 ? R.a() : i11);
    }

    static void d4(f fVar, x1 x1Var, long j10, long j11, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j12;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        fVar.J3(x1Var, j12, (i11 & 4) != 0 ? fVar.ea(fVar.e(), j12) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    static void e5(f fVar, long j10, long j11, long j12, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j13;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j13 = o0.g.f114491c;
        } else {
            j13 = j11;
        }
        fVar.r9(j10, j13, (i11 & 4) != 0 ? fVar.ea(fVar.e(), j13) : j12, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    private default long ea(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static float h3(f fVar, float f10) {
        return f10 / fVar.a();
    }

    static void hb(f fVar, long j10, long j11, long j12, long j13, i iVar, float f10, i2 i2Var, int i10, int i11, Object obj) {
        long j14;
        f fVar2;
        long jEa;
        long j15;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j14 = o0.g.f114491c;
        } else {
            j14 = j11;
        }
        if ((i11 & 4) != 0) {
            fVar2 = fVar;
            jEa = fVar2.ea(fVar.e(), j14);
        } else {
            fVar2 = fVar;
            jEa = j12;
        }
        if ((i11 & 8) != 0) {
            o0.a.f114473b.getClass();
            j15 = o0.a.f114474c;
        } else {
            j15 = j13;
        }
        fVar2.p8(j10, j14, jEa, j15, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? 1.0f : f10, (i11 & 64) != 0 ? null : i2Var, (i11 & 128) != 0 ? R.a() : i10);
    }

    static void ib(f fVar, List list, int i10, x1 x1Var, float f10, int i11, e4 e4Var, float f11, i2 i2Var, int i12, int i13, Object obj) {
        int i14;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-Gsft0Ws");
        }
        float f12 = (i13 & 8) != 0 ? 0.0f : f10;
        if ((i13 & 16) != 0) {
            n5.f32807b.getClass();
            i14 = n5.f32808c;
        } else {
            i14 = i11;
        }
        fVar.K1(list, i10, x1Var, f12, i14, (i13 & 32) != 0 ? null : e4Var, (i13 & 64) != 0 ? 1.0f : f11, (i13 & 128) != 0 ? null : i2Var, (i13 & 256) != 0 ? R.a() : i12);
    }

    static void j4(f fVar, l3 l3Var, long j10, long j11, long j12, long j13, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j14;
        long j15;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-9jGpkUE");
        }
        if ((i11 & 2) != 0) {
            r.f37255b.getClass();
            j14 = r.f37256c;
        } else {
            j14 = j10;
        }
        long height = (i11 & 4) != 0 ? (((long) l3Var.getHeight()) & 4294967295L) | (((long) l3Var.getWidth()) << 32) : j11;
        if ((i11 & 8) != 0) {
            r.f37255b.getClass();
            j15 = r.f37256c;
        } else {
            j15 = j12;
        }
        fVar.R8(l3Var, j14, height, j15, (i11 & 16) != 0 ? height : j13, (i11 & 32) != 0 ? 1.0f : f10, (i11 & 64) != 0 ? m.f32414b : iVar, (i11 & 128) != 0 ? null : i2Var, (i11 & 256) != 0 ? R.a() : i10);
    }

    static void k8(f fVar, long j10, long j11, long j12, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j13;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-n-J9OG0");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j13 = o0.g.f114491c;
        } else {
            j13 = j11;
        }
        fVar.k4(j10, j13, (i11 & 4) != 0 ? fVar.ea(fVar.e(), j13) : j12, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    static void lb(f fVar, x1 x1Var, long j10, long j11, long j12, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j13;
        long j14;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j13 = o0.g.f114491c;
        } else {
            j13 = j10;
        }
        long jEa = (i11 & 4) != 0 ? fVar.ea(fVar.e(), j13) : j11;
        if ((i11 & 8) != 0) {
            o0.a.f114473b.getClass();
            j14 = o0.a.f114474c;
        } else {
            j14 = j12;
        }
        fVar.fa(x1Var, j13, jEa, j14, (i11 & 16) != 0 ? 1.0f : f10, (i11 & 32) != 0 ? m.f32414b : iVar, (i11 & 64) != 0 ? null : i2Var, (i11 & 128) != 0 ? R.a() : i10);
    }

    static /* synthetic */ void m2(f fVar, d4 d4Var, long j10, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i11 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i11 & 8) != 0) {
            iVar = m.f32414b;
        }
        i iVar2 = iVar;
        if ((i11 & 16) != 0) {
            i2Var = null;
        }
        fVar.T3(d4Var, j10, f11, iVar2, i2Var, (i11 & 32) != 0 ? R.a() : i10);
    }

    static void n1(f fVar, x1 x1Var, long j10, long j11, float f10, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j12;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawOval-AsUm42w");
        }
        if ((i11 & 2) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        fVar.ra(x1Var, j12, (i11 & 4) != 0 ? fVar.ea(fVar.e(), j12) : j11, (i11 & 8) != 0 ? 1.0f : f10, (i11 & 16) != 0 ? m.f32414b : iVar, (i11 & 32) != 0 ? null : i2Var, (i11 & 64) != 0 ? R.a() : i10);
    }

    static void nb(f fVar, x1 x1Var, long j10, long j11, float f10, int i10, e4 e4Var, float f11, i2 i2Var, int i11, int i12, Object obj) {
        int i13;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        float f12 = (i12 & 8) != 0 ? 0.0f : f10;
        if ((i12 & 16) != 0) {
            n.f32416g.getClass();
            i13 = n.f32420k;
        } else {
            i13 = i10;
        }
        fVar.Fa(x1Var, j10, j11, f12, i13, (i12 & 32) != 0 ? null : e4Var, (i12 & 64) != 0 ? 1.0f : f11, (i12 & 128) != 0 ? null : i2Var, (i12 & 256) != 0 ? R.a() : i11);
    }

    static void x4(f fVar, x1 x1Var, float f10, float f11, boolean z10, long j10, long j11, float f12, i iVar, i2 i2Var, int i10, int i11, Object obj) {
        long j12;
        f fVar2;
        long jEa;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-illE91I");
        }
        if ((i11 & 16) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j10;
        }
        if ((i11 & 32) != 0) {
            fVar2 = fVar;
            jEa = fVar2.ea(fVar.e(), j12);
        } else {
            fVar2 = fVar;
            jEa = j11;
        }
        fVar2.Q3(x1Var, f10, f11, z10, j12, jEa, (i11 & 64) != 0 ? 1.0f : f12, (i11 & 128) != 0 ? m.f32414b : iVar, (i11 & 256) != 0 ? null : i2Var, (i11 & 512) != 0 ? R.a() : i10);
    }

    static float z6(f fVar, float f10) {
        return fVar.a() * f10;
    }

    void Fa(@qd.l x1 x1Var, long j10, long j11, float f10, int i10, @qd.m e4 e4Var, @x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i11);

    void J3(@qd.l x1 x1Var, long j10, long j11, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void K1(@qd.l List<o0.g> list, int i10, @qd.l x1 x1Var, float f10, int i11, @qd.m e4 e4Var, @x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i12);

    default void M4(@qd.l androidx.compose.ui.graphics.layer.c cVar, long j10, @qd.l Function1<? super f, Unit> function1) {
        cVar.P(this, getLayoutDirection(), j10, new c(function1));
    }

    void P3(long j10, long j11, long j12, float f10, int i10, @qd.m e4 e4Var, @x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i11);

    void Q3(@qd.l x1 x1Var, float f10, float f11, boolean z10, long j10, long j11, @x(from = 0.0d, to = 1.0d) float f12, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* synthetic */ void R8(l3 l3Var, long j10, long j11, long j12, long j13, @x(from = 0.0d, to = 1.0d) float f10, i iVar, i2 i2Var, int i10);

    void T3(@qd.l d4 d4Var, long j10, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void Ta(@qd.l x1 x1Var, float f10, long j10, @x(from = 0.0d, to = 1.0d) float f11, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    default void Ua(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10, int i11) {
        J0(this, l3Var, j10, j11, j12, j13, f10, iVar, i2Var, i10, 0, 512, null);
    }

    default long d0() {
        return o.b(j5().e());
    }

    default long e() {
        return j5().e();
    }

    void fa(@qd.l x1 x1Var, long j10, long j11, long j12, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    @qd.l
    androidx.compose.ui.unit.x getLayoutDirection();

    void h2(@qd.l d4 d4Var, @qd.l x1 x1Var, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void h4(long j10, float f10, long j11, @x(from = 0.0d, to = 1.0d) float f11, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    @qd.l
    d j5();

    void k4(long j10, long j11, long j12, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void p8(long j10, long j11, long j12, long j13, @qd.l i iVar, @x(from = 0.0d, to = 1.0d) float f10, @qd.m i2 i2Var, int i10);

    void r9(long j10, long j11, long j12, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void ra(@qd.l x1 x1Var, long j10, long j11, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void u4(long j10, float f10, float f11, boolean z10, long j11, long j12, @x(from = 0.0d, to = 1.0d) float f12, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void x3(@qd.l l3 l3Var, long j10, @x(from = 0.0d, to = 1.0d) float f10, @qd.l i iVar, @qd.m i2 i2Var, int i10);

    void ya(@qd.l List<o0.g> list, int i10, long j10, float f10, int i11, @qd.m e4 e4Var, @x(from = 0.0d, to = 1.0d) float f11, @qd.m i2 i2Var, int i12);
}