package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.m5;
import androidx.compose.ui.text.e4;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.p0;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InputTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/input/a;", "Landroidx/compose/foundation/text/input/c;", "La1/d;", "locale", "<init>", "(La1/d;)V", "a", "()La1/d;", "Landroidx/compose/foundation/text/input/k;", "", "x0", "(Landroidx/compose/foundation/text/input/k;)V", "", "toString", "()Ljava/lang/String;", "b", "(La1/d;)Landroidx/compose/foundation/text/input/a;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La1/d;", "Landroidx/compose/foundation/text/m5;", "c", "Landroidx/compose/foundation/text/m5;", "y0", "()Landroidx/compose/foundation/text/m5;", "keyboardOptions", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n+ 2 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,250:1\n678#2,7:251\n*S KotlinDebug\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/AllCapsTransformation\n*L\n219#1:251,7\n*E\n"})
final class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a1.d f13732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m5 f13733c;

    public a(@qd.l a1.d dVar) {
        this.f13732b = dVar;
        a0.f36618b.getClass();
        this.f13733c = new m5(a0.f36621e, (Boolean) null, 0, 0, (p0) null, (Boolean) null, (a1.e) null, 126, (DefaultConstructorMarker) null);
    }

    private final a1.d a() {
        return this.f13732b;
    }

    public static a c(a aVar, a1.d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = aVar.f13732b;
        }
        aVar.getClass();
        return new a(dVar);
    }

    @qd.l
    public final a b(@qd.l a1.d dVar) {
        return new a(dVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.g(this.f13732b, ((a) obj).f13732b);
    }

    public int hashCode() {
        return this.f13732b.hashCode();
    }

    @qd.l
    public String toString() {
        return "InputTransformation.allCaps(locale=" + this.f13732b + ')';
    }

    @Override // androidx.compose.foundation.text.input.c
    public void x0(@qd.l k kVar) {
        k kVar2;
        androidx.compose.foundation.text.input.internal.p pVarL = kVar.l();
        int i10 = 0;
        while (i10 < pVarL.a()) {
            long jC = pVarL.c(i10);
            pVarL.b(i10);
            if (t4.h(jC)) {
                kVar2 = kVar;
            } else {
                int iL = t4.l(jC);
                int iK = t4.k(jC);
                String strG = e4.g(u4.e(kVar.e(), jC), this.f13732b);
                kVar2 = kVar;
                kVar2.D(iL, iK, strG, 0, strG.length());
            }
            i10++;
            kVar = kVar2;
        }
    }

    @Override // androidx.compose.foundation.text.input.c
    @qd.l
    public m5 y0() {
        return this.f13733c;
    }
}