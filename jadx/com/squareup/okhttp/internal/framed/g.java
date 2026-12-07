package com.squareup.okhttp.internal.framed;

/* JADX INFO: compiled from: HeadersMode.java */
/* JADX INFO: loaded from: classes7.dex */
public enum g {
    SPDY_SYN_STREAM,
    SPDY_REPLY,
    SPDY_HEADERS,
    HTTP_20_HEADERS;

    public boolean a() {
        return this == SPDY_HEADERS;
    }

    public boolean b() {
        return this == SPDY_REPLY;
    }

    public boolean c() {
        return this == SPDY_REPLY || this == SPDY_HEADERS;
    }

    public boolean d() {
        return this == SPDY_SYN_STREAM;
    }
}