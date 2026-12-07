package kotlinx.coroutines.channels;

import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0004\u001a\u00020\u0003H¦B¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000H\u0097@¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\u0007\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/channels/r;", "E", "", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "next", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface r<E> {

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: kotlinx.coroutines.channels.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Channel.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", i = {0}, l = {v.e.f39439r}, m = "next", n = {"$this"}, s = {"L$0"})
        static final class C1162a<E> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109291a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f109292b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f109293c;

            C1162a(Continuation<? super C1162a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f109292b = obj;
                this.f109293c |= Integer.MIN_VALUE;
                return a.a(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object a(r rVar, Continuation continuation) throws Throwable {
            C1162a c1162a;
            if (continuation instanceof C1162a) {
                c1162a = (C1162a) continuation;
                int i10 = c1162a.f109293c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1162a.f109293c = i10 - Integer.MIN_VALUE;
                } else {
                    c1162a = new C1162a(continuation);
                }
            }
            Object objC = c1162a.f109292b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c1162a.f109293c;
            if (i11 == 0) {
                ResultKt.n(objC);
                c1162a.f109291a = rVar;
                c1162a.f109293c = 1;
                objC = rVar.c(c1162a);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (r) c1162a.f109291a;
                ResultKt.n(objC);
            }
            if (((Boolean) objC).booleanValue()) {
                return rVar.next();
            }
            throw new ClosedReceiveChannelException("Channel was closed");
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    @JvmName(name = "next")
    /* synthetic */ Object a(Continuation continuation);

    @qd.m
    Object c(@qd.l Continuation<? super Boolean> continuation);

    E next();
}