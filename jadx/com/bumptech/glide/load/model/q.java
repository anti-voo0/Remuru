package com.bumptech.glide.load.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: classes3.dex */
class q<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n<Model, Data>> f75566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a<List<Throwable>> f75567b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f75568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s.a<List<Throwable>> f75569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f75570c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.h f75571d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.a<? super Data> f75572e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private List<Throwable> f75573f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f75574g;

        a(@o0 List<com.bumptech.glide.load.data.d<Data>> list, @o0 s.a<List<Throwable>> aVar) {
            this.f75569b = aVar;
            com.bumptech.glide.util.k.c(list);
            this.f75568a = list;
            this.f75570c = 0;
        }

        private void g() {
            if (this.f75574g) {
                return;
            }
            if (this.f75570c < this.f75568a.size() - 1) {
                this.f75570c++;
                d(this.f75571d, this.f75572e);
            } else {
                com.bumptech.glide.util.k.d(this.f75573f);
                this.f75572e.f(new GlideException("Fetch failed", new ArrayList(this.f75573f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public Class<Data> a() {
            return this.f75568a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f75573f;
            if (list != null) {
                this.f75569b.b(list);
            }
            this.f75573f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f75568a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public com.bumptech.glide.load.a c() {
            return this.f75568a.get(0).c();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f75574g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f75568a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super Data> aVar) {
            this.f75571d = hVar;
            this.f75572e = aVar;
            this.f75573f = (List) this.f75569b.a();
            this.f75568a.get(this.f75570c).d(hVar, this);
            if (this.f75574g) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(@q0 Data data) {
            if (data != null) {
                this.f75572e.e(data);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void f(@o0 Exception exc) {
            List<Throwable> list = this.f75573f;
            com.bumptech.glide.util.k.e(list, "Argument must not be null");
            list.add(exc);
            g();
        }
    }

    q(@o0 List<n<Model, Data>> list, @o0 s.a<List<Throwable>> aVar) {
        this.f75566a = list;
        this.f75567b = aVar;
    }

    @Override // com.bumptech.glide.load.model.n
    public n.a<Data> a(@o0 Model model, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        n.a aVarA;
        int size = this.f75566a.size();
        ArrayList arrayList = new ArrayList(size);
        com.bumptech.glide.load.f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n<Model, Data> nVar = this.f75566a.get(i12);
            if (nVar.b(model) && (aVarA = nVar.a(model, i10, i11, iVar)) != null) {
                fVar = aVarA.f75559a;
                arrayList.add(aVarA.f75561c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a<>(fVar, new a(arrayList, this.f75567b));
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@o0 Model model) {
        Iterator<n<Model, Data>> it = this.f75566a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f75566a.toArray()) + '}';
    }
}