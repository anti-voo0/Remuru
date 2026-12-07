package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0081@\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00148FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/o00;", "", "", "packedValue", "c", "(J)J", "", "l", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "h", "()J", "", "j", "(J)F", "i", "()V", "start", "g", "f", "endInclusive", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderRange\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n1#2:3224\n60#3:3225\n70#3:3227\n22#4:3226\n22#4:3228\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderRange\n*L\n3153#1:3225\n3162#1:3227\n3153#1:3226\n3162#1:3228\n*E\n"})
public final class o00 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f25478b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f25479c = i00.U(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25480a;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/material3/o00$a;", "", "<init>", "()V", "Landroidx/compose/material3/o00;", "Unspecified", "J", "a", "()J", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void b() {
        }

        public final long a() {
            return o00.f25479c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ o00(long j10) {
        this.f25480a = j10;
    }

    public static final /* synthetic */ o00 b(long j10) {
        return new o00(j10);
    }

    public static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof o00) && j10 == ((o00) obj).f25480a;
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void f() {
    }

    public static final float g(long j10) {
        if (j10 != f25479c) {
            return Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void i() {
    }

    public static final float j(long j10) {
        if (j10 != f25479c) {
            return Float.intBitsToFloat((int) (j10 >> 32));
        }
        throw new IllegalStateException("SliderRange is unspecified");
    }

    public static int k(long j10) {
        return Long.hashCode(j10);
    }

    @qd.l
    public static String l(long j10) {
        if (!i00.p0(j10)) {
            return "FloatRange.Unspecified";
        }
        return j(j10) + ".." + g(j10);
    }

    public boolean equals(Object obj) {
        return d(this.f25480a, obj);
    }

    public final long h() {
        return this.f25480a;
    }

    public int hashCode() {
        return Long.hashCode(this.f25480a);
    }

    public final /* synthetic */ long m() {
        return this.f25480a;
    }

    @qd.l
    public String toString() {
        return l(this.f25480a);
    }
}