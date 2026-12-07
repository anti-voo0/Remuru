package androidx.sqlite.driver;

import android.database.Cursor;
import androidx.annotation.g0;
import androidx.annotation.m1;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;
import v3.i;

/* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \t2\u00020\u0001:\u0005\u000b\u0017\u000e\t\u0012B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\"\u0010\u0014\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0012\u0010\u0016\u0082\u0001\u0004\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Landroidx/sqlite/driver/f;", "Lu3/f;", "Lv3/d;", "db", "", "sql", "<init>", "(Lv3/d;Ljava/lang/String;)V", "", "d", "()V", "a", "Lv3/d;", "()Lv3/d;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "", "c", "Z", "isClosed", "()Z", "(Z)V", "e", "Landroidx/sqlite/driver/f$b;", "Landroidx/sqlite/driver/f$c;", "Landroidx/sqlite/driver/f$d;", "Landroidx/sqlite/driver/f$e;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f implements u3.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final a f63248d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final v3.d f63249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final String f63250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f63251c;

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u000b\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/sqlite/driver/f$a;", "", "<init>", "()V", "", "prefix", "sql", "Landroidx/sqlite/driver/f$a$b;", "e", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$b;", "Landroidx/sqlite/driver/f$a$a;", "b", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/sqlite/driver/f$a$a;", "", "f", "(Ljava/lang/String;)Z", "s", "", "d", "(Ljava/lang/String;)I", "Lv3/d;", "db", "Landroidx/sqlite/driver/f;", "a", "(Lv3/d;Ljava/lang/String;)Landroidx/sqlite/driver/f;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.sqlite.driver.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Landroidx/sqlite/driver/f$a$a;", "", "<init>", "()V", "a", "Landroidx/sqlite/driver/f$a$a$a;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static abstract class AbstractC0609a {

            /* JADX INFO: renamed from: androidx.sqlite.driver.f$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/sqlite/driver/f$a$a$a;", "Landroidx/sqlite/driver/f$a$a;", "<init>", "()V", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0610a extends AbstractC0609a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                @l
                public static final C0610a f63252a = new C0610a(null);

                private C0610a() {
                    super(null);
                }
            }

            public /* synthetic */ AbstractC0609a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private AbstractC0609a() {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/sqlite/driver/f$a$b;", "", "<init>", "(Ljava/lang/String;I)V", "END", "ROLLBACK", "BEGIN_EXCLUSIVE", "BEGIN_IMMEDIATE", "BEGIN_DEFERRED", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class b {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ b[] $VALUES;
            public static final b END = new b("END", 0);
            public static final b ROLLBACK = new b("ROLLBACK", 1);
            public static final b BEGIN_EXCLUSIVE = new b("BEGIN_EXCLUSIVE", 2);
            public static final b BEGIN_IMMEDIATE = new b("BEGIN_IMMEDIATE", 3);
            public static final b BEGIN_DEFERRED = new b("BEGIN_DEFERRED", 4);

            static {
                b[] bVarArrA = a();
                $VALUES = bVarArrA;
                $ENTRIES = EnumEntriesKt.c(bVarArrA);
            }

            private b(String str, int i10) {
            }

            private static final /* synthetic */ b[] a() {
                return new b[]{END, ROLLBACK, BEGIN_EXCLUSIVE, BEGIN_IMMEDIATE, BEGIN_DEFERRED};
            }

            @l
            public static EnumEntries<b> b() {
                return $ENTRIES;
            }

            public static b valueOf(String str) {
                return (b) Enum.valueOf(b.class, str);
            }

            public static b[] values() {
                return (b[]) $VALUES.clone();
            }
        }

        private a() {
        }

        private final AbstractC0609a b(String str, String str2) {
            if (Intrinsics.g(str, "PRA")) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.o(lowerCase, "toLowerCase(...)");
                if (StringsKt.n3(StringsKt.K5(lowerCase, "journal_mode", ""), "=", false, 2, null)) {
                    return AbstractC0609a.C0610a.f63252a;
                }
            }
            return null;
        }

        private final int d(String str) {
            String str2;
            int i10;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i11 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                if (Intrinsics.t(cCharAt, 32) <= 0) {
                    i11++;
                } else {
                    if (cCharAt != '-') {
                        str2 = str;
                        if (cCharAt == '/') {
                            int iI3 = i11 + 1;
                            if (str2.charAt(iI3) == '*') {
                                do {
                                    String str3 = str2;
                                    iI3 = StringsKt.I3(str3, '*', iI3 + 1, false, 4, null);
                                    str2 = str3;
                                    if (iI3 >= 0) {
                                        i10 = iI3 + 1;
                                        if (i10 >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str2.charAt(i10) != '/');
                                i11 = iI3 + 2;
                                str = str2;
                            }
                        }
                        return i11;
                    }
                    if (str.charAt(i11 + 1) != '-') {
                        return i11;
                    }
                    str2 = str;
                    int iI32 = StringsKt.I3(str2, '\n', i11 + 2, false, 4, null);
                    if (iI32 < 0) {
                        return -1;
                    }
                    i11 = iI32 + 1;
                    str = str2;
                }
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            if (r5.equals("END") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            if (r5.equals("COM") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            return androidx.sqlite.driver.f.a.b.END;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final b e(String str, String str2) {
            switch (str.hashCode()) {
                case 65636:
                    if (str.equals("BEG")) {
                        return StringsKt.n3(str2, "EXCLUSIVE", false, 2, null) ? b.BEGIN_EXCLUSIVE : StringsKt.n3(str2, "IMMEDIATE", false, 2, null) ? b.BEGIN_IMMEDIATE : b.BEGIN_DEFERRED;
                    }
                    return null;
                case 66913:
                    break;
                case 68795:
                    break;
                case 81327:
                    if (str.equals("ROL") && !StringsKt.n3(str2, " TO ", false, 2, null)) {
                        return b.ROLLBACK;
                    }
                    return null;
                default:
                    return null;
            }
        }

        private final boolean f(String str) {
            int iHashCode = str.hashCode();
            return iHashCode != 79487 ? iHashCode != 81978 ? iHashCode == 85954 && str.equals("WIT") : str.equals("SEL") : str.equals("PRA");
        }

        @l
        public final f a(@l v3.d db2, @l String sql) {
            Intrinsics.p(db2, "db");
            Intrinsics.p(sql, "sql");
            String upperCase = StringsKt.b6(sql).toString().toUpperCase(Locale.ROOT);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            String strC = c(upperCase);
            if (strC == null) {
                return new c(db2, sql);
            }
            b bVarE = e(strC, upperCase);
            return bVarE != null ? new e(db2, sql, bVarE) : b(strC, upperCase) != null ? new b(db2, sql, new d(db2, sql)) : f(strC) ? new d(db2, sql) : new c(db2, sql);
        }

        @m
        @m1
        public final String c(@l String sql) {
            Intrinsics.p(sql, "sql");
            int iD = d(sql);
            if (iD < 0 || iD > sql.length()) {
                return null;
            }
            String strSubstring = sql.substring(iD, Math.min(iD + 3, sql.length()));
            Intrinsics.o(strSubstring, "substring(...)");
            return strSubstring;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\n\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0018\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001b\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u001aH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\"\u0010!\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\u00142\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010)\u001a\u00020\u00172\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u001a2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b3\u00100J\u0010\u00104\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b4\u00105J\u001a\u00106\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b6\u00102J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u000507H\u0096\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010:\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b:\u0010.J\u0010\u0010;\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b=\u0010<J\u0010\u0010>\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b>\u0010<R\u0014\u0010\u0007\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Landroidx/sqlite/driver/f$b;", "Landroidx/sqlite/driver/f;", "Lu3/f;", "Lv3/d;", "db", "", "sql", "delegate", "<init>", "(Lv3/d;Ljava/lang/String;Landroidx/sqlite/driver/f;)V", "", "y2", "()Z", "", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "F3", "(IF)V", "", "G", "(IJ)V", "c3", "(II)V", "p4", "(IZ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", "getBoolean", "(I)Z", "r4", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "", "getColumnNames", "()Ljava/util/List;", "A2", "reset", "()V", "j0", "close", "e", "Landroidx/sqlite/driver/f;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b extends f implements u3.f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private final f f63253e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@l v3.d db2, @l String sql, @l f delegate) {
            super(db2, sql, null);
            Intrinsics.p(db2, "db");
            Intrinsics.p(sql, "sql");
            Intrinsics.p(delegate, "delegate");
            this.f63253e = delegate;
        }

        @Override // u3.f
        public int A2(@g0(from = 0) int i10) {
            return this.f63253e.A2(i10);
        }

        @Override // u3.f
        public void F3(@g0(from = 1) int i10, float f10) {
            this.f63253e.F3(i10, f10);
        }

        @Override // u3.f
        public void G(@g0(from = 1) int i10, long j10) {
            this.f63253e.G(i10, j10);
        }

        @Override // u3.f
        public void J(@g0(from = 1) int i10, @l byte[] value) {
            Intrinsics.p(value, "value");
            this.f63253e.J(i10, value);
        }

        @Override // u3.f
        public void M(@g0(from = 1) int i10) {
            this.f63253e.M(i10);
        }

        @Override // u3.f
        public void S(@g0(from = 1) int i10, double d10) {
            this.f63253e.S(i10, d10);
        }

        @Override // u3.f
        public void X2(@g0(from = 1) int i10, @l String value) {
            Intrinsics.p(value, "value");
            this.f63253e.X2(i10, value);
        }

        @Override // u3.f
        public void c3(@g0(from = 1) int i10, int i11) {
            this.f63253e.c3(i10, i11);
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() {
            this.f63253e.close();
        }

        @Override // u3.f
        @l
        public byte[] getBlob(@g0(from = 0) int i10) {
            return this.f63253e.getBlob(i10);
        }

        @Override // u3.f
        public boolean getBoolean(@g0(from = 0) int i10) {
            return this.f63253e.getBoolean(i10);
        }

        @Override // u3.f
        public int getColumnCount() {
            return this.f63253e.getColumnCount();
        }

        @Override // u3.f
        @l
        public String getColumnName(@g0(from = 0) int i10) {
            return this.f63253e.getColumnName(i10);
        }

        @Override // u3.f
        @l
        public List<String> getColumnNames() {
            return this.f63253e.getColumnNames();
        }

        @Override // u3.f
        public double getDouble(@g0(from = 0) int i10) {
            return this.f63253e.getDouble(i10);
        }

        @Override // u3.f
        public float getFloat(@g0(from = 0) int i10) {
            return this.f63253e.getFloat(i10);
        }

        @Override // u3.f
        public int getInt(@g0(from = 0) int i10) {
            return this.f63253e.getInt(i10);
        }

        @Override // u3.f
        public long getLong(@g0(from = 0) int i10) {
            return this.f63253e.getLong(i10);
        }

        @Override // u3.f
        public boolean isNull(@g0(from = 0) int i10) {
            return this.f63253e.isNull(i10);
        }

        @Override // u3.f
        public void j0() {
            this.f63253e.j0();
        }

        @Override // u3.f
        public void p4(@g0(from = 1) int i10, boolean z10) {
            this.f63253e.p4(i10, z10);
        }

        @Override // u3.f
        @l
        public String r4(@g0(from = 0) int i10) {
            return this.f63253e.r4(i10);
        }

        @Override // u3.f
        public void reset() {
            this.f63253e.reset();
        }

        @Override // u3.f
        public boolean y2() {
            boolean zY2 = this.f63253e.y2();
            if (StringsKt.c2(this.f63253e.r4(0), "wal", true)) {
                a().b3();
                return zY2;
            }
            a().A0();
            return zY2;
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010 J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010,R\u0018\u00103\u001a\u00060/j\u0002`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/sqlite/driver/f$c;", "Landroidx/sqlite/driver/f;", "Lv3/d;", "db", "", "sql", "<init>", "(Lv3/d;Ljava/lang/String;)V", "", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "G", "(IJ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "reset", "()V", "j0", "close", "Lv3/i;", "Landroidx/sqlite/driver/SupportStatement;", "e", "Lv3/i;", "delegate", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private final i f63254e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@l v3.d db2, @l String sql) {
            super(db2, sql, null);
            Intrinsics.p(db2, "db");
            Intrinsics.p(sql, "sql");
            this.f63254e = db2.W3(sql);
        }

        @Override // u3.f
        public int A2(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void G(int i10, long j10) {
            d();
            this.f63254e.G(i10, j10);
        }

        @Override // u3.f
        public void J(int i10, @l byte[] value) {
            Intrinsics.p(value, "value");
            d();
            this.f63254e.J(i10, value);
        }

        @Override // u3.f
        public void M(int i10) {
            d();
            this.f63254e.M(i10);
        }

        @Override // u3.f
        public void S(int i10, double d10) {
            d();
            this.f63254e.S(i10, d10);
        }

        @Override // u3.f
        public void X2(int i10, @l String value) {
            Intrinsics.p(value, "value");
            d();
            this.f63254e.E1(i10, value);
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f63254e.close();
            c(true);
        }

        @Override // u3.f
        @l
        public byte[] getBlob(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public int getColumnCount() {
            d();
            return 0;
        }

        @Override // u3.f
        @l
        public String getColumnName(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public double getDouble(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public long getLong(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public boolean isNull(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void j0() {
            d();
            this.f63254e.j0();
        }

        @Override // u3.f
        @l
        public String r4(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void reset() {
            d();
        }

        @Override // u3.f
        public boolean y2() {
            d();
            this.f63254e.F();
            return false;
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001OB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010+J\u0017\u00102\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u000fJ\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\u000fJ\u000f\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u000fR\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001e\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Landroidx/sqlite/driver/f$d;", "Landroidx/sqlite/driver/f;", "Lv3/d;", "db", "", "sql", "<init>", "(Lv3/d;Ljava/lang/String;)V", "", "columnType", "index", "", "k", "(II)V", "o", "()V", "Landroid/database/Cursor;", "r", "()Landroid/database/Cursor;", "c", "p", "(Landroid/database/Cursor;I)V", "", "value", "J", "(I[B)V", "", "S", "(ID)V", "", "G", "(IJ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "reset", "j0", "close", "", "e", "[I", "bindingTypes", "", "f", "[J", "longBindings", "", "g", "[D", "doubleBindings", "", "h", "[Ljava/lang/String;", "stringBindings", "i", "[[B", "blobBindings", "j", "Landroid/database/Cursor;", "cursor", "a", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class d extends f {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @l
        public static final a f63255k = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private int[] f63256e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @l
        private long[] f63257f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @l
        private double[] f63258g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @l
        private String[] f63259h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @l
        private byte[][] f63260i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @m
        private Cursor f63261j;

        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/sqlite/driver/f$d$a;", "", "<init>", "()V", "Landroid/database/Cursor;", "", "index", "b", "(Landroid/database/Cursor;I)I", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int b(Cursor cursor, int i10) {
                int type = cursor.getType(i10);
                int type2 = cursor.getType(i10);
                if (type2 == 0) {
                    return 5;
                }
                int i11 = 1;
                if (type2 != 1) {
                    i11 = 2;
                    if (type2 != 2) {
                        i11 = 3;
                        if (type2 != 3) {
                            if (type2 == 4) {
                                return 4;
                            }
                            throw new IllegalStateException(("Unknown field type: " + type).toString());
                        }
                    }
                }
                return i11;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/sqlite/driver/f$d$b", "Lv3/g;", "Lv3/f;", "statement", "", "c", "(Lv3/f;)V", "", "b", "()Ljava/lang/String;", "sql", "", "a", "()I", "argCount", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b implements v3.g {
            b() {
            }

            @Override // v3.g
            public int a() {
                return d.this.f63256e.length;
            }

            @Override // v3.g
            public String b() {
                return d.this.b();
            }

            @Override // v3.g
            public void c(v3.f statement) {
                Intrinsics.p(statement, "statement");
                int length = d.this.f63256e.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = d.this.f63256e[i10];
                    if (i11 == 1) {
                        statement.G(i10, d.this.f63257f[i10]);
                    } else if (i11 == 2) {
                        statement.S(i10, d.this.f63258g[i10]);
                    } else if (i11 == 3) {
                        String str = d.this.f63259h[i10];
                        Intrinsics.m(str);
                        statement.E1(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = d.this.f63260i[i10];
                        Intrinsics.m(bArr);
                        statement.J(i10, bArr);
                    } else if (i11 == 5) {
                        statement.M(i10);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@l v3.d db2, @l String sql) {
            super(db2, sql, null);
            Intrinsics.p(db2, "db");
            Intrinsics.p(sql, "sql");
            this.f63256e = new int[0];
            this.f63257f = new long[0];
            this.f63258g = new double[0];
            this.f63259h = new String[0];
            this.f63260i = new byte[0][];
        }

        private final void k(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f63256e;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                Intrinsics.o(iArrCopyOf, "copyOf(...)");
                this.f63256e = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f63257f;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    Intrinsics.o(jArrCopyOf, "copyOf(...)");
                    this.f63257f = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f63258g;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    Intrinsics.o(dArrCopyOf, "copyOf(...)");
                    this.f63258g = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f63259h;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    Intrinsics.o(objArrCopyOf, "copyOf(...)");
                    this.f63259h = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f63260i;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                Intrinsics.o(objArrCopyOf2, "copyOf(...)");
                this.f63260i = (byte[][]) objArrCopyOf2;
            }
        }

        private final void o() {
            if (this.f63261j == null) {
                this.f63261j = a().S3(new b());
            }
        }

        private final void p(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                u3.b.b(25, "column index out of range");
                throw null;
            }
        }

        private final Cursor r() {
            Cursor cursor = this.f63261j;
            if (cursor != null) {
                return cursor;
            }
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public int A2(int i10) {
            d();
            o();
            Cursor cursor = this.f63261j;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            p(cursor, i10);
            return f63255k.b(cursor, i10);
        }

        @Override // u3.f
        public void G(int i10, long j10) {
            d();
            k(1, i10);
            this.f63256e[i10] = 1;
            this.f63257f[i10] = j10;
        }

        @Override // u3.f
        public void J(int i10, @l byte[] value) {
            Intrinsics.p(value, "value");
            d();
            k(4, i10);
            this.f63256e[i10] = 4;
            this.f63260i[i10] = value;
        }

        @Override // u3.f
        public void M(int i10) {
            d();
            k(5, i10);
            this.f63256e[i10] = 5;
        }

        @Override // u3.f
        public void S(int i10, double d10) {
            d();
            k(2, i10);
            this.f63256e[i10] = 2;
            this.f63258g[i10] = d10;
        }

        @Override // u3.f
        public void X2(int i10, @l String value) {
            Intrinsics.p(value, "value");
            d();
            k(3, i10);
            this.f63256e[i10] = 3;
            this.f63259h[i10] = value;
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                j0();
                reset();
            }
            c(true);
        }

        @Override // u3.f
        @l
        public byte[] getBlob(int i10) {
            d();
            Cursor cursorR = r();
            p(cursorR, i10);
            byte[] blob = cursorR.getBlob(i10);
            Intrinsics.o(blob, "getBlob(...)");
            return blob;
        }

        @Override // u3.f
        public int getColumnCount() {
            d();
            o();
            Cursor cursor = this.f63261j;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // u3.f
        @l
        public String getColumnName(int i10) {
            d();
            o();
            Cursor cursor = this.f63261j;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            p(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            Intrinsics.o(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // u3.f
        public double getDouble(int i10) {
            d();
            Cursor cursorR = r();
            p(cursorR, i10);
            return cursorR.getDouble(i10);
        }

        @Override // u3.f
        public long getLong(int i10) {
            d();
            Cursor cursorR = r();
            p(cursorR, i10);
            return cursorR.getLong(i10);
        }

        @Override // u3.f
        public boolean isNull(int i10) {
            d();
            Cursor cursorR = r();
            p(cursorR, i10);
            return cursorR.isNull(i10);
        }

        @Override // u3.f
        public void j0() {
            d();
            this.f63256e = new int[0];
            this.f63257f = new long[0];
            this.f63258g = new double[0];
            this.f63259h = new String[0];
            this.f63260i = new byte[0][];
        }

        @Override // u3.f
        @l
        public String r4(int i10) {
            d();
            Cursor cursorR = r();
            p(cursorR, i10);
            String string = cursorR.getString(i10);
            Intrinsics.o(string, "getString(...)");
            return string;
        }

        @Override // u3.f
        public void reset() {
            d();
            Cursor cursor = this.f63261j;
            if (cursor != null) {
                cursor.close();
            }
            this.f63261j = null;
        }

        @Override // u3.f
        public boolean y2() {
            d();
            o();
            Cursor cursor = this.f63261j;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\"J\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020#H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103¨\u00064"}, d2 = {"Landroidx/sqlite/driver/f$e;", "Landroidx/sqlite/driver/f;", "Lv3/d;", "db", "", "sql", "Landroidx/sqlite/driver/f$a$b;", "operation", "<init>", "(Lv3/d;Ljava/lang/String;Landroidx/sqlite/driver/f$a$b;)V", "", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "G", "(IJ)V", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "reset", "()V", "j0", "close", "e", "Landroidx/sqlite/driver/f$a$b;", "()Landroidx/sqlite/driver/f$a$b;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class e extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        private final a.b f63263e;

        /* JADX INFO: compiled from: SupportSQLiteStatement.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f63264a;

            static {
                int[] iArr = new int[a.b.values().length];
                try {
                    iArr[a.b.END.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.b.ROLLBACK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.b.BEGIN_EXCLUSIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.b.BEGIN_IMMEDIATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.b.BEGIN_DEFERRED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f63264a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@l v3.d db2, @l String sql, @l a.b operation) {
            super(db2, sql, null);
            Intrinsics.p(db2, "db");
            Intrinsics.p(sql, "sql");
            Intrinsics.p(operation, "operation");
            this.f63263e = operation;
        }

        @Override // u3.f
        public int A2(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void G(int i10, long j10) {
            d();
            u3.b.b(25, "column index out of range");
            throw null;
        }

        @Override // u3.f
        public void J(int i10, @l byte[] value) {
            Intrinsics.p(value, "value");
            d();
            u3.b.b(25, "column index out of range");
            throw null;
        }

        @Override // u3.f
        public void M(int i10) {
            d();
            u3.b.b(25, "column index out of range");
            throw null;
        }

        @Override // u3.f
        public void S(int i10, double d10) {
            d();
            u3.b.b(25, "column index out of range");
            throw null;
        }

        @Override // u3.f
        public void X2(int i10, @l String value) {
            Intrinsics.p(value, "value");
            d();
            u3.b.b(25, "column index out of range");
            throw null;
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() {
            c(true);
        }

        @l
        public final a.b e() {
            return this.f63263e;
        }

        @Override // u3.f
        @l
        public byte[] getBlob(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public int getColumnCount() {
            d();
            return 0;
        }

        @Override // u3.f
        @l
        public String getColumnName(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public double getDouble(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public long getLong(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public boolean isNull(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void j0() {
            d();
        }

        @Override // u3.f
        @l
        public String r4(int i10) {
            d();
            u3.b.b(21, "no row");
            throw null;
        }

        @Override // u3.f
        public void reset() {
            d();
        }

        @Override // u3.f
        public boolean y2() {
            int i10 = a.f63264a[this.f63263e.ordinal()];
            if (i10 == 1) {
                a().d3();
                a().l3();
                return false;
            }
            if (i10 == 2) {
                a().l3();
                return false;
            }
            if (i10 == 3) {
                a().u0();
                return false;
            }
            if (i10 == 4) {
                a().T0();
                return false;
            }
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            a().O1();
            return false;
        }
    }

    public /* synthetic */ f(v3.d dVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, str);
    }

    @l
    protected final v3.d a() {
        return this.f63249a;
    }

    @l
    protected final String b() {
        return this.f63250b;
    }

    protected final void c(boolean z10) {
        this.f63251c = z10;
    }

    protected final void d() {
        if (this.f63251c) {
            u3.b.b(21, "statement is closed");
            throw null;
        }
    }

    protected final boolean isClosed() {
        return this.f63251c;
    }

    private f(v3.d dVar, String str) {
        this.f63249a = dVar;
        this.f63250b = str;
    }
}