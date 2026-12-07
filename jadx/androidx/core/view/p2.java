package androidx.core.view;

import android.view.ViewStructure;

/* JADX INFO: compiled from: ViewStructureCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f44183a;

    /* JADX INFO: compiled from: ViewStructureCompat.java */
    @androidx.annotation.x0(23)
    private static class a {
        private a() {
        }

        static void a(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        static void b(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        static void c(ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
            viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
        }

        static void d(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }
    }

    private p2(ViewStructure viewStructure) {
        this.f44183a = viewStructure;
    }

    @androidx.annotation.x0(23)
    public static p2 f(ViewStructure viewStructure) {
        return new p2(viewStructure);
    }

    public void a(String str) {
        ((ViewStructure) this.f44183a).setClassName(str);
    }

    public void b(CharSequence charSequence) {
        ((ViewStructure) this.f44183a).setContentDescription(charSequence);
    }

    public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
        ((ViewStructure) this.f44183a).setDimens(i10, i11, i12, i13, i14, i15);
    }

    public void d(CharSequence charSequence) {
        ((ViewStructure) this.f44183a).setText(charSequence);
    }

    @androidx.annotation.x0(23)
    public ViewStructure e() {
        return (ViewStructure) this.f44183a;
    }
}