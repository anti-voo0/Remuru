package androidx.media3.ui;

import android.text.BidiFormatter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextDirectionHeuristics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BidiUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f58080d = "BidiUtils";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.common.base.o0 f58077a = com.google.common.base.o0.j("\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.common.base.o0 f58078b = com.google.common.base.o0.j("\r\n");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.common.base.a0 f58079c = com.google.common.base.a0.p("\n");

    b() {
    }

    @xc.e(expression = {"#1"}, result = true)
    static boolean a(@androidx.annotation.q0 CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            byte directionality = Character.getDirectionality(iCodePointAt);
            if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public static CharSequence b(CharSequence charSequence) {
        Spanned spanned;
        Object[] spans;
        int[] iArr;
        int[] iArr2;
        List<String> listO;
        int i10;
        BidiFormatter bidiFormatter = BidiFormatter.getInstance();
        int i11 = 0;
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
            spans = spanned.getSpans(0, charSequence.length(), Object.class);
            iArr = new int[spans.length];
            iArr2 = new int[spans.length];
            Arrays.fill(iArr, -1);
            Arrays.fill(iArr2, -1);
        } else {
            spanned = null;
            spans = null;
            iArr = null;
            iArr2 = null;
        }
        if (charSequence.toString().contains("\r\n")) {
            listO = f58078b.o(charSequence);
            i10 = 2;
        } else {
            listO = f58077a.o(charSequence);
            i10 = 1;
        }
        ArrayList arrayList = new ArrayList(listO.size());
        int i12 = 0;
        int iA = 0;
        for (String str : listO) {
            String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
            if (spans != null) {
                spanned.getClass();
                iArr.getClass();
                iArr2.getClass();
                int length = strUnicodeWrap.length() - str.length();
                if (length > 0) {
                    i12++;
                }
                for (int i13 = i11; i13 < spans.length; i13++) {
                    if (iArr[i13] < 0 && spanned.getSpanStart(spans[i13]) >= iA) {
                        if (spanned.getSpanStart(spans[i13]) < str.length() + iA) {
                            iArr[i13] = i12;
                        }
                    }
                    if (iArr2[i13] < 0 && spanned.getSpanEnd(spans[i13]) - 1 >= iA && spanned.getSpanEnd(spans[i13]) - 1 < str.length() + iA) {
                        iArr2[i13] = i12;
                    }
                }
                iA = a.a(str, i10, iA);
                if (length > 0) {
                    i12++;
                }
            }
            arrayList.add(strUnicodeWrap);
            i11 = 0;
        }
        com.google.common.base.a0 a0Var = f58079c;
        a0Var.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0Var.m(arrayList.iterator()));
        if (spans != null) {
            spanned.getClass();
            iArr.getClass();
            iArr2.getClass();
            for (int i14 = 0; i14 < spans.length; i14++) {
                int spanStart = spanned.getSpanStart(spans[i14]) + iArr[i14];
                int spanEnd = spanned.getSpanEnd(spans[i14]) + iArr2[i14];
                int spanFlags = spanned.getSpanFlags(spans[i14]);
                if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                    StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Span out of bounds: start=", spanStart, ",end=", spanEnd, ",len=");
                    sbA.append(spannableStringBuilder.length());
                    androidx.media3.common.util.c0.n("BidiUtils", sbA.toString());
                } else {
                    spannableStringBuilder.setSpan(spans[i14], spanStart, spanEnd, spanFlags);
                }
            }
        }
        return spannableStringBuilder;
    }
}