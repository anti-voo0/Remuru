package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedLongPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d0 {

    /* JADX INFO: compiled from: IndexedLongPredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedLongPredicate.java */
        static class C0746a implements d0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r0 f73039a;

            C0746a(r0 r0Var) {
                this.f73039a = r0Var;
            }

            @Override // com.annimon.stream.function.d0
            public boolean a(int i10, long j10) {
                return this.f73039a.a(j10);
            }
        }

        private a() {
        }

        public static d0 a(r0 r0Var) {
            r0Var.getClass();
            return new C0746a(r0Var);
        }
    }

    boolean a(int i10, long j10);
}