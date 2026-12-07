package coil3.compose;

import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aG\u0010\n\u001a\u00020\t25\b\u0004\u0010\b\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0000H\u0087\b¢\u0006\u0004\b\n\u0010\u000b\"&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lkotlin/Function2;", "Lcoil3/request/f;", "Lkotlin/ParameterName;", "name", "request", "Lkotlin/coroutines/Continuation;", "Lcoil3/n;", "", "image", "Lcoil3/compose/j;", "b", "(Lkotlin/jvm/functions/Function2;)Lcoil3/compose/j;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "d", "()Landroidx/compose/runtime/g6;", "e", "()V", "LocalAsyncImagePreviewHandler", "coil-compose-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<j> f68856a = new e9(new u(), null);

    /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<coil3.request.f, Continuation<? super coil3.n>, Object> f68857c;

        /* JADX INFO: renamed from: coil3.compose.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
        @DebugMetadata(c = "coil3.compose.LocalAsyncImagePreviewHandlerKt$AsyncImagePreviewHandler$1", f = "LocalAsyncImagePreviewHandler.kt", i = {0}, l = {52}, m = "handle", n = {"request"}, s = {"L$0"})
        public static final class C0685a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f68858a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f68859b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f68861d;

            public C0685a(Continuation<? super C0685a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f68859b = obj;
                this.f68861d |= Integer.MIN_VALUE;
                return a.this.a(null, null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super coil3.request.f, ? super Continuation<? super coil3.n>, ? extends Object> function2) {
            this.f68857c = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // coil3.compose.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(coil3.t tVar, coil3.request.f fVar, Continuation<? super g.c> continuation) {
            C0685a c0685a;
            if (continuation instanceof C0685a) {
                c0685a = (C0685a) continuation;
                int i10 = c0685a.f68861d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0685a.f68861d = i10 - Integer.MIN_VALUE;
                } else {
                    c0685a = new C0685a(continuation);
                }
            }
            Object objInvoke = c0685a.f68859b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0685a.f68861d;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                Function2<coil3.request.f, Continuation<? super coil3.n>, Object> function2 = this.f68857c;
                c0685a.f68858a = fVar;
                c0685a.f68861d = 1;
                objInvoke = function2.invoke(fVar, c0685a);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = (coil3.request.f) c0685a.f68858a;
                ResultKt.n(objInvoke);
            }
            coil3.n nVar = (coil3.n) objInvoke;
            return new g.c.C0683c(nVar != null ? r.b(nVar, fVar.c(), 0, 2, null) : null);
        }

        public final Object b(coil3.t tVar, coil3.request.f fVar, Continuation<? super g.c> continuation) {
            new C0685a(continuation);
            coil3.n nVar = (coil3.n) this.f68857c.invoke(fVar, continuation);
            return new g.c.C0683c(nVar != null ? r.b(nVar, fVar.c(), 0, 2, null) : null);
        }
    }

    public static j a() {
        return j.f68835b;
    }

    @j4.b
    @qd.l
    public static final j b(@qd.l Function2<? super coil3.request.f, ? super Continuation<? super coil3.n>, ? extends Object> function2) {
        return new a(function2);
    }

    private static final j c() {
        return j.f68835b;
    }

    @qd.l
    public static final g6<j> d() {
        return f68856a;
    }

    @j4.b
    public static /* synthetic */ void e() {
    }
}