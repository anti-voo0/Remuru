package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.room.r2;
import androidx.room.s0;
import androidx.room.u1;
import androidx.room.u2;
import androidx.room.v2;
import androidx.room.w1;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: DBUtil.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0087@¢\u0006\u0004\b\u000f\u0010\u0010\u001aB\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u001e\b\u0004\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0082H¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010&\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020 2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u001cH\u0007¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020 H\u0007¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"R", "Landroidx/room/u1;", "db", "", "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lu3/c;", "block", "h", "(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "", "g", "(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Landroidx/room/u1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "e", "(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv3/g;", "sqLiteQuery", "maybeCopy", "Landroid/database/Cursor;", "i", "(Landroidx/room/u1;Lv3/g;Z)Landroid/database/Cursor;", "Landroid/os/CancellationSignal;", "signal", "j", "(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Lv3/d;", "", "c", "(Lv3/d;)V", "", "tableName", "d", "(Lv3/d;Ljava/lang/String;)V", "Ljava/io/File;", "databaseFile", "", "k", "(Ljava/io/File;)I", "b", "()Landroid/os/CancellationSignal;", "l", "(Lv3/d;)Lu3/c;", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
@SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n115#1,2:260\n118#1:264\n115#1,2:265\n118#1:269\n48#2:262\n67#2:263\n48#2:267\n67#2:268\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:260,2\n53#1:264\n101#1:265,2\n101#1:269\n54#1:262\n54#1:263\n102#1:267\n102#1:268\n*E\n"})
final /* synthetic */ class e {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$compatCoroutineExecute$2", f = "DBUtil.android.kt", i = {}, l = {org.objectweb.asm.w.f117660e2}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n*L\n1#1,259:1\n*E\n"})
    public static final class a<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f62845b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62845b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62845b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62844a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            Function1<Continuation<? super R>, Object> function1 = this.f62845b;
            this.f62844a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }

        public final Object l(Object obj) {
            return this.f62845b.invoke(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f62847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u1 f62848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f62849d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f62850e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<u3.c, R> f62851f;

        /* JADX INFO: compiled from: DBUtil.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", f = "DBUtil.android.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n48#2:260\n67#2:261\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n77#1:260\n77#1:261\n*E\n"})
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62852a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u1 f62853b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f62854c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f62855d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<u3.c, R> f62856e;

            /* JADX INFO: renamed from: androidx.room.util.e$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DBUtil.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¨\u0006\u0003"}, d2 = {"R", "Landroidx/room/v2;", "transactor", "androidx/room/util/d$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, org.objectweb.asm.w.f117752x, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
            @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,171:1\n78#2,2:172\n*E\n"})
            public static final class C0591a extends SuspendLambda implements Function2<v2, Continuation<? super R>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f62857a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f62858b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f62859c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ boolean f62860d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ boolean f62861e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ u1 f62862f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                final /* synthetic */ Function1 f62863g;

                /* JADX INFO: renamed from: androidx.room.util.e$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DBUtil.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Landroidx/room/u2;", "androidx/room/util/d$a$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,59:1\n78#2,2:60\n*E\n"})
                public static final class C0592a extends SuspendLambda implements Function2<u2<R>, Continuation<? super R>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f62864a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    private /* synthetic */ Object f62865b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ Function1 f62866c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0592a(Continuation continuation, Function1 function1) {
                        super(2, continuation);
                        this.f62866c = function1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0592a c0592a = new C0592a(continuation, this.f62866c);
                        c0592a.f62865b = obj;
                        return c0592a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.f62864a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        u2 u2Var = (u2) this.f62865b;
                        Intrinsics.n(u2Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.f62866c.invoke(((androidx.room.coroutines.s) u2Var).b());
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(u2<R> u2Var, Continuation<? super R> continuation) {
                        return ((C0592a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0591a(boolean z10, boolean z11, u1 u1Var, Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.f62860d = z10;
                    this.f62861e = z11;
                    this.f62862f = u1Var;
                    this.f62863g = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0591a c0591a = new C0591a(this.f62860d, this.f62861e, this.f62862f, continuation, this.f62863g);
                    c0591a.f62859c = obj;
                    return c0591a;
                }

                /* JADX WARN: Removed duplicated region for block: B:37:0x00a0 A[PHI: r1 r8
                  0x00a0: PHI (r1v11 androidx.room.v2) = (r1v8 androidx.room.v2), (r1v18 androidx.room.v2) binds: [B:35:0x009d, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]
                  0x00a0: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009d, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00c3 A[RETURN] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    v2.a aVar;
                    v2 v2Var;
                    v2 v2Var2;
                    v2.a aVar2;
                    v2 v2Var3;
                    Object obj2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f62858b;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        v2 v2Var4 = (v2) this.f62859c;
                        if (!this.f62860d) {
                            Intrinsics.n(v2Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                            return this.f62863g.invoke(((androidx.room.coroutines.s) v2Var4).b());
                        }
                        boolean z10 = this.f62861e;
                        aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
                        if (z10) {
                            v2Var = v2Var4;
                            C0592a c0592a = new C0592a(null, this.f62863g);
                            this.f62859c = v2Var;
                            this.f62857a = null;
                            this.f62858b = 3;
                            obj = v2Var.d(aVar, c0592a, this);
                            if (obj != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        this.f62859c = v2Var4;
                        this.f62857a = aVar;
                        this.f62858b = 1;
                        Object objE = v2Var4.e(this);
                        if (objE != coroutineSingletons) {
                            v2Var2 = v2Var4;
                            obj = objE;
                            aVar2 = aVar;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 == 2) {
                            aVar2 = (v2.a) this.f62857a;
                            v2Var3 = (v2) this.f62859c;
                            ResultKt.n(obj);
                            aVar = aVar2;
                            v2Var = v2Var3;
                            C0592a c0592a2 = new C0592a(null, this.f62863g);
                            this.f62859c = v2Var;
                            this.f62857a = null;
                            this.f62858b = 3;
                            obj = v2Var.d(aVar, c0592a2, this);
                            if (obj != coroutineSingletons) {
                                if (!this.f62861e) {
                                }
                            }
                            return coroutineSingletons;
                        }
                        if (i10 != 3) {
                            if (i10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj2 = this.f62859c;
                            ResultKt.n(obj);
                            if (!((Boolean) obj).booleanValue()) {
                                this.f62862f.y().E();
                            }
                            return obj2;
                        }
                        v2Var = (v2) this.f62859c;
                        ResultKt.n(obj);
                        if (!this.f62861e) {
                            return obj;
                        }
                        this.f62859c = obj;
                        this.f62858b = 4;
                        Object objE2 = v2Var.e(this);
                        if (objE2 != coroutineSingletons) {
                            obj2 = obj;
                            obj = objE2;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            return obj2;
                        }
                        return coroutineSingletons;
                    }
                    aVar2 = (v2.a) this.f62857a;
                    v2Var2 = (v2) this.f62859c;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        v2Var = v2Var2;
                        C0592a c0592a22 = new C0592a(null, this.f62863g);
                        this.f62859c = v2Var;
                        this.f62857a = null;
                        this.f62858b = 3;
                        obj = v2Var.d(aVar, c0592a22, this);
                        if (obj != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    s0 s0VarY = this.f62862f.y();
                    this.f62859c = v2Var2;
                    this.f62857a = aVar2;
                    this.f62858b = 2;
                    if (s0VarY.L(this) != coroutineSingletons) {
                        v2Var3 = v2Var2;
                        aVar = aVar2;
                        v2Var = v2Var3;
                        C0592a c0592a222 = new C0592a(null, this.f62863g);
                        this.f62859c = v2Var;
                        this.f62857a = null;
                        this.f62858b = 3;
                        obj = v2Var.d(aVar, c0592a222, this);
                        if (obj != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(v2 v2Var, Continuation<? super R> continuation) {
                    return ((C0591a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(u1 u1Var, boolean z10, boolean z11, Function1<? super u3.c, ? extends R> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62853b = u1Var;
                this.f62854c = z10;
                this.f62855d = z11;
                this.f62856e = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f62853b, this.f62854c, this.f62855d, this.f62856e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62852a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                boolean z10 = !(this.f62853b.Q() && this.f62853b.R()) && this.f62854c;
                u1 u1Var = this.f62853b;
                boolean z11 = this.f62855d;
                C0591a c0591a = new C0591a(z10, z11, u1Var, null, this.f62856e);
                this.f62852a = 1;
                Object objQ0 = u1Var.q0(z11, c0591a, this);
                return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(CoroutineContext coroutineContext, u1 u1Var, boolean z10, boolean z11, Function1<? super u3.c, ? extends R> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62847b = coroutineContext;
            this.f62848c = u1Var;
            this.f62849d = z10;
            this.f62850e = z11;
            this.f62851f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f62847b, this.f62848c, this.f62849d, this.f62850e, this.f62851f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62846a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            CoroutineContext coroutineContext = this.f62847b;
            a aVar = new a(this.f62848c, this.f62849d, this.f62850e, this.f62851f, null);
            this.f62846a = 1;
            Object objH = kotlinx.coroutines.i.h(coroutineContext, aVar, this);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "androidx/room/util/e$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n102#2:260\n48#3:261\n67#3:262\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n102#1:261\n102#1:262\n*E\n"})
    public static final class c<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f62868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f62869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Continuation continuation, u1 u1Var, Function1 function1) {
            super(2, continuation);
            this.f62868b = u1Var;
            this.f62869c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(continuation, this.f62868b, this.f62869c);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62867a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f62868b;
            f fVar = new f(true, false, u1Var, null, this.f62869c);
            this.f62867a = 1;
            Object objQ0 = u1Var.q0(false, fVar, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {2, 2}, l = {org.objectweb.asm.w.J1, 262, 264, 264}, m = "performInTransactionSuspending", n = {"db", "block"}, s = {"L$0", "L$1"})
    static final class d<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62873d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62872c = obj;
            this.f62873d |= Integer.MIN_VALUE;
            return e.g(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.room.util.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", f = "DBUtil.android.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n48#2:260\n67#2:261\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n98#1:260\n98#1:261\n*E\n"})
    static final class C0593e<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f62875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super R>, Object> f62876c;

        /* JADX INFO: renamed from: androidx.room.util.e$e$a */
        /* JADX INFO: compiled from: DBUtil.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¨\u0006\u0003"}, d2 = {"R", "Landroidx/room/v2;", "transactor", "androidx/room/util/d$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, org.objectweb.asm.w.f117752x, 60, 172}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,171:1\n98#2:172\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<v2, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62877a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f62878b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f62879c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f62880d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f62881e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ u1 f62882f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1 f62883g;

            /* JADX INFO: renamed from: androidx.room.util.e$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DBUtil.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Landroidx/room/u2;", "androidx/room/util/d$a$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,59:1\n98#2:60\n*E\n"})
            public static final class C0594a extends SuspendLambda implements Function2<u2<R>, Continuation<? super R>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f62884a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f62885b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Function1 f62886c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0594a(Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.f62886c = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0594a c0594a = new C0594a(continuation, this.f62886c);
                    c0594a.f62885b = obj;
                    return c0594a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f62884a;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return obj;
                    }
                    ResultKt.n(obj);
                    Function1 function1 = this.f62886c;
                    this.f62884a = 1;
                    Object objInvoke = function1.invoke(this);
                    return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(u2<R> u2Var, Continuation<? super R> continuation) {
                    return ((C0594a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, boolean z11, u1 u1Var, Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.f62880d = z10;
                this.f62881e = z11;
                this.f62882f = u1Var;
                this.f62883g = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62880d, this.f62881e, this.f62882f, continuation, this.f62883g);
                aVar.f62879c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
            
                if (r9.L(r8) == r0) goto L51;
             */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[PHI: r1 r9
              0x00a6: PHI (r1v10 androidx.room.v2) = (r1v7 androidx.room.v2), (r1v17 androidx.room.v2) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]
              0x00a6: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                v2.a aVar;
                v2 v2Var;
                v2 v2Var2;
                v2.a aVar2;
                Object obj2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62878b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    v2 v2Var3 = (v2) this.f62879c;
                    if (this.f62880d) {
                        boolean z10 = this.f62881e;
                        aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
                        if (z10) {
                            v2Var = v2Var3;
                            C0594a c0594a = new C0594a(null, this.f62883g);
                            this.f62879c = v2Var;
                            this.f62877a = null;
                            this.f62878b = 3;
                            obj = v2Var.d(aVar, c0594a, this);
                            if (obj != coroutineSingletons) {
                            }
                        } else {
                            this.f62879c = v2Var3;
                            this.f62877a = aVar;
                            this.f62878b = 1;
                            Object objE = v2Var3.e(this);
                            if (objE != coroutineSingletons) {
                                v2.a aVar3 = aVar;
                                v2Var2 = v2Var3;
                                obj = objE;
                                aVar2 = aVar3;
                            }
                        }
                    } else {
                        Function1 function1 = this.f62883g;
                        this.f62878b = 5;
                        Object objInvoke = function1.invoke(this);
                        if (objInvoke != coroutineSingletons) {
                            return objInvoke;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        aVar2 = (v2.a) this.f62877a;
                        v2Var2 = (v2) this.f62879c;
                        ResultKt.n(obj);
                        v2 v2Var4 = v2Var2;
                        aVar = aVar2;
                        v2Var = v2Var4;
                        C0594a c0594a2 = new C0594a(null, this.f62883g);
                        this.f62879c = v2Var;
                        this.f62877a = null;
                        this.f62878b = 3;
                        obj = v2Var.d(aVar, c0594a2, this);
                        if (obj != coroutineSingletons) {
                            if (!this.f62881e) {
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            return obj;
                        }
                        obj2 = this.f62879c;
                        ResultKt.n(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.f62882f.y().E();
                        }
                        return obj2;
                    }
                    v2Var = (v2) this.f62879c;
                    ResultKt.n(obj);
                    if (!this.f62881e) {
                        return obj;
                    }
                    this.f62879c = obj;
                    this.f62878b = 4;
                    Object objE2 = v2Var.e(this);
                    if (objE2 != coroutineSingletons) {
                        obj2 = obj;
                        obj = objE2;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        return obj2;
                    }
                    return coroutineSingletons;
                }
                aVar2 = (v2.a) this.f62877a;
                v2Var2 = (v2) this.f62879c;
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    s0 s0VarY = this.f62882f.y();
                    this.f62879c = v2Var2;
                    this.f62877a = aVar2;
                    this.f62878b = 2;
                }
                v2 v2Var42 = v2Var2;
                aVar = aVar2;
                v2Var = v2Var42;
                C0594a c0594a22 = new C0594a(null, this.f62883g);
                this.f62879c = v2Var;
                this.f62877a = null;
                this.f62878b = 3;
                obj = v2Var.d(aVar, c0594a22, this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v2 v2Var, Continuation<? super R> continuation) {
                return ((a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0593e(u1 u1Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C0593e> continuation) {
            super(1, continuation);
            this.f62875b = u1Var;
            this.f62876c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C0593e(this.f62875b, this.f62876c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62874a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f62875b;
            a aVar = new a(true, false, u1Var, null, this.f62876c);
            this.f62874a = 1;
            Object objQ0 = u1Var.q0(false, aVar, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super R> continuation) {
            return ((C0593e) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¨\u0006\u0003"}, d2 = {"R", "Landroidx/room/v2;", "transactor", "androidx/room/util/d$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, org.objectweb.asm.w.f117752x, 60, 172}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,171:1\n102#2:172\n*E\n"})
    public static final class f<R> extends SuspendLambda implements Function2<v2, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f62890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f62891e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u1 f62892f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1 f62893g;

        /* JADX INFO: compiled from: DBUtil.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Landroidx/room/u2;", "androidx/room/util/d$a$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,59:1\n102#2:60\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<u2<R>, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62894a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f62895b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f62896c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.f62896c = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.f62896c);
                aVar.f62895b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62894a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                Function1 function1 = this.f62896c;
                this.f62894a = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u2<R> u2Var, Continuation<? super R> continuation) {
                return ((a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10, boolean z11, u1 u1Var, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.f62890d = z10;
            this.f62891e = z11;
            this.f62892f = u1Var;
            this.f62893g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f62890d, this.f62891e, this.f62892f, continuation, this.f62893g);
            fVar.f62889c = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
        
            if (r9.L(r8) == r0) goto L51;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[PHI: r1 r9
          0x00a6: PHI (r1v10 androidx.room.v2) = (r1v7 androidx.room.v2), (r1v17 androidx.room.v2) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            v2.a aVar;
            v2 v2Var;
            v2 v2Var2;
            v2.a aVar2;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62888b;
            if (i10 == 0) {
                ResultKt.n(obj);
                v2 v2Var3 = (v2) this.f62889c;
                if (this.f62890d) {
                    boolean z10 = this.f62891e;
                    aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
                    if (z10) {
                        v2Var = v2Var3;
                        a aVar3 = new a(null, this.f62893g);
                        this.f62889c = v2Var;
                        this.f62887a = null;
                        this.f62888b = 3;
                        obj = v2Var.d(aVar, aVar3, this);
                        if (obj != coroutineSingletons) {
                        }
                    } else {
                        this.f62889c = v2Var3;
                        this.f62887a = aVar;
                        this.f62888b = 1;
                        Object objE = v2Var3.e(this);
                        if (objE != coroutineSingletons) {
                            v2.a aVar4 = aVar;
                            v2Var2 = v2Var3;
                            obj = objE;
                            aVar2 = aVar4;
                        }
                    }
                } else {
                    Function1 function1 = this.f62893g;
                    this.f62888b = 5;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutineSingletons) {
                        return objInvoke;
                    }
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    aVar2 = (v2.a) this.f62887a;
                    v2Var2 = (v2) this.f62889c;
                    ResultKt.n(obj);
                    v2 v2Var4 = v2Var2;
                    aVar = aVar2;
                    v2Var = v2Var4;
                    a aVar32 = new a(null, this.f62893g);
                    this.f62889c = v2Var;
                    this.f62887a = null;
                    this.f62888b = 3;
                    obj = v2Var.d(aVar, aVar32, this);
                    if (obj != coroutineSingletons) {
                        if (!this.f62891e) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return obj;
                    }
                    obj2 = this.f62889c;
                    ResultKt.n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.f62892f.y().E();
                    }
                    return obj2;
                }
                v2Var = (v2) this.f62889c;
                ResultKt.n(obj);
                if (!this.f62891e) {
                    return obj;
                }
                this.f62889c = obj;
                this.f62888b = 4;
                Object objE2 = v2Var.e(this);
                if (objE2 != coroutineSingletons) {
                    obj2 = obj;
                    obj = objE2;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    return obj2;
                }
                return coroutineSingletons;
            }
            aVar2 = (v2.a) this.f62887a;
            v2Var2 = (v2) this.f62889c;
            ResultKt.n(obj);
            if (!((Boolean) obj).booleanValue()) {
                s0 s0VarY = this.f62892f.y();
                this.f62889c = v2Var2;
                this.f62887a = aVar2;
                this.f62888b = 2;
            }
            v2 v2Var42 = v2Var2;
            aVar = aVar2;
            v2Var = v2Var42;
            a aVar322 = new a(null, this.f62893g);
            this.f62889c = v2Var;
            this.f62887a = null;
            this.f62888b = 3;
            obj = v2Var.d(aVar, aVar322, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v2 v2Var, Continuation<? super R> continuation) {
            return ((f) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "androidx/room/util/e$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n54#2:260\n57#2:263\n48#3:261\n67#3:262\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n54#1:261\n54#1:262\n*E\n"})
    public static final class g<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f62898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f62899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f62900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1 f62901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Continuation continuation, u1 u1Var, boolean z10, boolean z11, Function1 function1) {
            super(2, continuation);
            this.f62898b = u1Var;
            this.f62899c = z10;
            this.f62900d = z11;
            this.f62901e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(continuation, this.f62898b, this.f62899c, this.f62900d, this.f62901e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62897a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f62898b;
            boolean z10 = this.f62899c;
            i iVar = new i(this.f62900d, z10, u1Var, null, this.f62901e);
            this.f62897a = 1;
            Object objQ0 = u1Var.q0(z10, iVar, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DBUtil.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {1, 1, 1, 1}, l = {262, 264, 264}, m = "performSuspending", n = {"db", "block", "isReadOnly", "inTransaction"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
    static final class h<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f62904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f62905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f62906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62907f;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62906e = obj;
            this.f62907f |= Integer.MIN_VALUE;
            return e.h(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¨\u0006\u0003"}, d2 = {"R", "Landroidx/room/v2;", "transactor", "androidx/room/util/d$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, org.objectweb.asm.w.f117752x, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,171:1\n55#2,2:172\n*E\n"})
    public static final class i<R> extends SuspendLambda implements Function2<v2, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f62911d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f62912e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u1 f62913f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1 f62914g;

        /* JADX INFO: compiled from: DBUtil.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Landroidx/room/u2;", "androidx/room/util/d$a$a", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,59:1\n55#2,2:60\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<u2<R>, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62915a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f62916b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f62917c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.f62917c = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.f62917c);
                aVar.f62916b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f62915a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                u2 u2Var = (u2) this.f62916b;
                Intrinsics.n(u2Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f62917c.invoke(((androidx.room.coroutines.s) u2Var).b());
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u2<R> u2Var, Continuation<? super R> continuation) {
                return ((a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z10, boolean z11, u1 u1Var, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.f62911d = z10;
            this.f62912e = z11;
            this.f62913f = u1Var;
            this.f62914g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f62911d, this.f62912e, this.f62913f, continuation, this.f62914g);
            iVar.f62910c = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00a0 A[PHI: r1 r8
          0x00a0: PHI (r1v11 androidx.room.v2) = (r1v8 androidx.room.v2), (r1v18 androidx.room.v2) binds: [B:35:0x009d, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x00a0: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009d, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c3 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            v2.a aVar;
            v2 v2Var;
            v2 v2Var2;
            v2.a aVar2;
            v2 v2Var3;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62909b;
            if (i10 == 0) {
                ResultKt.n(obj);
                v2 v2Var4 = (v2) this.f62910c;
                if (!this.f62911d) {
                    Intrinsics.n(v2Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.f62914g.invoke(((androidx.room.coroutines.s) v2Var4).b());
                }
                boolean z10 = this.f62912e;
                aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
                if (z10) {
                    v2Var = v2Var4;
                    a aVar3 = new a(null, this.f62914g);
                    this.f62910c = v2Var;
                    this.f62908a = null;
                    this.f62909b = 3;
                    obj = v2Var.d(aVar, aVar3, this);
                    if (obj != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                this.f62910c = v2Var4;
                this.f62908a = aVar;
                this.f62909b = 1;
                Object objE = v2Var4.e(this);
                if (objE != coroutineSingletons) {
                    v2Var2 = v2Var4;
                    obj = objE;
                    aVar2 = aVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    aVar2 = (v2.a) this.f62908a;
                    v2Var3 = (v2) this.f62910c;
                    ResultKt.n(obj);
                    aVar = aVar2;
                    v2Var = v2Var3;
                    a aVar32 = new a(null, this.f62914g);
                    this.f62910c = v2Var;
                    this.f62908a = null;
                    this.f62909b = 3;
                    obj = v2Var.d(aVar, aVar32, this);
                    if (obj != coroutineSingletons) {
                        if (!this.f62912e) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f62910c;
                    ResultKt.n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.f62913f.y().E();
                    }
                    return obj2;
                }
                v2Var = (v2) this.f62910c;
                ResultKt.n(obj);
                if (!this.f62912e) {
                    return obj;
                }
                this.f62910c = obj;
                this.f62909b = 4;
                Object objE2 = v2Var.e(this);
                if (objE2 != coroutineSingletons) {
                    obj2 = obj;
                    obj = objE2;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    return obj2;
                }
                return coroutineSingletons;
            }
            aVar2 = (v2.a) this.f62908a;
            v2Var2 = (v2) this.f62910c;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                v2Var = v2Var2;
                a aVar322 = new a(null, this.f62914g);
                this.f62910c = v2Var;
                this.f62908a = null;
                this.f62909b = 3;
                obj = v2Var.d(aVar, aVar322, this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            s0 s0VarY = this.f62913f.y();
            this.f62910c = v2Var2;
            this.f62908a = aVar2;
            this.f62909b = 2;
            if (s0VarY.L(this) != coroutineSingletons) {
                v2Var3 = v2Var2;
                aVar = aVar2;
                v2Var = v2Var3;
                a aVar3222 = new a(null, this.f62914g);
                this.f62910c = v2Var;
                this.f62908a = null;
                this.f62909b = 3;
                obj = v2Var.d(aVar, aVar3222, this);
                if (obj != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v2 v2Var, Continuation<? super R> continuation) {
            return ((i) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private static final <R> Object a(u1 u1Var, boolean z10, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) {
        return (u1Var.Q() && u1Var.Z() && u1Var.R()) ? function1.invoke(continuation) : kotlinx.coroutines.i.h((CoroutineContext) e(u1Var, z10, continuation), new a(function1, null), continuation);
    }

    @Deprecated(message = "Use constructor", replaceWith = @ReplaceWith(expression = "CancellationSignal()", imports = {"android.os.CancellationSignal"}))
    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final CancellationSignal b() {
        return new CancellationSignal();
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void c(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        androidx.room.util.d.a(new androidx.sqlite.driver.d(db2));
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void d(@qd.l v3.d db2, @qd.l String tableName) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(tableName, "tableName");
        androidx.room.util.d.b(new androidx.sqlite.driver.d(db2), tableName);
    }

    @qd.m
    public static final Object e(@qd.l u1 u1Var, boolean z10, @qd.l Continuation<? super CoroutineContext> continuation) {
        r2 r2Var = (r2) continuation.getContext().e(r2.f62586b);
        CoroutineContext coroutineContextC = r2Var != null ? r2Var.c() : null;
        if (u1Var.Q()) {
            return coroutineContextC != null ? u1Var.D().P(coroutineContextC) : z10 ? u1Var.L() : u1Var.D();
        }
        CoroutineContext coroutineContextD = u1Var.D();
        if (coroutineContextC == null) {
            coroutineContextC = EmptyCoroutineContext.f108033a;
        }
        return coroutineContextD.P(coroutineContextC);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <R> R f(@qd.l u1 db2, boolean z10, boolean z11, @qd.l Function1<? super u3.c, ? extends R> block) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(block, "block");
        db2.h();
        db2.i();
        CoroutineContext coroutineContext = (CoroutineContext) db2.K().get();
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        return (R) androidx.room.coroutines.t.a(new b(coroutineContext, db2, z11, z10, block, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object g(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        d dVar;
        u1 u1Var2;
        Function1<? super Continuation<? super R>, ? extends Object> function12;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f62873d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f62873d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        d dVar2 = dVar;
        Object objE = dVar2.f62872c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f62873d;
        if (i11 == 0) {
            ResultKt.n(objE);
            if (u1Var.Q()) {
                C0593e c0593e = new C0593e(u1Var, function1, null);
                dVar2.f62873d = 1;
                Object objJ = w1.j(u1Var, c0593e, dVar2);
                if (objJ != coroutineSingletons) {
                    return objJ;
                }
            } else if (u1Var.Q() && u1Var.Z() && u1Var.R()) {
                f fVar = new f(true, false, u1Var, null, function1);
                dVar2.f62873d = 2;
                Object objQ0 = u1Var.q0(false, fVar, dVar2);
                if (objQ0 != coroutineSingletons) {
                    return objQ0;
                }
            } else {
                dVar2.f62870a = u1Var;
                dVar2.f62871b = function1;
                dVar2.f62873d = 3;
                objE = e(u1Var, true, dVar2);
                if (objE != coroutineSingletons) {
                    u1Var2 = u1Var;
                    function12 = function1;
                }
            }
        }
        if (i11 == 1) {
            ResultKt.n(objE);
            return objE;
        }
        if (i11 == 2) {
            ResultKt.n(objE);
            return objE;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objE);
            return objE;
        }
        function12 = (Function1) dVar2.f62871b;
        u1Var2 = (u1) dVar2.f62870a;
        ResultKt.n(objE);
        c cVar = new c(null, u1Var2, function12);
        dVar2.f62870a = null;
        dVar2.f62871b = null;
        dVar2.f62873d = 4;
        Object objH = kotlinx.coroutines.i.h((CoroutineContext) objE, cVar, dVar2);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @qd.m
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <R> Object h(@qd.l u1 u1Var, boolean z10, boolean z11, @qd.l Function1<? super u3.c, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        h hVar;
        u1 u1Var2;
        boolean z12;
        Function1<? super u3.c, ? extends R> function12;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f62907f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f62907f = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        h hVar2 = hVar;
        Object obj = hVar2.f62906e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar2.f62907f;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (u1Var.Q() && u1Var.Z() && u1Var.R()) {
                i iVar = new i(z11, z10, u1Var, null, function1);
                hVar2.f62907f = 1;
                Object objQ0 = u1Var.q0(z10, iVar, hVar2);
                if (objQ0 != coroutineSingletons) {
                    return objQ0;
                }
            } else {
                hVar2.f62902a = u1Var;
                hVar2.f62903b = function1;
                hVar2.f62904c = z10;
                hVar2.f62905d = z11;
                hVar2.f62907f = 2;
                Object objE = e(u1Var, z11, hVar2);
                if (objE != coroutineSingletons) {
                    u1Var2 = u1Var;
                    obj = objE;
                    z12 = z11;
                    function12 = function1;
                }
            }
        }
        if (i11 == 1) {
            ResultKt.n(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return obj;
        }
        boolean z13 = hVar2.f62905d;
        z10 = hVar2.f62904c;
        Function1<? super u3.c, ? extends R> function13 = (Function1) hVar2.f62903b;
        u1 u1Var3 = (u1) hVar2.f62902a;
        ResultKt.n(obj);
        z12 = z13;
        function12 = function13;
        u1Var2 = u1Var3;
        g gVar = new g(null, u1Var2, z10, z12, function12);
        hVar2.f62902a = null;
        hVar2.f62903b = null;
        hVar2.f62907f = 3;
        Object objH = kotlinx.coroutines.i.h((CoroutineContext) obj, gVar, hVar2);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    @Deprecated(message = "This is only used in the generated code and shouldn't be called directly.")
    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final Cursor i(@qd.l u1 db2, @qd.l v3.g sqLiteQuery, boolean z10) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(sqLiteQuery, "sqLiteQuery");
        return j(db2, sqLiteQuery, z10, null);
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final Cursor j(@qd.l u1 db2, @qd.l v3.g sqLiteQuery, boolean z10, @qd.m CancellationSignal cancellationSignal) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(sqLiteQuery, "sqLiteQuery");
        Cursor cursorF0 = db2.f0(sqLiteQuery, cancellationSignal);
        if (!z10 || !(cursorF0 instanceof AbstractWindowedCursor)) {
            return cursorF0;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorF0;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? androidx.room.util.b.a(cursorF0) : cursorF0;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int k(@qd.l File databaseFile) throws IOException {
        Intrinsics.p(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            CloseableKt.a(channel, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(channel, th);
                throw th2;
            }
        }
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final u3.c l(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        return new androidx.sqlite.driver.d(db2);
    }
}