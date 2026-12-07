package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "Landroidx/compose/ui/text/font/x;", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "Landroidx/compose/ui/text/font/o;", "asyncTypefaceCache", "Landroidx/compose/ui/text/font/d1;", "platformFontLoader", "Lkotlin/Function1;", "", "createDefaultTypeface", "Lkotlin/Pair;", "b", "(Ljava/util/List;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n434#2:445\n435#2,7:447\n434#2:455\n435#2,7:457\n35#3:446\n35#3:456\n1#4:454\n1#4:464\n1#4:465\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n*L\n196#1:445\n196#1:447,7\n213#1:455\n213#1:457,7\n196#1:446\n213#1:456\n196#1:454\n213#1:465\n*E\n"})
public final class n0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<List<x>, Object> b(List<? extends x> list, s1 s1Var, o oVar, d1 d1Var, Function1<? super s1, ? extends Object> function1) {
        Object objInvoke;
        Object objInvoke2;
        Object objA;
        Object objI;
        int size = list.size();
        List listU = null;
        for (int i10 = 0; i10 < size; i10++) {
            x xVar = list.get(i10);
            int iC = xVar.c();
            o0.f36495b.getClass();
            if (iC == o0.f36496c) {
                synchronized (oVar.f36485d) {
                    try {
                        o.b bVar = new o.b(xVar, d1Var.a());
                        o.a aVar = (o.a) oVar.f36483b.get(bVar);
                        if (aVar == null) {
                            aVar = (o.a) oVar.f36484c.p(bVar);
                        }
                        if (aVar != null) {
                            objInvoke2 = aVar.i();
                        } else {
                            Unit unit = Unit.f107790a;
                            try {
                                objInvoke = d1Var.c(xVar);
                            } catch (Exception unused) {
                                objInvoke = function1.invoke(s1Var);
                            }
                            oVar.e(xVar, d1Var, objInvoke, false);
                            objInvoke2 = objInvoke;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objInvoke2 == null) {
                    objInvoke2 = function1.invoke(s1Var);
                }
                return new Pair<>(listU, t0.a(s1Var.j(), objInvoke2, xVar, s1Var.k(), s1Var.i()));
            }
            if (iC == o0.f36497d) {
                synchronized (oVar.f36485d) {
                    try {
                        o.b bVar2 = new o.b(xVar, d1Var.a());
                        o.a aVar2 = (o.a) oVar.f36483b.get(bVar2);
                        if (aVar2 == null) {
                            aVar2 = (o.a) oVar.f36484c.p(bVar2);
                        }
                        if (aVar2 != null) {
                            objI = aVar2.i();
                        } else {
                            Unit unit2 = Unit.f107790a;
                            try {
                                Result.Companion companion = Result.f107742b;
                                objA = d1Var.c(xVar);
                                Result.b(objA);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.f107742b;
                                objA = ResultKt.a(th2);
                            }
                            objI = Result.i(objA) ? null : objA;
                            oVar.e(xVar, d1Var, objI, false);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objI != null) {
                    return new Pair<>(listU, t0.a(s1Var.j(), objI, xVar, s1Var.k(), s1Var.i()));
                }
            } else {
                if (iC != o0.f36498e) {
                    throw new IllegalStateException("Unknown font type " + xVar);
                }
                o.a aVarD = oVar.d(xVar, d1Var);
                if (aVarD != null) {
                    if (aVarD.i() != null && aVarD.i() != null) {
                        return new Pair<>(listU, t0.a(s1Var.j(), aVarD.i(), xVar, s1Var.k(), s1Var.i()));
                    }
                } else if (listU == null) {
                    listU = CollectionsKt.U(xVar);
                } else {
                    listU.add(xVar);
                }
            }
        }
        return new Pair<>(listU, function1.invoke(s1Var));
    }
}