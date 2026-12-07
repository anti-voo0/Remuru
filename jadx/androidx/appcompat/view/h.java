package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.j0;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.widget.t0;
import androidx.appcompat.widget.w1;
import androidx.core.view.r0;
import d.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: SupportMenuInflater.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class h extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f1946e = "SupportMenuInflater";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f1947f = "menu";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f1948g = "group";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1949h = "item";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f1950i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Class<?>[] f1951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Class<?>[] f1952k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f1953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f1954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f1955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1956d;

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?>[] f1957c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f1958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1959b;

        public a(Object obj, String str) {
            this.f1958a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1959b = cls.getMethod(str, f1957c);
            } catch (Exception e10) {
                StringBuilder sbA = g.a("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbA.append(cls.getName());
                InflateException inflateException = new InflateException(sbA.toString());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1959b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1959b.invoke(this.f1958a, menuItem)).booleanValue();
                }
                this.f1959b.invoke(this.f1958a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SupportMenuInflater.java */
    private class b {
        private static final int G = 0;
        private static final int H = 0;
        private static final int I = 0;
        private static final int J = 0;
        private static final int K = 0;
        private static final boolean L = false;
        private static final boolean M = true;
        private static final boolean N = true;
        androidx.core.view.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f1960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1964e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1966g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1967h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1968i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1969j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f1970k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f1971l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1972m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f1973n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1974o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f1975p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1976q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f1977r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1978s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1979t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f1980u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1981v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f1982w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f1983x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f1984y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f1985z;

        public b(Menu menu) {
            this.f1960a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, h.this.f1955c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f1978s).setVisible(this.f1979t).setEnabled(this.f1980u).setCheckable(this.f1977r >= 1).setTitleCondensed(this.f1971l).setIcon(this.f1972m);
            int i10 = this.f1981v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f1985z != null) {
                if (h.this.f1955c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(h.this.b(), this.f1985z));
            }
            if (this.f1977r >= 2) {
                if (menuItem instanceof k) {
                    ((k) menuItem).w(true);
                } else if (menuItem instanceof l) {
                    ((l) menuItem).j(true);
                }
            }
            String str = this.f1983x;
            if (str != null) {
                menuItem.setActionView((View) e(str, h.f1951j, h.this.f1953a));
                z10 = true;
            }
            int i11 = this.f1982w;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            androidx.core.view.b bVar = this.A;
            if (bVar != null) {
                r0.l(menuItem, bVar);
            }
            r0.p(menuItem, this.B);
            r0.w(menuItem, this.C);
            r0.o(menuItem, this.f1973n, this.f1974o);
            r0.s(menuItem, this.f1975p, this.f1976q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                r0.r(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                r0.q(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f1967h = true;
            i(this.f1960a.add(this.f1961b, this.f1968i, this.f1969j, this.f1970k));
        }

        public SubMenu b() {
            this.f1967h = true;
            SubMenu subMenuAddSubMenu = this.f1960a.addSubMenu(this.f1961b, this.f1968i, this.f1969j, this.f1970k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1967h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = h.this.f1955c.obtainStyledAttributes(attributeSet, a.m.f96135d4);
            this.f1961b = typedArrayObtainStyledAttributes.getResourceId(a.m.f96153f4, 0);
            this.f1962c = typedArrayObtainStyledAttributes.getInt(a.m.f96171h4, 0);
            this.f1963d = typedArrayObtainStyledAttributes.getInt(a.m.f96180i4, 0);
            this.f1964e = typedArrayObtainStyledAttributes.getInt(a.m.f96189j4, 0);
            this.f1965f = typedArrayObtainStyledAttributes.getBoolean(a.m.f96162g4, true);
            this.f1966g = typedArrayObtainStyledAttributes.getBoolean(a.m.f96144e4, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            w1 w1VarF = w1.F(h.this.f1955c, attributeSet, a.m.f96198k4);
            this.f1968i = w1VarF.u(a.m.f96224n4, 0);
            this.f1969j = (w1VarF.o(a.m.f96248q4, this.f1962c) & (-65536)) | (w1VarF.o(a.m.f96256r4, this.f1963d) & 65535);
            this.f1970k = w1VarF.x(a.m.f96264s4);
            this.f1971l = w1VarF.x(a.m.f96272t4);
            this.f1972m = w1VarF.u(a.m.f96207l4, 0);
            this.f1973n = c(w1VarF.w(a.m.f96280u4));
            this.f1974o = w1VarF.o(a.m.B4, 4096);
            this.f1975p = c(w1VarF.w(a.m.f96288v4));
            this.f1976q = w1VarF.o(a.m.F4, 4096);
            if (w1VarF.C(a.m.f96296w4)) {
                this.f1977r = w1VarF.a(a.m.f96296w4, false) ? 1 : 0;
            } else {
                this.f1977r = this.f1964e;
            }
            this.f1978s = w1VarF.a(a.m.f96232o4, false);
            this.f1979t = w1VarF.a(a.m.f96240p4, this.f1965f);
            this.f1980u = w1VarF.a(a.m.f96216m4, this.f1966g);
            this.f1981v = w1VarF.o(a.m.G4, -1);
            this.f1985z = w1VarF.w(a.m.f96304x4);
            this.f1982w = w1VarF.u(a.m.f96312y4, 0);
            this.f1983x = w1VarF.w(a.m.A4);
            String strW = w1VarF.w(a.m.f96320z4);
            this.f1984y = strW;
            if (strW != null && this.f1982w == 0 && this.f1983x == null) {
                this.A = (androidx.core.view.b) e(strW, h.f1952k, h.this.f1954b);
            } else {
                this.A = null;
            }
            this.B = w1VarF.x(a.m.C4);
            this.C = w1VarF.x(a.m.H4);
            if (w1VarF.C(a.m.E4)) {
                this.E = t0.e(w1VarF.o(a.m.E4, -1), this.E);
            } else {
                this.E = null;
            }
            if (w1VarF.C(a.m.D4)) {
                this.D = w1VarF.d(a.m.D4);
            } else {
                this.D = null;
            }
            w1VarF.I();
            this.f1967h = false;
        }

        public void h() {
            this.f1961b = 0;
            this.f1962c = 0;
            this.f1963d = 0;
            this.f1964e = 0;
            this.f1965f = true;
            this.f1966g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f1951j = clsArr;
        f1952k = clsArr;
    }

    public h(Context context) {
        super(context);
        this.f1955c = context;
        Object[] objArr = {context};
        this.f1953a = objArr;
        this.f1954b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            androidx.core.view.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.b()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f1956d == null) {
            this.f1956d = a(this.f1955c);
        }
        return this.f1956d;
    }

    @Override // android.view.MenuInflater
    public void inflate(@j0 int i10, Menu menu) {
        if (!(menu instanceof m1.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f1955c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.h) {
                    androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) menu;
                    if (hVar.I()) {
                        hVar.n0();
                        z10 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((androidx.appcompat.view.menu.h) menu).m0();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (z10) {
                ((androidx.appcompat.view.menu.h) menu).m0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}