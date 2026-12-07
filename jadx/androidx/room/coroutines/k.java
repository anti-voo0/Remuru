package androidx.room.coroutines;

import androidx.annotation.g0;
import androidx.collection.k1;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002'*B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u000e2\n\u0010\u0019\u001a\u00060\u0017j\u0002`\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0096\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096A¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0001¢\u0006\u0004\b'\u0010$J\u001a\u0010(\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0001¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00101R\u001a\u00106\u001a\b\u0018\u000103R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u00020\u001e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010 R\"\u0010:\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u0002088\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b4\u00109¨\u0006;"}, d2 = {"Landroidx/room/coroutines/k;", "Lu3/c;", "Lkotlinx/coroutines/sync/a;", "delegate", "lock", "", "preparedStatementCacheSize", "<init>", "(Lu3/c;Lkotlinx/coroutines/sync/a;I)V", "", "sql", "Lu3/f;", "F2", "(Ljava/lang/String;)Lu3/f;", "", "close", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "g", "(Lkotlin/coroutines/CoroutineContext;)Landroidx/room/coroutines/k;", "k", "()Landroidx/room/coroutines/k;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "f", "(Ljava/lang/StringBuilder;)V", "toString", "()Ljava/lang/String;", "", "h0", "()Z", "", "owner", "d", "(Ljava/lang/Object;)Z", "h", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "i", "(Ljava/lang/Object;)V", "a", "Lu3/c;", "Lkotlinx/coroutines/sync/a;", "c", "Lkotlin/coroutines/CoroutineContext;", "acquireCoroutineContext", "", "Ljava/lang/Throwable;", "acquireThrowable", "Landroidx/room/coroutines/k$b;", "e", "Landroidx/room/coroutines/k$b;", "preparedStatementCache", "isLocked", "Lkotlinx/coroutines/selects/i;", "()Lkotlinx/coroutines/selects/i;", "onLock", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,624:1\n1#2:625\n1869#3,2:626\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionWithLock\n*L\n360#1:626,2\n*E\n"})
final class k implements u3.c, kotlinx.coroutines.sync.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u3.c f62077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f62078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private CoroutineContext f62079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Throwable f62080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final b f62081e;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\f\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0014H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0017\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001d\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u000e2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u00112\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\u00142\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010)\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010+\u001a\u00020\u00192\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u001c2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\u00192\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b/\u0010,J\u0010\u00100\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020\u001c2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b2\u0010.J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c03H\u0096\u0001¢\u0006\u0004\b4\u00105J\u001a\u00106\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b6\u0010*J\u0010\u00107\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b9\u0010\u0007J\u0010\u0010:\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b:\u0010\u0007R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=¨\u0006>"}, d2 = {"Landroidx/room/coroutines/k$a;", "Lu3/f;", "delegate", "<init>", "(Lu3/f;)V", "", "close", "()V", "", "index", "", "value", "J", "(I[B)V", "", "S", "(ID)V", "", "F3", "(IF)V", "", "G", "(IJ)V", "c3", "(II)V", "", "p4", "(IZ)V", "", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getFloat", "(I)F", "getLong", "(I)J", "getInt", "(I)I", "getBoolean", "(I)Z", "r4", "(I)Ljava/lang/String;", "isNull", "getColumnCount", "()I", "getColumnName", "", "getColumnNames", "()Ljava/util/List;", "A2", "y2", "()Z", "reset", "j0", "a", "Lu3/f;", "()Lu3/f;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements u3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final u3.f f62082a;

        public a(@qd.l u3.f delegate) {
            Intrinsics.p(delegate, "delegate");
            this.f62082a = delegate;
        }

        @Override // u3.f
        public int A2(@g0(from = 0) int i10) {
            return this.f62082a.A2(i10);
        }

        @Override // u3.f
        public void F3(@g0(from = 1) int i10, float f10) {
            this.f62082a.F3(i10, f10);
        }

        @Override // u3.f
        public void G(@g0(from = 1) int i10, long j10) {
            this.f62082a.G(i10, j10);
        }

        @Override // u3.f
        public void J(@g0(from = 1) int i10, @qd.l byte[] value) {
            Intrinsics.p(value, "value");
            this.f62082a.J(i10, value);
        }

        @Override // u3.f
        public void M(@g0(from = 1) int i10) {
            this.f62082a.M(i10);
        }

        @Override // u3.f
        public void S(@g0(from = 1) int i10, double d10) {
            this.f62082a.S(i10, d10);
        }

        @Override // u3.f
        public void X2(@g0(from = 1) int i10, @qd.l String value) {
            Intrinsics.p(value, "value");
            this.f62082a.X2(i10, value);
        }

        @qd.l
        public final u3.f a() {
            return this.f62082a;
        }

        @Override // u3.f
        public void c3(@g0(from = 1) int i10, int i11) {
            this.f62082a.c3(i10, i11);
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() {
            this.f62082a.reset();
            this.f62082a.j0();
        }

        @Override // u3.f
        @qd.l
        public byte[] getBlob(@g0(from = 0) int i10) {
            return this.f62082a.getBlob(i10);
        }

        @Override // u3.f
        public boolean getBoolean(@g0(from = 0) int i10) {
            return this.f62082a.getBoolean(i10);
        }

        @Override // u3.f
        public int getColumnCount() {
            return this.f62082a.getColumnCount();
        }

        @Override // u3.f
        @qd.l
        public String getColumnName(@g0(from = 0) int i10) {
            return this.f62082a.getColumnName(i10);
        }

        @Override // u3.f
        @qd.l
        public List<String> getColumnNames() {
            return this.f62082a.getColumnNames();
        }

        @Override // u3.f
        public double getDouble(@g0(from = 0) int i10) {
            return this.f62082a.getDouble(i10);
        }

        @Override // u3.f
        public float getFloat(@g0(from = 0) int i10) {
            return this.f62082a.getFloat(i10);
        }

        @Override // u3.f
        public int getInt(@g0(from = 0) int i10) {
            return this.f62082a.getInt(i10);
        }

        @Override // u3.f
        public long getLong(@g0(from = 0) int i10) {
            return this.f62082a.getLong(i10);
        }

        @Override // u3.f
        public boolean isNull(@g0(from = 0) int i10) {
            return this.f62082a.isNull(i10);
        }

        @Override // u3.f
        public void j0() {
            this.f62082a.j0();
        }

        @Override // u3.f
        public void p4(@g0(from = 1) int i10, boolean z10) {
            this.f62082a.p4(i10, z10);
        }

        @Override // u3.f
        @qd.l
        public String r4(@g0(from = 0) int i10) {
            return this.f62082a.r4(i10);
        }

        @Override // u3.f
        public void reset() {
            this.f62082a.reset();
        }

        @Override // u3.f
        public boolean y2() {
            return this.f62082a.y2();
        }
    }

    public k(@qd.l u3.c delegate, @qd.l kotlinx.coroutines.sync.a lock, int i10) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(lock, "lock");
        this.f62077a = delegate;
        this.f62078b = lock;
        this.f62081e = i10 > 0 ? new b(i10) : null;
    }

    @Override // u3.c
    @qd.l
    public u3.f F2(@qd.l String sql) {
        Intrinsics.p(sql, "sql");
        b bVar = this.f62081e;
        if (bVar == null) {
            return this.f62077a.F2(sql);
        }
        Object obj = bVar.get(sql);
        Intrinsics.m(obj);
        return new a((u3.f) obj);
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean b(@qd.m Object obj) {
        return this.f62078b.b(obj);
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean c() {
        return this.f62078b.c();
    }

    @Override // u3.c, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f62081e;
        if (bVar != null) {
            bVar.evictAll();
        }
        this.f62077a.close();
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean d(@qd.l Object owner) {
        Intrinsics.p(owner, "owner");
        return this.f62078b.d(owner);
    }

    @Override // kotlinx.coroutines.sync.a
    @qd.l
    public kotlinx.coroutines.selects.i<Object, kotlinx.coroutines.sync.a> e() {
        return this.f62078b.e();
    }

    public final void f(@qd.l StringBuilder builder) {
        Intrinsics.p(builder, "builder");
        if (this.f62079c == null && this.f62080d == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
        } else {
            builder.append("\t\tStatus: Acquired connection");
            builder.append('\n');
            CoroutineContext coroutineContext = this.f62079c;
            if (coroutineContext != null) {
                builder.append("\t\tCoroutine: " + coroutineContext);
                builder.append('\n');
            }
            Throwable th = this.f62080d;
            if (th != null) {
                builder.append("\t\tAcquired:");
                builder.append('\n');
                Iterator it = CollectionsKt.g2(StringsKt.e4(ExceptionsKt.i(th)), 1).iterator();
                while (it.hasNext()) {
                    builder.append("\t\t" + ((String) it.next()));
                    builder.append('\n');
                }
            }
        }
        if (this.f62081e != null) {
            builder.append("\t\tPrepared Statement Cache Size: " + this.f62081e.size());
            builder.append('\n');
        }
    }

    @qd.l
    public final k g(@qd.l CoroutineContext context) {
        Intrinsics.p(context, "context");
        this.f62079c = context;
        this.f62080d = new Throwable();
        return this;
    }

    @Override // kotlinx.coroutines.sync.a
    @qd.m
    public Object h(@qd.m Object obj, @qd.l Continuation<? super Unit> continuation) {
        return this.f62078b.h(obj, continuation);
    }

    @Override // u3.c
    public boolean h0() {
        return this.f62077a.h0();
    }

    @Override // kotlinx.coroutines.sync.a
    public void i(@qd.m Object obj) {
        this.f62078b.i(obj);
    }

    @qd.l
    public final k k() {
        this.f62079c = null;
        this.f62080d = null;
        return this;
    }

    @qd.l
    public String toString() {
        return this.f62077a.toString();
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/room/coroutines/k$b;", "Landroidx/collection/k1;", "", "Lu3/f;", "", "maxSize", "<init>", "(Landroidx/room/coroutines/k;I)V", "key", "a", "(Ljava/lang/String;)Lu3/f;", "", "evicted", "oldValue", "newValue", "", "b", "(ZLjava/lang/String;Lu3/f;Lu3/f;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class b extends k1<String, u3.f> {
        public b(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.collection.k1
        @qd.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u3.f create(@qd.l String key) {
            Intrinsics.p(key, "key");
            return k.this.f62077a.F2(key);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.collection.k1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, @qd.l String key, @qd.l u3.f oldValue, @qd.m u3.f fVar) {
            Intrinsics.p(key, "key");
            Intrinsics.p(oldValue, "oldValue");
            oldValue.close();
            super.entryRemoved(z10, key, oldValue, fVar);
        }

        public /* synthetic */ b(k kVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 25 : i10);
        }
    }

    public /* synthetic */ k(u3.c cVar, kotlinx.coroutines.sync.a aVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i11 & 2) != 0 ? kotlinx.coroutines.sync.g.b(false, 1, null) : aVar, i10);
    }
}