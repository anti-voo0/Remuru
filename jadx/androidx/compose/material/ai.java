package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/compose/material/ai;", "", "<init>", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ai {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ai[] $VALUES;
    public static final ai TopBar = new ai("TopBar", 0);
    public static final ai MainContent = new ai("MainContent", 1);
    public static final ai Snackbar = new ai("Snackbar", 2);
    public static final ai Fab = new ai("Fab", 3);
    public static final ai BottomBar = new ai("BottomBar", 4);

    static {
        ai[] aiVarArrA = a();
        $VALUES = aiVarArrA;
        $ENTRIES = EnumEntriesKt.c(aiVarArrA);
    }

    private ai(String str, int i10) {
    }

    private static final /* synthetic */ ai[] a() {
        return new ai[]{TopBar, MainContent, Snackbar, Fab, BottomBar};
    }

    @qd.l
    public static EnumEntries<ai> b() {
        return $ENTRIES;
    }

    public static ai valueOf(String str) {
        return (ai) Enum.valueOf(ai.class, str);
    }

    public static ai[] values() {
        return (ai[]) $VALUES.clone();
    }
}