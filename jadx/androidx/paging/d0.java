package androidx.paging;

import androidx.paging.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b&\u0018\u0000 :*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0006,1\u0016#:(B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\b*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJE\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\b*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\n0\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\b*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\rJ9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\b*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH @¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0001H ¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0010X\u0090D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u00020+8\u0010X\u0090D¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R\u0014\u00107\u001a\u0002048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00109\u001a\u00020+8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010/¨\u0006;"}, d2 = {"Landroidx/paging/d0;", "", "Key", "Value", "Landroidx/paging/d0$e;", "type", "<init>", "(Landroidx/paging/d0$e;)V", "ToValue", "Li/a;", "", "function", "u", "(Li/a;)Landroidx/paging/d0;", "Lkotlin/Function1;", "v", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0;", "q", "r", "Landroidx/paging/d0$d;", "onInvalidatedCallback", "", "f", "(Landroidx/paging/d0$d;)V", "x", "k", "()V", "Landroidx/paging/d0$f;", "params", "Landroidx/paging/d0$a;", "p", "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "item", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Landroidx/paging/d0$e;", "j", "()Landroidx/paging/d0$e;", "Landroidx/paging/w0;", "b", "Landroidx/paging/w0;", "invalidateCallbackTracker", "", "c", "Z", "n", "()Z", "isContiguous", "d", "i", "supportsPageDropping", "", "g", "()I", "invalidateCallbackCount", "o", "isInvalid", "e", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,509:1\n1563#2:510\n1634#2,3:511\n*S KotlinDebug\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource\n*L\n294#1:510\n294#1:511,3\n*E\n"})
public abstract class d0<Key, Value> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f59867e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e f59868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w0<d> f59869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f59870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f59871d;

    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00030\u0007\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u001e\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/d0$b;", "", "<init>", "()V", "A", "B", "Li/a;", "", "function", "source", "a", "(Li/a;Ljava/util/List;)Ljava/util/List;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.l
        public final <A, B> List<B> a(@qd.l i.a<List<A>, List<B>> function, @qd.l List<? extends A> source) {
            Intrinsics.p(function, "function");
            Intrinsics.p(source, "source");
            List<B> listApply = function.apply(source);
            if (listApply.size() == source.size()) {
                return listApply;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u0000\"\b\b\u0004\u0010\t*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\nH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u0000\"\b\b\u0004\u0010\t*\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u0000\"\b\b\u0004\u0010\t*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\u00110\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJE\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00040\u0000\"\b\b\u0004\u0010\t*\u00020\u00012\u001e\u0010\u000b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\u00110\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J+\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00170\u00162\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/paging/d0$c;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/d0;", "i", "()Landroidx/paging/d0;", "ToValue", "Li/a;", "function", "j", "(Li/a;)Landroidx/paging/d0$c;", "Lkotlin/Function1;", "k", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/d0$c;", "", "n", "o", "Lkotlinx/coroutines/m0;", "fetchDispatcher", "Lkotlin/Function0;", "Landroidx/paging/w3;", "f", "(Lkotlinx/coroutines/m0;)Lkotlin/jvm/functions/Function0;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource$Factory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,509:1\n1563#2:510\n1634#2,3:511\n1563#2:514\n1634#2,3:515\n*S KotlinDebug\n*F\n+ 1 DataSource.jvmAndAndroid.kt\nandroidx/paging/DataSource$Factory\n*L\n167#1:510\n167#1:511,3\n187#1:514\n187#1:515,3\n*E\n"})
    public static abstract class c<Key, Value> {

        /* JADX INFO: Add missing generic type declarations: [ToValue] */
        /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001b\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/paging/d0$c$a", "Landroidx/paging/d0$c;", "Landroidx/paging/d0;", "i", "()Landroidx/paging/d0;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a<ToValue> extends c<Key, ToValue> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c<Key, Value> f59878a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i.a<List<Value>, List<ToValue>> f59879b;

            a(c<Key, Value> cVar, i.a<List<Value>, List<ToValue>> aVar) {
                this.f59878a = cVar;
                this.f59879b = aVar;
            }

            @Override // androidx.paging.d0.c
            public d0<Key, ToValue> i() {
                return this.f59878a.i().u(this.f59879b);
            }
        }

        public static /* synthetic */ Function0 g(c cVar, kotlinx.coroutines.m0 m0Var, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asPagingSourceFactory");
            }
            if ((i10 & 1) != 0) {
                m0Var = kotlinx.coroutines.j1.c();
            }
            return cVar.f(m0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final w3 h(kotlinx.coroutines.m0 m0Var, c cVar) {
            return new i1(m0Var, cVar.i());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List l(i.a aVar, List list) {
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
        public static final List m(Function1 function1, List list) {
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
        public static final List p(Function1 function1, List list) {
            Intrinsics.m(list);
            return (List) function1.invoke(list);
        }

        @JvmOverloads
        @qd.l
        public final Function0<w3<Key, Value>> e() {
            return g(this, null, 1, null);
        }

        @JvmOverloads
        @qd.l
        public final Function0<w3<Key, Value>> f(@qd.l final kotlinx.coroutines.m0 fetchDispatcher) {
            Intrinsics.p(fetchDispatcher, "fetchDispatcher");
            return new f5(fetchDispatcher, new Function0() { // from class: androidx.paging.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return d0.c.h(fetchDispatcher, this);
                }
            });
        }

        @qd.l
        public abstract d0<Key, Value> i();

        @qd.l
        public <ToValue> c<Key, ToValue> j(@qd.l final i.a<Value, ToValue> function) {
            Intrinsics.p(function, "function");
            return n(new i.a() { // from class: androidx.paging.e0
                @Override // i.a
                public final Object apply(Object obj) {
                    return d0.c.l(function, (List) obj);
                }
            });
        }

        public /* synthetic */ c k(final Function1 function) {
            Intrinsics.p(function, "function");
            return n(new i.a() { // from class: androidx.paging.g0
                @Override // i.a
                public final Object apply(Object obj) {
                    return d0.c.m(function, (List) obj);
                }
            });
        }

        @qd.l
        public <ToValue> c<Key, ToValue> n(@qd.l i.a<List<Value>, List<ToValue>> function) {
            Intrinsics.p(function, "function");
            return new a(this, function);
        }

        public /* synthetic */ c o(final Function1 function) {
            Intrinsics.p(function, "function");
            return n(new i.a() { // from class: androidx.paging.h0
                @Override // i.a
                public final Object apply(Object obj) {
                    return d0.c.p(function, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/paging/d0$d;", "", "", "a", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface d {
        @androidx.annotation.d
        void a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/d0$e;", "", "<init>", "(Ljava/lang/String;I)V", "POSITIONAL", "PAGE_KEYED", "ITEM_KEYED", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e POSITIONAL = new e("POSITIONAL", 0);
        public static final e PAGE_KEYED = new e("PAGE_KEYED", 1);
        public static final e ITEM_KEYED = new e("ITEM_KEYED", 2);

        static {
            e[] eVarArrA = a();
            $VALUES = eVarArrA;
            $ENTRIES = EnumEntriesKt.c(eVarArrA);
        }

        private e(String str, int i10) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{POSITIONAL, PAGE_KEYED, ITEM_KEYED};
        }

        @qd.l
        public static EnumEntries<e> b() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\r\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/paging/d0$f;", "", "K", "Landroidx/paging/r1;", "type", "key", "", "initialLoadSize", "", "placeholdersEnabled", "pageSize", "<init>", "(Landroidx/paging/r1;Ljava/lang/Object;IZI)V", "a", "Landroidx/paging/r1;", "e", "()Landroidx/paging/r1;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "I", "()I", "d", "Z", "()Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final r1 f59880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final K f59881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f59883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f59884e;

        public f(@qd.l r1 type, @qd.m K k10, int i10, boolean z10, int i11) {
            Intrinsics.p(type, "type");
            this.f59880a = type;
            this.f59881b = k10;
            this.f59882c = i10;
            this.f59883d = z10;
            this.f59884e = i11;
            if (type != r1.REFRESH && k10 == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }

        public final int a() {
            return this.f59882c;
        }

        @qd.m
        public final K b() {
            return this.f59881b;
        }

        public final int c() {
            return this.f59884e;
        }

        public final boolean d() {
            return this.f59883d;
        }

        @qd.l
        public final r1 e() {
            return this.f59880a;
        }
    }

    public d0(@qd.l e type) {
        Intrinsics.p(type, "type");
        this.f59868a = type;
        this.f59869b = new w0<>(new b0(), new Function0() { // from class: androidx.paging.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f59733a.o());
            }
        });
        this.f59870c = true;
        this.f59871d = true;
    }

    public static boolean d(d0 d0Var) {
        return d0Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(d it) {
        Intrinsics.p(it, "it");
        it.a();
        return Unit.f107790a;
    }

    private static final boolean m(d0 d0Var) {
        return d0Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(i.a aVar, List list) {
        Intrinsics.p(list, "list");
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object t(Function1 function1, Object obj) {
        Intrinsics.m(obj);
        return function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(Function1 function1, List list) {
        Intrinsics.m(list);
        return (List) function1.invoke(list);
    }

    @androidx.annotation.d
    public void f(@qd.l d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f59869b.d(onInvalidatedCallback);
    }

    @androidx.annotation.m1
    public final int g() {
        return this.f59869b.a();
    }

    @qd.l
    public abstract Key h(@qd.l Value value);

    public boolean i() {
        return this.f59871d;
    }

    @qd.l
    public final e j() {
        return this.f59868a;
    }

    @androidx.annotation.d
    public void k() {
        this.f59869b.c();
    }

    public boolean n() {
        return this.f59870c;
    }

    @androidx.annotation.n1
    public boolean o() {
        return this.f59869b.b();
    }

    @qd.m
    public abstract Object p(@qd.l f<Key> fVar, @qd.l Continuation<? super a<Value>> continuation);

    @qd.l
    public <ToValue> d0<Key, ToValue> q(@qd.l final i.a<Value, ToValue> function) {
        Intrinsics.p(function, "function");
        return v(new Function1() { // from class: androidx.paging.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d0.s(function, (List) obj);
            }
        });
    }

    public /* synthetic */ d0 r(final Function1 function) {
        Intrinsics.p(function, "function");
        return q(new i.a() { // from class: androidx.paging.z
            @Override // i.a
            public final Object apply(Object obj) {
                return d0.t(function, obj);
            }
        });
    }

    @qd.l
    public <ToValue> d0<Key, ToValue> u(@qd.l i.a<List<Value>, List<ToValue>> function) {
        Intrinsics.p(function, "function");
        return new l5(this, function);
    }

    public /* synthetic */ d0 v(final Function1 function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.a0
            @Override // i.a
            public final Object apply(Object obj) {
                return d0.w(function, (List) obj);
            }
        });
    }

    @androidx.annotation.d
    public void x(@qd.l d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f59869b.e(onInvalidatedCallback);
    }

    /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 \u001d*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0014B?\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/paging/d0$a;", "", "Value", "", "data", "prevKey", "nextKey", "", "itemsBefore", "itemsAfter", "<init>", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V", "pageSize", "", "e", "(I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "c", "I", "()I", "f", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<Value> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        public static final C0504a f59872f = new C0504a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final List<Value> f59873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Object f59874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final Object f59875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f59877e;

        /* JADX INFO: renamed from: androidx.paging.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataSource.jvmAndAndroid.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00030\u0005\"\b\b\u0003\u0010\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00040\u0005\"\b\b\u0003\u0010\b*\u00020\u0001\"\b\b\u0004\u0010\t*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00030\u00052\u001e\u0010\r\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\f0\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/paging/d0$a$a;", "", "<init>", "()V", "T", "Landroidx/paging/d0$a;", "b", "()Landroidx/paging/d0$a;", "ToValue", "Value", "result", "Li/a;", "", "function", "a", "(Landroidx/paging/d0$a;Li/a;)Landroidx/paging/d0$a;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0504a {
            private C0504a() {
            }

            @qd.l
            public final <ToValue, Value> a<Value> a(@qd.l a<ToValue> result, @qd.l i.a<List<ToValue>, List<Value>> function) {
                Intrinsics.p(result, "result");
                Intrinsics.p(function, "function");
                return new a<>(d0.f59867e.a(function, result.f59873a), result.d(), result.c(), result.b(), result.a());
            }

            @qd.l
            public final <T> a<T> b() {
                return new a<>(EmptyList.f107855a, null, null, 0, 0);
            }

            public C0504a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l List<? extends Value> data, @qd.m Object obj, @qd.m Object obj2, int i10, int i11) {
            Intrinsics.p(data, "data");
            this.f59873a = data;
            this.f59874b = obj;
            this.f59875c = obj2;
            this.f59876d = i10;
            this.f59877e = i11;
            if (i10 < 0 && i10 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Position must be non-negative");
            }
            if (data.isEmpty() && (i10 > 0 || i11 > 0)) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
            if (i11 < 0 && i11 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
        }

        public final int a() {
            return this.f59877e;
        }

        public final int b() {
            return this.f59876d;
        }

        @qd.m
        public final Object c() {
            return this.f59875c;
        }

        @qd.m
        public final Object d() {
            return this.f59874b;
        }

        public final void e(int i10) {
            int i11;
            if (this.f59876d == Integer.MIN_VALUE || (i11 = this.f59877e) == Integer.MIN_VALUE) {
                throw new IllegalStateException("Placeholders requested, but totalCount not provided. Please call the three-parameter onResult method, or disable placeholders in the PagedList.Config");
            }
            if (i11 <= 0 || this.f59873a.size() % i10 == 0) {
                if (this.f59876d % i10 == 0) {
                    return;
                }
                throw new IllegalArgumentException("Initial load must be pageSize aligned.Position = " + this.f59876d + ", pageSize = " + i10);
            }
            int size = this.f59873a.size() + this.f59876d + this.f59877e;
            StringBuilder sb2 = new StringBuilder("PositionalDataSource requires initial load size to be a multiple of page size to support internal tiling. loadSize ");
            sb2.append(this.f59873a.size());
            sb2.append(", position ");
            androidx.compose.ui.spatial.d.a(sb2, this.f59876d, ", totalCount ", size, ", pageSize ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }

        public boolean equals(@qd.m Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (Intrinsics.g(this.f59873a, aVar.f59873a) && Intrinsics.g(this.f59874b, aVar.f59874b) && Intrinsics.g(this.f59875c, aVar.f59875c) && this.f59876d == aVar.f59876d && this.f59877e == aVar.f59877e) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ a(List list, Object obj, Object obj2, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, obj, obj2, (i12 & 8) != 0 ? Integer.MIN_VALUE : i10, (i12 & 16) != 0 ? Integer.MIN_VALUE : i11);
        }
    }
}