package com.annimon.stream.iterator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: PrimitiveExtIterator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: PrimitiveExtIterator.java */
    public static abstract class a extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected double f73185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f73186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected boolean f73187c;

        @Override // com.annimon.stream.iterator.g.a
        public double b() {
            if (!this.f73187c) {
                hasNext();
            }
            if (!this.f73186b) {
                throw new NoSuchElementException();
            }
            double d10 = this.f73185a;
            c();
            return d10;
        }

        protected abstract void c();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f73187c) {
                c();
                this.f73187c = true;
            }
            return this.f73186b;
        }
    }

    /* JADX INFO: compiled from: PrimitiveExtIterator.java */
    public static abstract class b extends g.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f73188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f73189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected boolean f73190c;

        @Override // com.annimon.stream.iterator.g.b
        public int b() {
            if (!this.f73190c) {
                hasNext();
            }
            if (!this.f73189b) {
                throw new NoSuchElementException();
            }
            int i10 = this.f73188a;
            c();
            return i10;
        }

        protected abstract void c();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f73190c) {
                c();
                this.f73190c = true;
            }
            return this.f73189b;
        }
    }

    /* JADX INFO: compiled from: PrimitiveExtIterator.java */
    public static abstract class c extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected long f73191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f73192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected boolean f73193c;

        @Override // com.annimon.stream.iterator.g.c
        public long b() {
            if (!this.f73193c) {
                hasNext();
            }
            if (!this.f73192b) {
                throw new NoSuchElementException();
            }
            long j10 = this.f73191a;
            c();
            return j10;
        }

        protected abstract void c();

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.f73193c) {
                c();
                this.f73193c = true;
            }
            return this.f73192b;
        }
    }

    private e() {
    }
}