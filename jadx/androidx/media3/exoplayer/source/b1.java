package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.s0;

/* JADX INFO: compiled from: MediaSourceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public interface b1 extends s0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final b1 f53009b = new a();

    /* JADX INFO: compiled from: MediaSourceFactory.java */
    class a implements b1 {
        a() {
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public int[] e() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public s0 h(androidx.media3.common.z0 z0Var) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b1 d(@androidx.annotation.q0 androidx.media3.exoplayer.drm.t tVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b1 f(@androidx.annotation.q0 androidx.media3.exoplayer.upstream.m mVar) {
            return this;
        }
    }
}