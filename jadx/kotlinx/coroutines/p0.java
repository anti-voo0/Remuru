package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013¨\u0006#"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/n3;", "", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "", "id", "<init>", "(J)V", "toString", "()Ljava/lang/String;", "Lkotlin/coroutines/CoroutineContext;", "context", "N0", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "oldState", "", "M0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/String;)V", "q0", "()J", "w0", "(J)Lkotlinx/coroutines/p0;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "K0", "c", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@IgnoreJRERequirement
@PublishedApi
public final class p0 extends AbstractCoroutineContextElement implements n3<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f110547c = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f110548b;

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/p0$a;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements CoroutineContext.Key<p0> {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public p0(long j10) {
        super(f110547c);
        this.f110548b = j10;
    }

    public static p0 H0(p0 p0Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = p0Var.f110548b;
        }
        p0Var.getClass();
        return new p0(j10);
    }

    public final long K0() {
        return this.f110548b;
    }

    @Override // kotlinx.coroutines.n3
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public void D(@qd.l CoroutineContext coroutineContext, @qd.l String str) {
        Thread.currentThread().setName(str);
    }

    @Override // kotlinx.coroutines.n3
    @qd.l
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public String E0(@qd.l CoroutineContext coroutineContext) {
        String strK0;
        q0 q0Var = (q0) coroutineContext.e(q0.f110559c);
        if (q0Var == null || (strK0 = q0Var.K0()) == null) {
            strK0 = "coroutine";
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int iY3 = StringsKt.Y3(name, " @", 0, false, 6, null);
        if (iY3 < 0) {
            iY3 = name.length();
        }
        StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(strK0, iY3, 10));
        String strSubstring = name.substring(0, iY3);
        Intrinsics.o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append(" @");
        sb2.append(strK0);
        sb2.append('#');
        sb2.append(this.f110548b);
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        threadCurrentThread.setName(string);
        return name;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && this.f110548b == ((p0) obj).f110548b;
    }

    public int hashCode() {
        return Long.hashCode(this.f110548b);
    }

    public final long q0() {
        return this.f110548b;
    }

    @qd.l
    public String toString() {
        return androidx.activity.l.a(new StringBuilder("CoroutineId("), this.f110548b, ')');
    }

    @qd.l
    public final p0 w0(long j10) {
        return new p0(j10);
    }
}