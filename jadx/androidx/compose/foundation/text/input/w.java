package androidx.compose.foundation.text.input;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextUndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R/\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0012R\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/input/w;", "", "Landroidx/compose/foundation/text/input/internal/undo/d;", "initialStagingUndo", "Landroidx/compose/foundation/text/input/internal/undo/f;", "undoManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/undo/d;Landroidx/compose/foundation/text/input/internal/undo/f;)V", "", "d", "()V", "Landroidx/compose/foundation/text/input/q;", "state", "k", "(Landroidx/compose/foundation/text/input/q;)V", "i", "op", "h", "(Landroidx/compose/foundation/text/input/internal/undo/d;)V", "c", "a", "Landroidx/compose/foundation/text/input/internal/undo/f;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "g", "()Landroidx/compose/foundation/text/input/internal/undo/d;", "j", "stagingUndo", "", "f", "()Z", "canUndo", "e", "canRedo", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n85#2:252\n117#2,2:253\n614#3,7:255\n614#3,7:262\n1#4:269\n*S KotlinDebug\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager\n*L\n44#1:252\n44#1:253,2\n70#1:255,7\n95#1:262,7\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f14654c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14655d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d> f14656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f14657b;

    /* JADX INFO: compiled from: TextUndoManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/w$a;", "", "<init>", "()V", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextUndoManager.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00030\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/input/w$a$a;", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/w;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/h0;", "value", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/w;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/w;", "Landroidx/compose/foundation/text/input/internal/undo/f;", "Landroidx/compose/foundation/text/input/internal/undo/d;", "b", "Landroidx/compose/runtime/saveable/d0;", "undoManagerSaver", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @y0(parameters = 0)
        @SourceDebugExtension({"SMAP\nTextUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager$Companion$Saver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion\n*L\n1#1,251:1\n1#2:252\n120#3:253\n158#3:254\n*S KotlinDebug\n*F\n+ 1 TextUndoManager.kt\nandroidx/compose/foundation/text/input/TextUndoManager$Companion$Saver\n*L\n102#1:253\n102#1:254\n*E\n"})
        public static final class C0125a implements d0<w, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final C0125a f14658a = new C0125a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private static final d0<androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d>, Object> f14659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f14660c;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.w$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UndoManager.kt */
            @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001J!\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"androidx/compose/foundation/text/input/internal/undo/f$a$a", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/internal/undo/f;", "", "Landroidx/compose/runtime/saveable/h0;", "value", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/f;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/f;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n35#2,3:162\n39#2:166\n35#2,5:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n135#1:162,3\n135#1:166\n136#1:167,5\n*E\n"})
            public static final class C0126a implements d0<androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ d0 f14661a;

                public C0126a(d0 d0Var) {
                    this.f14661a = d0Var;
                }

                @Override // androidx.compose.runtime.saveable.d0
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d> b(Object obj) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    List list = (List) obj;
                    int iIntValue = ((Number) list.get(0)).intValue();
                    int iIntValue2 = ((Number) list.get(1)).intValue();
                    int iIntValue3 = ((Number) list.get(2)).intValue();
                    d0 d0Var = this.f14661a;
                    List listJ = CollectionsKt.j();
                    int i10 = 3;
                    while (i10 < iIntValue2 + 3) {
                        Object objB = d0Var.b(list.get(i10));
                        Intrinsics.m(objB);
                        ((ListBuilder) listJ).add(objB);
                        i10++;
                    }
                    List listB = CollectionsKt.b(listJ);
                    d0 d0Var2 = this.f14661a;
                    List listJ2 = CollectionsKt.j();
                    while (i10 < iIntValue2 + iIntValue3 + 3) {
                        Object objB2 = d0Var2.b(list.get(i10));
                        Intrinsics.m(objB2);
                        ((ListBuilder) listJ2).add(objB2);
                        i10++;
                    }
                    return new androidx.compose.foundation.text.input.internal.undo.f<>(listB, CollectionsKt.b(listJ2), iIntValue);
                }

                @Override // androidx.compose.runtime.saveable.d0
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Object a(h0 h0Var, androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d> fVar) {
                    d0 d0Var = this.f14661a;
                    List listJ = CollectionsKt.j();
                    ListBuilder listBuilder = (ListBuilder) listJ;
                    listBuilder.add(Integer.valueOf(androidx.compose.foundation.text.input.internal.undo.f.a(fVar)));
                    listBuilder.add(Integer.valueOf(androidx.compose.foundation.text.input.internal.undo.f.c(fVar).m()));
                    listBuilder.add(Integer.valueOf(androidx.compose.foundation.text.input.internal.undo.f.b(fVar).m()));
                    SnapshotStateList snapshotStateListC = androidx.compose.foundation.text.input.internal.undo.f.c(fVar);
                    int size = snapshotStateListC.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        listBuilder.add(d0Var.a(h0Var, snapshotStateListC.get(i10)));
                    }
                    SnapshotStateList snapshotStateListB = androidx.compose.foundation.text.input.internal.undo.f.b(fVar);
                    int size2 = snapshotStateListB.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        listBuilder.add(d0Var.a(h0Var, snapshotStateListB.get(i11)));
                    }
                    return CollectionsKt.b(listJ);
                }
            }

            static {
                androidx.compose.foundation.text.input.internal.undo.d.f14499i.getClass();
                f14659b = new C0126a(androidx.compose.foundation.text.input.internal.undo.d.a());
                f14660c = 8;
            }

            private C0125a() {
            }

            @Override // androidx.compose.runtime.saveable.d0
            @qd.m
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public w b(@qd.l Object obj) {
                androidx.compose.foundation.text.input.internal.undo.d dVar;
                Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Object obj3 = list.get(1);
                if (obj2 != null) {
                    androidx.compose.foundation.text.input.internal.undo.d.f14499i.getClass();
                    dVar = (androidx.compose.foundation.text.input.internal.undo.d) androidx.compose.foundation.text.input.internal.undo.d.a().b(obj2);
                } else {
                    dVar = null;
                }
                d0<androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d>, Object> d0Var = f14659b;
                Intrinsics.m(obj3);
                androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d> fVarB = d0Var.b(obj3);
                Intrinsics.m(fVarB);
                return new w(dVar, fVarB);
            }

            @Override // androidx.compose.runtime.saveable.d0
            @qd.l
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object a(@qd.l h0 h0Var, @qd.l w wVar) {
                Object objA;
                androidx.compose.foundation.text.input.internal.undo.d dVarG = wVar.g();
                if (dVarG != null) {
                    androidx.compose.foundation.text.input.internal.undo.d.f14499i.getClass();
                    objA = androidx.compose.foundation.text.input.internal.undo.d.a().a(h0Var, dVarG);
                } else {
                    objA = null;
                }
                return CollectionsKt.Q(objA, f14659b.a(h0Var, wVar.f14656a));
            }
        }

        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final void d() {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            androidx.compose.foundation.text.input.internal.undo.d dVarG = g();
            if (dVarG != null) {
                this.f14656a.h(dVarG);
            }
            j(null);
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final androidx.compose.foundation.text.input.internal.undo.d g() {
        return (androidx.compose.foundation.text.input.internal.undo.d) this.f14657b.getValue();
    }

    private final void j(androidx.compose.foundation.text.input.internal.undo.d dVar) {
        this.f14657b.setValue(dVar);
    }

    public final void c() {
        j(null);
        this.f14656a.d();
    }

    public final boolean e() {
        return this.f14656a.e() && g() == null;
    }

    public final boolean f() {
        return this.f14656a.f() || g() != null;
    }

    public final void h(@qd.l androidx.compose.foundation.text.input.internal.undo.d dVar) {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            androidx.compose.foundation.text.input.internal.undo.d dVarG = g();
            if (dVarG == null) {
                j(dVar);
                return;
            }
            androidx.compose.foundation.text.input.internal.undo.d dVarB = x.b(dVarG, dVar);
            if (dVarB != null) {
                j(dVarB);
            } else {
                d();
                j(dVar);
            }
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    public final void i(@qd.l q qVar) {
        if (e()) {
            androidx.compose.foundation.text.input.internal.undo.e.a(qVar, (androidx.compose.foundation.text.input.internal.undo.d) this.f14656a.i());
        }
    }

    public final void k(@qd.l q qVar) {
        if (f()) {
            d();
            androidx.compose.foundation.text.input.internal.undo.e.b(qVar, (androidx.compose.foundation.text.input.internal.undo.d) this.f14656a.j());
        }
    }

    public w(@qd.m androidx.compose.foundation.text.input.internal.undo.d dVar, @qd.l androidx.compose.foundation.text.input.internal.undo.f<androidx.compose.foundation.text.input.internal.undo.d> fVar) {
        this.f14656a = fVar;
        this.f14657b = y8.g(dVar, null, 2, null);
    }

    public /* synthetic */ w(androidx.compose.foundation.text.input.internal.undo.d dVar, androidx.compose.foundation.text.input.internal.undo.f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : dVar, (i10 & 2) != 0 ? new androidx.compose.foundation.text.input.internal.undo.f(null, null, 100, 3, null) : fVar);
    }
}