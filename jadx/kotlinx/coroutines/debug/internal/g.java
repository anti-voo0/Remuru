package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: DebugCoroutineInfoImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B%\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ$\u0010\u0012\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u000b0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0082P¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b/\u0010%R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b$\u00100R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8F¢\u0006\u0006\u001a\u0004\b1\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001dR(\u00109\u001a\u0004\u0018\u00010\u000f2\b\u00104\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006:"}, d2 = {"Lkotlinx/coroutines/debug/internal/g;", "", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/debug/internal/q;", "creationStackBottom", "", "sequenceNumber", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/debug/internal/q;J)V", "", "Ljava/lang/StackTraceElement;", "b", "()Ljava/util/List;", "Lkotlin/sequences/SequenceScope;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "frame", "", "k", "(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "state", "Lkotlin/coroutines/Continuation;", "", "shouldBeMatched", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;Z)V", "h", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/debug/internal/q;", "d", "()Lkotlinx/coroutines/debug/internal/q;", "J", "Ljava/lang/ref/WeakReference;", "c", "Ljava/lang/ref/WeakReference;", "_context", "_state", "Ljava/lang/String;", "", "I", "unmatchedResume", "Ljava/lang/Thread;", "lastObservedThread", "Ljava/lang/Thread;", "_lastObservedFrame", "()Lkotlin/coroutines/CoroutineContext;", "e", "creationStackTrace", "g", "value", "f", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "i", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "lastObservedFrame", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nDebugCoroutineInfoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugCoroutineInfoImpl.kt\nkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class g {

    @qd.m
    @JvmField
    public volatile WeakReference<CoroutineStackFrame> _lastObservedFrame;

    @qd.l
    @JvmField
    public volatile String _state = "CREATED";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final q f109358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public final long f109359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final WeakReference<CoroutineContext> f109360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f109361d;

    @qd.m
    @JvmField
    public volatile Thread lastObservedThread;

    /* JADX INFO: compiled from: DebugCoroutineInfoImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/lang/StackTraceElement;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$creationStackTrace$1", f = "DebugCoroutineInfoImpl.kt", i = {}, l = {w.Y2}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super StackTraceElement>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f109363c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q f109365e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q qVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f109365e = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = g.this.new a(this.f109365e, continuation);
            aVar.f109363c = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109362b;
            if (i10 == 0) {
                ResultKt.n(obj);
                SequenceScope sequenceScope = (SequenceScope) this.f109363c;
                g gVar = g.this;
                CoroutineStackFrame callerFrame = this.f109365e.getCallerFrame();
                this.f109362b = 1;
                if (gVar.k(sequenceScope, callerFrame, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super StackTraceElement> sequenceScope, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DebugCoroutineInfoImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", f = "DebugCoroutineInfoImpl.kt", i = {0, 0}, l = {w.f117656d3}, m = "yieldFrames", n = {"$this$yieldFrames", "frame"}, s = {"L$0", "L$1"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109369d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109371f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109369d = obj;
            this.f109371f |= Integer.MIN_VALUE;
            return g.this.k(null, null, this);
        }
    }

    public g(@qd.m CoroutineContext coroutineContext, @qd.m q qVar, long j10) {
        this.f109358a = qVar;
        this.f109359b = j10;
        this.f109360c = new WeakReference<>(coroutineContext);
    }

    private final List<StackTraceElement> b() {
        q qVar = this.f109358a;
        return qVar == null ? EmptyList.f107855a : SequencesKt.I3(SequencesKt.b(new a(qVar, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0049 -> B:25:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005a -> B:24:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(SequenceScope<? super StackTraceElement> sequenceScope, CoroutineStackFrame coroutineStackFrame, Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        CoroutineStackFrame callerFrame;
        g gVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f109371f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f109371f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f109369d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f109371f;
        if (i11 == 0) {
            ResultKt.n(obj);
            callerFrame = coroutineStackFrame;
            gVar = this;
            if (callerFrame == null) {
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g gVar2 = (g) bVar.f109368c;
            CoroutineStackFrame coroutineStackFrame2 = (CoroutineStackFrame) bVar.f109367b;
            SequenceScope<? super StackTraceElement> sequenceScope2 = (SequenceScope) bVar.f109366a;
            ResultKt.n(obj);
            callerFrame = coroutineStackFrame2;
            gVar = gVar2;
            sequenceScope = sequenceScope2;
            callerFrame = callerFrame.getCallerFrame();
            if (callerFrame == null) {
                return Unit.f107790a;
            }
            if (callerFrame == null) {
                StackTraceElement stackTraceElement = callerFrame.getStackTraceElement();
                if (stackTraceElement != null) {
                    bVar.f109366a = sequenceScope;
                    bVar.f109367b = callerFrame;
                    bVar.f109368c = gVar;
                    bVar.f109371f = 1;
                    if (sequenceScope.a(stackTraceElement, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    sequenceScope2 = sequenceScope;
                    gVar2 = gVar;
                    coroutineStackFrame2 = callerFrame;
                    callerFrame = coroutineStackFrame2;
                    gVar = gVar2;
                    sequenceScope = sequenceScope2;
                }
                callerFrame = callerFrame.getCallerFrame();
                if (callerFrame == null) {
                }
                if (callerFrame == null) {
                    return Unit.f107790a;
                }
            }
        }
    }

    @qd.m
    public final CoroutineContext c() {
        return this.f109360c.get();
    }

    @qd.m
    public final q d() {
        return this.f109358a;
    }

    @qd.l
    public final List<StackTraceElement> e() {
        return b();
    }

    @qd.m
    public final CoroutineStackFrame f() {
        WeakReference<CoroutineStackFrame> weakReference = this._lastObservedFrame;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @qd.l
    public final String g() {
        return this._state;
    }

    @qd.l
    public final List<StackTraceElement> h() {
        CoroutineStackFrame coroutineStackFrameF = f();
        if (coroutineStackFrameF == null) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        while (coroutineStackFrameF != null) {
            StackTraceElement stackTraceElement = coroutineStackFrameF.getStackTraceElement();
            if (stackTraceElement != null) {
                arrayList.add(stackTraceElement);
            }
            coroutineStackFrameF = coroutineStackFrameF.getCallerFrame();
        }
        return arrayList;
    }

    public final void i(@qd.m CoroutineStackFrame coroutineStackFrame) {
        this._lastObservedFrame = coroutineStackFrame != null ? new WeakReference<>(coroutineStackFrame) : null;
    }

    public final synchronized void j(@qd.l String str, @qd.l Continuation<?> continuation, boolean z10) {
        try {
            if (Intrinsics.g(this._state, "RUNNING") && Intrinsics.g(str, "RUNNING") && z10) {
                this.f109361d++;
            } else if (this.f109361d > 0 && Intrinsics.g(str, "SUSPENDED")) {
                this.f109361d--;
                return;
            }
            if (Intrinsics.g(this._state, str) && Intrinsics.g(str, "SUSPENDED") && f() != null) {
                return;
            }
            this._state = str;
            i(continuation instanceof CoroutineStackFrame ? (CoroutineStackFrame) continuation : null);
            this.lastObservedThread = Intrinsics.g(str, "RUNNING") ? Thread.currentThread() : null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @qd.l
    public String toString() {
        return "DebugCoroutineInfo(state=" + this._state + ",context=" + c() + ')';
    }
}