package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.p3;
import kotlinx.coroutines.q1;
import kotlinx.coroutines.y3;

/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u0012\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0018\u001a\u00020\u00148\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0019"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "", "d", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/l;", "", "e", "(Lkotlinx/coroutines/internal/l;)Z", "", "contState", "", "mode", "doYield", "Lkotlin/Function0;", "block", "b", "(Lkotlinx/coroutines/internal/l;Ljava/lang/Object;IZLkotlin/jvm/functions/Function0;)Z", "Lkotlinx/coroutines/internal/x0;", "a", "Lkotlinx/coroutines/internal/x0;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDispatchedContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n+ 2 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuation\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,297:1\n277#1,5:305\n282#1,12:311\n294#1:379\n281#1:381\n282#1,12:383\n294#1:412\n207#2,7:298\n214#2,23:326\n237#2,2:359\n239#2:363\n217#2:364\n219#2:380\n1#3:310\n1#3:382\n1#3:413\n186#4,3:323\n189#4,14:365\n186#4,17:395\n186#4,17:414\n103#5,10:349\n114#5,2:361\n*S KotlinDebug\n*F\n+ 1 DispatchedContinuation.kt\nkotlinx/coroutines/internal/DispatchedContinuationKt\n*L\n262#1:305,5\n262#1:311,12\n262#1:379\n267#1:381\n267#1:383,12\n267#1:412\n262#1:298,7\n262#1:326,23\n262#1:359,2\n262#1:363\n262#1:364\n262#1:380\n262#1:310\n267#1:382\n262#1:323,3\n262#1:365,14\n267#1:395,17\n293#1:414,17\n262#1:349,10\n262#1:361,2\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x0 f110463a = new x0("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x0 f110464b = new x0("REUSABLE_CLAIMED");

    private static final boolean b(l<?> lVar, Object obj, int i10, boolean z10, Function0<Unit> function0) {
        q1 q1VarB = p3.f110550a.b();
        if (z10 && q1VarB.B1()) {
            return false;
        }
        if (q1VarB.y1()) {
            lVar.f110460f = obj;
            lVar.f110387c = i10;
            q1VarB.b1(lVar);
            return true;
        }
        q1VarB.m1(true);
        try {
            function0.invoke();
            do {
            } while (q1VarB.I1());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }

    static /* synthetic */ boolean c(l lVar, Object obj, int i10, boolean z10, Function0 function0, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        q1 q1VarB = p3.f110550a.b();
        if (z10 && q1VarB.B1()) {
            return false;
        }
        if (q1VarB.y1()) {
            lVar.f110460f = obj;
            lVar.f110387c = i10;
            q1VarB.b1(lVar);
            return true;
        }
        q1VarB.m1(true);
        try {
            function0.invoke();
            do {
            } while (q1VarB.I1());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c A[Catch: all -> 0x0065, DONT_GENERATE, TryCatch #0 {all -> 0x0065, blocks: (B:12:0x0041, B:14:0x0051, B:16:0x0057, B:29:0x008f, B:19:0x0067, B:21:0x0077, B:26:0x0086, B:28:0x008c, B:34:0x009c, B:37:0x00a5, B:36:0x00a2, B:24:0x007d), top: B:46:0x0041, inners: #1 }] */
    @h2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void d(@qd.l Continuation<? super T> continuation, @qd.l Object obj) {
        m2 m2Var;
        if (!(continuation instanceof l)) {
            continuation.resumeWith(obj);
            return;
        }
        l lVar = (l) continuation;
        Object objB = kotlinx.coroutines.e0.b(obj);
        if (lVar.f110458d.H0(lVar.f110459e.getContext())) {
            lVar.f110460f = objB;
            lVar.f110387c = 1;
            lVar.f110458d.q0(lVar.f110459e.getContext(), lVar);
            return;
        }
        q1 q1VarB = p3.f110550a.b();
        if (q1VarB.y1()) {
            lVar.f110460f = objB;
            lVar.f110387c = 1;
            q1VarB.b1(lVar);
            return;
        }
        q1VarB.m1(true);
        try {
            m2Var = (m2) lVar.f110459e.getContext().e(m2.Z1);
        } finally {
            try {
            } finally {
            }
        }
        if (m2Var == null || m2Var.isActive()) {
            Continuation<T> continuation2 = lVar.f110459e;
            Object obj2 = lVar.f110461g;
            CoroutineContext context = continuation2.getContext();
            Object objI = g1.i(context, obj2);
            y3<?> y3VarM = objI != g1.f110438a ? kotlinx.coroutines.k0.m(continuation2, context, objI) : null;
            try {
                lVar.f110459e.resumeWith(obj);
                Unit unit = Unit.f107790a;
            } finally {
                if (y3VarM == null || y3VarM.f2()) {
                    g1.f(context, objI);
                }
            }
        }
        CancellationException cancellationExceptionF0 = m2Var.f0();
        Result.Companion companion = Result.f107742b;
        lVar.resumeWith(ResultKt.a(cancellationExceptionF0));
        while (q1VarB.I1()) {
        }
    }

    public static final boolean e(@qd.l l<? super Unit> lVar) {
        Unit unit = Unit.f107790a;
        q1 q1VarB = p3.f110550a.b();
        if (q1VarB.B1()) {
            return false;
        }
        if (q1VarB.y1()) {
            lVar.f110460f = unit;
            lVar.f110387c = 1;
            q1VarB.b1(lVar);
            return true;
        }
        q1VarB.m1(true);
        try {
            lVar.run();
            do {
            } while (q1VarB.I1());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }
}