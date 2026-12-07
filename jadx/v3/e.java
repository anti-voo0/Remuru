package v3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import androidx.compose.foundation.text.input.j;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lv3/e;", "Ljava/io/Closeable;", "", "enabled", "", "setWriteAheadLoggingEnabled", "(Z)V", "close", "()V", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Lv3/d;", "getWritableDatabase", "()Lv3/d;", "writableDatabase", "getReadableDatabase", "readableDatabase", "a", "b", "c", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e extends Closeable, AutoCloseable {

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, d2 = {"Lv3/e$a;", "", "", "version", "<init>", "(I)V", "", "fileName", "", "a", "(Ljava/lang/String;)V", "Lv3/d;", "db", "b", "(Lv3/d;)V", "d", "oldVersion", "newVersion", "g", "(Lv3/d;II)V", "e", "f", "c", "I", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSupportSQLiteOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportSQLiteOpenHelper.android.kt\nandroidx/sqlite/db/SupportSQLiteOpenHelper$Callback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,366:1\n1#2:367\n1869#3,2:368\n108#4:370\n80#4,22:371\n*S KotlinDebug\n*F\n+ 1 SupportSQLiteOpenHelper.android.kt\nandroidx/sqlite/db/SupportSQLiteOpenHelper$Callback\n*L\n220#1:368,2\n228#1:370\n228#1:371,22\n*E\n"})
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f119219a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private static final String f119218c = "SupportSQLite";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        public static final C1326a f119217b = new C1326a();

        /* JADX INFO: renamed from: v3.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv3/e$a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C1326a {
            private C1326a() {
            }

            public C1326a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(int i10) {
            this.f119219a = i10;
        }

        private final void a(String str) {
            if (StringsKt.c2(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.t(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception unused) {
            }
        }

        public void b(@l d db2) {
            Intrinsics.p(db2, "db");
        }

        public void c(@l d db2) {
            Intrinsics.p(db2, "db");
            db2.toString();
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            List listZ0 = null;
            try {
                try {
                    listZ0 = db2.z0();
                } finally {
                    if (listZ0 != null) {
                        Iterator it = listZ0.iterator();
                        while (it.hasNext()) {
                            Object second = ((Pair) it.next()).second;
                            Intrinsics.o(second, "second");
                            a((String) second);
                        }
                    } else {
                        String path2 = db2.getPath();
                        if (path2 != null) {
                            a(path2);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                db2.close();
            } catch (IOException unused2) {
            }
            if (listZ0 != null) {
                return;
            }
        }

        public abstract void d(@l d dVar);

        public void e(@l d db2, int i10, int i11) {
            Intrinsics.p(db2, "db");
            throw new SQLiteException(j.a("Can't downgrade database from version ", i10, " to ", i11));
        }

        public void f(@l d db2) {
            Intrinsics.p(db2, "db");
        }

        public abstract void g(@l d dVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lv3/e$c;", "", "Lv3/e$b;", "configuration", "Lv3/e;", "a", "(Lv3/e$b;)Lv3/e;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        @l
        e a(@l b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @m
    String getDatabaseName();

    @l
    d getReadableDatabase();

    @l
    d getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z10);

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 \u00162\u00020\u0001:\u0002\r\u000fB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0017"}, d2 = {"Lv3/e$b;", "", "Landroid/content/Context;", "context", "", "name", "Lv3/e$a;", "callback", "", "useNoBackupDirectory", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lv3/e$a;ZZ)V", "a", "Landroid/content/Context;", "b", "Ljava/lang/String;", "c", "Lv3/e$a;", "d", "Z", "e", "f", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @l
        public static final C1327b f119220f = new C1327b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        @JvmField
        public final Context f119221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        @JvmField
        public final String f119222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        @JvmField
        public final a f119223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @JvmField
        public final boolean f119224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @JvmField
        public final boolean f119225e;

        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\u0015\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lv3/e$b$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lv3/e$b;", "b", "()Lv3/e$b;", "", "name", "d", "(Ljava/lang/String;)Lv3/e$b$a;", "Lv3/e$a;", "callback", "c", "(Lv3/e$a;)Lv3/e$b$a;", "", "useNoBackupDirectory", "e", "(Z)Lv3/e$b$a;", "allowDataLossOnRecovery", "a", "Landroid/content/Context;", "Ljava/lang/String;", "Lv3/e$a;", "Z", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSupportSQLiteOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportSQLiteOpenHelper.android.kt\nandroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @l
            private final Context f119226a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @m
            private String f119227b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @m
            private a f119228c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f119229d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f119230e;

            public a(@l Context context) {
                Intrinsics.p(context, "context");
                this.f119226a = context;
            }

            @l
            public a a(boolean z10) {
                this.f119230e = z10;
                return this;
            }

            @l
            public b b() {
                String str;
                a aVar = this.f119228c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f119229d && ((str = this.f119227b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f119226a, this.f119227b, aVar, this.f119229d, this.f119230e);
            }

            @l
            public a c(@l a callback) {
                Intrinsics.p(callback, "callback");
                this.f119228c = callback;
                return this;
            }

            @l
            public a d(@m String str) {
                this.f119227b = str;
                return this;
            }

            @l
            public a e(boolean z10) {
                this.f119229d = z10;
                return this;
            }
        }

        /* JADX INFO: renamed from: v3.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.android.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lv3/e$b$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lv3/e$b$a;", "a", "(Landroid/content/Context;)Lv3/e$b$a;", "sqlite"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C1327b {
            private C1327b() {
            }

            @JvmStatic
            @l
            public final a a(@l Context context) {
                Intrinsics.p(context, "context");
                return new a(context);
            }

            public C1327b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public b(@l Context context, @m String str, @l a callback, boolean z10, boolean z11) {
            Intrinsics.p(context, "context");
            Intrinsics.p(callback, "callback");
            this.f119221a = context;
            this.f119222b = str;
            this.f119223c = callback;
            this.f119224d = z10;
            this.f119225e = z11;
        }

        @JvmStatic
        @l
        public static final a a(@l Context context) {
            return f119220f.a(context);
        }

        public /* synthetic */ b(Context context, String str, a aVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, str, aVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
        }
    }
}