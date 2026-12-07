package kotlin.ranges;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import qd.l;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/ranges/g", "kotlin/ranges/h"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class RangesKt extends h {
    private RangesKt() {
    }

    public static float A(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public static int B(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static long C(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    @SinceKotlin(version = "1.1")
    @l
    public static ClosedFloatingPointRange e(float f10, float f11) {
        return new b(f10, f11);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static OpenEndRange g(double d10, double d11) {
        return new e(d10, d11);
    }

    public static double s(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    public static float t(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static int u(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static long v(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static double z(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }
}