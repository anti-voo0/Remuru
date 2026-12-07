package com.google.firebase.installations.local;

import android.content.SharedPreferences;
import android.util.Base64;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.utils.m;
import com.google.firebase.g;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: IidStore.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89490c = "com.google.android.gms.appid";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89491d = "|S||P|";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89492e = "|S|id";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89493f = "|T|";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89494g = "|";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f89495h = "token";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89496i = "{";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f89497j = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @b0("iidPrefs")
    private final SharedPreferences f89498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89499b;

    public b(@o0 g gVar) {
        this.f89498a = gVar.n().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f89499b = b(gVar);
    }

    private String a(@o0 String str, @o0 String str2) {
        return m.a("|T|", str, "|", str2);
    }

    private static String b(g gVar) {
        String strM = gVar.s().m();
        if (strM != null) {
            return strM;
        }
        String strJ = gVar.s().j();
        if (!strJ.startsWith("1:") && !strJ.startsWith("2:")) {
            return strJ;
        }
        String[] strArrSplit = strJ.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    @q0
    private static String c(@o0 PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & com.google.common.base.c.f81826q) + w.Y1) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private String d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    @q0
    private PublicKey e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.toString();
            return null;
        }
    }

    @q0
    private String g() {
        String string;
        synchronized (this.f89498a) {
            string = this.f89498a.getString("|S|id", null);
        }
        return string;
    }

    @q0
    private String h() {
        synchronized (this.f89498a) {
            try {
                String string = this.f89498a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyE = e(string);
                if (publicKeyE == null) {
                    return null;
                }
                return c(publicKeyE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @q0
    public String f() {
        synchronized (this.f89498a) {
            try {
                String strG = g();
                if (strG != null) {
                    return strG;
                }
                return h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @q0
    public String i() {
        synchronized (this.f89498a) {
            try {
                for (String str : f89497j) {
                    String string = this.f89498a.getString(a(this.f89499b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m1
    public b(@o0 SharedPreferences sharedPreferences, @q0 String str) {
        this.f89498a = sharedPreferences;
        this.f89499b = str;
    }
}