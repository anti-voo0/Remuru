package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.o0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.c;
import com.google.firebase.components.q;
import com.google.firebase.platforminfo.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    @o0
    @KeepForSdk
    public List<com.google.firebase.components.c<?>> getComponents() {
        c.b bVarH = com.google.firebase.components.c.h(com.google.firebase.analytics.connector.a.class);
        bVarH.b(q.m(com.google.firebase.g.class));
        bVarH.b(q.m(Context.class));
        bVarH.b(q.m(o6.d.class));
        bVarH.f(new b());
        bVarH.e();
        return Arrays.asList(bVarH.d(), h.b("fire-analytics", "22.1.0"));
    }
}