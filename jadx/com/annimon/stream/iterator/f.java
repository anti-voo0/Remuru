package com.annimon.stream.iterator;

import com.annimon.stream.iterator.g;

/* JADX INFO: compiled from: PrimitiveIndexedIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private f() {
    }

    /* JADX INFO: compiled from: PrimitiveIndexedIterator.java */
    public static class a extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g.a f73194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f73195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f73196c;

        public a(int i10, int i11, g.a aVar) {
            this.f73194a = aVar;
            this.f73195b = i11;
            this.f73196c = i10;
        }

        @Override // com.annimon.stream.iterator.g.a
        public double b() {
            double dDoubleValue = this.f73194a.next().doubleValue();
            this.f73196c += this.f73195b;
            return dDoubleValue;
        }

        public int c() {
            return this.f73196c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f73194a.hasNext();
        }

        public a(g.a aVar) {
            this(0, 1, aVar);
        }
    }

    /* JADX INFO: compiled from: PrimitiveIndexedIterator.java */
    public static class b extends g.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g.b f73197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f73198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f73199c;

        public b(int i10, int i11, g.b bVar) {
            this.f73197a = bVar;
            this.f73198b = i11;
            this.f73199c = i10;
        }

        @Override // com.annimon.stream.iterator.g.b
        public int b() {
            int iIntValue = this.f73197a.next().intValue();
            this.f73199c += this.f73198b;
            return iIntValue;
        }

        public int c() {
            return this.f73199c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f73197a.hasNext();
        }

        public b(g.b bVar) {
            this(0, 1, bVar);
        }
    }

    /* JADX INFO: compiled from: PrimitiveIndexedIterator.java */
    public static class c extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g.c f73200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f73201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f73202c;

        public c(int i10, int i11, g.c cVar) {
            this.f73200a = cVar;
            this.f73201b = i11;
            this.f73202c = i10;
        }

        @Override // com.annimon.stream.iterator.g.c
        public long b() {
            long jLongValue = this.f73200a.next().longValue();
            this.f73202c += this.f73201b;
            return jLongValue;
        }

        public int c() {
            return this.f73202c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f73200a.hasNext();
        }

        public c(g.c cVar) {
            this(0, 1, cVar);
        }
    }
}