package com.bumptech.glide.load.model;

import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f75552b = 250;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.util.h<b<A>, B> f75553a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends com.bumptech.glide.util.h<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.util.h
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void n(@o0 b<A> bVar, @q0 B b10) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    @m1
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f75555d = com.bumptech.glide.util.m.f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f75556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f75557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f75558c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> bVar;
            Queue<b<?>> queue = f75555d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a10, i10, i11);
            return bVar;
        }

        private void b(A a10, int i10, int i11) {
            this.f75558c = a10;
            this.f75557b = i10;
            this.f75556a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f75555d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f75557b == bVar.f75557b && this.f75556a == bVar.f75556a && this.f75558c.equals(bVar.f75558c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f75558c.hashCode() + (((this.f75556a * 31) + this.f75557b) * 31);
        }
    }

    public m() {
        this(250L);
    }

    public void a() {
        this.f75553a.c();
    }

    @q0
    public B b(A a10, int i10, int i11) {
        b<A> bVarA = b.a(a10, i10, i11);
        B bK = this.f75553a.k(bVarA);
        bVarA.c();
        return bK;
    }

    public void c(A a10, int i10, int i11, B b10) {
        this.f75553a.o(b.a(a10, i10, i11), b10);
    }

    public m(long j10) {
        this.f75553a = new a(j10);
    }
}