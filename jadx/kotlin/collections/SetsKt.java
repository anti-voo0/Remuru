package kotlin.collections;

import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/collections/n0", "kotlin/collections/o0", "kotlin/collections/p0"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class SetsKt extends p0 {
    private SetsKt() {
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static Set d() {
        return new SetBuilder();
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    @PublishedApi
    public static Set e(int i10) {
        return new SetBuilder(i10);
    }

    @qd.l
    public static Set k() {
        return EmptySet.f107857a;
    }
}