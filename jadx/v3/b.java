package v3;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SimpleSQLiteQuery.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Lv3/b;", "Lv3/g;", "", "query", "", "", "bindArgs", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;)V", "(Ljava/lang/String;)V", "Lv3/f;", "statement", "", "c", "(Lv3/f;)V", "a", "Ljava/lang/String;", "b", "[Ljava/lang/Object;", "()Ljava/lang/String;", "sql", "", "()I", "argCount", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f119209c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f119210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final Object[] f119211b;

    /* JADX INFO: compiled from: SimpleSQLiteQuery.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lv3/b$a;", "", "<init>", "()V", "Lv3/f;", "statement", "", "index", "arg", "", "a", "(Lv3/f;ILjava/lang/Object;)V", "", "bindArgs", "b", "(Lv3/f;[Ljava/lang/Object;)V", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        private final void a(f fVar, int i10, Object obj) {
            if (obj == null) {
                fVar.M(i10);
                return;
            }
            if (obj instanceof byte[]) {
                fVar.J(i10, (byte[]) obj);
                return;
            }
            if (obj instanceof Float) {
                fVar.S(i10, ((Number) obj).floatValue());
                return;
            }
            if (obj instanceof Double) {
                fVar.S(i10, ((Number) obj).doubleValue());
                return;
            }
            if (obj instanceof Long) {
                fVar.G(i10, ((Number) obj).longValue());
                return;
            }
            if (obj instanceof Integer) {
                fVar.G(i10, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof Short) {
                fVar.G(i10, ((Number) obj).shortValue());
                return;
            }
            if (obj instanceof Byte) {
                fVar.G(i10, ((Number) obj).byteValue());
                return;
            }
            if (obj instanceof String) {
                fVar.E1(i10, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                fVar.G(i10, ((Boolean) obj).booleanValue() ? 1L : 0L);
                return;
            }
            throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
        }

        @JvmStatic
        public final void b(@l f statement, @m Object[] objArr) {
            Intrinsics.p(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                a(statement, i10, obj);
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b(@l String query, @m Object[] objArr) {
        Intrinsics.p(query, "query");
        this.f119210a = query;
        this.f119211b = objArr;
    }

    @JvmStatic
    public static final void d(@l f fVar, @m Object[] objArr) {
        f119209c.b(fVar, objArr);
    }

    @Override // v3.g
    public int a() {
        Object[] objArr = this.f119211b;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    @Override // v3.g
    @l
    public String b() {
        return this.f119210a;
    }

    @Override // v3.g
    public void c(@l f statement) {
        Intrinsics.p(statement, "statement");
        f119209c.b(statement, this.f119211b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@l String query) {
        this(query, null);
        Intrinsics.p(query, "query");
    }
}