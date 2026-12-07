package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RenderNodeLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00022<BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00128\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u0013J!\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010\u0013J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101JW\u00102\u001a\u00020\f28\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b8\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b6\u00109\u001a\u0004\b:\u0010;RJ\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010>R$\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u001c8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b&\u0010@\"\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010@R\u0016\u0010K\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010@R\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010MR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010UR\u0016\u0010Y\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010XR\u0014\u0010\\\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010_\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010^R\"\u0010e\u001a\u00020`8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010a\u001a\u0004\bb\u0010c\"\u0004\bZ\u0010dR\"\u0010h\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010@\u001a\u0004\bf\u0010g\"\u0004\bH\u0010BR\u0014\u0010k\u001a\u00020i8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010jR\u0014\u0010l\u001a\u00020i8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010jR\u0014\u0010n\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010m¨\u0006o"}, d2 = {"Landroidx/compose/ui/platform/n4;", "Landroidx/compose/ui/node/y1;", "Landroidx/compose/ui/layout/t;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/z1;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/c;", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "w", "()V", "t", "(Landroidx/compose/ui/graphics/z1;)V", "Landroidx/compose/ui/graphics/e5;", "scope", "n", "(Landroidx/compose/ui/graphics/e5;)V", "Lo0/g;", "position", "", "m", "(J)Z", "Landroidx/compose/ui/unit/v;", "size", "k", "(J)V", "Landroidx/compose/ui/unit/r;", "q", "invalidate", "d", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "r", "destroy", "point", "inverse", "j", "(JZ)J", "Lo0/e;", "rect", "h", "(Lo0/e;Z)V", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/v3;", "matrix", "a", "([F)V", "p", "Landroidx/compose/ui/platform/AndroidComposeView;", "u", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "value", "Z", "v", "(Z)V", "isDirty", "Landroidx/compose/ui/platform/b3;", "e", "Landroidx/compose/ui/platform/b3;", "outlineResolver", "f", "isDestroyed", "g", "drawnWithZ", "Landroidx/compose/ui/graphics/a4;", "Landroidx/compose/ui/graphics/a4;", "softwareLayerPaint", "Landroidx/compose/ui/platform/r2;", "Landroidx/compose/ui/platform/u1;", "i", "Landroidx/compose/ui/platform/r2;", "matrixCache", "Landroidx/compose/ui/graphics/a2;", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/s5;", "J", "transformOrigin", "l", "Landroidx/compose/ui/platform/u1;", "renderNode", "", "I", "mutatedFields", "", "F", "o", "()F", "(F)V", "frameRate", "s", "()Z", "isFrameRateFromParent", "", "()J", "layerId", "ownerViewId", "()[F", "underlyingMatrix", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(23)
@SourceDebugExtension({"SMAP\nRenderNodeLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n65#2:414\n69#2:417\n60#3:415\n70#3:418\n85#3:421\n90#3:423\n23#4:416\n23#4:419\n54#5:420\n59#5:422\n1#6:424\n*S KotlinDebug\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n*L\n203#1:414\n204#1:417\n203#1:415\n204#1:418\n217#1:421\n218#1:423\n203#1:416\n204#1:419\n217#1:420\n218#1:422\n*E\n"})
public final class n4 implements androidx.compose.ui.node.y1, androidx.compose.ui.layout.t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f35495q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> f35498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f35499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35500d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.a4 f35504h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final u1 f35508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f35510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35511o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final b f35494p = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final Function2<u1, Matrix, Unit> f35496r = a.f35512b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b3 f35501e = new b3();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final r2<u1> f35505i = new r2<>(f35496r);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.a2 f35506j = new androidx.compose.ui.graphics.a2();

    /* JADX INFO: compiled from: RenderNodeLayer.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/platform/u1;", "rn", "Landroid/graphics/Matrix;", "matrix", "", "d", "(Landroidx/compose/ui/platform/u1;Landroid/graphics/Matrix;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<u1, Matrix, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35512b = new a(2);

        a() {
            super(2);
        }

        public final void d(u1 u1Var, Matrix matrix) {
            u1Var.O(matrix);
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(u1 u1Var, Matrix matrix) {
            u1Var.O(matrix);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: RenderNodeLayer.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/n4$b;", "", "<init>", "()V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/u1;", "Landroid/graphics/Matrix;", "", "getMatrix", "Lkotlin/jvm/functions/Function2;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RenderNodeLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/n4$c;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.x0(29)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final c f35513a = new c();

        private c() {
        }

        @JvmStatic
        public static final long a(@qd.l View view) {
            return androidx.compose.ui.graphics.o0.a(view);
        }
    }

    /* JADX INFO: compiled from: RenderNodeLayer.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/z1;", "it", "", "d", "(Landroidx/compose/ui/graphics/z1;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<androidx.compose.ui.graphics.z1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.graphics.z1, androidx.compose.ui.graphics.layer.c, Unit> f35514b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2) {
            super(1);
            this.f35514b = function2;
        }

        public final void d(androidx.compose.ui.graphics.z1 z1Var) {
            this.f35514b.invoke(z1Var, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.z1 z1Var) {
            d(z1Var);
            return Unit.f107790a;
        }
    }

    public n4(@qd.l AndroidComposeView androidComposeView, @qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        this.f35497a = androidComposeView;
        this.f35498b = function2;
        this.f35499c = function0;
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35507k = androidx.compose.ui.graphics.s5.a();
        u1 l4Var = Build.VERSION.SDK_INT >= 29 ? new l4(androidComposeView) : new j3(androidComposeView);
        l4Var.N(true);
        l4Var.l(false);
        this.f35508l = l4Var;
    }

    private final void t(androidx.compose.ui.graphics.z1 z1Var) {
        if (this.f35508l.M() || this.f35508l.d()) {
            this.f35501e.a(z1Var);
        }
    }

    private final void v(boolean z10) {
        if (z10 != this.f35500d) {
            this.f35500d = z10;
            this.f35497a.B2(this, z10);
        }
    }

    private final void w() {
        a6.f35115a.a(this.f35497a);
    }

    @Override // androidx.compose.ui.node.y1
    public void a(@qd.l float[] fArr) {
        androidx.compose.ui.graphics.v3.w(fArr, this.f35505i.b(this.f35508l));
    }

    @Override // androidx.compose.ui.node.y1
    @qd.l
    public float[] b() {
        return this.f35505i.b(this.f35508l);
    }

    @Override // androidx.compose.ui.node.y1
    public void c(@qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        this.f35505i.h();
        v(false);
        this.f35502f = false;
        this.f35503g = false;
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35507k = androidx.compose.ui.graphics.s5.a();
        this.f35498b = function2;
        this.f35499c = function0;
    }

    @Override // androidx.compose.ui.node.y1
    public void d(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        Canvas canvasE = androidx.compose.ui.graphics.h0.e(z1Var);
        if (canvasE.isHardwareAccelerated()) {
            r();
            boolean z10 = this.f35508l.c0() > 0.0f;
            this.f35503g = z10;
            if (z10) {
                z1Var.A();
            }
            this.f35508l.j(canvasE);
            if (this.f35503g) {
                z1Var.p();
                return;
            }
            return;
        }
        float fH = this.f35508l.H();
        float fE = this.f35508l.e();
        float fG = this.f35508l.G();
        float fB = this.f35508l.b();
        if (this.f35508l.getAlpha() < 1.0f) {
            androidx.compose.ui.graphics.a4 t0Var = this.f35504h;
            if (t0Var == null) {
                t0Var = new androidx.compose.ui.graphics.t0();
                this.f35504h = t0Var;
            }
            t0Var.setAlpha(this.f35508l.getAlpha());
            canvasE.saveLayer(fH, fE, fG, fB, androidx.compose.ui.graphics.u0.h(t0Var));
        } else {
            z1Var.I();
        }
        z1Var.c(fH, fE);
        z1Var.J(this.f35505i.b(this.f35508l));
        t(z1Var);
        Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2 = this.f35498b;
        if (function2 != null) {
            function2.invoke(z1Var, null);
        }
        z1Var.x();
        v(false);
    }

    @Override // androidx.compose.ui.node.y1
    public void destroy() {
        if (this.f35508l.a()) {
            this.f35508l.c();
        }
        this.f35498b = null;
        this.f35499c = null;
        this.f35502f = true;
        v(false);
        this.f35497a.K2();
        this.f35497a.H2(this);
    }

    @Override // androidx.compose.ui.layout.t
    public long e() {
        return this.f35508l.i();
    }

    @Override // androidx.compose.ui.node.y1
    public void f(boolean z10) {
        this.f35511o = z10;
    }

    @Override // androidx.compose.ui.layout.t
    public long g() {
        if (Build.VERSION.SDK_INT >= 29) {
            return androidx.compose.ui.graphics.o0.a(this.f35497a);
        }
        return -1L;
    }

    @Override // androidx.compose.ui.node.y1
    public void h(@qd.l o0.e eVar, boolean z10) {
        if (z10) {
            this.f35505i.f(this.f35508l, eVar);
        } else {
            this.f35505i.d(this.f35508l, eVar);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void invalidate() {
        if (this.f35500d || this.f35502f) {
            return;
        }
        this.f35497a.invalidate();
        v(true);
    }

    @Override // androidx.compose.ui.node.y1
    public long j(long j10, boolean z10) {
        return z10 ? this.f35505i.g(this.f35508l, j10) : this.f35505i.e(this.f35508l, j10);
    }

    @Override // androidx.compose.ui.node.y1
    public void k(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.f35508l.Q(androidx.compose.ui.graphics.s5.k(this.f35507k) * i10);
        this.f35508l.R(androidx.compose.ui.graphics.s5.l(this.f35507k) * i11);
        u1 u1Var = this.f35508l;
        if (u1Var.W(u1Var.H(), this.f35508l.e(), this.f35508l.H() + i10, this.f35508l.e() + i11)) {
            this.f35508l.S(this.f35501e.b());
            invalidate();
            this.f35505i.c();
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void l(float f10) {
        this.f35510n = f10;
    }

    @Override // androidx.compose.ui.node.y1
    public boolean m(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j10));
        if (this.f35508l.d()) {
            return 0.0f <= fIntBitsToFloat && fIntBitsToFloat < ((float) this.f35508l.getWidth()) && 0.0f <= fIntBitsToFloat2 && fIntBitsToFloat2 < ((float) this.f35508l.getHeight());
        }
        if (this.f35508l.M()) {
            return this.f35501e.f(j10);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.y1
    public void n(@qd.l androidx.compose.ui.graphics.e5 e5Var) {
        Function0<Unit> function0;
        int iW = e5Var.w() | this.f35509m;
        int i10 = iW & 4096;
        if (i10 != 0) {
            this.f35507k = e5Var.b8();
        }
        boolean z10 = this.f35508l.M() && !this.f35501e.e();
        if ((iW & 1) != 0) {
            this.f35508l.A(e5Var.C());
        }
        if ((iW & 2) != 0) {
            this.f35508l.D(e5Var.I());
        }
        if ((iW & 4) != 0) {
            this.f35508l.setAlpha(e5Var.getAlpha());
        }
        if ((iW & 8) != 0) {
            this.f35508l.F(e5Var.v());
        }
        if ((iW & 16) != 0) {
            this.f35508l.n(e5Var.u());
        }
        if ((iW & 32) != 0) {
            this.f35508l.o(e5Var.f0());
        }
        if ((iW & 64) != 0) {
            this.f35508l.Z(androidx.compose.ui.graphics.j2.t(e5Var.k0()));
        }
        if ((iW & 128) != 0) {
            this.f35508l.b0(androidx.compose.ui.graphics.j2.t(e5Var.N()));
        }
        if ((iW & 1024) != 0) {
            this.f35508l.t(e5Var.y());
        }
        if ((iW & 256) != 0) {
            this.f35508l.r(e5Var.E());
        }
        if ((iW & 512) != 0) {
            this.f35508l.s(e5Var.x());
        }
        if ((iW & 2048) != 0) {
            this.f35508l.q(e5Var.p());
        }
        if (i10 != 0) {
            this.f35508l.Q(androidx.compose.ui.graphics.s5.k(this.f35507k) * this.f35508l.getWidth());
            this.f35508l.R(androidx.compose.ui.graphics.s5.l(this.f35507k) * this.f35508l.getHeight());
        }
        boolean z11 = e5Var.d() && e5Var.w4() != androidx.compose.ui.graphics.w4.a();
        if ((iW & 24576) != 0) {
            this.f35508l.T(z11);
            this.f35508l.l(e5Var.d() && e5Var.w4() == androidx.compose.ui.graphics.w4.a());
        }
        if ((131072 & iW) != 0) {
            this.f35508l.B(e5Var.m());
        }
        if ((262144 & iW) != 0) {
            this.f35508l.k(e5Var.g());
        }
        if ((524288 & iW) != 0) {
            this.f35508l.f(e5Var.h());
        }
        if ((32768 & iW) != 0) {
            this.f35508l.K(e5Var.V());
        }
        boolean zH = this.f35501e.h(e5Var.z(), e5Var.getAlpha(), z11, e5Var.f0(), e5Var.e());
        if (this.f35501e.c()) {
            this.f35508l.S(this.f35501e.b());
        }
        boolean z12 = z11 && !this.f35501e.e();
        if (z10 != z12 || (z12 && zH)) {
            invalidate();
        } else {
            w();
        }
        if (!this.f35503g && this.f35508l.c0() > 0.0f && (function0 = this.f35499c) != null) {
            function0.invoke();
        }
        if ((iW & 7963) != 0) {
            this.f35505i.c();
        }
        this.f35509m = e5Var.w();
    }

    @Override // androidx.compose.ui.node.y1
    public float o() {
        return this.f35510n;
    }

    @Override // androidx.compose.ui.node.y1
    public void p(@qd.l float[] fArr) {
        float[] fArrA = this.f35505i.a(this.f35508l);
        if (fArrA != null) {
            androidx.compose.ui.graphics.v3.w(fArr, fArrA);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void q(long j10) {
        int iH = this.f35508l.H();
        int iE = this.f35508l.e();
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (iH == i10 && iE == i11) {
            return;
        }
        if (iH != i10) {
            this.f35508l.P(i10 - iH);
        }
        if (iE != i11) {
            this.f35508l.w(i11 - iE);
        }
        w();
        this.f35505i.c();
    }

    @Override // androidx.compose.ui.node.y1
    public void r() {
        if (this.f35500d || !this.f35508l.a()) {
            androidx.compose.ui.graphics.d4 d4VarD = (!this.f35508l.M() || this.f35501e.e()) ? null : this.f35501e.d();
            Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2 = this.f35498b;
            if (function2 != null) {
                this.f35508l.a0(this.f35506j, d4VarD, new d(function2));
            }
            v(false);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public boolean s() {
        return this.f35511o;
    }

    @qd.l
    public final AndroidComposeView u() {
        return this.f35497a;
    }
}