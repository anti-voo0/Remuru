package com.google.common.base;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Joiner.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b
@k
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f81791a;

    /* JADX INFO: compiled from: Joiner.java */
    class a extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f81792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f81793c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final a0 this$0, a0 prototype, final String val$nullText) {
            super(prototype, null);
            this.f81792b = val$nullText;
            this.f81793c = this$0;
        }

        @Override // com.google.common.base.a0
        public a0 q() {
            throw new UnsupportedOperationException("already specified useForNull");
        }

        @Override // com.google.common.base.a0
        CharSequence r(@tb.a Object part) {
            return part == null ? this.f81792b : this.f81793c.r(part);
        }

        @Override // com.google.common.base.a0
        public a0 s(String nullText) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    /* JADX INFO: compiled from: Joiner.java */
    class b extends a0 {
        b(a0 prototype) {
            super(prototype, null);
        }

        @Override // com.google.common.base.a0
        public <A extends Appendable> A d(A appendable, Iterator<? extends Object> parts) throws IOException {
            j0.F(appendable, "appendable");
            j0.F(parts, "parts");
            while (true) {
                if (!parts.hasNext()) {
                    break;
                }
                Object next = parts.next();
                if (next != null) {
                    appendable.append(a0.this.r(next));
                    break;
                }
            }
            while (parts.hasNext()) {
                Object next2 = parts.next();
                if (next2 != null) {
                    appendable.append(a0.this.f81791a);
                    appendable.append(a0.this.r(next2));
                }
            }
            return appendable;
        }

        @Override // com.google.common.base.a0
        public a0 s(String nullText) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.a0
        public d u(String kvs) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    /* JADX INFO: compiled from: Joiner.java */
    class c extends AbstractList<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f81795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f81796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f81797c;

        c(final Object[] val$rest, final Object val$first, final Object val$second) {
            this.f81795a = val$rest;
            this.f81796b = val$first;
            this.f81797c = val$second;
        }

        @Override // java.util.AbstractList, java.util.List
        @tb.a
        public Object get(int index) {
            return index != 0 ? index != 1 ? this.f81795a[index - 2] : this.f81797c : this.f81796b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f81795a.length + 2;
        }
    }

    /* JADX INFO: compiled from: Joiner.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a0 f81798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f81799b;

        /* synthetic */ d(a0 a0Var, String str, a aVar) {
            this(a0Var, str);
        }

        @y5.a
        public <A extends Appendable> A a(A appendable, Iterable<? extends Map.Entry<?, ?>> entries) throws IOException {
            b(appendable, entries.iterator());
            return appendable;
        }

        @y5.a
        public <A extends Appendable> A b(A appendable, Iterator<? extends Map.Entry<?, ?>> parts) throws IOException {
            appendable.getClass();
            if (parts.hasNext()) {
                Map.Entry<?, ?> next = parts.next();
                appendable.append(this.f81798a.r(next.getKey()));
                appendable.append(this.f81799b);
                appendable.append(this.f81798a.r(next.getValue()));
                while (parts.hasNext()) {
                    appendable.append(this.f81798a.f81791a);
                    Map.Entry<?, ?> next2 = parts.next();
                    appendable.append(this.f81798a.r(next2.getKey()));
                    appendable.append(this.f81799b);
                    appendable.append(this.f81798a.r(next2.getValue()));
                }
            }
            return appendable;
        }

        @y5.a
        public <A extends Appendable> A c(A appendable, Map<?, ?> map) throws IOException {
            a(appendable, map.entrySet());
            return appendable;
        }

        @y5.a
        public StringBuilder d(StringBuilder builder, Iterable<? extends Map.Entry<?, ?>> entries) {
            e(builder, entries.iterator());
            return builder;
        }

        @y5.a
        public StringBuilder e(StringBuilder builder, Iterator<? extends Map.Entry<?, ?>> entries) {
            try {
                b(builder, entries);
                return builder;
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }

        @y5.a
        public StringBuilder f(StringBuilder builder, Map<?, ?> map) {
            d(builder, map.entrySet());
            return builder;
        }

        public String g(Iterable<? extends Map.Entry<?, ?>> entries) {
            return h(entries.iterator());
        }

        public String h(Iterator<? extends Map.Entry<?, ?>> entries) {
            StringBuilder sb2 = new StringBuilder();
            e(sb2, entries);
            return sb2.toString();
        }

        public String i(Map<?, ?> map) {
            return g(map.entrySet());
        }

        public d j(String nullText) {
            return new d(this.f81798a.s(nullText), this.f81799b);
        }

        private d(a0 joiner, String keyValueSeparator) {
            this.f81798a = joiner;
            keyValueSeparator.getClass();
            this.f81799b = keyValueSeparator;
        }
    }

    /* synthetic */ a0(a0 a0Var, a aVar) {
        this(a0Var);
    }

    private static Iterable<Object> j(@tb.a Object first, @tb.a Object second, Object[] rest) {
        rest.getClass();
        return new c(rest, first, second);
    }

    public static a0 o(char separator) {
        return new a0(String.valueOf(separator));
    }

    public static a0 p(String separator) {
        return new a0(separator);
    }

    @y5.a
    public <A extends Appendable> A b(A a10, Iterable<? extends Object> iterable) throws IOException {
        return (A) d(a10, iterable.iterator());
    }

    @y5.a
    public final <A extends Appendable> A c(A a10, @tb.a Object obj, @tb.a Object obj2, Object... objArr) throws IOException {
        return (A) b(a10, j(obj, obj2, objArr));
    }

    @y5.a
    public <A extends Appendable> A d(A appendable, Iterator<? extends Object> parts) throws IOException {
        appendable.getClass();
        if (parts.hasNext()) {
            appendable.append(r(parts.next()));
            while (parts.hasNext()) {
                appendable.append(this.f81791a);
                appendable.append(r(parts.next()));
            }
        }
        return appendable;
    }

    @y5.a
    public final <A extends Appendable> A e(A a10, Object[] objArr) throws IOException {
        return (A) b(a10, Arrays.asList(objArr));
    }

    @y5.a
    public final StringBuilder f(StringBuilder builder, Iterable<? extends Object> parts) {
        h(builder, parts.iterator());
        return builder;
    }

    @y5.a
    public final StringBuilder g(StringBuilder builder, @tb.a Object first, @tb.a Object second, Object... rest) {
        h(builder, ((AbstractList) j(first, second, rest)).iterator());
        return builder;
    }

    @y5.a
    public final StringBuilder h(StringBuilder builder, Iterator<? extends Object> parts) {
        try {
            d(builder, parts);
            return builder;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @y5.a
    public final StringBuilder i(StringBuilder builder, Object[] parts) {
        f(builder, Arrays.asList(parts));
        return builder;
    }

    public final String k(Iterable<? extends Object> parts) {
        return m(parts.iterator());
    }

    public final String l(@tb.a Object first, @tb.a Object second, Object... rest) {
        return m(((AbstractList) j(first, second, rest)).iterator());
    }

    public final String m(Iterator<? extends Object> parts) {
        StringBuilder sb2 = new StringBuilder();
        h(sb2, parts);
        return sb2.toString();
    }

    public final String n(Object[] parts) {
        return k(Arrays.asList(parts));
    }

    public a0 q() {
        return new b(this);
    }

    CharSequence r(@tb.a Object part) {
        Objects.requireNonNull(part);
        return part instanceof CharSequence ? (CharSequence) part : part.toString();
    }

    public a0 s(String nullText) {
        nullText.getClass();
        return new a(this, this, nullText);
    }

    public d t(char keyValueSeparator) {
        return u(String.valueOf(keyValueSeparator));
    }

    public d u(String keyValueSeparator) {
        return new d(this, keyValueSeparator, null);
    }

    private a0(String separator) {
        separator.getClass();
        this.f81791a = separator;
    }

    private a0(a0 prototype) {
        this.f81791a = prototype.f81791a;
    }
}