package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/ig;", "", "", "value", "f", "(I)I", "", "j", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class ig {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f22928b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f22929c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f22930d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f22931e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f22932f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22933a;

    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/ig$a;", "", "<init>", "()V", "Landroidx/compose/material3/ig;", "Start", "I", "d", "()I", "Center", "a", "End", "b", "EndOverlay", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return ig.f22930d;
        }

        public final int b() {
            return ig.f22931e;
        }

        public final int c() {
            return ig.f22932f;
        }

        public final int d() {
            return ig.f22929c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ ig(int i10) {
        this.f22933a = i10;
    }

    public static final /* synthetic */ ig e(int i10) {
        return new ig(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof ig) && i10 == ((ig) obj).f22933a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String j(int i10) {
        return i10 == f22929c ? "FabPosition.Start" : i10 == f22930d ? "FabPosition.Center" : i10 == f22931e ? "FabPosition.End" : "FabPosition.EndOverlay";
    }

    public boolean equals(Object obj) {
        return g(this.f22933a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f22933a);
    }

    public final /* synthetic */ int k() {
        return this.f22933a;
    }

    @qd.l
    public String toString() {
        return j(this.f22933a);
    }
}