package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.j1;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a-\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00060\u000bj\u0002`\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"T", "Lretrofit2/t;", "d", "(Lretrofit2/t;)Ljava/lang/Object;", "", "Lretrofit2/b;", "a", "(Lretrofit2/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lretrofit2/s;", "c", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "e", "(Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "KotlinExtensions")
public final class l {

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "", "it", "", "d", "(Ljava/lang/Throwable;)V", "retrofit2/KotlinExtensions$await$2$1"}, k = 3, mv = {1, 4, 0})
    static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ retrofit2.b f118345b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(retrofit2.b bVar) {
            super(1);
            this.f118345b = bVar;
        }

        public final void d(@qd.m Throwable th) {
            this.f118345b.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "", "it", "", "d", "(Ljava/lang/Throwable;)V", "retrofit2/KotlinExtensions$await$4$1"}, k = 3, mv = {1, 4, 0})
    static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ retrofit2.b f118346b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(retrofit2.b bVar) {
            super(1);
            this.f118346b = bVar;
        }

        public final void d(@qd.m Throwable th) {
            this.f118346b.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"retrofit2/l$c", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "", "b", "(Lretrofit2/b;Lretrofit2/s;)V", "", "t", "a", "(Lretrofit2/b;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class c<T> implements retrofit2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n f118347a;

        c(kotlinx.coroutines.n nVar) {
            this.f118347a = nVar;
        }

        @Override // retrofit2.d
        public void a(@qd.l retrofit2.b<T> call, @qd.l Throwable t10) {
            Intrinsics.q(call, "call");
            Intrinsics.q(t10, "t");
            kotlinx.coroutines.n nVar = this.f118347a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(t10));
        }

        @Override // retrofit2.d
        public void b(@qd.l retrofit2.b<T> call, @qd.l s<T> response) {
            Intrinsics.q(call, "call");
            Intrinsics.q(response, "response");
            if (!response.g()) {
                kotlinx.coroutines.n nVar = this.f118347a;
                HttpException httpException = new HttpException(response);
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(ResultKt.a(httpException));
                return;
            }
            T tA = response.a();
            if (tA != null) {
                kotlinx.coroutines.n nVar2 = this.f118347a;
                Result.Companion companion2 = Result.f107742b;
                nVar2.resumeWith(tA);
                return;
            }
            Object objP = call.z().p(k.class);
            if (objP == null) {
                Intrinsics.L();
                throw null;
            }
            Intrinsics.h(objP, "call.request().tag(Invocation::class.java)!!");
            Method method = ((k) objP).b();
            StringBuilder sb2 = new StringBuilder("Response from ");
            Intrinsics.h(method, "method");
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.h(declaringClass, "method.declaringClass");
            sb2.append(declaringClass.getName());
            sb2.append('.');
            sb2.append(method.getName());
            sb2.append(" was null but response body type was declared as non-null");
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
            kotlinx.coroutines.n nVar3 = this.f118347a;
            Result.Companion companion3 = Result.f107742b;
            nVar3.resumeWith(ResultKt.a(kotlinNullPointerException));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J/\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"retrofit2/l$d", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "", "b", "(Lretrofit2/b;Lretrofit2/s;)V", "", "t", "a", "(Lretrofit2/b;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class d<T> implements retrofit2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n f118348a;

        d(kotlinx.coroutines.n nVar) {
            this.f118348a = nVar;
        }

        @Override // retrofit2.d
        public void a(@qd.l retrofit2.b<T> call, @qd.l Throwable t10) {
            Intrinsics.q(call, "call");
            Intrinsics.q(t10, "t");
            kotlinx.coroutines.n nVar = this.f118348a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(t10));
        }

        @Override // retrofit2.d
        public void b(@qd.l retrofit2.b<T> call, @qd.l s<T> response) {
            Intrinsics.q(call, "call");
            Intrinsics.q(response, "response");
            if (response.g()) {
                kotlinx.coroutines.n nVar = this.f118348a;
                T tA = response.a();
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(tA);
                return;
            }
            kotlinx.coroutines.n nVar2 = this.f118348a;
            HttpException httpException = new HttpException(response);
            Result.Companion companion2 = Result.f107742b;
            nVar2.resumeWith(ResultKt.a(httpException));
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "T", "", "it", "", "d", "(Ljava/lang/Throwable;)V", "retrofit2/KotlinExtensions$awaitResponse$2$1"}, k = 3, mv = {1, 4, 0})
    static final class e extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ retrofit2.b f118349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(retrofit2.b bVar) {
            super(1);
            this.f118349b = bVar;
        }

        public final void d(@qd.m Throwable th) {
            this.f118349b.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"retrofit2/l$f", "Lretrofit2/d;", "Lretrofit2/b;", "call", "Lretrofit2/s;", "response", "", "b", "(Lretrofit2/b;Lretrofit2/s;)V", "", "t", "a", "(Lretrofit2/b;Ljava/lang/Throwable;)V", "retrofit"}, k = 1, mv = {1, 4, 0})
    public static final class f<T> implements retrofit2.d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n f118350a;

        f(kotlinx.coroutines.n nVar) {
            this.f118350a = nVar;
        }

        @Override // retrofit2.d
        public void a(@qd.l retrofit2.b<T> call, @qd.l Throwable t10) {
            Intrinsics.q(call, "call");
            Intrinsics.q(t10, "t");
            kotlinx.coroutines.n nVar = this.f118350a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(t10));
        }

        @Override // retrofit2.d
        public void b(@qd.l retrofit2.b<T> call, @qd.l s<T> response) {
            Intrinsics.q(call, "call");
            Intrinsics.q(response, "response");
            kotlinx.coroutines.n nVar = this.f118350a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(response);
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "retrofit2/KotlinExtensions$suspendAndThrow$2$1"}, k = 3, mv = {1, 1, 15})
    static final class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Continuation f118351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Exception f118352b;

        g(Continuation continuation, Exception exc) {
            this.f118351a = continuation;
            this.f118352b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Continuation continuationE = IntrinsicsKt.e(this.f118351a);
            Exception exc = this.f118352b;
            Result.Companion companion = Result.f107742b;
            continuationE.resumeWith(ResultKt.a(exc));
        }
    }

    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00060\u0002j\u0002`\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0080@"}, d2 = {"suspendAndThrow", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "continuation", "Lkotlin/coroutines/Continuation;", ""}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", i = {0}, l = {113}, m = "suspendAndThrow", n = {"$this$suspendAndThrow"}, s = {"L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f118353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f118354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f118355c;

        h(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f118353a = obj;
            this.f118354b |= Integer.MIN_VALUE;
            return l.e(null, this);
        }
    }

    @qd.m
    public static final <T> Object a(@qd.l retrofit2.b<T> bVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.Y(new a(bVar));
        bVar.V2(new c(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @qd.m
    @JvmName(name = "awaitNullable")
    public static final <T> Object b(@qd.l retrofit2.b<T> bVar, @qd.l Continuation<? super T> continuation) throws Throwable {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.Y(new b(bVar));
        bVar.V2(new d(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @qd.m
    public static final <T> Object c(@qd.l retrofit2.b<T> bVar, @qd.l Continuation<? super s<T>> continuation) throws Throwable {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.Y(new e(bVar));
        bVar.V2(new f(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public static final <T> T d(@qd.l t create) {
        Intrinsics.q(create, "$this$create");
        Intrinsics.P();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(@qd.l Exception exc, @qd.l Continuation<?> continuation) throws Throwable {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f118354b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f118354b = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f118353a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f118354b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }
        ResultKt.n(obj);
        hVar.f118355c = exc;
        hVar.f118354b = 1;
        j1.a().q0(hVar.getContext(), new g(hVar, exc));
        return coroutineSingletons;
    }
}