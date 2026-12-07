package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.x0;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001f\b\u0004\u0010\u0005\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0086H\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aj\u0010\u0014\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00030\b2O\u0010\u0012\u001aK\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\"c\u0010!\u001aQ\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010$\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010&\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#\"\u0014\u0010'\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010#\"\u0014\u0010)\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010#\"\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010/\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,\"\u0014\u00101\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,\"\u0014\u00103\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010,\"\u001a\u00107\u001a\u00020*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u00106*¦\u0001\b\u0007\u0010;\"M\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001b\u0012\u0017\u0012\u0015\u0012\u0002\b\u000308¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(9\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00030\t2M\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001b\u0012\u0017\u0012\u0015\u0012\u0002\b\u000308¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(9\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00030\tB\u0002\b:*¦\u0001\b\u0007\u0010<\"M\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\t2M\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001b\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tB\u0002\b:*Þ\u0001\b\u0007\u0010>\"i\u0012\u0017\u0012\u0015\u0012\u0002\b\u000308¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(9\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(=\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\t0\t2i\u0012\u0017\u0012\u0015\u0012\u0002\b\u000308¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(9\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(=\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\t0\tB\u0002\b:¨\u0006?"}, d2 = {"R", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/c;", "", "Lkotlin/ExtensionFunctionType;", "builder", "m", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/n;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "", "o", "(Lkotlinx/coroutines/n;Lkotlin/jvm/functions/Function3;)Z", "", "trySelectInternalResult", "Lkotlinx/coroutines/selects/r;", "d", "(I)Lkotlinx/coroutines/selects/r;", "clauseObject", "param", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "a", "Lkotlin/jvm/functions/Function3;", "DUMMY_PROCESS_RESULT_FUNCTION", "b", "I", "TRY_SELECT_SUCCESSFUL", "c", "TRY_SELECT_REREGISTER", "TRY_SELECT_CANCELLED", "e", "TRY_SELECT_ALREADY_SELECTED", "Lkotlinx/coroutines/internal/x0;", "f", "Lkotlinx/coroutines/internal/x0;", "STATE_REG", "g", "STATE_COMPLETED", "h", "STATE_CANCELLED", "i", "NO_RESULT", "j", "l", "()Lkotlinx/coroutines/internal/x0;", "PARAM_CLAUSE_0", "Lkotlinx/coroutines/selects/m;", "select", "Lkotlinx/coroutines/h2;", "RegistrationFunction", "ProcessResultFunction", "internalResult", "OnCancellationConstructor", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f110712b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f110713c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f110714d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f110715e = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function3<Object, Object, Object, Object> f110711a = a.f110721a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final x0 f110716f = new x0("STATE_REG");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final x0 f110717g = new x0("STATE_COMPLETED");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final x0 f110718h = new x0("STATE_CANCELLED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final x0 f110719i = new x0("NO_RESULT");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final x0 f110720j = new x0("PARAM_CLAUSE_0");

    /* JADX INFO: compiled from: Select.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f110721a = new a();

        a() {
        }

        public final Void d(Object obj, Object obj2, Object obj3) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    @h2
    public static /* synthetic */ void a() {
    }

    @h2
    public static /* synthetic */ void b() {
    }

    @h2
    public static /* synthetic */ void c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r d(int i10) {
        if (i10 == 0) {
            return r.SUCCESSFUL;
        }
        if (i10 == 1) {
            return r.REREGISTER;
        }
        if (i10 == 2) {
            return r.CANCELLED;
        }
        if (i10 == 3) {
            return r.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    @qd.l
    public static final x0 l() {
        return f110720j;
    }

    @qd.m
    public static final <R> Object m(@qd.l Function1<? super c<? super R>, Unit> function1, @qd.l Continuation<? super R> continuation) {
        l lVar = new l(continuation.getContext());
        function1.invoke(lVar);
        return l.x(lVar, continuation);
    }

    private static final <R> Object n(Function1<? super c<? super R>, Unit> function1, Continuation<? super R> continuation) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(kotlinx.coroutines.n<? super Unit> nVar, Function3<? super Throwable, Object, ? super CoroutineContext, Unit> function3) {
        Object objQ0 = nVar.q0(Unit.f107790a, null, function3);
        if (objQ0 == null) {
            return false;
        }
        nVar.O(objQ0);
        return true;
    }
}