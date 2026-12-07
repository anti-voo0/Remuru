package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \b\u0001\u0018\u0000 C2\u00020\u0001:\u0001(B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ@\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J7\u0010)\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010\u001cR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b1\u00102R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u00109\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00105\u001a\u0004\b6\u0010\u001e\"\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010:R*\u0010>\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00105\u001a\u0004\b3\u0010\u001e\"\u0004\b=\u00108R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010?R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010@R'\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010AR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010B¨\u0006D"}, d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer;", "Landroid/view/View;", "ownerView", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/drawscope/a;", "canvasDrawScope", "<init>", "(Landroid/view/View;Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/drawscope/a;)V", "Landroid/graphics/Outline;", "outline", "", "j", "(Landroid/graphics/Outline;)Z", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/c;", "parentLayer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawBlock", "h", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "invalidate", "()V", "hasOverlappingRendering", "()Z", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "forceLayout", "a", "Landroid/view/View;", "e", "()Landroid/view/View;", "Landroidx/compose/ui/graphics/a2;", "d", "()Landroidx/compose/ui/graphics/a2;", "c", "Landroidx/compose/ui/graphics/drawscope/a;", "Z", "f", "i", "(Z)V", "isInvalidated", "Landroid/graphics/Outline;", "layerOutline", "value", "g", "canUseCompositingLayer", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/x;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/graphics/layer/c;", "k", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/ViewLayer\n+ 2 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,583:1\n45#2,3:584\n48#2,2:617\n33#3:587\n53#4,3:588\n305#5,26:591\n*S KotlinDebug\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/ViewLayer\n*L\n122#1:584,3\n122#1:617,2\n127#1:587\n127#1:588,3\n123#1:591,26\n*E\n"})
public final class ViewLayer extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32575l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f32577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a2 f32578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f32579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f32580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Outline f32581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f32582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f32583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f32584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f32585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private c f32586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final b f32574k = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final ViewOutlineProvider f32576m = new a();

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/graphics/layer/ViewLayer$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGraphicsViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsViewLayer.android.kt\nandroidx/compose/ui/graphics/layer/ViewLayer$Companion$LayerOutlineProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,583:1\n1#2:584\n*E\n"})
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof ViewLayer) || (outline2 = ((ViewLayer) view).f32581e) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/ViewLayer$b;", "", "<init>", "()V", "Landroid/view/ViewOutlineProvider;", "LayerOutlineProvider", "Landroid/view/ViewOutlineProvider;", "a", "()Landroid/view/ViewOutlineProvider;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final ViewOutlineProvider a() {
            return ViewLayer.f32576m;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ ViewLayer(View view, a2 a2Var, androidx.compose.ui.graphics.drawscope.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i10 & 2) != 0 ? new a2() : a2Var, (i10 & 4) != 0 ? new androidx.compose.ui.graphics.drawscope.a() : aVar);
    }

    public final boolean c() {
        return this.f32582f;
    }

    @qd.l
    public final a2 d() {
        return this.f32578b;
    }

    @Override // android.view.View
    protected void dispatchDraw(@qd.l Canvas canvas) {
        a2 a2Var = this.f32578b;
        Canvas canvasT = a2Var.b().T();
        a2Var.b().V(canvas);
        androidx.compose.ui.graphics.g0 g0VarB = a2Var.b();
        androidx.compose.ui.graphics.drawscope.a aVar = this.f32579c;
        androidx.compose.ui.unit.e eVar = this.f32583g;
        androidx.compose.ui.unit.x xVar = this.f32584h;
        float width = getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        c cVar = this.f32586j;
        Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1 = this.f32585i;
        androidx.compose.ui.unit.e eVarA = aVar.j5().a();
        androidx.compose.ui.unit.x layoutDirection = aVar.j5().getLayoutDirection();
        z1 z1VarG = aVar.j5().g();
        long jE = aVar.j5().e();
        c cVarI = aVar.j5().i();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = aVar.j5();
        dVarJ5.f(eVar);
        dVarJ5.d(xVar);
        dVarJ5.l(g0VarB);
        dVarJ5.h(jFloatToRawIntBits);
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
            this.f32580d = false;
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
    }

    @qd.l
    public final View e() {
        return this.f32577a;
    }

    public final boolean f() {
        return this.f32580d;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    public final void g(boolean z10) {
        if (this.f32582f != z10) {
            this.f32582f = z10;
            invalidate();
        }
    }

    public final void h(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.m c cVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f32583g = eVar;
        this.f32584h = xVar;
        this.f32585i = function1;
        this.f32586j = cVar;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f32582f;
    }

    public final void i(boolean z10) {
        this.f32580d = z10;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.f32580d) {
            return;
        }
        this.f32580d = true;
        super.invalidate();
    }

    public final boolean j(@qd.m Outline outline) {
        this.f32581e = outline;
        m0.f32726a.getClass();
        invalidateOutline();
        return true;
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public ViewLayer(@qd.l View view, @qd.l a2 a2Var, @qd.l androidx.compose.ui.graphics.drawscope.a aVar) {
        super(view.getContext());
        this.f32577a = view;
        this.f32578b = a2Var;
        this.f32579c = aVar;
        setOutlineProvider(f32576m);
        this.f32582f = true;
        this.f32583g = androidx.compose.ui.graphics.drawscope.e.a();
        this.f32584h = androidx.compose.ui.unit.x.Ltr;
        this.f32585i = d.f32630a.a();
        setWillNotDraw(false);
        setClipBounds(null);
    }
}