package coil3.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0010\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcoil3/request/e;", "Lcoil3/request/l;", "Lcoil3/n;", "image", "Lcoil3/request/f;", "request", "", "throwable", "<init>", "(Lcoil3/n;Lcoil3/request/f;Ljava/lang/Throwable;)V", "a", "(Lcoil3/n;Lcoil3/request/f;Ljava/lang/Throwable;)Lcoil3/request/e;", "Lcoil3/n;", "i0", "()Lcoil3/n;", "b", "Lcoil3/request/f;", "getRequest", "()Lcoil3/request/f;", "c", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final coil3.n f69403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f f69404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Throwable f69405c;

    public e(@qd.m coil3.n nVar, @qd.l f fVar, @qd.l Throwable th) {
        this.f69403a = nVar;
        this.f69404b = fVar;
        this.f69405c = th;
    }

    public static e b(e eVar, coil3.n nVar, f fVar, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nVar = eVar.f69403a;
        }
        if ((i10 & 2) != 0) {
            fVar = eVar.f69404b;
        }
        if ((i10 & 4) != 0) {
            th = eVar.f69405c;
        }
        eVar.getClass();
        return new e(nVar, fVar, th);
    }

    @qd.l
    public final e a(@qd.m coil3.n nVar, @qd.l f fVar, @qd.l Throwable th) {
        return new e(nVar, fVar, th);
    }

    @qd.l
    public final Throwable c() {
        return this.f69405c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.g(this.f69403a, eVar.f69403a) && Intrinsics.g(this.f69404b, eVar.f69404b) && Intrinsics.g(this.f69405c, eVar.f69405c);
    }

    @Override // coil3.request.l
    @qd.l
    public f getRequest() {
        return this.f69404b;
    }

    public int hashCode() {
        coil3.n nVar = this.f69403a;
        return this.f69405c.hashCode() + ((this.f69404b.hashCode() + ((nVar == null ? 0 : nVar.hashCode()) * 31)) * 31);
    }

    @Override // coil3.request.l
    @qd.m
    public coil3.n i0() {
        return this.f69403a;
    }

    @qd.l
    public String toString() {
        return "ErrorResult(image=" + this.f69403a + ", request=" + this.f69404b + ", throwable=" + this.f69405c + ')';
    }
}