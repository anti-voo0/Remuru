package androidx.core.net;

import android.net.Uri;
import androidx.camera.core.impl.utils.i;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: compiled from: MailTo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f43197b = "mailto:";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43198c = "mailto";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43199d = "to";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f43200e = "body";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f43201f = "cc";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f43202g = "bcc";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f43203h = "subject";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, String> f43204a = new HashMap<>();

    private c() {
    }

    public static boolean g(Uri uri) {
        return uri != null && "mailto".equals(uri.getScheme());
    }

    public static boolean h(String str) {
        return str != null && str.startsWith("mailto:");
    }

    public static c i(Uri uri) throws ParseException {
        return j(uri.toString());
    }

    public static c j(String str) throws ParseException {
        String strDecode;
        String strSubstring;
        str.getClass();
        if (!h(str)) {
            throw new ParseException("Not a mailto scheme");
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 == -1) {
            strDecode = Uri.decode(str.substring(7));
            strSubstring = null;
        } else {
            strDecode = Uri.decode(str.substring(7, iIndexOf2));
            strSubstring = str.substring(iIndexOf2 + 1);
        }
        c cVar = new c();
        if (strSubstring != null) {
            for (String str2 : strSubstring.split("&")) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length != 0) {
                    cVar.f43204a.put(Uri.decode(strArrSplit[0]).toLowerCase(Locale.ROOT), strArrSplit.length > 1 ? Uri.decode(strArrSplit[1]) : null);
                }
            }
        }
        String strF = cVar.f();
        if (strF != null) {
            strDecode = i.a(strDecode, ", ", strF);
        }
        cVar.f43204a.put("to", strDecode);
        return cVar;
    }

    public String a() {
        return this.f43204a.get("bcc");
    }

    public String b() {
        return this.f43204a.get("body");
    }

    public String c() {
        return this.f43204a.get("cc");
    }

    public Map<String, String> d() {
        return this.f43204a;
    }

    public String e() {
        return this.f43204a.get("subject");
    }

    public String f() {
        return this.f43204a.get("to");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("mailto:?");
        for (Map.Entry<String, String> entry : this.f43204a.entrySet()) {
            sb2.append(Uri.encode(entry.getKey()));
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            sb2.append(Uri.encode(entry.getValue()));
            sb2.append(Typography.f108789d);
        }
        return sb2.toString();
    }
}