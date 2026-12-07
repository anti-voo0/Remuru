package androidx.work.impl.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIdInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/impl/model/p;", "generationalId", "", "systemId", "Landroidx/work/impl/model/l;", "a", "(Landroidx/work/impl/model/p;I)Landroidx/work/impl/model/l;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class o {
    @qd.l
    public static final l a(@qd.l p generationalId, int i10) {
        Intrinsics.p(generationalId, "generationalId");
        return new l(generationalId.f(), generationalId.e(), i10);
    }
}