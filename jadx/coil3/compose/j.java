package coil3.compose;

import androidx.compose.runtime.a9;
import coil3.compose.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@j4.b
@a9
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\tJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcoil3/compose/j;", "", "Lcoil3/t;", "imageLoader", "Lcoil3/request/f;", "request", "Lcoil3/compose/g$c;", "a", "(Lcoil3/t;Lcoil3/request/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f68834a = b.f68841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final j f68835b = a.f68836c;

    /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f68836c = new a();

        /* JADX INFO: renamed from: coil3.compose.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "coil3.compose.AsyncImagePreviewHandler$Companion$Default$1", f = "LocalAsyncImagePreviewHandler.kt", i = {0}, l = {37}, m = "handle", n = {"request"}, s = {"L$0"})
        static final class C0684a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f68837a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f68838b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f68840d;

            C0684a(Continuation<? super C0684a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f68838b = obj;
                this.f68840d |= Integer.MIN_VALUE;
                return a.this.a(null, null, this);
            }
        }

        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // coil3.compose.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(coil3.t tVar, coil3.request.f fVar, Continuation<? super g.c> continuation) {
            C0684a c0684a;
            if (continuation instanceof C0684a) {
                c0684a = (C0684a) continuation;
                int i10 = c0684a.f68840d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0684a.f68840d = i10 - Integer.MIN_VALUE;
                } else {
                    c0684a = new C0684a(continuation);
                }
            }
            Object objE = c0684a.f68838b;
            Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0684a.f68840d;
            if (i11 == 0) {
                ResultKt.n(objE);
                c0684a.f68837a = fVar;
                c0684a.f68840d = 1;
                objE = tVar.e(fVar, c0684a);
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = (coil3.request.f) c0684a.f68837a;
                ResultKt.n(objE);
            }
            coil3.request.l lVar = (coil3.request.l) objE;
            if (lVar instanceof coil3.request.t) {
                coil3.request.t tVar2 = (coil3.request.t) lVar;
                return new g.c.d(r.b(tVar2.i0(), fVar.c(), 0, 2, null), tVar2);
            }
            if (!(lVar instanceof coil3.request.e)) {
                throw new NoWhenBranchMatchedException();
            }
            coil3.request.e eVar = (coil3.request.e) lVar;
            coil3.n nVarI0 = eVar.i0();
            return new g.c.b(nVarI0 != null ? r.b(nVarI0, fVar.c(), 0, 2, null) : null, eVar);
        }
    }

    /* JADX INFO: compiled from: LocalAsyncImagePreviewHandler.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcoil3/compose/j$b;", "", "<init>", "()V", "Lcoil3/compose/j;", "Default", "Lcoil3/compose/j;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f68841a = new b();

        private b() {
        }
    }

    @qd.m
    Object a(@qd.l coil3.t tVar, @qd.l coil3.request.f fVar, @qd.l Continuation<? super g.c> continuation);
}