package com.google.android.material.color;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.util.Map;
import k5.a;

/* JADX INFO: compiled from: ResourcesLoaderColorResourcesOverride.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(api = 30)
class v implements l {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ResourcesLoaderColorResourcesOverride.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final v f78991a = new v();

        private b() {
        }
    }

    private v() {
    }

    static l c() {
        return b.f78991a;
    }

    @Override // com.google.android.material.color.l
    @o0
    public Context a(Context context, Map<Integer, Integer> map) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, a.n.I8);
        contextThemeWrapper.applyOverrideConfiguration(new Configuration());
        return x.a(contextThemeWrapper, map) ? contextThemeWrapper : context;
    }

    @Override // com.google.android.material.color.l
    public boolean b(Context context, Map<Integer, Integer> map) {
        if (!x.a(context, map)) {
            return false;
        }
        y.a(context, a.n.I8);
        return true;
    }

    v(a aVar) {
    }
}