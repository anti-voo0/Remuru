package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/n10;", "", "<init>", "(Ljava/lang/String;I)V", "Dismissed", "ActionPerformed", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n10 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ n10[] $VALUES;
    public static final n10 Dismissed = new n10("Dismissed", 0);
    public static final n10 ActionPerformed = new n10("ActionPerformed", 1);

    static {
        n10[] n10VarArrA = a();
        $VALUES = n10VarArrA;
        $ENTRIES = EnumEntriesKt.c(n10VarArrA);
    }

    private n10(String str, int i10) {
    }

    private static final /* synthetic */ n10[] a() {
        return new n10[]{Dismissed, ActionPerformed};
    }

    @qd.l
    public static EnumEntries<n10> b() {
        return $ENTRIES;
    }

    public static n10 valueOf(String str) {
        return (n10) Enum.valueOf(n10.class, str);
    }

    public static n10[] values() {
        return (n10[]) $VALUES.clone();
    }
}