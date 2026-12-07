package androidx.media3.extractor.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.camera.camera2.internal.o3;
import androidx.compose.runtime.collection.e;
import androidx.media3.common.text.a;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.d;
import androidx.media3.extractor.text.q;
import com.google.common.base.c;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: Tx3gParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f56981h = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56983j = 1937013100;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56984k = 1952608120;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56986m = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56987n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56988o = 12;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56989p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56990q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56991r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f56992s = 16711680;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56993t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f56994u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56995v = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f56997x = 0.85f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f56998a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f56999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f57000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f57002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f57003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f57004g;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f56996w = "sans-serif";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f56982i = "Tx3gParser";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f56985l = "Serif";

    public a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f57000c = 0;
            this.f57001d = -1;
            this.f57002e = "sans-serif";
            this.f56999b = false;
            this.f57003f = f56997x;
            this.f57004g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f57000c = bArr[24];
        this.f57001d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f57002e = "Serif".equals(r1.X(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * c.f81833x;
        this.f57004g = i10;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f56999b = z10;
        if (z10) {
            this.f57003f = r1.w(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, 0.0f, 0.95f);
        } else {
            this.f57003f = f56997x;
        }
    }

    private void e(s0 s0Var, SpannableStringBuilder spannableStringBuilder) {
        j0.d(s0Var.a() >= 12);
        int iC0 = s0Var.c0();
        int iC02 = s0Var.c0();
        s0Var.l0(2);
        int iU = s0Var.U();
        s0Var.l0(1);
        int iB = s0Var.B();
        if (iC02 > spannableStringBuilder.length()) {
            StringBuilder sbA = o3.a("Truncating styl end (", iC02, ") to cueText.length() (");
            sbA.append(spannableStringBuilder.length());
            sbA.append(").");
            c0.n("Tx3gParser", sbA.toString());
            iC02 = spannableStringBuilder.length();
        }
        int i10 = iC02;
        if (iC0 >= i10) {
            c0.n("Tx3gParser", e.a("Ignoring styl with start (", iC0, ") >= end (", i10, ")."));
        } else {
            g(spannableStringBuilder, iU, this.f57000c, iC0, i10, 0);
            f(spannableStringBuilder, iB, this.f57001d, iC0, i10, 0);
        }
    }

    private static void f(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    private static void g(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z10 = (i10 & 1) != 0;
            boolean z11 = (i10 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z12 = (i10 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    private static void h(SpannableStringBuilder spannableStringBuilder, String str, int i10, int i11) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i10, i11, 16711713);
        }
    }

    private static String i(s0 s0Var) {
        j0.d(s0Var.a() >= 2);
        int iC0 = s0Var.c0();
        if (iC0 == 0) {
            return "";
        }
        int iG = s0Var.g();
        Charset charsetE0 = s0Var.e0();
        int iG2 = iC0 - (s0Var.g() - iG);
        if (charsetE0 == null) {
            charsetE0 = StandardCharsets.UTF_8;
        }
        return s0Var.S(iG2, charsetE0);
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<d> rVar) {
        this.f56998a.h0(bArr, i11 + i10);
        this.f56998a.j0(i10);
        String strI = i(this.f56998a);
        if (strI.isEmpty()) {
            rVar.accept(new d(k6.I(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strI);
        g(spannableStringBuilder, this.f57000c, 0, 0, spannableStringBuilder.length(), f56992s);
        f(spannableStringBuilder, this.f57001d, -1, 0, spannableStringBuilder.length(), f56992s);
        h(spannableStringBuilder, this.f57002e, 0, spannableStringBuilder.length());
        float fW = this.f57003f;
        while (this.f56998a.a() >= 8) {
            int iG = this.f56998a.g();
            int iB = this.f56998a.B();
            int iB2 = this.f56998a.B();
            if (iB2 == f56983j) {
                j0.d(this.f56998a.a() >= 2);
                int iC0 = this.f56998a.c0();
                for (int i12 = 0; i12 < iC0; i12++) {
                    e(this.f56998a, spannableStringBuilder);
                }
            } else if (iB2 == f56984k && this.f56999b) {
                j0.d(this.f56998a.a() >= 2);
                fW = r1.w(this.f56998a.c0() / this.f57004g, 0.0f, 0.95f);
            }
            this.f56998a.j0(iG + iB);
        }
        a.c cVar = new a.c();
        cVar.B(spannableStringBuilder);
        cVar.u(fW, 0);
        cVar.v(0);
        rVar.accept(new d(k6.J(cVar.a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 2;
    }
}