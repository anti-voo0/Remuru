package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/h80;", "", "", "value", "d", "(I)I", "", "i", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "g", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@af
public final class h80 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f22464b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f22465c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f22466d = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22467a;

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/h80$a;", "", "<init>", "()V", "Landroidx/compose/material3/h80;", "Hour", "I", "a", "()I", "Minute", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return h80.f22465c;
        }

        public final int b() {
            return h80.f22466d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ h80(int i10) {
        this.f22467a = i10;
    }

    public static final /* synthetic */ h80 c(int i10) {
        return new h80(i10);
    }

    private static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof h80) && i10 == ((h80) obj).f22467a;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String i(int i10) {
        return i10 == f22465c ? "Hour" : i10 == f22466d ? "Minute" : "";
    }

    public boolean equals(Object obj) {
        return e(this.f22467a, obj);
    }

    public final int g() {
        return this.f22467a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f22467a);
    }

    public final /* synthetic */ int j() {
        return this.f22467a;
    }

    @qd.l
    public String toString() {
        return i(this.f22467a);
    }
}