package coil3.compose.internal;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.drawscope.j;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.layout.i3;
import androidx.compose.ui.layout.n;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.MonotonicTimeSource;
import kotlin.time.TimeSource;
import o0.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CrossfadePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0015\u001a\u00020\u0014*\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0014*\u00020\u0010H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010*R+\u00101\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00103R\u0016\u00106\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010*R+\u0010=\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R/\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010+\u001a\u0004\u0018\u00010\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010>\u001a\u0004\b5\u0010?\"\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000f¨\u0006C"}, d2 = {"Lcoil3/compose/internal/e;", "Landroidx/compose/ui/graphics/painter/e;", "start", "end", "Landroidx/compose/ui/layout/n;", "contentScale", "", "durationMillis", "", "fadeStart", "preferExactIntrinsicSize", "<init>", "(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/layout/n;IZZ)V", "Lo0/n;", "n", "()J", "Landroidx/compose/ui/graphics/drawscope/f;", "painter", "", "alpha", "", "o", "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/painter/e;F)V", "srcSize", "dstSize", "m", "(JJ)J", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "h", "Landroidx/compose/ui/graphics/painter/e;", "i", "j", "Landroidx/compose/ui/layout/n;", "k", "I", "Z", "<set-?>", "Landroidx/compose/runtime/c5;", "r", "()I", "u", "(I)V", "invalidateTick", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "startTime", "p", "isDone", "q", "Landroidx/compose/runtime/b5;", "s", "()F", "v", "(F)V", "maxAlpha", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/graphics/i2;", "t", "(Landroidx/compose/ui/graphics/i2;)V", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfadePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadePainter.kt\ncoil3/compose/internal/CrossfadePainter\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,125:1\n78#2:126\n111#2,2:127\n79#3:129\n112#3,2:130\n81#4:132\n107#4,2:133\n1#5:135\n198#6:136\n198#6:137\n205#6:138\n205#6:147\n205#6:148\n112#7:139\n68#7,7:140\n*S KotlinDebug\n*F\n+ 1 CrossfadePainter.kt\ncoil3/compose/internal/CrossfadePainter\n*L\n37#1:126\n37#1:127,2\n41#1:129\n41#1:130,2\n42#1:132\n42#1:133,2\n84#1:136\n85#1:137\n106#1:138\n120#1:147\n121#1:148\n109#1:139\n109#1:140,7\n*E\n"})
public final class e extends androidx.compose.ui.graphics.painter.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f68814s = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private androidx.compose.ui.graphics.painter.e f68815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private final androidx.compose.ui.graphics.painter.e f68816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final n f68817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f68818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f68819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f68820m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m
    private TimeSource.Monotonic.ValueTimeMark f68822o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f68823p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    private final c5 f68821n = b8.b(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private final b5 f68824q = a6.b(1.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @l
    private final e5 f68825r = t8.l(null, null, 2, null);

    public e(@m androidx.compose.ui.graphics.painter.e eVar, @m androidx.compose.ui.graphics.painter.e eVar2, @l n nVar, int i10, boolean z10, boolean z11) {
        this.f68815h = eVar;
        this.f68816i = eVar2;
        this.f68817j = nVar;
        this.f68818k = i10;
        this.f68819l = z10;
        this.f68820m = z11;
    }

    private final long m(long j10, long j11) {
        return (j10 == o0.d.f114479d || o0.n.v(j10) || j11 == o0.d.f114479d || o0.n.v(j11)) ? j11 : i3.i(j10, this.f68817j.a(j10, j11));
    }

    private final long n() {
        long jI;
        long jI2;
        androidx.compose.ui.graphics.painter.e eVar = this.f68815h;
        if (eVar != null) {
            jI = eVar.i();
        } else {
            o0.n.f114514b.getClass();
            jI = o0.n.f114515c;
        }
        androidx.compose.ui.graphics.painter.e eVar2 = this.f68816i;
        if (eVar2 != null) {
            jI2 = eVar2.i();
        } else {
            o0.n.f114514b.getClass();
            jI2 = o0.n.f114515c;
        }
        boolean z10 = jI != o0.d.f114479d;
        boolean z11 = jI2 != o0.d.f114479d;
        if (z10 && z11) {
            return o.a(Math.max(o0.n.t(jI), o0.n.t(jI2)), Math.max(o0.n.m(jI), o0.n.m(jI2)));
        }
        if (this.f68820m) {
            if (z10) {
                return jI;
            }
            if (z11) {
                return jI2;
            }
        }
        o0.n.f114514b.getClass();
        return o0.n.f114516d;
    }

    private final void o(androidx.compose.ui.graphics.drawscope.f fVar, androidx.compose.ui.graphics.painter.e eVar, float f10) {
        if (eVar == null || f10 <= 0.0f) {
            return;
        }
        long jE = fVar.e();
        long jM = m(eVar.i(), jE);
        if (jE == o0.d.f114479d || o0.n.v(jE)) {
            eVar.g(fVar, jM, f10, p());
            return;
        }
        float f11 = 2;
        float fT = (o0.n.t(jE) - o0.n.t(jM)) / f11;
        float fM = (o0.n.m(jE) - o0.n.m(jM)) / f11;
        fVar.j5().j().i(fT, fM, fT, fM);
        try {
            eVar.g(fVar, jM, f10, p());
        } finally {
            j jVarJ = fVar.j5().j();
            float f12 = -fT;
            float f13 = -fM;
            jVarJ.i(f12, f13, f12, f13);
        }
    }

    private final i2 p() {
        return (i2) this.f68825r.getValue();
    }

    private final int r() {
        return this.f68821n.h();
    }

    private final float s() {
        return this.f68824q.d();
    }

    private final void t(i2 i2Var) {
        this.f68825r.setValue(i2Var);
    }

    private final void u(int i10) {
        this.f68821n.o(i10);
    }

    private final void v(float f10) {
        this.f68824q.A(f10);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        v(f10);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@m i2 i2Var) {
        t(i2Var);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        return n();
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@l androidx.compose.ui.graphics.drawscope.f fVar) {
        long jE;
        if (this.f68823p) {
            o(fVar, this.f68816i, this.f68824q.d());
            return;
        }
        TimeSource.Monotonic.ValueTimeMark valueTimeMark = this.f68822o;
        if (valueTimeMark != null) {
            jE = valueTimeMark.u();
        } else {
            TimeSource.Monotonic.f108902b.getClass();
            jE = MonotonicTimeSource.f108897b.e();
            this.f68822o = TimeSource.Monotonic.ValueTimeMark.d(jE);
        }
        float fU = Duration.u(MonotonicTimeSource.f108897b.d(jE)) / this.f68818k;
        float fD = this.f68824q.d() * RangesKt.H(fU, 0.0f, 1.0f);
        float fD2 = this.f68819l ? this.f68824q.d() - fD : this.f68824q.d();
        this.f68823p = fU >= 1.0f;
        o(fVar, this.f68815h, fD2);
        o(fVar, this.f68816i, fD);
        if (this.f68823p) {
            this.f68815h = null;
        } else {
            u(this.f68821n.h() + 1);
        }
    }
}