package androidx.compose.foundation.text;

import androidx.compose.ui.text.style.z;
import androidx.compose.ui.unit.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextAutoSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0013\u0010\r\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ#\u0010\u0013\u001a\u00020\u0002*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/k;", "Landroidx/compose/foundation/text/m6;", "Landroidx/compose/ui/unit/a0;", "minFontSize", "maxFontSize", "stepSize", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/m4;", "", "b", "(Landroidx/compose/ui/text/m4;)Z", "c", "d", "Landroidx/compose/foundation/text/modifiers/d0;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/f;", "text", "a", "(Landroidx/compose/foundation/text/modifiers/d0;JLandroidx/compose/ui/text/f;)J", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextAutoSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,256:1\n187#2,2:257\n187#2,2:259\n*S KotlinDebug\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n*L\n139#1:257,2\n144#1:259,2\n*E\n"})
final class k implements m6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f14687d;

    public /* synthetic */ k(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    private final boolean b(androidx.compose.ui.text.m4 m4Var) {
        int iH = m4Var.l().h();
        z.a aVar = androidx.compose.ui.text.style.z.f37097b;
        aVar.getClass();
        if (iH != androidx.compose.ui.text.style.z.f37098c) {
            aVar.getClass();
            if (iH != androidx.compose.ui.text.style.z.f37100e) {
                aVar.getClass();
                if (iH != androidx.compose.ui.text.style.z.f37101f) {
                    aVar.getClass();
                    if (iH != androidx.compose.ui.text.style.z.f37102g) {
                        aVar.getClass();
                        if (iH != androidx.compose.ui.text.style.z.f37099d) {
                            throw new IllegalArgumentException("TextOverflow type " + ((Object) androidx.compose.ui.text.style.z.k(m4Var.l().h())) + " is not supported.");
                        }
                    }
                }
                return d(m4Var);
            }
        }
        return c(m4Var);
    }

    private final boolean c(androidx.compose.ui.text.m4 m4Var) {
        return m4Var.g() || m4Var.f();
    }

    private final boolean d(androidx.compose.ui.text.m4 m4Var) {
        int iO = m4Var.o();
        if (iO == 0) {
            return false;
        }
        if (iO == 1) {
            return m4Var.E(0);
        }
        int iH = m4Var.l().h();
        z.a aVar = androidx.compose.ui.text.style.z.f37097b;
        aVar.getClass();
        if (iH != androidx.compose.ui.text.style.z.f37101f) {
            aVar.getClass();
            if (iH != androidx.compose.ui.text.style.z.f37102g) {
                aVar.getClass();
                if (iH == androidx.compose.ui.text.style.z.f37099d) {
                    return m4Var.E(m4Var.o() - 1);
                }
                return false;
            }
        }
        return c(m4Var);
    }

    @Override // androidx.compose.foundation.text.m6
    public long a(@qd.l androidx.compose.foundation.text.modifiers.d0 d0Var, long j10, @qd.l androidx.compose.ui.text.f fVar) {
        float fS8 = d0Var.s8(this.f14687d);
        float fS82 = d0Var.s8(this.f14685b);
        float fS83 = d0Var.s8(this.f14686c);
        float f10 = 2;
        float f11 = (fS82 + fS83) / f10;
        float f12 = fS82;
        float f13 = fS83;
        while (f13 - f12 >= fS8) {
            if (b(d0Var.R7(j10, fVar, d0Var.I1(f11)))) {
                f13 = f11;
            } else {
                f12 = f11;
            }
            f11 = (f12 + f13) / f10;
        }
        float fFloor = fS82 + (((float) Math.floor((f12 - fS82) / fS8)) * fS8);
        float f14 = fS8 + fFloor;
        if (f14 <= fS83 && !b(d0Var.R7(j10, fVar, d0Var.I1(f14)))) {
            fFloor = f14;
        }
        return d0Var.I1(fFloor);
    }

    @Override // androidx.compose.foundation.text.m6
    public boolean equals(@qd.m Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return androidx.compose.ui.unit.a0.j(kVar.f14685b, this.f14685b) && androidx.compose.ui.unit.a0.j(kVar.f14686c, this.f14686c) && androidx.compose.ui.unit.a0.j(kVar.f14687d, this.f14687d);
    }

    @Override // androidx.compose.foundation.text.m6
    public int hashCode() {
        return Long.hashCode(this.f14687d) + androidx.compose.foundation.h4.a(this.f14686c, androidx.compose.ui.unit.a0.o(this.f14685b) * 31, 31);
    }

    private k(long j10, long j11, long j12) {
        this.f14685b = j10;
        this.f14686c = j11;
        this.f14687d = j12;
        a0.a aVar = androidx.compose.ui.unit.a0.f37194b;
        aVar.getClass();
        if (androidx.compose.ui.unit.a0.j(j10, androidx.compose.ui.unit.a0.f37196d)) {
            throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
        }
        aVar.getClass();
        if (androidx.compose.ui.unit.a0.j(j11, androidx.compose.ui.unit.a0.f37196d)) {
            throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
        }
        aVar.getClass();
        if (androidx.compose.ui.unit.a0.j(j12, androidx.compose.ui.unit.a0.f37196d)) {
            throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
        }
        if (androidx.compose.ui.unit.c0.g(androidx.compose.ui.unit.a0.m(this.f14685b), androidx.compose.ui.unit.a0.m(j11))) {
            long j13 = this.f14685b;
            androidx.compose.ui.unit.b0.c(j13, j11);
            if (Float.compare(androidx.compose.ui.unit.a0.n(j13), androidx.compose.ui.unit.a0.n(j11)) > 0) {
                this.f14685b = j11;
            }
        }
        if (androidx.compose.foundation.internal.d.a(androidx.compose.ui.unit.c0.f37207b, androidx.compose.ui.unit.a0.m(j12))) {
            long jV = androidx.compose.ui.unit.b0.v(4294967296L, 1.0E-4f);
            androidx.compose.ui.unit.b0.c(j12, jV);
            if (Float.compare(androidx.compose.ui.unit.a0.n(j12), androidx.compose.ui.unit.a0.n(jV)) < 0) {
                throw new IllegalArgumentException("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
            }
        }
        if (androidx.compose.ui.unit.a0.n(this.f14685b) < 0.0f) {
            throw new IllegalArgumentException("AutoSize.StepBased: minFontSize must not be negative");
        }
        if (androidx.compose.ui.unit.a0.n(j11) < 0.0f) {
            throw new IllegalArgumentException("AutoSize.StepBased: maxFontSize must not be negative");
        }
    }
}