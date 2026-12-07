package androidx.room;

import androidx.room.c2;
import androidx.room.f;
import androidx.room.u1;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: RoomConnectionManager.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0002DEBW\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\rBc\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0007\u0012<\u0010\u000b\u001a8\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006j\u0006\u0012\u0002\b\u0003`\n¢\u0006\u0004\b\f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JB\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u001a\u001a\u00020\u00192\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0010¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011¢\u0006\u0004\b#\u0010\u0013J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R \u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010@\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Landroidx/room/p1;", "Landroidx/room/f;", "Landroidx/room/p;", "config", "Landroidx/room/c2;", "openDelegate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Landroidx/room/p;Landroidx/room/c2;Lkotlin/jvm/functions/Function2;)V", "Lv3/e;", "supportOpenHelperFactory", "(Landroidx/room/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "J", "()V", "Lv3/d;", "onOpen", "K", "(Landroidx/room/p;Lkotlin/jvm/functions/Function1;)Landroidx/room/p;", "R", "", "isReadOnly", "Landroidx/room/v2;", "block", "C", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fileName", "A", "(Ljava/lang/String;)Ljava/lang/String;", "G", "L", "()Z", "e", "Landroidx/room/p;", "o", "()Landroidx/room/p;", "configuration", "f", "Landroidx/room/c2;", "r", "()Landroidx/room/c2;", "", "Landroidx/room/u1$b;", "g", "Ljava/util/List;", "n", "()Ljava/util/List;", "callbacks", "Landroidx/room/coroutines/c;", "h", "Landroidx/room/coroutines/c;", "H", "()Landroidx/room/coroutines/c;", "connectionPool", "i", "Lv3/e;", "I", "()Lv3/e;", "supportOpenHelper", "j", "Lv3/d;", "supportDatabase", "b", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p1 extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final p f62503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final c2 f62504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<u1.b> f62505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.room.coroutines.c f62506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final v3.e f62507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private v3.d f62508j;

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/room/p1$a;", "Landroidx/room/c2;", "<init>", "()V", "Lu3/c;", "connection", "", "f", "(Lu3/c;)V", "i", "Landroidx/room/c2$a;", "j", "(Lu3/c;)Landroidx/room/c2$a;", "h", "g", "a", "b", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends c2 {
        public a() {
            super(-1, "", "");
        }

        @Override // androidx.room.c2
        public void a(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        public void b(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        public void f(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        public void g(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        public void h(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        public void i(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }

        @Override // androidx.room.c2
        @qd.l
        public c2.a j(@qd.l u3.c connection) {
            Intrinsics.p(connection, "connection");
            throw new IllegalStateException("NOP delegate should never be called");
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Landroidx/room/p1$b;", "Lv3/e$a;", "", "version", "<init>", "(Landroidx/room/p1;I)V", "Lv3/d;", "db", "", "d", "(Lv3/d;)V", "oldVersion", "newVersion", "g", "(Lv3/d;II)V", "e", "f", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends e.a {
        public b(int i10) {
            super(i10);
        }

        @Override // v3.e.a
        public void d(@qd.l v3.d db2) throws Exception {
            Intrinsics.p(db2, "db");
            p1.this.x(new androidx.sqlite.driver.d(db2));
        }

        @Override // v3.e.a
        public void e(@qd.l v3.d db2, int i10, int i11) throws Exception {
            Intrinsics.p(db2, "db");
            g(db2, i10, i11);
        }

        @Override // v3.e.a
        public void f(@qd.l v3.d db2) throws Exception {
            Intrinsics.p(db2, "db");
            p1.this.z(new androidx.sqlite.driver.d(db2));
            p1.this.f62508j = db2;
        }

        @Override // v3.e.a
        public void g(@qd.l v3.d db2, int i10, int i11) throws Exception {
            Intrinsics.p(db2, "db");
            p1.this.y(new androidx.sqlite.driver.d(db2), i10, i11);
        }
    }

    /* JADX INFO: compiled from: RoomConnectionManager.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/room/p1$c", "Landroidx/room/u1$b;", "Lv3/d;", "db", "", "f", "(Lv3/d;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends u1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<v3.d, Unit> f62510a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super v3.d, Unit> function1) {
            this.f62510a = function1;
        }

        @Override // androidx.room.u1.b
        public void f(v3.d db2) {
            Intrinsics.p(db2, "db");
            this.f62510a.invoke(db2);
        }
    }

    public p1(@qd.l p config, @qd.l c2 openDelegate, @qd.l Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> transactionWrapper) {
        androidx.room.coroutines.c cVarA;
        Intrinsics.p(config, "config");
        Intrinsics.p(openDelegate, "openDelegate");
        Intrinsics.p(transactionWrapper, "transactionWrapper");
        this.f62503e = config;
        this.f62504f = openDelegate;
        List<u1.b> list = config.f62481e;
        this.f62505g = list == null ? EmptyList.f107855a : list;
        u3.d dVar = config.f62497u;
        if (dVar != null) {
            this.f62507i = null;
            if (dVar.b()) {
                f.b bVar = new f.b(this, config.f62497u);
                String str = config.f62478b;
                cVarA = new androidx.room.coroutines.o(bVar, str != null ? str : ":memory:", transactionWrapper);
            } else if (config.f62478b == null) {
                cVarA = androidx.room.coroutines.j.c(new f.b(this, config.f62497u), ":memory:", config.d());
            } else {
                f.b bVar2 = new f.b(this, config.f62497u);
                String str2 = config.f62478b;
                int iP = p(config.f62483g);
                q(config.f62483g);
                cVarA = androidx.room.coroutines.j.a(bVar2, str2, iP, 1, config.d());
            }
            this.f62506h = cVarA;
        } else {
            if (config.f62479c == null) {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
            e.b.a aVarA = e.b.f119220f.a(config.f62477a);
            aVarA.d(config.f62478b);
            aVarA.c(new b(openDelegate.e()));
            v3.e eVarA = config.f62479c.a(aVarA.b());
            this.f62507i = eVarA;
            androidx.sqlite.driver.e eVar = new androidx.sqlite.driver.e(eVarA);
            String str3 = config.f62478b;
            this.f62506h = new androidx.room.coroutines.o(eVar, str3 != null ? str3 : ":memory:", transactionWrapper);
        }
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(p1 p1Var, v3.d db2) {
        Intrinsics.p(db2, "db");
        p1Var.f62508j = db2;
        return Unit.f107790a;
    }

    private final void J() {
        boolean z10 = this.f62503e.f62483g == u1.d.WRITE_AHEAD_LOGGING;
        v3.e eVar = this.f62507i;
        if (eVar != null) {
            eVar.setWriteAheadLoggingEnabled(z10);
        }
    }

    private final p K(p pVar, Function1<? super v3.d, Unit> function1) {
        Collection collection = pVar.f62481e;
        if (collection == null) {
            collection = EmptyList.f107855a;
        }
        return p.b(pVar, null, null, null, null, CollectionsKt.J4(collection, new c(function1)), false, null, null, null, null, false, false, null, null, null, null, null, null, null, false, null, null, 4194287, null);
    }

    @Override // androidx.room.f
    @qd.l
    public String A(@qd.l String fileName) {
        Intrinsics.p(fileName, "fileName");
        if (fileName.equals(":memory:")) {
            return fileName;
        }
        String absolutePath = this.f62503e.f62477a.getDatabasePath(fileName).getAbsolutePath();
        Intrinsics.m(absolutePath);
        return absolutePath;
    }

    @Override // androidx.room.f
    @qd.m
    public <R> Object C(boolean z10, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return this.f62506h.Q2(z10, function2, continuation);
    }

    public final void G() {
        this.f62506h.close();
        v3.e eVar = this.f62507i;
        if (eVar != null) {
            eVar.close();
        }
    }

    @qd.l
    public final androidx.room.coroutines.c H() {
        return this.f62506h;
    }

    @qd.m
    public final v3.e I() {
        return this.f62507i;
    }

    public final boolean L() {
        v3.d dVar = this.f62508j;
        if (dVar != null) {
            return dVar.isOpen();
        }
        return false;
    }

    @Override // androidx.room.f
    @qd.l
    protected List<u1.b> n() {
        return this.f62505g;
    }

    @Override // androidx.room.f
    @qd.l
    protected p o() {
        return this.f62503e;
    }

    @Override // androidx.room.f
    @qd.l
    protected c2 r() {
        return this.f62504f;
    }

    public p1(@qd.l p config, @qd.l Function1<? super p, ? extends v3.e> supportOpenHelperFactory, @qd.l Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> transactionWrapper) {
        Intrinsics.p(config, "config");
        Intrinsics.p(supportOpenHelperFactory, "supportOpenHelperFactory");
        Intrinsics.p(transactionWrapper, "transactionWrapper");
        this.f62503e = config;
        this.f62504f = new a();
        List<u1.b> list = config.f62481e;
        this.f62505g = list == null ? EmptyList.f107855a : list;
        v3.e eVarInvoke = supportOpenHelperFactory.invoke(K(config, new Function1() { // from class: androidx.room.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p1.E(this.f62473a, (v3.d) obj);
            }
        }));
        this.f62507i = eVarInvoke;
        androidx.sqlite.driver.e eVar = new androidx.sqlite.driver.e(eVarInvoke);
        String str = config.f62478b;
        this.f62506h = new androidx.room.coroutines.o(eVar, str == null ? ":memory:" : str, transactionWrapper);
        J();
    }
}