package androidx.compose.runtime.tooling;

import androidx.compose.runtime.f7;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u000f2#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/q;", "", "child", "", "group", "parent", "", "Landroidx/compose/runtime/tooling/d;", "b", "(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;", "Landroidx/compose/runtime/composer/gapbuffer/l;", "a", "(Landroidx/compose/runtime/composer/gapbuffer/l;)Ljava/util/List;", "g", "(Landroidx/compose/runtime/composer/gapbuffer/l;ILjava/lang/Object;)Ljava/util/List;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "", "filter", "Landroidx/compose/runtime/tooling/a0;", "d", "(Landroidx/compose/runtime/composer/gapbuffer/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/tooling/a0;", "Landroidx/compose/runtime/m0;", "context", "e", "(Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/m0;)Ljava/lang/Integer;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeStackTraceBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n*L\n1#1,376:1\n191#2,7:377\n191#2,7:384\n*S KotlinDebug\n*F\n+ 1 ComposeStackTraceBuilder.kt\nandroidx/compose/runtime/tooling/ComposeStackTraceBuilderKt\n*L\n324#1:377,7\n346#1:384,7\n*E\n"})
public final class c {
    @qd.l
    public static final List<d> a(@qd.l androidx.compose.runtime.composer.gapbuffer.l lVar) {
        if (lVar.k() || lVar.C() == 0) {
            return EmptyList.f107855a;
        }
        e0 e0Var = new e0(lVar);
        int iZ = lVar.z();
        Object objValueOf = Integer.valueOf(lVar.D());
        while (iZ >= 0) {
            e0Var.f(lVar.J(iZ), lVar.O(iZ) ? lVar.L(iZ) : androidx.compose.runtime.h0.f30440a.a(), lVar.E().S0(iZ), objValueOf);
            objValueOf = lVar.a(iZ);
            iZ = lVar.X(iZ);
        }
        return e0Var.i();
    }

    @qd.l
    public static final List<d> b(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar, @qd.m Object obj, int i10, @qd.m Integer num) {
        int iS0;
        if (qVar.f0() || qVar.m0() == 0) {
            return EmptyList.f107855a;
        }
        j0 j0Var = new j0(qVar);
        int iIntValue = num != null ? num.intValue() : qVar.l0() < 0 ? qVar.Z0(i10) : qVar.l0();
        if (obj == null) {
            obj = Integer.valueOf(qVar.v0(i10));
        }
        if (qVar.J0(i10)) {
            iS0 = qVar.s0(i10);
        } else {
            int iZ0 = iIntValue >= 0 ? qVar.Z0(iIntValue) : iIntValue;
            iS0 = qVar.s0(iIntValue);
            int i11 = iIntValue;
            iIntValue = iZ0;
            i10 = i11;
        }
        while (i10 >= 0) {
            j0Var.f(iS0, qVar.y0(i10) ? qVar.t0(i10) : androidx.compose.runtime.h0.f30440a.a(), qVar.E1(i10), obj);
            obj = qVar.C(i10);
            if (iIntValue >= 0) {
                int iZ02 = qVar.Z0(iIntValue);
                iS0 = qVar.s0(iIntValue);
                int i12 = iIntValue;
                iIntValue = iZ02;
                i10 = i12;
            } else {
                i10 = iIntValue;
            }
        }
        return j0Var.i();
    }

    public static /* synthetic */ List c(androidx.compose.runtime.composer.gapbuffer.q qVar, Object obj, int i10, Integer num, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            i10 = qVar.i0();
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        return b(qVar, obj, i10, num);
    }

    @qd.m
    public static final a0 d(@qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l Function1<Object, Boolean> function1) {
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = nVar.D0();
        for (int i10 = 0; i10 < nVar.u0(); i10++) {
            try {
                if (lVarD0.R(i10) && function1.invoke(lVarD0.T(i10)).booleanValue()) {
                    return new a0(i10, null);
                }
                int iE0 = lVarD0.e0(i10);
                for (int i11 = 0; i11 < iE0; i11++) {
                    if (function1.invoke(lVarD0.I(i10, i11)).booleanValue()) {
                        return new a0(i10, Integer.valueOf(i11));
                    }
                }
            } finally {
                lVarD0.e();
            }
        }
        Unit unit = Unit.f107790a;
        return null;
    }

    @qd.m
    public static final Integer e(@qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l m0 m0Var) {
        androidx.compose.runtime.composer.gapbuffer.l lVarD0 = nVar.D0();
        try {
            return f(lVarD0, m0Var, 0, lVarD0.C());
        } finally {
            lVarD0.e();
        }
    }

    private static final Integer f(androidx.compose.runtime.composer.gapbuffer.l lVar, m0 m0Var, int i10, int i11) {
        Integer numF;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int iM = lVar.M(i10) + i10;
            if (lVar.N(i10) && lVar.J(i10) == 206 && Intrinsics.g(lVar.L(i10), androidx.compose.runtime.j0.A())) {
                Object objI = lVar.I(i10, 0);
                g7 g7Var = objI instanceof g7 ? (g7) objI : null;
                f7 f7VarA = g7Var != null ? g7Var.a() : null;
                m2.a aVar = f7VarA instanceof m2.a ? (m2.a) f7VarA : null;
                if (aVar != null && Intrinsics.g(aVar.a(), m0Var)) {
                    return Integer.valueOf(i10);
                }
            }
            if (lVar.f(i10) && (numF = f(lVar, m0Var, i10 + 1, iM)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i10 = iM;
        }
    }

    @qd.l
    public static final List<d> g(@qd.l androidx.compose.runtime.composer.gapbuffer.l lVar, int i10, @qd.m Object obj) {
        e0 e0Var = new e0(lVar);
        int iX = lVar.X(i10);
        androidx.compose.runtime.composer.gapbuffer.e eVarA = lVar.a(i10);
        while (i10 >= 0) {
            e0Var.f(lVar.J(i10), lVar.O(i10) ? lVar.L(i10) : androidx.compose.runtime.h0.f30440a.a(), lVar.E().S0(i10), obj);
            if (iX >= 0) {
                androidx.compose.runtime.composer.gapbuffer.e eVar = eVarA;
                eVarA = lVar.a(iX);
                i10 = iX;
                iX = lVar.X(iX);
                obj = eVar;
            } else {
                i10 = iX;
                obj = eVarA;
            }
        }
        return e0Var.i();
    }
}