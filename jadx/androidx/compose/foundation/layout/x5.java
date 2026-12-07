package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u000fB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/x5;", "", "", "bits", "b", "(I)I", "", "f", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@n2
@SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridFlow\n+ 2 Grid.kt\nandroidx/compose/foundation/layout/GridFlow$Companion\n*L\n1#1,2182:1\n428#2:2183\n433#2:2184\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridFlow\n*L\n438#1:2183\n439#1:2184\n*E\n"})
public final class x5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f10657b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10658a;

    /* JADX INFO: compiled from: Grid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\b\u001a\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u000b\u001a\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\t\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/x5$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/x5;", "c", "()I", "d", "Row", "a", "b", "Column", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @n2
        public static /* synthetic */ void b() {
        }

        @n2
        public static /* synthetic */ void d() {
        }

        public final int a() {
            return 1;
        }

        public final int c() {
            return 0;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @PublishedApi
    private /* synthetic */ x5(int i10) {
        this.f10658a = i10;
    }

    public static final /* synthetic */ x5 a(int i10) {
        return new x5(i10);
    }

    @PublishedApi
    public static int b(int i10) {
        return i10;
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof x5) && i10 == ((x5) obj).f10658a;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int e(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String f(int i10) {
        return i10 == 0 ? "Row" : i10 == 1 ? "Column" : androidx.compose.animation.core.z.a("GridFlow(", i10, ')');
    }

    public boolean equals(Object obj) {
        return c(this.f10658a, obj);
    }

    public final /* synthetic */ int g() {
        return this.f10658a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f10658a);
    }

    @qd.l
    public String toString() {
        return f(this.f10658a);
    }
}