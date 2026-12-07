package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\b\u0087@\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/layout/g6;", "Landroidx/compose/foundation/layout/i6;", "", "encodedValue", "e", "(J)J", "", "m", "(J)Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "j", "(J)I", "type", "", "k", "(J)F", "value", "i", "minValue", "h", "maxValue", "b", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@n2
public final class g6 implements i6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f9979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9980c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9981d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9982e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9983f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9984g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9985h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f9986i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f9987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f9988k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f9989l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9990a;

    /* JADX INFO: compiled from: Grid.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0012J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010$\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010!R\u0014\u0010%\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010&\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010!¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/g6$a;", "", "<init>", "()V", "", "min", "max", "Landroidx/compose/foundation/layout/g6;", "j", "(FF)J", "", "type", "value", "i", "(IF)J", "Landroidx/compose/ui/unit/i;", "size", "a", "(F)J", "d", "Landroidx/compose/foundation/layout/u5;", "weight", "b", "c", "MinContent", "J", "h", "()J", "MaxContent", "g", "Auto", "f", "TypeFixed", "I", "TypePercentage", "TypeFlex", "TypeMinContent", "TypeMaxContent", "TypeAuto", "TypeMinMax", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridTrackSize$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n1#2:2183\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long i(int i10, float f10) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | ((((long) i10) & 15) << 60);
            g6.e(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }

        private final long j(float f10, float f11) {
            if (f10 < 0.0f || f11 < 0.0f) {
                throw new IllegalArgumentException("minmax values must be non-negative");
            }
            long jFloatToRawIntBits = (((long) (Float.floatToRawIntBits(f11) >>> 2)) & kotlinx.coroutines.internal.f0.f110421l) | ((((long) (Float.floatToRawIntBits(f10) >>> 2)) & kotlinx.coroutines.internal.f0.f110421l) << 30) | 8070450532247928832L;
            g6.e(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }

        @androidx.compose.runtime.a9
        public final long a(float f10) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            if (!androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e) && f10 >= 0.0f) {
                return i(1, f10);
            }
            throw new IllegalArgumentException(("Fixed size must be non-negative and specified (was " + ((Object) androidx.compose.ui.unit.i.s(f10)) + ')').toString());
        }

        @androidx.compose.runtime.a9
        public final long b(@androidx.annotation.x(from = 0.0d) float f10) {
            if (f10 >= 0.0f) {
                return i(3, f10);
            }
            throw new IllegalArgumentException("Flex weight must be non-negative");
        }

        @androidx.compose.runtime.a9
        public final long c(float f10, @androidx.annotation.x(from = 0.0d) float f11) {
            if (f10 < 0.0f) {
                throw new IllegalArgumentException("MinMax minimum size cannot be negative");
            }
            if (f11 >= 0.0f) {
                return j(f10, f11);
            }
            throw new IllegalArgumentException("MinMax max weight cannot be negative");
        }

        @androidx.compose.runtime.a9
        public final long d(@androidx.annotation.x(from = 0.0d) float f10) {
            if (f10 >= 0.0f) {
                return i(2, f10);
            }
            throw new IllegalArgumentException("Percentage cannot be negative");
        }

        public final long f() {
            return g6.f9989l;
        }

        public final long g() {
            return g6.f9988k;
        }

        public final long h() {
            return g6.f9987j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a aVar = new a();
        f9979b = aVar;
        f9987j = aVar.i(4, 0.0f);
        f9988k = aVar.i(5, 0.0f);
        f9989l = aVar.i(6, 0.0f);
    }

    private /* synthetic */ g6(long j10) {
        this.f9990a = j10;
    }

    public static final /* synthetic */ g6 d(long j10) {
        return new g6(j10);
    }

    public static long e(long j10) {
        return j10;
    }

    public static boolean f(long j10, Object obj) {
        return (obj instanceof g6) && j10 == ((g6) obj).f9990a;
    }

    public static final boolean g(long j10, long j11) {
        return j10 == j11;
    }

    public static final float h(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        return Float.intBitsToFloat(((int) (j10 & kotlinx.coroutines.internal.f0.f110421l)) << 2);
    }

    public static final float i(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        return Float.intBitsToFloat(((int) ((j10 >>> 30) & kotlinx.coroutines.internal.f0.f110421l)) << 2);
    }

    public static final int j(long j10) {
        return (int) (j10 >>> 60);
    }

    public static final float k(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        return Float.intBitsToFloat((int) j10);
    }

    public static int l(long j10) {
        return Long.hashCode(j10);
    }

    @qd.l
    public static String m(long j10) {
        switch ((int) (j10 >>> 60)) {
            case 1:
                return "Fixed(" + k(j10) + "dp)";
            case 2:
                return "Percentage(" + k(j10) + ')';
            case 3:
                return "Flex(" + k(j10) + "fr)";
            case 4:
                return "MinContent";
            case 5:
                return "MaxContent";
            case 6:
                return "Auto";
            case 7:
                return "MinMax(" + i(j10) + "dp, " + h(j10) + "fr)";
            default:
                return "Unknown";
        }
    }

    public boolean equals(Object obj) {
        return f(this.f9990a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f9990a);
    }

    public final /* synthetic */ long n() {
        return this.f9990a;
    }

    @qd.l
    public String toString() {
        return m(this.f9990a);
    }
}