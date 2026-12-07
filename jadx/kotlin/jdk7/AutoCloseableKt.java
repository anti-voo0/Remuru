package kotlin.jdk7;

import androidx.activity.c1;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.m;

/* JADX INFO: compiled from: AutoCloseableJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u000e\b\u0004\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aP\u0010\u000b\u001a\u00028\u0001\"\u0010\b\u0000\u0010\u0007*\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\"\u0004\b\u0001\u0010\b*\u00028\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000f\u001a\u00020\u0001*\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010*\u001a\b\u0007\u0010\u0014\"\u00020\u00032\u00020\u0003B\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lkotlin/Function0;", "", "closeAction", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "a", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/AutoCloseable;", "T", "R", "Lkotlin/Function1;", "block", "d", "(Ljava/lang/AutoCloseable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "cause", "c", "(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V", "Lkotlin/SinceKotlin;", "version", "2.0", "AutoCloseable", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "AutoCloseableKt")
public final class AutoCloseableKt {
    @SinceKotlin(version = "2.0")
    @InlineOnly
    private static final AutoCloseable a(final Function0<Unit> closeAction) {
        Intrinsics.p(closeAction, "closeAction");
        return new AutoCloseable() { // from class: kotlin.jdk7.AutoCloseableKt$AutoCloseable$1
            @Override // java.lang.AutoCloseable
            public final void close() {
                closeAction.invoke();
            }
        };
    }

    @SinceKotlin(version = "2.0")
    public static /* synthetic */ void b() {
    }

    @SinceKotlin(version = "1.2")
    @PublishedApi
    public static final void c(@m AutoCloseable autoCloseable, @m Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                c1.a(autoCloseable);
                return;
            }
            try {
                c1.a(autoCloseable);
            } catch (Throwable th2) {
                ExceptionsKt.a(th, th2);
            }
        }
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final <T extends AutoCloseable, R> R d(T t10, Function1<? super T, ? extends R> block) throws Exception {
        Intrinsics.p(block, "block");
        try {
            R rInvoke = block.invoke(t10);
            c(t10, null);
            return rInvoke;
        } finally {
        }
    }
}