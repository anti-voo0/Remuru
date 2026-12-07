package net.minidev.json.writer;

import java.lang.reflect.Type;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: BeansMapper.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<T> extends j<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j<Date> f112487c = new a(null);

    /* JADX INFO: compiled from: BeansMapper.java */
    class a extends net.minidev.json.writer.a<Date> {
        a(i iVar) {
            super(iVar);
        }

        @Override // net.minidev.json.writer.a, net.minidev.json.writer.j
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Date b(Object obj) {
            return net.minidev.asm.g.c(obj);
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BeansMapper.java */
    public static class C1218b<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Class<T> f112488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final net.minidev.asm.d<T> f112489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final HashMap<String, net.minidev.asm.b> f112490e;

        public C1218b(i iVar, Class<T> cls) {
            super(iVar);
            this.f112488c = cls;
            net.minidev.asm.d<T> dVarE = net.minidev.asm.d.e(cls, net.minidev.json.i.f112371a);
            this.f112489d = dVarE;
            this.f112490e = dVarE.h();
        }

        @Override // net.minidev.json.writer.j
        public Object d() {
            return this.f112489d.j();
        }

        @Override // net.minidev.json.writer.j
        public Type e(String str) {
            return this.f112490e.get(str).a();
        }

        @Override // net.minidev.json.writer.j
        public Object f(Object obj, String str) {
            return this.f112489d.c(obj, str);
        }

        @Override // net.minidev.json.writer.j
        public void g(Object obj, String str, Object obj2) {
            this.f112489d.l(obj, str, obj2);
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            net.minidev.asm.b bVar = this.f112490e.get(str);
            if (bVar != null) {
                return this.f112530a.c(bVar.a());
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Can not find Array '", str, "' field in ");
            sbA.append(this.f112488c);
            throw new RuntimeException(sbA.toString());
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            net.minidev.asm.b bVar = this.f112490e.get(str);
            if (bVar != null) {
                return this.f112530a.c(bVar.a());
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Can not find Object '", str, "' field in ");
            sbA.append(this.f112488c);
            throw new RuntimeException(sbA.toString());
        }
    }

    /* JADX INFO: compiled from: BeansMapper.java */
    public static class c<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Class<T> f112491c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final net.minidev.asm.d<T> f112492d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final HashMap<String, net.minidev.asm.b> f112493e;

        public c(i iVar, Class<T> cls) {
            super(iVar);
            this.f112491c = cls;
            net.minidev.asm.d<T> dVarE = net.minidev.asm.d.e(cls, net.minidev.json.i.f112371a);
            this.f112492d = dVarE;
            this.f112493e = dVarE.h();
        }

        @Override // net.minidev.json.writer.j
        public Object d() {
            return this.f112492d.j();
        }

        @Override // net.minidev.json.writer.j
        public Type e(String str) {
            return this.f112493e.get(str).a();
        }

        @Override // net.minidev.json.writer.j
        public Object f(Object obj, String str) {
            return this.f112492d.c(obj, str);
        }

        @Override // net.minidev.json.writer.j
        public void g(Object obj, String str, Object obj2) {
            this.f112492d.l(obj, str, obj2);
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            net.minidev.asm.b bVar = this.f112493e.get(str);
            if (bVar != null) {
                return this.f112530a.c(bVar.a());
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Can not set ", str, " field in ");
            sbA.append(this.f112491c);
            throw new RuntimeException(sbA.toString());
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            net.minidev.asm.b bVar = this.f112493e.get(str);
            if (bVar != null) {
                return this.f112530a.c(bVar.a());
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Can not set ", str, " field in ");
            sbA.append(this.f112491c);
            throw new RuntimeException(sbA.toString());
        }
    }

    public b(i iVar) {
        super(iVar);
    }

    @Override // net.minidev.json.writer.j
    public abstract Object f(Object obj, String str);
}