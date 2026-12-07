package androidx.media3.extractor.jpeg;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.u0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: JpegExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55504e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55505f = 65496;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55506g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f55507d;

    /* JADX INFO: renamed from: androidx.media3.extractor.jpeg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JpegExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0463a {
    }

    public a() {
        this(0);
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55507d.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f55507d.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return this.f55507d.e(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55507d.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        this.f55507d.release();
    }

    public a(int i10) {
        if ((i10 & 1) != 0) {
            this.f55507d = new u0(f55505f, 2, "image/jpeg");
        } else {
            this.f55507d = new b();
        }
    }
}