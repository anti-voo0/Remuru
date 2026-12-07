package com.google.firebase.installations;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Installations.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\b\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/d;", "Lcom/google/firebase/g;", "app", "Lcom/google/firebase/installations/j;", "b", "(Lcom/google/firebase/d;Lcom/google/firebase/g;)Lcom/google/firebase/installations/j;", "a", "(Lcom/google/firebase/d;)Lcom/google/firebase/installations/j;", "installations", "com.google.firebase-firebase-installations"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class p {
    @qd.l
    public static final j a(@qd.l com.google.firebase.d dVar) {
        Intrinsics.p(dVar, "<this>");
        j jVarU = j.u();
        Intrinsics.o(jVarU, "getInstance()");
        return jVarU;
    }

    @qd.l
    public static final j b(@qd.l com.google.firebase.d dVar, @qd.l com.google.firebase.g app) {
        Intrinsics.p(dVar, "<this>");
        Intrinsics.p(app, "app");
        j jVarV = j.v(app);
        Intrinsics.o(jVarV, "getInstance(app)");
        return jVarV;
    }
}