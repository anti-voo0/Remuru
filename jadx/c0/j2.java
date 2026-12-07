package c0;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ShapeKeyTokens.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lc0/j2;", "", "<init>", "(Ljava/lang/String;I)V", "CornerExtraExtraLarge", "CornerExtraLarge", "CornerExtraLargeIncreased", "CornerExtraLargeTop", "CornerExtraSmall", "CornerExtraSmallTop", "CornerFull", "CornerLarge", "CornerLargeEnd", "CornerLargeIncreased", "CornerLargeStart", "CornerLargeTop", "CornerMedium", "CornerNone", "CornerSmall", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ j2[] $VALUES;
    public static final j2 CornerExtraExtraLarge = new j2("CornerExtraExtraLarge", 0);
    public static final j2 CornerExtraLarge = new j2("CornerExtraLarge", 1);
    public static final j2 CornerExtraLargeIncreased = new j2("CornerExtraLargeIncreased", 2);
    public static final j2 CornerExtraLargeTop = new j2("CornerExtraLargeTop", 3);
    public static final j2 CornerExtraSmall = new j2("CornerExtraSmall", 4);
    public static final j2 CornerExtraSmallTop = new j2("CornerExtraSmallTop", 5);
    public static final j2 CornerFull = new j2("CornerFull", 6);
    public static final j2 CornerLarge = new j2("CornerLarge", 7);
    public static final j2 CornerLargeEnd = new j2("CornerLargeEnd", 8);
    public static final j2 CornerLargeIncreased = new j2("CornerLargeIncreased", 9);
    public static final j2 CornerLargeStart = new j2("CornerLargeStart", 10);
    public static final j2 CornerLargeTop = new j2("CornerLargeTop", 11);
    public static final j2 CornerMedium = new j2("CornerMedium", 12);
    public static final j2 CornerNone = new j2("CornerNone", 13);
    public static final j2 CornerSmall = new j2("CornerSmall", 14);

    static {
        j2[] j2VarArrA = a();
        $VALUES = j2VarArrA;
        $ENTRIES = EnumEntriesKt.c(j2VarArrA);
    }

    private j2(String str, int i10) {
    }

    private static final /* synthetic */ j2[] a() {
        return new j2[]{CornerExtraExtraLarge, CornerExtraLarge, CornerExtraLargeIncreased, CornerExtraLargeTop, CornerExtraSmall, CornerExtraSmallTop, CornerFull, CornerLarge, CornerLargeEnd, CornerLargeIncreased, CornerLargeStart, CornerLargeTop, CornerMedium, CornerNone, CornerSmall};
    }

    @qd.l
    public static EnumEntries<j2> b() {
        return $ENTRIES;
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) $VALUES.clone();
    }
}