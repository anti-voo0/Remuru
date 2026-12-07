package coil3;

import coil3.fetch.c;
import coil3.fetch.j;
import coil3.fetch.k;
import coil3.h;
import coil3.z;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.s2;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcoil3/util/w;", "logger", "Lkotlinx/coroutines/r0;", "c", "(Lcoil3/util/w;)Lkotlinx/coroutines/r0;", "Lcoil3/h$a;", "Lcoil3/z$a;", "options", "f", "(Lcoil3/h$a;Lcoil3/z$a;)Lcoil3/h$a;", "e", "(Lcoil3/h$a;)Lcoil3/h$a;", "", "a", "Ljava/lang/String;", "TAG", "", "b", "I", "REQUEST_TYPE_ENQUEUE", "REQUEST_TYPE_EXECUTE", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,313:1\n46#2,4:314\n150#3:318\n150#3:319\n158#3:320\n158#3:321\n166#3:322\n166#3:323\n1062#4:324\n1062#4:333\n57#5,8:325\n57#5,8:334\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n238#1:314,4\n300#1:318\n301#1:319\n303#1:320\n304#1:321\n306#1:322\n307#1:323\n266#1:324\n276#1:333\n267#1:325,8\n277#1:334,8\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f68666a = "RealImageLoader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f68667b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f68668c = 1;

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/o0$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,48:1\n238#2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements kotlinx.coroutines.n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ coil3.util.w f68669b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n0.b bVar, coil3.util.w wVar) {
            super(bVar);
            this.f68669b = wVar;
        }

        @Override // kotlinx.coroutines.n0
        public void L(CoroutineContext coroutineContext, Throwable th) {
            coil3.util.w wVar = this.f68669b;
            if (wVar != null) {
                coil3.util.x.b(wVar, "RealImageLoader", th);
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,121:1\n266#2:122\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(((coil3.util.l) t11).priority()), Integer.valueOf(((coil3.util.l) t10).priority()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 RealImageLoader.kt\ncoil3/RealImageLoaderKt\n*L\n1#1,121:1\n276#2:122\n*E\n"})
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            ((coil3.util.j) t11).getClass();
            ((coil3.util.j) t10).getClass();
            return ComparisonsKt.l(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 c(coil3.util.w wVar) {
        return s0.a(CoroutineContext.Element.DefaultImpls.d((s2) m3.c(null, 1, null), j1.e().U0()).P(new a(kotlinx.coroutines.n0.Y1, wVar)));
    }

    @qd.l
    public static final h.a e(@qd.l h.a aVar) {
        aVar.n(new o4.f(), Reflection.d(String.class));
        aVar.n(new o4.d(), Reflection.d(okio.s0.class));
        aVar.l(new n4.b(), Reflection.d(l0.class));
        aVar.l(new n4.d(), Reflection.d(l0.class));
        aVar.i(new k.a(), Reflection.d(l0.class));
        aVar.i(new c.a(), Reflection.d(byte[].class));
        return aVar;
    }

    @qd.l
    public static final h.a f(@qd.l h.a aVar, @qd.l z.a aVar2) {
        if (u.b(aVar2)) {
            aVar.r(new a0());
            aVar.q(new b0());
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g() {
        List listZ5 = CollectionsKt.z5(coil3.util.e0.f69622a.f(), new b());
        ArrayList arrayList = new ArrayList();
        int size = listZ5.size();
        for (int i10 = 0; i10 < size; i10++) {
            coil3.util.l lVar = (coil3.util.l) listZ5.get(i10);
            Intrinsics.n(lVar, "null cannot be cast to non-null type coil3.util.FetcherServiceLoaderTarget<kotlin.Any>");
            j.a aVarFactory = lVar.factory();
            KClass kClassType = lVar.type();
            Pair pair = kClassType == null ? null : new Pair(aVarFactory, kClassType);
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h() {
        List listZ5 = CollectionsKt.z5(coil3.util.e0.f69622a.e(), new c());
        ArrayList arrayList = new ArrayList();
        int size = listZ5.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((coil3.util.j) listZ5.get(i10)).factory());
        }
        return arrayList;
    }
}