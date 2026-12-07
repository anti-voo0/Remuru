package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.text.input.internal.x6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.v4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextStringSimpleElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\u0017*\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/compose/foundation/text/modifiers/e0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/modifiers/l0;", "", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/o2;", "color", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;IZIILandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/text/modifiers/l0;", "node", "", "f", "(Landroidx/compose/foundation/text/modifiers/l0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Ljava/lang/String;", "d", "Landroidx/compose/ui/text/v4;", "Landroidx/compose/ui/text/font/y$b;", "I", "g", "Z", "h", "i", "j", "Landroidx/compose/ui/graphics/o2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class e0 extends g1<l0> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f14849k = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f14850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final v4 f14851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final y.b f14852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f14853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f14854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f14855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f14856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final o2 f14857j;

    public /* synthetic */ e0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v4Var, bVar, i10, z10, i11, i12, o2Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l0 a() {
        return new l0(this.f14850c, this.f14851d, this.f14852e, this.f14853f, this.f14854g, this.f14855h, this.f14856i, this.f14857j, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.g(this.f14857j, e0Var.f14857j) && Intrinsics.g(this.f14850c, e0Var.f14850c) && Intrinsics.g(this.f14851d, e0Var.f14851d) && Intrinsics.g(this.f14852e, e0Var.f14852e) && this.f14853f == e0Var.f14853f && this.f14854g == e0Var.f14854g && this.f14855h == e0Var.f14855h && this.f14856i == e0Var.f14856i;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l l0 l0Var) throws Throwable {
        l0Var.qc(l0Var.zc(this.f14857j, this.f14851d), l0Var.Bc(this.f14850c), l0Var.Ac(this.f14851d, this.f14856i, this.f14855h, this.f14854g, this.f14852e, this.f14853f));
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = (((y2.a(this.f14854g, r1.a(this.f14853f, (this.f14852e.hashCode() + x6.a(this.f14851d, this.f14850c.hashCode() * 31, 31)) * 31, 31), 31) + this.f14855h) * 31) + this.f14856i) * 31;
        o2 o2Var = this.f14857j;
        return iA + (o2Var != null ? o2Var.hashCode() : 0);
    }

    private e0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var) {
        this.f14850c = str;
        this.f14851d = v4Var;
        this.f14852e = bVar;
        this.f14853f = i10;
        this.f14854g = z10;
        this.f14855h = i11;
        this.f14856i = i12;
        this.f14857j = o2Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(String str, v4 v4Var, y.b bVar, int i10, boolean z10, int i11, int i12, o2 o2Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i13 & 8) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i10 = androidx.compose.ui.text.style.z.f37098c;
        }
        this(str, v4Var, bVar, i10, (i13 & 16) != 0 ? true : z10, (i13 & 32) != 0 ? Integer.MAX_VALUE : i11, (i13 & 64) != 0 ? 1 : i12, (i13 & 128) != 0 ? null : o2Var);
    }
}