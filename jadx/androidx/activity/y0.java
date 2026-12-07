package androidx.activity;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FullyDrawnReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/activity/x0;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "reporter", "a", "(Landroidx/activity/x0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: compiled from: FullyDrawnReporter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", i = {0}, l = {org.objectweb.asm.w.f117676h3}, m = "reportWhenComplete", n = {"$this$reportWhenComplete"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nFullyDrawnReporter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt$reportWhenComplete$1\n*L\n1#1,178:1\n*E\n"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f1513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1514c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f1513b = obj;
            this.f1514c |= Integer.MIN_VALUE;
            return y0.a(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(@qd.l x0 x0Var, @qd.l Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        x0 x0Var2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f1514c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f1514c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f1513b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f1514c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                x0Var.c();
                if (x0Var.e()) {
                    return Unit.f107790a;
                }
                aVar.f1512a = x0Var;
                aVar.f1514c = 1;
                x0Var2 = x0Var;
                if (function1.invoke(aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x0 x0Var3 = (x0) aVar.f1512a;
                ResultKt.n(obj);
                x0Var2 = x0Var3;
            }
            x0Var2.h();
            x0Var = Unit.f107790a;
            return x0Var;
        } catch (Throwable th) {
            x0Var.h();
            throw th;
        }
    }

    private static final Object b(x0 x0Var, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        x0Var.c();
        if (x0Var.e()) {
            return Unit.f107790a;
        }
        try {
            function1.invoke(continuation);
            x0Var.h();
            return Unit.f107790a;
        } catch (Throwable th) {
            x0Var.h();
            throw th;
        }
    }
}