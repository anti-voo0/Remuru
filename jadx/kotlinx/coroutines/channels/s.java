package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.t;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aR\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\b\u0010\t\u001aV\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0002H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\r\u0010\t\u001aX\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\u0002H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u000e\u0010\t\u001aX\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\u0002H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u000f\u0010\t\u001aE\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\u0004\b\u0000\u0010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"T", "Lkotlinx/coroutines/channels/t;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "exception", "onFailure", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "value", "", "action", "h", "g", "f", "E", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "onUndeliveredElement", "Lkotlinx/coroutines/channels/p;", "b", "(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/channels/p;", "a", "(I)Lkotlinx/coroutines/channels/p;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ p a(int i10) {
        return d(i10, null, null, 6, null);
    }

    @qd.l
    public static final <E> p<E> b(int i10, @qd.l j jVar, @qd.m Function1<? super E, Unit> function1) {
        if (i10 == -2) {
            return jVar == j.SUSPEND ? new n(p.f109274a2.a(), function1) : new d0(1, jVar, function1);
        }
        if (i10 != -1) {
            return i10 != 0 ? i10 != Integer.MAX_VALUE ? jVar == j.SUSPEND ? new n(i10, function1) : new d0(i10, jVar, function1) : new n(Integer.MAX_VALUE, function1) : jVar == j.SUSPEND ? new n(0, function1) : new d0(1, jVar, function1);
        }
        if (jVar == j.SUSPEND) {
            return new d0(1, j.DROP_OLDEST, function1);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ p c(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a(i10);
    }

    public static /* synthetic */ p d(int i10, j jVar, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            jVar = j.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return b(i10, jVar, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T e(@qd.l Object obj, @qd.l Function1<? super Throwable, ? extends T> function1) {
        return obj instanceof t.c ? (T) function1.invoke(t.f(obj)) : obj;
    }

    @qd.l
    public static final <T> Object f(@qd.l Object obj, @qd.l Function1<? super Throwable, Unit> function1) {
        if (obj instanceof t.a) {
            function1.invoke(t.f(obj));
        }
        return obj;
    }

    @qd.l
    public static final <T> Object g(@qd.l Object obj, @qd.l Function1<? super Throwable, Unit> function1) {
        if (obj instanceof t.c) {
            function1.invoke(t.f(obj));
        }
        return obj;
    }

    @qd.l
    public static final <T> Object h(@qd.l Object obj, @qd.l Function1<? super T, Unit> function1) {
        if (!(obj instanceof t.c)) {
            function1.invoke(obj);
        }
        return obj;
    }
}