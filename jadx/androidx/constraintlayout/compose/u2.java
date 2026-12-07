package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B'\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0088\u0001\f\u0092\u0001\u00020\u000b¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/u2;", "", "", "position", "rows", "columns", "c", "(III)Ljava/lang/String;", "size", "b", "(II)Ljava/lang/String;", "", "description", "d", "(Ljava/lang/String;)Ljava/lang/String;", "i", "h", "(Ljava/lang/String;)I", "other", "", "e", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38410a;

    private /* synthetic */ u2(String str) {
        this.f38410a = str;
    }

    public static final /* synthetic */ u2 a(String str) {
        return new u2(str);
    }

    @qd.l
    public static String b(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 1) int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(':');
        sb2.append(i11);
        return sb2.toString();
    }

    @qd.l
    public static String c(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 1) int i11, @androidx.annotation.g0(from = 1) int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(':');
        sb2.append(i11);
        sb2.append('x');
        sb2.append(i12);
        return sb2.toString();
    }

    @qd.l
    public static String d(@qd.l String str) {
        return str;
    }

    public static boolean e(String str, Object obj) {
        return (obj instanceof u2) && Intrinsics.g(str, ((u2) obj).f38410a);
    }

    public static final boolean f(String str, String str2) {
        return Intrinsics.g(str, str2);
    }

    public static int h(String str) {
        return str.hashCode();
    }

    public static String i(String str) {
        return a0.c.a("Span(description=", str, ')');
    }

    public boolean equals(Object obj) {
        return e(this.f38410a, obj);
    }

    @qd.l
    public final String g() {
        return this.f38410a;
    }

    public int hashCode() {
        return this.f38410a.hashCode();
    }

    public final /* synthetic */ String j() {
        return this.f38410a;
    }

    public String toString() {
        return i(this.f38410a);
    }
}