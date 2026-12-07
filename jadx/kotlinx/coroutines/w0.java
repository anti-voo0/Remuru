package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/String;", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "a", "classSimpleName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDebugStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugStrings.kt\nkotlinx/coroutines/DebugStringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
public final class w0 {
    @qd.l
    public static final String a(@qd.l Object obj) {
        return obj.getClass().getSimpleName();
    }

    @qd.l
    public static final String b(@qd.l Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @qd.l
    public static final String c(@qd.l Continuation<?> continuation) {
        Object objA;
        if (continuation instanceof kotlinx.coroutines.internal.l) {
            return ((kotlinx.coroutines.internal.l) continuation).toString();
        }
        try {
            Result.Companion companion = Result.f107742b;
            objA = continuation + '@' + b(continuation);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th);
        }
        if (Result.e(objA) != null) {
            objA = continuation.getClass().getName() + '@' + b(continuation);
        }
        return (String) objA;
    }
}