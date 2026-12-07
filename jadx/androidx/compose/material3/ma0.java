package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\" \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0018\u0010\u0002\u001a\u00020\u0003*\u00020\u00018AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/ka0;", "Lc0/f3;", "value", "Landroidx/compose/ui/text/v4;", "c", "(Landroidx/compose/material3/ka0;Lc0/f3;)Landroidx/compose/ui/text/v4;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "d", "()Landroidx/compose/runtime/g6;", "LocalTypography", "e", "(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ma0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<ka0> f24922a = new androidx.compose.runtime.e9(new la0(), null);

    /* JADX INFO: compiled from: Typography.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24923a;

        static {
            int[] iArr = new int[c0.f3.values().length];
            try {
                iArr[c0.f3.DisplayLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c0.f3.DisplayMedium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c0.f3.DisplaySmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c0.f3.HeadlineLarge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c0.f3.HeadlineMedium.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c0.f3.HeadlineSmall.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c0.f3.TitleLarge.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[c0.f3.TitleMedium.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[c0.f3.TitleSmall.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[c0.f3.BodyLarge.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[c0.f3.BodyMedium.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[c0.f3.BodySmall.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[c0.f3.LabelLarge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[c0.f3.LabelMedium.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[c0.f3.LabelSmall.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[c0.f3.DisplayLargeEmphasized.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[c0.f3.DisplayMediumEmphasized.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[c0.f3.DisplaySmallEmphasized.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[c0.f3.HeadlineLargeEmphasized.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[c0.f3.HeadlineMediumEmphasized.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[c0.f3.HeadlineSmallEmphasized.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[c0.f3.TitleLargeEmphasized.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[c0.f3.TitleMediumEmphasized.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[c0.f3.TitleSmallEmphasized.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[c0.f3.BodyLargeEmphasized.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[c0.f3.BodyMediumEmphasized.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[c0.f3.BodySmallEmphasized.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[c0.f3.LabelLargeEmphasized.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[c0.f3.LabelMediumEmphasized.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[c0.f3.LabelSmallEmphasized.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            f24923a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ka0 b() {
        return new ka0(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    @qd.l
    public static final androidx.compose.ui.text.v4 c(@qd.l ka0 ka0Var, @qd.l c0.f3 f3Var) {
        switch (a.f24923a[f3Var.ordinal()]) {
            case 1:
                return ka0Var.k();
            case 2:
                return ka0Var.m();
            case 3:
                return ka0Var.o();
            case 4:
                return ka0Var.q();
            case 5:
                return ka0Var.s();
            case 6:
                return ka0Var.u();
            case 7:
                return ka0Var.C();
            case 8:
                return ka0Var.E();
            case 9:
                return ka0Var.G();
            case 10:
                return ka0Var.e();
            case 11:
                return ka0Var.g();
            case 12:
                return ka0Var.i();
            case 13:
                return ka0Var.w();
            case 14:
                return ka0Var.y();
            case 15:
                return ka0Var.A();
            case 16:
                return ka0Var.l();
            case 17:
                return ka0Var.n();
            case 18:
                return ka0Var.p();
            case 19:
                return ka0Var.r();
            case 20:
                return ka0Var.t();
            case 21:
                return ka0Var.v();
            case 22:
                return ka0Var.D();
            case 23:
                return ka0Var.F();
            case 24:
                return ka0Var.H();
            case 25:
                return ka0Var.f();
            case 26:
                return ka0Var.h();
            case 27:
                return ka0Var.j();
            case 28:
                return ka0Var.x();
            case 29:
                return ka0Var.z();
            case 30:
                return ka0Var.B();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<ka0> d() {
        return f24922a;
    }

    @qd.l
    @JvmName(name = "getValue")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.text.v4 e(@qd.l c0.f3 f3Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1049072145, i10, -1, "androidx.compose.material3.<get-value> (Typography.kt:524)");
        }
        androidx.compose.ui.text.v4 v4VarC = c(qj.f26453a.e(h0Var, 6), f3Var);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v4VarC;
    }
}