package com.loc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.location.AMapLocationClientOption;
import java.nio.ByteBuffer;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f92404a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AMapLocationClientOption f92405b = new AMapLocationClientOption();

    private static String b(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0266 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ey a(ey eyVar, byte[] bArr, es esVar) {
        ByteBuffer byteBufferWrap;
        ByteBuffer byteBuffer;
        byte b10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ey eyVar2 = eyVar;
        try {
        } catch (Throwable th) {
            th = th;
            byteBufferWrap = null;
        }
        if (bArr == null) {
            eyVar2.setErrorCode(5);
            esVar.f("#0504");
            this.f92404a.append("binaryResult is null#0504");
            eyVar2.setLocationDetail(this.f92404a.toString());
            StringBuilder sb2 = this.f92404a;
            sb2.delete(0, sb2.length());
            return eyVar2;
        }
        byteBufferWrap = ByteBuffer.wrap(bArr);
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (byteBufferWrap.get() != 0) {
                eyVar2.setLongitude(gd.a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                eyVar2.setLatitude(gd.a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                eyVar2.setAccuracy(byteBufferWrap.getShort());
                eyVar2.c(String.valueOf((int) byteBufferWrap.get()));
                eyVar2.d(String.valueOf((int) byteBufferWrap.get()));
                if (byteBufferWrap.get() == 1) {
                    byte[] bArr2 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr2);
                    try {
                        eyVar2.setCountry(new String(bArr2, "UTF-8"));
                    } catch (Throwable unused) {
                    }
                    byte[] bArr3 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr3);
                    try {
                        str2 = new String(bArr3, "UTF-8");
                        try {
                            eyVar2.setProvince(str2);
                        } catch (Throwable unused2) {
                        }
                    } catch (Throwable unused3) {
                        str2 = "";
                    }
                    byte[] bArr4 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr4);
                    try {
                        str3 = new String(bArr4, "UTF-8");
                        try {
                            eyVar2.setCity(str3);
                        } catch (Throwable unused4) {
                        }
                    } catch (Throwable unused5) {
                        str3 = "";
                    }
                    byte[] bArr5 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr5);
                    try {
                        str4 = new String(bArr5, "UTF-8");
                        try {
                            eyVar2.setDistrict(str4);
                        } catch (Throwable unused6) {
                        }
                    } catch (Throwable unused7) {
                        str4 = "";
                    }
                    byte[] bArr6 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr6);
                    try {
                        str5 = new String(bArr6, "UTF-8");
                        try {
                            eyVar2.setStreet(str5);
                            eyVar2.setRoad(str5);
                        } catch (Throwable unused8) {
                        }
                    } catch (Throwable unused9) {
                        str5 = "";
                    }
                    byte[] bArr7 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr7);
                    try {
                        str6 = new String(bArr7, "UTF-8");
                        try {
                            eyVar2.setNumber(str6);
                        } catch (Throwable unused10) {
                        }
                    } catch (Throwable unused11) {
                        str6 = "";
                    }
                    byte[] bArr8 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr8);
                    try {
                        str7 = new String(bArr8, "UTF-8");
                        try {
                            eyVar2.setPoiName(str7);
                        } catch (Throwable unused12) {
                        }
                    } catch (Throwable unused13) {
                        str7 = "";
                    }
                    byte[] bArr9 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr9);
                    try {
                        eyVar2.setAoiName(new String(bArr9, "UTF-8"));
                    } catch (Throwable unused14) {
                    }
                    byte[] bArr10 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr10);
                    try {
                        str8 = new String(bArr10, "UTF-8");
                        try {
                            eyVar2.setAdCode(str8);
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        str8 = "";
                    }
                    byte[] bArr11 = new byte[byteBufferWrap.get() & 255];
                    byteBufferWrap.get(bArr11);
                    try {
                        eyVar2.setCityCode(new String(bArr11, "UTF-8"));
                    } catch (Throwable unused17) {
                    }
                    String str9 = str8;
                    byteBuffer = byteBufferWrap;
                    str = "UTF-8";
                    b10 = 1;
                    try {
                        a(eyVar2, str2, str3, str4, str5, str6, str7, str9);
                    } catch (Throwable th3) {
                        th = th3;
                        byteBufferWrap = byteBuffer;
                        eyVar2 = new ey("");
                        eyVar2.setErrorCode(5);
                        esVar.f("#0505");
                        this.f92404a.append("parser data error:" + th.getMessage() + "#0505");
                        gb.a((String) null, 2054);
                        eyVar2.setLocationDetail(this.f92404a.toString());
                    }
                } else {
                    byteBuffer = byteBufferWrap;
                    b10 = 1;
                    str = "UTF-8";
                }
                byteBuffer.get(new byte[byteBuffer.get() & 255]);
                if (byteBuffer.get() == b10) {
                    byteBuffer.getInt();
                    byteBuffer.getInt();
                    byteBuffer.getShort();
                }
                if (byteBuffer.get() == b10) {
                    byte[] bArr12 = new byte[byteBuffer.get() & 255];
                    byteBuffer.get(bArr12);
                    try {
                        eyVar2.setBuildingId(new String(bArr12, str));
                    } catch (Throwable unused18) {
                    }
                    byte[] bArr13 = new byte[byteBuffer.get() & 255];
                    byteBuffer.get(bArr13);
                    try {
                        eyVar2.setFloor(new String(bArr13, str));
                    } catch (Throwable unused19) {
                    }
                }
                if (byteBuffer.get() == b10) {
                    byteBuffer.get();
                    byteBuffer.getInt();
                    byteBuffer.get();
                }
                if (byteBuffer.get() == b10) {
                    eyVar2.setTime(byteBuffer.getLong());
                }
                int i10 = byteBuffer.getShort();
                if (i10 > 0) {
                    byte[] bArr14 = new byte[i10];
                    byteBuffer.get(bArr14);
                    if (i10 > 0) {
                        try {
                            eyVar2.a(new String(Base64.decode(bArr14, 0), str));
                        } catch (Throwable unused20) {
                        }
                    }
                }
                int i11 = byteBuffer.getShort();
                if (i11 > 0) {
                    byteBuffer.get(new byte[i11]);
                }
                if (Double.valueOf(fv.f92459a).doubleValue() >= 5.1d) {
                    a(eyVar2, byteBuffer.getShort());
                    eyVar2.a(byteBuffer.get());
                }
                byteBuffer.clear();
                if (this.f92404a.length() > 0) {
                    StringBuilder sb3 = this.f92404a;
                    sb3.delete(0, sb3.length());
                }
                return eyVar2;
            }
            try {
                eyVar2.b(String.valueOf((int) byteBufferWrap.getShort()));
                byteBufferWrap.clear();
                byteBufferWrap.clear();
                return eyVar2;
            } catch (Throwable th4) {
                th = th4;
            }
            eyVar2 = new ey("");
            eyVar2.setErrorCode(5);
            esVar.f("#0505");
            this.f92404a.append("parser data error:" + th.getMessage() + "#0505");
            gb.a((String) null, 2054);
            eyVar2.setLocationDetail(this.f92404a.toString());
            if (this.f92404a.length() > 0) {
            }
            return eyVar2;
        } finally {
            if (byteBufferWrap != null) {
                byteBufferWrap.clear();
            }
        }
    }

    public final ey a(String str) {
        String str2;
        String str3;
        try {
            ey eyVar = new ey("");
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            eyVar.setCountry(b(jSONObjectOptJSONObject2.optString("country")));
            String strB = b(jSONObjectOptJSONObject2.optString("province"));
            eyVar.setProvince(strB);
            String strB2 = b(jSONObjectOptJSONObject2.optString("citycode"));
            eyVar.setCityCode(strB2);
            String strOptString = jSONObjectOptJSONObject2.optString("city");
            if (!strB2.endsWith("010") && !strB2.endsWith("021") && !strB2.endsWith("022") && !strB2.endsWith("023")) {
                strOptString = b(strOptString);
                eyVar.setCity(strOptString);
            } else if (strB != null && strB.length() > 0) {
                eyVar.setCity(strB);
                strOptString = strB;
            }
            if (TextUtils.isEmpty(strOptString)) {
                eyVar.setCity(strB);
                str2 = strB;
            } else {
                str2 = strOptString;
            }
            String strB3 = b(jSONObjectOptJSONObject2.optString("district"));
            eyVar.setDistrict(strB3);
            String strB4 = b(jSONObjectOptJSONObject2.optString("adcode"));
            eyVar.setAdCode(strB4);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("streetNumber");
            String strB5 = b(jSONObjectOptJSONObject3.optString("street"));
            eyVar.setStreet(strB5);
            eyVar.setRoad(strB5);
            String strB6 = b(jSONObjectOptJSONObject3.optString("number"));
            eyVar.setNumber(strB6);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray.length() > 0) {
                String strB7 = b(jSONArrayOptJSONArray.getJSONObject(0).optString("name"));
                eyVar.setPoiName(strB7);
                str3 = strB7;
            } else {
                str3 = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray2.length() > 0) {
                eyVar.setAoiName(b(jSONArrayOptJSONArray2.getJSONObject(0).optString("name")));
            }
            a(eyVar, strB, str2, strB3, strB5, strB6, str3, strB4);
            return eyVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final ey a(String str, Context context, bv bvVar, es esVar) {
        ey eyVar = new ey("");
        eyVar.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(m.e(context));
            String str2 = (String) ((List) bvVar.f91809b.get("gsid")).get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = bvVar.f91810c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                esVar.f("#0702");
                StringBuilder sb2 = this.f92404a;
                sb2.append("json is error:");
                sb2.append(str);
                sb2.append(stringBuffer);
                sb2.append("#0702");
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            String string3 = jSONObject.getString("infocode");
            if ("0".equals(string)) {
                esVar.f("#0701");
                StringBuilder sb3 = this.f92404a;
                sb3.append("auth fail:");
                sb3.append(string2);
                sb3.append(stringBuffer);
                sb3.append("#0701");
                gb.a(bvVar.f91811d, string3, string2);
            }
        } catch (Throwable th) {
            esVar.f("#0703");
            StringBuilder sb4 = this.f92404a;
            sb4.append("json exception error:");
            sb4.append(th.getMessage());
            sb4.append(stringBuffer);
            sb4.append("#0703");
            fv.a(th, "parser", "paseAuthFailurJson");
        }
        eyVar.setLocationDetail(this.f92404a.toString());
        if (this.f92404a.length() > 0) {
            StringBuilder sb5 = this.f92404a;
            sb5.delete(0, sb5.length());
        }
        return eyVar;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.f92405b = new AMapLocationClientOption();
        } else {
            this.f92405b = aMapLocationClientOption;
        }
    }

    private void a(ey eyVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str2)) {
            a(str, str2, sb2);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb2.append(str3);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb2.append(str4);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb2.append(str5);
            sb2.append(" ");
        }
        if (!TextUtils.isEmpty(str6)) {
            a(str7, str6, sb2, eyVar);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", eyVar.getCityCode());
        bundle.putString("desc", sb2.toString());
        bundle.putString("adcode", eyVar.getAdCode());
        eyVar.setExtras(bundle);
        eyVar.g(sb2.toString());
        String adCode = eyVar.getAdCode();
        eyVar.setAddress((adCode == null || adCode.trim().length() <= 0 || this.f92405b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) ? sb2.toString() : sb2.toString().replace(" ", ""));
    }

    private static void a(ey eyVar, short s10) {
        if ("-1".equals(eyVar.d())) {
            if (s10 == 101) {
                s10 = 100;
            }
            eyVar.setConScenario(s10);
        } else {
            if (s10 == -1) {
                s10 = 0;
            } else if (s10 == 0) {
                s10 = -1;
            }
            eyVar.setConScenario(s10);
        }
    }

    private void a(String str, String str2, StringBuilder sb2) {
        if (this.f92405b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
        } else if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb2.append(str2);
        sb2.append(" ");
    }

    private void a(String str, String str2, StringBuilder sb2, ey eyVar) {
        String strConcat;
        if (TextUtils.isEmpty(str) || this.f92405b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            sb2.append("Near ".concat(String.valueOf(str2)));
            strConcat = "Near ".concat(String.valueOf(str2));
        } else {
            sb2.append("靠近");
            sb2.append(str2);
            sb2.append(" ");
            strConcat = "在" + str2 + "附近";
        }
        eyVar.setDescription(strConcat);
    }
}