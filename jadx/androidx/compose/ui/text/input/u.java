package androidx.compose.ui.text.input;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.runtime.z2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImeOptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001\"BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010BG\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0012JU\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b*\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010\u001eR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Landroidx/compose/ui/text/input/u;", "", "", "singleLine", "Landroidx/compose/ui/text/input/a0;", "capitalization", "autoCorrect", "Landroidx/compose/ui/text/input/b0;", "keyboardType", "Landroidx/compose/ui/text/input/t;", "imeAction", "Landroidx/compose/ui/text/input/p0;", "platformImeOptions", "La1/e;", "hintLocales", "<init>", "(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ZIZIILandroidx/compose/ui/text/input/p0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ZIZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "f", "(ZIZIILandroidx/compose/ui/text/input/p0;La1/e;)Landroidx/compose/ui/text/input/u;", "b", "(ZIZIILandroidx/compose/ui/text/input/p0;)Landroidx/compose/ui/text/input/u;", "d", "(ZIZII)Landroidx/compose/ui/text/input/u;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "n", "()Z", "I", "i", "c", "h", "l", "e", "k", "Landroidx/compose/ui/text/input/p0;", "m", "()Landroidx/compose/ui/text/input/p0;", "g", "La1/e;", "j", "()La1/e;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36773i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f36777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final p0 f36780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final a1.e f36781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f36772h = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final u f36774j = new u(false, 0, false, 0, 0, null, null, 127, null);

    /* JADX INFO: compiled from: ImeOptions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/input/u$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/u;", "Default", "Landroidx/compose/ui/text/input/u;", "a", "()Landroidx/compose/ui/text/input/u;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final u a() {
            return u.f36774j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, a1.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12, p0Var, eVar);
    }

    public static /* synthetic */ u c(u uVar, boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = uVar.f36775a;
        }
        if ((i13 & 2) != 0) {
            i10 = uVar.f36776b;
        }
        if ((i13 & 4) != 0) {
            z11 = uVar.f36777c;
        }
        if ((i13 & 8) != 0) {
            i11 = uVar.f36778d;
        }
        if ((i13 & 16) != 0) {
            i12 = uVar.f36779e;
        }
        if ((i13 & 32) != 0) {
            p0Var = uVar.f36780f;
        }
        int i14 = i12;
        p0 p0Var2 = p0Var;
        return uVar.b(z10, i10, z11, i11, i14, p0Var2);
    }

    public static /* synthetic */ u e(u uVar, boolean z10, int i10, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = uVar.f36775a;
        }
        if ((i13 & 2) != 0) {
            i10 = uVar.f36776b;
        }
        if ((i13 & 4) != 0) {
            z11 = uVar.f36777c;
        }
        if ((i13 & 8) != 0) {
            i11 = uVar.f36778d;
        }
        if ((i13 & 16) != 0) {
            i12 = uVar.f36779e;
        }
        int i14 = i12;
        boolean z12 = z11;
        return uVar.d(z10, i10, z12, i11, i14);
    }

    public static u g(u uVar, boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, a1.e eVar, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = uVar.f36775a;
        }
        if ((i13 & 2) != 0) {
            i10 = uVar.f36776b;
        }
        if ((i13 & 4) != 0) {
            z11 = uVar.f36777c;
        }
        if ((i13 & 8) != 0) {
            i11 = uVar.f36778d;
        }
        if ((i13 & 16) != 0) {
            i12 = uVar.f36779e;
        }
        if ((i13 & 32) != 0) {
            p0Var = uVar.f36780f;
        }
        if ((i13 & 64) != 0) {
            eVar = uVar.f36781g;
        }
        a1.e eVar2 = eVar;
        uVar.getClass();
        p0 p0Var2 = p0Var;
        int i14 = i12;
        boolean z12 = z11;
        return new u(z10, i10, z12, i11, i14, p0Var2, eVar2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional hintLocales parameter.")
    public final /* synthetic */ u b(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var) {
        return new u(z10, i10, z11, i11, i12, p0Var, this.f36781g);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    public final /* synthetic */ u d(boolean z10, int i10, boolean z11, int i11, int i12) {
        return new u(z10, i10, z11, i11, i12, this.f36780f, this.f36781g);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f36775a == uVar.f36775a && this.f36776b == uVar.f36776b && this.f36777c == uVar.f36777c && this.f36778d == uVar.f36778d && this.f36779e == uVar.f36779e && Intrinsics.g(this.f36780f, uVar.f36780f) && Intrinsics.g(this.f36781g, uVar.f36781g);
    }

    @qd.l
    public final u f(boolean z10, int i10, boolean z11, int i11, int i12, @qd.m p0 p0Var, @qd.l a1.e eVar) {
        return new u(z10, i10, z11, i11, i12, p0Var, eVar);
    }

    public final boolean h() {
        return this.f36777c;
    }

    public int hashCode() {
        int iA = r1.a(this.f36779e, r1.a(this.f36778d, y2.a(this.f36777c, r1.a(this.f36776b, Boolean.hashCode(this.f36775a) * 31, 31), 31), 31), 31);
        p0 p0Var = this.f36780f;
        return this.f36781g.hashCode() + ((iA + (p0Var != null ? p0Var.hashCode() : 0)) * 31);
    }

    public final int i() {
        return this.f36776b;
    }

    @qd.l
    public final a1.e j() {
        return this.f36781g;
    }

    public final int k() {
        return this.f36779e;
    }

    public final int l() {
        return this.f36778d;
    }

    @qd.m
    public final p0 m() {
        return this.f36780f;
    }

    public final boolean n() {
        return this.f36775a;
    }

    @qd.l
    public String toString() {
        return "ImeOptions(singleLine=" + this.f36775a + ", capitalization=" + ((Object) a0.k(this.f36776b)) + ", autoCorrect=" + this.f36777c + ", keyboardType=" + ((Object) b0.p(this.f36778d)) + ", imeAction=" + ((Object) t.o(this.f36779e)) + ", platformImeOptions=" + this.f36780f + ", hintLocales=" + this.f36781g + ')';
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional hintLocales parameter.")
    public /* synthetic */ u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12, p0Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ u(boolean z10, int i10, boolean z11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, i10, z11, i11, i12);
    }

    private u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, a1.e eVar) {
        this.f36775a = z10;
        this.f36776b = i10;
        this.f36777c = z11;
        this.f36778d = i11;
        this.f36779e = i12;
        this.f36780f = p0Var;
        this.f36781g = eVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, a1.e eVar, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i13 & 1) != 0 ? false : z10;
        if ((i13 & 2) != 0) {
            a0.f36618b.getClass();
            i10 = a0.f36620d;
        }
        z11 = (i13 & 4) != 0 ? true : z11;
        if ((i13 & 8) != 0) {
            b0.f36631b.getClass();
            i11 = b0.f36633d;
        }
        if ((i13 & 16) != 0) {
            t.f36758b.getClass();
            i12 = t.f36760d;
        }
        p0Var = (i13 & 32) != 0 ? null : p0Var;
        if ((i13 & 64) != 0) {
            a1.e.f39c.getClass();
            eVar = a1.e.b();
        }
        a1.e eVar2 = eVar;
        int i14 = i12;
        this(z10, i10, z11, i11, i14, p0Var, eVar2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i13 & 1) != 0 ? false : z10;
        if ((i13 & 2) != 0) {
            a0.f36618b.getClass();
            i10 = a0.f36620d;
        }
        z11 = (i13 & 4) != 0 ? true : z11;
        if ((i13 & 8) != 0) {
            b0.f36631b.getClass();
            i11 = b0.f36633d;
        }
        if ((i13 & 16) != 0) {
            t.f36758b.getClass();
            i12 = t.f36760d;
        }
        this(z10, i10, z11, i11, i12, (i13 & 32) != 0 ? null : p0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private u(boolean z10, int i10, boolean z11, int i11, int i12, p0 p0Var) {
        this(z10, i10, z11, i11, i12, p0Var, a1.e.b());
        a1.e.f39c.getClass();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(boolean z10, int i10, boolean z11, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        z10 = (i13 & 1) != 0 ? false : z10;
        if ((i13 & 2) != 0) {
            a0.f36618b.getClass();
            i10 = a0.f36620d;
        }
        z11 = (i13 & 4) != 0 ? true : z11;
        if ((i13 & 8) != 0) {
            b0.f36631b.getClass();
            i11 = b0.f36633d;
        }
        if ((i13 & 16) != 0) {
            t.f36758b.getClass();
            i12 = t.f36760d;
        }
        int i14 = i12;
        this(z10, i10, z11, i11, i14);
    }

    private u(boolean z10, int i10, boolean z11, int i11, int i12) {
        this(z10, i10, z11, i11, i12, null, null, 64, null);
    }
}