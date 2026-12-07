package androidx.media3.exoplayer.source;

import android.net.Uri;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BundledExtractorsAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.extractor.x f53011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.extractor.s f53012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.extractor.t f53013c;

    public c(androidx.media3.extractor.x xVar) {
        this.f53011a = xVar;
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void a(long j10, long j11) {
        androidx.media3.extractor.s sVar = this.f53012b;
        sVar.getClass();
        sVar.a(j10, j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // androidx.media3.exoplayer.source.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(androidx.media3.common.b0 b0Var, Uri uri, Map<String, List<String>> map, long j10, long j11, androidx.media3.extractor.u uVar) throws IOException {
        boolean z10;
        androidx.media3.extractor.k kVar = new androidx.media3.extractor.k(b0Var, j10, j11);
        this.f53013c = kVar;
        if (this.f53012b != null) {
            return;
        }
        androidx.media3.extractor.s[] sVarArrD = this.f53011a.d(uri, map);
        k6.a aVarT = k6.t(sVarArrD.length);
        boolean z11 = true;
        if (sVarArrD.length == 1) {
            this.f53012b = sVarArrD[0];
        } else {
            int length = sVarArrD.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                androidx.media3.extractor.s sVar = sVarArrD[i10];
                try {
                } catch (EOFException unused) {
                    if (this.f53012b != null || kVar.getPosition() == j10) {
                    }
                } catch (Throwable th) {
                    if (this.f53012b == null && kVar.getPosition() != j10) {
                        z11 = false;
                    }
                    com.google.common.base.j0.g0(z11);
                    kVar.o();
                    throw th;
                }
                if (sVar.e(kVar)) {
                    this.f53012b = sVar;
                    kVar.o();
                    break;
                }
                aVarT.l(sVar.c());
                if (this.f53012b != null || kVar.getPosition() == j10) {
                    z10 = true;
                }
                com.google.common.base.j0.g0(z10);
                kVar.o();
                i10++;
                z10 = false;
                com.google.common.base.j0.g0(z10);
                kVar.o();
                i10++;
            }
            if (this.f53012b == null) {
                String str = "None of the available extractors (" + com.google.common.base.a0.p(", ").m(w7.D(k6.E(sVarArrD), new b()).iterator()) + ") could read the stream.";
                uri.getClass();
                throw new UnrecognizedInputFormatException(str, uri, aVarT.e());
            }
        }
        this.f53012b.f(uVar);
    }

    @Override // androidx.media3.exoplayer.source.e1
    public long c() {
        androidx.media3.extractor.t tVar = this.f53013c;
        if (tVar != null) {
            return tVar.getPosition();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.e1
    @androidx.annotation.q0
    public String d() {
        androidx.media3.extractor.s sVar = this.f53012b;
        if (sVar != null) {
            return sVar.b().getClass().getSimpleName();
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void e() {
        androidx.media3.extractor.s sVar = this.f53012b;
        if (sVar == null) {
            return;
        }
        androidx.media3.extractor.s sVarB = sVar.b();
        if (sVarB instanceof androidx.media3.extractor.mp3.g) {
            ((androidx.media3.extractor.mp3.g) sVarB).m();
        }
    }

    @Override // androidx.media3.exoplayer.source.e1
    public int f(androidx.media3.extractor.q0 q0Var) throws IOException {
        androidx.media3.extractor.s sVar = this.f53012b;
        sVar.getClass();
        androidx.media3.extractor.t tVar = this.f53013c;
        tVar.getClass();
        return sVar.d(tVar, q0Var);
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void release() {
        androidx.media3.extractor.s sVar = this.f53012b;
        if (sVar != null) {
            sVar.release();
            this.f53012b = null;
        }
        this.f53013c = null;
    }
}