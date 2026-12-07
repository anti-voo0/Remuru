package androidx.media3.extractor.text.webvtt;

import androidx.media3.common.text.a;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.q;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: Mp4WebvttParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f57044b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f57045c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f57046d = 1885436268;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f57047e = 1937011815;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f57048f = 1987343459;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57049a = new s0();

    private static androidx.media3.common.text.a e(s0 s0Var, int i10) {
        CharSequence charSequenceR = null;
        a.c cVarP = null;
        while (i10 > 0) {
            j0.e(i10 >= 8, "Incomplete vtt cue box header found.");
            int iB = s0Var.B();
            int iB2 = s0Var.B();
            int i11 = iB - 8;
            String strX = r1.X(s0Var.f(), s0Var.g(), i11);
            s0Var.l0(i11);
            i10 = (i10 - 8) - i11;
            if (iB2 == f57047e) {
                cVarP = e.p(strX);
            } else if (iB2 == f57046d) {
                charSequenceR = e.r(null, strX.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceR == null) {
            charSequenceR = "";
        }
        if (cVarP == null) {
            return e.m(charSequenceR);
        }
        cVarP.B(charSequenceR);
        return cVarP.a();
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<androidx.media3.extractor.text.d> rVar) {
        this.f57049a.h0(bArr, i11 + i10);
        this.f57049a.j0(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f57049a.a() > 0) {
            j0.e(this.f57049a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iB = this.f57049a.B();
            if (this.f57049a.B() == f57048f) {
                arrayList.add(e(this.f57049a, iB - 8));
            } else {
                this.f57049a.l0(iB - 8);
            }
        }
        rVar.accept(new androidx.media3.extractor.text.d(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 2;
    }
}