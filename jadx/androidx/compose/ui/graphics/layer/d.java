package androidx.compose.ui.graphics.layer;

import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.x4;
import androidx.compose.ui.graphics.z1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b`\u0018\u0000 v2\u00020\u0001:\u0001vJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H&¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&R\u001c\u0010/\u001a\u00020*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u00104\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010&\"\u0004\b2\u00103R\u001c\u0010:\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010>\u001a\u00020;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010,\"\u0004\b=\u0010.R\u001e\u0010D\u001a\u0004\u0018\u00010?8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010G\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bE\u00107\"\u0004\bF\u00109R\u001c\u0010J\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bH\u00107\"\u0004\bI\u00109R\u001c\u0010M\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bK\u00107\"\u0004\bL\u00109R\u001c\u0010P\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u00107\"\u0004\bO\u00109R\u001c\u0010S\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u00107\"\u0004\bR\u00109R\u001c\u0010W\u001a\u00020T8&@&X¦\u000e¢\u0006\f\u001a\u0004\bU\u0010&\"\u0004\bV\u00103R\u001c\u0010Z\u001a\u00020T8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010&\"\u0004\bY\u00103R\u001c\u0010]\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u00107\"\u0004\b\\\u00109R\u001c\u0010_\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u00107\"\u0004\b^\u00109R\u001c\u0010a\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u00107\"\u0004\b`\u00109R\u001c\u0010d\u001a\u0002058&@&X¦\u000e¢\u0006\f\u001a\u0004\bb\u00107\"\u0004\bc\u00109R\u001c\u0010j\u001a\u00020e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001e\u0010p\u001a\u0004\u0018\u00010k8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001c\u0010s\u001a\u00020e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bq\u0010g\"\u0004\br\u0010iR\u0014\u0010u\u001a\u00020e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010gR\u0014\u0010w\u001a\u00020e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010gø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006xÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/layer/d;", "", "", "x", "y", "Landroidx/compose/ui/unit/v;", "size", "", "H", "(IIJ)V", "Landroid/graphics/Outline;", "outline", "outlineSize", "o", "(Landroid/graphics/Outline;J)V", "Landroidx/compose/ui/graphics/z1;", "canvas", "w", "(Landroidx/compose/ui/graphics/z1;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/c;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "Lkotlin/ExtensionFunctionType;", "block", "z", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/graphics/layer/c;Lkotlin/jvm/functions/Function1;)V", "c", "()V", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "", "e", "()J", "layerId", "L", "ownerId", "Landroidx/compose/ui/graphics/layer/b;", "G", "()I", "O", "(I)V", "compositingStrategy", "Lo0/g;", "J", "M", "(J)V", "pivotOffset", "", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "Landroidx/compose/ui/graphics/n1;", "h", "f", "blendMode", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "C", "A", "scaleX", "I", "D", "scaleY", "v", "F", "translationX", "u", "n", "translationY", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "k0", "m0", "ambientShadowColor", "N", "o0", "spotShadowColor", "E", "r", "rotationX", "s", "rotationY", "t", "rotationZ", "p", "q", "cameraDistance", "", "d", "()Z", "Q", "(Z)V", "clip", "Landroidx/compose/ui/graphics/x4;", "m", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "i", "K", "isInvalidated", "l", "supportsSoftwareRendering", "a", "hasDisplayList", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f32630a = a.f32631a;

    /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/layer/d$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "DefaultDrawBlock", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32631a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f32632b = C0235a.f32633b;

        /* JADX INFO: renamed from: androidx.compose.ui.graphics.layer.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidGraphicsLayer.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0235a extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0235a f32633b = new C0235a(1);

            C0235a() {
                super(1);
            }

            public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
                h2.f32494b.getClass();
                androidx.compose.ui.graphics.drawscope.f.e5(fVar, h2.j(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
                d(fVar);
                return Unit.f107790a;
            }
        }

        private a() {
        }

        @qd.l
        public final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> a() {
            return f32632b;
        }
    }

    void A(float f10);

    void B(@qd.m x4 x4Var);

    float C();

    void D(float f10);

    float E();

    void F(float f10);

    int G();

    void H(int i10, int i11, long j10);

    float I();

    long J();

    void K(boolean z10);

    long L();

    void M(long j10);

    long N();

    void O(int i10);

    void Q(boolean z10);

    void U(float f10);

    default boolean a() {
        return true;
    }

    void c();

    boolean d();

    long e();

    void f(int i10);

    float f0();

    @qd.m
    i2 g();

    float getAlpha();

    int h();

    boolean i();

    @qd.l
    Matrix j();

    void k(@qd.m i2 i2Var);

    long k0();

    default boolean l() {
        return false;
    }

    @qd.m
    x4 m();

    void m0(long j10);

    void n(float f10);

    void o(@qd.m Outline outline, long j10);

    void o0(long j10);

    float p();

    void q(float f10);

    void r(float f10);

    void s(float f10);

    void setAlpha(float f10);

    void t(float f10);

    float u();

    float v();

    void w(@qd.l z1 z1Var);

    float x();

    float y();

    void z(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l c cVar, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1);
}