package androidx.compose.foundation.text.input;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001B?\u00126\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0014\u001a\u00020\u000028\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dRG\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/input/d;", "Landroidx/compose/foundation/text/input/c;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "current", "proposed", "transformation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/foundation/text/input/k;", "", "x0", "(Landroidx/compose/foundation/text/input/k;)V", "", "toString", "()Ljava/lang/String;", "a", "()Lkotlin/jvm/functions/Function2;", "b", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/foundation/text/input/d;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function2;", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<CharSequence, CharSequence, CharSequence> f13738b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@qd.l Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
        this.f13738b = function2;
    }

    public static d c(d dVar, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function2 = dVar.f13738b;
        }
        dVar.getClass();
        return new d(function2);
    }

    @qd.l
    public final Function2<CharSequence, CharSequence, CharSequence> a() {
        return this.f13738b;
    }

    @qd.l
    public final d b(@qd.l Function2<? super CharSequence, ? super CharSequence, ? extends CharSequence> function2) {
        return new d(function2);
    }

    @qd.l
    public final Function2<CharSequence, CharSequence, CharSequence> d() {
        return this.f13738b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.g(this.f13738b, ((d) obj).f13738b);
    }

    public int hashCode() {
        return this.f13738b.hashCode();
    }

    @qd.l
    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.f13738b + ')';
    }

    @Override // androidx.compose.foundation.text.input.c
    public void x0(@qd.l k kVar) {
        m mVarR = k.R(kVar, 0L, null, null, null, 15, null);
        CharSequence charSequenceInvoke = this.f13738b.invoke(kVar.u(), mVarR);
        if (charSequenceInvoke == mVarR) {
            return;
        }
        if (charSequenceInvoke == kVar.u()) {
            kVar.H();
        } else {
            kVar.P(charSequenceInvoke);
        }
    }
}