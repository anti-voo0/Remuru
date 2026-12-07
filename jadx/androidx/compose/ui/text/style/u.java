package androidx.compose.ui.text.style;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextGeometricTransform.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/style/u;", "", "", "scaleX", "skewX", "<init>", "(FF)V", "b", "(FF)Landroidx/compose/ui/text/style/u;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "d", "()F", "e", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37077d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f37080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f37076c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final u f37078e = new u(1.0f, 0.0f);

    /* JADX INFO: compiled from: TextGeometricTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/style/u$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/u;", "None", "Landroidx/compose/ui/text/style/u;", "a", "()Landroidx/compose/ui/text/style/u;", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final u a() {
            return u.f37078e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u() {
        float f10 = 0.0f;
        this(f10, f10, 3, null);
    }

    public static u c(u uVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = uVar.f37079a;
        }
        if ((i10 & 2) != 0) {
            f11 = uVar.f37080b;
        }
        uVar.getClass();
        return new u(f10, f11);
    }

    @qd.l
    public final u b(float f10, float f11) {
        return new u(f10, f11);
    }

    public final float d() {
        return this.f37079a;
    }

    public final float e() {
        return this.f37080b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f37079a == uVar.f37079a && this.f37080b == uVar.f37080b;
    }

    public int hashCode() {
        return Float.hashCode(this.f37080b) + (Float.hashCode(this.f37079a) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f37079a);
        sb2.append(", skewX=");
        return androidx.compose.animation.e.a(sb2, this.f37080b, ')');
    }

    public u(float f10, float f11) {
        this.f37079a = f10;
        this.f37080b = f11;
    }

    public /* synthetic */ u(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 0.0f : f11);
    }
}