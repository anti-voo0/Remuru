package androidx.core.util;

import androidx.annotation.x0;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: PlatformConsumer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "Ljava/util/function/Consumer;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/util/function/Consumer;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@x0(24)
@JvmName(name = "ConsumerKt")
public final class f {
    @qd.l
    @x0(24)
    public static final <T> Consumer<T> a(@qd.l Continuation<? super T> continuation) {
        return new g(continuation);
    }
}