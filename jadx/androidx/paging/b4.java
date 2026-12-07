package androidx.paging;

import androidx.recyclerview.widget.k;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a?\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0011\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u000b\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "T", "Landroidx/paging/a4;", "newList", "Landroidx/recyclerview/widget/k$f;", "diffCallback", "Landroidx/paging/z3;", "a", "(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/k$f;)Landroidx/paging/z3;", "Landroidx/recyclerview/widget/v;", "callback", "diffResult", "", "b", "(Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/a4;Landroidx/paging/z3;)V", "", "oldPosition", "c", "(Landroidx/paging/a4;Landroidx/paging/z3;Landroidx/paging/a4;I)I", "paging-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceholderPaddedListDiffHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1761#2,3:516\n*S KotlinDebug\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/PlaceholderPaddedListDiffHelperKt\n*L\n89#1:516,3\n*E\n"})
public final class b4 {

    /* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"androidx/paging/b4$a", "Landroidx/recyclerview/widget/k$b;", "", "oldItemPosition", "newItemPosition", "", "c", "(II)Ljava/lang/Object;", "e", "()I", "d", "", "b", "(II)Z", "a", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a4<T> f59725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a4<T> f59726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k.f<T> f59727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f59728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f59729e;

        a(a4<T> a4Var, a4<T> a4Var2, k.f<T> fVar, int i10, int i11) {
            this.f59725a = a4Var;
            this.f59726b = a4Var2;
            this.f59727c = fVar;
            this.f59728d = i10;
            this.f59729e = i11;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.recyclerview.widget.k.b
        public boolean a(int i10, int i11) {
            Object item = this.f59725a.getItem(i10);
            Object item2 = this.f59726b.getItem(i11);
            if (item == item2) {
                return true;
            }
            return this.f59727c.areContentsTheSame(item, item2);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.recyclerview.widget.k.b
        public boolean b(int i10, int i11) {
            Object item = this.f59725a.getItem(i10);
            Object item2 = this.f59726b.getItem(i11);
            if (item == item2) {
                return true;
            }
            return this.f59727c.areItemsTheSame(item, item2);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.recyclerview.widget.k.b
        public Object c(int i10, int i11) {
            Object item = this.f59725a.getItem(i10);
            Object item2 = this.f59726b.getItem(i11);
            return item == item2 ? Boolean.TRUE : this.f59727c.getChangePayload(item, item2);
        }

        @Override // androidx.recyclerview.widget.k.b
        public int d() {
            return this.f59729e;
        }

        @Override // androidx.recyclerview.widget.k.b
        public int e() {
            return this.f59728d;
        }
    }

    @qd.l
    public static final <T> z3 a(@qd.l a4<T> a4Var, @qd.l a4<T> newList, @qd.l k.f<T> diffCallback) {
        Intrinsics.p(a4Var, "<this>");
        Intrinsics.p(newList, "newList");
        Intrinsics.p(diffCallback, "diffCallback");
        a aVar = new a(a4Var, newList, diffCallback, a4Var.b(), newList.b());
        boolean z10 = true;
        k.e eVarC = androidx.recyclerview.widget.k.c(aVar, true);
        Iterable iterableW1 = RangesKt.W1(0, a4Var.b());
        if ((iterableW1 instanceof Collection) && ((Collection) iterableW1).isEmpty()) {
            z10 = false;
        } else {
            IntIterator it = iterableW1.iterator();
            while (((IntProgressionIterator) it).hasNext()) {
                if (eVarC.c(it.b()) != -1) {
                    break;
                }
            }
            z10 = false;
        }
        return new z3(eVarC, z10);
    }

    public static final <T> void b(@qd.l a4<T> a4Var, @qd.l androidx.recyclerview.widget.v callback, @qd.l a4<T> newList, @qd.l z3 diffResult) {
        Intrinsics.p(a4Var, "<this>");
        Intrinsics.p(callback, "callback");
        Intrinsics.p(newList, "newList");
        Intrinsics.p(diffResult, "diffResult");
        if (diffResult.b()) {
            a2.f59583a.a(a4Var, newList, callback, diffResult);
        } else {
            j0.f60211a.b(callback, a4Var, newList);
        }
    }

    public static final int c(@qd.l a4<?> a4Var, @qd.l z3 diffResult, @qd.l a4<?> newList, int i10) {
        int iC;
        Intrinsics.p(a4Var, "<this>");
        Intrinsics.p(diffResult, "diffResult");
        Intrinsics.p(newList, "newList");
        if (!diffResult.b()) {
            return RangesKt.J(i10, RangesKt.W1(0, newList.m()));
        }
        int iC2 = i10 - a4Var.c();
        int iB = a4Var.b();
        if (iC2 >= 0 && iC2 < iB) {
            for (int i11 = 0; i11 < 30; i11++) {
                int i12 = ((i11 / 2) * (i11 % 2 == 1 ? -1 : 1)) + iC2;
                if (i12 >= 0 && i12 < a4Var.b() && (iC = diffResult.a().c(i12)) != -1) {
                    return newList.c() + iC;
                }
            }
        }
        return RangesKt.J(i10, RangesKt.W1(0, newList.m()));
    }
}