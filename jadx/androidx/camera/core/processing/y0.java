package androidx.camera.core.processing;

import androidx.annotation.m1;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.g3;
import androidx.camera.core.h3;
import androidx.camera.core.j2;
import androidx.camera.core.r3;
import com.google.common.util.concurrent.t1;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class y0 implements r0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5454d = "SurfaceProcessor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final h3 f5455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final Executor f5456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.core.util.e<Throwable> f5457c;

    public y0(@androidx.annotation.o0 androidx.camera.core.r rVar) {
        h3 h3VarF = rVar.f();
        Objects.requireNonNull(h3VarF);
        this.f5455a = h3VarF;
        this.f5456b = rVar.c();
        this.f5457c = rVar.b();
    }

    public static /* synthetic */ void d(y0 y0Var, g3 g3Var) {
        y0Var.getClass();
        try {
            y0Var.f5455a.c(g3Var);
        } catch (ProcessingException e10) {
            j2.d("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e10);
            y0Var.f5457c.accept(e10);
        }
    }

    public static /* synthetic */ void e(y0 y0Var, r3 r3Var) {
        y0Var.getClass();
        try {
            y0Var.f5455a.b(r3Var);
        } catch (ProcessingException e10) {
            j2.d("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e10);
            y0Var.f5457c.accept(e10);
        }
    }

    @Override // androidx.camera.core.processing.r0
    @androidx.annotation.o0
    public t1<Void> a(@androidx.annotation.g0(from = 0, to = 100) int i10, @androidx.annotation.g0(from = 0, to = 359) int i11) {
        return androidx.camera.core.impl.utils.futures.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // androidx.camera.core.h3
    public void b(@androidx.annotation.o0 final r3 r3Var) {
        this.f5456b.execute(new Runnable() { // from class: androidx.camera.core.processing.w0
            @Override // java.lang.Runnable
            public final void run() {
                y0.e(this.f5447a, r3Var);
            }
        });
    }

    @Override // androidx.camera.core.h3
    public void c(@androidx.annotation.o0 final g3 g3Var) {
        this.f5456b.execute(new Runnable() { // from class: androidx.camera.core.processing.x0
            @Override // java.lang.Runnable
            public final void run() {
                y0.d(this.f5452a, g3Var);
            }
        });
    }

    @androidx.annotation.o0
    @m1
    public Executor f() {
        return this.f5456b;
    }

    @androidx.annotation.o0
    @m1
    public h3 g() {
        return this.f5455a;
    }

    @Override // androidx.camera.core.processing.r0
    public void release() {
    }
}