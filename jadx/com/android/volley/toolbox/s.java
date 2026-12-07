package com.android.volley.toolbox;

import androidx.annotation.q0;
import com.android.volley.ParseError;
import com.android.volley.q;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: JsonArrayRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends u<JSONArray> {
    public s(String str, q.b<JSONArray> bVar, @q0 q.a aVar) {
        super(0, str, null, bVar, aVar);
    }

    @Override // com.android.volley.toolbox.u, com.android.volley.n
    protected com.android.volley.q<JSONArray> parseNetworkResponse(com.android.volley.l lVar) {
        try {
            return com.android.volley.q.c(new JSONArray(new String(lVar.f72574b, m.g(lVar.f72575c, "utf-8"))), m.e(lVar));
        } catch (UnsupportedEncodingException e10) {
            return com.android.volley.q.a(new ParseError(e10));
        } catch (JSONException e11) {
            return com.android.volley.q.a(new ParseError(e11));
        }
    }

    public s(int i10, String str, @q0 JSONArray jSONArray, q.b<JSONArray> bVar, @q0 q.a aVar) {
        super(i10, str, jSONArray != null ? jSONArray.toString() : null, bVar, aVar);
    }
}