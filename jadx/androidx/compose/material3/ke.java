package androidx.compose.material3;

import android.R;
import android.content.Context;
import android.os.Build;
import b0.a;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: DynamicTonalPalette.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a\u001d\u0010\f\u001a\u00020\t*\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/compose/material3/r80;", "g", "(Landroid/content/Context;)Landroidx/compose/material3/r80;", "Landroidx/compose/material3/o6;", "d", "(Landroid/content/Context;)Landroidx/compose/material3/o6;", "a", "Landroidx/compose/ui/graphics/h2;", "", "newLuminance", "h", "(JF)J", "tonalPalette", "e", "(Landroidx/compose/material3/r80;)Landroidx/compose/material3/o6;", "f", "b", "c", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "DynamicTonalPaletteKt")
public final class ke {
    @qd.l
    @androidx.annotation.x0(31)
    public static final o6 a(@qd.l Context context) {
        return Build.VERSION.SDK_INT >= 34 ? c(context) : b(g(context));
    }

    @qd.l
    @androidx.annotation.x0(31)
    public static final o6 b(@qd.l r80 r80Var) {
        long jF0 = r80Var.f0();
        long jZ = r80Var.Z();
        long jA0 = r80Var.a0();
        long jG0 = r80Var.g0();
        long jB0 = r80Var.b0();
        long jS0 = r80Var.s0();
        long jM0 = r80Var.m0();
        long jN0 = r80Var.n0();
        long jT0 = r80Var.t0();
        long jF02 = r80Var.F0();
        long jZ0 = r80Var.z0();
        long jA02 = r80Var.A0();
        long jG02 = r80Var.G0();
        long jK = r80Var.K();
        long jP = r80Var.P();
        long jK2 = r80Var.K();
        long jP2 = r80Var.P();
        long jG = r80Var.G();
        long jN = r80Var.N();
        long jP3 = r80Var.P();
        long jD = r80Var.D();
        long jL = r80Var.L();
        long jG2 = r80Var.G();
        long jY = r80Var.y();
        long jF = r80Var.F();
        long jK3 = r80Var.K();
        return r6.m(jF0, jZ, jA0, jG0, jB0, jS0, jM0, jN0, jT0, jF02, jZ0, jA02, jG02, jK, jP, jK2, jP2, jG, jN, r80Var.f0(), jP3, jD, 0L, 0L, 0L, 0L, jL, jG2, jY, jF, r80Var.B(), r80Var.C(), r80Var.E(), r80Var.z(), r80Var.H(), jK3, r80Var.g0(), r80Var.f0(), r80Var.X(), r80Var.a0(), r80Var.t0(), r80Var.s0(), r80Var.k0(), r80Var.n0(), r80Var.G0(), r80Var.F0(), r80Var.x0(), r80Var.A0(), 62914560, 0, null);
    }

