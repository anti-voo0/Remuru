package coil3.network.okhttp.internal;

import coil3.network.i;
import coil3.network.o;
import coil3.network.q;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JQ\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u000721\u0010\u0010\u001a-\b\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001f"}, d2 = {"Lcoil3/network/okhttp/internal/a;", "Lcoil3/network/i;", "Lokhttp3/e$a;", "callFactory", "c", "(Lokhttp3/e$a;)Lokhttp3/e$a;", "T", "Lcoil3/network/o;", "request", "Lkotlin/Function2;", "Lcoil3/network/q;", "Lkotlin/ParameterName;", "name", "response", "Lkotlin/coroutines/Continuation;", "", "block", "f", "(Lokhttp3/e$a;Lcoil3/network/o;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lokhttp3/e$a;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final e.a f69372a;

    /* JADX INFO: renamed from: coil3.network.okhttp.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.network.okhttp.internal.CallFactoryNetworkClient", f = "utils.kt", i = {0, 1}, l = {24, 24, 25}, m = "executeRequest-impl", n = {"block", "block"}, s = {"L$0", "L$0"})
    static final class C0697a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f69375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f69376d;

        C0697a(Continuation<? super C0697a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69375c = obj;
            this.f69376d |= Integer.MIN_VALUE;
            return a.f(null, null, null, this);
        }
    }

    private /* synthetic */ a(e.a aVar) {
        this.f69372a = aVar;
    }

    public static final /* synthetic */ a b(e.a aVar) {
        return new a(aVar);
    }

    @l
    public static e.a c(@l e.a aVar) {
        return aVar;
    }

    public static boolean d(e.a aVar, Object obj) {
        return (obj instanceof a) && Intrinsics.g(aVar, ((a) obj).f69372a);
    }

    public static final boolean e(e.a aVar, e.a aVar2) {
        return Intrinsics.g(aVar, aVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> Object f(e.a aVar, @l o oVar, @l Function2<? super q, ? super Continuation<? super T>, ? extends Object> function2, @l Continuation<? super T> continuation) {
        C0697a c0697a;
        Function2<? super q, ? super Continuation<? super T>, ? extends Object> function22;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (continuation instanceof C0697a) {
            c0697a = (C0697a) continuation;
            int i10 = c0697a.f69376d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0697a.f69376d = i10 - Integer.MIN_VALUE;
            } else {
                c0697a = new C0697a(continuation);
            }
        }
        Object objH = c0697a.f69375c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0697a.f69376d;
        if (i11 == 0) {
            ResultKt.n(objH);
            c0697a.f69373a = function2;
            c0697a.f69374b = aVar;
            c0697a.f69376d = 1;
            objH = e.h(oVar, c0697a);
            if (objH != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable2 = (Closeable) c0697a.f69373a;
                try {
                    ResultKt.n(objH);
                    CloseableKt.a(closeable2, null);
                    return objH;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.a(closeable2, th);
                        throw th3;
                    }
                }
            }
            function22 = (Function2) c0697a.f69373a;
            ResultKt.n(objH);
            closeable = (Closeable) objH;
            try {
                q qVarG = e.g((f0) closeable);
                c0697a.f69373a = closeable;
                c0697a.f69376d = 3;
                objH = function22.invoke(qVarG, c0697a);
                if (objH != coroutineSingletons) {
                    closeable2 = closeable;
                    CloseableKt.a(closeable2, null);
                    return objH;
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        aVar = (e.a) c0697a.f69374b;
        function2 = (Function2) c0697a.f69373a;
        ResultKt.n(objH);
        okhttp3.e eVarA = aVar.a((d0) objH);
        c0697a.f69373a = function2;
        c0697a.f69374b = null;
        c0697a.f69376d = 2;
        objH = b.a(eVarA, c0697a);
        if (objH != coroutineSingletons) {
            function22 = function2;
            closeable = (Closeable) objH;
            q qVarG2 = e.g((f0) closeable);
            c0697a.f69373a = closeable;
            c0697a.f69376d = 3;
            objH = function22.invoke(qVarG2, c0697a);
            if (objH != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    public static int g(e.a aVar) {
        return aVar.hashCode();
    }

    public static String h(e.a aVar) {
        return "CallFactoryNetworkClient(callFactory=" + aVar + ')';
    }

    @Override // coil3.network.i
    @m
    public <T> Object a(@l o oVar, @l Function2<? super q, ? super Continuation<? super T>, ? extends Object> function2, @l Continuation<? super T> continuation) {
        return f(this.f69372a, oVar, function2, continuation);
    }

    public boolean equals(Object obj) {
        return d(this.f69372a, obj);
    }

    public int hashCode() {
        return this.f69372a.hashCode();
    }

    public final /* synthetic */ e.a i() {
        return this.f69372a;
    }

    public String toString() {
        return h(this.f69372a);
    }
}