package h3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: SynchronizedLock.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"T", "Lh3/e;", "Lkotlin/Function0;", "block", "a", "(Lh3/e;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSynchronizedLock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n+ 2 SynchronizedLock.jvmAndAndroid.kt\nandroidx/paging/internal/SynchronizedLock\n*L\n1#1,42:1\n22#2:43\n*S KotlinDebug\n*F\n+ 1 SynchronizedLock.kt\nandroidx/paging/internal/SynchronizedLockKt\n*L\n40#1:43\n*E\n"})
public final class f {
    public static final <T> T a(@l e eVar, @l Function0<? extends T> block) {
        T tInvoke;
        Intrinsics.p(eVar, "<this>");
        Intrinsics.p(block, "block");
        synchronized (eVar) {
            tInvoke = block.invoke();
        }
        return tInvoke;
    }
}