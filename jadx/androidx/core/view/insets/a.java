package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import androidx.annotation.l;

/* JADX INFO: compiled from: ColorProtection.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ColorDrawable f44048r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f44049s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    private int f44050t;

    public a(int i10) {
        super(i10);
        this.f44048r = new ColorDrawable();
        this.f44050t = 0;
    }

    private void D(@l int i10) {
        if (this.f44050t != i10) {
            this.f44050t = i10;
            this.f44048r.setColor(i10);
            s(this.f44048r);
        }
    }

    @l
    public int B() {
        return this.f44050t;
    }

    public void C(@l int i10) {
        this.f44049s = true;
        D(i10);
    }

    @Override // androidx.core.view.insets.e
    void g(@l int i10) {
        if (this.f44049s) {
            return;
        }
        D(i10);
    }

    public a(int i10, @l int i11) {
        this(i10);
        C(i11);
    }
}