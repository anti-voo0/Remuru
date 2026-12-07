package coil3.intercept;

import coil3.intercept.c;
import coil3.j;
import coil3.request.f;
import coil3.request.n;
import coil3.size.i;
import coil3.size.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b*\u0010#R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcoil3/intercept/d;", "Lcoil3/intercept/c$a;", "Lcoil3/request/f;", "initialRequest", "", "Lcoil3/intercept/c;", "interceptors", "", "index", "request", "Lcoil3/size/i;", "size", "Lcoil3/size/k;", "sizeResolver", "Lcoil3/j;", "eventListener", "", "isPlaceholderCached", "<init>", "(Lcoil3/request/f;Ljava/util/List;ILcoil3/request/f;Lcoil3/size/i;Lcoil3/size/k;Lcoil3/j;Z)V", "interceptor", "", "d", "(Lcoil3/request/f;Lcoil3/intercept/c;)V", "e", "(ILcoil3/request/f;Lcoil3/size/i;)Lcoil3/intercept/d;", "c", "(Lcoil3/request/f;)Lcoil3/intercept/c$a;", "b", "(Lcoil3/size/i;)Lcoil3/intercept/c$a;", "Lcoil3/request/l;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/request/f;", "i", "()Lcoil3/request/f;", "Ljava/util/List;", "j", "()Ljava/util/List;", "I", "h", "()I", "getRequest", "Lcoil3/size/i;", "m", "()Lcoil3/size/i;", "f", "Lcoil3/size/k;", "k", "()Lcoil3/size/k;", "g", "Lcoil3/j;", "()Lcoil3/j;", "Z", "l", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final f f69216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final List<c> f69217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final f f69219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final i f69220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final k f69221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final j f69222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f69223h;

    /* JADX INFO: compiled from: RealInterceptorChain.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", i = {0, 0}, l = {33}, m = "proceed", n = {"this", "interceptor"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69226c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f69228e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69226c = obj;
            this.f69228e |= Integer.MIN_VALUE;
            return d.this.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@l f fVar, @l List<? extends c> list, int i10, @l f fVar2, @l i iVar, @l k kVar, @l j jVar, boolean z10) {
        this.f69216a = fVar;
        this.f69217b = list;
        this.f69218c = i10;
        this.f69219d = fVar2;
        this.f69220e = iVar;
        this.f69221f = kVar;
        this.f69222g = jVar;
        this.f69223h = z10;
    }

    private final void d(f fVar, c cVar) {
        if (fVar.c() != this.f69216a.c()) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's context.").toString());
        }
        if (fVar.d() == n.f69518a) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot set the request's data to null.").toString());
        }
        if (fVar.B() != this.f69216a.B()) {
            throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's target.").toString());
        }
        if (fVar.A() == this.f69216a.A()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + cVar + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final d e(int i10, f fVar, i iVar) {
        return new d(this.f69216a, this.f69217b, i10, fVar, iVar, this.f69221f, this.f69222g, this.f69223h);
    }

    static d f(d dVar, int i10, f fVar, i iVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dVar.f69218c;
        }
        if ((i11 & 2) != 0) {
            fVar = dVar.f69219d;
        }
        if ((i11 & 4) != 0) {
            iVar = dVar.f69220e;
        }
        return dVar.e(i10, fVar, iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.intercept.c.a
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@l Continuation<? super coil3.request.l> continuation) {
        a aVar;
        c cVar;
        d dVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f69228e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f69228e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f69226c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f69228e;
        if (i11 == 0) {
            ResultKt.n(obj);
            c cVar2 = this.f69217b.get(this.f69218c);
            d dVarF = f(this, this.f69218c + 1, null, null, 6, null);
            aVar.f69224a = this;
            aVar.f69225b = cVar2;
            aVar.f69228e = 1;
            Object objA = cVar2.a(dVarF, aVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = cVar2;
            obj = objA;
            dVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) aVar.f69225b;
            dVar = (d) aVar.f69224a;
            ResultKt.n(obj);
        }
        coil3.request.l lVar = (coil3.request.l) obj;
        dVar.d(lVar.getRequest(), cVar);
        return lVar;
    }

    @Override // coil3.intercept.c.a
    @l
    public c.a b(@l i iVar) {
        return f(this, 0, null, iVar, 3, null);
    }

    @Override // coil3.intercept.c.a
    @l
    public c.a c(@l f fVar) {
        int i10 = this.f69218c;
        if (i10 > 0) {
            d(fVar, this.f69217b.get(i10 - 1));
        }
        return f(this, 0, fVar, null, 5, null);
    }

    @l
    public final j g() {
        return this.f69222g;
    }

    @Override // coil3.intercept.c.a
    @l
    public f getRequest() {
        return this.f69219d;
    }

    public final int h() {
        return this.f69218c;
    }

    @l
    public final f i() {
        return this.f69216a;
    }

    @l
    public final List<c> j() {
        return this.f69217b;
    }

    @l
    public final k k() {
        return this.f69221f;
    }

    public final boolean l() {
        return this.f69223h;
    }

    @Override // coil3.intercept.c.a
    @l
    public i m() {
        return this.f69220e;
    }
}