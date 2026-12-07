package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.a0;
import com.google.firebase.components.c;
import com.google.firebase.concurrent.y;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static k a(com.google.firebase.components.d dVar) {
        return new j((com.google.firebase.g) dVar.get(com.google.firebase.g.class), dVar.d(com.google.firebase.heartbeatinfo.j.class), (ExecutorService) dVar.i(new a0(e6.a.class, ExecutorService.class)), y.h((Executor) dVar.i(new a0(e6.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.c<?>> getComponents() {
        c.b bVarH = com.google.firebase.components.c.h(k.class);
        bVarH.h("fire-installations");
        bVarH.b(com.google.firebase.components.q.m(com.google.firebase.g.class));
        bVarH.b(com.google.firebase.components.q.k(com.google.firebase.heartbeatinfo.j.class));
        bVarH.b(com.google.firebase.components.q.l(new a0(e6.a.class, ExecutorService.class)));
        bVarH.b(com.google.firebase.components.q.l(new a0(e6.b.class, Executor.class)));
        bVarH.f(new l());
        return Arrays.asList(bVarH.d(), com.google.firebase.heartbeatinfo.i.a(), com.google.firebase.platforminfo.h.b("fire-installations", "18.0.0"));
    }
}