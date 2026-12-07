package retrofit2;

import androidx.camera.camera2.internal.o3;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.d0;
import okhttp3.u;
import okhttp3.y;
import retrofit2.o;

/* JADX INFO: compiled from: RequestFactory.java */
/* JADX INFO: loaded from: classes8.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f118438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.v f118439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f118440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.h
    private final String f118441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.h
    private final okhttp3.u f118442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.h
    private final okhttp3.x f118443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f118444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f118445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f118446i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o<?>[] f118447j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f118448k;

    /* JADX INFO: compiled from: RequestFactory.java */
    static final class a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f118449x = "[a-zA-Z][a-zA-Z0-9_-]*";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final Pattern f118450y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final Pattern f118451z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final t f118452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f118453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Annotation[] f118454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Annotation[][] f118455d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Type[] f118456e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f118457f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f118458g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f118459h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f118460i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f118461j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f118462k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f118463l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f118464m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @tb.h
        String f118465n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f118466o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f118467p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f118468q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @tb.h
        String f118469r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @tb.h
        okhttp3.u f118470s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @tb.h
        okhttp3.x f118471t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @tb.h
        Set<String> f118472u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @tb.h
        o<?>[] f118473v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f118474w;

        a(t tVar, Method method) {
            this.f118452a = tVar;
            this.f118453b = method;
            this.f118454c = method.getAnnotations();
            this.f118456e = method.getGenericParameterTypes();
            this.f118455d = method.getParameterAnnotations();
        }

        private static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        private okhttp3.u c(String[] strArr) {
            u.a aVar = new u.a();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw x.n(this.f118453b, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f118471t = okhttp3.x.h(strTrim);
                    } catch (IllegalArgumentException e10) {
                        throw x.n(this.f118453b, e10, "Malformed content type: %s", strTrim);
                    }
                } else {
                    aVar.b(strSubstring, strTrim);
                }
            }
            return aVar.i();
        }

        private void d(String str, String str2, boolean z10) {
            String str3 = this.f118465n;
            if (str3 != null) {
                throw x.n(this.f118453b, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f118465n = str;
            this.f118466o = z10;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f118450y.matcher(strSubstring).find()) {
                    throw x.n(this.f118453b, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f118469r = str2;
            this.f118472u = h(str2);
        }

        private void e(Annotation annotation) {
            if (annotation instanceof vd.b) {
                d("DELETE", ((vd.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof vd.f) {
                d("GET", ((vd.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof vd.g) {
                d("HEAD", ((vd.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof vd.n) {
                d("PATCH", ((vd.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof vd.o) {
                d("POST", ((vd.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof vd.p) {
                d("PUT", ((vd.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof vd.m) {
                d("OPTIONS", ((vd.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof vd.h) {
                vd.h hVar = (vd.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof vd.k) {
                String[] strArrValue = ((vd.k) annotation).value();
                if (strArrValue.length == 0) {
                    throw x.n(this.f118453b, null, "@Headers annotation is empty.", new Object[0]);
                }
                this.f118470s = c(strArrValue);
                return;
            }
            if (annotation instanceof vd.l) {
                if (this.f118467p) {
                    throw x.n(this.f118453b, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f118468q = true;
            } else if (annotation instanceof vd.e) {
                if (this.f118468q) {
                    throw x.n(this.f118453b, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f118467p = true;
            }
        }

        @tb.h
        private o<?> f(int i10, Type type, @tb.h Annotation[] annotationArr, boolean z10) {
            o<?> oVar;
            if (annotationArr != null) {
                oVar = null;
                for (Annotation annotation : annotationArr) {
                    o<?> oVarG = g(i10, type, annotationArr, annotation);
                    if (oVarG != null) {
                        if (oVar != null) {
                            throw x.o(this.f118453b, i10, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        oVar = oVarG;
                    }
                }
            } else {
                oVar = null;
            }
            if (oVar != null) {
                return oVar;
            }
            if (z10) {
                try {
                    if (x.h(type) == Continuation.class) {
                        this.f118474w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw x.o(this.f118453b, i10, "No Retrofit annotation found.", new Object[0]);
        }

        @tb.h
        private o<?> g(int i10, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof vd.y) {
                j(i10, type);
                if (this.f118464m) {
                    throw x.o(this.f118453b, i10, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f118460i) {
                    throw x.o(this.f118453b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f118461j) {
                    throw x.o(this.f118453b, i10, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f118462k) {
                    throw x.o(this.f118453b, i10, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f118463l) {
                    throw x.o(this.f118453b, i10, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f118469r != null) {
                    throw x.o(this.f118453b, i10, "@Url cannot be used with @%s URL", this.f118465n);
                }
                this.f118464m = true;
                if (type == okhttp3.v.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new o.p(this.f118453b, i10);
                }
                throw x.o(this.f118453b, i10, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof vd.s) {
                j(i10, type);
                if (this.f118461j) {
                    throw x.o(this.f118453b, i10, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f118462k) {
                    throw x.o(this.f118453b, i10, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f118463l) {
                    throw x.o(this.f118453b, i10, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f118464m) {
                    throw x.o(this.f118453b, i10, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f118469r == null) {
                    throw x.o(this.f118453b, i10, "@Path can only be used with relative url on @%s", this.f118465n);
                }
                this.f118460i = true;
                vd.s sVar = (vd.s) annotation;
                String strValue = sVar.value();
                i(i10, strValue);
                return new o.k(this.f118453b, i10, strValue, this.f118452a.o(type, annotationArr), sVar.encoded());
            }
            if (annotation instanceof vd.t) {
                j(i10, type);
                vd.t tVar = (vd.t) annotation;
                String strValue2 = tVar.value();
                boolean zEncoded = tVar.encoded();
                Class<?> clsH = x.h(type);
                this.f118461j = true;
                if (!Iterable.class.isAssignableFrom(clsH)) {
                    if (!clsH.isArray()) {
                        return new o.l(strValue2, this.f118452a.o(type, annotationArr), zEncoded);
                    }
                    return new o.b();
                }
                if (type instanceof ParameterizedType) {
                    return new o.a();
                }
                throw x.o(this.f118453b, i10, clsH.getSimpleName() + " must include generic type (e.g., " + clsH.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vd.v) {
                j(i10, type);
                boolean zEncoded2 = ((vd.v) annotation).encoded();
                Class<?> clsH2 = x.h(type);
                this.f118462k = true;
                if (!Iterable.class.isAssignableFrom(clsH2)) {
                    if (!clsH2.isArray()) {
                        return new o.n(this.f118452a.o(type, annotationArr), zEncoded2);
                    }
                    return new o.b();
                }
                if (type instanceof ParameterizedType) {
                    return new o.a();
                }
                throw x.o(this.f118453b, i10, clsH2.getSimpleName() + " must include generic type (e.g., " + clsH2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vd.u) {
                j(i10, type);
                Class<?> clsH3 = x.h(type);
                this.f118463l = true;
                if (!Map.class.isAssignableFrom(clsH3)) {
                    throw x.o(this.f118453b, i10, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeI = x.i(type, clsH3, Map.class);
                if (!(typeI instanceof ParameterizedType)) {
                    throw x.o(this.f118453b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeI;
                Type typeG = x.g(0, parameterizedType);
                if (String.class == typeG) {
                    return new o.m(this.f118453b, i10, this.f118452a.o(x.g(1, parameterizedType), annotationArr), ((vd.u) annotation).encoded());
                }
                throw x.o(this.f118453b, i10, "@QueryMap keys must be of type String: " + typeG, new Object[0]);
            }
            if (annotation instanceof vd.i) {
                j(i10, type);
                String strValue3 = ((vd.i) annotation).value();
                Class<?> clsH4 = x.h(type);
                if (!Iterable.class.isAssignableFrom(clsH4)) {
                    if (!clsH4.isArray()) {
                        return new o.f(strValue3, this.f118452a.o(type, annotationArr));
                    }
                    return new o.b();
                }
                if (type instanceof ParameterizedType) {
                    return new o.a();
                }
                throw x.o(this.f118453b, i10, clsH4.getSimpleName() + " must include generic type (e.g., " + clsH4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vd.j) {
                if (type == okhttp3.u.class) {
                    return new o.h(this.f118453b, i10);
                }
                j(i10, type);
                Class<?> clsH5 = x.h(type);
                if (!Map.class.isAssignableFrom(clsH5)) {
                    throw x.o(this.f118453b, i10, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type typeI2 = x.i(type, clsH5, Map.class);
                if (!(typeI2 instanceof ParameterizedType)) {
                    throw x.o(this.f118453b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeI2;
                Type typeG2 = x.g(0, parameterizedType2);
                if (String.class == typeG2) {
                    return new o.g(this.f118453b, i10, this.f118452a.o(x.g(1, parameterizedType2), annotationArr));
                }
                throw x.o(this.f118453b, i10, "@HeaderMap keys must be of type String: " + typeG2, new Object[0]);
            }
            if (annotation instanceof vd.c) {
                j(i10, type);
                if (!this.f118467p) {
                    throw x.o(this.f118453b, i10, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                vd.c cVar = (vd.c) annotation;
                String strValue4 = cVar.value();
                boolean zEncoded3 = cVar.encoded();
                this.f118457f = true;
                Class<?> clsH6 = x.h(type);
                if (!Iterable.class.isAssignableFrom(clsH6)) {
                    if (!clsH6.isArray()) {
                        return new o.d(strValue4, this.f118452a.o(type, annotationArr), zEncoded3);
                    }
                    return new o.b();
                }
                if (type instanceof ParameterizedType) {
                    return new o.a();
                }
                throw x.o(this.f118453b, i10, clsH6.getSimpleName() + " must include generic type (e.g., " + clsH6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof vd.d) {
                j(i10, type);
                if (!this.f118467p) {
                    throw x.o(this.f118453b, i10, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> clsH7 = x.h(type);
                if (!Map.class.isAssignableFrom(clsH7)) {
                    throw x.o(this.f118453b, i10, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeI3 = x.i(type, clsH7, Map.class);
                if (!(typeI3 instanceof ParameterizedType)) {
                    throw x.o(this.f118453b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeI3;
                Type typeG3 = x.g(0, parameterizedType3);
                if (String.class == typeG3) {
                    f fVarO = this.f118452a.o(x.g(1, parameterizedType3), annotationArr);
                    this.f118457f = true;
                    return new o.e(this.f118453b, i10, fVarO, ((vd.d) annotation).encoded());
                }
                throw x.o(this.f118453b, i10, "@FieldMap keys must be of type String: " + typeG3, new Object[0]);
            }
            if (!(annotation instanceof vd.q)) {
                if (annotation instanceof vd.r) {
                    j(i10, type);
                    if (!this.f118468q) {
                        throw x.o(this.f118453b, i10, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                    }
                    this.f118458g = true;
                    Class<?> clsH8 = x.h(type);
                    if (!Map.class.isAssignableFrom(clsH8)) {
                        throw x.o(this.f118453b, i10, "@PartMap parameter type must be Map.", new Object[0]);
                    }
                    Type typeI4 = x.i(type, clsH8, Map.class);
                    if (!(typeI4 instanceof ParameterizedType)) {
                        throw x.o(this.f118453b, i10, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    ParameterizedType parameterizedType4 = (ParameterizedType) typeI4;
                    Type typeG4 = x.g(0, parameterizedType4);
                    if (String.class != typeG4) {
                        throw x.o(this.f118453b, i10, "@PartMap keys must be of type String: " + typeG4, new Object[0]);
                    }
                    Type typeG5 = x.g(1, parameterizedType4);
                    if (y.c.class.isAssignableFrom(x.h(typeG5))) {
                        throw x.o(this.f118453b, i10, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new o.j(this.f118453b, i10, this.f118452a.k(null, typeG5, annotationArr, this.f118454c), ((vd.r) annotation).encoding());
                }
                if (annotation instanceof vd.a) {
                    j(i10, type);
                    if (this.f118467p || this.f118468q) {
                        throw x.o(this.f118453b, i10, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                    }
                    if (this.f118459h) {
                        throw x.o(this.f118453b, i10, "Multiple @Body method annotations found.", new Object[0]);
                    }
                    try {
                        f fVarK = this.f118452a.k(null, type, annotationArr, this.f118454c);
                        this.f118459h = true;
                        return new o.c(this.f118453b, i10, fVarK);
                    } catch (RuntimeException e10) {
                        throw x.p(this.f118453b, e10, i10, "Unable to create @Body converter for %s", type);
                    }
                }
                if (!(annotation instanceof vd.x)) {
                    return null;
                }
                j(i10, type);
                Class<?> clsH9 = x.h(type);
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    o<?> oVar = this.f118473v[i11];
                    if ((oVar instanceof o.q) && ((o.q) oVar).f118418a.equals(clsH9)) {
                        throw x.o(this.f118453b, i10, "@Tag type " + clsH9.getName() + " is duplicate of parameter #" + (i11 + 1) + " and would always overwrite its value.", new Object[0]);
                    }
                }
                return new o.q(clsH9);
            }
            j(i10, type);
            if (!this.f118468q) {
                throw x.o(this.f118453b, i10, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            vd.q qVar = (vd.q) annotation;
            this.f118458g = true;
            String strValue5 = qVar.value();
            Class<?> clsH10 = x.h(type);
            if (strValue5.isEmpty()) {
                if (!Iterable.class.isAssignableFrom(clsH10)) {
                    if (!clsH10.isArray()) {
                        if (y.c.class.isAssignableFrom(clsH10)) {
                            return o.C1310o.f118415a;
                        }
                        throw x.o(this.f118453b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (!y.c.class.isAssignableFrom(clsH10.getComponentType())) {
                        throw x.o(this.f118453b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    o.C1310o c1310o = o.C1310o.f118415a;
                    c1310o.getClass();
                    return new o.b();
                }
                if (type instanceof ParameterizedType) {
                    if (!y.c.class.isAssignableFrom(x.h(x.g(0, (ParameterizedType) type)))) {
                        throw x.o(this.f118453b, i10, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    o.C1310o c1310o2 = o.C1310o.f118415a;
                    c1310o2.getClass();
                    return new o.a();
                }
                throw x.o(this.f118453b, i10, clsH10.getSimpleName() + " must include generic type (e.g., " + clsH10.getSimpleName() + "<String>)", new Object[0]);
            }
            okhttp3.u uVarJ = okhttp3.u.f115627b.j("Content-Disposition", android.support.v4.media.d.a("form-data; name=\"", strValue5, "\""), "Content-Transfer-Encoding", qVar.encoding());
            if (!Iterable.class.isAssignableFrom(clsH10)) {
                if (!clsH10.isArray()) {
                    if (y.c.class.isAssignableFrom(clsH10)) {
                        throw x.o(this.f118453b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new o.i(this.f118453b, i10, uVarJ, this.f118452a.k(null, type, annotationArr, this.f118454c));
                }
                Class<?> clsA = a(clsH10.getComponentType());
                if (y.c.class.isAssignableFrom(clsA)) {
                    throw x.o(this.f118453b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new o.b();
            }
            if (type instanceof ParameterizedType) {
                Type typeG6 = x.g(0, (ParameterizedType) type);
                if (y.c.class.isAssignableFrom(x.h(typeG6))) {
                    throw x.o(this.f118453b, i10, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                return new o.a();
            }
            throw x.o(this.f118453b, i10, clsH10.getSimpleName() + " must include generic type (e.g., " + clsH10.getSimpleName() + "<String>)", new Object[0]);
        }

        static Set<String> h(String str) {
            Matcher matcher = f118450y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        private void i(int i10, String str) {
            if (!f118451z.matcher(str).matches()) {
                throw x.o(this.f118453b, i10, "@Path parameter name must match %s. Found: %s", f118450y.pattern(), str);
            }
            if (!this.f118472u.contains(str)) {
                throw x.o(this.f118453b, i10, "URL \"%s\" does not contain \"{%s}\".", this.f118469r, str);
            }
        }

        private void j(int i10, Type type) {
            if (x.j(type)) {
                throw x.o(this.f118453b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        r b() {
            for (Annotation annotation : this.f118454c) {
                e(annotation);
            }
            if (this.f118465n == null) {
                throw x.n(this.f118453b, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f118466o) {
                if (this.f118468q) {
                    throw x.n(this.f118453b, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f118467p) {
                    throw x.n(this.f118453b, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f118455d.length;
            this.f118473v = new o[length];
            int i10 = length - 1;
            int i11 = 0;
            while (i11 < length) {
                this.f118473v[i11] = f(i11, this.f118456e[i11], this.f118455d[i11], i11 == i10);
                i11++;
            }
            if (this.f118469r == null && !this.f118464m) {
                throw x.n(this.f118453b, null, "Missing either @%s URL or @Url parameter.", this.f118465n);
            }
            boolean z10 = this.f118467p;
            if (!z10 && !this.f118468q && !this.f118466o && this.f118459h) {
                throw x.n(this.f118453b, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z10 && !this.f118457f) {
                throw x.n(this.f118453b, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f118468q || this.f118458g) {
                return new r(this);
            }
            throw x.n(this.f118453b, null, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    r(a aVar) {
        this.f118438a = aVar.f118453b;
        this.f118439b = aVar.f118452a.f118480c;
        this.f118440c = aVar.f118465n;
        this.f118441d = aVar.f118469r;
        this.f118442e = aVar.f118470s;
        this.f118443f = aVar.f118471t;
        this.f118444g = aVar.f118466o;
        this.f118445h = aVar.f118467p;
        this.f118446i = aVar.f118468q;
        this.f118447j = aVar.f118473v;
        this.f118448k = aVar.f118474w;
    }

    static r b(t tVar, Method method) {
        return new a(tVar, method).b();
    }

    d0 a(Object[] objArr) throws IOException {
        o<?>[] oVarArr = this.f118447j;
        int length = objArr.length;
        if (length != oVarArr.length) {
            throw new IllegalArgumentException(android.support.v4.media.b.a(o3.a("Argument count (", length, ") doesn't match expected count ("), oVarArr.length, ")"));
        }
        q qVar = new q(this.f118440c, this.f118439b, this.f118441d, this.f118442e, this.f118443f, this.f118444g, this.f118445h, this.f118446i);
        if (this.f118448k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            oVarArr[i10].a(qVar, objArr[i10]);
        }
        return qVar.k().z(k.class, new k(this.f118438a, arrayList)).b();
    }
}