package com.annimon.stream.function;

/* JADX INFO: compiled from: IndexedDoublePredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public interface v {

    /* JADX INFO: compiled from: IndexedDoublePredicate.java */
    public static class a {

        /* JADX INFO: renamed from: com.annimon.stream.function.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IndexedDoublePredicate.java */
        static class C0770a implements v {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f73117a;

            C0770a(l lVar) {
                this.f73117a = lVar;
            }

            @Override // com.annimon.stream.function.v
            public boolean a(int i10, double d10) {
                return this.f73117a.a(d10);
            }
        }

        private a() {
        }

        public static v a(l lVar) {
            lVar.getClass();
            return new C0770a(lVar);
        }
    }

    boolean a(int i10, double d10);
}