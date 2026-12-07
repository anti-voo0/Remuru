package com.amap.api.services.core;

import android.content.Context;
import com.amap.api.col.s.d3;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: compiled from: SearchUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String a(Context context) {
        try {
            return context.getApplicationContext().getPackageName();
        } catch (Throwable th) {
            d3.h(th, "SearchUtils", "getPkgName");
            return null;
        }
    }

    public static String b(Context context) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String upperCase = Integer.toHexString(b10 & 255).toUpperCase(Locale.US);
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                stringBuffer.append(":");
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            d3.h(th, "SearchUtils", "getSHA1");
            return null;
        }
    }

    public static String c() {
        return "7.9.0";
    }
}