package coil3.fetch;

import coil3.decode.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcoil3/fetch/o;", "Lcoil3/fetch/i;", "Lcoil3/decode/u;", "source", "", "mimeType", "Lcoil3/decode/h;", "dataSource", "<init>", "(Lcoil3/decode/u;Ljava/lang/String;Lcoil3/decode/h;)V", "a", "Lcoil3/decode/u;", "c", "()Lcoil3/decode/u;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "Lcoil3/decode/h;", "()Lcoil3/decode/h;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u f69042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f69043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.decode.h f69044c;

    public o(@qd.l u uVar, @qd.m String str, @qd.l coil3.decode.h hVar) {
        this.f69042a = uVar;
        this.f69043b = str;
        this.f69044c = hVar;
    }

    @qd.l
    public final coil3.decode.h a() {
        return this.f69044c;
    }

    @qd.m
    public final String b() {
        return this.f69043b;
    }

    @qd.l
    public final u c() {
        return this.f69042a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.g(this.f69042a, oVar.f69042a) && Intrinsics.g(this.f69043b, oVar.f69043b) && this.f69044c == oVar.f69044c;
    }

    public int hashCode() {
        int iHashCode = this.f69042a.hashCode() * 31;
        String str = this.f69043b;
        return this.f69044c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @qd.l
    public String toString() {
        return "SourceFetchResult(source=" + this.f69042a + ", mimeType=" + this.f69043b + ", dataSource=" + this.f69044c + ')';
    }
}