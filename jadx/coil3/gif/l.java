package coil3.gif;

import coil3.l;
import coil3.request.f;
import coil3.request.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: imageRequests.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\f\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000e\u0010\r\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010\"\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\"\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010\"\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0014\u0010!\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\"\"\u001d\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010 \"\u001d\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u001d\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b&\u0010'\"#\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u000f*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b(\u0010 \"\u001d\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b)\u0010$\"\u001d\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t*\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b+\u0010'\"#\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u000f*\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b,\u0010 ¨\u0006-"}, d2 = {"Lcoil3/request/f$a;", "", "repeatCount", "p", "(Lcoil3/request/f$a;I)Lcoil3/request/f$a;", "Lcoil3/gif/h;", "animatedTransformation", "a", "(Lcoil3/request/f$a;Lcoil3/gif/h;)Lcoil3/request/f$a;", "Lkotlin/Function0;", "", "callback", "o", "(Lcoil3/request/f$a;Lkotlin/jvm/functions/Function0;)Lcoil3/request/f$a;", "n", "Lcoil3/l$c;", "Lcoil3/l$c;", "repeatCountKey", "b", "animatedTransformationKey", "c", "animationStartCallbackKey", "d", "animationEndCallbackKey", "Lcoil3/request/f;", "k", "(Lcoil3/request/f;)I", "Lcoil3/request/p;", "l", "(Lcoil3/request/p;)I", "Lcoil3/l$c$a;", "m", "(Lcoil3/l$c$a;)Lcoil3/l$c;", "(Lcoil3/request/f;)Lcoil3/gif/h;", "(Lcoil3/request/p;)Lcoil3/gif/h;", "i", "(Lcoil3/request/f;)Lkotlin/jvm/functions/Function0;", "animationStartCallback", "j", "(Lcoil3/request/p;)Lkotlin/jvm/functions/Function0;", "h", "f", "animationEndCallback", "g", "e", "coil-gif_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nimageRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 imageRequests.kt\ncoil3/gif/ImageRequestsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l.c<Integer> f69098a = new l.c<>(-1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<h> f69099b = new l.c<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l.c<Function0<Unit>> f69100c = new l.c<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l.c<Function0<Unit>> f69101d = new l.c<>(null);

    @j4.b
    @qd.l
    public static final f.a a(@qd.l f.a aVar, @qd.m h hVar) {
        aVar.v().b(f69099b, hVar);
        return aVar;
    }

    @qd.l
    public static final l.c<h> b(@qd.l l.c.a aVar) {
        return f69099b;
    }

    @qd.m
    public static final h c(@qd.l coil3.request.f fVar) {
        return (h) coil3.m.a(fVar, f69099b);
    }

    @qd.m
    public static final h d(@qd.l p pVar) {
        return (h) coil3.m.b(pVar, f69099b);
    }

    @qd.l
    public static final l.c<Function0<Unit>> e(@qd.l l.c.a aVar) {
        return f69101d;
    }

    @qd.m
    public static final Function0<Unit> f(@qd.l coil3.request.f fVar) {
        return (Function0) coil3.m.a(fVar, f69101d);
    }

    @qd.m
    public static final Function0<Unit> g(@qd.l p pVar) {
        return (Function0) coil3.m.b(pVar, f69101d);
    }

    @qd.l
    public static final l.c<Function0<Unit>> h(@qd.l l.c.a aVar) {
        return f69100c;
    }

    @qd.m
    public static final Function0<Unit> i(@qd.l coil3.request.f fVar) {
        return (Function0) coil3.m.a(fVar, f69100c);
    }

    @qd.m
    public static final Function0<Unit> j(@qd.l p pVar) {
        return (Function0) coil3.m.b(pVar, f69100c);
    }

    public static final int k(@qd.l coil3.request.f fVar) {
        return ((Number) coil3.m.a(fVar, f69098a)).intValue();
    }

    public static final int l(@qd.l p pVar) {
        return ((Number) coil3.m.b(pVar, f69098a)).intValue();
    }

    @qd.l
    public static final l.c<Integer> m(@qd.l l.c.a aVar) {
        return f69098a;
    }

    @qd.l
    public static final f.a n(@qd.l f.a aVar, @qd.m Function0<Unit> function0) {
        aVar.v().b(f69101d, function0);
        return aVar;
    }

    @qd.l
    public static final f.a o(@qd.l f.a aVar, @qd.m Function0<Unit> function0) {
        aVar.v().b(f69100c, function0);
        return aVar;
    }

    @qd.l
    public static final f.a p(@qd.l f.a aVar, int i10) {
        if (i10 < -1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid repeatCount: ", i10).toString());
        }
        aVar.v().b(f69098a, Integer.valueOf(i10));
        return aVar;
    }
}