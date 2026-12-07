package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BF\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u00125\u0010\f\u001a1\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u000b¢\u0006\u0002\b\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0011\u001a1\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u000b¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JY\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u000027\b\u0002\u0010\f\u001a1\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u000b¢\u0006\u0002\b\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010\u0010RF\u0010\f\u001a1\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u000b¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Landroidx/compose/material/fb;", "T", "", "key", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ParameterName;", "name", "content", "Landroidx/compose/material/FadeInFadeOutTransition;", "transition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "a", "()Ljava/lang/Object;", "b", "()Lkotlin/jvm/functions/Function3;", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Landroidx/compose/material/fb;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function3;", "f", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class fb<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f17092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> f17093b;

    /* JADX WARN: Multi-variable type inference failed */
    public fb(T t10, @qd.l Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f17092a = t10;
        this.f17093b = function3;
    }

    public static fb d(fb fbVar, Object obj, Function3 function3, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = fbVar.f17092a;
        }
        if ((i10 & 2) != 0) {
            function3 = fbVar.f17093b;
        }
        fbVar.getClass();
        return new fb(obj, function3);
    }

    public final T a() {
        return this.f17092a;
    }

    @qd.l
    public final Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> b() {
        return this.f17093b;
    }

    @qd.l
    public final fb<T> c(T t10, @qd.l Function3<? super Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        return new fb<>(t10, function3);
    }

    public final T e() {
        return this.f17092a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb)) {
            return false;
        }
        fb fbVar = (fb) obj;
        return Intrinsics.g(this.f17092a, fbVar.f17092a) && Intrinsics.g(this.f17093b, fbVar.f17093b);
    }

    @qd.l
    public final Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>, androidx.compose.runtime.h0, Integer, Unit> f() {
        return this.f17093b;
    }

    public int hashCode() {
        T t10 = this.f17092a;
        return this.f17093b.hashCode() + ((t10 == null ? 0 : t10.hashCode()) * 31);
    }

    @qd.l
    public String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.f17092a + ", transition=" + this.f17093b + ')';
    }
}