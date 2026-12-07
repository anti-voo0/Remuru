package androidx.media3.extractor.text.cea;

import androidx.annotation.q0;
import androidx.media3.common.util.r1;
import androidx.media3.decoder.e;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.cea.e;
import androidx.media3.extractor.text.j;
import androidx.media3.extractor.text.k;
import androidx.media3.extractor.text.n;
import androidx.media3.extractor.text.o;
import com.google.common.base.j0;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class e implements k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56617h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56618i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f56619a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<o> f56620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f56621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private b f56622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f56623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f56624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f56625g;

    /* JADX INFO: compiled from: CeaDecoder.java */
    private static final class b extends n implements Comparable<b> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f56626n;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (j() != bVar.j()) {
                return j() ? 1 : -1;
            }
            long j10 = this.f50214f - bVar.f50214f;
            if (j10 == 0) {
                j10 = this.f56626n - bVar.f56626n;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CeaDecoder.java */
    static final class c extends o {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e.a<c> f56627g;

        public c(e.a<c> aVar) {
            this.f56627g = aVar;
        }

        @Override // androidx.media3.decoder.e
        public final void p() {
            this.f56627g.a(this);
        }
    }

    public e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f56619a.add(new b());
        }
        this.f56620b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f56620b.add(new c(new e.a() { // from class: androidx.media3.extractor.text.cea.d
                @Override // androidx.media3.decoder.e.a
                public final void a(androidx.media3.decoder.e eVar) {
                    this.f56616a.p((e.c) eVar);
                }
            }));
        }
        this.f56621c = new ArrayDeque<>();
        this.f56625g = -9223372036854775807L;
    }

    private void o(b bVar) {
        bVar.f();
        this.f56619a.add(bVar);
    }

    @Override // androidx.media3.decoder.d
    public final void c(long j10) {
        this.f56625g = j10;
    }

    @Override // androidx.media3.extractor.text.k
    public void f(long j10) {
        this.f56623e = j10;
    }

    @Override // androidx.media3.decoder.d
    public void flush() {
        this.f56624f = 0L;
        this.f56623e = 0L;
        while (!this.f56621c.isEmpty()) {
            b bVarPoll = this.f56621c.poll();
            r1.o(bVarPoll);
            o(bVarPoll);
        }
        b bVar = this.f56622d;
        if (bVar != null) {
            o(bVar);
            this.f56622d = null;
        }
    }

    protected abstract j g();

    @Override // androidx.media3.decoder.d
    public abstract String getName();

    protected abstract void h(n nVar);

    @Override // androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public n d() throws SubtitleDecoderException {
        j0.g0(this.f56622d == null);
        if (this.f56619a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f56619a.pollFirst();
        this.f56622d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: j */
    public o a() throws SubtitleDecoderException {
        if (this.f56620b.isEmpty()) {
            return null;
        }
        while (!this.f56621c.isEmpty()) {
            b bVarPeek = this.f56621c.peek();
            r1.o(bVarPeek);
            if (bVarPeek.f50214f > this.f56623e) {
                return null;
            }
            b bVarPoll = this.f56621c.poll();
            if (bVarPoll.j()) {
                o oVarPollFirst = this.f56620b.pollFirst();
                oVarPollFirst.e(4);
                bVarPoll.f();
                this.f56619a.add(bVarPoll);
                return oVarPollFirst;
            }
            h(bVarPoll);
            if (m()) {
                j jVarG = g();
                o oVarPollFirst2 = this.f56620b.pollFirst();
                oVarPollFirst2.q(bVarPoll.f50214f, jVarG, Long.MAX_VALUE);
                bVarPoll.f();
                this.f56619a.add(bVarPoll);
                return oVarPollFirst2;
            }
            bVarPoll.f();
            this.f56619a.add(bVarPoll);
        }
        return null;
    }

    @q0
    protected final o k() {
        return this.f56620b.pollFirst();
    }

    protected final long l() {
        return this.f56623e;
    }

    protected abstract boolean m();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // androidx.media3.decoder.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(n nVar) throws SubtitleDecoderException {
        j0.d(nVar == this.f56622d);
        b bVar = (b) nVar;
        if (!bVar.j()) {
            long j10 = bVar.f50214f;
            if (j10 != Long.MIN_VALUE) {
                long j11 = this.f56625g;
                if (j11 == -9223372036854775807L || j10 >= j11) {
                    long j12 = this.f56624f;
                    this.f56624f = 1 + j12;
                    bVar.f56626n = j12;
                    this.f56621c.add(bVar);
                } else {
                    bVar.f();
                    this.f56619a.add(bVar);
                }
            }
        }
        this.f56622d = null;
    }

    protected void p(o oVar) {
        oVar.f();
        this.f56620b.add(oVar);
    }

    @Override // androidx.media3.decoder.d
    public void release() {
    }
}