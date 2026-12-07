package kotlin.coroutines.jvm.internal;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX WARN: Classes with same name are omitted, all sources:
  AirDroidKid-1.8.7.0.apk:DebugProbesKt.bin
  classes7.dex
 */
/* JADX INFO: compiled from: DebugProbes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0001¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"T", "Lkotlin/coroutines/Continuation;", "completion", "a", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "frame", "", "b", "(Lkotlin/coroutines/Continuation;)V", "c", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DebugProbesKt {
    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin(version = "1.3")
    @l
    public static final <T> Continuation<T> a(@l Continuation<? super T> completion) {
        Intrinsics.p(completion, "completion");
        return completion;
    }

    @SinceKotlin(version = "1.3")
    public static final void b(@l Continuation<?> frame) {
        Intrinsics.p(frame, "frame");
    }

    @SinceKotlin(version = "1.3")
    public static final void c(@l Continuation<?> frame) {
        Intrinsics.p(frame, "frame");
    }
}