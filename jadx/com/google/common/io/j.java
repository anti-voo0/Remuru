package com.google.common.io;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;

/* JADX INFO: compiled from: CharSink.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public abstract class j {
    protected j() {
    }

    public Writer a() throws IOException {
        Writer writerB = b();
        return writerB instanceof BufferedWriter ? (BufferedWriter) writerB : new BufferedWriter(writerB);
    }

    public abstract Writer b() throws IOException;

    public void c(CharSequence charSequence) throws IOException {
        charSequence.getClass();
        o oVarB = o.b();
        try {
            Writer writerB = b();
            oVarB.c(writerB);
            writerB.append(charSequence);
            writerB.flush();
        } finally {
        }
    }

    @y5.a
    public long d(Readable readable) throws IOException {
        readable.getClass();
        o oVarB = o.b();
        try {
            Writer writerB = b();
            oVarB.c(writerB);
            long jB = l.b(readable, writerB);
            writerB.flush();
            return jB;
        } finally {
        }
    }

    public void e(Iterable<? extends CharSequence> lines) throws IOException {
        f(lines, System.getProperty("line.separator"));
    }

    public void f(Iterable<? extends CharSequence> lines, String lineSeparator) throws IOException {
        lines.getClass();
        lineSeparator.getClass();
        o oVarB = o.b();
        try {
            Writer writerA = a();
            oVarB.c(writerA);
            Iterator<? extends CharSequence> it = lines.iterator();
            while (it.hasNext()) {
                writerA.append(it.next()).append((CharSequence) lineSeparator);
            }
            writerA.flush();
        } finally {
        }
    }
}