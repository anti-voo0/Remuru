package androidx.compose.ui.text;

import androidx.compose.ui.graphics.h5;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Paragraph.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010 \u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0018H&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010$J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\rH&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J'\u00103\u001a\u0002022\u0006\u0010-\u001a\u00020\t2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H&¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b5\u0010\u000bJ)\u0010;\u001a\u00020:2\u0006\u00106\u001a\u0002022\u0006\u00108\u001a\u0002072\b\b\u0001\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b=\u0010>J9\u0010G\u001a\u00020:2\u0006\u0010@\u001a\u00020?2\b\b\u0002\u0010B\u001a\u00020A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010EH&¢\u0006\u0004\bG\u0010HJO\u0010M\u001a\u00020:2\u0006\u0010@\u001a\u00020?2\b\b\u0002\u0010B\u001a\u00020A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I2\b\b\u0002\u0010L\u001a\u00020KH&¢\u0006\u0004\bM\u0010NJW\u0010R\u001a\u00020:2\u0006\u0010@\u001a\u00020?2\u0006\u0010P\u001a\u00020O2\b\b\u0002\u0010Q\u001a\u00020\r2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010I2\b\b\u0002\u0010L\u001a\u00020KH&¢\u0006\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0014\u0010Z\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010UR\u0014\u0010\\\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010UR\u0014\u0010^\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010UR\u0014\u0010`\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010UR\u0014\u0010c\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i\u0082\u0001\u0001kø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006lÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/text/o0;", "", "", "start", "end", "Landroidx/compose/ui/graphics/d4;", "A", "(II)Landroidx/compose/ui/graphics/d4;", "offset", "Lo0/j;", "v", "(I)Lo0/j;", "lineIndex", "", "c", "(I)F", "d", "h", "n", "q", "a", "I", "l", "(I)I", "", "visibleEnd", "m", "(IZ)I", "x", "(I)Z", "F", "usePrimaryDirection", "B", "(IZ)F", "Landroidx/compose/ui/text/style/k;", "g", "(I)Landroidx/compose/ui/text/style/k;", "G", "vertical", "o", "(F)I", "Lo0/g;", "position", "k", "(J)I", "rect", "Landroidx/compose/ui/text/f4;", "granularity", "Landroidx/compose/ui/text/j4;", "inclusionStrategy", "Landroidx/compose/ui/text/t4;", "u", "(Lo0/j;ILandroidx/compose/ui/text/j4;)J", "f", "range", "", "array", "arrayStart", "", "p", "(J[FI)V", "i", "(I)J", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/n;", "textDecoration", "J", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/graphics/n1;", "blendMode", "w", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "D", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "getWidth", "()F", "width", "getHeight", "height", "b", "minIntrinsicWidth", "e", "maxIntrinsicWidth", "j", "firstBaseline", "E", "lastBaseline", "z", "()Z", "didExceedMaxLines", "y", "()I", "lineCount", "", "H", "()Ljava/util/List;", "placeholderRects", "Landroidx/compose/ui/text/c;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o0 {

    /* JADX INFO: compiled from: Paragraph.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
    }

    static void C(o0 o0Var, androidx.compose.ui.graphics.z1 z1Var, long j10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        long j11;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j11 = j10;
        }
        o0Var.w(z1Var, j11, (i11 & 4) != 0 ? null : h5Var, (i11 & 8) != 0 ? null : nVar, (i11 & 16) == 0 ? iVar : null, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    static void r(o0 o0Var, androidx.compose.ui.graphics.z1 z1Var, long j10, h5 h5Var, androidx.compose.ui.text.style.n nVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-RPmYEkk");
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        o0Var.J(z1Var, j10, (i10 & 4) != 0 ? null : h5Var, (i10 & 8) != 0 ? null : nVar);
    }

    static /* synthetic */ void s(o0 o0Var, androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.x1 x1Var, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        if ((i11 & 4) != 0) {
            f10 = Float.NaN;
        }
        o0Var.D(z1Var, x1Var, f10, (i11 & 8) != 0 ? null : h5Var, (i11 & 16) != 0 ? null : nVar, (i11 & 32) != 0 ? null : iVar, (i11 & 64) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    static /* synthetic */ int t(o0 o0Var, int i10, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEnd");
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return o0Var.m(i10, z10);
    }

    @qd.l
    androidx.compose.ui.graphics.d4 A(int i10, int i11);

    float B(int i10, boolean z10);

    void D(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10);

    float E();

    int F(int i10);

    @qd.l
    androidx.compose.ui.text.style.k G(int i10);

    @qd.l
    List<o0.j> H();

    float I(int i10);

    void J(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar);

    float a(int i10);

    float b();

    float c(int i10);

    float d(int i10);

    float e();

    @qd.l
    o0.j f(int i10);

    @qd.l
    androidx.compose.ui.text.style.k g(int i10);

    float getHeight();

    float getWidth();

    float h(int i10);

    long i(int i10);

    float j();

    int k(long j10);

    int l(int i10);

    int m(int i10, boolean z10);

    float n(int i10);

    int o(float f10);

    void p(long j10, @qd.l float[] fArr, @androidx.annotation.g0(from = 0) int i10);

    float q(int i10);

    long u(@qd.l o0.j jVar, int i10, @qd.l j4 j4Var);

    @qd.l
    o0.j v(int i10);

    void w(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10);

    boolean x(int i10);

    int y();

    boolean z();
}