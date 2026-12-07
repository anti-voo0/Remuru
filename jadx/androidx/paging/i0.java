package androidx.paging;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PagingDataPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/i0;", "", "<init>", "(Ljava/lang/String;I)V", "ITEM_TO_PLACEHOLDER", "PLACEHOLDER_TO_ITEM", "PLACEHOLDER_POSITION_CHANGE", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 ITEM_TO_PLACEHOLDER = new i0("ITEM_TO_PLACEHOLDER", 0);
    public static final i0 PLACEHOLDER_TO_ITEM = new i0("PLACEHOLDER_TO_ITEM", 1);
    public static final i0 PLACEHOLDER_POSITION_CHANGE = new i0("PLACEHOLDER_POSITION_CHANGE", 2);

    static {
        i0[] i0VarArrA = a();
        $VALUES = i0VarArrA;
        $ENTRIES = EnumEntriesKt.c(i0VarArrA);
    }

    private i0(String str, int i10) {
    }

    private static final /* synthetic */ i0[] a() {
        return new i0[]{ITEM_TO_PLACEHOLDER, PLACEHOLDER_TO_ITEM, PLACEHOLDER_POSITION_CHANGE};
    }

    @qd.l
    public static EnumEntries<i0> b() {
        return $ENTRIES;
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}