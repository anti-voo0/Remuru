package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Dp.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\n\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0087\n¢\u0006\u0004\b\u000b\u0010\bJ\u0018\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fH\u0087\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u000f\u0010\bJ\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0087\n¢\u0006\u0004\b\u0010\u0010\bJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\fH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0000H\u0097\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\""}, d2 = {"Landroidx/compose/ui/unit/i;", "", "", "value", "g", "(F)F", "other", "p", "(FF)F", "o", "t", "i", "", "j", "(FI)F", "h", "q", "r", "f", "(FF)I", "", "s", "(F)Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "m", "()F", "b", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nDp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,440:1\n107#2:441\n*S KotlinDebug\n*F\n+ 1 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n79#1:441\n*E\n"})
public final class i implements Comparable<i> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37235b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f37236c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f37237d = Float.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f37238e = Float.NaN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37239a;

    /* JADX INFO: compiled from: Dp.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/unit/i$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "Hairline", "F", "a", "()F", "b", "Infinity", "c", "d", "Unspecified", "e", "f", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @a9
        public static /* synthetic */ void d() {
        }

        @a9
        public static /* synthetic */ void f() {
        }

        public final float a() {
            return i.f37236c;
        }

        public final float c() {
            return i.f37237d;
        }

        public final float e() {
            return i.f37238e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ i(float f10) {
        this.f37239a = f10;
    }

    public static final /* synthetic */ i d(float f10) {
        return new i(f10);
    }

    @a9
    public static int f(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return 0;
        }
        return Float.compare(f10, f11);
    }

    public static float g(float f10) {
        return f10;
    }

    @a9
    public static final float h(float f10, float f11) {
        return f10 / f11;
    }

    @a9
    public static final float i(float f10, float f11) {
        return f10 / f11;
    }

    @a9
    public static final float j(float f10, int i10) {
        return f10 / i10;
    }

    public static boolean k(float f10, Object obj) {
        return (obj instanceof i) && Float.compare(f10, ((i) obj).f37239a) == 0;
    }

    public static final boolean l(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int n(float f10) {
        return Float.hashCode(f10);
    }

    @a9
    public static final float o(float f10, float f11) {
        return f10 - f11;
    }

    @a9
    public static final float p(float f10, float f11) {
        return f10 + f11;
    }

    @a9
    public static final float q(float f10, float f11) {
        return f10 * f11;
    }

    @a9
    public static final float r(float f10, int i10) {
        return f10 * i10;
    }

    @a9
    @qd.l
    public static String s(float f10) {
        if (Float.isNaN(f10)) {
            return "Dp.Unspecified";
        }
        return f10 + ".dp";
    }

    @a9
    public static final float t(float f10) {
        return -f10;
    }

    @Override // java.lang.Comparable
    public int compareTo(i iVar) {
        return f(this.f37239a, iVar.f37239a);
    }

    @a9
    public int e(float f10) {
        return f(this.f37239a, f10);
    }

    public boolean equals(Object obj) {
        return k(this.f37239a, obj);
    }

    public int hashCode() {
        return Float.hashCode(this.f37239a);
    }

    public final float m() {
        return this.f37239a;
    }

    @a9
    @qd.l
    public String toString() {
        return s(this.f37239a);
    }

    public final /* synthetic */ float u() {
        return this.f37239a;
    }
}