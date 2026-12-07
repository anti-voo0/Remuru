package kotlin.collections;

import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/collections/g0", "kotlin/collections/h0", "kotlin/collections/i0", "kotlin/collections/j0", "kotlin/collections/k0"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class MapsKt extends k0 {
    private MapsKt() {
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static Map g() {
        return new MapBuilder();
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static Map h(int i10) {
        return new MapBuilder(i10);
    }
}