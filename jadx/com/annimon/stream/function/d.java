package com.annimon.stream.function;

/* JADX INFO: compiled from: BooleanConsumer.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d {

    /* JADX INFO: compiled from: BooleanConsumer.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BooleanConsumer.java */
        static class C0745a implements d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f73037a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f73038b;

            C0745a(d dVar, d dVar2) {
                this.f73037a = dVar;
                this.f73038b = dVar2;
            }

            @Override // com.annimon.stream.function.d
            public void a(boolean z10) {
                this.f73037a.a(z10);
                this.f73038b.a(z10);
            }
        }

        private a() {
        }

        public static d a(d dVar, d dVar2) {
            return new C0745a(dVar, dVar2);
        }
    }

    void a(boolean z10);
}