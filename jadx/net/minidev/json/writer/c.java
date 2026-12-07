package net.minidev.json.writer;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CollectionMapper.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: compiled from: CollectionMapper.java */
    public static class a<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Class<?> f112494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Class<?> f112495d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final net.minidev.asm.d<?> f112496e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        j<?> f112497f;

        public a(i iVar, Class<?> cls) {
            super(iVar);
            this.f112494c = cls;
            if (cls.isInterface()) {
                this.f112495d = net.minidev.json.a.class;
            } else {
                this.f112495d = cls;
            }
            this.f112496e = net.minidev.asm.d.e(this.f112495d, net.minidev.json.i.f112371a);
        }

        @Override // net.minidev.json.writer.j
        public void a(Object obj, Object obj2) {
            ((List) obj).add(obj2);
        }

        @Override // net.minidev.json.writer.j
        public Object c() {
            return this.f112496e.j();
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            return this.f112530a.f112527b;
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            return this.f112530a.f112527b;
        }
    }

    /* JADX INFO: compiled from: CollectionMapper.java */
    public static class b<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ParameterizedType f112498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Class<?> f112499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class<?> f112500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final net.minidev.asm.d<?> f112501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Type f112502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Class<?> f112503h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        j<?> f112504i;

        public b(i iVar, ParameterizedType parameterizedType) {
            super(iVar);
            this.f112498c = parameterizedType;
            Class<?> cls = (Class) parameterizedType.getRawType();
            this.f112499d = cls;
            if (cls.isInterface()) {
                this.f112500e = net.minidev.json.a.class;
            } else {
                this.f112500e = cls;
            }
            this.f112501f = net.minidev.asm.d.e(this.f112500e, net.minidev.json.i.f112371a);
            Type type = parameterizedType.getActualTypeArguments()[0];
            this.f112502g = type;
            if (type instanceof Class) {
                this.f112503h = (Class) type;
            } else {
                this.f112503h = (Class) ((ParameterizedType) type).getRawType();
            }
        }

        @Override // net.minidev.json.writer.j
        public void a(Object obj, Object obj2) {
            ((List) obj).add(net.minidev.json.i.b(obj2, this.f112503h));
        }

        @Override // net.minidev.json.writer.j
        public Object c() {
            return this.f112501f.j();
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            if (this.f112504i == null) {
                this.f112504i = this.f112530a.c(this.f112498c.getActualTypeArguments()[0]);
            }
            return this.f112504i;
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            if (this.f112504i == null) {
                this.f112504i = this.f112530a.c(this.f112498c.getActualTypeArguments()[0]);
            }
            return this.f112504i;
        }
    }

    /* JADX INFO: renamed from: net.minidev.json.writer.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollectionMapper.java */
    public static class C1219c<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Class<?> f112505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Class<?> f112506d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final net.minidev.asm.d<?> f112507e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        j<?> f112508f;

        public C1219c(i iVar, Class<?> cls) {
            super(iVar);
            this.f112505c = cls;
            if (cls.isInterface()) {
                this.f112506d = net.minidev.json.e.class;
            } else {
                this.f112506d = cls;
            }
            this.f112507e = net.minidev.asm.d.e(this.f112506d, net.minidev.json.i.f112371a);
        }

        @Override // net.minidev.json.writer.j
        public Object d() {
            return this.f112507e.j();
        }

        @Override // net.minidev.json.writer.j
        public Type e(String str) {
            return this.f112505c;
        }

        @Override // net.minidev.json.writer.j
        public Object f(Object obj, String str) {
            return ((Map) obj).get(str);
        }

        @Override // net.minidev.json.writer.j
        public void g(Object obj, String str, Object obj2) {
            ((Map) obj).put(str, obj2);
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            return this.f112530a.f112527b;
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            return this.f112530a.f112527b;
        }
    }

    /* JADX INFO: compiled from: CollectionMapper.java */
    public static class d<T> extends j<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ParameterizedType f112509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Class<?> f112510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Class<?> f112511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final net.minidev.asm.d<?> f112512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final Type f112513g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Type f112514h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final Class<?> f112515i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final Class<?> f112516j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        j<?> f112517k;

        public d(i iVar, ParameterizedType parameterizedType) {
            super(iVar);
            this.f112509c = parameterizedType;
            Class<?> cls = (Class) parameterizedType.getRawType();
            this.f112510d = cls;
            if (cls.isInterface()) {
                this.f112511e = net.minidev.json.e.class;
            } else {
                this.f112511e = cls;
            }
            this.f112512f = net.minidev.asm.d.e(this.f112511e, net.minidev.json.i.f112371a);
            Type type = parameterizedType.getActualTypeArguments()[0];
            this.f112513g = type;
            Type type2 = parameterizedType.getActualTypeArguments()[1];
            this.f112514h = type2;
            if (type instanceof Class) {
                this.f112515i = (Class) type;
            } else {
                this.f112515i = (Class) ((ParameterizedType) type).getRawType();
            }
            if (type2 instanceof Class) {
                this.f112516j = (Class) type2;
            } else {
                this.f112516j = (Class) ((ParameterizedType) type2).getRawType();
            }
        }

        @Override // net.minidev.json.writer.j
        public Object d() {
            try {
                return this.f112511e.newInstance();
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return null;
            } catch (InstantiationException e11) {
                e11.printStackTrace();
                return null;
            }
        }

        @Override // net.minidev.json.writer.j
        public Type e(String str) {
            return this.f112509c;
        }

        @Override // net.minidev.json.writer.j
        public Object f(Object obj, String str) {
            return ((Map) obj).get(net.minidev.json.i.b(str, this.f112515i));
        }

        @Override // net.minidev.json.writer.j
        public void g(Object obj, String str, Object obj2) {
            ((Map) obj).put(net.minidev.json.i.b(str, this.f112515i), net.minidev.json.i.b(obj2, this.f112516j));
        }

        @Override // net.minidev.json.writer.j
        public j<?> h(String str) {
            if (this.f112517k == null) {
                this.f112517k = this.f112530a.c(this.f112514h);
            }
            return this.f112517k;
        }

        @Override // net.minidev.json.writer.j
        public j<?> i(String str) {
            if (this.f112517k == null) {
                this.f112517k = this.f112530a.c(this.f112514h);
            }
            return this.f112517k;
        }
    }
}