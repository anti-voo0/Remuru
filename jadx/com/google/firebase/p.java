package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.util.Strings;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f90076h = "google_api_key";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f90077i = "google_app_id";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f90078j = "firebase_database_url";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f90079k = "ga_trackingId";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f90080l = "gcm_defaultSenderId";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f90081m = "google_storage_bucket";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f90082n = "project_id";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90089g;

    /* JADX INFO: compiled from: FirebaseOptions.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f90090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f90091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f90092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f90093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f90094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f90095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f90096g;

        public b() {
        }

        @o0
        public p a() {
            return new p(this.f90091b, this.f90090a, this.f90092c, this.f90093d, this.f90094e, this.f90095f, this.f90096g);
        }

        @o0
        public b b(@o0 String str) {
            this.f90090a = Preconditions.checkNotEmpty(str, "ApiKey must be set.");
            return this;
        }

        @o0
        public b c(@o0 String str) {
            this.f90091b = Preconditions.checkNotEmpty(str, "ApplicationId must be set.");
            return this;
        }

        @o0
        public b d(@q0 String str) {
            this.f90092c = str;
            return this;
        }

        @o0
        @KeepForSdk
        public b e(@q0 String str) {
            this.f90093d = str;
            return this;
        }

        @o0
        public b f(@q0 String str) {
            this.f90094e = str;
            return this;
        }

        @o0
        public b g(@q0 String str) {
            this.f90096g = str;
            return this;
        }

        @o0
        public b h(@q0 String str) {
            this.f90095f = str;
            return this;
        }

        public b(@o0 p pVar) {
            this.f90091b = pVar.f90084b;
            this.f90090a = pVar.f90083a;
            this.f90092c = pVar.f90085c;
            this.f90093d = pVar.f90086d;
            this.f90094e = pVar.f90087e;
            this.f90095f = pVar.f90088f;
            this.f90096g = pVar.f90089g;
        }
    }

    @q0
    public static p h(@o0 Context context) {
        StringResourceValueReader stringResourceValueReader = new StringResourceValueReader(context);
        String string = stringResourceValueReader.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new p(string, stringResourceValueReader.getString("google_api_key"), stringResourceValueReader.getString("firebase_database_url"), stringResourceValueReader.getString("ga_trackingId"), stringResourceValueReader.getString("gcm_defaultSenderId"), stringResourceValueReader.getString("google_storage_bucket"), stringResourceValueReader.getString("project_id"));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Objects.equal(this.f90084b, pVar.f90084b) && Objects.equal(this.f90083a, pVar.f90083a) && Objects.equal(this.f90085c, pVar.f90085c) && Objects.equal(this.f90086d, pVar.f90086d) && Objects.equal(this.f90087e, pVar.f90087e) && Objects.equal(this.f90088f, pVar.f90088f) && Objects.equal(this.f90089g, pVar.f90089g);
    }

    public int hashCode() {
        return Objects.hashCode(this.f90084b, this.f90083a, this.f90085c, this.f90086d, this.f90087e, this.f90088f, this.f90089g);
    }

    @o0
    public String i() {
        return this.f90083a;
    }

    @o0
    public String j() {
        return this.f90084b;
    }

    @q0
    public String k() {
        return this.f90085c;
    }

    @q0
    @KeepForSdk
    public String l() {
        return this.f90086d;
    }

    @q0
    public String m() {
        return this.f90087e;
    }

    @q0
    public String n() {
        return this.f90089g;
    }

    @q0
    public String o() {
        return this.f90088f;
    }

    public String toString() {
        return Objects.toStringHelper(this).add("applicationId", this.f90084b).add("apiKey", this.f90083a).add("databaseUrl", this.f90085c).add("gcmSenderId", this.f90087e).add("storageBucket", this.f90088f).add("projectId", this.f90089g).toString();
    }

    private p(@o0 String str, @o0 String str2, @q0 String str3, @q0 String str4, @q0 String str5, @q0 String str6, @q0 String str7) {
        Preconditions.checkState(!Strings.isEmptyOrWhitespace(str), "ApplicationId must be set.");
        this.f90084b = str;
        this.f90083a = str2;
        this.f90085c = str3;
        this.f90086d = str4;
        this.f90087e = str5;
        this.f90088f = str6;
        this.f90089g = str7;
    }
}