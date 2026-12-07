package com.annimon.stream.function;

/* JADX INFO: compiled from: DoubleConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface j {

    /* JADX INFO: compiled from: DoubleConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DoubleConsumer.java */
        static class C0753a implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f73059a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f73060b;

            C0753a(j jVar, j jVar2) {
                this.f73059a = jVar;
                this.f73060b = jVar2;
            }

            @Override // com.annimon.stream.function.j
            public void c(double d10) {
                this.f73059a.c(d10);
                this.f73060b.c(d10);
            }
        }

        /* JADX INFO: compiled from: DoubleConsumer.java */
        static class b implements j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c1 f73061a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f73062b;

            b(c1 c1Var, j jVar) {
                this.f73061a = c1Var;
                this.f73062b = jVar;
            }

            @Override // com.annimon.stream.function.j
            public void c(double d10) {
                try {
                    this.f73061a.c(d10);
                } catch (Throwable unused) {
                    j jVar = this.f73062b;
                    if (jVar != null) {
                        jVar.c(d10);
                    }
                }
            }
        }

        private a() {
        }

        public static j a(j jVar, j jVar2) {
            return new C0753a(jVar, jVar2);
        }

        public static j b(c1<Throwable> c1Var) {
            return new b(c1Var, null);
        }

        public static j c(c1<Throwable> c1Var, j jVar) {
            return new b(c1Var, jVar);
        }
    }

    void c(double d10);
}