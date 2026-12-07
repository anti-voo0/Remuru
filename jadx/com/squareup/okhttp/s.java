package com.squareup.okhttp;

import androidx.fragment.app.v0;
import java.io.EOFException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.text.Typography;

/* JADX INFO: compiled from: HttpUrl.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f95234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f95235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f95236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f95237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f95238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<String> f95239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f95240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f95241i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f95228p = " \"'<>#&=";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f95229q = "\\^`{|}";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f95230r = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f95231s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f95232t = " \"#<>\\^`{|}";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f95223k = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f95224l = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f95225m = " \"<>^`{}|/\\?#";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final String f95226n = "[]";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f95227o = " \"'<>#";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char[] f95222j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: compiled from: HttpUrl.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f95242a;

        static {
            int[] iArr = new int[b.a.values().length];
            f95242a = iArr;
            try {
                iArr[b.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95242a[b.a.INVALID_HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f95242a[b.a.UNSUPPORTED_SCHEME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f95242a[b.a.MISSING_SCHEME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f95242a[b.a.INVALID_PORT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: HttpUrl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f95243a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f95246d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<String> f95248f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<String> f95249g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f95250h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f95244b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f95245c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f95247e = -1;

        /* JADX INFO: compiled from: HttpUrl.java */
        enum a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public b() {
            ArrayList arrayList = new ArrayList();
            this.f95248f = arrayList;
            arrayList.add("");
        }

        private static int A(String str, int i10, int i11) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == ':') {
                    return i10;
                }
                if (cCharAt == '[') {
                    do {
                        i10++;
                        if (i10 < i11) {
                        }
                    } while (str.charAt(i10) != ']');
                }
                i10++;
            }
            return i11;
        }

        private void B(String str, int i10, int i11, boolean z10, boolean z11) throws EOFException {
            String strE = s.e(str, i10, i11, " \"<>^`{}|/\\?#", z11, false, true);
            if (t(strE)) {
                return;
            }
            if (u(strE)) {
                y();
                return;
            }
            if (((String) androidx.appcompat.view.menu.d.a(this.f95248f, 1)).isEmpty()) {
                List<String> list = this.f95248f;
                list.set(list.size() - 1, strE);
            } else {
                this.f95248f.add(strE);
            }
            if (z10) {
                this.f95248f.add("");
            }
        }

        private void E(String str) {
            for (int size = this.f95249g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.f95249g.get(size))) {
                    this.f95249g.remove(size + 1);
                    this.f95249g.remove(size);
                    if (this.f95249g.isEmpty()) {
                        this.f95249g = null;
                        return;
                    }
                }
            }
        }

        private void I(String str, int i10, int i11) throws EOFException {
            if (i10 == i11) {
                return;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f95248f.clear();
                this.f95248f.add("");
                i10++;
            } else {
                List<String> list = this.f95248f;
                list.set(list.size() - 1, "");
            }
            int i12 = i10;
            while (i12 < i11) {
                int iJ = s.j(str, i12, i11, "/\\");
                boolean z10 = iJ < i11;
                String str2 = str;
                B(str2, i12, iJ, z10, true);
                if (z10) {
                    iJ++;
                }
                i12 = iJ;
                str = str2;
            }
        }

        private static int K(String str, int i10, int i11) {
            if (i11 - i10 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i10);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i10;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private int P(String str, int i10, int i11) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        private int Q(String str, int i10, int i11) {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
            }
            return i10;
        }

        private static int R(String str, int i10, int i11) {
            int i12 = 0;
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i12++;
                i10++;
            }
            return i12;
        }

        private static String f(String str, int i10, int i11) {
            String strD = s.D(str, i10, i11, false);
            if (!strD.startsWith("[") || !strD.endsWith("]")) {
                return j(strD);
            }
            InetAddress inetAddressI = i(strD, 1, strD.length() - 1);
            if (inetAddressI == null) {
                return null;
            }
            byte[] address = inetAddressI.getAddress();
            if (address.length == 16) {
                return s(address);
            }
            throw new AssertionError();
        }

        private static boolean g(String str) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                    return true;
                }
            }
            return false;
        }

        private static boolean h(String str, int i10, int i11, byte[] bArr, int i12) {
            int i13 = i12;
            while (i10 < i11) {
                if (i13 == bArr.length) {
                    return false;
                }
                if (i13 != i12) {
                    if (str.charAt(i10) != '.') {
                        return false;
                    }
                    i10++;
                }
                int i14 = i10;
                int i15 = 0;
                while (i14 < i11) {
                    char cCharAt = str.charAt(i14);
                    if (cCharAt < '0' || cCharAt > '9') {
                        break;
                    }
                    if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                        return false;
                    }
                    i14++;
                }
                if (i14 - i10 == 0) {
                    return false;
                }
                bArr[i13] = (byte) i15;
                i13++;
                i10 = i14;
            }
            return i13 == i12 + 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
        
            if (r4 == 16) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
        
            if (r5 != (-1)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x007e, code lost:
        
            r12 = r4 - r5;
            java.lang.System.arraycopy(r1, r5, r1, 16 - r12, r12);
            java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
        
            return java.net.InetAddress.getByAddress(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static InetAddress i(String str, int i10, int i11) {
            int i12;
            byte[] bArr = new byte[16];
            int i13 = 0;
            int i14 = -1;
            int i15 = -1;
            while (true) {
                if (i10 < i11) {
                    if (i13 != 16) {
                        int i16 = i10 + 2;
                        if (i16 <= i11 && str.regionMatches(i10, "::", 0, 2)) {
                            if (i14 == -1) {
                                i13 += 2;
                                i14 = i13;
                                if (i16 != i11) {
                                    i15 = i16;
                                    int i17 = 0;
                                    i10 = i15;
                                    while (i10 < i11) {
                                    }
                                    i12 = i10 - i15;
                                    if (i12 == 0) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                break;
                            }
                            return null;
                        }
                        if (i13 != 0) {
                            if (str.regionMatches(i10, ":", 0, 1)) {
                                i10++;
                            } else {
                                if (!str.regionMatches(i10, ".", 0, 1) || !h(str, i15, i11, bArr, i13 - 2)) {
                                    return null;
                                }
                                i13 += 2;
                            }
                        }
                        i15 = i10;
                        int i172 = 0;
                        i10 = i15;
                        while (i10 < i11) {
                            int iH = s.h(str.charAt(i10));
                            if (iH == -1) {
                                break;
                            }
                            i172 = (i172 << 4) + iH;
                            i10++;
                        }
                        i12 = i10 - i15;
                        if (i12 == 0 || i12 > 4) {
                            break;
                        }
                        int i18 = i13 + 1;
                        bArr[i13] = (byte) ((i172 >>> 8) & 255);
                        i13 += 2;
                        bArr[i18] = (byte) (i172 & 255);
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            return null;
        }

        private static String j(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                if (g(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private static String s(byte[] bArr) {
            int i10 = -1;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i12 < bArr.length) {
                int i14 = i12;
                while (i14 < 16 && bArr[i14] == 0 && bArr[i14 + 1] == 0) {
                    i14 += 2;
                }
                int i15 = i14 - i12;
                if (i15 > i13) {
                    i10 = i12;
                    i13 = i15;
                }
                i12 = i14 + 2;
            }
            okio.l lVar = new okio.l();
            while (i11 < bArr.length) {
                if (i11 == i10) {
                    lVar.p0(58);
                    i11 += i13;
                    if (i11 == 16) {
                        lVar.p0(58);
                    }
                } else {
                    if (i11 > 0) {
                        lVar.p0(58);
                    }
                    lVar.t0(((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255));
                    i11 += 2;
                }
            }
            return lVar.r2();
        }

        private boolean t(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean u(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int w(String str, int i10, int i11) {
            int i12;
            try {
                i12 = Integer.parseInt(s.e(str, i10, i11, "", false, false, true));
            } catch (NumberFormatException unused) {
            }
            if (i12 <= 0 || i12 > 65535) {
                return -1;
            }
            return i12;
        }

        private void y() {
            if (!this.f95248f.remove(r0.size() - 1).isEmpty() || this.f95248f.isEmpty()) {
                this.f95248f.add("");
            } else {
                this.f95248f.set(r0.size() - 1, "");
            }
        }

        public b C(String str) {
            this.f95249g = str != null ? s.P(s.e(str, 0, str.length(), " \"'<>#", false, true, true)) : null;
            return this;
        }

        b D() {
            int size = this.f95248f.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f95248f.set(i10, s.f(this.f95248f.get(i10), "[]", true, false, true));
            }
            List<String> list = this.f95249g;
            if (list != null) {
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str = this.f95249g.get(i11);
                    if (str != null) {
                        this.f95249g.set(i11, s.e(str, 0, str.length(), "\\^`{|}", true, true, true));
                    }
                }
            }
            String str2 = this.f95250h;
            if (str2 != null) {
                this.f95250h = s.f(str2, " \"#<>\\^`{|}", true, false, false);
            }
            return this;
        }

        public b F(String str) {
            if (str == null) {
                throw new IllegalArgumentException("encodedName == null");
            }
            if (this.f95249g == null) {
                return this;
            }
            E(s.e(str, 0, str.length(), " \"'<>#&=", true, true, true));
            return this;
        }

        public b G(String str) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (this.f95249g == null) {
                return this;
            }
            E(s.e(str, 0, str.length(), " \"'<>#&=", false, true, true));
            return this;
        }

        public b H(int i10) {
            this.f95248f.remove(i10);
            if (this.f95248f.isEmpty()) {
                this.f95248f.add("");
            }
            return this;
        }

        public b J(String str) {
            if (str == null) {
                throw new IllegalArgumentException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.f95243a = "http";
                return this;
            }
            if (!str.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            this.f95243a = "https";
            return this;
        }

        public b L(int i10, String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("encodedPathSegment == null");
            }
            String strE = s.e(str, 0, str.length(), " \"<>^`{}|/\\?#", true, false, true);
            this.f95248f.set(i10, strE);
            if (t(strE) || u(strE)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str));
            }
            return this;
        }

        public b M(String str, String str2) {
            F(str);
            b(str, str2);
            return this;
        }

        public b N(int i10, String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("pathSegment == null");
            }
            String strE = s.e(str, 0, str.length(), " \"<>^`{}|/\\?#", false, false, true);
            if (t(strE) || u(strE)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(str));
            }
            this.f95248f.set(i10, strE);
            return this;
        }

        public b O(String str, String str2) {
            G(str);
            d(str, str2);
            return this;
        }

        public b S(String str) {
            if (str == null) {
                throw new IllegalArgumentException("username == null");
            }
            this.f95244b = s.e(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#", false, false, true);
            return this;
        }

        public b a(String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("encodedPathSegment == null");
            }
            B(str, 0, str.length(), false, true);
            return this;
        }

        public b b(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("encodedName == null");
            }
            if (this.f95249g == null) {
                this.f95249g = new ArrayList();
            }
            this.f95249g.add(s.e(str, 0, str.length(), " \"'<>#&=", true, true, true));
            this.f95249g.add(str2 != null ? s.e(str2, 0, str2.length(), " \"'<>#&=", true, true, true) : null);
            return this;
        }

        public b c(String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("pathSegment == null");
            }
            B(str, 0, str.length(), false, false);
            return this;
        }

        public b d(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (this.f95249g == null) {
                this.f95249g = new ArrayList();
            }
            this.f95249g.add(s.e(str, 0, str.length(), " \"'<>#&=", false, true, true));
            this.f95249g.add(str2 != null ? s.e(str2, 0, str2.length(), " \"'<>#&=", false, true, true) : null);
            return this;
        }

        public s e() {
            if (this.f95243a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f95246d != null) {
                return new s(this, null);
            }
            throw new IllegalStateException("host == null");
        }

        int k() {
            int i10 = this.f95247e;
            return i10 != -1 ? i10 : s.i(this.f95243a);
        }

        public b l(String str) {
            this.f95250h = str != null ? s.e(str, 0, str.length(), "", true, false, false) : null;
            return this;
        }

        public b m(String str) {
            if (str == null) {
                throw new IllegalArgumentException("encodedPassword == null");
            }
            this.f95245c = s.e(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#", true, false, true);
            return this;
        }

        public b n(String str) throws EOFException {
            if (str == null) {
                throw new IllegalArgumentException("encodedPath == null");
            }
            if (!str.startsWith("/")) {
                throw new IllegalArgumentException("unexpected encodedPath: ".concat(str));
            }
            I(str, 0, str.length());
            return this;
        }

        public b o(String str) {
            this.f95249g = str != null ? s.P(s.e(str, 0, str.length(), " \"'<>#", true, true, true)) : null;
            return this;
        }

        public b p(String str) {
            if (str == null) {
                throw new IllegalArgumentException("encodedUsername == null");
            }
            this.f95244b = s.e(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#", true, false, true);
            return this;
        }

        public b q(String str) {
            this.f95250h = str != null ? s.e(str, 0, str.length(), "", false, false, false) : null;
            return this;
        }

        public b r(String str) {
            if (str == null) {
                throw new IllegalArgumentException("host == null");
            }
            String strF = f(str, 0, str.length());
            if (strF == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            this.f95246d = strF;
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f95243a);
            sb2.append("://");
            if (!this.f95244b.isEmpty() || !this.f95245c.isEmpty()) {
                sb2.append(this.f95244b);
                if (!this.f95245c.isEmpty()) {
                    sb2.append(':');
                    sb2.append(this.f95245c);
                }
                sb2.append('@');
            }
            if (this.f95246d.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.f95246d);
                sb2.append(']');
            } else {
                sb2.append(this.f95246d);
            }
            int iK = k();
            if (iK != s.i(this.f95243a)) {
                sb2.append(':');
                sb2.append(iK);
            }
            s.B(sb2, this.f95248f);
            if (this.f95249g != null) {
                sb2.append('?');
                s.w(sb2, this.f95249g);
            }
            if (this.f95250h != null) {
                sb2.append('#');
                sb2.append(this.f95250h);
            }
            return sb2.toString();
        }

        a v(s sVar, String str) throws EOFException {
            int iJ;
            int i10;
            String str2 = str;
            int iP = P(str2, 0, str2.length());
            int iQ = Q(str2, iP, str2.length());
            if (K(str2, iP, iQ) != -1) {
                if (str2.regionMatches(true, iP, "https:", 0, 6)) {
                    this.f95243a = "https";
                    iP += 6;
                    str2 = str;
                } else {
                    str2 = str;
                    if (!str2.regionMatches(true, iP, "http:", 0, 5)) {
                        return a.UNSUPPORTED_SCHEME;
                    }
                    this.f95243a = "http";
                    iP += 5;
                }
            } else {
                if (sVar == null) {
                    return a.MISSING_SCHEME;
                }
                this.f95243a = sVar.f95233a;
            }
            int iR = R(str2, iP, iQ);
            if (iR >= 2 || sVar == null || !sVar.f95233a.equals(this.f95243a)) {
                int i11 = iP + iR;
                boolean z10 = false;
                boolean z11 = false;
                while (true) {
                    iJ = s.j(str2, i11, iQ, "@/\\?#");
                    byte bCharAt = iJ != iQ ? str2.charAt(iJ) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == 35 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z10) {
                            i10 = iJ;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f95245c);
                            sb2.append("%40");
                            str2 = str;
                            sb2.append(s.e(str2, i11, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, true));
                            this.f95245c = sb2.toString();
                        } else {
                            int iJ2 = s.j(str2, i11, iJ, ":");
                            String strE = s.e(str2, i11, iJ2, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                            if (z11) {
                                strE = v0.a(new StringBuilder(), this.f95244b, "%40", strE);
                            }
                            this.f95244b = strE;
                            if (iJ2 != iJ) {
                                i10 = iJ;
                                this.f95245c = s.e(str, iJ2 + 1, i10, " \"':;<=>@[]^`{}|/\\?#", true, false, true);
                                z10 = true;
                            } else {
                                i10 = iJ;
                            }
                            str2 = str;
                            z11 = true;
                        }
                        i11 = i10 + 1;
                    }
                }
                iP = iJ;
                int iA = A(str2, i11, iP);
                int i12 = iA + 1;
                if (i12 < iP) {
                    this.f95246d = f(str2, i11, iA);
                    int iW = w(str2, i12, iP);
                    this.f95247e = iW;
                    if (iW == -1) {
                        return a.INVALID_PORT;
                    }
                } else {
                    this.f95246d = f(str2, i11, iA);
                    this.f95247e = s.i(this.f95243a);
                }
                if (this.f95246d == null) {
                    return a.INVALID_HOST;
                }
            } else {
                this.f95244b = sVar.p();
                this.f95245c = sVar.l();
                this.f95246d = sVar.f95236d;
                this.f95247e = sVar.f95237e;
                this.f95248f.clear();
                this.f95248f.addAll(sVar.n());
                if (iP == iQ || str2.charAt(iP) == '#') {
                    o(sVar.o());
                }
            }
            int iJ3 = s.j(str2, iP, iQ, "?#");
            I(str2, iP, iJ3);
            if (iJ3 < iQ && str2.charAt(iJ3) == '?') {
                int iJ4 = s.j(str2, iJ3, iQ, "#");
                this.f95249g = s.P(s.e(str2, iJ3 + 1, iJ4, " \"'<>#", true, true, true));
                iJ3 = iJ4;
            }
            if (iJ3 < iQ && str2.charAt(iJ3) == '#') {
                this.f95250h = s.e(str2, iJ3 + 1, iQ, "", true, false, false);
            }
            return a.SUCCESS;
        }

        public b x(String str) {
            if (str == null) {
                throw new IllegalArgumentException("password == null");
            }
            this.f95245c = s.e(str, 0, str.length(), " \"':;<=>@[]^`{}|/\\?#", false, false, true);
            return this;
        }

        public b z(int i10) {
            if (i10 <= 0 || i10 > 65535) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("unexpected port: ", i10));
            }
            this.f95247e = i10;
            return this;
        }
    }

    /* synthetic */ s(b bVar, a aVar) {
        this(bVar);
    }

    static void B(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append('/');
            sb2.append(list.get(i10));
        }
    }

    static String D(String str, int i10, int i11, boolean z10) {
        for (int i12 = i10; i12 < i11; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                okio.l lVar = new okio.l();
                lVar.m1(str, i10, i12);
                G(lVar, str, i12, i11, z10);
                return lVar.r2();
            }
        }
        return str.substring(i10, i11);
    }

    static String E(String str, boolean z10) {
        return D(str, 0, str.length(), z10);
    }

    private List<String> F(List<String> list, boolean z10) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String next = it.next();
            arrayList.add(next != null ? D(next, 0, next.length(), z10) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void G(okio.l lVar, String str, int i10, int i11, boolean z10) {
        int i12;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                int iH = h(str.charAt(i10 + 1));
                int iH2 = h(str.charAt(i12));
                if (iH != -1 && iH2 != -1) {
                    lVar.p0((iH << 4) + iH2);
                    i10 = i12;
                }
            } else if (iCodePointAt == 43 && z10) {
                lVar.p0(32);
            } else {
                lVar.r1(iCodePointAt);
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    static List<String> P(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 <= str.length()) {
            int iIndexOf = str.indexOf(38, i10);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i10);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i10, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i10, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i10 = iIndexOf + 1;
        }
        return arrayList;
    }

    static String e(String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12) throws EOFException {
        int iCharCount = i10;
        while (iCharCount < i11) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z12) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && !z10) || (iCodePointAt == 43 && z11)))) {
                okio.l lVar = new okio.l();
                lVar.m1(str, i10, iCharCount);
                g(lVar, str, iCharCount, i11, str2, z10, z11, z12);
                return lVar.r2();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i10, i11);
    }

    static String f(String str, String str2, boolean z10, boolean z11, boolean z12) {
        return e(str, 0, str.length(), str2, z10, z11, z12);
    }

    static void g(okio.l lVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12) throws EOFException {
        okio.l lVar2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z11) {
                    lVar.h1(z10 ? "+" : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z12) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && !z10))) {
                    if (lVar2 == null) {
                        lVar2 = new okio.l();
                    }
                    lVar2.r1(iCodePointAt);
                    while (!lVar2.c4()) {
                        byte b10 = lVar2.readByte();
                        lVar.p0(37);
                        char[] cArr = f95222j;
                        lVar.p0(cArr[((b10 & 255) >> 4) & 15]);
                        lVar.p0(cArr[b10 & com.google.common.base.c.f81826q]);
                    }
                } else {
                    lVar.r1(iCodePointAt);
                }
            }
            i10 += Character.charCount(iCodePointAt);
        }
    }

    static int h(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'a' && c10 <= 'f') {
            return c10 - 'W';
        }
        if (c10 < 'A' || c10 > 'F') {
            return -1;
        }
        return c10 - '7';
    }

    public static int i(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(String str, int i10, int i11, String str2) {
        while (i10 < i11) {
            if (str2.indexOf(str.charAt(i10)) != -1) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static s r(URI uri) {
        return y(uri.toString());
    }

    public static s s(URL url) {
        return y(url.toString());
    }

    static s t(String str) throws MalformedURLException, EOFException, UnknownHostException {
        b bVar = new b();
        b.a aVarV = bVar.v(null, str);
        int i10 = a.f95242a[aVarV.ordinal()];
        if (i10 == 1) {
            return bVar.e();
        }
        if (i10 == 2) {
            throw new UnknownHostException("Invalid host: ".concat(str));
        }
        throw new MalformedURLException("Invalid URL: " + aVarV + " for " + str);
    }

    static void w(StringBuilder sb2, List<String> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            String str = list.get(i10);
            String str2 = list.get(i10 + 1);
            if (i10 > 0) {
                sb2.append(Typography.f108789d);
            }
            sb2.append(str);
            if (str2 != null) {
                sb2.append(org.objectweb.asm.signature.b.f117579d);
                sb2.append(str2);
            }
        }
    }

    public static s y(String str) {
        b bVar = new b();
        if (bVar.v(null, str) == b.a.SUCCESS) {
            return bVar.e();
        }
        return null;
    }

    public List<String> A() {
        return this.f95238f;
    }

    public int C() {
        return this.f95238f.size();
    }

    public int H() {
        return this.f95237e;
    }

    public String I() {
        if (this.f95239g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        w(sb2, this.f95239g);
        return sb2.toString();
    }

    public String J(String str) {
        List<String> list = this.f95239g;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            if (str.equals(this.f95239g.get(i10))) {
                return this.f95239g.get(i10 + 1);
            }
        }
        return null;
    }

    public String K(int i10) {
        return this.f95239g.get(i10 * 2);
    }

    public Set<String> L() {
        if (this.f95239g == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.f95239g.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            linkedHashSet.add(this.f95239g.get(i10));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public String M(int i10) {
        return this.f95239g.get((i10 * 2) + 1);
    }

    public List<String> N(String str) {
        if (this.f95239g == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f95239g.size();
        for (int i10 = 0; i10 < size; i10 += 2) {
            if (str.equals(this.f95239g.get(i10))) {
                arrayList.add(this.f95239g.get(i10 + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int O() {
        List<String> list = this.f95239g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    public s Q(String str) {
        b bVar = new b();
        if (bVar.v(this, str) == b.a.SUCCESS) {
            return bVar.e();
        }
        return null;
    }

    public String R() {
        return this.f95233a;
    }

    public URI S() {
        try {
            b bVarX = x();
            bVarX.D();
            return new URI(bVarX.toString());
        } catch (URISyntaxException unused) {
            throw new IllegalStateException("not valid as a java.net.URI: " + this.f95241i);
        }
    }

    public URL T() {
        try {
            return new URL(this.f95241i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String U() {
        return this.f95234b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && ((s) obj).f95241i.equals(this.f95241i);
    }

    public int hashCode() {
        return this.f95241i.hashCode();
    }

    public String k() {
        if (this.f95240h == null) {
            return null;
        }
        return this.f95241i.substring(this.f95241i.indexOf(35) + 1);
    }

    public String l() {
        if (this.f95235c.isEmpty()) {
            return "";
        }
        return this.f95241i.substring(this.f95241i.indexOf(58, this.f95233a.length() + 3) + 1, this.f95241i.indexOf(64));
    }

    public String m() {
        int iIndexOf = this.f95241i.indexOf(47, this.f95233a.length() + 3);
        String str = this.f95241i;
        return this.f95241i.substring(iIndexOf, j(str, iIndexOf, str.length(), "?#"));
    }

    public List<String> n() {
        int iIndexOf = this.f95241i.indexOf(47, this.f95233a.length() + 3);
        String str = this.f95241i;
        int iJ = j(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iJ) {
            int i10 = iIndexOf + 1;
            int iJ2 = j(this.f95241i, i10, iJ, "/");
            arrayList.add(this.f95241i.substring(i10, iJ2));
            iIndexOf = iJ2;
        }
        return arrayList;
    }

    public String o() {
        if (this.f95239g == null) {
            return null;
        }
        int iIndexOf = this.f95241i.indexOf(63);
        int i10 = iIndexOf + 1;
        String str = this.f95241i;
        return this.f95241i.substring(i10, j(str, iIndexOf + 2, str.length(), "#"));
    }

    public String p() {
        if (this.f95234b.isEmpty()) {
            return "";
        }
        int length = this.f95233a.length() + 3;
        String str = this.f95241i;
        return this.f95241i.substring(length, j(str, length, str.length(), ":@"));
    }

    public String q() {
        return this.f95240h;
    }

    public String toString() {
        return this.f95241i;
    }

    public String u() {
        return this.f95236d;
    }

    public boolean v() {
        return this.f95233a.equals("https");
    }

    public b x() {
        b bVar = new b();
        bVar.f95243a = this.f95233a;
        bVar.f95244b = p();
        bVar.f95245c = l();
        bVar.f95246d = this.f95236d;
        bVar.f95247e = this.f95237e != i(this.f95233a) ? this.f95237e : -1;
        bVar.f95248f.clear();
        bVar.f95248f.addAll(n());
        bVar.o(o());
        bVar.f95250h = k();
        return bVar;
    }

    public String z() {
        return this.f95235c;
    }

    private s(b bVar) {
        this.f95233a = bVar.f95243a;
        this.f95234b = E(bVar.f95244b, false);
        this.f95235c = E(bVar.f95245c, false);
        this.f95236d = bVar.f95246d;
        this.f95237e = bVar.k();
        this.f95238f = F(bVar.f95248f, false);
        List<String> list = bVar.f95249g;
        this.f95239g = list != null ? F(list, true) : null;
        String str = bVar.f95250h;
        this.f95240h = str != null ? E(str, false) : null;
        this.f95241i = bVar.toString();
    }
}