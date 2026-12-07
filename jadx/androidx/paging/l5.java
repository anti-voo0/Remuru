package androidx.paging;

import androidx.paging.d0;
import java.util.IdentityHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WrapperDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u0002H\u0010¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0090@¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR,\u0010\t\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010$\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/paging/l5;", "", "Key", "ValueFrom", "ValueTo", "Landroidx/paging/d0;", "source", "Li/a;", "", "listFunction", "<init>", "(Landroidx/paging/d0;Li/a;)V", "Landroidx/paging/d0$d;", "onInvalidatedCallback", "", "f", "(Landroidx/paging/d0$d;)V", "x", "k", "()V", "item", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "dest", "z", "(Ljava/util/List;Ljava/util/List;)V", "Landroidx/paging/d0$f;", "params", "Landroidx/paging/d0$a;", "p", "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/d0;", "g", "Li/a;", "Ljava/util/IdentityHashMap;", "Ljava/util/IdentityHashMap;", "keyMap", "", "o", "()Z", "isInvalid", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class l5<Key, ValueFrom, ValueTo> extends d0<Key, ValueTo> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final d0<Key, ValueFrom> f60326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final i.a<List<ValueFrom>, List<ValueTo>> f60327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final IdentityHashMap<ValueTo, Key> f60328h;

    /* JADX INFO: compiled from: WrapperDataSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60329a;

        static {
            int[] iArr = new int[d0.e.values().length];
            try {
                iArr[d0.e.ITEM_KEYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f60329a = iArr;
        }
    }

    /* JADX INFO: compiled from: WrapperDataSource.jvmAndAndroid.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.WrapperDataSource", f = "WrapperDataSource.jvmAndAndroid.kt", i = {0}, l = {72}, m = "load$suspendImpl", n = {"$this"}, s = {"L$0"}, v = 1)
    static final class b<Key, ValueFrom, ValueTo> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f60331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l5<Key, ValueFrom, ValueTo> f60332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60333d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l5<Key, ValueFrom, ValueTo> l5Var, Continuation<? super b> continuation) {
            super(continuation);
            this.f60332c = l5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60331b = obj;
            this.f60333d |= Integer.MIN_VALUE;
            return l5.y(this.f60332c, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(@qd.l d0<Key, ValueFrom> source, @qd.l i.a<List<ValueFrom>, List<ValueTo>> listFunction) {
        super(source.j());
        Intrinsics.p(source, "source");
        Intrinsics.p(listFunction, "listFunction");
        this.f60326f = source;
        this.f60327g = listFunction;
        this.f60328h = a.f60329a[source.j().ordinal()] == 1 ? new IdentityHashMap<>() : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <Key, ValueFrom, ValueTo> Object y(l5<Key, ValueFrom, ValueTo> l5Var, d0.f<Key> fVar, Continuation<? super d0.a<ValueTo>> continuation) {
        b bVar;
        l5 l5Var2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f60333d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f60333d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(l5Var, continuation);
            }
        }
        Object objP = bVar.f60331b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f60333d;
        if (i11 == 0) {
            ResultKt.n(objP);
            d0<Key, ValueFrom> d0Var = ((l5) l5Var).f60326f;
            bVar.f60330a = l5Var;
            bVar.f60333d = 1;
            objP = d0Var.p(fVar, bVar);
            l5Var2 = l5Var;
            if (objP == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z10 = (l5<Key, ValueFrom, ValueTo>) ((l5) bVar.f60330a);
            ResultKt.n(objP);
            l5Var2 = z10;
        }
        d0.a aVar = (d0.a) objP;
        d0.a aVarA = d0.a.f59872f.a(aVar, l5Var2.f60327g);
        l5Var2.z(aVar.f59873a, aVarA.f59873a);
        return aVarA;
    }

    @Override // androidx.paging.d0
    public void f(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60326f.f(onInvalidatedCallback);
    }

    @Override // androidx.paging.d0
    @qd.l
    public Key h(@qd.l ValueTo item) {
        Key key;
        Intrinsics.p(item, "item");
        IdentityHashMap<ValueTo, Key> identityHashMap = this.f60328h;
        if (identityHashMap == null) {
            throw new IllegalStateException("Cannot get key by item in non-item keyed DataSource");
        }
        synchronized (identityHashMap) {
            key = this.f60328h.get(item);
            Intrinsics.m(key);
        }
        return key;
    }

    @Override // androidx.paging.d0
    public void k() {
        this.f60326f.k();
    }

    @Override // androidx.paging.d0
    public boolean o() {
        return this.f60326f.o();
    }

    @Override // androidx.paging.d0
    @qd.m
    public Object p(@qd.l d0.f<Key> fVar, @qd.l Continuation<? super d0.a<ValueTo>> continuation) {
        return y(this, fVar, continuation);
    }

    @Override // androidx.paging.d0
    public void x(@qd.l d0.d onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60326f.x(onInvalidatedCallback);
    }

    public final void z(@qd.l List<? extends ValueFrom> source, @qd.l List<? extends ValueTo> dest) {
        Intrinsics.p(source, "source");
        Intrinsics.p(dest, "dest");
        IdentityHashMap<ValueTo, Key> identityHashMap = this.f60328h;
        if (identityHashMap != null) {
            synchronized (identityHashMap) {
                try {
                    int size = dest.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        IdentityHashMap<ValueTo, Key> identityHashMap2 = this.f60328h;
                        ValueTo valueto = dest.get(i10);
                        d0<Key, ValueFrom> d0Var = this.f60326f;
                        Intrinsics.n(d0Var, "null cannot be cast to non-null type androidx.paging.ItemKeyedDataSource<Key of androidx.paging.WrapperDataSource, ValueFrom of androidx.paging.WrapperDataSource>");
                        identityHashMap2.put(valueto, (Key) ((b1) d0Var).D(source.get(i10)));
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}