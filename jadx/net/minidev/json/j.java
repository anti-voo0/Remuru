package net.minidev.json;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import net.minidev.json.parser.ParseException;
import net.minidev.json.writer.l;

/* JADX INFO: compiled from: JSONValue.java */
/* JADX INFO: loaded from: classes7.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f112372a = h.f112361m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final net.minidev.json.reader.e f112373b = new net.minidev.json.reader.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final net.minidev.json.writer.i f112374c = new net.minidev.json.writer.i();

    public static Object A(Reader reader) throws ParseException, IOException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112406t).j(reader, f112374c.f112527b);
    }

    public static Object B(String str) throws ParseException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112406t).m(str, f112374c.f112527b);
    }

    public static Object C(InputStream inputStream) throws ParseException, IOException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).g(inputStream, f112374c.f112527b);
    }

    public static Object D(Reader reader) throws ParseException, IOException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, f112374c.f112527b);
    }

    public static Object E(String str) throws ParseException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, f112374c.f112527b);
    }

    public static <T> T F(String str, Class<T> cls) throws ParseException {
        return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, f112374c.a(cls));
    }

    public static Object G(byte[] bArr) throws ParseException, IOException {
        return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).p(bArr, f112374c.f112527b);
    }

    public static <T> void H(Class<T> cls, net.minidev.json.writer.j<T> jVar) {
        f112374c.d(cls, jVar);
    }

    public static <T> void I(Class<?> cls, net.minidev.json.reader.f<T> fVar) {
        f112373b.f(fVar, cls);
    }

    public static <T> void J(Class<T> cls, String str, String str2) {
        f112374c.e(cls, str, str2);
        f112373b.j(cls, str2, str);
    }

    public static String K(Object obj) {
        return L(obj, f112372a);
    }

    public static String L(Object obj, h hVar) {
        StringBuilder sb2 = new StringBuilder();
        try {
            O(obj, sb2, hVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public static String M(String str) {
        return b(str, h.f112361m);
    }

    public static void N(Object obj, Appendable appendable) throws IOException {
        O(obj, appendable, f112372a);
    }

    public static void O(Object obj, Appendable appendable, h hVar) throws IOException {
        if (obj == null) {
            appendable.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        net.minidev.json.reader.e eVar = f112373b;
        net.minidev.json.reader.f<Object> fVarC = eVar.c(cls);
        if (fVarC == null) {
            if (cls.isArray()) {
                fVarC = net.minidev.json.reader.e.f112453l;
            } else {
                fVarC = eVar.d(obj.getClass());
                if (fVarC == null) {
                    fVarC = net.minidev.json.reader.e.f112451j;
                }
            }
            eVar.f(fVarC, cls);
        }
        fVarC.a(obj, appendable, hVar);
    }

    public static String a(String str) {
        return b(str, h.f112362n);
    }

    public static String b(String str, h hVar) {
        try {
            StringBuilder sb2 = new StringBuilder();
            new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, new net.minidev.json.writer.d(f112374c, sb2, hVar, null));
            return sb2.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String c(String str) {
        return d(str, f112372a);
    }

    public static String d(String str, h hVar) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        hVar.f(str, sb2);
        return sb2.toString();
    }

    public static void e(String str, Appendable appendable) {
        f(str, appendable, f112372a);
    }

    public static void f(String str, Appendable appendable, h hVar) {
        if (str == null) {
            return;
        }
        hVar.f(str, appendable);
    }

    public static boolean g(Reader reader) throws IOException {
        try {
            new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, net.minidev.json.writer.h.f112525c);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean h(String str) {
        try {
            new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, net.minidev.json.writer.h.f112525c);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean i(Reader reader) throws IOException {
        try {
            new net.minidev.json.parser.a(net.minidev.json.parser.a.f112406t).j(reader, net.minidev.json.writer.h.f112525c);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static boolean j(String str) {
        try {
            new net.minidev.json.parser.a(net.minidev.json.parser.a.f112406t).m(str, net.minidev.json.writer.h.f112525c);
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public static Object k(InputStream inputStream) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).e(inputStream);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T l(InputStream inputStream, Class<T> cls) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).g(inputStream, f112374c.a(cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T m(InputStream inputStream, T t10) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).g(inputStream, new l(f112374c, t10));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object n(Reader reader) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).h(reader);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T o(Reader reader, Class<T> cls) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, f112374c.a(cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T p(Reader reader, T t10) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, new l(f112374c, t10));
        } catch (Exception unused) {
            return null;
        }
    }

    protected static <T> T q(Reader reader, net.minidev.json.writer.j<T> jVar) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, jVar);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object r(String str) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).k(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T s(String str, Class<T> cls) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, f112374c.a(cls));
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T t(String str, T t10) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, new l(f112374c, t10));
        } catch (Exception unused) {
            return null;
        }
    }

    protected static <T> T u(String str, net.minidev.json.writer.j<T> jVar) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, jVar);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object v(byte[] bArr) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).n(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> T w(byte[] bArr, Class<T> cls) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).p(bArr, f112374c.a(cls));
        } catch (Exception unused) {
            return null;
        }
    }

    protected static <T> T x(byte[] bArr, net.minidev.json.writer.j<T> jVar) {
        try {
            return (T) new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).p(bArr, jVar);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object y(Reader reader) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).j(reader, f112374c.f112528c);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object z(String str) {
        try {
            return new net.minidev.json.parser.a(net.minidev.json.parser.a.f112409w).m(str, f112374c.f112528c);
        } catch (Exception unused) {
            return null;
        }
    }
}