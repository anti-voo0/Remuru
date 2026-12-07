package androidx.paging.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f59837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f59838b;

    public /* synthetic */ a(Function1 function1, d dVar) {
        this.f59837a = function1;
        this.f59838b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return c.e(this.f59837a, this.f59838b, ((Integer) obj).intValue());
    }
}