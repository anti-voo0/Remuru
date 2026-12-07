package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.graphics.y2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002,DB_\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010)J!\u0010,\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\u0019J7\u00108\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u001f2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\u0006\u00106\u001a\u0002032\u0006\u00107\u001a\u000203H\u0014¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b:\u0010\u0019J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010\u0019J\u000f\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010\u0019J\u001f\u0010>\u001a\u00020\"2\u0006\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020\u001fH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020\u001fH\u0016¢\u0006\u0004\bB\u0010CJW\u0010D\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b7\u0010N\u001a\u0004\bO\u0010PRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010QR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010RR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R*\u0010b\u001a\u00020\u001f2\u0006\u0010^\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010X\u001a\u0004\b_\u0010!\"\u0004\b`\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010XR\u0014\u0010i\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010hR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00010j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010kR\"\u0010r\u001a\u00020m8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010n\u001a\u0004\bo\u0010p\"\u0004\b4\u0010qR\"\u0010t\u001a\u00020\u001f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010X\u001a\u0004\bs\u0010!\"\u0004\bW\u0010aR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010\u001aR\u0016\u0010w\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010XR\u001a\u0010z\u001a\u00020x8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\bT\u0010yR\u0016\u0010{\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u0016R\u0016\u0010~\u001a\u0004\u0018\u00010|8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u007fR\u0015\u0010\u0081\u0001\u001a\u00020x8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010yR'\u0010\u0084\u0001\u001a\u00020m2\u0006\u0010^\u001a\u00020m8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010p\"\u0005\b\u0083\u0001\u0010q¨\u0006\u0085\u0001"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Landroidx/compose/ui/node/y1;", "Landroidx/compose/ui/layout/t;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Landroidx/compose/ui/platform/DrawChildContainer;", "container", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/z1;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/c;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/a4;", "I", "()Landroidx/compose/ui/graphics/a4;", "M", "()V", "J", "Landroidx/compose/ui/graphics/e5;", "scope", "n", "(Landroidx/compose/ui/graphics/e5;)V", "", "hasOverlappingRendering", "()Z", "Lo0/g;", "position", "m", "(J)Z", "Landroidx/compose/ui/unit/v;", "size", "k", "(J)V", "Landroidx/compose/ui/unit/r;", "q", "d", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "invalidate", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "destroy", "forceLayout", "point", "inverse", "j", "(JZ)J", "Lo0/e;", "rect", "h", "(Lo0/e;Z)V", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/v3;", "matrix", "a", "([F)V", "p", "Landroidx/compose/ui/platform/AndroidComposeView;", "G", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroidx/compose/ui/platform/DrawChildContainer;", "E", "()Landroidx/compose/ui/platform/DrawChildContainer;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/b3;", "e", "Landroidx/compose/ui/platform/b3;", "outlineResolver", "f", "Z", "clipToBounds", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "clipBoundsCache", "value", "H", "L", "(Z)V", "isInvalidated", "i", "Landroidx/compose/ui/graphics/a4;", "layerPaint", "drawnWithZ", "Landroidx/compose/ui/graphics/a2;", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/platform/r2;", "Landroidx/compose/ui/platform/r2;", "matrixCache", "", "F", "o", "()F", "(F)V", "frameRate", "s", "isFrameRateFromParent", "Landroidx/compose/ui/graphics/s5;", "mTransformOrigin", "mHasOverlappingRendering", "", "()J", "layerId", "mutatedFields", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "manualClipPath", "()[F", "underlyingMatrix", "ownerViewId", "D", "K", "cameraDistancePx", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,532:1\n1#2:533\n65#3:534\n69#3:537\n60#4:535\n70#4:538\n85#4:541\n90#4:543\n23#5:536\n23#5:539\n54#6:540\n59#6:542\n45#7,5:544\n*S KotlinDebug\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer\n*L\n274#1:534\n275#1:537\n274#1:535\n275#1:538\n311#1:541\n312#1:543\n274#1:536\n275#1:539\n311#1:540\n312#1:542\n349#1:544,5\n*E\n"})
public final class ViewLayer extends View implements androidx.compose.ui.node.y1, androidx.compose.ui.layout.t {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f35084t = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private static Method f35087w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private static Field f35088x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f35089y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f35090z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final DrawChildContainer f35092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> f35093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f35094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b3 f35095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Rect f35097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f35098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.a4 f35099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.a2 f35101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final r2<View> f35102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f35103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f35106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f35107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f35108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final c f35083s = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final Function2<View, Matrix, Unit> f35085u = b.f35109b;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final ViewOutlineProvider f35086v = new a();

