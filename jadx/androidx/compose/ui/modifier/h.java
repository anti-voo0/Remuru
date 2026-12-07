package androidx.compose.ui.modifier;

import androidx.compose.foundation.gestures.i0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.z1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModifierLocalManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u001e\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001e\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/modifier/h;", "", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroidx/compose/ui/node/z1;)V", "Landroidx/compose/ui/g0$d;", "node", "Landroidx/compose/ui/modifier/c;", "key", "", "Landroidx/compose/ui/node/c;", "set", "", "d", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/modifier/c;Ljava/util/Set;)V", "c", "()V", "f", "g", "(Landroidx/compose/ui/node/c;Landroidx/compose/ui/modifier/c;)V", "b", "e", "a", "Landroidx/compose/ui/node/z1;", "()Landroidx/compose/ui/node/z1;", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "inserted", "insertedLocal", "Landroidx/compose/ui/node/l0;", "removed", "removedLocal", "", "Z", "invalidated", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nModifierLocalManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalManager.kt\nandroidx/compose/ui/modifier/ModifierLocalManager\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,119:1\n1107#2:120\n1085#2,2:121\n1107#2:123\n1085#2,2:124\n1107#2:126\n1085#2,2:127\n1107#2:129\n1085#2,2:130\n1107#2:165\n1085#2,2:166\n436#3,5:132\n472#3:137\n441#3,3:138\n436#3,5:141\n472#3:146\n441#3,3:147\n519#3:171\n643#3,2:236\n643#3,2:238\n643#3,2:240\n643#3,2:242\n643#3,2:244\n643#3,2:246\n1869#4,2:150\n99#5:152\n336#6,6:153\n190#6:159\n191#6:164\n192#6,3:168\n195#6,6:172\n342#6:178\n573#6:179\n586#6,12:180\n602#6,2:193\n604#6,17:198\n621#6,8:218\n343#6:226\n201#6,8:227\n344#6:235\n57#7,4:160\n247#8:192\n240#9,3:195\n243#9,3:215\n*S KotlinDebug\n*F\n+ 1 ModifierLocalManager.kt\nandroidx/compose/ui/modifier/ModifierLocalManager\n*L\n41#1:120\n41#1:121,2\n42#1:123\n42#1:124,2\n43#1:126\n43#1:127,2\n44#1:129\n44#1:130,2\n90#1:165\n90#1:166,2\n61#1:132,5\n62#1:137\n61#1:138,3\n74#1:141,5\n75#1:146\n74#1:147,3\n90#1:171\n102#1:236,2\n103#1:238,2\n108#1:240,2\n109#1:242,2\n114#1:244,2\n115#1:246,2\n82#1:150,2\n90#1:152\n90#1:153,6\n90#1:159\n90#1:164\n90#1:168,3\n90#1:172,6\n90#1:178\n90#1:179\n90#1:180,12\n90#1:193,2\n90#1:198,17\n90#1:218,8\n90#1:226\n90#1:227,8\n90#1:235\n90#1:160,4\n90#1:192\n90#1:195,3\n90#1:215,3\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f34464g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z1 f34465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<androidx.compose.ui.node.c> f34466b = new androidx.compose.runtime.collection.d<>(new androidx.compose.ui.node.c[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<c<?>> f34467c = new androidx.compose.runtime.collection.d<>(new c[16], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<l0> f34468d = new androidx.compose.runtime.collection.d<>(new l0[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<c<?>> f34469e = new androidx.compose.runtime.collection.d<>(new c[16], 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34470f;

    /* JADX INFO: compiled from: ModifierLocalManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            h.this.f();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public h(@qd.l z1 z1Var) {
        this.f34465a = z1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Set, java.util.Set<androidx.compose.ui.node.c>] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private final void d(g0.d dVar, c<?> cVar, Set<androidx.compose.ui.node.c> set) {
        if (!dVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = dVar.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, dVar.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVar3 = (g0.d) i0.a(dVar2, 1);
            if ((dVar3.yb() & 32) != 0) {
                for (g0.d dVarZb2 = dVar3; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & 32) != 0) {
                        ?? S = dVarZb2;
                        ?? dVar4 = 0;
                        while (S != 0) {
                            if (S instanceof j) {
                                j jVar = (j) S;
                                if (jVar instanceof androidx.compose.ui.node.c) {
                                    androidx.compose.ui.node.c cVar2 = (androidx.compose.ui.node.c) jVar;
                                    if ((cVar2.hc() instanceof d) && cVar2.ic().contains(cVar)) {
                                        set.add(jVar);
                                    }
                                }
                                if (jVar.V1().a(cVar)) {
                                    break;
                                }
                            } else if ((S.Eb() & 32) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                int i10 = 0;
                                S = S;
                                dVar4 = dVar4;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 32) != 0) {
                                        i10++;
                                        dVar4 = dVar4;
                                        if (i10 == 1) {
                                            S = dVarJc;
                                        } else {
                                            if (dVar4 == 0) {
                                                dVar4 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (S != 0) {
                                                dVar4.add(S);
                                                S = 0;
                                            }
                                            dVar4.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    S = S;
                                    dVar4 = dVar4;
                                }
                                if (i10 == 1) {
                                }
                            }
                            S = androidx.compose.ui.node.k.s(dVar4);
                        }
                    }
                }
            }
            androidx.compose.ui.node.k.c(dVar2, dVar3, false);
        }
    }

    @qd.l
    public final z1 a() {
        return this.f34465a;
    }

    public final void b(@qd.l androidx.compose.ui.node.c cVar, @qd.l c<?> cVar2) {
        this.f34466b.add(cVar);
        this.f34467c.add(cVar2);
        c();
    }

    public final void c() {
        if (this.f34470f) {
            return;
        }
        this.f34470f = true;
        this.f34465a.K0(new a());
    }

    public final void e(@qd.l androidx.compose.ui.node.c cVar, @qd.l c<?> cVar2) {
        this.f34468d.add(androidx.compose.ui.node.k.z(cVar));
        this.f34469e.add(cVar2);
        c();
    }

    public final void f() {
        this.f34470f = false;
        HashSet hashSet = new HashSet();
        androidx.compose.runtime.collection.d<l0> dVar = this.f34468d;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var = (l0) objArr[i10];
            c<?> cVar = (c) this.f34469e.f29587a[i10];
            if (l0Var.D0().l().Lb()) {
                d(l0Var.D0().l(), cVar, hashSet);
            }
        }
        this.f34468d.clear();
        this.f34469e.clear();
        androidx.compose.runtime.collection.d<androidx.compose.ui.node.c> dVar2 = this.f34466b;
        Object[] objArr2 = dVar2.f29587a;
        int iJ2 = dVar2.J();
        for (int i11 = 0; i11 < iJ2; i11++) {
            androidx.compose.ui.node.c cVar2 = (androidx.compose.ui.node.c) objArr2[i11];
            c<?> cVar3 = (c) this.f34467c.f29587a[i11];
            if (cVar2.Lb()) {
                d(cVar2, cVar3, hashSet);
            }
        }
        this.f34466b.clear();
        this.f34467c.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((androidx.compose.ui.node.c) it.next()).pc();
        }
    }

    public final void g(@qd.l androidx.compose.ui.node.c cVar, @qd.l c<?> cVar2) {
        this.f34466b.add(cVar);
        this.f34467c.add(cVar2);
        c();
    }
}