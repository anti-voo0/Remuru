package org.apache.commons.io.output;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.input.x;

/* JADX INFO: compiled from: XmlStreamWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class s extends Writer implements AutoCloseable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116326f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final Pattern f116327g = x.f116233q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f116328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f116329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringWriter f116330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Writer f116331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f116332e;

    public s(OutputStream outputStream) {
        this(outputStream, (String) null);
    }

    private void a(char[] cArr, int i10, int i11) throws IOException {
        StringBuffer buffer = this.f116330c.getBuffer();
        int length = buffer.length() + i11 > 4096 ? 4096 - buffer.length() : i11;
        this.f116330c.write(cArr, i10, length);
        if (buffer.length() >= 5) {
            if (buffer.substring(0, 5).equals("<?xml")) {
                int iIndexOf = buffer.indexOf("?>");
                if (iIndexOf > 0) {
                    Matcher matcher = f116327g.matcher(buffer.substring(0, iIndexOf));
                    if (matcher.find()) {
                        String upperCase = matcher.group(1).toUpperCase();
                        this.f116332e = upperCase;
                        this.f116332e = androidx.core.content.g.a(upperCase, 1, 1);
                    } else {
                        this.f116332e = this.f116329b;
                    }
                } else if (buffer.length() >= 4096) {
                    this.f116332e = this.f116329b;
                }
            } else {
                this.f116332e = this.f116329b;
            }
            if (this.f116332e != null) {
                this.f116330c = null;
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f116328a, this.f116332e);
                this.f116331d = outputStreamWriter;
                outputStreamWriter.write(buffer.toString());
                if (i11 > length) {
                    this.f116331d.write(cArr, i10 + length, i11 - length);
                }
            }
        }
    }

    public String b() {
        return this.f116329b;
    }

    public String c() {
        return this.f116332e;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f116331d == null) {
            this.f116332e = this.f116329b;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f116328a, this.f116332e);
            this.f116331d = outputStreamWriter;
            outputStreamWriter.write(this.f116330c.toString());
        }
        this.f116331d.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        Writer writer = this.f116331d;
        if (writer != null) {
            writer.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        if (this.f116330c != null) {
            a(cArr, i10, i11);
        } else {
            this.f116331d.write(cArr, i10, i11);
        }
    }

    public s(OutputStream outputStream, String str) {
        this.f116330c = new StringWriter(4096);
        this.f116328a = outputStream;
        this.f116329b = str == null ? "UTF-8" : str;
    }

    public s(File file) throws FileNotFoundException {
        this(file, (String) null);
    }

    public s(File file, String str) throws FileNotFoundException {
        this(new FileOutputStream(file), str);
    }
}