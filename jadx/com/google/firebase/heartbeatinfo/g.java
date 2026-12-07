package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.core.os.t0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.a0;
import com.google.firebase.components.c;
import com.google.firebase.components.q;
import com.google.firebase.heartbeatinfo.k;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: classes5.dex */
public class g implements j, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r6.b<l> f89412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f89413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r6.b<com.google.firebase.platforminfo.i> f89414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<h> f89415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f89416e;

    private g(final Context context, final String str, Set<h> set, r6.b<com.google.firebase.platforminfo.i> bVar, Executor executor) {
        this((r6.b<l>) new r6.b() { // from class: com.google.firebase.heartbeatinfo.c
            @Override // r6.b
            public final Object get() {
                return new l(context, str);
            }
        }, set, executor, bVar, context);
    }

    public static /* synthetic */ String c(g gVar) {
        String string;
        synchronized (gVar) {
            try {
                l lVar = gVar.f89412a.get();
                List<m> listC = lVar.c();
                lVar.b();
                JSONArray jSONArray = new JSONArray();
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) listC;
                    if (i10 < arrayList.size()) {
                        m mVar = (m) arrayList.get(i10);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("agent", mVar.c());
                        jSONObject.put("dates", new JSONArray((Collection) mVar.b()));
                        jSONArray.put(jSONObject);
                        i10++;
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public static /* synthetic */ l d(Context context, String str) {
        return new l(context, str);
    }

    public static /* synthetic */ g e(a0 a0Var, com.google.firebase.components.d dVar) {
        return new g((Context) dVar.get(Context.class), ((com.google.firebase.g) dVar.get(com.google.firebase.g.class)).t(), (Set<h>) dVar.c(h.class), (r6.b<com.google.firebase.platforminfo.i>) dVar.d(com.google.firebase.platforminfo.i.class), (Executor) dVar.i(a0Var));
    }

    public static /* synthetic */ Void f(g gVar) {
        synchronized (gVar) {
            gVar.f89412a.get().m(System.currentTimeMillis(), gVar.f89414c.get().a());
        }
        return null;
    }

    @o0
    public static com.google.firebase.components.c<g> g() {
        final a0 a0Var = new a0(e6.a.class, Executor.class);
        c.b bVarI = com.google.firebase.components.c.i(g.class, j.class, k.class);
        bVarI.b(q.m(Context.class));
        bVarI.b(q.m(com.google.firebase.g.class));
        bVarI.b(q.q(h.class));
        bVarI.b(q.o(com.google.firebase.platforminfo.i.class));
        bVarI.b(q.l(a0Var));
        bVarI.f(new com.google.firebase.components.g() { // from class: com.google.firebase.heartbeatinfo.e
            @Override // com.google.firebase.components.g
            public final Object a(com.google.firebase.components.d dVar) {
                return g.e(a0Var, dVar);
            }
        });
        return bVarI.d();
    }

    @Override // com.google.firebase.heartbeatinfo.k
    @o0
    public synchronized k.a a(@o0 String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        l lVar = this.f89412a.get();
        if (!lVar.k(jCurrentTimeMillis)) {
            return k.a.NONE;
        }
        lVar.i();
        return k.a.GLOBAL;
    }

    @Override // com.google.firebase.heartbeatinfo.j
    public Task<String> b() {
        return !t0.a(this.f89413b) ? Tasks.forResult("") : Tasks.call(this.f89416e, new Callable() { // from class: com.google.firebase.heartbeatinfo.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return g.c(this.f89409a);
            }
        });
    }

    public Task<Void> h() {
        return this.f89415d.size() <= 0 ? Tasks.forResult(null) : !t0.a(this.f89413b) ? Tasks.forResult(null) : Tasks.call(this.f89416e, new Callable() { // from class: com.google.firebase.heartbeatinfo.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                g.f(this.f89411a);
                return null;
            }
        });
    }

    @m1
    g(r6.b<l> bVar, Set<h> set, Executor executor, r6.b<com.google.firebase.platforminfo.i> bVar2, Context context) {
        this.f89412a = bVar;
        this.f89415d = set;
        this.f89416e = executor;
        this.f89414c = bVar2;
        this.f89413b = context;
    }
}