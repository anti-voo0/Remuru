package androidx.media3.common;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class IllegalSeekPositionException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o4 f47520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47522c;

    public IllegalSeekPositionException(o4 o4Var, int i10, long j10) {
        this.f47520a = o4Var;
        this.f47521b = i10;
        this.f47522c = j10;
    }
}