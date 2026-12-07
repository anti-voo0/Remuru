package androidx.navigation.serialization;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Landroidx/navigation/serialization/d;", "", "<init>", "(Ljava/lang/String;I)V", "INT", "INT_NULLABLE", "BOOL", "BOOL_NULLABLE", "DOUBLE", "DOUBLE_NULLABLE", "FLOAT", "FLOAT_NULLABLE", "LONG", "LONG_NULLABLE", "STRING", "STRING_NULLABLE", "INT_ARRAY", "BOOL_ARRAY", "DOUBLE_ARRAY", "FLOAT_ARRAY", "LONG_ARRAY", "ARRAY", "LIST", "ENUM", "ENUM_NULLABLE", "UNKNOWN", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d INT = new d("INT", 0);
    public static final d INT_NULLABLE = new d("INT_NULLABLE", 1);
    public static final d BOOL = new d("BOOL", 2);
    public static final d BOOL_NULLABLE = new d("BOOL_NULLABLE", 3);
    public static final d DOUBLE = new d("DOUBLE", 4);
    public static final d DOUBLE_NULLABLE = new d("DOUBLE_NULLABLE", 5);
    public static final d FLOAT = new d("FLOAT", 6);
    public static final d FLOAT_NULLABLE = new d("FLOAT_NULLABLE", 7);
    public static final d LONG = new d("LONG", 8);
    public static final d LONG_NULLABLE = new d("LONG_NULLABLE", 9);
    public static final d STRING = new d("STRING", 10);
    public static final d STRING_NULLABLE = new d("STRING_NULLABLE", 11);
    public static final d INT_ARRAY = new d("INT_ARRAY", 12);
    public static final d BOOL_ARRAY = new d("BOOL_ARRAY", 13);
    public static final d DOUBLE_ARRAY = new d("DOUBLE_ARRAY", 14);
    public static final d FLOAT_ARRAY = new d("FLOAT_ARRAY", 15);
    public static final d LONG_ARRAY = new d("LONG_ARRAY", 16);
    public static final d ARRAY = new d("ARRAY", 17);
    public static final d LIST = new d("LIST", 18);
    public static final d ENUM = new d("ENUM", 19);
    public static final d ENUM_NULLABLE = new d("ENUM_NULLABLE", 20);
    public static final d UNKNOWN = new d("UNKNOWN", 21);

    static {
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = EnumEntriesKt.c(dVarArrA);
    }

    private d(String str, int i10) {
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{INT, INT_NULLABLE, BOOL, BOOL_NULLABLE, DOUBLE, DOUBLE_NULLABLE, FLOAT, FLOAT_NULLABLE, LONG, LONG_NULLABLE, STRING, STRING_NULLABLE, INT_ARRAY, BOOL_ARRAY, DOUBLE_ARRAY, FLOAT_ARRAY, LONG_ARRAY, ARRAY, LIST, ENUM, ENUM_NULLABLE, UNKNOWN};
    }

    @qd.l
    public static EnumEntries<d> b() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}