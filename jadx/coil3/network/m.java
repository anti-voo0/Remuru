package coil3.network;

import android.content.Context;
import androidx.compose.foundation.gestures.i3;
import coil3.decode.u;
import coil3.disk.a;
import coil3.fetch.j;
import coil3.l0;
import coil3.network.c;
import coil3.network.n;
import coil3.util.z;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.m0;
import okio.s0;
import okio.v;
import okio.v0;
import okio.w0;
import org.objectweb.asm.d0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: NetworkFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00012BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJB\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\"\u0010#\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0082@¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u0004\u0018\u00010\u0015*\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\u00020(*\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\u0014\u0010,\u001a\u00020(*\u00020+H\u0082@¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020(*\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b2\u00103J#\u00105\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcoil3/network/m;", "Lcoil3/fetch/j;", "", "url", "Lcoil3/request/p;", "options", "Lkotlin/Lazy;", "Lcoil3/network/i;", "networkClient", "Lcoil3/disk/a;", "diskCache", "Lcoil3/network/c;", "cacheStrategy", "Lcoil3/network/ConnectivityChecker;", "connectivityChecker", "<init>", "(Ljava/lang/String;Lcoil3/request/p;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/network/ConnectivityChecker;)V", "Lcoil3/disk/a$c;", "n", "()Lcoil3/disk/a$c;", "snapshot", "Lcoil3/network/q;", "cacheResponse", "Lcoil3/network/o;", "networkRequest", "networkResponse", "s", "(Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "()Lcoil3/network/o;", "T", "request", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "block", "i", "(Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "(Lcoil3/disk/a$c;)Lcoil3/network/q;", "Lcoil3/decode/u;", "o", "(Lcoil3/disk/a$c;)Lcoil3/decode/u;", "Lcoil3/network/r;", "q", "(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/l;", "p", "(Lokio/l;)Lcoil3/decode/u;", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contentType", "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "Lcoil3/request/p;", "c", "Lkotlin/Lazy;", "d", "e", "f", "Lcoil3/network/ConnectivityChecker;", "j", "()Ljava/lang/String;", "diskCacheKey", "Lokio/v;", "k", "()Lokio/v;", "fileSystem", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n80#2:292\n165#2:293\n81#2:294\n82#2:299\n67#2:330\n68#2:335\n52#3,4:295\n60#3,10:300\n56#3,18:310\n66#3:329\n52#3,4:331\n60#3,10:336\n56#3,3:346\n71#3,3:349\n1#4:328\n*S KotlinDebug\n*F\n+ 1 NetworkFetcher.kt\ncoil3/network/NetworkFetcher\n*L\n150#1:292\n150#1:293\n150#1:294\n150#1:299\n224#1:330\n224#1:335\n150#1:295,4\n150#1:300,10\n150#1:310,18\n224#1:329\n224#1:331,4\n224#1:336,10\n224#1:346,3\n224#1:349,3\n*E\n"})
public final class m implements coil3.fetch.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f69317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final coil3.request.p f69318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy<i> f69319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy<coil3.disk.a> f69320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Lazy<coil3.network.c> f69321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ConnectivityChecker f69322f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"T", "Lcoil3/network/q;", "response", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", f = "NetworkFetcher.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    static final class b<T> extends SuspendLambda implements Function2<q, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f69328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<q, Continuation<? super T>, Object> f69329c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super q, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f69329c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f69329c, continuation);
            bVar.f69328b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69327a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            q qVar = (q) this.f69328b;
            int iD = qVar.d();
            if ((200 > iD || iD >= 300) && qVar.d() != 304) {
                throw new HttpException(qVar);
            }
            Function2<q, Continuation<? super T>, Object> function2 = this.f69329c;
            this.f69327a = 1;
            Object objInvoke = function2.invoke(qVar, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q qVar, Continuation<? super T> continuation) {
            return ((b) create(qVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0, 0, 1, 1, 2}, l = {61, d0.f117366v, 102}, m = "fetch", n = {"this", "snapshot", "cacheResponse", "this", "snapshot", "snapshot"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f69333d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69335f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69333d = obj;
            this.f69335f |= Integer.MIN_VALUE;
            return m.this.a(this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/network/q;", "response", "Lcoil3/fetch/o;", "<anonymous>", "(Lcoil3/network/q;)Lcoil3/fetch/o;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$2", f = "NetworkFetcher.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"response"}, s = {"L$0"})
    static final class d extends SuspendLambda implements Function2<q, Continuation<? super coil3.fetch.o>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f69337b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = m.this.new d(continuation);
            dVar.f69337b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            q qVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69336a;
            if (i10 == 0) {
                ResultKt.n(obj);
                q qVar2 = (q) this.f69337b;
                m mVar = m.this;
                r rVarF = coil3.network.internal.e.f(qVar2);
                this.f69337b = qVar2;
                this.f69336a = 1;
                Object objQ = mVar.q(rVarF, this);
                if (objQ == coroutineSingletons) {
                    return coroutineSingletons;
                }
                qVar = qVar2;
                obj = objQ;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar = (q) this.f69337b;
                ResultKt.n(obj);
            }
            m mVar2 = m.this;
            return new coil3.fetch.o((u) obj, mVar2.l(mVar2.f69317a, qVar.f().c("Content-Type")), coil3.decode.h.NETWORK);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q qVar, Continuation<? super coil3.fetch.o> continuation) {
            return ((d) create(qVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/network/q;", "response", "Lcoil3/fetch/o;", "<anonymous>", "(Lcoil3/network/q;)Lcoil3/fetch/o;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", f = "NetworkFetcher.kt", i = {0, 1}, l = {76, w.f117764z1}, m = "invokeSuspend", n = {"response", "response"}, s = {"L$0", "L$0"})
    static final class e extends SuspendLambda implements Function2<q, Continuation<? super coil3.fetch.o>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f69340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<a.c> f69342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ m f69343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<q> f69344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ o f69345g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<a.c> objectRef, m mVar, Ref.ObjectRef<q> objectRef2, o oVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f69342d = objectRef;
            this.f69343e = mVar;
            this.f69344f = objectRef2;
            this.f69345g = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f69342d, this.f69343e, this.f69344f, this.f69345g, continuation);
            eVar.f69341c = obj;
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00df A[RETURN] */
        /* JADX WARN: Type inference failed for: r13v12, types: [T, coil3.network.q] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.ObjectRef<a.c> objectRef;
            e eVar;
            q qVar;
            T t10;
            q qVar2;
            n nVarF;
            Object obj2;
            okio.l lVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69340b;
            String strC = null;
            if (i10 == 0) {
                ResultKt.n(obj);
                q qVar3 = (q) this.f69341c;
                objectRef = this.f69342d;
                m mVar = this.f69343e;
                a.c cVar = objectRef.f108336a;
                q qVar4 = this.f69344f.f108336a;
                o oVar = this.f69345g;
                this.f69341c = qVar3;
                this.f69339a = objectRef;
                this.f69340b = 1;
                eVar = this;
                Object objS = mVar.s(cVar, qVar4, oVar, qVar3, eVar);
                if (objS != coroutineSingletons) {
                    qVar = qVar3;
                    t10 = objS;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar2 = (q) this.f69341c;
                ResultKt.n(obj);
                eVar = this;
                obj2 = obj;
                lVar = (okio.l) obj2;
                if (lVar.size() > 0) {
                    return null;
                }
                u uVarP = eVar.f69343e.p(lVar);
                m mVar2 = eVar.f69343e;
                return new coil3.fetch.o(uVarP, mVar2.l(mVar2.f69317a, qVar2.f().c("Content-Type")), coil3.decode.h.NETWORK);
            }
            objectRef = (Ref.ObjectRef) this.f69339a;
            qVar = (q) this.f69341c;
            ResultKt.n(obj);
            eVar = this;
            t10 = obj;
            objectRef.f108336a = t10;
            a.c cVar2 = eVar.f69342d.f108336a;
            if (cVar2 == null) {
                r rVarF = coil3.network.internal.e.f(qVar);
                eVar.f69341c = qVar;
                eVar.f69339a = null;
                eVar.f69340b = 2;
                Object objE = coil3.network.internal.e.e(rVarF, this);
                if (objE != coroutineSingletons) {
                    qVar2 = qVar;
                    obj2 = objE;
                    lVar = (okio.l) obj2;
                    if (lVar.size() > 0) {
                    }
                }
                return coroutineSingletons;
            }
            Ref.ObjectRef<q> objectRef2 = eVar.f69344f;
            m mVar3 = eVar.f69343e;
            Intrinsics.m(cVar2);
            objectRef2.f108336a = mVar3.r(cVar2);
            m mVar4 = eVar.f69343e;
            a.c cVar3 = eVar.f69342d.f108336a;
            Intrinsics.m(cVar3);
            u uVarO = mVar4.o(cVar3);
            m mVar5 = eVar.f69343e;
            String str = mVar5.f69317a;
            q qVar5 = eVar.f69344f.f108336a;
            if (qVar5 != null && (nVarF = qVar5.f()) != null) {
                strC = nVarF.c("Content-Type");
            }
            return new coil3.fetch.o(uVarO, mVar5.l(str, strC), coil3.decode.h.NETWORK);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q qVar, Continuation<? super coil3.fetch.o> continuation) {
            return ((e) create(qVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0}, l = {244}, m = "toImageSource", n = {"this", "buffer"}, s = {"L$0", "L$1"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69348c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f69350e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69348c = obj;
            this.f69350e |= Integer.MIN_VALUE;
            return m.this.q(null, this);
        }
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.NetworkFetcher", f = "NetworkFetcher.kt", i = {0, 0, 0, 1, 1, 1}, l = {138, 153}, m = "writeToDiskCache", n = {"this", "snapshot", "networkResponse", "networkResponse", "modifiedNetworkResponse", "editor"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f69354d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69356f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69354d = obj;
            this.f69356f |= Integer.MIN_VALUE;
            return m.this.s(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@qd.l String str, @qd.l coil3.request.p pVar, @qd.l Lazy<? extends i> lazy, @qd.l Lazy<? extends coil3.disk.a> lazy2, @qd.l Lazy<? extends coil3.network.c> lazy3, @qd.l ConnectivityChecker connectivityChecker) {
        this.f69317a = str;
        this.f69318b = pVar;
        this.f69319c = lazy;
        this.f69320d = lazy2;
        this.f69321e = lazy3;
        this.f69322f = connectivityChecker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object i(o oVar, Function2<? super q, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        if (this.f69318b.i().c()) {
            coil3.network.internal.f.a();
        }
        return this.f69319c.getValue().a(oVar, new b(function2, null), continuation);
    }

    private final String j() {
        String strD = this.f69318b.d();
        return strD == null ? this.f69317a : strD;
    }

    private final v k() {
        v vVarX;
        coil3.disk.a value = this.f69320d.getValue();
        return (value == null || (vVarX = value.X()) == null) ? this.f69318b.g() : vVarX;
    }

    private final o m() {
        n nVarF = h.f(this.f69318b);
        nVarF.getClass();
        n.a aVar = new n.a(nVarF);
        boolean zC = this.f69318b.e().c();
        boolean z10 = this.f69318b.i().c() && this.f69322f.a();
        if (!z10 && zC) {
            aVar.c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z10 || zC) {
            if (!z10 && !zC) {
                aVar.c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.f69318b.e().d()) {
            aVar.c("Cache-Control", "no-cache");
        } else {
            aVar.c("Cache-Control", "no-cache, no-store");
        }
        return new o(this.f69317a, h.i(this.f69318b), aVar.b(), h.c(this.f69318b));
    }

    private final a.c n() {
        coil3.disk.a value;
        if (!this.f69318b.e().c() || (value = this.f69320d.getValue()) == null) {
            return null;
        }
        return value.d(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u o(a.c cVar) {
        return coil3.decode.v.d(cVar.getData(), k(), j(), cVar, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u p(okio.l lVar) {
        return coil3.decode.v.c(lVar, k(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(r rVar, Continuation<? super u> continuation) {
        f fVar;
        m mVar;
        okio.l lVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f69350e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f69350e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f69348c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f69350e;
        if (i11 == 0) {
            ResultKt.n(obj);
            okio.l lVar2 = new okio.l();
            fVar.f69346a = this;
            fVar.f69347b = lVar2;
            fVar.f69350e = 1;
            if (rVar.E(lVar2, fVar) == obj2) {
                return obj2;
            }
            mVar = this;
            lVar = lVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (okio.l) fVar.f69347b;
            mVar = (m) fVar.f69346a;
            ResultKt.n(obj);
        }
        return mVar.p(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q r(a.c cVar) throws Throwable {
        Throwable th;
        q qVarA;
        try {
            okio.n nVarE = m0.e(k().M(cVar.getMetadata()));
            try {
                qVarA = coil3.network.b.f69289a.a(nVarE);
                try {
                    ((w0) nVarE).close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    ((w0) nVarE).close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                }
                th = th3;
                qVarA = null;
            }
            if (th == null) {
                return qVarA;
            }
            throw th;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ff, code lost:
    
        if (r0.e4(r14, r3, r7) == r1) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(a.c cVar, q qVar, o oVar, q qVar2, Continuation<? super a.c> continuation) throws Exception {
        g gVar;
        m mVar;
        q qVar3;
        a.b bVarC;
        q qVar4;
        q qVar5;
        r rVarC;
        r rVarC2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f69356f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f69356f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        g gVar2 = gVar;
        Object objA = gVar2.f69354d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar2.f69356f;
        Throwable th = null;
        if (i11 == 0) {
            ResultKt.n(objA);
            if (!this.f69318b.e().d()) {
                if (cVar != null) {
                    coil3.network.internal.e.c(cVar);
                    return null;
                }
                return null;
            }
            coil3.network.c value = this.f69321e.getValue();
            coil3.request.p pVar = this.f69318b;
            gVar2.f69351a = this;
            gVar2.f69352b = cVar;
            gVar2.f69353c = qVar2;
            gVar2.f69356f = 1;
            objA = value.a(qVar, oVar, qVar2, pVar, gVar2);
            if (objA != coroutineSingletons) {
                mVar = this;
                qVar3 = qVar2;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVarC = (a.b) gVar2.f69353c;
            qVar5 = (q) gVar2.f69352b;
            qVar4 = (q) gVar2.f69351a;
            try {
                ResultKt.n(objA);
                return bVarC.a();
            } catch (Exception e10) {
                e = e10;
                coil3.network.internal.e.a(bVarC);
                rVarC = qVar4.c();
                if (rVarC != null) {
                    coil3.network.internal.e.c(rVarC);
                }
                rVarC2 = qVar5.c();
                if (rVarC2 != null) {
                    coil3.network.internal.e.c(rVarC2);
                }
                throw e;
            }
        }
        q qVar6 = (q) gVar2.f69353c;
        a.c cVar2 = (a.c) gVar2.f69352b;
        mVar = (m) gVar2.f69351a;
        ResultKt.n(objA);
        qVar3 = qVar6;
        cVar = cVar2;
        q qVarA = ((c.C0695c) objA).a();
        if (qVarA != null) {
            if (cVar != null) {
                bVarC = cVar.l4();
            } else {
                coil3.disk.a value2 = mVar.f69320d.getValue();
                bVarC = value2 != null ? value2.c(mVar.j()) : null;
            }
            if (bVarC != null) {
                try {
                    okio.m mVarD = m0.d(mVar.k().K(bVarC.getMetadata(), false));
                    try {
                        coil3.network.b.f69289a.b(qVarA, mVarD);
                        Unit unit = Unit.f107790a;
                        try {
                            ((v0) mVarD).close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            ((v0) mVarD).close();
                        } catch (Throwable th4) {
                            ExceptionsKt.a(th, th4);
                        }
                    }
                    if (th != null) {
                        throw th;
                    }
                    r rVarC3 = qVarA.c();
                    if (rVarC3 != null) {
                        v vVarK = mVar.k();
                        s0 data = bVarC.getData();
                        gVar2.f69351a = qVar3;
                        gVar2.f69352b = qVarA;
                        gVar2.f69353c = bVarC;
                        gVar2.f69356f = 2;
                    }
                    qVar4 = qVar3;
                    qVar5 = qVarA;
                    return bVarC.a();
                } catch (Exception e11) {
                    e = e11;
                    qVar4 = qVar3;
                    qVar5 = qVarA;
                    coil3.network.internal.e.a(bVarC);
                    rVarC = qVar4.c();
                    if (rVarC != null) {
                    }
                    rVarC2 = qVar5.c();
                    if (rVarC2 != null) {
                    }
                    throw e;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014a A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:21:0x0048, B:67:0x0146, B:69:0x014a), top: B:79:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, coil3.disk.a$c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, coil3.network.q] */
    @Override // coil3.fetch.j
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@qd.l Continuation<? super coil3.fetch.i> continuation) throws Exception {
        c cVar;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        m mVar;
        Ref.ObjectRef objectRef3;
        c.b bVar;
        Ref.ObjectRef objectRef4;
        m mVar2;
        Exception exc;
        o oVarA;
        Ref.ObjectRef objectRef5;
        m mVar3;
        coil3.fetch.o oVar;
        a.c cVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f69335f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f69335f = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objI = cVar.f69333d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f69335f;
        if (i11 == 0) {
            Ref.ObjectRef objectRefA = i3.a(objI);
            objectRefA.f108336a = n();
            try {
                objectRef2 = new Ref.ObjectRef();
                if (objectRefA.f108336a != 0) {
                    Long lH = k().D(((a.c) objectRefA.f108336a).getMetadata()).h();
                    if (lH != null && lH.longValue() == 0) {
                        return new coil3.fetch.o(o((a.c) objectRefA.f108336a), l(this.f69317a, null), coil3.decode.h.DISK);
                    }
                    ?? R = r((a.c) objectRefA.f108336a);
                    objectRef2.f108336a = R;
                    if (R != 0) {
                        coil3.network.c value = this.f69321e.getValue();
                        q qVar = (q) objectRef2.f108336a;
                        o oVarM = m();
                        coil3.request.p pVar = this.f69318b;
                        cVar.f69330a = this;
                        cVar.f69331b = objectRefA;
                        cVar.f69332c = objectRef2;
                        cVar.f69335f = 1;
                        Object objB = value.b(qVar, oVarM, pVar, cVar);
                        if (objB != coroutineSingletons) {
                            objectRef4 = objectRefA;
                            objI = objB;
                            mVar2 = this;
                        }
                        return coroutineSingletons;
                    }
                }
                mVar = this;
                objectRef3 = objectRefA;
                bVar = null;
                Ref.ObjectRef objectRef6 = objectRef2;
                if (bVar != null) {
                    try {
                        oVarA = bVar.a();
                        if (oVarA == null) {
                        }
                        o oVar2 = oVarA;
                        e eVar = new e(objectRef3, mVar, objectRef6, oVar2, null);
                        cVar.f69330a = mVar;
                        cVar.f69331b = objectRef3;
                        cVar.f69332c = null;
                        cVar.f69335f = 2;
                        objI = mVar.i(oVar2, eVar, cVar);
                        if (objI != coroutineSingletons) {
                            objectRef5 = objectRef3;
                            mVar3 = mVar;
                            oVar = (coil3.fetch.o) objI;
                            if (oVar == null) {
                            }
                        }
                        return coroutineSingletons;
                    } catch (Exception e10) {
                        exc = e10;
                        objectRef = objectRef3;
                        cVar2 = (a.c) objectRef.f108336a;
                        if (cVar2 == null) {
                        }
                    }
                }
                oVarA = mVar.m();
                o oVar22 = oVarA;
                e eVar2 = new e(objectRef3, mVar, objectRef6, oVar22, null);
                cVar.f69330a = mVar;
                cVar.f69331b = objectRef3;
                cVar.f69332c = null;
                cVar.f69335f = 2;
                objI = mVar.i(oVar22, eVar2, cVar);
                if (objI != coroutineSingletons) {
                }
                return coroutineSingletons;
            } catch (Exception e11) {
                e = e11;
                objectRef = objectRefA;
                exc = e;
                cVar2 = (a.c) objectRef.f108336a;
                if (cVar2 == null) {
                }
            }
        } else if (i11 == 1) {
            objectRef2 = (Ref.ObjectRef) cVar.f69332c;
            objectRef4 = (Ref.ObjectRef) cVar.f69331b;
            mVar2 = (m) cVar.f69330a;
            try {
                ResultKt.n(objI);
            } catch (Exception e12) {
                exc = e12;
                objectRef = objectRef4;
                cVar2 = (a.c) objectRef.f108336a;
                if (cVar2 == null) {
                }
            }
        } else {
            if (i11 == 2) {
                objectRef5 = (Ref.ObjectRef) cVar.f69331b;
                mVar3 = (m) cVar.f69330a;
                try {
                    ResultKt.n(objI);
                    oVar = (coil3.fetch.o) objI;
                    if (oVar == null) {
                        return oVar;
                    }
                    o oVarM2 = mVar3.m();
                    d dVar = mVar3.new d(null);
                    cVar.f69330a = objectRef5;
                    cVar.f69331b = null;
                    cVar.f69335f = 3;
                    objI = mVar3.i(oVarM2, dVar, cVar);
                    if (objI != coroutineSingletons) {
                        objectRef = objectRef5;
                        return (coil3.fetch.o) objI;
                    }
                    return coroutineSingletons;
                } catch (Exception e13) {
                    exc = e13;
                    objectRef = objectRef5;
                    cVar2 = (a.c) objectRef.f108336a;
                    if (cVar2 == null) {
                        throw exc;
                    }
                    coil3.network.internal.e.c(cVar2);
                    throw exc;
                }
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) cVar.f69330a;
            try {
                ResultKt.n(objI);
                return (coil3.fetch.o) objI;
            } catch (Exception e14) {
                e = e14;
                exc = e;
                cVar2 = (a.c) objectRef.f108336a;
                if (cVar2 == null) {
                }
            }
        }
        bVar = (c.b) objI;
        if (bVar.b() != null) {
            return new coil3.fetch.o(mVar2.o((a.c) objectRef4.f108336a), mVar2.l(mVar2.f69317a, bVar.b().f().c("Content-Type")), coil3.decode.h.DISK);
        }
        objectRef3 = objectRef4;
        mVar = mVar2;
        Ref.ObjectRef objectRef62 = objectRef2;
        if (bVar != null) {
        }
        oVarA = mVar.m();
        o oVar222 = oVarA;
        e eVar22 = new e(objectRef3, mVar, objectRef62, oVar222, null);
        cVar.f69330a = mVar;
        cVar.f69331b = objectRef3;
        cVar.f69332c = null;
        cVar.f69335f = 2;
        objI = mVar.i(oVar222, eVar22, cVar);
        if (objI != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    @qd.m
    @j4.c
    public final String l(@qd.l String str, @qd.m String str2) {
        String strB;
        if ((str2 == null || StringsKt.J2(str2, "text/plain", false, 2, null)) && (strB = z.f69671a.b(str)) != null) {
            return strB;
        }
        if (str2 != null) {
            return StringsKt.T5(str2, ';', null, 2, null);
        }
        return null;
    }

    /* JADX INFO: compiled from: NetworkFetcher.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR$\u0010#\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcoil3/network/m$a;", "Lcoil3/fetch/j$a;", "Lcoil3/l0;", "Lkotlin/Function0;", "Lcoil3/network/i;", "networkClient", "Lcoil3/network/c;", "cacheStrategy", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "Lcoil3/network/ConnectivityChecker;", "connectivityChecker", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "data", "", "g", "(Lcoil3/l0;)Z", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "e", "(Lcoil3/l0;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "Lkotlin/Lazy;", "a", "Lkotlin/Lazy;", "networkClientLazy", "b", "cacheStrategyLazy", "Lcoil3/network/internal/b;", "c", "Lcoil3/network/internal/b;", "connectivityCheckerLazy", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Lazy<i> f69323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Lazy<coil3.network.c> f69324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final coil3.network.internal.b<Context, ConnectivityChecker> f69325c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: coil3.network.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NetworkFetcher.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class C0696a extends FunctionReferenceImpl implements Function1<Context, ConnectivityChecker> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0696a f69326a = new C0696a();

            C0696a() {
                super(1, coil3.network.g.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            public final ConnectivityChecker i(Context context) {
                return coil3.network.g.a(context);
            }

            @Override // kotlin.jvm.functions.Function1
            public ConnectivityChecker invoke(Context context) {
                return coil3.network.g.a(context);
            }
        }

        public a(@qd.l Function0<? extends i> function0, @qd.l Function0<? extends coil3.network.c> function02, @qd.l Function1<? super Context, ? extends ConnectivityChecker> function1) {
            this.f69323a = LazyKt.c(function0);
            this.f69324b = LazyKt.c(function02);
            this.f69325c = new coil3.network.internal.b<>(function1);
        }

        public static coil3.network.c b() {
            return coil3.network.c.f69291b;
        }

        public static coil3.disk.a c(coil3.t tVar) {
            return tVar.a();
        }

        private static final coil3.network.c d() {
            return coil3.network.c.f69291b;
        }

        private static final coil3.disk.a f(coil3.t tVar) {
            return tVar.a();
        }

        private final boolean g(l0 l0Var) {
            return Intrinsics.g(l0Var.e(), "http") || Intrinsics.g(l0Var.e(), "https");
        }

        @Override // coil3.fetch.j.a
        @qd.m
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public coil3.fetch.j a(@qd.l l0 l0Var, @qd.l coil3.request.p pVar, @qd.l final coil3.t tVar) {
            if (g(l0Var)) {
                return new m(l0Var.toString(), pVar, this.f69323a, LazyKt.c(new Function0() { // from class: coil3.network.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return tVar.a();
                    }
                }), this.f69324b, (ConnectivityChecker) this.f69325c.a(pVar.c()));
            }
            return null;
        }

        public /* synthetic */ a(Function0 function0, Function0 function02, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i10 & 2) != 0 ? new l() : function02, (i10 & 4) != 0 ? C0696a.f69326a : function1);
        }
    }
}