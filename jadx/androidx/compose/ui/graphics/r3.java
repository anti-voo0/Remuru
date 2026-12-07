package androidx.compose.ui.graphics;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: IntervalTree.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\f\u0010\tJ!\u0010\r\u001a\u00020\u00072\u0010\u0010\n\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u0004J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0019¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00192\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010!\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00070\u001fH\u0080\b¢\u0006\u0004\b!\u0010\"J<\u0010#\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\u0018\u0010 \u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0004\u0012\u00020\u00070\u001fH\u0080\b¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u00020&2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086\u0002¢\u0006\u0004\b)\u0010*J\u001c\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120+H\u0086\u0002¢\u0006\u0004\b,\u0010-J\u001e\u0010.\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002¢\u0006\u0004\b.\u0010/J'\u00101\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b1\u00102R\u001e\u00104\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b1\u00103R \u00105\u001a\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u000e\u00103R8\u00109\u001a&\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u000006j\u0012\u0012\u000e\u0012\f0\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0000`78\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b'\u00108¨\u0006:"}, d2 = {"Landroidx/compose/ui/graphics/r3;", "T", "", "<init>", "()V", "Landroidx/compose/ui/graphics/r3$a;", "target", "", "q", "(Landroidx/compose/ui/graphics/r3$a;)V", "node", "r", "s", "t", "b", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "interval", "Landroidx/compose/ui/graphics/q3;", "f", "(Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/ui/graphics/q3;", "start", "end", "e", "(FF)Landroidx/compose/ui/graphics/q3;", "", "results", "i", "(Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;)Ljava/util/List;", "h", "(FFLjava/util/List;)Ljava/util/List;", "Lkotlin/Function1;", "block", "m", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;)V", "l", "(FFLkotlin/jvm/functions/Function1;)V", "value", "", "c", "(F)Z", "d", "(Lkotlin/ranges/ClosedFloatingPointRange;)Z", "", "o", "()Ljava/util/Iterator;", "p", "(Landroidx/compose/ui/graphics/q3;)V", "data", "a", "(FFLjava/lang/Object;)V", "Landroidx/compose/ui/graphics/r3$a;", "terminator", "root", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "stack", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nIntervalTree.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n1#1,381:1\n153#1,16:382\n153#1,16:398\n153#1,16:414\n*S KotlinDebug\n*F\n+ 1 IntervalTree.kt\nandroidx/compose/ui/graphics/IntervalTree\n*L\n111#1:382,16\n138#1:398,16\n146#1:414,16\n*E\n"})
public final class r3<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32873d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final r3<T>.a f32874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public r3<T>.a f32875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public final ArrayList<r3<T>.a> f32876c;

    /* JADX INFO: compiled from: IntervalTree.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0080\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000e\u0010\rR&\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR,\u0010#\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\r\"\u0004\b!\u0010\"R,\u0010&\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\"R,\u0010)\u001a\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010 \u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\"¨\u0006*"}, d2 = {"Landroidx/compose/ui/graphics/r3$a;", "Landroidx/compose/ui/graphics/q3;", "", "start", "end", "data", "", "Landroidx/compose/ui/graphics/TreeColor;", "color", "<init>", "(Landroidx/compose/ui/graphics/r3;FFLjava/lang/Object;I)V", "Landroidx/compose/ui/graphics/r3;", "m", "()Landroidx/compose/ui/graphics/r3$a;", "n", "e", "I", "g", "()I", "o", "(I)V", "f", "F", "j", "()F", "r", "(F)V", "min", "i", "q", "max", "h", "Landroidx/compose/ui/graphics/r3$a;", "p", "(Landroidx/compose/ui/graphics/r3$a;)V", "left", "l", "t", "right", "k", "s", "parent", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends q3<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f32877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f32878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f32879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private r3<T>.a f32880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private r3<T>.a f32881i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private r3<T>.a f32882j;

        public a(float f10, float f11, @qd.m T t10, int i10) {
            super(f10, f11, t10);
            this.f32877e = i10;
            this.f32878f = f10;
            this.f32879g = f11;
            r3<T>.a aVar = r3.this.f32874a;
            this.f32880h = aVar;
            this.f32881i = aVar;
            this.f32882j = aVar;
        }

        public final int g() {
            return this.f32877e;
        }

        @qd.l
        public final r3<T>.a h() {
            return this.f32880h;
        }

        public final float i() {
            return this.f32879g;
        }

        public final float j() {
            return this.f32878f;
        }

        @qd.l
        public final r3<T>.a k() {
            return this.f32882j;
        }

        @qd.l
        public final r3<T>.a l() {
            return this.f32881i;
        }

        @qd.l
        public final r3<T>.a m() {
            a aVar = this;
            while (true) {
                r3<T>.a aVar2 = aVar.f32880h;
                if (aVar2 == r3.this.f32874a) {
                    return aVar;
                }
                aVar = aVar2;
            }
        }

        @qd.l
        public final r3<T>.a n() {
            r3<T>.a aVar = this.f32881i;
            if (aVar != r3.this.f32874a) {
                return aVar.m();
            }
            r3<T>.a aVar2 = this.f32882j;
            a aVar3 = this;
            while (aVar2 != r3.this.f32874a && aVar3 == aVar2.f32881i) {
                aVar3 = aVar2;
                aVar2 = aVar2.f32882j;
            }
            return aVar2;
        }

        public final void o(int i10) {
            this.f32877e = i10;
        }

        public final void p(@qd.l r3<T>.a aVar) {
            this.f32880h = aVar;
        }

        public final void q(float f10) {
            this.f32879g = f10;
        }

        public final void r(float f10) {
            this.f32878f = f10;
        }

        public final void s(@qd.l r3<T>.a aVar) {
            this.f32882j = aVar;
        }

        public final void t(@qd.l r3<T>.a aVar) {
            this.f32881i = aVar;
        }
    }

    /* JADX INFO: compiled from: IntervalTree.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u000b\u001a\f0\bR\b\u0012\u0004\u0012\u00028\u00000\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\n¨\u0006\f"}, d2 = {"androidx/compose/ui/graphics/r3$b", "", "Landroidx/compose/ui/graphics/q3;", "", "hasNext", "()Z", "a", "()Landroidx/compose/ui/graphics/q3;", "Landroidx/compose/ui/graphics/r3$a;", "Landroidx/compose/ui/graphics/r3;", "Landroidx/compose/ui/graphics/r3$a;", "next", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Iterator<q3<T>>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private r3<T>.a f32884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r3<T> f32885b;

        b(r3<T> r3Var) {
            this.f32885b = r3Var;
            this.f32884a = r3Var.f32875b.m();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public q3<T> next() {
            r3<T>.a aVar = this.f32884a;
            this.f32884a = aVar.n();
            return aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32884a != this.f32885b.f32874a;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r3() {
        r3<T>.a aVar = new a(Float.MAX_VALUE, Float.MIN_VALUE, null, 1);
        this.f32874a = aVar;
        this.f32875b = aVar;
        this.f32876c = new ArrayList<>();
    }

    public static /* synthetic */ q3 g(r3 r3Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        return r3Var.e(f10, f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List j(r3 r3Var, float f10, float f11, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        if ((i10 & 4) != 0) {
            list = new ArrayList();
        }
        r3Var.h(f10, f11, list);
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List k(r3 r3Var, ClosedFloatingPointRange closedFloatingPointRange, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = new ArrayList();
        }
        r3Var.i(closedFloatingPointRange, list);
        return list;
    }

    public static /* synthetic */ void n(r3 r3Var, float f10, float f11, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        r3<T>.a aVar = r3Var.f32875b;
        if (aVar != r3Var.f32874a) {
            ArrayList<r3<T>.a> arrayList = r3Var.f32876c;
            arrayList.add(aVar);
            while (arrayList.size() > 0) {
                r3<T>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                if (aVarRemove.e(f10, f11)) {
                    function1.invoke(aVarRemove);
                }
                if (aVarRemove.h() != r3Var.f32874a && aVarRemove.h().i() >= f10) {
                    arrayList.add(aVarRemove.h());
                }
                if (aVarRemove.l() != r3Var.f32874a && aVarRemove.l().j() <= f11) {
                    arrayList.add(aVarRemove.l());
                }
            }
            arrayList.clear();
        }
    }

    private final void q(r3<T>.a aVar) {
        while (aVar != this.f32875b && aVar.k().g() == 0) {
            r3<T>.a aVarK = aVar.k().k();
            if (aVar.k() == aVarK.h()) {
                r3<T>.a aVarL = aVarK.l();
                if (aVarL.g() == 0) {
                    aVarL.o(1);
                    aVar.k().o(1);
                    aVarK.o(0);
                    aVar = aVarK;
                } else {
                    if (aVar == aVar.k().l()) {
                        aVar = aVar.k();
                        r(aVar);
                    }
                    aVar.k().o(1);
                    aVarK.o(0);
                    s(aVarK);
                }
            } else {
                r3<T>.a aVarH = aVarK.h();
                if (aVarH.g() == 0) {
                    aVarH.o(1);
                    aVar.k().o(1);
                    aVarK.o(0);
                    aVar = aVarK;
                } else {
                    if (aVar == aVar.k().h()) {
                        aVar = aVar.k();
                        s(aVar);
                    }
                    aVar.k().o(1);
                    aVarK.o(0);
                    r(aVarK);
                }
            }
        }
        this.f32875b.o(1);
    }

    private final void r(r3<T>.a aVar) {
        r3<T>.a aVarL = aVar.l();
        aVar.t(aVarL.h());
        if (aVarL.h() != this.f32874a) {
            aVarL.h().s(aVar);
        }
        aVarL.s(aVar.k());
        if (aVar.k() == this.f32874a) {
            this.f32875b = aVarL;
        } else if (aVar.k().h() == aVar) {
            aVar.k().p(aVarL);
        } else {
            aVar.k().t(aVarL);
        }
        aVarL.p(aVar);
        aVar.s(aVarL);
        t(aVar);
    }

    private final void s(r3<T>.a aVar) {
        r3<T>.a aVarH = aVar.h();
        aVar.p(aVarH.l());
        if (aVarH.l() != this.f32874a) {
            aVarH.l().s(aVar);
        }
        aVarH.s(aVar.k());
        if (aVar.k() == this.f32874a) {
            this.f32875b = aVarH;
        } else if (aVar.k().l() == aVar) {
            aVar.k().t(aVarH);
        } else {
            aVar.k().p(aVarH);
        }
        aVarH.t(aVar);
        aVar.s(aVarH);
        t(aVar);
    }

    private final void t(r3<T>.a aVar) {
        while (aVar != this.f32874a) {
            aVar.r(Math.min(aVar.d(), Math.min(aVar.h().j(), aVar.l().j())));
            aVar.q(Math.max(aVar.c(), Math.max(aVar.h().i(), aVar.l().i())));
            aVar = aVar.k();
        }
    }

    public final void a(float f10, float f11, @qd.m T t10) {
        r3<T>.a aVar = new a(f10, f11, t10, 0);
        r3<T>.a aVar2 = this.f32874a;
        for (r3<T>.a aVarH = this.f32875b; aVarH != this.f32874a; aVarH = aVar.d() <= aVarH.d() ? aVarH.h() : aVarH.l()) {
            aVar2 = aVarH;
        }
        aVar.s(aVar2);
        if (aVar2 == this.f32874a) {
            this.f32875b = aVar;
        } else if (aVar.d() <= aVar2.d()) {
            aVar2.p(aVar);
        } else {
            aVar2.t(aVar);
        }
        t(aVar);
        q(aVar);
    }

    public final void b() {
        this.f32875b = this.f32874a;
    }

    public final boolean c(float f10) {
        return e(f10, f10) != s3.a();
    }

    public final boolean d(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        return e(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue()) != s3.a();
    }

    @qd.l
    public final q3<T> e(float f10, float f11) {
        r3<T>.a aVar = this.f32875b;
        r3<T>.a aVar2 = this.f32874a;
        if (aVar != aVar2 && aVar != aVar2) {
            ArrayList<r3<T>.a> arrayList = this.f32876c;
            arrayList.add(aVar);
            while (arrayList.size() > 0) {
                r3<T>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                if (aVarRemove.e(f10, f11)) {
                    return aVarRemove;
                }
                if (aVarRemove.h() != this.f32874a && aVarRemove.h().i() >= f10) {
                    arrayList.add(aVarRemove.h());
                }
                if (aVarRemove.l() != this.f32874a && aVarRemove.l().j() <= f11) {
                    arrayList.add(aVarRemove.l());
                }
            }
            arrayList.clear();
        }
        q3<T> q3Var = (q3<T>) s3.a();
        Intrinsics.n(q3Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.Interval<T of androidx.compose.ui.graphics.IntervalTree>");
        return q3Var;
    }

    @qd.l
    public final q3<T> f(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        return e(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue());
    }

    @qd.l
    public final List<q3<T>> h(float f10, float f11, @qd.l List<q3<T>> list) {
        r3<T>.a aVar = this.f32875b;
        if (aVar != this.f32874a) {
            ArrayList<r3<T>.a> arrayList = this.f32876c;
            arrayList.add(aVar);
            while (arrayList.size() > 0) {
                r3<T>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                if (aVarRemove.e(f10, f11)) {
                    list.add(aVarRemove);
                }
                if (aVarRemove.h() != this.f32874a && aVarRemove.h().i() >= f10) {
                    arrayList.add(aVarRemove.h());
                }
                if (aVarRemove.l() != this.f32874a && aVarRemove.l().j() <= f11) {
                    arrayList.add(aVarRemove.l());
                }
            }
            arrayList.clear();
        }
        return list;
    }

    @qd.l
    public final List<q3<T>> i(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l List<q3<T>> list) {
        h(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue(), list);
        return list;
    }

    public final void l(float f10, float f11, @qd.l Function1<? super q3<T>, Unit> function1) {
        r3<T>.a aVar = this.f32875b;
        if (aVar != this.f32874a) {
            ArrayList<r3<T>.a> arrayList = this.f32876c;
            arrayList.add(aVar);
            while (arrayList.size() > 0) {
                r3<T>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                if (aVarRemove.e(f10, f11)) {
                    function1.invoke(aVarRemove);
                }
                if (aVarRemove.h() != this.f32874a && aVarRemove.h().i() >= f10) {
                    arrayList.add(aVarRemove.h());
                }
                if (aVarRemove.l() != this.f32874a && aVarRemove.l().j() <= f11) {
                    arrayList.add(aVarRemove.l());
                }
            }
            arrayList.clear();
        }
    }

    public final void m(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l Function1<? super q3<T>, Unit> function1) {
        float fFloatValue = closedFloatingPointRange.B().floatValue();
        float fFloatValue2 = closedFloatingPointRange.e().floatValue();
        r3<T>.a aVar = this.f32875b;
        if (aVar != this.f32874a) {
            ArrayList<r3<T>.a> arrayList = this.f32876c;
            arrayList.add(aVar);
            while (arrayList.size() > 0) {
                r3<T>.a aVarRemove = arrayList.remove(arrayList.size() - 1);
                if (aVarRemove.e(fFloatValue, fFloatValue2)) {
                    function1.invoke(aVarRemove);
                }
                if (aVarRemove.h() != this.f32874a && aVarRemove.h().i() >= fFloatValue) {
                    arrayList.add(aVarRemove.h());
                }
                if (aVarRemove.l() != this.f32874a && aVarRemove.l().j() <= fFloatValue2) {
                    arrayList.add(aVarRemove.l());
                }
            }
            arrayList.clear();
        }
    }

    @qd.l
    public final Iterator<q3<T>> o() {
        return new b(this);
    }

    public final void p(@qd.l q3<T> q3Var) {
        a(q3Var.d(), q3Var.c(), q3Var.b());
    }
}