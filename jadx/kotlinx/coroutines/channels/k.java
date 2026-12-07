package kotlinx.coroutines.channels;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k implements Function3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f109186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f109187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.selects.m f109188c;

    public /* synthetic */ k(Object obj, n nVar, kotlinx.coroutines.selects.m mVar) {
        this.f109186a = obj;
        this.f109187b = nVar;
        this.f109188c = mVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object r(Object obj, Object obj2, Object obj3) {
        return n.B1(this.f109186a, this.f109187b, this.f109188c, (Throwable) obj, obj2, (CoroutineContext) obj3);
    }
}