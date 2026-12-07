package androidx.room.support;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.room.u1;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010 \u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\t2\u0010\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0010\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0\u001dH\u0016¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b-\u0010\u0010J\u0018\u0010.\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b.\u0010\u0015J\u0010\u00100\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020/H\u0096\u0001¢\u0006\u0004\b2\u00101J\u0018\u00105\u001a\u00020/2\u0006\u00104\u001a\u000203H\u0096\u0001¢\u0006\u0004\b5\u00106J.\u00107\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0014\b\u0001\u0010\u001f\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\b7\u0010,J\u0018\u00109\u001a\u0002032\u0006\u00108\u001a\u000203H\u0096\u0001¢\u0006\u0004\b9\u0010:J(\u0010@\u001a\u0002032\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0096\u0001¢\u0006\u0004\b@\u0010AJ6\u0010D\u001a\u00020<2\u0006\u0010;\u001a\u00020\t2\b\u0010B\u001a\u0004\u0018\u00010\t2\u0012\u0010C\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\bD\u0010EJF\u0010F\u001a\u00020<2\u0006\u0010;\u001a\u00020\t2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\b\u0010B\u001a\u0004\u0018\u00010\t2\u0012\u0010C\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\bF\u0010GJ\u0018\u0010I\u001a\u00020/2\u0006\u0010H\u001a\u00020<H\u0096\u0001¢\u0006\u0004\bI\u0010JJ\u0018\u0010M\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020KH\u0096\u0001¢\u0006\u0004\bM\u0010NJ\u0018\u0010P\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020<H\u0096\u0001¢\u0006\u0004\bP\u0010QJ\u0018\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020/H\u0096\u0001¢\u0006\u0004\bU\u00101J\u0010\u0010V\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bV\u0010\u0010J\u0010\u0010W\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bW\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b^\u00101R\u0014\u0010a\u001a\u00020/8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u00101R\u001c\u0010e\u001a\u00020<8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010QR\u0014\u0010h\u001a\u0002038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bf\u0010gR\u001c\u0010l\u001a\u0002038\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bi\u0010g\"\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bm\u00101R\u0014\u0010o\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bo\u00101R\u0016\u0010r\u001a\u0004\u0018\u00010\t8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010t\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bs\u00101R(\u0010y\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0v\u0018\u00010u8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bz\u00101¨\u0006|"}, d2 = {"Landroidx/room/support/z;", "Lv3/d;", "delegate", "Lkotlinx/coroutines/r0;", "queryCallbackScope", "Landroidx/room/u1$g;", "queryCallback", "<init>", "(Lv3/d;Lkotlinx/coroutines/r0;Landroidx/room/u1$g;)V", "", "sql", "Lv3/i;", "W3", "(Ljava/lang/String;)Lv3/i;", "", "u0", "()V", "T0", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "k3", "(Landroid/database/sqlite/SQLiteTransactionListener;)V", "A4", "l3", "d3", "query", "Landroid/database/Cursor;", "n4", "(Ljava/lang/String;)Landroid/database/Cursor;", "", "", "bindArgs", "A1", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lv3/g;", "S3", "(Lv3/g;)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "cancellationSignal", "S1", "(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "J2", "(Ljava/lang/String;)V", "f3", "(Ljava/lang/String;[Ljava/lang/Object;)V", "O1", "x4", "", "h0", "()Z", "m4", "", "sleepAfterYieldDelayMillis", "R3", "(J)Z", "I3", "numBytes", "g3", "(J)J", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "d2", "(Ljava/lang/String;ILandroid/content/ContentValues;)J", "whereClause", "whereArgs", "s0", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "j4", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "newVersion", "d1", "(I)Z", "Ljava/util/Locale;", "locale", "setLocale", "(Ljava/util/Locale;)V", "cacheSize", "H4", "(I)V", "enabled", "W1", "(Z)V", "b3", "A0", "close", "a", "Lv3/d;", "b", "Lkotlinx/coroutines/r0;", "c", "Landroidx/room/u1$g;", "a1", "isDbLockedByCurrentThread", "Z0", "isExecPerConnectionSQLSupported", "getVersion", "()I", "T3", "version", "Y1", "()J", "maximumSize", "U", "J4", "(J)V", "pageSize", "f4", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "E4", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "z0", "()Ljava/util/List;", "attachedDbs", "M2", "isDatabaseIntegrityOk", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z implements v3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v3.d f62729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r0 f62730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u1.g f62731c;

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$beginTransaction$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62732a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62732a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("BEGIN EXCLUSIVE TRANSACTION", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionNonExclusive$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62734a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62734a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("BEGIN IMMEDIATE TRANSACTION", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListener$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62736a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62736a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("BEGIN EXCLUSIVE TRANSACTION", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$beginTransactionWithListenerNonExclusive$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62738a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62738a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("BEGIN IMMEDIATE TRANSACTION", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$endTransaction$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62740a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62740a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("END TRANSACTION", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$execSQL$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62742a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62744c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f62744c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new f(this.f62744c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62742a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62744c, EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$execSQL$2", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62745a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<Object> f62748d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, List<? extends Object> list, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f62747c = str;
            this.f62748d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new g(this.f62747c, this.f62748d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62745a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62747c, this.f62748d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$query$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62749a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62751c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f62751c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new h(this.f62751c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62749a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62751c, EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$query$2", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62752a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62754c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List<Object> f62755d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, List<? extends Object> list, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f62754c = str;
            this.f62755d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new i(this.f62754c, this.f62755d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62752a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62754c, this.f62755d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$query$3", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62756a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v3.g f62758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c0 f62759d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(v3.g gVar, c0 c0Var, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f62758c = gVar;
            this.f62759d = c0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new j(this.f62758c, this.f62759d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62756a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62758c.b(), this.f62759d.a());
            this.f62759d.getClass();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$query$4", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62760a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v3.g f62762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c0 f62763d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(v3.g gVar, c0 c0Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f62762c = gVar;
            this.f62763d = c0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new k(this.f62762c, this.f62763d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62760a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a(this.f62762c.b(), this.f62763d.a());
            this.f62763d.getClass();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((k) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: QueryInterceptorDatabase.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.QueryInterceptorDatabase$setTransactionSuccessful$1", f = "QueryInterceptorDatabase.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62764a;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new l(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62764a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            z.this.f62731c.a("TRANSACTION SUCCESSFUL", EmptyList.f107855a);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((l) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z(@qd.l v3.d delegate, @qd.l r0 queryCallbackScope, @qd.l u1.g queryCallback) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(queryCallbackScope, "queryCallbackScope");
        Intrinsics.p(queryCallback, "queryCallback");
        this.f62729a = delegate;
        this.f62730b = queryCallbackScope;
        this.f62731c = queryCallback;
    }

    @Override // v3.d
    public void A0() {
        this.f62729a.A0();
    }

    @Override // v3.d
    @qd.l
    public Cursor A1(@qd.l String query, @qd.l Object[] bindArgs) {
        Intrinsics.p(query, "query");
        Intrinsics.p(bindArgs, "bindArgs");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new i(query, ArraysKt.cz(bindArgs), null), 3, null);
        return this.f62729a.A1(query, bindArgs);
    }

    @Override // v3.d
    public void A4(@qd.l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new d(null), 3, null);
        this.f62729a.A4(transactionListener);
    }

    @Override // v3.d
    public boolean E4() {
        return this.f62729a.E4();
    }

    @Override // v3.d
    public void H4(int i10) {
        this.f62729a.H4(i10);
    }

    @Override // v3.d
    public void I3(@qd.l String sql, @qd.m @SuppressLint({"ArrayReturn"}) Object[] objArr) {
        Intrinsics.p(sql, "sql");
        this.f62729a.I3(sql, objArr);
    }

    @Override // v3.d
    public void J2(@qd.l String sql) {
        Intrinsics.p(sql, "sql");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new f(sql, null), 3, null);
        this.f62729a.J2(sql);
    }

    @Override // v3.d
    public void J4(long j10) {
        this.f62729a.J4(j10);
    }

    @Override // v3.d
    public boolean M2() {
        return this.f62729a.M2();
    }

    @Override // v3.d
    public void O1() {
        this.f62729a.O1();
    }

    @Override // v3.d
    public boolean R3(long j10) {
        return this.f62729a.R3(j10);
    }

    @Override // v3.d
    @qd.l
    public Cursor S1(@qd.l v3.g query, @qd.m CancellationSignal cancellationSignal) {
        Intrinsics.p(query, "query");
        c0 c0Var = new c0();
        query.c(c0Var);
        kotlinx.coroutines.k.f(this.f62730b, null, null, new k(query, c0Var, null), 3, null);
        return this.f62729a.S3(query);
    }

    @Override // v3.d
    @qd.l
    public Cursor S3(@qd.l v3.g query) {
        Intrinsics.p(query, "query");
        c0 c0Var = new c0();
        query.c(c0Var);
        kotlinx.coroutines.k.f(this.f62730b, null, null, new j(query, c0Var, null), 3, null);
        return this.f62729a.S3(query);
    }

    @Override // v3.d
    public void T0() {
        kotlinx.coroutines.k.f(this.f62730b, null, null, new b(null), 3, null);
        this.f62729a.T0();
    }

    @Override // v3.d
    public void T3(int i10) {
        this.f62729a.T3(i10);
    }

    @Override // v3.d
    public long U() {
        return this.f62729a.U();
    }

    @Override // v3.d
    public void W1(boolean z10) {
        this.f62729a.W1(z10);
    }

    @Override // v3.d
    @qd.l
    public v3.i W3(@qd.l String sql) {
        Intrinsics.p(sql, "sql");
        return new d0(this.f62729a.W3(sql), sql, this.f62730b, this.f62731c);
    }

    @Override // v3.d
    public long Y1() {
        return this.f62729a.Y1();
    }

    @Override // v3.d
    public boolean Z0() {
        return this.f62729a.Z0();
    }

    @Override // v3.d
    public boolean a1() {
        return this.f62729a.a1();
    }

    @Override // v3.d
    public boolean b3() {
        return this.f62729a.b3();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62729a.close();
    }

    @Override // v3.d
    public boolean d1(int i10) {
        return this.f62729a.d1(i10);
    }

    @Override // v3.d
    public long d2(@qd.l String table, int i10, @qd.l ContentValues values) {
        Intrinsics.p(table, "table");
        Intrinsics.p(values, "values");
        return this.f62729a.d2(table, i10, values);
    }

    @Override // v3.d
    public void d3() {
        kotlinx.coroutines.k.f(this.f62730b, null, null, new l(null), 3, null);
        this.f62729a.d3();
    }

    @Override // v3.d
    public void f3(@qd.l String sql, @qd.l Object[] bindArgs) {
        Intrinsics.p(sql, "sql");
        Intrinsics.p(bindArgs, "bindArgs");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new g(sql, ArraysKt.cz(bindArgs), null), 3, null);
        this.f62729a.f3(sql, bindArgs);
    }

    @Override // v3.d
    public boolean f4() {
        return this.f62729a.f4();
    }

    @Override // v3.d
    public long g3(long j10) {
        return this.f62729a.g3(j10);
    }

    @Override // v3.d
    @qd.m
    public String getPath() {
        return this.f62729a.getPath();
    }

    @Override // v3.d
    public int getVersion() {
        return this.f62729a.getVersion();
    }

    @Override // v3.d
    public boolean h0() {
        return this.f62729a.h0();
    }

    @Override // v3.d
    public boolean isOpen() {
        return this.f62729a.isOpen();
    }

    @Override // v3.d
    public int j4(@qd.l String table, int i10, @qd.l ContentValues values, @qd.m String str, @qd.m Object[] objArr) {
        Intrinsics.p(table, "table");
        Intrinsics.p(values, "values");
        return this.f62729a.j4(table, i10, values, str, objArr);
    }

    @Override // v3.d
    public void k3(@qd.l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new c(null), 3, null);
        this.f62729a.k3(transactionListener);
    }

    @Override // v3.d
    public void l3() {
        kotlinx.coroutines.k.f(this.f62730b, null, null, new e(null), 3, null);
        this.f62729a.l3();
    }

    @Override // v3.d
    public boolean m4() {
        return this.f62729a.m4();
    }

    @Override // v3.d
    @qd.l
    public Cursor n4(@qd.l String query) {
        Intrinsics.p(query, "query");
        kotlinx.coroutines.k.f(this.f62730b, null, null, new h(query, null), 3, null);
        return this.f62729a.n4(query);
    }

    @Override // v3.d
    public int s0(@qd.l String table, @qd.m String str, @qd.m Object[] objArr) {
        Intrinsics.p(table, "table");
        return this.f62729a.s0(table, str, objArr);
    }

    @Override // v3.d
    public void setLocale(@qd.l Locale locale) {
        Intrinsics.p(locale, "locale");
        this.f62729a.setLocale(locale);
    }

    @Override // v3.d
    public void u0() {
        kotlinx.coroutines.k.f(this.f62730b, null, null, new a(null), 3, null);
        this.f62729a.u0();
    }

    @Override // v3.d
    public void x4(@qd.l SQLiteTransactionListener transactionListener) {
        Intrinsics.p(transactionListener, "transactionListener");
        this.f62729a.x4(transactionListener);
    }

    @Override // v3.d
    @qd.m
    public List<Pair<String, String>> z0() {
        return this.f62729a.z0();
    }
}