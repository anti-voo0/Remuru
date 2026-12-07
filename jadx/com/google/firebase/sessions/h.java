package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: EventGDTLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/google/firebase/sessions/h;", "Lcom/google/firebase/sessions/i;", "Lr6/b;", "Lcom/google/android/datatransport/m;", "transportFactoryProvider", "<init>", "(Lr6/b;)V", "Lcom/google/firebase/sessions/c0;", "value", "", "c", "(Lcom/google/firebase/sessions/c0;)[B", "sessionEvent", "", "a", "(Lcom/google/firebase/sessions/c0;)V", "Lr6/b;", "b", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r6.b<com.google.android.datatransport.m> f90295a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f90293c = "EventGDTLogger";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f90294d = "FIREBASE_APPQUALITY_SESSION";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f90292b = new a();

    /* JADX INFO: compiled from: EventGDTLogger.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/google/firebase/sessions/h$a;", "", "<init>", "()V", "", "AQS_LOG_SOURCE", "Ljava/lang/String;", "TAG", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public h(@qd.l r6.b<com.google.android.datatransport.m> transportFactoryProvider) {
        Intrinsics.p(transportFactoryProvider, "transportFactoryProvider");
        this.f90295a = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] c(c0 c0Var) {
        String strA = d0.f90256a.d().a(c0Var);
        Intrinsics.o(strA, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)");
        byte[] bytes = strA.getBytes(Charsets.f108688b);
        Intrinsics.o(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.i
    public void a(@qd.l c0 sessionEvent) {
        Intrinsics.p(sessionEvent, "sessionEvent");
        this.f90295a.get().b("FIREBASE_APPQUALITY_SESSION", c0.class, com.google.android.datatransport.e.b("json"), new com.google.android.datatransport.k() { // from class: com.google.firebase.sessions.g
            @Override // com.google.android.datatransport.k
            public final Object apply(Object obj) {
                return this.f90284a.c((c0) obj);
            }
        }).b(com.google.android.datatransport.f.j(sessionEvent));
    }
}