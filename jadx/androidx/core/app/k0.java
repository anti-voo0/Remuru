package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f42232g = "name";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f42233h = "icon";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f42234i = "uri";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f42235j = "key";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f42236k = "isBot";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f42237l = "isImportant";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f42238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f42239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f42240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f42241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f42242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f42243f;

    /* JADX INFO: compiled from: Person.java */
    @x0(22)
    static class a {
        private a() {
        }

        static k0 a(PersistableBundle persistableBundle) {
            c cVar = new c();
            cVar.f42244a = persistableBundle.getString("name");
            cVar.f42246c = persistableBundle.getString("uri");
            cVar.f42247d = persistableBundle.getString("key");
            cVar.f42248e = persistableBundle.getBoolean("isBot");
            cVar.f42249f = persistableBundle.getBoolean("isImportant");
            return new k0(cVar);
        }

        static PersistableBundle b(k0 k0Var) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = k0Var.f42238a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", k0Var.f42240c);
            persistableBundle.putString("key", k0Var.f42241d);
            persistableBundle.putBoolean("isBot", k0Var.f42242e);
            persistableBundle.putBoolean("isImportant", k0Var.f42243f);
            return persistableBundle;
        }
    }

    /* JADX INFO: compiled from: Person.java */
    @x0(28)
    static class b {
        private b() {
        }

        static k0 a(Person person) {
            c cVar = new c();
            cVar.f42244a = person.getName();
            cVar.f42245b = person.getIcon() != null ? IconCompat.l(person.getIcon()) : null;
            cVar.f42246c = person.getUri();
            cVar.f42247d = person.getKey();
            cVar.f42248e = person.isBot();
            cVar.f42249f = person.isImportant();
            return new k0(cVar);
        }

        static Person b(k0 k0Var) {
            return new Person.Builder().setName(k0Var.f()).setIcon(k0Var.d() != null ? k0Var.d().J() : null).setUri(k0Var.g()).setKey(k0Var.e()).setBot(k0Var.h()).setImportant(k0Var.i()).build();
        }
    }

    /* JADX INFO: compiled from: Person.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f42244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f42245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f42246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f42247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f42248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f42249f;

        public c() {
        }

        public k0 a() {
            return new k0(this);
        }

        public c b(boolean z10) {
            this.f42248e = z10;
            return this;
        }

        public c c(IconCompat iconCompat) {
            this.f42245b = iconCompat;
            return this;
        }

        public c d(boolean z10) {
            this.f42249f = z10;
            return this;
        }

        public c e(String str) {
            this.f42247d = str;
            return this;
        }

        public c f(CharSequence charSequence) {
            this.f42244a = charSequence;
            return this;
        }

        public c g(String str) {
            this.f42246c = str;
            return this;
        }

        c(k0 k0Var) {
            this.f42244a = k0Var.f42238a;
            this.f42245b = k0Var.f42239b;
            this.f42246c = k0Var.f42240c;
            this.f42247d = k0Var.f42241d;
            this.f42248e = k0Var.f42242e;
            this.f42249f = k0Var.f42243f;
        }
    }

    k0(c cVar) {
        this.f42238a = cVar.f42244a;
        this.f42239b = cVar.f42245b;
        this.f42240c = cVar.f42246c;
        this.f42241d = cVar.f42247d;
        this.f42242e = cVar.f42248e;
        this.f42243f = cVar.f42249f;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(28)
    public static k0 a(Person person) {
        return b.a(person);
    }

    public static k0 b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        c cVar = new c();
        cVar.f42244a = bundle.getCharSequence("name");
        cVar.f42245b = bundle2 != null ? IconCompat.e(bundle2) : null;
        cVar.f42246c = bundle.getString("uri");
        cVar.f42247d = bundle.getString("key");
        cVar.f42248e = bundle.getBoolean("isBot");
        cVar.f42249f = bundle.getBoolean("isImportant");
        return new k0(cVar);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(22)
    public static k0 c(PersistableBundle persistableBundle) {
        return a.a(persistableBundle);
    }

    public IconCompat d() {
        return this.f42239b;
    }

    public String e() {
        return this.f42241d;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        String strE = e();
        String strE2 = k0Var.e();
        return (strE == null && strE2 == null) ? Objects.equals(Objects.toString(f()), Objects.toString(k0Var.f())) && Objects.equals(g(), k0Var.g()) && Boolean.valueOf(h()).equals(Boolean.valueOf(k0Var.h())) && Boolean.valueOf(i()).equals(Boolean.valueOf(k0Var.i())) : Objects.equals(strE, strE2);
    }

    public CharSequence f() {
        return this.f42238a;
    }

    public String g() {
        return this.f42240c;
    }

    public boolean h() {
        return this.f42242e;
    }

    public int hashCode() {
        String strE = e();
        return strE != null ? strE.hashCode() : Objects.hash(f(), g(), Boolean.valueOf(h()), Boolean.valueOf(i()));
    }

    public boolean i() {
        return this.f42243f;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public String j() {
        String str = this.f42240c;
        if (str != null) {
            return str;
        }
        if (this.f42238a == null) {
            return "";
        }
        return "name:" + ((Object) this.f42238a);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(28)
    public Person k() {
        return b.b(this);
    }

    public c l() {
        return new c(this);
    }

    public Bundle m() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f42238a);
        IconCompat iconCompat = this.f42239b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString("uri", this.f42240c);
        bundle.putString("key", this.f42241d);
        bundle.putBoolean("isBot", this.f42242e);
        bundle.putBoolean("isImportant", this.f42243f);
        return bundle;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(22)
    public PersistableBundle n() {
        return a.b(this);
    }
}