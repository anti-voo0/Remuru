package androidx.room.support;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.x0;
import androidx.room.support.p;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u000f\u0011\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/room/support/p;", "Lv3/e;", "Landroidx/room/r;", "delegate", "Landroidx/room/support/b;", "autoCloser", "<init>", "(Lv3/e;Landroidx/room/support/b;)V", "", "close", "()V", "", "enabled", "setWriteAheadLoggingEnabled", "(Z)V", "a", "Lv3/e;", "c", "()Lv3/e;", "b", "Landroidx/room/support/b;", "()Landroidx/room/support/b;", "Landroidx/room/support/p$a;", "Landroidx/room/support/p$a;", "autoClosingDb", "Lv3/d;", "getWritableDatabase", "()Lv3/d;", "writableDatabase", "getReadableDatabase", "readableDatabase", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p implements v3.e, androidx.room.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v3.e f62681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.room.support.b f62682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a f62683c;

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010%J)\u0010)\u001a\u00020#2\u0006\u0010\"\u001a\u00020\t2\u0010\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010'0&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020#2\u0006\u0010\"\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020#2\u0006\u0010\"\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b0\u00101J'\u00107\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\t2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J5\u0010;\u001a\u0002032\u0006\u00102\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\t2\u0012\u0010:\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010'\u0018\u00010&H\u0016¢\u0006\u0004\b;\u0010<JE\u0010=\u001a\u0002032\u0006\u00102\u001a\u00020\t2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\b\u00109\u001a\u0004\u0018\u00010\t2\u0012\u0010:\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010'\u0018\u00010&H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010@J)\u0010A\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0010\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010'0&H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u000203H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010H\u001a\u00020\u00062\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u000203H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u0017H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0017H\u0016¢\u0006\u0004\bP\u0010\u0019J\u000f\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010\bJ\u000f\u0010R\u001a\u00020\u0006H\u0016¢\u0006\u0004\bR\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0019R$\u0010W\u001a\u0002032\u0006\u0010W\u001a\u0002038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010LR\u0014\u0010]\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R$\u0010a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010\\\"\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0019R\u0014\u0010d\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0019R\u0016\u0010g\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0019R(\u0010n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0k\u0018\u00010j8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0019¨\u0006q"}, d2 = {"Landroidx/room/support/p$a;", "Lv3/d;", "Landroidx/room/support/b;", "autoCloser", "<init>", "(Landroidx/room/support/b;)V", "", "C", "()V", "", "sql", "Lv3/i;", "W3", "(Ljava/lang/String;)Lv3/i;", "u0", "T0", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "k3", "(Landroid/database/sqlite/SQLiteTransactionListener;)V", "A4", "l3", "d3", "", "h0", "()Z", "m4", "", "sleepAfterYieldDelayMillis", "R3", "(J)Z", "numBytes", "g3", "(J)J", "query", "Landroid/database/Cursor;", "n4", "(Ljava/lang/String;)Landroid/database/Cursor;", "", "", "bindArgs", "A1", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lv3/g;", "S3", "(Lv3/g;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S1", "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "d2", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "whereArgs", "s0", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "j4", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "J2", "(Ljava/lang/String;)V", "f3", "(Ljava/lang/String;[Ljava/lang/Object;)V", "newVersion", "d1", "(I)Z", "Ljava/util/Locale;", "locale", "setLocale", "(Ljava/util/Locale;)V", "cacheSize", "H4", "(I)V", "enabled", "W1", "(Z)V", "b3", "A0", "close", "a", "Landroidx/room/support/b;", "a1", "isDbLockedByCurrentThread", "version", "getVersion", "()I", "T3", "Y1", "()J", "maximumSize", "U", "J4", "(J)V", "pageSize", "f4", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "E4", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "z0", "()Ljava/util/List;", "attachedDbs", "M2", "isDatabaseIntegrityOk", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements v3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.room.support.b f62684a;

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<v3.d, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f62686a = new b();

            b() {
                super(1, v3.d.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(v3.d p02) {
                Intrinsics.p(p02, "p0");
                return Boolean.valueOf(p02.h0());
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class k extends FunctionReferenceImpl implements Function1<v3.d, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final k f62695a = new k();

            k() {
                super(1, v3.d.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(v3.d p02) {
                Intrinsics.p(p02, "p0");
                return Boolean.valueOf(p02.m4());
            }
        }

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class l extends FunctionReferenceImpl implements Function1<v3.d, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final l f62696a = new l();

            l() {
                super(1, v3.d.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(v3.d p02) {
                Intrinsics.p(p02, "p0");
                return Boolean.valueOf(p02.m4());
            }
        }

        public a(@qd.l androidx.room.support.b autoCloser) {
            Intrinsics.p(autoCloser, "autoCloser");
            this.f62684a = autoCloser;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean A(int i10, v3.d db2) {
            Intrinsics.p(db2, "db");
            return db2.d1(i10);
        }

        private static final Object D(v3.d it) {
            Intrinsics.p(it, "it");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit H(boolean z10, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.W1(z10);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit K(Locale locale, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.setLocale(locale);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit L(int i10, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.H4(i10);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long N(long j10, v3.d db2) {
            Intrinsics.p(db2, "db");
            return db2.g3(j10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int P(String str, int i10, ContentValues contentValues, String str2, Object[] objArr, v3.d db2) {
            Intrinsics.p(db2, "db");
            return db2.j4(str, i10, contentValues, str2, objArr);
        }

        public static /* synthetic */ Object a(v3.d dVar) {
            D(dVar);
            return null;
        }

        public static /* synthetic */ Object g(long j10, v3.d dVar) {
            t(j10, dVar);
            return null;
        }

        private static final Object t(long j10, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.J4(j10);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit u(int i10, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.T3(i10);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int v(String str, String str2, Object[] objArr, v3.d db2) {
            Intrinsics.p(db2, "db");
            return db2.s0(str, str2, objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit x(String str, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.J2(str);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit y(String str, Object[] objArr, v3.d db2) {
            Intrinsics.p(db2, "db");
            db2.f3(str, objArr);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long z(String str, int i10, ContentValues contentValues, v3.d db2) {
            Intrinsics.p(db2, "db");
            return db2.d2(str, i10, contentValues);
        }

        @Override // v3.d
        public void A0() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // v3.d
        @qd.l
        public Cursor A1(@qd.l String query, @qd.l Object[] bindArgs) {
            Intrinsics.p(query, "query");
            Intrinsics.p(bindArgs, "bindArgs");
            try {
                return new c(this.f62684a.l().A1(query, bindArgs), this.f62684a);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        public void A4(@qd.l SQLiteTransactionListener transactionListener) {
            Intrinsics.p(transactionListener, "transactionListener");
            try {
                this.f62684a.l().A4(transactionListener);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        public final void C() {
            this.f62684a.h(new androidx.room.support.k());
        }

        @Override // v3.d
        public boolean E4() {
            return ((Boolean) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.f
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((v3.d) obj).E4());
                }
            })).booleanValue();
        }

        @Override // v3.d
        public void H4(final int i10) {
            this.f62684a.h(new Function1() { // from class: androidx.room.support.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.L(i10, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        public void J2(@qd.l final String sql) throws SQLException {
            Intrinsics.p(sql, "sql");
            this.f62684a.h(new Function1() { // from class: androidx.room.support.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.x(sql, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        public void J4(final long j10) {
            this.f62684a.h(new Function1() { // from class: androidx.room.support.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    p.a.g(j10, (v3.d) obj);
                    return null;
                }
            });
        }

        @Override // v3.d
        public boolean M2() {
            return ((Boolean) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.c
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((v3.d) obj).M2());
                }
            })).booleanValue();
        }

        @Override // v3.d
        public boolean R3(long j10) {
            return ((Boolean) this.f62684a.h(l.f62696a)).booleanValue();
        }

        @Override // v3.d
        @qd.l
        @x0(api = 24)
        public Cursor S1(@qd.l v3.g query, @qd.m CancellationSignal cancellationSignal) {
            Intrinsics.p(query, "query");
            try {
                return new c(this.f62684a.l().S1(query, cancellationSignal), this.f62684a);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        @qd.l
        public Cursor S3(@qd.l v3.g query) {
            Intrinsics.p(query, "query");
            try {
                return new c(this.f62684a.l().S3(query), this.f62684a);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        public void T0() {
            try {
                this.f62684a.l().T0();
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        public void T3(final int i10) {
            this.f62684a.h(new Function1() { // from class: androidx.room.support.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.u(i10, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        public long U() {
            return ((Number) this.f62684a.h(new MutablePropertyReference1Impl() { // from class: androidx.room.support.p.a.h
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((v3.d) obj).U());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((v3.d) obj).J4(((Number) obj2).longValue());
                }
            })).longValue();
        }

        @Override // v3.d
        public void W1(final boolean z10) {
            this.f62684a.h(new Function1() { // from class: androidx.room.support.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.H(z10, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        @qd.l
        public v3.i W3(@qd.l String sql) {
            Intrinsics.p(sql, "sql");
            return new b(sql, this.f62684a);
        }

        @Override // v3.d
        public long Y1() {
            return ((Number) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.g
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((v3.d) obj).Y1());
                }
            })).longValue();
        }

        @Override // v3.d
        public boolean a1() {
            if (this.f62684a.j() == null) {
                return false;
            }
            return ((Boolean) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.d
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((v3.d) obj).a1());
                }
            })).booleanValue();
        }

        @Override // v3.d
        public boolean b3() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f62684a.f();
        }

        @Override // v3.d
        public boolean d1(final int i10) {
            return ((Boolean) this.f62684a.h(new Function1() { // from class: androidx.room.support.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(p.a.A(i10, (v3.d) obj));
                }
            })).booleanValue();
        }

        @Override // v3.d
        public long d2(@qd.l final String table, final int i10, @qd.l final ContentValues values) throws SQLException {
            Intrinsics.p(table, "table");
            Intrinsics.p(values, "values");
            return ((Number) this.f62684a.h(new Function1() { // from class: androidx.room.support.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(p.a.z(table, i10, values, (v3.d) obj));
                }
            })).longValue();
        }

        @Override // v3.d
        public void d3() {
            v3.d dVarJ = this.f62684a.j();
            Intrinsics.m(dVarJ);
            dVarJ.d3();
        }

        @Override // v3.d
        public void f3(@qd.l final String sql, @qd.l final Object[] bindArgs) throws SQLException {
            Intrinsics.p(sql, "sql");
            Intrinsics.p(bindArgs, "bindArgs");
            this.f62684a.h(new Function1() { // from class: androidx.room.support.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.y(sql, bindArgs, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        public boolean f4() {
            return ((Boolean) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.e
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((v3.d) obj).f4());
                }
            })).booleanValue();
        }

        @Override // v3.d
        public long g3(final long j10) {
            return ((Number) this.f62684a.h(new Function1() { // from class: androidx.room.support.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(p.a.N(j10, (v3.d) obj));
                }
            })).longValue();
        }

        @Override // v3.d
        @qd.m
        public String getPath() {
            return (String) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.i
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((v3.d) obj).getPath();
                }
            });
        }

        @Override // v3.d
        public int getVersion() {
            return ((Number) this.f62684a.h(new MutablePropertyReference1Impl() { // from class: androidx.room.support.p.a.j
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((v3.d) obj).getVersion());
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((v3.d) obj).T3(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // v3.d
        public boolean h0() {
            if (this.f62684a.j() == null) {
                return false;
            }
            return ((Boolean) this.f62684a.h(b.f62686a)).booleanValue();
        }

        @Override // v3.d
        public boolean isOpen() {
            return this.f62684a.o();
        }

        @Override // v3.d
        public int j4(@qd.l final String table, final int i10, @qd.l final ContentValues values, @qd.m final String str, @qd.m final Object[] objArr) {
            Intrinsics.p(table, "table");
            Intrinsics.p(values, "values");
            return ((Number) this.f62684a.h(new Function1() { // from class: androidx.room.support.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(p.a.P(table, i10, values, str, objArr, (v3.d) obj));
                }
            })).intValue();
        }

        @Override // v3.d
        public void k3(@qd.l SQLiteTransactionListener transactionListener) {
            Intrinsics.p(transactionListener, "transactionListener");
            try {
                this.f62684a.l().k3(transactionListener);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        public void l3() {
            try {
                v3.d dVarJ = this.f62684a.j();
                Intrinsics.m(dVarJ);
                dVarJ.l3();
            } finally {
                this.f62684a.g();
            }
        }

        @Override // v3.d
        public boolean m4() {
            return ((Boolean) this.f62684a.h(k.f62695a)).booleanValue();
        }

        @Override // v3.d
        @qd.l
        public Cursor n4(@qd.l String query) {
            Intrinsics.p(query, "query");
            try {
                return new c(this.f62684a.l().n4(query), this.f62684a);
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        public int s0(@qd.l final String table, @qd.m final String str, @qd.m final Object[] objArr) {
            Intrinsics.p(table, "table");
            return ((Number) this.f62684a.h(new Function1() { // from class: androidx.room.support.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(p.a.v(table, str, objArr, (v3.d) obj));
                }
            })).intValue();
        }

        @Override // v3.d
        public void setLocale(@qd.l final Locale locale) {
            Intrinsics.p(locale, "locale");
            this.f62684a.h(new Function1() { // from class: androidx.room.support.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.a.K(locale, (v3.d) obj);
                }
            });
        }

        @Override // v3.d
        public void u0() {
            try {
                this.f62684a.l().u0();
            } catch (Throwable th) {
                this.f62684a.g();
                throw th;
            }
        }

        @Override // v3.d
        @qd.m
        public List<Pair<String, String>> z0() {
            return (List) this.f62684a.h(new PropertyReference1Impl() { // from class: androidx.room.support.p.a.a
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((v3.d) obj).z0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010$\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010$\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010D¨\u0006F"}, d2 = {"Landroidx/room/support/p$b;", "Lv3/i;", "", "sql", "Landroidx/room/support/b;", "autoCloser", "<init>", "(Ljava/lang/String;Landroidx/room/support/b;)V", "T", "Lkotlin/Function1;", "block", "p", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "columnType", "index", "", "h", "(II)V", "Lv3/f;", "query", "g", "(Lv3/f;)V", "close", "()V", "F", "D0", "()I", "", "O3", "()J", "z1", "j3", "()Ljava/lang/String;", "M", "(I)V", "value", "G", "(IJ)V", "", "S", "(ID)V", "E1", "(ILjava/lang/String;)V", "", "J", "(I[B)V", "j0", "a", "Ljava/lang/String;", "b", "Landroidx/room/support/b;", "", "c", "[I", "bindingTypes", "", "d", "[J", "longBindings", "", "e", "[D", "doubleBindings", "", "f", "[Ljava/lang/String;", "stringBindings", "[[B", "blobBindings", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class b implements v3.i {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        public static final a f62697h = new a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f62698i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f62699j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f62700k = 3;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f62701l = 4;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f62702m = 5;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f62703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.room.support.b f62704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private int[] f62705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private long[] f62706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private double[] f62707e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private String[] f62708f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private byte[][] f62709g;

        /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/room/support/p$b$a;", "", "<init>", "()V", "", "COLUMN_TYPE_LONG", "I", "COLUMN_TYPE_DOUBLE", "COLUMN_TYPE_STRING", "COLUMN_TYPE_BLOB", "COLUMN_TYPE_NULL", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public b(@qd.l String sql, @qd.l androidx.room.support.b autoCloser) {
            Intrinsics.p(sql, "sql");
            Intrinsics.p(autoCloser, "autoCloser");
            this.f62703a = sql;
            this.f62704b = autoCloser;
            this.f62705c = new int[0];
            this.f62706d = new long[0];
            this.f62707e = new double[0];
            this.f62708f = new String[0];
            this.f62709g = new byte[0][];
        }

        private final void g(v3.f fVar) {
            int length = this.f62705c.length;
            for (int i10 = 1; i10 < length; i10++) {
                int i11 = this.f62705c[i10];
                if (i11 == 1) {
                    fVar.G(i10, this.f62706d[i10]);
                } else if (i11 == 2) {
                    fVar.S(i10, this.f62707e[i10]);
                } else if (i11 == 3) {
                    String str = this.f62708f[i10];
                    Intrinsics.m(str);
                    fVar.E1(i10, str);
                } else if (i11 == 4) {
                    byte[] bArr = this.f62709g[i10];
                    Intrinsics.m(bArr);
                    fVar.J(i10, bArr);
                } else if (i11 == 5) {
                    fVar.M(i10);
                }
            }
        }

        private final void h(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f62705c;
            if (iArr.length < i12) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i12);
                Intrinsics.o(iArrCopyOf, "copyOf(...)");
                this.f62705c = iArrCopyOf;
            }
            if (i10 == 1) {
                long[] jArr = this.f62706d;
                if (jArr.length < i12) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i12);
                    Intrinsics.o(jArrCopyOf, "copyOf(...)");
                    this.f62706d = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f62707e;
                if (dArr.length < i12) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i12);
                    Intrinsics.o(dArrCopyOf, "copyOf(...)");
                    this.f62707e = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f62708f;
                if (strArr.length < i12) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i12);
                    Intrinsics.o(objArrCopyOf, "copyOf(...)");
                    this.f62708f = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f62709g;
            if (bArr.length < i12) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i12);
                Intrinsics.o(objArrCopyOf2, "copyOf(...)");
                this.f62709g = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(v3.i statement) {
            Intrinsics.p(statement, "statement");
            statement.F();
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long k(v3.i obj) {
            Intrinsics.p(obj, "obj");
            return obj.O3();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int o(v3.i obj) {
            Intrinsics.p(obj, "obj");
            return obj.D0();
        }

        private final <T> T p(final Function1<? super v3.i, ? extends T> function1) {
            return (T) this.f62704b.h(new Function1() { // from class: androidx.room.support.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p.b.r(this.f62712a, function1, (v3.d) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object r(b bVar, Function1 function1, v3.d db2) {
            Intrinsics.p(db2, "db");
            v3.i iVarW3 = db2.W3(bVar.f62703a);
            bVar.g(iVarW3);
            return function1.invoke(iVarW3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long t(v3.i obj) {
            Intrinsics.p(obj, "obj");
            return obj.z1();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String u(v3.i obj) {
            Intrinsics.p(obj, "obj");
            return obj.j3();
        }

        @Override // v3.i
        public int D0() {
            return ((Number) p(new s())).intValue();
        }

        @Override // v3.f
        public void E1(int i10, @qd.l String value) {
            Intrinsics.p(value, "value");
            h(3, i10);
            this.f62705c[i10] = 3;
            this.f62708f[i10] = value;
        }

        @Override // v3.i
        public void F() {
            p(new v());
        }

        @Override // v3.f
        public void G(int i10, long j10) {
            h(1, i10);
            this.f62705c[i10] = 1;
            this.f62706d[i10] = j10;
        }

        @Override // v3.f
        public void J(int i10, @qd.l byte[] value) {
            Intrinsics.p(value, "value");
            h(4, i10);
            this.f62705c[i10] = 4;
            this.f62709g[i10] = value;
        }

        @Override // v3.f
        public void M(int i10) {
            h(5, i10);
            this.f62705c[i10] = 5;
        }

        @Override // v3.i
        public long O3() {
            return ((Number) p(new u())).longValue();
        }

        @Override // v3.f
        public void S(int i10, double d10) {
            h(2, i10);
            this.f62705c[i10] = 2;
            this.f62707e[i10] = d10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            j0();
        }

        @Override // v3.f
        public void j0() {
            this.f62705c = new int[0];
            this.f62706d = new long[0];
            this.f62707e = new double[0];
            this.f62708f = new String[0];
            this.f62709g = new byte[0][];
        }

        @Override // v3.i
        @qd.m
        public String j3() {
            return (String) p(new r());
        }

        @Override // v3.i
        public long z1() {
            return ((Number) p(new q())).longValue();
        }
    }

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u0014J \u0010\u001e\u001a\u00020\n2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\n2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b \u0010\u001fJ \u0010!\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b!\u0010\"J6\u0010$\u001a(\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c \u001d*\u0014\u0012\u000e\b\u0001\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010#0#H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b&\u0010\fJ \u0010(\u001a\n \u001d*\u0004\u0018\u00010'0'2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b(\u0010)J \u0010*\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b*\u0010\"J(\u0010-\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n2\u000e\u0010,\u001a\n \u001d*\u0004\u0018\u00010+0+H\u0096\u0001¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b0\u00101J\u0018\u00102\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b2\u00103J\u0018\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b5\u00106J\u0018\u00108\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b8\u00109J\u0018\u0010;\u001a\u00020:2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b=\u00103J\u0018\u0010>\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b>\u0010\u0011J\u0010\u0010?\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b?\u0010\tJ\u0010\u0010@\u001a\u00020\u000fH\u0097\u0001¢\u0006\u0004\b@\u0010\u0014J\u0010\u0010A\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bA\u0010\u0014J \u0010C\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010B0BH\u0096\u0001¢\u0006\u0004\bC\u0010DJ \u0010E\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010B0BH\u0096\u0001¢\u0006\u0004\bE\u0010DJ \u0010G\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010F0FH\u0096\u0001¢\u0006\u0004\bG\u0010HJ \u0010I\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010F0FH\u0096\u0001¢\u0006\u0004\bI\u0010HJ0\u0010L\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010J0J2\u000e\u0010,\u001a\n \u001d*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\n \u001d*\u0004\u0018\u00010K0KH\u0096\u0001¢\u0006\u0004\bN\u0010OJ\u0010\u0010P\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\bP\u0010\u0014J \u0010R\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bR\u0010SJ\u0018\u0010T\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bT\u0010UJ(\u0010V\u001a\n \u001d*\u0004\u0018\u00010Q0Q2\u000e\u0010\u000e\u001a\n \u001d*\u0004\u0018\u00010Q0QH\u0096\u0001¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006\\"}, d2 = {"Landroidx/room/support/p$c;", "Landroid/database/Cursor;", "delegate", "Landroidx/room/support/b;", "autoCloser", "<init>", "(Landroid/database/Cursor;Landroidx/room/support/b;)V", "", "close", "()V", "", "getCount", "()I", "getPosition", "p0", "", "move", "(I)Z", "moveToPosition", "moveToFirst", "()Z", "moveToLast", "moveToNext", "moveToPrevious", "isFirst", "isLast", "isBeforeFirst", "isAfterLast", "", "kotlin.jvm.PlatformType", "getColumnIndex", "(Ljava/lang/String;)I", "getColumnIndexOrThrow", "getColumnName", "(I)Ljava/lang/String;", "", "getColumnNames", "()[Ljava/lang/String;", "getColumnCount", "", "getBlob", "(I)[B", "getString", "Landroid/database/CharArrayBuffer;", "p1", "copyStringToBuffer", "(ILandroid/database/CharArrayBuffer;)V", "", "getShort", "(I)S", "getInt", "(I)I", "", "getLong", "(I)J", "", "getFloat", "(I)F", "", "getDouble", "(I)D", "getType", "isNull", "deactivate", "requery", "isClosed", "Landroid/database/ContentObserver;", "registerContentObserver", "(Landroid/database/ContentObserver;)V", "unregisterContentObserver", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "(Landroid/database/DataSetObserver;)V", "unregisterDataSetObserver", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "(Landroid/content/ContentResolver;Landroid/net/Uri;)V", "getNotificationUri", "()Landroid/net/Uri;", "getWantsAllOnMoveCalls", "Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "getExtras", "()Landroid/os/Bundle;", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "a", "Landroid/database/Cursor;", "b", "Landroidx/room/support/b;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements Cursor, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Cursor f62710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.room.support.b f62711b;

        public c(@qd.l Cursor delegate, @qd.l androidx.room.support.b autoCloser) {
            Intrinsics.p(delegate, "delegate");
            Intrinsics.p(autoCloser, "autoCloser");
            this.f62710a = delegate;
            this.f62711b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f62710a.close();
            this.f62711b.g();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f62710a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @Deprecated(message = "Deprecated in Java")
        public void deactivate() {
            this.f62710a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f62710a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f62710a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f62710a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f62710a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f62710a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f62710a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f62710a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f62710a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f62710a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f62710a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f62710a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f62710a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.f62710a.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f62710a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f62710a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f62710a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f62710a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f62710a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f62710a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f62710a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f62710a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f62710a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f62710a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f62710a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f62710a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f62710a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f62710a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f62710a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f62710a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f62710a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f62710a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f62710a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @Deprecated(message = "Deprecated in Java")
        public boolean requery() {
            return this.f62710a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f62710a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.f62710a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f62710a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f62710a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f62710a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public p(@qd.l v3.e delegate, @qd.l androidx.room.support.b autoCloser) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(autoCloser, "autoCloser");
        this.f62681a = delegate;
        this.f62682b = autoCloser;
        this.f62683c = new a(autoCloser);
        autoCloser.n(delegate);
    }

    @qd.l
    public final androidx.room.support.b a() {
        return this.f62682b;
    }

    @Override // androidx.room.r
    @qd.l
    public v3.e c() {
        return this.f62681a;
    }

    @Override // v3.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62683c.close();
    }

    @Override // v3.e
    @qd.m
    public String getDatabaseName() {
        return this.f62681a.getDatabaseName();
    }

    @Override // v3.e
    @qd.l
    public v3.d getReadableDatabase() {
        this.f62683c.C();
        return this.f62683c;
    }

    @Override // v3.e
    @qd.l
    public v3.d getWritableDatabase() {
        this.f62683c.C();
        return this.f62683c;
    }

    @Override // v3.e
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f62681a.setWriteAheadLoggingEnabled(z10);
    }
}