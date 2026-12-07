package org.apache.log4j.helpers;

/* JADX INFO: loaded from: classes7.dex */
public class Transform {
    private static final int CDATA_END_LEN = 3;
    private static final String CDATA_EMBEDED_END = "]]>]]&gt;<![CDATA[";
    private static final String CDATA_START = "<![CDATA[";
    private static final String CDATA_END = "]]>";
    private static final String CDATA_PSEUDO_END = "]]&gt;";

    public static void appendEscapingCDATA(StringBuffer stringBuffer, String str) {
        if (str != null) {
            int iIndexOf = str.indexOf("]]>");
            if (iIndexOf < 0) {
                stringBuffer.append(str);
                return;
            }
            int i10 = 0;
            while (iIndexOf > -1) {
                stringBuffer.append(str.substring(i10, iIndexOf));
                stringBuffer.append("]]>]]&gt;<![CDATA[");
                i10 = CDATA_END_LEN + iIndexOf;
                if (i10 >= str.length()) {
                    return;
                } else {
                    iIndexOf = str.indexOf("]]>", i10);
                }
            }
            stringBuffer.append(str.substring(i10));
        }
    }

    public static String escapeTags(String str) {
        if (str == null || str.length() == 0 || (str.indexOf(34) == -1 && str.indexOf(38) == -1 && str.indexOf(60) == -1 && str.indexOf(62) == -1)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + 6);
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt > '>') {
                stringBuffer.append(cCharAt);
            } else if (cCharAt == '<') {
                stringBuffer.append("&lt;");
            } else if (cCharAt == '>') {
                stringBuffer.append("&gt;");
            } else if (cCharAt == '&') {
                stringBuffer.append("&amp;");
            } else if (cCharAt == '\"') {
                stringBuffer.append("&quot;");
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }
}