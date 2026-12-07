package com.google.firebase.remoteconfig.interop.rollouts;

import androidx.annotation.o0;
import com.google.firebase.remoteconfig.interop.rollouts.b;
import org.json.JSONException;
import org.json.JSONObject;
import r5.c;

/* JADX INFO: compiled from: RolloutAssignment.java */
/* JADX INFO: loaded from: classes5.dex */
@m6.a
@r5.c
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90130a = "rolloutId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f90131b = "variantId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f90132c = "parameterKey";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f90133d = "parameterValue";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f90134e = "templateVersion";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.firebase.encoders.a f90135f;

    /* JADX INFO: compiled from: RolloutAssignment.java */
    @c.a
    public static abstract class a {
        @o0
        public abstract d a();

        @o0
        public abstract a b(@o0 String str);

        @o0
        public abstract a c(@o0 String str);

        @o0
        public abstract a d(@o0 String str);

        @o0
        public abstract a e(long j10);

        @o0
        public abstract a f(@o0 String str);
    }

    static {
        com.google.firebase.encoders.json.e eVar = new com.google.firebase.encoders.json.e();
        com.google.firebase.remoteconfig.interop.rollouts.a.f90111b.a(eVar);
        f90135f = eVar.j();
    }

    @o0
    public static a a() {
        return new b.C0969b();
    }

    @o0
    public static d b(@o0 String str) throws JSONException {
        return c(new JSONObject(str));
    }

    @o0
    public static d c(@o0 JSONObject jSONObject) throws JSONException {
        b.C0969b c0969b = new b.C0969b();
        c0969b.d(jSONObject.getString("rolloutId"));
        c0969b.f(jSONObject.getString("variantId"));
        c0969b.b(jSONObject.getString("parameterKey"));
        c0969b.c(jSONObject.getString("parameterValue"));
        c0969b.e(jSONObject.getLong("templateVersion"));
        return c0969b.a();
    }

    @o0
    public abstract String d();

    @o0
    public abstract String e();

    @o0
    public abstract String f();

    public abstract long g();

    @o0
    public abstract String h();
}