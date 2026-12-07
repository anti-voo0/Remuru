package coil3.util;

import coil3.util.w;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: logging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcoil3/util/i;", "Lcoil3/util/w;", "Lcoil3/util/w$a;", "minLevel", "<init>", "(Lcoil3/util/w$a;)V", "", "tag", "level", "message", "", "throwable", "", "c", "(Ljava/lang/String;Lcoil3/util/w$a;Ljava/lang/String;Ljava/lang/Throwable;)V", "a", "Lcoil3/util/w$a;", "b", "()Lcoil3/util/w$a;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private w.a f69629a;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public i() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // coil3.util.w
    public void a(@qd.l w.a aVar) {
        this.f69629a = aVar;
    }

    @Override // coil3.util.w
    @qd.l
    public w.a b() {
        return this.f69629a;
    }

    @Override // coil3.util.w
    public void c(@qd.l String str, @qd.l w.a aVar, @qd.m String str2, @qd.m Throwable th) {
        if (str2 != null) {
            k0.m(aVar, str, str2);
        }
        if (th != null) {
            k0.m(aVar, str, ExceptionsKt.i(th));
        }
    }

    @JvmOverloads
    public i(@qd.l w.a aVar) {
        this.f69629a = aVar;
    }

    public /* synthetic */ i(w.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? w.a.Debug : aVar);
    }
}