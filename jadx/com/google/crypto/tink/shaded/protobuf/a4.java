package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: StructuralMessageInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class a4 implements m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h3 f86755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f86756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f86757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z0[] f86758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o2 f86759e;

    a4(h3 syntax, boolean messageSetWireFormat, int[] checkInitialized, z0[] fields, Object defaultInstance) {
        this.f86755a = syntax;
        this.f86756b = messageSetWireFormat;
        this.f86757c = checkInitialized;
        this.f86758d = fields;
        r1.e(defaultInstance, "defaultInstance");
        this.f86759e = (o2) defaultInstance;
    }

    public static a e() {
        return new a();
    }

    public static a f(int numFields) {
        return new a(numFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public boolean a() {
        return this.f86756b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public o2 b() {
        return this.f86759e;
    }

    public int[] c() {
        return this.f86757c;
    }

    public z0[] d() {
        return this.f86758d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.m2
    public h3 i() {
        return this.f86755a;
    }

    /* JADX INFO: compiled from: StructuralMessageInfo.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<z0> f86760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h3 f86761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f86762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f86763d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f86764e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f86765f;

        public a() {
            this.f86764e = null;
            this.f86760a = new ArrayList();
        }

        public a4 a() {
            if (this.f86762c) {
                throw new IllegalStateException("Builder can only build once");
            }
            if (this.f86761b == null) {
                throw new IllegalStateException("Must specify a proto syntax");
            }
            this.f86762c = true;
            Collections.sort(this.f86760a);
            return new a4(this.f86761b, this.f86763d, this.f86764e, (z0[]) this.f86760a.toArray(new z0[0]), this.f86765f);
        }

        public void b(int[] checkInitialized) {
            this.f86764e = checkInitialized;
        }

        public void c(Object defaultInstance) {
            this.f86765f = defaultInstance;
        }

        public void d(z0 field) {
            if (this.f86762c) {
                throw new IllegalStateException("Builder can only build once");
            }
            this.f86760a.add(field);
        }

        public void e(boolean messageSetWireFormat) {
            this.f86763d = messageSetWireFormat;
        }

        public void f(h3 syntax) {
            r1.e(syntax, "syntax");
            this.f86761b = syntax;
        }

        public a(int numFields) {
            this.f86764e = null;
            this.f86760a = new ArrayList(numFields);
        }
    }
}