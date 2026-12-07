package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.layer.b;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.v;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayerV23.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 #2\u00020\u0001:\u0002\u0099\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00112\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b(\u0010)J@\u00104\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001100¢\u0006\u0002\b2H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00112\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010\u0018J\u000f\u0010>\u001a\u00020\u0011H\u0000¢\u0006\u0004\b>\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010@R\u0018\u0010K\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010'\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010@R*\u0010\u0010\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\u0013R*\u0010Z\u001a\u00020X2\u0006\u0010R\u001a\u00020X8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bL\u0010V\"\u0004\bH\u0010\u0013R.\u0010`\u001a\u0004\u0018\u00010[2\b\u0010R\u001a\u0004\u0018\u00010[8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\bI\u0010^\"\u0004\bS\u0010_R*\u0010h\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010PR*\u0010n\u001a\u00020j2\u0006\u0010R\u001a\u00020j8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bk\u0010@\u001a\u0004\b@\u0010B\"\u0004\bl\u0010mR*\u0010r\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bo\u0010c\u001a\u0004\bp\u0010e\"\u0004\bq\u0010gR*\u0010u\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010c\u001a\u0004\bT\u0010e\"\u0004\bt\u0010gR*\u0010x\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010c\u001a\u0004\bw\u0010e\"\u0004\bc\u0010gR*\u0010{\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010c\u001a\u0004\bz\u0010e\"\u0004\bb\u0010gR*\u0010~\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010c\u001a\u0004\b|\u0010e\"\u0004\b}\u0010gR-\u0010\u0082\u0001\u001a\u00020\u007f2\u0006\u0010R\u001a\u00020\u007f8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\bw\u0010@\u001a\u0005\b\u0080\u0001\u0010B\"\u0005\b\u0081\u0001\u0010mR-\u0010\u0085\u0001\u001a\u00020\u007f2\u0006\u0010R\u001a\u00020\u007f8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b8\u0010@\u001a\u0005\b\u0083\u0001\u0010B\"\u0005\b\u0084\u0001\u0010mR,\u0010\u0087\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\b\u001f\u0010c\u001a\u0005\b\u0086\u0001\u0010e\"\u0004\bs\u0010gR+\u0010\u0088\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010c\u001a\u0004\b\u001f\u0010e\"\u0004\bv\u0010gR+\u0010\u0089\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010c\u001a\u0004\b \u0010e\"\u0004\by\u0010gR+\u0010\u008a\u0001\u001a\u00020a2\u0006\u0010R\u001a\u00020a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bq\u0010c\u001a\u0004\bk\u0010e\"\u0004\bo\u0010gR.\u0010\u008e\u0001\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u00148\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010P\u001a\u0004\bD\u0010\u0016\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010PR\u0017\u0010\u0090\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010PR+\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0092\u0001\u001a\u0005\b\\\u0010\u0093\u0001\"\u0006\b\u008b\u0001\u0010\u0094\u0001R%\u0010\u0097\u0001\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\bc\u0010P\u001a\u0004\bO\u0010\u0016\"\u0006\b\u0096\u0001\u0010\u008d\u0001R\u001b\u0010\u0098\u0001\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\bU\u0010@\u001a\u0004\bF\u0010BR\u0016\u0010\u009a\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u0016¨\u0006\u009b\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/f;", "Landroidx/compose/ui/graphics/layer/d;", "Landroid/view/View;", "ownerView", "", "ownerId", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "<init>", "(Landroid/view/View;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V", "Landroid/graphics/Paint;", "V", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/layer/b;", "compositingStrategy", "", "S", "(I)V", "", "W", "()Z", "X", "()V", "R", "Landroid/view/RenderNode;", "renderNode", "Y", "(Landroid/view/RenderNode;)V", "", "x", "y", "Landroidx/compose/ui/unit/v;", "size", "H", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "o", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/c;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "block", "z", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "w", "(Landroidx/compose/ui/graphics/z1;)V", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "c", "T", "b", "J", "L", "()J", "Landroidx/compose/ui/graphics/a2;", "d", "Landroidx/compose/ui/graphics/drawscope/a;", "e", "Landroid/view/RenderNode;", "f", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "value", "k", "I", "G", "()I", "O", "Landroidx/compose/ui/graphics/n1;", "l", "blendMode", "Landroidx/compose/ui/graphics/i2;", "m", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "", "n", "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Lo0/g;", "p", "M", "(J)V", "pivotOffset", "q", "C", "A", "scaleX", "r", "D", "scaleY", "s", "v", "translationX", "t", "u", "translationY", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "k0", "m0", "ambientShadowColor", "N", "o0", "spotShadowColor", "E", "rotationX", "rotationY", "rotationZ", "cameraDistance", "B", "Q", "(Z)V", "clip", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/x4;", "Landroidx/compose/ui/graphics/x4;", "()Landroidx/compose/ui/graphics/x4;", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "K", "isInvalidated", "layerId", "a", "hasDisplayList", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(23)
@SourceDebugExtension({"SMAP\nGraphicsLayerV23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,426:1\n1#2:427\n278#3:428\n54#4:429\n59#4:431\n54#4:439\n59#4:441\n54#4:443\n59#4:445\n54#4:447\n59#4:449\n85#5:430\n90#5:432\n60#5:434\n70#5:437\n85#5:440\n90#5:442\n85#5:444\n90#5:446\n85#5:448\n90#5:450\n65#6:433\n69#6:436\n23#7:435\n23#7:438\n45#8,3:451\n48#8,2:480\n305#9,26:454\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV23.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV23\n*L\n181#1:428\n183#1:429\n184#1:431\n295#1:439\n295#1:441\n298#1:443\n299#1:445\n325#1:447\n326#1:449\n183#1:430\n184#1:432\n187#1:434\n188#1:437\n295#1:440\n295#1:442\n298#1:444\n299#1:446\n325#1:448\n326#1:450\n187#1:433\n188#1:436\n187#1:435\n188#1:438\n329#1:451,3\n329#1:480,2\n330#1:454,26\n*E\n"})
public final class f implements d {
    public static final int I = 8;
    private static boolean J;
    private float A;
    private boolean B;
    private boolean C;
    private boolean D;

