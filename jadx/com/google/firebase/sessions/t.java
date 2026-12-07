package com.google.firebase.sessions;

import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstallationId.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0007B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/t;", "", "", "fid", "authToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f90419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f90420b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f90418d = "InstallationId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f90417c = new a();

    /* JADX INFO: compiled from: InstallationId.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/t$a;", "", "<init>", "()V", "Lcom/google/firebase/installations/k;", "firebaseInstallations", "Lcom/google/firebase/sessions/t;", "a", "(Lcom/google/firebase/installations/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: com.google.firebase.sessions.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InstallationId.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", i = {0, 1}, l = {32, 40}, m = "create", n = {"firebaseInstallations", "authToken"}, s = {"L$0", "L$0"})
        static final class C0977a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f90421a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f90422b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f90424d;

            C0977a(Continuation<? super C0977a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f90422b = obj;
                this.f90424d |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        private a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
        
            if (r9 == r1) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r8v0, types: [com.google.firebase.installations.k, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v15 */
        /* JADX WARN: Type inference failed for: r8v16 */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v3, types: [com.google.firebase.installations.k] */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@qd.l com.google.firebase.installations.k kVar, @qd.l Continuation<? super t> continuation) {
            C0977a c0977a;
            ?? r92;
            String str;
            if (continuation instanceof C0977a) {
                c0977a = (C0977a) continuation;
                int i10 = c0977a.f90424d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0977a.f90424d = i10 - Integer.MIN_VALUE;
                } else {
                    c0977a = new C0977a(continuation);
                }
            }
            Object objM = c0977a.f90422b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0977a.f90424d;
            String str2 = "";
            try {
                try {
                } catch (Exception unused) {
                    r92 = kVar;
                    str = "";
                }
            } catch (Exception unused2) {
            }
            if (i11 == 0) {
                ResultKt.n(objM);
                Task taskB = kVar.b(false);
                Intrinsics.o(taskB, "firebaseInstallations.getToken(false)");
                c0977a.f90421a = kVar;
                c0977a.f90424d = 1;
                objM = kotlinx.coroutines.tasks.e.m(taskB, c0977a);
                kVar = kVar;
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str3 = (String) c0977a.f90421a;
                    ResultKt.n(objM);
                    kVar = str3;
                    Intrinsics.o(objM, "{\n          firebaseInst…ions.id.await()\n        }");
                    str2 = (String) objM;
                    return new t(str2, kVar, null);
                }
                com.google.firebase.installations.k kVar2 = (com.google.firebase.installations.k) c0977a.f90421a;
                ResultKt.n(objM);
                kVar = kVar2;
            }
            String strB = ((com.google.firebase.installations.o) objM).b();
            Intrinsics.o(strB, "{\n          firebaseInst…).await().token\n        }");
            r92 = kVar;
            str = strB;
            Task id2 = r92.getId();
            Intrinsics.o(id2, "firebaseInstallations.id");
            c0977a.f90421a = str;
            c0977a.f90424d = 2;
            objM = kotlinx.coroutines.tasks.e.m(id2, c0977a);
            kVar = str;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ t(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @qd.l
    public final String a() {
        return this.f90420b;
    }

    @qd.l
    public final String b() {
        return this.f90419a;
    }

    private t(String str, String str2) {
        this.f90419a = str;
        this.f90420b = str2;
    }
}