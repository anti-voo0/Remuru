package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.k;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: classes5.dex */
class i0 {
    private static final String A = "cliv";
    private static final String B = "gmp_app_id";
    private static final String C = "gmsv";
    private static final String D = "osv";
    private static final String E = "app_ver";
    private static final String F = "app_ver_name";
    private static final String G = "Goog-Firebase-Installations-Auth";
    private static final String H = "firebase-app-name-hash";
    static final String I = "RST_FULL";
    static final String J = "RST";
    static final String K = "SYNC";
    private static final String L = "*";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f89891g = "FirebaseMessaging";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89892h = "registration_id";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89893i = "unregistered";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f89894j = "error";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f89895k = "SERVICE_NOT_AVAILABLE";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f89896l = "INTERNAL_SERVER_ERROR";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f89897m = "TOO_MANY_SUBSCRIBERS";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final String f89898n = "fire-iid";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f89899o = "InternalServerError";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f89900p = "gcm.topic";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f89901q = "/topics/";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f89902r = "INSTANCE_ID_RESET";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f89903s = "subtype";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f89904t = "sender";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f89905u = "scope";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f89906v = "delete";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f89907w = "iid-operation";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f89908x = "appid";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f89909y = "Firebase-Client";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f89910z = "Firebase-Client-Log-Type";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.g f89911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f89912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rpc f89913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r6.b<com.google.firebase.platforminfo.i> f89914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r6.b<com.google.firebase.heartbeatinfo.k> f89915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.installations.k f89916f;

    i0(com.google.firebase.g gVar, o0 o0Var, r6.b<com.google.firebase.platforminfo.i> bVar, r6.b<com.google.firebase.heartbeatinfo.k> bVar2, com.google.firebase.installations.k kVar) {
        this(gVar, o0Var, new Rpc(gVar.n()), bVar, bVar2, kVar);
    }

    public static /* synthetic */ String a(i0 i0Var, Task task) {
        i0Var.getClass();
        return i0Var.h((Bundle) task.getResult(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> d(Task<Bundle> task) {
        return task.continueWith(new androidx.media3.exoplayer.dash.offline.b(), new Continuation() { // from class: com.google.firebase.messaging.h0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return i0.a(this.f89883a, task2);
            }
        });
    }

    private String e() {
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(this.f89911a.r().getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    @androidx.annotation.d
    private String h(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        bundle.toString();
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void j(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        k.a aVarA;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.f89911a.s().j());
        bundle.putString("gmsv", Integer.toString(this.f89912b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f89912b.a());
        bundle.putString("app_ver_name", this.f89912b.b());
        bundle.putString("firebase-app-name-hash", e());
        try {
            String strB = ((com.google.firebase.installations.o) Tasks.await(this.f89916f.b(false))).b();
            if (!TextUtils.isEmpty(strB)) {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString("appid", (String) Tasks.await(this.f89916f.getId()));
        bundle.putString("cliv", "fcm-24.0.1");
        com.google.firebase.heartbeatinfo.k kVar = this.f89915e.get();
        com.google.firebase.platforminfo.i iVar = this.f89914d.get();
        if (kVar == null || iVar == null || (aVarA = kVar.a("fire-iid")) == k.a.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarA.b()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private Task<Bundle> l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.f89913c.send(bundle);
        } catch (InterruptedException | ExecutionException e10) {
            return Tasks.forException(e10);
        }
    }

    Task<?> c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(l(o0.c(this.f89911a), "*", bundle));
    }

    Task<CloudMessage> f() {
        return this.f89913c.getProxiedNotificationData();
    }

    Task<String> g() {
        return d(l(o0.c(this.f89911a), "*", new Bundle()));
    }

    Task<Void> k(boolean z10) {
        return this.f89913c.setRetainProxiedNotifications(z10);
    }

    Task<?> m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    Task<?> n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    @androidx.annotation.m1
    i0(com.google.firebase.g gVar, o0 o0Var, Rpc rpc, r6.b<com.google.firebase.platforminfo.i> bVar, r6.b<com.google.firebase.heartbeatinfo.k> bVar2, com.google.firebase.installations.k kVar) {
        this.f89911a = gVar;
        this.f89912b = o0Var;
        this.f89913c = rpc;
        this.f89914d = bVar;
        this.f89915e = bVar2;
        this.f89916f = kVar;
    }
}