package v;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MediaType.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0013"}, d2 = {"Lv/a;", "", "", "representation", "<init>", "(Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "f", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119168c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f119174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final C1323a f119167b = new C1323a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final a f119169d = new a("text/*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final a f119170e = new a("text/plain");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private static final a f119171f = new a("text/html");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final a f119172g = new a("image/*");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final a f119173h = new a("*/*");

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaType.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lv/a$a;", "", "<init>", "()V", "Lv/a;", "Text", "Lv/a;", "e", "()Lv/a;", "PlainText", "d", "HtmlText", "b", "Image", "c", "All", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C1323a {
        private C1323a() {
        }

        @l
        public final a a() {
            return a.f119173h;
        }

        @l
        public final a b() {
            return a.f119171f;
        }

        @l
        public final a c() {
            return a.f119172g;
        }

        @l
        public final a d() {
            return a.f119170e;
        }

        @l
        public final a e() {
            return a.f119169d;
        }

        public C1323a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(@l String str) {
        this.f119174a = str;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Intrinsics.g(this.f119174a, ((a) obj).f119174a);
        }
        return false;
    }

    @l
    public final String f() {
        return this.f119174a;
    }

    public int hashCode() {
        return this.f119174a.hashCode();
    }

    @l
    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("MediaType(representation='"), this.f119174a, "')");
    }
}