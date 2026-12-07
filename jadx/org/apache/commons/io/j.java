package org.apache.commons.io;

import androidx.compose.runtime.l2;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: FilenameUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f116244c = '/';

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f116245d = '\\';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f116247f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f116242a = '.';

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f116243b = Character.toString(f116242a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f116246e = File.separatorChar;

    static {
        if (z()) {
            f116247f = '/';
        } else {
            f116247f = '\\';
        }
    }

    public static String A(String str) {
        return e(str, f116246e, true);
    }

    public static String B(String str, boolean z10) {
        return e(str, z10 ? '/' : '\\', true);
    }

    public static String C(String str) {
        return e(str, f116246e, false);
    }

    public static String D(String str, boolean z10) {
        return e(str, z10 ? '/' : '\\', false);
    }

    public static String E(String str) {
        if (str == null) {
            return null;
        }
        int iT = t(str);
        return iT == -1 ? str : str.substring(0, iT);
    }

    public static String F(String str) {
        if (str == null) {
            return null;
        }
        return z() ? H(str) : G(str);
    }

    public static String G(String str) {
        return (str == null || str.indexOf(92) == -1) ? str : str.replace('\\', '/');
    }

    public static String H(String str) {
        return (str == null || str.indexOf(47) == -1) ? str : str.replace('/', '\\');
    }

    static String[] I(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            char c10 = charArray[i10];
            if (c10 == '?' || c10 == '*') {
                if (sb2.length() != 0) {
                    arrayList.add(sb2.toString());
                    sb2.setLength(0);
                }
                if (charArray[i10] == '?') {
                    arrayList.add("?");
                } else if (arrayList.isEmpty() || (i10 > 0 && !((String) l2.a(arrayList, 1)).equals("*"))) {
                    arrayList.add("*");
                }
            } else {
                sb2.append(c10);
            }
        }
        if (sb2.length() != 0) {
            arrayList.add(sb2.toString());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean J(String str, String str2) {
        return K(str, str2, l.f116251c);
    }

    public static boolean K(String str, String str2, l lVar) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            if (lVar == null) {
                lVar = l.f116251c;
            }
            String[] strArrI = I(str2);
            Stack stack = new Stack();
            boolean z10 = false;
            int length = 0;
            int i10 = 0;
            do {
                if (stack.size() > 0) {
                    int[] iArr = (int[]) stack.pop();
                    i10 = iArr[0];
                    length = iArr[1];
                    z10 = true;
                }
                while (i10 < strArrI.length) {
                    if (strArrI[i10].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z10 = false;
                        i10++;
                    } else if (strArrI[i10].equals("*")) {
                        if (i10 == strArrI.length - 1) {
                            length = str.length();
                        }
                        z10 = true;
                        i10++;
                    } else {
                        if (z10) {
                            length = lVar.d(str, length, strArrI[i10]);
                            if (length == -1) {
                                break;
                            }
                            int iD = lVar.d(str, length + 1, strArrI[i10]);
                            if (iD >= 0) {
                                stack.push(new int[]{i10, iD});
                            }
                            length = strArrI[i10].length() + length;
                            z10 = false;
                        } else {
                            if (!lVar.e(str, length, strArrI[i10])) {
                                break;
                            }
                            length = strArrI[i10].length() + length;
                            z10 = false;
                        }
                        i10++;
                    }
                }
                if (i10 == strArrI.length && length == str.length()) {
                    return true;
                }
            } while (stack.size() > 0);
        }
        return false;
    }

    public static boolean L(String str, String str2) {
        return K(str, str2, l.f116253e);
    }

    public static String a(String str, String str2) {
        int iS = s(str2);
        if (iS < 0) {
            return null;
        }
        if (iS > 0) {
            return A(str2);
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return A(str2);
        }
        if (y(str.charAt(length - 1))) {
            return A(str + str2);
        }
        return A(str + '/' + str2);
    }

    public static boolean b(String str, String str2) throws IOException {
        if (str == null) {
            throw new IllegalArgumentException("Directory must not be null");
        }
        if (str2 == null) {
            return false;
        }
        l lVar = l.f116253e;
        if (lVar.c(str, str2)) {
            return false;
        }
        return lVar.f(str2, str);
    }

    private static String c(String str, boolean z10) {
        int iS;
        if (str == null || (iS = s(str)) < 0) {
            return null;
        }
        if (iS >= str.length()) {
            return z10 ? r(str) : str;
        }
        int iU = u(str);
        if (iU < 0) {
            return str.substring(0, iS);
        }
        int i10 = iU + (z10 ? 1 : 0);
        if (i10 == 0) {
            i10++;
        }
        return str.substring(0, i10);
    }

    private static String d(String str, int i10) {
        int iS;
        if (str == null || (iS = s(str)) < 0) {
            return null;
        }
        int iU = u(str);
        int i11 = i10 + iU;
        return (iS >= str.length() || iU < 0 || iS >= i11) ? "" : str.substring(iS, i11);
    }

    private static String e(String str, char c10, boolean z10) {
        boolean z11;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return str;
        }
        int iS = s(str);
        if (iS < 0) {
            return null;
        }
        int i10 = length + 2;
        char[] cArr = new char[i10];
        str.getChars(0, str.length(), cArr, 0);
        char c11 = f116246e;
        if (c10 == c11) {
            c11 = f116247f;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (cArr[i11] == c11) {
                cArr[i11] = c10;
            }
        }
        if (cArr[length - 1] != c10) {
            cArr[length] = c10;
            length++;
            z11 = false;
        } else {
            z11 = true;
        }
        int i12 = iS + 1;
        int i13 = i12;
        while (i13 < length) {
            if (cArr[i13] == c10) {
                int i14 = i13 - 1;
                if (cArr[i14] == c10) {
                    System.arraycopy(cArr, i13, cArr, i14, length - i13);
                    length--;
                    i13--;
                }
            }
            i13++;
        }
        int i15 = i12;
        while (i15 < length) {
            if (cArr[i15] == c10) {
                int i16 = i15 - 1;
                if (cArr[i16] == '.' && (i15 == i12 || cArr[i15 - 2] == c10)) {
                    if (i15 == length - 1) {
                        z11 = true;
                    }
                    System.arraycopy(cArr, i15 + 1, cArr, i16, length - i15);
                    length -= 2;
                    i15--;
                }
            }
            i15++;
        }
        int i17 = iS + 2;
        int i18 = i17;
        while (i18 < length) {
            if (cArr[i18] == c10 && cArr[i18 - 1] == '.' && cArr[i18 - 2] == '.' && (i18 == i17 || cArr[i18 - 3] == c10)) {
                if (i18 == i17) {
                    return null;
                }
                if (i18 == length - 1) {
                    z11 = true;
                }
                int i19 = i18 - 4;
                while (true) {
                    if (i19 < iS) {
                        int i20 = i18 + 1;
                        System.arraycopy(cArr, i20, cArr, iS, length - i18);
                        length -= i20 - iS;
                        i18 = i12;
                        break;
                    }
                    if (cArr[i19] == c10) {
                        int i21 = i19 + 1;
                        System.arraycopy(cArr, i18 + 1, cArr, i21, length - i18);
                        length -= i18 - i19;
                        i18 = i21;
                        break;
                    }
                    i19--;
                }
            }
            i18++;
        }
        return length <= 0 ? "" : length <= iS ? new String(cArr, 0, length) : (z11 && z10) ? new String(cArr, 0, length) : new String(cArr, 0, length - 1);
    }

    public static boolean f(String str, String str2) {
        return g(str, str2, false, l.f116251c);
    }

    public static boolean g(String str, String str2, boolean z10, l lVar) {
        if (str == null || str2 == null) {
            return str == null && str2 == null;
        }
        if (z10) {
            str = A(str);
            str2 = A(str2);
            if (str == null || str2 == null) {
                throw new NullPointerException("Error normalizing one or both of the file names");
            }
        }
        if (lVar == null) {
            lVar = l.f116251c;
        }
        return lVar.c(str, str2);
    }

    public static boolean h(String str, String str2) {
        return g(str, str2, true, l.f116251c);
    }

    public static boolean i(String str, String str2) {
        return g(str, str2, true, l.f116253e);
    }

    public static boolean j(String str, String str2) {
        return g(str, str2, false, l.f116253e);
    }

    public static String k(String str) {
        return E(o(str));
    }

    public static String l(String str) {
        if (str == null) {
            return null;
        }
        int iT = t(str);
        return iT == -1 ? "" : str.substring(iT + 1);
    }

    public static String m(String str) {
        return c(str, true);
    }

    public static String n(String str) {
        return c(str, false);
    }

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(u(str) + 1);
    }

    public static String p(String str) {
        return d(str, 1);
    }

    public static String q(String str) {
        return d(str, 0);
    }

    public static String r(String str) {
        int iS;
        if (str != null && (iS = s(str)) >= 0) {
            return iS > str.length() ? str.concat("/") : str.substring(0, iS);
        }
        return null;
    }

    public static int s(String str) {
        int iMin;
        if (str == null) {
            return -1;
        }
        int length = str.length();
        if (length == 0) {
            return 0;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == ':') {
            return -1;
        }
        if (length == 1) {
            if (cCharAt == '~') {
                return 2;
            }
            return y(cCharAt) ? 1 : 0;
        }
        if (cCharAt == '~') {
            int iIndexOf = str.indexOf(47, 1);
            int iIndexOf2 = str.indexOf(92, 1);
            if (iIndexOf == -1 && iIndexOf2 == -1) {
                return length + 1;
            }
            if (iIndexOf == -1) {
                iIndexOf = iIndexOf2;
            }
            if (iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            iMin = Math.min(iIndexOf, iIndexOf2);
        } else {
            char cCharAt2 = str.charAt(1);
            if (cCharAt2 == ':') {
                char upperCase = Character.toUpperCase(cCharAt);
                if (upperCase < 'A' || upperCase > 'Z') {
                    return -1;
                }
                return (length == 2 || !y(str.charAt(2))) ? 2 : 3;
            }
            if (!y(cCharAt) || !y(cCharAt2)) {
                return y(cCharAt) ? 1 : 0;
            }
            int iIndexOf3 = str.indexOf(47, 2);
            int iIndexOf4 = str.indexOf(92, 2);
            if ((iIndexOf3 == -1 && iIndexOf4 == -1) || iIndexOf3 == 2 || iIndexOf4 == 2) {
                return -1;
            }
            if (iIndexOf3 == -1) {
                iIndexOf3 = iIndexOf4;
            }
            if (iIndexOf4 == -1) {
                iIndexOf4 = iIndexOf3;
            }
            iMin = Math.min(iIndexOf3, iIndexOf4);
        }
        return iMin + 1;
    }

    public static int t(String str) {
        int iLastIndexOf;
        if (str != null && u(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static int u(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    public static boolean v(String str, String str2) {
        if (str == null) {
            return false;
        }
        return (str2 == null || str2.length() == 0) ? t(str) == -1 : l(str).equals(str2);
    }

    public static boolean w(String str, Collection<String> collection) {
        if (str == null) {
            return false;
        }
        if (collection == null || collection.isEmpty()) {
            return t(str) == -1;
        }
        String strL = l(str);
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            if (strL.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(String str, String[] strArr) {
        if (str == null) {
            return false;
        }
        if (strArr == null || strArr.length == 0) {
            return t(str) == -1;
        }
        String strL = l(str);
        for (String str2 : strArr) {
            if (strL.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean y(char c10) {
        return c10 == '/' || c10 == '\\';
    }

    static boolean z() {
        return f116246e == '\\';
    }
}