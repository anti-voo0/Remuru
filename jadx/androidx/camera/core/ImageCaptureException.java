package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public class ImageCaptureException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4109a;

    public ImageCaptureException(int i10, @androidx.annotation.o0 String str, @androidx.annotation.q0 Throwable th) {
        super(str, th);
        this.f4109a = i10;
    }

    public int a() {
        return this.f4109a;
    }
}