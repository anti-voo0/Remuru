package coil3.network;

import androidx.compose.foundation.text.modifiers.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcoil3/network/o;", "", "", "url", "method", "Lcoil3/network/n;", "headers", "Lcoil3/network/p;", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcoil3/network/n;Lcoil3/network/p;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Lcoil3/network/n;Lcoil3/network/p;)Lcoil3/network/o;", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "e", "c", "Lcoil3/network/n;", "d", "()Lcoil3/network/n;", "Lcoil3/network/p;", "()Lcoil3/network/p;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f69361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f69362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n f69363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final p f69364d;

    public o(@qd.l String str, @qd.l String str2, @qd.l n nVar, @qd.m p pVar) {
        this.f69361a = str;
        this.f69362b = str2;
        this.f69363c = nVar;
        this.f69364d = pVar;
    }

    public static o b(o oVar, String str, String str2, n nVar, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oVar.f69361a;
        }
        if ((i10 & 2) != 0) {
            str2 = oVar.f69362b;
        }
        if ((i10 & 4) != 0) {
            nVar = oVar.f69363c;
        }
        if ((i10 & 8) != 0) {
            pVar = oVar.f69364d;
        }
        oVar.getClass();
        return new o(str, str2, nVar, pVar);
    }

    @qd.l
    public final o a(@qd.l String str, @qd.l String str2, @qd.l n nVar, @qd.m p pVar) {
        return new o(str, str2, nVar, pVar);
    }

    @qd.m
    public final p c() {
        return this.f69364d;
    }

    @qd.l
    public final n d() {
        return this.f69363c;
    }

    @qd.l
    public final String e() {
        return this.f69362b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.g(this.f69361a, oVar.f69361a) && Intrinsics.g(this.f69362b, oVar.f69362b) && Intrinsics.g(this.f69363c, oVar.f69363c) && Intrinsics.g(this.f69364d, oVar.f69364d);
    }

    @qd.l
    public final String f() {
        return this.f69361a;
    }

    public int hashCode() {
        int iHashCode = (this.f69363c.hashCode() + k0.a(this.f69362b, this.f69361a.hashCode() * 31, 31)) * 31;
        p pVar = this.f69364d;
        return iHashCode + (pVar == null ? 0 : pVar.hashCode());
    }

    @qd.l
    public String toString() {
        return "NetworkRequest(url=" + this.f69361a + ", method=" + this.f69362b + ", headers=" + this.f69363c + ", body=" + this.f69364d + ')';
    }

    public /* synthetic */ o(String str, String str2, n nVar, p pVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "GET" : str2, (i10 & 4) != 0 ? n.f69358c : nVar, (i10 & 8) != 0 ? null : pVar);
    }
}