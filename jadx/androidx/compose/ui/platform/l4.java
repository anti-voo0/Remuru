package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.foundation.s6;
import androidx.compose.foundation.t6;
import androidx.compose.foundation.u6;
import androidx.compose.foundation.v6;
import androidx.compose.foundation.w6;
import androidx.compose.ui.graphics.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RenderNodeApi29.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b:\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u0006*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u000bJ\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010$J5\u0010-\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00060*H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010GR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR*\u0010T\u001a\u00020O2\u0006\u0010P\u001a\u00020O8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010J\u001a\u0004\bR\u0010S\"\u0004\bQ\u0010$R.\u0010[\u001a\u0004\u0018\u00010U2\b\u0010P\u001a\u0004\u0018\u00010U8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bV\u0010X\"\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010\u001c\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010SR\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010SR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010SR\u0014\u0010\u001f\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010SR\u0014\u0010c\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010SR\u0014\u0010e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010SR$\u0010k\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010m\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010h\"\u0004\bl\u0010jR$\u0010p\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bn\u0010h\"\u0004\bo\u0010jR$\u0010s\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bq\u0010h\"\u0004\br\u0010jR$\u0010v\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bt\u0010h\"\u0004\bu\u0010jR$\u0010y\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010S\"\u0004\bx\u0010$R$\u0010|\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bz\u0010S\"\u0004\b{\u0010$R$\u0010\u007f\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b}\u0010h\"\u0004\b~\u0010jR'\u0010\u0082\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0080\u0001\u0010h\"\u0005\b\u0081\u0001\u0010jR'\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010h\"\u0005\b\u0084\u0001\u0010jR'\u0010\u0088\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u0010h\"\u0005\b\u0087\u0001\u0010jR'\u0010\u008b\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010h\"\u0005\b\u008a\u0001\u0010jR'\u0010\u008e\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0001\u0010h\"\u0005\b\u008d\u0001\u0010jR(\u0010\u0092\u0001\u001a\u00020\t2\u0006\u0010P\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008f\u0001\u0010\u000b\"\u0006\b\u0090\u0001\u0010\u0091\u0001R'\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010P\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0004\bI\u0010\u000b\"\u0006\b\u0093\u0001\u0010\u0091\u0001R'\u0010\u0097\u0001\u001a\u00020f2\u0006\u0010P\u001a\u00020f8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0001\u0010h\"\u0005\b\u0096\u0001\u0010jR-\u0010\u009c\u0001\u001a\u0004\u0018\u00010F2\b\u0010P\u001a\u0004\u0018\u00010F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R&\u0010\u0012\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009d\u0001\u0010S\"\u0005\b\u009e\u0001\u0010$R\u0015\u0010\u009f\u0001\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u000b¨\u0006 \u0001"}, d2 = {"Landroidx/compose/ui/platform/l4;", "Landroidx/compose/ui/platform/u1;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "k0", "()V", "", "i0", "()Z", "j0", "Landroidx/compose/ui/graphics/a4;", "h0", "()Landroidx/compose/ui/graphics/a4;", "Landroid/graphics/RenderNode;", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "d0", "(Landroid/graphics/RenderNode;I)V", "g0", "f0", "Landroid/graphics/Outline;", "outline", "S", "(Landroid/graphics/Outline;)V", "", "left", "top", "right", "bottom", "W", "(IIII)Z", "offset", "P", "(I)V", "w", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/d4;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z1;", "drawBlock", "a0", "(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "O", "(Landroid/graphics/Matrix;)V", "U", "Landroid/graphics/Canvas;", "canvas", "j", "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "N", "(Z)Z", "Landroidx/compose/ui/platform/v1;", "L", "()Landroidx/compose/ui/platform/v1;", "c", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "e0", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/graphics/x4;", "Landroidx/compose/ui/graphics/x4;", "internalRenderEffect", "d", "I", "internalCompositingStrategy", "e", "Landroidx/compose/ui/graphics/a4;", "layerPaint", "Landroidx/compose/ui/graphics/n1;", "value", "f", "h", "()I", "blendMode", "Landroidx/compose/ui/graphics/i2;", "g", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "", "i", "()J", "uniqueId", "H", "G", "getWidth", "width", "getHeight", "height", "", "C", "()F", "A", "(F)V", "scaleX", "D", "scaleY", "v", "F", "translationX", "u", "n", "translationY", "c0", "o", "elevation", "X", "Z", "ambientShadowColor", "Y", "b0", "spotShadowColor", "y", "t", "rotationZ", "E", "r", "rotationX", "x", "s", "rotationY", "p", "q", "cameraDistance", "z", "Q", "pivotX", "J", "R", "pivotY", "M", "T", "(Z)V", "clipToOutline", "l", "clipToBounds", "getAlpha", "setAlpha", "alpha", "m", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "V", "K", "hasDisplayList", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(29)
@SourceDebugExtension({"SMAP\nRenderNodeApi29.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,319:1\n1#2:320\n45#3,5:321\n*S KotlinDebug\n*F\n+ 1 RenderNodeApi29.android.kt\nandroidx/compose/ui/platform/RenderNodeApi29\n*L\n248#1:321,5\n*E\n"})
public final class l4 implements u1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f35463h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final RenderNode f35465b = w6.a("Compose");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.x4 f35466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.a4 f35468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.i2 f35470g;

    public l4(@qd.l AndroidComposeView androidComposeView) {
        this.f35464a = androidComposeView;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        this.f35467d = androidx.compose.ui.graphics.y2.a();
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        this.f35469f = androidx.compose.ui.graphics.n1.B();
    }

    private final void d0(RenderNode renderNode, int i10) {
        y2.a aVar = androidx.compose.ui.graphics.y2.f33479b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.graphics.y2.c()) {
            androidx.compose.ui.graphics.a4 a4Var = this.f35468e;
            androidx.compose.ui.graphics.layer.o.a(renderNode, true, a4Var != null ? androidx.compose.ui.graphics.u0.h(a4Var) : null);
            androidx.compose.ui.graphics.layer.p.a(renderNode, true);
            return;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.graphics.y2.b()) {
            androidx.compose.ui.graphics.layer.o.a(renderNode, false, null);
            androidx.compose.ui.graphics.layer.p.a(renderNode, false);
        } else {
            androidx.compose.ui.graphics.layer.o.a(renderNode, false, null);
            androidx.compose.ui.graphics.layer.p.a(renderNode, true);
        }
    }

    private final androidx.compose.ui.graphics.a4 h0() {
        androidx.compose.ui.graphics.a4 a4Var = this.f35468e;
        if (a4Var != null) {
            return a4Var;
        }
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        this.f35468e = t0Var;
        return t0Var;
    }

    private final boolean i0() {
        int i10 = this.f35467d;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        return i10 == androidx.compose.ui.graphics.y2.c() || j0();
    }

    private final boolean j0() {
        int i10 = this.f35469f;
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        return (i10 == androidx.compose.ui.graphics.n1.B() && this.f35470g == null) ? false : true;
    }

    private final void k0() {
        if (!i0()) {
            d0(this.f35465b, this.f35467d);
            return;
        }
        RenderNode renderNode = this.f35465b;
        androidx.compose.ui.graphics.y2.f33479b.getClass();
        d0(renderNode, androidx.compose.ui.graphics.y2.c());
    }

    @Override // androidx.compose.ui.platform.u1
    public void A(float f10) {
        androidx.compose.ui.graphics.layer.m.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void B(@qd.m androidx.compose.ui.graphics.x4 x4Var) {
        this.f35466c = x4Var;
        if (Build.VERSION.SDK_INT >= 31) {
            m4.f35485a.a(this.f35465b, x4Var);
        }
    }

    @Override // androidx.compose.ui.platform.u1
    public float C() {
        return this.f35465b.getScaleX();
    }

    @Override // androidx.compose.ui.platform.u1
    public void D(float f10) {
        androidx.compose.ui.graphics.layer.r.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float E() {
        return g4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void F(float f10) {
        androidx.compose.ui.graphics.layer.y.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public int G() {
        return this.f35465b.getRight();
    }

    @Override // androidx.compose.ui.platform.u1
    public int H() {
        return l3.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float I() {
        return this.f35465b.getScaleY();
    }

    @Override // androidx.compose.ui.platform.u1
    public float J() {
        return k4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void K(int i10) {
        this.f35467d = i10;
        k0();
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.l
    public v1 L() {
        return new v1(androidx.compose.ui.graphics.layer.g.a(this.f35465b), l3.a(this.f35465b), this.f35465b.getTop(), this.f35465b.getRight(), this.f35465b.getBottom(), this.f35465b.getWidth(), this.f35465b.getHeight(), this.f35465b.getScaleX(), this.f35465b.getScaleY(), this.f35465b.getTranslationX(), k3.a(this.f35465b), this.f35465b.getElevation(), d4.a(this.f35465b), e4.a(this.f35465b), f4.a(this.f35465b), g4.a(this.f35465b), h4.a(this.f35465b), i4.a(this.f35465b), j4.a(this.f35465b), k4.a(this.f35465b), this.f35465b.getClipToOutline(), this.f35465b.getClipToBounds(), this.f35465b.getAlpha(), this.f35466c, this.f35469f, this.f35470g, this.f35467d, null);
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean M() {
        return this.f35465b.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean N(boolean z10) {
        return androidx.compose.ui.graphics.layer.p.a(this.f35465b, z10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void O(@qd.l Matrix matrix) {
        androidx.compose.ui.graphics.layer.k.a(this.f35465b, matrix);
    }

    @Override // androidx.compose.ui.platform.u1
    public void P(int i10) {
        this.f35465b.offsetLeftAndRight(i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void Q(float f10) {
        androidx.compose.ui.graphics.layer.t.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void R(float f10) {
        androidx.compose.ui.graphics.layer.u.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void S(@qd.m Outline outline) {
        androidx.compose.ui.graphics.layer.l.a(this.f35465b, outline);
    }

    @Override // androidx.compose.ui.platform.u1
    public void T(boolean z10) {
        androidx.compose.ui.graphics.layer.h.a(this.f35465b, z10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void U(@qd.l Matrix matrix) {
        a4.a(this.f35465b, matrix);
    }

    @Override // androidx.compose.ui.platform.u1
    public int V() {
        return this.f35467d;
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean W(int i10, int i11, int i12, int i13) {
        return s6.a(this.f35465b, i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.u1
    public int X() {
        return d4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public int Y() {
        return e4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void Z(int i10) {
        androidx.compose.ui.graphics.layer.x.a(this.f35465b, i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean a() {
        return androidx.compose.ui.graphics.layer.i.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void a0(@qd.l androidx.compose.ui.graphics.a2 a2Var, @qd.m androidx.compose.ui.graphics.d4 d4Var, @qd.l Function1<? super androidx.compose.ui.graphics.z1, Unit> function1) {
        RecordingCanvas recordingCanvasA = t6.a(this.f35465b);
        Canvas canvasT = a2Var.b().T();
        a2Var.b().V(recordingCanvasA);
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
        u6.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public int b() {
        return this.f35465b.getBottom();
    }

    @Override // androidx.compose.ui.platform.u1
    public void b0(int i10) {
        androidx.compose.ui.graphics.layer.b0.a(this.f35465b, i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void c() {
        androidx.compose.ui.graphics.layer.n.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float c0() {
        return this.f35465b.getElevation();
    }

    @Override // androidx.compose.ui.platform.u1
    public boolean d() {
        return this.f35465b.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.u1
    public int e() {
        return this.f35465b.getTop();
    }

    @qd.l
    public final AndroidComposeView e0() {
        return this.f35464a;
    }

    @Override // androidx.compose.ui.platform.u1
    public void f(int i10) {
        this.f35469f = i10;
        h0().f(i10);
        k0();
    }

    public final boolean f0() {
        return this.f35465b.hasOverlappingRendering();
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.m
    public androidx.compose.ui.graphics.i2 g() {
        return this.f35470g;
    }

    public final boolean g0() {
        return c4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float getAlpha() {
        return this.f35465b.getAlpha();
    }

    @Override // androidx.compose.ui.platform.u1
    public int getHeight() {
        return this.f35465b.getHeight();
    }

    @Override // androidx.compose.ui.platform.u1
    public int getWidth() {
        return this.f35465b.getWidth();
    }

    @Override // androidx.compose.ui.platform.u1
    public int h() {
        return this.f35469f;
    }

    @Override // androidx.compose.ui.platform.u1
    public long i() {
        return androidx.compose.ui.graphics.layer.g.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void j(@qd.l Canvas canvas) {
        v6.a(canvas, this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void k(@qd.m androidx.compose.ui.graphics.i2 i2Var) {
        this.f35470g = i2Var;
        h0().k(i2Var);
        k0();
    }

    @Override // androidx.compose.ui.platform.u1
    public void l(boolean z10) {
        androidx.compose.ui.graphics.layer.d0.a(this.f35465b, z10);
    }

    @Override // androidx.compose.ui.platform.u1
    @qd.m
    public androidx.compose.ui.graphics.x4 m() {
        return this.f35466c;
    }

    @Override // androidx.compose.ui.platform.u1
    public void n(float f10) {
        androidx.compose.ui.graphics.layer.c0.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void o(float f10) {
        androidx.compose.ui.graphics.layer.w.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float p() {
        return i4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public void q(float f10) {
        androidx.compose.ui.graphics.layer.v.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void r(float f10) {
        androidx.compose.ui.graphics.layer.q.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void s(float f10) {
        androidx.compose.ui.graphics.layer.z.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void setAlpha(float f10) {
        androidx.compose.ui.graphics.layer.j.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public void t(float f10) {
        androidx.compose.ui.graphics.layer.a0.a(this.f35465b, f10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float u() {
        return k3.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float v() {
        return this.f35465b.getTranslationX();
    }

    @Override // androidx.compose.ui.platform.u1
    public void w(int i10) {
        b4.a(this.f35465b, i10);
    }

    @Override // androidx.compose.ui.platform.u1
    public float x() {
        return h4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float y() {
        return f4.a(this.f35465b);
    }

    @Override // androidx.compose.ui.platform.u1
    public float z() {
        return j4.a(this.f35465b);
    }
}