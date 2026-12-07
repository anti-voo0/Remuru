package androidx.compose.ui.graphics.drawscope;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.a4;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.l3;
import androidx.compose.ui.graphics.w5;
import androidx.compose.ui.graphics.z1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmptyCanvas.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010#\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J7\u0010.\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010/JG\u00102\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u00103J7\u00104\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u0010/J'\u00107\u001a\u00020\u00042\u0006\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00108JO\u0010=\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020)2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010EJ?\u0010L\u001a\u00020\u00042\u0006\u0010B\u001a\u00020A2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020H2\u0006\u0010J\u001a\u00020F2\u0006\u0010K\u001a\u00020H2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010MJ-\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u00020N2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020)0P2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bR\u0010SJ'\u0010U\u001a\u00020\u00042\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020T2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bU\u0010VJ'\u0010[\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0006\u0010Z\u001a\u00020Y2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0004H\u0016¢\u0006\u0004\b]\u0010\u0003J\u000f\u0010^\u001a\u00020\u0004H\u0016¢\u0006\u0004\b^\u0010\u0003¨\u0006_"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/l;", "Landroidx/compose/ui/graphics/z1;", "<init>", "()V", "", "I", "x", "Lo0/j;", "bounds", "Landroidx/compose/ui/graphics/a4;", "paint", "L", "(Lo0/j;Landroidx/compose/ui/graphics/a4;)V", "", "dx", "dy", "c", "(FF)V", "sx", "sy", "s", "degrees", "F", "(F)V", "H", "Landroidx/compose/ui/graphics/v3;", "matrix", "J", "([F)V", "left", "top", "right", "bottom", "Landroidx/compose/ui/graphics/g2;", "clipOp", "b", "(FFFFI)V", "Landroidx/compose/ui/graphics/d4;", "path", "d", "(Landroidx/compose/ui/graphics/d4;I)V", "Lo0/g;", "p1", "p2", "D", "(JJLandroidx/compose/ui/graphics/a4;)V", "t", "(FFFFLandroidx/compose/ui/graphics/a4;)V", "radiusX", "radiusY", "P", "(FFFFFFLandroidx/compose/ui/graphics/a4;)V", "u", "center", "radius", "M", "(JFLandroidx/compose/ui/graphics/a4;)V", "startAngle", "sweepAngle", "", "useCenter", "n", "(FFFFFFZLandroidx/compose/ui/graphics/a4;)V", "K", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/l3;", "image", "topLeftOffset", "w", "(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "dstOffset", "dstSize", "h", "(Landroidx/compose/ui/graphics/l3;JJJJLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/s4;", "pointMode", "", "points", "g", "(ILjava/util/List;Landroidx/compose/ui/graphics/a4;)V", "", "i", "(I[FLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/w5;", "vertices", "Landroidx/compose/ui/graphics/n1;", "blendMode", "k", "(Landroidx/compose/ui/graphics/w5;ILandroidx/compose/ui/graphics/a4;)V", "A", "p", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class l implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l f32412a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f32413b = 0;

    private l() {
    }

    @Override // androidx.compose.ui.graphics.z1
    public void A() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void D(long j10, long j11, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void F(float f10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void H(float f10, float f11) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void I() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void J(@qd.l float[] fArr) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void K(@qd.l d4 d4Var, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void L(@qd.l o0.j jVar, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void M(long j10, float f10, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void P(float f10, float f11, float f12, float f13, float f14, float f15, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void b(float f10, float f11, float f12, float f13, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void c(float f10, float f11) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void d(@qd.l d4 d4Var, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void g(int i10, @qd.l List<o0.g> list, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void h(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void i(int i10, @qd.l float[] fArr, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void k(@qd.l w5 w5Var, int i10, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void n(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void p() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void s(float f10, float f11) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void t(float f10, float f11, float f12, float f13, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void u(float f10, float f11, float f12, float f13, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void w(@qd.l l3 l3Var, long j10, @qd.l a4 a4Var) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void x() {
        throw new UnsupportedOperationException();
    }
}