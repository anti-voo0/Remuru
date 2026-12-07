package com.google.common.base;

import com.google.common.base.e;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
@k
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.e f81952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f81953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f81954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f81955d;

    /* JADX INFO: compiled from: Splitter.java */
    class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.e f81956a;

        /* JADX INFO: renamed from: com.google.common.base.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0853a extends g {
            C0853a(o0 splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // com.google.common.base.o0.g
            int e(int separatorPosition) {
                return separatorPosition + 1;
            }

            @Override // com.google.common.base.o0.g
            int f(int start) {
                return a.this.f81956a.o(this.f81970c, start);
            }
        }

        a(final com.google.common.base.e val$separatorMatcher) {
            this.f81956a = val$separatorMatcher;
        }

        @Override // com.google.common.base.o0.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(o0 splitter, final CharSequence toSplit) {
            return new C0853a(splitter, toSplit);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f81958a;

        /* JADX INFO: compiled from: Splitter.java */
        class a extends g {
            a(o0 splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // com.google.common.base.o0.g
            public int e(int separatorPosition) {
                return b.this.f81958a.length() + separatorPosition;
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
            
                r6 = r6 + 1;
             */
            @Override // com.google.common.base.o0.g
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public int f(int start) {
                int length = b.this.f81958a.length();
                int length2 = this.f81970c.length() - length;
                while (start <= length2) {
                    for (int i10 = 0; i10 < length; i10++) {
                        if (this.f81970c.charAt(i10 + start) != b.this.f81958a.charAt(i10)) {
                            break;
                        }
                    }
                    return start;
                }
                return -1;
            }
        }

        b(final String val$separator) {
            this.f81958a = val$separator;
        }

        @Override // com.google.common.base.o0.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(o0 splitter, CharSequence toSplit) {
            return new a(splitter, toSplit);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    class c implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.h f81960a;

        /* JADX INFO: compiled from: Splitter.java */
        class a extends g {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ com.google.common.base.g f81961h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ c f81962i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(final c this$0, o0 splitter, CharSequence toSplit, final com.google.common.base.g val$matcher) {
                super(splitter, toSplit);
                this.f81961h = val$matcher;
                this.f81962i = this$0;
            }

            @Override // com.google.common.base.o0.g
            public int e(int separatorPosition) {
                return this.f81961h.a();
            }

            @Override // com.google.common.base.o0.g
            public int f(int start) {
                if (this.f81961h.c(start)) {
                    return this.f81961h.f();
                }
                return -1;
            }
        }

        c(final com.google.common.base.h val$separatorPattern) {
            this.f81960a = val$separatorPattern;
        }

        @Override // com.google.common.base.o0.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(final o0 splitter, CharSequence toSplit) {
            return new a(this, splitter, toSplit, this.f81960a.d(toSplit));
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f81963a;

        /* JADX INFO: compiled from: Splitter.java */
        class a extends g {
            a(o0 splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // com.google.common.base.o0.g
            public int e(int separatorPosition) {
                return separatorPosition;
            }

            @Override // com.google.common.base.o0.g
            public int f(int start) {
                int i10 = start + d.this.f81963a;
                if (i10 < this.f81970c.length()) {
                    return i10;
                }
                return -1;
            }
        }

        d(final int val$length) {
            this.f81963a = val$length;
        }

        @Override // com.google.common.base.o0.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(final o0 splitter, CharSequence toSplit) {
            return new a(splitter, toSplit);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    class e implements Iterable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f81965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f81966b;

        e(final o0 this$0, final CharSequence val$sequence) {
            this.f81965a = val$sequence;
            this.f81966b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return o0.a(this.f81966b, this.f81965a);
        }

        public String toString() {
            a0 a0VarP = a0.p(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            a0VarP.h(sb2, iterator());
            sb2.append(']');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    public static final class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f81967c = "Chunk [%s] is not a valid entry";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o0 f81968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o0 f81969b;

        /* synthetic */ f(o0 o0Var, o0 o0Var2, a aVar) {
            this(o0Var, o0Var2);
        }

        public Map<String, String> a(CharSequence sequence) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : (e) this.f81968a.n(sequence)) {
                Iterator itA = o0.a(this.f81969b, str);
                j0.u(itA.hasNext(), "Chunk [%s] is not a valid entry", str);
                String str2 = (String) itA.next();
                j0.u(!linkedHashMap.containsKey(str2), "Duplicate key [%s] found.", str2);
                j0.u(itA.hasNext(), "Chunk [%s] is not a valid entry", str);
                linkedHashMap.put(str2, (String) itA.next());
                j0.u(!itA.hasNext(), "Chunk [%s] is not a valid entry", str);
            }
            return Collections.unmodifiableMap(linkedHashMap);
        }

        private f(o0 outerSplitter, o0 entrySplitter) {
            this.f81968a = outerSplitter;
            entrySplitter.getClass();
            this.f81969b = entrySplitter;
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class g extends com.google.common.base.b<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f81970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.e f81971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f81972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f81973f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f81974g;

        protected g(o0 splitter, CharSequence toSplit) {
            this.f81971d = splitter.f81952a;
            this.f81972e = splitter.f81953b;
            this.f81974g = splitter.f81955d;
            this.f81970c = toSplit;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.b
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iF;
            int i10 = this.f81973f;
            while (true) {
                int i11 = this.f81973f;
                if (i11 == -1) {
                    b();
                    return null;
                }
                iF = f(i11);
                if (iF == -1) {
                    iF = this.f81970c.length();
                    this.f81973f = -1;
                } else {
                    this.f81973f = e(iF);
                }
                int i12 = this.f81973f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f81973f = i13;
                    if (i13 > this.f81970c.length()) {
                        this.f81973f = -1;
                    }
                } else {
                    while (i10 < iF && this.f81971d.B(this.f81970c.charAt(i10))) {
                        i10++;
                    }
                    while (iF > i10 && this.f81971d.B(this.f81970c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.f81972e || i10 != iF) {
                        break;
                    }
                    i10 = this.f81973f;
                }
            }
            int i14 = this.f81974g;
            if (i14 == 1) {
                iF = this.f81970c.length();
                this.f81973f = -1;
                while (iF > i10 && this.f81971d.B(this.f81970c.charAt(iF - 1))) {
                    iF--;
                }
            } else {
                this.f81974g = i14 - 1;
            }
            return this.f81970c.subSequence(i10, iF).toString();
        }

        abstract int e(int separatorPosition);

        abstract int f(int start);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface h {
        Iterator<String> a(o0 splitter, CharSequence toSplit);
    }

    private o0(h strategy, boolean omitEmptyStrings, com.google.common.base.e trimmer, int limit) {
        this.f81954c = strategy;
        this.f81953b = omitEmptyStrings;
        this.f81952a = trimmer;
        this.f81955d = limit;
    }

    static Iterator a(o0 o0Var, CharSequence charSequence) {
        return o0Var.f81954c.a(o0Var, charSequence);
    }

    public static o0 e(final int length) {
        j0.e(length > 0, "The length may not be less than 1");
        return new o0(new d(length));
    }

    public static o0 h(char separator) {
        return i(new e.m(separator));
    }

    public static o0 i(final com.google.common.base.e separatorMatcher) {
        separatorMatcher.getClass();
        return new o0(new a(separatorMatcher));
    }

    public static o0 j(final String separator) {
        j0.e(separator.length() != 0, "The separator may not be the empty string.");
        return separator.length() == 1 ? h(separator.charAt(0)) : new o0(new b(separator));
    }

    @com.google.common.annotations.c
    public static o0 k(Pattern separatorPattern) {
        return m(new z(separatorPattern));
    }

    @com.google.common.annotations.c
    public static o0 l(String separatorPattern) {
        return m(i0.a(separatorPattern));
    }

    static o0 m(final com.google.common.base.h separatorPattern) {
        j0.u(!((z.a) separatorPattern.d("")).f82036a.matches(), "The pattern may not match the empty string: %s", separatorPattern);
        return new o0(new c(separatorPattern));
    }

    private Iterator<String> p(CharSequence sequence) {
        return this.f81954c.a(this, sequence);
    }

    public o0 f(int maxItems) {
        j0.k(maxItems > 0, "must be greater than zero: %s", maxItems);
        return new o0(this.f81954c, this.f81953b, this.f81952a, maxItems);
    }

    public o0 g() {
        return new o0(this.f81954c, true, this.f81952a, this.f81955d);
    }

    public Iterable<String> n(final CharSequence sequence) {
        sequence.getClass();
        return new e(this, sequence);
    }

    public List<String> o(CharSequence sequence) {
        sequence.getClass();
        Iterator<String> itA = this.f81954c.a(this, sequence);
        ArrayList arrayList = new ArrayList();
        while (itA.hasNext()) {
            arrayList.add(itA.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public o0 q() {
        return r(e.c0.f81852f);
    }

    public o0 r(com.google.common.base.e trimmer) {
        trimmer.getClass();
        return new o0(this.f81954c, this.f81953b, trimmer, this.f81955d);
    }

    public f s(char separator) {
        return t(h(separator));
    }

    public f t(o0 keyValueSplitter) {
        return new f(this, keyValueSplitter, null);
    }

    public f u(String separator) {
        return t(j(separator));
    }

    private o0(h strategy) {
        this(strategy, false, e.y.f81877c, Integer.MAX_VALUE);
    }
}