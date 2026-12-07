package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.m1;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: BandwidthMeter.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface d {

    /* JADX INFO: compiled from: BandwidthMeter.java */
    public interface a {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BandwidthMeter.java */
        public static final class C0452a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList<C0453a> f54149a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: androidx.media3.exoplayer.upstream.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BandwidthMeter.java */
            static final class C0453a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f54150a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f54151b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f54152c;

                public C0453a(Handler handler, a aVar) {
                    this.f54150a = handler;
                    this.f54151b = aVar;
                }

                public void d() {
                    this.f54152c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                handler.getClass();
                aVar.getClass();
                d(aVar);
                this.f54149a.add(new C0453a(handler, aVar));
            }

            public void c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C0453a c0453a : this.f54149a) {
                    if (c0453a.f54152c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c0453a.f54150a.post(new Runnable() { // from class: androidx.media3.exoplayer.upstream.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0453a.f54151b.v(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            public void d(a aVar) {
                for (C0453a c0453a : this.f54149a) {
                    if (c0453a.f54151b == aVar) {
                        c0453a.d();
                        this.f54149a.remove(c0453a);
                    }
                }
            }
        }

        void v(int i10, long j10, long j11);
    }

    void a(a aVar);

    default long b() {
        return -9223372036854775807L;
    }

    void c(Handler handler, a aVar);

    long d();

    @q0
    m1 g();
}