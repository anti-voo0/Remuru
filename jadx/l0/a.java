package l0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import qd.l;

/* JADX INFO: compiled from: Preconditions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a1\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0004\u001a1\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0007H\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\f\u0010\n\u001a#\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "message", "", "d", "(Ljava/lang/String;)V", "", "value", "Lkotlin/Function0;", "lazyMessage", "c", "(ZLkotlin/jvm/functions/Function0;)V", "e", "b", "a", "(Z)V", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final void a(boolean z10) {
        if (z10) {
            return;
        }
        e("Check failed.");
    }

    public static final void b(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        e((String) function0.invoke());
    }

    public static final void c(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        d((String) function0.invoke());
    }

    public static final void d(@l String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void e(@l String str) {
        throw new IllegalStateException(str);
    }
}