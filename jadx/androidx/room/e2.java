package androidx.room;

import android.database.Cursor;
import androidx.annotation.c1;
import androidx.room.u1;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import v3.e;

/* JADX INFO: compiled from: RoomOpenHelper.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0003\u0013#$B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0010J'\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0010R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\"¨\u0006%"}, d2 = {"Landroidx/room/e2;", "Lv3/e$a;", "Landroidx/room/p;", "configuration", "Landroidx/room/e2$b;", "delegate", "", "identityHash", "legacyHash", "<init>", "(Landroidx/room/p;Landroidx/room/e2$b;Ljava/lang/String;Ljava/lang/String;)V", "(Landroidx/room/p;Landroidx/room/e2$b;Ljava/lang/String;)V", "Lv3/d;", "db", "", "h", "(Lv3/d;)V", "j", "i", "b", "d", "", "oldVersion", "newVersion", "g", "(Lv3/d;II)V", "e", "f", "Landroidx/room/p;", "", "Landroidx/room/u1$b;", "Ljava/util/List;", "callbacks", "Landroidx/room/e2$b;", "Ljava/lang/String;", "c", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Replaced by RoomConnectionManager and no longer used in generated code.")
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nRoomOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n*L\n1#1,278:1\n1869#2,2:279\n1869#2,2:281\n1869#2,2:283\n1869#2,2:285\n146#3:287\n*S KotlinDebug\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper\n*L\n81#1:279,2\n90#1:281,2\n112#1:283,2\n135#1:285,2\n143#1:287\n*E\n"})
public class e2 extends e.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f62308i = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private p f62309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final List<u1.b> f62310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b f62311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f62312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final String f62313h;

    /* JADX INFO: compiled from: RoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/room/e2$a;", "", "<init>", "()V", "Lv3/d;", "db", "", "c", "(Lv3/d;)Z", "b", "", "a", "(Lv3/d;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomOpenHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper$Companion\n+ 2 CursorUtil.android.kt\nandroidx/room/util/CursorUtil\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n146#2:279\n146#2:280\n146#2:281\n1869#3,2:282\n*S KotlinDebug\n*F\n+ 1 RoomOpenHelper.android.kt\nandroidx/room/RoomOpenHelper$Companion\n*L\n242#1:279\n249#1:280\n256#1:281\n268#1:282,2\n*E\n"})
    public static final class a {
        private a() {
        }

        public final void a(@qd.l v3.d db2) throws IOException {
            Intrinsics.p(db2, "db");
            Cursor cursorN4 = db2.n4("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listJ = CollectionsKt.j();
                while (cursorN4.moveToNext()) {
                    String string = cursorN4.getString(0);
                    Intrinsics.m(string);
                    if (!StringsKt.J2(string, "sqlite_", false, 2, null) && !string.equals("android_metadata")) {
                        ((ListBuilder) listJ).add(new Pair(string, Boolean.valueOf(Intrinsics.g(cursorN4.getString(1), "view"))));
                    }
                }
                List listB = CollectionsKt.b(listJ);
                cursorN4.close();
                ListIterator listIterator = ((ListBuilder) listB).listIterator(0);
                while (listIterator.hasNext()) {
                    Pair pair = (Pair) listIterator.next();
                    String str = (String) pair.a();
                    if (((Boolean) pair.b()).booleanValue()) {
                        db2.J2("DROP VIEW IF EXISTS " + str);
                    } else {
                        db2.J2("DROP TABLE IF EXISTS " + str);
                    }
                }
            } finally {
            }
        }

        public final boolean b(@qd.l v3.d db2) throws IOException {
            Intrinsics.p(db2, "db");
            Cursor cursorN4 = db2.n4("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z10 = false;
                if (cursorN4.moveToFirst()) {
                    if (cursorN4.getInt(0) == 0) {
                        z10 = true;
                    }
                }
                cursorN4.close();
                return z10;
            } finally {
            }
        }

        public final boolean c(@qd.l v3.d db2) throws IOException {
            Intrinsics.p(db2, "db");
            Cursor cursorN4 = db2.n4("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z10 = false;
                if (cursorN4.moveToFirst()) {
                    if (cursorN4.getInt(0) != 0) {
                        z10 = true;
                    }
                }
                cursorN4.close();
                return z10;
            } finally {
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/room/e2$b;", "", "", "version", "<init>", "(I)V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "a", "d", "c", "h", "Landroidx/room/e2$c;", "g", "(Lv3/d;)Landroidx/room/e2$c;", "f", "e", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Replaced by OpenDelegate  and no longer used in generated code.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f62314a;

        public b(int i10) {
            this.f62314a = i10;
        }

        public abstract void a(@qd.l v3.d dVar);

        public abstract void b(@qd.l v3.d dVar);

        public abstract void c(@qd.l v3.d dVar);

        public abstract void d(@qd.l v3.d dVar);

        public void e(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }

        public void f(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
        }

        @qd.l
        public c g(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
            h(db2);
            throw null;
        }

        @Deprecated(message = "Use [onValidateSchema(SupportSQLiteDatabase)]")
        protected void h(@qd.l v3.d db2) {
            Intrinsics.p(db2, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* JADX INFO: compiled from: RoomOpenHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/e2$c;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "a", "Z", "b", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "Replaced by OpenDelegate.ValidationResult and no longer used in generated code.")
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final boolean f62315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        @JvmField
        public final String f62316b;

        public c(boolean z10, @qd.m String str) {
            this.f62315a = z10;
            this.f62316b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(@qd.l p configuration, @qd.l b delegate, @qd.l String identityHash, @qd.l String legacyHash) {
        super(delegate.f62314a);
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(identityHash, "identityHash");
        Intrinsics.p(legacyHash, "legacyHash");
        this.f62310e = configuration.f62481e;
        this.f62309d = configuration;
        this.f62311f = delegate;
        this.f62312g = identityHash;
        this.f62313h = legacyHash;
    }

    private final void h(v3.d dVar) throws IOException {
        if (!f62308i.c(dVar)) {
            c cVarG = this.f62311f.g(dVar);
            if (cVarG.f62315a) {
                this.f62311f.e(dVar);
                j(dVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f62316b);
            }
        }
        Cursor cursorS3 = dVar.S3(new v3.b("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorS3.moveToFirst() ? cursorS3.getString(0) : null;
            cursorS3.close();
            if (!Intrinsics.g(this.f62312g, string) && !Intrinsics.g(this.f62313h, string)) {
                throw new IllegalStateException(androidx.fragment.app.v0.a(new StringBuilder("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "), this.f62312g, ", found: ", string));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(cursorS3, th);
                throw th2;
            }
        }
    }

    private final void i(v3.d dVar) {
        dVar.J2("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(v3.d dVar) {
        i(dVar);
        dVar.J2(b2.a(this.f62312g));
    }

    @Override // v3.e.a
    public void b(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
    }

    @Override // v3.e.a
    public void d(@qd.l v3.d db2) throws IOException {
        Intrinsics.p(db2, "db");
        boolean zB = f62308i.b(db2);
        this.f62311f.a(db2);
        if (!zB) {
            c cVarG = this.f62311f.g(db2);
            if (!cVarG.f62315a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f62316b);
            }
        }
        j(db2);
        this.f62311f.c(db2);
        List<u1.b> list = this.f62310e;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((u1.b) it.next()).b(db2);
            }
        }
    }

    @Override // v3.e.a
    public void e(@qd.l v3.d db2, int i10, int i11) throws IOException {
        Intrinsics.p(db2, "db");
        g(db2, i10, i11);
    }

    @Override // v3.e.a
    public void f(@qd.l v3.d db2) throws IOException {
        Intrinsics.p(db2, "db");
        h(db2);
        this.f62311f.d(db2);
        List<u1.b> list = this.f62310e;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((u1.b) it.next()).f(db2);
            }
        }
        this.f62309d = null;
    }

    @Override // v3.e.a
    public void g(@qd.l v3.d db2, int i10, int i11) throws IOException {
        List<androidx.room.migration.b> listE;
        Intrinsics.p(db2, "db");
        p pVar = this.f62309d;
        if (pVar != null && (listE = pVar.f62480d.e(i10, i11)) != null) {
            this.f62311f.f(db2);
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                ((androidx.room.migration.b) it.next()).a(new androidx.sqlite.driver.d(db2));
            }
            c cVarG = this.f62311f.g(db2);
            if (cVarG.f62315a) {
                this.f62311f.e(db2);
                j(db2);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + cVarG.f62316b);
            }
        }
        p pVar2 = this.f62309d;
        if (pVar2 == null || pVar2.f(i10, i11)) {
            throw new IllegalStateException(androidx.compose.runtime.collection.e.a("A migration from ", i10, " to ", i11, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        if (pVar2.f62496t) {
            f62308i.a(db2);
        } else {
            this.f62311f.b(db2);
        }
        List<u1.b> list = this.f62310e;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((u1.b) it2.next()).d(db2);
            }
        }
        this.f62311f.a(db2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e2(@qd.l p configuration, @qd.l b delegate, @qd.l String legacyHash) {
        this(configuration, delegate, "", legacyHash);
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(legacyHash, "legacyHash");
    }
}