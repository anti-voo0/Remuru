package androidx.compose.ui.graphics.layer;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.layer.b;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 ?2\u00020\u0001:\u0001<B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J'\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010&\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010'J@\u00102\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0017\u00101\u001a\u0013\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000e0.¢\u0006\u0002\b0H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u000e2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000eH\u0016¢\u0006\u0004\b;\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010M\u001a\n J*\u0004\u0018\u00010I0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u0004\u0018\u00010U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010YR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010BR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010>R\u0016\u0010a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0011R\"\u0010e\u001a\u00020\u00168\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0011\u001a\u0004\bV\u0010\u0018\"\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010\u0011R\u0016\u0010i\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010\u0011R\u001a\u0010k\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010>\u001a\u0004\bF\u0010@R*\u0010p\u001a\u00020l2\u0006\u0010m\u001a\u00020l8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010^\u001a\u0004\bR\u0010o\"\u0004\bK\u0010\u0010R.\u0010v\u001a\u0004\u0018\u00010q2\b\u0010m\u001a\u0004\u0018\u00010q8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bO\u0010t\"\u0004\b[\u0010uR*\u0010\r\u001a\u00020\f2\u0006\u0010m\u001a\u00020\f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bw\u0010^\u001a\u0004\bx\u0010o\"\u0004\by\u0010\u0010R+\u0010\u0080\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u0017\u0010\u0081\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R/\u0010\u0085\u0001\u001a\u00030\u0082\u00012\u0007\u0010m\u001a\u00030\u0082\u00018\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u001e\u0010>\u001a\u0004\b>\u0010@\"\u0006\b\u0083\u0001\u0010\u0084\u0001R-\u0010\u0088\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b2\u0010{\u001a\u0005\b\u0086\u0001\u0010}\"\u0005\b\u0087\u0001\u0010\u007fR-\u0010\u008a\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0005\b\u0087\u0001\u0010{\u001a\u0004\b^\u0010}\"\u0005\b\u0089\u0001\u0010\u007fR,\u0010\u008c\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0005\b\u008b\u0001\u0010{\u001a\u0004\bw\u0010}\"\u0004\b{\u0010\u007fR,\u0010\u008d\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0005\b\u0086\u0001\u0010{\u001a\u0004\br\u0010}\"\u0004\b`\u0010\u007fR.\u0010\u0090\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010{\u001a\u0005\b\u008e\u0001\u0010}\"\u0005\b\u008f\u0001\u0010\u007fR1\u0010\u0095\u0001\u001a\u00030\u0091\u00012\u0007\u0010m\u001a\u00030\u0091\u00018\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0005\b\u0092\u0001\u0010>\u001a\u0005\b\u0093\u0001\u0010@\"\u0006\b\u0094\u0001\u0010\u0084\u0001R0\u0010\u0098\u0001\u001a\u00030\u0091\u00012\u0007\u0010m\u001a\u00030\u0091\u00018\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0004\b{\u0010>\u001a\u0005\b\u0096\u0001\u0010@\"\u0006\b\u0097\u0001\u0010\u0084\u0001R,\u0010\u0099\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0013\n\u0004\bx\u0010{\u001a\u0005\b\u0092\u0001\u0010}\"\u0004\bh\u0010\u007fR+\u0010\u009a\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010{\u001a\u0004\b\u001d\u0010}\"\u0004\bj\u0010\u007fR+\u0010\u009b\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010{\u001a\u0004\b\u001e\u0010}\"\u0004\bn\u0010\u007fR5\u0010 \u0001\u001a\u0005\u0018\u00010\u009c\u00012\t\u0010m\u001a\u0005\u0018\u00010\u009c\u00018\u0016@VX\u0096\u000e¢\u0006\u0016\n\u0005\b>\u0010\u009d\u0001\u001a\u0005\b_\u0010\u009e\u0001\"\u0006\b\u008b\u0001\u0010\u009f\u0001R\u001b\u0010¡\u0001\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bc\u0010\u0011\u001a\u0004\b]\u0010\u0018R%\u0010¢\u0001\u001a\u00020z2\u0006\u0010m\u001a\u00020z8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u0010}\"\u0004\bf\u0010\u007fR&\u0010¤\u0001\u001a\u00020\u00162\u0006\u0010m\u001a\u00020\u00168V@VX\u0096\u000e¢\u0006\r\u001a\u0004\bA\u0010\u0018\"\u0005\b£\u0001\u0010d¨\u0006¥\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/f0;", "Landroidx/compose/ui/graphics/layer/d;", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "layerContainer", "", "ownerId", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "<init>", "(Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;JLandroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V", "Landroidx/compose/ui/graphics/layer/b;", "compositingStrategy", "", "R", "(I)V", "Z", "()V", "Landroid/graphics/Paint;", "T", "()Landroid/graphics/Paint;", "", "W", "()Z", "X", "V", "Y", "", "x", "y", "Landroidx/compose/ui/unit/v;", "size", "H", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "o", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/c;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "block", "z", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "w", "(Landroidx/compose/ui/graphics/z1;)V", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "c", "b", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "J", "L", "()J", "d", "Landroidx/compose/ui/graphics/a2;", "S", "()Landroidx/compose/ui/graphics/a2;", "Landroidx/compose/ui/graphics/layer/ViewLayer;", "e", "Landroidx/compose/ui/graphics/layer/ViewLayer;", "viewLayer", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "f", "Landroid/content/res/Resources;", "resources", "Landroid/graphics/Rect;", "g", "Landroid/graphics/Rect;", "clipRect", "h", "Landroid/graphics/Paint;", "layerPaint", "Landroid/graphics/Picture;", "i", "Landroid/graphics/Picture;", "picture", "Landroidx/compose/ui/graphics/drawscope/a;", "pictureDrawScope", "k", "pictureCanvasHolder", "l", "I", "m", "n", "clipBoundsInvalidated", "p", "K", "(Z)V", "isInvalidated", "q", "outlineIsProvided", "r", "clipToBounds", "s", "layerId", "Landroidx/compose/ui/graphics/n1;", "value", "t", "()I", "blendMode", "Landroidx/compose/ui/graphics/i2;", "u", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "v", "G", "O", "", "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "shouldManuallySetCenterPivot", "Lo0/g;", "M", "(J)V", "pivotOffset", "C", "A", "scaleX", "D", "scaleY", "B", "translationX", "translationY", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "E", "k0", "m0", "ambientShadowColor", "N", "o0", "spotShadowColor", "rotationX", "rotationY", "rotationZ", "Landroidx/compose/ui/graphics/x4;", "Landroidx/compose/ui/graphics/x4;", "()Landroidx/compose/ui/graphics/x4;", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "supportsSoftwareRendering", "cameraDistance", "Q", "clip", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,583:1\n1#2:584\n278#3:585\n54#4:586\n59#4:588\n54#4:596\n59#4:598\n54#4:600\n59#4:602\n54#4:604\n59#4:606\n85#5:587\n90#5:589\n60#5:591\n70#5:594\n85#5:597\n90#5:599\n85#5:601\n90#5:603\n85#5:605\n90#5:607\n65#6:590\n69#6:593\n23#7:592\n23#7:595\n45#8,3:608\n48#8,2:637\n45#8,5:639\n305#9,26:611\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsViewLayer\n*L\n266#1:585\n271#1:586\n272#1:588\n377#1:596\n377#1:598\n380#1:600\n381#1:602\n437#1:604\n437#1:606\n271#1:587\n272#1:589\n276#1:591\n277#1:594\n377#1:597\n377#1:599\n380#1:601\n381#1:603\n437#1:605\n437#1:607\n276#1:590\n277#1:593\n276#1:592\n277#1:595\n439#1:608,3\n439#1:637,2\n460#1:639,5\n440#1:611,26\n*E\n"})
public final class f0 implements d {

