package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;

/* JADX INFO: compiled from: ThemedSpinnerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public interface s1 extends SpinnerAdapter {

    /* JADX INFO: compiled from: ThemedSpinnerAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f3024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LayoutInflater f3025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LayoutInflater f3026c;

        public a(@androidx.annotation.o0 Context context) {
            this.f3024a = context;
            this.f3025b = LayoutInflater.from(context);
        }

        @androidx.annotation.o0
        public LayoutInflater a() {
            LayoutInflater layoutInflater = this.f3026c;
            return layoutInflater != null ? layoutInflater : this.f3025b;
        }

        @androidx.annotation.q0
        public Resources.Theme b() {
            LayoutInflater layoutInflater = this.f3026c;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        public void c(@androidx.annotation.q0 Resources.Theme theme) {
            if (theme == null) {
                this.f3026c = null;
            } else if (theme.equals(this.f3024a.getTheme())) {
                this.f3026c = this.f3025b;
            } else {
                this.f3026c = LayoutInflater.from(new androidx.appcompat.view.d(this.f3024a, theme));
            }
        }
    }

    @androidx.annotation.q0
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@androidx.annotation.q0 Resources.Theme theme);
}