package com.google.firebase.installations.local;

import androidx.annotation.o0;
import com.google.firebase.g;
import com.google.firebase.installations.local.d;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PersistedInstallation.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89500c = "PersistedInstallation";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89501d = "Fid";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89502e = "AuthToken";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89503f = "RefreshToken";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89504g = "TokenCreationEpochInSecs";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89505h = "ExpiresInSecs";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89506i = "Status";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f89507j = "FisError";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f89508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final g f89509b;

    /* JADX INFO: compiled from: PersistedInstallation.java */
    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public c(@o0 g gVar) {
        this.f89509b = gVar;
    }

    private File b() {
        if (this.f89508a == null) {
            synchronized (this) {
                try {
                    if (this.f89508a == null) {
                        this.f89508a = new File(this.f89509b.n().getFilesDir(), "PersistedInstallation." + this.f89509b.t() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f89508a;
    }

    private JSONObject d() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(b());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, 16384);
                    if (i10 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    public void a() {
        b().delete();
    }

    @o0
    public d c(@o0 d dVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", dVar.d());
            jSONObject.put("Status", dVar.g().ordinal());
            jSONObject.put("AuthToken", dVar.b());
            jSONObject.put("RefreshToken", dVar.f());
            jSONObject.put("TokenCreationEpochInSecs", dVar.h());
            jSONObject.put("ExpiresInSecs", dVar.c());
            jSONObject.put("FisError", dVar.e());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f89509b.n().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(b())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return dVar;
    }

    @o0
    public d e() {
        JSONObject jSONObjectD = d();
        String strOptString = jSONObjectD.optString("Fid", null);
        int iOptInt = jSONObjectD.optInt("Status", a.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectD.optString("AuthToken", null);
        String strOptString3 = jSONObjectD.optString("RefreshToken", null);
        long jOptLong = jSONObjectD.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectD.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObjectD.optString("FisError", null);
        d.a aVarA = d.a();
        aVarA.d(strOptString);
        aVarA.g(a.values()[iOptInt]);
        aVarA.b(strOptString2);
        aVarA.f(strOptString3);
        aVarA.h(jOptLong);
        aVarA.c(jOptLong2);
        aVarA.e(strOptString4);
        return aVarA.a();
    }
}