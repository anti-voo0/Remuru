package androidx.compose.ui.platform.coreshims;

import android.os.Bundle;
import android.view.ViewStructure;
import androidx.annotation.c1;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ViewStructureCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35218a;

    /* JADX INFO: compiled from: ViewStructureCompat.java */
    @x0(23)
    private static class a {
        private a() {
        }

        static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        static void b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        static void c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        static void d(ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
            viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
        }

        static void e(ViewStructure viewStructure, int i10, String str, String str2, String str3) {
            viewStructure.setId(i10, str, str2, str3);
        }

        static void f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        static void g(ViewStructure viewStructure, float f10, int i10, int i11, int i12) {
            viewStructure.setTextStyle(f10, i10, i11, i12);
        }
    }

    private e(ViewStructure viewStructure) {
        this.f35218a = viewStructure;
    }

    @x0(23)
    public static e i(ViewStructure viewStructure) {
        return new e(viewStructure);
    }

    public Bundle a() {
        return ((ViewStructure) this.f35218a).getExtras();
    }

    public void b(String str) {
        ((ViewStructure) this.f35218a).setClassName(str);
    }

    public void c(CharSequence charSequence) {
        ((ViewStructure) this.f35218a).setContentDescription(charSequence);
    }

    public void d(int i10, int i11, int i12, int i13, int i14, int i15) {
        ((ViewStructure) this.f35218a).setDimens(i10, i11, i12, i13, i14, i15);
    }

    public void e(int i10, String str, String str2, String str3) {
        ((ViewStructure) this.f35218a).setId(i10, str, str2, str3);
    }

    public void f(CharSequence charSequence) {
        ((ViewStructure) this.f35218a).setText(charSequence);
    }

    public void g(float f10, int i10, int i11, int i12) {
        ((ViewStructure) this.f35218a).setTextStyle(f10, i10, i11, i12);
    }

    @x0(23)
    public ViewStructure h() {
        return (ViewStructure) this.f35218a;
    }
}