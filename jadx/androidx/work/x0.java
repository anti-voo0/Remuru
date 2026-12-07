package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"T", "Landroidx/work/w0;", "", "label", "Lkotlin/Function0;", "block", "a", "(Landroidx/work/w0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class x0 {
    public static final <T> T a(@qd.l w0 w0Var, @qd.l String label, @qd.l Function0<? extends T> block) {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(label, "label");
        Intrinsics.p(block, "block");
        boolean zIsEnabled = w0Var.isEnabled();
        if (zIsEnabled) {
            try {
                w0Var.a(label);
            } catch (Throwable th) {
                if (zIsEnabled) {
                    w0Var.d();
                }
                throw th;
            }
        }
        T tInvoke = block.invoke();
        if (zIsEnabled) {
            w0Var.d();
        }
        return tInvoke;
    }
}