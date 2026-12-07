package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.x;

/* JADX INFO: compiled from: UnfinishedWorkListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroid/content/Context;", "appContext", "Landroidx/work/c;", "configuration", "Landroidx/work/impl/WorkDatabase;", "db", "", "c", "(Lkotlinx/coroutines/r0;Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/WorkDatabase;)V", "", "a", "Ljava/lang/String;", "TAG", "", "b", "I", "DELAY_MS", "", "J", "MAX_DELAY_MS", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f65315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f65316b = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f65317c;

    /* JADX INFO: compiled from: UnfinishedWorkListener.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "", "throwable", "", "attempt", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", f = "UnfinishedWorkListener.kt", i = {}, l = {org.objectweb.asm.w.f117752x}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function4<kotlinx.coroutines.flow.j<? super Boolean>, Throwable, Long, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f65319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f65320c;

        a(Continuation<? super a> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object H(kotlinx.coroutines.flow.j<? super Boolean> jVar, Throwable th, Long l10, Continuation<? super Boolean> continuation) {
            return j(jVar, th, l10.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65318a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = this.f65320c;
                androidx.work.d0 d0VarE = androidx.work.d0.e();
                String unused = e0.f65315a;
                d0VarE.getClass();
                long jMin = Math.min(j10 * ((long) 30000), e0.f65317c);
                this.f65318a = 1;
                if (kotlinx.coroutines.c1.b(jMin, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Boolean.TRUE;
        }

        public final Object j(kotlinx.coroutines.flow.j<? super Boolean> jVar, Throwable th, long j10, Continuation<? super Boolean> continuation) {
            a aVar = new a(4, continuation);
            aVar.f65319b = th;
            aVar.f65320c = j10;
            return aVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: UnfinishedWorkListener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "hasUnfinishedWork", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2", f = "UnfinishedWorkListener.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f65322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f65323c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f65323c = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f65323c, continuation);
            bVar.f65322b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((b) create(bool2, continuation)).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f65321a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.work.impl.utils.f0.e(this.f65323c, RescheduleReceiver.class, this.f65322b);
            return Unit.f107790a;
        }

        public final Object j(boolean z10, Continuation<? super Unit> continuation) {
            return ((b) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        String strI = androidx.work.d0.i("UnfinishedWorkListener");
        Intrinsics.o(strI, "tagWithPrefix(\"UnfinishedWorkListener\")");
        f65315a = strI;
        f65317c = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(@qd.l kotlinx.coroutines.r0 r0Var, @qd.l Context appContext, @qd.l androidx.work.c configuration, @qd.l WorkDatabase db2) {
        Intrinsics.p(r0Var, "<this>");
        Intrinsics.p(appContext, "appContext");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(db2, "db");
        if (androidx.work.impl.utils.i0.b(appContext, configuration)) {
            kotlinx.coroutines.flow.k.U0(new e0.j(kotlinx.coroutines.flow.k.g0(kotlinx.coroutines.flow.k.W(new x.f(db2.y0().L(), new a(4, null)))), new b(appContext, null)), r0Var);
        }
    }
}