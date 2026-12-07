package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.metadata.n;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CrashlyticsRemoteConfigListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/firebase/crashlytics/internal/e;", "Lcom/google/firebase/remoteconfig/interop/rollouts/f;", "Lcom/google/firebase/crashlytics/internal/metadata/n;", "userMetadata", "<init>", "(Lcom/google/firebase/crashlytics/internal/metadata/n;)V", "Lcom/google/firebase/remoteconfig/interop/rollouts/e;", "rolloutsState", "", "a", "(Lcom/google/firebase/remoteconfig/interop/rollouts/e;)V", "Lcom/google/firebase/crashlytics/internal/metadata/n;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrashlyticsRemoteConfigListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrashlyticsRemoteConfigListener.kt\ncom/google/firebase/crashlytics/internal/CrashlyticsRemoteConfigListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1549#2:41\n1620#2,3:42\n*S KotlinDebug\n*F\n+ 1 CrashlyticsRemoteConfigListener.kt\ncom/google/firebase/crashlytics/internal/CrashlyticsRemoteConfigListener\n*L\n27#1:41\n27#1:42,3\n*E\n"})
public final class e implements com.google.firebase.remoteconfig.interop.rollouts.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f88655a;

    public e(@qd.l n userMetadata) {
        Intrinsics.p(userMetadata, "userMetadata");
        this.f88655a = userMetadata;
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.f
    public void a(@qd.l com.google.firebase.remoteconfig.interop.rollouts.e rolloutsState) {
        Intrinsics.p(rolloutsState, "rolloutsState");
        n nVar = this.f88655a;
        Set<com.google.firebase.remoteconfig.interop.rollouts.d> setB = rolloutsState.b();
        Intrinsics.o(setB, "rolloutsState.rolloutAssignments");
        Set<com.google.firebase.remoteconfig.interop.rollouts.d> set = setB;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(set, 10));
        for (com.google.firebase.remoteconfig.interop.rollouts.d dVar : set) {
            arrayList.add(com.google.firebase.crashlytics.internal.metadata.i.b(dVar.f(), dVar.d(), dVar.e(), dVar.h(), dVar.g()));
        }
        nVar.r(arrayList);
        g.f88666d.b("Updated Crashlytics Rollout State");
    }
}