package androidx.sqlite.db.framework;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.x0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FrameworkSQLiteDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 {2\u00020\u0001:\u0002Y{B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010&\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010%\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020*2\u0006\u0010)\u001a\u00020\u000b2\u0010\u0010&\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010%0$H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020*2\u0006\u0010)\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J!\u00104\u001a\u00020*2\u0006\u0010)\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J'\u0010;\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\u000b2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J5\u0010?\u001a\u0002072\u0006\u00106\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u000b2\u0012\u0010>\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010%\u0018\u00010$H\u0016¢\u0006\u0004\b?\u0010@JE\u0010A\u001a\u0002072\u0006\u00106\u001a\u00020\u000b2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010\u000b2\u0012\u0010>\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010%\u0018\u00010$H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bC\u0010DJ)\u0010E\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0010\u0010&\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010%0$H\u0016¢\u0006\u0004\bE\u0010(J\u0017\u0010G\u001a\u00020\u00192\u0006\u0010F\u001a\u000207H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u000207H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0019H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0019H\u0016¢\u0006\u0004\bS\u0010\u001bJ\u000f\u0010T\u001a\u00020\bH\u0016¢\u0006\u0004\bT\u0010\u0011J\u000f\u0010U\u001a\u00020\bH\u0016¢\u0006\u0004\bU\u0010\u0011J\u0017\u0010W\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u0002H\u0000¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u001bR$\u0010a\u001a\u0002072\u0006\u0010]\u001a\u0002078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010_\"\u0004\b`\u0010OR$\u0010f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u0014\u0010h\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u001bR$\u0010k\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bi\u0010c\"\u0004\bj\u0010eR\u0014\u0010m\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u001bR\u0014\u0010n\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u001bR\u0016\u0010q\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u001bR(\u0010x\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0u\u0018\u00010t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0014\u0010z\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010\u001b¨\u0006|"}, d2 = {"Landroidx/sqlite/db/framework/f;", "Lv3/d;", "Landroid/database/sqlite/SQLiteDatabase;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "", "k", "(Landroid/database/sqlite/SQLiteTransactionListener;)V", "", "sql", "Lv3/i;", "W3", "(Ljava/lang/String;)Lv3/i;", "u0", "()V", "T0", "O1", "k3", "A4", "x4", "l3", "d3", "", "h0", "()Z", "m4", "", "sleepAfterYieldDelayMillis", "R3", "(J)Z", "numBytes", "g3", "(J)J", "", "", "bindArgs", "I3", "(Ljava/lang/String;[Ljava/lang/Object;)V", "query", "Landroid/database/Cursor;", "n4", "(Ljava/lang/String;)Landroid/database/Cursor;", "A1", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lv3/g;", "S3", "(Lv3/g;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S1", "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "d2", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "whereArgs", "s0", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "j4", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "J2", "(Ljava/lang/String;)V", "f3", "newVersion", "d1", "(I)Z", "Ljava/util/Locale;", "locale", "setLocale", "(Ljava/util/Locale;)V", "cacheSize", "H4", "(I)V", "enabled", "W1", "(Z)V", "b3", "A0", "close", "sqLiteDatabase", "o", "(Landroid/database/sqlite/SQLiteDatabase;)Z", "a", "Landroid/database/sqlite/SQLiteDatabase;", "a1", "isDbLockedByCurrentThread", "value", "getVersion", "()I", "T3", "version", "Y1", "()J", "u", "(J)V", "maximumSize", "Z0", "isExecPerConnectionSQLSupported", "U", "J4", "pageSize", "f4", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "E4", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "z0", "()Ljava/util/List;", "attachedDbs", "M2", "isDatabaseIntegrityOk", "b", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameworkSQLiteDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameworkSQLiteDatabase.android.kt\nandroidx/sqlite/db/framework/FrameworkSQLiteDatabase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,369:1\n1#2:370\n*E\n"})
public final class f implements v3.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final b f63209b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String[] f63210c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String[] f63211d = new String[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final Lazy<Method> f63212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final Lazy<Method> f63213f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final SQLiteDatabase f63214a;

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/sqlite/db/framework/f$a;", "", "<init>", "()V", "Landroid/database/sqlite/SQLiteDatabase;", "sQLiteDatabase", "", "sql", "", "bindArgs", "", "a", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/Object;)V", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @x0(30)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f63215a = new a();

        private a() {
        }

        public final void a(@qd.l SQLiteDatabase sQLiteDatabase, @qd.l String sql, @qd.m Object[] objArr) {
            Intrinsics.p(sQLiteDatabase, "sQLiteDatabase");
            Intrinsics.p(sql, "sql");
            sQLiteDatabase.execPerConnectionSQL(sql, objArr);
        }
    }

    /* JADX INFO: compiled from: FrameworkSQLiteDatabase.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u0004\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/sqlite/db/framework/f$b;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", "getThreadSessionMethod$delegate", "Lkotlin/Lazy;", "d", "()Ljava/lang/reflect/Method;", "getThreadSessionMethod", "beginTransactionMethod$delegate", "c", "beginTransactionMethod", "", "", "CONFLICT_VALUES", "[Ljava/lang/String;", "EMPTY_STRING_ARRAY", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method c() {
            return (Method) f.f63213f.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Method d() {
            return (Method) f.f63212e.getValue();
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f63212e = LazyKt.b(lazyThreadSafetyMode, new d());
        f63213f = LazyKt.b(lazyThreadSafetyMode, new e());
    }

    public f(@qd.l SQLiteDatabase delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f63214a = delegate;
    }

    public static Cursor b(Function4 function4, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) function4.H(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method h() {
        Class<?> returnType;
        try {
            Method methodD = f63209b.d();
            if (methodD == null || (returnType = methodD.getReturnType()) == null) {
                return null;
            }
            Class cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method i() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private final void k(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, InvocationTargetException {
        b bVar = f63209b;
        if (bVar.c() == null || bVar.d() == null) {
            if (sQLiteTransactionListener != null) {
                k3(sQLiteTransactionListener);
                return;
            } else {
                u0();
                return;
            }
        }
        Method methodC = bVar.c();
        Intrinsics.m(methodC);
        Method methodD = bVar.d();
        Intrinsics.m(methodD);
        Object objInvoke = methodD.invoke(this.f63214a, null);
        if (objInvoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        methodC.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteCursor p(v3.g gVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.m(sQLiteQuery);
        gVar.c(new k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    private static final Cursor r(Function4 function4, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) function4.H(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor t(v3.g gVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.m(sQLiteQuery);
        gVar.c(new k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // v3.d
    public void A0() {
        this.f63214a.disableWriteAheadLogging();
    }

    @Override // v3.d
    @qd.l
    public Cursor A1(@qd.l String query, @qd.l Object[] bindArgs) {
        Intrinsics.p(query, "query");
        Intrinsics.p(bindArgs, "bindArgs");
        return S3(new v3.b(query, bindArgs));
    }

    @Override // v3.d
    public void A4(@qd.l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        this.f63214a.beginTransactionWithListenerNonExclusive(transactionListener);
    }

    @Override // v3.d
    public boolean E4() {
        return this.f63214a.isWriteAheadLoggingEnabled();
    }

    @Override // v3.d
    public void H4(int i10) {
        this.f63214a.setMaxSqlCacheSize(i10);
    }

    @Override // v3.d
    public void I3(@qd.l String sql, @qd.m Object[] objArr) {
        Intrinsics.p(sql, "sql");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            throw new UnsupportedOperationException(android.support.v4.media.a.a("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: ", i10));
        }
        a.f63215a.a(this.f63214a, sql, objArr);
    }

    @Override // v3.d
    public void J2(@qd.l String sql) throws SQLException {
        Intrinsics.p(sql, "sql");
        this.f63214a.execSQL(sql);
    }

    @Override // v3.d
    public void J4(long j10) {
        this.f63214a.setPageSize(j10);
    }

    @Override // v3.d
    public boolean M2() {
        return this.f63214a.isDatabaseIntegrityOk();
    }

    @Override // v3.d
    public void O1() throws IllegalAccessException, InvocationTargetException {
        k(null);
    }

    @Override // v3.d
    public boolean R3(long j10) {
        return this.f63214a.yieldIfContendedSafely(j10);
    }

    @Override // v3.d
    @qd.l
    public Cursor S1(@qd.l final v3.g query, @qd.m CancellationSignal cancellationSignal) {
        Intrinsics.p(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f63214a;
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return f.t(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String strB = query.b();
        String[] strArr = f63211d;
        Intrinsics.m(cancellationSignal);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, strB, strArr, null, cancellationSignal);
        Intrinsics.o(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // v3.d
    @qd.l
    public Cursor S3(@qd.l final v3.g query) {
        Intrinsics.p(query, "query");
        final Function4 function4 = new Function4() { // from class: androidx.sqlite.db.framework.b
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                return f.p(query, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f63214a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return f.b(function4, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.b(), f63211d, null);
        Intrinsics.o(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // v3.d
    public void T0() {
        this.f63214a.beginTransactionNonExclusive();
    }

    @Override // v3.d
    public void T3(int i10) {
        this.f63214a.setVersion(i10);
    }

    @Override // v3.d
    public long U() {
        return this.f63214a.getPageSize();
    }

    @Override // v3.d
    public void W1(boolean z10) {
        this.f63214a.setForeignKeyConstraintsEnabled(z10);
    }

    @Override // v3.d
    @qd.l
    public v3.i W3(@qd.l String sql) {
        Intrinsics.p(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f63214a.compileStatement(sql);
        Intrinsics.o(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new l(sQLiteStatementCompileStatement);
    }

    @Override // v3.d
    public long Y1() {
        return this.f63214a.getMaximumSize();
    }

    @Override // v3.d
    public boolean Z0() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override // v3.d
    public boolean a1() {
        return this.f63214a.isDbLockedByCurrentThread();
    }

    @Override // v3.d
    public boolean b3() {
        return this.f63214a.enableWriteAheadLogging();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f63214a.close();
    }

    @Override // v3.d
    public boolean d1(int i10) {
        return this.f63214a.needUpgrade(i10);
    }

    @Override // v3.d
    public long d2(@qd.l String table, int i10, @qd.l ContentValues values) throws SQLException {
        Intrinsics.p(table, "table");
        Intrinsics.p(values, "values");
        return this.f63214a.insertWithOnConflict(table, null, values, i10);
    }

    @Override // v3.d
    public void d3() {
        this.f63214a.setTransactionSuccessful();
    }

    @Override // v3.d
    public void f3(@qd.l String sql, @qd.l Object[] bindArgs) throws SQLException {
        Intrinsics.p(sql, "sql");
        Intrinsics.p(bindArgs, "bindArgs");
        this.f63214a.execSQL(sql, bindArgs);
    }

    @Override // v3.d
    public boolean f4() {
        return this.f63214a.isReadOnly();
    }

    @Override // v3.d
    public long g3(long j10) {
        this.f63214a.setMaximumSize(j10);
        return this.f63214a.getMaximumSize();
    }

    @Override // v3.d
    @qd.m
    public String getPath() {
        return this.f63214a.getPath();
    }

    @Override // v3.d
    public int getVersion() {
        return this.f63214a.getVersion();
    }

    @Override // v3.d
    public boolean h0() {
        return this.f63214a.inTransaction();
    }

    @Override // v3.d
    public boolean isOpen() {
        return this.f63214a.isOpen();
    }

    @Override // v3.d
    public int j4(@qd.l String table, int i10, @qd.l ContentValues values, @qd.m String str, @qd.m Object[] objArr) {
        Intrinsics.p(table, "table");
        Intrinsics.p(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f63210c[i10]);
        sb2.append(table);
        sb2.append(" SET ");
        int i11 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i11 > 0 ? "," : "");
            sb2.append(str2);
            objArr2[i11] = values.get(str2);
            sb2.append("=?");
            i11++;
        }
        if (objArr != null) {
            for (int i12 = size; i12 < length; i12++) {
                objArr2[i12] = objArr[i12 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        v3.i iVarW3 = W3(sb2.toString());
        v3.b.f119209c.b(iVarW3, objArr2);
        return ((l) iVarW3).D0();
    }

    @Override // v3.d
    public void k3(@qd.l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        this.f63214a.beginTransactionWithListener(transactionListener);
    }

    @Override // v3.d
    public void l3() {
        this.f63214a.endTransaction();
    }

    @Override // v3.d
    public boolean m4() {
        return this.f63214a.yieldIfContendedSafely();
    }

    @Override // v3.d
    @qd.l
    public Cursor n4(@qd.l String query) {
        Intrinsics.p(query, "query");
        return S3(new v3.b(query));
    }

    public final boolean o(@qd.l SQLiteDatabase sqLiteDatabase) {
        Intrinsics.p(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.g(this.f63214a, sqLiteDatabase);
    }

    @Override // v3.d
    public int s0(@qd.l String table, @qd.m String str, @qd.m Object[] objArr) {
        Intrinsics.p(table, "table");
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(table);
        if (str != null && str.length() != 0) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        v3.i iVarW3 = W3(sb2.toString());
        v3.b.f119209c.b(iVarW3, objArr);
        return ((l) iVarW3).D0();
    }

    @Override // v3.d
    public void setLocale(@qd.l Locale locale) {
        Intrinsics.p(locale, "locale");
        this.f63214a.setLocale(locale);
    }

    public void u(long j10) {
        this.f63214a.setMaximumSize(j10);
    }

    @Override // v3.d
    public void u0() {
        this.f63214a.beginTransaction();
    }

    @Override // v3.d
    public void x4(@qd.l SQLiteTransactionListener transactionListener) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.p(transactionListener, "transactionListener");
        k(transactionListener);
    }

    @Override // v3.d
    @qd.m
    public List<Pair<String, String>> z0() {
        return this.f63214a.getAttachedDbs();
    }
}