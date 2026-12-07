package androidx.compose.ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.collection.k3;
import androidx.collection.s2;
import androidx.compose.animation.f1;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.graphics.z1;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¸\u00012\u00020\u0001:\u0001KB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ0\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00028\u00000!H\u0082\b¢\u0006\u0004\b%\u0010&J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\u000eJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u000eJ>\u00105\u001a\u00020\n2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u0010\t\u001a\u00020\b2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n03¢\u0006\u0002\b4¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\n2\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u0002072\b\u0010;\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\nH\u0000¢\u0006\u0004\b>\u0010\u000eJ\u000f\u0010?\u001a\u00020\nH\u0000¢\u0006\u0004\b?\u0010\u000eJ\u000f\u0010@\u001a\u00020\nH\u0001¢\u0006\u0004\b@\u0010\u000eJ\u0015\u0010A\u001a\u00020\n2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\bA\u0010BJ+\u0010E\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\"2\b\b\u0002\u0010\t\u001a\u00020#2\b\b\u0002\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ!\u0010G\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\"2\b\b\u0002\u0010\t\u001a\u00020#¢\u0006\u0004\bG\u0010\fJ\u0010\u0010I\u001a\u00020HH\u0086@¢\u0006\u0004\bI\u0010JR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR'\u0010T\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n03¢\u0006\u0002\b48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR%\u0010U\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n03¢\u0006\u0002\b48\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010VR\u0016\u0010Z\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010YR\u0016\u0010\\\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010[R\u0016\u0010]\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010[R\u0016\u0010_\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010i\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010YR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010y\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR$\u0010~\u001a\u00020X2\u0006\u0010z\u001a\u00020X8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b{\u0010Y\u001a\u0004\b|\u0010}R-\u0010\u0007\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0004\bM\u0010[\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R.\u0010\t\u001a\u00020\b2\u0006\u0010z\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010[\u001a\u0005\b^\u0010\u0080\u0001\"\u0006\b\u0084\u0001\u0010\u0082\u0001R0\u0010\u0088\u0001\u001a\u00020\"2\u0006\u0010z\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u0085\u0001\u0010[\u001a\u0006\b\u0086\u0001\u0010\u0080\u0001\"\u0006\b\u0087\u0001\u0010\u0082\u0001R3\u0010\u008b\u0001\u001a\u00020X2\u0006\u0010z\u001a\u00020X8\u0006@FX\u0086\u000e¢\u0006\u001a\n\u0005\b\u0089\u0001\u0010Y\u0012\u0004\bs\u0010\u000e\u001a\u0004\bo\u0010}\"\u0005\bY\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u008c\u0001R*\u0010\u0092\u0001\u001a\u00030\u008e\u00012\u0007\u0010z\u001a\u00030\u008e\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b{\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010\u0096\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bc\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0099\u0001\u001a\u00030\u0097\u00012\u0007\u0010z\u001a\u00030\u0097\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bh\u0010\u008f\u0001\"\u0006\b\u0098\u0001\u0010\u0091\u0001R.\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009a\u00012\t\u0010z\u001a\u0005\u0018\u00010\u009a\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bw\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R)\u0010¡\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010\u0093\u0001\"\u0006\b \u0001\u0010\u0095\u0001R)\u0010¤\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¢\u0001\u0010\u0093\u0001\"\u0006\b£\u0001\u0010\u0095\u0001R(\u0010¦\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bt\u0010\u0093\u0001\"\u0006\b¥\u0001\u0010\u0095\u0001R(\u0010¨\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b[\u0010\u0093\u0001\"\u0006\b§\u0001\u0010\u0095\u0001R)\u0010«\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010\u0093\u0001\"\u0006\bª\u0001\u0010\u0095\u0001R)\u0010®\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u0093\u0001\"\u0006\b\u00ad\u0001\u0010\u0095\u0001R)\u0010±\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¯\u0001\u0010\u0093\u0001\"\u0006\b°\u0001\u0010\u0095\u0001R)\u0010´\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010\u0093\u0001\"\u0006\b³\u0001\u0010\u0095\u0001R(\u0010¶\u0001\u001a\u00020C2\u0006\u0010z\u001a\u00020C8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bk\u0010\u0093\u0001\"\u0006\bµ\u0001\u0010\u0095\u0001R/\u0010¼\u0001\u001a\u0005\u0018\u00010·\u00012\t\u0010z\u001a\u0005\u0018\u00010·\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u0015\u0010¾\u0001\u001a\u00030½\u00018F¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0080\u0001R\u0015\u0010¿\u0001\u001a\u00030½\u00018F¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0080\u0001R\u0014\u0010Á\u0001\u001a\u00020`8F¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010À\u0001R*\u0010Ä\u0001\u001a\u00030Â\u00012\u0007\u0010z\u001a\u00030Â\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bf\u0010\u0080\u0001\"\u0006\bÃ\u0001\u0010\u0082\u0001R+\u0010Ç\u0001\u001a\u00030Â\u00012\u0007\u0010z\u001a\u00030Â\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÅ\u0001\u0010\u0080\u0001\"\u0006\bÆ\u0001\u0010\u0082\u0001¨\u0006È\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/c;", "", "Landroidx/compose/ui/graphics/layer/d;", "impl", "<init>", "(Landroidx/compose/ui/graphics/layer/d;)V", "Landroidx/compose/ui/unit/r;", "topLeft", "Landroidx/compose/ui/unit/v;", "size", "", "e0", "(JJ)V", "Q", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "j", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "graphicsLayer", "d", "(Landroidx/compose/ui/graphics/layer/c;)V", "Landroid/graphics/Canvas;", "androidCanvas", "w0", "(Landroid/graphics/Canvas;)V", "R", "N", "O", "Landroid/graphics/RectF;", "M", "()Landroid/graphics/RectF;", "e", "T", "Lkotlin/Function2;", "Lo0/g;", "Lo0/n;", "block", "U", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Landroidx/compose/ui/graphics/d4;", "path", "Landroid/graphics/Outline;", "x0", "(Landroidx/compose/ui/graphics/d4;)Landroid/graphics/Outline;", "L", "()Landroid/graphics/Outline;", "f", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "P", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "i", "(Landroidx/compose/ui/graphics/z1;)V", "parentLayer", "h", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "S", "g", "k", "c0", "(Landroidx/compose/ui/graphics/d4;)V", "", "cornerRadius", "l0", "(JJF)V", "f0", "Landroidx/compose/ui/graphics/l3;", "v0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/graphics/layer/d;", "t", "()Landroidx/compose/ui/graphics/layer/d;", "b", "Landroidx/compose/ui/unit/e;", "c", "Landroidx/compose/ui/unit/x;", "Lkotlin/jvm/functions/Function1;", "drawBlock", "clipDrawBlock", "Landroid/graphics/Outline;", "androidOutline", "", "Z", "outlineDirty", "J", "roundRectOutlineTopLeft", "roundRectOutlineSize", "F", "roundRectCornerRadius", "Landroidx/compose/ui/graphics/y3;", "Landroidx/compose/ui/graphics/y3;", "internalOutline", "l", "Landroidx/compose/ui/graphics/d4;", "outlinePath", "m", "roundRectClipPath", "n", "usePathForClip", "Landroidx/compose/ui/graphics/drawscope/a;", "o", "Landroidx/compose/ui/graphics/drawscope/a;", "softwareDrawScope", "Landroidx/compose/ui/graphics/a4;", "p", "Landroidx/compose/ui/graphics/a4;", "softwareLayerPaint", "", "q", "I", "parentLayerUsages", "Landroidx/compose/ui/graphics/layer/a;", "r", "Landroidx/compose/ui/graphics/layer/a;", "childDependenciesTracker", "value", "s", "K", "()Z", "isReleased", "H", "()J", "s0", "(J)V", "u", "q0", "v", "x", "d0", "pivotOffset", "w", "(Z)V", "clip", "Landroid/graphics/RectF;", "pathBounds", "Landroidx/compose/ui/graphics/layer/b;", "()I", "b0", "(I)V", "compositingStrategy", "()F", "V", "(F)V", "alpha", "Landroidx/compose/ui/graphics/n1;", "X", "blendMode", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "a0", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "C", "n0", "scaleX", "D", "o0", "scaleY", "t0", "translationX", "u0", "translationY", "E", "p0", "shadowElevation", "z", "i0", "rotationX", "A", "j0", "rotationY", "B", "k0", "rotationZ", "Y", "cameraDistance", "Landroidx/compose/ui/graphics/x4;", "y", "()Landroidx/compose/ui/graphics/x4;", "h0", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "", "layerId", "ownerViewId", "()Landroidx/compose/ui/graphics/y3;", "outline", "Landroidx/compose/ui/graphics/h2;", "W", "ambientShadowColor", "G", "r0", "spotShadowColor", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 11 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,1011:1\n636#1,6:1104\n642#1,3:1111\n640#1,7:1114\n636#1,6:1187\n642#1,3:1194\n640#1,7:1197\n141#2:1012\n141#2:1110\n141#2:1145\n141#2:1193\n44#3,6:1013\n50#3,14:1020\n64#3,4:1061\n104#3,6:1151\n110#3,3:1184\n1#4:1019\n1#4:1069\n267#5,4:1034\n237#5,7:1038\n248#5,3:1046\n251#5,2:1050\n272#5,2:1052\n254#5,6:1054\n274#5:1060\n267#5,4:1157\n237#5,7:1161\n248#5,3:1169\n251#5,2:1173\n272#5,2:1175\n254#5,6:1177\n274#5:1183\n1826#6:1045\n1688#6:1049\n1826#6:1168\n1688#6:1172\n54#7:1065\n59#7:1067\n85#8:1066\n90#8:1068\n80#8:1103\n60#8:1122\n70#8:1129\n60#8:1136\n70#8:1141\n60#8:1205\n70#8:1208\n60#8:1211\n70#8:1214\n53#8,3:1217\n305#9,26:1070\n36#10,5:1096\n36#10,5:1146\n27#11:1101\n23#11,5:1123\n23#11,5:1130\n23#11:1137\n27#11:1139\n23#11:1142\n27#11:1144\n23#11:1206\n23#11:1209\n23#11:1212\n23#11:1215\n30#12:1102\n65#13:1121\n69#13:1128\n65#13:1135\n69#13:1140\n65#13:1204\n69#13:1207\n57#14:1138\n61#14:1143\n57#14:1210\n61#14:1213\n33#15:1216\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n*L\n616#1:1104,6\n616#1:1111,3\n616#1:1114,7\n738#1:1187,6\n738#1:1194,3\n738#1:1197,7\n149#1:1012\n616#1:1110\n641#1:1145\n738#1:1193\n436#1:1013,6\n436#1:1020,14\n436#1:1061,4\n702#1:1151,6\n702#1:1184,3\n436#1:1019\n436#1:1034,4\n436#1:1038,7\n436#1:1046,3\n436#1:1050,2\n436#1:1052,2\n436#1:1054,6\n436#1:1060\n702#1:1157,4\n702#1:1161,7\n702#1:1169,3\n702#1:1173,2\n702#1:1175,2\n702#1:1177,6\n702#1:1183\n436#1:1045\n436#1:1049\n702#1:1168\n702#1:1172\n452#1:1065\n453#1:1067\n452#1:1066\n453#1:1068\n601#1:1103\n618#1:1122\n619#1:1129\n621#1:1136\n623#1:1141\n739#1:1205\n740#1:1208\n741#1:1211\n742#1:1214\n746#1:1217,3\n554#1:1070,26\n596#1:1096,5\n659#1:1146,5\n601#1:1101\n618#1:1123,5\n619#1:1130,5\n621#1:1137\n621#1:1139\n623#1:1142\n623#1:1144\n739#1:1206\n740#1:1209\n741#1:1212\n742#1:1215\n601#1:1102\n618#1:1121\n619#1:1128\n621#1:1135\n623#1:1140\n739#1:1204\n740#1:1207\n621#1:1138\n623#1:1143\n741#1:1210\n742#1:1213\n746#1:1216\n*E\n"})
public final class c {
    private static final boolean A;

