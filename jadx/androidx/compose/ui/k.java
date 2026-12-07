package androidx.compose.ui;

import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Modifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\r\u0010\fJ#\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/k;", "Landroidx/compose/ui/g0;", "outer", "inner", "<init>", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;)V", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/g0$c;", "operation", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "h0", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "P", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/g0;", "b", "()Landroidx/compose/ui/g0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class k implements g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34017c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g0 f34018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g0 f34019b;

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Landroidx/compose/ui/g0$c;", "element", "d", "(Ljava/lang/String;Landroidx/compose/ui/g0$c;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<String, g0.c, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34020b = new a(2);

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, g0.c cVar) {
            if (str.length() == 0) {
                return cVar.toString();
            }
            return str + ", " + cVar;
        }
    }

    public k(@qd.l g0 g0Var, @qd.l g0 g0Var2) {
        this.f34018a = g0Var;
        this.f34019b = g0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.g0
    public <R> R M(R r10, @qd.l Function2<? super R, ? super g0.c, ? extends R> function2) {
        return (R) this.f34019b.M(this.f34018a.M(r10, function2), function2);
    }

    @Override // androidx.compose.ui.g0
    public boolean P(@qd.l Function1<? super g0.c, Boolean> function1) {
        return this.f34018a.P(function1) && this.f34019b.P(function1);
    }

    @qd.l
    public final g0 a() {
        return this.f34019b;
    }

    @qd.l
    public final g0 b() {
        return this.f34018a;
    }

    @Override // androidx.compose.ui.g0
    public boolean c0(@qd.l Function1<? super g0.c, Boolean> function1) {
        return this.f34018a.c0(function1) || this.f34019b.c0(function1);
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.g(this.f34018a, kVar.f34018a) && Intrinsics.g(this.f34019b, kVar.f34019b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.g0
    public <R> R h0(R r10, @qd.l Function2<? super g0.c, ? super R, ? extends R> function2) {
        return (R) this.f34018a.h0(this.f34019b.h0(r10, function2), function2);
    }

    public int hashCode() {
        return (this.f34019b.hashCode() * 31) + this.f34018a.hashCode();
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("["), (String) M("", a.f34020b), ']');
    }
}