package androidx.media3.extractor.text;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.q;
import java.util.List;

/* JADX INFO: compiled from: LegacySubtitleUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class h {
    private h() {
    }

    private static int a(j jVar, long j10) {
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iC = jVar.c(j10);
        if (iC == -1) {
            iC = jVar.b();
        }
        return (iC <= 0 || jVar.a(iC + (-1)) != j10) ? iC : iC - 1;
    }

    private static void b(j jVar, int i10, androidx.media3.common.util.r<d> rVar) {
        long jA = jVar.a(i10);
        List<androidx.media3.common.text.a> listD = jVar.d(jA);
        if (listD.isEmpty()) {
            return;
        }
        if (i10 == jVar.b() - 1) {
            throw new IllegalStateException();
        }
        long jA2 = jVar.a(i10 + 1) - jVar.a(i10);
        if (jA2 > 0) {
            rVar.accept(new d(listD, jA, jA2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(j jVar, q.b bVar, androidx.media3.common.util.r<d> rVar) {
        boolean z10;
        int iA = a(jVar, bVar.f56757a);
        if (bVar.f56757a == -9223372036854775807L || iA >= jVar.b()) {
            z10 = false;
        } else {
            List<androidx.media3.common.text.a> listD = jVar.d(bVar.f56757a);
            long jA = jVar.a(iA);
            if (!listD.isEmpty()) {
                long j10 = bVar.f56757a;
                if (j10 < jA) {
                    rVar.accept(new d(listD, j10, jA - j10));
                    z10 = true;
                }
            }
        }
        for (int i10 = iA; i10 < jVar.b(); i10++) {
            b(jVar, i10, rVar);
        }
        if (bVar.f56758b) {
            if (z10) {
                iA--;
            }
            for (int i11 = 0; i11 < iA; i11++) {
                b(jVar, i11, rVar);
            }
            if (z10) {
                rVar.accept(new d(jVar.d(bVar.f56757a), jVar.a(iA), bVar.f56757a - jVar.a(iA)));
            }
        }
    }
}