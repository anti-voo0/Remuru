package j0;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Synchronization.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0002\u001a\u00020\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0080\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a=\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\n\u0010\u0006\u001a\u00060\u0000j\u0002`\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0081\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n*\f\b\u0000\u0010\u000b\"\u00020\u00002\u00020\u0000¨\u0006\f"}, d2 = {"", "ref", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "R", "Landroidx/compose/runtime/platform/SynchronizedObject;", "lock", "Lkotlin/Function0;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "SynchronizedObject", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    @l
    public static final Object a(@m Object obj) {
        return obj == null ? new Object() : obj;
    }

    public static /* synthetic */ Object b(Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return obj == null ? new Object() : obj;
    }

    @PublishedApi
    public static final <R> R c(@l Object obj, @l Function0<? extends R> function0) {
        R rInvoke;
        synchronized (obj) {
            rInvoke = function0.invoke();
        }
        return rInvoke;
    }
}