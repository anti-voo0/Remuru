package androidx.legacy.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.core.content.e;
import androidx.core.view.y1;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ActionBarDrawerToggle.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class a implements DrawerLayout.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f46560m = "ActionBarDrawerToggle";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f46561n = {R.attr.homeAsUpIndicator};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f46562o = 0.33333334f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f46563p = 16908332;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Activity f46564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0404a f46565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DrawerLayout f46566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f46567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f46568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f46569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f46570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f46571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f46572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f46573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f46574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f46575l;

    /* JADX INFO: renamed from: androidx.legacy.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    public interface InterfaceC0404a {
        @q0
        Drawable a();

        void b(Drawable drawable, @g1 int i10);

        void c(@g1 int i10);
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    @Deprecated
    public interface b {
        @q0
        InterfaceC0404a getDrawerToggleDelegate();
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Method f46576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Method f46577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f46578c;

        c(Activity activity) {
            try {
                this.f46576a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.f46577b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View viewFindViewById = activity.findViewById(16908332);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                if (viewGroup.getChildCount() != 2) {
                    return;
                }
                View childAt = viewGroup.getChildAt(0);
                childAt = childAt.getId() == 16908332 ? viewGroup.getChildAt(1) : childAt;
                if (childAt instanceof ImageView) {
                    this.f46578c = (ImageView) childAt;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    private class d extends InsetDrawable implements Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f46579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f46580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f46581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f46582d;

        d(Drawable drawable) {
            super(drawable, 0);
            this.f46579a = true;
            this.f46580b = new Rect();
        }

        public float a() {
            return this.f46581c;
        }

        public void b(float f10) {
            this.f46582d = f10;
            invalidateSelf();
        }

        public void c(float f10) {
            this.f46581c = f10;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@o0 Canvas canvas) {
            copyBounds(this.f46580b);
            canvas.save();
            boolean z10 = y1.e0(a.this.f46564a.getWindow().getDecorView()) == 1;
            int i10 = z10 ? -1 : 1;
            float fWidth = this.f46580b.width();
            canvas.translate((-this.f46582d) * fWidth * this.f46581c * i10, 0.0f);
            if (z10 && !this.f46579a) {
                canvas.translate(fWidth, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }
    }

    public a(Activity activity, DrawerLayout drawerLayout, @v int i10, @g1 int i11, @g1 int i12) {
        this(activity, drawerLayout, !e(activity), i10, i11, i12);
    }

    private static boolean e(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21;
    }

    private Drawable f() {
        InterfaceC0404a interfaceC0404a = this.f46565b;
        if (interfaceC0404a != null) {
            return interfaceC0404a.a();
        }
        ActionBar actionBar = this.f46564a.getActionBar();
        TypedArray typedArrayObtainStyledAttributes = (actionBar != null ? actionBar.getThemedContext() : this.f46564a).obtainStyledAttributes(null, f46561n, R.attr.actionBarStyle, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    private void j(int i10) {
        InterfaceC0404a interfaceC0404a = this.f46565b;
        if (interfaceC0404a != null) {
            interfaceC0404a.c(i10);
            return;
        }
        ActionBar actionBar = this.f46564a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeActionContentDescription(i10);
        }
    }

    private void k(Drawable drawable, int i10) {
        InterfaceC0404a interfaceC0404a = this.f46565b;
        if (interfaceC0404a != null) {
            interfaceC0404a.b(drawable, i10);
            return;
        }
        ActionBar actionBar = this.f46564a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeAsUpIndicator(drawable);
            actionBar.setHomeActionContentDescription(i10);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void a(View view) {
        this.f46571h.c(1.0f);
        if (this.f46567d) {
            j(this.f46574k);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void b(View view) {
        this.f46571h.c(0.0f);
        if (this.f46567d) {
            j(this.f46573j);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void c(int i10) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void d(View view, float f10) {
        float fA = this.f46571h.a();
        this.f46571h.c(f10 > 0.5f ? Math.max(fA, Math.max(0.0f, f10 - 0.5f) * 2.0f) : Math.min(fA, f10 * 2.0f));
    }

    public boolean g() {
        return this.f46567d;
    }

    public void h(Configuration configuration) {
        if (!this.f46568e) {
            this.f46569f = f();
        }
        this.f46570g = e.getDrawable(this.f46564a, this.f46572i);
        o();
    }

    public boolean i(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f46567d) {
            return false;
        }
        if (this.f46566c.H(8388611)) {
            this.f46566c.d(8388611);
            return true;
        }
        this.f46566c.M(8388611);
        return true;
    }

    public void l(boolean z10) {
        if (z10 != this.f46567d) {
            if (z10) {
                k(this.f46571h, this.f46566c.E(8388611) ? this.f46574k : this.f46573j);
            } else {
                k(this.f46569f, 0);
            }
            this.f46567d = z10;
        }
    }

    public void m(int i10) {
        n(i10 != 0 ? e.getDrawable(this.f46564a, i10) : null);
    }

    public void n(Drawable drawable) {
        if (drawable == null) {
            this.f46569f = f();
            this.f46568e = false;
        } else {
            this.f46569f = drawable;
            this.f46568e = true;
        }
        if (this.f46567d) {
            return;
        }
        k(this.f46569f, 0);
    }

    public void o() {
        if (this.f46566c.E(8388611)) {
            this.f46571h.c(1.0f);
        } else {
            this.f46571h.c(0.0f);
        }
        if (this.f46567d) {
            k(this.f46571h, this.f46566c.E(8388611) ? this.f46574k : this.f46573j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Activity activity, DrawerLayout drawerLayout, boolean z10, @v int i10, @g1 int i11, @g1 int i12) {
        this.f46567d = true;
        this.f46564a = activity;
        if (activity instanceof b) {
            this.f46565b = ((b) activity).getDrawerToggleDelegate();
        } else {
            this.f46565b = null;
        }
        this.f46566c = drawerLayout;
        this.f46572i = i10;
        this.f46573j = i11;
        this.f46574k = i12;
        this.f46569f = f();
        this.f46570g = e.getDrawable(activity, i10);
        d dVar = new d(this.f46570g);
        this.f46571h = dVar;
        dVar.b(z10 ? f46562o : 0.0f);
    }
}