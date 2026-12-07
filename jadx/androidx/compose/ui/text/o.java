package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Savers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/o;", "", "<init>", "(Ljava/lang/String;I)V", "Paragraph", "Span", "VerbatimTts", "Url", "Link", "Clickable", "String", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o Paragraph = new o("Paragraph", 0);
    public static final o Span = new o("Span", 1);
    public static final o VerbatimTts = new o("VerbatimTts", 2);
    public static final o Url = new o("Url", 3);
    public static final o Link = new o("Link", 4);
    public static final o Clickable = new o("Clickable", 5);
    public static final o String = new o("String", 6);

    static {
        o[] oVarArrA = a();
        $VALUES = oVarArrA;
        $ENTRIES = EnumEntriesKt.c(oVarArrA);
    }

    private o(String str, int i10) {
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{Paragraph, Span, VerbatimTts, Url, Link, Clickable, String};
    }

    @qd.l
    public static EnumEntries<o> b() {
        return $ENTRIES;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}