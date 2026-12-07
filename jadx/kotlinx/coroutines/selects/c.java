package kotlinx.coroutines.selects;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J2\u0010\b\u001a\u00020\u0007*\u00020\u00032\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004H¦\u0002¢\u0006\u0004\b\b\u0010\tJD\u0010\r\u001a\u00020\u0007\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u00028\u00010\u000b2\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH¦\u0002¢\u0006\u0004\b\r\u0010\u000eJX\u0010\u0012\u001a\u00020\u0007\"\u0004\b\u0001\u0010\u000f\"\u0004\b\u0002\u0010\n*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u00012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH¦\u0002¢\u0006\u0004\b\u0012\u0010\u0013JR\u0010\u0014\u001a\u00020\u0007\"\u0004\b\u0001\u0010\u000f\"\u0004\b\u0002\u0010\n*\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00028\u00020\u00102\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004H\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0001\u0001\u001a¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/selects/c;", "R", "", "Lkotlinx/coroutines/selects/e;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "", "a", "(Lkotlinx/coroutines/selects/e;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/g;", "Lkotlin/Function2;", "j", "(Lkotlinx/coroutines/selects/g;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/i;", "param", "c", "(Lkotlinx/coroutines/selects/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "h", "(Lkotlinx/coroutines/selects/i;Lkotlin/jvm/functions/Function2;)V", "", "timeMillis", "d", "(JLkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/selects/l;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface c<R> {

    /* JADX INFO: compiled from: Select.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static <R, P, Q> void a(@qd.l c<? super R> cVar, @qd.l i<? super P, ? extends Q> iVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
            cVar.c(iVar, null, function2);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @ReplaceWith(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
        @LowPriorityInOverloadResolution
        @a2
        public static <R> void b(@qd.l c<? super R> cVar, long j10, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1) {
            b.a(cVar, j10, function1);
        }
    }

    void a(@qd.l e eVar, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1);

    <P, Q> void c(@qd.l i<? super P, ? extends Q> iVar, P p10, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2);

    @Deprecated(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @ReplaceWith(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    @LowPriorityInOverloadResolution
    @a2
    void d(long j10, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1);

    <P, Q> void h(@qd.l i<? super P, ? extends Q> iVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2);

    <Q> void j(@qd.l g<? extends Q> gVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2);
}