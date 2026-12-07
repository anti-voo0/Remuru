package coil3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: imageLoaders.nonJsCommon.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcoil3/t;", "Lcoil3/request/f;", "request", "Lcoil3/request/l;", "a", "(Lcoil3/t;Lcoil3/request/f;)Lcoil3/request/l;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {

    /* JADX INFO: compiled from: imageLoaders.nonJsCommon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/l;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.ImageLoaders_nonJsCommonKt$executeBlocking$1", f = "imageLoaders.nonJsCommon.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.l>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f69675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69676c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t tVar, coil3.request.f fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f69675b = tVar;
            this.f69676c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f69675b, this.f69676c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69674a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            t tVar = this.f69675b;
            coil3.request.f fVar = this.f69676c;
            this.f69674a = 1;
            Object objE = tVar.e(fVar, this);
            return objE == coroutineSingletons ? coroutineSingletons : objE;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super coil3.request.l> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.l
    public static final coil3.request.l a(@qd.l t tVar, @qd.l coil3.request.f fVar) {
        return (coil3.request.l) kotlinx.coroutines.j.b(null, new a(tVar, fVar, null), 1, null);
    }
}