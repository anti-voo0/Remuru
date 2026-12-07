package androidx.window.embedding;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EmbeddingAspectRatio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/window/embedding/g0;", "", "", "description", "", "value", "<init>", "(Ljava/lang/String;F)V", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "b", "F", "()F", "c", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f64421c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g0 f64422d = new g0("ALWAYS_ALLOW", 0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g0 f64423e = new g0("ALWAYS_DISALLOW", -1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f64424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f64425b;

    /* JADX INFO: compiled from: EmbeddingAspectRatio.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/window/embedding/g0$a;", "", "<init>", "()V", "", "ratio", "Landroidx/window/embedding/g0;", "b", "(F)Landroidx/window/embedding/g0;", "value", "a", "ALWAYS_ALLOW", "Landroidx/window/embedding/g0;", "ALWAYS_DISALLOW", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEmbeddingAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAspectRatio.kt\nandroidx/window/embedding/EmbeddingAspectRatio$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final g0 a(float f10) {
            g0 g0Var = g0.f64422d;
            if (f10 == g0Var.b()) {
                return g0Var;
            }
            g0 g0Var2 = g0.f64423e;
            return f10 == g0Var2.b() ? g0Var2 : b(f10);
        }

        @JvmStatic
        @qd.l
        public final g0 b(@androidx.annotation.x(from = 1.0d, fromInclusive = false) float f10) {
            if (f10 <= 1.0f) {
                throw new IllegalArgumentException("Ratio must be greater than 1.");
            }
            return new g0("ratio:" + f10, f10, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ g0(String str, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f10);
    }

    @JvmStatic
    @qd.l
    public static final g0 c(@androidx.annotation.x(from = 1.0d, fromInclusive = false) float f10) {
        return f64421c.b(f10);
    }

    @qd.l
    public final String a() {
        return this.f64424a;
    }

    public final float b() {
        return this.f64425b;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f64425b == g0Var.f64425b && Intrinsics.g(this.f64424a, g0Var.f64424a);
    }

    public int hashCode() {
        return (Float.hashCode(this.f64425b) * 31) + this.f64424a.hashCode();
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("EmbeddingAspectRatio("), this.f64424a, ')');
    }

    private g0(String str, float f10) {
        this.f64424a = str;
        this.f64425b = f10;
    }
}