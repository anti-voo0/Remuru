package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0019\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0007R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/style/d;", "Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/graphics/h2;", "value", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "g", "()J", "h", "(J)Landroidx/compose/ui/text/style/d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "j", "l", "color", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "brush", "", "getAlpha", "()F", "alpha", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextForegroundStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/ColorStyle\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,147:1\n635#2:148\n118#3,4:149\n*S KotlinDebug\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/ColorStyle\n*L\n93#1:148\n93#1:149,4\n*E\n"})
final class d implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36992b;

    public /* synthetic */ d(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    public static d i(d dVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = dVar.f36992b;
        }
        dVar.getClass();
        return new d(j10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && h2.y(this.f36992b, ((d) obj).f36992b);
    }

    public final long g() {
        return this.f36992b;
    }

    @Override // androidx.compose.ui.text.style.t
    public float getAlpha() {
        return h2.A(this.f36992b);
    }

    @qd.l
    public final d h(long j10) {
        return new d(j10);
    }

    public int hashCode() {
        return h2.K(this.f36992b);
    }

    public final long j() {
        return this.f36992b;
    }

    @Override // androidx.compose.ui.text.style.t
    public long l() {
        return this.f36992b;
    }

    @qd.l
    public String toString() {
        return "ColorStyle(value=" + ((Object) h2.L(this.f36992b)) + ')';
    }

    @Override // androidx.compose.ui.text.style.t
    @qd.m
    public x1 u0() {
        return null;
    }

    private d(long j10) {
        this.f36992b = j10;
        if (j10 != 16) {
            return;
        }
        z0.a.e("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }
}