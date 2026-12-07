package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/v00;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v00 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ v00[] $VALUES;
    public static final v00 Short = new v00("Short", 0);
    public static final v00 Long = new v00("Long", 1);
    public static final v00 Indefinite = new v00("Indefinite", 2);

    static {
        v00[] v00VarArrA = a();
        $VALUES = v00VarArrA;
        $ENTRIES = EnumEntriesKt.c(v00VarArrA);
    }

    private v00(String str, int i10) {
    }

    private static final /* synthetic */ v00[] a() {
        return new v00[]{Short, Long, Indefinite};
    }

    @qd.l
    public static EnumEntries<v00> b() {
        return $ENTRIES;
    }

    public static v00 valueOf(String str) {
        return (v00) Enum.valueOf(v00.class, str);
    }

    public static v00[] values() {
        return (v00[]) $VALUES.clone();
    }
}