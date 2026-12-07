package androidx.compose.animation;

import kotlin.Metadata;

/* JADX INFO: compiled from: FlingCalculator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/w0;", "", "", "friction", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(FLandroidx/compose/ui/unit/e;)V", "a", "(Landroidx/compose/ui/unit/e;)F", "velocity", "", "f", "(F)D", "", "c", "(F)J", "b", "(F)F", "Landroidx/compose/animation/w0$a;", "d", "(F)Landroidx/compose/animation/w0$a;", "F", "Landroidx/compose/ui/unit/e;", "e", "()Landroidx/compose/ui/unit/e;", "magicPhysicalCoefficient", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7654d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f7656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f7657c;

    /* JADX INFO: compiled from: FlingCalculator.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Landroidx/compose/animation/w0$a;", "", "", "initialVelocity", "distance", "", "duration", "<init>", "(FFJ)V", "time", "i", "(J)F", "j", "a", "()F", "b", "c", "()J", "d", "(FFJ)Landroidx/compose/animation/w0$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "h", "f", "J", "g", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f7658d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f7659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f7660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f7661c;

        public a(float f10, float f11, long j10) {
            this.f7659a = f10;
            this.f7660b = f11;
            this.f7661c = j10;
        }

        public static a e(a aVar, float f10, float f11, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f7659a;
            }
            if ((i10 & 2) != 0) {
                f11 = aVar.f7660b;
            }
            if ((i10 & 4) != 0) {
                j10 = aVar.f7661c;
            }
            aVar.getClass();
            return new a(f10, f11, j10);
        }

        public final float a() {
            return this.f7659a;
        }

        public final float b() {
            return this.f7660b;
        }

        public final long c() {
            return this.f7661c;
        }

        @qd.l
        public final a d(float f10, float f11, long j10) {
            return new a(f10, f11, j10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f7659a, aVar.f7659a) == 0 && Float.compare(this.f7660b, aVar.f7660b) == 0 && this.f7661c == aVar.f7661c;
        }

        public final float f() {
            return this.f7660b;
        }

        public final long g() {
            return this.f7661c;
        }

        public final float h() {
            return this.f7659a;
        }

        public int hashCode() {
            return Long.hashCode(this.f7661c) + v0.a(this.f7660b, Float.hashCode(this.f7659a) * 31, 31);
        }

        public final float i(long j10) {
            long j11 = this.f7661c;
            return f.f7105a.b(j11 > 0 ? j10 / j11 : 1.0f).e() * Math.signum(this.f7659a) * this.f7660b;
        }

        public final float j(long j10) {
            long j11 = this.f7661c;
            return (((Math.signum(this.f7659a) * f.f7105a.b(j11 > 0 ? j10 / j11 : 1.0f).f()) * this.f7660b) / this.f7661c) * 1000.0f;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("FlingInfo(initialVelocity=");
            sb2.append(this.f7659a);
            sb2.append(", distance=");
            sb2.append(this.f7660b);
            sb2.append(", duration=");
            return androidx.activity.l.a(sb2, this.f7661c, ')');
        }
    }

    public w0(float f10, @qd.l androidx.compose.ui.unit.e eVar) {
        this.f7655a = f10;
        this.f7656b = eVar;
        this.f7657c = a(eVar);
    }

    private final float a(androidx.compose.ui.unit.e eVar) {
        return x0.c(0.84f, eVar.a());
    }

    private final double f(float f10) {
        return f.f7105a.a(f10, this.f7655a * this.f7657c);
    }

    public final float b(float f10) {
        double dF = f(f10);
        double d10 = ((double) x0.f7682c) - 1.0d;
        return (float) (Math.exp((((double) x0.f7682c) / d10) * dF) * ((double) (this.f7655a * this.f7657c)));
    }

    public final long c(float f10) {
        return (long) (Math.exp(f(f10) / (((double) x0.f7682c) - 1.0d)) * 1000.0d);
    }

    @qd.l
    public final a d(float f10) {
        double dF = f(f10);
        double d10 = ((double) x0.f7682c) - 1.0d;
        return new a(f10, (float) (Math.exp((((double) x0.f7682c) / d10) * dF) * ((double) (this.f7655a * this.f7657c))), (long) (Math.exp(dF / d10) * 1000.0d));
    }

    @qd.l
    public final androidx.compose.ui.unit.e e() {
        return this.f7656b;
    }
}