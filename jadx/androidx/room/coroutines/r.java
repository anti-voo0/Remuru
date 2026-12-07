package androidx.room.coroutines;

import android.database.SQLException;
import androidx.activity.c1;
import androidx.room.coroutines.c;
import androidx.room.u2;
import androidx.room.v2;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0003#.*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJO\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2-\u0010\u0013\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e¢\u0006\u0002\b\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001d\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0082H¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00028\u00000!H\u0096@¢\u0006\u0004\b#\u0010$JM\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2-\u0010\u0013\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000e¢\u0006\u0002\b\u0012H\u0096@¢\u0006\u0004\b%\u0010\u0015J\u0010\u0010&\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00107R\u0016\u00109\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00102R\u0014\u0010<\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010;¨\u0006="}, d2 = {"Landroidx/room/coroutines/r;", "Landroidx/room/v2;", "Landroidx/room/coroutines/s;", "Landroidx/room/coroutines/b;", "connectionElementKey", "Landroidx/room/coroutines/k;", "delegate", "", "isReadOnly", "<init>", "(Landroidx/room/coroutines/b;Landroidx/room/coroutines/k;Z)V", "R", "Landroidx/room/v2$a;", "type", "Lkotlin/Function2;", "Landroidx/room/u2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "r", "(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "l", "(Landroidx/room/v2$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "m", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function0;", "s", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sql", "Lkotlin/Function1;", "Lu3/f;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "()V", "a", "Landroidx/room/coroutines/b;", "n", "()Landroidx/room/coroutines/b;", "b", "Landroidx/room/coroutines/k;", "o", "()Landroidx/room/coroutines/k;", "Z", "p", "()Z", "Lkotlin/collections/ArrayDeque;", "Landroidx/room/coroutines/r$c;", "Lkotlin/collections/ArrayDeque;", "transactionStack", "isRecycled", "Lu3/c;", "()Lu3/c;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,624:1\n551#1,11:625\n551#1,11:646\n551#1,11:657\n116#2,7:636\n124#2,2:644\n116#2,10:668\n116#2,10:678\n1#3:643\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n*L\n434#1:625,11\n443#1:646,11\n445#1:657,11\n435#1:636,7\n435#1:644,2\n490#1:668,10\n507#1:678,10\n*E\n"})
final class r implements v2, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.room.coroutines.b f62151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k f62152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f62153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<c> f62154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f62155e;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010#J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020$H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u0010/R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00102R\u0014\u00104\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u000f¨\u00065"}, d2 = {"Landroidx/room/coroutines/r$a;", "Lu3/f;", "delegate", "<init>", "(Landroidx/room/coroutines/r;Lu3/f;)V", "R", "Lkotlin/Function0;", "block", "a", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "index", "", "value", "", "J", "(I[B)V", "", "S", "(ID)V", "", "G", "(IJ)V", "", "X2", "(ILjava/lang/String;)V", "M", "(I)V", "getBlob", "(I)[B", "getDouble", "(I)D", "getLong", "(I)J", "r4", "(I)Ljava/lang/String;", "", "isNull", "(I)Z", "getColumnCount", "()I", "getColumnName", "A2", "(I)I", "y2", "()Z", "reset", "()V", "j0", "close", "Lu3/f;", "b", "threadId", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n1#1,624:1\n611#1,10:625\n611#1,10:635\n611#1,10:645\n611#1,10:655\n611#1,10:665\n611#1,10:675\n611#1,10:685\n611#1,10:695\n611#1,10:705\n611#1,10:715\n611#1,10:725\n611#1,10:735\n611#1,10:745\n611#1,10:755\n611#1,10:765\n611#1,10:775\n611#1,10:785\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n568#1:625,10\n572#1:635,10\n576#1:645,10\n580#1:655,10\n584#1:665,10\n586#1:675,10\n588#1:685,10\n590#1:695,10\n592#1:705,10\n594#1:715,10\n596#1:725,10\n598#1:735,10\n600#1:745,10\n602#1:755,10\n604#1:765,10\n606#1:775,10\n608#1:785,10\n*E\n"})
    private final class a implements u3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final u3.f f62156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f62157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f62158c;

        public a(@qd.l r rVar, u3.f delegate) {
            Intrinsics.p(delegate, "delegate");
            this.f62158c = rVar;
            this.f62156a = delegate;
            this.f62157b = o3.j.c();
        }

        private final <R> R a(Function0<? extends R> function0) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return function0.invoke();
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public int A2(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.A2(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public void G(int i10, long j10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.G(i10, j10);
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        public void J(int i10, @qd.l byte[] value) {
            Intrinsics.p(value, "value");
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.J(i10, value);
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        public void M(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.M(i10);
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        public void S(int i10, double d10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.S(i10, d10);
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        public void X2(int i10, @qd.l String value) {
            Intrinsics.p(value, "value");
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.X2(i10, value);
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f, java.lang.AutoCloseable
        public void close() {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.close();
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        @qd.l
        public byte[] getBlob(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.getBlob(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public int getColumnCount() {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.getColumnCount();
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        @qd.l
        public String getColumnName(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.getColumnName(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public double getDouble(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.getDouble(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public long getLong(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.getLong(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public boolean isNull(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.isNull(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public void j0() {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.j0();
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        @qd.l
        public String r4(int i10) {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.r4(i10);
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }

        @Override // u3.f
        public void reset() {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                this.f62156a.reset();
            } else {
                u3.b.b(21, "Attempted to use statement on a different thread");
                throw null;
            }
        }

        @Override // u3.f
        public boolean y2() {
            if (this.f62158c.f62155e) {
                u3.b.b(21, "Statement is recycled");
                throw null;
            }
            if (this.f62157b == o3.j.c()) {
                return this.f62156a.y2();
            }
            u3.b.b(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ@\u0010\u0011\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/room/coroutines/r$b;", "T", "Landroidx/room/u2;", "Landroidx/room/coroutines/s;", "<init>", "(Landroidx/room/coroutines/r;)V", "R", "", "sql", "Lkotlin/Function1;", "Lu3/f;", "block", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "f", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", "a", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu3/c;", "b", "()Lu3/c;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n+ 2 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,624:1\n551#2,11:625\n551#2,11:636\n116#3,10:647\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$TransactionImpl\n*L\n539#1:625,11\n541#1:636,11\n545#1:647,10\n*E\n"})
    private final class b<T> implements u2<T>, s {

        /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl$TransactionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0}, l = {640}, m = "rollback", n = {"result", "$this$withLock_u24default$iv"}, s = {"L$0", "L$2"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f62161b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f62162c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f62163d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ b<T> f62164e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f62165f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f62164e = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f62163d = obj;
                this.f62165f |= Integer.MIN_VALUE;
                return this.f62164e.a(null, this);
            }
        }

        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.room.u2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(T t10, @qd.l Continuation<?> continuation) throws c.a {
            a aVar;
            Object obj;
            r rVar;
            kotlinx.coroutines.sync.a aVar2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f62165f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f62165f = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj2 = aVar.f62163d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f62165f;
            if (i11 == 0) {
                ResultKt.n(obj2);
                r rVar2 = r.this;
                if (rVar2.f62155e) {
                    u3.b.b(21, "Connection is recycled");
                    throw null;
                }
                androidx.room.coroutines.a aVar3 = (androidx.room.coroutines.a) aVar.getContext().e(rVar2.n());
                if (aVar3 == null || aVar3.c() != rVar2) {
                    u3.b.b(21, "Attempted to use connection on a different coroutine");
                    throw null;
                }
                if (rVar2.f62154d.isEmpty()) {
                    throw new IllegalStateException("Not in a transaction");
                }
                k kVarO = rVar2.o();
                aVar.f62160a = t10;
                aVar.f62161b = rVar2;
                aVar.f62162c = kVarO;
                aVar.f62165f = 1;
                if (kVarO.h(null, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = t10;
                rVar = rVar2;
                aVar2 = kVarO;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) aVar.f62162c;
                rVar = (r) aVar.f62161b;
                obj = aVar.f62160a;
                ResultKt.n(obj2);
            }
            try {
                ((c) rVar.f62154d.last()).c(true);
                Unit unit = Unit.f107790a;
                aVar2.i(null);
                throw new c.a(obj);
            } catch (Throwable th) {
                aVar2.i(null);
                throw th;
            }
        }

        @Override // androidx.room.coroutines.s
        @qd.l
        public u3.c b() {
            return r.this.b();
        }

        @Override // androidx.room.b1
        @qd.m
        public <R> Object c(@qd.l String str, @qd.l Function1<? super u3.f, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
            return r.this.c(str, function1, continuation);
        }

        @Override // androidx.room.u2
        @qd.m
        public <R> Object f(@qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
            r rVar = r.this;
            if (rVar.f62155e) {
                u3.b.b(21, "Connection is recycled");
                throw null;
            }
            androidx.room.coroutines.a aVar = (androidx.room.coroutines.a) continuation.getContext().e(rVar.n());
            if (aVar != null && aVar.c() == rVar) {
                return rVar.r(null, function2, continuation);
            }
            u3.b.b(21, "Attempted to use connection on a different coroutine");
            throw null;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/room/coroutines/r$c;", "", "", "id", "", "shouldRollback", "<init>", "(IZ)V", "a", "I", "()I", "b", "Z", "()Z", "c", "(Z)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f62166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f62167b;

        public c(int i10, boolean z10) {
            this.f62166a = i10;
            this.f62167b = z10;
        }

        public final int a() {
            return this.f62166a;
        }

        public final boolean b() {
            return this.f62167b;
        }

        public final void c(boolean z10) {
            this.f62167b = z10;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62168a;

        static {
            int[] iArr = new int[v2.a.values().length];
            try {
                iArr[v2.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v2.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v2.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62168a = iArr;
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0}, l = {629}, m = "beginTransaction", n = {"type", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62171c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62173e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62171c = obj;
            this.f62173e |= Integer.MIN_VALUE;
            return r.this.l(null, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0}, l = {629}, m = "endTransaction", n = {"$this$withLock_u24default$iv", "success"}, s = {"L$0", "Z$0"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f62174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62176c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62178e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62176c = obj;
            this.f62178e |= Integer.MIN_VALUE;
            return r.this.m(false, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 1, 4}, l = {464, 468, 482, 482, 482}, m = "transaction", n = {"block", "success", "exception"}, s = {"L$0", "I$0", "L$0"})
    static final class g<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f62182d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62184f;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62182d = obj;
            this.f62184f |= Integer.MIN_VALUE;
            return r.this.r(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", i = {0, 0, 0}, l = {640}, m = "usePrepared", n = {"sql", "block", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class h<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62187c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f62188d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62190f;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62188d = obj;
            this.f62190f |= Integer.MIN_VALUE;
            return r.this.c(null, null, this);
        }
    }

    public r(@qd.l androidx.room.coroutines.b connectionElementKey, @qd.l k delegate, boolean z10) {
        Intrinsics.p(connectionElementKey, "connectionElementKey");
        Intrinsics.p(delegate, "delegate");
        this.f62151a = connectionElementKey;
        this.f62152b = delegate;
        this.f62153c = z10;
        this.f62154d = new ArrayDeque<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(v2.a aVar, Continuation<? super Unit> continuation) {
        e eVar;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f62173e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f62173e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object obj = eVar.f62171c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f62173e;
        if (i11 == 0) {
            ResultKt.n(obj);
            aVar2 = this.f62152b;
            eVar.f62169a = aVar;
            eVar.f62170b = aVar2;
            eVar.f62173e = 1;
            if (aVar2.h(null, eVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) eVar.f62170b;
            v2.a aVar4 = (v2.a) eVar.f62169a;
            ResultKt.n(obj);
            aVar2 = aVar3;
            aVar = aVar4;
        }
        try {
            int iB = this.f62154d.b();
            if (this.f62154d.isEmpty()) {
                int i12 = d.f62168a[aVar.ordinal()];
                if (i12 == 1) {
                    u3.b.a(this.f62152b, "BEGIN DEFERRED TRANSACTION");
                } else if (i12 == 2) {
                    u3.b.a(this.f62152b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    u3.b.a(this.f62152b, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                u3.b.a(this.f62152b, "SAVEPOINT '" + iB + '\'');
            }
            this.f62154d.addLast(new c(iB, false));
            Unit unit = Unit.f107790a;
            aVar2.i(null);
            return unit;
        } catch (Throwable th) {
            aVar2.i(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(boolean z10, Continuation<? super Unit> continuation) {
        f fVar;
        kotlinx.coroutines.sync.a aVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f62178e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f62178e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f62176c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f62178e;
        if (i11 == 0) {
            ResultKt.n(obj);
            k kVar = this.f62152b;
            fVar.f62175b = kVar;
            fVar.f62174a = z10;
            fVar.f62178e = 1;
            if (kVar.h(null, fVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = kVar;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = fVar.f62174a;
            aVar = (kotlinx.coroutines.sync.a) fVar.f62175b;
            ResultKt.n(obj);
        }
        try {
            if (this.f62154d.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) CollectionsKt.Q0(this.f62154d);
            if (!z10 || cVar.b()) {
                if (this.f62154d.isEmpty()) {
                    u3.b.a(this.f62152b, "ROLLBACK TRANSACTION");
                } else {
                    u3.b.a(this.f62152b, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.a() + '\'');
                }
            } else if (this.f62154d.isEmpty()) {
                u3.b.a(this.f62152b, "END TRANSACTION");
            } else {
                u3.b.a(this.f62152b, "RELEASE SAVEPOINT '" + cVar.a() + '\'');
            }
            Unit unit = Unit.f107790a;
            aVar.i(null);
            return unit;
        } catch (Throwable th) {
            aVar.i(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c0, code lost:
    
        if (m(false, r0) == r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object r(v2.a aVar, Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws Throwable {
        g gVar;
        Throwable th;
        int i10;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i11 = gVar.f62184f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f62184f = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object objInvoke = gVar.f62182d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = gVar.f62184f;
        c.a aVar2 = null;
        try {
        } catch (Throwable th2) {
            try {
                if (th2 instanceof c.a) {
                    Object objA = th2.a();
                    gVar.f62179a = objA;
                    gVar.f62184f = 4;
                    if (m(false, gVar) != obj) {
                        return objA;
                    }
                } else {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        aVar2 = th2;
                        th = th3;
                        gVar.f62179a = aVar2;
                        gVar.f62180b = th;
                        gVar.f62184f = 5;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                gVar.f62179a = aVar2;
                gVar.f62180b = th;
                gVar.f62184f = 5;
            } catch (SQLException e10) {
                e = e10;
                th = aVar2;
                if (th != null) {
                    throw e;
                }
                ExceptionsKt.a(th, e);
            }
        }
        if (i12 == 0) {
            ResultKt.n(objInvoke);
            if (aVar == null) {
                aVar = v2.a.DEFERRED;
            }
            gVar.f62179a = function2;
            gVar.f62184f = 1;
            if (l(aVar, gVar) != obj) {
            }
        }
        if (i12 != 1) {
            if (i12 == 2) {
                i10 = gVar.f62181c;
                ResultKt.n(objInvoke);
                boolean z10 = i10 != 0;
                gVar.f62179a = objInvoke;
                gVar.f62184f = 3;
                return m(z10, gVar) != obj ? obj : objInvoke;
            }
            if (i12 == 3) {
                Object obj2 = gVar.f62179a;
                ResultKt.n(objInvoke);
                return obj2;
            }
            if (i12 == 4) {
                Object obj3 = gVar.f62179a;
                ResultKt.n(objInvoke);
                return obj3;
            }
            if (i12 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = (Throwable) gVar.f62180b;
            th = (Throwable) gVar.f62179a;
            try {
                ResultKt.n(objInvoke);
            } catch (SQLException e11) {
                e = e11;
                if (th != null) {
                }
            }
            throw th;
        }
        function2 = (Function2) gVar.f62179a;
        ResultKt.n(objInvoke);
        b bVar = new b();
        gVar.f62179a = null;
        gVar.f62181c = 1;
        gVar.f62184f = 2;
        objInvoke = function2.invoke(bVar, gVar);
        if (objInvoke != obj) {
            i10 = 1;
            if (i10 != 0) {
            }
            gVar.f62179a = objInvoke;
            gVar.f62184f = 3;
            if (m(z10, gVar) != obj) {
            }
        }
    }

    private final <R> Object s(Function0<? extends R> function0, Continuation<? super R> continuation) {
        if (!this.f62155e) {
            throw null;
        }
        u3.b.b(21, "Connection is recycled");
        throw null;
    }

    @Override // androidx.room.coroutines.s
    @qd.l
    public u3.c b() {
        return this.f62152b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.room.b1
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object c(@qd.l String str, @qd.l Function1<? super u3.f, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        h hVar;
        kotlinx.coroutines.sync.a aVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f62190f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f62190f = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f62188d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f62190f;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f62155e) {
                u3.b.b(21, "Connection is recycled");
                throw null;
            }
            androidx.room.coroutines.a aVar2 = (androidx.room.coroutines.a) hVar.getContext().e(this.f62151a);
            if (aVar2 == null || aVar2.c() != this) {
                u3.b.b(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            aVar = this.f62152b;
            hVar.f62185a = str;
            hVar.f62186b = function1;
            hVar.f62187c = aVar;
            hVar.f62190f = 1;
            if (aVar.h(null, hVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) hVar.f62187c;
            function1 = (Function1) hVar.f62186b;
            String str2 = (String) hVar.f62185a;
            ResultKt.n(obj);
            aVar = aVar3;
            str = str2;
        }
        try {
            a aVar4 = new a(this, this.f62152b.F2(str));
            try {
                R rInvoke = function1.invoke(aVar4);
                c1.a(aVar4);
                return rInvoke;
            } finally {
            }
        } finally {
            aVar.i(null);
        }
    }

    @Override // androidx.room.v2
    @qd.m
    public <R> Object d(@qd.l v2.a aVar, @qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        if (this.f62155e) {
            u3.b.b(21, "Connection is recycled");
            throw null;
        }
        androidx.room.coroutines.a aVar2 = (androidx.room.coroutines.a) continuation.getContext().e(this.f62151a);
        if (aVar2 != null && aVar2.c() == this) {
            return r(aVar, function2, continuation);
        }
        u3.b.b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.v2
    @qd.m
    public Object e(@qd.l Continuation<? super Boolean> continuation) {
        if (this.f62155e) {
            u3.b.b(21, "Connection is recycled");
            throw null;
        }
        androidx.room.coroutines.a aVar = (androidx.room.coroutines.a) continuation.getContext().e(this.f62151a);
        if (aVar != null && aVar.c() == this) {
            return Boolean.valueOf(!this.f62154d.isEmpty() || this.f62152b.h0());
        }
        u3.b.b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @qd.l
    public final androidx.room.coroutines.b n() {
        return this.f62151a;
    }

    @qd.l
    public final k o() {
        return this.f62152b;
    }

    public final boolean p() {
        return this.f62153c;
    }

    public final void q() {
        if (this.f62155e) {
            return;
        }
        this.f62155e = true;
        if (this.f62152b.h0()) {
            u3.b.a(this.f62152b, "ROLLBACK TRANSACTION");
        }
    }
}