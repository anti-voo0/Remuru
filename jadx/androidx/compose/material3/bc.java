package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/bc;", "Landroidx/compose/material3/am;", "<init>", "()V", "Landroidx/compose/material3/bm;", "", "a", "(Landroidx/compose/material3/bm;Landroidx/compose/runtime/h0;I)V", "", "isCollapsed", "modalExpanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1263:1\n1282#2,6:1264\n1282#2,6:1271\n1282#2,6:1277\n1282#2,6:1283\n1282#2,6:1289\n1282#2,6:1295\n1282#2,6:1301\n1282#2,6:1307\n1282#2,3:1361\n1285#2,3:1365\n1282#2,6:1368\n1282#2,6:1374\n1282#2,6:1380\n1282#2,6:1386\n1282#2,6:1392\n1282#2,6:1398\n75#3:1270\n70#4:1313\n67#4,9:1314\n77#4:1353\n79#5,6:1323\n86#5,3:1338\n89#5,2:1347\n93#5:1352\n347#6,9:1329\n356#6,3:1349\n4206#7,6:1341\n607#8:1354\n604#8,6:1355\n605#9:1364\n85#10:1404\n85#10:1405\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride\n*L\n508#1:1264,6\n514#1:1271,6\n527#1:1277,6\n528#1:1283,6\n529#1:1289,6\n536#1:1295,6\n558#1:1301,6\n560#1:1307,6\n584#1:1361,3\n584#1:1365,3\n585#1:1368,6\n586#1:1374,6\n588#1:1380,6\n592#1:1386,6\n593#1:1392,6\n596#1:1398,6\n510#1:1270\n579#1:1313\n579#1:1314,9\n579#1:1353\n579#1:1323,6\n579#1:1338,3\n579#1:1347,2\n579#1:1352\n579#1:1329,9\n579#1:1349,3\n579#1:1341,6\n584#1:1354\n584#1:1355,6\n584#1:1364\n527#1:1404\n528#1:1405\n*E\n"})
public final class bc implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final bc f20512a = new bc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f20513b = 0;

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$1$1", f = "WideNavigationRail.kt", i = {0}, l = {561}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f20514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f20516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<Boolean> f20517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ hm f20518e;

        /* JADX INFO: renamed from: androidx.compose.material3.bc$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WideNavigationRail.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$1$1$1", f = "WideNavigationRail.kt", i = {}, l = {565, 567}, m = "invokeSuspend", n = {}, s = {})
        static final class C0154a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f20519a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f20520b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ hm f20521c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0154a(boolean z10, hm hmVar, Continuation<? super C0154a> continuation) {
                super(2, continuation);
                this.f20520b = z10;
                this.f20521c = hmVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0154a(this.f20520b, this.f20521c, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
            
                if (r5.e(r4) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
            
                if (r5.g(r4) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f20519a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    if (this.f20520b) {
                        hm hmVar = this.f20521c;
                        this.f20519a = 1;
                    } else {
                        hm hmVar2 = this.f20521c;
                        this.f20519a = 2;
                    }
                } else {
                    if (i10 != 1 && i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0154a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlinx.coroutines.channels.p<Boolean> pVar, hm hmVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20517d = pVar;
            this.f20518e = hmVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f20517d, this.f20518e, continuation);
            aVar.f20516c = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:12:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r<Boolean> it;
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20515b;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f20516c;
                it = this.f20517d.iterator();
                r0Var = r0Var2;
                this.f20516c = r0Var;
                this.f20514a = it;
                this.f20515b = 1;
                obj = it.c(this);
                if (obj == coroutineSingletons) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f20514a;
                r0Var = (kotlinx.coroutines.r0) this.f20516c;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    boolean zBooleanValue = it.next().booleanValue();
                    Boolean bool = (Boolean) kotlinx.coroutines.channels.t.h(this.f20517d.B());
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                    kotlinx.coroutines.k.f(r0Var, null, null, new C0154a(zBooleanValue, this.f20518e, null), 3, null);
                    this.f20516c = r0Var;
                    this.f20514a = it;
                    this.f20515b = 1;
                    obj = it.c(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$4$1$1", f = "WideNavigationRail.kt", i = {}, l = {592}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ bm f20523b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(bm bmVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f20523b = bmVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f20523b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20522a;
            if (i10 == 0) {
                ResultKt.n(obj);
                rb0 rb0VarK = this.f20523b.k();
                this.f20522a = 1;
                if (rb0VarK.g(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$5$1$1", f = "WideNavigationRail.kt", i = {}, l = {594}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f20525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f20526c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, float f10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f20525b = cVar;
            this.f20526c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f20525b, this.f20526c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20524a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f20525b;
                Float f10 = new Float(this.f20526c);
                this.f20524a = 1;
                if (cVar.C(f10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$6$1$1", f = "WideNavigationRail.kt", i = {}, l = {597}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f20528b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f20528b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f20528b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20527a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f20528b;
                Float f10 = new Float(0.0f);
                this.f20527a = 1;
                if (androidx.compose.animation.core.c.i(cVar, f10, null, null, null, this, 14, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1263:1\n70#2:1264\n67#2,9:1265\n77#2:1304\n79#3,6:1274\n86#3,3:1289\n89#3,2:1298\n93#3:1303\n347#4,9:1280\n356#4,3:1300\n4206#5,6:1292\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7\n*L\n601#1:1264\n601#1:1265,9\n601#1:1304\n601#1:1274,6\n601#1:1289,3\n601#1:1298,2\n601#1:1303\n601#1:1280,9\n601#1:1300,3\n601#1:1292,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ bm f20529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ hm f20530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f20531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f20532d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ws f20533e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<Float, Continuation<? super Unit>, Object> f20534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20535g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Boolean> f20536h;

        /* JADX INFO: compiled from: WideNavigationRail.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1263:1\n70#2:1264\n67#2,9:1265\n77#2:1304\n79#3,6:1274\n86#3,3:1289\n89#3,2:1298\n93#3:1303\n347#4,9:1280\n356#4,3:1300\n4206#5,6:1292\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$7$1$1\n*L\n627#1:1264\n627#1:1265,9\n627#1:1304\n627#1:1274,6\n627#1:1289,3\n627#1:1298,2\n627#1:1303\n627#1:1280,9\n627#1:1300,3\n627#1:1292,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ bm f20537a;

            a(bm bmVar) {
                this.f20537a = bmVar;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(208840989, i10, -1, "androidx.compose.material3.DefaultModalWideNavigationRailOverride.ModalWideNavigationRail.<anonymous>.<anonymous>.<anonymous> (WideNavigationRail.kt:626)");
                }
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, 0.0f, this.f20537a.e(), 0.0f, 0.0f, 13, null);
                bm bmVar = this.f20537a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2H = bmVar.h();
                if (function2H == null) {
                    h0Var.N(-1627801290);
                } else {
                    h0Var.N(-2130719701);
                    function2H.invoke(h0Var, 0);
                }
                h0Var.J();
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(bm bmVar, hm hmVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, ws wsVar, Function2<? super Float, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.d9<Boolean> d9Var) {
            this.f20529a = bmVar;
            this.f20530b = hmVar;
            this.f20531c = function1;
            this.f20532d = cVar;
            this.f20533e = wsVar;
            this.f20534f = function2;
            this.f20535g = function22;
            this.f20536h = d9Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1345045690, i10, -1, "androidx.compose.material3.DefaultModalWideNavigationRailOverride.ModalWideNavigationRail.<anonymous> (WideNavigationRail.kt:600)");
            }
            androidx.compose.ui.g0 g0VarR = androidx.compose.foundation.layout.ac.r(androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null));
            bm bmVar = this.f20529a;
            hm hmVar = this.f20530b;
            Function1<Continuation<? super Unit>, Object> function1 = this.f20531c;
            androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f20532d;
            ws wsVar = this.f20533e;
            Function2<Float, Continuation<? super Unit>, Object> function2 = this.f20534f;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f20535g;
            androidx.compose.runtime.d9<Boolean> d9Var = this.f20536h;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarR);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            jb0.z(bmVar.c().g(), function1, bmVar.j() ? hmVar.c() != yb0.Collapsed : bc.q(d9Var), h0Var, 0);
            jb0.s(bmVar.j() || bc.q(d9Var), bmVar.j(), cVar, wsVar, function2, bmVar.i(), hmVar, bmVar.c(), bmVar.g(), jb0.f23807g, androidx.compose.runtime.internal.a0.e(208840989, true, new a(bmVar), h0Var, 54), bmVar.l(), bmVar.j(), bmVar.a(), function22, h0Var, (androidx.compose.animation.core.c.f6461o << 6) | 805309440, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$animateToDismiss$1$1", f = "WideNavigationRail.kt", i = {}, l = {531, 533}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ bm f20539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ hm f20540c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(bm bmVar, hm hmVar, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f20539b = bmVar;
            this.f20540c = hmVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(this.f20539b, this.f20540c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            if (r5.g(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20538a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f20539b.j()) {
                    hm hmVar = this.f20540c;
                    this.f20538a = 1;
                    if (hmVar.g(this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
            }
            rb0 rb0VarK = this.f20539b.k();
            this.f20538a = 2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((f) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.DefaultModalWideNavigationRailOverride$ModalWideNavigationRail$settleToDismiss$1$1", f = "WideNavigationRail.kt", i = {}, l = {538, 539}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f20542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ bm f20543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ hm f20544d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(bm bmVar, hm hmVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f20543c = bmVar;
            this.f20544d = hmVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f20543c, this.f20544d, continuation);
            gVar.f20542b = ((Number) obj).floatValue();
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f10, Continuation<? super Unit> continuation) {
            return j(f10.floatValue(), continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
        
            if (r5.g(r4) == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20541a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f20542b;
                if (this.f20543c.j()) {
                    hm hmVar = this.f20544d;
                    this.f20541a = 1;
                    if (hmVar.t(f10, this) != coroutineSingletons) {
                        if (!xb0.b(this.f20544d.c())) {
                        }
                    }
                    return coroutineSingletons;
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            if (!xb0.b(this.f20544d.c())) {
                rb0 rb0VarK = this.f20543c.k();
                this.f20541a = 2;
            }
            return Unit.f107790a;
        }

        public final Object j(float f10, Continuation<? super Unit> continuation) {
            return ((g) create(Float.valueOf(f10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private bc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(kotlinx.coroutines.channels.p pVar, bm bmVar) {
        pVar.n(Boolean.valueOf(xb0.b(bmVar.k().c())));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(kotlinx.coroutines.r0 r0Var, bm bmVar) {
        kotlinx.coroutines.k.f(r0Var, null, null, new b(bmVar, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(kotlinx.coroutines.r0 r0Var, androidx.compose.animation.core.c cVar, float f10) {
        kotlinx.coroutines.k.f(r0Var, null, null, new c(cVar, f10, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(kotlinx.coroutines.r0 r0Var, androidx.compose.animation.core.c cVar) {
        kotlinx.coroutines.k.f(r0Var, null, null, new d(cVar, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(bc bcVar, bm bmVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        bcVar.a(bmVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue() == 0.0f;
    }

    private static final boolean o(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue() >= 0.3f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.lang.Throwable, kotlin.coroutines.Continuation, kotlin.jvm.functions.Function1, kotlinx.coroutines.channels.j] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.compose.material3.am
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final bm bmVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final bm bmVar2;
        Function2<androidx.compose.runtime.h0, Integer, Unit> function2D;
        int i12;
        ?? r42;
        boolean z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1751235721);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(bmVar) : h0VarA0.t0(bmVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        boolean z11 = false;
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1751235721, i11, -1, "androidx.compose.material3.DefaultModalWideNavigationRailOverride.ModalWideNavigationRail (WideNavigationRail.kt:503)");
            }
            if (bmVar.j()) {
                h0VarA0.N(95781714);
                h0VarA0.J();
                function2D = bmVar.d();
            } else {
                h0VarA0.N(95826602);
                boolean zM = h0VarA0.M(bmVar.d());
                Object objR0 = h0VarA0.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = androidx.compose.runtime.t4.q(bmVar.d());
                    h0VarA0.h0(objR0);
                }
                function2D = (Function2) objR0;
                h0VarA0.J();
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = function2D;
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0VarA0, 6);
            boolean zM2 = h0VarA0.M(bmVar.k());
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new hm(bmVar.k(), eVar, z0VarB);
                h0VarA0.h0(objR02);
            }
            hm hmVar = (hm) objR02;
            final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(!xb0.b(bmVar.k().c()) ? 0.0f : 1.0f, jm.b(c0.h1.DefaultEffects, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
            Object objR03 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR03 == aVar.a()) {
                objR03 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.ub
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(bc.n(d9VarF));
                    }
                });
                h0VarA0.h0(objR03);
            }
            androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR03;
            Object objR04 = h0VarA0.r0();
            if (objR04 == aVar.a()) {
                objR04 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.vb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(bc.p(d9VarF));
                    }
                });
                h0VarA0.h0(objR04);
            }
            androidx.compose.runtime.d9 d9Var2 = (androidx.compose.runtime.d9) objR04;
            int i13 = i11 & 14;
            boolean zT0 = (i13 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(bmVar))) | h0VarA0.t0(hmVar);
            Object objR05 = h0VarA0.r0();
            if (zT0 || objR05 == aVar.a()) {
                objR05 = new f(bmVar, hmVar, null);
                h0VarA0.h0(objR05);
            }
            Function1 function1 = (Function1) objR05;
            boolean zT02 = (i13 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(bmVar))) | h0VarA0.t0(hmVar);
            Object objR06 = h0VarA0.r0();
            if (zT02 || objR06 == aVar.a()) {
                objR06 = new g(bmVar, hmVar, null);
                h0VarA0.h0(objR06);
            }
            Function2 function22 = (Function2) objR06;
            if (bmVar.j() || !o(d9Var)) {
                i12 = i13;
                r42 = 0;
                h0VarA0.N(97788313);
                h0VarA0.J();
            } else {
                h0VarA0.N(97400069);
                r42 = 0;
                i12 = i13;
                jb0.L(bmVar.i(), false, false, bmVar.c(), bmVar.b(), bmVar.h(), bmVar.l(), bmVar.a(), function2, h0VarA0, 432);
                h0VarA0 = h0VarA0;
                h0VarA0.J();
            }
            Object objR07 = h0VarA0.r0();
            if (objR07 == aVar.a()) {
                objR07 = kotlinx.coroutines.channels.s.d(-1, r42, r42, 6, r42);
                h0VarA0.h0(objR07);
            }
            final kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR07;
            if (bmVar.j()) {
                h0VarA0.N(97908438);
                boolean zT03 = h0VarA0.t0(pVar) | h0VarA0.t0(hmVar);
                Object objR08 = h0VarA0.r0();
                if (zT03 || objR08 == aVar.a()) {
                    objR08 = new a(pVar, hmVar, r42);
                    h0VarA0.h0(objR08);
                }
                androidx.compose.runtime.y1.i(pVar, (Function2) objR08, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(98341849);
                h0VarA0.J();
            }
            if (o(d9Var)) {
                bmVar2 = bmVar;
                h0VarA0.N(101334713);
                h0VarA0.J();
            } else {
                h0VarA0.N(98512256);
                if (bmVar.j()) {
                    z10 = true;
                    h0VarA0.N(98809081);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(98472731);
                    androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.y.c(androidx.compose.ui.g0.O, bmVar.c().c(), bmVar.b());
                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
                    g.a aVar2 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                    if (h0VarA0.b0() == null) {
                        androidx.compose.runtime.a0.r();
                        throw r42;
                    }
                    h0VarA0.A();
                    if (h0VarA0.Y()) {
                        h0VarA0.z0(function0B);
                    } else {
                        h0VarA0.v();
                    }
                    Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                    z10 = true;
                    androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.d(androidx.compose.foundation.layout.u9.D(bmVar.i(), jb0.f23805e, 0.0f, 2, r42), 0.0f, 1, r42), h0VarA0, 0);
                    h0VarA0.y();
                    h0VarA0.J();
                }
                Object objR09 = h0VarA0.r0();
                if (objR09 == aVar.a()) {
                    objR09 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR09);
                }
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR09;
                Object objR010 = h0VarA0.r0();
                if (objR010 == aVar.a()) {
                    objR010 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, r42);
                    h0VarA0.h0(objR010);
                }
                final androidx.compose.animation.core.c cVar = (androidx.compose.animation.core.c) objR010;
                Object objR011 = h0VarA0.r0();
                if (objR011 == aVar.a()) {
                    objR011 = new ws();
                    h0VarA0.h0(objR011);
                }
                ws wsVar = (ws) objR011;
                int i14 = i12;
                boolean zT04 = h0VarA0.t0(pVar) | ((i14 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(bmVar))) ? z10 : false);
                Object objR012 = h0VarA0.r0();
                if (zT04 || objR012 == aVar.a()) {
                    objR012 = new Function0() { // from class: androidx.compose.material3.wb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return bc.i(pVar, bmVar);
                        }
                    };
                    h0VarA0.h0(objR012);
                }
                androidx.compose.runtime.y1.m((Function0) objR012, h0VarA0, 0);
                cm cmVarF = bmVar.f();
                boolean zT05 = h0VarA0.t0(r0Var);
                if (i14 == 4 || ((i11 & 8) != 0 && h0VarA0.t0(bmVar))) {
                    z11 = z10;
                }
                boolean z12 = zT05 | z11;
                Object objR013 = h0VarA0.r0();
                if (z12 || objR013 == aVar.a()) {
                    objR013 = new Function0() { // from class: androidx.compose.material3.xb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return bc.j(r0Var, bmVar);
                        }
                    };
                    h0VarA0.h0(objR013);
                }
                Function0 function0 = (Function0) objR013;
                boolean zT06 = h0VarA0.t0(r0Var) | h0VarA0.t0(cVar);
                Object objR014 = h0VarA0.r0();
                if (zT06 || objR014 == aVar.a()) {
                    objR014 = new Function1() { // from class: androidx.compose.material3.yb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return bc.k(r0Var, cVar, ((Float) obj).floatValue());
                        }
                    };
                    h0VarA0.h0(objR014);
                }
                Function1 function12 = (Function1) objR014;
                boolean zT07 = h0VarA0.t0(r0Var) | h0VarA0.t0(cVar);
                Object objR015 = h0VarA0.r0();
                if (zT07 || objR015 == aVar.a()) {
                    objR015 = new Function0() { // from class: androidx.compose.material3.zb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return bc.l(r0Var, cVar);
                        }
                    };
                    h0VarA0.h0(objR015);
                }
                e eVar2 = new e(bmVar, hmVar, function1, cVar, wsVar, function22, function2, d9Var2);
                bmVar2 = bmVar;
                ec0.e(function0, cmVarF, function12, (Function0) objR015, wsVar, androidx.compose.runtime.internal.a0.e(1345045690, z10, eVar2, h0VarA0, 54), h0VarA0, 221184);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            bmVar2 = bmVar;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ac
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bc.m(this.f20239a, bmVar2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}