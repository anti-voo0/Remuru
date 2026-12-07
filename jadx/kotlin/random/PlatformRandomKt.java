package kotlin.random;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PlatformRandom.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0010\u0010\u0006\u001a\u00020\u0000H\u0081\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/random/Random;", "Ljava/util/Random;", "a", "(Lkotlin/random/Random;)Ljava/util/Random;", "b", "(Ljava/util/Random;)Lkotlin/random/Random;", "c", "()Lkotlin/random/Random;", "", "hi26", "low27", "", "d", "(II)D", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PlatformRandomKt {
    @SinceKotlin(version = "1.3")
    @l
    public static final java.util.Random a(@l Random random) {
        java.util.Random randomR;
        Intrinsics.p(random, "<this>");
        AbstractPlatformRandom abstractPlatformRandom = random instanceof AbstractPlatformRandom ? (AbstractPlatformRandom) random : null;
        return (abstractPlatformRandom == null || (randomR = abstractPlatformRandom.r()) == null) ? new a(random) : randomR;
    }

    @SinceKotlin(version = "1.3")
    @l
    public static final Random b(@l java.util.Random random) {
        Random randomA;
        Intrinsics.p(random, "<this>");
        a aVar = random instanceof a ? (a) random : null;
        return (aVar == null || (randomA = aVar.a()) == null) ? new b(random) : randomA;
    }

    @InlineOnly
    private static final Random c() {
        return PlatformImplementationsKt.f108073a.b();
    }

    public static final double d(int i10, int i11) {
        return ((((long) i10) << 27) + ((long) i11)) / 9.007199254740992E15d;
    }
}