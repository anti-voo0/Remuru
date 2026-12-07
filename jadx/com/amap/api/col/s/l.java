package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShareUrlSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends a<String, String> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f71204t;

    public l(Context context, String str) {
        super(context, str);
        this.f71204t = str;
    }

    private static String h(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strB = k3.b(jSONObject, "code");
            String strB2 = k3.b(jSONObject, "message");
            if ("1".equals(strB)) {
                return k3.b(jSONObject, "transfer_url");
            }
            if ("0".equals(strB)) {
                throw new AMapException("其他未知错误", 0, strB2);
            }
            if ("2".equals(strB)) {
                throw new AMapException("短串请求失败", 0, strB2);
            }
            if ("3".equals(strB)) {
                throw new AMapException("请求参数非法", 0, strB2);
            }
            if ("4".equals(strB)) {
                throw new AMapException("用户签名未通过", 0, strB2);
            }
            if ("5".equals(strB)) {
                throw new AMapException("短串分享认证失败", 0, strB2);
            }
            return null;
        } catch (JSONException e10) {
            d3.h(e10, "ShareUrlSearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.a
    protected final /* synthetic */ String E(String str) throws AMapException {
        return h(str);
    }

    @Override // com.amap.api.col.s.a
    protected final String G() {
        return null;
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.b2
    public final Map<String, String> n() {
        byte[] bArrA;
        StringBuilder sb2 = new StringBuilder("channel=open_api&flag=1");
        sb2.append("&address=" + URLEncoder.encode(this.f71204t));
        StringBuffer stringBuffer = new StringBuffer("open_api1");
        stringBuffer.append(this.f71204t);
        stringBuffer.append("@8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac");
        String strA = s0.a(stringBuffer.toString());
        sb2.append("&sign=");
        sb2.append(strA.toUpperCase(Locale.US));
        sb2.append("&output=json");
        try {
            bArrA = u.a(sb2.toString().getBytes("utf-8"), "Yaynpa84IKOfasFx".getBytes("utf-8"));
        } catch (UnsupportedEncodingException e10) {
            d3.h(e10, "ShareUrlSearchHandler", "getParams");
            bArrA = null;
        }
        HashMap map = new HashMap();
        map.put("ent", "2");
        map.put("in", p0.f(bArrA));
        map.put("keyt", "openapi");
        return map;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.f();
    }
}