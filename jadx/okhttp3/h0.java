package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lokhttp3/h0;", "", "Lokhttp3/a;", "address", "Ljava/net/Proxy;", "proxy", "Ljava/net/InetSocketAddress;", "socketAddress", "<init>", "(Lokhttp3/a;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V", "a", "()Lokhttp3/a;", "b", "()Ljava/net/Proxy;", "c", "()Ljava/net/InetSocketAddress;", "", "f", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/a;", "d", "Ljava/net/Proxy;", "e", "Ljava/net/InetSocketAddress;", "g", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f114765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Proxy f114766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final InetSocketAddress f114767c;

    public h0(@qd.l a address, @qd.l Proxy proxy, @qd.l InetSocketAddress socketAddress) {
        Intrinsics.p(address, "address");
        Intrinsics.p(proxy, "proxy");
        Intrinsics.p(socketAddress, "socketAddress");
        this.f114765a = address;
        this.f114766b = proxy;
        this.f114767c = socketAddress;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "address", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_address")
    public final a a() {
        return this.f114765a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxy", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_proxy")
    public final Proxy b() {
        return this.f114766b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "socketAddress", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_socketAddress")
    public final InetSocketAddress c() {
        return this.f114767c;
    }

    @qd.l
    @JvmName(name = "address")
    public final a d() {
        return this.f114765a;
    }

    @qd.l
    @JvmName(name = "proxy")
    public final Proxy e() {
        return this.f114766b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.g(h0Var.f114765a, this.f114765a) && Intrinsics.g(h0Var.f114766b, this.f114766b) && Intrinsics.g(h0Var.f114767c, this.f114767c);
    }

    public final boolean f() {
        return this.f114765a.v() != null && this.f114766b.type() == Proxy.Type.HTTP;
    }

    @qd.l
    @JvmName(name = "socketAddress")
    public final InetSocketAddress g() {
        return this.f114767c;
    }

    public int hashCode() {
        return this.f114767c.hashCode() + ((this.f114766b.hashCode() + ((this.f114765a.hashCode() + 527) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "Route{" + this.f114767c + '}';
    }
}