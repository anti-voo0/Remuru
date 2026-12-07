package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.s0;

/* JADX INFO: compiled from: ZipEntry.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010!\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b)\u0010,R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b/\u0010,R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b0\u0010,R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00104R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b7\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b5\u0010;R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b1\u0010;R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0006¢\u0006\f\n\u0004\b6\u0010>\u001a\u0004\b!\u0010?R\u0016\u0010A\u001a\u0004\u0018\u00010\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00104R\u0016\u0010B\u001a\u0004\u0018\u00010\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u00104R\u0016\u0010C\u001a\u0004\u0018\u00010\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u00104¨\u0006D"}, d2 = {"Lokio/internal/l;", "", "Lokio/s0;", "canonicalPath", "", "isDirectory", "", "comment", "", "crc", "compressedSize", "size", "", "compressionMethod", "offset", "dosLastModifiedAtDate", "dosLastModifiedAtTime", "ntfsLastModifiedAtFiletime", "ntfsLastAccessedAtFiletime", "ntfsCreatedAtFiletime", "extendedLastModifiedAtSeconds", "extendedLastAccessedAtSeconds", "extendedCreatedAtSeconds", "<init>", "(Lokio/s0;ZLjava/lang/String;JJJIJIILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lokio/internal/l;", "Lokio/s0;", "b", "()Lokio/s0;", "Z", "u", "()Z", "c", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "J", "g", "()J", "e", "f", "t", "I", "()I", "h", "s", "i", "j", "k", "Ljava/lang/Long;", "r", "()Ljava/lang/Long;", "l", "q", "m", "p", "n", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "o", "", "Ljava/util/List;", "()Ljava/util/List;", "children", "lastAccessedAtMillis", "lastModifiedAtMillis", "createdAtMillis", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s0 f115823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f115825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f115826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f115827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f115828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f115829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f115830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f115831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f115832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final Long f115833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final Long f115834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final Long f115835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private final Integer f115836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private final Integer f115837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private final Integer f115838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final List<s0> f115839q;

    public l(@qd.l s0 canonicalPath, boolean z10, @qd.l String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, @qd.m Long l10, @qd.m Long l11, @qd.m Long l12, @qd.m Integer num, @qd.m Integer num2, @qd.m Integer num3) {
        Intrinsics.p(canonicalPath, "canonicalPath");
        Intrinsics.p(comment, "comment");
        this.f115823a = canonicalPath;
        this.f115824b = z10;
        this.f115825c = comment;
        this.f115826d = j10;
        this.f115827e = j11;
        this.f115828f = j12;
        this.f115829g = i10;
        this.f115830h = j13;
        this.f115831i = i11;
        this.f115832j = i12;
        this.f115833k = l10;
        this.f115834l = l11;
        this.f115835m = l12;
        this.f115836n = num;
        this.f115837o = num2;
        this.f115838p = num3;
        this.f115839q = new ArrayList();
    }

    @qd.l
    public final l a(@qd.m Integer num, @qd.m Integer num2, @qd.m Integer num3) {
        return new l(this.f115823a, this.f115824b, this.f115825c, this.f115826d, this.f115827e, this.f115828f, this.f115829g, this.f115830h, this.f115831i, this.f115832j, this.f115833k, this.f115834l, this.f115835m, num, num2, num3);
    }

    @qd.l
    public final s0 b() {
        return this.f115823a;
    }

    @qd.l
    public final List<s0> c() {
        return this.f115839q;
    }

    @qd.l
    public final String d() {
        return this.f115825c;
    }

    public final long e() {
        return this.f115827e;
    }

    public final int f() {
        return this.f115829g;
    }

    public final long g() {
        return this.f115826d;
    }

    @qd.m
    public final Long h() {
        Long l10 = this.f115835m;
        if (l10 != null) {
            return Long.valueOf(m.d(l10.longValue()));
        }
        Integer num = this.f115838p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final int i() {
        return this.f115831i;
    }

    public final int j() {
        return this.f115832j;
    }

    @qd.m
    public final Integer k() {
        return this.f115838p;
    }

    @qd.m
    public final Integer l() {
        return this.f115837o;
    }

    @qd.m
    public final Integer m() {
        return this.f115836n;
    }

    @qd.m
    public final Long n() {
        Long l10 = this.f115834l;
        if (l10 != null) {
            return Long.valueOf(m.d(l10.longValue()));
        }
        Integer num = this.f115837o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    @qd.m
    public final Long o() {
        Long l10 = this.f115833k;
        if (l10 != null) {
            return Long.valueOf(m.d(l10.longValue()));
        }
        Integer num = this.f115836n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f115832j;
        if (i10 != -1) {
            return m.c(this.f115831i, i10);
        }
        return null;
    }

    @qd.m
    public final Long p() {
        return this.f115835m;
    }

    @qd.m
    public final Long q() {
        return this.f115834l;
    }

    @qd.m
    public final Long r() {
        return this.f115833k;
    }

    public final long s() {
        return this.f115830h;
    }

    public final long t() {
        return this.f115828f;
    }

    public final boolean u() {
        return this.f115824b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ l(s0 s0Var, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num4;
        boolean z11;
        Integer num5;
        boolean z12 = (i13 & 2) != 0 ? false : z10;
        String str2 = (i13 & 4) != 0 ? "" : str;
        long j14 = (i13 & 8) != 0 ? -1L : j10;
        long j15 = (i13 & 16) != 0 ? -1L : j11;
        long j16 = (i13 & 32) != 0 ? -1L : j12;
        int i14 = (i13 & 64) != 0 ? -1 : i10;
        long j17 = (i13 & 128) == 0 ? j13 : -1L;
        int i15 = (i13 & 256) != 0 ? -1 : i11;
        int i16 = (i13 & 512) == 0 ? i12 : -1;
        Long l13 = (i13 & 1024) != 0 ? null : l10;
        Long l14 = (i13 & 2048) != 0 ? null : l11;
        boolean z13 = z12;
        Long l15 = (i13 & 4096) != 0 ? null : l12;
        Integer num6 = (i13 & 8192) != 0 ? null : num;
        Integer num7 = (i13 & 16384) != 0 ? null : num2;
        if ((i13 & 32768) != 0) {
            num4 = num6;
            z11 = z13;
            num5 = null;
        } else {
            num4 = num6;
            z11 = z13;
            num5 = num3;
        }
        this(s0Var, z11, str2, j14, j15, j16, i14, j17, i15, i16, l13, l14, l15, num4, num7, num5);
    }
}