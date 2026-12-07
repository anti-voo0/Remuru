package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.m4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPath.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ/\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001aJ/\u0010!\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u001aJ?\u0010$\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J?\u0010(\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010%J/\u0010-\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\nJ\u001f\u00102\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\nJ\u001f\u00106\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b6\u00103J\u0017\u0010\f\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b\f\u00109J\u001f\u0010:\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b:\u0010;J'\u0010>\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010?J'\u0010@\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010?J\u001f\u0010D\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u00012\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010GJ\u000f\u0010I\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010GJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010QJ'\u0010V\u001a\u00020+2\u0006\u0010R\u001a\u00020\u00012\u0006\u0010S\u001a\u00020\u00012\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010dR\u001a\u0010i\u001a\u00020+8VX\u0096\u0004¢\u0006\f\u0012\u0004\bh\u0010G\u001a\u0004\bf\u0010gR$\u0010o\u001a\u00020j2\u0006\u0010k\u001a\u00020j8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\r\u0010l\"\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010g¨\u0006q"}, d2 = {"Landroidx/compose/ui/graphics/v0;", "Landroidx/compose/ui/graphics/d4;", "Landroid/graphics/Path;", "internalPath", "<init>", "(Landroid/graphics/Path;)V", "Lo0/j;", "rect", "", "a0", "(Lo0/j;)V", "", "x", "y", "E", "(FF)V", "dx", "dy", "e", "I", "W", "x1", "y1", "x2", "y2", "L", "(FFFF)V", "O", "dx1", "dy1", "dx2", "dy2", "g", "p", "x3", "y3", "T", "(FFFFFF)V", "dx3", "dy3", "f", "startAngleDegrees", "sweepAngleDegrees", "", "forceMoveTo", "d", "(Lo0/j;FFZ)V", "B", "Landroidx/compose/ui/graphics/d4$c;", "direction", "t", "(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V", "oval", "D", "q", "Lo0/l;", "roundRect", "(Lo0/l;)V", "F", "(Lo0/l;Landroidx/compose/ui/graphics/d4$c;)V", "startAngleRadians", "sweepAngleRadians", "C", "(Lo0/j;FF)V", "X", "path", "Lo0/g;", "offset", "H", "(Landroidx/compose/ui/graphics/d4;J)V", "close", "()V", "reset", "rewind", "m", "(J)V", "Landroidx/compose/ui/graphics/v3;", "matrix", "a", "([F)V", "getBounds", "()Lo0/j;", "path1", "path2", "Landroidx/compose/ui/graphics/m4;", "operation", "V", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z", "b", "Landroid/graphics/Path;", "Y", "()Landroid/graphics/Path;", "Landroid/graphics/RectF;", "c", "Landroid/graphics/RectF;", "rectF", "", "[F", "radii", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "mMatrix", "J", "()Z", "Z", "isConvex", "Landroidx/compose/ui/graphics/f4;", "value", "()I", "N", "(I)V", "fillType", "isEmpty", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidPath.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,257:1\n48#2:258\n53#2:261\n48#2:264\n53#2:267\n48#2:270\n53#2:273\n48#2:276\n53#2:279\n60#3:259\n70#3:262\n60#3:265\n70#3:268\n60#3:271\n70#3:274\n60#3:277\n70#3:280\n60#3:288\n70#3:291\n60#3:293\n70#3:296\n23#4:260\n23#4:263\n23#4:266\n23#4:269\n23#4:272\n23#4:275\n23#4:278\n23#4:281\n23#4:289\n23#4:294\n36#5,5:282\n36#5,5:297\n65#6:287\n69#6:290\n65#6:292\n69#6:295\n*S KotlinDebug\n*F\n+ 1 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath\n*L\n160#1:258\n161#1:261\n163#1:264\n164#1:267\n166#1:270\n167#1:273\n169#1:276\n170#1:279\n160#1:259\n161#1:262\n163#1:265\n164#1:268\n166#1:271\n167#1:274\n169#1:277\n170#1:280\n187#1:288\n187#1:291\n204#1:293\n204#1:296\n160#1:260\n161#1:263\n163#1:266\n164#1:269\n166#1:272\n167#1:275\n169#1:278\n170#1:281\n187#1:289\n204#1:294\n187#1:282,5\n231#1:297,5\n187#1:287\n187#1:290\n204#1:292\n204#1:295\n*E\n"})
public final class v0 implements d4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32995f = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Path f32996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private RectF f32997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private float[] f32998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Matrix f32999e;

    /* JADX WARN: Multi-variable type inference failed */
    public v0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void Z() {
    }

    private final void a0(o0.j jVar) {
        if (Float.isNaN(jVar.t()) || Float.isNaN(jVar.B()) || Float.isNaN(jVar.x()) || Float.isNaN(jVar.j())) {
            c1.e("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // androidx.compose.ui.graphics.d4
    public void B(@qd.l o0.j jVar) {
        t(jVar, d4.c.CounterClockwise);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void C(@qd.l o0.j jVar, float f10, float f11) {
        X(jVar, f10 * 57.29578f, f11 * 57.29578f);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void D(@qd.l o0.j jVar) {
        q(jVar, d4.c.CounterClockwise);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void E(float f10, float f11) {
        this.f32996b.moveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void F(@qd.l o0.l lVar, @qd.l d4.c cVar) {
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        rectF.set(lVar.q(), lVar.s(), lVar.r(), lVar.m());
        if (this.f32998d == null) {
            this.f32998d = new float[8];
        }
        float[] fArr = this.f32998d;
        Intrinsics.m(fArr);
        fArr[0] = Float.intBitsToFloat((int) (lVar.t() >> 32));
        fArr[1] = Float.intBitsToFloat((int) (lVar.t() & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (lVar.u() >> 32));
        fArr[3] = Float.intBitsToFloat((int) (lVar.u() & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (lVar.o() >> 32));
        fArr[5] = Float.intBitsToFloat((int) (lVar.o() & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (lVar.n() >> 32));
        fArr[7] = Float.intBitsToFloat((int) (lVar.n() & 4294967295L));
        Path path = this.f32996b;
        RectF rectF2 = this.f32997c;
        Intrinsics.m(rectF2);
        float[] fArr2 = this.f32998d;
        Intrinsics.m(fArr2);
        path.addRoundRect(rectF2, fArr2, c1.f(cVar));
    }

    @Override // androidx.compose.ui.graphics.d4
    public void H(@qd.l d4 d4Var, long j10) {
        Path path = this.f32996b;
        if (!(d4Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((v0) d4Var).f32996b, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Override // androidx.compose.ui.graphics.d4
    public void I(float f10, float f11) {
        this.f32996b.lineTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.d4
    public boolean J() {
        return this.f32996b.isConvex();
    }

    @Override // androidx.compose.ui.graphics.d4
    public void L(float f10, float f11, float f12, float f13) {
        this.f32996b.quadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void N(int i10) {
        Path path = this.f32996b;
        f4.f32474b.getClass();
        path.setFillType(i10 == f4.f32476d ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void O(float f10, float f11, float f12, float f13) {
        this.f32996b.quadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void T(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f32996b.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.d4
    public boolean V(@qd.l d4 d4Var, @qd.l d4 d4Var2, int i10) {
        Path.Op op;
        m4.a aVar = m4.f32758b;
        aVar.getClass();
        if (i10 == m4.f32759c) {
            op = Path.Op.DIFFERENCE;
        } else {
            aVar.getClass();
            if (i10 == m4.f32760d) {
                op = Path.Op.INTERSECT;
            } else {
                aVar.getClass();
                if (i10 == m4.f32763g) {
                    op = Path.Op.REVERSE_DIFFERENCE;
                } else {
                    aVar.getClass();
                    op = i10 == m4.f32761e ? Path.Op.UNION : Path.Op.XOR;
                }
            }
        }
        Path path = this.f32996b;
        if (!(d4Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path2 = ((v0) d4Var).f32996b;
        if (d4Var2 instanceof v0) {
            return path.op(path2, ((v0) d4Var2).f32996b, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.d4
    public void W(float f10, float f11) {
        this.f32996b.rLineTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void X(@qd.l o0.j jVar, float f10, float f11) {
        a0(jVar);
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        rectF.set(jVar.t(), jVar.B(), jVar.x(), jVar.j());
        Path path = this.f32996b;
        RectF rectF2 = this.f32997c;
        Intrinsics.m(rectF2);
        path.addArc(rectF2, f10, f11);
    }

    @qd.l
    public final Path Y() {
        return this.f32996b;
    }

    @Override // androidx.compose.ui.graphics.d4
    public void a(@qd.l float[] fArr) {
        if (this.f32999e == null) {
            this.f32999e = new Matrix();
        }
        Matrix matrix = this.f32999e;
        Intrinsics.m(matrix);
        s0.a(matrix, fArr);
        Path path = this.f32996b;
        Matrix matrix2 = this.f32999e;
        Intrinsics.m(matrix2);
        path.transform(matrix2);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void close() {
        this.f32996b.close();
    }

    @Override // androidx.compose.ui.graphics.d4
    public void d(@qd.l o0.j jVar, float f10, float f11, boolean z10) {
        float fT = jVar.t();
        float fB = jVar.B();
        float fX = jVar.x();
        float fJ = jVar.j();
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        rectF.set(fT, fB, fX, fJ);
        Path path = this.f32996b;
        RectF rectF2 = this.f32997c;
        Intrinsics.m(rectF2);
        path.arcTo(rectF2, f10, f11, z10);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void e(float f10, float f11) {
        this.f32996b.rMoveTo(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void f(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f32996b.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void g(float f10, float f11, float f12, float f13) {
        this.f32996b.rQuadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.d4
    @qd.l
    public o0.j getBounds() {
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        this.f32996b.computeBounds(rectF, true);
        return new o0.j(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.ui.graphics.d4
    public boolean isEmpty() {
        return this.f32996b.isEmpty();
    }

    @Override // androidx.compose.ui.graphics.d4
    public void m(long j10) {
        Matrix matrix = this.f32999e;
        if (matrix == null) {
            this.f32999e = new Matrix();
        } else {
            Intrinsics.m(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f32999e;
        Intrinsics.m(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        Path path = this.f32996b;
        Matrix matrix3 = this.f32999e;
        Intrinsics.m(matrix3);
        path.transform(matrix3);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void p(float f10, float f11, float f12, float f13) {
        this.f32996b.rQuadTo(f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.graphics.d4
    public void q(@qd.l o0.j jVar, @qd.l d4.c cVar) {
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        rectF.set(jVar.t(), jVar.B(), jVar.x(), jVar.j());
        Path path = this.f32996b;
        RectF rectF2 = this.f32997c;
        Intrinsics.m(rectF2);
        path.addOval(rectF2, c1.f(cVar));
    }

    @Override // androidx.compose.ui.graphics.d4
    public void reset() {
        this.f32996b.reset();
    }

    @Override // androidx.compose.ui.graphics.d4
    public void rewind() {
        this.f32996b.rewind();
    }

    @Override // androidx.compose.ui.graphics.d4
    public void t(@qd.l o0.j jVar, @qd.l d4.c cVar) {
        a0(jVar);
        if (this.f32997c == null) {
            this.f32997c = new RectF();
        }
        RectF rectF = this.f32997c;
        Intrinsics.m(rectF);
        rectF.set(jVar.t(), jVar.B(), jVar.x(), jVar.j());
        Path path = this.f32996b;
        RectF rectF2 = this.f32997c;
        Intrinsics.m(rectF2);
        path.addRect(rectF2, c1.f(cVar));
    }

    @Override // androidx.compose.ui.graphics.d4
    public void x(@qd.l o0.l lVar) {
        F(lVar, d4.c.CounterClockwise);
    }

    @Override // androidx.compose.ui.graphics.d4
    public int y() {
        if (this.f32996b.getFillType() == Path.FillType.EVEN_ODD) {
            f4.f32474b.getClass();
            return f4.f32476d;
        }
        f4.f32474b.getClass();
        return f4.f32475c;
    }

    public v0(@qd.l Path path) {
        this.f32996b = path;
    }

    public /* synthetic */ v0(Path path, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Path() : path);
    }
}