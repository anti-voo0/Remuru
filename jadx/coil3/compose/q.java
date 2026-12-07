package coil3.compose;

import androidx.compose.animation.f1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcoil3/compose/q;", "Landroidx/compose/ui/graphics/painter/e;", "Lcoil3/n;", "image", "<init>", "(Lcoil3/n;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "h", "Lcoil3/n;", "m", "()Lcoil3/n;", "Lo0/n;", "i", "()J", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePainter.kt\ncoil3/compose/ImagePainter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,46:1\n1#2:47\n189#3:48\n272#3,14:49\n*S KotlinDebug\n*F\n+ 1 ImagePainter.kt\ncoil3/compose/ImagePainter\n*L\n29#1:48\n29#1:49,14\n*E\n"})
public final class q extends androidx.compose.ui.graphics.painter.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f68853i = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final coil3.n f68854h;

    public q(@qd.l coil3.n nVar) {
        this.f68854h = nVar;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        int width = this.f68854h.getWidth();
        float f10 = width > 0 ? width : Float.NaN;
        int height = this.f68854h.getHeight();
        return o0.o.a(f10, height > 0 ? height : Float.NaN);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        int width = this.f68854h.getWidth();
        float fT = width > 0 ? o0.n.t(fVar.e()) / width : 1.0f;
        int height = this.f68854h.getHeight();
        float fM = height > 0 ? o0.n.m(fVar.e()) / height : 1.0f;
        o0.g.f114490b.getClass();
        long j10 = o0.g.f114491c;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(fT, fM, j10);
            this.f68854h.draw(androidx.compose.ui.graphics.h0.e(fVar.j5().g()));
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    @qd.l
    public final coil3.n m() {
        return this.f68854h;
    }
}