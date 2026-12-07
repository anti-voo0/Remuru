package androidx.compose.ui.draw;

import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.w4;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Blur.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/draw/g;", "", "Landroidx/compose/ui/graphics/j5;", "shape", "d", "(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/j5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/j5;", "g", "()Landroidx/compose/ui/graphics/j5;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f31935b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j5 f31936c = w4.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j5 f31937d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final j5 f31938a;

    /* JADX INFO: compiled from: Blur.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/draw/g$a;", "", "<init>", "()V", "Landroidx/compose/ui/draw/g;", "Rectangle", "Landroidx/compose/ui/graphics/j5;", "a", "()Landroidx/compose/ui/graphics/j5;", "Unbounded", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final j5 a() {
            return g.f31936c;
        }

        @qd.l
        public final j5 b() {
            return g.f31937d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ g(j5 j5Var) {
        this.f31938a = j5Var;
    }

    public static final /* synthetic */ g c(j5 j5Var) {
        return new g(j5Var);
    }

    @qd.l
    public static j5 d(@qd.m j5 j5Var) {
        return j5Var;
    }

    public static boolean e(j5 j5Var, Object obj) {
        return (obj instanceof g) && Intrinsics.g(j5Var, ((g) obj).f31938a);
    }

    public static final boolean f(j5 j5Var, j5 j5Var2) {
        return Intrinsics.g(j5Var, j5Var2);
    }

    public static int h(j5 j5Var) {
        if (j5Var == null) {
            return 0;
        }
        return j5Var.hashCode();
    }

    public static String i(j5 j5Var) {
        return "BlurredEdgeTreatment(shape=" + j5Var + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f31938a, obj);
    }

    @qd.m
    public final j5 g() {
        return this.f31938a;
    }

    public int hashCode() {
        return h(this.f31938a);
    }

    public final /* synthetic */ j5 j() {
        return this.f31938a;
    }

    public String toString() {
        return i(this.f31938a);
    }
}