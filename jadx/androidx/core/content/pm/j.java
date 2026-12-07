package androidx.core.content.pm;

import android.annotation.SuppressLint;
import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.core.app.k0;
import androidx.core.content.b0;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ShortcutInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final String C = "extraPersonCount";
    private static final String D = "extraPerson_";
    private static final String E = "extraLocusId";
    private static final String F = "extraLongLived";
    private static final String G = "extraSliceUri";
    public static final int H = 1;
    int A;
    int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f42751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f42752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f42753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Intent[] f42754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ComponentName f42755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    CharSequence f42756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    CharSequence f42757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    CharSequence f42758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    IconCompat f42759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f42760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    k0[] f42761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Set<String> f42762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b0 f42763m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f42764n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f42765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    PersistableBundle f42766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Bundle f42767q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f42768r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    UserHandle f42769s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f42770t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f42771u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f42772v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f42773w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f42774x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f42775y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f42776z;

    /* JADX INFO: compiled from: ShortcutInfoCompat.java */
    @x0(33)
    private static class a {
        private a() {
        }

        static void a(ShortcutInfo.Builder builder, int i10) {
            builder.setExcludedFromSurfaces(i10);
        }
    }

    /* JADX INFO: compiled from: ShortcutInfoCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    j() {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(22)
    private PersistableBundle b() {
        if (this.f42766p == null) {
            this.f42766p = new PersistableBundle();
        }
        k0[] k0VarArr = this.f42761k;
        if (k0VarArr != null && k0VarArr.length > 0) {
            this.f42766p.putInt("extraPersonCount", k0VarArr.length);
            int i10 = 0;
            while (i10 < this.f42761k.length) {
                PersistableBundle persistableBundle = this.f42766p;
                StringBuilder sb2 = new StringBuilder("extraPerson_");
                int i11 = i10 + 1;
                sb2.append(i11);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f42761k[i10].n());
                i10 = i11;
            }
        }
        b0 b0Var = this.f42763m;
        if (b0Var != null) {
            this.f42766p.putString("extraLocusId", b0Var.a());
        }
        this.f42766p.putBoolean("extraLongLived", this.f42764n);
        return this.f42766p;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(25)
    static List<j> c(Context context, List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(context, it.next()).c());
        }
        return arrayList;
    }

    @x0(25)
    static b0 p(ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return q(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return b0.d(shortcutInfo.getLocusId());
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(25)
    private static b0 q(PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString("extraLocusId")) == null) {
            return null;
        }
        return new b0(string);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @m1
    @x0(25)
    static boolean s(PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey("extraLongLived")) {
            return false;
        }
        return persistableBundle.getBoolean("extraLongLived");
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @m1
    @x0(25)
    static k0[] u(PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey("extraPersonCount")) {
            return null;
        }
        int i10 = persistableBundle.getInt("extraPersonCount");
        k0[] k0VarArr = new k0[i10];
        int i11 = 0;
        while (i11 < i10) {
            StringBuilder sb2 = new StringBuilder("extraPerson_");
            int i12 = i11 + 1;
            sb2.append(i12);
            k0VarArr[i11] = k0.c(persistableBundle.getPersistableBundle(sb2.toString()));
            i11 = i12;
        }
        return k0VarArr;
    }

    public boolean A() {
        return this.f42770t;
    }

    public boolean B() {
        return this.f42773w;
    }

    public boolean C() {
        return this.f42771u;
    }

    public boolean D() {
        return this.f42775y;
    }

    public boolean E(int i10) {
        return (i10 & this.B) != 0;
    }

    public boolean F() {
        return this.f42774x;
    }

    public boolean G() {
        return this.f42772v;
    }

    @x0(25)
    public ShortcutInfo H() {
        ShortcutInfo.Builder intents = new ShortcutInfo.Builder(this.f42751a, this.f42752b).setShortLabel(this.f42756f).setIntents(this.f42754d);
        IconCompat iconCompat = this.f42759i;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.K(this.f42751a));
        }
        if (!TextUtils.isEmpty(this.f42757g)) {
            intents.setLongLabel(this.f42757g);
        }
        if (!TextUtils.isEmpty(this.f42758h)) {
            intents.setDisabledMessage(this.f42758h);
        }
        ComponentName componentName = this.f42755e;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f42762l;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f42765o);
        PersistableBundle persistableBundle = this.f42766p;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            k0[] k0VarArr = this.f42761k;
            if (k0VarArr != null && k0VarArr.length > 0) {
                int length = k0VarArr.length;
                Person[] personArr = new Person[length];
                for (int i10 = 0; i10 < length; i10++) {
                    personArr[i10] = this.f42761k[i10].k();
                }
                intents.setPersons(personArr);
            }
            b0 b0Var = this.f42763m;
            if (b0Var != null) {
                intents.setLocusId(b0Var.c());
            }
            intents.setLongLived(this.f42764n);
        } else {
            intents.setExtras(b());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            a.a(intents, this.B);
        }
        return intents.build();
    }

    Intent a(Intent intent) {
        intent.putExtra("android.intent.extra.shortcut.INTENT", this.f42754d[r0.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.f42756f.toString());
        if (this.f42759i != null) {
            Drawable activityIcon = null;
            if (this.f42760j) {
                PackageManager packageManager = this.f42751a.getPackageManager();
                ComponentName componentName = this.f42755e;
                if (componentName != null) {
                    try {
                        activityIcon = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (activityIcon == null) {
                    activityIcon = this.f42751a.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.f42759i.c(intent, activityIcon, this.f42751a);
        }
        return intent;
    }

    public ComponentName d() {
        return this.f42755e;
    }

    public Set<String> e() {
        return this.f42762l;
    }

    public CharSequence f() {
        return this.f42758h;
    }

    public int g() {
        return this.A;
    }

    public int h() {
        return this.B;
    }

    public PersistableBundle i() {
        return this.f42766p;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public IconCompat j() {
        return this.f42759i;
    }

    public String k() {
        return this.f42752b;
    }

    public Intent l() {
        return this.f42754d[r0.length - 1];
    }

    public Intent[] m() {
        Intent[] intentArr = this.f42754d;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    public long n() {
        return this.f42768r;
    }

    public b0 o() {
        return this.f42763m;
    }

    public CharSequence r() {
        return this.f42757g;
    }

    public String t() {
        return this.f42753c;
    }

    public int v() {
        return this.f42765o;
    }

    public CharSequence w() {
        return this.f42756f;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public Bundle x() {
        return this.f42767q;
    }

    public UserHandle y() {
        return this.f42769s;
    }

    public boolean z() {
        return this.f42776z;
    }

    /* JADX INFO: compiled from: ShortcutInfoCompat.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f42777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f42778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<String> f42779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Map<String, Map<String, List<String>>> f42780d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Uri f42781e;

        public b(Context context, String str) {
            j jVar = new j();
            this.f42777a = jVar;
            jVar.f42751a = context;
            jVar.f42752b = str;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        public b a(String str) {
            if (this.f42779c == null) {
                this.f42779c = new HashSet();
            }
            this.f42779c.add(str);
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        public b b(String str, String str2, List<String> list) {
            a(str);
            if (!list.isEmpty()) {
                if (this.f42780d == null) {
                    this.f42780d = new HashMap();
                }
                if (this.f42780d.get(str) == null) {
                    this.f42780d.put(str, new HashMap());
                }
                this.f42780d.get(str).put(str2, list);
            }
            return this;
        }

        public j c() {
            if (TextUtils.isEmpty(this.f42777a.f42756f)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            j jVar = this.f42777a;
            Intent[] intentArr = jVar.f42754d;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.f42778b) {
                if (jVar.f42763m == null) {
                    jVar.f42763m = new b0(jVar.f42752b);
                }
                this.f42777a.f42764n = true;
            }
            if (this.f42779c != null) {
                j jVar2 = this.f42777a;
                if (jVar2.f42762l == null) {
                    jVar2.f42762l = new HashSet();
                }
                this.f42777a.f42762l.addAll(this.f42779c);
            }
            if (this.f42780d != null) {
                j jVar3 = this.f42777a;
                if (jVar3.f42766p == null) {
                    jVar3.f42766p = new PersistableBundle();
                }
                for (String str : this.f42780d.keySet()) {
                    Map<String, List<String>> map = this.f42780d.get(str);
                    this.f42777a.f42766p.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List<String> list = map.get(str2);
                        this.f42777a.f42766p.putStringArray(androidx.camera.core.impl.utils.i.a(str, "/", str2), list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.f42781e != null) {
                j jVar4 = this.f42777a;
                if (jVar4.f42766p == null) {
                    jVar4.f42766p = new PersistableBundle();
                }
                this.f42777a.f42766p.putString("extraSliceUri", androidx.core.net.e.a(this.f42781e));
            }
            return this.f42777a;
        }

        public b d(ComponentName componentName) {
            this.f42777a.f42755e = componentName;
            return this;
        }

        public b e() {
            this.f42777a.f42760j = true;
            return this;
        }

        public b f(Set<String> set) {
            androidx.collection.d dVar = new androidx.collection.d();
            dVar.addAll(set);
            this.f42777a.f42762l = dVar;
            return this;
        }

        public b g(CharSequence charSequence) {
            this.f42777a.f42758h = charSequence;
            return this;
        }

        public b h(int i10) {
            this.f42777a.B = i10;
            return this;
        }

        public b i(PersistableBundle persistableBundle) {
            this.f42777a.f42766p = persistableBundle;
            return this;
        }

        public b j(IconCompat iconCompat) {
            this.f42777a.f42759i = iconCompat;
            return this;
        }

        public b k(Intent intent) {
            return l(new Intent[]{intent});
        }

        public b l(Intent[] intentArr) {
            this.f42777a.f42754d = intentArr;
            return this;
        }

        public b m() {
            this.f42778b = true;
            return this;
        }

        public b n(b0 b0Var) {
            this.f42777a.f42763m = b0Var;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f42777a.f42757g = charSequence;
            return this;
        }

        @Deprecated
        public b p() {
            this.f42777a.f42764n = true;
            return this;
        }

        public b q(boolean z10) {
            this.f42777a.f42764n = z10;
            return this;
        }

        public b r(k0 k0Var) {
            return s(new k0[]{k0Var});
        }

        public b s(k0[] k0VarArr) {
            this.f42777a.f42761k = k0VarArr;
            return this;
        }

        public b t(int i10) {
            this.f42777a.f42765o = i10;
            return this;
        }

        public b u(CharSequence charSequence) {
            this.f42777a.f42756f = charSequence;
            return this;
        }

        @SuppressLint({"MissingGetterMatchingBuilder"})
        public b v(Uri uri) {
            this.f42781e = uri;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public b w(Bundle bundle) {
            j jVar = this.f42777a;
            bundle.getClass();
            jVar.f42767q = bundle;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public b(j jVar) {
            j jVar2 = new j();
            this.f42777a = jVar2;
            jVar2.f42751a = jVar.f42751a;
            jVar2.f42752b = jVar.f42752b;
            jVar2.f42753c = jVar.f42753c;
            Intent[] intentArr = jVar.f42754d;
            jVar2.f42754d = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            jVar2.f42755e = jVar.f42755e;
            jVar2.f42756f = jVar.f42756f;
            jVar2.f42757g = jVar.f42757g;
            jVar2.f42758h = jVar.f42758h;
            jVar2.A = jVar.A;
            jVar2.f42759i = jVar.f42759i;
            jVar2.f42760j = jVar.f42760j;
            jVar2.f42769s = jVar.f42769s;
            jVar2.f42768r = jVar.f42768r;
            jVar2.f42770t = jVar.f42770t;
            jVar2.f42771u = jVar.f42771u;
            jVar2.f42772v = jVar.f42772v;
            jVar2.f42773w = jVar.f42773w;
            jVar2.f42774x = jVar.f42774x;
            jVar2.f42775y = jVar.f42775y;
            jVar2.f42763m = jVar.f42763m;
            jVar2.f42764n = jVar.f42764n;
            jVar2.f42776z = jVar.f42776z;
            jVar2.f42765o = jVar.f42765o;
            k0[] k0VarArr = jVar.f42761k;
            if (k0VarArr != null) {
                jVar2.f42761k = (k0[]) Arrays.copyOf(k0VarArr, k0VarArr.length);
            }
            if (jVar.f42762l != null) {
                jVar2.f42762l = new HashSet(jVar.f42762l);
            }
            PersistableBundle persistableBundle = jVar.f42766p;
            if (persistableBundle != null) {
                jVar2.f42766p = persistableBundle;
            }
            jVar2.B = jVar.B;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @x0(25)
        public b(Context context, ShortcutInfo shortcutInfo) {
            j jVar = new j();
            this.f42777a = jVar;
            jVar.f42751a = context;
            jVar.f42752b = shortcutInfo.getId();
            jVar.f42753c = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            jVar.f42754d = (Intent[]) Arrays.copyOf(intents, intents.length);
            jVar.f42755e = shortcutInfo.getActivity();
            jVar.f42756f = shortcutInfo.getShortLabel();
            jVar.f42757g = shortcutInfo.getLongLabel();
            jVar.f42758h = shortcutInfo.getDisabledMessage();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                jVar.A = shortcutInfo.getDisabledReason();
            } else {
                jVar.A = shortcutInfo.isEnabled() ? 0 : 3;
            }
            jVar.f42762l = shortcutInfo.getCategories();
            jVar.f42761k = j.u(shortcutInfo.getExtras());
            jVar.f42769s = shortcutInfo.getUserHandle();
            jVar.f42768r = shortcutInfo.getLastChangedTimestamp();
            if (i10 >= 30) {
                jVar.f42770t = shortcutInfo.isCached();
            }
            jVar.f42771u = shortcutInfo.isDynamic();
            jVar.f42772v = shortcutInfo.isPinned();
            jVar.f42773w = shortcutInfo.isDeclaredInManifest();
            jVar.f42774x = shortcutInfo.isImmutable();
            jVar.f42775y = shortcutInfo.isEnabled();
            jVar.f42776z = shortcutInfo.hasKeyFieldsOnly();
            jVar.f42763m = j.p(shortcutInfo);
            jVar.f42765o = shortcutInfo.getRank();
            jVar.f42766p = shortcutInfo.getExtras();
        }
    }
}