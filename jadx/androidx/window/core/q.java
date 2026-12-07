package androidx.window.core;

import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Version.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Landroidx/window/core/q;", "", "", "major", "minor", "patch", "", "description", "<init>", "(IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "other", "g", "(Landroidx/window/core/q;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "j", "b", "k", "c", "l", "d", "Ljava/lang/String;", "i", "Ljava/math/BigInteger;", "e", "Lkotlin/Lazy;", "h", "()Ljava/math/BigInteger;", "bigInteger", "f", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q implements Comparable<q> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final q f64320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final q f64321j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f64326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Lazy f64327e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f64322k = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f64317f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final q f64318g = new q(0, 0, 0, "");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final q f64319h = new q(0, 1, 0, "");

    /* JADX INFO: compiled from: Version.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/window/core/q$a;", "", "<init>", "()V", "", "versionString", "Landroidx/window/core/q;", "e", "(Ljava/lang/String;)Landroidx/window/core/q;", "UNKNOWN", "Landroidx/window/core/q;", "b", "()Landroidx/window/core/q;", "VERSION_0_1", "c", "VERSION_1_0", "d", "CURRENT", "a", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final q a() {
            return q.f64321j;
        }

        @qd.l
        public final q b() {
            return q.f64318g;
        }

        @qd.l
        public final q c() {
            return q.f64319h;
        }

        @qd.l
        public final q d() {
            return q.f64320i;
        }

        @JvmStatic
        @qd.m
        public final q e(@qd.m String str) {
            String strGroup;
            if (str != null && !StringsKt.O3(str)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                    int i10 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 != null) {
                        int i11 = Integer.parseInt(strGroup2);
                        String strGroup3 = matcher.group(3);
                        if (strGroup3 != null) {
                            int i12 = Integer.parseInt(strGroup3);
                            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
                            Intrinsics.m(strGroup4);
                            return new q(i10, i11, i12, strGroup4, null);
                        }
                    }
                }
            }
            return null;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        q qVar = new q(1, 0, 0, "");
        f64320i = qVar;
        f64321j = qVar;
    }

    public /* synthetic */ q(int i10, int i11, int i12, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigInteger f(q qVar) {
        return BigInteger.valueOf(qVar.f64323a).shiftLeft(32).or(BigInteger.valueOf(qVar.f64324b)).shiftLeft(32).or(BigInteger.valueOf(qVar.f64325c));
    }

    private final BigInteger h() {
        Object value = this.f64327e.getValue();
        Intrinsics.o(value, "getValue(...)");
        return (BigInteger) value;
    }

    @JvmStatic
    @qd.m
    public static final q m(@qd.m String str) {
        return f64317f.e(str);
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f64323a == qVar.f64323a && this.f64324b == qVar.f64324b && this.f64325c == qVar.f64325c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(@qd.l q other) {
        Intrinsics.p(other, "other");
        return h().compareTo(other.h());
    }

    public int hashCode() {
        return ((((527 + this.f64323a) * 31) + this.f64324b) * 31) + this.f64325c;
    }

    @qd.l
    public final String i() {
        return this.f64326d;
    }

    public final int j() {
        return this.f64323a;
    }

    public final int k() {
        return this.f64324b;
    }

    public final int l() {
        return this.f64325c;
    }

    @qd.l
    public String toString() {
        String str;
        if (StringsKt.O3(this.f64326d)) {
            str = "";
        } else {
            str = "-" + this.f64326d;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f64323a);
        sb2.append(org.apache.commons.io.j.f116242a);
        sb2.append(this.f64324b);
        sb2.append(org.apache.commons.io.j.f116242a);
        return android.support.v4.media.b.a(sb2, this.f64325c, str);
    }

    private q(int i10, int i11, int i12, String str) {
        this.f64323a = i10;
        this.f64324b = i11;
        this.f64325c = i12;
        this.f64326d = str;
        this.f64327e = LazyKt.c(new Function0() { // from class: androidx.window.core.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q.f(this.f64316a);
            }
        });
    }
}