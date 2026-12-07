package kotlinx.coroutines.sync;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f110737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f110738b;

    public /* synthetic */ b(f fVar, Object obj) {
        this.f110737a = fVar;
        this.f110738b = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object r(Object obj, Object obj2, Object obj3) {
        return f.L(this.f110737a, this.f110738b, (Throwable) obj, obj2, (CoroutineContext) obj3);
    }
}