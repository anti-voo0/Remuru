package net.minidev.json;

import java.io.IOException;

/* JADX INFO: compiled from: JStylerObj.java */
/* JADX INFO: loaded from: classes7.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f112375a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f112376b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f112377c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f112378d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f112379e = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class b implements h {
        private b() {
        }

        @Override // net.minidev.json.k.h
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt == '/') {
                        appendable.append("\\/");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt(cCharAt & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class c implements h {
        private c() {
        }

        @Override // net.minidev.json.k.h
        public void a(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt(cCharAt & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exception");
            }
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class d implements g {
        private d() {
        }

        @Override // net.minidev.json.k.g
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if (k.c(cCharAt) || k.g(cCharAt)) {
                return true;
            }
            for (int i10 = 1; i10 < length; i10++) {
                char cCharAt2 = str.charAt(i10);
                if (k.e(cCharAt2) || k.g(cCharAt2)) {
                    return true;
                }
            }
            if (k.a(str)) {
                return true;
            }
            char cCharAt3 = str.charAt(0);
            if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
                int i11 = 1;
                while (i11 < length) {
                    cCharAt3 = str.charAt(i11);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
                if (cCharAt3 == '.') {
                    i11++;
                }
                while (i11 < length) {
                    cCharAt3 = str.charAt(i11);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
                if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                    int i12 = i11 + 1;
                    if (i12 == length) {
                        return false;
                    }
                    char cCharAt4 = str.charAt(i12);
                    if (cCharAt4 == '+' || cCharAt4 == '-') {
                        i11 += 2;
                        str.charAt(i11);
                    } else {
                        i11 = i12;
                    }
                }
                if (i11 == length) {
                    return false;
                }
                while (i11 < length) {
                    char cCharAt5 = str.charAt(i11);
                    if (cCharAt5 < '0' || cCharAt5 > '9') {
                        break;
                    }
                    i11++;
                }
                if (i11 == length) {
                    return true;
                }
            }
            return false;
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class e implements g {
        private e() {
        }

        @Override // net.minidev.json.k.g
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
                return true;
            }
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt2 = str.charAt(i10);
                if (k.b(cCharAt2) || k.c(cCharAt2) || k.d(cCharAt2) || k.g(cCharAt2)) {
                    return true;
                }
            }
            return k.a(str);
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JStylerObj.java */
    static class f implements g {
        private f() {
        }

        @Override // net.minidev.json.k.g
        public boolean a(String str) {
            return true;
        }

        f(a aVar) {
        }
    }

    /* JADX INFO: compiled from: JStylerObj.java */
    public interface g {
        boolean a(String str);
    }

    /* JADX INFO: compiled from: JStylerObj.java */
    public interface h {
        void a(String str, Appendable appendable);
    }

    k() {
    }

    public static boolean a(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'n') {
            return str.equals("null");
        }
        if (cCharAt == 't') {
            return str.equals("true");
        }
        if (cCharAt == 'f') {
            return str.equals("false");
        }
        if (cCharAt == 'N') {
            return str.equals("NaN");
        }
        return false;
    }

    public static boolean b(char c10) {
        return c10 == '\r' || c10 == '\n' || c10 == '\t' || c10 == ' ';
    }

    public static boolean c(char c10) {
        return c10 == '{' || c10 == '[' || c10 == ',' || c10 == '}' || c10 == ']' || c10 == ':' || c10 == '\'' || c10 == '\"';
    }

    public static boolean d(char c10) {
        return c10 == '\b' || c10 == '\f' || c10 == '\n';
    }

    public static boolean e(char c10) {
        return c10 == '}' || c10 == ']' || c10 == ',' || c10 == ':';
    }

    public static boolean f(char c10) {
        return c10 == '{' || c10 == '[' || c10 == ',' || c10 == ':';
    }

    public static boolean g(char c10) {
        if (c10 >= 0 && c10 <= 31) {
            return true;
        }
        if (c10 < 127 || c10 > 159) {
            return c10 >= 8192 && c10 <= 8447;
        }
        return true;
    }
}