    @qd.l
    private static final g0 B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    public static final a f32599y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f32600z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.layer.d f32601a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Outline f32606f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f32610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private y3 f32611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private d4 f32612l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private d4 f32613m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f32614n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.drawscope.a f32615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private a4 f32616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.layer.a f32618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f32619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f32620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f32621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f32622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f32623w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private RectF f32624x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f32602b = androidx.compose.ui.graphics.drawscope.e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f32603c = androidx.compose.ui.unit.x.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f32604d = C0234c.f32626b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f32605e = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f32607g = true;

    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/layer/c$a;", "", "<init>", "()V", "", "isRobolectric", "Z", "Landroidx/compose/ui/graphics/layer/g0;", "SnapshotImpl", "Landroidx/compose/ui/graphics/layer/g0;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer$clipDrawBlock$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1011:1\n221#2,5:1012\n249#2,14:1017\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer$clipDrawBlock$1\n*L\n67#1:1012,5\n67#1:1017,14\n*E\n"})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {
        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            d4 d4Var = c.this.f32612l;
            if (!c.this.f32614n || !c.this.p() || d4Var == null) {
                c.this.j(fVar);
                return;
            }
            c cVar = c.this;
            g2.f32486b.getClass();
            int i10 = g2.f32488d;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().d(d4Var, i10);
                cVar.j(fVar);
            } finally {
                f1.a(dVarJ5, jE);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.layer.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    static final class C0234c extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0234c f32626b = new C0234c(1);

        C0234c() {
            super(1);
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.graphics.layer.GraphicsLayer", f = "AndroidGraphicsLayer.android.kt", i = {}, l = {870}, m = "toImageBitmap", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f32627a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f32629c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f32627a = obj;
            this.f32629c |= Integer.MIN_VALUE;
            return c.this.v0(this);
        }
    }

    static {
        g0 g0Var;
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        boolean zEquals = lowerCase.equals("robolectric");
        A = zEquals;
        if (zEquals) {
            g0Var = h0.f32710a;
        } else if (Build.VERSION.SDK_INT >= 28) {
            g0Var = k0.f32723a;
        } else {
            u0.f32736a.getClass();
            g0Var = i0.f32712a;
        }
        B = g0Var;
    }

    public c(@qd.l androidx.compose.ui.graphics.layer.d dVar) {
        this.f32601a = dVar;
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f32608h = o0.g.f114491c;
        o0.n.f114514b.getClass();
        this.f32609i = o0.n.f114516d;
        this.f32618r = new androidx.compose.ui.graphics.layer.a();
        dVar.Q(false);
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f32620t = androidx.compose.ui.unit.r.f37256c;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f32621u = androidx.compose.ui.unit.v.f37267c;
        aVar.getClass();
        this.f32622v = o0.g.f114493e;
    }

    private final Outline L() {
        Outline outline = this.f32606f;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.f32606f = outline2;
        return outline2;
    }

    private final RectF M() {
        RectF rectF = this.f32624x;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.f32624x = rectF2;
        return rectF2;
    }

    private final void N() {
        this.f32617q++;
    }

    private final void O() {
        this.f32617q--;
        f();
    }

    private final void Q() {
        this.f32601a.z(this.f32602b, this.f32603c, this, this.f32605e);
    }

    private final void R() {
        if (this.f32601a.a()) {
            return;
        }
        try {
            Q();
        } catch (Throwable unused) {
        }
    }

    private final void T() {
        this.f32611k = null;
        this.f32612l = null;
        o0.n.f114514b.getClass();
        this.f32609i = o0.n.f114516d;
        o0.g.f114490b.getClass();
        this.f32608h = o0.g.f114491c;
        this.f32610j = 0.0f;
        this.f32607g = true;
        this.f32614n = false;
    }

    private final <T> T U(Function2<? super o0.g, ? super o0.n, ? extends T> function2) {
        long jH = androidx.compose.ui.unit.w.h(this.f32621u);
        long j10 = this.f32608h;
        long j11 = this.f32609i;
        if (j11 != o0.d.f114479d) {
            jH = j11;
        }
        return function2.invoke(o0.g.d(j10), o0.n.c(jH));
    }

    private final void d(c cVar) {
        if (this.f32618r.i(cVar)) {
            cVar.N();
        }
    }

    private final void e() {
        if (this.f32607g) {
            Outline outline = null;
            if (this.f32623w || this.f32601a.f0() > 0.0f) {
                d4 d4Var = this.f32612l;
                if (d4Var != null) {
                    RectF rectFM = M();
                    if (!(d4Var instanceof androidx.compose.ui.graphics.v0)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((androidx.compose.ui.graphics.v0) d4Var).Y().computeBounds(rectFM, false);
                    Outline outlineX0 = x0(d4Var);
                    if (outlineX0 != null) {
                        outlineX0.setAlpha(this.f32601a.getAlpha());
                        outline = outlineX0;
                    }
                    this.f32601a.o(outline, (4294967295L & ((long) Math.round(rectFM.height()))) | (((long) Math.round(rectFM.width())) << 32));
                    if (this.f32614n && this.f32623w) {
                        this.f32601a.Q(false);
                        this.f32601a.c();
                    } else {
                        this.f32601a.Q(this.f32623w);
                    }
                } else {
                    this.f32601a.Q(this.f32623w);
                    o0.n.f114514b.getClass();
                    Outline outlineL = L();
                    long jH = androidx.compose.ui.unit.w.h(this.f32621u);
                    long j10 = this.f32608h;
                    long j11 = this.f32609i;
                    long j12 = j11 == o0.d.f114479d ? jH : j11;
                    int i10 = (int) (j10 >> 32);
                    int i11 = (int) (j10 & 4294967295L);
                    outlineL.setRoundRect(Math.round(Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11)), this.f32610j);
                    outlineL.setAlpha(this.f32601a.getAlpha());
                    this.f32601a.o(outlineL, androidx.compose.ui.unit.w.d(j12));
                }
            } else {
                this.f32601a.Q(false);
                androidx.compose.ui.graphics.layer.d dVar = this.f32601a;
                androidx.compose.ui.unit.v.f37266b.getClass();
                dVar.o(null, androidx.compose.ui.unit.v.f37267c);
            }
        }
        this.f32607g = false;
    }

    private final void e0(long j10, long j11) {
        this.f32601a.H((int) (j10 >> 32), (int) (j10 & 4294967295L), j11);
    }

    private final void f() {
        if (this.f32619s && this.f32617q == 0) {
            g();
        }
    }

    public static void g0(c cVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        if ((i10 & 2) != 0) {
            o0.n.f114514b.getClass();
            j11 = o0.n.f114516d;
        }
        cVar.f0(j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.layer.a aVar = this.f32618r;
        aVar.f32589b = aVar.f32588a;
        s2 s2Var = aVar.f32590c;
        if (s2Var != null && s2Var.s()) {
            s2 s2VarB = aVar.f32591d;
            if (s2VarB == null) {
                s2VarB = k3.b();
                aVar.f32591d = s2VarB;
            }
            s2VarB.F(s2Var);
            s2Var.L();
        }
        aVar.f32592e = true;
        this.f32604d.invoke(fVar);
        aVar.f32592e = false;
        c cVar = aVar.f32589b;
        if (cVar != null) {
            cVar.O();
        }
        s2 s2Var2 = aVar.f32591d;
        if (s2Var2 == null || !s2Var2.s()) {
            return;
        }
        Object[] objArr = s2Var2.f6033b;
        long[] jArr = s2Var2.f6032a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((c) objArr[(i10 << 3) + i12]).O();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        s2Var2.L();
    }

    public static void m0(c cVar, long j10, long j11, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            o0.n.f114514b.getClass();
            j11 = o0.n.f114516d;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            f10 = 0.0f;
        }
        cVar.l0(j12, j13, f10);
    }

    public static /* synthetic */ void q() {
    }

    private final void q0(long j10) {
        if (androidx.compose.ui.unit.v.h(this.f32621u, j10)) {
            return;
        }
        this.f32621u = j10;
        e0(this.f32620t, j10);
        if (this.f32609i == o0.d.f114479d) {
            this.f32607g = true;
            e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void w0(Canvas canvas) {
        Canvas canvas2;
        long j10 = this.f32620t;
        float f10 = (int) (j10 >> 32);
        float f11 = (int) (j10 & 4294967295L);
        long j11 = this.f32621u;
        float f12 = f10 + ((int) (j11 >> 32));
        float f13 = f11 + ((int) (j11 & 4294967295L));
        float alpha = this.f32601a.getAlpha();
        i2 i2VarG = this.f32601a.g();
        int iH = this.f32601a.h();
        if (alpha >= 1.0f) {
            n1.f32781b.getClass();
            if (iH == n1.f32785f && i2VarG == null) {
                int iG = this.f32601a.G();
                androidx.compose.ui.graphics.layer.b.f32593b.getClass();
                if (iG != androidx.compose.ui.graphics.layer.b.f32595d) {
                    canvas.save();
                    canvas2 = canvas;
                }
            } else {
                a4 t0Var = this.f32616p;
                if (t0Var == null) {
                    t0Var = new androidx.compose.ui.graphics.t0();
                    this.f32616p = t0Var;
                }
                t0Var.setAlpha(alpha);
                t0Var.f(iH);
                t0Var.k(i2VarG);
                canvas2 = canvas;
                canvas2.saveLayer(f10, f11, f12, f13, androidx.compose.ui.graphics.u0.h(t0Var));
            }
        }
        canvas2.translate(f10, f11);
        canvas2.concat(this.f32601a.j());
    }

    private final Outline x0(d4 d4Var) {
        Outline outline;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || d4Var.J()) {
            Outline outlineL = L();
            if (i10 >= 30) {
                o0.f32729a.a(outlineL, d4Var);
            } else {
                if (!(d4Var instanceof androidx.compose.ui.graphics.v0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineL.setConvexPath(((androidx.compose.ui.graphics.v0) d4Var).Y());
            }
            this.f32614n = !outlineL.canClip();
            outline = outlineL;
        } else {
            Outline outline2 = this.f32606f;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.f32614n = true;
            this.f32601a.K(true);
            outline = null;
        }
        this.f32612l = d4Var;
        return outline;
    }

    public final float A() {
        return this.f32601a.x();
    }

    public final float B() {
        return this.f32601a.y();
    }

    public final float C() {
        return this.f32601a.C();
    }

    public final float D() {
        return this.f32601a.I();
    }

    public final float E() {
        return this.f32601a.f0();
    }

    public final long F() {
        return this.f32621u;
    }

    public final long G() {
        return this.f32601a.N();
    }

    public final long H() {
        return this.f32620t;
    }

    public final float I() {
        return this.f32601a.v();
    }

    public final float J() {
        return this.f32601a.u();
    }

    public final boolean K() {
        return this.f32619s;
    }

    public final void P(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, long j10, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        q0(j10);
        this.f32602b = eVar;
        this.f32603c = xVar;
        this.f32604d = function1;
        this.f32601a.K(true);
        Q();
    }

    public final void S() {
        if (this.f32619s) {
            return;
        }
        this.f32619s = true;
        f();
    }

    public final void V(float f10) {
        if (this.f32601a.getAlpha() == f10) {
            return;
        }
        this.f32601a.setAlpha(f10);
    }

    public final void W(long j10) {
        if (h2.y(j10, this.f32601a.k0())) {
            return;
        }
        this.f32601a.m0(j10);
    }

    public final void X(int i10) {
        if (this.f32601a.h() == i10) {
            return;
        }
        this.f32601a.f(i10);
    }

    public final void Y(float f10) {
        if (this.f32601a.p() == f10) {
            return;
        }
        this.f32601a.q(f10);
    }

    public final void Z(boolean z10) {
        if (this.f32623w != z10) {
            this.f32623w = z10;
            this.f32607g = true;
            e();
        }
    }

    public final void a0(@qd.m i2 i2Var) {
        if (Intrinsics.g(this.f32601a.g(), i2Var)) {
            return;
        }
        this.f32601a.k(i2Var);
    }

    public final void b0(int i10) {
        if (this.f32601a.G() == i10) {
            return;
        }
        this.f32601a.O(i10);
    }

    public final void c0(@qd.l d4 d4Var) {
        T();
        this.f32612l = d4Var;
        e();
    }

    public final void d0(long j10) {
        if (o0.g.l(this.f32622v, j10)) {
            return;
        }
        this.f32622v = j10;
        this.f32601a.M(j10);
    }

    public final void f0(long j10, long j11) {
        l0(j10, j11, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        androidx.compose.ui.graphics.layer.a aVar = this.f32618r;
        c cVar = aVar.f32588a;
        if (cVar != null) {
            cVar.O();
            aVar.f32588a = null;
        }
        s2 s2Var = aVar.f32590c;
        if (s2Var != null) {
            Object[] objArr = s2Var.f6033b;
            long[] jArr = s2Var.f6032a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((c) objArr[(i10 << 3) + i12]).O();
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            s2Var.L();
        }
        this.f32601a.c();
    }

    public final void h(@qd.l z1 z1Var, @qd.m c cVar) {
        boolean z10;
        boolean z11;
        if (this.f32619s) {
            return;
        }
        e();
        R();
        boolean z12 = this.f32601a.f0() > 0.0f;
        if (z12) {
            z1Var.A();
        }
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(z1Var);
        boolean zIsHardwareAccelerated = canvasE.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            w0(canvasE);
        }
        boolean z13 = !zIsHardwareAccelerated && this.f32623w;
        if (z13) {
            z1Var.I();
            y3 y3VarV = v();
            if (y3VarV instanceof y3.b) {
                z1.f(z1Var, ((y3.b) y3VarV).a(), 0, 2, null);
            } else if (y3VarV instanceof y3.c) {
                d4 d4VarA = this.f32613m;
                if (d4VarA != null) {
                    d4VarA.rewind();
                } else {
                    d4VarA = c1.a();
                    this.f32613m = d4VarA;
                }
                d4.A(d4VarA, ((y3.c) y3VarV).b(), null, 2, null);
                z1.z(z1Var, d4VarA, 0, 2, null);
            } else {
                if (!(y3VarV instanceof y3.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                z1.z(z1Var, ((y3.a) y3VarV).b(), 0, 2, null);
            }
        }
        if (cVar != null) {
            cVar.d(this);
        }
        if (androidx.compose.ui.graphics.h0.e(z1Var).isHardwareAccelerated() || this.f32601a.l()) {
            z10 = z12;
            z11 = z13;
            this.f32601a.w(z1Var);
        } else {
            androidx.compose.ui.graphics.drawscope.a aVar = this.f32615o;
            if (aVar == null) {
                aVar = new androidx.compose.ui.graphics.drawscope.a();
                this.f32615o = aVar;
            }
            androidx.compose.ui.graphics.drawscope.f fVar = aVar;
            androidx.compose.ui.unit.e eVar = this.f32602b;
            androidx.compose.ui.unit.x xVar = this.f32603c;
            long jH = androidx.compose.ui.unit.w.h(this.f32621u);
            androidx.compose.ui.unit.e eVarA = fVar.j5().a();
            androidx.compose.ui.unit.x layoutDirection = fVar.j5().getLayoutDirection();
            z1 z1VarG = fVar.j5().g();
            long jE = fVar.j5().e();
            z10 = z12;
            c cVarI = fVar.j5().i();
            z11 = z13;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            dVarJ5.f(eVar);
            dVarJ5.d(xVar);
            dVarJ5.l(z1Var);
            dVarJ5.h(jH);
            dVarJ5.k(this);
            z1Var.I();
            try {
                j(fVar);
            } finally {
                z1Var.x();
                androidx.compose.ui.graphics.drawscope.d dVarJ52 = fVar.j5();
                dVarJ52.f(eVarA);
                dVarJ52.d(layoutDirection);
                dVarJ52.l(z1VarG);
                dVarJ52.h(jE);
                dVarJ52.k(cVarI);
            }
        }
        if (z11) {
            z1Var.x();
        }
        if (z10) {
            z1Var.p();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasE.restore();
    }

    public final void h0(@qd.m x4 x4Var) {
        if (Intrinsics.g(this.f32601a.m(), x4Var)) {
            return;
        }
        this.f32601a.B(x4Var);
    }

    public final void i(@qd.l z1 z1Var) {
        if (androidx.compose.ui.graphics.h0.e(z1Var).isHardwareAccelerated() || this.f32601a.l()) {
            R();
            this.f32601a.w(z1Var);
        }
    }

    public final void i0(float f10) {
        if (this.f32601a.E() == f10) {
            return;
        }
        this.f32601a.r(f10);
    }

    public final void j0(float f10) {
        if (this.f32601a.x() == f10) {
            return;
        }
        this.f32601a.s(f10);
    }

    @qd.p
    public final void k() {
        this.f32601a.c();
    }

    public final void k0(float f10) {
        if (this.f32601a.y() == f10) {
            return;
        }
        this.f32601a.t(f10);
    }

    public final float l() {
        return this.f32601a.getAlpha();
    }

    public final void l0(long j10, long j11, float f10) {
        if (o0.g.l(this.f32608h, j10) && o0.n.k(this.f32609i, j11) && this.f32610j == f10 && this.f32612l == null) {
            return;
        }
        T();
        this.f32608h = j10;
        this.f32609i = j11;
        this.f32610j = f10;
        e();
    }

    public final long m() {
        return this.f32601a.k0();
    }

    public final int n() {
        return this.f32601a.h();
    }

    public final void n0(float f10) {
        if (this.f32601a.C() == f10) {
            return;
        }
        this.f32601a.A(f10);
    }

    public final float o() {
        return this.f32601a.p();
    }

    public final void o0(float f10) {
        if (this.f32601a.I() == f10) {
            return;
        }
        this.f32601a.D(f10);
    }

    public final boolean p() {
        return this.f32623w;
    }

    public final void p0(float f10) {
        if (this.f32601a.f0() == f10) {
            return;
        }
        this.f32601a.U(f10);
        this.f32607g = true;
        e();
    }

    @qd.m
    public final i2 r() {
        return this.f32601a.g();
    }

    public final void r0(long j10) {
        if (h2.y(j10, this.f32601a.N())) {
            return;
        }
        this.f32601a.o0(j10);
    }

    public final int s() {
        return this.f32601a.G();
    }

    public final void s0(long j10) {
        if (androidx.compose.ui.unit.r.k(this.f32620t, j10)) {
            return;
        }
        this.f32620t = j10;
        e0(j10, this.f32621u);
    }

    @qd.l
    public final androidx.compose.ui.graphics.layer.d t() {
        return this.f32601a;
    }

    public final void t0(float f10) {
        if (this.f32601a.v() == f10) {
            return;
        }
        this.f32601a.F(f10);
    }

    public final long u() {
        return this.f32601a.e();
    }

    public final void u0(float f10) {
        if (this.f32601a.u() == f10) {
            return;
        }
        this.f32601a.n(f10);
    }

    @qd.l
    public final y3 v() {
        y3 bVar;
        y3 y3Var = this.f32611k;
        d4 d4Var = this.f32612l;
        if (y3Var != null) {
            return y3Var;
        }
        if (d4Var != null) {
            y3.a aVar = new y3.a(d4Var);
            this.f32611k = aVar;
            return aVar;
        }
        long jH = androidx.compose.ui.unit.w.h(this.f32621u);
        long j10 = this.f32608h;
        long j11 = this.f32609i;
        if (j11 != o0.d.f114479d) {
            jH = j11;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jH >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jH & 4294967295L)) + fIntBitsToFloat2;
        float f10 = this.f32610j;
        if (f10 > 0.0f) {
            bVar = new y3.c(o0.m.e(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10)))));
        } else {
            bVar = new y3.b(new o0.j(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f32611k = bVar;
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v0(@qd.l Continuation<? super l3> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f32629c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f32629c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objA = dVar.f32627a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f32629c;
        if (i11 == 0) {
            ResultKt.n(objA);
            g0 g0Var = B;
            dVar.f32629c = 1;
            objA = g0Var.a(this, dVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objA);
        }
        return new androidx.compose.ui.graphics.q0((Bitmap) objA);
    }

    public final long w() {
        return this.f32601a.L();
    }

    public final long x() {
        return this.f32622v;
    }

    @qd.m
    public final x4 y() {
        return this.f32601a.m();
    }

    public final float z() {
        return this.f32601a.E();
    }
}