    /* JADX INFO: compiled from: ViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/platform/ViewLayer$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.n(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline outlineB = ((ViewLayer) view).f35095e.b();
            Intrinsics.m(outlineB);
            outline.set(outlineB);
        }
    }

    /* JADX INFO: compiled from: ViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/view/View;", "view", "Landroid/graphics/Matrix;", "matrix", "", "d", "(Landroid/view/View;Landroid/graphics/Matrix;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function2<View, Matrix, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35109b = new b(2);

        b() {
            super(2);
        }

        public final void d(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View view, Matrix matrix) {
            d(view, matrix);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ViewLayer.android.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013\"\u0004\b\u0016\u0010\u0017R&\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$c;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "e", "(Landroid/view/View;)V", "Landroid/view/ViewOutlineProvider;", "OutlineProvider", "Landroid/view/ViewOutlineProvider;", "b", "()Landroid/view/ViewOutlineProvider;", "", "value", "hasRetrievedMethod", "Z", "a", "()Z", "shouldUseDispatchDraw", "c", "d", "(Z)V", "Lkotlin/Function2;", "Landroid/graphics/Matrix;", "getMatrix", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/reflect/Method;", "updateDisplayListIfDirtyMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Field;", "recreateDisplayList", "Ljava/lang/reflect/Field;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public final boolean a() {
            return ViewLayer.f35089y;
        }

        @qd.l
        public final ViewOutlineProvider b() {
            return ViewLayer.f35086v;
        }

        public final boolean c() {
            return ViewLayer.f35090z;
        }

        public final void d(boolean z10) {
            ViewLayer.f35090z = z10;
        }

        @SuppressLint({"BanUncheckedReflection"})
        public final void e(@qd.l View view) {
            try {
                if (!ViewLayer.f35089y) {
                    ViewLayer.f35089y = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.f35087w = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                        ViewLayer.f35088x = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.f35087w = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.f35088x = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = ViewLayer.f35087w;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.f35088x;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.f35088x;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.f35087w;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                ViewLayer.f35090z = true;
            }
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$d;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.x0(29)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final d f35110a = new d();

        private d() {
        }

        @JvmStatic
        public static final long a(@qd.l View view) {
            return view.getUniqueDrawingId();
        }
    }

    public ViewLayer(@qd.l AndroidComposeView androidComposeView, @qd.l DrawChildContainer drawChildContainer, @qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        super(androidComposeView.getContext());
        this.f35091a = androidComposeView;
        this.f35092b = drawChildContainer;
        this.f35093c = function2;
        this.f35094d = function0;
        this.f35095e = new b3();
        this.f35101k = new androidx.compose.ui.graphics.a2();
        this.f35102l = new r2<>(f35085u);
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35105o = androidx.compose.ui.graphics.s5.f32903c;
        this.f35106p = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.f35107q = View.generateViewId();
    }

    private final androidx.compose.ui.graphics.d4 F() {
        if (!getClipToOutline() || this.f35095e.e()) {
            return null;
        }
        return this.f35095e.d();
    }

    private final androidx.compose.ui.graphics.a4 I() {
        androidx.compose.ui.graphics.a4 a4Var = this.f35099i;
        if (a4Var != null) {
            return a4Var;
        }
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        this.f35099i = t0Var;
        return t0Var;
    }

    private final void J() {
        Rect rect;
        if (this.f35096f) {
            Rect rect2 = this.f35097g;
            if (rect2 == null) {
                this.f35097g = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.m(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f35097g;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    private final void L(boolean z10) {
        if (z10 != this.f35098h) {
            this.f35098h = z10;
            this.f35091a.B2(this, z10);
        }
    }

    private final void M() {
        setOutlineProvider(this.f35095e.b() != null ? f35086v : null);
    }

    public final float D() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @qd.l
    public final DrawChildContainer E() {
        return this.f35092b;
    }

    @qd.l
    public final AndroidComposeView G() {
        return this.f35091a;
    }

    public final boolean H() {
        return this.f35098h;
    }

    public final void K(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.node.y1
    public void a(@qd.l float[] fArr) {
        androidx.compose.ui.graphics.v3.w(fArr, this.f35102l.b(this));
    }

    @Override // androidx.compose.ui.node.y1
    @qd.l
    public float[] b() {
        return this.f35102l.b(this);
    }

    @Override // androidx.compose.ui.node.y1
    public void c(@qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        this.f35092b.addView(this);
        this.f35102l.h();
        this.f35096f = false;
        this.f35100j = false;
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35105o = androidx.compose.ui.graphics.s5.f32903c;
        this.f35093c = function2;
        this.f35094d = function0;
        L(false);
    }

    @Override // androidx.compose.ui.node.y1
    public void d(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        boolean z10 = getElevation() > 0.0f;
        this.f35100j = z10;
        if (z10) {
            z1Var.A();
        }
        this.f35092b.a(z1Var, this, getDrawingTime());
        if (this.f35100j) {
            z1Var.p();
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void destroy() {
        L(false);
        this.f35091a.K2();
        this.f35093c = null;
        this.f35094d = null;
        this.f35091a.H2(this);
        this.f35092b.removeViewInLayout(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(@qd.l Canvas canvas) {
        boolean z10;
        androidx.compose.ui.graphics.a2 a2Var = this.f35101k;
        Canvas canvasT = a2Var.b().T();
        a2Var.b().V(canvas);
        androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
        if (F() == null && canvas.isHardwareAccelerated()) {
            z10 = false;
        } else {
            g0VarB.I();
            this.f35095e.a(g0VarB);
            z10 = true;
        }
        Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2 = this.f35093c;
        if (function2 != null) {
            function2.invoke(g0VarB, null);
        }
        if (z10) {
            g0VarB.x();
        }
        a2Var.b().V(canvasT);
        L(false);
    }

    @Override // androidx.compose.ui.layout.t
    public long e() {
        return this.f35107q;
    }

    @Override // androidx.compose.ui.node.y1
    public void f(boolean z10) {
        this.f35104n = z10;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // androidx.compose.ui.layout.t
    public long g() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f35091a.getUniqueDrawingId();
        }
        return -1L;
    }

    @Override // androidx.compose.ui.node.y1
    public void h(@qd.l o0.e eVar, boolean z10) {
        if (z10) {
            this.f35102l.f(this, eVar);
        } else {
            this.f35102l.d(this, eVar);
        }
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f35106p;
    }

    @Override // android.view.View, androidx.compose.ui.node.y1
    public void invalidate() {
        if (this.f35098h) {
            return;
        }
        L(true);
        super.invalidate();
        this.f35091a.invalidate();
    }

    @Override // androidx.compose.ui.node.y1
    public long j(long j10, boolean z10) {
        return z10 ? this.f35102l.g(this, j10) : this.f35102l.e(this, j10);
    }

    @Override // androidx.compose.ui.node.y1
    public void k(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (i10 == getWidth() && i11 == getHeight()) {
            return;
        }
        setPivotX(androidx.compose.ui.graphics.s5.k(this.f35105o) * i10);
        setPivotY(androidx.compose.ui.graphics.s5.l(this.f35105o) * i11);
        M();
        layout(getLeft(), getTop(), getLeft() + i10, getTop() + i11);
        J();
        this.f35102l.c();
    }

    @Override // androidx.compose.ui.node.y1
    public void l(float f10) {
        this.f35103m = f10;
    }

    @Override // androidx.compose.ui.node.y1
    public boolean m(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j10));
        if (this.f35096f) {
            return 0.0f <= fIntBitsToFloat && fIntBitsToFloat < ((float) getWidth()) && 0.0f <= fIntBitsToFloat2 && fIntBitsToFloat2 < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f35095e.f(j10);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.y1
    public void n(@qd.l androidx.compose.ui.graphics.e5 e5Var) {
        int iV;
        Function0<Unit> function0;
        int iW = e5Var.w() | this.f35108r;
        if ((iW & 4096) != 0) {
            long jB8 = e5Var.b8();
            this.f35105o = jB8;
            setPivotX(androidx.compose.ui.graphics.s5.k(jB8) * getWidth());
            setPivotY(androidx.compose.ui.graphics.s5.l(this.f35105o) * getHeight());
        }
        if ((iW & 1) != 0) {
            setScaleX(e5Var.C());
        }
        if ((iW & 2) != 0) {
            setScaleY(e5Var.I());
        }
        if ((iW & 4) != 0) {
            setAlpha(e5Var.getAlpha());
        }
        if ((iW & 8) != 0) {
            setTranslationX(e5Var.v());
        }
        if ((iW & 16) != 0) {
            setTranslationY(e5Var.u());
        }
        if ((iW & 32) != 0) {
            setElevation(e5Var.f0());
        }
        if ((iW & 1024) != 0) {
            setRotation(e5Var.y());
        }
        if ((iW & 256) != 0) {
            setRotationX(e5Var.E());
        }
        if ((iW & 512) != 0) {
            setRotationY(e5Var.x());
        }
        if ((iW & 2048) != 0) {
            K(e5Var.p());
        }
        boolean z10 = false;
        boolean z11 = F() != null;
        boolean z12 = e5Var.d() && e5Var.w4() != androidx.compose.ui.graphics.w4.a();
        if ((iW & 24576) != 0) {
            this.f35096f = e5Var.d() && e5Var.w4() == androidx.compose.ui.graphics.w4.a();
            J();
            setClipToOutline(z12);
        }
        boolean zH = this.f35095e.h(e5Var.z(), e5Var.getAlpha(), z12, e5Var.f0(), e5Var.e());
        if (this.f35095e.c()) {
            M();
        }
        boolean z13 = F() != null;
        if (z11 != z13 || (z13 && zH)) {
            invalidate();
        }
        if (!this.f35100j && getElevation() > 0.0f && (function0 = this.f35094d) != null) {
            function0.invoke();
        }
        if ((iW & androidx.compose.ui.graphics.b3.f32214u) != 0) {
            this.f35102l.c();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            if ((iW & 64) != 0) {
                m5 m5Var = m5.f35486a;
                int iT = androidx.compose.ui.graphics.j2.t(e5Var.k0());
                m5Var.getClass();
                setOutlineAmbientShadowColor(iT);
            }
            if ((iW & 128) != 0) {
                m5 m5Var2 = m5.f35486a;
                int iT2 = androidx.compose.ui.graphics.j2.t(e5Var.N());
                m5Var2.getClass();
                setOutlineSpotShadowColor(iT2);
            }
        }
        if (i10 >= 31 && (131072 & iW) != 0) {
            n5.f35515a.a(this, e5Var.m());
        }
        boolean z14 = ((262144 & iW) == 0 && (524288 & iW) == 0) ? false : true;
        if ((iW & 32768) != 0 || z14) {
            if (z14) {
                androidx.compose.ui.graphics.y2.f33479b.getClass();
                iV = androidx.compose.ui.graphics.y2.f33481d;
            } else {
                iV = e5Var.V();
            }
            y2.a aVar = androidx.compose.ui.graphics.y2.f33479b;
            aVar.getClass();
            Paint paintH = null;
            if (iV == androidx.compose.ui.graphics.y2.f33481d) {
                if (z14) {
                    androidx.compose.ui.graphics.a4 a4VarI = I();
                    a4VarI.k(e5Var.g());
                    a4VarI.f(e5Var.h());
                    paintH = androidx.compose.ui.graphics.u0.h(a4VarI);
                }
                setLayerType(2, paintH);
            } else {
                aVar.getClass();
                if (iV == androidx.compose.ui.graphics.y2.f33482e) {
                    setLayerType(0, null);
                    this.f35106p = z10;
                } else {
                    setLayerType(0, null);
                }
            }
            z10 = true;
            this.f35106p = z10;
        }
        this.f35108r = e5Var.w();
    }

    @Override // androidx.compose.ui.node.y1
    public float o() {
        return this.f35103m;
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // androidx.compose.ui.node.y1
    public void p(@qd.l float[] fArr) {
        float[] fArrA = this.f35102l.a(this);
        if (fArrA != null) {
            androidx.compose.ui.graphics.v3.w(fArr, fArrA);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void q(long j10) {
        int i10 = (int) (j10 >> 32);
        if (i10 != getLeft()) {
            offsetLeftAndRight(i10 - getLeft());
            this.f35102l.c();
        }
        int i11 = (int) (j10 & 4294967295L);
        if (i11 != getTop()) {
            offsetTopAndBottom(i11 - getTop());
            this.f35102l.c();
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void r() {
        if (!this.f35098h || f35090z) {
            return;
        }
        f35083s.e(this);
        L(false);
    }

    @Override // androidx.compose.ui.node.y1
    public boolean s() {
        return this.f35104n;
    }
}