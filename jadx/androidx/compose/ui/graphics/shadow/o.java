package androidx.compose.ui.graphics.shadow;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShadowRenderer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0005JE\u0010\u0017\u001a\u00020\u000b*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001d\u001a\u00020\u000b*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH$¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 JQ\u0010!\u001a\u00020\u000b*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0015H$¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010)R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010)R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010-R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/ui/graphics/shadow/o;", "", "Landroidx/compose/ui/graphics/y3;", "outline", "<init>", "(Landroidx/compose/ui/graphics/y3;)V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/i2;", "e", "(J)Landroidx/compose/ui/graphics/i2;", "", "g", "Landroidx/compose/ui/graphics/drawscope/f;", "colorFilter", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/n1;", "blendMode", "b", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/i2;JJLandroidx/compose/ui/graphics/x1;FI)V", "Lo0/a;", "cornerRadius", "Landroidx/compose/ui/graphics/d4;", "path", "a", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V", "d", "()V", "f", "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V", "Landroidx/compose/ui/graphics/y3;", "c", "()Landroidx/compose/ui/graphics/y3;", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/i2;", "shadowTint", "J", "shadowTintColor", "generatedSize", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/x;", "generatedLayoutDirection", "h", "F", "generatedDensity", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nShadowRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,138:1\n635#2:139\n141#3:140\n*S KotlinDebug\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n*L\n65#1:139\n71#1:140\n*E\n"})
public abstract class o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f32955i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y3 f32956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private d4 f32957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private i2 f32958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f32959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f32960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private x f32962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f32963h;

    public o(@qd.l y3 y3Var) {
        this.f32956a = y3Var;
        h2.f32494b.getClass();
        this.f32959d = h2.k();
        o0.a.f114473b.getClass();
        this.f32960e = o0.a.f114474c;
        o0.n.f114514b.getClass();
        this.f32961f = o0.n.f114516d;
        this.f32962g = x.Ltr;
        this.f32963h = 1.0f;
    }

    private final i2 e(long j10) {
        i2 i2Var = this.f32958c;
        if (i2Var != null && h2.y(this.f32959d, j10)) {
            return i2Var;
        }
        i2 i2VarD = i2.a.d(i2.f32542b, j10, 0, 2, null);
        this.f32959d = j10;
        this.f32958c = i2VarD;
        return i2VarD;
    }

    private final void g(y3 y3Var) {
        if (y3Var instanceof y3.a) {
            this.f32957b = ((y3.a) y3Var).b();
            o0.a.f114473b.getClass();
            this.f32960e = o0.a.f114474c;
            return;
        }
        if (!(y3Var instanceof y3.c)) {
            if (!(y3Var instanceof y3.b)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f32957b = null;
            o0.a.f114473b.getClass();
            this.f32960e = o0.a.f114474c;
            return;
        }
        y3.c cVar = (y3.c) y3Var;
        if (o0.m.q(cVar.b())) {
            this.f32957b = null;
            this.f32960e = cVar.b().t();
        } else {
            this.f32957b = cVar.c();
            o0.a.f114473b.getClass();
            this.f32960e = o0.a.f114474c;
        }
    }

    protected abstract void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var);

    public final void b(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, @qd.m i2 i2Var, long j10, long j11, @qd.m x1 x1Var, float f10, int i10) {
        g(this.f32956a);
        if (i2Var == null) {
            i2Var = (x1Var != null || j11 == 16) ? null : e(j11);
        }
        i2 i2Var2 = i2Var;
        long j12 = this.f32961f;
        if (j12 == o0.d.f114479d || !o0.n.k(j12, j10) || this.f32962g != fVar.getLayoutDirection() || this.f32963h != fVar.a()) {
            a(fVar, j10, this.f32960e, this.f32957b);
            this.f32961f = j10;
            this.f32962g = fVar.getLayoutDirection();
            this.f32963h = fVar.a();
        }
        f(fVar, j10, this.f32960e, this.f32957b, f10, i2Var2, x1Var, i10);
    }

    @qd.l
    public final y3 c() {
        return this.f32956a;
    }

    public void d() {
        o0.n.f114514b.getClass();
        this.f32961f = o0.n.f114516d;
        this.f32962g = x.Ltr;
        this.f32963h = 1.0f;
    }

    protected abstract void f(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, long j10, long j11, @qd.m d4 d4Var, float f10, @qd.m i2 i2Var, @qd.m x1 x1Var, int i10);
}