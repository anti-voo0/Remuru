package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.foundation.s6;
import androidx.compose.foundation.t6;
import androidx.compose.foundation.u6;
import androidx.compose.foundation.v6;
import androidx.compose.foundation.w6;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.layer.b;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayerV29.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010$\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010%J@\u00100\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\n0,¢\u0006\u0002\b.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u001e\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR*\u0010U\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010[\u001a\u00020V2\u0006\u0010O\u001a\u00020V8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bH\u0010Y\"\u0004\bD\u0010ZR.\u0010a\u001a\u0004\u0018\u00010\\2\b\u0010O\u001a\u0004\u0018\u00010\\8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\bE\u0010_\"\u0004\bW\u0010`R*\u0010f\u001a\u00020b2\u0006\u0010O\u001a\u00020b8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010:\u001a\u0004\b:\u0010<\"\u0004\bd\u0010eR*\u0010j\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010P\u001a\u0004\bh\u0010R\"\u0004\bi\u0010TR*\u0010l\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010P\u001a\u0004\bX\u0010R\"\u0004\bk\u0010TR*\u0010o\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bm\u0010P\u001a\u0004\bn\u0010R\"\u0004\bP\u0010TR*\u0010r\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bp\u0010P\u001a\u0004\bq\u0010R\"\u0004\bg\u0010TR*\u0010v\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bs\u0010P\u001a\u0004\bt\u0010R\"\u0004\bu\u0010TR*\u0010{\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bx\u0010:\u001a\u0004\by\u0010<\"\u0004\bz\u0010eR*\u0010\u007f\u001a\u00020w2\u0006\u0010O\u001a\u00020w8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b|\u0010:\u001a\u0004\b}\u0010<\"\u0004\b~\u0010eR,\u0010\u0081\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\bq\u0010P\u001a\u0005\b\u0080\u0001\u0010R\"\u0004\bs\u0010TR+\u0010\u0082\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010P\u001a\u0004\b\u001b\u0010R\"\u0004\bx\u0010TR+\u0010\u0083\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010P\u001a\u0004\b\u001c\u0010R\"\u0004\b|\u0010TR+\u0010\u0084\u0001\u001a\u00020N2\u0006\u0010O\u001a\u00020N8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010P\u001a\u0004\bm\u0010R\"\u0004\bp\u0010TR-\u0010\u0087\u0001\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u001c\u0010L\u001a\u0004\b>\u0010\u0018\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0088\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010LR\u0017\u0010\u0089\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010LR6\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010O\u001a\u0005\u0018\u00010\u008a\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0005\bc\u0010\u008d\u0001\"\u0006\b\u008b\u0001\u0010\u008e\u0001R,\u0010\u000f\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000e8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\bh\u0010X\u001a\u0005\b\u0090\u0001\u0010Y\"\u0005\b\u0091\u0001\u0010ZR%\u0010\u0093\u0001\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\bk\u0010L\u001a\u0004\bK\u0010\u0018\"\u0006\b\u0092\u0001\u0010\u0086\u0001R\u0016\u0010\u0095\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0018R\u0015\u0010\u0096\u0001\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010<¨\u0006\u0097\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/e0;", "Landroidx/compose/ui/graphics/layer/d;", "", "ownerId", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "<init>", "(JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V", "", "b", "()V", "Landroid/graphics/RenderNode;", "Landroidx/compose/ui/graphics/layer/b;", "compositingStrategy", "P", "(Landroid/graphics/RenderNode;I)V", "V", "Landroid/graphics/Paint;", "R", "()Landroid/graphics/Paint;", "", "S", "()Z", "T", "", "x", "y", "Landroidx/compose/ui/unit/v;", "size", "H", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "o", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/c;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "block", "z", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "w", "(Landroidx/compose/ui/graphics/z1;)V", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "c", "J", "L", "()J", "Landroidx/compose/ui/graphics/a2;", "d", "Landroidx/compose/ui/graphics/drawscope/a;", "e", "Landroid/graphics/RenderNode;", "renderNode", "Lo0/n;", "f", "g", "Landroid/graphics/Paint;", "layerPaint", "h", "Landroid/graphics/Matrix;", "matrix", "i", "Z", "outlineIsProvided", "", "value", "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "Landroidx/compose/ui/graphics/n1;", "k", "I", "()I", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/i2;", "l", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "Lo0/g;", "m", "M", "(J)V", "pivotOffset", "n", "C", "A", "scaleX", "D", "scaleY", "p", "v", "translationX", "q", "u", "translationY", "r", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "s", "k0", "m0", "ambientShadowColor", "t", "N", "o0", "spotShadowColor", "E", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Q", "(Z)V", "clip", "clipToBounds", "clipToOutline", "Landroidx/compose/ui/graphics/x4;", "B", "Landroidx/compose/ui/graphics/x4;", "()Landroidx/compose/ui/graphics/x4;", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "G", "O", "K", "isInvalidated", "a", "hasDisplayList", "layerId", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(29)
@SourceDebugExtension({"SMAP\nGraphicsLayerV29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,298:1\n1#2:299\n278#3:300\n65#4:301\n69#4:304\n60#5:302\n70#5:305\n85#5:308\n90#5:310\n23#6:303\n23#6:306\n54#7:307\n59#7:309\n45#8,5:311\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerV29.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayerV29\n*L\n86#1:300\n89#1:301\n90#1:304\n89#1:302\n90#1:305\n222#1:308\n222#1:310\n89#1:303\n90#1:306\n222#1:307\n222#1:309\n243#1:311,5\n*E\n"})
public final class e0 implements d {
    public static final int E = 8;
    private boolean A;

    @qd.m
    private x4 B;
    private int C;
    private boolean D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a2 f32636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f32637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final RenderNode f32638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Paint f32640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Matrix f32641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f32643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private i2 f32645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f32646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f32647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f32648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f32649p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f32650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f32651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32652s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f32653t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f32654u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f32655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f32656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f32657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f32658y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f32659z;

    public e0(long j10, @qd.l a2 a2Var, @qd.l androidx.compose.ui.graphics.drawscope.a aVar) {
        this.f32635b = j10;
        this.f32636c = a2Var;
        this.f32637d = aVar;
        RenderNode renderNodeA = w6.a("graphicsLayer");
        this.f32638e = renderNodeA;
        o0.n.f114514b.getClass();
        this.f32639f = o0.n.f114515c;
        d0.a(renderNodeA, false);
        b.a aVar2 = b.f32593b;
        aVar2.getClass();
        P(renderNodeA, b.a());
        this.f32643j = 1.0f;
        n1.f32781b.getClass();
        this.f32644k = n1.f32785f;
        o0.g.f114490b.getClass();
        this.f32646m = o0.g.f114493e;
        this.f32647n = 1.0f;
        this.f32648o = 1.0f;
        h2.a aVar3 = h2.f32494b;
        aVar3.getClass();
        this.f32652s = h2.a();
        aVar3.getClass();
        this.f32653t = h2.a();
        this.f32657x = 8.0f;
        aVar2.getClass();
        this.C = b.a();
        this.D = true;
    }

    private final void P(RenderNode renderNode, int i10) {
        b.a aVar = b.f32593b;
        aVar.getClass();
        if (i10 == b.c()) {
            renderNode.setUseCompositingLayer(true, this.f32640g);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        aVar.getClass();
        if (i10 == b.b()) {
            renderNode.setUseCompositingLayer(false, this.f32640g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f32640g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint R() {
        Paint paint = this.f32640g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f32640g = paint2;
        return paint2;
    }

    private final boolean S() {
        int i10 = this.C;
        b.f32593b.getClass();
        return i10 == b.c() || T() || this.B != null;
    }

    private final boolean T() {
        int i10 = this.f32644k;
        n1.f32781b.getClass();
        return (i10 == n1.f32785f && this.f32645l == null) ? false : true;
    }

    private final void V() {
        if (!S()) {
            P(this.f32638e, this.C);
            return;
        }
        RenderNode renderNode = this.f32638e;
        b.f32593b.getClass();
        P(renderNode, b.c());
    }

    private final void b() {
        boolean z10 = this.f32658y;
        boolean z11 = false;
        boolean z12 = z10 && !this.f32642i;
        if (z10 && this.f32642i) {
            z11 = true;
        }
        if (z12 != this.f32659z) {
            this.f32659z = z12;
            d0.a(this.f32638e, z12);
        }
        if (z11 != this.A) {
            this.A = z11;
            this.f32638e.setClipToOutline(z11);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void A(float f10) {
        this.f32647n = f10;
        this.f32638e.setScaleX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void B(@qd.m x4 x4Var) {
        this.B = x4Var;
        if (Build.VERSION.SDK_INT >= 31) {
            t0.f32734a.a(this.f32638e, x4Var);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float C() {
        return this.f32647n;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void D(float f10) {
        this.f32648o = f10;
        this.f32638e.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float E() {
        return this.f32654u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void F(float f10) {
        this.f32649p = f10;
        this.f32638e.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int G() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void H(int i10, int i11, long j10) {
        s6.a(this.f32638e, i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
        this.f32639f = androidx.compose.ui.unit.w.h(j10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float I() {
        return this.f32648o;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long J() {
        return this.f32646m;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void K(boolean z10) {
        this.D = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long L() {
        return this.f32635b;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void M(long j10) {
        this.f32646m = j10;
        if ((9223372034707292159L & j10) == o0.d.f114479d) {
            this.f32638e.resetPivot();
        } else {
            this.f32638e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f32638e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long N() {
        return this.f32653t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void O(int i10) {
        this.C = i10;
        V();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void Q(boolean z10) {
        this.f32658y = z10;
        b();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void U(float f10) {
        this.f32651r = f10;
        this.f32638e.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean a() {
        return this.f32638e.hasDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void c() {
        this.f32638e.discardDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean d() {
        return this.f32658y;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long e() {
        return this.f32638e.getUniqueId();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void f(int i10) {
        this.f32644k = i10;
        R().setBlendMode(androidx.compose.ui.graphics.f0.b(i10));
        V();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float f0() {
        return this.f32651r;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public i2 g() {
        return this.f32645l;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float getAlpha() {
        return this.f32643j;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int h() {
        return this.f32644k;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean i() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.l
    public Matrix j() {
        Matrix matrix = this.f32641h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f32641h = matrix;
        }
        this.f32638e.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void k(@qd.m i2 i2Var) {
        this.f32645l = i2Var;
        R().setColorFilter(i2Var != null ? i2Var.a() : null);
        V();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long k0() {
        return this.f32652s;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public x4 m() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void m0(long j10) {
        this.f32652s = j10;
        this.f32638e.setAmbientShadowColor(j2.t(j10));
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void n(float f10) {
        this.f32650q = f10;
        c0.a(this.f32638e, f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o(@qd.m Outline outline, long j10) {
        this.f32638e.setOutline(outline);
        this.f32642i = outline != null;
        b();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o0(long j10) {
        this.f32653t = j10;
        b0.a(this.f32638e, j2.t(j10));
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float p() {
        return this.f32657x;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void q(float f10) {
        this.f32657x = f10;
        this.f32638e.setCameraDistance(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void r(float f10) {
        this.f32654u = f10;
        this.f32638e.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void s(float f10) {
        this.f32655v = f10;
        this.f32638e.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void setAlpha(float f10) {
        this.f32643j = f10;
        this.f32638e.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void t(float f10) {
        this.f32656w = f10;
        a0.a(this.f32638e, f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float u() {
        return this.f32650q;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float v() {
        return this.f32649p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void w(@qd.l z1 z1Var) {
        v6.a(androidx.compose.ui.graphics.h0.e(z1Var), this.f32638e);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float x() {
        return this.f32655v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float y() {
        return this.f32656w;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void z(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l c cVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        RecordingCanvas recordingCanvasA = t6.a(this.f32638e);
        try {
            a2 a2Var = this.f32636c;
            Canvas canvasT = a2Var.b().T();
            a2Var.b().V(recordingCanvasA);
            androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = this.f32637d.j5();
            dVarJ5.f(eVar);
            dVarJ5.d(xVar);
            dVarJ5.k(cVar);
            dVarJ5.h(this.f32639f);
            dVarJ5.l(g0VarB);
            function1.invoke(this.f32637d);
            a2Var.b().V(canvasT);
            u6.a(this.f32638e);
            this.D = false;
        } catch (Throwable th) {
            u6.a(this.f32638e);
            throw th;
        }
    }

    public /* synthetic */ e0(long j10, a2 a2Var, androidx.compose.ui.graphics.drawscope.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (i10 & 2) != 0 ? new a2() : a2Var, (i10 & 4) != 0 ? new androidx.compose.ui.graphics.drawscope.a() : aVar);
    }
}