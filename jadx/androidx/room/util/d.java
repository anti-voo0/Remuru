package androidx.room.util;

import android.database.SQLException;
import androidx.annotation.c1;
import androidx.room.b1;
import androidx.room.s0;
import androidx.room.u1;
import androidx.room.u2;
import androidx.room.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DBUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aP\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022$\b\u0004\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0080H¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"R", "Landroidx/room/u1;", "", "isReadOnly", "inTransaction", "Lkotlin/Function2;", "Landroidx/room/b1;", "Lkotlin/coroutines/Continuation;", "", "block", "c", "(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu3/c;", "connection", "", "a", "(Lu3/c;)V", "db", "", "tableName", "b", "(Lu3/c;Ljava/lang/String;)V", "Lu3/f;", "stmt", "e", "(Lu3/f;)Ljava/lang/String;", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
@SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1869#2,2:172\n*S KotlinDebug\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n109#1:172,2\n*E\n"})
final /* synthetic */ class d {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/v2;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2", f = "DBUtil.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, org.objectweb.asm.w.f117752x, 60, 65}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n*L\n1#1,171:1\n*E\n"})
    public static final class a<R> extends SuspendLambda implements Function2<v2, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f62837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f62838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u1 f62839f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<b1, Continuation<? super R>, Object> f62840g;

        /* JADX INFO: renamed from: androidx.room.util.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DBUtil.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/u2;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2$result$1", f = "DBUtil.kt", i = {}, l = {org.objectweb.asm.w.f117752x}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0590a extends SuspendLambda implements Function2<u2<R>, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62841a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f62842b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<b1, Continuation<? super R>, Object> f62843c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0590a(Function2<? super b1, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super C0590a> continuation) {
                super(2, continuation);
                this.f62843c = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0590a c0590a = new C0590a(this.f62843c, continuation);
                c0590a.f62842b = obj;
                return c0590a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62841a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                u2 u2Var = (u2) this.f62842b;
                Function2<b1, Continuation<? super R>, Object> function2 = this.f62843c;
                this.f62841a = 1;
                Object objInvoke = function2.invoke(u2Var, this);
                return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(u2<R> u2Var, Continuation<? super R> continuation) {
                return ((C0590a) create(u2Var, continuation)).invokeSuspend(Unit.f107790a);
            }

            public final Object l(Object obj) {
                return this.f62843c.invoke((u2) this.f62842b, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z10, boolean z11, u1 u1Var, Function2<? super b1, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62837d = z10;
            this.f62838e = z11;
            this.f62839f = u1Var;
            this.f62840g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f62837d, this.f62838e, this.f62839f, this.f62840g, continuation);
            aVar.f62836c = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
        
            if (r9.L(r8) == r0) goto L51;
         */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[PHI: r1 r9
          0x00a6: PHI (r1v11 androidx.room.v2) = (r1v8 androidx.room.v2), (r1v18 androidx.room.v2) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]
          0x00a6: PHI (r9v13 java.lang.Object) = (r9v12 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a3, B:14:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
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
            int i10 = this.f62835b;
            if (i10 == 0) {
                ResultKt.n(obj);
                v2 v2Var3 = (v2) this.f62836c;
                if (this.f62837d) {
                    boolean z10 = this.f62838e;
                    aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
                    if (z10) {
                        v2Var = v2Var3;
                        C0590a c0590a = new C0590a(this.f62840g, null);
                        this.f62836c = v2Var;
                        this.f62834a = null;
                        this.f62835b = 3;
                        obj = v2Var.d(aVar, c0590a, this);
                        if (obj != coroutineSingletons) {
                        }
                    } else {
                        this.f62836c = v2Var3;
                        this.f62834a = aVar;
                        this.f62835b = 1;
                        Object objE = v2Var3.e(this);
                        if (objE != coroutineSingletons) {
                            v2.a aVar3 = aVar;
                            v2Var2 = v2Var3;
                            obj = objE;
                            aVar2 = aVar3;
                        }
                    }
                } else {
                    Function2<b1, Continuation<? super R>, Object> function2 = this.f62840g;
                    this.f62835b = 5;
                    Object objInvoke = function2.invoke(v2Var3, this);
                    if (objInvoke != coroutineSingletons) {
                        return objInvoke;
                    }
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    aVar2 = (v2.a) this.f62834a;
                    v2Var2 = (v2) this.f62836c;
                    ResultKt.n(obj);
                    v2 v2Var4 = v2Var2;
                    aVar = aVar2;
                    v2Var = v2Var4;
                    C0590a c0590a2 = new C0590a(this.f62840g, null);
                    this.f62836c = v2Var;
                    this.f62834a = null;
                    this.f62835b = 3;
                    obj = v2Var.d(aVar, c0590a2, this);
                    if (obj != coroutineSingletons) {
                        if (!this.f62838e) {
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
                    obj2 = this.f62836c;
                    ResultKt.n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        this.f62839f.y().E();
                    }
                    return obj2;
                }
                v2Var = (v2) this.f62836c;
                ResultKt.n(obj);
                if (!this.f62838e) {
                    return obj;
                }
                this.f62836c = obj;
                this.f62835b = 4;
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
            aVar2 = (v2.a) this.f62834a;
            v2Var2 = (v2) this.f62836c;
            ResultKt.n(obj);
            if (!((Boolean) obj).booleanValue()) {
                s0 s0VarY = this.f62839f.y();
                this.f62836c = v2Var2;
                this.f62834a = aVar2;
                this.f62835b = 2;
            }
            v2 v2Var42 = v2Var2;
            aVar = aVar2;
            v2Var = v2Var42;
            C0590a c0590a22 = new C0590a(this.f62840g, null);
            this.f62836c = v2Var;
            this.f62834a = null;
            this.f62835b = 3;
            obj = v2Var.d(aVar, c0590a22, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(v2 v2Var, Continuation<? super R> continuation) {
            return ((a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
        }

        public final Object l(Object obj) throws Throwable {
            v2 v2Var = (v2) this.f62836c;
            if (!this.f62837d) {
                return this.f62840g.invoke(v2Var, this);
            }
            boolean z10 = this.f62838e;
            v2.a aVar = z10 ? v2.a.DEFERRED : v2.a.IMMEDIATE;
            if (!z10 && !((Boolean) v2Var.e(this)).booleanValue()) {
                this.f62839f.y().L(this);
            }
            Object objD = v2Var.d(aVar, new C0590a(this.f62840g, null), this);
            if (!this.f62838e && !((Boolean) v2Var.e(this)).booleanValue()) {
                this.f62839f.y().E();
            }
            return objD;
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void a(@qd.l u3.c connection) {
        Intrinsics.p(connection, "connection");
        List listJ = CollectionsKt.j();
        u3.f fVarF2 = connection.F2("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (fVarF2.y2()) {
            try {
                ((ListBuilder) listJ).add(fVarF2.r4(0));
            } finally {
            }
        }
        Unit unit = Unit.f107790a;
        androidx.activity.c1.a(fVarF2);
        ListIterator listIterator = ((ListBuilder) CollectionsKt.b(listJ)).listIterator(0);
        while (listIterator.hasNext()) {
            String str = (String) listIterator.next();
            if (StringsKt.J2(str, "room_fts_content_sync_", false, 2, null)) {
                u3.b.a(connection, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void b(@qd.l u3.c db2, @qd.l String tableName) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(tableName, "tableName");
        u3.f fVarF2 = db2.F2("PRAGMA foreign_key_check(`" + tableName + "`)");
        try {
            if (fVarF2.y2()) {
                throw new SQLException(e(fVarF2));
            }
            Unit unit = Unit.f107790a;
            androidx.activity.c1.a(fVarF2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.c(fVarF2, th);
                throw th2;
            }
        }
    }

    @qd.m
    public static final <R> Object c(@qd.l u1 u1Var, boolean z10, boolean z11, @qd.l Function2<? super b1, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return u1Var.q0(z10, new a(z11, z10, u1Var, function2, null), continuation);
    }

    private static final <R> Object d(u1 u1Var, boolean z10, boolean z11, Function2<? super b1, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        return u1Var.q0(z10, new a(z11, z10, u1Var, function2, null), continuation);
    }

    private static final String e(u3.f fVar) {
        StringBuilder sb2 = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        do {
            if (i10 == 0) {
                sb2.append("Foreign key violation(s) detected in '");
                sb2.append(fVar.r4(0));
                sb2.append("'.\n");
            }
            String strR4 = fVar.r4(3);
            if (!linkedHashMap.containsKey(strR4)) {
                linkedHashMap.put(strR4, fVar.r4(2));
            }
            i10++;
        } while (fVar.y2());
        sb2.append("Number of different violations discovered: ");
        sb2.append(linkedHashMap.keySet().size());
        sb2.append("\nNumber of rows in violation: ");
        sb2.append(i10);
        sb2.append("\nViolation(s) detected in the following constraint(s):\n");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            androidx.constraintlayout.core.dsl.p.a(sb2, "\tParent Table = ", (String) entry.getValue(), ", Foreign Key Constraint Index = ", (String) entry.getKey());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}