    @qd.m
    private x4 E;
    private boolean F;
    private final long G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a2 f32661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f32662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final RenderNode f32663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Paint f32665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Matrix f32666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f32668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f32670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private i2 f32671m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f32672n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f32674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f32675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f32676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f32677s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f32678t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f32679u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f32680v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f32681w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f32682x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f32683y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f32684z;

    @qd.l
    public static final a H = new a();

    @qd.l
    private static final AtomicBoolean K = new AtomicBoolean(true);

    /* JADX INFO: compiled from: GraphicsLayerV23.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/layer/f$a;", "", "<init>", "()V", "", "testFailCreateRenderNode", "Z", "a", "()Z", "b", "(Z)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "needToValidateAccess", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final boolean a() {
            return f.J;
        }

        public final void b(boolean z10) {
            f.J = z10;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f(@qd.l View view, long j10, @qd.l a2 a2Var, @qd.l androidx.compose.ui.graphics.drawscope.a aVar) {
        this.f32660b = j10;
        this.f32661c = a2Var;
        this.f32662d = aVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.f32663e = renderNodeCreate;
        v.a aVar2 = androidx.compose.ui.unit.v.f37266b;
        aVar2.getClass();
        this.f32664f = androidx.compose.ui.unit.v.f37267c;
        aVar2.getClass();
        this.f32668j = androidx.compose.ui.unit.v.f37267c;
        if (K.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            Y(renderNodeCreate);
            T();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (J) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        b.a aVar3 = b.f32593b;
        aVar3.getClass();
        S(b.a());
        aVar3.getClass();
        this.f32669k = b.a();
        n1.f32781b.getClass();
        this.f32670l = n1.f32785f;
        this.f32672n = 1.0f;
        o0.g.f114490b.getClass();
        this.f32674p = o0.g.f114493e;
        this.f32675q = 1.0f;
        this.f32676r = 1.0f;
        h2.a aVar4 = h2.f32494b;
        aVar4.getClass();
        this.f32680v = h2.a();
        aVar4.getClass();
        this.f32681w = h2.a();
        this.A = 8.0f;
        this.F = true;
    }

    private final void R() {
        boolean z10 = this.B;
        boolean z11 = false;
        boolean z12 = z10 && !this.f32667i;
        if (z10 && this.f32667i) {
            z11 = true;
        }
        if (z12 != this.C) {
            this.C = z12;
            this.f32663e.setClipToBounds(z12);
        }
        if (z11 != this.D) {
            this.D = z11;
            this.f32663e.setClipToOutline(z11);
        }
    }

    private final void S(int i10) {
        RenderNode renderNode = this.f32663e;
        b.a aVar = b.f32593b;
        aVar.getClass();
        if (i10 == b.c()) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f32665g);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        aVar.getClass();
        if (i10 == b.b()) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f32665g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f32665g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint V() {
        Paint paint = this.f32665g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f32665g = paint2;
        return paint2;
    }

    private final boolean W() {
        int i10 = this.f32669k;
        b.f32593b.getClass();
        if (i10 == b.c()) {
            return true;
        }
        int i11 = this.f32670l;
        n1.f32781b.getClass();
        return (i11 == n1.f32785f && this.f32671m == null) ? false : true;
    }

    private final void X() {
        if (!W()) {
            S(this.f32669k);
        } else {
            b.f32593b.getClass();
            S(b.c());
        }
    }

    private final void Y(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            s0 s0Var = s0.f32733a;
            s0Var.c(renderNode, s0Var.a(renderNode));
            s0Var.d(renderNode, s0Var.b(renderNode));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void A(float f10) {
        this.f32675q = f10;
        this.f32663e.setScaleX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void B(@qd.m x4 x4Var) {
        this.E = x4Var;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float C() {
        return this.f32675q;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void D(float f10) {
        this.f32676r = f10;
        this.f32663e.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float E() {
        return this.f32682x;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void F(float f10) {
        this.f32677s = f10;
        this.f32663e.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int G() {
        return this.f32669k;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void H(int i10, int i11, long j10) {
        int i12 = (int) (j10 >> 32);
        int i13 = (int) (4294967295L & j10);
        this.f32663e.setLeftTopRightBottom(i10, i11, i10 + i12, i11 + i13);
        if (androidx.compose.ui.unit.v.h(this.f32664f, j10)) {
            return;
        }
        if (this.f32673o) {
            this.f32663e.setPivotX(i12 / 2.0f);
            this.f32663e.setPivotY(i13 / 2.0f);
        }
        this.f32664f = j10;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float I() {
        return this.f32676r;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long J() {
        return this.f32674p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void K(boolean z10) {
        this.F = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long L() {
        return this.f32660b;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void M(long j10) {
        this.f32674p = j10;
        if ((9223372034707292159L & j10) == o0.d.f114479d) {
            this.f32673o = true;
            this.f32663e.setPivotX(((int) (this.f32664f >> 32)) / 2.0f);
            this.f32663e.setPivotY(((int) (4294967295L & this.f32664f)) / 2.0f);
        } else {
            this.f32673o = false;
            this.f32663e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f32663e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long N() {
        return this.f32681w;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void O(int i10) {
        this.f32669k = i10;
        X();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void Q(boolean z10) {
        this.B = z10;
        R();
    }

    public final void T() {
        r0.f32732a.a(this.f32663e);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void U(float f10) {
        this.f32679u = f10;
        this.f32663e.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean a() {
        return this.f32663e.isValid();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void c() {
        T();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean d() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long e() {
        return this.G;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void f(int i10) {
        if (this.f32670l == i10) {
            return;
        }
        this.f32670l = i10;
        V().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.f0.d(i10)));
        X();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float f0() {
        return this.f32679u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public i2 g() {
        return this.f32671m;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float getAlpha() {
        return this.f32672n;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int h() {
        return this.f32670l;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean i() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.l
    public Matrix j() {
        Matrix matrix = this.f32666h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f32666h = matrix;
        }
        this.f32663e.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void k(@qd.m i2 i2Var) {
        this.f32671m = i2Var;
        if (i2Var == null) {
            X();
            return;
        }
        b.f32593b.getClass();
        S(b.c());
        RenderNode renderNode = this.f32663e;
        Paint paintV = V();
        paintV.setColorFilter(i2Var.a());
        renderNode.setLayerPaint(paintV);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long k0() {
        return this.f32680v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public x4 m() {
        return this.E;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void m0(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f32680v = j10;
            s0.f32733a.c(this.f32663e, j2.t(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void n(float f10) {
        this.f32678t = f10;
        this.f32663e.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o(@qd.m Outline outline, long j10) {
        this.f32668j = j10;
        this.f32663e.setOutline(outline);
        this.f32667i = outline != null;
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o0(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f32681w = j10;
            s0.f32733a.d(this.f32663e, j2.t(j10));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float p() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void q(float f10) {
        this.A = f10;
        this.f32663e.setCameraDistance(-f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void r(float f10) {
        this.f32682x = f10;
        this.f32663e.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void s(float f10) {
        this.f32683y = f10;
        this.f32663e.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void setAlpha(float f10) {
        this.f32672n = f10;
        this.f32663e.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void t(float f10) {
        this.f32684z = f10;
        this.f32663e.setRotation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float u() {
        return this.f32678t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float v() {
        return this.f32677s;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void w(@qd.l z1 z1Var) {
        DisplayListCanvas displayListCanvasE = androidx.compose.ui.graphics.h0.e(z1Var);
        Intrinsics.n(displayListCanvasE, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasE.drawRenderNode(this.f32663e);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float x() {
        return this.f32683y;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float y() {
        return this.f32684z;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void z(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l c cVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        Canvas canvasStart = this.f32663e.start(Math.max((int) (this.f32664f >> 32), (int) (this.f32668j >> 32)), Math.max((int) (this.f32664f & 4294967295L), (int) (this.f32668j & 4294967295L)));
        try {
            a2 a2Var = this.f32661c;
            Canvas canvasT = a2Var.b().T();
            a2Var.b().V(canvasStart);
            androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
            androidx.compose.ui.graphics.drawscope.a aVar = this.f32662d;
            long jH = androidx.compose.ui.unit.w.h(this.f32664f);
            androidx.compose.ui.unit.e eVarA = aVar.j5().a();
            androidx.compose.ui.unit.x layoutDirection = aVar.j5().getLayoutDirection();
            z1 z1VarG = aVar.j5().g();
            long jE = aVar.j5().e();
            c cVarI = aVar.j5().i();
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = aVar.j5();
            dVarJ5.f(eVar);
            dVarJ5.d(xVar);
            dVarJ5.l(g0VarB);
            dVarJ5.h(jH);
            dVarJ5.k(cVar);
            g0VarB.I();
            try {
                function1.invoke(aVar);
                g0VarB.x();
                androidx.compose.ui.graphics.drawscope.d dVarJ52 = aVar.j5();
                dVarJ52.f(eVarA);
                dVarJ52.d(layoutDirection);
                dVarJ52.l(z1VarG);
                dVarJ52.h(jE);
                dVarJ52.k(cVarI);
                a2Var.b().V(canvasT);
                this.f32663e.end(canvasStart);
                this.F = false;
            } catch (Throwable th) {
                g0VarB.x();
                androidx.compose.ui.graphics.drawscope.d dVarJ53 = aVar.j5();
                dVarJ53.f(eVarA);
                dVarJ53.d(layoutDirection);
                dVarJ53.l(z1VarG);
                dVarJ53.h(jE);
                dVarJ53.k(cVarI);
                throw th;
            }
        } catch (Throwable th2) {
            this.f32663e.end(canvasStart);
            throw th2;
        }
    }

    public /* synthetic */ f(View view, long j10, a2 a2Var, androidx.compose.ui.graphics.drawscope.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, j10, (i10 & 4) != 0 ? new a2() : a2Var, (i10 & 8) != 0 ? new androidx.compose.ui.graphics.drawscope.a() : aVar);
    }
}