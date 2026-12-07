package z0;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: InlineClassHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0007\u001a;\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\b\u0082\u0002\u0012\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00018\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\b\u0082\u0002\u0014\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a;\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\b\u0082\u0002\u0012\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000\n\u0006\b\u0000\u001a\u0002\u0010\u0001¢\u0006\u0004\b\u0014\u0010\u000f\u001aI\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00018\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\fH\u0080\b\u0082\u0002\u0014\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0000\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"", "message", "", "g", "(Ljava/lang/String;)V", "", "h", "(Ljava/lang/String;)Ljava/lang/Void;", "e", "f", "", "value", "Lkotlin/Function0;", "lazyMessage", "a", "(ZLkotlin/jvm/functions/Function0;)V", "", "T", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "c", "d", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final void a(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        g((String) function0.invoke());
    }

    @l
    public static final <T> T b(@m T t10, @l Function0<String> function0) {
        if (t10 != null) {
            return t10;
        }
        h((String) function0.invoke());
        throw new KotlinNothingValueException();
    }

    public static final void c(boolean z10, @l Function0<String> function0) {
        if (z10) {
            return;
        }
        e((String) function0.invoke());
    }

    @l
    public static final <T> T d(@m T t10, @l Function0<String> function0) {
        if (t10 != null) {
            return t10;
        }
        f((String) function0.invoke());
        throw new KotlinNothingValueException();
    }

    public static final void e(@l String str) {
        throw new IllegalArgumentException(str);
    }

    @l
    public static final Void f(@l String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void g(@l String str) {
        throw new IllegalStateException(str);
    }

    @l
    public static final Void h(@l String str) {
        throw new IllegalStateException(str);
    }
}