package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SplineBasedDecay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/f;", "", "<init>", "()V", "", "time", "Landroidx/compose/animation/f$a;", "b", "(F)Landroidx/compose/animation/f$a;", "velocity", "friction", "", "a", "(FF)D", "", "I", "NbSamples", "", "c", "[F", "SplinePositions", "d", "SplineTimes", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f f7105a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f7106b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final float[] f7107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final float[] f7108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7109e;

    /* JADX INFO: compiled from: SplineBasedDecay.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Landroidx/compose/animation/f$a;", "", "", "distanceCoefficient", "velocityCoefficient", "<init>", "(FF)V", "a", "()F", "b", "c", "(FF)Landroidx/compose/animation/f$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "f", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f7110c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f7111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f7112b;

        public a(float f10, float f11) {
            this.f7111a = f10;
            this.f7112b = f11;
        }

        public static a d(a aVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f7111a;
            }
            if ((i10 & 2) != 0) {
                f11 = aVar.f7112b;
            }
            aVar.getClass();
            return new a(f10, f11);
        }

        public final float a() {
            return this.f7111a;
        }

        public final float b() {
            return this.f7112b;
        }

        @qd.l
        public final a c(float f10, float f11) {
            return new a(f10, f11);
        }

        public final float e() {
            return this.f7111a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f7111a, aVar.f7111a) == 0 && Float.compare(this.f7112b, aVar.f7112b) == 0;
        }

        public final float f() {
            return this.f7112b;
        }

        public int hashCode() {
            return Float.hashCode(this.f7112b) + (Float.hashCode(this.f7111a) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("FlingResult(distanceCoefficient=");
            sb2.append(this.f7111a);
            sb2.append(", velocityCoefficient=");
            return e.a(sb2, this.f7112b, ')');
        }
    }

    static {
        float[] fArr = new float[101];
        f7107c = fArr;
        float[] fArr2 = new float[101];
        f7108d = fArr2;
        t2.b(fArr, fArr2, 100);
        f7109e = 8;
    }

    private f() {
    }

    public final double a(float f10, float f11) {
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) f11));
    }

    @qd.l
    public final a b(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float fH = RangesKt.H(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * fH);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f7107c;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float fA = androidx.appcompat.graphics.drawable.d.a(fH, f14, f17, f16);
            f11 = f17;
            f12 = fA;
        }
        return new a(f12, f11);
    }
}