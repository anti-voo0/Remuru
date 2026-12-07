package com.squareup.okhttp;

import java.io.IOException;

/* JADX INFO: compiled from: Protocol.java */
/* JADX INFO: loaded from: classes7.dex */
public enum x {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String protocol;

    x(String str) {
        this.protocol = str;
    }

    public static x a(String str) throws IOException {
        x xVar = HTTP_1_0;
        if (str.equals(xVar.protocol)) {
            return xVar;
        }
        x xVar2 = HTTP_1_1;
        if (str.equals(xVar2.protocol)) {
            return xVar2;
        }
        x xVar3 = HTTP_2;
        if (str.equals(xVar3.protocol)) {
            return xVar3;
        }
        x xVar4 = SPDY_3;
        if (str.equals(xVar4.protocol)) {
            return xVar4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}