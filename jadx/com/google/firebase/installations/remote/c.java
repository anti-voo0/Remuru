package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.j;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.a;
import com.google.firebase.installations.remote.d;
import com.google.firebase.installations.remote.f;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FirebaseInstallationServiceClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static final int B = 10000;
    private static final int D = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f89533e = 32768;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f89534f = 32769;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f89535g = 32770;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f89536h = 32771;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f89555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f89556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r6.b<j> f89557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f89558d = new e();
    private static final String A = "x-goog-api-key";
    private static final String F = "a:";
    private static final String G = "Firebase-Installations";

    @m1
    static final String H = "Invalid Expiration Timestamp.";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f89537i = "firebaseinstallations.googleapis.com";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f89538j = "projects/%s/installations";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f89539k = "projects/%s/installations/%s/authTokens:generate";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f89540l = "projects/%s/installations/%s";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f89541m = "v1";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f89542n = "FIS_v2";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f89543o = "Content-Type";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f89544p = "Accept";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f89545q = "application/json";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f89546r = "Content-Encoding";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f89547s = "gzip";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f89548t = "Cache-Control";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f89549u = "no-cache";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f89550v = "fire-installations-id";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f89551w = "x-firebase-client";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f89552x = "X-Android-Package";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f89553y = "X-Android-Cert";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f89554z = "x-goog-fis-android-iid-migration-auth";
    private static final Pattern C = Pattern.compile("[0-9]+s");
    private static final Charset E = Charset.forName("UTF-8");

    public c(@o0 Context context, @o0 r6.b<j> bVar) {
        this.f89556b = context;
        this.f89557c = bVar;
    }

    private static String a(@q0 String str, @o0 String str2, @o0 String str3) {
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, TextUtils.isEmpty(str) ? "" : q2.a(", ", str));
    }

    private static JSONObject b(@q0 String str, @o0 String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private static JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    private String g() {
        try {
            Context context = this.f89556b;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            this.f89556b.getPackageName();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.f89556b.getPackageName();
            return null;
        }
    }

    private URL h(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e10) {
            throw new FirebaseInstallationsException(e10.getMessage(), FirebaseInstallationsException.a.UNAVAILABLE);
        }
    }

    private static byte[] i(JSONObject jSONObject) throws IOException {
        return jSONObject.toString().getBytes("UTF-8");
    }

    private static boolean j(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    private static void k() {
    }

    private static void l(HttpURLConnection httpURLConnection, @q0 String str, @o0 String str2, @o0 String str3) {
        if (TextUtils.isEmpty(p(httpURLConnection))) {
            return;
        }
        a(str, str2, str3);
    }

    private HttpURLConnection m(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f89556b.getPackageName());
            j jVar = this.f89557c.get();
            if (jVar != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(jVar.b()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", g());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
    }

    @m1
    static long n(String str) {
        Preconditions.checkArgument(C.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    private d o(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, E));
        f.a aVarA = f.a();
        a.b bVar = new a.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                bVar.f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                bVar.c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                bVar.d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        aVarA.c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarA.d(n(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                bVar.b(aVarA.a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        bVar.e(d.b.OK);
        return bVar.a();
    }

    @q0
    private static String p(HttpURLConnection httpURLConnection) {
        StringBuilder sb2;
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, E));
        try {
            try {
                sb2 = new StringBuilder();
            } catch (IOException unused) {
            }
        } catch (IOException unused2) {
            bufferedReader.close();
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
            throw th;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            sb2.append(line);
            sb2.append('\n');
            return null;
        }
        String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb2);
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return str;
    }

    private f q(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, E));
        f.a aVarA = f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                aVarA.d(n(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        aVarA.b(f.b.OK);
        return aVarA.a();
    }

    private void r(HttpURLConnection httpURLConnection, @q0 String str, @o0 String str2) throws IOException {
        t(httpURLConnection, b(str, str2).toString().getBytes("UTF-8"));
    }

    private void s(HttpURLConnection httpURLConnection) throws IOException {
        t(httpURLConnection, c().toString().getBytes("UTF-8"));
    }

    private static void t(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @o0
    public d d(@o0 String str, @q0 String str2, @o0 String str3, @o0 String str4, @q0 String str5) throws FirebaseInstallationsException {
        int responseCode;
        d dVarO;
        if (!this.f89558d.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        URL urlH = h(String.format("projects/%s/installations", str3));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(f89534f);
            HttpURLConnection httpURLConnectionM = m(urlH, str);
            try {
                try {
                    httpURLConnectionM.setRequestMethod("POST");
                    httpURLConnectionM.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    r(httpURLConnectionM, str2, str4);
                    responseCode = httpURLConnectionM.getResponseCode();
                    this.f89558d.f(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (j(responseCode)) {
                    dVarO = o(httpURLConnectionM);
                } else {
                    l(httpURLConnectionM, str4, str, str3);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        a.b bVar = new a.b();
                        bVar.e(d.b.BAD_CONFIG);
                        dVarO = bVar.a();
                    }
                    httpURLConnectionM.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                httpURLConnectionM.disconnect();
                TrafficStats.clearThreadStatsTag();
                return dVarO;
            } catch (Throwable th) {
                httpURLConnectionM.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    @o0
    public void e(@o0 String str, @o0 String str2, @o0 String str3, @o0 String str4) throws FirebaseInstallationsException {
        int responseCode;
        URL urlH = h(String.format("projects/%s/installations/%s", str3, str2));
        int i10 = 0;
        while (i10 <= 1) {
            TrafficStats.setThreadStatsTag(f89535g);
            HttpURLConnection httpURLConnectionM = m(urlH, str);
            try {
                httpURLConnectionM.setRequestMethod("DELETE");
                httpURLConnectionM.addRequestProperty("Authorization", "FIS_v2 " + str4);
                responseCode = httpURLConnectionM.getResponseCode();
            } catch (IOException unused) {
            } catch (Throwable th) {
                httpURLConnectionM.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
            if (responseCode != 200 && responseCode != 401 && responseCode != 404) {
                l(httpURLConnectionM, null, str, str3);
                if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                    throw new FirebaseInstallationsException("Bad config while trying to delete FID", FirebaseInstallationsException.a.BAD_CONFIG);
                }
                i10++;
                httpURLConnectionM.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
            httpURLConnectionM.disconnect();
            TrafficStats.clearThreadStatsTag();
            return;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    @o0
    public f f(@o0 String str, @o0 String str2, @o0 String str3, @o0 String str4) throws FirebaseInstallationsException {
        int responseCode;
        f fVarQ;
        if (!this.f89558d.b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        URL urlH = h(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(f89536h);
            HttpURLConnection httpURLConnectionM = m(urlH, str);
            try {
                try {
                    httpURLConnectionM.setRequestMethod("POST");
                    httpURLConnectionM.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM.setDoOutput(true);
                    s(httpURLConnectionM);
                    responseCode = httpURLConnectionM.getResponseCode();
                    this.f89558d.f(responseCode);
                } finally {
                    httpURLConnectionM.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
            }
            if (j(responseCode)) {
                fVarQ = q(httpURLConnectionM);
            } else {
                l(httpURLConnectionM, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    f.a aVarA = f.a();
                    aVarA.b(f.b.AUTH_ERROR);
                    fVarQ = aVarA.a();
                } else {
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.a.TOO_MANY_REQUESTS);
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        f.a aVarA2 = f.a();
                        aVarA2.b(f.b.BAD_CONFIG);
                        fVarQ = aVarA2.a();
                    }
                }
            }
            return fVarQ;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }
}