package androidx.paging;

import androidx.paging.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u00046789B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u000eJ7\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0080@¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001d\u001a\u00020\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001aH&¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\u00020\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H&¢\u0006\u0004\b\u001f\u0010 J1\u0010!\u001a\u00020\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H&¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0010¢\u0006\u0004\b#\u0010$JC\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010%*\u00020\u00012\u001e\u0010(\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010'\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020'0&¢\u0006\u0004\b)\u0010*JC\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010%*\u00020\u00012\u001e\u0010(\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010'\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020'0+¢\u0006\u0004\b,\u0010-J7\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010%*\u00020\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020&¢\u0006\u0004\b.\u0010*J7\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010%*\u00020\u00012\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020+¢\u0006\u0004\b/\u0010-R \u00105\u001a\u00020\u00128\u0010X\u0090D¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010\u0006\u001a\u0004\b2\u00103¨\u0006:"}, d2 = {"Landroidx/paging/k2;", "", "Key", "Value", "Landroidx/paging/d0;", "<init>", "()V", "Landroidx/paging/k2$c;", "params", "Landroidx/paging/d0$a;", "L", "(Landroidx/paging/k2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/k2$d;", "J", "(Landroidx/paging/k2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "Lkotlinx/coroutines/n;", "continuation", "", "isAppend", "Landroidx/paging/k2$a;", "F", "(Lkotlinx/coroutines/n;Z)Landroidx/paging/k2$a;", "Landroidx/paging/d0$f;", "p", "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/k2$b;", "callback", "", "M", "(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V", "K", "(Landroidx/paging/k2$d;Landroidx/paging/k2$a;)V", "I", "item", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "ToValue", "Li/a;", "", "function", "Q", "(Li/a;)Landroidx/paging/k2;", "Lkotlin/Function1;", "R", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/k2;", "N", "O", "f", "Z", "i", "()Z", "G", "supportsPageDropping", "c", "d", "b", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "PageKeyedDataSource is deprecated and has been replaced by PagingSource", replaceWith = @ReplaceWith(expression = "PagingSource<Key, Value>", imports = {"androidx.paging.PagingSource"}))
@SourceDebugExtension({"SMAP\nPageKeyedDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n351#2,11:349\n351#2,11:360\n351#2,11:371\n1563#3:382\n1634#3,3:383\n1563#3:386\n1634#3,3:387\n*S KotlinDebug\n*F\n+ 1 PageKeyedDataSource.jvmAndAndroid.kt\nandroidx/paging/PageKeyedDataSource\n*L\n199#1:349,11\n233#1:360,11\n238#1:371,11\n341#1:382\n341#1:383,3\n346#1:386\n346#1:387,3\n*E\n"})
public abstract class k2<Key, Value> extends d0<Key, Value> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f60273f;

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00018\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/k2$a;", "Key", "Value", "", "<init>", "()V", "", "data", "adjacentPageKey", "", "a", "(Ljava/util/List;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a<Key, Value> {
        public abstract void a(@qd.l List<? extends Value> list, @qd.m Key key);
    }

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000e\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00018\u00022\b\u0010\f\u001a\u0004\u0018\u00018\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0010\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00030\u00062\b\u0010\u000b\u001a\u0004\u0018\u00018\u00022\b\u0010\f\u001a\u0004\u0018\u00018\u0002H&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/paging/k2$b;", "Key", "Value", "", "<init>", "()V", "", "data", "", "position", "totalCount", "previousPageKey", "nextPageKey", "", "a", "(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V", "b", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b<Key, Value> {
        public abstract void a(@qd.l List<? extends Value> list, int i10, int i11, @qd.m Key key, @qd.m Key key2);

        public abstract void b(@qd.l List<? extends Value> list, @qd.m Key key, @qd.m Key key2);
    }

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/paging/k2$c;", "", "Key", "", "requestedLoadSize", "", "placeholdersEnabled", "<init>", "(IZ)V", "a", "I", "b", "Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class c<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f60274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final boolean f60275b;

        public c(int i10, boolean z10) {
            this.f60274a = i10;
            this.f60275b = z10;
        }
    }

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00028\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/k2$d;", "", "Key", "key", "", "requestedLoadSize", "<init>", "(Ljava/lang/Object;I)V", "a", "Ljava/lang/Object;", "b", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class d<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final Key f60276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f60277b;

        public d(@qd.l Key key, int i10) {
            Intrinsics.p(key, "key");
            this.f60276a = key;
            this.f60277b = i10;
        }
    }

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/paging/k2$e", "Landroidx/paging/k2$a;", "", "data", "adjacentPageKey", "", "a", "(Ljava/util/List;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<Value>> f60278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f60279b;

        /* JADX WARN: Multi-variable type inference failed */
        e(kotlinx.coroutines.n<? super d0.a<Value>> nVar, boolean z10) {
            this.f60278a = nVar;
            this.f60279b = z10;
        }

        @Override // androidx.paging.k2.a
        public void a(List<? extends Value> data, Key key) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f60278a;
            Result.Companion companion = Result.f107742b;
            boolean z10 = this.f60279b;
            nVar.resumeWith(new d0.a(data, z10 ? null : key, z10 ? key : null, 0, 0, 24, null));
        }
    }

    /* JADX INFO: compiled from: PageKeyedDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001JA\u0010\n\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\f\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/paging/k2$f", "Landroidx/paging/k2$b;", "", "data", "", "position", "totalCount", "previousPageKey", "nextPageKey", "", "a", "(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V", "b", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends b<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<Value>> f60280a;

        /* JADX WARN: Multi-variable type inference failed */
        f(kotlinx.coroutines.n<? super d0.a<Value>> nVar) {
            this.f60280a = nVar;
        }

        @Override // androidx.paging.k2.b
        public void a(List<? extends Value> data, int i10, int i11, Key key, Key key2) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f60280a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(new d0.a(data, key, key2, i10, (i11 - data.size()) - i10));
        }

        @Override // androidx.paging.k2.b
        public void b(List<? extends Value> data, Key key, Key key2) {
            Intrinsics.p(data, "data");
            kotlinx.coroutines.n<d0.a<Value>> nVar = this.f60280a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(new d0.a(data, key, key2, 0, 0, 24, null));
        }
    }

    public k2() {
        super(d0.e.PAGE_KEYED);
    }

    public static final a B(k2 k2Var, kotlinx.coroutines.n nVar, boolean z10) {
        k2Var.getClass();
        return new e(nVar, z10);
    }

    private final a<Key, Value> F(kotlinx.coroutines.n<? super d0.a<Value>> nVar, boolean z10) {
        return new e(nVar, z10);
    }

    public static /* synthetic */ void G() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object H(d<Key> dVar, Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        I(dVar, new e(pVar, true));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object J(d<Key> dVar, Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        K(dVar, new e(pVar, false));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object L(c<Key> cVar, Continuation<? super d0.a<Value>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        M(cVar, new f(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List P(Function1 function1, List list) {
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

    public abstract void I(@qd.l d<Key> dVar, @qd.l a<Key, Value> aVar);

    public abstract void K(@qd.l d<Key> dVar, @qd.l a<Key, Value> aVar);

    public abstract void M(@qd.l c<Key> cVar, @qd.l b<Key, Value> bVar);

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final <ToValue> k2<Key, ToValue> q(@qd.l final i.a<Value, ToValue> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.h2
            @Override // i.a
            public final Object apply(Object obj) {
                return k2.s(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final <ToValue> k2<Key, ToValue> r(@qd.l final Function1<? super Value, ? extends ToValue> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.j2
            @Override // i.a
            public final Object apply(Object obj) {
                return k2.P(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final <ToValue> k2<Key, ToValue> u(@qd.l i.a<List<Value>, List<ToValue>> function) {
        Intrinsics.p(function, "function");
        return new n5(this, function);
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final <ToValue> k2<Key, ToValue> v(@qd.l final Function1<? super List<? extends Value>, ? extends List<? extends ToValue>> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.i2
            @Override // i.a
            public final Object apply(Object obj) {
                return k2.w(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    public Key h(@qd.l Value item) {
        Intrinsics.p(item, "item");
        throw new IllegalStateException("Cannot get key by item in pageKeyedDataSource");
    }

    @Override // androidx.paging.d0
    public boolean i() {
        return this.f60273f;
    }

    @Override // androidx.paging.d0
    @qd.m
    public final Object p(@qd.l d0.f<Key> fVar, @qd.l Continuation<? super d0.a<Value>> continuation) {
        if (fVar.e() == r1.REFRESH) {
            return L(new c<>(fVar.a(), fVar.d()), continuation);
        }
        if (fVar.b() == null) {
            return d0.a.f59872f.b();
        }
        if (fVar.e() == r1.PREPEND) {
            return J(new d<>(fVar.b(), fVar.c()), continuation);
        }
        if (fVar.e() == r1.APPEND) {
            return H(new d<>(fVar.b(), fVar.c()), continuation);
        }
        throw new IllegalArgumentException("Unsupported type " + fVar.e());
    }
}