package coil3.fetch;

import androidx.compose.animation.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcoil3/fetch/l;", "Lcoil3/fetch/i;", "Lcoil3/n;", "image", "", "isSampled", "Lcoil3/decode/h;", "dataSource", "<init>", "(Lcoil3/n;ZLcoil3/decode/h;)V", "a", "Lcoil3/n;", "b", "()Lcoil3/n;", "Z", "c", "()Z", "Lcoil3/decode/h;", "()Lcoil3/decode/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.n f69035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.decode.h f69037c;

    public l(@qd.l coil3.n nVar, boolean z10, @qd.l coil3.decode.h hVar) {
        this.f69035a = nVar;
        this.f69036b = z10;
        this.f69037c = hVar;
    }

    @qd.l
    public final coil3.decode.h a() {
        return this.f69037c;
    }

    @qd.l
    public final coil3.n b() {
        return this.f69035a;
    }

    public final boolean c() {
        return this.f69036b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.g(this.f69035a, lVar.f69035a) && this.f69036b == lVar.f69036b && this.f69037c == lVar.f69037c;
    }

    public int hashCode() {
        return this.f69037c.hashCode() + y2.a(this.f69036b, this.f69035a.hashCode() * 31, 31);
    }

    @qd.l
    public String toString() {
        return "ImageFetchResult(image=" + this.f69035a + ", isSampled=" + this.f69036b + ", dataSource=" + this.f69037c + ')';
    }
}