package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/layout/j2;", "", "<init>", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "Both", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ j2[] $VALUES;
    public static final j2 Vertical = new j2("Vertical", 0);
    public static final j2 Horizontal = new j2("Horizontal", 1);
    public static final j2 Both = new j2("Both", 2);

    static {
        j2[] j2VarArrA = a();
        $VALUES = j2VarArrA;
        $ENTRIES = EnumEntriesKt.c(j2VarArrA);
    }

    private j2(String str, int i10) {
    }

    private static final /* synthetic */ j2[] a() {
        return new j2[]{Vertical, Horizontal, Both};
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