package okhttp3.internal.concurrent;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import qd.l;

/* JADX INFO: compiled from: TaskLogger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/concurrent/a;", "task", "Lokhttp3/internal/concurrent/c;", "queue", "Lkotlin/Function0;", "", "messageBlock", "", "e", "(Lokhttp3/internal/concurrent/a;Lokhttp3/internal/concurrent/c;Lkotlin/jvm/functions/Function0;)V", "T", "block", "d", "(Lokhttp3/internal/concurrent/a;Lokhttp3/internal/concurrent/c;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "message", "c", "(Lokhttp3/internal/concurrent/a;Lokhttp3/internal/concurrent/c;Ljava/lang/String;)V", "", "ns", "b", "(J)Ljava/lang/String;", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b {
    @l
    public static final String b(long j10) {
        String strA = j10 <= -999500000 ? android.support.v4.media.session.b.a(new StringBuilder(), (j10 - ((long) 500000000)) / ((long) 1000000000), " s ") : j10 <= -999500 ? android.support.v4.media.session.b.a(new StringBuilder(), (j10 - ((long) 500000)) / ((long) 1000000), " ms") : j10 <= 0 ? android.support.v4.media.session.b.a(new StringBuilder(), (j10 - ((long) 500)) / ((long) 1000), " µs") : j10 < 999500 ? android.support.v4.media.session.b.a(new StringBuilder(), (j10 + ((long) 500)) / ((long) 1000), " µs") : j10 < 999500000 ? android.support.v4.media.session.b.a(new StringBuilder(), (j10 + ((long) 500000)) / ((long) 1000000), " ms") : android.support.v4.media.session.b.a(new StringBuilder(), (j10 + ((long) 500000000)) / ((long) 1000000000), " s ");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        return String.format("%6s", Arrays.copyOf(new Object[]{strA}, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a aVar, c cVar, String str) {
        d.f114952h.getClass();
        Logger logger = d.f114954j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.h());
        sb2.append(' ');
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        sb2.append(String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)));
        sb2.append(": ");
        sb2.append(aVar.b());
        logger.fine(sb2.toString());
    }

    public static final <T> T d(@l a task, @l c queue, @l Function0<? extends T> block) {
        long jNanoTime;
        Intrinsics.p(task, "task");
        Intrinsics.p(queue, "queue");
        Intrinsics.p(block, "block");
        d.f114952h.getClass();
        boolean zIsLoggable = d.f114954j.isLoggable(Level.FINE);
        if (zIsLoggable) {
            jNanoTime = queue.k().h().nanoTime();
            c(task, queue, "starting");
        } else {
            jNanoTime = -1;
        }
        try {
            T tInvoke = block.invoke();
            if (zIsLoggable) {
                c(task, queue, "finished run in ".concat(b(queue.k().h().nanoTime() - jNanoTime)));
            }
            return tInvoke;
        } catch (Throwable th) {
            if (zIsLoggable) {
                c(task, queue, "failed a run in ".concat(b(queue.k().h().nanoTime() - jNanoTime)));
            }
            throw th;
        }
    }

    public static final void e(@l a task, @l c queue, @l Function0<String> messageBlock) {
        Intrinsics.p(task, "task");
        Intrinsics.p(queue, "queue");
        Intrinsics.p(messageBlock, "messageBlock");
        d.f114952h.getClass();
        if (d.f114954j.isLoggable(Level.FINE)) {
            c(task, queue, messageBlock.invoke());
        }
    }
}