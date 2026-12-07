package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/j;", "", "<init>", "()V", "", "time", "Landroidx/compose/foundation/layout/j$a;", "b", "(F)J", "velocity", "friction", "", "a", "(FF)D", "", "I", "NbSamples", "", "c", "[F", "SplinePositions", "d", "SplineTimes", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/AndroidFlingSpline\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,708:1\n53#2,3:709\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/AndroidFlingSpline\n*L\n686#1:709,3\n*E\n"})
final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f10072b = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j f10071a = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final float[] f10073c = new float[101];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final float[] f10074d = new float[101];

    /* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/layout/j$a;", "", "", "packedValue", "b", "(J)J", "", "h", "(J)Ljava/lang/String;", "", "g", "(J)I", "other", "", "c", "(JLjava/lang/Object;)Z", "a", "J", "", "e", "(J)F", "distanceCoefficient", "f", "velocityCoefficient", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,708:1\n60#2:709\n70#2:711\n23#3:710\n23#3:712\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/AndroidFlingSpline$FlingResult\n*L\n698#1:709\n705#1:711\n698#1:710\n705#1:712\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f10075a;

        private /* synthetic */ a(long j10) {
            this.f10075a = j10;
        }

        public static final /* synthetic */ a a(long j10) {
            return new a(j10);
        }

        public static long b(long j10) {
            return j10;
        }

        public static boolean c(long j10, Object obj) {
            return (obj instanceof a) && j10 == ((a) obj).f10075a;
        }

        public static final boolean d(long j10, long j11) {
            return j10 == j11;
        }

        public static final float e(long j10) {
            return Float.intBitsToFloat((int) (j10 >> 32));
        }

        public static final float f(long j10) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }

        public static int g(long j10) {
            return Long.hashCode(j10);
        }

        public static String h(long j10) {
            return "FlingResult(packedValue=" + j10 + ')';
        }

        public boolean equals(Object obj) {
            return c(this.f10075a, obj);
        }

        public int hashCode() {
            return Long.hashCode(this.f10075a);
        }

        public final /* synthetic */ long i() {
            return this.f10075a;
        }

        public String toString() {
            return h(this.f10075a);
        }
    }

    static {
        float fA;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float fA2;
        float f15;
        float f16;
        float f17;
        float f18 = 0.0f;
        int i10 = 0;
        float f19 = 0.0f;
        while (true) {
            float f20 = 1.0f;
            if (i10 >= 100) {
                f10074d[100] = 1.0f;
                f10073c[100] = 1.0f;
                return;
            }
            float f21 = i10 / 100;
            float f22 = 1.0f;
            while (true) {
                fA = androidx.compose.animation.r2.a(f22, f18, 2.0f, f18);
                f10 = f20 - fA;
                f11 = fA * 3.0f * f10;
                f12 = fA * fA * fA;
                float fA3 = androidx.compose.animation.s2.a(fA, 0.35000002f, f10 * 0.175f, f11) + f12;
                f13 = f20;
                f14 = f21;
                if (Math.abs(fA3 - f21) < 1.0E-5d) {
                    break;
                }
                if (fA3 > f14) {
                    f22 = fA;
                } else {
                    f18 = fA;
                }
                f20 = f13;
                f21 = f14;
            }
            f10073c[i10] = (((f10 * 0.5f) + fA) * f11) + f12;
            float f23 = f13;
            while (true) {
                fA2 = androidx.compose.animation.r2.a(f23, f19, 2.0f, f19);
                f15 = f13 - fA2;
                f16 = fA2 * 3.0f * f15;
                f17 = fA2 * fA2 * fA2;
                float fA4 = androidx.compose.animation.s2.a(f15, 0.5f, fA2, f16) + f17;
                if (Math.abs(fA4 - f14) >= 1.0E-5d) {
                    if (fA4 > f14) {
                        f23 = fA2;
                    } else {
                        f19 = fA2;
                    }
                }
            }
            f10074d[i10] = (((fA2 * 0.35000002f) + (f15 * 0.175f)) * f16) + f17;
            i10++;
        }
    }

    private j() {
    }

    public final double a(float f10, float f11) {
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) f11));
    }

    public final long b(float f10) {
        float fA;
        float f11;
        float f12 = 100;
        int i10 = (int) (f12 * f10);
        if (i10 < 100) {
            float f13 = i10 / f12;
            int i11 = i10 + 1;
            float f14 = i11 / f12;
            float[] fArr = f10073c;
            float f15 = fArr[i10];
            f11 = (fArr[i11] - f15) / (f14 - f13);
            fA = androidx.appcompat.graphics.drawable.d.a(f10, f13, f11, f15);
        } else {
            fA = 1.0f;
            f11 = 0.0f;
        }
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }
}