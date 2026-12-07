package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Track.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f56290m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f56291n = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f56295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f56296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f56297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m0 f56298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f56299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    public final long[] f56300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    public final long[] f56301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f56302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final z[] f56303l;

    /* JADX INFO: compiled from: Track.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public y(int i10, int i11, long j10, long j11, long j12, long j13, m0 m0Var, int i12, @q0 z[] zVarArr, int i13, @q0 long[] jArr, @q0 long[] jArr2) {
        this.f56292a = i10;
        this.f56293b = i11;
        this.f56294c = j10;
        this.f56295d = j11;
        this.f56296e = j12;
        this.f56297f = j13;
        this.f56298g = m0Var;
        this.f56299h = i12;
        this.f56303l = zVarArr;
        this.f56302k = i13;
        this.f56300i = jArr;
        this.f56301j = jArr2;
    }

    public y a(m0 m0Var) {
        return new y(this.f56292a, this.f56293b, this.f56294c, this.f56295d, this.f56296e, this.f56297f, m0Var, this.f56299h, this.f56303l, this.f56302k, this.f56300i, this.f56301j);
    }

    public y b() {
        return new y(this.f56292a, this.f56293b, this.f56294c, this.f56295d, this.f56296e, this.f56297f, this.f56298g, this.f56299h, this.f56303l, this.f56302k, null, null);
    }

    @q0
    public z c(int i10) {
        z[] zVarArr = this.f56303l;
        if (zVarArr == null) {
            return null;
        }
        return zVarArr[i10];
    }
}