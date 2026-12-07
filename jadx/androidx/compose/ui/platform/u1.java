package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DeviceRenderNode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H&¢\u0006\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u0010\b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u0010\t\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00102R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u0014\u0010\u000b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00102R\u0014\u00107\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00102R\u0014\u00109\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00102R\u001c\u0010?\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010B\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\u001c\u0010E\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R\u001c\u0010H\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R\u001c\u0010K\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010<\"\u0004\bJ\u0010>R\u001c\u0010N\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u00102\"\u0004\bM\u0010\u0011R\u001c\u0010Q\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bO\u00102\"\u0004\bP\u0010\u0011R\u001c\u0010T\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bR\u0010<\"\u0004\bS\u0010>R\u001c\u0010W\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bU\u0010<\"\u0004\bV\u0010>R\u001c\u0010Z\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bX\u0010<\"\u0004\bY\u0010>R\u001c\u0010]\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u0010<\"\u0004\b\\\u0010>R\u001c\u0010`\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\b^\u0010<\"\u0004\b_\u0010>R\u001c\u0010c\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\ba\u0010<\"\u0004\bb\u0010>R\u001c\u0010h\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u0010k\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u0010e\"\u0004\bj\u0010gR\u001c\u0010n\u001a\u00020:8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010<\"\u0004\bm\u0010>R\u001e\u0010t\u001a\u0004\u0018\u00010o8&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001c\u0010x\u001a\u00020u8&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u00102\"\u0004\bw\u0010\u0011R\u001e\u0010~\u001a\u0004\u0018\u00010y8&@&X¦\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010eR \u0010\u0084\u0001\u001a\u00030\u0081\u00018&@&X¦\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u00102\"\u0005\b\u0083\u0001\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0085\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/u1;", "", "Landroid/graphics/Outline;", "outline", "", "S", "(Landroid/graphics/Outline;)V", "", "left", "top", "right", "bottom", "", "W", "(IIII)Z", "offset", "P", "(I)V", "w", "Landroidx/compose/ui/graphics/a2;", "canvasHolder", "Landroidx/compose/ui/graphics/d4;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z1;", "drawBlock", "a0", "(Landroidx/compose/ui/graphics/a2;Landroidx/compose/ui/graphics/d4;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "O", "(Landroid/graphics/Matrix;)V", "U", "Landroid/graphics/Canvas;", "canvas", "j", "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "N", "(Z)Z", "Landroidx/compose/ui/platform/v1;", "L", "()Landroidx/compose/ui/platform/v1;", "c", "()V", "", "i", "()J", "uniqueId", "H", "()I", "e", "G", "b", "getWidth", "width", "getHeight", "height", "", "C", "()F", "A", "(F)V", "scaleX", "I", "D", "scaleY", "v", "F", "translationX", "u", "n", "translationY", "c0", "o", "elevation", "X", "Z", "ambientShadowColor", "Y", "b0", "spotShadowColor", "y", "t", "rotationZ", "E", "r", "rotationX", "x", "s", "rotationY", "p", "q", "cameraDistance", "z", "Q", "pivotX", "J", "R", "pivotY", "M", "()Z", "T", "(Z)V", "clipToOutline", "d", "l", "clipToBounds", "getAlpha", "setAlpha", "alpha", "Landroidx/compose/ui/graphics/x4;", "m", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "Landroidx/compose/ui/graphics/n1;", "h", "f", "blendMode", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "a", "hasDisplayList", "Landroidx/compose/ui/graphics/y2;", "V", "K", "compositingStrategy", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface u1 {
    void A(float f10);

    void B(@qd.m androidx.compose.ui.graphics.x4 x4Var);

    float C();

    void D(float f10);

    float E();

    void F(float f10);

    int G();

    int H();

    float I();

    float J();

    void K(int i10);

    @qd.l
    v1 L();

    boolean M();

    boolean N(boolean z10);

    void O(@qd.l Matrix matrix);

    void P(int i10);

    void Q(float f10);

    void R(float f10);

    void S(@qd.m Outline outline);

    void T(boolean z10);

    void U(@qd.l Matrix matrix);

    int V();

    boolean W(int i10, int i11, int i12, int i13);

    int X();

    int Y();

    void Z(int i10);

    boolean a();

    void a0(@qd.l androidx.compose.ui.graphics.a2 a2Var, @qd.m androidx.compose.ui.graphics.d4 d4Var, @qd.l Function1<? super androidx.compose.ui.graphics.z1, Unit> function1);

    int b();

    void b0(int i10);

    void c();

    float c0();

    boolean d();

    int e();

    void f(int i10);

    @qd.m
    androidx.compose.ui.graphics.i2 g();

    float getAlpha();

    int getHeight();

    int getWidth();

    int h();

    long i();

    void j(@qd.l Canvas canvas);

    void k(@qd.m androidx.compose.ui.graphics.i2 i2Var);

    void l(boolean z10);

    @qd.m
    androidx.compose.ui.graphics.x4 m();

    void n(float f10);

    void o(float f10);

    float p();

    void q(float f10);

    void r(float f10);

    void s(float f10);

    void setAlpha(float f10);

    void t(float f10);

    float u();

    float v();

    void w(int i10);

    float x();

    float y();

    float z();
}