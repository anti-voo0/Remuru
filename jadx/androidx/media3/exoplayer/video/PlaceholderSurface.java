package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.h1;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class PlaceholderSurface extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f54599d = "PlaceholderSurface";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f54600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f54601f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54604c;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f54605f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f54606g = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.media3.common.util.t f54607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Handler f54608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private Error f54609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private RuntimeException f54610d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private PlaceholderSurface f54611e;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i10) throws GlUtil.GlException {
            this.f54607a.getClass();
            this.f54607a.h(i10);
            this.f54611e = new PlaceholderSurface(this, this.f54607a.g(), i10 != 0);
        }

        private void d() {
            this.f54607a.getClass();
            this.f54607a.i();
        }

        public PlaceholderSurface a(int i10) {
            boolean z10;
            start();
            Handler handler = new Handler(getLooper(), this);
            this.f54608b = handler;
            this.f54607a = new androidx.media3.common.util.t(handler, null);
            synchronized (this) {
                z10 = false;
                this.f54608b.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f54611e == null && this.f54610d == null && this.f54609c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f54610d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f54609c;
            if (error != null) {
                throw error;
            }
            PlaceholderSurface placeholderSurface = this.f54611e;
            placeholderSurface.getClass();
            return placeholderSurface;
        }

        public void c() {
            this.f54608b.getClass();
            this.f54608b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e10) {
                    androidx.media3.common.util.c0.e("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f54610d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    androidx.media3.common.util.c0.e("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f54609c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    androidx.media3.common.util.c0.e("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f54610d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private static int a(Context context) {
        try {
            if (GlUtil.W(context)) {
                return GlUtil.X() ? 1 : 2;
            }
            return 0;
        } catch (GlUtil.GlException e10) {
            androidx.media3.common.util.c0.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e10.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f54601f) {
                f54600e = a(context);
                f54601f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54600e != 0;
    }

    public static PlaceholderSurface c(Context context, boolean z10) {
        com.google.common.base.j0.g0(!z10 || b(context));
        return new b().a(z10 ? f54600e : 0);
    }

    @y5.l(imports = {"androidx.media3.exoplayer.video.PlaceholderSurface"}, replacement = "PlaceholderSurface.newInstance(context, secure)")
    @Deprecated
    public static PlaceholderSurface d(Context context, boolean z10) {
        return c(context, z10);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f54603b) {
            try {
                if (!this.f54604c) {
                    this.f54603b.c();
                    this.f54604c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f54603b = bVar;
        this.f54602a = z10;
    }
}