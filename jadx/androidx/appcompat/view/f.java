package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.c1;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.q;
import androidx.collection.o3;
import java.util.ArrayList;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f1940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f1941b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f1942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f1943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f1944c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final o3<Menu, Menu> f1945d = new o3<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f1943b = context;
            this.f1942a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f1945d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            q qVar = new q(this.f1943b, (m1.a) menu);
            this.f1945d.put(menu, qVar);
            return qVar;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f1942a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, MenuItem menuItem) {
            return this.f1942a.onActionItemClicked(e(bVar), new l(this.f1943b, (m1.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f1942a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public void d(b bVar) {
            this.f1942a.onDestroyActionMode(e(bVar));
        }

        public ActionMode e(b bVar) {
            int size = this.f1944c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = this.f1944c.get(i10);
                if (fVar != null && fVar.f1941b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f1943b, bVar);
            this.f1944c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f1940a = context;
        this.f1941b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f1941b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f1941b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new q(this.f1940a, (m1.a) this.f1941b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f1941b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f1941b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f1941b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f1941b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f1941b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f1941b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f1941b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f1941b.n(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f1941b.p(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f1941b.q(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f1941b.s(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f1941b.t(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f1941b.o(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f1941b.r(i10);
    }
}