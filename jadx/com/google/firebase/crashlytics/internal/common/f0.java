package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.crashlytics.internal.common.g0;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class f0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f88473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f88474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f88475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.installations.k f88476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f88477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g0.a f88478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f88465g = "0.0";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f88466h = "crashlytics.advertising.id";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f88467i = "crashlytics.installation.id";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f88468j = "firebase.installation.id";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f88469k = "crashlytics.installation.id";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f88471m = "SYN_";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f88470l = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f88472n = Pattern.quote("/");

    public f0(Context context, String str, com.google.firebase.installations.k kVar, a0 a0Var) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f88474b = context;
        this.f88475c = str;
        this.f88476d = kVar;
        this.f88477e = a0Var;
        this.f88473a = new h0();
    }

    @androidx.annotation.o0
    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        com.google.firebase.crashlytics.internal.g.f().k("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    @androidx.annotation.o0
    private static String e(@androidx.annotation.o0 String str) {
        return f88470l.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(f88472n, "");
    }

    private boolean n() {
        g0.a aVar = this.f88478f;
        if (aVar != null) {
            return aVar.e() == null && this.f88477e.d();
        }
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.common.g0
    @androidx.annotation.o0
    public synchronized g0.a a() {
        if (!n()) {
            return this.f88478f;
        }
        com.google.firebase.crashlytics.internal.g.f().k("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesR = k.r(this.f88474b);
        String string = sharedPreferencesR.getString("firebase.installation.id", null);
        com.google.firebase.crashlytics.internal.g.f().k("Cached Firebase Installation ID: " + string);
        if (this.f88477e.d()) {
            e0 e0VarD = d(false);
            com.google.firebase.crashlytics.internal.g.f().k("Fetched Firebase Installation ID: " + e0VarD.f());
            if (e0VarD.f() == null) {
                e0VarD = new e0(string == null ? c() : string, null);
            }
            if (Objects.equals(e0VarD.f(), string)) {
                this.f88478f = g0.a.a(sharedPreferencesR.getString("crashlytics.installation.id", null), e0VarD);
            } else {
                this.f88478f = g0.a.a(b(e0VarD.f(), sharedPreferencesR), e0VarD);
            }
        } else if (k(string)) {
            this.f88478f = g0.a.b(sharedPreferencesR.getString("crashlytics.installation.id", null));
        } else {
            this.f88478f = g0.a.b(b(c(), sharedPreferencesR));
        }
        com.google.firebase.crashlytics.internal.g.f().k("Install IDs: " + this.f88478f);
        return this.f88478f;
    }

    @androidx.annotation.o0
    public e0 d(boolean z10) {
        String strB;
        String str = null;
        if (z10) {
            try {
                strB = ((com.google.firebase.installations.o) c1.f(this.f88476d.b(false))).b();
            } catch (Exception e10) {
                com.google.firebase.crashlytics.internal.g.f().n("Error getting Firebase authentication token.", e10);
                strB = null;
            }
        } else {
            strB = null;
        }
        try {
            str = (String) c1.f(this.f88476d.getId());
        } catch (Exception e11) {
            com.google.firebase.crashlytics.internal.g.f().n("Error getting Firebase installation id.", e11);
        }
        return new e0(str, strB);
    }

    public String f() {
        return this.f88475c;
    }

    public String g() {
        return this.f88473a.a(this.f88474b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}