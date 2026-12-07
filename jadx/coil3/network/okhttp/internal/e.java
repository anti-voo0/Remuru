package coil3.network.okhttp.internal;

import coil3.network.j;
import coil3.network.n;
import coil3.network.p;
import coil3.network.q;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.u;
import okio.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0082@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcoil3/network/o;", "Lokhttp3/d0;", "h", "(Lcoil3/network/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/network/p;", "Lokio/o;", "d", "(Lcoil3/network/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/f0;", "Lcoil3/network/q;", "g", "(Lokhttp3/f0;)Lcoil3/network/q;", "Lcoil3/network/n;", "Lokhttp3/u;", "e", "(Lcoil3/network/n;)Lokhttp3/u;", "f", "(Lokhttp3/u;)Lcoil3/network/n;", "coil-network-okhttp"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/network/okhttp/internal/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class e {

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", i = {0}, l = {39}, m = "readByteString", n = {"buffer"}, s = {"L$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f69380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f69381c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69380b = obj;
            this.f69381c |= Integer.MIN_VALUE;
            return e.d(null, this);
        }
    }

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.UtilsKt", f = "utils.kt", i = {0, 0}, l = {32}, m = "toRequest", n = {"$this$toRequest", "request"}, s = {"L$0", "L$1"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69385d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f69386e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69387f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69386e = obj;
            this.f69387f |= Integer.MIN_VALUE;
            return e.h(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(p pVar, Continuation<? super o> continuation) {
        a aVar;
        okio.l lVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f69381c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f69381c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f69380b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f69381c;
        if (i11 == 0) {
            ResultKt.n(obj);
            okio.l lVar2 = new okio.l();
            aVar.f69379a = lVar2;
            aVar.f69381c = 1;
            if (pVar.E(lVar2, aVar) == obj2) {
                return obj2;
            }
            lVar = lVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (okio.l) aVar.f69379a;
            ResultKt.n(obj);
        }
        return lVar.j2();
    }

    private static final u e(n nVar) {
        u.a aVar = new u.a();
        for (Map.Entry entry : nVar.b().entrySet()) {
            String str = (String) entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                aVar.h(str, (String) it.next());
            }
        }
        return aVar.i();
    }

    private static final n f(u uVar) {
        n.a aVar = new n.a();
        for (Pair<? extends String, ? extends String> pair : uVar) {
            aVar.a(pair.a(), pair.b());
        }
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q g(f0 f0Var) {
        okio.n nVarSource;
        int iY = f0Var.y();
        long jB0 = f0Var.b0();
        long jZ = f0Var.Z();
        n nVarF = f(f0Var.L());
        g0 g0VarT = f0Var.t();
        return new q(iY, jB0, jZ, nVarF, (g0VarT == null || (nVarSource = g0VarT.source()) == null) ? null : j.b(nVarSource), f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(coil3.network.o oVar, Continuation<? super d0> continuation) {
        b bVar;
        d0.a aVar;
        String str;
        d0.a aVar2;
        d0.a aVar3;
        coil3.network.o oVar2;
        String str2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f69387f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f69387f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f69386e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f69387f;
        e0 e0VarQ = null;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar = new d0.a();
            aVar.B(oVar.f());
            String strE = oVar.e();
            p pVarC = oVar.c();
            if (pVarC == null) {
                str = strE;
                aVar2 = aVar;
                String str3 = str;
                oVar2 = oVar;
                str2 = str3;
                aVar3 = aVar;
                aVar3.p(str2, e0VarQ);
                aVar2.o(e(oVar2.d()));
                return aVar2.b();
            }
            bVar.f69382a = oVar;
            bVar.f69383b = aVar;
            bVar.f69384c = aVar;
            bVar.f69385d = strE;
            bVar.f69387f = 1;
            Object objD = d(pVarC, bVar);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar3 = aVar;
            obj = objD;
            oVar2 = oVar;
            str2 = strE;
            aVar2 = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) bVar.f69385d;
            aVar3 = (d0.a) bVar.f69384c;
            aVar2 = (d0.a) bVar.f69383b;
            oVar2 = (coil3.network.o) bVar.f69382a;
            ResultKt.n(obj);
        }
        o oVar3 = (o) obj;
        if (oVar3 != null) {
            e0VarQ = e0.a.q(e0.f114707a, oVar3, null, 1, null);
            aVar3.p(str2, e0VarQ);
            aVar2.o(e(oVar2.d()));
            return aVar2.b();
        }
        coil3.network.o oVar4 = oVar2;
        str = str2;
        oVar = oVar4;
        aVar = aVar3;
        String str32 = str;
        oVar2 = oVar;
        str2 = str32;
        aVar3 = aVar;
        aVar3.p(str2, e0VarQ);
        aVar2.o(e(oVar2.d()));
        return aVar2.b();
    }
}