package org.apache.commons.io;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: Charsets.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f116020a = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f116021b = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f116022c = Charset.forName("UTF-16");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f116023d = Charset.forName("UTF-16BE");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f116024e = Charset.forName("UTF-16LE");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f116025f = Charset.forName("UTF-8");

    public static Charset a(String str) {
        return str == null ? Charset.defaultCharset() : Charset.forName(str);
    }

    public static Charset b(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}