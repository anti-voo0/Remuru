package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b!\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0003R\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000fR\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u000fR\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u000fR\"\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u000fR\"\u0010(\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u000fR\"\u0010-\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010\u0016¨\u0006."}, d2 = {"Landroidx/compose/foundation/lazy/layout/c;", "", "<init>", "()V", "", "new", "current", "b", "(JJ)J", "", "a", "(II)I", "timeNanos", "", "k", "(J)V", "o", "n", "j", "l", "count", "m", "(I)V", "c", "J", "e", "()J", "q", "compositionTimeNanos", "i", "u", "resumeTimeNanos", "h", "t", "pauseTimeNanos", "d", "p", "applyTimeNanos", "f", "r", "measureTimeNanos", "I", "g", "()I", "s", "nestedPrefetchCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f11349g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f11350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f11353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11355f = -1;

    private final int a(int i10, int i11) {
        return i11 == -1 ? i10 : ((i11 * 3) + i10) / 4;
    }

    private final long b(long j10, long j11) {
        if (j11 == 0) {
            return j10;
        }
        long j12 = 4;
        return (j10 / j12) + ((j11 / j12) * ((long) 3));
    }

    public final void c() {
        this.f11354e = 0L;
    }

    public final long d() {
        return this.f11353d;
    }

    public final long e() {
        return this.f11350a;
    }

    public final long f() {
        return this.f11354e;
    }

    public final int g() {
        return this.f11355f;
    }

    public final long h() {
        return this.f11352c;
    }

    public final long i() {
        return this.f11351b;
    }

    public final void j(long j10) {
        this.f11353d = b(j10, this.f11353d);
    }

    public final void k(long j10) {
        this.f11350a = b(j10, this.f11350a);
    }

    public final void l(long j10) {
        this.f11354e = b(j10, this.f11354e);
    }

    public final void m(int i10) {
        this.f11355f = a(i10, this.f11355f);
    }

    public final void n(long j10) {
        this.f11352c = b(j10, this.f11352c);
    }

    public final void o(long j10) {
        this.f11351b = b(j10, this.f11351b);
    }

    public final void p(long j10) {
        this.f11353d = j10;
    }

    public final void q(long j10) {
        this.f11350a = j10;
    }

    public final void r(long j10) {
        this.f11354e = j10;
    }

    public final void s(int i10) {
        this.f11355f = i10;
    }

    public final void t(long j10) {
        this.f11352c = j10;
    }

    public final void u(long j10) {
        this.f11351b = j10;
    }
}