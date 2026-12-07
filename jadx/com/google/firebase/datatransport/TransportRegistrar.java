package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.o0;
import com.google.android.datatransport.cct.a;
import com.google.android.datatransport.m;
import com.google.android.datatransport.runtime.x;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.a0;
import com.google.firebase.components.c;
import com.google.firebase.components.d;
import com.google.firebase.components.q;
import com.google.firebase.platforminfo.h;
import j6.b;
import j6.e;
import j6.f;
import j6.g;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ m a(d dVar) {
        x.f((Context) dVar.get(Context.class));
        return x.c().g(a.f77233j);
    }

    public static /* synthetic */ m b(d dVar) {
        x.f((Context) dVar.get(Context.class));
        return x.c().g(a.f77234k);
    }

    public static /* synthetic */ m c(d dVar) {
        x.f((Context) dVar.get(Context.class));
        return x.c().g(a.f77234k);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @o0
    public List<c<?>> getComponents() {
        c.b bVarH = c.h(m.class);
        bVarH.h("fire-transport");
        bVarH.b(q.m(Context.class));
        bVarH.f(new e());
        c cVarD = bVarH.d();
        c.b bVarF = c.f(new a0(b.class, m.class));
        bVarF.b(q.m(Context.class));
        bVarF.f(new f());
        c cVarD2 = bVarF.d();
        c.b bVarF2 = c.f(new a0(j6.d.class, m.class));
        bVarF2.b(q.m(Context.class));
        bVarF2.f(new g());
        return Arrays.asList(cVarD, cVarD2, bVarF2.d(), h.b("fire-transport", "19.0.0"));
    }
}