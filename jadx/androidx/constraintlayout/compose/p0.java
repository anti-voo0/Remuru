package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DslConstraintSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B,\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/constraintlayout/compose/p0;", "Landroidx/constraintlayout/compose/i0;", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/e0;", "", "Lkotlin/ExtensionFunctionType;", "description", "Landroidx/constraintlayout/compose/a0;", "extendFrom", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/constraintlayout/compose/a0;)V", "Landroidx/constraintlayout/compose/x2;", "state", "v", "(Landroidx/constraintlayout/compose/x2;)V", "", "name", "", "value", "g", "(Ljava/lang/String;F)Landroidx/constraintlayout/compose/a0;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "Landroidx/constraintlayout/compose/e0;", "c", "()Landroidx/constraintlayout/compose/e0;", "scope", "Landroidx/constraintlayout/compose/a0;", "p", "()Landroidx/constraintlayout/compose/a0;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p0 implements i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38252d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<e0, Unit> f38253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e0 f38254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final a0 f38255c;

    /* JADX WARN: Multi-variable type inference failed */
    public p0(@qd.l Function1<? super e0, Unit> function1, @qd.m a0 a0Var) {
        e0 e0Var;
        this.f38253a = function1;
        androidx.constraintlayout.core.parser.h hVarV = null;
        p0 p0Var = a0Var instanceof p0 ? (p0) a0Var : null;
        if (p0Var != null && (e0Var = p0Var.f38254b) != null) {
            hVarV = e0Var.V();
        }
        e0 e0Var2 = new e0(hVarV);
        function1.invoke(e0Var2);
        this.f38254b = e0Var2;
    }

    @qd.l
    public final Function1<e0, Unit> b() {
        return this.f38253a;
    }

    @qd.l
    public final e0 c() {
        return this.f38254b;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof p0) {
            return Intrinsics.g(this.f38254b, ((p0) obj).f38254b);
        }
        return false;
    }

    @Override // androidx.constraintlayout.compose.a0
    @qd.l
    public a0 g(@qd.l String str, float f10) {
        return this;
    }

    public int hashCode() {
        return this.f38254b.hashCode();
    }

    @Override // androidx.constraintlayout.compose.i0
    @qd.m
    public a0 p() {
        return this.f38255c;
    }

    @Override // androidx.constraintlayout.compose.i0
    public void v(@qd.l x2 x2Var) throws CLParsingException {
        this.f38254b.a(x2Var);
    }

    public /* synthetic */ p0(Function1 function1, a0 a0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i10 & 2) != 0 ? null : a0Var);
    }
}