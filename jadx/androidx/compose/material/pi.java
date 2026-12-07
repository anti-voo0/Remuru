package androidx.compose.material;

import kotlin.Metadata;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Js\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014¨\u0006\u001e"}, d2 = {"Landroidx/compose/material/pi;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "thumbColor", "disabledThumbColor", "activeTrackColor", "inactiveTrackColor", "disabledActiveTrackColor", "disabledInactiveTrackColor", "activeTickColor", "inactiveTickColor", "disabledActiveTickColor", "disabledInactiveTickColor", "Landroidx/compose/material/oi;", "a", "(JJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material/oi;", "", "b", "F", "InactiveTrackAlpha", "c", "DisabledInactiveTrackAlpha", "d", "DisabledActiveTrackAlpha", "e", "TickAlpha", "f", "DisabledTickAlpha", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class pi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final pi f18661a = new pi();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f18662b = 0.24f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f18663c = 0.12f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f18664d = 0.32f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f18665e = 0.54f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f18666f = 0.12f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f18667g = 0;

    private pi() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 27347, key = 436017687, startOffset = 25696)
    @qd.l
    @androidx.compose.runtime.q
    public final oi a(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j20;
        long j21;
        long jW;
        long j22;
        long jW2;
        long j23;
        long jW3;
        long j24;
        long jW4;
        long j25;
        long jW5;
        long j26;
        long j27 = (i12 & 1) != 0 ? sc.f19294a.a(h0Var, 6).j() : j10;
        if ((i12 & 2) != 0) {
            sc scVar = sc.f19294a;
            j20 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null), scVar.a(h0Var, 6).n());
        } else {
            j20 = j11;
        }
        long j28 = (i12 & 4) != 0 ? sc.f19294a.a(h0Var, 6).j() : j12;
        if ((i12 & 8) != 0) {
            long j29 = j28;
            jW = androidx.compose.ui.graphics.h2.w(j29, 0.24f, 0.0f, 0.0f, 0.0f, 14, null);
            j21 = j29;
        } else {
            j21 = j28;
            jW = j13;
        }
        long jW6 = (i12 & 16) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null) : j14;
        if ((i12 & 32) != 0) {
            long j30 = jW6;
            jW2 = androidx.compose.ui.graphics.h2.w(j30, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j22 = j30;
        } else {
            j22 = jW6;
            jW2 = j15;
        }
        long jW7 = (i12 & 64) != 0 ? androidx.compose.ui.graphics.h2.w(c6.d(j21, h0Var, (i10 >> 6) & 14), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if ((i12 & 128) != 0) {
            long j31 = j21;
            jW3 = androidx.compose.ui.graphics.h2.w(j31, 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            j23 = j31;
        } else {
            j23 = j21;
            jW3 = j17;
        }
        if ((i12 & 256) != 0) {
            long j32 = jW7;
            jW4 = androidx.compose.ui.graphics.h2.w(j32, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j24 = j32;
        } else {
            j24 = jW7;
            jW4 = j18;
        }
        if ((i12 & 512) != 0) {
            long j33 = jW2;
            jW5 = androidx.compose.ui.graphics.h2.w(j33, 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            j25 = j33;
        } else {
            j25 = jW2;
            jW5 = j19;
        }
        if (androidx.compose.runtime.j0.G()) {
            j26 = jW5;
            androidx.compose.runtime.j0.Q(436017687, i10, i11, "androidx.compose.material.SliderDefaults.colors (Slider.kt:605)");
        } else {
            j26 = jW5;
        }
        n7 n7Var = new n7(j27, j20, j23, jW, j22, j25, j24, jW3, jW4, j26, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n7Var;
    }
}