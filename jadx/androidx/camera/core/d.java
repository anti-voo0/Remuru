package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.view.Surface;
import androidx.camera.core.impl.w1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
class d implements androidx.camera.core.impl.w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final ImageReader f4149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4150b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f4151c = true;

    d(ImageReader imageReader) {
        this.f4149a = imageReader;
    }

    public static /* synthetic */ void d(final d dVar, Executor executor, final w1.a aVar, ImageReader imageReader) {
        synchronized (dVar.f4150b) {
            try {
                if (!dVar.f4151c) {
                    executor.execute(new Runnable() { // from class: androidx.camera.core.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.h(this.f4126a, aVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void h(d dVar, w1.a aVar) {
        dVar.getClass();
        aVar.a(dVar);
    }

    private boolean i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    @Override // androidx.camera.core.impl.w1
    public int a() {
        int imageFormat;
        synchronized (this.f4150b) {
            imageFormat = this.f4149a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // androidx.camera.core.impl.w1
    public int b() {
        int maxImages;
        synchronized (this.f4150b) {
            maxImages = this.f4149a.getMaxImages();
        }
        return maxImages;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 c() {
        Image imageAcquireNextImage;
        synchronized (this.f4150b) {
            try {
                imageAcquireNextImage = this.f4149a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!"ImageReaderContext is not initialized".equals(e10.getMessage())) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new a(imageAcquireNextImage);
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void close() {
        synchronized (this.f4150b) {
            this.f4149a.close();
        }
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public c2 e() {
        Image imageAcquireLatestImage;
        synchronized (this.f4150b) {
            try {
                imageAcquireLatestImage = this.f4149a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!"ImageReaderContext is not initialized".equals(e10.getMessage())) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new a(imageAcquireLatestImage);
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void f() {
        synchronized (this.f4150b) {
            this.f4151c = true;
            this.f4149a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // androidx.camera.core.impl.w1
    public void g(@androidx.annotation.o0 final w1.a aVar, @androidx.annotation.o0 final Executor executor) {
        synchronized (this.f4150b) {
            this.f4151c = false;
            this.f4149a.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.c
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    d.d(this.f4135a, executor, aVar, imageReader);
                }
            }, androidx.camera.core.impl.utils.q.a());
        }
    }

    @Override // androidx.camera.core.impl.w1
    public int getHeight() {
        int height;
        synchronized (this.f4150b) {
            height = this.f4149a.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.w1
    @androidx.annotation.q0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f4150b) {
            surface = this.f4149a.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.w1
    public int getWidth() {
        int width;
        synchronized (this.f4150b) {
            width = this.f4149a.getWidth();
        }
        return width;
    }
}