package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: AndroidPaint.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0005R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0015\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R.\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010(\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010-\u001a\u00020)2\u0006\u0010\u001b\u001a\u00020)8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b\t\u0010,R$\u0010/\u001a\u00020.2\u0006\u0010/\u001a\u00020.8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00108\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010<\u001a\u0002092\u0006\u0010\u001b\u001a\u0002098V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u00105\"\u0004\b;\u00107R$\u0010?\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b=\u0010%\"\u0004\b>\u0010'R$\u0010A\u001a\u00020@2\u0006\u0010\u001b\u001a\u00020@8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0017\u00105\"\u0004\b\u000e\u00107R$\u0010D\u001a\u00020B2\u0006\u0010\u001b\u001a\u00020B8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u00105\"\u0004\b\u001c\u00107R$\u0010G\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020#8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010%\"\u0004\bF\u0010'R$\u0010J\u001a\u00020H2\u0006\u0010\u001b\u001a\u00020H8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bI\u00105\"\u0004\b\u0013\u00107R4\u0010O\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00122\u000e\u0010\u001b\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010T\u001a\u0004\u0018\u00010\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u00168V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"Landroidx/compose/ui/graphics/t0;", "Landroidx/compose/ui/graphics/a4;", "Landroid/graphics/Paint;", "internalPaint", "<init>", "(Landroid/graphics/Paint;)V", "()V", "m", "()Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "w", "x", "Landroidx/compose/ui/graphics/n1;", "b", "I", "_blendMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "Landroid/graphics/Shader;", "internalShader", "Landroidx/compose/ui/graphics/i2;", "d", "Landroidx/compose/ui/graphics/i2;", "internalColorFilter", "Landroidx/compose/ui/graphics/e4;", "value", "e", "Landroidx/compose/ui/graphics/e4;", "t", "()Landroidx/compose/ui/graphics/e4;", "s", "(Landroidx/compose/ui/graphics/e4;)V", "pathEffect", "", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "", "p", "()Z", "(Z)V", "isAntiAlias", "Landroidx/compose/ui/graphics/h2;", "color", "l", "()J", "R", "(J)V", "h", "()I", "f", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/c4;", "r", "q", "style", "getStrokeWidth", "setStrokeWidth", "strokeWidth", "Landroidx/compose/ui/graphics/n5;", "strokeCap", "Landroidx/compose/ui/graphics/o5;", "i", "strokeJoin", "j", "o", "strokeMiterLimit", "Landroidx/compose/ui/graphics/c3;", "v", "filterQuality", "n", "()Landroid/graphics/Shader;", "u", "(Landroid/graphics/Shader;)V", "shader", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class t0 implements a4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32964f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Paint f32965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f32966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Shader f32967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private i2 f32968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private e4 f32969e;

    public t0(@qd.l Paint paint) {
        this.f32965a = paint;
        n1.f32781b.getClass();
        this.f32966b = n1.f32785f;
    }

    @Override // androidx.compose.ui.graphics.a4
    public void R(long j10) {
        u0.r(this.f32965a, j10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void a(boolean z10) {
        this.f32965a.setAntiAlias(z10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void b(int i10) {
        u0.w(this.f32965a, i10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void c(int i10) {
        u0.t(this.f32965a, i10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public int d() {
        return u0.i(this.f32965a);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void e(int i10) {
        u0.x(this.f32965a, i10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void f(int i10) {
        if (this.f32966b == i10) {
            return;
        }
        this.f32966b = i10;
        u0.q(this.f32965a, i10);
    }

    @Override // androidx.compose.ui.graphics.a4
    @qd.m
    public i2 g() {
        return this.f32968d;
    }

    @Override // androidx.compose.ui.graphics.a4
    public float getAlpha() {
        return u0.d(this.f32965a);
    }

    @Override // androidx.compose.ui.graphics.a4
    public float getStrokeWidth() {
        return this.f32965a.getStrokeWidth();
    }

    @Override // androidx.compose.ui.graphics.a4
    public int h() {
        return this.f32966b;
    }

    @Override // androidx.compose.ui.graphics.a4
    public int i() {
        return u0.j(this.f32965a);
    }

    @Override // androidx.compose.ui.graphics.a4
    public float j() {
        return this.f32965a.getStrokeMiter();
    }

    @Override // androidx.compose.ui.graphics.a4
    public void k(@qd.m i2 i2Var) {
        this.f32968d = i2Var;
        u0.s(this.f32965a, i2Var);
    }

    @Override // androidx.compose.ui.graphics.a4
    public long l() {
        return u0.f(this.f32965a);
    }

    @Override // androidx.compose.ui.graphics.a4
    @Deprecated(message = "Use [nativePaint] extension instead", replaceWith = @ReplaceWith(expression = "nativePaint", imports = {}))
    @qd.l
    public Paint m() {
        return this.f32965a;
    }

    @Override // androidx.compose.ui.graphics.a4
    @qd.m
    public Shader n() {
        return this.f32967c;
    }

    @Override // androidx.compose.ui.graphics.a4
    public void o(float f10) {
        this.f32965a.setStrokeMiter(f10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public boolean p() {
        return this.f32965a.isAntiAlias();
    }

    @Override // androidx.compose.ui.graphics.a4
    public void q(int i10) {
        u0.A(this.f32965a, i10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public int r() {
        return u0.m(this.f32965a);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void s(@qd.m e4 e4Var) {
        u0.u(this.f32965a, e4Var);
        this.f32969e = e4Var;
    }

    @Override // androidx.compose.ui.graphics.a4
    public void setAlpha(float f10) {
        u0.o(this.f32965a, f10);
    }

    @Override // androidx.compose.ui.graphics.a4
    public void setStrokeWidth(float f10) {
        this.f32965a.setStrokeWidth(f10);
    }

    @Override // androidx.compose.ui.graphics.a4
    @qd.m
    public e4 t() {
        return this.f32969e;
    }

    @Override // androidx.compose.ui.graphics.a4
    public void u(@qd.m Shader shader) {
        this.f32967c = shader;
        this.f32965a.setShader(shader);
    }

    @Override // androidx.compose.ui.graphics.a4
    public int v() {
        return u0.g(this.f32965a);
    }

    @qd.l
    public final Paint w() {
        return this.f32965a;
    }

    public final void x(@qd.l Paint paint) {
        this.f32965a = paint;
    }

    public t0() {
        this(u0.n());
    }
}