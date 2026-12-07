package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Download.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f52592i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f52593j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f52594k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f52595l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f52596m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f52597n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f52598o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f52599p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f52600q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f52601r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DownloadRequest f52602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f52603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f52604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f52605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f52606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f52607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f52608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final r f52609h;

    /* JADX INFO: compiled from: Download.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Download.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public c(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12) {
        this(downloadRequest, i10, j10, j11, j12, i11, i12, new r());
    }

    public long a() {
        return this.f52609h.f52675a;
    }

    public float b() {
        return this.f52609h.f52676b;
    }

    public boolean c() {
        int i10 = this.f52603b;
        return i10 == 3 || i10 == 4;
    }

    public c(DownloadRequest downloadRequest, int i10, long j10, long j11, long j12, int i11, int i12, r rVar) {
        rVar.getClass();
        boolean z10 = false;
        j0.d((i12 == 0) == (i10 != 4));
        if (i11 != 0) {
            if (i10 != 2 && i10 != 0) {
                z10 = true;
            }
            j0.d(z10);
        }
        this.f52602a = downloadRequest;
        this.f52603b = i10;
        this.f52604c = j10;
        this.f52605d = j11;
        this.f52606e = j12;
        this.f52607f = i11;
        this.f52608g = i12;
        this.f52609h = rVar;
    }
}