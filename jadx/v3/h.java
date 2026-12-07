package v3;

import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SupportSQLiteQueryBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n*\u00060\u0006j\u0002`\u00072\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\n*\u00060\u0006j\u0002`\u00072\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00002\u0010\u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0017\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0016\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u001bJ\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010'R \u0010\u000e\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\"\u0010\u0016\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010+R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0018\u0010 \u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%¨\u0006,"}, d2 = {"Lv3/h;", "", "", "table", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "name", "clause", "", "a", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V", "", "columns", "b", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)V", "f", "()Lv3/h;", "d", "([Ljava/lang/String;)Lv3/h;", "selection", "bindArgs", "k", "(Ljava/lang/String;[Ljava/lang/Object;)Lv3/h;", "groupBy", "g", "(Ljava/lang/String;)Lv3/h;", "having", "h", "orderBy", "j", "limit", "i", "Lv3/g;", "e", "()Lv3/g;", "Ljava/lang/String;", "", "Z", "distinct", "c", "[Ljava/lang/String;", "[Ljava/lang/Object;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSupportSQLiteQueryBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportSQLiteQueryBuilder.android.kt\nandroidx/sqlite/db/SupportSQLiteQueryBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    public static final a f119231j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f119232k = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f119233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f119234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private String[] f119235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private String f119236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private Object[] f119237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private String f119238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private String f119239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private String f119240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private String f119241i;

    /* JADX INFO: compiled from: SupportSQLiteQueryBuilder.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lv3/h$a;", "", "<init>", "()V", "", "tableName", "Lv3/h;", "a", "(Ljava/lang/String;)Lv3/h;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "limitPattern", "Ljava/util/regex/Pattern;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @l
        public final h a(@l String tableName) {
            Intrinsics.p(tableName, "tableName");
            return new h(tableName, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ h(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private final void a(StringBuilder sb2, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        sb2.append(str);
        sb2.append(str2);
    }

    private final void b(StringBuilder sb2, String[] strArr) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(' ');
    }

    @JvmStatic
    @l
    public static final h c(@l String str) {
        return f119231j.a(str);
    }

    @l
    public final h d(@m String[] strArr) {
        this.f119235c = strArr;
        return this;
    }

    @l
    public final g e() {
        String str;
        String str2 = this.f119238f;
        if ((str2 == null || str2.length() == 0) && (str = this.f119239g) != null && str.length() != 0) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        StringBuilder sbA = androidx.fragment.app.a.a(120, "SELECT ");
        if (this.f119234b) {
            sbA.append("DISTINCT ");
        }
        String[] strArr = this.f119235c;
        if (strArr == null || strArr.length == 0) {
            sbA.append("* ");
        } else {
            Intrinsics.m(strArr);
            b(sbA, strArr);
        }
        sbA.append("FROM ");
        sbA.append(this.f119233a);
        a(sbA, " WHERE ", this.f119236d);
        a(sbA, " GROUP BY ", this.f119238f);
        a(sbA, " HAVING ", this.f119239g);
        a(sbA, " ORDER BY ", this.f119240h);
        a(sbA, " LIMIT ", this.f119241i);
        return new b(sbA.toString(), this.f119237e);
    }

    @l
    public final h f() {
        this.f119234b = true;
        return this;
    }

    @l
    public final h g(@m String str) {
        this.f119238f = str;
        return this;
    }

    @l
    public final h h(@m String str) {
        this.f119239g = str;
        return this;
    }

    @l
    public final h i(@l String limit) {
        Intrinsics.p(limit, "limit");
        boolean zMatches = f119232k.matcher(limit).matches();
        if (limit.length() != 0 && !zMatches) {
            throw new IllegalArgumentException("invalid LIMIT clauses:".concat(limit).toString());
        }
        this.f119241i = limit;
        return this;
    }

    @l
    public final h j(@m String str) {
        this.f119240h = str;
        return this;
    }

    @l
    public final h k(@m String str, @m Object[] objArr) {
        this.f119236d = str;
        this.f119237e = objArr;
        return this;
    }

    private h(String str) {
        this.f119233a = str;
    }
}