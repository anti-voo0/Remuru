package androidx.media3.exoplayer.source.chunk;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import android.os.Build;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.source.chunk.g;
import androidx.media3.exoplayer.source.j0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;
import androidx.media3.extractor.u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaParserChunkExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@x0(30)
public final class r implements g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f53114i = "MediaPrsrChunkExtractor";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final g.a f53115j = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.mediaparser.o f53116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.mediaparser.a f53117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaParser f53118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f53119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.extractor.o f53120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f53121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private g.b f53122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private m0[] f53123h;

    /* JADX INFO: compiled from: MediaParserChunkExtractor.java */
    public static class b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q.a f53124a = new androidx.media3.extractor.text.g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53125b;

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        public m0 d(m0 m0Var) {
            String str;
            if (!this.f53125b || !this.f53124a.a(m0Var)) {
                return m0Var;
            }
            m0.b bVarB = m0Var.b();
            bVarB.A0("application/x-media3-cues");
            bVarB.Z(this.f53124a.b(m0Var));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m0Var.f48328p);
            if (m0Var.f48323k != null) {
                str = " " + m0Var.f48323k;
            } else {
                str = "";
            }
            sb2.append(str);
            bVarB.V(sb2.toString());
            bVarB.E0(Long.MAX_VALUE);
            return bVarB.Q();
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @q0
        public g e(int i10, m0 m0Var, boolean z10, List<m0> list, @q0 a1 a1Var, j4 j4Var) {
            if (!androidx.media3.common.h1.v(m0Var.f48327o)) {
                return new r(i10, m0Var, list, j4Var);
            }
            if (this.f53125b) {
                return new d(new androidx.media3.extractor.text.m(this.f53124a.c(m0Var), m0Var), i10, m0Var);
            }
            return null;
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @y5.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b c(boolean z10) {
            this.f53125b = z10;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.chunk.g.a
        @y5.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b a(q.a aVar) {
            aVar.getClass();
            this.f53124a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: MediaParserChunkExtractor.java */
    private class c implements u {
        private c() {
        }

        @Override // androidx.media3.extractor.u
        public a1 b(int i10, int i11) {
            return r.this.f53122g != null ? r.this.f53122g.b(i10, i11) : r.this.f53120e;
        }

        @Override // androidx.media3.extractor.u
        public void o() {
            r rVar = r.this;
            rVar.f53123h = rVar.f53116a.h();
        }

        @Override // androidx.media3.extractor.u
        public void t(s0 s0Var) {
        }
    }

    @SuppressLint({"WrongConstant"})
    public r(int i10, m0 m0Var, List<m0> list, j4 j4Var) {
        androidx.media3.exoplayer.source.mediaparser.o oVar = new androidx.media3.exoplayer.source.mediaparser.o(m0Var, i10, true);
        this.f53116a = oVar;
        this.f53117b = new androidx.media3.exoplayer.source.mediaparser.a();
        String str = m0Var.f48327o;
        str.getClass();
        String str2 = androidx.media3.common.h1.u(str) ? "android.media.mediaparser.MatroskaParser" : "android.media.mediaparser.FragmentedMp4Parser";
        oVar.p(str2);
        MediaParser mediaParserA = q.a(str2, oVar);
        this.f53118c = mediaParserA;
        Boolean bool = Boolean.TRUE;
        mediaParserA.setParameter("android.media.mediaparser.matroska.disableCuesSeeking", bool);
        mediaParserA.setParameter("android.media.mediaparser.inBandCryptoInfo", bool);
        mediaParserA.setParameter("android.media.mediaparser.includeSupplementalData", bool);
        mediaParserA.setParameter("android.media.mediaparser.eagerlyExposeTrackType", bool);
        mediaParserA.setParameter("android.media.mediaparser.exposeDummySeekMap", bool);
        mediaParserA.setParameter("android.media.mediaParser.exposeChunkIndexAsMediaFormat", bool);
        mediaParserA.setParameter("android.media.mediaParser.overrideInBandCaptionDeclarations", bool);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(androidx.media3.exoplayer.source.mediaparser.c.b(list.get(i11)));
        }
        this.f53118c.setParameter("android.media.mediaParser.exposeCaptionFormats", arrayList);
        if (Build.VERSION.SDK_INT >= 31) {
            androidx.media3.exoplayer.source.mediaparser.c.a(this.f53118c, j4Var);
        }
        this.f53116a.n(list);
        this.f53119d = new c();
        this.f53120e = new androidx.media3.extractor.o();
        this.f53121f = -9223372036854775807L;
    }

    private void i() {
        MediaParser.SeekMap seekMapD = this.f53116a.d();
        long j10 = this.f53121f;
        if (j10 == -9223372036854775807L || seekMapD == null) {
            return;
        }
        this.f53118c.seek(j0.a(p.a(seekMapD, j10).first));
        this.f53121f = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public boolean a(androidx.media3.extractor.t tVar) throws IOException {
        i();
        this.f53117b.c(tVar, tVar.getLength());
        return this.f53118c.advance(this.f53117b);
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    @q0
    public androidx.media3.extractor.g c() {
        return this.f53116a.c();
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public void d(@q0 g.b bVar, long j10, long j11) {
        this.f53122g = bVar;
        this.f53116a.o(j11);
        this.f53116a.m(this.f53119d);
        this.f53121f = j10;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    @q0
    public m0[] e() {
        return this.f53123h;
    }

    @Override // androidx.media3.exoplayer.source.chunk.g
    public void release() {
        this.f53118c.release();
    }
}