    @qd.l
    @androidx.annotation.x0(34)
    public static final o6 c(@qd.l Context context) {
        m6 m6Var = m6.f24903a;
        long jA = m6Var.a(context, R.color.system_primary_dark);
        long jA2 = m6Var.a(context, R.color.system_on_primary_dark);
        long jA3 = m6Var.a(context, R.color.system_primary_container_dark);
        long jA4 = m6Var.a(context, R.color.system_on_primary_container_dark);
        long jA5 = m6Var.a(context, R.color.system_primary_light);
        long jA6 = m6Var.a(context, R.color.system_secondary_dark);
        long jA7 = m6Var.a(context, R.color.system_on_secondary_dark);
        long jA8 = m6Var.a(context, R.color.system_secondary_container_dark);
        long jA9 = m6Var.a(context, R.color.system_on_secondary_container_dark);
        long jA10 = m6Var.a(context, R.color.system_tertiary_dark);
        long jA11 = m6Var.a(context, R.color.system_on_tertiary_dark);
        long jA12 = m6Var.a(context, R.color.system_tertiary_container_dark);
        long jA13 = m6Var.a(context, R.color.system_on_tertiary_container_dark);
        long jA14 = m6Var.a(context, R.color.system_background_dark);
        long jA15 = m6Var.a(context, R.color.system_on_background_dark);
        long jA16 = m6Var.a(context, R.color.system_surface_dark);
        long jA17 = m6Var.a(context, R.color.system_on_surface_dark);
        long jA18 = m6Var.a(context, R.color.system_surface_variant_dark);
        long jA19 = m6Var.a(context, R.color.system_on_surface_variant_dark);
        long jA20 = m6Var.a(context, R.color.system_surface_light);
        long jA21 = m6Var.a(context, R.color.system_on_surface_light);
        long jA22 = m6Var.a(context, R.color.system_outline_dark);
        long jA23 = m6Var.a(context, R.color.system_outline_variant_dark);
        long jA24 = m6Var.a(context, R.color.system_surface_bright_dark);
        long jA25 = m6Var.a(context, R.color.system_surface_dim_dark);
        return r6.m(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, m6Var.a(context, R.color.system_primary_dark), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, m6Var.a(context, R.color.system_surface_container_dark), m6Var.a(context, R.color.system_surface_container_high_dark), m6Var.a(context, R.color.system_surface_container_highest_dark), m6Var.a(context, R.color.system_surface_container_low_dark), m6Var.a(context, R.color.system_surface_container_lowest_dark), jA25, m6Var.a(context, R.color.system_primary_fixed), m6Var.a(context, R.color.system_primary_fixed_dim), m6Var.a(context, R.color.system_on_primary_fixed), m6Var.a(context, R.color.system_on_primary_fixed_variant), m6Var.a(context, R.color.system_secondary_fixed), m6Var.a(context, R.color.system_secondary_fixed_dim), m6Var.a(context, R.color.system_on_secondary_fixed), m6Var.a(context, R.color.system_on_secondary_fixed_variant), m6Var.a(context, R.color.system_tertiary_fixed), m6Var.a(context, R.color.system_tertiary_fixed_dim), m6Var.a(context, R.color.system_on_tertiary_fixed), m6Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    @qd.l
    @androidx.annotation.x0(31)
    public static final o6 d(@qd.l Context context) {
        return Build.VERSION.SDK_INT >= 34 ? f(context) : e(g(context));
    }

    @qd.l
    @androidx.annotation.x0(31)
    public static final o6 e(@qd.l r80 r80Var) {
        long jB0 = r80Var.b0();
        long jY = r80Var.Y();
        long jG0 = r80Var.g0();
        long jX = r80Var.X();
        long jF0 = r80Var.f0();
        long jO0 = r80Var.o0();
        long jL0 = r80Var.l0();
        long jT0 = r80Var.t0();
        long jK0 = r80Var.k0();
        long jB02 = r80Var.B0();
        long jY0 = r80Var.y0();
        long jG02 = r80Var.G0();
        long jX0 = r80Var.x0();
        long jU = r80Var.U();
        long jZ = r80Var.z();
        long jU2 = r80Var.U();
        long jZ2 = r80Var.z();
        long jP = r80Var.P();
        long jG = r80Var.G();
        long jD = r80Var.D();
        long jS = r80Var.S();
        long J = r80Var.J();
        long jN = r80Var.N();
        long jY2 = r80Var.y();
        long jU3 = r80Var.U();
        long jO = r80Var.O();
        return r6.x(jB0, jY, jG0, jX, jF0, jO0, jL0, jT0, jK0, jB02, jY0, jG02, jX0, jU, jZ, jU2, jZ2, jP, jG, r80Var.b0(), jD, jS, 0L, 0L, 0L, 0L, J, jN, jY2, jU3, r80Var.R(), r80Var.Q(), r80Var.P(), r80Var.T(), r80Var.A(), jO, r80Var.g0(), r80Var.f0(), r80Var.X(), r80Var.a0(), r80Var.t0(), r80Var.s0(), r80Var.k0(), r80Var.n0(), r80Var.G0(), r80Var.F0(), r80Var.x0(), r80Var.A0(), 62914560, 0, null);
    }

    @qd.l
    @androidx.annotation.x0(34)
    public static final o6 f(@qd.l Context context) {
        m6 m6Var = m6.f24903a;
        long jA = m6Var.a(context, R.color.system_primary_light);
        long jA2 = m6Var.a(context, R.color.system_on_primary_light);
        long jA3 = m6Var.a(context, R.color.system_primary_container_light);
        long jA4 = m6Var.a(context, R.color.system_on_primary_container_light);
        long jA5 = m6Var.a(context, R.color.system_primary_dark);
        long jA6 = m6Var.a(context, R.color.system_secondary_light);
        long jA7 = m6Var.a(context, R.color.system_on_secondary_light);
        long jA8 = m6Var.a(context, R.color.system_secondary_container_light);
        long jA9 = m6Var.a(context, R.color.system_on_secondary_container_light);
        long jA10 = m6Var.a(context, R.color.system_tertiary_light);
        long jA11 = m6Var.a(context, R.color.system_on_tertiary_light);
        long jA12 = m6Var.a(context, R.color.system_tertiary_container_light);
        long jA13 = m6Var.a(context, R.color.system_on_tertiary_container_light);
        long jA14 = m6Var.a(context, R.color.system_background_light);
        long jA15 = m6Var.a(context, R.color.system_on_background_light);
        long jA16 = m6Var.a(context, R.color.system_surface_light);
        long jA17 = m6Var.a(context, R.color.system_on_surface_light);
        long jA18 = m6Var.a(context, R.color.system_surface_variant_light);
        long jA19 = m6Var.a(context, R.color.system_on_surface_variant_light);
        long jA20 = m6Var.a(context, R.color.system_surface_dark);
        long jA21 = m6Var.a(context, R.color.system_on_surface_dark);
        long jA22 = m6Var.a(context, R.color.system_outline_light);
        long jA23 = m6Var.a(context, R.color.system_outline_variant_light);
        long jA24 = m6Var.a(context, R.color.system_surface_bright_light);
        long jA25 = m6Var.a(context, R.color.system_surface_dim_light);
        return r6.x(jA, jA2, jA3, jA4, jA5, jA6, jA7, jA8, jA9, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, m6Var.a(context, R.color.system_primary_light), jA20, jA21, 0L, 0L, 0L, 0L, jA22, jA23, 0L, jA24, m6Var.a(context, R.color.system_surface_container_light), m6Var.a(context, R.color.system_surface_container_high_light), m6Var.a(context, R.color.system_surface_container_highest_light), m6Var.a(context, R.color.system_surface_container_low_light), m6Var.a(context, R.color.system_surface_container_lowest_light), jA25, m6Var.a(context, R.color.system_primary_fixed), m6Var.a(context, R.color.system_primary_fixed_dim), m6Var.a(context, R.color.system_on_primary_fixed), m6Var.a(context, R.color.system_on_primary_fixed_variant), m6Var.a(context, R.color.system_secondary_fixed), m6Var.a(context, R.color.system_secondary_fixed_dim), m6Var.a(context, R.color.system_on_secondary_fixed), m6Var.a(context, R.color.system_on_secondary_fixed_variant), m6Var.a(context, R.color.system_tertiary_fixed), m6Var.a(context, R.color.system_tertiary_fixed_dim), m6Var.a(context, R.color.system_on_tertiary_fixed), m6Var.a(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0, null);
    }

    @qd.l
    @androidx.annotation.x0(31)
    public static final r80 g(@qd.l Context context) {
        m6 m6Var = m6.f24903a;
        return new r80(m6Var.a(context, R.color.system_neutral1_0), m6Var.a(context, R.color.system_neutral1_10), h(m6Var.a(context, R.color.system_neutral1_600), 98.0f), h(m6Var.a(context, R.color.system_neutral1_600), 96.0f), m6Var.a(context, R.color.system_neutral1_50), h(m6Var.a(context, R.color.system_neutral1_600), 94.0f), h(m6Var.a(context, R.color.system_neutral1_600), 92.0f), m6Var.a(context, R.color.system_neutral1_100), h(m6Var.a(context, R.color.system_neutral1_600), 87.0f), m6Var.a(context, R.color.system_neutral1_200), m6Var.a(context, R.color.system_neutral1_300), m6Var.a(context, R.color.system_neutral1_400), m6Var.a(context, R.color.system_neutral1_500), m6Var.a(context, R.color.system_neutral1_600), m6Var.a(context, R.color.system_neutral1_700), h(m6Var.a(context, R.color.system_neutral1_600), 24.0f), h(m6Var.a(context, R.color.system_neutral1_600), 22.0f), m6Var.a(context, R.color.system_neutral1_800), h(m6Var.a(context, R.color.system_neutral1_600), 17.0f), h(m6Var.a(context, R.color.system_neutral1_600), 12.0f), m6Var.a(context, R.color.system_neutral1_900), h(m6Var.a(context, R.color.system_neutral1_600), 6.0f), h(m6Var.a(context, R.color.system_neutral1_600), 4.0f), m6Var.a(context, R.color.system_neutral1_1000), m6Var.a(context, R.color.system_neutral2_0), m6Var.a(context, R.color.system_neutral2_10), h(m6Var.a(context, R.color.system_neutral2_600), 98.0f), h(m6Var.a(context, R.color.system_neutral2_600), 96.0f), m6Var.a(context, R.color.system_neutral2_50), h(m6Var.a(context, R.color.system_neutral2_600), 94.0f), h(m6Var.a(context, R.color.system_neutral2_600), 92.0f), m6Var.a(context, R.color.system_neutral2_100), h(m6Var.a(context, R.color.system_neutral2_600), 87.0f), m6Var.a(context, R.color.system_neutral2_200), m6Var.a(context, R.color.system_neutral2_300), m6Var.a(context, R.color.system_neutral2_400), m6Var.a(context, R.color.system_neutral2_500), m6Var.a(context, R.color.system_neutral2_600), m6Var.a(context, R.color.system_neutral2_700), h(m6Var.a(context, R.color.system_neutral2_600), 24.0f), h(m6Var.a(context, R.color.system_neutral2_600), 22.0f), m6Var.a(context, R.color.system_neutral2_800), h(m6Var.a(context, R.color.system_neutral2_600), 17.0f), h(m6Var.a(context, R.color.system_neutral2_600), 12.0f), m6Var.a(context, R.color.system_neutral2_900), h(m6Var.a(context, R.color.system_neutral2_600), 6.0f), h(m6Var.a(context, R.color.system_neutral2_600), 4.0f), m6Var.a(context, R.color.system_neutral2_1000), m6Var.a(context, R.color.system_accent1_0), m6Var.a(context, R.color.system_accent1_10), m6Var.a(context, R.color.system_accent1_50), m6Var.a(context, R.color.system_accent1_100), m6Var.a(context, R.color.system_accent1_200), m6Var.a(context, R.color.system_accent1_300), m6Var.a(context, R.color.system_accent1_400), m6Var.a(context, R.color.system_accent1_500), m6Var.a(context, R.color.system_accent1_600), m6Var.a(context, R.color.system_accent1_700), m6Var.a(context, R.color.system_accent1_800), m6Var.a(context, R.color.system_accent1_900), m6Var.a(context, R.color.system_accent1_1000), m6Var.a(context, R.color.system_accent2_0), m6Var.a(context, R.color.system_accent2_10), m6Var.a(context, R.color.system_accent2_50), m6Var.a(context, R.color.system_accent2_100), m6Var.a(context, R.color.system_accent2_200), m6Var.a(context, R.color.system_accent2_300), m6Var.a(context, R.color.system_accent2_400), m6Var.a(context, R.color.system_accent2_500), m6Var.a(context, R.color.system_accent2_600), m6Var.a(context, R.color.system_accent2_700), m6Var.a(context, R.color.system_accent2_800), m6Var.a(context, R.color.system_accent2_900), m6Var.a(context, R.color.system_accent2_1000), m6Var.a(context, R.color.system_accent3_0), m6Var.a(context, R.color.system_accent3_10), m6Var.a(context, R.color.system_accent3_50), m6Var.a(context, R.color.system_accent3_100), m6Var.a(context, R.color.system_accent3_200), m6Var.a(context, R.color.system_accent3_300), m6Var.a(context, R.color.system_accent3_400), m6Var.a(context, R.color.system_accent3_500), m6Var.a(context, R.color.system_accent3_600), m6Var.a(context, R.color.system_accent3_700), m6Var.a(context, R.color.system_accent3_800), m6Var.a(context, R.color.system_accent3_900), m6Var.a(context, R.color.system_accent3_1000), null);
    }

    public static final long h(long j10, @androidx.annotation.x(from = 0.0d, to = c0.i1.f67289o) float f10) {
        double d10 = f10;
        if ((d10 < 1.0E-4d) || (d10 > 99.9999d)) {
            return androidx.compose.ui.graphics.j2.b(b0.b.f66055a.b(d10));
        }
        a.C0675a c0675a = b0.a.f66041i;
        b0.a aVarB = c0675a.b(androidx.compose.ui.graphics.j2.t(j10));
        return androidx.compose.ui.graphics.j2.b(c0675a.f(aVarB.e(), aVarB.d(), f10));
    }
}