package com.google.firebase.sessions;

import android.app.Application;
import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: FirebaseSessions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/google/firebase/sessions/l;", "", "Lcom/google/firebase/g;", "firebaseApp", "Lcom/google/firebase/sessions/settings/f;", "settings", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lcom/google/firebase/sessions/k0;", "lifecycleServiceBinder", "<init>", "(Lcom/google/firebase/g;Lcom/google/firebase/sessions/settings/f;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/sessions/k0;)V", "a", "Lcom/google/firebase/g;", "b", "Lcom/google/firebase/sessions/settings/f;", "c", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.g f90320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final com.google.firebase.sessions.settings.f f90321b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f90319d = "FirebaseSessions";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f90318c = new b();

    /* JADX INFO: compiled from: FirebaseSessions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", i = {}, l = {45, 49}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nFirebaseSessions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseSessions.kt\ncom/google/firebase/sessions/FirebaseSessions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n2624#2,3:83\n*S KotlinDebug\n*F\n+ 1 FirebaseSessions.kt\ncom/google/firebase/sessions/FirebaseSessions$1\n*L\n46#1:83,3\n*E\n"})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90322a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f90324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k0 f90325d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CoroutineContext coroutineContext, k0 k0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f90324c = coroutineContext;
            this.f90325d = k0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(String str, com.google.firebase.p pVar) {
            m0.f90330a.e(null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return l.this.new a(this.f90324c, this.f90325d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        
            if (r5.g(r4) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f90322a;
            if (i10 == 0) {
                ResultKt.n(obj);
                com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f90187a;
                this.f90322a = 1;
                obj = aVar.c(this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                if (l.this.f90321b.d()) {
                    i0 i0Var = new i0(this.f90324c);
                    i0Var.i(this.f90325d);
                    m0.f90330a.e(i0Var);
                    l.this.f90320a.h(new k());
                }
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            Collection collectionValues = ((Map) obj).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((com.google.firebase.sessions.api.b) it.next()).a()) {
                        com.google.firebase.sessions.settings.f fVar = l.this.f90321b;
                        this.f90322a = 2;
                    }
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: FirebaseSessions.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/sessions/l$b;", "", "<init>", "()V", "Lcom/google/firebase/sessions/l;", "a", "()Lcom/google/firebase/sessions/l;", "instance", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final l a() {
            Object objL = com.google.firebase.o.c(com.google.firebase.d.f89331a).l(l.class);
            Intrinsics.o(objL, "Firebase.app[FirebaseSessions::class.java]");
            return (l) objL;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public l(@qd.l com.google.firebase.g firebaseApp, @qd.l com.google.firebase.sessions.settings.f settings, @qd.l CoroutineContext backgroundDispatcher, @qd.l k0 lifecycleServiceBinder) {
        Intrinsics.p(firebaseApp, "firebaseApp");
        Intrinsics.p(settings, "settings");
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.p(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.f90320a = firebaseApp;
        this.f90321b = settings;
        Context applicationContext = firebaseApp.n().getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext.getClass().toString();
        } else {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(m0.f90330a);
            kotlinx.coroutines.k.f(s0.a(backgroundDispatcher), null, null, new a(backgroundDispatcher, lifecycleServiceBinder, null), 3, null);
        }
    }
}