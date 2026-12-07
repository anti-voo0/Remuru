package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.drm.x;
import java.util.UUID;

/* JADX INFO: compiled from: MediaDrmCallback.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface p0 {

    /* JADX INFO: compiled from: MediaDrmCallback.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f51743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final androidx.media3.exoplayer.source.c0 f51744b;

        /* JADX INFO: compiled from: MediaDrmCallback.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final byte[] f51745a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private androidx.media3.exoplayer.source.c0 f51746b;

            public a(byte[] bArr) {
                this.f51745a = bArr;
            }

            public b c() {
                return new b(this);
            }

            @y5.a
            public a d(androidx.media3.exoplayer.source.c0 c0Var) {
                this.f51746b = c0Var;
                return this;
            }
        }

        public b(byte[] bArr) {
            this.f51743a = bArr;
            this.f51744b = null;
        }

        private b(a aVar) {
            this.f51743a = aVar.f51745a;
            this.f51744b = aVar.f51746b;
        }
    }

    b a(UUID uuid, x.b bVar) throws MediaDrmCallbackException;

    b b(UUID uuid, x.h hVar) throws MediaDrmCallbackException;
}