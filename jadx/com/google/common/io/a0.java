package com.google.common.io;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: LineReader.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Readable f84193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private final Reader f84194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharBuffer f84195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char[] f84196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Queue<String> f84197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y f84198f;

    /* JADX INFO: compiled from: LineReader.java */
    class a extends y {
        a() {
        }

        @Override // com.google.common.io.y
        protected void d(String line, String end) {
            a0.this.f84197e.add(line);
        }
    }

    public a0(Readable readable) {
        CharBuffer charBufferAllocate = CharBuffer.allocate(2048);
        this.f84195c = charBufferAllocate;
        this.f84196d = charBufferAllocate.array();
        this.f84197e = new ArrayDeque();
        this.f84198f = new a();
        readable.getClass();
        this.f84193a = readable;
        this.f84194b = readable instanceof Reader ? (Reader) readable : null;
    }

    @tb.a
    @y5.a
    public String b() throws IOException {
        int i10;
        while (true) {
            if (this.f84197e.peek() != null) {
                break;
            }
            this.f84195c.clear();
            Reader reader = this.f84194b;
            if (reader != null) {
                char[] cArr = this.f84196d;
                i10 = reader.read(cArr, 0, cArr.length);
            } else {
                i10 = this.f84193a.read(this.f84195c);
            }
            if (i10 == -1) {
                this.f84198f.b();
                break;
            }
            this.f84198f.a(this.f84196d, 0, i10);
        }
        return this.f84197e.poll();
    }
}