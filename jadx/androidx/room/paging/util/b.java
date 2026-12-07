package androidx.room.paging.util;

import androidx.annotation.c1;
import androidx.paging.w3;
import androidx.paging.y3;
import androidx.room.h2;
import androidx.room.paging.util.b;
import androidx.room.u1;
import androidx.room.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;
import u3.f;

/* JADX INFO: compiled from: RoomPagingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001at\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00012.\u0010\u0010\u001a*\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0087@¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0087@¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\n*\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001b\u001a\u00020\u00018\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/paging/w3$a;", "", "params", "key", "b", "(Landroidx/paging/w3$a;I)I", "itemCount", "c", "(Landroidx/paging/w3$a;II)I", "", "Value", "Landroidx/room/h2;", "sourceQuery", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "convertRows", "Landroidx/paging/w3$b;", "d", "(Landroidx/paging/w3$a;Landroidx/room/h2;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/u1;", "db", "e", "(Landroidx/room/h2;Landroidx/room/u1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/y3;", "a", "(Landroidx/paging/y3;)Ljava/lang/Integer;", "INITIAL_ITEM_COUNT", "I", "room-paging"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/paging/util/RoomPagingUtil")
final /* synthetic */ class b {

    /* JADX INFO: compiled from: RoomPagingUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt", f = "RoomPagingUtil.kt", i = {0, 0, 0}, l = {130}, m = "queryDatabase", n = {"itemCount", "limit", "offset"}, s = {"I$0", "I$1", "I$2"})
    static final class a<Value> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62567c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f62568d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62569e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f62568d = obj;
            this.f62569e |= Integer.MIN_VALUE;
            return b.d(null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.paging.util.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RoomPagingUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)I"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt$queryItemCount$2", f = "RoomPagingUtil.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    static final class C0586b extends SuspendLambda implements Function2<r0, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f62571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h2 f62573d;

        /* JADX INFO: renamed from: androidx.room.paging.util.b$b$a */
        /* JADX INFO: compiled from: RoomPagingUtil.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/v2;", "connection", "", "<anonymous>", "(Landroidx/room/v2;)I"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.paging.util.RoomPagingUtil__RoomPagingUtilKt$queryItemCount$2$1", f = "RoomPagingUtil.kt", i = {}, l = {w.V2}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<v2, Continuation<? super Integer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62575b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String f62576c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h2 f62577d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, h2 h2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62576c = str;
                this.f62577d = h2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int n(h2 h2Var, f fVar) {
                h2Var.e().invoke(fVar);
                if (fVar.y2()) {
                    return fVar.getInt(0);
                }
                return 0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f62576c, this.f62577d, continuation);
                aVar.f62575b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62574a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                v2 v2Var = (v2) this.f62575b;
                String str = this.f62576c;
                final h2 h2Var = this.f62577d;
                Function1 function1 = new Function1() { // from class: androidx.room.paging.util.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Integer.valueOf(b.C0586b.a.n(h2Var, (f) obj2));
                    }
                };
                this.f62574a = 1;
                Object objC = v2Var.c(str, function1, this);
                return objC == coroutineSingletons ? coroutineSingletons : objC;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(v2 v2Var, Continuation<? super Integer> continuation) {
                return ((a) create(v2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0586b(u1 u1Var, String str, h2 h2Var, Continuation<? super C0586b> continuation) {
            super(2, continuation);
            this.f62571b = u1Var;
            this.f62572c = str;
            this.f62573d = h2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0586b(this.f62571b, this.f62572c, this.f62573d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62570a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            u1 u1Var = this.f62571b;
            a aVar = new a(this.f62572c, this.f62573d, null);
            this.f62570a = 1;
            Object objQ0 = u1Var.q0(true, aVar, this);
            return objQ0 == coroutineSingletons ? coroutineSingletons : objQ0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Integer> continuation) {
            return ((C0586b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @m
    @c1({c1.a.LIBRARY_GROUP})
    public static final <Value> Integer a(@l y3<Integer, Value> y3Var) {
        Intrinsics.p(y3Var, "<this>");
        Integer numG = y3Var.g();
        if (numG != null) {
            return Integer.valueOf(Math.max(0, numG.intValue() - (y3Var.h().f59822d / 2)));
        }
        return null;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int b(@l w3.a<Integer> params, int i10) {
        Intrinsics.p(params, "params");
        if (!(params instanceof w3.a.c)) {
            return params.b();
        }
        w3.a.c cVar = (w3.a.c) params;
        return i10 < cVar.b() ? i10 : cVar.b();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int c(@l w3.a<Integer> params, int i10, int i11) {
        Intrinsics.p(params, "params");
        if (params instanceof w3.a.c) {
            w3.a.c cVar = (w3.a.c) params;
            if (i10 < cVar.b()) {
                return 0;
            }
            return i10 - cVar.b();
        }
        if (params instanceof w3.a.C0539a) {
            return i10;
        }
        if (!(params instanceof w3.a.d)) {
            throw new NoWhenBranchMatchedException();
        }
        w3.a.d dVar = (w3.a.d) params;
        return i10 >= i11 - dVar.b() ? Math.max(0, i11 - dVar.b()) : i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    @c1({c1.a.LIBRARY_GROUP})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <Value> Object d(@l w3.a<Integer> aVar, @l h2 h2Var, int i10, @l Function3<? super h2, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3, @l Continuation<? super w3.b<Integer, Value>> continuation) {
        a aVar2;
        int iC;
        int i11;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i12 = aVar2.f62569e;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar2.f62569e = i12 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        }
        Object objR = aVar2.f62568d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar2.f62569e;
        if (i13 == 0) {
            ResultKt.n(objR);
            Integer num = (Integer) aVar.a();
            int iIntValue = num != null ? num.intValue() : 0;
            int iB = b(aVar, iIntValue);
            iC = c(aVar, iIntValue, i10);
            int i14 = iB + iC > i10 ? i10 - iC : iB;
            h2 h2Var2 = new h2("SELECT * FROM ( " + h2Var.f() + " ) LIMIT " + iB + " OFFSET " + iC, h2Var.e());
            Integer num2 = new Integer(i14);
            aVar2.f62565a = i10;
            aVar2.f62566b = iB;
            aVar2.f62567c = iC;
            aVar2.f62569e = 1;
            objR = function3.r(h2Var2, num2, aVar2);
            if (objR == coroutineSingletons) {
                return coroutineSingletons;
            }
            i11 = iB;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iC = aVar2.f62567c;
            i11 = aVar2.f62566b;
            i10 = aVar2.f62565a;
            ResultKt.n(objR);
        }
        int i15 = iC;
        List list = (List) objR;
        int size = list.size() + i15;
        Integer num3 = null;
        Integer num4 = (list.isEmpty() || list.size() < i11 || size >= i10) ? null : new Integer(size);
        if (i15 > 0 && !list.isEmpty()) {
            num3 = new Integer(i15);
        }
        return new w3.b.c(list, num3, num4, i15, Math.max(0, i10 - size));
    }

    @m
    @c1({c1.a.LIBRARY_GROUP})
    public static final Object e(@l h2 h2Var, @l u1 u1Var, @l Continuation<? super Integer> continuation) {
        return i.h(u1Var.w().getCoroutineContext(), new C0586b(u1Var, "SELECT COUNT(*) FROM ( " + h2Var.f() + " )", h2Var, null), continuation);
    }
}