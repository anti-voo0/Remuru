package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0016B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u0012\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001c\u0010\u0019R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u001b\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/graphics/h5;", "", "Landroidx/compose/ui/graphics/h2;", "color", "Lo0/g;", "offset", "", "blurRadius", "<init>", "(JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "(JJF)Landroidx/compose/ui/graphics/h5;", "a", "J", "f", "()J", "g", "()V", "h", "i", "c", "F", "d", "()F", "e", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32537e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f32541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f32536d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final h5 f32538f = new h5(0, 0, 0.0f, 7, null);

    /* JADX INFO: compiled from: Shadow.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/h5$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h5;", "None", "Landroidx/compose/ui/graphics/h5;", "a", "()Landroidx/compose/ui/graphics/h5;", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final h5 a() {
            return h5.f32538f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ h5(long j10, long j11, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10);
    }

    public static h5 c(h5 h5Var, long j10, long j11, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = h5Var.f32539a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = h5Var.f32540b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            f10 = h5Var.f32541c;
        }
        h5Var.getClass();
        return new h5(j12, j13, f10);
    }

    @a9
    public static /* synthetic */ void e() {
    }

    @a9
    public static /* synthetic */ void g() {
    }

    @a9
    public static /* synthetic */ void i() {
    }

    @qd.l
    public final h5 b(long j10, long j11, float f10) {
        return new h5(j10, j11, f10);
    }

    public final float d() {
        return this.f32541c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5)) {
            return false;
        }
        h5 h5Var = (h5) obj;
        return h2.y(this.f32539a, h5Var.f32539a) && o0.g.l(this.f32540b, h5Var.f32540b) && this.f32541c == h5Var.f32541c;
    }

    public final long f() {
        return this.f32539a;
    }

    public final long h() {
        return this.f32540b;
    }

    public int hashCode() {
        return Float.hashCode(this.f32541c) + androidx.compose.foundation.h4.a(this.f32540b, h2.K(this.f32539a) * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        androidx.compose.animation.c1.a(this.f32539a, sb2, ", offset=");
        sb2.append((Object) o0.g.z(this.f32540b));
        sb2.append(", blurRadius=");
        return androidx.compose.animation.e.a(sb2, this.f32541c, ')');
    }

    private h5(long j10, long j11, float f10) {
        this.f32539a = j10;
        this.f32540b = j11;
        this.f32541c = f10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h5(long j10, long j11, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jD = (i10 & 1) != 0 ? j2.d(4278190080L) : j10;
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        }
        this(jD, j11, (i10 & 4) != 0 ? 0.0f : f10);
    }
}