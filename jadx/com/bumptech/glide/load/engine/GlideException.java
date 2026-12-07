package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class GlideException extends Exception {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f75085g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final StackTraceElement[] f75086h = new StackTraceElement[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Throwable> f75087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bumptech.glide.load.f f75088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.a f75089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Class<?> f75090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f75091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private Exception f75092f;

    public GlideException(String str) {
        this(str, (List<Throwable>) Collections.EMPTY_LIST);
    }

    private void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof GlideException)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((GlideException) th).f75087a.iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    private static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static void c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            appendable.append("Cause (").append(String.valueOf(i11)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i10);
            if (th instanceof GlideException) {
                ((GlideException) th).i(appendable);
            } else {
                d(th, appendable);
            }
            i10 = i11;
        }
    }

    private static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private void i(Appendable appendable) {
        d(this, appendable);
        b(this.f75087a, new a(appendable));
    }

    public List<Throwable> e() {
        return this.f75087a;
    }

    @q0
    public Exception f() {
        return this.f75092f;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    public List<Throwable> g() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder(71);
        sb2.append(this.f75091e);
        String str3 = "";
        if (this.f75090d != null) {
            str = ", " + this.f75090d;
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f75089c != null) {
            str2 = ", " + this.f75089c;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        if (this.f75088b != null) {
            str3 = ", " + this.f75088b;
        }
        sb2.append(str3);
        ArrayList arrayList = (ArrayList) g();
        if (arrayList.isEmpty()) {
            return sb2.toString();
        }
        if (arrayList.size() == 1) {
            sb2.append("\nThere was 1 cause:");
        } else {
            sb2.append("\nThere were ");
            sb2.append(arrayList.size());
            sb2.append(" causes:");
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Throwable th = (Throwable) obj;
            sb2.append('\n');
            sb2.append(th.getClass().getName());
            sb2.append('(');
            sb2.append(th.getMessage());
            sb2.append(')');
        }
        sb2.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb2.toString();
    }

    public void h(String str) {
        ArrayList arrayList = (ArrayList) g();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            i10 = i11;
        }
    }

    void j(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.a aVar) {
        k(fVar, aVar, null);
    }

    void k(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.a aVar, Class<?> cls) {
        this.f75088b = fVar;
        this.f75089c = aVar;
        this.f75090d = cls;
    }

    public void l(@q0 Exception exc) {
        this.f75092f = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        i(System.err);
    }

    public GlideException(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    public GlideException(String str, List<Throwable> list) {
        this.f75091e = str;
        setStackTrace(f75086h);
        this.f75087a = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        i(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        i(printWriter);
    }

    private static final class a implements Appendable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f75093c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f75094d = "  ";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f75095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f75096b = true;

        a(Appendable appendable) {
            this.f75095a = appendable;
        }

        @o0
        private CharSequence a(@q0 CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c10) throws IOException {
            if (this.f75096b) {
                this.f75096b = false;
                this.f75095a.append("  ");
            }
            this.f75096b = c10 == '\n';
            this.f75095a.append(c10);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@q0 CharSequence charSequence) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@q0 CharSequence charSequence, int i10, int i11) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z10 = false;
            if (this.f75096b) {
                this.f75096b = false;
                this.f75095a.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i11 - 1) == '\n') {
                z10 = true;
            }
            this.f75096b = z10;
            this.f75095a.append(charSequence, i10, i11);
            return this;
        }
    }
}