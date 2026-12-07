package x2;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import x2.a;

/* JADX INFO: compiled from: CreationExtras.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a \u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lx2/a;", "Lx2/a$c;", "key", "", "a", "(Lx2/a;Lx2/a$c;)Z", "creationExtras", "Lx2/f;", "b", "(Lx2/a;Lx2/a;)Lx2/f;", "", "c", "(Lx2/f;Lx2/a;)V", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final boolean a(@l a aVar, @l a.c<?> key) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(key, "key");
        return aVar.b().containsKey(key);
    }

    @l
    public static final f b(@l a aVar, @l a creationExtras) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(creationExtras, "creationExtras");
        return new f((Map<a.c<?>, ? extends Object>) MapsKt.n0(aVar.b(), creationExtras.b()));
    }

    public static final void c(@l f fVar, @l a creationExtras) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(creationExtras, "creationExtras");
        fVar.b().putAll(creationExtras.b());
    }
}