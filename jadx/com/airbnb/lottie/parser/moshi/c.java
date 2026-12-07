package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.l;
import okio.m;
import okio.n;
import okio.o;
import okio.q0;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f70660g = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f70661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f70662b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String[] f70663c = new String[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f70664d = new int[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f70665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f70666f;

    /* JADX INFO: compiled from: JsonReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String[] f70667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q0 f70668b;

        private a(String[] strArr, q0 q0Var) {
            this.f70667a = strArr;
            this.f70668b = q0Var;
        }

        public static a a(String... strArr) {
            try {
                o[] oVarArr = new o[strArr.length];
                l lVar = new l();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    c.y(lVar, strArr[i10]);
                    lVar.readByte();
                    oVarArr[i10] = lVar.j2();
                }
                return new a((String[]) strArr.clone(), q0.q(oVarArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: compiled from: JsonReader.java */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f70660g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f70660g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    c() {
    }

    public static c p(n nVar) {
        return new e(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(m mVar, String str) throws IOException {
        String str2;
        String[] strArr = f70660g;
        mVar.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        mVar.c1(str, i10, i11);
                    }
                    mVar.i3(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                }
                mVar.i3(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            mVar.c1(str, i10, length);
        }
        mVar.writeByte(34);
    }

    public abstract void b() throws IOException;

    public abstract void c() throws IOException;

    public abstract void d() throws IOException;

    public abstract void e() throws IOException;

    public abstract boolean f() throws IOException;

    public abstract boolean g() throws IOException;

    public final String getPath() {
        return d.a(this.f70661a, this.f70662b, this.f70663c, this.f70664d);
    }

    public abstract double h() throws IOException;

    public abstract int i() throws IOException;

    public abstract String k() throws IOException;

    public abstract String o() throws IOException;

    public abstract b r() throws IOException;

    final void t(int i10) {
        int i11 = this.f70661a;
        int[] iArr = this.f70662b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new com.airbnb.lottie.parser.moshi.a("Nesting too deep at " + getPath());
            }
            this.f70662b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f70663c;
            this.f70663c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f70664d;
            this.f70664d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f70662b;
        int i12 = this.f70661a;
        this.f70661a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int u(a aVar) throws IOException;

    public abstract void v() throws IOException;

    public abstract void x() throws IOException;

    final com.airbnb.lottie.parser.moshi.b z(String str) throws com.airbnb.lottie.parser.moshi.b {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, " at path ");
        sbA.append(getPath());
        throw new com.airbnb.lottie.parser.moshi.b(sbA.toString());
    }
}