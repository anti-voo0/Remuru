package androidx.compose.ui.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.ui.text.f4;
import androidx.compose.ui.text.style.e;
import androidx.compose.ui.text.style.g;
import androidx.compose.ui.text.style.l;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidParagraph.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0004\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001b\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010\u0004¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/style/l;", "align", "", "m", "(I)I", "Landroidx/compose/ui/text/style/e;", "hyphens", "o", "Landroidx/compose/ui/text/style/g$b;", "breakStrategy", "n", "Landroidx/compose/ui/text/style/g$c;", "lineBreakStrictness", "p", "Landroidx/compose/ui/text/style/g$d;", "lineBreakWordStyle", "q", "Landroidx/compose/ui/text/android/n1;", "maxHeight", "k", "(Landroidx/compose/ui/text/android/n1;I)I", "Landroidx/compose/ui/text/v4;", "textStyle", "", "ellipsis", "l", "(Landroidx/compose/ui/text/v4;Z)Z", "", "j", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Landroidx/compose/ui/text/f4;", "r", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!androidx.compose.ui.text.android.s0.a(spannableString, y0.c.class)) {
            spannableString.setSpan(new y0.c(), spannableString.length() - 1, spannableString.length() - 1, 33);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(androidx.compose.ui.text.android.n1 n1Var, int i10) {
        int iR = n1Var.r();
        for (int i11 = 0; i11 < iR; i11++) {
            if (n1Var.q(i11) > i10) {
                return i11;
            }
        }
        return n1Var.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(v4 v4Var, boolean z10) {
        if (z10 && !androidx.compose.ui.unit.a0.j(v4Var.E(), androidx.compose.ui.unit.b0.m(0))) {
            long jE = v4Var.E();
            androidx.compose.ui.unit.a0.f37194b.getClass();
            if (!androidx.compose.ui.unit.a0.j(jE, androidx.compose.ui.unit.a0.f37196d)) {
                int iR = v4Var.R();
                l.a aVar = androidx.compose.ui.text.style.l.f37047b;
                aVar.getClass();
                if (iR != androidx.compose.ui.text.style.l.f37054i) {
                    int iR2 = v4Var.R();
                    aVar.getClass();
                    if (iR2 != androidx.compose.ui.text.style.l.f37052g) {
                        int iR3 = v4Var.R();
                        aVar.getClass();
                        if (iR3 != androidx.compose.ui.text.style.l.f37051f) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i10) {
        l.a aVar = androidx.compose.ui.text.style.l.f37047b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.l.f37048c) {
            return 3;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.l.f37049d) {
            return 4;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.l.f37050e) {
            return 2;
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.l.f37052g) {
            return 0;
        }
        aVar.getClass();
        return i10 == androidx.compose.ui.text.style.l.f37053h ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i10) {
        g.b.a aVar = g.b.f37004b;
        aVar.getClass();
        if (i10 == g.b.f37005c) {
            return 0;
        }
        aVar.getClass();
        if (i10 == g.b.f37006d) {
            return 1;
        }
        aVar.getClass();
        return i10 == g.b.f37007e ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i10) {
        e.a aVar = androidx.compose.ui.text.style.e.f36993b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.e.f36995d) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        aVar.getClass();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i10) {
        g.c.a aVar = g.c.f37010b;
        aVar.getClass();
        if (i10 == g.c.f37011c) {
            return 0;
        }
        aVar.getClass();
        if (i10 == g.c.f37012d) {
            return 1;
        }
        aVar.getClass();
        if (i10 == g.c.f37013e) {
            return 2;
        }
        aVar.getClass();
        return i10 == g.c.f37014f ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(int i10) {
        g.d.a aVar = g.d.f37017b;
        aVar.getClass();
        if (i10 == g.d.f37018c) {
            return 0;
        }
        aVar.getClass();
        return i10 == g.d.f37019d ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i10) {
        f4.a aVar = f4.f36363b;
        aVar.getClass();
        if (i10 == f4.f36364c) {
            return 0;
        }
        aVar.getClass();
        return i10 == f4.f36365d ? 1 : 0;
    }
}