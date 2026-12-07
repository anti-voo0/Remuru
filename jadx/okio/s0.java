package okio;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\f\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002H\u0087\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\rJ\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010#H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,R\u0013\u0010.\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010\u0019R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020/8F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00107\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00109\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b8\u00106R\u0013\u0010=\u001a\u0004\u0018\u00010:8G¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b>\u0010,R\u0011\u0010@\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b@\u0010)R\u0013\u0010B\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\bA\u0010\u0019R\u0011\u0010D\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bC\u00106¨\u0006F"}, d2 = {"Lokio/s0;", "", "Lokio/o;", "bytes", "<init>", "(Lokio/o;)V", "", "child", "s", "(Ljava/lang/String;)Lokio/s0;", "u", "(Lokio/o;)Lokio/s0;", "w", "(Lokio/s0;)Lokio/s0;", "", "normalize", "t", "(Ljava/lang/String;Z)Lokio/s0;", "v", "(Lokio/o;Z)Lokio/s0;", "x", "(Lokio/s0;Z)Lokio/s0;", "other", "r", "p", "()Lokio/s0;", "Ljava/io/File;", "B", "()Ljava/io/File;", "Ljava/nio/file/Path;", "C", "()Ljava/nio/file/Path;", "", "a", "(Lokio/s0;)I", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lokio/o;", "h", "()Lokio/o;", "i", "root", "", "j", "()Ljava/util/List;", "segments", "k", "segmentsBytes", "l", "()Z", "isAbsolute", "m", "isRelative", "", "D", "()Ljava/lang/Character;", "volumeLetter", "o", "nameBytes", "name", "q", "parent", "n", "isRoot", "b", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nokio/Path\n+ 2 Path.kt\nokio/internal/-Path\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n45#2,3:133\n53#2,28:136\n59#2,22:168\n112#2:190\n117#2:191\n122#2,6:192\n139#2,5:198\n149#2:203\n154#2,25:204\n194#2:229\n199#2,11:230\n204#2,6:241\n199#2,11:247\n204#2,6:258\n228#2,41:264\n273#2:305\n287#2:306\n292#2:307\n297#2:308\n302#2:309\n1549#3:164\n1620#3,3:165\n*S KotlinDebug\n*F\n+ 1 Path.kt\nokio/Path\n*L\n44#1:133,3\n47#1:136,28\n50#1:168,22\n53#1:190\n56#1:191\n60#1:192,6\n64#1:198,5\n68#1:203\n72#1:204,25\n75#1:229\n78#1:230,11\n81#1:241,6\n87#1:247,11\n90#1:258,6\n95#1:264,41\n97#1:305\n104#1:306\n106#1:307\n108#1:308\n110#1:309\n47#1:164\n47#1:165,3\n*E\n"})
public final class s0 implements Comparable<s0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f115928b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final String f115929c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o f115930a;

    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u0007*\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u0007*\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokio/s0$a;", "", "<init>", "()V", "", "", "normalize", "Lokio/s0;", "d", "(Ljava/lang/String;Z)Lokio/s0;", "Ljava/io/File;", "b", "(Ljava/io/File;Z)Lokio/s0;", "Ljava/nio/file/Path;", "f", "(Ljava/nio/file/Path;Z)Lokio/s0;", "DIRECTORY_SEPARATOR", "Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ s0 g(a aVar, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.b(file, z10);
        }

        public static /* synthetic */ s0 h(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.d(str, z10);
        }

        public static /* synthetic */ s0 i(a aVar, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.f(path, z10);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 a(@qd.l File file) {
            Intrinsics.p(file, "<this>");
            return b(file, false);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 b(@qd.l File file, boolean z10) {
            Intrinsics.p(file, "<this>");
            String string = file.toString();
            Intrinsics.o(string, "toString(...)");
            return okio.internal.e.B(string, z10);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 c(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            return d(str, false);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 d(@qd.l String str, boolean z10) {
            Intrinsics.p(str, "<this>");
            return okio.internal.e.B(str, z10);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 e(@qd.l Path path) {
            Intrinsics.p(path, "<this>");
            return f(path, false);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        @JvmOverloads
        public final s0 f(@qd.l Path path, boolean z10) {
            Intrinsics.p(path, "<this>");
            return d(path.toString(), z10);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        String separator = File.separator;
        Intrinsics.o(separator, "separator");
        f115929c = separator;
    }

    public s0(@qd.l o bytes) {
        Intrinsics.p(bytes, "bytes");
        this.f115930a = bytes;
    }

    public static /* synthetic */ s0 A(s0 s0Var, s0 s0Var2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return s0Var.x(s0Var2, z10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 b(@qd.l File file) {
        return f115928b.a(file);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 c(@qd.l File file, boolean z10) {
        return f115928b.b(file, z10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 d(@qd.l String str) {
        return f115928b.c(str);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 e(@qd.l String str, boolean z10) {
        return f115928b.d(str, z10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 f(@qd.l Path path) {
        return f115928b.e(path);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    @JvmOverloads
    public static final s0 g(@qd.l Path path, boolean z10) {
        return f115928b.f(path, z10);
    }

    public static /* synthetic */ s0 y(s0 s0Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return s0Var.t(str, z10);
    }

    public static /* synthetic */ s0 z(s0 s0Var, o oVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return s0Var.v(oVar, z10);
    }

    @qd.l
    public final File B() {
        return new File(this.f115930a.s0());
    }

    @qd.l
    public final Path C() {
        Path path = Paths.get(this.f115930a.s0(), new String[0]);
        Intrinsics.o(path, "get(...)");
        return path;
    }

    @qd.m
    @JvmName(name = "volumeLetter")
    public final Character D() {
        if (o.D(this.f115930a, okio.internal.e.f115805a, 0, 2, null) != -1 || this.f115930a.s() < 2 || this.f115930a.G(1) != 58) {
            return null;
        }
        char cG = (char) this.f115930a.G(0);
        if (('a' > cG || cG >= '{') && ('A' > cG || cG >= '[')) {
            return null;
        }
        return Character.valueOf(cG);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l s0 other) {
        Intrinsics.p(other, "other");
        return this.f115930a.compareTo(other.f115930a);
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof s0) && Intrinsics.g(((s0) obj).f115930a, this.f115930a);
    }

    @qd.l
    public final o h() {
        return this.f115930a;
    }

    public int hashCode() {
        return this.f115930a.hashCode();
    }

    @qd.m
    public final s0 i() {
        int iM = okio.internal.e.M(this);
        if (iM == -1) {
            return null;
        }
        return new s0(this.f115930a.i0(0, iM));
    }

    @qd.l
    public final List<String> j() {
        ArrayList arrayList = new ArrayList();
        int iM = okio.internal.e.M(this);
        int i10 = 0;
        if (iM == -1) {
            iM = 0;
        } else if (iM < this.f115930a.s() && this.f115930a.G(iM) == 92) {
            iM++;
        }
        int iS = this.f115930a.s();
        int i11 = iM;
        while (iM < iS) {
            if (this.f115930a.G(iM) == 47 || this.f115930a.G(iM) == 92) {
                arrayList.add(this.f115930a.i0(i11, iM));
                i11 = iM + 1;
            }
            iM++;
        }
        if (i11 < this.f115930a.s()) {
            o oVar = this.f115930a;
            arrayList.add(oVar.i0(i11, oVar.s()));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((o) obj).s0());
        }
        return arrayList2;
    }

    @qd.l
    public final List<o> k() {
        ArrayList arrayList = new ArrayList();
        int iM = okio.internal.e.M(this);
        if (iM == -1) {
            iM = 0;
        } else if (iM < this.f115930a.s() && this.f115930a.G(iM) == 92) {
            iM++;
        }
        int iS = this.f115930a.s();
        int i10 = iM;
        while (iM < iS) {
            if (this.f115930a.G(iM) == 47 || this.f115930a.G(iM) == 92) {
                arrayList.add(this.f115930a.i0(i10, iM));
                i10 = iM + 1;
            }
            iM++;
        }
        if (i10 < this.f115930a.s()) {
            o oVar = this.f115930a;
            arrayList.add(oVar.i0(i10, oVar.s()));
        }
        return arrayList;
    }

    public final boolean l() {
        return okio.internal.e.M(this) != -1;
    }

    public final boolean m() {
        return okio.internal.e.M(this) == -1;
    }

    public final boolean n() {
        return okio.internal.e.M(this) == this.f115930a.s();
    }

    @qd.l
    @JvmName(name = "name")
    public final String name() {
        return o().s0();
    }

    @qd.l
    @JvmName(name = "nameBytes")
    public final o o() {
        int I = okio.internal.e.I(this);
        return I != -1 ? o.j0(this.f115930a, I + 1, 0, 2, null) : (D() == null || this.f115930a.s() != 2) ? this.f115930a : o.f115906f;
    }

    @qd.l
    public final s0 p() {
        a aVar = f115928b;
        String strS0 = this.f115930a.s0();
        aVar.getClass();
        return okio.internal.e.B(strS0, true);
    }

    @qd.m
    @JvmName(name = "parent")
    public final s0 q() {
        if (Intrinsics.g(this.f115930a, okio.internal.e.f115808d) || Intrinsics.g(this.f115930a, okio.internal.e.f115805a) || Intrinsics.g(this.f115930a, okio.internal.e.f115806b) || okio.internal.e.L(this)) {
            return null;
        }
        int I = okio.internal.e.I(this);
        if (I == 2 && D() != null) {
            if (this.f115930a.s() == 3) {
                return null;
            }
            return new s0(o.j0(this.f115930a, 0, 3, 1, null));
        }
        if (I == 1 && this.f115930a.c0(okio.internal.e.f115806b)) {
            return null;
        }
        if (I != -1 || D() == null) {
            return I == -1 ? new s0(okio.internal.e.f115808d) : I == 0 ? new s0(o.j0(this.f115930a, 0, 1, 1, null)) : new s0(o.j0(this.f115930a, 0, I, 1, null));
        }
        if (this.f115930a.s() == 2) {
            return null;
        }
        return new s0(o.j0(this.f115930a, 0, 2, 1, null));
    }

    @qd.l
    public final s0 r(@qd.l s0 other) {
        Intrinsics.p(other, "other");
        if (!Intrinsics.g(i(), other.i())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + other).toString());
        }
        ArrayList arrayList = (ArrayList) k();
        ArrayList arrayList2 = (ArrayList) other.k();
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        int i10 = 0;
        while (i10 < iMin && Intrinsics.g(arrayList.get(i10), arrayList2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && this.f115930a.s() == other.f115930a.s()) {
            return a.h(f115928b, ".", false, 1, null);
        }
        if (arrayList2.subList(i10, arrayList2.size()).indexOf(okio.internal.e.f115809e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + other).toString());
        }
        if (Intrinsics.g(other.f115930a, okio.internal.e.f115808d)) {
            return this;
        }
        l lVar = new l();
        o oVarK = okio.internal.e.K(other);
        if (oVarK == null && (oVarK = okio.internal.e.K(this)) == null) {
            oVarK = okio.internal.e.Q(f115929c);
        }
        int size = arrayList2.size();
        for (int i11 = i10; i11 < size; i11++) {
            lVar.k0(okio.internal.e.f115809e);
            lVar.k0(oVarK);
        }
        int size2 = arrayList.size();
        while (i10 < size2) {
            lVar.k0((o) arrayList.get(i10));
            lVar.k0(oVarK);
            i10++;
        }
        return okio.internal.e.O(lVar, false);
    }

    @qd.l
    @JvmName(name = "resolve")
    public final s0 s(@qd.l String child) {
        Intrinsics.p(child, "child");
        l lVar = new l();
        lVar.h1(child);
        return okio.internal.e.x(this, okio.internal.e.O(lVar, false), false);
    }

    @qd.l
    public final s0 t(@qd.l String child, boolean z10) {
        Intrinsics.p(child, "child");
        l lVar = new l();
        lVar.h1(child);
        return okio.internal.e.x(this, okio.internal.e.O(lVar, false), z10);
    }

    @qd.l
    public String toString() {
        return this.f115930a.s0();
    }

    @qd.l
    @JvmName(name = "resolve")
    public final s0 u(@qd.l o child) {
        Intrinsics.p(child, "child");
        l lVar = new l();
        lVar.k0(child);
        return okio.internal.e.x(this, okio.internal.e.O(lVar, false), false);
    }

    @qd.l
    public final s0 v(@qd.l o child, boolean z10) {
        Intrinsics.p(child, "child");
        l lVar = new l();
        lVar.k0(child);
        return okio.internal.e.x(this, okio.internal.e.O(lVar, false), z10);
    }

    @qd.l
    @JvmName(name = "resolve")
    public final s0 w(@qd.l s0 child) {
        Intrinsics.p(child, "child");
        return okio.internal.e.x(this, child, false);
    }

    @qd.l
    public final s0 x(@qd.l s0 child, boolean z10) {
        Intrinsics.p(child, "child");
        return okio.internal.e.x(this, child, z10);
    }
}