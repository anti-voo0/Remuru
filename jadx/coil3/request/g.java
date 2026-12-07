package coil3.request;

import coil3.l;
import coil3.request.f;
import coil3.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u0019\u0010\u000f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0007\"\u0014\u0010\u0012\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014\"\u0015\u0010\u001a\u001a\u00020\b*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001a\u001a\u00020\b*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0013*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0015\u0010#\u001a\u00020\u0001*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0015\u0010#\u001a\u00020\u0001*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b&\u0010 ¨\u0006'"}, d2 = {"Lcoil3/request/f$a;", "", "enable", "d", "(Lcoil3/request/f$a;Z)Lcoil3/request/f$a;", "Lcoil3/t$a;", "c", "(Lcoil3/t$a;Z)Lcoil3/t$a;", "Lcoil3/size/i;", "size", "l", "(Lcoil3/request/f$a;Lcoil3/size/i;)Lcoil3/request/f$a;", "k", "(Lcoil3/t$a;Lcoil3/size/i;)Lcoil3/t$a;", "b", "a", "", "I", "DEFAULT_CROSSFADE_MILLIS", "Lcoil3/l$c;", "Lcoil3/l$c;", "maxBitmapSizeKey", "addLastModifiedToFileCacheKeyKey", "Lcoil3/request/f;", "i", "(Lcoil3/request/f;)Lcoil3/size/i;", "maxBitmapSize", "Lcoil3/request/p;", "j", "(Lcoil3/request/p;)Lcoil3/size/i;", "Lcoil3/l$c$a;", "h", "(Lcoil3/l$c$a;)Lcoil3/l$c;", "f", "(Lcoil3/request/f;)Z", "addLastModifiedToFileCacheKey", "g", "(Lcoil3/request/p;)Z", "e", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f69501a = 200;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<coil3.size.i> f69502b = new l.c<>(coil3.size.j.a(4096, 4096));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69503c = new l.c<>(Boolean.FALSE);

    @qd.l
    public static final t.a a(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69503c, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final f.a b(@qd.l f.a aVar, boolean z10) {
        aVar.v().b(f69503c, Boolean.valueOf(z10));
        return aVar;
    }

    @qd.l
    public static final t.a c(@qd.l t.a aVar, boolean z10) {
        k.n(aVar, z10 ? 200 : 0);
        return aVar;
    }

    @qd.l
    public static final f.a d(@qd.l f.a aVar, boolean z10) {
        k.o(aVar, z10 ? 200 : 0);
        return aVar;
    }

    @qd.l
    public static final l.c<Boolean> e(@qd.l l.c.a aVar) {
        return f69503c;
    }

    public static final boolean f(@qd.l f fVar) {
        return ((Boolean) coil3.m.a(fVar, f69503c)).booleanValue();
    }

    public static final boolean g(@qd.l p pVar) {
        return ((Boolean) coil3.m.b(pVar, f69503c)).booleanValue();
    }

    @qd.l
    public static final l.c<coil3.size.i> h(@qd.l l.c.a aVar) {
        return f69502b;
    }

    @qd.l
    public static final coil3.size.i i(@qd.l f fVar) {
        return (coil3.size.i) coil3.m.a(fVar, f69502b);
    }

    @qd.l
    public static final coil3.size.i j(@qd.l p pVar) {
        return (coil3.size.i) coil3.m.b(pVar, f69502b);
    }

    @qd.l
    public static final t.a k(@qd.l t.a aVar, @qd.l coil3.size.i iVar) {
        aVar.B().b(f69502b, iVar);
        return aVar;
    }

    @qd.l
    public static final f.a l(@qd.l f.a aVar, @qd.l coil3.size.i iVar) {
        aVar.v().b(f69502b, iVar);
        return aVar;
    }
}