package com.loc;

import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes5.dex */
public class gg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<CharsetDecoder> f92548b = new ThreadLocal<CharsetDecoder>() { // from class: com.loc.gg.1
        private static CharsetDecoder a() {
            return Charset.forName("UTF-8").newDecoder();
        }

        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ CharsetDecoder initialValue() {
            return a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<Charset> f92547a = new ThreadLocal<Charset>() { // from class: com.loc.gg.2
        private static Charset a() {
            return Charset.forName("UTF-8");
        }

        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ Charset initialValue() {
            return a();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<CharBuffer> f92549c = new ThreadLocal<>();
}