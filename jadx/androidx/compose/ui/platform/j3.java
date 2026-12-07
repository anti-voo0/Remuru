package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RenderNodeApi23.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b1\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001c\u0010\u000bJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010%\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010)J5\u00102\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00060/H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b8\u00107J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010\u0016\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010!\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bO\u0010J\u001a\u0004\bP\u0010\u001b\"\u0004\bQ\u0010)R\"\u0010\"\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010J\u001a\u0004\bO\u0010\u001b\"\u0004\bS\u0010)R\"\u0010#\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010J\u001a\u0004\bU\u0010\u001b\"\u0004\bV\u0010)R\"\u0010$\u001a\u00020\u00198\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bW\u0010J\u001a\u0004\bH\u0010\u001b\"\u0004\bX\u0010)R$\u0010`\u001a\u0004\u0018\u00010Y8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010e\u001a\u00020\t2\u0006\u0010a\u001a\u00020\t8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010b\u001a\u0004\bL\u0010\u000b\"\u0004\bc\u0010dR*\u0010h\u001a\u00020f2\u0006\u0010a\u001a\u00020f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bg\u0010J\u001a\u0004\bW\u0010\u001b\"\u0004\bR\u0010)R.\u0010m\u001a\u0004\u0018\u00010i2\b\u0010a\u001a\u0004\u0018\u00010i8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bc\u0010j\u001a\u0004\bT\u0010k\"\u0004\bg\u0010lR\u0014\u0010p\u001a\u00020n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010oR\u0014\u0010r\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u001bR\u0014\u0010t\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u001bR$\u0010z\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010|\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010w\"\u0004\b{\u0010yR$\u0010\u007f\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b}\u0010w\"\u0004\b~\u0010yR'\u0010\u0082\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010w\"\u0005\b\u0081\u0001\u0010yR'\u0010\u0085\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010w\"\u0005\b\u0084\u0001\u0010yR&\u0010\u0087\u0001\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\r\u001a\u0005\b\u0086\u0001\u0010\u001b\"\u0004\bb\u0010)R'\u0010\u008a\u0001\u001a\u00020\u00192\u0006\u0010a\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010\u001b\"\u0005\b\u0089\u0001\u0010)R'\u0010\u008d\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010w\"\u0005\b\u008c\u0001\u0010yR'\u0010\u0090\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008e\u0001\u0010w\"\u0005\b\u008f\u0001\u0010yR'\u0010\u0093\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0001\u0010w\"\u0005\b\u0092\u0001\u0010yR'\u0010\u0096\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0094\u0001\u0010w\"\u0005\b\u0095\u0001\u0010yR'\u0010\u0099\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0097\u0001\u0010w\"\u0005\b\u0098\u0001\u0010yR'\u0010\u009c\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009a\u0001\u0010w\"\u0005\b\u009b\u0001\u0010yR'\u0010\u009f\u0001\u001a\u00020\t2\u0006\u0010a\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009d\u0001\u0010\u000b\"\u0005\b\u009e\u0001\u0010dR'\u0010¢\u0001\u001a\u00020u2\u0006\u0010a\u001a\u00020u8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b \u0001\u0010w\"\u0005\b¡\u0001\u0010yR&\u0010\u0012\u001a\u00020\u00112\u0006\u0010a\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u0010\u001b\"\u0005\b¤\u0001\u0010)R\u0015\u0010¥\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u000b¨\u0006¦\u0001"}, d2 = {"Landroidx/compose/ui/platform/j3;", "Landroidx/compose/ui/platform/u1;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "r0", "()V", "", "l0", "()Z", "m0", "Landroidx/compose/ui/graphics/a4;", "k0", "()Landroidx/compose/ui/graphics/a4;", "Landroid/view/RenderNode;", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "f0", "(Landroid/view/RenderNode;I)V", "g0", "renderNode", "s0", "(Landroid/view/RenderNode;)V", "", "h0", "()I", "j0", "Landroid/graphics/Outline;", "outline", "S", "(Landroid/graphics/Outline;)V", "left", "top", "right", "bottom", "W", "(IIII)Z", "offset", "P", "(I)V", "w", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/d4;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z1;", "drawBlock", "a0", "(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "O", "(Landroid/graphics/Matrix;)V", "U", "Landroid/graphics/Canvas;", "canvas", "j", "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "N", "(Z)Z", "Landroidx/compose/ui/platform/v1;", "L", "()Landroidx/compose/ui/platform/v1;", "c", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "i0", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Landroid/view/RenderNode;", "I", "internalCompositingStrategy", "d", "Landroidx/compose/ui/graphics/a4;", "layerPaint", "e", "H", "o0", "f", "q0", "g", "G", "p0", "h", "n0", "Landroidx/compose/ui/graphics/x4;", "i", "Landroidx/compose/ui/graphics/x4;", "m", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "value", "Z", "l", "(Z)V", "clipToBounds", "Landroidx/compose/ui/graphics/n1;", "k", "blendMode", "Landroidx/compose/ui/graphics/i2;", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "", "()J", "uniqueId", "getWidth", "width", "getHeight", "height", "", "C", "()F", "A", "(F)V", "scaleX", "D", "scaleY", "v", "F", "translationX", "u", "n", "translationY", "c0", "o", "elevation", "X", "ambientShadowColor", "Y", "b0", "spotShadowColor", "y", "t", "rotationZ", "E", "r", "rotationX", "x", "s", "rotationY", "p", "q", "cameraDistance", "z", "Q", "pivotX", "J", "R", "pivotY", "M", "T", "clipToOutline", "getAlpha", "setAlpha", "alpha", "V", "K", "hasDisplayList", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(23)
@SourceDebugExtension({"SMAP\nRenderNodeApi23.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,454:1\n1#2:455\n45#3,5:456\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi23.android.kt\nandroidx/compose/ui/platform/RenderNodeApi23\n*L\n316#1:456,5\n*E\n"})
public final class j3 implements u1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final a f35379m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f35380n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f35381o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f35382p = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final RenderNode f35384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.a4 f35386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f35389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f35390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.x4 f35391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.i2 f35394l;

    /* JADX INFO: compiled from: RenderNodeApi23.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/j3$a;", "", "<init>", "()V", "", "testFailCreateRenderNode", "Z", "a", "()Z", "b", "(Z)V", "needToValidateAccess", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final boolean a() {
            return j3.f35381o;
        }

        public final void b(boolean z10) {
            j3.f35381o = z10;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j3(@qd.l AndroidComposeView androidComposeView) {
        this.f35383a = androidComposeView;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.f35384b = renderNodeCreate;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        this.f35385c = androidx.compose.ui.graphics.y2.a();
        if (f35382p) {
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
            s0(renderNodeCreate);
            g0();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f35382p = false;
        }
        if (f35381o) {
            throw new NoClassDefFoundError();
        }
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        this.f35393k = androidx.compose.ui.graphics.n1.B();
    }

    private final void f0(RenderNode renderNode, int i10) {
        y2.a aVar = androidx.compose.ui.graphics.y2.f33479b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.graphics.y2.c()) {
            renderNode.setLayerType(2);
            androidx.compose.ui.graphics.a4 a4Var = this.f35386d;
            renderNode.setLayerPaint(a4Var != null ? androidx.compose.ui.graphics.u0.h(a4Var) : null);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.graphics.y2.b()) {
            renderNode.setLayerType(0);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final void g0() {
        p4.f35578a.a(this.f35384b);
    }

    private final androidx.compose.ui.graphics.a4 k0() {
        androidx.compose.ui.graphics.a4 a4Var = this.f35386d;
        if (a4Var != null) {
            return a4Var;
        }
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        this.f35386d = t0Var;
        return t0Var;
    }

    private final boolean l0() {
        int i10 = this.f35385c;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        return i10 == androidx.compose.ui.graphics.y2.c() || m0();
    }

    private final boolean m0() {
        int i10 = this.f35393k;
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        return (i10 == androidx.compose.ui.graphics.n1.B() && this.f35394l == null) ? false : true;
    }

    private final void r0() {
        if (!l0()) {
            f0(this.f35384b, this.f35385c);
            return;
        }
        RenderNode renderNode = this.f35384b;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        f0(renderNode, androidx.compose.ui.graphics.y2.c());
    }

    private final void s0(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            q4 q4Var = q4.f35639a;
            q4Var.c(renderNode, q4Var.a(renderNode));
            q4Var.d(renderNode, q4Var.b(renderNode));
        }
    }

    @Override // androidx.compose.ui.platform.u1
    public void A(float f10) {
        this.f35384b.setScaleX(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void B(@qd.m androidx.compose.ui.graphics.x4 x4Var) {
        this.f35391i = x4Var;
    }

    @Override // androidx.compose.ui.platform.u1
    public float C() {
        return this.f35384b.getScaleX();
    }

    @Override // androidx.compose.ui.platform.u1
    public void D(float f10) {
        this.f35384b.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float E() {
        return this.f35384b.getRotationX();
    }

    @Override // androidx.compose.ui.platform.u1
    public void F(float f10) {
        this.f35384b.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public int G() {
        return this.f35389g;
    }

    @Override // androidx.compose.ui.platform.u1
    public int H() {
        return this.f35387e;
    }

    @Override // androidx.compose.ui.platform.u1
    public float I() {
        return this.f35384b.getScaleY();
    }

    @Override // androidx.compose.ui.platform.u1
    public float J() {
        return this.f35384b.getPivotY();
    }

    @Override // androidx.compose.ui.platform.u1
    public void K(int i10) {
        this.f35385c = i10;
        r0();
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.l
    public v1 L() {
        return new v1(0L, 0, 0, 0, 0, 0, 0, this.f35384b.getScaleX(), this.f35384b.getScaleY(), this.f35384b.getTranslationX(), this.f35384b.getTranslationY(), this.f35384b.getElevation(), X(), Y(), this.f35384b.getRotation(), this.f35384b.getRotationX(), this.f35384b.getRotationY(), this.f35384b.getCameraDistance(), this.f35384b.getPivotX(), this.f35384b.getPivotY(), this.f35384b.getClipToOutline(), this.f35392j, this.f35384b.getAlpha(), this.f35391i, this.f35393k, this.f35394l, this.f35385c, null);
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean M() {
        return this.f35384b.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean N(boolean z10) {
        return this.f35384b.setHasOverlappingRendering(z10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void O(@qd.l Matrix matrix) {
        this.f35384b.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.u1
    public void P(int i10) {
        this.f35387e += i10;
        this.f35389g += i10;
        this.f35384b.offsetLeftAndRight(i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void Q(float f10) {
        this.f35384b.setPivotX(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void R(float f10) {
        this.f35384b.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void S(@qd.m Outline outline) {
        this.f35384b.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.u1
    public void T(boolean z10) {
        this.f35384b.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void U(@qd.l Matrix matrix) {
        this.f35384b.getInverseMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.u1
    public int V() {
        return this.f35385c;
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean W(int i10, int i11, int i12, int i13) {
        this.f35387e = i10;
        this.f35388f = i11;
        this.f35389g = i12;
        this.f35390h = i13;
        return this.f35384b.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.u1
    public int X() {
        if (Build.VERSION.SDK_INT >= 28) {
            return q4.f35639a.a(this.f35384b);
        }
        return -16777216;
    }

    @Override // androidx.compose.ui.platform.u1
    public int Y() {
        if (Build.VERSION.SDK_INT >= 28) {
            return q4.f35639a.b(this.f35384b);
        }
        return -16777216;
    }

    @Override // androidx.compose.ui.platform.u1
    public void Z(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            q4.f35639a.c(this.f35384b, i10);
        }
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean a() {
        return this.f35384b.isValid();
    }

    @Override // androidx.compose.ui.platform.u1
    public void a0(@qd.l androidx.compose.ui.graphics.a2 a2Var, @qd.m androidx.compose.ui.graphics.d4 d4Var, @qd.l Function1<? super androidx.compose.ui.graphics.z1, Unit> function1) {
        DisplayListCanvas displayListCanvasStart = this.f35384b.start(getWidth(), getHeight());
        Canvas canvasT = a2Var.b().T();
        a2Var.b().V((Canvas) displayListCanvasStart);
        androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
        if (d4Var != null) {
            g0VarB.I();
            androidx.compose.ui.graphics.z1.z(g0VarB, d4Var, 0, 2, null);
        }
        function1.invoke(g0VarB);
        if (d4Var != null) {
            g0VarB.x();
        }
        a2Var.b().V(canvasT);
        this.f35384b.end(displayListCanvasStart);
    }

    @Override // androidx.compose.ui.platform.u1
    public int b() {
        return this.f35390h;
    }

    @Override // androidx.compose.ui.platform.u1
    public void b0(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            q4.f35639a.d(this.f35384b, i10);
        }
    }

    @Override // androidx.compose.ui.platform.u1
    public void c() {
        g0();
    }

    @Override // androidx.compose.ui.platform.u1
    public float c0() {
        return this.f35384b.getElevation();
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean d() {
        return this.f35392j;
    }

    @Override // androidx.compose.ui.platform.u1
    public int e() {
        return this.f35388f;
    }

    @Override // androidx.compose.ui.platform.u1
    public void f(int i10) {
        this.f35393k = i10;
        k0().f(i10);
        r0();
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.m
    public androidx.compose.ui.graphics.i2 g() {
        return this.f35394l;
    }

    @Override // androidx.compose.ui.platform.u1
    public float getAlpha() {
        return this.f35384b.getAlpha();
    }

    @Override // androidx.compose.ui.platform.u1
    public int getHeight() {
        return this.f35390h - this.f35388f;
    }

    @Override // androidx.compose.ui.platform.u1
    public int getWidth() {
        return this.f35389g - this.f35387e;
    }

    @Override // androidx.compose.ui.platform.u1
    public int h() {
        return this.f35393k;
    }

    public final int h0() {
        int i10 = this.f35385c;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        return i10 == androidx.compose.ui.graphics.y2.c() ? 2 : 0;
    }

    @Override // androidx.compose.ui.platform.u1
    public long i() {
        return 0L;
    }

    @qd.l
    public final AndroidComposeView i0() {
        return this.f35383a;
    }

    @Override // androidx.compose.ui.platform.u1
    public void j(@qd.l Canvas canvas) {
        Intrinsics.n(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas) canvas).drawRenderNode(this.f35384b);
    }

    public final boolean j0() {
        return this.f35384b.hasOverlappingRendering();
    }

    @Override // androidx.compose.ui.platform.u1
    public void k(@qd.m androidx.compose.ui.graphics.i2 i2Var) {
        this.f35394l = i2Var;
        k0().k(i2Var);
        r0();
    }

    @Override // androidx.compose.ui.platform.u1
    public void l(boolean z10) {
        this.f35392j = z10;
        this.f35384b.setClipToBounds(z10);
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.m
    public androidx.compose.ui.graphics.x4 m() {
        return this.f35391i;
    }

    @Override // androidx.compose.ui.platform.u1
    public void n(float f10) {
        this.f35384b.setTranslationY(f10);
    }

    public void n0(int i10) {
        this.f35390h = i10;
    }

    @Override // androidx.compose.ui.platform.u1
    public void o(float f10) {
        this.f35384b.setElevation(f10);
    }

    public void o0(int i10) {
        this.f35387e = i10;
    }

    @Override // androidx.compose.ui.platform.u1
    public float p() {
        return -this.f35384b.getCameraDistance();
    }

    public void p0(int i10) {
        this.f35389g = i10;
    }

    @Override // androidx.compose.ui.platform.u1
    public void q(float f10) {
        this.f35384b.setCameraDistance(-f10);
    }

    public void q0(int i10) {
        this.f35388f = i10;
    }

    @Override // androidx.compose.ui.platform.u1
    public void r(float f10) {
        this.f35384b.setRotationX(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void s(float f10) {
        this.f35384b.setRotationY(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void setAlpha(float f10) {
        this.f35384b.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void t(float f10) {
        this.f35384b.setRotation(f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float u() {
        return this.f35384b.getTranslationY();
    }

    @Override // androidx.compose.ui.platform.u1
    public float v() {
        return this.f35384b.getTranslationX();
    }

    @Override // androidx.compose.ui.platform.u1
    public void w(int i10) {
        this.f35388f += i10;
        this.f35390h += i10;
        this.f35384b.offsetTopAndBottom(i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float x() {
        return this.f35384b.getRotationY();
    }

    @Override // androidx.compose.ui.platform.u1
    public float y() {
        return this.f35384b.getRotation();
    }

    @Override // androidx.compose.ui.platform.u1
    public float z() {
        return this.f35384b.getPivotX();
    }
}