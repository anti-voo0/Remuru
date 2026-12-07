package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.PersistableBundle;
import android.view.Surface;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface u {

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f52330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f52331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.m0 f52332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final Surface f52333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        public final MediaCrypto f52334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        public final s f52335f;

        private a(w wVar, MediaFormat mediaFormat, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 Surface surface, @androidx.annotation.q0 MediaCrypto mediaCrypto, @androidx.annotation.q0 s sVar) {
            this.f52330a = wVar;
            this.f52331b = mediaFormat;
            this.f52332c = m0Var;
            this.f52333d = surface;
            this.f52334e = mediaCrypto;
            this.f52335f = sVar;
        }

        public static a a(w wVar, MediaFormat mediaFormat, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaCrypto mediaCrypto, @androidx.annotation.q0 s sVar) {
            return new a(wVar, mediaFormat, m0Var, null, mediaCrypto, sVar);
        }

        public static a b(w wVar, MediaFormat mediaFormat, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 Surface surface, @androidx.annotation.q0 MediaCrypto mediaCrypto) {
            return new a(wVar, mediaFormat, m0Var, surface, mediaCrypto, null);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated
        public static final b f52336a = new m();

        static b b(Context context) {
            return new m(context, null, null);
        }

        u a(a aVar) throws IOException;
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface c {
        default void a() {
        }

        default void b() {
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface d {
        void a(u uVar, long j10, long j11);
    }

    void a(int i10, int i11, androidx.media3.decoder.c cVar, long j10, int i12);

    @x0(31)
    void b(List<String> list);

    boolean c();

    default void d(Runnable runnable) {
        runnable.run();
    }

    void e(int i10, long j10);

    int f(MediaCodec.BufferInfo bufferInfo);

    void flush();

    default boolean g(c cVar) {
        return false;
    }

    @androidx.annotation.q0
    ByteBuffer getInputBuffer(int i10);

    @x0(26)
    PersistableBundle getMetrics();

    @androidx.annotation.q0
    ByteBuffer getOutputBuffer(int i10);

    MediaFormat getOutputFormat();

    void h(d dVar, Handler handler);

    void i(int i10);

    @x0(35)
    void j();

    @x0(31)
    void k(List<String> list);

    void l(Surface surface);

    int m();

    void queueInputBuffer(int i10, int i11, int i12, long j10, int i13);

    void release();

    void releaseOutputBuffer(int i10, boolean z10);

    void setParameters(Bundle bundle);
}