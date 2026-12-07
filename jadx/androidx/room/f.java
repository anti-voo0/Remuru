package androidx.room;

import androidx.annotation.c1;
import androidx.room.c2;
import androidx.room.f;
import androidx.room.u1;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RoomConnectionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 A2\u00020\u0001:\u00022/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJB\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0019\u001a\u00020\r2\"\u0010\u001d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH¦@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0010¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b$\u0010\bJ'\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%H\u0004¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b*\u0010\bJ\u0013\u0010,\u001a\u00020%*\u00020+H\u0004¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020%*\u00020+H\u0004¢\u0006\u0004\b.\u0010-R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00107\u001a\u0002048$X¤\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088$X¤\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020=0<8$X¤\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006B"}, d2 = {"Landroidx/room/f;", "", "<init>", "()V", "Lu3/c;", "connection", "", "i", "(Lu3/c;)V", "g", "j", "k", "h", "", "s", "(Lu3/c;)Z", "B", "l", "m", "f", "t", "u", "v", "w", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/v2;", "Lkotlin/coroutines/Continuation;", "block", "C", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "x", "", "oldVersion", "newVersion", "y", "(Lu3/c;II)V", "z", "Landroidx/room/u1$d;", "p", "(Landroidx/room/u1$d;)I", "q", "a", "Z", "isConfigured", "b", "isInitializing", "Landroidx/room/p;", "o", "()Landroidx/room/p;", "configuration", "Landroidx/room/c2;", "r", "()Landroidx/room/c2;", "openDelegate", "", "Landroidx/room/u1$b;", "n", "()Ljava/util/List;", "callbacks", "c", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nRoomConnectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomConnectionManager.kt\nandroidx/room/BaseRoomConnectionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1#2:366\n1869#3,2:367\n1869#3,2:369\n1869#3,2:371\n1869#3,2:373\n1869#3,2:375\n*S KotlinDebug\n*F\n+ 1 RoomConnectionManager.kt\nandroidx/room/BaseRoomConnectionManager\n*L\n212#1:367,2\n256#1:369,2\n345#1:371,2\n349#1:373,2\n353#1:375,2\n*E\n"})
public abstract class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f62317c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f62318d = 3000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f62319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62320b;

    /* JADX INFO: compiled from: RoomConnectionManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/f$a;", "", "<init>", "()V", "", "BUSY_TIMEOUT_MS", "I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0084\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/room/f$b;", "Lu3/d;", "actual", "<init>", "(Landroidx/room/f;Lu3/d;)V", "", "filename", "Lu3/c;", "e", "(Ljava/lang/String;)Lu3/c;", "fileName", "a", "Lu3/d;", "", "b", "()Z", "hasConnectionPool", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    protected final class b implements u3.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final u3.d f62321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f62322b;

        /* JADX INFO: compiled from: RoomConnectionManager.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f62323a;

            a(String str) {
                this.f62323a = str;
            }

            public final Void d(Throwable error) {
                Intrinsics.p(error, "error");
                throw new IllegalStateException(android.support.v4.media.c.a(new StringBuilder("Unable to open database '"), this.f62323a, "'. Was a proper path / name used in Room's database builder?"), error);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                d((Throwable) obj);
                throw null;
            }
        }

        public b(@qd.l f fVar, u3.d actual) {
            Intrinsics.p(actual, "actual");
            this.f62322b = fVar;
            this.f62321a = actual;
        }

        private final u3.c e(final String str) {
            o3.e eVar = new o3.e(str, (this.f62322b.f62319a || this.f62322b.f62320b || Intrinsics.g(str, ":memory:")) ? false : true);
            final f fVar = this.f62322b;
            return (u3.c) eVar.b(new Function0() { // from class: androidx.room.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f.b.f(fVar, this, str);
                }
            }, new a(str));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u3.c f(f fVar, b bVar, String str) throws Exception {
            if (fVar.f62320b) {
                throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
            }
            u3.c cVarA = bVar.f62321a.a(str);
            if (fVar.f62319a) {
                fVar.g(cVarA);
                return cVarA;
            }
            try {
                fVar.f62320b = true;
                fVar.i(cVarA);
                return cVarA;
            } finally {
                fVar.f62320b = false;
            }
        }

        @Override // u3.d
        @qd.l
        public u3.c a(@qd.l String fileName) {
            Intrinsics.p(fileName, "fileName");
            return e(this.f62322b.A(fileName));
        }

        @Override // u3.d
        @JvmName(name = "hasConnectionPool")
        public boolean b() {
            return this.f62321a.b();
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62324a;

        static {
            int[] iArr = new int[u1.d.values().length];
            try {
                iArr[u1.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u1.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62324a = iArr;
        }
    }

    private final void B(u3.c cVar) {
        l(cVar);
        u3.b.a(cVar, b2.a(r().c()));
    }

    private final void f(u3.c cVar) throws Exception {
        Object objA;
        c2.a aVarJ;
        if (t(cVar)) {
            u3.f fVarF2 = cVar.F2("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strR4 = fVarF2.y2() ? fVarF2.r4(0) : null;
                androidx.activity.c1.a(fVarF2);
                if (Intrinsics.g(r().c(), strR4) || Intrinsics.g(r().d(), strR4)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + r().c() + ", found: " + strR4).toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.c(fVarF2, th);
                    throw th2;
                }
            }
        }
        u3.b.a(cVar, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            Result.Companion companion = Result.f107742b;
            aVarJ = r().j(cVar);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th3);
        }
        if (!aVarJ.f62038a) {
            throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.f62039b).toString());
        }
        r().h(cVar);
        B(cVar);
        objA = Unit.f107790a;
        if (!(objA instanceof Result.Failure)) {
            u3.b.a(cVar, "END TRANSACTION");
        }
        Throwable thE = Result.e(objA);
        if (thE == null) {
            Result.a(objA);
        } else {
            u3.b.a(cVar, "ROLLBACK TRANSACTION");
            throw thE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(u3.c cVar) throws Exception {
        h(cVar);
        k(cVar);
        r().g(cVar);
    }

    private final void h(u3.c cVar) throws Exception {
        u3.f fVarF2 = cVar.F2("PRAGMA busy_timeout");
        try {
            fVarF2.y2();
            long j10 = fVarF2.getLong(0);
            androidx.activity.c1.a(fVarF2);
            if (j10 < 3000) {
                u3.b.a(cVar, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.c(fVarF2, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(u3.c cVar) throws Exception {
        Object objA;
        h(cVar);
        j(cVar);
        k(cVar);
        u3.f fVarF2 = cVar.F2("PRAGMA user_version");
        try {
            fVarF2.y2();
            int i10 = (int) fVarF2.getLong(0);
            androidx.activity.c1.a(fVarF2);
            if (i10 != r().e()) {
                u3.b.a(cVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    Result.Companion companion = Result.f107742b;
                    if (i10 == 0) {
                        x(cVar);
                    } else {
                        y(cVar, i10, r().e());
                    }
                    u3.b.a(cVar, "PRAGMA user_version = " + r().e());
                    objA = Unit.f107790a;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.f107742b;
                    objA = ResultKt.a(th);
                }
                if (!(objA instanceof Result.Failure)) {
                    u3.b.a(cVar, "END TRANSACTION");
                }
                Throwable thE = Result.e(objA);
                if (thE != null) {
                    u3.b.a(cVar, "ROLLBACK TRANSACTION");
                    throw thE;
                }
            }
            z(cVar);
        } finally {
        }
    }

    private final void j(u3.c cVar) {
        if (o().f62483g == u1.d.WRITE_AHEAD_LOGGING) {
            u3.b.a(cVar, "PRAGMA journal_mode = WAL");
        } else {
            u3.b.a(cVar, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    private final void k(u3.c cVar) {
        if (o().f62483g == u1.d.WRITE_AHEAD_LOGGING) {
            u3.b.a(cVar, "PRAGMA synchronous = NORMAL");
        } else {
            u3.b.a(cVar, "PRAGMA synchronous = FULL");
        }
    }

    private final void l(u3.c cVar) {
        u3.b.a(cVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void m(u3.c cVar) throws Exception {
        if (!o().f62496t) {
            r().b(cVar);
            return;
        }
        u3.f fVarF2 = cVar.F2("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listJ = CollectionsKt.j();
            while (fVarF2.y2()) {
                String strR4 = fVarF2.r4(0);
                if (!StringsKt.J2(strR4, "sqlite_", false, 2, null) && !strR4.equals("android_metadata")) {
                    ((ListBuilder) listJ).add(new Pair(strR4, Boolean.valueOf(Intrinsics.g(fVarF2.r4(1), "view"))));
                }
            }
            List listB = CollectionsKt.b(listJ);
            androidx.activity.c1.a(fVarF2);
            ListIterator listIterator = ((ListBuilder) listB).listIterator(0);
            while (listIterator.hasNext()) {
                Pair pair = (Pair) listIterator.next();
                String str = (String) pair.a();
                if (((Boolean) pair.b()).booleanValue()) {
                    u3.b.a(cVar, "DROP VIEW IF EXISTS `" + str + '`');
                } else {
                    u3.b.a(cVar, "DROP TABLE IF EXISTS `" + str + '`');
                }
            }
        } finally {
        }
    }

    private final boolean s(u3.c cVar) throws Exception {
        u3.f fVarF2 = cVar.F2("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (fVarF2.y2()) {
                if (fVarF2.getLong(0) == 0) {
                    z10 = true;
                }
            }
            androidx.activity.c1.a(fVarF2);
            return z10;
        } finally {
        }
    }

    private final boolean t(u3.c cVar) throws Exception {
        u3.f fVarF2 = cVar.F2("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = false;
            if (fVarF2.y2()) {
                if (fVarF2.getLong(0) != 0) {
                    z10 = true;
                }
            }
            androidx.activity.c1.a(fVarF2);
            return z10;
        } finally {
        }
    }

    private final void u(u3.c cVar) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((u1.b) it.next()).a(cVar);
        }
    }

    private final void v(u3.c cVar) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((u1.b) it.next()).c(cVar);
        }
    }

    private final void w(u3.c cVar) {
        Iterator<T> it = n().iterator();
        while (it.hasNext()) {
            ((u1.b) it.next()).e(cVar);
        }
    }

    @qd.l
    public String A(@qd.l String fileName) {
        Intrinsics.p(fileName, "fileName");
        return fileName;
    }

    @qd.m
    public abstract <R> Object C(boolean z10, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation);

    @qd.l
    protected abstract List<u1.b> n();

    @qd.l
    protected abstract p o();

    protected final int p(@qd.l u1.d dVar) {
        Intrinsics.p(dVar, "<this>");
        int i10 = c.f62324a[dVar.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    protected final int q(@qd.l u1.d dVar) {
        Intrinsics.p(dVar, "<this>");
        int i10 = c.f62324a[dVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    @qd.l
    protected abstract c2 r();

    protected final void x(@qd.l u3.c connection) throws Exception {
        Intrinsics.p(connection, "connection");
        boolean zS = s(connection);
        r().a(connection);
        if (!zS) {
            c2.a aVarJ = r().j(connection);
            if (!aVarJ.f62038a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarJ.f62039b).toString());
            }
        }
        B(connection);
        r().f(connection);
        u(connection);
    }

    protected final void y(@qd.l u3.c connection, int i10, int i11) throws Exception {
        Intrinsics.p(connection, "connection");
        List<androidx.room.migration.b> listB = androidx.room.util.l.b(o().f62480d, i10, i11);
        if (listB == null) {
            if (!androidx.room.util.l.d(o(), i10, i11)) {
                m(connection);
                v(connection);
                r().a(connection);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        r().i(connection);
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            ((androidx.room.migration.b) it.next()).a(connection);
        }
        c2.a aVarJ = r().j(connection);
        if (aVarJ.f62038a) {
            r().h(connection);
            B(connection);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarJ.f62039b).toString());
        }
    }

    protected final void z(@qd.l u3.c connection) throws Exception {
        Intrinsics.p(connection, "connection");
        f(connection);
        r().g(connection);
        w(connection);
        this.f62319a = true;
    }
}