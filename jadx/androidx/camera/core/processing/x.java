package androidx.camera.core.processing;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.b2;
import androidx.concurrent.futures.d;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final Executor f5449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final b2 f5450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.core.util.e<Throwable> f5451c;

    public x(@androidx.annotation.o0 androidx.camera.core.r rVar) {
        androidx.core.util.t.a(rVar.g() == 4);
        this.f5449a = rVar.c();
        b2 b2VarD = rVar.d();
        Objects.requireNonNull(b2VarD);
        this.f5450b = b2VarD;
        this.f5451c = rVar.b();
    }

    public static /* synthetic */ Object a(final x xVar, final b2.b bVar, final d.a aVar) {
        xVar.f5449a.execute(new Runnable() { // from class: androidx.camera.core.processing.v
            @Override // java.lang.Runnable
            public final void run() {
                x.b(this.f5435a, bVar, aVar);
            }
        });
        return "InternalImageProcessor#process " + bVar.hashCode();
    }

    public static /* synthetic */ void b(x xVar, b2.b bVar, d.a aVar) {
        xVar.getClass();
        try {
            aVar.c(xVar.f5450b.a(bVar));
        } catch (ProcessingException e10) {
            xVar.f5451c.accept(e10);
            aVar.f(e10);
        }
    }

    @androidx.annotation.o0
    public b2.c c(@androidx.annotation.o0 final b2.b bVar) throws ImageCaptureException {
        try {
            return (b2.c) androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.w
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    return x.a(this.f5445a, bVar, aVar);
                }
            }).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}