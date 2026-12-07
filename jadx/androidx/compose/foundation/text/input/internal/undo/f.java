package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.foundation.internal.g;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: UndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0013B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010#\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/f;", "T", "", "", "initialUndoStack", "initialRedoStack", "", "capacity", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "undoableAction", "", "h", "(Ljava/lang/Object;)V", "j", "()Ljava/lang/Object;", "i", "d", "()V", "a", "I", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "b", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "undoStack", "c", "redoStack", "", "f", "()Z", "canUndo", "e", "canRedo", "g", "()I", "size", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n97#2,4:162\n97#2,4:166\n51#2,4:171\n51#2,4:175\n1#3:170\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager\n*L\n42#1:162,4\n43#1:166,4\n77#1:171,4\n95#1:175,4\n*E\n"})
public final class f<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final a f14510d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14511e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private SnapshotStateList<T> f14513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private SnapshotStateList<T> f14514c;

    /* JADX INFO: compiled from: UndoManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u0005\"\u0006\b\u0001\u0010\u0004\u0018\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/f$a;", "", "<init>", "()V", "T", "Landroidx/compose/runtime/saveable/d0;", "itemSaver", "Landroidx/compose/foundation/text/input/internal/undo/f;", "a", "(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.undo.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UndoManager.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001J!\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/compose/foundation/text/input/internal/undo/f$a$a", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/input/internal/undo/f;", "", "Landroidx/compose/runtime/saveable/h0;", "value", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/f;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/f;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 176)
        @SourceDebugExtension({"SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n35#2,3:162\n39#2:166\n35#2,5:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n135#1:162,3\n135#1:166\n136#1:167,5\n*E\n"})
        public static final class C0124a implements d0<f<T>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d0<T, Object> f14515a;

            public C0124a(d0<T, Object> d0Var) {
                this.f14515a = d0Var;
            }

            @Override // androidx.compose.runtime.saveable.d0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public f<T> b(Object obj) {
                Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                int iIntValue = ((Number) list.get(0)).intValue();
                int iIntValue2 = ((Number) list.get(1)).intValue();
                int iIntValue3 = ((Number) list.get(2)).intValue();
                d0<T, Object> d0Var = this.f14515a;
                List listJ = CollectionsKt.j();
                int i10 = 3;
                while (i10 < iIntValue2 + 3) {
                    T tB = d0Var.b(list.get(i10));
                    Intrinsics.m(tB);
                    ((ListBuilder) listJ).add(tB);
                    i10++;
                }
                List listB = CollectionsKt.b(listJ);
                d0<T, Object> d0Var2 = this.f14515a;
                List listJ2 = CollectionsKt.j();
                while (i10 < iIntValue2 + iIntValue3 + 3) {
                    T tB2 = d0Var2.b(list.get(i10));
                    Intrinsics.m(tB2);
                    ((ListBuilder) listJ2).add(tB2);
                    i10++;
                }
                return new f<>(listB, CollectionsKt.b(listJ2), iIntValue);
            }

            @Override // androidx.compose.runtime.saveable.d0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Object a(h0 h0Var, f<T> fVar) {
                d0<T, Object> d0Var = this.f14515a;
                List listJ = CollectionsKt.j();
                ListBuilder listBuilder = (ListBuilder) listJ;
                listBuilder.add(Integer.valueOf(((f) fVar).f14512a));
                listBuilder.add(Integer.valueOf(((f) fVar).f14513b.m()));
                listBuilder.add(Integer.valueOf(((f) fVar).f14514c.m()));
                SnapshotStateList snapshotStateList = ((f) fVar).f14513b;
                int size = snapshotStateList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    listBuilder.add(d0Var.a(h0Var, snapshotStateList.get(i10)));
                }
                SnapshotStateList snapshotStateList2 = ((f) fVar).f14514c;
                int size2 = snapshotStateList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    listBuilder.add(d0Var.a(h0Var, snapshotStateList2.get(i11)));
                }
                return CollectionsKt.b(listJ);
            }
        }

        private a() {
        }

        public final <T> d0<f<T>, Object> a(d0<T, Object> d0Var) {
            Intrinsics.P();
            throw null;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f() {
        this(null, null, 0, 7, null);
    }

    public final void d() {
        this.f14513b.clear();
        this.f14514c.clear();
    }

    public final boolean e() {
        return !this.f14514c.isEmpty();
    }

    public final boolean f() {
        return !this.f14513b.isEmpty();
    }

    public final int g() {
        return this.f14514c.m() + this.f14513b.m();
    }

    public final void h(T t10) {
        this.f14514c.clear();
        while (g() > this.f14512a - 1) {
            CollectionsKt.O0(this.f14513b);
        }
        this.f14513b.add(t10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final T i() {
        if (!e()) {
            g.i("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        T t10 = (T) CollectionsKt.Q0(this.f14514c);
        this.f14513b.add(t10);
        return t10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final T j() {
        if (!f()) {
            g.i("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        T t10 = (T) CollectionsKt.Q0(this.f14513b);
        this.f14514c.add(t10);
        return t10;
    }

    public f(@l List<? extends T> list, @l List<? extends T> list2, int i10) {
        this.f14512a = i10;
        if (!(i10 >= 0)) {
            g.g("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i10)) {
            g.g("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(list);
        this.f14513b = snapshotStateList;
        SnapshotStateList<T> snapshotStateList2 = new SnapshotStateList<>();
        snapshotStateList2.addAll(list2);
        this.f14514c = snapshotStateList2;
    }

    public f(List list, List list2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? EmptyList.f107855a : list, (i11 & 2) != 0 ? EmptyList.f107855a : list2, (i11 & 4) != 0 ? 100 : i10);
    }
}