    @qd.l
    public static final b L = new b();
    public static final int M = 8;
    private static final boolean N;

    @qd.l
    private static final Canvas O;
    private float A;
    private float B;
    private float C;
    private float D;
    private long E;
    private long F;
    private float G;
    private float H;
    private float I;

    @qd.m
    private x4 J;
    private final boolean K;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final DrawChildContainer f32685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f32686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a2 f32687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ViewLayer f32688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Resources f32689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Rect f32690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Paint f32691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final Picture f32692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.drawscope.a f32693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final a2 f32694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f32695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f32696m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f32697n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f32698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32699p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32700q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f32701r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f32702s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f32703t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private i2 f32704u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f32705v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f32706w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f32707x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32708y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f32709z;

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/graphics/layer/f0$a", "Landroid/graphics/Canvas;", "", "isHardwareAccelerated", "()Z", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends Canvas {
        a() {
        }

        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/layer/f0$b;", "", "<init>", "()V", "", "mayRenderInSoftware", "Z", "a", "()Z", "Landroid/graphics/Canvas;", "PlaceholderCanvas", "Landroid/graphics/Canvas;", "b", "()Landroid/graphics/Canvas;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public final boolean a() {
            return f0.N;
        }

        @qd.l
        public final Canvas b() {
            return f0.O;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        u0.f32736a.getClass();
        N = false;
        O = new a();
    }

