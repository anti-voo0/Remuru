package androidx.compose.ui.platform;

import android.os.Build;
import androidx.compose.ui.graphics.y2;
import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GraphicsLayerOwnerLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u00128\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010(J!\u0010,\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u0010\u0016J\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\u0016J\u001f\u00103\u001a\u00020!2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020#H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u000f2\u0006\u00106\u001a\u0002052\u0006\u00102\u001a\u00020#H\u0016¢\u0006\u0004\b7\u00108JW\u00109\u001a\u00020\u000f28\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010=R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010?R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010BRJ\u0010\u0010\u001a6\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010CR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR$\u0010R\u001a\u00020#2\u0006\u0010O\u001a\u00020#8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b3\u0010I\"\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u001e\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010[R\u0016\u0010^\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010]R\u0016\u0010a\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010GR\u0018\u0010d\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010cR\u0016\u0010e\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010IR\u0016\u0010f\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010IR\u0016\u0010h\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010IR\"\u0010n\u001a\u00020i8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\b`\u0010l\"\u0004\bW\u0010mR\"\u0010p\u001a\u00020#8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010I\u001a\u0004\bg\u0010o\"\u0004\bF\u0010QR\u0016\u0010q\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010IR%\u0010v\u001a\u0013\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000f0r¢\u0006\u0002\bt8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010uR\u0014\u0010y\u001a\u00020w8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010xR\u0014\u0010z\u001a\u00020w8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010xR\u0014\u0010{\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u001a¨\u0006|"}, d2 = {"Landroidx/compose/ui/platform/c2;", "Landroidx/compose/ui/node/y1;", "Landroidx/compose/ui/layout/t;", "Landroidx/compose/ui/graphics/layer/c;", "graphicsLayer", "Landroidx/compose/ui/graphics/f3;", "context", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/z1;", "Lkotlin/ParameterName;", "name", "canvas", "parentLayer", "", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/graphics/f3;Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "x", "()V", "z", "Landroidx/compose/ui/graphics/v3;", "v", "()[F", "u", "y", "Landroidx/compose/ui/graphics/e5;", "scope", "n", "(Landroidx/compose/ui/graphics/e5;)V", "Lo0/g;", "position", "", "m", "(J)Z", "Landroidx/compose/ui/unit/r;", "q", "(J)V", "Landroidx/compose/ui/unit/v;", "size", "k", "d", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/layer/c;)V", "r", "invalidate", "destroy", "point", "inverse", "j", "(JZ)J", "Lo0/e;", "rect", "h", "(Lo0/e;Z)V", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "matrix", "a", "([F)V", "p", "Landroidx/compose/ui/graphics/layer/c;", "b", "Landroidx/compose/ui/graphics/f3;", "Landroidx/compose/ui/platform/AndroidComposeView;", "Lkotlin/jvm/functions/Function2;", "e", "Lkotlin/jvm/functions/Function0;", "f", "J", "g", "Z", "isDestroyed", "[F", "matrixCache", "i", "inverseMatrixCache", "value", "w", "(Z)V", "isDirty", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "l", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/drawscope/a;", "Landroidx/compose/ui/graphics/drawscope/a;", "", "I", "mutatedFields", "Landroidx/compose/ui/graphics/s5;", "o", "transformOrigin", "Landroidx/compose/ui/graphics/y3;", "Landroidx/compose/ui/graphics/y3;", "outline", "isMatrixDirty", "isInverseMatrixDirty", "s", "isIdentity", "", "t", "F", "()F", "(F)V", "frameRate", "()Z", "isFrameRateFromParent", "drawnWithEnabledZ", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "recordLambda", "", "()J", "layerId", "ownerViewId", "underlyingMatrix", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Matrix.kt\nandroidx/compose/ui/graphics/Matrix\n*L\n1#1,435:1\n30#2:436\n30#2:469\n80#3:437\n85#3:439\n90#3:441\n53#3,3:443\n60#3:447\n70#3:450\n85#3:453\n90#3:455\n53#3,3:457\n80#3:470\n60#3:478\n70#3:482\n54#4:438\n59#4:440\n54#4:452\n59#4:454\n30#5:442\n30#5:456\n278#5:475\n65#6:446\n69#6:449\n71#6:476\n65#6:477\n73#6:480\n69#6:481\n23#7:448\n23#7:451\n23#7:479\n78#8,5:460\n103#8,4:465\n1#9:471\n49#10:472\n52#10,2:473\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer\n*L\n63#1:436\n358#1:469\n63#1:437\n145#1:439\n146#1:441\n144#1:443,3\n222#1:447\n223#1:450\n270#1:453\n271#1:455\n269#1:457,3\n358#1:470\n411#1:478\n411#1:482\n145#1:438\n146#1:440\n270#1:452\n271#1:454\n144#1:442\n269#1:456\n412#1:475\n222#1:446\n223#1:449\n411#1:476\n411#1:477\n411#1:480\n411#1:481\n222#1:448\n223#1:451\n411#1:479\n335#1:460,5\n338#1:465,4\n391#1:472\n403#1:473,2\n*E\n"})
public final class c2 implements androidx.compose.ui.node.y1, androidx.compose.ui.layout.t {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f35179x = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.graphics.layer.c f35180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.f3 f35181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final AndroidComposeView f35182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> f35183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f35184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35186g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private float[] f35188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35189j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f35193n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35194o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.y3 f35195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f35196q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f35197r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f35198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f35199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f35200u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f35201v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f35202w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final float[] f35187h = androidx.compose.ui.graphics.v3.c(null, 1, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f35190k = androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f35191l = androidx.compose.ui.unit.x.Ltr;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.a f35192m = new androidx.compose.ui.graphics.drawscope.a();

    /* JADX INFO: compiled from: GraphicsLayerOwnerLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nGraphicsLayerOwnerLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,435:1\n233#2:436\n1#3:437\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerOwnerLayer.android.kt\nandroidx/compose/ui/platform/GraphicsLayerOwnerLayer$recordLambda$1\n*L\n280#1:436\n*E\n"})
    static final class a extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {
        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            c2 c2Var = c2.this;
            androidx.compose.ui.graphics.z1 z1VarG = fVar.j5().g();
            Function2 function2 = c2Var.f35183d;
            if (function2 != null) {
                function2.invoke(z1VarG, fVar.j5().i());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    public c2(@qd.l androidx.compose.ui.graphics.layer.c cVar, @qd.m androidx.compose.ui.graphics.f3 f3Var, @qd.l AndroidComposeView androidComposeView, @qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        this.f35180a = cVar;
        this.f35181b = f3Var;
        this.f35182c = androidComposeView;
        this.f35183d = function2;
        this.f35184e = function0;
        long j10 = Integer.MAX_VALUE;
        this.f35185f = (j10 & 4294967295L) | (j10 << 32);
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35194o = androidx.compose.ui.graphics.s5.a();
        this.f35198s = true;
        this.f35202w = new a();
    }

    private final float[] u() {
        float[] fArrC = this.f35188i;
        if (fArrC == null) {
            fArrC = androidx.compose.ui.graphics.v3.c(null, 1, null);
            this.f35188i = fArrC;
        }
        if (!this.f35197r) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.f35197r = false;
        y();
        float[] fArr = this.f35187h;
        if (this.f35198s) {
            return fArr;
        }
        if (p2.a(fArr, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] v() {
        y();
        return this.f35187h;
    }

    private final void w(boolean z10) {
        if (z10 != this.f35189j) {
            this.f35189j = z10;
            this.f35182c.B2(this, z10);
        }
    }

    private final void x() {
        a6.f35115a.a(this.f35182c);
    }

    private final void y() {
        if (this.f35196q) {
            androidx.compose.ui.graphics.layer.c cVar = this.f35180a;
            long jB = (cVar.x() & 9223372034707292159L) == o0.d.f114479d ? o0.o.b(androidx.compose.ui.unit.w.h(this.f35185f)) : cVar.x();
            androidx.compose.ui.graphics.v3.o(this.f35187h, Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), cVar.I(), cVar.J(), 0.0f, cVar.z(), cVar.A(), cVar.B(), cVar.C(), cVar.D(), 0.0f, 1040, null);
            this.f35196q = false;
            this.f35198s = androidx.compose.ui.graphics.w3.b(this.f35187h);
        }
    }

    private final void z() {
        Function0<Unit> function0;
        androidx.compose.ui.graphics.y3 y3Var = this.f35195p;
        if (y3Var == null) {
            return;
        }
        androidx.compose.ui.graphics.layer.e.b(this.f35180a, y3Var);
        if (Build.VERSION.SDK_INT < 33) {
            if (((y3Var instanceof y3.a) || ((y3Var instanceof y3.c) && !o0.m.q(((y3.c) y3Var).b()))) && (function0 = this.f35184e) != null) {
                function0.invoke();
            }
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void a(@qd.l float[] fArr) {
        y();
        androidx.compose.ui.graphics.v3.w(fArr, this.f35187h);
    }

    @Override // androidx.compose.ui.node.y1
    @qd.l
    public float[] b() {
        y();
        return this.f35187h;
    }

    @Override // androidx.compose.ui.node.y1
    public void c(@qd.l Function2<? super androidx.compose.ui.graphics.z1, ? super androidx.compose.ui.graphics.layer.c, Unit> function2, @qd.l Function0<Unit> function0) {
        androidx.compose.ui.graphics.f3 f3Var = this.f35181b;
        if (f3Var == null) {
            throw androidx.compose.ui.autofill.a.a("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f35180a.K()) {
            u0.a.g("layer should have been released before reuse");
        }
        this.f35180a = f3Var.b();
        this.f35186g = false;
        this.f35183d = function2;
        this.f35184e = function0;
        this.f35196q = false;
        this.f35197r = false;
        this.f35198s = true;
        androidx.compose.ui.graphics.v3.m(this.f35187h);
        float[] fArr = this.f35188i;
        if (fArr != null) {
            androidx.compose.ui.graphics.v3.m(fArr);
        }
        androidx.compose.ui.graphics.s5.f32902b.getClass();
        this.f35194o = androidx.compose.ui.graphics.s5.a();
        this.f35201v = false;
        long j10 = Integer.MAX_VALUE;
        this.f35185f = (j10 & 4294967295L) | (j10 << 32);
        this.f35195p = null;
        this.f35193n = 0;
    }

    @Override // androidx.compose.ui.node.y1
    public void d(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.m androidx.compose.ui.graphics.layer.c cVar) {
        r();
        this.f35201v = this.f35180a.E() > 0.0f;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = this.f35192m.j5();
        dVarJ5.l(z1Var);
        dVarJ5.k(cVar);
        androidx.compose.ui.graphics.layer.e.a(this.f35192m, this.f35180a);
    }

    @Override // androidx.compose.ui.node.y1
    public void destroy() {
        this.f35199t = 0.0f;
        this.f35200u = false;
        this.f35183d = null;
        this.f35184e = null;
        this.f35186g = true;
        w(false);
        androidx.compose.ui.graphics.f3 f3Var = this.f35181b;
        if (f3Var != null) {
            f3Var.c(this.f35180a);
            this.f35182c.H2(this);
        }
    }

    @Override // androidx.compose.ui.layout.t
    public long e() {
        return this.f35180a.u();
    }

    @Override // androidx.compose.ui.node.y1
    public void f(boolean z10) {
        this.f35200u = z10;
    }

    @Override // androidx.compose.ui.layout.t
    public long g() {
        return this.f35180a.w();
    }

    @Override // androidx.compose.ui.node.y1
    public void h(@qd.l o0.e eVar, boolean z10) {
        float[] fArrU;
        if (z10) {
            fArrU = u();
        } else {
            y();
            fArrU = this.f35187h;
        }
        if (this.f35198s) {
            return;
        }
        if (fArrU == null) {
            eVar.B(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            androidx.compose.ui.graphics.v3.l(fArrU, eVar);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void invalidate() {
        if (this.f35189j || this.f35186g) {
            return;
        }
        this.f35182c.invalidate();
        w(true);
    }

    @Override // androidx.compose.ui.node.y1
    public long j(long j10, boolean z10) {
        float[] fArrU;
        if (z10) {
            fArrU = u();
            if (fArrU == null) {
                o0.g.f114490b.getClass();
                return o0.g.f114492d;
            }
        } else {
            y();
            fArrU = this.f35187h;
        }
        return this.f35198s ? j10 : androidx.compose.ui.graphics.v3.j(fArrU, j10);
    }

    @Override // androidx.compose.ui.node.y1
    public void k(long j10) {
        if (androidx.compose.ui.unit.v.h(j10, this.f35185f)) {
            return;
        }
        if (this.f35182c.s2()) {
            AndroidComposeView androidComposeView = this.f35182c;
            androidx.compose.ui.t.f36138b.getClass();
            androidComposeView.B0(androidx.compose.ui.t.f36141e);
        }
        this.f35185f = j10;
        invalidate();
    }

    @Override // androidx.compose.ui.node.y1
    public void l(float f10) {
        this.f35199t = f10;
    }

    @Override // androidx.compose.ui.node.y1
    public boolean m(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (this.f35180a.p()) {
            return u4.c(this.f35180a.v(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.y1
    public void n(@qd.l androidx.compose.ui.graphics.e5 e5Var) {
        int iB;
        Function0<Unit> function0;
        int iW = e5Var.w() | this.f35193n;
        this.f35191l = e5Var.o();
        this.f35190k = e5Var.i();
        int i10 = iW & 4096;
        if (i10 != 0) {
            this.f35194o = e5Var.b8();
        }
        if ((iW & 1) != 0) {
            this.f35180a.n0(e5Var.C());
        }
        if ((iW & 2) != 0) {
            this.f35180a.o0(e5Var.I());
        }
        if ((iW & 4) != 0) {
            this.f35180a.V(e5Var.getAlpha());
        }
        if ((iW & 8) != 0) {
            this.f35180a.t0(e5Var.v());
        }
        if ((iW & 16) != 0) {
            this.f35180a.u0(e5Var.u());
        }
        if ((iW & 32) != 0) {
            this.f35180a.p0(e5Var.f0());
            if (e5Var.f0() > 0.0f && !this.f35201v && (function0 = this.f35184e) != null) {
                function0.invoke();
            }
        }
        if ((iW & 64) != 0) {
            this.f35180a.W(e5Var.k0());
        }
        if ((iW & 128) != 0) {
            this.f35180a.r0(e5Var.N());
        }
        if ((iW & 1024) != 0) {
            this.f35180a.k0(e5Var.y());
        }
        if ((iW & 256) != 0) {
            this.f35180a.i0(e5Var.E());
        }
        if ((iW & 512) != 0) {
            this.f35180a.j0(e5Var.x());
        }
        if ((iW & 2048) != 0) {
            this.f35180a.Y(e5Var.p());
        }
        if (i10 != 0) {
            long j10 = this.f35194o;
            androidx.compose.ui.graphics.s5.f32902b.getClass();
            if (androidx.compose.ui.graphics.s5.i(j10, androidx.compose.ui.graphics.s5.a())) {
                androidx.compose.ui.graphics.layer.c cVar = this.f35180a;
                o0.g.f114490b.getClass();
                cVar.d0(o0.g.f114493e);
            } else {
                this.f35180a.d0((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.s5.l(this.f35194o) * ((int) (this.f35185f & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.s5.k(this.f35194o) * ((int) (this.f35185f >> 32)))) << 32));
            }
        }
        if ((iW & 16384) != 0) {
            this.f35180a.Z(e5Var.d());
        }
        if ((131072 & iW) != 0) {
            this.f35180a.h0(e5Var.m());
        }
        if ((262144 & iW) != 0) {
            this.f35180a.a0(e5Var.g());
        }
        if ((524288 & iW) != 0) {
            this.f35180a.X(e5Var.h());
        }
        if ((32768 & iW) != 0) {
            androidx.compose.ui.graphics.layer.c cVar2 = this.f35180a;
            int iV = e5Var.V();
            y2.a aVar = androidx.compose.ui.graphics.y2.f33479b;
            aVar.getClass();
            if (iV == androidx.compose.ui.graphics.y2.a()) {
                androidx.compose.ui.graphics.layer.b.f32593b.getClass();
                iB = androidx.compose.ui.graphics.layer.b.a();
            } else {
                aVar.getClass();
                if (iV == androidx.compose.ui.graphics.y2.c()) {
                    androidx.compose.ui.graphics.layer.b.f32593b.getClass();
                    iB = androidx.compose.ui.graphics.layer.b.c();
                } else {
                    aVar.getClass();
                    if (iV != androidx.compose.ui.graphics.y2.b()) {
                        throw new IllegalStateException("Not supported composition strategy");
                    }
                    androidx.compose.ui.graphics.layer.b.f32593b.getClass();
                    iB = androidx.compose.ui.graphics.layer.b.b();
                }
            }
            cVar2.b0(iB);
        }
        boolean z10 = true;
        if ((iW & 7963) != 0) {
            this.f35196q = true;
            this.f35197r = true;
        }
        if (Intrinsics.g(this.f35195p, e5Var.z())) {
            z10 = false;
        } else {
            this.f35195p = e5Var.z();
            z();
        }
        this.f35193n = e5Var.w();
        if (iW != 0 || z10) {
            x();
            if (this.f35182c.s2()) {
                this.f35182c.B0(this.f35199t);
            }
        }
    }

    @Override // androidx.compose.ui.node.y1
    public float o() {
        return this.f35199t;
    }

    @Override // androidx.compose.ui.node.y1
    public void p(@qd.l float[] fArr) {
        float[] fArrU = u();
        if (fArrU != null) {
            androidx.compose.ui.graphics.v3.w(fArr, fArrU);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public void q(long j10) {
        if (this.f35182c.s2()) {
            AndroidComposeView androidComposeView = this.f35182c;
            androidx.compose.ui.t.f36138b.getClass();
            androidComposeView.B0(androidx.compose.ui.t.f36141e);
        }
        this.f35180a.s0(j10);
        x();
    }

    @Override // androidx.compose.ui.node.y1
    public void r() {
        if (this.f35182c.s2()) {
            float f10 = this.f35199t;
            if (f10 != 0.0f) {
                this.f35182c.B0(f10);
            }
        }
        if (this.f35189j) {
            long j10 = this.f35194o;
            androidx.compose.ui.graphics.s5.f32902b.getClass();
            if (!androidx.compose.ui.graphics.s5.i(j10, androidx.compose.ui.graphics.s5.a()) && !androidx.compose.ui.unit.v.h(this.f35180a.F(), this.f35185f)) {
                androidx.compose.ui.graphics.layer.c cVar = this.f35180a;
                float fK = androidx.compose.ui.graphics.s5.k(this.f35194o) * ((int) (this.f35185f >> 32));
                cVar.d0((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.s5.l(this.f35194o) * ((int) (this.f35185f & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fK) << 32));
            }
            this.f35180a.P(this.f35190k, this.f35191l, this.f35185f, this.f35202w);
            w(false);
        }
    }

    @Override // androidx.compose.ui.node.y1
    public boolean s() {
        return this.f35200u;
    }
}