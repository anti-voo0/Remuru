package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.metadata.id3.h;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.util.s0 f55572a = new androidx.media3.common.util.s0(10);

    private boolean c(t tVar, int i10) throws IOException {
        int i11 = 0;
        do {
            int i12 = i11 % 10;
            int i13 = i12 + 10;
            if (i12 == 0 && i11 != 0) {
                System.arraycopy(this.f55572a.f(), 10, this.f55572a.f(), 0, 9);
            }
            int i14 = i11 != 0 ? 1 : 10;
            try {
                tVar.j(this.f55572a.f(), i13 - i14, i14);
                this.f55572a.j0(i12);
                this.f55572a.i0(i13);
                if (this.f55572a.s() == 4801587) {
                    return true;
                }
                if (o0.j(this.f55572a.q()) != -1) {
                    return false;
                }
                if (i11 == 0) {
                    this.f55572a.d(20);
                }
                i11++;
            } catch (EOFException unused) {
            }
        } while (i11 <= i10);
        return false;
    }

    @androidx.annotation.q0
    @y5.l(replacement = "this.peekId3Data(input, id3FramePredicate, /* maxTagPeekBytes= */ 0)")
    @Deprecated
    public androidx.media3.common.g1 a(t tVar, @androidx.annotation.q0 h.a aVar) throws IOException {
        return b(tVar, aVar, 0);
    }

    @androidx.annotation.q0
    public androidx.media3.common.g1 b(t tVar, @androidx.annotation.q0 h.a aVar, int i10) throws IOException {
        androidx.media3.common.g1 g1VarE = null;
        int i11 = 0;
        while (c(tVar, i10)) {
            int iG = this.f55572a.g();
            this.f55572a.l0(6);
            int iT = this.f55572a.T();
            int i12 = iT + 10;
            if (g1VarE == null) {
                byte[] bArr = new byte[i12];
                System.arraycopy(this.f55572a.f(), iG, bArr, 0, 10);
                tVar.j(bArr, 10, iT);
                g1VarE = new androidx.media3.extractor.metadata.id3.h(aVar).e(bArr, i12);
            } else {
                tVar.q(iT);
            }
            i11 += i12;
        }
        tVar.o();
        tVar.q(i11);
        return g1VarE;
    }
}