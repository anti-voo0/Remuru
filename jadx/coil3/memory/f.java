package coil3.memory;

import coil3.intercept.a;
import coil3.intercept.c;
import coil3.memory.e;
import coil3.request.p;
import coil3.request.r;
import coil3.size.a;
import coil3.t;
import coil3.util.j0;
import coil3.util.w;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: MemoryCacheService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0018\u00100\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Lcoil3/memory/f;", "", "Lcoil3/t;", "imageLoader", "Lcoil3/request/r;", "requestService", "Lcoil3/util/w;", "logger", "<init>", "(Lcoil3/t;Lcoil3/request/r;Lcoil3/util/w;)V", "Lcoil3/request/f;", "request", "Lcoil3/memory/e$b;", "cacheKey", "Lcoil3/memory/e$c;", "cacheValue", "Lcoil3/size/i;", "size", "Lcoil3/size/f;", "scale", "", "e", "(Lcoil3/request/f;Lcoil3/memory/e$b;Lcoil3/memory/e$c;Lcoil3/size/i;Lcoil3/size/f;)Z", "mappedData", "Lcoil3/request/p;", "options", "Lcoil3/j;", "eventListener", "f", "(Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;)Lcoil3/memory/e$b;", "a", "(Lcoil3/request/f;Lcoil3/memory/e$b;Lcoil3/size/i;Lcoil3/size/f;)Lcoil3/memory/e$c;", "c", "Lcoil3/intercept/a$b;", "result", "h", "(Lcoil3/memory/e$b;Lcoil3/request/f;Lcoil3/intercept/a$b;)Z", "Lcoil3/intercept/c$a;", "chain", "Lcoil3/request/t;", "g", "(Lcoil3/intercept/c$a;Lcoil3/request/f;Lcoil3/memory/e$b;Lcoil3/memory/e$c;)Lcoil3/request/t;", "Lcoil3/t;", "b", "Lcoil3/request/r;", "Lcoil3/util/w;", "d", "(Lcoil3/memory/e$c;)Z", "isSampled", "", "(Lcoil3/memory/e$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMemoryCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,233:1\n1#2:234\n63#3,4:235\n63#3,4:239\n63#3,4:245\n63#3,4:249\n43#4:243\n43#4:244\n*S KotlinDebug\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n*L\n79#1:235,4\n102#1:239,4\n154#1:245,4\n164#1:249,4\n123#1:243\n124#1:244\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t f69265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r f69266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final w f69267c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f69260e = "MemoryCacheService";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f69261f = "coil#transformation_";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f69262g = "coil#transformation_size";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f69263h = "coil#is_sampled";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f69264i = "coil#disk_cache_key";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f69259d = new a();

    /* JADX INFO: compiled from: MemoryCacheService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcoil3/memory/f$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "EXTRA_TRANSFORMATION_INDEX", "EXTRA_TRANSFORMATION_SIZE", "EXTRA_IS_SAMPLED", "EXTRA_DISK_CACHE_KEY", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f(@qd.l t tVar, @qd.l r rVar, @m w wVar) {
        this.f69265a = tVar;
        this.f69266b = rVar;
        this.f69267c = wVar;
    }

    private final String b(e.c cVar) {
        Object obj = cVar.c().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean d(e.c cVar) {
        Object obj = cVar.c().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean e(coil3.request.f fVar, e.b bVar, e.c cVar, coil3.size.i iVar, coil3.size.f fVar2) {
        String str;
        boolean z10;
        int i10;
        boolean zD = d(cVar);
        if (!Intrinsics.g(iVar, coil3.size.i.f69563d)) {
            String str2 = bVar.c().get("coil#transformation_size");
            if (str2 != null) {
                return str2.equals(iVar.toString());
            }
            int width = cVar.d().getWidth();
            int height = cVar.d().getHeight();
            coil3.size.a aVarF = iVar.f();
            int iH = aVarF instanceof a.C0700a ? ((a.C0700a) aVarF).h() : Integer.MAX_VALUE;
            coil3.size.a aVarE = iVar.e();
            int iH2 = aVarE instanceof a.C0700a ? ((a.C0700a) aVarE).h() : Integer.MAX_VALUE;
            double d10 = coil3.decode.j.d(width, height, iH, iH2, fVar2);
            boolean z11 = fVar.y() == coil3.size.c.INEXACT;
            if (z11) {
                double d11 = d10 > 1.0d ? 1.0d : d10;
                str = "MemoryCacheService";
                z10 = false;
                if (Math.abs(((double) iH) - (((double) width) * d11)) > 1.0d && Math.abs(((double) iH2) - (d11 * ((double) height))) > 1.0d) {
                }
            } else {
                str = "MemoryCacheService";
                z10 = false;
                if (j0.o(iH)) {
                    i10 = 1;
                } else {
                    i10 = 1;
                    if (Math.abs(iH - width) <= 1) {
                    }
                }
                if (j0.o(iH2) || Math.abs(iH2 - height) <= i10) {
                    return i10;
                }
            }
            if (d10 != 1.0d && !z11) {
                w wVar = this.f69267c;
                if (wVar == null) {
                    return z10;
                }
                w.a aVar = w.a.Debug;
                if (wVar.b().compareTo(aVar) > 0) {
                    return z10;
                }
                wVar.c(str, aVar, fVar.d() + ": Cached image's request size (" + width + ", " + height + ") does not exactly match the requested size (" + iVar.f() + ", " + iVar.e() + ", " + fVar2 + ").", null);
                return z10;
            }
            String str3 = str;
            if (d10 > 1.0d && zD) {
                w wVar2 = this.f69267c;
                if (wVar2 == null) {
                    return z10;
                }
                w.a aVar2 = w.a.Debug;
                if (wVar2.b().compareTo(aVar2) > 0) {
                    return z10;
                }
                wVar2.c(str3, aVar2, fVar.d() + ": Cached image's request size (" + width + ", " + height + ") is smaller than the requested size (" + iVar.f() + ", " + iVar.e() + ", " + fVar2 + ").", null);
                return z10;
            }
        } else if (zD) {
            w wVar3 = this.f69267c;
            if (wVar3 != null) {
                w.a aVar3 = w.a.Debug;
                if (wVar3.b().compareTo(aVar3) <= 0) {
                    wVar3.c("MemoryCacheService", aVar3, fVar.d() + ": Requested original size, but cached image is sampled.", null);
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @m
    public final e.c a(@qd.l coil3.request.f fVar, @qd.l e.b bVar, @qd.l coil3.size.i iVar, @qd.l coil3.size.f fVar2) {
        if (!fVar.u().c()) {
            return null;
        }
        e eVarF = this.f69265a.f();
        e.c cVarC = eVarF != null ? eVarF.c(bVar) : null;
        if (cVarC == null || !c(fVar, bVar, cVarC, iVar, fVar2)) {
            return null;
        }
        return cVarC;
    }

    public final boolean c(@qd.l coil3.request.f fVar, @qd.l e.b bVar, @qd.l e.c cVar, @qd.l coil3.size.i iVar, @qd.l coil3.size.f fVar2) {
        if (this.f69266b.e(fVar, cVar)) {
            return e(fVar, bVar, cVar, iVar, fVar2);
        }
        w wVar = this.f69267c;
        if (wVar == null) {
            return false;
        }
        w.a aVar = w.a.Debug;
        if (wVar.b().compareTo(aVar) > 0) {
            return false;
        }
        wVar.c("MemoryCacheService", aVar, fVar.d() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    @m
    public final e.b f(@qd.l coil3.request.f fVar, @qd.l Object obj, @qd.l p pVar, @qd.l coil3.j jVar) {
        if (fVar.s() != null) {
            return new e.b(fVar.s(), fVar.t());
        }
        jVar.getClass();
        String strJ = this.f69265a.getComponents().j(obj, pVar);
        if (strJ == null) {
            return null;
        }
        return new e.b(strJ, g.a(fVar, pVar));
    }

    @qd.l
    public final coil3.request.t g(@qd.l c.a aVar, @qd.l coil3.request.f fVar, @qd.l e.b bVar, @qd.l e.c cVar) {
        return new coil3.request.t(cVar.d(), fVar, coil3.decode.h.MEMORY_CACHE, bVar, b(cVar), d(cVar), j0.p(aVar));
    }

    public final boolean h(@m e.b bVar, @qd.l coil3.request.f fVar, @qd.l a.b bVar2) {
        e eVarF;
        if (bVar == null || !fVar.u().d() || !bVar2.i().a() || (eVarF = this.f69265a.f()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(bVar2.j()));
        String strH = bVar2.h();
        if (strH != null) {
            linkedHashMap.put("coil#disk_cache_key", strH);
        }
        eVarF.g(bVar, new e.c(bVar2.i(), linkedHashMap));
        return true;
    }
}