    public f0(@qd.l DrawChildContainer drawChildContainer, long j10, @qd.l a2 a2Var, @qd.l androidx.compose.ui.graphics.drawscope.a aVar) {
        this.f32685b = drawChildContainer;
        this.f32686c = j10;
        this.f32687d = a2Var;
        ViewLayer viewLayer = new ViewLayer(drawChildContainer, a2Var, aVar);
        this.f32688e = viewLayer;
        this.f32689f = drawChildContainer.getResources();
        this.f32690g = new Rect();
        boolean z10 = N;
        this.f32692i = z10 ? new Picture() : null;
        this.f32693j = z10 ? new androidx.compose.ui.graphics.drawscope.a() : null;
        this.f32694k = z10 ? new a2() : null;
        drawChildContainer.addView(viewLayer);
        viewLayer.setClipBounds(null);
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f32697n = androidx.compose.ui.unit.v.f37267c;
        this.f32699p = true;
        this.f32702s = View.generateViewId();
        n1.f32781b.getClass();
        this.f32703t = n1.f32785f;
        androidx.compose.ui.graphics.layer.b.f32593b.getClass();
        this.f32705v = androidx.compose.ui.graphics.layer.b.a();
        this.f32706w = 1.0f;
        o0.g.f114490b.getClass();
        this.f32708y = o0.g.f114491c;
        this.f32709z = 1.0f;
        this.A = 1.0f;
        h2.a aVar2 = h2.f32494b;
        aVar2.getClass();
        this.E = h2.a();
        aVar2.getClass();
        this.F = h2.a();
        this.K = z10;
    }

    private final void R(int i10) {
        ViewLayer viewLayer = this.f32688e;
        b.a aVar = androidx.compose.ui.graphics.layer.b.f32593b;
        aVar.getClass();
        boolean z10 = true;
        if (i10 == androidx.compose.ui.graphics.layer.b.c()) {
            this.f32688e.setLayerType(2, this.f32691h);
        } else {
            aVar.getClass();
            if (i10 == androidx.compose.ui.graphics.layer.b.b()) {
                this.f32688e.setLayerType(0, this.f32691h);
                z10 = false;
            } else {
                this.f32688e.setLayerType(0, this.f32691h);
            }
        }
        viewLayer.g(z10);
    }

    private final Paint T() {
        Paint paint = this.f32691h;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f32691h = paint2;
        return paint2;
    }

    private final void V() {
        try {
            a2 a2Var = this.f32687d;
            Canvas canvas = O;
            Canvas canvasT = a2Var.b().T();
            a2Var.b().V(canvas);
            androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
            DrawChildContainer drawChildContainer = this.f32685b;
            ViewLayer viewLayer = this.f32688e;
            drawChildContainer.a(g0VarB, viewLayer, viewLayer.getDrawingTime());
            a2Var.b().V(canvasT);
        } catch (ClassCastException unused) {
        }
    }

    private final boolean W() {
        int i10 = this.f32705v;
        androidx.compose.ui.graphics.layer.b.f32593b.getClass();
        return i10 == androidx.compose.ui.graphics.layer.b.c() || X();
    }

