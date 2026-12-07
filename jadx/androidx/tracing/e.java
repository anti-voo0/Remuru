package androidx.tracing;

import android.os.Trace;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a1\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0004\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aI\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u001e\b\u0004\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0086Hø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aC\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"T", "", "label", "Lkotlin/Function0;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "lazyLabel", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "methodName", "", "cookie", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "c", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lazyMethodName", "lazyCookie", "d", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "tracing-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: Trace.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
    @DebugMetadata(c = "androidx.tracing.TraceKt", f = "Trace.kt", i = {0, 0}, l = {76}, m = "traceAsync", n = {"methodName", "cookie"}, s = {"L$0", "I$0"})
    @SourceDebugExtension({"SMAP\nTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Trace.kt\nandroidx/tracing/TraceKt$traceAsync$1\n*L\n1#1,111:1\n*E\n"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f63394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f63395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f63396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63397d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f63396c = obj;
            this.f63397d |= Integer.MIN_VALUE;
            return e.c(null, 0, null, this);
        }
    }

    public static final <T> T a(@l String label, @l Function0<? extends T> block) {
        Intrinsics.p(label, "label");
        Intrinsics.p(block, "block");
        b.c(label);
        try {
            return block.invoke();
        } finally {
            Trace.endSection();
        }
    }

    public static final <T> T b(@l Function0<String> lazyLabel, @l Function0<? extends T> block) {
        Intrinsics.p(lazyLabel, "lazyLabel");
        Intrinsics.p(block, "block");
        boolean zI = b.i();
        if (zI) {
            b.c(lazyLabel.invoke());
        }
        try {
            return block.invoke();
        } finally {
            if (zI) {
                Trace.endSection();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(@l String str, int i10, @l Function1<? super Continuation<? super T>, ? extends Object> function1, @l Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.f63397d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f63397d = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objInvoke = aVar.f63396c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f63397d;
        try {
            if (i12 == 0) {
                ResultKt.n(objInvoke);
                b.a(str, i10);
                aVar.f63394a = str;
                aVar.f63395b = i10;
                aVar.f63397d = 1;
                objInvoke = function1.invoke(aVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = aVar.f63395b;
                str = (String) aVar.f63394a;
                ResultKt.n(objInvoke);
            }
            return objInvoke;
        } finally {
            b.d(str, i10);
        }
    }

    public static final <T> T d(@l Function0<String> lazyMethodName, @l Function0<Integer> lazyCookie, @l Function0<? extends T> block) {
        String strInvoke;
        int iIntValue;
        Intrinsics.p(lazyMethodName, "lazyMethodName");
        Intrinsics.p(lazyCookie, "lazyCookie");
        Intrinsics.p(block, "block");
        if (b.i()) {
            strInvoke = lazyMethodName.invoke();
            iIntValue = lazyCookie.invoke().intValue();
            b.a(strInvoke, iIntValue);
        } else {
            strInvoke = null;
            iIntValue = 0;
        }
        try {
            return block.invoke();
        } finally {
            if (strInvoke != null) {
                b.d(strInvoke, iIntValue);
            }
        }
    }

    private static final <T> Object e(String str, int i10, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        b.a(str, i10);
        try {
            return function1.invoke(continuation);
        } finally {
            b.d(str, i10);
        }
    }
}