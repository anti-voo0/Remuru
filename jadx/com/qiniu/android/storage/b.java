package com.qiniu.android.storage;

import com.qiniu.android.storage.a;
import com.qiniu.android.storage.j;
import com.qiniu.android.utils.l;

/* JADX INFO: compiled from: ConcurrentResumeUpload.java */
/* JADX INFO: loaded from: classes5.dex */
class b extends j {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.qiniu.android.utils.l f94047u;

    /* JADX INFO: compiled from: ConcurrentResumeUpload.java */
    class a implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j.h f94048a;

        a(j.h hVar) {
            this.f94048a = hVar;
        }

        @Override // com.qiniu.android.utils.l.b
        public void b() {
            this.f94048a.b();
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.storage.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConcurrentResumeUpload.java */
    class C1019b extends l.a {

        /* JADX INFO: renamed from: com.qiniu.android.storage.b$b$a */
        /* JADX INFO: compiled from: ConcurrentResumeUpload.java */
        class a implements j.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l.a f94051a;

            a(l.a aVar) {
                this.f94051a = aVar;
            }

            @Override // com.qiniu.android.storage.j.h
            public void b() {
                this.f94051a.b();
            }
        }

        C1019b() {
        }

        @Override // com.qiniu.android.utils.l.a
        public void a(l.a aVar) {
            b.this.z(new a(aVar));
        }
    }

    protected b(b0 b0Var, String str, t tVar, a0 a0Var, c cVar, n nVar, String str2, a.b bVar) {
        super(b0Var, str, tVar, a0Var, cVar, nVar, str2, bVar);
    }

    @Override // com.qiniu.android.storage.j
    protected void F(j.h hVar) {
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a));
        this.f94047u = new com.qiniu.android.utils.l(new a(hVar));
        for (int i10 = 0; i10 < this.f94027g.f94068l; i10++) {
            this.f94047u.a(new C1019b());
        }
        this.f94047u.start();
    }

    @Override // com.qiniu.android.storage.j, com.qiniu.android.storage.a
    protected int l() {
        return super.l();
    }
}