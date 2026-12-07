package androidx.media3.exoplayer.video.spherical;

import com.google.common.base.j0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Projection.java */
/* JADX INFO: loaded from: classes3.dex */
final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54898e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f54899f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54900g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f54901h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f54902i = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f54903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f54904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54906d;

    /* JADX INFO: compiled from: Projection.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Projection.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c[] f54907a;

        public b(c... cVarArr) {
            this.f54907a = cVarArr;
        }

        public c a(int i10) {
            return this.f54907a[i10];
        }

        public int b() {
            return this.f54907a.length;
        }
    }

    /* JADX INFO: compiled from: Projection.java */
    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f54908e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f54911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f54912d;

        public c(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f54909a = i10;
            j0.d(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f54911c = fArr;
            this.f54912d = fArr2;
            this.f54910b = i11;
        }

        public int a() {
            return this.f54911c.length / 3;
        }
    }

    public e(b bVar, int i10) {
        this(bVar, bVar, i10);
    }

    public static e a(float f10, int i10, int i11, float f11, float f12, int i12) {
        int i13 = i10;
        j0.d(f10 > 0.0f);
        j0.d(i13 >= 1);
        j0.d(i11 >= 1);
        j0.d(f11 > 0.0f && f11 <= 180.0f);
        j0.d(f12 > 0.0f && f12 <= 360.0f);
        float radians = (float) Math.toRadians(f11);
        float radians2 = (float) Math.toRadians(f12);
        float f13 = radians / i13;
        float f14 = radians2 / i11;
        int i14 = i11 + 1;
        int i15 = ((i14 * 2) + 2) * i13;
        float[] fArr = new float[i15 * 3];
        float[] fArr2 = new float[i15 * 2];
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < i13) {
            float f15 = radians / 2.0f;
            float f16 = (i16 * f13) - f15;
            int i19 = i16 + 1;
            float f17 = (i19 * f13) - f15;
            int i20 = 0;
            while (i20 < i14) {
                float f18 = radians;
                float f19 = radians2;
                int i21 = 2;
                int i22 = 0;
                while (i22 < i21) {
                    float f20 = i22 == 0 ? f16 : f17;
                    float f21 = f13;
                    float f22 = i20 * f14;
                    float f23 = f14;
                    float f24 = f16;
                    double d10 = f10;
                    double d11 = (f22 + 3.1415927f) - (f19 / 2.0f);
                    double dSin = Math.sin(d11) * d10;
                    double d12 = f20;
                    fArr[i17] = -((float) (Math.cos(d12) * dSin));
                    fArr[i17 + 1] = (float) (Math.sin(d12) * d10);
                    int i23 = i17 + 3;
                    fArr[i17 + 2] = (float) (Math.cos(d11) * d10 * Math.cos(d12));
                    fArr2[i18] = f22 / f19;
                    int i24 = i18 + 2;
                    fArr2[i18 + 1] = ((i16 + i22) * f21) / f18;
                    if ((i20 == 0 && i22 == 0) || (i20 == i11 && i22 == 1)) {
                        System.arraycopy(fArr, i17, fArr, i23, 3);
                        i17 += 6;
                        i21 = 2;
                        System.arraycopy(fArr2, i18, fArr2, i24, 2);
                        i18 += 4;
                    } else {
                        i21 = 2;
                        i17 = i23;
                        i18 = i24;
                    }
                    i22++;
                    f13 = f21;
                    f14 = f23;
                    f16 = f24;
                }
                i20++;
                radians2 = f19;
                radians = f18;
            }
            i13 = i10;
            i16 = i19;
        }
        b bVar = new b(new c(0, fArr, fArr2, 1));
        return new e(bVar, bVar, i12);
    }

    public static e b(int i10) {
        return a(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public e(b bVar, b bVar2, int i10) {
        this.f54903a = bVar;
        this.f54904b = bVar2;
        this.f54905c = i10;
        this.f54906d = bVar == bVar2;
    }
}