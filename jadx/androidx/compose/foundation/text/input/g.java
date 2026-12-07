package androidx.compose.foundation.text.input;

import androidx.collection.j0;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InputTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\t*\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0007J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/input/g;", "Landroidx/compose/foundation/text/input/c;", "", "maxLength", "<init>", "(I)V", "a", "()I", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/foundation/text/input/k;", "x0", "(Landroidx/compose/foundation/text/input/k;)V", "", "toString", "()Ljava/lang/String;", "b", "(I)Landroidx/compose/foundation/text/input/g;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/MaxLengthFilter\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,250:1\n97#2,4:251\n*S KotlinDebug\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/MaxLengthFilter\n*L\n233#1:251,4\n*E\n"})
final class g implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13739b;

    public g(int i10) {
        this.f13739b = i10;
        if (i10 >= 0) {
            return;
        }
        androidx.compose.foundation.internal.g.g("maxLength must be at least zero");
    }

    private final int a() {
        return this.f13739b;
    }

    public static g c(g gVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = gVar.f13739b;
        }
        gVar.getClass();
        return new g(i10);
    }

    @qd.l
    public final g b(int i10) {
        return new g(i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f13739b == ((g) obj).f13739b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f13739b);
    }

    @qd.l
    public String toString() {
        return j0.a(new StringBuilder("InputTransformation.maxLength("), this.f13739b, ')');
    }

    @Override // androidx.compose.foundation.text.input.c
    public void w0(@qd.l k0 k0Var) {
        h0.P1(k0Var, this.f13739b);
    }

    @Override // androidx.compose.foundation.text.input.c
    public void x0(@qd.l k kVar) {
        if (kVar.r() > this.f13739b) {
            kVar.H();
        }
    }
}