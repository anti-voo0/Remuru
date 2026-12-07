package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BasicLBSRestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c0<T, V> extends a<T, V> {
    public c0(Context context, T t10) {
        super(context, t10);
    }

    private static String L(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(M(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    private static String M(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e10) {
            d3.h(e10, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e11) {
            d3.h(e11, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    protected static String h(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e10) {
            d3.h(e10, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e11) {
            d3.h(e11, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    @Override // com.amap.api.col.s.a
    protected abstract V E(String str) throws AMapException;

    @Override // com.amap.api.col.s.a
    protected abstract String G();

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.b2
    public Map<String, String> n() {
        return null;
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.b2
    public Map<String, String> o() {
        HashMap mapA = b0.a("Content-Type", "application/x-www-form-urlencoded", "Accept-Encoding", "gzip");
        mapA.put("User-Agent", "AMAP SDK Android Search 7.9.0");
        mapA.put("X-INFO", n0.b(this.f70900q));
        mapA.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "7.9.0", "sea"));
        mapA.put("logversion", "2.1");
        return mapA;
    }

    @Override // com.amap.api.col.s.b2
    public byte[] p() {
        try {
            String strG = G();
            StringBuffer stringBuffer = new StringBuffer();
            if (strG != null) {
                stringBuffer.append(strG);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(com.amap.api.services.core.b.c().d());
            String string = stringBuffer.toString();
            String strL = L(string);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            String strA = n0.a();
            stringBuffer2.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer2.append("&scode=" + n0.c(this.f70900q, strA, strL));
            return stringBuffer2.toString().getBytes("utf-8");
        } catch (Throwable th) {
            d3.h(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }
}