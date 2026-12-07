package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u000eR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u0012\u0004\b!\u0010\u001f\u001a\u0004\b \u0010\u000eR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u0012\u0004\b#\u0010\u001f\u001a\u0004\b\"\u0010\u000eR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001c\u0012\u0004\b%\u0010\u001f\u001a\u0004\b$\u0010\u000e¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/k8;", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/i;", "start", "top", "end", "bottom", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "i", "j", "()V", "k", "l", "g", "h", "e", "f", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesImpl\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,520:1\n93#2,4:521\n118#3:525\n118#3:526\n118#3:527\n118#3:528\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesImpl\n*L\n347#1:521,4\n340#1:525\n341#1:526\n342#1:527\n343#1:528\n*E\n"})
public final class k8 implements g8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10122f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f10126e;

    public k8(float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13);
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void f() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void h() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void j() {
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void l() {
    }

    @Override // androidx.compose.foundation.layout.g8
    public float a() {
        return this.f10126e;
    }

    @Override // androidx.compose.foundation.layout.g8
    public float b(@qd.l androidx.compose.ui.unit.x xVar) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? this.f10123b : this.f10125d;
    }

    @Override // androidx.compose.foundation.layout.g8
    public float c(@qd.l androidx.compose.ui.unit.x xVar) {
        return xVar == androidx.compose.ui.unit.x.Ltr ? this.f10125d : this.f10123b;
    }

    @Override // androidx.compose.foundation.layout.g8
    public float d() {
        return this.f10124c;
    }

    public final float e() {
        return this.f10126e;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof k8)) {
            return false;
        }
        k8 k8Var = (k8) obj;
        return androidx.compose.ui.unit.i.l(this.f10123b, k8Var.f10123b) && androidx.compose.ui.unit.i.l(this.f10124c, k8Var.f10124c) && androidx.compose.ui.unit.i.l(this.f10125d, k8Var.f10125d) && androidx.compose.ui.unit.i.l(this.f10126e, k8Var.f10126e);
    }

    public final float g() {
        return this.f10125d;
    }

    public int hashCode() {
        return Float.hashCode(this.f10126e) + androidx.compose.animation.v0.a(this.f10125d, androidx.compose.animation.v0.a(this.f10124c, Float.hashCode(this.f10123b) * 31, 31), 31);
    }

    public final float i() {
        return this.f10123b;
    }

    public final float k() {
        return this.f10124c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PaddingValues(start=");
        androidx.compose.foundation.j1.a(this.f10123b, sb2, ", top=");
        androidx.compose.foundation.j1.a(this.f10124c, sb2, ", end=");
        androidx.compose.foundation.j1.a(this.f10125d, sb2, ", bottom=");
        sb2.append((Object) androidx.compose.ui.unit.i.s(this.f10126e));
        sb2.append(')');
        return sb2.toString();
    }

    public /* synthetic */ k8(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    private k8(float f10, float f11, float f12, float f13) {
        this.f10123b = f10;
        this.f10124c = f11;
        this.f10125d = f12;
        this.f10126e = f13;
        if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
            w.a.f("Padding must be non-negative");
        }
    }
}