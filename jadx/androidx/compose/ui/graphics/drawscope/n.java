package androidx.compose.ui.graphics.drawscope;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.v0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.n5;
import androidx.compose.ui.graphics.o5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001#B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/n;", "Landroidx/compose/ui/graphics/drawscope/i;", "", "width", "miter", "Landroidx/compose/ui/graphics/n5;", "cap", "Landroidx/compose/ui/graphics/o5;", "join", "Landroidx/compose/ui/graphics/e4;", "pathEffect", "<init>", "(FFIILandroidx/compose/ui/graphics/e4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "F", "g", "()F", "c", "e", "d", "I", "f", "Landroidx/compose/ui/graphics/e4;", "()Landroidx/compose/ui/graphics/e4;", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class n extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f32416g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f32417h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f32418i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f32419j = 4.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f32420k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f32421l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f32422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f32423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final e4 f32426f;

    /* JADX INFO: compiled from: DrawScope.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/n$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/n5;", "DefaultCap", "I", "a", "()I", "Landroidx/compose/ui/graphics/o5;", "DefaultJoin", "b", "", "HairlineWidth", "F", "DefaultMiter", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return n.f32420k;
        }

        public final int b() {
            return n.f32421l;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        n5.f32807b.getClass();
        f32420k = n5.f32808c;
        o5.f32819b.getClass();
        f32421l = o5.f32820c;
    }

    public /* synthetic */ n(float f10, float f11, int i10, int i11, e4 e4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, i10, i11, e4Var);
    }

    public final int c() {
        return this.f32424d;
    }

    public final int d() {
        return this.f32425e;
    }

    public final float e() {
        return this.f32423c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f32422b == nVar.f32422b && this.f32423c == nVar.f32423c && this.f32424d == nVar.f32424d && this.f32425e == nVar.f32425e && Intrinsics.g(this.f32426f, nVar.f32426f);
    }

    @qd.m
    public final e4 f() {
        return this.f32426f;
    }

    public final float g() {
        return this.f32422b;
    }

    public int hashCode() {
        int iA = r1.a(this.f32425e, r1.a(this.f32424d, v0.a(this.f32423c, Float.hashCode(this.f32422b) * 31, 31), 31), 31);
        e4 e4Var = this.f32426f;
        return iA + (e4Var != null ? e4Var.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "Stroke(width=" + this.f32422b + ", miter=" + this.f32423c + ", cap=" + ((Object) n5.i(this.f32424d)) + ", join=" + ((Object) o5.i(this.f32425e)) + ", pathEffect=" + this.f32426f + ')';
    }

    private n(float f10, float f11, int i10, int i11, e4 e4Var) {
        super(null);
        this.f32422b = f10;
        this.f32423c = f11;
        this.f32424d = i10;
        this.f32425e = i11;
        this.f32426f = e4Var;
    }

    public /* synthetic */ n(float f10, float f11, int i10, int i11, e4 e4Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0.0f : f10, (i12 & 2) != 0 ? 4.0f : f11, (i12 & 4) != 0 ? f32420k : i10, (i12 & 8) != 0 ? f32421l : i11, (i12 & 16) != 0 ? null : e4Var);
    }
}