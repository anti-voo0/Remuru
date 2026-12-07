package coil3.network;

import androidx.compose.foundation.h4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJM\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, d2 = {"Lcoil3/network/q;", "", "", "code", "", "requestMillis", "responseMillis", "Lcoil3/network/n;", "headers", "Lcoil3/network/r;", "body", "delegate", "<init>", "(IJJLcoil3/network/n;Lcoil3/network/r;Ljava/lang/Object;)V", "a", "(IJJLcoil3/network/n;Lcoil3/network/r;Ljava/lang/Object;)Lcoil3/network/q;", "I", "d", "()I", "b", "J", "g", "()J", "c", "h", "Lcoil3/network/n;", "f", "()Lcoil3/network/n;", "e", "Lcoil3/network/r;", "()Lcoil3/network/r;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f69388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f69389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f69390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final n f69391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final r f69392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Object f69393f;

    public q() {
        this(0, 0L, 0L, null, null, null, 63, null);
    }

    public static q b(q qVar, int i10, long j10, long j11, n nVar, r rVar, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = qVar.f69388a;
        }
        if ((i11 & 2) != 0) {
            j10 = qVar.f69389b;
        }
        if ((i11 & 4) != 0) {
            j11 = qVar.f69390c;
        }
        if ((i11 & 8) != 0) {
            nVar = qVar.f69391d;
        }
        if ((i11 & 16) != 0) {
            rVar = qVar.f69392e;
        }
        if ((i11 & 32) != 0) {
            obj = qVar.f69393f;
        }
        Object obj3 = obj;
        qVar.getClass();
        long j12 = j11;
        return new q(i10, j10, j12, nVar, rVar, obj3);
    }

    @qd.l
    public final q a(int i10, long j10, long j11, @qd.l n nVar, @qd.m r rVar, @qd.m Object obj) {
        return new q(i10, j10, j11, nVar, rVar, obj);
    }

    @qd.m
    public final r c() {
        return this.f69392e;
    }

    public final int d() {
        return this.f69388a;
    }

    @qd.m
    public final Object e() {
        return this.f69393f;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f69388a == qVar.f69388a && this.f69389b == qVar.f69389b && this.f69390c == qVar.f69390c && Intrinsics.g(this.f69391d, qVar.f69391d) && Intrinsics.g(this.f69392e, qVar.f69392e) && Intrinsics.g(this.f69393f, qVar.f69393f);
    }

    @qd.l
    public final n f() {
        return this.f69391d;
    }

    public final long g() {
        return this.f69389b;
    }

    public final long h() {
        return this.f69390c;
    }

    public int hashCode() {
        int iHashCode = (this.f69391d.hashCode() + h4.a(this.f69390c, h4.a(this.f69389b, this.f69388a * 31, 31), 31)) * 31;
        r rVar = this.f69392e;
        int iHashCode2 = (iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        Object obj = this.f69393f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkResponse(code=");
        sb2.append(this.f69388a);
        sb2.append(", requestMillis=");
        sb2.append(this.f69389b);
        sb2.append(", responseMillis=");
        sb2.append(this.f69390c);
        sb2.append(", headers=");
        sb2.append(this.f69391d);
        sb2.append(", body=");
        sb2.append(this.f69392e);
        sb2.append(", delegate=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f69393f, ')');
    }

    public q(int i10, long j10, long j11, @qd.l n nVar, @qd.m r rVar, @qd.m Object obj) {
        this.f69388a = i10;
        this.f69389b = j10;
        this.f69390c = j11;
        this.f69391d = nVar;
        this.f69392e = rVar;
        this.f69393f = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q(int i10, long j10, long j11, n nVar, r rVar, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj2;
        r rVar2;
        n nVar2;
        i10 = (i11 & 1) != 0 ? 200 : i10;
        j10 = (i11 & 2) != 0 ? 0L : j10;
        j11 = (i11 & 4) != 0 ? 0L : j11;
        nVar = (i11 & 8) != 0 ? n.f69358c : nVar;
        rVar = (i11 & 16) != 0 ? null : rVar;
        if ((i11 & 32) != 0) {
            obj2 = null;
            nVar2 = nVar;
            rVar2 = rVar;
        } else {
            obj2 = obj;
            rVar2 = rVar;
            nVar2 = nVar;
        }
        this(i10, j10, j11, nVar2, rVar2, obj2);
    }
}