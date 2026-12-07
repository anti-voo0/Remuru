package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.v1;

/* JADX INFO: compiled from: Channels.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a&\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0087@¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aR\u0010\f\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0002\b\nH\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\f\u0010\r\u001a4\u0010\u0010\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\tH\u0086H¢\u0006\u0004\b\u0010\u0010\u0011\u001a&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0013\u0010\u0004\u001a!\u0010\u0016\u001a\u00020\u000e*\u0006\u0012\u0002\b\u00030\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00188\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"", "E", "Lkotlinx/coroutines/channels/l0;", "f", "(Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/g;", "e", "(Lkotlinx/coroutines/channels/l0;)Lkotlinx/coroutines/selects/g;", "R", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Lkotlinx/coroutines/channels/l0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "action", "c", "(Lkotlinx/coroutines/channels/l0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "", "cause", "a", "(Lkotlinx/coroutines/channels/l0;Ljava/lang/Throwable;)V", "", "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/channels/ChannelsKt")
@SourceDebugExtension({"SMAP\nChannels.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,204:1\n94#1,8:205\n160#1:213\n94#1,3:214\n161#1,2:217\n101#1:219\n97#1,3:220\n*S KotlinDebug\n*F\n+ 1 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n160#1:205,8\n192#1:213\n192#1:214,3\n192#1:217,2\n192#1:219\n192#1:220,3\n*E\n"})
final /* synthetic */ class x {

    /* JADX INFO: compiled from: Channels.common.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", i = {0, 0}, l = {org.objectweb.asm.w.V2}, m = "consumeEach", n = {"action", "$this$consume$iv"}, s = {"L$0", "L$1"})
    static final class a<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109312e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109311d = obj;
            this.f109312e |= Integer.MIN_VALUE;
            return x.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Channels.common.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", i = {0, 0}, l = {209}, m = "toList", n = {"$this$toList_u24lambda_u242", "$this$consume$iv$iv"}, s = {"L$1", "L$2"})
    static final class b<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109316d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109317e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109318f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109317e = obj;
            this.f109318f |= Integer.MIN_VALUE;
            return x.g(null, this);
        }
    }

    @PublishedApi
    public static final void a(@qd.l l0<?> l0Var, @qd.m Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = v1.a("Channel was consumed, consumer had failed", th);
            }
        }
        l0Var.d(cancellationExceptionA);
    }

    public static final <E, R> R b(@qd.l l0<? extends E> l0Var, @qd.l Function1<? super l0<? extends E>, ? extends R> function1) {
        try {
            R r10 = (R) function1.invoke(l0Var);
            a(l0Var, null);
            return r10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a(l0Var, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x006b), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x006b), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0057 -> B:25:0x005a). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object c(@qd.l l0<? extends E> l0Var, @qd.l Function1<? super E, Unit> function1, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        l0<? extends E> l0Var2;
        Throwable th;
        r it;
        Function1<? super E, Unit> function12;
        Object objC;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f109312e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f109312e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f109311d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f109312e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                function12 = function1;
                aVar.f109308a = function12;
                aVar.f109309b = l0Var2;
                aVar.f109310c = it;
                aVar.f109312e = 1;
                objC = it.c(aVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (r) aVar.f109310c;
            l0Var2 = (l0) aVar.f109309b;
            Function1<? super E, Unit> function13 = (Function1) aVar.f109308a;
            try {
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    function13.invoke(it.next());
                    function12 = function13;
                    aVar.f109308a = function12;
                    aVar.f109309b = l0Var2;
                    aVar.f109310c = it;
                    aVar.f109312e = 1;
                    objC = it.c(aVar);
                    if (objC != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    function13 = function12;
                    obj = objC;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f107790a;
                        a(l0Var2, null);
                        return unit;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    private static final <E> Object d(l0<? extends E> l0Var, Function1<? super E, Unit> function1, Continuation<? super Unit> continuation) {
        try {
            r<? extends E> it = l0Var.iterator();
            while (((Boolean) it.c(null)).booleanValue()) {
                function1.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            a(l0Var, null);
            return unit;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a(l0Var, th);
                throw th2;
            }
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'onReceiveCatching'")
    public static final /* synthetic */ kotlinx.coroutines.selects.g e(l0 l0Var) {
        Intrinsics.n(l0Var, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.onReceiveOrNull?>");
        return l0Var.s();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in the favour of 'receiveCatching'", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public static final /* synthetic */ Object f(l0 l0Var, Continuation continuation) {
        Intrinsics.n(l0Var, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.receiveOrNull?>");
        return l0Var.E(continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[Catch: all -> 0x0037, TryCatch #2 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0065, B:27:0x006d, B:28:0x0076), top: B:43:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0065, B:27:0x006d, B:28:0x0076), top: B:43:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0062 -> B:25:0x0065). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object g(@qd.l l0<? extends E> l0Var, @qd.l Continuation<? super List<? extends E>> continuation) throws Throwable {
        b bVar;
        l0<? extends E> l0Var2;
        Throwable th;
        List list;
        r it;
        ?? r42;
        Object objC;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f109318f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f109318f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f109317e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f109318f;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                List listJ = CollectionsKt.j();
                list = listJ;
                l0Var2 = l0Var;
                it = l0Var.iterator();
                r42 = listJ;
                bVar.f109313a = list;
                bVar.f109314b = r42;
                bVar.f109315c = l0Var2;
                bVar.f109316d = it;
                bVar.f109318f = 1;
                objC = it.c(bVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (r) bVar.f109316d;
            l0<? extends E> l0Var3 = (l0) bVar.f109315c;
            List list2 = (List) bVar.f109314b;
            List list3 = (List) bVar.f109313a;
            try {
                ResultKt.n(obj);
                ?? r43 = list2;
                List list4 = list3;
                if (!((Boolean) obj).booleanValue()) {
                    r43.add(it.next());
                    l0Var2 = l0Var3;
                    r42 = r43;
                    list = list4;
                    try {
                        bVar.f109313a = list;
                        bVar.f109314b = r42;
                        bVar.f109315c = l0Var2;
                        bVar.f109316d = it;
                        bVar.f109318f = 1;
                        objC = it.c(bVar);
                        if (objC != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        l0Var3 = l0Var2;
                        obj = objC;
                        r43 = r42;
                        list4 = list;
                        if (!((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.f107790a;
                            a(l0Var3, null);
                            return CollectionsKt.b(list4);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            a(l0Var2, th);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                l0Var2 = l0Var3;
                throw th;
            }
        }
    }
}