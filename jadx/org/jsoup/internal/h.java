package org.jsoup.internal;

import java.io.IOException;
import org.jsoup.SerializationException;

/* JADX INFO: compiled from: QuietAppendable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: compiled from: QuietAppendable.java */
    static final class b extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f116833a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: QuietAppendable.java */
        @FunctionalInterface
        interface a {
            void a() throws IOException;
        }

        private b(Appendable appendable) {
            this.f116833a = appendable;
        }

        private b j(a aVar) {
            try {
                aVar.a();
                return this;
            } catch (IOException e10) {
                throw new SerializationException(e10);
            }
        }

        @Override // org.jsoup.internal.h
        public /* bridge */ /* synthetic */ h a(char c10) {
            h(c10);
            return this;
        }

        @Override // org.jsoup.internal.h
        public /* bridge */ /* synthetic */ h b(CharSequence charSequence) {
            i(charSequence);
            return this;
        }

        @Override // org.jsoup.internal.h
        public h c(final char[] cArr, final int i10, final int i11) {
            j(new a() { // from class: org.jsoup.internal.j
                @Override // org.jsoup.internal.h.b.a
                public final void a() throws IOException {
                    this.f116837a.f116833a.append(new String(cArr, i10, i11));
                }
            });
            return this;
        }

        public b h(final char c10) {
            j(new a() { // from class: org.jsoup.internal.i
                @Override // org.jsoup.internal.h.b.a
                public final void a() throws IOException {
                    this.f116835a.f116833a.append(c10);
                }
            });
            return this;
        }

        public b i(final CharSequence charSequence) {
            j(new a() { // from class: org.jsoup.internal.k
                @Override // org.jsoup.internal.h.b.a
                public final void a() throws IOException {
                    this.f116841a.f116833a.append(charSequence);
                }
            });
            return this;
        }
    }

    /* JADX INFO: compiled from: QuietAppendable.java */
    static final class c extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StringBuilder f116834a;

        private c(StringBuilder sb2) {
            this.f116834a = sb2;
        }

        @Override // org.jsoup.internal.h
        public h a(char c10) {
            this.f116834a.append(c10);
            return this;
        }

        @Override // org.jsoup.internal.h
        public h b(CharSequence charSequence) {
            this.f116834a.append(charSequence);
            return this;
        }

        @Override // org.jsoup.internal.h
        public h c(char[] cArr, int i10, int i11) {
            this.f116834a.append(cArr, i10, i11);
            return this;
        }

        public c e(char c10) {
            this.f116834a.append(c10);
            return this;
        }

        public c f(CharSequence charSequence) {
            this.f116834a.append(charSequence);
            return this;
        }

        public String toString() {
            return this.f116834a.toString();
        }
    }

    public static h d(Appendable appendable) {
        return appendable instanceof StringBuilder ? new c((StringBuilder) appendable) : new b(appendable);
    }

    public abstract h a(char c10);

    public abstract h b(CharSequence charSequence);

    public abstract h c(char[] cArr, int i10, int i11);
}