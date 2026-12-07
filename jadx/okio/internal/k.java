package okio.internal;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.a1;
import okio.c1;
import okio.h0;
import okio.m0;
import okio.s0;
import okio.t;
import okio.u;
import okio.v;

/* JADX INFO: compiled from: ResourceFileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001?B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020/2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020/2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00101J\u001f\u00107\u001a\u00020/2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00108R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R-\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00110\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010;\u001a\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lokio/internal/k;", "Lokio/v;", "Ljava/lang/ClassLoader;", "classLoader", "", "indexEagerly", "systemFileSystem", "<init>", "(Ljava/lang/ClassLoader;ZLokio/v;)V", "Lokio/s0;", "path", "R", "(Lokio/s0;)Lokio/s0;", "", "W", "(Lokio/s0;)Ljava/lang/String;", "", "Lkotlin/Pair;", "T", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "U", "(Ljava/net/URL;)Lkotlin/Pair;", "V", "h", "dir", "y", "(Lokio/s0;)Ljava/util/List;", "z", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "Lokio/u;", "E", "(Lokio/s0;)Lokio/u;", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "e", "", "n", "(Lokio/s0;Z)V", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "r", "p", "Ljava/lang/ClassLoader;", "f", "Lokio/v;", "Lkotlin/Lazy;", "S", "()Ljava/util/List;", "roots", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResourceFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n766#2:216\n857#2,2:217\n1549#2:219\n1620#2,3:220\n766#2:223\n857#2,2:224\n1549#2:226\n1620#2,3:227\n1603#2,9:230\n1855#2:239\n1856#2:241\n1612#2:242\n1603#2,9:243\n1855#2:252\n1856#2:254\n1612#2:255\n1#3:240\n1#3:253\n*S KotlinDebug\n*F\n+ 1 ResourceFileSystem.kt\nokio/internal/ResourceFileSystem\n*L\n75#1:216\n75#1:217,2\n76#1:219\n76#1:220,3\n91#1:223\n91#1:224,2\n92#1:226\n92#1:227,3\n178#1:230,9\n178#1:239\n178#1:241\n178#1:242\n179#1:243,9\n179#1:252\n179#1:254\n179#1:255\n178#1:240\n179#1:253\n*E\n"})
public final class k extends v {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final a f115816h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final s0 f115817i = s0.a.h(s0.f115928b, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ClassLoader f115818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v f115819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f115820g;

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lokio/internal/k$a;", "", "<init>", "()V", "Lokio/s0;", "path", "", "c", "(Lokio/s0;)Z", "base", "d", "(Lokio/s0;Lokio/s0;)Lokio/s0;", "ROOT", "Lokio/s0;", "b", "()Lokio/s0;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(s0 s0Var) {
            return !StringsKt.a2(s0Var.name(), ".class", true);
        }

        @qd.l
        public final s0 b() {
            return k.f115817i;
        }

        @qd.l
        public final s0 d(@qd.l s0 s0Var, @qd.l s0 base) {
            Intrinsics.p(s0Var, "<this>");
            Intrinsics.p(base, "base");
            return k.f115817i.s(StringsKt.y2(StringsKt.x4(s0Var.toString(), base.toString()), org.apache.commons.io.m.f116259c, '/', false, 4, null));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lkotlin/Pair;", "Lokio/v;", "Lokio/s0;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function0<List<? extends Pair<? extends v, ? extends s0>>> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<Pair<v, s0>> invoke() {
            k kVar = k.this;
            return kVar.T(kVar.f115818e);
        }
    }

    /* JADX INFO: compiled from: ResourceFileSystem.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokio/internal/l;", "entry", "", "d", "(Lokio/internal/l;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function1<l, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f115822b = new c(1);

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@qd.l l entry) {
            Intrinsics.p(entry, "entry");
            return Boolean.valueOf(k.f115816h.c(entry.b()));
        }
    }

    public /* synthetic */ k(ClassLoader classLoader, boolean z10, v vVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? v.f115970b : vVar);
    }

    private final s0 R(s0 s0Var) {
        return f115817i.x(s0Var, true);
    }

    private final List<Pair<v, s0>> S() {
        return (List) this.f115820g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Pair<v, s0>> T(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources("");
        Intrinsics.o(resources, "getResources(...)");
        ArrayList list = Collections.list(resources);
        Intrinsics.o(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = list.get(i11);
            i11++;
            URL url = (URL) obj;
            Intrinsics.m(url);
            Pair<v, s0> pairU = U(url);
            if (pairU != null) {
                arrayList.add(pairU);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        Intrinsics.o(resources2, "getResources(...)");
        ArrayList list2 = Collections.list(resources2);
        Intrinsics.o(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        while (i10 < size2) {
            Object obj2 = list2.get(i10);
            i10++;
            URL url2 = (URL) obj2;
            Intrinsics.m(url2);
            Pair<v, s0> pairV = V(url2);
            if (pairV != null) {
                arrayList2.add(pairV);
            }
        }
        return CollectionsKt.I4(arrayList, arrayList2);
    }

    private final Pair<v, s0> U(URL url) {
        if (Intrinsics.g(url.getProtocol(), "file")) {
            return new Pair<>(this.f115819f, s0.a.g(s0.f115928b, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    private final Pair<v, s0> V(URL url) {
        int iY3;
        String string = url.toString();
        Intrinsics.o(string, "toString(...)");
        if (!StringsKt.J2(string, "jar:file:", false, 2, null) || (iY3 = StringsKt.Y3(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        s0.a aVar = s0.f115928b;
        String strSubstring = string.substring(4, iY3);
        Intrinsics.o(strSubstring, "substring(...)");
        return new Pair<>(m.f(s0.a.g(aVar, new File(URI.create(strSubstring)), false, 1, null), this.f115819f, c.f115822b), f115817i);
    }

    private final String W(s0 s0Var) {
        return R(s0Var).r(f115817i).toString();
    }

    @Override // okio.v
    @qd.m
    public u E(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        if (!f115816h.c(path)) {
            return null;
        }
        String strW = W(path);
        for (Pair<v, s0> pair : S()) {
            u uVarE = ((v) pair.a()).E(((s0) pair.b()).s(strW));
            if (uVarE != null) {
                return uVarE;
            }
        }
        return null;
    }

    @Override // okio.v
    @qd.l
    public t F(@qd.l s0 file) throws FileNotFoundException {
        Intrinsics.p(file, "file");
        if (!f115816h.c(file)) {
            throw new FileNotFoundException(h0.a("file not found: ", file));
        }
        String strW = W(file);
        for (Pair<v, s0> pair : S()) {
            try {
                return ((v) pair.a()).F(((s0) pair.b()).s(strW));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException(h0.a("file not found: ", file));
    }

    @Override // okio.v
    @qd.l
    public t H(@qd.l s0 file, boolean z10, boolean z11) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException("resources are not writable");
    }

    @Override // okio.v
    @qd.l
    public a1 K(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    @qd.l
    public c1 M(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        if (!f115816h.c(file)) {
            throw new FileNotFoundException(h0.a("file not found: ", file));
        }
        s0 s0Var = f115817i;
        URL resource = this.f115818e.getResource(s0.A(s0Var, file, false, 2, null).r(s0Var).toString());
        if (resource == null) {
            throw new FileNotFoundException(h0.a("file not found: ", file));
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.o(inputStream, "getInputStream(...)");
        return m0.u(inputStream);
    }

    @Override // okio.v
    @qd.l
    public a1 e(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    public void g(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    @qd.l
    public s0 h(@qd.l s0 path) {
        Intrinsics.p(path, "path");
        return f115817i.x(path, true);
    }

    @Override // okio.v
    public void n(@qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    public void p(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    public void r(@qd.l s0 path, boolean z10) throws IOException {
        Intrinsics.p(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // okio.v
    @qd.l
    public List<s0> y(@qd.l s0 dir) throws FileNotFoundException {
        Intrinsics.p(dir, "dir");
        String strW = W(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair<v, s0> pair : S()) {
            v vVar = (v) pair.a();
            s0 s0Var = (s0) pair.b();
            try {
                List<s0> listY = vVar.y(s0Var.s(strW));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listY) {
                    if (f115816h.c((s0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    arrayList2.add(f115816h.d((s0) obj2, s0Var));
                }
                CollectionsKt.s0(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return CollectionsKt.a6(linkedHashSet);
        }
        throw new FileNotFoundException(h0.a("file not found: ", dir));
    }

    @Override // okio.v
    @qd.m
    public List<s0> z(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        String strW = W(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Pair<v, s0>> it = S().iterator();
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            Pair<v, s0> next = it.next();
            v vVar = (v) next.a();
            s0 s0Var = (s0) next.b();
            List<s0> listZ = vVar.z(s0Var.s(strW));
            if (listZ != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listZ) {
                    if (f115816h.c((s0) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.d0(arrayList2, 10));
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList2.get(i10);
                    i10++;
                    arrayList3.add(f115816h.d((s0) obj2, s0Var));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                CollectionsKt.s0(linkedHashSet, arrayList);
                z10 = true;
            }
        }
        if (z10) {
            return CollectionsKt.a6(linkedHashSet);
        }
        return null;
    }

    public k(@qd.l ClassLoader classLoader, boolean z10, @qd.l v systemFileSystem) {
        Intrinsics.p(classLoader, "classLoader");
        Intrinsics.p(systemFileSystem, "systemFileSystem");
        this.f115818e = classLoader;
        this.f115819f = systemFileSystem;
        this.f115820g = LazyKt.c(new b());
        if (z10) {
            S().size();
        }
    }
}