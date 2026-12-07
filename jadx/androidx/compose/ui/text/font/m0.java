package androidx.compose.ui.text.font;

import androidx.collection.s2;
import androidx.compose.ui.text.font.v1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.w3;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0018B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJI\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/font/m0;", "Landroidx/compose/ui/text/font/i0;", "Landroidx/compose/ui/text/font/o;", "asyncTypefaceCache", "Lkotlin/coroutines/CoroutineContext;", "injectedContext", "<init>", "(Landroidx/compose/ui/text/font/o;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/compose/ui/text/font/y;", "family", "Landroidx/compose/ui/text/font/d1;", "resourceLoader", "", "f", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/d1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/s1;", "typefaceRequest", "platformFontLoader", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/v1$b;", "onAsyncCompletion", "", "createDefaultTypeface", "Landroidx/compose/ui/text/font/v1;", "a", "(Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/v1;", "Landroidx/compose/ui/text/font/o;", "Lkotlinx/coroutines/r0;", "b", "Lkotlinx/coroutines/r0;", "asyncLoadScope", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,444:1\n251#2,2:445\n35#2,5:447\n253#2:452\n483#2,3:453\n35#2,3:456\n486#2,3:459\n39#2:462\n489#2:463\n35#2,5:464\n46#3,4:469\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter\n*L\n71#1:445,2\n71#1:447,5\n71#1:452\n74#1:453,3\n74#1:456,3\n74#1:459,3\n74#1:462\n74#1:463\n78#1:464,5\n165#1:469,4\n*E\n"})
public final class m0 implements i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36427d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o f36430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private kotlinx.coroutines.r0 f36431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f36426c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final p0 f36428e = new p0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.n0 f36429f = new d((CoroutineContext.Key<?>) kotlinx.coroutines.n0.Y1);

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/font/m0$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/p0;", "fontMatcher", "Landroidx/compose/ui/text/font/p0;", "b", "()Landroidx/compose/ui/text/font/p0;", "Lkotlinx/coroutines/n0;", "DropExceptionHandler", "Lkotlinx/coroutines/n0;", "a", "()Lkotlinx/coroutines/n0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final kotlinx.coroutines.n0 a() {
            return m0.f36429f;
        }

        @qd.l
        public final p0 b() {
            return m0.f36428e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,444:1\n483#2,3:445\n35#2,3:448\n486#2,3:451\n39#2:454\n489#2:455\n151#2,2:456\n35#2,5:458\n153#2:463\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter$preload$3\n*L\n106#1:445,3\n106#1:448,3\n106#1:451,3\n106#1:454\n106#1:455\n107#1:456,2\n107#1:458,5\n107#1:463\n*E\n"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f36433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<x> f36434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m0 f36435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d1 f36436e;

        /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Object>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f36437a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m0 f36438b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x f36439c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d1 f36440d;

            /* JADX INFO: renamed from: androidx.compose.ui.text.font.m0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {org.objectweb.asm.w.X1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0283a extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f36441a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x f36442b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ d1 f36443c;

                /* JADX INFO: renamed from: androidx.compose.ui.text.font.m0$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$preload$3$2$1$1$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {org.objectweb.asm.w.Y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0284a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Object>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f36444a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ d1 f36445b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ x f36446c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0284a(d1 d1Var, x xVar, Continuation<? super C0284a> continuation) {
                        super(2, continuation);
                        this.f36445b = d1Var;
                        this.f36446c = xVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0284a(this.f36445b, this.f36446c, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f36444a;
                        if (i10 != 0) {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            return obj;
                        }
                        ResultKt.n(obj);
                        d1 d1Var = this.f36445b;
                        x xVar = this.f36446c;
                        this.f36444a = 1;
                        Object objB = d1Var.b(xVar, this);
                        return objB == coroutineSingletons ? coroutineSingletons : objB;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<Object> continuation) {
                        return ((C0284a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0283a(x xVar, d1 d1Var, Continuation<? super C0283a> continuation) {
                    super(1, continuation);
                    this.f36442b = xVar;
                    this.f36443c = d1Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new C0283a(this.f36442b, this.f36443c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f36441a;
                    try {
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            C0284a c0284a = new C0284a(this.f36443c, this.f36442b, null);
                            this.f36441a = 1;
                            obj = w3.c(15000L, c0284a, this);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                        if (obj != null) {
                            return obj;
                        }
                        throw new IllegalStateException("Unable to load font " + this.f36442b);
                    } catch (Exception e10) {
                        throw new IllegalStateException("Unable to load font " + this.f36442b, e10);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Continuation<Object> continuation) {
                    return ((C0283a) create(continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m0 m0Var, x xVar, d1 d1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f36438b = m0Var;
                this.f36439c = xVar;
                this.f36440d = d1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f36438b, this.f36439c, this.f36440d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f36437a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                o oVar = this.f36438b.f36430a;
                x xVar = this.f36439c;
                d1 d1Var = this.f36440d;
                C0283a c0283a = new C0283a(xVar, d1Var, null);
                this.f36437a = 1;
                Object objG = oVar.g(xVar, d1Var, true, c0283a, this);
                return objG == coroutineSingletons ? coroutineSingletons : objG;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<Object> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<x> list, m0 m0Var, d1 d1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f36434c = list;
            this.f36435d = m0Var;
            this.f36436e = d1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f36434c, this.f36435d, this.f36436e, continuation);
            bVar.f36433b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36432a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f36433b;
                List<x> list = this.f36434c;
                s2 s2Var = new s2(list.size());
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    x xVar = list.get(i11);
                    if (s2Var.C(xVar)) {
                        arrayList.add(xVar);
                    }
                }
                m0 m0Var = this.f36435d;
                d1 d1Var = this.f36436e;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size2 = arrayList.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    arrayList2.add(kotlinx.coroutines.k.b(r0Var, null, null, new a(m0Var, (x) arrayList.get(i12), d1Var, null), 3, null));
                }
                this.f36432a = 1;
                if (kotlinx.coroutines.f.c(arrayList2, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$resolve$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {org.objectweb.asm.w.T2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f36447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f36448b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f36448b = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f36448b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36447a;
            if (i10 == 0) {
                ResultKt.n(obj);
                n nVar = this.f36448b;
                this.f36447a = 1;
                if (nVar.z(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/o0$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter\n*L\n1#1,48:1\n168#2:49\n*E\n"})
    public static final class d extends AbstractCoroutineContextElement implements kotlinx.coroutines.n0 {
        public d(n0.b bVar) {
            super(bVar);
        }

        @Override // kotlinx.coroutines.n0
        public void L(CoroutineContext coroutineContext, Throwable th) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m0() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static Unit b(s1 s1Var) {
        return Unit.f107790a;
    }

    private static final Unit g(s1 s1Var) {
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.text.font.i0
    @qd.m
    public v1 a(@qd.l s1 s1Var, @qd.l d1 d1Var, @qd.l Function1<? super v1.b, Unit> function1, @qd.l Function1<? super s1, ? extends Object> function12) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!(s1Var.h() instanceof k0)) {
            return null;
        }
        Pair pairB = n0.b(f36428e.e(((k0) s1Var.h()).x(), s1Var.k(), s1Var.i()), s1Var, this.f36430a, d1Var, function12);
        List list = (List) pairB.a();
        Object objB = pairB.b();
        if (list == null) {
            return new v1.b(objB, false, 2, defaultConstructorMarker);
        }
        n nVar = new n(list, objB, s1Var, this.f36430a, function1, d1Var);
        kotlinx.coroutines.k.f(this.f36431b, null, kotlinx.coroutines.t0.UNDISPATCHED, new c(nVar, null), 1, null);
        return new v1.a(nVar);
    }

    @qd.m
    public final Object f(@qd.l y yVar, @qd.l d1 d1Var, @qd.l Continuation<? super Unit> continuation) {
        y yVar2 = yVar;
        if (!(yVar2 instanceof k0)) {
            return Unit.f107790a;
        }
        k0 k0Var = (k0) yVar2;
        List<x> listX = k0Var.x();
        List<x> listX2 = k0Var.x();
        ArrayList arrayList = new ArrayList(listX2.size());
        int size = listX2.size();
        for (int i10 = 0; i10 < size; i10++) {
            x xVar = listX2.get(i10);
            int iC = xVar.c();
            o0.f36495b.getClass();
            if (iC == o0.f36498e) {
                arrayList.add(new Pair(xVar.b(), q0.c(xVar.d())));
            }
        }
        s2 s2Var = new s2(arrayList.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Object obj = arrayList.get(i11);
            if (s2Var.C((Pair) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        int i12 = 0;
        while (i12 < size3) {
            Pair pair = (Pair) arrayList2.get(i12);
            v0 v0Var = (v0) pair.a();
            int iJ = ((q0) pair.b()).j();
            List<x> listE = f36428e.e(listX, v0Var, iJ);
            r0.f36516b.getClass();
            List list = (List) n0.b(listE, new s1(yVar2, v0Var, iJ, r0.f36520f, d1Var.a(), null), this.f36430a, d1Var, new l0()).a();
            if (list != null) {
                arrayList3.add(CollectionsKt.G2(list));
            }
            i12++;
            yVar2 = yVar;
        }
        Object objG = kotlinx.coroutines.s0.g(new b(arrayList3, this, d1Var, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public m0(@qd.l o oVar, @qd.l CoroutineContext coroutineContext) {
        this.f36430a = oVar;
        this.f36431b = kotlinx.coroutines.s0.a(f36429f.P(androidx.compose.ui.text.platform.w.a()).P(coroutineContext).P(m3.a((m2) coroutineContext.e(m2.Z1))));
    }

    public /* synthetic */ m0(o oVar, CoroutineContext coroutineContext, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new o() : oVar, (i10 & 2) != 0 ? EmptyCoroutineContext.f108033a : coroutineContext);
    }
}