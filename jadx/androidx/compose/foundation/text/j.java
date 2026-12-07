package androidx.compose.foundation.text;

import androidx.compose.foundation.text.j;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnnotatedStringResolveInlineContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u001af\u0010\u000e\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u00060\u0005*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a@\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00002'\u0010\u0014\u001a#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u0006H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\"Q\u0010\u0019\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t0\u0006\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007j\u0002`\r0\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018*\u0018\b\u0000\u0010\u001a\"\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0012\u0004\u0012\u00020\b0\u0007*:\b\u0000\u0010\u001b\"\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u00072\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f0\u0007¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/f;", "", "", "Landroidx/compose/foundation/text/y4;", "inlineContent", "Lkotlin/Pair;", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "Landroidx/compose/foundation/text/PlaceholderRange;", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/foundation/text/InlineContentRange;", "e", "(Landroidx/compose/ui/text/f;Ljava/util/Map;)Lkotlin/Pair;", "", "d", "(Landroidx/compose/ui/text/f;)Z", "text", "inlineContents", "b", "(Landroidx/compose/ui/text/f;Ljava/util/List;Landroidx/compose/runtime/h0;I)V", "a", "Lkotlin/Pair;", "EmptyInlineContent", "PlaceholderRange", "InlineContentRange", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,81:1\n35#2,5:82\n35#2,3:87\n39#2:124\n1047#3,6:90\n81#4:96\n79#4,8:97\n88#4,6:114\n96#4:123\n402#5,9:105\n411#5,3:120\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n*L\n47#1:82,5\n69#1:87,3\n69#1:124\n70#1:90,6\n70#1:96\n70#1:97,8\n70#1:114,6\n70#1:123\n70#1:105,9\n70#1:120,3\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Pair<List<f.e<androidx.compose.ui.text.w0>>, List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>>> f14665a;

    /* JADX INFO: compiled from: AnnotatedStringResolveInlineContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,81:1\n151#2,2:82\n35#2,5:84\n153#2:89\n35#2,5:90\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n*L\n71#1:82,2\n71#1:84,5\n71#1:89\n73#1:90,5\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14666a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, t2.a aVar) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i10), 0, 0, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iA = 0;
            while (iA < size) {
                iA = androidx.compose.foundation.lazy.layout.h1.a(list.get(iA), j10, arrayList, iA, 1);
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.foundation.text.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return j.a.g(arrayList, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    static {
        EmptyList emptyList = EmptyList.f107855a;
        f14665a = new Pair<>(emptyList, emptyList);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2991, key = -1794596951, startOffset = 2497)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void b(@qd.l final androidx.compose.ui.text.f fVar, @qd.l final List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>> list, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1794596951);
        int i11 = (i10 & 6) == 0 ? (h0VarA0.M(fVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(list) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1794596951, i11, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:67)");
            }
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>> eVar = list.get(i12);
                Function3<String, androidx.compose.runtime.h0, Integer, Unit> function3A = eVar.a();
                int iB = eVar.b();
                int iC = eVar.c();
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = a.f14666a;
                    h0VarA0.h0(objR0);
                }
                androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
                g0.a aVar = androidx.compose.ui.g0.O;
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                androidx.compose.animation.h0.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar2, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                function3A.r(fVar.subSequence(iB, iC).m(), h0VarA0, 0);
                h0VarA0.y();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j.c(fVar, list, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.text.f fVar, List list, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        b(fVar, list, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final boolean d(@qd.l androidx.compose.ui.text.f fVar) {
        return fVar.r("androidx.compose.foundation.text.inlineContent", 0, fVar.m().length());
    }

    @qd.l
    public static final Pair<List<f.e<androidx.compose.ui.text.w0>>, List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>>> e(@qd.l androidx.compose.ui.text.f fVar, @qd.m Map<String, y4> map) {
        if (map == null || map.isEmpty()) {
            return f14665a;
        }
        List<f.e<String>> listL = fVar.l("androidx.compose.foundation.text.inlineContent", 0, fVar.m().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listL.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e<String> eVar = listL.get(i10);
            y4 y4Var = map.get(eVar.h());
            if (y4Var != null) {
                arrayList.add(new f.e(y4Var.b(), eVar.i(), eVar.g()));
                arrayList2.add(new f.e(y4Var.a(), eVar.i(), eVar.g()));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }
}