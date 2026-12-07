package androidx.room;

import android.annotation.SuppressLint;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomSQLiteQuery.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002,0B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\"J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u000eJ\u0015\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00105\u001a\u0002028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00103\u0012\u0004\b4\u0010\u000eR\u001a\u0010:\u001a\u0002068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u0012\u0004\b9\u0010\u000eR\"\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u0012\u0004\b>\u0010\u000eR\"\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0;8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010@\u0012\u0004\bA\u0010\u000eR\u001a\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b)\u0010D\u0012\u0004\bE\u0010\u000eR$\u0010H\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bG\u0010-\u001a\u0004\b,\u0010/R\u0014\u0010J\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010I¨\u0006K"}, d2 = {"Landroidx/room/j2;", "Lv3/g;", "Lv3/f;", "", "capacity", "<init>", "(I)V", "", "query", "initArgCount", "", "u", "(Ljava/lang/String;I)V", "release", "()V", "Landroidx/room/h2;", "v", "()Landroidx/room/h2;", "statement", "c", "(Lv3/f;)V", "Lu3/f;", "f", "(Lu3/f;)V", "index", "M", "", "value", "G", "(IJ)V", "", "S", "(ID)V", "E1", "(ILjava/lang/String;)V", "X2", "", "J", "(I[B)V", "close", "other", "g", "(Landroidx/room/j2;)V", "j0", "a", "I", "o", "()I", "b", "Ljava/lang/String;", "", "[J", "r", "longBindings", "", "d", "[D", "p", "doubleBindings", "", "e", "[Ljava/lang/String;", "t", "stringBindings", "[[B", "k", "blobBindings", "", "[I", "i", "bindingTypes", "h", "argCount", "()Ljava/lang/String;", "sql", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"WrongConstant"})
public final class j2 implements v3.g, v3.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f62380j = 15;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f62381k = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f62383m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f62384n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f62385o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f62386p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f62387q = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.m1
    private final int f62388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private volatile String f62389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public final long[] f62390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public final double[] f62391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public final String[] f62392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public final byte[][] f62393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final int[] f62394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f62395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final b f62379i = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final TreeMap<Integer, j2> f62382l = new TreeMap<>();

    /* JADX INFO: compiled from: RoomSQLiteQuery.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/j2$a;", "", "<init>", "()V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: RoomSQLiteQuery.android.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0011\u001a\u00020\u000b8\u0006X\u0087T¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0003R\u001a\u0010\u0014\u001a\u00020\u000b8\u0006X\u0087T¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u0012\u0004\b\u0015\u0010\u0003R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u0019\u0010\u0003R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Landroidx/room/j2$b;", "", "<init>", "()V", "Lv3/g;", "supportSQLiteQuery", "Landroidx/room/j2;", "b", "(Lv3/g;)Landroidx/room/j2;", "", "query", "", "argumentCount", "a", "(Ljava/lang/String;I)Landroidx/room/j2;", "", "f", "POOL_LIMIT", "I", "d", "DESIRED_POOL_SIZE", "c", "Ljava/util/TreeMap;", "queryPool", "Ljava/util/TreeMap;", "e", "NULL", "LONG", "DOUBLE", "STRING", "BLOB", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: compiled from: RoomSQLiteQuery.android.kt */
        @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"androidx/room/j2$b$a", "Lv3/f;", "", "index", "", "M", "(I)V", "", "value", "G", "(IJ)V", "", "S", "(ID)V", "", "E1", "(ILjava/lang/String;)V", "", "J", "(I[B)V", "j0", "()V", "close", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements v3.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ j2 f62396a;

            a(j2 j2Var) {
                this.f62396a = j2Var;
            }

            @Override // v3.f
            public void E1(int i10, String value) {
                Intrinsics.p(value, "value");
                this.f62396a.E1(i10, value);
            }

            @Override // v3.f
            public void G(int i10, long j10) {
                this.f62396a.G(i10, j10);
            }

            @Override // v3.f
            public void J(int i10, byte[] value) {
                Intrinsics.p(value, "value");
                this.f62396a.J(i10, value);
            }

            @Override // v3.f
            public void M(int i10) {
                this.f62396a.M(i10);
            }

            @Override // v3.f
            public void S(int i10, double d10) {
                this.f62396a.S(i10, d10);
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f62396a.getClass();
            }

            @Override // v3.f
            public void j0() {
                this.f62396a.j0();
            }
        }

        private b() {
        }

        @androidx.annotation.m1
        public static /* synthetic */ void c() {
        }

        @androidx.annotation.m1
        public static /* synthetic */ void d() {
        }

        @androidx.annotation.m1
        public static /* synthetic */ void e() {
        }

        @JvmStatic
        @qd.l
        public final j2 a(@qd.l String query, int i10) {
            Intrinsics.p(query, "query");
            TreeMap<Integer, j2> treeMap = j2.f62382l;
            synchronized (treeMap) {
                Map.Entry<Integer, j2> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry != null) {
                    treeMap.remove(entryCeilingEntry.getKey());
                    j2 value = entryCeilingEntry.getValue();
                    value.u(query, i10);
                    return value;
                }
                Unit unit = Unit.f107790a;
                j2 j2Var = new j2(i10, null);
                j2Var.u(query, i10);
                return j2Var;
            }
        }

        @JvmStatic
        @qd.l
        public final j2 b(@qd.l v3.g supportSQLiteQuery) {
            Intrinsics.p(supportSQLiteQuery, "supportSQLiteQuery");
            j2 j2VarA = a(supportSQLiteQuery.b(), supportSQLiteQuery.a());
            supportSQLiteQuery.c(new a(j2VarA));
            return j2VarA;
        }

        public final void f() {
            TreeMap<Integer, j2> treeMap = j2.f62382l;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            Intrinsics.o(it, "iterator(...)");
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i10;
            }
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ j2(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @JvmStatic
    @qd.l
    public static final j2 e(@qd.l String str, int i10) {
        return f62379i.a(str, i10);
    }

    @JvmStatic
    @qd.l
    public static final j2 h(@qd.l v3.g gVar) {
        return f62379i.b(gVar);
    }

    private static /* synthetic */ void i() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void k() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void p() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void r() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(j2 j2Var, u3.f it) {
        Intrinsics.p(it, "it");
        j2Var.f(it);
        return Unit.f107790a;
    }

    @Override // v3.f
    public void E1(int i10, @qd.l String value) {
        Intrinsics.p(value, "value");
        this.f62394g[i10] = 4;
        this.f62392e[i10] = value;
    }

    @Override // v3.f
    public void G(int i10, long j10) {
        this.f62394g[i10] = 2;
        this.f62390c[i10] = j10;
    }

    @Override // v3.f
    public void J(int i10, @qd.l byte[] value) {
        Intrinsics.p(value, "value");
        this.f62394g[i10] = 5;
        this.f62393f[i10] = value;
    }

    @Override // v3.f
    public void M(int i10) {
        this.f62394g[i10] = 1;
    }

    @Override // v3.f
    public void S(int i10, double d10) {
        this.f62394g[i10] = 3;
        this.f62391d[i10] = d10;
    }

    public final void X2(int i10, @qd.l String value) {
        Intrinsics.p(value, "value");
        E1(i10, value);
    }

    @Override // v3.g
    public int a() {
        return this.f62395h;
    }

    @Override // v3.g
    @qd.l
    public String b() {
        String str = this.f62389b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // v3.g
    public void c(@qd.l v3.f statement) {
        Intrinsics.p(statement, "statement");
        int i10 = this.f62395h;
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f62394g[i11];
            if (i12 == 1) {
                statement.M(i11);
            } else if (i12 == 2) {
                statement.G(i11, this.f62390c[i11]);
            } else if (i12 == 3) {
                statement.S(i11, this.f62391d[i11]);
            } else if (i12 == 4) {
                String str = this.f62392e[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.E1(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f62393f[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.J(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final void f(@qd.l u3.f statement) {
        Intrinsics.p(statement, "statement");
        int i10 = this.f62395h;
        if (1 > i10) {
            return;
        }
        int i11 = 1;
        while (true) {
            int i12 = this.f62394g[i11];
            if (i12 == 1) {
                statement.M(i11);
            } else if (i12 == 2) {
                statement.G(i11, this.f62390c[i11]);
            } else if (i12 == 3) {
                statement.S(i11, this.f62391d[i11]);
            } else if (i12 == 4) {
                String str = this.f62392e[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.X2(i11, str);
            } else if (i12 == 5) {
                byte[] bArr = this.f62393f[i11];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.J(i11, bArr);
            }
            if (i11 == i10) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void g(@qd.l j2 other) {
        Intrinsics.p(other, "other");
        int i10 = other.f62395h + 1;
        System.arraycopy(other.f62394g, 0, this.f62394g, 0, i10);
        System.arraycopy(other.f62390c, 0, this.f62390c, 0, i10);
        System.arraycopy(other.f62392e, 0, this.f62392e, 0, i10);
        System.arraycopy(other.f62393f, 0, this.f62393f, 0, i10);
        System.arraycopy(other.f62391d, 0, this.f62391d, 0, i10);
    }

    @Override // v3.f
    public void j0() {
        ArraysKt.T1(this.f62394g, 1, 0, 0, 6, null);
        ArraysKt.V1(this.f62392e, null, 0, 0, 6, null);
        ArraysKt.V1(this.f62393f, null, 0, 0, 6, null);
        this.f62389b = null;
    }

    public final int o() {
        return this.f62388a;
    }

    public final void release() {
        TreeMap<Integer, j2> treeMap = f62382l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f62388a), this);
            f62379i.f();
            Unit unit = Unit.f107790a;
        }
    }

    public final void u(@qd.l String query, int i10) {
        Intrinsics.p(query, "query");
        this.f62389b = query;
        this.f62395h = i10;
    }

    @qd.l
    public final h2 v() {
        return new h2(b(), new Function1() { // from class: androidx.room.i2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j2.x(this.f62345a, (u3.f) obj);
            }
        });
    }

    private j2(int i10) {
        this.f62388a = i10;
        int i11 = i10 + 1;
        this.f62394g = new int[i11];
        this.f62390c = new long[i11];
        this.f62391d = new double[i11];
        this.f62392e = new String[i11];
        this.f62393f = new byte[i11][];
    }
}