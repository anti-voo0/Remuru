package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/cc;", "", "<init>", "(Ljava/lang/String;I)V", "Focused", "UnfocusedEmpty", "UnfocusedNotEmpty", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class cc {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ cc[] $VALUES;
    public static final cc Focused = new cc("Focused", 0);
    public static final cc UnfocusedEmpty = new cc("UnfocusedEmpty", 1);
    public static final cc UnfocusedNotEmpty = new cc("UnfocusedNotEmpty", 2);

    static {
        cc[] ccVarArrA = a();
        $VALUES = ccVarArrA;
        $ENTRIES = EnumEntriesKt.c(ccVarArrA);
    }

    private cc(String str, int i10) {
    }

    private static final /* synthetic */ cc[] a() {
        return new cc[]{Focused, UnfocusedEmpty, UnfocusedNotEmpty};
    }

    @qd.l
    public static EnumEntries<cc> b() {
        return $ENTRIES;
    }

    public static cc valueOf(String str) {
        return (cc) Enum.valueOf(cc.class, str);
    }

    public static cc[] values() {
        return (cc[]) $VALUES.clone();
    }
}