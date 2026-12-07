package androidx.media3.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.google.common.collect.k6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: VideoFrameProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f49483a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f49484b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49485c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f49486d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final long f49487e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f49488f = -2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f49489g = -3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k6<f0> f49490h = k6.J(new a());

    /* JADX INFO: compiled from: VideoFrameProcessor.java */
    class a implements f0 {
        a() {
        }
    }

    /* JADX INFO: compiled from: VideoFrameProcessor.java */
    public interface b {
        z4 a(Context context, d0 d0Var, a0 a0Var, boolean z10, Executor executor, d dVar) throws VideoFrameProcessingException;
    }

    /* JADX INFO: compiled from: VideoFrameProcessor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: VideoFrameProcessor.java */
    public interface d {
        default void d(VideoFrameProcessingException videoFrameProcessingException) {
        }

        default void e(float f10) {
        }

        default void f(long j10, boolean z10) {
        }

        default void g(int i10, int i11) {
        }

        default void h(int i10, m0 m0Var, List<f0> list) {
        }

        default void i() {
        }
    }

    Surface c();

    void e();

    void f(@androidx.annotation.q0 k4 k4Var);

    void flush();

    void g();

    void h(long j10);

    boolean i(int i10, long j10);

    void j(i1 i1Var);

    boolean k(Bitmap bitmap, androidx.media3.common.util.e1 e1Var);

    void l(Runnable runnable);

    void m(int i10, m0 m0Var, List<f0> list, long j10);

    boolean n();

    int o();

    void release();
}