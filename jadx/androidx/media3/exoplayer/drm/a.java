package androidx.media3.exoplayer.drm;

import android.os.Build;
import androidx.media3.common.util.r1;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClearKeyUtil.java */
/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f51690a = "ClearKeyUtil";

    private a() {
    }

    public static byte[] a(byte[] bArr) {
        return Build.VERSION.SDK_INT >= 27 ? bArr : c(r1.W(bArr)).getBytes(StandardCharsets.UTF_8);
    }

    public static byte[] b(byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(r1.W(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(d(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(d(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return sb2.toString().getBytes(StandardCharsets.UTF_8);
        } catch (JSONException e10) {
            androidx.media3.common.util.c0.e("ClearKeyUtil", "Failed to adjust response data: ".concat(r1.W(bArr)), e10);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', org.objectweb.asm.signature.b.f117578c).replace('/', '_');
    }

    private static String d(String str) {
        return str.replace(org.objectweb.asm.signature.b.f117578c, '+').replace('_', '/');
    }
}