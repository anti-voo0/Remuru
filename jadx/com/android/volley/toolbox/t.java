package com.android.volley.toolbox;

import androidx.annotation.q0;
import com.android.volley.ParseError;
import com.android.volley.q;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonObjectRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class t extends u<JSONObject> {
    public t(String str, q.b<JSONObject> bVar, @q0 q.a aVar) {
        super(0, str, null, bVar, aVar);
    }

    @Override // com.android.volley.toolbox.u, com.android.volley.n
    protected com.android.volley.q<JSONObject> parseNetworkResponse(com.android.volley.l lVar) {
        try {
            return com.android.volley.q.c(new JSONObject(new String(lVar.f72574b, m.g(lVar.f72575c, "utf-8"))), m.e(lVar));
        } catch (UnsupportedEncodingException e10) {
            return com.android.volley.q.a(new ParseError(e10));
        } catch (JSONException e11) {
            return com.android.volley.q.a(new ParseError(e11));
        }
    }

    @Deprecated
    public t(String str, @q0 JSONObject jSONObject, q.b<JSONObject> bVar, @q0 q.a aVar) {
        super(jSONObject == null ? 0 : 1, str, jSONObject != null ? jSONObject.toString() : null, bVar, aVar);
    }

    public t(int i10, String str, @q0 JSONObject jSONObject, q.b<JSONObject> bVar, @q0 q.a aVar) {
        super(i10, str, jSONObject != null ? jSONObject.toString() : null, bVar, aVar);
    }
}