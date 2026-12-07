package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/oj;", "", "", "lines", "g", "(I)I", "other", "f", "(II)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
final class oj implements Comparable<oj> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f25658b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f25659c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f25660d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f25661e = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25662a;

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0080\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/oj$a;", "", "<init>", "()V", "", "hasOverline", "hasSupporting", "isSupportingMultiline", "Landroidx/compose/material3/oj;", "d", "(ZZZ)I", "OneLine", "I", "a", "()I", "TwoLine", "c", "ThreeLine", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return oj.f25659c;
        }

        public final int b() {
            return oj.f25661e;
        }

        public final int c() {
            return oj.f25660d;
        }

        public final int d(boolean z10, boolean z11, boolean z12) {
            return ((z10 && z11) || z12) ? oj.f25661e : (z10 || z11) ? oj.f25660d : oj.f25659c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ oj(int i10) {
        this.f25662a = i10;
    }

    public static final /* synthetic */ oj d(int i10) {
        return new oj(i10);
    }

    public static int f(int i10, int i11) {
        return Intrinsics.t(i10, i11);
    }

    private static int g(int i10) {
        return i10;
    }

    public static boolean h(int i10, Object obj) {
        return (obj instanceof oj) && i10 == ((oj) obj).f25662a;
    }

    public static final boolean i(int i10, int i11) {
        return i10 == i11;
    }

    public static int j(int i10) {
        return Integer.hashCode(i10);
    }

    public static String k(int i10) {
        return androidx.compose.animation.core.z.a("ListItemType(lines=", i10, ')');
    }

    @Override // java.lang.Comparable
    public int compareTo(oj ojVar) {
        return Intrinsics.t(this.f25662a, ojVar.f25662a);
    }

    public int e(int i10) {
        return Intrinsics.t(this.f25662a, i10);
    }

    public boolean equals(Object obj) {
        return h(this.f25662a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f25662a);
    }

    public final /* synthetic */ int l() {
        return this.f25662a;
    }

    public String toString() {
        return k(this.f25662a);
    }
}