package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.text.a;

/* JADX INFO: compiled from: SubtitleViewUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class b1 {
    private b1() {
    }

    public static /* synthetic */ boolean a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return !(obj instanceof androidx.media3.common.text.h);
    }

    public static void c(a.c cVar) {
        cVar.b();
        if (cVar.k() instanceof Spanned) {
            if (!(cVar.k() instanceof Spannable)) {
                cVar.B(SpannableString.valueOf(cVar.k()));
            }
            CharSequence charSequenceK = cVar.k();
            charSequenceK.getClass();
            e((Spannable) charSequenceK, new z0());
        }
        d(cVar);
    }

    public static void d(a.c cVar) {
        cVar.D(-3.4028235E38f, Integer.MIN_VALUE);
        if (cVar.k() instanceof Spanned) {
            if (!(cVar.k() instanceof Spannable)) {
                cVar.B(SpannableString.valueOf(cVar.k()));
            }
            CharSequence charSequenceK = cVar.k();
            charSequenceK.getClass();
            e((Spannable) charSequenceK, new a1());
        }
    }

    private static void e(Spannable spannable, com.google.common.base.k0<Object> k0Var) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (k0Var.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float f(int i10, float f10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 == 0) {
            f11 = i12;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        }
        return f10 * f11;
    }
}