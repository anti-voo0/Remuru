package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@m2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0010B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/z2;", "", "", "packedValue", "c", "(J)J", "", "l", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "f", "()V", "i", "(J)Z", "isAuto", "j", "isDp", "k", "isPercent", "", "g", "(J)F", "value", "b", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class z2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f10733b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f10734c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f10735d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f10736e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f10737f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f10738g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10739a;

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/z2$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "value", "Landroidx/compose/foundation/layout/z2;", "a", "(F)J", "", "b", "Auto", "J", "c", "()J", "", "TypeShift", "I", "", "TypeAuto", "TypeDp", "TypePercent", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a(float f10) {
            return (((long) Float.floatToIntBits(f10)) & 4294967295L) | 4294967296L;
        }

        public final long b(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
            return (((long) Float.floatToIntBits(f10)) & 4294967295L) | 8589934592L;
        }

        public final long c() {
            return z2.f10738g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @PublishedApi
    private /* synthetic */ z2(long j10) {
        this.f10739a = j10;
    }

    public static final /* synthetic */ z2 b(long j10) {
        return new z2(j10);
    }

    @PublishedApi
    public static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof z2) && j10 == ((z2) obj).f10739a;
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    public static final float g(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        return Float.intBitsToFloat((int) j10);
    }

    public static int h(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean i(long j10) {
        return (j10 >>> 32) == 0;
    }

    public static final boolean j(long j10) {
        return (j10 >>> 32) == 1;
    }

    public static final boolean k(long j10) {
        return (j10 >>> 32) == 2;
    }

    @qd.l
    public static String l(long j10) {
        if (i(j10)) {
            return "FlexBasis.Auto";
        }
        if (j(j10)) {
            return "FlexBasis.Dp(" + g(j10) + ".dp)";
        }
        if (!k(j10)) {
            return "FlexBasis.Unknown";
        }
        return "FlexBasis.Percent(" + MathKt.L0(g(j10) * 100) + "%)";
    }

    public boolean equals(Object obj) {
        return d(this.f10739a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f10739a);
    }

    public final /* synthetic */ long m() {
        return this.f10739a;
    }

    @qd.l
    public String toString() {
        return l(this.f10739a);
    }
}