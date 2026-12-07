package androidx.paging.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f59839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f59840b;

    public /* synthetic */ b(Function1 function1, d dVar) {
        this.f59839a = function1;
        this.f59840b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return c.h(this.f59839a, this.f59840b, ((Integer) obj).intValue());
    }
}