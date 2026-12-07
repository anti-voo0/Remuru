package androidx.compose.runtime.tooling;

import android.os.Trace;
import androidx.compose.runtime.internal.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeToolingFlags.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "", "name", "Lkotlin/Function0;", "block", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeToolingFlags.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeToolingFlags.kt\nandroidx/compose/runtime/tooling/ComposeToolingFlagsKt\n+ 2 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,74:1\n45#2,5:75\n*S KotlinDebug\n*F\n+ 1 ComposeToolingFlags.kt\nandroidx/compose/runtime/tooling/ComposeToolingFlagsKt\n*L\n70#1:75,5\n*E\n"})
public final class i {
    public static final <T> T a(@qd.l String str, @qd.l Function0<? extends T> function0) {
        if (!h.f31399b) {
            return function0.invoke();
        }
        d1 d1Var = d1.f30517a;
        d1Var.getClass();
        Trace.beginSection(str);
        try {
            T tInvoke = function0.invoke();
            d1Var.getClass();
            Trace.endSection();
            return tInvoke;
        } catch (Throwable th) {
            d1.f30517a.getClass();
            Trace.endSection();
            throw th;
        }
    }
}