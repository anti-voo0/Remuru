package androidx.work;

import androidx.work.g;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Data.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a@\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a(\u0010\u000b\u001a\u00020\n\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u0003*\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "Lkotlin/Pair;", "", "", "pairs", "Landroidx/work/g;", "b", "([Lkotlin/Pair;)Landroidx/work/g;", "T", "key", "", "a", "(Landroidx/work/g;Ljava/lang/String;)Z", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class h {
    public static final <T> boolean a(g gVar, String key) {
        Intrinsics.p(gVar, "<this>");
        Intrinsics.p(key, "key");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final g b(@qd.l Pair<String, ? extends Object>... pairs) {
        Intrinsics.p(pairs, "pairs");
        g.a aVar = new g.a();
        for (Pair<String, ? extends Object> pair : pairs) {
            aVar.b(pair.e(), pair.f());
        }
        return aVar.a();
    }
}