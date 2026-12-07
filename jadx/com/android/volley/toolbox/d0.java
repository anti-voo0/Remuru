package com.android.volley.toolbox;

import android.content.Context;
import androidx.annotation.o0;
import com.android.volley.toolbox.j;
import java.io.File;

/* JADX INFO: compiled from: Volley.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f72648a = "volley";

    /* JADX INFO: compiled from: Volley.java */
    class a implements j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private File f72649a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f72650b;

        a(Context context) {
            this.f72650b = context;
        }

        @Override // com.android.volley.toolbox.j.d
        public File get() {
            if (this.f72649a == null) {
                this.f72649a = new File(this.f72650b.getCacheDir(), "volley");
            }
            return this.f72649a;
        }
    }

    @o0
    public static com.android.volley.o a(Context context) {
        return c(context, null);
    }

    @o0
    private static com.android.volley.o b(Context context, com.android.volley.j jVar) {
        com.android.volley.o oVar = new com.android.volley.o(new j(new a(context.getApplicationContext())), jVar, 4);
        oVar.o();
        return oVar;
    }

    @o0
    public static com.android.volley.o c(Context context, e eVar) {
        return b(context, eVar == null ? new g((e) new p(null, null)) : new g(eVar));
    }

    @o0
    @Deprecated
    public static com.android.volley.o d(Context context, o oVar) {
        return oVar == null ? c(context, null) : b(context, new g(oVar));
    }
}