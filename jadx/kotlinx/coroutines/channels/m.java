package kotlinx.coroutines.channels;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class m implements Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f109193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f109194b;

    public /* synthetic */ m(Function1 function1, Object obj) {
        this.f109193a = function1;
        this.f109194b = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object r(Object obj, Object obj2, Object obj3) {
        return n.e(this.f109193a, this.f109194b, (Throwable) obj, obj2, (CoroutineContext) obj3);
    }
}