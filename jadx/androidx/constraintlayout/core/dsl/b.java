package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.dsl.c;
import androidx.constraintlayout.core.dsl.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final Map<EnumC0310b, String> f38604i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EnumC0310b f38605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<t> f38606h;

    /* JADX INFO: compiled from: Chain.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c.f f38607a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f38609c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c.a f38608b = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f38610d = Integer.MIN_VALUE;

        a(c.f fVar) {
            this.f38607a = fVar;
        }

        public void a(StringBuilder sb2) {
            if (this.f38608b != null) {
                sb2.append(this.f38607a.toString().toLowerCase());
                sb2.append(":");
                sb2.append(this);
                sb2.append(",\n");
            }
        }

        public String b() {
            return b.this.f38658a;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            if (this.f38608b != null) {
                sb2.append("'");
                sb2.append(this.f38608b.b());
                sb2.append("','");
                sb2.append(this.f38608b.f38638a.toString().toLowerCase());
                sb2.append("'");
            }
            if (this.f38609c != 0) {
                sb2.append(",");
                sb2.append(this.f38609c);
            }
            if (this.f38610d != Integer.MIN_VALUE) {
                if (this.f38609c == 0) {
                    sb2.append(",0,");
                    sb2.append(this.f38610d);
                } else {
                    sb2.append(",");
                    sb2.append(this.f38610d);
                }
            }
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.dsl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Chain.java */
    public enum EnumC0310b {
        PACKED,
        SPREAD,
        SPREAD_INSIDE
    }

    static {
        HashMap map = new HashMap();
        f38604i = map;
        map.put(EnumC0310b.SPREAD, "'spread'");
        map.put(EnumC0310b.SPREAD_INSIDE, "'spread_inside'");
        map.put(EnumC0310b.PACKED, "'packed'");
    }

    public b(String str) {
        super(str, new h.a(""));
        this.f38605g = null;
        this.f38606h = new ArrayList<>();
    }

    public b g(t tVar) {
        this.f38606h.add(tVar);
        this.f38661d.put("contains", j());
        return this;
    }

    public b h(String str) {
        return g(t.g(str));
    }

    public EnumC0310b i() {
        return this.f38605g;
    }

    public String j() {
        if (this.f38606h.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        ArrayList<t> arrayList = this.f38606h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            t tVar = arrayList.get(i10);
            i10++;
            sb2.append(tVar.toString());
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void k(EnumC0310b enumC0310b) {
        this.f38605g = enumC0310b;
        this.f38661d.put("style", f38604i.get(enumC0310b));
    }
}