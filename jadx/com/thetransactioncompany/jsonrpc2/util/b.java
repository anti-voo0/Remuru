package com.thetransactioncompany.jsonrpc2.util;

/* JADX INFO: compiled from: ParamsRetriever.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    protected static <T extends Enum<T>> T a(String str, Class<T> cls, boolean z10) {
        for (T t10 : cls.getEnumConstants()) {
            if (z10) {
                if (t10.toString().equalsIgnoreCase(str)) {
                    return t10;
                }
            } else if (t10.toString().equals(str)) {
                return t10;
            }
        }
        return null;
    }

    protected static String b(String str, String[] strArr, boolean z10) {
        for (String str2 : strArr) {
            if (z10) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            } else if (str2.equals(str)) {
                return str2;
            }
        }
        return null;
    }

    public abstract int c();
}