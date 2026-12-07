package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.x;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: StatusLine.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f95143d = 307;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f95144e = 308;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f95145f = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f95146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f95147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f95148c;

    public p(x xVar, int i10, String str) {
        this.f95146a = xVar;
        this.f95147b = i10;
        this.f95148c = str;
    }

    public static p a(a0 a0Var) {
        return new p(a0Var.A(), a0Var.o(), a0Var.w());
    }

    public static p b(String str) throws IOException {
        x xVar;
        int i10;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i10 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                xVar = x.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                xVar = x.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            xVar = x.HTTP_1_0;
            i10 = 4;
        }
        int i11 = i10 + 3;
        if (str.length() < i11) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i12 = Integer.parseInt(str.substring(i10, i11));
            if (str.length() <= i11) {
                strSubstring = "";
            } else {
                if (str.charAt(i11) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i10 + 4);
            }
            return new p(xVar, i12, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f95146a == x.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb2.append(' ');
        sb2.append(this.f95147b);
        if (this.f95148c != null) {
            sb2.append(' ');
            sb2.append(this.f95148c);
        }
        return sb2.toString();
    }
}