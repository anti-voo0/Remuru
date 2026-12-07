package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFontFamilyNameFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0018¨\u0006%"}, d2 = {"Landroidx/compose/ui/text/font/u;", "Landroidx/compose/ui/text/font/d;", "Landroidx/compose/ui/text/font/t;", "familyName", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "f", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "Ljava/lang/String;", "h", "Landroidx/compose/ui/text/font/v0;", "b", "()Landroidx/compose/ui/text/font/v0;", "i", "I", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f36536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final v0 f36537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36538i;

    public /* synthetic */ u(String str, v0 v0Var, int i10, u0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, v0Var, i10, eVar);
    }

    @Override // androidx.compose.ui.text.font.x
    @qd.l
    public v0 b() {
        return this.f36537h;
    }

    @Override // androidx.compose.ui.text.font.x
    public int d() {
        return this.f36538i;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.g(this.f36536g, uVar.f36536g) && Intrinsics.g(this.f36537h, uVar.f36537h) && this.f36538i == uVar.f36538i && Intrinsics.g(e(), uVar.e());
    }

    @qd.m
    public final Typeface f(@qd.l Context context) {
        return l1.a().c(this.f36536g, this.f36537h, this.f36538i, e(), context);
    }

    public int hashCode() {
        return e().hashCode() + androidx.compose.animation.core.r1.a(this.f36538i, (this.f36537h.hashCode() + (this.f36536g.hashCode() * 31)) * 31, 31);
    }

    @qd.l
    public String toString() {
        return "Font(familyName=\"" + ((Object) t.g(this.f36536g)) + "\", weight=" + this.f36537h + ", style=" + ((Object) q0.i(this.f36538i)) + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private u(String str, v0 v0Var, int i10, u0.e eVar) {
        super(o0.f36497d, b1.f36376a, eVar, null);
        o0.f36495b.getClass();
        this.f36536g = str;
        this.f36537h = v0Var;
        this.f36538i = i10;
    }
}