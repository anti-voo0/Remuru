package coil3.network;

import coil3.l;
import coil3.request.f;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\r*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010!\u001a\u00020\u0005*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0015\u0010!\u001a\u00020\u0005*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\r*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001e\"\u0017\u0010&\u001a\u0004\u0018\u00010\t*\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0011\u0010%\"\u0017\u0010&\u001a\u0004\u0018\u00010\t*\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u0013\u0010'\"\u001d\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\r*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001e¨\u0006("}, d2 = {"Lcoil3/request/f$a;", "", "method", "l", "(Lcoil3/request/f$a;Ljava/lang/String;)Lcoil3/request/f$a;", "Lcoil3/network/n;", "headers", "k", "(Lcoil3/request/f$a;Lcoil3/network/n;)Lcoil3/request/f$a;", "Lcoil3/network/p;", "body", "j", "(Lcoil3/request/f$a;Lcoil3/network/p;)Lcoil3/request/f$a;", "Lcoil3/l$c;", "a", "Lcoil3/l$c;", "httpMethodKey", "b", "httpHeadersKey", "c", "httpBodyKey", "Lcoil3/request/f;", "h", "(Lcoil3/request/f;)Ljava/lang/String;", "httpMethod", "Lcoil3/request/p;", "i", "(Lcoil3/request/p;)Ljava/lang/String;", "Lcoil3/l$c$a;", "g", "(Lcoil3/l$c$a;)Lcoil3/l$c;", "e", "(Lcoil3/request/f;)Lcoil3/network/n;", "httpHeaders", "f", "(Lcoil3/request/p;)Lcoil3/network/n;", "d", "(Lcoil3/request/f;)Lcoil3/network/p;", "httpBody", "(Lcoil3/request/p;)Lcoil3/network/p;", "coil-network-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l.c<String> f69300a = new l.c<>("GET");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<n> f69301b = new l.c<>(n.f69358c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l.c<p> f69302c = new l.c<>(null);

    @qd.l
    public static final l.c<p> a(@qd.l l.c.a aVar) {
        return f69302c;
    }

    @qd.m
    public static final p b(@qd.l coil3.request.f fVar) {
        return (p) coil3.m.a(fVar, f69302c);
    }

    @qd.m
    public static final p c(@qd.l coil3.request.p pVar) {
        return (p) coil3.m.b(pVar, f69302c);
    }

    @qd.l
    public static final l.c<n> d(@qd.l l.c.a aVar) {
        return f69301b;
    }

    @qd.l
    public static final n e(@qd.l coil3.request.f fVar) {
        return (n) coil3.m.a(fVar, f69301b);
    }

    @qd.l
    public static final n f(@qd.l coil3.request.p pVar) {
        return (n) coil3.m.b(pVar, f69301b);
    }

    @qd.l
    public static final l.c<String> g(@qd.l l.c.a aVar) {
        return f69300a;
    }

    @qd.l
    public static final String h(@qd.l coil3.request.f fVar) {
        return (String) coil3.m.a(fVar, f69300a);
    }

    @qd.l
    public static final String i(@qd.l coil3.request.p pVar) {
        return (String) coil3.m.b(pVar, f69300a);
    }

    @qd.l
    public static final f.a j(@qd.l f.a aVar, @qd.l p pVar) {
        aVar.v().b(f69302c, pVar);
        return aVar;
    }

    @qd.l
    public static final f.a k(@qd.l f.a aVar, @qd.l n nVar) {
        aVar.v().b(f69301b, nVar);
        return aVar;
    }

    @qd.l
    public static final f.a l(@qd.l f.a aVar, @qd.l String str) {
        l.a aVarV = aVar.v();
        l.c<String> cVar = f69300a;
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        aVarV.b(cVar, upperCase);
        return aVar;
    }
}