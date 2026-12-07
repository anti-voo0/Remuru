package com.google.firebase.crashlytics.internal.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.material3.ob;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.a0;
import com.google.firebase.crashlytics.internal.common.b0;
import com.google.firebase.crashlytics.internal.common.f0;
import com.google.firebase.crashlytics.internal.common.w0;
import com.google.firebase.crashlytics.internal.common.z;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f89283j = "existing_instance_identifier";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f89284k = "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f89285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f89286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f89287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z f89288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.a f89289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f89290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a0 f89291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicReference<d> f89292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference<TaskCompletionSource<d>> f89293i;

    /* JADX INFO: compiled from: SettingsController.java */
    class a implements SuccessContinuation<Void, Void> {
        a() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> then(@q0 Void r52) throws Exception {
            JSONObject jSONObjectA = f.this.f89290f.a(f.this.f89286b, true);
            if (jSONObjectA != null) {
                d dVarB = f.this.f89287c.b(jSONObjectA);
                f.this.f89289e.c(dVarB.f89272c, jSONObjectA);
                f.this.q(jSONObjectA, "Loaded settings: ");
                f fVar = f.this;
                f.h(fVar, fVar.f89286b.f89325f);
                f.this.f89292h.set(dVarB);
                ((TaskCompletionSource) f.this.f89293i.get()).trySetResult(dVarB);
            }
            return Tasks.forResult(null);
        }
    }

    f(Context context, k kVar, z zVar, h hVar, com.google.firebase.crashlytics.internal.settings.a aVar, l lVar, a0 a0Var) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f89292h = atomicReference;
        this.f89293i = new AtomicReference<>(new TaskCompletionSource());
        this.f89285a = context;
        this.f89286b = kVar;
        this.f89288d = zVar;
        this.f89287c = hVar;
        this.f89289e = aVar;
        this.f89290f = lVar;
        this.f89291g = a0Var;
        atomicReference.set(b.b(zVar));
    }

    static /* synthetic */ boolean h(f fVar, String str) {
        fVar.r(str);
        return true;
    }

    public static f l(Context context, String str, f0 f0Var, g6.b bVar, String str2, String str3, com.google.firebase.crashlytics.internal.persistence.g gVar, a0 a0Var) {
        String strG = f0Var.g();
        w0 w0Var = new w0();
        return new f(context, new k(str, f0Var.h(), f0Var.i(), f0Var.j(), f0Var, com.google.firebase.crashlytics.internal.common.k.h(com.google.firebase.crashlytics.internal.common.k.n(context), str, str3, str2), str3, str2, b0.b(strG).c()), w0Var, new h(w0Var), new com.google.firebase.crashlytics.internal.settings.a(gVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), a0Var);
    }

    private d m(e eVar) {
        d dVar = null;
        try {
            if (!e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                JSONObject jSONObjectB = this.f89289e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.f89287c.b(jSONObjectB);
                    if (dVarB == null) {
                        com.google.firebase.crashlytics.internal.g.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.f89288d.a();
                    if (!e.IGNORE_CACHE_EXPIRATION.equals(eVar) && dVarB.a(jA)) {
                        com.google.firebase.crashlytics.internal.g.f().k("Cached settings have expired.");
                        return null;
                    }
                    try {
                        com.google.firebase.crashlytics.internal.g.f().k("Returning cached settings.");
                        return dVarB;
                    } catch (Exception e10) {
                        e = e10;
                        dVar = dVarB;
                        com.google.firebase.crashlytics.internal.g.f().e("Failed to get cached settings", e);
                        return dVar;
                    }
                }
                com.google.firebase.crashlytics.internal.g.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    private String n() {
        return com.google.firebase.crashlytics.internal.common.k.r(this.f89285a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) throws JSONException {
        com.google.firebase.crashlytics.internal.g gVarF = com.google.firebase.crashlytics.internal.g.f();
        StringBuilder sbA = ob.a(str);
        sbA.append(jSONObject.toString());
        gVarF.b(sbA.toString());
    }

    @SuppressLint({"CommitPrefEdits"})
    private boolean r(String str) {
        SharedPreferences.Editor editorEdit = com.google.firebase.crashlytics.internal.common.k.r(this.f89285a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.j
    public d a() {
        return this.f89292h.get();
    }

    @Override // com.google.firebase.crashlytics.internal.settings.j
    public Task<d> b() {
        return this.f89293i.get().getTask();
    }

    boolean k() {
        return !n().equals(this.f89286b.f89325f);
    }

    public Task<Void> o(e eVar, Executor executor) {
        d dVarM;
        if (!k() && (dVarM = m(eVar)) != null) {
            this.f89292h.set(dVarM);
            this.f89293i.get().trySetResult(dVarM);
            return Tasks.forResult(null);
        }
        d dVarM2 = m(e.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.f89292h.set(dVarM2);
            this.f89293i.get().trySetResult(dVarM2);
        }
        return this.f89291g.k(executor).onSuccessTask(executor, new a());
    }

    public Task<Void> p(Executor executor) {
        return o(e.USE_CACHE, executor);
    }
}