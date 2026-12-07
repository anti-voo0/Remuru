package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.b0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.p1;
import androidx.media3.extractor.a1;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: PlayerEmsgHandler.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f51460k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f51461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f51462b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.dash.manifest.c f51466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f51467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f51468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f51470j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TreeMap<Long, Long> f51465e = new TreeMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f51464d = r1.K(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.extractor.metadata.emsg.b f51463c = new androidx.media3.extractor.metadata.emsg.b();

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f51471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f51472b;

        public a(long j10, long j11) {
            this.f51471a = j10;
            this.f51472b = j11;
        }
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public interface b {
        void a(long j10);

        void b();
    }

    /* JADX INFO: compiled from: PlayerEmsgHandler.java */
    public final class c implements a1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p1 f51473d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final s3 f51474e = new s3();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.extractor.metadata.b f51475f = new androidx.media3.extractor.metadata.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f51476g = -9223372036854775807L;

        c(androidx.media3.exoplayer.upstream.b bVar) {
            this.f51473d = p1.o(bVar);
        }

        @q0
        private androidx.media3.extractor.metadata.b h() {
            this.f51475f.f();
            if (this.f51473d.X(this.f51474e, this.f51475f, 0, false) != -4) {
                return null;
            }
            this.f51475f.r();
            return this.f51475f;
        }

        private void l(long j10, long j11) {
            m.this.f51464d.sendMessage(m.this.f51464d.obtainMessage(1, new a(j10, j11)));
        }

        private void m() {
            while (this.f51473d.Q(false)) {
                androidx.media3.extractor.metadata.b bVarH = h();
                if (bVarH != null) {
                    long j10 = bVarH.f50214f;
                    g1 g1VarA = m.this.f51463c.a(bVarH);
                    if (g1VarA != null) {
                        androidx.media3.extractor.metadata.emsg.a aVar = (androidx.media3.extractor.metadata.emsg.a) g1VarA.e(0);
                        if (m.h(aVar.f55588a, aVar.f55589b)) {
                            n(j10, aVar);
                        }
                    }
                }
            }
            this.f51473d.v();
        }

        private void n(long j10, androidx.media3.extractor.metadata.emsg.a aVar) {
            long jF = m.f(aVar);
            if (jF == -9223372036854775807L) {
                return;
            }
            l(j10, jF);
        }

        @Override // androidx.media3.extractor.a1
        public void a(s0 s0Var, int i10, int i11) {
            this.f51473d.b(s0Var, i10);
        }

        @Override // androidx.media3.extractor.a1
        public int d(b0 b0Var, int i10, boolean z10, int i11) throws IOException {
            return this.f51473d.f(b0Var, i10, z10);
        }

        @Override // androidx.media3.extractor.a1
        public void e(m0 m0Var) {
            this.f51473d.e(m0Var);
        }

        @Override // androidx.media3.extractor.a1
        public void g(long j10, int i10, int i11, int i12, @q0 a1.a aVar) {
            this.f51473d.g(j10, i10, i11, i12, aVar);
            m();
        }

        public boolean i(long j10) {
            return m.this.j(j10);
        }

        public void j(androidx.media3.exoplayer.source.chunk.f fVar) {
            long j10 = this.f51476g;
            if (j10 == -9223372036854775807L || fVar.f53063h > j10) {
                this.f51476g = fVar.f53063h;
            }
            m.this.m(fVar);
        }

        public boolean k(androidx.media3.exoplayer.source.chunk.f fVar) {
            long j10 = this.f51476g;
            return m.this.n(j10 != -9223372036854775807L && j10 < fVar.f53062g);
        }

        public void o() {
            this.f51473d.Y();
        }
    }

    public m(androidx.media3.exoplayer.dash.manifest.c cVar, b bVar, androidx.media3.exoplayer.upstream.b bVar2) {
        this.f51466f = cVar;
        this.f51462b = bVar;
        this.f51461a = bVar2;
    }

    @q0
    private Map.Entry<Long, Long> e(long j10) {
        return this.f51465e.ceilingEntry(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(androidx.media3.extractor.metadata.emsg.a aVar) {
        try {
            return r1.W1(r1.W(aVar.f55592e));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j10, long j11) {
        Long l10 = this.f51465e.get(Long.valueOf(j11));
        if (l10 == null) {
            this.f51465e.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            this.f51465e.put(Long.valueOf(j11), Long.valueOf(j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        if ("urn:mpeg:dash:event:2012".equals(str)) {
            return "1".equals(str2) || "2".equals(str2) || "3".equals(str2);
        }
        return false;
    }

    private void i() {
        if (this.f51468h) {
            this.f51469i = true;
            this.f51468h = false;
            this.f51462b.b();
        }
    }

    private void l() {
        this.f51462b.a(this.f51467g);
    }

    private void p() {
        Iterator<Map.Entry<Long, Long>> it = this.f51465e.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().longValue() < this.f51466f.f51499h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f51470j) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.f51471a, aVar.f51472b);
        return true;
    }

    boolean j(long j10) {
        androidx.media3.exoplayer.dash.manifest.c cVar = this.f51466f;
        boolean z10 = false;
        if (!cVar.f51495d) {
            return false;
        }
        if (this.f51469i) {
            return true;
        }
        Map.Entry<Long, Long> entryE = e(cVar.f51499h);
        if (entryE != null && entryE.getValue().longValue() < j10) {
            this.f51467g = entryE.getKey().longValue();
            l();
            z10 = true;
        }
        if (z10) {
            i();
        }
        return z10;
    }

    public c k() {
        return new c(this.f51461a);
    }

    void m(androidx.media3.exoplayer.source.chunk.f fVar) {
        this.f51468h = true;
    }

    boolean n(boolean z10) {
        if (!this.f51466f.f51495d) {
            return false;
        }
        if (this.f51469i) {
            return true;
        }
        if (!z10) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f51470j = true;
        this.f51464d.removeCallbacksAndMessages(null);
    }

    public void q(androidx.media3.exoplayer.dash.manifest.c cVar) {
        this.f51469i = false;
        this.f51467g = -9223372036854775807L;
        this.f51466f = cVar;
        p();
    }
}