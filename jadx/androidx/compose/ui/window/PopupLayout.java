package androidx.compose.ui.window;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.annotation.m1;
import androidx.compose.foundation.s0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.snapshots.q0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.i0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.n0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.o5;
import androidx.lifecycle.q2;
import androidx.lifecycle.s2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0001\u0018\u0000 «\u00012\u00020\u00012\u00020\u0002:\u0002¨\u0001BY\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0019J(\u0010,\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b*¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0017¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0014¢\u0006\u0004\b0\u0010\u0019J\u000f\u00101\u001a\u00020\u0004H\u0014¢\u0006\u0004\b1\u0010\u0019J\u001f\u00105\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0010¢\u0006\u0004\b5\u00106J7\u0010<\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u0002022\u0006\u00109\u001a\u0002022\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u000202H\u0010¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ5\u0010B\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0019J\u000f\u0010I\u001a\u00020\u0004H\u0001¢\u0006\u0004\bI\u0010\u0019J\r\u0010J\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010\u0019J\r\u0010K\u001a\u00020\u0004¢\u0006\u0004\bK\u0010\u0019J\u0019\u0010M\u001a\u00020\u00122\b\u0010?\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u000202H\u0016¢\u0006\u0004\bO\u0010PR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010,R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR \u0010h\u001a\u00020!8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bd\u0010e\u0012\u0004\bg\u0010\u0019\u001a\u0004\bf\u0010#R\"\u0010o\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010u\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010 R/\u0010~\u001a\u0004\u0018\u00010v2\b\u0010w\u001a\u0004\u0018\u00010v8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R1\u0010E\u001a\u0004\u0018\u00010D2\b\u0010w\u001a\u0004\u0018\u00010D8B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\b<\u0010y\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0005\b\u0081\u0001\u0010GR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010\u0082\u0001R \u0010\u0088\u0001\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0093\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001RF\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b*2\u0011\u0010w\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b*8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0005\b\u009f\u0001\u0010y\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R(\u0010¥\u0001\u001a\u00020\u00122\u0007\u0010¤\u0001\u001a\u00020\u00128\u0014@RX\u0094\u000e¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010,\u001a\u0005\bi\u0010\u0087\u0001R\u0018\u0010§\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010\u0093\u0001R\u0017\u0010ª\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001¨\u0006¬\u0001"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/o5;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/w;", "properties", "", "testTag", "Landroid/view/View;", "composeView", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/window/v;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "", "isNested", "Landroidx/compose/ui/window/p;", "popupLayoutHelper", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;ZLandroidx/compose/ui/window/p;)V", "W", "()V", "X", "l0", "(Landroidx/compose/ui/window/w;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "h0", "(Landroidx/compose/ui/unit/x;)V", "Landroid/view/WindowManager$LayoutParams;", "K", "()Landroid/view/WindowManager$LayoutParams;", "Landroidx/compose/ui/unit/t;", "O", "()Landroidx/compose/ui/unit/t;", "g0", "Landroidx/compose/runtime/m0;", "parent", "Landroidx/compose/runtime/q;", "content", "Z", "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V", "f", "(Landroidx/compose/runtime/h0;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "widthMeasureSpec", "heightMeasureSpec", "w", "(II)V", "changed", "left", "top", "right", "bottom", "v", "(ZIIII)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "i0", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/layout/j0;", "parentLayoutCoordinates", "k0", "(Landroidx/compose/ui/layout/j0;)V", "Y", "j0", "m0", "L", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "setLayoutDirection", "(I)V", "k", "Lkotlin/jvm/functions/Function0;", "l", "Landroidx/compose/ui/window/w;", "m", "Ljava/lang/String;", "V", "()Ljava/lang/String;", "f0", "(Ljava/lang/String;)V", "n", "Landroid/view/View;", "o", "p", "Landroidx/compose/ui/window/p;", "Landroid/view/WindowManager;", "q", "Landroid/view/WindowManager;", "windowManager", "r", "Landroid/view/WindowManager$LayoutParams;", "P", "Q", "params", "s", "Landroidx/compose/ui/window/v;", "U", "()Landroidx/compose/ui/window/v;", "e0", "(Landroidx/compose/ui/window/v;)V", "positionProvider", "t", "Landroidx/compose/ui/unit/x;", "S", "()Landroidx/compose/ui/unit/x;", "c0", "parentLayoutDirection", "Landroidx/compose/ui/unit/v;", "<set-?>", "u", "Landroidx/compose/runtime/e5;", "T", "()Landroidx/compose/ui/unit/v;", "d0", "(Landroidx/compose/ui/unit/v;)V", "popupContentSize", "R", "()Landroidx/compose/ui/layout/j0;", "b0", "Landroidx/compose/ui/unit/t;", "parentBounds", "x", "Landroidx/compose/runtime/d9;", "M", "()Z", "canCalculatePosition", "Landroidx/compose/ui/unit/i;", "y", "F", "maxSupportedElevation", "Landroid/graphics/Rect;", "z", "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "", "A", "[I", "parentLocationOnScreen", "B", "parentLocationInWindow", "Landroidx/compose/runtime/snapshots/q0;", "C", "Landroidx/compose/runtime/snapshots/q0;", "snapshotStateObserver", "", "D", "Ljava/lang/Object;", "backCallback", "E", "N", "()Lkotlin/jvm/functions/Function2;", "a0", "(Lkotlin/jvm/functions/Function2;)V", "value", "shouldCreateCompositionOnAttachedToWindow", "G", "locationOnScreen", "c", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "H", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,1140:1\n118#2:1141\n1#3:1142\n85#4:1143\n117#4,2:1144\n85#4:1146\n117#4,2:1147\n85#4:1149\n85#4:1150\n117#4,2:1151\n65#5:1153\n69#5:1160\n60#6:1154\n70#6:1161\n80#6:1163\n80#6:1165\n85#6:1167\n90#6:1169\n23#7,5:1155\n32#8:1162\n30#9:1164\n54#10:1166\n59#10:1168\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n*L\n642#1:1141\n631#1:1143\n631#1:1144,2\n632#1:1146\n632#1:1147,2\n636#1:1149\n699#1:1150\n699#1:1151,2\n888#1:1153\n888#1:1160\n888#1:1154\n888#1:1161\n888#1:1163\n902#1:1165\n926#1:1167\n926#1:1169\n888#1:1155,5\n888#1:1162\n902#1:1164\n926#1:1166\n926#1:1168\n*E\n"})
public final class PopupLayout extends AbstractComposeView implements o5 {
    public static final int I = 8;

    @qd.l
    private final int[] A;

    @qd.l
    private final int[] B;

    @qd.l
    private final q0 C;

    @qd.m
    private Object D;

    @qd.l
    private final e5 E;
    private boolean F;

    @qd.l
    private final int[] G;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f37414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private w f37415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private String f37416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final View f37417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f37418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final p f37419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final WindowManager f37420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final WindowManager.LayoutParams f37421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private v f37422s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f37423t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final e5 f37424u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final e5 f37425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.t f37426w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final d9 f37427x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f37428y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final Rect f37429z;

    @qd.l
    private static final c H = new c();

    @qd.l
    private static final Function1<PopupLayout, Unit> L = b.f37430b;

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/window/PopupLayout$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "popupLayout", "", "d", "(Landroidx/compose/ui/window/PopupLayout;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<PopupLayout, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f37430b = new b(1);

        b() {
            super(1);
        }

        public final void d(PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.m0();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupLayout popupLayout) {
            d(popupLayout);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/window/PopupLayout$c;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/window/PopupLayout;", "", "onCommitAffectingPopupPosition", "Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f37432c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10) {
            super(2);
            this.f37432c = i10;
        }

        public final void d(h0 h0Var, int i10) {
            PopupLayout.this.f(h0Var, n6.a(this.f37432c | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37433a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37433a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout$canCalculatePosition$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1140:1\n1#2:1141\n*E\n"})
    static final class f extends Lambda implements Function0<Boolean> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            j0 j0VarR = PopupLayout.this.R();
            if (j0VarR == null || !j0VarR.z()) {
                j0VarR = null;
            }
            return Boolean.valueOf((j0VarR == null || PopupLayout.this.T() == null) ? false : true);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "", "command", "e", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        g() {
            super(1);
        }

        public static void d(Function0 function0) {
            function0.invoke();
        }

        private static final void h(Function0 function0) {
            function0.invoke();
        }

        public final void e(final Function0<Unit> function0) {
            Handler handler = PopupLayout.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = PopupLayout.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            e(function0);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f37436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PopupLayout f37437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.t f37438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f37439e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f37440f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Ref.LongRef longRef, PopupLayout popupLayout, androidx.compose.ui.unit.t tVar, long j10, long j11) {
            super(0);
            this.f37436b = longRef;
            this.f37437c = popupLayout;
            this.f37438d = tVar;
            this.f37439e = j10;
            this.f37440f = j11;
        }

        public final void d() {
            this.f37436b.f108335a = this.f37437c.U().a(this.f37438d, this.f37439e, this.f37437c.S(), this.f37440f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PopupLayout(Function0 function0, w wVar, String str, View view, androidx.compose.ui.unit.e eVar, v vVar, UUID uuid, boolean z10, p pVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        p tVar;
        if ((i10 & 256) != 0) {
            int i11 = Build.VERSION.SDK_INT;
            tVar = i11 >= 30 ? new t() : i11 >= 29 ? new q() : new u();
        } else {
            tVar = pVar;
        }
        this(function0, wVar, str, view, eVar, vVar, uuid, z10, tVar);
    }

    private final WindowManager.LayoutParams K() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = androidx.compose.ui.window.c.k(this.f37415l, androidx.compose.ui.window.c.n(this.f37417n));
        layoutParams.type = this.f37415l.k();
        IBinder iBinderJ = this.f37415l.j();
        if (iBinderJ == null) {
            iBinderJ = this.f37417n.getApplicationWindowToken();
        }
        layoutParams.token = iBinderJ;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.f37417n.getContext().getResources().getString(i0.c.f33541e));
        return layoutParams;
    }

    private final Function2<h0, Integer, Unit> N() {
        return (Function2) this.E.getValue();
    }

    private final androidx.compose.ui.unit.t O() {
        Rect rect = this.f37429z;
        if (this.f37415l.a()) {
            this.f37419p.d(this.f37417n, rect);
        } else {
            this.f37419p.c(this.f37417n, rect);
        }
        return androidx.compose.ui.window.c.q(rect);
    }

    @m1
    public static /* synthetic */ void Q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 R() {
        return (j0) this.f37425v.getValue();
    }

    private final void W() {
        if (!this.f37415l.b() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.D == null) {
            this.D = new androidx.compose.ui.window.g(this.f37414k);
        }
        androidx.compose.ui.window.h.d(this, this.D);
    }

    private final void X() {
        if (Build.VERSION.SDK_INT >= 33) {
            androidx.compose.ui.window.h.e(this, this.D);
        }
        this.D = null;
    }

    private final void a0(Function2<? super h0, ? super Integer, Unit> function2) {
        this.E.setValue(function2);
    }

    private final void b0(j0 j0Var) {
        this.f37425v.setValue(j0Var);
    }

    private final void h0(androidx.compose.ui.unit.x xVar) {
        int i10 = e.f37433a[xVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i11);
    }

    private final void l0(w wVar) {
        if (Intrinsics.g(this.f37415l, wVar)) {
            return;
        }
        if (wVar.i() && !this.f37415l.i()) {
            WindowManager.LayoutParams layoutParams = this.f37421r;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.f37415l = wVar;
        this.f37421r.flags = androidx.compose.ui.window.c.k(wVar, androidx.compose.ui.window.c.n(this.f37417n));
        this.f37419p.a(this.f37420q, this, this.f37421r);
    }

    public final void L() {
        q2.b(this, null);
        this.f37420q.removeViewImmediate(this);
    }

    public final boolean M() {
        return ((Boolean) this.f37427x.getValue()).booleanValue();
    }

    @qd.l
    public final WindowManager.LayoutParams P() {
        return this.f37421r;
    }

    @qd.l
    public final androidx.compose.ui.unit.x S() {
        return this.f37423t;
    }

    @qd.m
    public final androidx.compose.ui.unit.v T() {
        return (androidx.compose.ui.unit.v) this.f37424u.getValue();
    }

    @qd.l
    public final v U() {
        return this.f37422s;
    }

    @qd.l
    public final String V() {
        return this.f37416m;
    }

    public final void Y() {
        if (isAttachedToWindow()) {
            int[] iArr = this.G;
            int i10 = iArr[0];
            int i11 = iArr[1];
            this.f37417n.getLocationOnScreen(iArr);
            int[] iArr2 = this.G;
            if (i10 == iArr2[0] && i11 == iArr2[1]) {
                return;
            }
            j0();
        }
    }

    public final void Z(@qd.l m0 m0Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        D(m0Var);
        a0(function2);
        this.F = true;
    }

    @Override // androidx.compose.ui.platform.o5
    @qd.l
    public AbstractComposeView c() {
        return this;
    }

    public final void c0(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f37423t = xVar;
    }

    public final void d0(@qd.m androidx.compose.ui.unit.v vVar) {
        this.f37424u.setValue(vVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@qd.l KeyEvent keyEvent) {
        if (!this.f37415l.b()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                Function0<Unit> function0 = this.f37414k;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e0(@qd.l v vVar) {
        this.f37422s = vVar;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @k0(endOffset = 32176, key = -857613600, startOffset = 32137)
    @androidx.compose.runtime.q
    @n0
    public void f(@qd.m h0 h0Var, int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(-857613600);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-857613600, i11, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:715)");
            }
            if (s0.a(0, N(), h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new d(i10));
        }
    }

    public final void f0(@qd.l String str) {
        this.f37416m = str;
    }

    public final void g0() {
        this.f37420q.addView(this, this.f37421r);
    }

    public final void i0(@qd.m Function0<Unit> function0, @qd.l w wVar, @qd.l String str, @qd.l androidx.compose.ui.unit.x xVar) {
        this.f37414k = function0;
        this.f37416m = str;
        l0(wVar);
        h0(xVar);
    }

    @m1
    public final void j0() {
        j0 j0VarR = R();
        if (j0VarR != null) {
            if (!j0VarR.z()) {
                j0VarR = null;
            }
            if (j0VarR == null) {
                return;
            }
            long jB = j0VarR.b();
            long j10 = this.f37418o ? androidx.compose.ui.layout.k0.j(j0VarR) : androidx.compose.ui.layout.k0.i(j0VarR);
            androidx.compose.ui.unit.t tVarB = androidx.compose.ui.unit.u.b((((long) Math.round(Float.intBitsToFloat((int) (j10 >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L))))), jB);
            if (tVarB.equals(this.f37426w)) {
                return;
            }
            this.f37426w = tVarB;
            m0();
        }
    }

    public final void k0(@qd.l j0 j0Var) {
        b0(j0Var);
        j0();
    }

    public final void m0() {
        androidx.compose.ui.unit.v vVarT;
        androidx.compose.ui.unit.t tVar = this.f37426w;
        if (tVar == null || (vVarT = T()) == null) {
            return;
        }
        long jQ = vVarT.q();
        androidx.compose.ui.unit.t tVarO = O();
        long jR = (((long) tVarO.r()) & 4294967295L) | (((long) tVarO.G()) << 32);
        Ref.LongRef longRef = new Ref.LongRef();
        androidx.compose.ui.unit.r.f37255b.getClass();
        longRef.f108335a = androidx.compose.ui.unit.r.b();
        this.C.m(this, L, new h(longRef, this, tVar, jR, jQ));
        WindowManager.LayoutParams layoutParams = this.f37421r;
        long j10 = longRef.f108335a;
        layoutParams.x = (int) (j10 >> 32);
        layoutParams.y = (int) (j10 & 4294967295L);
        if (this.f37415l.d()) {
            this.f37419p.b(this, (int) (jR >> 32), (int) (jR & 4294967295L));
        }
        this.f37419p.a(this.f37420q, this, this.f37421r);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.C.t();
        W();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C.u();
        this.C.f();
        X();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@qd.m MotionEvent motionEvent) {
        if (!this.f37415l.c()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            Function0<Unit> function0 = this.f37414k;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        Function0<Unit> function02 = this.f37414k;
        if (function02 != null) {
            function02.invoke();
        }
        return true;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean s() {
        return this.F;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void v(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt;
        super.v(z10, i10, i11, i12, i13);
        if (this.f37415l.i() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.f37421r.width = childAt.getMeasuredWidth();
        this.f37421r.height = childAt.getMeasuredHeight();
        this.f37419p.a(this.f37420q, this, this.f37421r);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void w(int i10, int i11) {
        if (this.f37415l.i()) {
            super.w(i10, i11);
        } else {
            androidx.compose.ui.unit.t tVarO = O();
            super.w(View.MeasureSpec.makeMeasureSpec(tVarO.G(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(tVarO.r(), Integer.MIN_VALUE));
        }
    }

    public PopupLayout(@qd.m Function0<Unit> function0, @qd.l w wVar, @qd.l String str, @qd.l View view, @qd.l androidx.compose.ui.unit.e eVar, @qd.l v vVar, @qd.l UUID uuid, boolean z10, @qd.l p pVar) {
        super(view.getContext(), null, 0, 6, null);
        this.f37414k = function0;
        this.f37415l = wVar;
        this.f37416m = str;
        this.f37417n = view;
        this.f37418o = z10;
        this.f37419p = pVar;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f37420q = (WindowManager) systemService;
        this.f37421r = K();
        this.f37422s = vVar;
        this.f37423t = androidx.compose.ui.unit.x.Ltr;
        this.f37424u = t8.l(null, null, 2, null);
        this.f37425v = t8.l(null, null, 2, null);
        this.f37427x = t8.e(new f());
        float f10 = 8;
        this.f37428y = f10;
        this.f37429z = new Rect();
        this.A = new int[2];
        this.B = new int[2];
        this.C = new q0(new g());
        setId(R.id.content);
        q2.b(this, q2.a(view));
        s2.b(this, s2.a(view));
        androidx.savedstate.r.b(this, androidx.savedstate.r.a(view));
        setTag(i0.b.J, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(eVar.va(f10));
        setOutlineProvider(new a());
        this.E = t8.l(j.f37525a.a(), null, 2, null);
        this.G = new int[2];
    }
}