package androidx.core.text;

import android.text.TextUtils;
import java.nio.CharBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f43500a = new e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f43501b = new e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f43502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f43503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f43504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d0 f43505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f43506g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f43507h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f43508i = 2;

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f43509b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f43510a;

        private a(boolean z10) {
            this.f43510a = z10;
        }

        @Override // androidx.core.text.e0.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = e0.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i10++;
                        z10 = z10;
                    } else if (!this.f43510a) {
                        return 1;
                    }
                } else if (this.f43510a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f43510a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f43511a = new b();

        private b() {
        }

        @Override // androidx.core.text.e0.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = e0.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static abstract class d implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f43512a;

        d(c cVar) {
            this.f43512a = cVar;
        }

        private boolean d(CharSequence charSequence, int i10, int i11) {
            int iA = this.f43512a.a(charSequence, i10, i11);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return c();
            }
            return false;
        }

        @Override // androidx.core.text.d0
        public boolean a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f43512a == null ? c() : d(charSequence, i10, i11);
        }

        @Override // androidx.core.text.d0
        public boolean b(char[] cArr, int i10, int i11) {
            return a(CharBuffer.wrap(cArr), i10, i11);
        }

        protected abstract boolean c();
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f43513b;

        e(c cVar, boolean z10) {
            super(cVar);
            this.f43513b = z10;
        }

        @Override // androidx.core.text.e0.d
        protected boolean c() {
            return this.f43513b;
        }
    }

    /* JADX INFO: compiled from: TextDirectionHeuristicsCompat.java */
    private static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f43514b = new f(null);

        f() {
            super(null);
        }

        @Override // androidx.core.text.e0.d
        protected boolean c() {
            return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f43511a;
        f43502c = new e(bVar, false);
        f43503d = new e(bVar, true);
        f43504e = new e(a.f43509b, false);
        f43505f = f.f43514b;
    }

    private e0() {
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}