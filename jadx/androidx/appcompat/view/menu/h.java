package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.core.view.c2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MenuBuilder.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class h implements m1.a {
    private static final String L = "MenuBuilder";
    private static final String M = "android:menu:presenters";
    private static final String N = "android:menu:actionviewstates";
    private static final String O = "android:menu:expandedactionview";
    private static final int[] P = {1, 4, 5, 3, 2, 0};
    View A;
    private k I;
    private boolean K;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f2114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Resources f2115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f2118p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f2126x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    CharSequence f2127y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Drawable f2128z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2125w = 0;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private boolean F = false;
    private ArrayList<k> G = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<o>> H = new CopyOnWriteArrayList<>();
    private boolean J = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList<k> f2119q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ArrayList<k> f2120r = new ArrayList<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2121s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<k> f2122t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<k> f2123u = new ArrayList<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2124v = true;

    /* JADX INFO: compiled from: MenuBuilder.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean a(@o0 h hVar, @o0 MenuItem menuItem);

        void b(@o0 h hVar);
    }

    /* JADX INFO: compiled from: MenuBuilder.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface b {
        boolean i(k kVar);
    }

    public h(Context context) {
        this.f2114l = context;
        this.f2115m = context.getResources();
        l0(true);
    }

    private static int E(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = P;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void S(int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f2119q.size()) {
            return;
        }
        this.f2119q.remove(i10);
        if (z10) {
            O(true);
        }
    }

    private void e0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resourcesF = F();
        if (view != null) {
            this.A = view;
            this.f2127y = null;
            this.f2128z = null;
        } else {
            if (i10 > 0) {
                this.f2127y = resourcesF.getText(i10);
            } else if (charSequence != null) {
                this.f2127y = charSequence;
            }
            if (i11 > 0) {
                this.f2128z = androidx.core.content.e.getDrawable(x(), i11);
            } else if (drawable != null) {
                this.f2128z = drawable;
            }
            this.A = null;
        }
        O(false);
    }

    private k h(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new k(this, i10, i11, i12, i13, charSequence, i14);
    }

    private void j(boolean z10) {
        if (this.H.isEmpty()) {
            return;
        }
        n0();
        for (WeakReference<o> weakReference : this.H) {
            o oVar = weakReference.get();
            if (oVar == null) {
                this.H.remove(weakReference);
            } else {
                oVar.f(z10);
            }
        }
        m0();
    }

    private void k(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || this.H.isEmpty()) {
            return;
        }
        for (WeakReference<o> weakReference : this.H) {
            o oVar = weakReference.get();
            if (oVar == null) {
                this.H.remove(weakReference);
            } else {
                int id2 = oVar.getId();
                if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                    oVar.l(parcelable);
                }
            }
        }
    }

    private void l(Bundle bundle) {
        Parcelable parcelableE;
        if (this.H.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<o> weakReference : this.H) {
            o oVar = weakReference.get();
            if (oVar == null) {
                this.H.remove(weakReference);
            } else {
                int id2 = oVar.getId();
                if (id2 > 0 && (parcelableE = oVar.e()) != null) {
                    sparseArray.put(id2, parcelableE);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void l0(boolean z10) {
        boolean z11;
        if (z10) {
            z11 = this.f2115m.getConfiguration().keyboard != 1 && c2.n(ViewConfiguration.get(this.f2114l), this.f2114l);
        }
        this.f2117o = z11;
    }

    private boolean m(t tVar, o oVar) {
        if (this.H.isEmpty()) {
            return false;
        }
        boolean zM = oVar != null ? oVar.m(tVar) : false;
        for (WeakReference<o> weakReference : this.H) {
            o oVar2 = weakReference.get();
            if (oVar2 == null) {
                this.H.remove(weakReference);
            } else if (!zM) {
                zM = oVar2.m(tVar);
            }
        }
        return zM;
    }

    private static int q(ArrayList<k> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).i() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public CharSequence A() {
        return this.f2127y;
    }

    public View B() {
        return this.A;
    }

    public ArrayList<k> C() {
        u();
        return this.f2123u;
    }

    boolean D() {
        return this.E;
    }

    Resources F() {
        return this.f2115m;
    }

    public h G() {
        return this;
    }

    @o0
    public ArrayList<k> H() {
        if (!this.f2121s) {
            return this.f2120r;
        }
        this.f2120r.clear();
        int size = this.f2119q.size();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = this.f2119q.get(i10);
            if (kVar.isVisible()) {
                this.f2120r.add(kVar);
            }
        }
        this.f2121s = false;
        this.f2124v = true;
        return this.f2120r;
    }

    public boolean I() {
        return !this.B;
    }

    public boolean J() {
        return this.J;
    }

    boolean K() {
        return this.f2116n;
    }

    public boolean L() {
        return this.f2117o;
    }

    void M(k kVar) {
        this.f2124v = true;
        O(true);
    }

    void N(k kVar) {
        this.f2121s = true;
        O(true);
    }

    public void O(boolean z10) {
        if (this.B) {
            this.C = true;
            if (z10) {
                this.D = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f2121s = true;
            this.f2124v = true;
        }
        j(z10);
    }

    public boolean P(MenuItem menuItem, int i10) {
        return Q(menuItem, null, i10);
    }

    public boolean Q(MenuItem menuItem, o oVar, int i10) {
        k kVar = (k) menuItem;
        if (kVar == null || !kVar.isEnabled()) {
            return false;
        }
        boolean zN = kVar.n();
        androidx.core.view.b bVarA = kVar.a();
        boolean z10 = bVarA != null && bVarA.b();
        if (kVar.m()) {
            boolean zExpandActionView = kVar.expandActionView() | zN;
            if (zExpandActionView) {
                f(true);
            }
            return zExpandActionView;
        }
        if (!kVar.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                f(true);
            }
            return zN;
        }
        if ((i10 & 4) == 0) {
            f(false);
        }
        if (!kVar.hasSubMenu()) {
            kVar.A(new t(x(), this, kVar));
        }
        t tVar = (t) kVar.getSubMenu();
        if (z10) {
            bVarA.g(tVar);
        }
        boolean zM = m(tVar, oVar) | zN;
        if (!zM) {
            f(true);
        }
        return zM;
    }

    public void R(int i10) {
        S(i10, true);
    }

    public void T(o oVar) {
        for (WeakReference<o> weakReference : this.H) {
            o oVar2 = weakReference.get();
            if (oVar2 == null || oVar2 == oVar) {
                this.H.remove(weakReference);
            }
        }
    }

    public void U(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(w());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((t) item.getSubMenu()).U(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void V(Bundle bundle) {
        k(bundle);
    }

    public void W(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((t) item.getSubMenu()).W(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(w(), sparseArray);
        }
    }

    public void X(Bundle bundle) {
        l(bundle);
    }

    public void Y(a aVar) {
        this.f2118p = aVar;
    }

    public void Z(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f2126x = contextMenuInfo;
    }

    protected MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int iE = E(i12);
        k kVar = new k(this, i10, i11, i12, iE, charSequence, this.f2125w);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f2126x;
        if (contextMenuInfo != null) {
            kVar.y(contextMenuInfo);
        }
        ArrayList<k> arrayList = this.f2119q;
        arrayList.add(q(arrayList, iE), kVar);
        O(true);
        return kVar;
    }

    public h a0(int i10) {
        this.f2125w = i10;
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f2114l.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(o oVar) {
        c(oVar, this.f2114l);
    }

    void b0(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f2119q.size();
        n0();
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = this.f2119q.get(i10);
            if (kVar.getGroupId() == groupId && kVar.p() && kVar.isCheckable()) {
                kVar.v(kVar == menuItem);
            }
        }
        m0();
    }

    public void c(o oVar, Context context) {
        this.H.add(new WeakReference<>(oVar));
        oVar.i(context, this);
        this.f2124v = true;
    }

    protected h c0(int i10) {
        e0(0, null, i10, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        k kVar = this.I;
        if (kVar != null) {
            g(kVar);
        }
        this.f2119q.clear();
        O(true);
    }

    public void clearHeader() {
        this.f2128z = null;
        this.f2127y = null;
        this.A = null;
        O(false);
    }

    @Override // android.view.Menu
    public void close() {
        f(true);
    }

    public void d() {
        a aVar = this.f2118p;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    protected h d0(Drawable drawable) {
        e0(0, null, 0, drawable, null);
        return this;
    }

    public void e() {
        this.B = true;
        clear();
        clearHeader();
        this.H.clear();
        this.B = false;
        this.C = false;
        this.D = false;
        O(true);
    }

    public final void f(boolean z10) {
        if (this.F) {
            return;
        }
        this.F = true;
        for (WeakReference<o> weakReference : this.H) {
            o oVar = weakReference.get();
            if (oVar == null) {
                this.H.remove(weakReference);
            } else {
                oVar.b(this, z10);
            }
        }
        this.F = false;
    }

    protected h f0(int i10) {
        e0(i10, null, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = this.f2119q.get(i11);
            if (kVar.getItemId() == i10) {
                return kVar;
            }
            if (kVar.hasSubMenu() && (menuItemFindItem = kVar.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(k kVar) {
        boolean zH = false;
        if (!this.H.isEmpty() && this.I == kVar) {
            n0();
            for (WeakReference<o> weakReference : this.H) {
                o oVar = weakReference.get();
                if (oVar != null) {
                    zH = oVar.h(this, kVar);
                    if (zH) {
                        break;
                    }
                } else {
                    this.H.remove(weakReference);
                }
            }
            m0();
            if (zH) {
                this.I = null;
            }
        }
        return zH;
    }

    protected h g0(CharSequence charSequence) {
        e0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i10) {
        return this.f2119q.get(i10);
    }

    protected h h0(View view) {
        e0(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.K) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f2119q.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    boolean i(@o0 h hVar, @o0 MenuItem menuItem) {
        a aVar = this.f2118p;
        return aVar != null && aVar.a(hVar, menuItem);
    }

    public void i0(boolean z10) {
        this.E = z10;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return s(i10, keyEvent) != null;
    }

    public void j0(boolean z10) {
        this.K = z10;
    }

    public void k0(boolean z10) {
        if (this.f2117o == z10) {
            return;
        }
        l0(z10);
        O(false);
    }

    public void m0() {
        this.B = false;
        if (this.C) {
            this.C = false;
            O(this.D);
        }
    }

    public boolean n(k kVar) {
        boolean zD = false;
        if (this.H.isEmpty()) {
            return false;
        }
        n0();
        for (WeakReference<o> weakReference : this.H) {
            o oVar = weakReference.get();
            if (oVar != null) {
                zD = oVar.d(this, kVar);
                if (zD) {
                    break;
                }
            } else {
                this.H.remove(weakReference);
            }
        }
        m0();
        if (zD) {
            this.I = kVar;
        }
        return zD;
    }

    public void n0() {
        if (this.B) {
            return;
        }
        this.B = true;
        this.C = false;
        this.D = false;
    }

    public int o(int i10) {
        return p(i10, 0);
    }

    public int p(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f2119q.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i10, int i11) {
        return P(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        k kVarS = s(i10, keyEvent);
        boolean zP = kVarS != null ? P(kVarS, i11) : false;
        if ((i11 & 2) != 0) {
            f(true);
        }
        return zP;
    }

    public int r(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f2119q.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.view.Menu
    public void removeGroup(int i10) {
        int iO = o(i10);
        if (iO >= 0) {
            int size = this.f2119q.size() - iO;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f2119q.get(iO).getGroupId() != i10) {
                    break;
                }
                S(iO, false);
                i11 = i12;
            }
            O(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i10) {
        S(r(i10), true);
    }

    k s(int i10, KeyEvent keyEvent) {
        ArrayList<k> arrayList = this.G;
        arrayList.clear();
        t(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zK = K();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = arrayList.get(i11);
            char alphabeticShortcut = zK ? kVar.getAlphabeticShortcut() : kVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zK && alphabeticShortcut == '\b' && i10 == 67))) {
                return kVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f2119q.size();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = this.f2119q.get(i11);
            if (kVar.getGroupId() == i10) {
                kVar.w(z11);
                kVar.setCheckable(z10);
            }
        }
    }

    @Override // m1.a, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.J = z10;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f2119q.size();
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = this.f2119q.get(i11);
            if (kVar.getGroupId() == i10) {
                kVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f2119q.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            k kVar = this.f2119q.get(i11);
            if (kVar.getGroupId() == i10 && kVar.B(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            O(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f2116n = z10;
        O(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f2119q.size();
    }

    void t(List<k> list, int i10, KeyEvent keyEvent) {
        boolean zK = K();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f2119q.size();
            for (int i11 = 0; i11 < size; i11++) {
                k kVar = this.f2119q.get(i11);
                if (kVar.hasSubMenu()) {
                    ((h) kVar.getSubMenu()).t(list, i10, keyEvent);
                }
                char alphabeticShortcut = zK ? kVar.getAlphabeticShortcut() : kVar.getNumericShortcut();
                if ((modifiers & m1.a.f111230e) == ((zK ? kVar.getAlphabeticModifiers() : kVar.getNumericModifiers()) & m1.a.f111230e) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zK && alphabeticShortcut == '\b' && i10 == 67)) && kVar.isEnabled()) {
                        list.add(kVar);
                    }
                }
            }
        }
    }

    public void u() {
        ArrayList<k> arrayListH = H();
        if (this.f2124v) {
            boolean zG = false;
            for (WeakReference<o> weakReference : this.H) {
                o oVar = weakReference.get();
                if (oVar == null) {
                    this.H.remove(weakReference);
                } else {
                    zG |= oVar.g();
                }
            }
            if (zG) {
                this.f2122t.clear();
                this.f2123u.clear();
                int size = arrayListH.size();
                for (int i10 = 0; i10 < size; i10++) {
                    k kVar = arrayListH.get(i10);
                    if (kVar.o()) {
                        this.f2122t.add(kVar);
                    } else {
                        this.f2123u.add(kVar);
                    }
                }
            } else {
                this.f2122t.clear();
                this.f2123u.clear();
                this.f2123u.addAll(H());
            }
            this.f2124v = false;
        }
    }

    public ArrayList<k> v() {
        u();
        return this.f2122t;
    }

    protected String w() {
        return "android:menu:actionviewstates";
    }

    public Context x() {
        return this.f2114l;
    }

    public k y() {
        return this.I;
    }

    public Drawable z() {
        return this.f2128z;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f2115m.getString(i10));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f2115m.getString(i10));
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        k kVar = (k) a(i10, i11, i12, charSequence);
        t tVar = new t(this.f2114l, this, kVar);
        kVar.A(tVar);
        return tVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f2115m.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f2115m.getString(i13));
    }
}