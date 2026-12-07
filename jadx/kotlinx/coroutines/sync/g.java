package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.internal.x0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aA\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0005*\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r\"\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0013\"\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013\"\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013¨\u0006\u001e"}, d2 = {"", "locked", "Lkotlinx/coroutines/sync/a;", "a", "(Z)Lkotlinx/coroutines/sync/a;", "T", "", "owner", "Lkotlin/Function0;", "action", "e", "(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/x0;", "Lkotlinx/coroutines/internal/x0;", "NO_OWNER", "b", "ON_LOCK_ALREADY_LOCKED_BY_OWNER", "", "c", "I", "TRY_LOCK_SUCCESS", "d", "TRY_LOCK_FAILED", "TRY_LOCK_ALREADY_LOCKED_BY_OWNER", "f", "HOLDS_LOCK_UNLOCKED", "g", "HOLDS_LOCK_YES", "h", "HOLDS_LOCK_ANOTHER_OWNER", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x0 f110754a = new x0("NO_OWNER");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final x0 f110755b = new x0("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f110756c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f110757d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f110758e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f110759f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f110760g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f110761h = 2;

    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.sync.MutexKt", f = "Mutex.kt", i = {0, 0, 0}, l = {w.f117675h2}, m = "withLock", n = {"$this$withLock", "owner", "action"}, s = {"L$0", "L$1", "L$2"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f110765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f110766e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110765d = obj;
            this.f110766e |= Integer.MIN_VALUE;
            return g.e(null, null, null, this);
        }
    }

    @qd.l
    public static final kotlinx.coroutines.sync.a a(boolean z10) {
        return new f(z10);
    }

    public static kotlinx.coroutines.sync.a b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return new f(z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object e(@qd.l kotlinx.coroutines.sync.a aVar, @qd.m Object obj, @qd.l Function0<? extends T> function0, @qd.l Continuation<? super T> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i10 = aVar2.f110766e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f110766e = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        }
        Object obj2 = aVar2.f110765d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f110766e;
        if (i11 == 0) {
            ResultKt.n(obj2);
            aVar2.f110762a = aVar;
            aVar2.f110763b = obj;
            aVar2.f110764c = function0;
            aVar2.f110766e = 1;
            if (aVar.h(obj, aVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) aVar2.f110764c;
            obj = aVar2.f110763b;
            aVar = (kotlinx.coroutines.sync.a) aVar2.f110762a;
            ResultKt.n(obj2);
        }
        try {
            return function0.invoke();
        } finally {
            aVar.i(obj);
        }
    }

    private static final <T> Object f(kotlinx.coroutines.sync.a aVar, Object obj, Function0<? extends T> function0, Continuation<? super T> continuation) {
        aVar.h(obj, continuation);
        try {
            return function0.invoke();
        } finally {
            aVar.i(obj);
        }
    }

    public static /* synthetic */ Object g(kotlinx.coroutines.sync.a aVar, Object obj, Function0 function0, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        aVar.h(obj, continuation);
        try {
            return function0.invoke();
        } finally {
            aVar.i(obj);
        }
    }
}