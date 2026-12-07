package coil3;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingletonImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u001b\u0010\u0014\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\tR\u0013\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00158\u0002X\u0082\u0004¨\u0006\u0017"}, d2 = {"Lcoil3/g0;", "", "<init>", "()V", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lcoil3/t;", "a", "(Landroid/content/Context;)Lcoil3/t;", "Lcoil3/g0$a;", "factory", "", "e", "(Lcoil3/g0$a;)V", "imageLoader", "f", "(Lcoil3/t;)V", "g", "d", "c", "Lkotlinx/atomicfu/AtomicRef;", "reference", "coil_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonImageLoader.kt\ncoil3/SingletonImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final g0 f69046a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ b f69047b = new b(null);

    /* JADX INFO: compiled from: SingletonImageLoader.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcoil3/g0$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lcoil3/t;", "a", "(Landroid/content/Context;)Lcoil3/t;", "coil_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        @qd.l
        t a(@qd.l Context context);
    }

    /* JADX INFO: compiled from: SingletonImageLoader.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    private /* synthetic */ class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f69048b = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "a");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile /* synthetic */ Object f69049a;

        private b() {
        }

        private final /* synthetic */ Object b() {
            return this.f69049a;
        }

        private final /* synthetic */ void d(Object obj) {
            this.f69049a = obj;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private g0() {
    }

    @JvmStatic
    @qd.l
    public static final t a(@qd.l Context context) {
        Object obj = b.f69048b.get(f69047b);
        t tVar = obj instanceof t ? (t) obj : null;
        return tVar == null ? f69046a.c(context) : tVar;
    }

    private final t c(Context context) {
        t tVar;
        b bVar = f69047b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f69048b;
        t tVarA = null;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(bVar);
            if (obj instanceof t) {
                tVar = tVarA;
                tVarA = (t) obj;
            } else {
                if (tVarA == null) {
                    a aVar = obj instanceof a ? (a) obj : null;
                    if (aVar == null || (tVarA = aVar.a(context)) == null) {
                        a aVarA = j0.a(context);
                        tVarA = aVarA != null ? aVarA.a(context) : i0.f69140a.a(context);
                    }
                }
                tVar = tVarA;
            }
            if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, bVar, obj, tVarA)) {
                Intrinsics.n(tVarA, "null cannot be cast to non-null type coil3.ImageLoader");
                return tVarA;
            }
            tVarA = tVar;
        }
    }

    @JvmStatic
    @j4.a
    public static final void d() {
        b.f69048b.set(f69047b, null);
    }

    @JvmStatic
    public static final void e(@qd.l a aVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f69048b;
        b bVar = f69047b;
        Object obj = atomicReferenceFieldUpdater.get(bVar);
        if (!(obj instanceof t)) {
            androidx.concurrent.futures.c.a(b.f69048b, bVar, obj, aVar);
        } else if (i0.e((t) obj)) {
            throw new IllegalStateException("The singleton image loader has already been created. This indicates that\n                    'setSafe' is being called after the first 'get' call. Ensure that 'setSafe' is\n                    called before any Coil API usages (e.g. `load`, `AsyncImage`,\n                    `rememberAsyncImagePainter`, etc.).");
        }
    }

    @JvmStatic
    @j4.a
    public static final void f(@qd.l t tVar) {
        b.f69048b.set(f69047b, tVar);
    }

    @JvmStatic
    @j4.a
    public static final void g(@qd.l a aVar) {
        b.f69048b.set(f69047b, aVar);
    }

    private final /* synthetic */ Object h(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, ? extends Object> function1) {
        Object obj2;
        Object objInvoke;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
            objInvoke = function1.invoke(obj2);
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, obj2, objInvoke));
        return objInvoke;
    }
}