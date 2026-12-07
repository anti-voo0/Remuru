package dagger.internal;

/* JADX INFO: compiled from: MembersInjectors.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r {

    /* JADX INFO: compiled from: MembersInjectors.java */
    private enum a implements dagger.g<Object> {
        INSTANCE;

        private static /* synthetic */ a[] b() {
            return new a[]{INSTANCE};
        }

        @Override // dagger.g
        public void a(Object instance) {
            s.c(instance, "Cannot inject members into a null reference");
        }
    }

    private r() {
    }

    public static <T> dagger.g<T> a() {
        return a.INSTANCE;
    }
}