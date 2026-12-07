package androidx.navigation.serialization;

import androidx.annotation.c1;
import androidx.fragment.app.v0;
import androidx.navigation.c0;
import androidx.navigation.d0;
import androidx.navigation.g3;
import androidx.navigation.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.k0;

/* JADX INFO: compiled from: RouteSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aE\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002H\u0007¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u0010\u001a\u00020\u0006\"\b\b\u0000\u0010\u0000*\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0015\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0004*\u00020\u00172\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u008e\u0001\u0010$\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00022S\u0010#\u001aO\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00130\u001dH\u0003¢\u0006\u0004\b$\u0010%\u001a\u0090\u0001\u0010&\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u00022S\u0010#\u001aO\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00130\u001dH\u0003¢\u0006\u0004\b&\u0010%\u001a/\u0010*\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020\u0017H\u0000¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"T", "Lkotlinx/serialization/j;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "typeMap", "", "path", "p", "(Lkotlinx/serialization/j;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "", "Landroidx/navigation/c0;", "l", "(Lkotlinx/serialization/j;Ljava/util/Map;)Ljava/util/List;", "", "route", "t", "(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;", "Lkotlin/Function0;", "", "handler", "f", "(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/serialization/descriptors/f;", "g", "(Lkotlinx/serialization/descriptors/f;Ljava/util/Map;)Landroidx/navigation/g3;", "", "k", "(Lkotlinx/serialization/j;)I", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "argName", "navType", "operation", "h", "(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V", "j", "fieldName", "fieldType", "className", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "v", "(Lkotlinx/serialization/descriptors/f;)Z", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRouteSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteSerializer.kt\nandroidx/navigation/serialization/RouteSerializerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
public final class p {
    public static /* synthetic */ Unit b(kotlinx.serialization.j jVar) {
        n(jVar);
        throw null;
    }

    public static /* synthetic */ Unit e(kotlinx.serialization.j jVar) {
        r(jVar);
        throw null;
    }

    private static final <T> void f(kotlinx.serialization.j<T> jVar, Function0<Unit> function0) {
        if (jVar instanceof kotlinx.serialization.p) {
            function0.invoke();
        }
    }

    private static final g3<Object> g(kotlinx.serialization.descriptors.f fVar, Map<KType, ? extends g3<?>> map) {
        Object next;
        Iterator<T> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (e.b(fVar, (KType) next)) {
                break;
            }
        }
        KType kType = (KType) next;
        g3<?> g3VarA = kType != null ? map.get(kType) : null;
        if (g3VarA == null) {
            g3VarA = null;
        }
        if (g3VarA == null) {
            g3VarA = e.a(fVar);
        }
        if (Intrinsics.g(g3VarA, s.f59354t)) {
            return null;
        }
        Intrinsics.n(g3VarA, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
        return g3VarA;
    }

    @JvmName(name = "forEachIndexedKType")
    private static final <T> void h(kotlinx.serialization.j<T> jVar, Map<KType, ? extends g3<?>> map, Function3<? super Integer, ? super String, ? super g3<Object>, Unit> function3) {
        int iE = jVar.a().e();
        for (int i10 = 0; i10 < iE; i10++) {
            String strF = jVar.a().f(i10);
            g3<Object> g3VarG = g(jVar.a().d(i10), map);
            if (g3VarG == null) {
                throw new IllegalArgumentException(w(strF, jVar.a().d(i10).h(), jVar.a().h(), map.toString()));
            }
            function3.r(Integer.valueOf(i10), strF, g3VarG);
        }
    }

    static /* synthetic */ void i(kotlinx.serialization.j jVar, Map map, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = MapsKt.z();
        }
        h(jVar, map, function3);
    }

    @JvmName(name = "forEachIndexedName")
    private static final <T> void j(kotlinx.serialization.j<T> jVar, Map<String, ? extends g3<Object>> map, Function3<? super Integer, ? super String, ? super g3<Object>, Unit> function3) {
        int iE = jVar.a().e();
        for (int i10 = 0; i10 < iE; i10++) {
            String strF = jVar.a().f(i10);
            g3<Object> g3Var = map.get(strF);
            if (g3Var == null) {
                throw new IllegalStateException(a0.c.a("Cannot locate NavType for argument [", strF, ']').toString());
            }
            function3.r(Integer.valueOf(i10), strF, g3Var);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final <T> int k(@qd.l kotlinx.serialization.j<T> jVar) {
        Intrinsics.p(jVar, "<this>");
        int iHashCode = jVar.a().h().hashCode();
        int iE = jVar.a().e();
        for (int i10 = 0; i10 < iE; i10++) {
            iHashCode = (iHashCode * 31) + jVar.a().f(i10).hashCode();
        }
        return iHashCode;
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public static final <T> List<c0> l(@qd.l final kotlinx.serialization.j<T> jVar, @qd.l final Map<KType, ? extends g3<?>> typeMap) {
        Intrinsics.p(jVar, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        f(jVar, new Function0() { // from class: androidx.navigation.serialization.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                p.b(jVar);
                throw null;
            }
        });
        int iE = jVar.a().e();
        ArrayList arrayList = new ArrayList(iE);
        for (final int i10 = 0; i10 < iE; i10++) {
            final String strF = jVar.a().f(i10);
            arrayList.add(d0.a(strF, new Function1() { // from class: androidx.navigation.serialization.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.o(jVar, i10, typeMap, strF, (l0) obj);
                }
            }));
        }
        return arrayList;
    }

    public static /* synthetic */ List m(kotlinx.serialization.j jVar, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = MapsKt.z();
        }
        return l(jVar, map);
    }

    private static final Unit n(kotlinx.serialization.j jVar) {
        throw new IllegalArgumentException("Cannot generate NavArguments for polymorphic serializer " + jVar + ". Arguments can only be generated from concrete classes or objects.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(kotlinx.serialization.j jVar, int i10, Map map, String str, l0 navArgument) {
        Intrinsics.p(navArgument, "$this$navArgument");
        kotlinx.serialization.descriptors.f fVarD = jVar.a().d(i10);
        boolean zB = fVarD.b();
        g3<?> g3VarG = g(fVarD, map);
        if (g3VarG == null) {
            throw new IllegalArgumentException(w(str, fVarD.h(), jVar.a().h(), map.toString()));
        }
        navArgument.h(g3VarG);
        navArgument.g(zB);
        if (jVar.a().i(i10)) {
            navArgument.i(true);
        }
        return Unit.f107790a;
    }

    @qd.l
    public static final <T> String p(@qd.l final kotlinx.serialization.j<T> jVar, @qd.l Map<KType, ? extends g3<?>> typeMap, @qd.m String str) {
        Intrinsics.p(jVar, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        f(jVar, new Function0() { // from class: androidx.navigation.serialization.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                p.e(jVar);
                throw null;
            }
        });
        final g gVar = str != null ? new g(str, jVar) : new g(jVar);
        h(jVar, typeMap, new Function3() { // from class: androidx.navigation.serialization.l
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p.s(gVar, ((Integer) obj).intValue(), (String) obj2, (g3) obj3);
            }
        });
        return gVar.e();
    }

    public static /* synthetic */ String q(kotlinx.serialization.j jVar, Map map, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = MapsKt.z();
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return p(jVar, map, str);
    }

    private static final Unit r(kotlinx.serialization.j jVar) {
        StringBuilder sb2 = new StringBuilder("Cannot generate route pattern from polymorphic class ");
        KClass<?> kClassA = kotlinx.serialization.descriptors.b.a(jVar.a());
        throw new IllegalArgumentException(android.support.v4.media.c.a(sb2, kClassA != null ? kClassA.V() : null, ". Routes can only be generated from concrete classes or objects."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(g gVar, int i10, String argName, g3 navType) {
        Intrinsics.p(argName, "argName");
        Intrinsics.p(navType, "navType");
        gVar.d(i10, argName, navType);
        return Unit.f107790a;
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    public static final <T> String t(@qd.l T route, @qd.l Map<String, ? extends g3<Object>> typeMap) {
        Intrinsics.p(route, "route");
        Intrinsics.p(typeMap, "typeMap");
        kotlinx.serialization.j jVarI = k0.i(Reflection.d(route.getClass()));
        final Map<String, List<String>> mapI = new j(jVarI, typeMap).I(route);
        final g gVar = new g(jVarI);
        j(jVarI, typeMap, new Function3() { // from class: androidx.navigation.serialization.m
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p.u(mapI, gVar, ((Integer) obj).intValue(), (String) obj2, (g3) obj3);
            }
        });
        return gVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Map map, g gVar, int i10, String argName, g3 navType) {
        Intrinsics.p(argName, "argName");
        Intrinsics.p(navType, "navType");
        Object obj = map.get(argName);
        Intrinsics.m(obj);
        gVar.c(i10, argName, navType, (List) obj);
        return Unit.f107790a;
    }

    public static final boolean v(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        return Intrinsics.g(fVar.U(), o.a.f110910a) && fVar.isInline() && fVar.e() == 1;
    }

    private static final String w(String str, String str2, String str3, String str4) {
        return v0.a(androidx.constraintlayout.core.parser.b.a("Route ", str3, " could not find any NavType for argument ", str, " of type "), str2, " - typeMap received was ", str4);
    }
}