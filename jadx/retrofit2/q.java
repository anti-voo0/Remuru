package retrofit2;

import androidx.camera.camera2.internal.q2;
import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.s;
import okhttp3.u;
import okhttp3.v;
import okhttp3.y;

/* JADX INFO: compiled from: RequestBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f118425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.v f118426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.h
    private String f118427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private v.a f118428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0.a f118429e = new d0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u.a f118430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.h
    private okhttp3.x f118431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f118432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @tb.h
    private y.a f118433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @tb.h
    private s.a f118434j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @tb.h
    private e0 f118435k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f118423m = " \"<>^`{}|\\?#";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char[] f118422l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f118424n = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: compiled from: RequestBuilder.java */
    private static class a extends e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e0 f118436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final okhttp3.x f118437c;

        a(e0 e0Var, okhttp3.x xVar) {
            this.f118436b = e0Var;
            this.f118437c = xVar;
        }

        @Override // okhttp3.e0
        public long a() throws IOException {
            return this.f118436b.a();
        }

        @Override // okhttp3.e0
        public okhttp3.x b() {
            return this.f118437c;
        }

        @Override // okhttp3.e0
        public void r(okio.m mVar) throws IOException {
            this.f118436b.r(mVar);
        }
    }

    q(String str, okhttp3.v vVar, @tb.h String str2, @tb.h okhttp3.u uVar, @tb.h okhttp3.x xVar, boolean z10, boolean z11, boolean z12) {
        this.f118425a = str;
        this.f118426b = vVar;
        this.f118427c = str2;
        this.f118431g = xVar;
        this.f118432h = z10;
        if (uVar != null) {
            this.f118430f = uVar.m();
        } else {
            this.f118430f = new u.a();
        }
        if (z11) {
            this.f118434j = new s.a();
        } else if (z12) {
            y.a aVar = new y.a();
            this.f118433i = aVar;
            aVar.g(okhttp3.y.f115680l);
        }
    }

    private static String i(String str, boolean z10) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                okio.l lVar = new okio.l();
                lVar.m1(str, 0, iCharCount);
                j(lVar, str, iCharCount, length, z10);
                return lVar.r2();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    private static void j(okio.l lVar, String str, int i10, int i11, boolean z10) throws EOFException {
        okio.l lVar2 = null;
        while (i10 < i11) {
            int iCodePointAt = str.codePointAt(i10);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (lVar2 == null) {
                        lVar2 = new okio.l();
                    }
                    lVar2.r1(iCodePointAt);
                    while (!lVar2.c4()) {
                        byte b10 = lVar2.readByte();
                        lVar.p0(37);
                        char[] cArr = f118422l;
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

    void a(String str, String str2, boolean z10) {
        if (z10) {
            this.f118434j.b(str, str2);
        } else {
            this.f118434j.a(str, str2);
        }
    }

    void b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f118430f.b(str, str2);
            return;
        }
        try {
            this.f118431g = okhttp3.x.h(str2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(q2.a("Malformed content type: ", str2), e10);
        }
    }

    void c(okhttp3.u uVar) {
        this.f118430f.e(uVar);
    }

    void d(okhttp3.u uVar, e0 e0Var) {
        this.f118433i.c(uVar, e0Var);
    }

    void e(y.c cVar) {
        this.f118433i.d(cVar);
    }

    void f(String str, String str2, boolean z10) throws EOFException {
        if (this.f118427c == null) {
            throw new AssertionError();
        }
        String strI = i(str2, z10);
        String strReplace = this.f118427c.replace("{" + str + "}", strI);
        if (f118424n.matcher(strReplace).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(str2));
        }
        this.f118427c = strReplace;
    }

    void g(String str, @tb.h String str2, boolean z10) {
        String str3 = this.f118427c;
        if (str3 != null) {
            v.a aVarI = this.f118426b.I(str3);
            this.f118428d = aVarI;
            if (aVarI == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f118426b + ", Relative: " + this.f118427c);
            }
            this.f118427c = null;
        }
        if (z10) {
            this.f118428d.c(str, str2);
        } else {
            this.f118428d.g(str, str2);
        }
    }

    <T> void h(Class<T> cls, @tb.h T t10) {
        this.f118429e.z(cls, t10);
    }

    d0.a k() {
        okhttp3.v vVarW;
        v.a aVar = this.f118428d;
        if (aVar != null) {
            vVarW = aVar.h();
        } else {
            vVarW = this.f118426b.W(this.f118427c);
            if (vVarW == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f118426b + ", Relative: " + this.f118427c);
            }
        }
        e0 aVar2 = this.f118435k;
        if (aVar2 == null) {
            s.a aVar3 = this.f118434j;
            if (aVar3 != null) {
                aVar2 = aVar3.c();
            } else {
                y.a aVar4 = this.f118433i;
                if (aVar4 != null) {
                    aVar2 = aVar4.f();
                } else if (this.f118432h) {
                    aVar2 = e0.f114707a.f(null, new byte[0]);
                }
            }
        }
        okhttp3.x xVar = this.f118431g;
        if (xVar != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, xVar);
            } else {
                this.f118430f.b("Content-Type", xVar.toString());
            }
        }
        return this.f118429e.D(vVarW).o(this.f118430f.i()).p(this.f118425a, aVar2);
    }

    void l(e0 e0Var) {
        this.f118435k = e0Var;
    }

    void m(Object obj) {
        this.f118427c = obj.toString();
    }
}