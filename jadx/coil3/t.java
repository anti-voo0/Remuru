package coil3;

import android.content.Context;
import coil3.h;
import coil3.j;
import coil3.l;
import coil3.memory.e;
import coil3.request.f;
import coil3.t;
import coil3.z;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0001"}, d2 = {"Lcoil3/t;", "", "Lcoil3/request/f;", "request", "Lcoil3/request/d;", "d", "(Lcoil3/request/f;)Lcoil3/request/d;", "Lcoil3/request/l;", "e", "(Lcoil3/request/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shutdown", "()V", "Lcoil3/t$a;", "c", "()Lcoil3/t$a;", "Lcoil3/request/f$b;", "b", "()Lcoil3/request/f$b;", "defaults", "Lcoil3/h;", "getComponents", "()Lcoil3/h;", "components", "Lcoil3/memory/e;", "f", "()Lcoil3/memory/e;", "memoryCache", "Lcoil3/disk/a;", "a", "()Lcoil3/disk/a;", "diskCache", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface t {
    @qd.m
    coil3.disk.a a();

    @qd.l
    f.b b();

    @qd.l
    a c();

    @qd.l
    coil3.request.d d(@qd.l coil3.request.f fVar);

    @qd.m
    Object e(@qd.l coil3.request.f fVar, @qd.l Continuation<? super coil3.request.l> continuation);

    @qd.m
    coil3.memory.e f();

    @qd.l
    h getComponents();

    void shutdown();

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ)\u0010\u000f\u001a\u00020\u00002\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00002\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0019¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u000202¢\u0006\u0004\b5\u00104J\u0015\u00106\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u000202¢\u0006\u0004\b6\u00104J\u0015\u00107\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u000202¢\u0006\u0004\b7\u00104J\u0017\u0010:\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020\u00002\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\b=\u0010\u0010J\u0017\u0010>\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b>\u0010;J#\u0010?\u001a\u00020\u00002\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\b?\u0010\u0010J\u0017\u0010@\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b@\u0010;J#\u0010A\u001a\u00020\u00002\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0006\u0012\u0004\u0018\u0001080\n¢\u0006\u0004\bA\u0010\u0010J\u0015\u0010D\u001a\u00020\u00002\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u00002\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bF\u0010EJ\u0015\u0010G\u001a\u00020\u00002\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bG\u0010EJ\u0017\u0010J\u001a\u00020\u00002\b\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KJ\r\u0010M\u001a\u00020L¢\u0006\u0004\bM\u0010NR\u0018\u0010Q\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR \u0010Y\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR \u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010^\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010bR\u0017\u0010h\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g¨\u0006i"}, d2 = {"Lcoil3/t$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lcoil3/z$a;", "options", "(Lcoil3/z$a;)V", "Lkotlin/Function1;", "Lcoil3/h$a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "k", "(Lkotlin/jvm/functions/Function1;)Lcoil3/t$a;", "Lcoil3/h;", "components", "j", "(Lcoil3/h;)Lcoil3/t$a;", "Lcoil3/memory/e;", "memoryCache", "E", "(Lcoil3/memory/e;)Lcoil3/t$a;", "Lkotlin/Function0;", "initializer", "F", "(Lkotlin/jvm/functions/Function0;)Lcoil3/t$a;", "Lcoil3/disk/a;", "diskCache", "n", "(Lcoil3/disk/a;)Lcoil3/t$a;", "o", "Lokio/v;", "fileSystem", "A", "(Lokio/v;)Lcoil3/t$a;", "Lcoil3/j;", "listener", "t", "(Lcoil3/j;)Lcoil3/t$a;", "Lcoil3/j$c;", "factory", "v", "(Lcoil3/j$c;)Lcoil3/t$a;", "Lcoil3/size/c;", "precision", "L", "(Lcoil3/size/c;)Lcoil3/t$a;", "Lkotlin/coroutines/CoroutineContext;", "l", "(Lkotlin/coroutines/CoroutineContext;)Lcoil3/t$a;", "C", "z", "m", "Lcoil3/n;", "image", "I", "(Lcoil3/n;)Lcoil3/t$a;", "Lcoil3/request/f;", "J", "q", "r", "w", "x", "Lcoil3/request/c;", "policy", "G", "(Lcoil3/request/c;)Lcoil3/t$a;", "p", "H", "Lcoil3/util/w;", "logger", "D", "(Lcoil3/util/w;)Lcoil3/t$a;", "Lcoil3/t;", "g", "()Lcoil3/t;", "a", "Landroid/content/Context;", "application", "Lcoil3/request/f$b;", "b", "Lcoil3/request/f$b;", "defaults", "Lkotlin/Lazy;", "c", "Lkotlin/Lazy;", "memoryCacheLazy", "d", "diskCacheLazy", "e", "Lcoil3/j$c;", "eventListenerFactory", "f", "Lcoil3/h;", "componentRegistry", "Lcoil3/util/w;", "Lcoil3/l$a;", "h", "Lcoil3/l$a;", "B", "()Lcoil3/l$a;", "extras", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Context f69576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private f.b f69577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private Lazy<? extends coil3.memory.e> f69578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private Lazy<? extends coil3.disk.a> f69579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private j.c f69580e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private h f69581f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private coil3.util.w f69582g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final l.a f69583h;

        public a(@qd.l Context context) {
            this.f69576a = context.getApplicationContext();
            this.f69577b = f.b.f69473p;
            this.f69578c = null;
            this.f69579d = null;
            this.f69580e = null;
            this.f69581f = null;
            this.f69582g = null;
            this.f69583h = new l.a();
        }

        private static final n K(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        public static n b(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        public static n c(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        public static n d(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        public static j e(j jVar, coil3.request.f fVar) {
            return jVar;
        }

        public static coil3.disk.a f() {
            return coil3.disk.h.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final coil3.memory.e h(a aVar) {
            e.a aVar2 = new e.a();
            e.a.h(aVar2, aVar.f69576a, 0.0d, 2, null);
            return aVar2.c();
        }

        private static final coil3.disk.a i() {
            return coil3.disk.h.d();
        }

        private static final n s(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        private static final j u(j jVar, coil3.request.f fVar) {
            return jVar;
        }

        private static final n y(n nVar, coil3.request.f fVar) {
            return nVar;
        }

        @qd.l
        public final a A(@qd.l okio.v vVar) {
            this.f69577b = f.b.b(this.f69577b, vVar, null, null, null, null, null, null, null, null, null, null, null, 4094, null);
            return this;
        }

        @qd.l
        public final l.a B() {
            return this.f69583h;
        }

        @qd.l
        public final a C(@qd.l CoroutineContext coroutineContext) {
            this.f69577b = f.b.b(this.f69577b, null, coroutineContext, null, null, null, null, null, null, null, null, null, null, 4093, null);
            return this;
        }

        @qd.l
        public final a D(@qd.m coil3.util.w wVar) {
            this.f69582g = wVar;
            return this;
        }

        @qd.l
        public final a E(@qd.m coil3.memory.e eVar) {
            this.f69578c = new InitializedLazyImpl(eVar);
            return this;
        }

        @qd.l
        public final a F(@qd.l Function0<? extends coil3.memory.e> function0) {
            this.f69578c = LazyKt.c(function0);
            return this;
        }

        @qd.l
        public final a G(@qd.l coil3.request.c cVar) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, cVar, null, null, null, null, null, null, null, 4079, null);
            return this;
        }

        @qd.l
        public final a H(@qd.l coil3.request.c cVar) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, null, cVar, null, null, null, null, null, 4031, null);
            return this;
        }

        @qd.l
        public final a I(@qd.m n nVar) {
            J(new r(nVar));
            return this;
        }

        @qd.l
        public final a J(@qd.l Function1<? super coil3.request.f, ? extends n> function1) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, null, null, function1, null, null, null, null, 3967, null);
            return this;
        }

        @qd.l
        public final a L(@qd.l coil3.size.c cVar) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, null, null, null, null, null, cVar, null, 3071, null);
            return this;
        }

        @qd.l
        public final t g() {
            Context context = this.f69576a;
            f.b bVarB = f.b.b(this.f69577b, null, null, null, null, null, null, null, null, null, null, null, this.f69583h.a(), 2047, null);
            Lazy<? extends coil3.memory.e> lazyC = this.f69578c;
            if (lazyC == null) {
                lazyC = LazyKt.c(new Function0() { // from class: coil3.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t.a.h(this.f69396a);
                    }
                });
            }
            Lazy<? extends coil3.disk.a> lazyC2 = this.f69579d;
            if (lazyC2 == null) {
                lazyC2 = LazyKt.c(new q());
            }
            j.c cVar = this.f69580e;
            if (cVar == null) {
                cVar = j.c.f69232b;
            }
            h hVar = this.f69581f;
            if (hVar == null) {
                hVar = new h();
            }
            return new z(new z.a(context, bVarB, lazyC, lazyC2, cVar, hVar, this.f69582g));
        }

        @qd.l
        public final a j(@qd.l h hVar) {
            this.f69581f = hVar;
            return this;
        }

        public final a k(Function1<? super h.a, Unit> function1) {
            h.a aVar = new h.a();
            function1.invoke(aVar);
            this.f69581f = aVar.s();
            return this;
        }

        @qd.l
        public final a l(@qd.l CoroutineContext coroutineContext) {
            this.f69577b = f.b.b(this.f69577b, null, coroutineContext, coroutineContext, coroutineContext, null, null, null, null, null, null, null, null, 4081, null);
            return this;
        }

        @qd.l
        public final a m(@qd.l CoroutineContext coroutineContext) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, coroutineContext, null, null, null, null, null, null, null, null, 4087, null);
            return this;
        }

        @qd.l
        public final a n(@qd.m coil3.disk.a aVar) {
            this.f69579d = new InitializedLazyImpl(aVar);
            return this;
        }

        @qd.l
        public final a o(@qd.l Function0<? extends coil3.disk.a> function0) {
            this.f69579d = LazyKt.c(function0);
            return this;
        }

        @qd.l
        public final a p(@qd.l coil3.request.c cVar) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, cVar, null, null, null, null, null, null, 4063, null);
            return this;
        }

        @qd.l
        public final a q(@qd.m n nVar) {
            r(new r(nVar));
            return this;
        }

        @qd.l
        public final a r(@qd.l Function1<? super coil3.request.f, ? extends n> function1) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, null, null, null, function1, null, null, null, 3839, null);
            return this;
        }

        @qd.l
        public final a t(@qd.l final j jVar) {
            this.f69580e = new j.c() { // from class: coil3.s
                @Override // coil3.j.c
                public final j c(coil3.request.f fVar) {
                    return jVar;
                }
            };
            return this;
        }

        @qd.l
        public final a v(@qd.l j.c cVar) {
            this.f69580e = cVar;
            return this;
        }

        @qd.l
        public final a w(@qd.m n nVar) {
            x(new r(nVar));
            return this;
        }

        @qd.l
        public final a x(@qd.l Function1<? super coil3.request.f, ? extends n> function1) {
            this.f69577b = f.b.b(this.f69577b, null, null, null, null, null, null, null, null, null, function1, null, null, 3583, null);
            return this;
        }

        @qd.l
        public final a z(@qd.l CoroutineContext coroutineContext) {
            this.f69577b = f.b.b(this.f69577b, null, null, coroutineContext, null, null, null, null, null, null, null, null, null, 4091, null);
            return this;
        }

        public a(@qd.l z.a aVar) {
            this.f69576a = aVar.j();
            this.f69577b = aVar.l();
            this.f69578c = aVar.p();
            this.f69579d = aVar.m();
            this.f69580e = aVar.n();
            this.f69581f = aVar.k();
            this.f69582g = aVar.o();
            l lVarF = aVar.l().f();
            lVarF.getClass();
            this.f69583h = new l.a(lVarF);
        }
    }
}