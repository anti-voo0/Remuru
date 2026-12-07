package coil3;

import coil3.decode.k;
import coil3.fetch.j;
import coil3.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ComponentRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001*BÃ\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u00124\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u0002\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ?\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J?\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00052\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-RD\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010+R(\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010+R=\u00106\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u0010-R!\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b3\u0010-¨\u00068"}, d2 = {"Lcoil3/h;", "", "", "Lcoil3/intercept/c;", "interceptors", "Lkotlin/Pair;", "Lo4/c;", "Lkotlin/reflect/KClass;", "mappers", "Ln4/c;", "keyers", "Lkotlin/Function0;", "Lcoil3/fetch/j$a;", "lazyFetcherFactories", "Lcoil3/decode/k$a;", "lazyDecoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Lcoil3/request/p;", "options", "k", "(Ljava/lang/Object;Lcoil3/request/p;)Ljava/lang/Object;", "", "j", "(Ljava/lang/Object;Lcoil3/request/p;)Ljava/lang/String;", "Lcoil3/t;", "imageLoader", "", "startIndex", "Lcoil3/fetch/j;", "q", "(Ljava/lang/Object;Lcoil3/request/p;Lcoil3/t;I)Lkotlin/Pair;", "Lcoil3/fetch/o;", "result", "Lcoil3/decode/k;", "n", "(Lcoil3/fetch/o;Lcoil3/request/p;Lcoil3/t;I)Lkotlin/Pair;", "Lcoil3/h$a;", "l", "()Lcoil3/h$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "i", "c", "h", "d", "e", "f", "Lkotlin/Lazy;", "fetcherFactories", "decoderFactories", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComponentRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n43#2,2:200\n46#2:203\n43#2,4:204\n69#2,5:208\n69#2,5:213\n1#3:202\n*S KotlinDebug\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry\n*L\n48#1:200,2\n48#1:203\n63#1:204,4\n33#1:208,5\n37#1:213,5\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<coil3.intercept.c> f69126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<Pair<o4.c<? extends Object, ? extends Object>, KClass<? extends Object>>> f69127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<Pair<n4.c<? extends Object>, KClass<? extends Object>>> f69128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private List<? extends Function0<? extends List<? extends Pair<? extends j.a<? extends Object>, ? extends KClass<? extends Object>>>>> f69129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private List<? extends Function0<? extends List<? extends k.a>>> f69130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Lazy f69131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f69132g;

    public /* synthetic */ h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(h hVar) {
        List<? extends Function0<? extends List<? extends k.a>>> list = hVar.f69130e;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionsKt.s0(arrayList, list.get(i10).invoke());
        }
        hVar.f69130e = EmptyList.f107855a;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(h hVar) {
        List<? extends Function0<? extends List<? extends Pair<? extends j.a<? extends Object>, ? extends KClass<? extends Object>>>>> list = hVar.f69129d;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            CollectionsKt.s0(arrayList, list.get(i10).invoke());
        }
        hVar.f69129d = EmptyList.f107855a;
        return arrayList;
    }

    public static /* synthetic */ Pair o(h hVar, coil3.fetch.o oVar, coil3.request.p pVar, t tVar, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return hVar.n(oVar, pVar, tVar, i10);
    }

    public static /* synthetic */ Pair r(h hVar, Object obj, coil3.request.p pVar, t tVar, int i10, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return hVar.q(obj, pVar, tVar, i10);
    }

    @qd.l
    public final List<k.a> e() {
        return (List) this.f69132g.getValue();
    }

    @qd.l
    public final List<Pair<j.a<? extends Object>, KClass<? extends Object>>> f() {
        return (List) this.f69131f.getValue();
    }

    @qd.l
    public final List<coil3.intercept.c> g() {
        return this.f69126a;
    }

    @qd.l
    public final List<Pair<n4.c<? extends Object>, KClass<? extends Object>>> h() {
        return this.f69128c;
    }

    @qd.l
    public final List<Pair<o4.c<? extends Object, ? extends Object>, KClass<? extends Object>>> i() {
        return this.f69127b;
    }

    @qd.m
    public final String j(@qd.l Object obj, @qd.l coil3.request.p pVar) {
        List<Pair<n4.c<? extends Object>, KClass<? extends Object>>> list = this.f69128c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair<n4.c<? extends Object>, KClass<? extends Object>> pair = list.get(i10);
            n4.c<? extends Object> cVarA = pair.a();
            if (pair.b().M(obj)) {
                Intrinsics.n(cVarA, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strA = cVarA.a(obj, pVar);
                if (strA != null) {
                    return strA;
                }
            }
        }
        return null;
    }

    @qd.l
    public final Object k(@qd.l Object obj, @qd.l coil3.request.p pVar) {
        List<Pair<o4.c<? extends Object, ? extends Object>, KClass<? extends Object>>> list = this.f69127b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair<o4.c<? extends Object, ? extends Object>, KClass<? extends Object>> pair = list.get(i10);
            o4.c<? extends Object, ? extends Object> cVarA = pair.a();
            if (pair.b().M(obj)) {
                Intrinsics.n(cVarA, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objA = cVarA.a(obj, pVar);
                if (objA != null) {
                    obj = objA;
                }
            }
        }
        return obj;
    }

    @qd.l
    public final a l() {
        return new a(this);
    }

    @qd.m
    @JvmOverloads
    public final Pair<coil3.decode.k, Integer> m(@qd.l coil3.fetch.o oVar, @qd.l coil3.request.p pVar, @qd.l t tVar) {
        return o(this, oVar, pVar, tVar, 0, 8, null);
    }

    @qd.m
    @JvmOverloads
    public final Pair<coil3.decode.k, Integer> n(@qd.l coil3.fetch.o oVar, @qd.l coil3.request.p pVar, @qd.l t tVar, int i10) {
        int size = e().size();
        while (i10 < size) {
            coil3.decode.k kVarA = e().get(i10).a(oVar, pVar, tVar);
            if (kVarA != null) {
                return new Pair<>(kVarA, Integer.valueOf(i10));
            }
            i10++;
        }
        return null;
    }

    @qd.m
    @JvmOverloads
    public final Pair<coil3.fetch.j, Integer> p(@qd.l Object obj, @qd.l coil3.request.p pVar, @qd.l t tVar) {
        return r(this, obj, pVar, tVar, 0, 8, null);
    }

    @qd.m
    @JvmOverloads
    public final Pair<coil3.fetch.j, Integer> q(@qd.l Object obj, @qd.l coil3.request.p pVar, @qd.l t tVar, int i10) {
        int size = f().size();
        while (i10 < size) {
            Pair<j.a<? extends Object>, KClass<? extends Object>> pair = f().get(i10);
            j.a<? extends Object> aVarA = pair.a();
            if (pair.b().M(obj)) {
                Intrinsics.n(aVarA, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                coil3.fetch.j jVarA = aVarA.a(obj, pVar, tVar);
                if (jVarA != null) {
                    return new Pair<>(jVarA, Integer.valueOf(i10));
                }
            }
            i10++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(List<? extends coil3.intercept.c> list, List<? extends Pair<? extends o4.c<? extends Object, ? extends Object>, ? extends KClass<? extends Object>>> list2, List<? extends Pair<? extends n4.c<? extends Object>, ? extends KClass<? extends Object>>> list3, List<? extends Function0<? extends List<? extends Pair<? extends j.a<? extends Object>, ? extends KClass<? extends Object>>>>> list4, List<? extends Function0<? extends List<? extends k.a>>> list5) {
        this.f69126a = list;
        this.f69127b = list2;
        this.f69128c = list3;
        this.f69129d = list4;
        this.f69130e = list5;
        this.f69131f = LazyKt.c(new Function0() { // from class: coil3.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.d(this.f68664a);
            }
        });
        this.f69132g = LazyKt.c(new Function0() { // from class: coil3.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.c(this.f68665a);
            }
        });
    }

    /* JADX INFO: compiled from: ComponentRegistry.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ.\u0010\u000e\u001a\u00020\u0000\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\fH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0012\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0016\u001a\u00020\u0000\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001c\u001a\u00020\u0000\"\n\b\u0000\u0010\u000b\u0018\u0001*\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0086\b¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010#\u001a\u00020\u00002.\u0010\u001b\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00100\"0!0 ¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020%¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0!0 ¢\u0006\u0004\b(\u0010$J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*R \u00100\u001a\b\u0012\u0004\u0012\u00020\u00070+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R@\u00103\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00100\"0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R<\u00106\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0014\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00100\"0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/RH\u00109\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u001a\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00100\"0!0 0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R,\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0!0 0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010/¨\u0006="}, d2 = {"Lcoil3/h$a;", "", "<init>", "()V", "Lcoil3/h;", "registry", "(Lcoil3/h;)V", "Lcoil3/intercept/c;", "interceptor", "j", "(Lcoil3/intercept/c;)Lcoil3/h$a;", "T", "Lo4/c;", "mapper", "m", "(Lo4/c;)Lcoil3/h$a;", "Lkotlin/reflect/KClass;", "type", "n", "(Lo4/c;Lkotlin/reflect/KClass;)Lcoil3/h$a;", "Ln4/c;", "keyer", "k", "(Ln4/c;)Lcoil3/h$a;", "l", "(Ln4/c;Lkotlin/reflect/KClass;)Lcoil3/h$a;", "Lcoil3/fetch/j$a;", "factory", "h", "(Lcoil3/fetch/j$a;)Lcoil3/h$a;", "i", "(Lcoil3/fetch/j$a;Lkotlin/reflect/KClass;)Lcoil3/h$a;", "Lkotlin/Function0;", "", "Lkotlin/Pair;", "r", "(Lkotlin/jvm/functions/Function0;)Lcoil3/h$a;", "Lcoil3/decode/k$a;", "g", "(Lcoil3/decode/k$a;)Lcoil3/h$a;", "q", "s", "()Lcoil3/h;", "", "a", "Ljava/util/List;", "t", "()Ljava/util/List;", "interceptors", "b", "x", "mappers", "c", "u", "keyers", "d", "w", "lazyFetcherFactories", "e", "v", "lazyDecoderFactories", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComponentRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,199:1\n1628#2,3:200\n1628#2,3:203\n*S KotlinDebug\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n140#1:200,3\n141#1:203,3\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<coil3.intercept.c> f69133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<Pair<o4.c<? extends Object, ?>, KClass<? extends Object>>> f69134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<Pair<n4.c<? extends Object>, KClass<? extends Object>>> f69135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final List<Function0<List<Pair<j.a<? extends Object>, KClass<? extends Object>>>>> f69136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final List<Function0<List<k.a>>> f69137e;

        public a() {
            this.f69133a = new ArrayList();
            this.f69134b = new ArrayList();
            this.f69135c = new ArrayList();
            this.f69136d = new ArrayList();
            this.f69137e = new ArrayList();
        }

        public static List a(k.a aVar) {
            return CollectionsKt.l(aVar);
        }

        public static List b(k.a aVar) {
            return CollectionsKt.l(aVar);
        }

        public static List c(Pair pair) {
            return CollectionsKt.l(pair);
        }

        private static final List e(Pair pair) {
            return CollectionsKt.l(pair);
        }

        private static final List f(k.a aVar) {
            return CollectionsKt.l(aVar);
        }

        private static final List o(k.a aVar) {
            return CollectionsKt.l(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List p(j.a aVar, KClass kClass) {
            return CollectionsKt.l(new Pair(aVar, kClass));
        }

        @qd.l
        public final a g(@qd.l final k.a aVar) {
            this.f69137e.add(new Function0() { // from class: coil3.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollectionsKt.l(aVar);
                }
            });
            return this;
        }

        public final <T> a h(j.a<T> aVar) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final <T> a i(@qd.l final j.a<T> aVar, @qd.l final KClass<T> kClass) {
            this.f69136d.add(new Function0() { // from class: coil3.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return h.a.p(aVar, kClass);
                }
            });
            return this;
        }

        @qd.l
        public final a j(@qd.l coil3.intercept.c cVar) {
            this.f69133a.add(cVar);
            return this;
        }

        public final <T> a k(n4.c<T> cVar) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final <T> a l(@qd.l n4.c<T> cVar, @qd.l KClass<T> kClass) {
            this.f69135c.add(new Pair<>(cVar, kClass));
            return this;
        }

        public final <T> a m(o4.c<T, ?> cVar) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final <T> a n(@qd.l o4.c<T, ?> cVar, @qd.l KClass<T> kClass) {
            this.f69134b.add(new Pair<>(cVar, kClass));
            return this;
        }

        @qd.l
        public final a q(@qd.l Function0<? extends List<? extends k.a>> function0) {
            this.f69137e.add(function0);
            return this;
        }

        @qd.l
        public final a r(@qd.l Function0<? extends List<? extends Pair<? extends j.a<? extends Object>, ? extends KClass<? extends Object>>>> function0) {
            this.f69136d.add(function0);
            return this;
        }

        @qd.l
        public final h s() {
            return new h(coil3.util.e.c(this.f69133a), coil3.util.e.c(this.f69134b), coil3.util.e.c(this.f69135c), coil3.util.e.c(this.f69136d), coil3.util.e.c(this.f69137e), null);
        }

        @qd.l
        public final List<coil3.intercept.c> t() {
            return this.f69133a;
        }

        @qd.l
        public final List<Pair<n4.c<? extends Object>, KClass<? extends Object>>> u() {
            return this.f69135c;
        }

        @qd.l
        public final List<Function0<List<k.a>>> v() {
            return this.f69137e;
        }

        @qd.l
        public final List<Function0<List<Pair<j.a<? extends Object>, KClass<? extends Object>>>>> w() {
            return this.f69136d;
        }

        @qd.l
        public final List<Pair<o4.c<? extends Object, ?>, KClass<? extends Object>>> x() {
            return this.f69134b;
        }

        public a(@qd.l h hVar) {
            this.f69133a = CollectionsKt.d6(hVar.g());
            this.f69134b = CollectionsKt.d6(hVar.i());
            this.f69135c = CollectionsKt.d6(hVar.h());
            List<Pair<j.a<? extends Object>, KClass<? extends Object>>> listF = hVar.f();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                arrayList.add(new Function0() { // from class: coil3.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollectionsKt.l(pair);
                    }
                });
            }
            this.f69136d = arrayList;
            List<k.a> listE = hVar.e();
            ArrayList arrayList2 = new ArrayList();
            for (final k.a aVar : listE) {
                arrayList2.add(new Function0() { // from class: coil3.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CollectionsKt.l(aVar);
                    }
                });
            }
            this.f69137e = arrayList2;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h() {
        EmptyList emptyList = EmptyList.f107855a;
        this(emptyList, emptyList, emptyList, emptyList, emptyList);
    }
}