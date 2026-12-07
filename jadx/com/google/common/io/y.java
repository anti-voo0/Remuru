package com.google.common.io;

import java.io.IOException;

/* JADX INFO: compiled from: LineBuffer.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f84280a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84281b;

    y() {
    }

    @y5.a
    private boolean c(boolean sawNewline) throws IOException {
        d(this.f84280a.toString(), this.f84281b ? sawNewline ? "\r\n" : "\r" : sawNewline ? "\n" : "");
        this.f84280a = new StringBuilder();
        this.f84281b = false;
        return sawNewline;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void a(char[] cbuf, int off, int len) throws IOException {
        int i10;
        if (!this.f84281b || len <= 0) {
            i10 = off;
        } else {
            boolean z10 = cbuf[off] == '\n';
            c(z10);
            if (z10) {
                i10 = off + 1;
            }
        }
        int i11 = off + len;
        int i12 = i10;
        while (i10 < i11) {
            char c10 = cbuf[i10];
            if (c10 == '\n') {
                this.f84280a.append(cbuf, i12, i10 - i12);
                c(true);
            } else if (c10 != '\r') {
                i10++;
            } else {
                this.f84280a.append(cbuf, i12, i10 - i12);
                this.f84281b = true;
                int i13 = i10 + 1;
                if (i13 < i11) {
                    boolean z11 = cbuf[i13] == '\n';
                    c(z11);
                    if (z11) {
                        i10 = i13;
                    }
                }
            }
            i12 = i10 + 1;
            i10++;
        }
        this.f84280a.append(cbuf, i12, i11 - i12);
    }

    protected void b() throws IOException {
        if (this.f84281b || this.f84280a.length() > 0) {
            c(false);
        }
    }

    protected abstract void d(String line, String end) throws IOException;
}