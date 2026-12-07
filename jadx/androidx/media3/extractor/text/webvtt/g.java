package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.text.q;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: WebvttParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f57148c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f57149d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f57150e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f57151f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f57152g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f57153h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57154i = "NOTE";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57155j = "STYLE";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57156a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f57157b = new b();

    private static int e(s0 s0Var) {
        int i10 = -1;
        int iG = 0;
        while (i10 == -1) {
            iG = s0Var.g();
            String strE = s0Var.E(StandardCharsets.UTF_8);
            i10 = strE == null ? 0 : "STYLE".equals(strE) ? 2 : strE.startsWith("NOTE") ? 1 : 3;
        }
        s0Var.j0(iG);
        return i10;
    }

    private static void f(s0 s0Var) {
        do {
            s0Var.getClass();
        } while (!TextUtils.isEmpty(s0Var.E(StandardCharsets.UTF_8)));
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<androidx.media3.extractor.text.d> rVar) {
        s0 s0Var;
        d dVarN;
        this.f57156a.h0(bArr, i11 + i10);
        this.f57156a.j0(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.e(this.f57156a);
            do {
                s0Var = this.f57156a;
                s0Var.getClass();
            } while (!TextUtils.isEmpty(s0Var.E(StandardCharsets.UTF_8)));
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iE = e(this.f57156a);
                if (iE == 0) {
                    androidx.media3.extractor.text.h.c(new j(arrayList2), bVar, rVar);
                    return;
                }
                if (iE == 1) {
                    f(this.f57156a);
                } else if (iE == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f57156a.D();
                    arrayList.addAll(this.f57157b.d(this.f57156a));
                } else if (iE == 3 && (dVarN = e.n(this.f57156a, arrayList)) != null) {
                    arrayList2.add(dVarN);
                }
            }
        } catch (ParserException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 1;
    }
}