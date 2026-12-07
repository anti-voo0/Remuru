package net.time4j.android.spi;

import android.content.Context;
import android.text.format.DateFormat;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import net.time4j.engine.s;
import net.time4j.format.a0;
import net.time4j.format.o;
import net.time4j.format.w;
import net.time4j.format.z;
import net.time4j.tz.r;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidResourceLoader extends net.time4j.base.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map<Class<?>, Iterable<?>> f112583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Set<String> f112584j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f112585f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private net.time4j.android.b f112586g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<net.time4j.format.f> f112587h = Collections.EMPTY_LIST;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f112588a;

        static {
            int[] iArr = new int[net.time4j.format.e.values().length];
            f112588a = iArr;
            try {
                iArr[net.time4j.format.e.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f112588a[net.time4j.format.e.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f112588a[net.time4j.format.e.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class b implements ec.c {
        private b() {
        }

        private ec.c a() {
            return c.f112590a;
        }

        private String c(String str) {
            StringBuilder sb2 = new StringBuilder();
            int length = str.length();
            int i10 = 0;
            while (i10 < length) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\'') {
                    sb2.append(cCharAt);
                    while (true) {
                        i10++;
                        if (i10 >= length) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i10);
                        if (cCharAt2 == '\'') {
                            sb2.append(cCharAt2);
                            int i11 = i10 + 1;
                            if (i11 >= length || str.charAt(i11) != '\'') {
                                break;
                            }
                            i10 = i11;
                        }
                        sb2.append(cCharAt2);
                    }
                } else if (cCharAt == 'h') {
                    sb2.append('H');
                } else if (cCharAt != 'a') {
                    sb2.append(cCharAt);
                }
                i10++;
            }
            return sb2.toString();
        }

        @Override // net.time4j.format.f
        public String b(net.time4j.format.e eVar, Locale locale) {
            return j(eVar, locale, false);
        }

        @Override // net.time4j.format.f
        public String g(net.time4j.format.e eVar, Locale locale) {
            return c.f112590a.g(eVar, locale);
        }

        @Override // ec.c
        public String j(net.time4j.format.e eVar, Locale locale, boolean z10) {
            String strJ = c.f112590a.j(eVar, locale, z10);
            if (Locale.getDefault().equals(locale)) {
                net.time4j.format.e eVar2 = net.time4j.format.e.SHORT;
                boolean z11 = (eVar != eVar2 ? c.f112590a.j(eVar2, locale, false) : strJ).indexOf(97) == -1;
                boolean zIs24HourFormat = DateFormat.is24HourFormat(AndroidResourceLoader.this.f112585f);
                if (zIs24HourFormat != z11) {
                    if (zIs24HourFormat) {
                        return c(strJ).replace("  ", " ").trim();
                    }
                    String str = locale.getLanguage().equals("en") ? "b" : "B";
                    int i10 = a.f112588a[eVar.ordinal()];
                    return i10 != 1 ? i10 != 2 ? i10 != 3 ? "h:mm ".concat(str) : "h:mm:ss ".concat(str) : android.support.v4.media.d.a("h:mm:ss ", str, " z") : android.support.v4.media.d.a("h:mm:ss ", str, " zzzz");
                }
            }
            return strJ;
        }

        @Override // net.time4j.format.f
        public String m(Locale locale) {
            return c.f112590a.m(locale);
        }

        @Override // net.time4j.format.f
        public String n(net.time4j.format.e eVar, net.time4j.format.e eVar2, Locale locale) {
            return c.f112590a.n(eVar, eVar2, locale);
        }

        /* synthetic */ b(AndroidResourceLoader androidResourceLoader, a aVar) {
            this();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final net.time4j.i18n.c f112590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<net.time4j.format.i> f112591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Iterable<a0> f112592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Iterable<w> f112593d;

        static {
            net.time4j.i18n.c cVar = new net.time4j.i18n.c();
            f112590a = cVar;
            f112591b = Collections.singleton(net.time4j.i18n.f.f114028d);
            f112592c = Collections.singletonList(new net.time4j.i18n.i());
            f112593d = Collections.unmodifiableList(Arrays.asList(cVar, new net.time4j.calendar.service.d()));
        }

        private c() {
        }
    }

    private static final class d implements Iterable<s> {
        private d() {
        }

        @Override // java.lang.Iterable
        public Iterator<s> iterator() {
            return l.f112595b.iterator();
        }

        d(a aVar) {
        }
    }

    private static final class e implements Iterable<net.time4j.scale.c> {
        private e() {
        }

        @Override // java.lang.Iterable
        public Iterator<net.time4j.scale.c> iterator() {
            return m.f112598c.iterator();
        }

        e(a aVar) {
        }
    }

    private static final class f implements Iterable<net.time4j.format.i> {
        private f() {
        }

        @Override // java.lang.Iterable
        public Iterator<net.time4j.format.i> iterator() {
            return c.f112591b.iterator();
        }

        f(a aVar) {
        }
    }

    private static final class g implements Iterable<o> {
        private g() {
        }

        @Override // java.lang.Iterable
        public Iterator<o> iterator() {
            return l.f112594a.iterator();
        }

        g(a aVar) {
        }
    }

    private static final class h implements Iterable<w> {
        private h() {
        }

        @Override // java.lang.Iterable
        public Iterator<w> iterator() {
            return c.f112593d.iterator();
        }

        h(a aVar) {
        }
    }

    private static final class i implements Iterable<a0> {
        private i() {
        }

        @Override // java.lang.Iterable
        public Iterator<a0> iterator() {
            return c.f112592c.iterator();
        }

        i(a aVar) {
        }
    }

    private static final class j implements Iterable<net.time4j.tz.s> {
        private j() {
        }

        @Override // java.lang.Iterable
        public Iterator<net.time4j.tz.s> iterator() {
            return m.f112597b.iterator();
        }

        j(a aVar) {
        }
    }

    private static final class k implements Iterable<r> {
        private k() {
        }

        @Override // java.lang.Iterable
        public Iterator<r> iterator() {
            return m.f112596a.iterator();
        }

        k(a aVar) {
        }
    }

    private static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterable<o> f112594a = Collections.singleton(new net.time4j.i18n.a());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<s> f112595b = Arrays.asList(new net.time4j.i18n.b(), new net.time4j.calendar.service.f());

        private l() {
        }
    }

    private static final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterable<r> f112596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<net.time4j.tz.s> f112597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Iterable<net.time4j.scale.c> f112598c;

        static {
            net.time4j.scale.c cVar;
            Set setSingleton = Collections.singleton(new net.time4j.tz.spi.a());
            f112596a = setSingleton;
            f112597b = Collections.singleton(new net.time4j.tz.spi.d());
            Iterator it = setSingleton.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar = null;
                    break;
                }
                r rVar = (r) it.next();
                if (rVar instanceof net.time4j.scale.c) {
                    cVar = (net.time4j.scale.c) net.time4j.scale.c.class.cast(rVar);
                    break;
                }
            }
            if (cVar == null) {
                f112598c = Collections.EMPTY_LIST;
            } else {
                f112598c = Collections.singleton(cVar);
            }
        }

        private m() {
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(w.class, new h());
        map.put(r.class, new k());
        map.put(net.time4j.tz.s.class, new j());
        map.put(net.time4j.scale.c.class, new e());
        map.put(s.class, new d());
        map.put(net.time4j.format.i.class, new f());
        map.put(o.class, new g());
        map.put(z.class, Collections.singleton(new net.time4j.i18n.h()));
        map.put(a0.class, new i());
        map.put(net.time4j.scale.e.class, Collections.singleton(new net.time4j.android.spi.a()));
        f112583i = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        hashSet.add("i18n");
        hashSet.add("calendar");
        hashSet.add("olson");
        hashSet.add("tzdata");
        f112584j = Collections.unmodifiableSet(hashSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T i(Object obj) {
        return obj;
    }

    @Override // net.time4j.base.d
    public InputStream e(URI uri, boolean z10) {
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isAbsolute()) {
                URLConnection uRLConnectionOpenConnection = uri.toURL().openConnection();
                uRLConnectionOpenConnection.setUseCaches(false);
                return uRLConnectionOpenConnection.getInputStream();
            }
            net.time4j.android.b bVar = this.f112586g;
            if (bVar != null) {
                return bVar.a(uri.toString());
            }
            Context context = this.f112585f;
            if (context != null) {
                return context.getAssets().open(uri.toString());
            }
            throw new IllegalStateException("'ApplicationStarter.initialize(context)' must be called first at app start.");
        } catch (IOException | RuntimeException unused) {
            return null;
        }
    }

    @Override // net.time4j.base.d
    public URI f(String str, Class<?> cls, String str2) {
        try {
            if (!f112584j.contains(str)) {
                URL resource = cls.getClassLoader().getResource(str2);
                if (resource != null) {
                    return resource.toURI();
                }
                return null;
            }
            return new URI("net/time4j/" + str + '/' + str2);
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    @Override // net.time4j.base.d
    public <S> Iterable<S> g(Class<S> cls) {
        Iterable<S> iterable = (Iterable) f112583i.get(cls);
        if (iterable == null) {
            if (cls != net.time4j.format.f.class) {
                return ServiceLoader.load(cls, cls.getClassLoader());
            }
            iterable = this.f112587h;
        }
        return iterable;
    }

    public void j(Context context, net.time4j.android.b bVar) {
        if (context == null) {
            throw new NullPointerException("Missing Android-context.");
        }
        this.f112585f = context;
        this.f112586g = bVar;
        this.f112587h = Collections.singletonList(new b(this, null));
    }
}