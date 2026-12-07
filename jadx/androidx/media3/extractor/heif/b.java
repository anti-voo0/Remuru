package androidx.media3.extractor.heif;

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

/* JADX INFO: compiled from: HeifExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f55493f = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f55494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f55495e;

    /* JADX INFO: compiled from: HeifExtractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public b() {
        this(0);
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f55494d.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        return this.f55494d.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return this.f55495e ? c.a(tVar, false) : this.f55494d.e(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f55494d.f(uVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        this.f55494d.release();
    }

    public b(int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f55495e = z10;
        if (z10) {
            this.f55494d = new u0(-1, -1, "image/heif");
        } else {
            this.f55494d = new androidx.media3.extractor.heif.a();
        }
    }
}