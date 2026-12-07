package androidx.core.content;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: SharedPreferencesCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class i0 {

    /* JADX INFO: compiled from: SharedPreferencesCompat.java */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static a f42698b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0337a f42699a = new C0337a();

        /* JADX INFO: renamed from: androidx.core.content.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedPreferencesCompat.java */
        private static class C0337a {
            C0337a() {
            }

            public void a(SharedPreferences.Editor editor) {
                try {
                    editor.apply();
                } catch (AbstractMethodError unused) {
                    editor.commit();
                }
            }
        }

        private a() {
        }

        @Deprecated
        public static a b() {
            if (f42698b == null) {
                f42698b = new a();
            }
            return f42698b;
        }

        @Deprecated
        public void a(SharedPreferences.Editor editor) {
            this.f42699a.a(editor);
        }
    }

    private i0() {
    }
}