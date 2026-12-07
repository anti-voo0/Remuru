package androidx.graphics.shapes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Point.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a2\u0010\u0005\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001a\u0010\u0007\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001a\u0010\t\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a&\u0010\u000b\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00012\n\u0010\n\u001a\u00060\u0000j\u0002`\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a*\u0010\u000f\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00012\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a&\u0010\u0012\u001a\u00020\u0011*\u00060\u0000j\u0002`\u00012\n\u0010\n\u001a\u00060\u0000j\u0002`\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001e\u0010\u0014\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0015\u001a+\u0010\u0017\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\n\u0010\n\u001a\u00060\u0000j\u0002`\u0001H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\n\u0010\n\u001a\u00060\u0000j\u0002`\u0001H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a'\u0010\u001b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001d\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001c\u001a'\u0010\u001e\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u001a\u001a\u00020\u0002H\u0080\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001c\u001a6\u0010\"\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u001f\u001a\u00060\u0000j\u0002`\u00012\n\u0010 \u001a\u00060\u0000j\u0002`\u00012\u0006\u0010!\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a&\u0010%\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u000b\u001a\u00020$H\u0000ø\u0001\u0000¢\u0006\u0004\b%\u0010&\"\u001c\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\b\"\u001c\u0010\u0004\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\b*\f\b\u0000\u0010)\"\u00020\u00002\u00020\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "", "x", "y", "b", "(JFF)J", "h", "(J)F", "i", "other", "f", "(JJ)F", "otherX", "otherY", "e", "(JFF)F", "", "a", "(JJ)Z", "g", "(J)J", "r", "m", "(JJ)J", "n", "operand", "p", "(JF)J", "d", "o", "start", "stop", "fraction", "l", "(JJF)J", "Landroidx/graphics/shapes/s;", "q", "(JLandroidx/graphics/shapes/s;)J", "j", "k", "Point", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPoint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Point.kt\nandroidx/graphics/shapes/PointKt\n+ 2 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n48#2:140\n54#2:142\n48#2:144\n54#2:146\n48#2:148\n54#2:150\n22#3:141\n22#3:143\n22#3:145\n22#3:149\n1#4:147\n*S KotlinDebug\n*F\n+ 1 Point.kt\nandroidx/graphics/shapes/PointKt\n*L\n27#1:140\n30#1:142\n32#1:144\n32#1:146\n137#1:148\n137#1:150\n27#1:141\n30#1:143\n32#1:145\n137#1:149\n*E\n"})
public final class r {
    public static final boolean a(long j10, long j11) {
        return (k(j11) * j(j10)) - (j(j11) * k(j10)) > 0.0f;
    }

    public static final long b(long j10, float f10, float f11) {
        return androidx.collection.t.d(f10, f11);
    }

    public static long c(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if ((i10 & 2) != 0) {
            f11 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        return androidx.collection.t.d(f10, f11);
    }

    public static final long d(long j10, float f10) {
        return androidx.collection.t.d(j(j10) / f10, k(j10) / f10);
    }

    public static final float e(long j10, float f10, float f11) {
        return (k(j10) * f11) + (j(j10) * f10);
    }

    public static final float f(long j10, long j11) {
        return (k(j11) * k(j10)) + (j(j11) * j(j10));
    }

    public static final long g(long j10) {
        float fH = h(j10);
        if (fH > 0.0f) {
            return d(j10, fH);
        }
        throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
    }

    public static final float h(long j10) {
        return (float) Math.sqrt((k(j10) * k(j10)) + (j(j10) * j(j10)));
    }

    public static final float i(long j10) {
        return (k(j10) * k(j10)) + (j(j10) * j(j10));
    }

    public static final float j(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float k(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final long l(long j10, long j11, float f10) {
        return androidx.collection.t.d(b0.l(j(j10), j(j11), f10), b0.l(k(j10), k(j11), f10));
    }

    public static final long m(long j10, long j11) {
        return androidx.collection.t.d(j(j10) - j(j11), k(j10) - k(j11));
    }

    public static final long n(long j10, long j11) {
        return androidx.collection.t.d(j(j11) + j(j10), k(j11) + k(j10));
    }

    public static final long o(long j10, float f10) {
        return androidx.collection.t.d(j(j10) % f10, k(j10) % f10);
    }

    public static final long p(long j10, float f10) {
        return androidx.collection.t.d(j(j10) * f10, k(j10) * f10);
    }

    public static final long q(long j10, @qd.l s f10) {
        Intrinsics.p(f10, "f");
        long jA = f10.a(j(j10), k(j10));
        return androidx.collection.t.d(Float.intBitsToFloat((int) (jA >> 32)), Float.intBitsToFloat((int) (jA & 4294967295L)));
    }

    public static final long r(long j10) {
        return androidx.collection.t.d(-j(j10), -k(j10));
    }
}