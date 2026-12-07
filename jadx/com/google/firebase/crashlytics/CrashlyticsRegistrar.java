package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.c;
import com.google.firebase.components.q;
import com.google.firebase.sessions.api.b;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88372a = "fire-cls";

    static {
        com.google.firebase.sessions.api.a.a(b.a.CRASHLYTICS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i b(com.google.firebase.components.d dVar) {
        return i.e((com.google.firebase.g) dVar.get(com.google.firebase.g.class), (com.google.firebase.installations.k) dVar.get(com.google.firebase.installations.k.class), dVar.j(com.google.firebase.crashlytics.internal.a.class), dVar.j(com.google.firebase.analytics.connector.a.class), dVar.j(b7.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.c<?>> getComponents() {
        c.b bVarH = com.google.firebase.components.c.h(i.class);
        bVarH.h("fire-cls");
        bVarH.b(q.m(com.google.firebase.g.class));
        bVarH.b(q.m(com.google.firebase.installations.k.class));
        bVarH.b(q.b(com.google.firebase.crashlytics.internal.a.class));
        bVarH.b(q.b(com.google.firebase.analytics.connector.a.class));
        bVarH.b(q.b(b7.a.class));
        bVarH.f(new com.google.firebase.components.g() { // from class: com.google.firebase.crashlytics.g
            @Override // com.google.firebase.components.g
            public final Object a(com.google.firebase.components.d dVar) {
                return this.f88390a.b(dVar);
            }
        });
        bVarH.e();
        return Arrays.asList(bVarH.d(), com.google.firebase.platforminfo.h.b("fire-cls", "19.0.3"));
    }
}