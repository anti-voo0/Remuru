package androidx.media3.exoplayer.video;

import android.graphics.Bitmap;
import android.view.Surface;
import androidx.media3.common.b5;
import androidx.media3.common.util.e1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.v0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@h1
public interface VideoSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f54631a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f54632b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f54633c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f54634d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54635e = 2;

    public static final class VideoSinkException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.m0 f54636a;

        public VideoSinkException(Throwable th, androidx.media3.common.m0 m0Var) {
            super(th);
            this.f54636a = m0Var;
        }
    }

    @Target({ElementType.TYPE_USE})
    @h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f54637a = new a();

        class a implements c {
            a() {
            }
        }

        default void a(b5 b5Var) {
        }

        default void b(VideoSinkException videoSinkException) {
        }

        default void j() {
        }

        default void k() {
        }

        default void onFirstFrameRendered() {
        }
    }

    public interface d {
        void a();

        void b(long j10);
    }

    void A();

    void B(boolean z10);

    void C(boolean z10);

    boolean b();

    boolean b0();

    Surface c();

    void e();

    void f(long j10, long j11) throws VideoSinkException;

    void g();

    void h(u uVar);

    void l();

    boolean m(androidx.media3.common.m0 m0Var) throws VideoSinkException;

    void n();

    void o(Surface surface, v0 v0Var);

    void p();

    void q(List<androidx.media3.common.f0> list);

    void r(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10);

    void release();

    void s();

    void t(int i10);

    boolean u(Bitmap bitmap, e1 e1Var);

    void v(c cVar, Executor executor);

    void w(int i10, androidx.media3.common.m0 m0Var, long j10, int i11, List<androidx.media3.common.f0> list);

    boolean x(long j10, d dVar);

    void y(long j10);

    boolean z(boolean z10);
}