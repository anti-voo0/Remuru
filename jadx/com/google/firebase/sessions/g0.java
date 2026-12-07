package com.google.firebase.sessions;

import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionGenerator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u001e\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001d¨\u0006 "}, d2 = {"Lcom/google/firebase/sessions/g0;", "", "Lcom/google/firebase/sessions/n0;", "timeProvider", "Lkotlin/Function0;", "Ljava/util/UUID;", "uuidGenerator", "<init>", "(Lcom/google/firebase/sessions/n0;Lkotlin/jvm/functions/Function0;)V", "", "b", "()Ljava/lang/String;", "Lcom/google/firebase/sessions/b0;", "a", "()Lcom/google/firebase/sessions/b0;", "Lcom/google/firebase/sessions/n0;", "Lkotlin/jvm/functions/Function0;", "c", "Ljava/lang/String;", "firstSessionId", "", "d", "I", "sessionIndex", "<set-?>", "e", "Lcom/google/firebase/sessions/b0;", "currentSession", "", "()Z", "hasGenerateSession", "f", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final b f90285f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n0 f90286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<UUID> f90287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f90288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b0 f90290e;

    /* JADX INFO: compiled from: SessionGenerator.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function0<UUID> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f90291a = new a();

        a() {
            super(0, UUID.class, "randomUUID", "randomUUID()Ljava/util/UUID;", 0);
        }

        public final UUID i() {
            return UUID.randomUUID();
        }

        @Override // kotlin.jvm.functions.Function0
        public UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: SessionGenerator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/google/firebase/sessions/g0$b;", "", "<init>", "()V", "Lcom/google/firebase/sessions/g0;", "a", "()Lcom/google/firebase/sessions/g0;", "instance", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final g0 a() {
            Object objL = com.google.firebase.o.c(com.google.firebase.d.f89331a).l(g0.class);
            Intrinsics.o(objL, "Firebase.app[SessionGenerator::class.java]");
            return (g0) objL;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public g0(@qd.l n0 timeProvider, @qd.l Function0<UUID> uuidGenerator) {
        Intrinsics.p(timeProvider, "timeProvider");
        Intrinsics.p(uuidGenerator, "uuidGenerator");
        this.f90286a = timeProvider;
        this.f90287b = uuidGenerator;
        this.f90288c = b();
        this.f90289d = -1;
    }

    private final String b() {
        String string = this.f90287b.invoke().toString();
        Intrinsics.o(string, "uuidGenerator().toString()");
        String lowerCase = StringsKt.z2(string, "-", "", false, 4, null).toLowerCase(Locale.ROOT);
        Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    @qd.l
    @y5.a
    public final b0 a() {
        int i10 = this.f90289d + 1;
        this.f90289d = i10;
        this.f90290e = new b0(i10 == 0 ? this.f90288c : b(), this.f90288c, this.f90289d, this.f90286a.b());
        return c();
    }

    @qd.l
    public final b0 c() {
        b0 b0Var = this.f90290e;
        if (b0Var != null) {
            return b0Var;
        }
        Intrinsics.S("currentSession");
        throw null;
    }

    public final boolean d() {
        return this.f90290e != null;
    }

    public /* synthetic */ g0(n0 n0Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n0Var, (i10 & 2) != 0 ? a.f90291a : function0);
    }
}