package com.google.common.hash;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* JADX INFO: compiled from: Funnels.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@com.google.common.annotations.a
public final class o {

    /* JADX INFO: compiled from: Funnels.java */
    private enum a implements n<byte[]> {
        INSTANCE;

        private static /* synthetic */ a[] a() {
            return new a[]{INSTANCE};
        }

        @Override // com.google.common.hash.n
        public void M0(byte[] from, i0 into) {
            into.h(from);
        }

        public void b(byte[] from, i0 into) {
            into.h(from);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private enum b implements n<Integer> {
        INSTANCE;

        private static /* synthetic */ b[] a() {
            return new b[]{INSTANCE};
        }

        @Override // com.google.common.hash.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void M0(Integer from, i0 into) {
            into.b(from.intValue());
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private enum c implements n<Long> {
        INSTANCE;

        private static /* synthetic */ c[] a() {
            return new c[]{INSTANCE};
        }

        @Override // com.google.common.hash.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void M0(Long from, i0 into) {
            into.c(from.longValue());
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private static class d<E> implements n<Iterable<? extends E>>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n<E> f84121a;

        d(n<E> elementFunnel) {
            elementFunnel.getClass();
            this.f84121a = elementFunnel;
        }

        @Override // com.google.common.hash.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void M0(Iterable<? extends E> from, i0 into) {
            Iterator<? extends E> it = from.iterator();
            while (it.hasNext()) {
                this.f84121a.M0(it.next(), into);
            }
        }

        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof d) {
                return this.f84121a.equals(((d) o10).f84121a);
            }
            return false;
        }

        public int hashCode() {
            return d.class.hashCode() ^ this.f84121a.hashCode();
        }

        public String toString() {
            return "Funnels.sequentialFunnel(" + this.f84121a + ")";
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private static class e extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0 f84122a;

        e(i0 sink) {
            sink.getClass();
            this.f84122a = sink;
        }

        public String toString() {
            return "Funnels.asOutputStream(" + this.f84122a + ")";
        }

        @Override // java.io.OutputStream
        public void write(int b10) {
            this.f84122a.g((byte) b10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes) {
            this.f84122a.h(bytes);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int off, int len) {
            this.f84122a.k(bytes, off, len);
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private static class f implements n<CharSequence>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Charset f84123a;

        /* JADX INFO: compiled from: Funnels.java */
        private static class a implements Serializable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f84124b = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f84125a;

            a(Charset charset) {
                this.f84125a = charset.name();
            }

            private Object a() {
                return new f(Charset.forName(this.f84125a));
            }
        }

        f(Charset charset) {
            charset.getClass();
            this.f84123a = charset;
        }

        private void b(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        @Override // com.google.common.hash.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void M0(CharSequence from, i0 into) {
            into.m(from, this.f84123a);
        }

        Object c() {
            return new a(this.f84123a);
        }

        public boolean equals(@tb.a Object o10) {
            if (o10 instanceof f) {
                return this.f84123a.equals(((f) o10).f84123a);
            }
            return false;
        }

        public int hashCode() {
            return f.class.hashCode() ^ this.f84123a.hashCode();
        }

        public String toString() {
            return "Funnels.stringFunnel(" + this.f84123a.name() + ")";
        }
    }

    /* JADX INFO: compiled from: Funnels.java */
    private enum g implements n<CharSequence> {
        INSTANCE;

        private static /* synthetic */ g[] a() {
            return new g[]{INSTANCE};
        }

        @Override // com.google.common.hash.n
        public void M0(CharSequence from, i0 into) {
            into.j(from);
        }

        public void b(CharSequence from, i0 into) {
            into.j(from);
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }
    }

    private o() {
    }

    public static OutputStream a(i0 sink) {
        return new e(sink);
    }

    public static n<byte[]> b() {
        return a.INSTANCE;
    }

    public static n<Integer> c() {
        return b.INSTANCE;
    }

    public static n<Long> d() {
        return c.INSTANCE;
    }

    public static <E> n<Iterable<? extends E>> e(n<E> elementFunnel) {
        return new d(elementFunnel);
    }

    public static n<CharSequence> f(Charset charset) {
        return new f(charset);
    }

    public static n<CharSequence> g() {
        return g.INSTANCE;
    }
}