package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.q;

/* JADX INFO: compiled from: DrmSessionManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f51755a = new a();

    /* JADX INFO: compiled from: DrmSessionManager.java */
    class a implements r {
        a() {
        }

        @Override // androidx.media3.exoplayer.drm.r
        public int a(androidx.media3.common.m0 m0Var) {
            return m0Var.f48332t != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.r
        public void b(Looper looper, j4 j4Var) {
        }

        @Override // androidx.media3.exoplayer.drm.r
        @androidx.annotation.q0
        public DrmSession c(@androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var) {
            if (m0Var.f48332t == null) {
                return null;
            }
            return new w(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }
    }

    /* JADX INFO: compiled from: DrmSessionManager.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f51756a = new s();

        private static /* synthetic */ void a() {
        }

        static /* synthetic */ void b() {
        }

        void release();
    }

    int a(androidx.media3.common.m0 m0Var);

    void b(Looper looper, j4 j4Var);

    @androidx.annotation.q0
    DrmSession c(@androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var);

    default b d(@androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var) {
        return b.f51756a;
    }

    default void prepare() {
    }

    default void release() {
    }
}