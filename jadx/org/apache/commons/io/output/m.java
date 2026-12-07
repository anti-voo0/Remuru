package org.apache.commons.io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: ProxyWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class m extends FilterWriter implements AutoCloseable {
    public m(Writer writer) {
        super(writer);
    }

    protected void a(int i10) throws IOException {
    }

    protected void b(int i10) throws IOException {
    }

    protected void c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterWriter) this).out.close();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        try {
            ((FilterWriter) this).out.flush();
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i10) throws IOException {
        try {
            ((FilterWriter) this).out.write(i10);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        try {
            ((FilterWriter) this).out.write(cArr);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c10) throws IOException {
        try {
            ((FilterWriter) this).out.append(c10);
            return this;
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i10, int i11) throws IOException {
        try {
            ((FilterWriter) this).out.write(cArr, i10, i11);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i10, int i11) throws IOException {
        try {
            ((FilterWriter) this).out.append(charSequence, i10, i11);
            return this;
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        try {
            ((FilterWriter) this).out.write(str);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        if (charSequence != null) {
            try {
                charSequence.length();
            } catch (IOException e10) {
                c(e10);
                throw null;
            }
        }
        ((FilterWriter) this).out.append(charSequence);
        return this;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i10, int i11) throws IOException {
        try {
            ((FilterWriter) this).out.write(str, i10, i11);
        } catch (IOException e10) {
            c(e10);
            throw null;
        }
    }
}