package androidx.collection;

import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SparseArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0006\u001a(\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b\u0005\u0010\u0006\u001a0\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\t\u0010\n\u001a4\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a0\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0016\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a[\u0010\u001c\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000126\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0018H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001f\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\"\u0010#\"\"\u0010&\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018Æ\u0002¢\u0006\u0006\u001a\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006'"}, d2 = {"T", "Landroidx/collection/q3;", "", "key", "", "a", "(Landroidx/collection/q3;I)Z", "value", "", "j", "(Landroidx/collection/q3;ILjava/lang/Object;)V", "other", "h", "(Landroidx/collection/q3;Landroidx/collection/q3;)Landroidx/collection/q3;", "defaultValue", "c", "(Landroidx/collection/q3;ILjava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function0;", "d", "(Landroidx/collection/q3;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "f", "(Landroidx/collection/q3;)Z", "i", "(Landroidx/collection/q3;ILjava/lang/Object;)Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "action", "b", "(Landroidx/collection/q3;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/collections/IntIterator;", "g", "(Landroidx/collection/q3;)Lkotlin/collections/IntIterator;", "", "k", "(Landroidx/collection/q3;)Ljava/util/Iterator;", "e", "(Landroidx/collection/q3;)I", "size", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class s3 {

    /* JADX INFO: compiled from: SparseArray.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/s3$a", "Lkotlin/collections/IntIterator;", "", "hasNext", "()Z", "", "b", "()I", "a", "I", "c", "d", "(I)V", "index", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends IntIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q3<T> f6193b;

        a(q3<T> q3Var) {
            this.f6193b = q3Var;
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
        @Override // kotlin.collections.IntIterator
        public int b() {
            q3<T> q3Var = this.f6193b;
            int i10 = this.f6192a;
            this.f6192a = i10 + 1;
            return q3Var.m(i10);
        }

        public final int c() {
            return this.f6192a;
        }

        public final void d(int i10) {
            this.f6192a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6192a < this.f6193b.x();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SparseArray.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/s3$b", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "a", "I", "()I", "b", "(I)V", "index", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b<T> implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q3<T> f6195b;

        b(q3<T> q3Var) {
            this.f6195b = q3Var;
        }

        public final int a() {
            return this.f6194a;
        }

        public final void b(int i10) {
            this.f6194a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6194a < this.f6195b.x();
        }

        @Override // java.util.Iterator
        public T next() {
            q3<T> q3Var = this.f6195b;
            int i10 = this.f6194a;
            this.f6194a = i10 + 1;
            return (T) q3Var.y(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> boolean a(@qd.l q3<T> q3Var, int i10) {
        Intrinsics.p(q3Var, "<this>");
        return q3Var.d(i10);
    }

    public static final <T> void b(@qd.l q3<T> q3Var, @qd.l Function2<? super Integer, ? super T, Unit> action) {
        Intrinsics.p(q3Var, "<this>");
        Intrinsics.p(action, "action");
        int iX = q3Var.x();
        for (int i10 = 0; i10 < iX; i10++) {
            action.invoke(Integer.valueOf(q3Var.m(i10)), (Object) q3Var.y(i10));
        }
    }

    public static final <T> T c(@qd.l q3<T> q3Var, int i10, T t10) {
        Intrinsics.p(q3Var, "<this>");
        return (T) q3Var.h(i10, t10);
    }

    public static final <T> T d(@qd.l q3<T> q3Var, int i10, @qd.l Function0<? extends T> defaultValue) {
        Intrinsics.p(q3Var, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        T t10 = (T) q3Var.g(i10);
        return t10 == null ? defaultValue.invoke() : t10;
    }

    public static final <T> int e(@qd.l q3<T> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        return q3Var.x();
    }

    public static final <T> boolean f(@qd.l q3<T> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        return !q3Var.l();
    }

    @qd.l
    public static final <T> IntIterator g(@qd.l q3<T> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        return new a(q3Var);
    }

    @qd.l
    public static final <T> q3<T> h(@qd.l q3<T> q3Var, @qd.l q3<T> other) {
        Intrinsics.p(q3Var, "<this>");
        Intrinsics.p(other, "other");
        q3<T> q3Var2 = new q3<>(other.x() + q3Var.x());
        q3Var2.o(q3Var);
        q3Var2.o(other);
        return q3Var2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean i(q3 q3Var, int i10, Object obj) {
        Intrinsics.p(q3Var, "<this>");
        return q3Var.r(i10, obj);
    }

    public static final <T> void j(@qd.l q3<T> q3Var, int i10, T t10) {
        Intrinsics.p(q3Var, "<this>");
        q3Var.n(i10, t10);
    }

    @qd.l
    public static final <T> Iterator<T> k(@qd.l q3<T> q3Var) {
        Intrinsics.p(q3Var, "<this>");
        return new b(q3Var);
    }
}