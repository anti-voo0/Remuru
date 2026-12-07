package v3;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SupportSQLiteDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\tJ\u000f\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0018H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\u00020%2\u0006\u0010$\u001a\u00020\u00022\u0010\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001cH&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020%2\u0006\u0010$\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020%2\u0006\u0010$\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H&¢\u0006\u0004\b/\u00100J'\u00106\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H&¢\u0006\u0004\b6\u00107J5\u0010:\u001a\u0002022\u0006\u00101\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u00022\u0012\u00109\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cH&¢\u0006\u0004\b:\u0010;JE\u0010<\u001a\u0002022\u0006\u00101\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\b\u00108\u001a\u0004\u0018\u00010\u00022\u0012\u00109\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001cH&¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010?J)\u0010@\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001cH&¢\u0006\u0004\b@\u0010 J\u0017\u0010B\u001a\u00020\u00142\u0006\u0010A\u001a\u000202H&¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020DH&¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00072\u0006\u0010H\u001a\u000202H&¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0014H&¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0014H&¢\u0006\u0004\bN\u0010\u0016J\u000f\u0010O\u001a\u00020\u0007H&¢\u0006\u0004\bO\u0010\tR\u0014\u0010Q\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0016R\u0014\u0010S\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0016R\u001c\u0010W\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\bV\u0010JR\u0014\u0010Z\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001c\u0010^\u001a\u00020\u00188&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u0010Y\"\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010\u0016R\u0014\u0010a\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u0016R\u0016\u0010d\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u0016R(\u0010k\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020h\u0018\u00010g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006nÀ\u0006\u0001"}, d2 = {"Lv3/d;", "Ljava/io/Closeable;", "", "sql", "Lv3/i;", "W3", "(Ljava/lang/String;)Lv3/i;", "", "u0", "()V", "T0", "O1", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "k3", "(Landroid/database/sqlite/SQLiteTransactionListener;)V", "A4", "x4", "l3", "d3", "", "h0", "()Z", "m4", "", "sleepAfterYieldDelayMillis", "R3", "(J)Z", "", "", "bindArgs", "I3", "(Ljava/lang/String;[Ljava/lang/Object;)V", "numBytes", "g3", "(J)J", "query", "Landroid/database/Cursor;", "n4", "(Ljava/lang/String;)Landroid/database/Cursor;", "A1", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lv3/g;", "S3", "(Lv3/g;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S1", "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "d2", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "whereArgs", "s0", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "j4", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "J2", "(Ljava/lang/String;)V", "f3", "newVersion", "d1", "(I)Z", "Ljava/util/Locale;", "locale", "setLocale", "(Ljava/util/Locale;)V", "cacheSize", "H4", "(I)V", "enabled", "W1", "(Z)V", "b3", "A0", "a1", "isDbLockedByCurrentThread", "Z0", "isExecPerConnectionSQLSupported", "getVersion", "()I", "T3", "version", "Y1", "()J", "maximumSize", "U", "J4", "(J)V", "pageSize", "f4", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "E4", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "z0", "()Ljava/util/List;", "attachedDbs", "M2", "isDatabaseIntegrityOk", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d extends Closeable {
    void A0();

    @l
    Cursor A1(@l String str, @l Object[] objArr);

    void A4(@l SQLiteTransactionListener sQLiteTransactionListener);

    boolean E4();

    void H4(int i10);

    default void I3(@l String sql, @m @SuppressLint({"ArrayReturn"}) Object[] objArr) {
        Intrinsics.p(sql, "sql");
        throw new UnsupportedOperationException();
    }

    void J2(@l String str) throws SQLException;

    void J4(long j10);

    boolean M2();

    default void O1() {
        u0();
    }

    boolean R3(long j10);

    @l
    Cursor S1(@l g gVar, @m CancellationSignal cancellationSignal);

    @l
    Cursor S3(@l g gVar);

    void T0();

    void T3(int i10);

    long U();

    void W1(boolean z10);

    @l
    i W3(@l String str);

    long Y1();

    default boolean Z0() {
        return false;
    }

    boolean a1();

    boolean b3();

    boolean d1(int i10);

    long d2(@l String str, int i10, @l ContentValues contentValues) throws SQLException;

    void d3();

    void f3(@l String str, @l Object[] objArr) throws SQLException;

    boolean f4();

    long g3(long j10);

    @m
    String getPath();

    int getVersion();

    boolean h0();

    boolean isOpen();

    int j4(@l String str, int i10, @l ContentValues contentValues, @m String str2, @m Object[] objArr);

    void k3(@l SQLiteTransactionListener sQLiteTransactionListener);

    void l3();

    boolean m4();

    @l
    Cursor n4(@l String str);

    int s0(@l String str, @m String str2, @m Object[] objArr);

    void setLocale(@l Locale locale);

    void u0();

    default void x4(@l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        k3(transactionListener);
    }

    @m
    List<Pair<String, String>> z0();
}