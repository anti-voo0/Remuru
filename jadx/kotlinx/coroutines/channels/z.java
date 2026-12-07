package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0[] f109320a;

    public /* synthetic */ z(l0[] l0VarArr) {
        this.f109320a = l0VarArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return b0.k(this.f109320a, (Throwable) obj);
    }
}