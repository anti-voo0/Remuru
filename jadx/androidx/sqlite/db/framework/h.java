package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.navigation.o0;
import androidx.sqlite.db.framework.h;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v3.c;
import v3.e;

/* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 02\u00020\u0001:\u0003\u0017\u0013\u0015B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u001b\u0010&\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0015\u0010#*\u0004\b$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,¨\u00061"}, d2 = {"Landroidx/sqlite/db/framework/h;", "Lv3/e;", "Landroid/content/Context;", "context", "", "name", "Lv3/e$a;", "callback", "", "useNoBackupDirectory", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZ)V", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Lv3/e$a;", "d", "Z", "e", "Lkotlin/Lazy;", "Landroidx/sqlite/db/framework/h$c;", "f", "Lkotlin/Lazy;", "lazyDelegate", "g", "writeAheadLoggingEnabled", "()Landroidx/sqlite/db/framework/h$c;", "getDelegate$delegate", "(Landroidx/sqlite/db/framework/h;)Ljava/lang/Object;", "delegate", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lv3/d;", "getWritableDatabase", "()Lv3/d;", "writableDatabase", "getReadableDatabase", "readableDatabase", "h", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements v3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f63219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f63220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e.a f63221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f63222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f63223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Lazy<c> f63224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63225g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final String f63218i = "SupportSQLite";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f63217h = new a();

    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/sqlite/db/framework/h$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/sqlite/db/framework/h$b;", "", "Landroidx/sqlite/db/framework/f;", "db", "<init>", "(Landroidx/sqlite/db/framework/f;)V", "a", "Landroidx/sqlite/db/framework/f;", "()Landroidx/sqlite/db/framework/f;", "b", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private f f63226a;

        public b(@qd.m f fVar) {
            this.f63226a = fVar;
        }

        @qd.m
        public final f a() {
            return this.f63226a;
        }

        public final void b(@qd.m f fVar) {
            this.f63226a = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0003(,0B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010\u001cJ'\u0010$\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u000f\u0010&\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b0\u00105R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u00104R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00108R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00104¨\u0006;"}, d2 = {"Landroidx/sqlite/db/framework/h$c;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "", "name", "Landroidx/sqlite/db/framework/h$b;", "dbRef", "Lv3/e$a;", "callback", "", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/framework/h$b;Lv3/e$a;Z)V", "writable", "Landroid/database/sqlite/SQLiteDatabase;", "k", "(Z)Landroid/database/sqlite/SQLiteDatabase;", "i", "Lv3/d;", "g", "(Z)Lv3/d;", "sqLiteDatabase", "Landroidx/sqlite/db/framework/f;", "h", "(Landroid/database/sqlite/SQLiteDatabase;)Landroidx/sqlite/db/framework/f;", "", "onCreate", "(Landroid/database/sqlite/SQLiteDatabase;)V", "", "oldVersion", "newVersion", "onUpgrade", "(Landroid/database/sqlite/SQLiteDatabase;II)V", "db", "onConfigure", "onDowngrade", "onOpen", "close", "()V", "a", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "b", "Landroidx/sqlite/db/framework/h$b;", "f", "()Landroidx/sqlite/db/framework/h$b;", "c", "Lv3/e$a;", "d", "()Lv3/e$a;", "Z", "()Z", "migrated", "Landroidx/sqlite/util/a;", "Landroidx/sqlite/util/a;", "lock", "opened", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class c extends SQLiteOpenHelper implements AutoCloseable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        public static final C0608c f63227h = new C0608c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Context f63228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final b f63229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e.a f63230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f63231d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f63232e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final androidx.sqlite.util.a f63233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f63234g;

        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/sqlite/db/framework/h$c$a;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroidx/sqlite/db/framework/h$c$b;", "callbackName", "", "cause", "<init>", "(Landroidx/sqlite/db/framework/h$c$b;Ljava/lang/Throwable;)V", "a", "Landroidx/sqlite/db/framework/h$c$b;", "()Landroidx/sqlite/db/framework/h$c$b;", "b", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final b f63235a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final Throwable f63236b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@qd.l b callbackName, @qd.l Throwable cause) {
                super(cause);
                Intrinsics.p(callbackName, "callbackName");
                Intrinsics.p(cause, "cause");
                this.f63235a = callbackName;
                this.f63236b = cause;
            }

            @qd.l
            public final b a() {
                return this.f63235a;
            }

            @Override // java.lang.Throwable
            @qd.l
            public Throwable getCause() {
                return this.f63236b;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Landroidx/sqlite/db/framework/h$c$b;", "", "<init>", "(Ljava/lang/String;I)V", "ON_CONFIGURE", "ON_CREATE", "ON_UPGRADE", "ON_DOWNGRADE", "ON_OPEN", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ b[] $VALUES;
            public static final b ON_CONFIGURE = new b("ON_CONFIGURE", 0);
            public static final b ON_CREATE = new b("ON_CREATE", 1);
            public static final b ON_UPGRADE = new b("ON_UPGRADE", 2);
            public static final b ON_DOWNGRADE = new b("ON_DOWNGRADE", 3);
            public static final b ON_OPEN = new b("ON_OPEN", 4);

            static {
                b[] bVarArrA = a();
                $VALUES = bVarArrA;
                $ENTRIES = EnumEntriesKt.c(bVarArrA);
            }

            private b(String str, int i10) {
            }

            private static final /* synthetic */ b[] a() {
                return new b[]{ON_CONFIGURE, ON_CREATE, ON_UPGRADE, ON_DOWNGRADE, ON_OPEN};
            }

            @qd.l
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

        /* JADX INFO: renamed from: androidx.sqlite.db.framework.h$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/sqlite/db/framework/h$c$c;", "", "<init>", "()V", "Landroidx/sqlite/db/framework/h$b;", "refHolder", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "Landroidx/sqlite/db/framework/f;", "a", "(Landroidx/sqlite/db/framework/h$b;Landroid/database/sqlite/SQLiteDatabase;)Landroidx/sqlite/db/framework/f;", "sqlite-framework"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nFrameworkSQLiteOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameworkSQLiteOpenHelper.android.kt\nandroidx/sqlite/db/framework/FrameworkSQLiteOpenHelper$OpenHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,337:1\n1#2:338\n*E\n"})
        public static final class C0608c {
            private C0608c() {
            }

            @qd.l
            public final f a(@qd.l b refHolder, @qd.l SQLiteDatabase sqLiteDatabase) {
                Intrinsics.p(refHolder, "refHolder");
                Intrinsics.p(sqLiteDatabase, "sqLiteDatabase");
                f fVarA = refHolder.a();
                if (fVarA != null && fVarA.o(sqLiteDatabase)) {
                    return fVarA;
                }
                f fVar = new f(sqLiteDatabase);
                refHolder.b(fVar);
                return fVar;
            }

            public C0608c(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: compiled from: FrameworkSQLiteOpenHelper.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f63237a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f63237a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l Context context, @qd.m String str, @qd.l final b dbRef, @qd.l final e.a callback, boolean z10) {
            super(context, str, null, callback.f119219a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.i
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    h.c.b(callback, dbRef, sQLiteDatabase);
                }
            });
            Intrinsics.p(context, "context");
            Intrinsics.p(dbRef, "dbRef");
            Intrinsics.p(callback, "callback");
            this.f63228a = context;
            this.f63229b = dbRef;
            this.f63230c = callback;
            this.f63231d = z10;
            this.f63233f = new androidx.sqlite.util.a(str == null ? o0.a("toString(...)") : str, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(e.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            C0608c c0608c = f63227h;
            Intrinsics.m(sQLiteDatabase);
            aVar.c(c0608c.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase i(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Intrinsics.m(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = getReadableDatabase();
            Intrinsics.m(readableDatabase);
            return readableDatabase;
        }

        private final SQLiteDatabase k(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f63234g;
            if (databaseName != null && !z11 && (parentFile = this.f63228a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    parentFile.toString();
                }
            }
            try {
                return i(z10);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return i(z10);
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        Throwable cause = aVar.getCause();
                        int i10 = d.f63237a[aVar.a().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw cause;
                        }
                        if (i10 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f63231d) {
                        throw th;
                    }
                    this.f63228a.deleteDatabase(databaseName);
                    try {
                        return i(z10);
                    } catch (a e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        public final boolean c() {
            return this.f63231d;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                androidx.sqlite.util.a.c(this.f63233f, false, 1, null);
                super.close();
                this.f63229b.b(null);
                this.f63234g = false;
            } finally {
                this.f63233f.d();
            }
        }

        @qd.l
        public final e.a d() {
            return this.f63230c;
        }

        @qd.l
        public final Context e() {
            return this.f63228a;
        }

        @qd.l
        public final b f() {
            return this.f63229b;
        }

        @qd.l
        public final v3.d g(boolean z10) {
            v3.d dVarH;
            try {
                this.f63233f.b((this.f63234g || getDatabaseName() == null) ? false : true);
                this.f63232e = false;
                SQLiteDatabase sQLiteDatabaseK = k(z10);
                if (this.f63232e) {
                    close();
                    dVarH = g(z10);
                } else {
                    dVarH = h(sQLiteDatabaseK);
                }
                this.f63233f.d();
                return dVarH;
            } catch (Throwable th) {
                this.f63233f.d();
                throw th;
            }
        }

        @qd.l
        public final f h(@qd.l SQLiteDatabase sqLiteDatabase) {
            Intrinsics.p(sqLiteDatabase, "sqLiteDatabase");
            return f63227h.a(this.f63229b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(@qd.l SQLiteDatabase db2) {
            Intrinsics.p(db2, "db");
            if (!this.f63232e && this.f63230c.f119219a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                this.f63230c.b(h(db2));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(@qd.l SQLiteDatabase sqLiteDatabase) {
            Intrinsics.p(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f63230c.d(h(sqLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(@qd.l SQLiteDatabase db2, int i10, int i11) {
            Intrinsics.p(db2, "db");
            this.f63232e = true;
            try {
                this.f63230c.e(h(db2), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(@qd.l SQLiteDatabase db2) {
            Intrinsics.p(db2, "db");
            if (!this.f63232e) {
                try {
                    this.f63230c.f(h(db2));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.f63234g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(@qd.l SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            Intrinsics.p(sqLiteDatabase, "sqLiteDatabase");
            this.f63232e = true;
            try {
                this.f63230c.g(h(sqLiteDatabase), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public h(@qd.l Context context, @qd.m String str, @qd.l e.a callback) {
        this(context, str, callback, false, false, 24, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(callback, "callback");
    }

    private final c b() {
        return this.f63224f.getValue();
    }

    private static Object c(h hVar) {
        return hVar.f63224f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c d(h hVar) {
        c cVar;
        if (hVar.f63220b == null || !hVar.f63222d) {
            cVar = new c(hVar.f63219a, hVar.f63220b, new b(null), hVar.f63221c, hVar.f63223e);
        } else {
            cVar = new c(hVar.f63219a, new File(c.C1325c.a(hVar.f63219a), hVar.f63220b).getAbsolutePath(), new b(null), hVar.f63221c, hVar.f63223e);
        }
        cVar.setWriteAheadLoggingEnabled(hVar.f63225g);
        return cVar;
    }

    @Override // v3.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f63224f.b0()) {
            b().close();
        }
    }

    @Override // v3.e
    @qd.m
    public String getDatabaseName() {
        return this.f63220b;
    }

    @Override // v3.e
    @qd.l
    public v3.d getReadableDatabase() {
        return b().g(false);
    }

    @Override // v3.e
    @qd.l
    public v3.d getWritableDatabase() {
        return b().g(true);
    }

    @Override // v3.e
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f63224f.b0()) {
            b().setWriteAheadLoggingEnabled(z10);
        }
        this.f63225g = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public h(@qd.l Context context, @qd.m String str, @qd.l e.a callback, boolean z10) {
        this(context, str, callback, z10, false, 16, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(callback, "callback");
    }

    @JvmOverloads
    public h(@qd.l Context context, @qd.m String str, @qd.l e.a callback, boolean z10, boolean z11) {
        Intrinsics.p(context, "context");
        Intrinsics.p(callback, "callback");
        this.f63219a = context;
        this.f63220b = str;
        this.f63221c = callback;
        this.f63222d = z10;
        this.f63223e = z11;
        this.f63224f = LazyKt.c(new Function0() { // from class: androidx.sqlite.db.framework.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.d(this.f63216a);
            }
        });
    }

    public /* synthetic */ h(Context context, String str, e.a aVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, aVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
    }
}