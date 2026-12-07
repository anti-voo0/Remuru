package kotlin.collections;

import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/collections/s", "kotlin/collections/CollectionsKt__CollectionsKt", "kotlin/collections/CollectionsKt__IterablesKt", "kotlin/collections/CollectionsKt__IteratorsJVMKt", "kotlin/collections/t", "kotlin/collections/u", "kotlin/collections/v", "kotlin/collections/w", "kotlin/collections/y", "kotlin/collections/CollectionsKt___CollectionsKt"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class CollectionsKt extends CollectionsKt___CollectionsKt {
    private CollectionsKt() {
    }

    @qd.l
    public static List J() {
        return EmptyList.f107855a;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static List k(int i10) {
        return new ListBuilder(i10);
    }
}