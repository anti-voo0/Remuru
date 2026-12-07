package u0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: InlineClassHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0004\u001a1\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eH\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a?\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00018\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eH\u0080\b\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a1\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0080\b\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eH\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u001a\u0010\u0011\u001a?\u0010\u001b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00018\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eH\u0080\b\u0082\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"", "message", "", "i", "(Ljava/lang/String;)V", "", "j", "(Ljava/lang/String;)Ljava/lang/Void;", "g", "h", "l", "k", "", "value", "Lkotlin/Function0;", "lazyMessage", "b", "(ZLkotlin/jvm/functions/Function0;)V", "a", "(Z)V", "", "T", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "e", "f", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final void a(boolean z10) {
        if (z10) {
            return;
        }
        i("Check failed.");
    }

    public static final void b(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        i((String) function0.invoke());
    }

    @l
    public static final <T> T c(@m T t10) {
        if (t10 != null) {
            return t10;
        }
        throw androidx.compose.ui.autofill.a.a("Required value was null.");
    }

    @l
    public static final <T> T d(@m T t10, @l Function0<String> function0) {
        if (t10 != null) {
            return t10;
        }
        throw androidx.compose.ui.autofill.a.a((String) function0.invoke());
    }

    public static final void e(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        g((String) function0.invoke());
    }

    @l
    public static final <T> T f(@m T t10, @l Function0<String> function0) {
        if (t10 != null) {
            return t10;
        }
        h((String) function0.invoke());
        throw new KotlinNothingValueException();
    }

    public static final void g(@l String str) {
        throw new IllegalArgumentException(str);
    }

    @l
    public static final Void h(@l String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void i(@l String str) {
        throw new IllegalStateException(str);
    }

    @l
    public static final Void j(@l String str) {
        throw new IllegalStateException(str);
    }

    public static final void k(@l String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static final void l(@l String str) {
        throw new UnsupportedOperationException(str);
    }
}