package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u009b\u0001\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u00020\u0004*\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/w50;", "", "<init>", "()V", "Landroidx/compose/material3/v50;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/v50;", "Landroidx/compose/ui/graphics/h2;", "clockDialColor", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "selectorColor", "containerColor", "periodSelectorBorderColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "b", "(JJJJJJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/v50;", "Landroidx/compose/material3/g80;", "d", "(Landroidx/compose/runtime/h0;I)I", "Landroidx/compose/material3/o6;", "c", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/v50;", "defaultTimePickerColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2144:1\n1#2:2145\n*E\n"})
public final class w50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final w50 f28388a = new w50();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f28389b = 0;

    private w50() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final v50 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2085808058, i10, -1, "androidx.compose.material3.TimePickerDefaults.colors (TimePicker.kt:284)");
        }
        v50 v50VarC = c(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v50VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final v50 b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        long j35;
        long j36;
        long j37;
        long j38;
        long j39;
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j30 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j30 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j31 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j31 = j17;
        }
        long j40 = j24;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j32 = j18;
        }
        long j41 = j32;
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j33 = j19;
        }
        long j42 = j33;
        if ((i12 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j34 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j34 = j20;
        }
        long j43 = j34;
        if ((i12 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j35 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j35 = j21;
        }
        long j44 = j35;
        if ((i12 & 4096) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j36 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j36 = j22;
        }
        if ((i12 & 8192) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j37 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j37 = j23;
        }
        if (androidx.compose.runtime.j0.G()) {
            j38 = j36;
            j39 = j25;
            androidx.compose.runtime.j0.Q(-646352288, i10, i11, "androidx.compose.material3.TimePickerDefaults.colors (TimePicker.kt:331)");
        } else {
            j38 = j36;
            j39 = j25;
        }
        long j45 = j27;
        long j46 = j28;
        long j47 = j29;
        long j48 = j39;
        v50 v50VarB = c(qj.f26453a.a(h0Var, 6)).b(j40, j45, j46, j47, j48, j26, j30, j31, j41, j42, j43, j44, j38, j37);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v50VarB;
    }

    @qd.l
    public final v50 c(@qd.l o6 o6Var) {
        v50 v50VarY = o6Var.Y();
        if (v50VarY != null) {
            return v50VarY;
        }
        c0.b3 b3Var = c0.b3.f66760a;
        long jO = r6.o(o6Var, b3Var.a());
        long jO2 = r6.o(o6Var, b3Var.d());
        long jO3 = r6.o(o6Var, b3Var.n());
        long jO4 = r6.o(o6Var, b3Var.h());
        long jO5 = r6.o(o6Var, b3Var.o());
        long jO6 = r6.o(o6Var, b3Var.x());
        long jO7 = r6.o(o6Var, b3Var.z());
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        v50 v50Var = new v50(jO, jO4, jO5, jO6, jO2, jO3, jO7, androidx.compose.ui.graphics.h2.f32506n, r6.o(o6Var, b3Var.C()), r6.o(o6Var, b3Var.G()), r6.o(o6Var, b3Var.P()), r6.o(o6Var, b3Var.W()), r6.o(o6Var, b3Var.S()), r6.o(o6Var, b3Var.Z()), null);
        o6Var.P1(v50Var);
        return v50Var;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final int d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(517161502, i10, -1, "androidx.compose.material3.TimePickerDefaults.layoutType (TimePicker.kt:381)");
        }
        int iJ1 = t70.J1(h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return iJ1;
    }
}