    private final boolean X() {
        int i10 = this.f32703t;
        n1.f32781b.getClass();
        return (i10 == n1.f32785f && this.f32704u == null) ? false : true;
    }

    private final void Y() {
        Rect rect;
        if (this.f32698o) {
            ViewLayer viewLayer = this.f32688e;
            if (!d() || this.f32700q) {
                rect = null;
            } else {
                rect = this.f32690g;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.f32688e.getWidth();
                rect.bottom = this.f32688e.getHeight();
            }
            viewLayer.setClipBounds(rect);
        }
    }

    private final void Z() {
        if (!W()) {
            R(this.f32705v);
        } else {
            androidx.compose.ui.graphics.layer.b.f32593b.getClass();
            R(androidx.compose.ui.graphics.layer.b.c());
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void A(float f10) {
        this.f32709z = f10;
        this.f32688e.setScaleX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void B(@qd.m x4 x4Var) {
        this.J = x4Var;
        if (Build.VERSION.SDK_INT >= 31) {
            b1.f32598a.a(this.f32688e, x4Var);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float C() {
        return this.f32709z;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void D(float f10) {
        this.A = f10;
        this.f32688e.setScaleY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float E() {
        return this.G;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void F(float f10) {
        this.B = f10;
        this.f32688e.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int G() {
        return this.f32705v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void H(int i10, int i11, long j10) {
        if (androidx.compose.ui.unit.v.h(this.f32697n, j10)) {
            int i12 = this.f32695l;
            if (i12 != i10) {
                this.f32688e.offsetLeftAndRight(i10 - i12);
            }
            int i13 = this.f32696m;
            if (i13 != i11) {
                this.f32688e.offsetTopAndBottom(i11 - i13);
            }
        } else {
            if (d()) {
                this.f32698o = true;
            }
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            this.f32688e.layout(i10, i11, i10 + i14, i11 + i15);
            this.f32697n = j10;
            if (this.f32707x) {
                this.f32688e.setPivotX(i14 / 2.0f);
                this.f32688e.setPivotY(i15 / 2.0f);
            }
        }
        this.f32695l = i10;
        this.f32696m = i11;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float I() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long J() {
        return this.f32708y;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void K(boolean z10) {
        this.f32699p = z10;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long L() {
        return this.f32686c;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void M(long j10) {
        this.f32708y = j10;
        if ((9223372034707292159L & j10) != o0.d.f114479d) {
            this.f32707x = false;
            this.f32688e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f32688e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        } else if (Build.VERSION.SDK_INT < 28) {
            this.f32707x = true;
            this.f32688e.setPivotX(((int) (this.f32697n >> 32)) / 2.0f);
            this.f32688e.setPivotY(((int) (4294967295L & this.f32697n)) / 2.0f);
        } else {
            z0 z0Var = z0.f32745a;
            ViewLayer viewLayer = this.f32688e;
            z0Var.getClass();
            viewLayer.resetPivot();
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long N() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void O(int i10) {
        this.f32705v = i10;
        Z();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void Q(boolean z10) {
        boolean z11 = false;
        this.f32701r = z10 && !this.f32700q;
        this.f32698o = true;
        ViewLayer viewLayer = this.f32688e;
        if (z10 && this.f32700q) {
            z11 = true;
        }
        viewLayer.setClipToOutline(z11);
    }

    @qd.l
    public final a2 S() {
        return this.f32687d;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void U(float f10) {
        this.D = f10;
        this.f32688e.setElevation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void c() {
        this.f32685b.removeViewInLayout(this.f32688e);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean d() {
        return this.f32701r || this.f32688e.getClipToOutline();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long e() {
        return this.f32702s;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void f(int i10) {
        this.f32703t = i10;
        T().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.f0.d(i10)));
        Z();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float f0() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public i2 g() {
        return this.f32704u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float getAlpha() {
        return this.f32706w;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public int h() {
        return this.f32703t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean i() {
        return this.f32699p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.l
    public Matrix j() {
        return this.f32688e.getMatrix();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void k(@qd.m i2 i2Var) {
        this.f32704u = i2Var;
        T().setColorFilter(i2Var != null ? i2Var.a() : null);
        Z();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public long k0() {
        return this.E;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public boolean l() {
        return this.K;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    @qd.m
    public x4 m() {
        return this.J;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void m0(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.E = j10;
            z0 z0Var = z0.f32745a;
            ViewLayer viewLayer = this.f32688e;
            int iT = j2.t(j10);
            z0Var.getClass();
            viewLayer.setOutlineAmbientShadowColor(iT);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void n(float f10) {
        this.C = f10;
        this.f32688e.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o(@qd.m Outline outline, long j10) {
        this.f32688e.j(outline);
        if (d() && outline != null) {
            this.f32688e.setClipToOutline(true);
            if (this.f32701r) {
                this.f32701r = false;
                this.f32698o = true;
            }
        }
        this.f32700q = outline != null;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void o0(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.F = j10;
            z0 z0Var = z0.f32745a;
            ViewLayer viewLayer = this.f32688e;
            int iT = j2.t(j10);
            z0Var.getClass();
            viewLayer.setOutlineSpotShadowColor(iT);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float p() {
        return this.f32688e.getCameraDistance() / this.f32689f.getDisplayMetrics().densityDpi;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void q(float f10) {
        this.f32688e.setCameraDistance(f10 * this.f32689f.getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void r(float f10) {
        this.G = f10;
        this.f32688e.setRotationX(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void s(float f10) {
        this.H = f10;
        this.f32688e.setRotationY(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void setAlpha(float f10) {
        this.f32706w = f10;
        this.f32688e.setAlpha(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void t(float f10) {
        this.I = f10;
        this.f32688e.setRotation(f10);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float u() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float v() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void w(@qd.l z1 z1Var) {
        Y();
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(z1Var);
        if (canvasE.isHardwareAccelerated()) {
            DrawChildContainer drawChildContainer = this.f32685b;
            ViewLayer viewLayer = this.f32688e;
            drawChildContainer.a(z1Var, viewLayer, viewLayer.getDrawingTime());
        } else {
            Picture picture = this.f32692i;
            if (picture != null) {
                canvasE.drawPicture(picture);
            }
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float x() {
        return this.H;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public float y() {
        return this.I;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public void z(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l c cVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        a2 a2Var;
        Canvas canvas;
        if (this.f32688e.getParent() == null) {
            this.f32685b.addView(this.f32688e);
        }
        this.f32688e.h(eVar, xVar, cVar, function1);
        if (this.f32688e.isAttachedToWindow()) {
            this.f32688e.setVisibility(4);
            this.f32688e.setVisibility(0);
            V();
            Picture picture = this.f32692i;
            if (picture != null) {
                long j10 = this.f32697n;
                Canvas canvasBeginRecording = picture.beginRecording((int) (j10 >> 32), (int) (j10 & 4294967295L));
                try {
                    a2 a2Var2 = this.f32694k;
                    if (a2Var2 != null) {
                        Canvas canvasT = a2Var2.b().T();
                        a2Var2.b().V(canvasBeginRecording);
                        androidx.compose.ui.graphics.g0 g0VarB = a2Var2.b();
                        androidx.compose.ui.graphics.drawscope.a aVar = this.f32693j;
                        if (aVar != null) {
                            long jH = androidx.compose.ui.unit.w.h(this.f32697n);
                            androidx.compose.ui.unit.e eVarA = aVar.j5().a();
                            androidx.compose.ui.unit.x layoutDirection = aVar.j5().getLayoutDirection();
                            z1 z1VarG = aVar.j5().g();
                            a2Var = a2Var2;
                            canvas = canvasT;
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
                        } else {
                            a2Var = a2Var2;
                            canvas = canvasT;
                        }
                        a2Var.b().V(canvas);
                        Unit unit = Unit.f107790a;
                    }
                    picture.endRecording();
                } catch (Throwable th2) {
                    picture.endRecording();
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ f0(DrawChildContainer drawChildContainer, long j10, a2 a2Var, androidx.compose.ui.graphics.drawscope.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawChildContainer, j10, (i10 & 4) != 0 ? new a2() : a2Var, (i10 & 8) != 0 ? new androidx.compose.ui.graphics.drawscope.a() : aVar);
    }
}