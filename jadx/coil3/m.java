package coil3;

import coil3.l;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: Extras.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcoil3/l;", "other", "e", "(Lcoil3/l;Lcoil3/l;)Lcoil3/l;", "T", "Lcoil3/l$c;", "key", "c", "(Lcoil3/l;Lcoil3/l$c;)Ljava/lang/Object;", "d", "(Lcoil3/l;)Lcoil3/l;", "Lcoil3/request/f;", "a", "(Lcoil3/request/f;Lcoil3/l$c;)Ljava/lang/Object;", "Lcoil3/request/p;", "b", "(Lcoil3/request/p;Lcoil3/l$c;)Ljava/lang/Object;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    public static final <T> T a(@qd.l coil3.request.f fVar, @qd.l l.c<T> cVar) {
        T t10 = (T) fVar.l().c(cVar);
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) fVar.g().f().c(cVar);
        return t11 == null ? cVar.a() : t11;
    }

    public static final <T> T b(@qd.l coil3.request.p pVar, @qd.l l.c<T> cVar) {
        T t10 = (T) pVar.f().c(cVar);
        return t10 == null ? cVar.a() : t10;
    }

    public static final <T> T c(@qd.l l lVar, @qd.l l.c<T> cVar) {
        T t10 = (T) lVar.c(cVar);
        return t10 == null ? cVar.a() : t10;
    }

    @qd.l
    public static final l d(@qd.m l lVar) {
        return lVar == null ? l.f69236c : lVar;
    }

    @qd.l
    public static final l e(@qd.l l lVar, @qd.l l lVar2) {
        return new l.a((Map<l.c<?>, ? extends Object>) MapsKt.n0(lVar.b(), lVar2.b())).a();
    }
}