package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.internal.a1;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u0004*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/p;", "E", "Lkotlinx/coroutines/channels/m0;", "Lkotlinx/coroutines/channels/l0;", "a2", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface p<E> extends m0<E>, l0<E> {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final int f109275b2 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final int f109276c2 = 0;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final int f109277d2 = -1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    public static final int f109278e2 = -2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final int f109279f2 = -3;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    @qd.l
    public static final String f109280g2 = "kotlinx.coroutines.channels.defaultBuffer";

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    @qd.l
    public static final b f109274a2 = b.f109281a;

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @qd.l
        public static <E> kotlinx.coroutines.selects.g<E> b(@qd.l p<E> pVar) {
            return l0.a.d(pVar);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean c(@qd.l p<E> pVar, E e10) {
            return m0.a.c(pVar, e10);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
        @qd.m
        public static <E> E d(@qd.l p<E> pVar) {
            return (E) l0.a.h(pVar);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
        @LowPriorityInOverloadResolution
        @qd.m
        public static <E> Object e(@qd.l p<E> pVar, @qd.l Continuation<? super E> continuation) {
            return l0.a.i(pVar, continuation);
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/channels/p$b;", "", "<init>", "()V", "", "b", "I", "UNLIMITED", "c", "RENDEZVOUS", "d", "CONFLATED", "e", "BUFFERED", "f", "OPTIONAL_CHANNEL", "", "g", "Ljava/lang/String;", "DEFAULT_BUFFER_PROPERTY_NAME", "h", "a", "()I", "CHANNEL_DEFAULT_CAPACITY", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f109282b = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f109283c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f109284d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f109285e = -2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f109286f = -3;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        public static final String f109287g = "kotlinx.coroutines.channels.defaultBuffer";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f109281a = new b();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f109288h = a1.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private b() {
        }

        public final int a() {
            return f109288h;
        }
    }
}