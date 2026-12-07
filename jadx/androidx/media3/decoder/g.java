package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.e;
import com.google.common.base.j0;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: SimpleDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class g<I extends DecoderInputBuffer, O extends e, E extends DecoderException> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f50236a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I[] f50240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final O[] f50241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f50242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f50243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private I f50244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private E f50245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f50247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f50248m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f50237b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f50249n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<I> f50238c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<O> f50239d = new ArrayDeque<>();

    /* JADX INFO: compiled from: SimpleDecoder.java */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g.this.v();
        }
    }

    protected g(I[] iArr, O[] oArr) {
        this.f50240e = iArr;
        this.f50242g = iArr.length;
        for (int i10 = 0; i10 < this.f50242g; i10++) {
            ((I[]) this.f50240e)[i10] = i();
        }
        this.f50241f = oArr;
        this.f50243h = oArr.length;
        for (int i11 = 0; i11 < this.f50243h; i11++) {
            ((O[]) this.f50241f)[i11] = j();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f50236a = aVar;
        aVar.start();
    }

    private boolean h() {
        return !this.f50238c.isEmpty() && this.f50243h > 0;
    }

    private boolean m() throws InterruptedException {
        E e10;
        synchronized (this.f50237b) {
            while (!this.f50247l && !h()) {
                try {
                    this.f50237b.wait();
                } finally {
                }
            }
            if (this.f50247l) {
                return false;
            }
            I iRemoveFirst = this.f50238c.removeFirst();
            O[] oArr = this.f50241f;
            int i10 = this.f50243h - 1;
            this.f50243h = i10;
            O o10 = oArr[i10];
            boolean z10 = this.f50246k;
            this.f50246k = false;
            if (iRemoveFirst.h(4)) {
                o10.e(4);
            } else {
                o10.f50233b = iRemoveFirst.f50214f;
                if (iRemoveFirst.h(134217728)) {
                    o10.e(134217728);
                }
                if (!p(iRemoveFirst.f50214f)) {
                    o10.f50235d = true;
                }
                try {
                    e10 = (E) l(iRemoveFirst, o10, z10);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) k(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) k(e12);
                }
                if (e10 != null) {
                    synchronized (this.f50237b) {
                        this.f50245j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f50237b) {
                try {
                    if (this.f50246k) {
                        o10.p();
                    } else if (o10.f50235d) {
                        this.f50248m++;
                        o10.p();
                    } else {
                        o10.f50234c = this.f50248m;
                        this.f50248m = 0;
                        this.f50239d.addLast(o10);
                    }
                    s(iRemoveFirst);
                } finally {
                }
            }
            return true;
        }
    }

    private void q() {
        if (h()) {
            this.f50237b.notify();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends androidx.media3.decoder.DecoderException */
    private void r() throws E, DecoderException {
        E e10 = this.f50245j;
        if (e10 != null) {
            throw e10;
        }
    }

    private void s(I i10) {
        i10.f();
        I[] iArr = this.f50240e;
        int i11 = this.f50242g;
        this.f50242g = i11 + 1;
        iArr[i11] = i10;
    }

    private void u(O o10) {
        o10.f();
        O[] oArr = this.f50241f;
        int i10 = this.f50243h;
        this.f50243h = i10 + 1;
        oArr[i10] = o10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (m());
    }

    @Override // androidx.media3.decoder.d
    public final void c(long j10) {
        synchronized (this.f50237b) {
            try {
                j0.g0(this.f50242g == this.f50240e.length || this.f50246k);
                this.f50249n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.decoder.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void b(I i10) throws DecoderException {
        synchronized (this.f50237b) {
            try {
                E e10 = this.f50245j;
                if (e10 != null) {
                    throw e10;
                }
                j0.d(i10 == this.f50244i);
                this.f50238c.addLast(i10);
                q();
                this.f50244i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.decoder.d
    public final void flush() {
        synchronized (this.f50237b) {
            try {
                this.f50246k = true;
                this.f50248m = 0;
                I i10 = this.f50244i;
                if (i10 != null) {
                    s(i10);
                    this.f50244i = null;
                }
                while (!this.f50238c.isEmpty()) {
                    s(this.f50238c.removeFirst());
                }
                while (!this.f50239d.isEmpty()) {
                    this.f50239d.removeFirst().p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract I i();

    protected abstract O j();

    protected abstract E k(Throwable th);

    @q0
    protected abstract E l(I i10, O o10, boolean z10);

    @Override // androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final I d() throws DecoderException {
        I i10;
        synchronized (this.f50237b) {
            try {
                E e10 = this.f50245j;
                if (e10 != null) {
                    throw e10;
                }
                j0.g0(this.f50244i == null);
                int i11 = this.f50242g;
                if (i11 == 0) {
                    i10 = null;
                } else {
                    I[] iArr = this.f50240e;
                    int i12 = i11 - 1;
                    this.f50242g = i12;
                    i10 = iArr[i12];
                }
                this.f50244i = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    @Override // androidx.media3.decoder.d
    @q0
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final O a() throws DecoderException {
        synchronized (this.f50237b) {
            try {
                E e10 = this.f50245j;
                if (e10 != null) {
                    throw e10;
                }
                if (this.f50239d.isEmpty()) {
                    return null;
                }
                return this.f50239d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean p(long j10) {
        boolean z10;
        synchronized (this.f50237b) {
            long j11 = this.f50249n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    @Override // androidx.media3.decoder.d
    @androidx.annotation.i
    public void release() {
        synchronized (this.f50237b) {
            this.f50247l = true;
            this.f50237b.notify();
        }
        try {
            this.f50236a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @androidx.annotation.i
    protected void t(O o10) {
        synchronized (this.f50237b) {
            u(o10);
            q();
        }
    }

    protected final void w(int i10) {
        j0.g0(this.f50242g == this.f50240e.length);
        for (I i11 : this.f50240e) {
            i11.q(i10);
        }
    }
}