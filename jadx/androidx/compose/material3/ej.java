package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/ej;", "", "<init>", "(Ljava/lang/String;I)V", "Selector", "InnerCircle", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ej {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ej[] $VALUES;
    public static final ej Selector = new ej("Selector", 0);
    public static final ej InnerCircle = new ej("InnerCircle", 1);

    static {
        ej[] ejVarArrA = a();
        $VALUES = ejVarArrA;
        $ENTRIES = EnumEntriesKt.c(ejVarArrA);
    }

    private ej(String str, int i10) {
    }

    private static final /* synthetic */ ej[] a() {
        return new ej[]{Selector, InnerCircle};
    }

    @qd.l
    public static EnumEntries<ej> b() {
        return $ENTRIES;
    }

    public static ej valueOf(String str) {
        return (ej) Enum.valueOf(ej.class, str);
    }

    public static ej[] values() {
        return (ej[]) $VALUES.clone();
    }
}