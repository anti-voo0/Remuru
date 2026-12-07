package coil3.util;

import coil3.util.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: logging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0086\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/util/w;", "", "tag", "", "throwable", "", "b", "(Lcoil3/util/w;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcoil3/util/w$a;", "level", "Lkotlin/Function0;", "message", "a", "(Lcoil3/util/w;Ljava/lang/String;Lcoil3/util/w$a;Lkotlin/jvm/functions/Function0;)V", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x {
    public static final void a(@qd.l w wVar, @qd.l String str, @qd.l w.a aVar, @qd.l Function0<String> function0) {
        if (wVar.b().compareTo(aVar) <= 0) {
            wVar.c(str, aVar, function0.invoke(), null);
        }
    }

    public static final void b(@qd.l w wVar, @qd.l String str, @qd.l Throwable th) {
        w.a aVarB = wVar.b();
        w.a aVar = w.a.Error;
        if (aVarB.compareTo(aVar) <= 0) {
            wVar.c(str, aVar, null, th);
        }
    }
}