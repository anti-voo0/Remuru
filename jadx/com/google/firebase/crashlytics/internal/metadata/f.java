package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetaDataStore.java */
/* JADX INFO: loaded from: classes5.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88695a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88694c = "userId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f88693b = Charset.forName("UTF-8");

    /* JADX INFO: compiled from: MetaDataStore.java */
    class a extends JSONObject {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f88696a;

        a(String str) throws JSONException {
            this.f88696a = str;
            put("userId", str);
        }
    }

    public f(com.google.firebase.crashlytics.internal.persistence.g gVar) {
        this.f88695a = gVar;
    }

    private static Map<String, String> e(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, p(jSONObject, next));
        }
        return map;
    }

    private static List<i> f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            try {
                arrayList.add(i.a(string));
            } catch (Exception e10) {
                com.google.firebase.crashlytics.internal.g.f().n("Failed de-serializing rollouts state. " + string, e10);
            }
        }
        return arrayList;
    }

    @q0
    private String g(String str) throws JSONException {
        return p(new JSONObject(str), "userId");
    }

    private static String h(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    private static String m(List<i> list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                jSONArray.put(new JSONObject(i.f88726b.a(list.get(i10))));
            } catch (JSONException e10) {
                com.google.firebase.crashlytics.internal.g.f().n("Exception parsing rollout assignment!", e10);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    private static void n(File file) {
        if (file.exists() && file.delete()) {
            com.google.firebase.crashlytics.internal.g.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    private static String o(String str) throws JSONException {
        return new a(str).toString();
    }

    private static String p(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    @o0
    public File a(String str) {
        return this.f88695a.r(str, "internal-keys");
    }

    @o0
    public File b(String str) {
        return this.f88695a.r(str, "keys");
    }

    @o0
    public File c(String str) {
        return this.f88695a.r(str, "rollouts-state");
    }

    @o0
    public File d(String str) {
        return this.f88695a.r(str, "user-data");
    }

    public Map<String, String> i(String str) {
        return j(str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    Map<String, String> j(String str, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        Exception e10;
        File fileA = z10 ? a(str) : b(str);
        if (fileA.exists()) {
            ?? length = fileA.length();
            if (length != 0) {
                ?? r82 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileA);
                        try {
                            Map<String, String> mapE = e(com.google.firebase.crashlytics.internal.common.k.D(fileInputStream));
                            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream, "Failed to close user metadata file.");
                            return mapE;
                        } catch (Exception e11) {
                            e10 = e11;
                            com.google.firebase.crashlytics.internal.g.f().n("Error deserializing user metadata.", e10);
                            n(fileA);
                            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream, "Failed to close user metadata file.");
                            return Collections.EMPTY_MAP;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r82 = length;
                        com.google.firebase.crashlytics.internal.common.k.f(r82, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Exception e12) {
                    fileInputStream = null;
                    e10 = e12;
                } catch (Throwable th2) {
                    th = th2;
                    com.google.firebase.crashlytics.internal.common.k.f(r82, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        n(fileA);
        return Collections.EMPTY_MAP;
    }

    public List<i> k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        if (!fileC.exists() || fileC.length() == 0) {
            n(fileC);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(fileC);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            List<i> listF = f(com.google.firebase.crashlytics.internal.common.k.D(fileInputStream));
            com.google.firebase.crashlytics.internal.g.f().b("Loaded rollouts state:\n" + listF + "\nfor session " + str);
            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream, "Failed to close rollouts state file.");
            return listF;
        } catch (Exception e11) {
            e = e11;
            fileInputStream2 = fileInputStream;
            com.google.firebase.crashlytics.internal.g.f().n("Error deserializing rollouts state.", e);
            n(fileC);
            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream2, "Failed to close rollouts state file.");
            return Collections.EMPTY_LIST;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    @q0
    public String l(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileD = d(str);
        ?? r42 = 0;
        if (fileD.exists()) {
            ?? r32 = (fileD.length() > 0L ? 1 : (fileD.length() == 0L ? 0 : -1));
            try {
                if (r32 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileD);
                        try {
                            String strG = g(com.google.firebase.crashlytics.internal.common.k.D(fileInputStream));
                            com.google.firebase.crashlytics.internal.g.f().b("Loaded userId " + strG + " for session " + str);
                            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream, "Failed to close user metadata file.");
                            return strG;
                        } catch (Exception e10) {
                            e = e10;
                            com.google.firebase.crashlytics.internal.g.f().n("Error deserializing user metadata.", e);
                            n(fileD);
                            com.google.firebase.crashlytics.internal.common.k.f(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        com.google.firebase.crashlytics.internal.common.k.f(r42, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r42 = r32;
            }
        }
        com.google.firebase.crashlytics.internal.g.f().b("No userId set for session " + str);
        n(fileD);
        return null;
    }

    public void q(String str, Map<String, String> map) {
        r(str, map, false);
    }

    public void r(String str, Map<String, String> map, boolean z10) {
        String strH;
        BufferedWriter bufferedWriter;
        File fileA = z10 ? a(str) : b(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                strH = h(map);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), f88693b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            bufferedWriter.write(strH);
            bufferedWriter.flush();
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter, "Failed to close key/value metadata file.");
        } catch (Exception e11) {
            e = e11;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.g.f().n("Error serializing key/value metadata.", e);
            n(fileA);
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close key/value metadata file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    public void s(String str, List<i> list) {
        String strM;
        BufferedWriter bufferedWriter;
        File fileC = c(str);
        if (list.isEmpty()) {
            n(fileC);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                strM = m(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), f88693b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            bufferedWriter.write(strM);
            bufferedWriter.flush();
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e11) {
            e = e11;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.g.f().n("Error serializing rollouts state.", e);
            n(fileC);
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public void t(String str, String str2) {
        String strO;
        BufferedWriter bufferedWriter;
        File fileD = d(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                strO = o(str2);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileD), f88693b));
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(strO);
            bufferedWriter.flush();
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter, "Failed to close user metadata file.");
        } catch (Exception e11) {
            e = e11;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.g.f().n("Error serializing user metadata.", e);
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close user metadata file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            com.google.firebase.crashlytics.internal.common.k.f(bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }
}