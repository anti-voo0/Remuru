package com.google.firebase.crashlytics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirebaseCrashlytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\"\u0015\u0010\u000b\u001a\u00020\u0000*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/google/firebase/crashlytics/i;", "Lkotlin/Function1;", "Lcom/google/firebase/crashlytics/k;", "", "Lkotlin/ExtensionFunctionType;", "init", "b", "(Lcom/google/firebase/crashlytics/i;Lkotlin/jvm/functions/Function1;)V", "Lcom/google/firebase/d;", "a", "(Lcom/google/firebase/d;)Lcom/google/firebase/crashlytics/i;", "crashlytics", "com.google.firebase-firebase-crashlytics"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class j {
    @qd.l
    public static final i a(@qd.l com.google.firebase.d dVar) {
        Intrinsics.p(dVar, "<this>");
        return i.d();
    }

    public static final void b(@qd.l i iVar, @qd.l Function1<? super k, Unit> init) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(init, "init");
        init.invoke(new k(iVar));
    }
}