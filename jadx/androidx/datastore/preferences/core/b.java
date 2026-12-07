package androidx.datastore.preferences.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\r\u001a\u00020\u000221\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Landroidx/datastore/preferences/core/b;", "Landroidx/datastore/core/e;", "Landroidx/datastore/preferences/core/d;", "delegate", "<init>", "(Landroidx/datastore/core/e;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/core/e;", "Lkotlinx/coroutines/flow/i;", "getData", "()Lkotlinx/coroutines/flow/i;", "data", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class b implements androidx.datastore.core.e<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final androidx.datastore.core.e<d> f44730a;

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/datastore/preferences/core/d;", "it", "<anonymous>", "(Landroidx/datastore/preferences/core/d;)Landroidx/datastore/preferences/core/d;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", i = {}, l = {w.f117754x1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<d, Continuation<? super d>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f44731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f44732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<d, Continuation<? super d>, Object> f44733c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super d, ? super Continuation<? super d>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f44733c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            a aVar = new a(this.f44733c, continuation);
            aVar.f44732b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f44731a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d dVar = (d) this.f44732b;
                Function2<d, Continuation<? super d>, Object> function2 = this.f44733c;
                this.f44731a = 1;
                obj = function2.invoke(dVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            d dVar2 = (d) obj;
            ((androidx.datastore.preferences.core.a) dVar2).h();
            return dVar2;
        }

        @Override // kotlin.jvm.functions.Function2
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l d dVar, @m Continuation<? super d> continuation) {
            return ((a) create(dVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public b(@l androidx.datastore.core.e<d> delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f44730a = delegate;
    }

    @Override // androidx.datastore.core.e
    @m
    public Object a(@l Function2<? super d, ? super Continuation<? super d>, ? extends Object> function2, @l Continuation<? super d> continuation) {
        return this.f44730a.a(new a(function2, null), continuation);
    }

    @Override // androidx.datastore.core.e
    @l
    public i<d> getData() {
        return this.f44730a.getData();
    }
}