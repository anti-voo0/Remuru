package r;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: RuntimeHelpers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\b\u0010\t\u001a4\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a4\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0011\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"", "message", "", "d", "(Ljava/lang/String;)V", "e", "f", "", "g", "(Ljava/lang/String;)Ljava/lang/Void;", "", "value", "Lkotlin/Function0;", "lazyMessage", "a", "(ZLkotlin/jvm/functions/Function0;)V", "c", "b", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class f {
    public static final void a(boolean z10, @l Function0<String> lazyMessage) {
        Intrinsics.p(lazyMessage, "lazyMessage");
        if (z10) {
            return;
        }
        d((String) lazyMessage.invoke());
        throw null;
    }

    public static final void b(boolean z10, @l Function0<String> lazyMessage) {
        Intrinsics.p(lazyMessage, "lazyMessage");
        if (z10) {
            return;
        }
        c((String) lazyMessage.invoke());
        throw null;
    }

    public static final void c(@l String message) {
        Intrinsics.p(message, "message");
        throw new IllegalArgumentException(message);
    }

    public static final void d(@l String message) {
        Intrinsics.p(message, "message");
        throw new IllegalStateException(message);
    }

    public static final void e(@l String message) {
        Intrinsics.p(message, "message");
        throw new IndexOutOfBoundsException(message);
    }

    public static final void f(@l String message) {
        Intrinsics.p(message, "message");
        throw new NoSuchElementException(message);
    }

    @l
    @PublishedApi
    public static final Void g(@l String message) {
        Intrinsics.p(message, "message");
        throw new NoSuchElementException(message);
    }
}