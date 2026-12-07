package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public abstract class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f2046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f2047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected h f2048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected LayoutInflater f2049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected LayoutInflater f2050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private o.a f2051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected p f2054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2055j;

    public b(Context context, int i10, int i11) {
        this.f2046a = context;
        this.f2049d = LayoutInflater.from(context);
        this.f2052g = i10;
        this.f2053h = i11;
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(h hVar, boolean z10) {
        o.a aVar = this.f2051f;
        if (aVar != null) {
            aVar.b(hVar, z10);
        }
    }

    protected void c(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f2054i).addView(view, i10);
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean d(h hVar, k kVar) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f2054i;
        if (viewGroup == null) {
            return;
        }
        h hVar = this.f2048c;
        int i10 = 0;
        if (hVar != null) {
            hVar.u();
            ArrayList<k> arrayListH = this.f2048c.H();
            int size = arrayListH.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                k kVar = arrayListH.get(i12);
                if (t(i11, kVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    k kVarR = childAt instanceof p.a ? ((p.a) childAt).r() : null;
                    View viewR = r(kVar, childAt, viewGroup);
                    if (kVar != kVarR) {
                        viewR.setPressed(false);
                        viewR.jumpDrawablesToCurrentState();
                    }
                    if (viewR != childAt) {
                        c(viewR, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!p(viewGroup, i10)) {
                i10++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public int getId() {
        return this.f2055j;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean h(h hVar, k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void i(Context context, h hVar) {
        this.f2047b = context;
        this.f2050e = LayoutInflater.from(context);
        this.f2048c = hVar;
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(o.a aVar) {
        this.f2051f = aVar;
    }

    public abstract void k(k kVar, p.a aVar);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.o
    public boolean m(t tVar) {
        o.a aVar = this.f2051f;
        h hVar = tVar;
        if (aVar == null) {
            return false;
        }
        if (tVar == null) {
            hVar = this.f2048c;
        }
        return aVar.c(hVar);
    }

    @Override // androidx.appcompat.view.menu.o
    public p n(ViewGroup viewGroup) {
        if (this.f2054i == null) {
            p pVar = (p) this.f2049d.inflate(this.f2052g, viewGroup, false);
            this.f2054i = pVar;
            pVar.c(this.f2048c);
            f(true);
        }
        return this.f2054i;
    }

    public p.a o(ViewGroup viewGroup) {
        return (p.a) this.f2049d.inflate(this.f2053h, viewGroup, false);
    }

    protected boolean p(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public o.a q() {
        return this.f2051f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View r(k kVar, View view, ViewGroup viewGroup) {
        p.a aVarO = view instanceof p.a ? (p.a) view : o(viewGroup);
        k(kVar, aVarO);
        return (View) aVarO;
    }

    public void s(int i10) {
        this.f2055j = i10;
    }

    public boolean t(int i10, k kVar) {
        return true;
    }
}