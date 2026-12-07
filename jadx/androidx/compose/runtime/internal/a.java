package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AwaiterQueue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0083@\u0018\u0000 *2\u00020\u0001:\u0001%B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086\b¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0010H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0016H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0019\u0010\u0013\u001a\u00020\u0010*\u00020\u00108Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0019\u0010\u001a\u001a\u00020\u0010*\u00020\u00108Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010(\u0088\u0001\u0005\u0092\u0001\u00020\u0004¨\u0006+"}, d2 = {"Landroidx/compose/runtime/internal/a;", "", "c", "()Landroidx/compose/runtime/internal/c;", "Landroidx/compose/runtime/internal/c;", "value", "d", "(Landroidx/compose/runtime/internal/c;)Landroidx/compose/runtime/internal/c;", "", "j", "(Landroidx/compose/runtime/internal/c;)Z", "", "m", "(Landroidx/compose/runtime/internal/c;)V", "Lkotlin/Function0;", "ifFirstAwaiter", "", "l", "(Landroidx/compose/runtime/internal/c;Lkotlin/jvm/functions/Function0;)I", "version", "e", "(Landroidx/compose/runtime/internal/c;I)V", "Lkotlin/Function1;", "calculation", "q", "(Landroidx/compose/runtime/internal/c;Lkotlin/jvm/functions/Function1;)I", "count", "n", "(Landroidx/compose/runtime/internal/c;II)I", "", "o", "(Landroidx/compose/runtime/internal/c;)Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/internal/c;", "i", "(Landroidx/compose/runtime/internal/c;I)I", "h", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nAwaiterQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AtomicAwaitersCount\n*L\n1#1,191:1\n179#1:192\n153#1,5:193\n176#1:198\n158#1,2:199\n153#1,7:201\n179#1:208\n176#1:209\n153#1,5:210\n176#1:215\n158#1,2:216\n176#1,4:218\n*S KotlinDebug\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AtomicAwaitersCount\n*L\n134#1:192\n137#1:193,5\n137#1:198\n137#1:199,2\n143#1:201,7\n144#1:208\n145#1:209\n149#1:210,5\n149#1:215\n149#1:216,2\n183#1:218,4\n*E\n"})
final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final C0218a f30493b = new C0218a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f30494c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f30495d = 27;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c f30496a;

    /* JADX INFO: renamed from: androidx.compose.runtime.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AwaiterQueue.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/internal/a$a;", "", "<init>", "()V", "", "VERSION_BITS", "I", "COUNT_BITS", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0218a {
        private C0218a() {
        }

        public C0218a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ a(c cVar) {
        this.f30496a = cVar;
    }

    public static final /* synthetic */ a b(c cVar) {
        return new a(cVar);
    }

    @qd.l
    public static c c() {
        return new c(0);
    }

    private static c d(c cVar) {
        return cVar;
    }

    public static final void e(c cVar, int i10) {
        int i11;
        do {
            i11 = cVar.get();
        } while (!cVar.compareAndSet(i11, ((i11 >>> 27) & 15) == i10 ? i11 - 1 : i11));
    }

    public static boolean f(c cVar, Object obj) {
        return (obj instanceof a) && Intrinsics.g(cVar, ((a) obj).f30496a);
    }

    public static final boolean g(c cVar, c cVar2) {
        return Intrinsics.g(cVar, cVar2);
    }

    private static final int h(c cVar, int i10) {
        return 134217727 & i10;
    }

    private static final int i(c cVar, int i10) {
        return (i10 >>> 27) & 15;
    }

    public static final boolean j(c cVar) {
        return (cVar.get() & 134217727) > 0;
    }

    public static int k(c cVar) {
        return cVar.hashCode();
    }

    public static final int l(c cVar, @qd.l Function0<Unit> function0) {
        int i10;
        int i11;
        do {
            i10 = cVar.get();
            i11 = i10 + 1;
        } while (!cVar.compareAndSet(i10, i11));
        if ((134217727 & i11) == 1) {
            function0.invoke();
        }
        return (i11 >>> 27) & 15;
    }

    public static final void m(c cVar) {
        int i10;
        do {
            i10 = cVar.get();
        } while (!cVar.compareAndSet(i10, n(cVar, ((i10 >>> 27) & 15) + 1, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(c cVar, int i10, int i11) {
        return ((i10 & 15) << 27) | (134217727 & i11);
    }

    @qd.l
    public static String o(c cVar) {
        int i10 = cVar.get();
        StringBuilder sb2 = new StringBuilder("AtomicAwaitersCount(version = ");
        sb2.append((i10 >>> 27) & 15);
        sb2.append(", count = ");
        return androidx.collection.j0.a(sb2, i10 & 134217727, ')');
    }

    private static final int q(c cVar, Function1<? super Integer, Integer> function1) {
        int i10;
        int iIntValue;
        do {
            i10 = cVar.get();
            iIntValue = function1.invoke(Integer.valueOf(i10)).intValue();
        } while (!cVar.compareAndSet(i10, iIntValue));
        return iIntValue;
    }

    public boolean equals(Object obj) {
        return f(this.f30496a, obj);
    }

    public int hashCode() {
        return this.f30496a.hashCode();
    }

    public final /* synthetic */ c p() {
        return this.f30496a;
    }

    @qd.l
    public String toString() {
        return o(this.f30496a);
    }
}