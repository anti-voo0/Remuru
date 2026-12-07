package androidx.graphics.shapes;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0004\u001a4\u0010\u0010\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u000f\u001a\u00060\u0006j\u0002`\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001e\u0010\u0012\u001a\u00060\u0006j\u0002`\u0007*\u00060\u0006j\u0002`\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u0004\u001a1\u0010\"\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020!H\u0000¢\u0006\u0004\b\"\u0010#\u001a)\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020$0&H\u0080\bø\u0001\u0001¢\u0006\u0004\b)\u0010*\"\u0014\u0010,\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010+\"\u0014\u0010-\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b)\u0010+\"\u001e\u00101\u001a\u00060\u0006j\u0002`\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u00100\"\u001a\u00104\u001a\u00020\u00008\u0000X\u0080D¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b2\u00103\"\u001a\u00106\u001a\u00020\u00008\u0000X\u0080D¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b5\u00103\"\u0014\u00109\u001a\u0002078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u00108\u0082\u0002\u000e\n\u0005\b¡\u001e0\u0001\n\u0005\b\u009920\u0001¨\u0006:"}, d2 = {"", "x", "y", "e", "(FF)F", "f", "Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "d", "(FF)J", "angleRadians", "c", "(F)J", "a", "radius", "center", "n", "(FFJ)J", "p", "(J)J", "q", "(F)F", "start", "stop", "fraction", "l", "(FFF)F", "num", "mod", "m", "v0", "v1", "tolerance", "Landroidx/graphics/shapes/i;", "g", "(FFFLandroidx/graphics/shapes/i;)F", "", "tag", "Lkotlin/Function0;", "messageFactory", "", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "F", "DistanceEpsilon", "AngleEpsilon", "J", "k", "()J", "Zero", "i", "()F", "FloatPi", "j", "TwoPi", "", "Z", "DEBUG", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Utils")
@SourceDebugExtension({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\nandroidx/graphics/shapes/Utils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f46492a = 1.0E-4f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f46493b = 1.0E-6f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f46494c = androidx.collection.t.d(0.0f, 0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f46495d = 3.1415927f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f46496e = 6.2831855f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f46497f = false;

    public static final float a(float f10, float f11) {
        float fAtan2 = (float) Math.atan2(f11, f10);
        float f12 = f46496e;
        return (fAtan2 + f12) % f12;
    }

    public static final void b(@qd.l String tag, @qd.l Function0<String> messageFactory) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(messageFactory, "messageFactory");
    }

    public static final long c(float f10) {
        double d10 = f10;
        return androidx.collection.t.d((float) Math.cos(d10), (float) Math.sin(d10));
    }

    public static final long d(float f10, float f11) {
        float fE = e(f10, f11);
        if (fE > 0.0f) {
            return androidx.collection.t.d(f10 / fE, f11 / fE);
        }
        throw new IllegalArgumentException("Required distance greater than zero");
    }

    public static final float e(float f10, float f11) {
        return (float) Math.sqrt((f11 * f11) + (f10 * f10));
    }

    public static final float f(float f10, float f11) {
        return (f11 * f11) + (f10 * f10);
    }

    public static final float g(float f10, float f11, float f12, @qd.l i f13) {
        Intrinsics.p(f13, "f");
        while (f11 - f10 > f12) {
            float f14 = 2;
            float f15 = 3;
            float f16 = ((f14 * f10) + f11) / f15;
            float f17 = ((f14 * f11) + f10) / f15;
            if (f13.a(f16) < f13.a(f17)) {
                f11 = f17;
            } else {
                f10 = f16;
            }
        }
        return (f10 + f11) / 2;
    }

    public static /* synthetic */ float h(float f10, float f11, float f12, i iVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f12 = 0.001f;
        }
        return g(f10, f11, f12, iVar);
    }

    public static final float i() {
        return f46495d;
    }

    public static final float j() {
        return f46496e;
    }

    public static final long k() {
        return f46494c;
    }

    public static final float l(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final float m(float f10, float f11) {
        return ((f10 % f11) + f11) % f11;
    }

    public static final long n(float f10, float f11, long j10) {
        return r.n(r.p(c(f11), f10), j10);
    }

    public static /* synthetic */ long o(float f10, float f11, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = f46494c;
        }
        return n(f10, f11, j10);
    }

    public static final long p(long j10) {
        return androidx.collection.t.d(-r.k(j10), r.j(j10));
    }

    public static final float q(float f10) {
        return f10 * f10;
    }
}