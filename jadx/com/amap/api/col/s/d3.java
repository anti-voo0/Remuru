package com.amap.api.col.s;

import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.apache.log4j.Priority;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CoreUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d3 {
    public static double a(double d10) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d10));
    }

    public static float b(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        if (latLonPoint != null && latLonPoint2 != null) {
            try {
                double dC = latLonPoint.c();
                double d10 = dC * 0.01745329251994329d;
                double dB = latLonPoint.b() * 0.01745329251994329d;
                double dC2 = latLonPoint2.c() * 0.01745329251994329d;
                double dB2 = latLonPoint2.b() * 0.01745329251994329d;
                double dSin = Math.sin(d10);
                double dSin2 = Math.sin(dB);
                double dCos = Math.cos(d10);
                double dCos2 = Math.cos(dB);
                double dSin3 = Math.sin(dC2);
                double dSin4 = Math.sin(dB2);
                double dCos3 = Math.cos(dC2);
                double dCos4 = Math.cos(dB2);
                double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
                double[] dArr2 = {dCos3 * dCos4, dCos4 * dSin3, dSin4};
                double d11 = dArr[0] - dArr2[0];
                double d12 = dArr[1] - dArr2[1];
                double d13 = (d12 * d12) + (d11 * d11);
                double d14 = dArr[2] - dArr2[2];
                return (float) (Math.asin(Math.sqrt((d14 * d14) + d13) / 2.0d) * 1.27420015798544E7d);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return 0.0f;
    }

    public static String c(LatLonPoint latLonPoint) {
        if (latLonPoint == null) {
            return "";
        }
        return a(latLonPoint.c()) + "," + a(latLonPoint.b());
    }

    public static String d(Date date) {
        return date != null ? new SimpleDateFormat("HH:mm").format(date) : "";
    }

    public static String e(List<LatLonPoint> list) {
        return f(list, ";");
    }

    public static String f(List<LatLonPoint> list, String str) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < list.size(); i10++) {
            LatLonPoint latLonPoint = list.get(i10);
            if (latLonPoint != null) {
                double dA = a(latLonPoint.c());
                double dA2 = a(latLonPoint.b());
                stringBuffer.append(dA);
                stringBuffer.append(",");
                stringBuffer.append(dA2);
                stringBuffer.append(str);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    private static void g(int i10, String str) throws JSONException, AMapException {
        if (i10 != 0) {
            if (i10 == 22000) {
                throw new AMapException("tableID格式不正确不存在", 2, str);
            }
            if (i10 == 32200) {
                throw new AMapException("找不到对应的userid信息,请检查您提供的userid是否存在", 2, str);
            }
            if (i10 == 32201) {
                throw new AMapException("App key未开通“附近”功能,请注册附近KEY", 2, str);
            }
            switch (i10) {
                case 10000:
                    return;
                case 10001:
                    throw new AMapException("用户key不正确或过期", 2, str);
                case 10002:
                    throw new AMapException("请求服务不存在", 2, str);
                case 10003:
                    throw new AMapException("访问已超出日访问量", 2, str);
                case 10004:
                    throw new AMapException("用户访问过于频繁", 2, str);
                case 10005:
                    throw new AMapException("用户IP无效", 2, str);
                case 10006:
                    throw new AMapException("用户域名无效", 2, str);
                case 10007:
                    throw new AMapException("用户签名未通过", 2, str);
                case 10008:
                    throw new AMapException("用户MD5安全码未通过", 2, str);
                case 10009:
                    throw new AMapException("请求key与绑定平台不符", 2, str);
                case 10010:
                    throw new AMapException("IP访问超限", 2, str);
                case 10011:
                    throw new AMapException("服务不支持https请求", 2, str);
                case 10012:
                    throw new AMapException("权限不足，服务请求被拒绝", 2, str);
                case 10013:
                    throw new AMapException("开发者删除了key，key被删除后无法正常使用", 2, str);
                default:
                    switch (i10) {
                        case 20000:
                            throw new AMapException("请求参数非法", 2, str);
                        case 20001:
                            throw new AMapException("缺少必填参数", 2, str);
                        case 20002:
                            throw new AMapException("请求协议非法", 2, str);
                        case 20003:
                            throw new AMapException("其他未知错误", 2, str);
                        default:
                            switch (i10) {
                                case 20800:
                                    throw new AMapException("规划点（包括起点、终点、途经点）不在中国陆地范围内", 2, str);
                                case 20801:
                                    throw new AMapException("规划点（起点、终点、途经点）附近搜不到路", 2, str);
                                case 20802:
                                    throw new AMapException("路线计算失败，通常是由于道路连通关系导致", 2, str);
                                case 20803:
                                    throw new AMapException("起点终点距离过长", 2, str);
                                default:
                                    switch (i10) {
                                        case Priority.WARN_INT /* 30000 */:
                                            throw new AMapException("请求服务响应错误", 2, str);
                                        case 30001:
                                            throw new AMapException("引擎返回数据异常", 2, str);
                                        case 30002:
                                            throw new AMapException("服务端请求链接超时", 2, str);
                                        case 30003:
                                            throw new AMapException("读取服务结果超时", 2, str);
                                        default:
                                            switch (i10) {
                                                case 32000:
                                                    throw new AMapException("key对应的tableID不存在", 2, str);
                                                case 32001:
                                                    throw new AMapException("ID不存在", 2, str);
                                                case 32002:
                                                    throw new AMapException("服务器维护中", 2, str);
                                                default:
                                                    if (!TextUtils.isEmpty(str) && i10 > 0) {
                                                        throw new AMapException(str, 2, str, i10);
                                                    }
                                                    throw new AMapException(str, 2, str);
                                            }
                                    }
                            }
                    }
            }
        }
    }

    public static void h(Throwable th, String str, String str2) {
        try {
            i1 i1VarP = i1.p();
            if (i1VarP != null) {
                i1VarP.m(th, str, str2);
            }
            th.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static boolean i(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static void j(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                g(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                String string = jSONObject.getString("status");
                if (string.equals("1")) {
                    return;
                }
                if (string.equals("0") && !jSONObject.has("infocode")) {
                    throw new AMapException("未知错误");
                }
                int i10 = jSONObject.getInt("infocode");
                if (string.equals("0")) {
                    g(i10, jSONObject.getString("info"));
                }
            }
        } catch (JSONException e10) {
            h(e10, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static void k(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                g(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                if (jSONObject.optInt("status") == 0) {
                    if (!jSONObject.has("infocode")) {
                        throw new AMapException("未知错误");
                    }
                    g(jSONObject.getInt("infocode"), jSONObject.getString("info"));
                }
                int iOptInt = jSONObject.optInt("code");
                if (iOptInt == 0) {
                    return;
                }
                String strOptString = jSONObject.optString("message");
                throw new AMapException(strOptString, 2, strOptString, Integer.parseInt("1".concat(String.valueOf(iOptInt))));
            }
        } catch (JSONException e10) {
            h(e10, "CoreUtil", "paseAuthFailurJson");
            throw new AMapException("协议解析错误 - ProtocolException");
        }
    }

    public static Date l(String str) {
        if (str != null && !str.trim().equals("")) {
            try {
                return new SimpleDateFormat("HHmm").parse(str);
            } catch (ParseException e10) {
                h(e10, "CoreUtil", "parseString2Time");
            }
        }
        return null;
    }

    public static Date m(String str) {
        if (str != null && !str.trim().equals("")) {
            try {
                return new SimpleDateFormat("HH:mm").parse(str);
            } catch (ParseException e10) {
                h(e10, "CoreUtil", "parseTime");
            }
        }
        return null;
    }
}