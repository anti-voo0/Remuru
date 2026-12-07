package androidx.collection;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: LongSparseArray.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\b\u001a*\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a0\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\n\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0080\b¢\u0006\u0004\b\n\u0010\b\u001a(\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\f\u0010\r\u001a0\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a(\u0010\u0014\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a2\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0016\u0010\b\u001a8\u0010\u0019\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a \u0010\u001b\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a0\u0010\u001d\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a0\u0010 \u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b \u0010!\u001a2\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b\"\u0010\b\u001a \u0010#\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b#\u0010$\u001a \u0010%\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b%\u0010&\u001a(\u0010'\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0080\b¢\u0006\u0004\b'\u0010(\u001a(\u0010)\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0080\b¢\u0006\u0004\b)\u0010*\u001a0\u0010+\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b+\u0010,\u001a(\u0010-\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b-\u0010.\u001a(\u0010/\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b/\u00100\u001a(\u00101\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b1\u00102\u001a(\u00103\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b3\u00104\u001a \u00105\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b5\u0010\u001c\u001a0\u00106\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b6\u0010\u001e\u001a \u00108\u001a\u000207\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0080\b¢\u0006\u0004\b8\u00109\u001a(\u0010;\u001a\u00020\u000f\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b;\u00102\u001a0\u0010<\u001a\u00020\u000b\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b<\u0010\u001e\u001a4\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b=\u0010>\u001a0\u0010?\u001a\u00028\u0000\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b?\u0010\b\u001a9\u0010A\u001a\u00028\u0000\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000@H\u0086\bø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001a \u0010C\u001a\u00020\u000f\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\b¢\u0006\u0004\bC\u0010&\u001a/\u0010D\u001a\u00020\u000f\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00028\u0000H\u0007¢\u0006\u0004\bD\u0010\u0011\u001a[\u0010I\u001a\u00020\u000b\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u000126\u0010H\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000b0EH\u0086\bø\u0001\u0000¢\u0006\u0004\bI\u0010J\u001a\u001d\u0010L\u001a\u00020K\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bL\u0010M\u001a#\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000N\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\bO\u0010P\"\u0014\u0010S\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R\"(\u0010U\u001a\u00020\u0012\"\u0004\b\u0000\u0010:*\b\u0012\u0004\u0012\u00028\u00000\u00018Æ\u0002¢\u0006\f\u0012\u0004\b\u0000\u0010\u001c\u001a\u0004\bT\u0010$\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006V"}, d2 = {"E", "Landroidx/collection/i1;", "", "key", "g", "(Landroidx/collection/i1;J)Ljava/lang/Object;", "defaultValue", "h", "(Landroidx/collection/i1;JLjava/lang/Object;)Ljava/lang/Object;", "", "i", "", "q", "(Landroidx/collection/i1;J)V", "value", "", "r", "(Landroidx/collection/i1;JLjava/lang/Object;)Z", "", "index", "s", "(Landroidx/collection/i1;I)V", "t", "oldValue", "newValue", "u", "(Landroidx/collection/i1;JLjava/lang/Object;Ljava/lang/Object;)Z", "f", "(Landroidx/collection/i1;)V", "n", "(Landroidx/collection/i1;JLjava/lang/Object;)V", "other", "o", "(Landroidx/collection/i1;Landroidx/collection/i1;)V", "p", "w", "(Landroidx/collection/i1;)I", "l", "(Landroidx/collection/i1;)Z", "m", "(Landroidx/collection/i1;I)J", "y", "(Landroidx/collection/i1;I)Ljava/lang/Object;", "v", "(Landroidx/collection/i1;ILjava/lang/Object;)V", "j", "(Landroidx/collection/i1;J)I", "k", "(Landroidx/collection/i1;Ljava/lang/Object;)I", "d", "(Landroidx/collection/i1;J)Z", "e", "(Landroidx/collection/i1;Ljava/lang/Object;)Z", "c", "b", "", "x", "(Landroidx/collection/i1;)Ljava/lang/String;", "T", "z", "J", "H", "(Landroidx/collection/i1;Landroidx/collection/i1;)Landroidx/collection/i1;", "B", "Lkotlin/Function0;", "C", "(Landroidx/collection/i1;JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "F", "I", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "action", "A", "(Landroidx/collection/i1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/collections/LongIterator;", "G", "(Landroidx/collection/i1;)Lkotlin/collections/LongIterator;", "", "K", "(Landroidx/collection/i1;)Ljava/util/Iterator;", "a", "Ljava/lang/Object;", "DELETED", "D", "size", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n*L\n1#1,573:1\n229#1,5:574\n229#1,5:579\n299#1,18:584\n299#1,18:603\n299#1,18:626\n299#1,18:649\n299#1,18:672\n299#1,18:690\n299#1,18:708\n299#1,18:726\n1#2:602\n59#3,5:621\n59#3,5:644\n59#3,5:667\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n*L\n218#1:574,5\n223#1:579,5\n331#1:584,18\n374#1:603,18\n389#1:626,18\n401#1:649,18\n414#1:672,18\n422#1:690,18\n430#1:708,18\n468#1:726,18\n384#1:621,5\n396#1:644,5\n409#1:667,5\n*E\n"})
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f6024a = new Object();

    /* JADX INFO: compiled from: LongSparseArray.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"androidx/collection/j1$a", "Lkotlin/collections/LongIterator;", "", "hasNext", "()Z", "", "b", "()J", "", "a", "I", "c", "()I", "d", "(I)V", "index", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends LongIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<T> f6026b;

        a(i1<T> i1Var) {
            this.f6026b = i1Var;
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
        @Override // kotlin.collections.LongIterator
        public long b() {
            i1<T> i1Var = this.f6026b;
            int i10 = this.f6025a;
            this.f6025a = i10 + 1;
            return i1Var.l(i10);
        }

        public final int c() {
            return this.f6025a;
        }

        public final void d(int i10) {
            this.f6025a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6025a < this.f6026b.v();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: LongSparseArray.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/collection/j1$b", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "a", "I", "()I", "b", "(I)V", "index", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b<T> implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i1<T> f6028b;

        b(i1<T> i1Var) {
            this.f6028b = i1Var;
        }

        public final int a() {
            return this.f6027a;
        }

        public final void b(int i10) {
            this.f6027a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6027a < this.f6028b.v();
        }

        @Override // java.util.Iterator
        public T next() {
            i1<T> i1Var = this.f6028b;
            int i10 = this.f6027a;
            this.f6027a = i10 + 1;
            return i1Var.w(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> void A(@qd.l i1<T> i1Var, @qd.l Function2<? super Long, ? super T, Unit> action) {
        Intrinsics.p(i1Var, "<this>");
        Intrinsics.p(action, "action");
        int iV = i1Var.v();
        for (int i10 = 0; i10 < iV; i10++) {
            action.invoke(Long.valueOf(i1Var.l(i10)), i1Var.w(i10));
        }
    }

    public static final <T> T B(@qd.l i1<T> i1Var, long j10, T t10) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.h(j10, t10);
    }

    public static final <T> T C(@qd.l i1<T> i1Var, long j10, @qd.l Function0<? extends T> defaultValue) {
        Intrinsics.p(i1Var, "<this>");
        Intrinsics.p(defaultValue, "defaultValue");
        T tG = i1Var.g(j10);
        return tG == null ? defaultValue.invoke() : tG;
    }

    public static final <T> int D(@qd.l i1<T> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.v();
    }

    public static /* synthetic */ void E(i1 i1Var) {
    }

    public static final <T> boolean F(@qd.l i1<T> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        return !i1Var.k();
    }

    @qd.l
    public static final <T> LongIterator G(@qd.l i1<T> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        return new a(i1Var);
    }

    @qd.l
    public static final <T> i1<T> H(@qd.l i1<T> i1Var, @qd.l i1<T> other) {
        Intrinsics.p(i1Var, "<this>");
        Intrinsics.p(other, "other");
        i1<T> i1Var2 = new i1<>(other.v() + i1Var.v());
        i1Var2.n(i1Var);
        i1Var2.n(other);
        return i1Var2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean I(i1 i1Var, long j10, Object obj) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.q(j10, obj);
    }

    public static final <T> void J(@qd.l i1<T> i1Var, long j10, T t10) {
        Intrinsics.p(i1Var, "<this>");
        i1Var.m(j10, t10);
    }

    @qd.l
    public static final <T> Iterator<T> K(@qd.l i1<T> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        return new b(i1Var);
    }

    public static final <E> void b(@qd.l i1<E> i1Var, long j10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.f6010d;
        if (i10 != 0 && j10 <= i1Var.f6008b[i10 - 1]) {
            i1Var.m(j10, e10);
            return;
        }
        if (i1Var.f6007a) {
            long[] jArr = i1Var.f6008b;
            if (i10 >= jArr.length) {
                Object[] objArr = i1Var.f6009c;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj = objArr[i12];
                    if (obj != f6024a) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                i1Var.f6007a = false;
                i1Var.f6010d = i11;
            }
        }
        int i13 = i1Var.f6010d;
        if (i13 >= i1Var.f6008b.length) {
            int iF = r.a.f(i13 + 1);
            long[] jArrCopyOf = Arrays.copyOf(i1Var.f6008b, iF);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            i1Var.f6008b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(i1Var.f6009c, iF);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            i1Var.f6009c = objArrCopyOf;
        }
        i1Var.f6008b[i13] = j10;
        i1Var.f6009c[i13] = e10;
        i1Var.f6010d = i13 + 1;
    }

    public static final <E> void c(@qd.l i1<E> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.f6010d;
        Object[] objArr = i1Var.f6009c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        i1Var.f6010d = 0;
        i1Var.f6007a = false;
    }

    public static final <E> boolean d(@qd.l i1<E> i1Var, long j10) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.i(j10) >= 0;
    }

    public static final <E> boolean e(@qd.l i1<E> i1Var, E e10) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.j(e10) >= 0;
    }

    public static final <E> void f(@qd.l i1<E> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.f6010d;
        long[] jArr = i1Var.f6008b;
        Object[] objArr = i1Var.f6009c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f6024a) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        i1Var.f6007a = false;
        i1Var.f6010d = i11;
    }

    @qd.m
    public static final <E> E g(@qd.l i1<E> i1Var, long j10) {
        E e10;
        Intrinsics.p(i1Var, "<this>");
        int iB = r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
        if (iB < 0 || (e10 = (E) i1Var.f6009c[iB]) == f6024a) {
            return null;
        }
        return e10;
    }

    public static final <E> E h(@qd.l i1<E> i1Var, long j10, E e10) {
        E e11;
        Intrinsics.p(i1Var, "<this>");
        int iB = r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
        return (iB < 0 || (e11 = (E) i1Var.f6009c[iB]) == f6024a) ? e10 : e11;
    }

    @qd.m
    public static final Object i(@qd.l i1<?> i1Var, long j10, @qd.m Object obj) {
        Object obj2;
        Intrinsics.p(i1Var, "<this>");
        int iB = r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
        return (iB < 0 || (obj2 = i1Var.f6009c[iB]) == f6024a) ? obj : obj2;
    }

    public static final <E> int j(@qd.l i1<E> i1Var, long j10) {
        Intrinsics.p(i1Var, "<this>");
        if (i1Var.f6007a) {
            int i10 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i11;
        }
        return r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
    }

    public static final <E> int k(@qd.l i1<E> i1Var, E e10) {
        Intrinsics.p(i1Var, "<this>");
        if (i1Var.f6007a) {
            int i10 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i11;
        }
        int i13 = i1Var.f6010d;
        for (int i14 = 0; i14 < i13; i14++) {
            if (i1Var.f6009c[i14] == e10) {
                return i14;
            }
        }
        return -1;
    }

    public static final <E> boolean l(@qd.l i1<E> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.v() == 0;
    }

    public static final <E> long m(@qd.l i1<E> i1Var, int i10) {
        Intrinsics.p(i1Var, "<this>");
        if (!(i10 >= 0 && i10 < i1Var.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (i1Var.f6007a) {
            int i11 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i12;
        }
        return i1Var.f6008b[i10];
    }

    public static final <E> void n(@qd.l i1<E> i1Var, long j10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        int iB = r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
        if (iB >= 0) {
            i1Var.f6009c[iB] = e10;
            return;
        }
        int i10 = ~iB;
        int i11 = i1Var.f6010d;
        if (i10 < i11) {
            Object[] objArr = i1Var.f6009c;
            if (objArr[i10] == f6024a) {
                i1Var.f6008b[i10] = j10;
                objArr[i10] = e10;
                return;
            }
        }
        if (i1Var.f6007a) {
            long[] jArr = i1Var.f6008b;
            if (i11 >= jArr.length) {
                Object[] objArr2 = i1Var.f6009c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr2[i13];
                    if (obj != f6024a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr2[i12] = obj;
                            objArr2[i13] = null;
                        }
                        i12++;
                    }
                }
                i1Var.f6007a = false;
                i1Var.f6010d = i12;
                i10 = ~r.a.b(i1Var.f6008b, i12, j10);
            }
        }
        int i14 = i1Var.f6010d;
        if (i14 >= i1Var.f6008b.length) {
            int iF = r.a.f(i14 + 1);
            long[] jArrCopyOf = Arrays.copyOf(i1Var.f6008b, iF);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            i1Var.f6008b = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(i1Var.f6009c, iF);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            i1Var.f6009c = objArrCopyOf;
        }
        int i15 = i1Var.f6010d;
        if (i15 - i10 != 0) {
            long[] jArr2 = i1Var.f6008b;
            int i16 = i10 + 1;
            ArraysKt.A0(jArr2, jArr2, i16, i10, i15);
            Object[] objArr3 = i1Var.f6009c;
            ArraysKt.B0(objArr3, objArr3, i16, i10, i1Var.f6010d);
        }
        i1Var.f6008b[i10] = j10;
        i1Var.f6009c[i10] = e10;
        i1Var.f6010d++;
    }

    public static final <E> void o(@qd.l i1<E> i1Var, @qd.l i1<? extends E> other) {
        Intrinsics.p(i1Var, "<this>");
        Intrinsics.p(other, "other");
        int iV = other.v();
        for (int i10 = 0; i10 < iV; i10++) {
            i1Var.m(other.l(i10), other.w(i10));
        }
    }

    @qd.m
    public static final <E> E p(@qd.l i1<E> i1Var, long j10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        E eG = i1Var.g(j10);
        if (eG == null) {
            i1Var.m(j10, e10);
        }
        return eG;
    }

    public static final <E> void q(@qd.l i1<E> i1Var, long j10) {
        Intrinsics.p(i1Var, "<this>");
        int iB = r.a.b(i1Var.f6008b, i1Var.f6010d, j10);
        if (iB >= 0) {
            Object[] objArr = i1Var.f6009c;
            Object obj = objArr[iB];
            Object obj2 = f6024a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                i1Var.f6007a = true;
            }
        }
    }

    public static final <E> boolean r(@qd.l i1<E> i1Var, long j10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.i(j10);
        if (i10 < 0 || !Intrinsics.g(e10, i1Var.w(i10))) {
            return false;
        }
        i1Var.r(i10);
        return true;
    }

    public static final <E> void s(@qd.l i1<E> i1Var, int i10) {
        Intrinsics.p(i1Var, "<this>");
        Object[] objArr = i1Var.f6009c;
        Object obj = objArr[i10];
        Object obj2 = f6024a;
        if (obj != obj2) {
            objArr[i10] = obj2;
            i1Var.f6007a = true;
        }
    }

    @qd.m
    public static final <E> E t(@qd.l i1<E> i1Var, long j10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.i(j10);
        if (i10 < 0) {
            return null;
        }
        Object[] objArr = i1Var.f6009c;
        E e11 = (E) objArr[i10];
        objArr[i10] = e10;
        return e11;
    }

    public static final <E> boolean u(@qd.l i1<E> i1Var, long j10, E e10, E e11) {
        Intrinsics.p(i1Var, "<this>");
        int i10 = i1Var.i(j10);
        if (i10 < 0 || !Intrinsics.g(i1Var.f6009c[i10], e10)) {
            return false;
        }
        i1Var.f6009c[i10] = e11;
        return true;
    }

    public static final <E> void v(@qd.l i1<E> i1Var, int i10, E e10) {
        Intrinsics.p(i1Var, "<this>");
        if (!(i10 >= 0 && i10 < i1Var.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (i1Var.f6007a) {
            int i11 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i12;
        }
        i1Var.f6009c[i10] = e10;
    }

    public static final <E> int w(@qd.l i1<E> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        if (i1Var.f6007a) {
            int i10 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != f6024a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i11;
        }
        return i1Var.f6010d;
    }

    @qd.l
    public static final <E> String x(@qd.l i1<E> i1Var) {
        Intrinsics.p(i1Var, "<this>");
        if (i1Var.v() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i1Var.f6010d * 28);
        sb2.append('{');
        int i10 = i1Var.f6010d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(i1Var.l(i11));
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            E eW = i1Var.w(i11);
            if (eW != sb2) {
                sb2.append(eW);
            } else {
                sb2.append("(this Map)");
            }
        }
        return c.a(sb2, '}', "toString(...)");
    }

    public static final <E> E y(@qd.l i1<E> i1Var, int i10) {
        Intrinsics.p(i1Var, "<this>");
        if (!(i10 >= 0 && i10 < i1Var.f6010d)) {
            r.f.c("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (i1Var.f6007a) {
            int i11 = i1Var.f6010d;
            long[] jArr = i1Var.f6008b;
            Object[] objArr = i1Var.f6009c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != f6024a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            i1Var.f6007a = false;
            i1Var.f6010d = i12;
        }
        return (E) i1Var.f6009c[i10];
    }

    public static final <T> boolean z(@qd.l i1<T> i1Var, long j10) {
        Intrinsics.p(i1Var, "<this>");
        return i1Var.d(j10);
    }
}