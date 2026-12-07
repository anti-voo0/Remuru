package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/compose/material3/rt;", "", "<init>", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class rt {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ rt[] $VALUES;
    public static final rt TopBar = new rt("TopBar", 0);
    public static final rt MainContent = new rt("MainContent", 1);
    public static final rt Snackbar = new rt("Snackbar", 2);
    public static final rt Fab = new rt("Fab", 3);
    public static final rt BottomBar = new rt("BottomBar", 4);

    static {
        rt[] rtVarArrA = a();
        $VALUES = rtVarArrA;
        $ENTRIES = EnumEntriesKt.c(rtVarArrA);
    }

    private rt(String str, int i10) {
    }

    private static final /* synthetic */ rt[] a() {
        return new rt[]{TopBar, MainContent, Snackbar, Fab, BottomBar};
    }

    @qd.l
    public static EnumEntries<rt> b() {
        return $ENTRIES;
    }

    public static rt valueOf(String str) {
        return (rt) Enum.valueOf(rt.class, str);
    }

    public static rt[] values() {
        return (rt[]) $VALUES.clone();
    }
}