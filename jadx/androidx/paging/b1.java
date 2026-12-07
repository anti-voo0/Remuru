package androidx.paging;

import androidx.paging.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\t\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u00042345B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0080@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u0004\u0018\u00018\u0000*\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u0004\u0018\u00018\u0000*\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0012J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0081@¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0081@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0081@¢\u0006\u0004\b\u001a\u0010\u0019J+\u0010\u001e\u001a\u00020\u001d2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001bH&¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010!\u001a\u00020\u001d2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010 H&¢\u0006\u0004\b!\u0010\"J+\u0010#\u001a\u00020\u001d2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010 H&¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H&¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H\u0010¢\u0006\u0004\b'\u0010&JC\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010(*\u00020\u00012\u001e\u0010*\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00100)¢\u0006\u0004\b+\u0010,JC\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010(*\u00020\u00012\u001e\u0010*\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00100-¢\u0006\u0004\b.\u0010/J7\u00100\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010(*\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020)¢\u0006\u0004\b0\u0010,J7\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010(*\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020-¢\u0006\u0004\b1\u0010/¨\u00066"}, d2 = {"Landroidx/paging/b1;", "", "Key", "Value", "Landroidx/paging/d0;", "<init>", "()V", "Lkotlinx/coroutines/n;", "Landroidx/paging/d0$a;", "androidx/paging/b1$f", "C", "(Lkotlinx/coroutines/n;)Landroidx/paging/b1$f;", "Landroidx/paging/d0$f;", "params", "p", "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "F", "(Ljava/util/List;)Ljava/lang/Object;", "E", "Landroidx/paging/b1$c;", "L", "(Landroidx/paging/b1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/b1$d;", "J", "(Landroidx/paging/b1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "Landroidx/paging/b1$b;", "callback", "", "K", "(Landroidx/paging/b1$c;Landroidx/paging/b1$b;)V", "Landroidx/paging/b1$a;", "G", "(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V", "I", "item", "D", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "ToValue", "Li/a;", "function", "P", "(Li/a;)Landroidx/paging/b1;", "Lkotlin/Function1;", "Q", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/b1;", "M", "N", "c", "d", "b", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "ItemKeyedDataSource is deprecated and has been replaced by PagingSource", replaceWith = @ReplaceWith(expression = "PagingSource<Key, Value>", imports = {"androidx.paging.PagingSource"}))
@SourceDebugExtension({"SMAP\nItemKeyedDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/ItemKeyedDataSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,335:1\n1#2:336\n351#3,11:337\n351#3,11:348\n351#3,11:359\n1563#4:370\n1634#4,3:371\n1563#4:374\n1634#4,3:375\n*S KotlinDebug\n*F\n+ 1 ItemKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/ItemKeyedDataSource\n*L\n182#1:337,11\n221#1:348,11\n227#1:359,11\n328#1:370\n328#1:371,3\n333#1:374\n333#1:375,3\n*E\n"})
public abstract class b1<Key, Value> extends d0<Key, Value> {

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/paging/b1$a;", "Value", "", "<init>", "()V", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a<Value> {
        public abstract void a(@qd.l List<? extends Value> list);
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/paging/b1$b;", "Value", "Landroidx/paging/b1$a;", "<init>", "()V", "", "data", "", "position", "totalCount", "", "b", "(Ljava/util/List;II)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b<Value> extends a<Value> {
        public abstract void b(@qd.l List<? extends Value> list, int i10, int i11);
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00018\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/paging/b1$c;", "", "Key", "requestedInitialKey", "", "requestedLoadSize", "", "placeholdersEnabled", "<init>", "(Ljava/lang/Object;IZ)V", "a", "Ljava/lang/Object;", "b", "I", "c", "Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class c<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        @JvmField
        public final Key f59626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f59627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JvmField
        public final boolean f59628c;

        public c(@qd.m Key key, int i10, boolean z10) {
            this.f59626a = key;
            this.f59627b = i10;
            this.f59628c = z10;
        }
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00028\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/b1$d;", "", "Key", "key", "", "requestedLoadSize", "<init>", "(Ljava/lang/Object;I)V", "a", "Ljava/lang/Object;", "b", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class d<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final Key f59629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f59630b;

        public d(@qd.l Key key, int i10) {
            Intrinsics.p(key, "key");
            this.f59629a = key;
            this.f59630b = i10;
        }
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59631a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59631a = iArr;
        }
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/b1$f", "Landroidx/paging/b1$a;", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends a<Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<Value>> f59632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1<Key, Value> f59633b;

        /* JADX WARN: Multi-variable type inference failed */
        f(kotlinx.coroutines.n<? super d0.a<Value>> nVar, b1<Key, Value> b1Var) {
            this.f59632a = nVar;
            this.f59633b = b1Var;
        }

        @Override // androidx.paging.b1.a
        public void a(List<? extends Value> data) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f59632a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(new d0.a(data, this.f59633b.F(data), this.f59633b.E(data), 0, 0, 24, null));
        }
    }

    /* JADX INFO: compiled from: ItemKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/paging/b1$g", "Landroidx/paging/b1$b;", "", "data", "", "position", "totalCount", "", "b", "(Ljava/util/List;II)V", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends b<Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<Value>> f59634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1<Key, Value> f59635b;

        /* JADX WARN: Multi-variable type inference failed */
        g(kotlinx.coroutines.n<? super d0.a<Value>> nVar, b1<Key, Value> b1Var) {
            this.f59634a = nVar;
            this.f59635b = b1Var;
        }

        @Override // androidx.paging.b1.a
        public void a(List<? extends Value> data) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f59634a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(new d0.a(data, this.f59635b.F(data), this.f59635b.E(data), 0, 0, 24, null));
        }

        @Override // androidx.paging.b1.b
        public void b(List<? extends Value> data, int i10, int i11) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f59634a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(new d0.a(data, this.f59635b.F(data), this.f59635b.E(data), i10, (i11 - data.size()) - i10));
        }
    }

    public b1() {
        super(d0.e.ITEM_KEYED);
    }

    public static final f B(b1 b1Var, kotlinx.coroutines.n nVar) {
        b1Var.getClass();
        return new f(nVar, b1Var);
    }

    private final f C(kotlinx.coroutines.n<? super d0.a<Value>> nVar) {
        return new f(nVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List O(Function1 function1, List list) {
        Intrinsics.m(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(i.a aVar, List list) {
        Intrinsics.m(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(Function1 function1, List list) {
        Intrinsics.m(list);
        return (List) function1.invoke(list);
    }

    @qd.l
    public abstract Key D(@qd.l Value value);

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final Key E(@qd.l List<? extends Value> list) {
        Intrinsics.p(list, "<this>");
        Object objA3 = CollectionsKt.A3(list);
        if (objA3 != null) {
            return (Key) D(objA3);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final Key F(@qd.l List<? extends Value> list) {
        Intrinsics.p(list, "<this>");
        Object objL2 = CollectionsKt.L2(list);
        if (objL2 != null) {
            return (Key) D(objL2);
        }
        return null;
    }

    public abstract void G(@qd.l d<Key> dVar, @qd.l a<Value> aVar);

    @qd.m
    @androidx.annotation.m1
    public final Object H(@qd.l d<Key> dVar, @qd.l Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        G(dVar, new f(pVar, this));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public abstract void I(@qd.l d<Key> dVar, @qd.l a<Value> aVar);

    @qd.m
    @androidx.annotation.m1
    public final Object J(@qd.l d<Key> dVar, @qd.l Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        I(dVar, new f(pVar, this));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    public abstract void K(@qd.l c<Key> cVar, @qd.l b<Value> bVar);

    @qd.m
    @androidx.annotation.m1
    public final Object L(@qd.l c<Key> cVar, @qd.l Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        K(cVar, new g(pVar, this));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final <ToValue> b1<Key, ToValue> q(@qd.l final i.a<Value, ToValue> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.a1
            @Override // i.a
            public final Object apply(Object obj) {
                return b1.s(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final <ToValue> b1<Key, ToValue> r(@qd.l final Function1<? super Value, ? extends ToValue> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.y0
            @Override // i.a
            public final Object apply(Object obj) {
                return b1.O(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final <ToValue> b1<Key, ToValue> u(@qd.l i.a<List<Value>, List<ToValue>> function) {
        Intrinsics.p(function, "function");
        return new m5(this, function);
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final <ToValue> b1<Key, ToValue> v(@qd.l final Function1<? super List<? extends Value>, ? extends List<? extends ToValue>> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.z0
            @Override // i.a
            public final Object apply(Object obj) {
                return b1.w(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    public Key h(@qd.l Value item) {
        Intrinsics.p(item, "item");
        return D(item);
    }

    @Override // androidx.paging.d0
    @qd.m
    public final Object p(@qd.l d0.f<Key> fVar, @qd.l Continuation<? super d0.a<Value>> continuation) {
        int i10 = e.f59631a[fVar.e().ordinal()];
        if (i10 == 1) {
            return L(new c<>(fVar.b(), fVar.a(), fVar.d()), continuation);
        }
        if (i10 == 2) {
            Key keyB = fVar.b();
            Intrinsics.m(keyB);
            return J(new d<>(keyB, fVar.c()), continuation);
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Key keyB2 = fVar.b();
        Intrinsics.m(keyB2);
        return H(new d<>(keyB2, fVar.c()), continuation);
    }
}