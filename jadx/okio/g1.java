package okio;

import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.q0;

/* JADX INFO: compiled from: TypedOptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001a*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005:\u0001\u001bB\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0018¨\u0006\u001c"}, d2 = {"Lokio/g1;", "", "T", "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "list", "Lokio/q0;", "options", "<init>", "(Ljava/util/List;Lokio/q0;)V", "", "index", "get", "(I)Ljava/lang/Object;", "c", "Lokio/q0;", "j", "()Lokio/q0;", "d", "Ljava/util/List;", "i", "()Ljava/util/List;", "()I", "size", "e", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g1<T> extends AbstractList<T> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f115761e = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q0 f115762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<T> f115763d;

    /* JADX INFO: compiled from: TypedOptions.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Lokio/g1$a;", "", "<init>", "()V", "T", "", "values", "Lkotlin/Function1;", "Lokio/o;", "encode", "Lokio/g1;", "a", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Lokio/g1;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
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
        @JvmStatic
        @qd.l
        public final <T> g1<T> a(@qd.l Iterable<? extends T> values, @qd.l Function1<? super T, ? extends o> encode) {
            Intrinsics.p(values, "values");
            Intrinsics.p(encode, "encode");
            List listA6 = CollectionsKt.a6(values);
            q0.a aVar = q0.f115920e;
            int size = listA6.size();
            o[] oVarArr = new o[size];
            for (int i10 = 0; i10 < size; i10++) {
                oVarArr[i10] = encode.invoke(listA6.get(i10));
            }
            return new g1<>(listA6, aVar.d(oVarArr));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public g1(@qd.l List<? extends T> list, @qd.l q0 options) {
        Intrinsics.p(list, "list");
        Intrinsics.p(options, "options");
        this.f115762c = options;
        List<T> listA6 = CollectionsKt.a6(list);
        this.f115763d = listA6;
        if (listA6.size() != options.c()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @JvmStatic
    @qd.l
    public static final <T> g1<T> l(@qd.l Iterable<? extends T> iterable, @qd.l Function1<? super T, ? extends o> function1) {
        return f115761e.a(iterable, function1);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int c() {
        return this.f115763d.size();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @qd.l
    public T get(int i10) {
        return this.f115763d.get(i10);
    }

    @qd.l
    public final List<T> i() {
        return this.f115763d;
    }

    @qd.l
    public final q0 j() {
        return this.f115762c;
    }
}