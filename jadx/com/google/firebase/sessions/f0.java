package com.google.firebase.sessions;

import com.google.firebase.sessions.api.b;
import com.google.firebase.sessions.t;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: SessionFirelogPublisher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u001aB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/google/firebase/sessions/f0;", "Lcom/google/firebase/sessions/e0;", "Lcom/google/firebase/g;", "firebaseApp", "Lcom/google/firebase/installations/k;", "firebaseInstallations", "Lcom/google/firebase/sessions/settings/f;", "sessionSettings", "Lcom/google/firebase/sessions/i;", "eventGDTLogger", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "<init>", "(Lcom/google/firebase/g;Lcom/google/firebase/installations/k;Lcom/google/firebase/sessions/settings/f;Lcom/google/firebase/sessions/i;Lkotlin/coroutines/CoroutineContext;)V", "Lcom/google/firebase/sessions/c0;", "sessionEvent", "", "g", "(Lcom/google/firebase/sessions/c0;)V", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "()Z", "Lcom/google/firebase/sessions/b0;", "sessionDetails", "a", "(Lcom/google/firebase/sessions/b0;)V", "b", "Lcom/google/firebase/g;", "c", "Lcom/google/firebase/installations/k;", "d", "Lcom/google/firebase/sessions/settings/f;", "e", "Lcom/google/firebase/sessions/i;", "f", "Lkotlin/coroutines/CoroutineContext;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f0 implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.g f90266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.installations.k f90267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.sessions.settings.f f90268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final i f90269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f90270f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final String f90264h = "SessionFirelogPublisher";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f90263g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final double f90265i = Math.random();

    /* JADX INFO: compiled from: SessionFirelogPublisher.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/firebase/sessions/f0$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "randomValueForSampling", "D", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SessionFirelogPublisher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", i = {2}, l = {63, 64, org.objectweb.asm.d0.f117362r}, m = "invokeSuspend", n = {"installationId"}, s = {"L$0"})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f90272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f90273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f90274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f90275e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f90276f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f90277g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b0 f90279i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b0 b0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f90279i = b0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return f0.this.new b(this.f90279i, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            t tVar;
            f0 f0Var;
            Object objC;
            com.google.firebase.g gVar;
            b0 b0Var;
            d0 d0Var;
            com.google.firebase.sessions.settings.f fVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f90277g;
            if (i10 == 0) {
                ResultKt.n(obj);
                f0 f0Var2 = f0.this;
                this.f90277g = 1;
                obj = f0Var2.i(this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.google.firebase.sessions.settings.f fVar2 = (com.google.firebase.sessions.settings.f) this.f90276f;
                    b0 b0Var2 = (b0) this.f90275e;
                    com.google.firebase.g gVar2 = (com.google.firebase.g) this.f90274d;
                    d0 d0Var2 = (d0) this.f90273c;
                    f0Var = (f0) this.f90272b;
                    tVar = (t) this.f90271a;
                    ResultKt.n(obj);
                    fVar = fVar2;
                    d0Var = d0Var2;
                    b0Var = b0Var2;
                    gVar = gVar2;
                    f0 f0Var3 = f0Var;
                    Map<b.a, ? extends com.google.firebase.sessions.api.b> map = (Map) obj;
                    t tVar2 = tVar;
                    f0Var3.g(d0Var.a(gVar, b0Var, fVar, map, tVar2.b(), tVar2.a()));
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
                tVar = (t) obj;
                f0Var = f0.this;
                d0 d0Var3 = d0.f90256a;
                com.google.firebase.g gVar3 = f0Var.f90266b;
                b0 b0Var3 = this.f90279i;
                com.google.firebase.sessions.settings.f fVar3 = f0.this.f90268d;
                com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f90187a;
                this.f90271a = tVar;
                this.f90272b = f0Var;
                this.f90273c = d0Var3;
                this.f90274d = gVar3;
                this.f90275e = b0Var3;
                this.f90276f = fVar3;
                this.f90277g = 3;
                objC = aVar.c(this);
                if (objC != coroutineSingletons) {
                    gVar = gVar3;
                    obj = objC;
                    b0Var = b0Var3;
                    d0Var = d0Var3;
                    fVar = fVar3;
                    f0 f0Var32 = f0Var;
                    Map<b.a, ? extends com.google.firebase.sessions.api.b> map2 = (Map) obj;
                    t tVar22 = tVar;
                    f0Var32.g(d0Var.a(gVar, b0Var, fVar, map2, tVar22.b(), tVar22.a()));
                    return Unit.f107790a;
                }
                return coroutineSingletons;
            }
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
                t.a aVar2 = t.f90417c;
                com.google.firebase.installations.k kVar = f0.this.f90267c;
                this.f90277g = 2;
                obj = aVar2.a(kVar, this);
                if (obj != coroutineSingletons) {
                    tVar = (t) obj;
                    f0Var = f0.this;
                    d0 d0Var32 = d0.f90256a;
                    com.google.firebase.g gVar32 = f0Var.f90266b;
                    b0 b0Var32 = this.f90279i;
                    com.google.firebase.sessions.settings.f fVar32 = f0.this.f90268d;
                    com.google.firebase.sessions.api.a aVar3 = com.google.firebase.sessions.api.a.f90187a;
                    this.f90271a = tVar;
                    this.f90272b = f0Var;
                    this.f90273c = d0Var32;
                    this.f90274d = gVar32;
                    this.f90275e = b0Var32;
                    this.f90276f = fVar32;
                    this.f90277g = 3;
                    objC = aVar3.c(this);
                    if (objC != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SessionFirelogPublisher.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", i = {0}, l = {org.objectweb.asm.w.G1}, m = "shouldLogSession", n = {"this"}, s = {"L$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f90280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f90281b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f90283d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f90281b = obj;
            this.f90283d |= Integer.MIN_VALUE;
            return f0.this.i(this);
        }
    }

    public f0(@qd.l com.google.firebase.g firebaseApp, @qd.l com.google.firebase.installations.k firebaseInstallations, @qd.l com.google.firebase.sessions.settings.f sessionSettings, @qd.l i eventGDTLogger, @qd.l CoroutineContext backgroundDispatcher) {
        Intrinsics.p(firebaseApp, "firebaseApp");
        Intrinsics.p(firebaseInstallations, "firebaseInstallations");
        Intrinsics.p(sessionSettings, "sessionSettings");
        Intrinsics.p(eventGDTLogger, "eventGDTLogger");
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        this.f90266b = firebaseApp;
        this.f90267c = firebaseInstallations;
        this.f90268d = sessionSettings;
        this.f90269e = eventGDTLogger;
        this.f90270f = backgroundDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(c0 c0Var) {
        try {
            this.f90269e.a(c0Var);
            c0Var.h().getClass();
        } catch (RuntimeException unused) {
        }
    }

    private final boolean h() {
        return f90265i <= this.f90268d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Continuation<? super Boolean> continuation) {
        c cVar;
        f0 f0Var;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f90283d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f90283d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f90281b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f90283d;
        if (i11 == 0) {
            ResultKt.n(obj);
            com.google.firebase.sessions.settings.f fVar = this.f90268d;
            cVar.f90280a = this;
            cVar.f90283d = 1;
            if (fVar.g(cVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f0Var = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f0Var = (f0) cVar.f90280a;
            ResultKt.n(obj);
        }
        return !f0Var.f90268d.d() ? Boolean.FALSE : !f0Var.h() ? Boolean.FALSE : Boolean.TRUE;
    }

    @Override // com.google.firebase.sessions.e0
    public void a(@qd.l b0 sessionDetails) {
        Intrinsics.p(sessionDetails, "sessionDetails");
        kotlinx.coroutines.k.f(s0.a(this.f90270f), null, null, new b(sessionDetails, null), 3, null);
    }
}