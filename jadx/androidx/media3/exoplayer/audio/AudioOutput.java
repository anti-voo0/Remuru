package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioOutput {

    public static final class WriteException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f50720b;

        public WriteException(int i10, boolean z10) {
            super(android.support.v4.media.a.a("AudioOutput write failed: ", i10));
            this.f50720b = z10;
            this.f50719a = i10;
        }
    }

    public interface a {
        void a(long j10);

        void b();

        void c();

        void d();

        void e();
    }

    void c(androidx.media3.common.l1 l1Var);

    androidx.media3.common.l1 d();

    @androidx.media3.common.util.h1
    default void e(j4 j4Var) {
    }

    void flush();

    void g(float f10);

    void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo);

    long j();

    void k(int i10, int i11);

    boolean l();

    @androidx.media3.common.util.h1
    default boolean m(AudioOutputProvider.e eVar, AudioOutputProvider.b bVar, AudioOutputProvider.e eVar2) {
        return eVar2.equals(eVar);
    }

    void n(int i10);

    void o();

    boolean p(ByteBuffer byteBuffer, int i10, long j10) throws WriteException;

    void pause();

    void play();

    void q(a aVar);

    void r(a aVar);

    void release();

    int s();

    void stop();

    int t();

    void u(float f10);

    boolean v();

    long w();
}