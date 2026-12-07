package androidx.media3.ui;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.common.util.r1;
import androidx.media3.ui.u0;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class h implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f58156a;

    public h(Resources resources) {
        resources.getClass();
        this.f58156a = resources;
    }

    private String b(androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.H;
        return (i10 == -1 || i10 < 1) ? "" : i10 != 1 ? i10 != 2 ? (i10 == 6 || i10 == 7) ? this.f58156a.getString(u0.k.N) : i10 != 8 ? this.f58156a.getString(u0.k.M) : this.f58156a.getString(u0.k.O) : this.f58156a.getString(u0.k.L) : this.f58156a.getString(u0.k.C);
    }

    private String c(androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.f48322j;
        return i10 == -1 ? "" : this.f58156a.getString(u0.k.B, Float.valueOf(i10 / 1000000.0f));
    }

    private String d(androidx.media3.common.m0 m0Var) {
        return TextUtils.isEmpty(m0Var.f48314b) ? "" : m0Var.f48314b;
    }

    private String e(androidx.media3.common.m0 m0Var) {
        String strJ = j(f(m0Var), h(m0Var));
        return TextUtils.isEmpty(strJ) ? d(m0Var) : strJ;
    }

    private String f(androidx.media3.common.m0 m0Var) {
        String str = m0Var.f48316d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale localeU0 = r1.u0();
        String displayName = localeForLanguageTag.getDisplayName(localeU0);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeU0) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.f48335w;
        int i11 = m0Var.f48336x;
        return (i10 == -1 || i11 == -1) ? "" : this.f58156a.getString(u0.k.D, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String h(androidx.media3.common.m0 m0Var) {
        String string = (m0Var.f48318f & 2) != 0 ? this.f58156a.getString(u0.k.E) : "";
        if ((m0Var.f48318f & 4) != 0) {
            string = j(string, this.f58156a.getString(u0.k.H));
        }
        if ((m0Var.f48318f & 8) != 0) {
            string = j(string, this.f58156a.getString(u0.k.G));
        }
        return (m0Var.f48318f & 1088) != 0 ? j(string, this.f58156a.getString(u0.k.F)) : string;
    }

    private static int i(androidx.media3.common.m0 m0Var) {
        int iN = androidx.media3.common.h1.n(m0Var.f48328p);
        if (iN != -1) {
            return iN;
        }
        if (androidx.media3.common.h1.q(m0Var.f48323k) != null) {
            return 2;
        }
        if (androidx.media3.common.h1.d(m0Var.f48323k) != null) {
            return 1;
        }
        if (m0Var.f48335w == -1 && m0Var.f48336x == -1) {
            return (m0Var.H == -1 && m0Var.I == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.f58156a.getString(u0.k.A, string, str);
            }
        }
        return string;
    }

    @Override // androidx.media3.ui.d1
    public String a(androidx.media3.common.m0 m0Var) {
        int i10 = i(m0Var);
        String strJ = i10 == 2 ? j(h(m0Var), g(m0Var), c(m0Var)) : i10 == 1 ? j(e(m0Var), b(m0Var), c(m0Var)) : e(m0Var);
        if (!strJ.isEmpty()) {
            return strJ;
        }
        String str = m0Var.f48316d;
        return (str == null || str.trim().isEmpty()) ? this.f58156a.getString(u0.k.P) : this.f58156a.getString(u0.k.Q, str);
    }
}