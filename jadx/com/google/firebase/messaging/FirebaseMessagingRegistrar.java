package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.c;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(com.google.firebase.components.a0 a0Var, com.google.firebase.components.d dVar) {
        return new FirebaseMessaging((com.google.firebase.g) dVar.get(com.google.firebase.g.class), (q6.a) dVar.get(q6.a.class), dVar.d(com.google.firebase.platforminfo.i.class), dVar.d(com.google.firebase.heartbeatinfo.k.class), (com.google.firebase.installations.k) dVar.get(com.google.firebase.installations.k.class), dVar.f(a0Var), (o6.d) dVar.get(o6.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<com.google.firebase.components.c<?>> getComponents() {
        final com.google.firebase.components.a0 a0Var = new com.google.firebase.components.a0(j6.d.class, com.google.android.datatransport.m.class);
        c.b bVarH = com.google.firebase.components.c.h(FirebaseMessaging.class);
        bVarH.h("fire-fcm");
        bVarH.b(com.google.firebase.components.q.m(com.google.firebase.g.class));
        bVarH.b(com.google.firebase.components.q.i(q6.a.class));
        bVarH.b(com.google.firebase.components.q.k(com.google.firebase.platforminfo.i.class));
        bVarH.b(com.google.firebase.components.q.k(com.google.firebase.heartbeatinfo.k.class));
        bVarH.b(com.google.firebase.components.q.m(com.google.firebase.installations.k.class));
        bVarH.b(com.google.firebase.components.q.j(a0Var));
        bVarH.b(com.google.firebase.components.q.m(o6.d.class));
        bVarH.f(new com.google.firebase.components.g() { // from class: com.google.firebase.messaging.g0
            @Override // com.google.firebase.components.g
            public final Object a(com.google.firebase.components.d dVar) {
                return FirebaseMessagingRegistrar.a(a0Var, dVar);
            }
        });
        bVarH.c();
        return Arrays.asList(bVarH.d(), com.google.firebase.platforminfo.h.b("fire-fcm", "24.0.1"));
    }
}