package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.v3;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.text.b6;
import androidx.compose.foundation.text.input.internal.e7;
import androidx.compose.foundation.text.o6;
import androidx.compose.foundation.text.r6;
import androidx.compose.foundation.text.s2;
import androidx.compose.foundation.text.selection.y1;
import androidx.compose.runtime.d9;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: TextFieldSelectionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aB\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0080@¢\u0006\u0004\b\t\u0010\n\u001a$\u0010\u000f\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0080@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a<\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u000e\b\u0004\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0080\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001e\u0010\u001d\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005H\u0082\b¢\u0006\u0004\b\u001d\u0010\u001e\u001aY\u0010*\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0002\b&*\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u001d\u0010'\u001a\u0019\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00060$¢\u0006\u0002\b&H\u0000¢\u0006\u0004\b*\u0010+\"\u0014\u0010.\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-\"\u0014\u00101\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/a0;", "Landroidx/compose/ui/input/pointer/n0;", "pointerInputScope", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Lkotlin/Function0;", "", "requestFocus", "showKeyboard", "g", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/selection/v;", "mouseSelectionObserver", "Landroidx/compose/foundation/text/r6;", "textDragObserver", "i", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/t4;", "l", "(J)J", "", "enabled", "Landroidx/compose/foundation/text/input/internal/selection/r0;", "desiredState", "operation", "k", "(Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/input/internal/selection/r0;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;", "", "text", "j", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/contextmenu/u;", "state", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/text/b6;", "itemsAvailability", "Lkotlin/Function2;", "Landroidx/compose/foundation/text/o6;", "Lkotlin/ExtensionFunctionType;", "onMenuItemClicked", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/s;", "d", "(Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;", "a", "Z", "DEBUG", "b", "Ljava/lang/String;", "DEBUG_TAG", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n+ 2 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n1#1,1977:1\n1918#1,4:1978\n190#2,7:1982\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1798#1:1978,4\n1943#1:1982,7\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f14355a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f14356b = "TextFieldSelectionState";

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCommonContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt$TextItem$2\n+ 2 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt\n*L\n1#1,264:1\n1943#2:265\n*E\n"})
    public static final class a implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.contextmenu.u f14357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f14358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f14359c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o6 f14360d;

        public a(androidx.compose.foundation.contextmenu.u uVar, Function2 function2, a0 a0Var, o6 o6Var) {
            this.f14357a = uVar;
            this.f14358b = function2;
            this.f14359c = a0Var;
            this.f14360d = o6Var;
        }

        public final void d() {
            this.f14358b.invoke(this.f14359c, this.f14360d);
            androidx.compose.foundation.contextmenu.v.a(this.f14357a);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "offset", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", i = {}, l = {1821}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function3<v3, o0.g, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ long f14363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f14364d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0 f14365e;

        /* JADX INFO: compiled from: TextFieldSelectionState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1", f = "TextFieldSelectionState.kt", i = {}, l = {1834, 1842}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f14366a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f14367b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ v3 f14368c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a0 f14369d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f14370e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.interaction.j f14371f;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.g0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextFieldSelectionState.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1", f = "TextFieldSelectionState.kt", i = {1}, l = {1826, 1831}, m = "invokeSuspend", n = {"press"}, s = {"L$0"}, v = 1)
            static final class C0120a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f14372a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f14373b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a0 f14374c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ long f14375d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.foundation.interaction.j f14376e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0120a(a0 a0Var, long j10, androidx.compose.foundation.interaction.j jVar, Continuation<? super C0120a> continuation) {
                    super(2, continuation);
                    this.f14374c = a0Var;
                    this.f14375d = j10;
                    this.f14376e = jVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0120a(this.f14374c, this.f14375d, this.f14376e, continuation);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    a0 a0Var;
                    l.b bVar;
                    androidx.compose.foundation.interaction.j jVar;
                    l.b bVar2;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f14373b;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        l.b bVarU0 = this.f14374c.u0();
                        if (bVarU0 != null) {
                            androidx.compose.foundation.interaction.j jVar2 = this.f14376e;
                            a0 a0Var2 = this.f14374c;
                            l.a aVar = new l.a(bVarU0);
                            this.f14372a = a0Var2;
                            this.f14373b = 1;
                            if (jVar2.b(aVar, this) != coroutineSingletons) {
                                a0Var = a0Var2;
                            }
                        } else {
                            bVar = new l.b(this.f14375d, null);
                            jVar = this.f14376e;
                            this.f14372a = bVar;
                            this.f14373b = 2;
                            if (jVar.b(bVar, this) != coroutineSingletons) {
                                bVar2 = bVar;
                                this.f14374c.h1(bVar2);
                                return Unit.f107790a;
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (l.b) this.f14372a;
                        ResultKt.n(obj);
                        this.f14374c.h1(bVar2);
                        return Unit.f107790a;
                    }
                    a0Var = (a0) this.f14372a;
                    ResultKt.n(obj);
                    a0Var.h1(null);
                    bVar = new l.b(this.f14375d, null);
                    jVar = this.f14376e;
                    this.f14372a = bVar;
                    this.f14373b = 2;
                    if (jVar.b(bVar, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0120a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v3 v3Var, a0 a0Var, long j10, androidx.compose.foundation.interaction.j jVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14368c = v3Var;
                this.f14369d = a0Var;
                this.f14370e = j10;
                this.f14371f = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14368c, this.f14369d, this.f14370e, this.f14371f, continuation);
                aVar.f14367b = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
            
                if (r3.b(r12, r11) == r0) goto L21;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f14366a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f14367b, null, null, new C0120a(this.f14369d, this.f14370e, this.f14371f, null), 3, null);
                    v3 v3Var = this.f14368c;
                    this.f14366a = 1;
                    obj = v3Var.l8(this);
                    if (obj != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    this.f14369d.h1(null);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                l.b bVarU0 = this.f14369d.u0();
                if (bVarU0 != null) {
                    androidx.compose.foundation.interaction.j jVar = this.f14371f;
                    androidx.compose.foundation.interaction.g cVar = zBooleanValue ? new l.c(bVarU0) : new l.a(bVarU0);
                    this.f14366a = 2;
                }
                this.f14369d.h1(null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.foundation.interaction.j jVar, a0 a0Var, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f14364d = jVar;
            this.f14365e = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14361a;
            if (i10 == 0) {
                ResultKt.n(obj);
                v3 v3Var = (v3) this.f14362b;
                long j10 = this.f14363c;
                androidx.compose.foundation.interaction.j jVar = this.f14364d;
                if (jVar != null) {
                    a aVar = new a(v3Var, this.f14365e, j10, jVar, null);
                    this.f14361a = 1;
                    if (s0.g(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        public final Object j(v3 v3Var, long j10, Continuation<? super Unit> continuation) {
            b bVar = new b(this.f14364d, this.f14365e, continuation);
            bVar.f14362b = v3Var;
            bVar.f14363c = j10;
            return bVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
            return j(v3Var, gVar.B(), continuation);
        }
    }

    /* JADX INFO: compiled from: TextFieldSelectionState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nTextFieldSelectionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionState.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionStateKt$menuItem$1\n*L\n1#1,1977:1\n*E\n"})
    public static final class c implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f14378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r0 f14379c;

        public c(Function0<Unit> function0, a0 a0Var, r0 r0Var) {
            this.f14377a = function0;
            this.f14378b = a0Var;
            this.f14379c = r0Var;
        }

        public final void d() {
            this.f14377a.invoke();
            this.f14378b.x1(this.f14379c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final Function1<androidx.compose.foundation.contextmenu.s, Unit> d(@qd.l a0 a0Var, @qd.l androidx.compose.foundation.contextmenu.u uVar, @qd.l d9<b6> d9Var, @qd.l Function2<? super a0, ? super o6, Unit> function2) {
        return new f0(d9Var, uVar, function2, a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(d9 d9Var, androidx.compose.foundation.contextmenu.u uVar, Function2 function2, a0 a0Var, androidx.compose.foundation.contextmenu.s sVar) {
        int iO = ((b6) d9Var.getValue()).o();
        f(sVar, uVar, function2, a0Var, o6.Cut, b6.i(iO));
        f(sVar, uVar, function2, a0Var, o6.Copy, b6.h(iO));
        f(sVar, uVar, function2, a0Var, o6.Paste, b6.j(iO));
        f(sVar, uVar, function2, a0Var, o6.SelectAll, b6.k(iO));
        f(sVar, uVar, function2, a0Var, o6.Autofill, b6.g(iO));
        return Unit.f107790a;
    }

    private static final void f(androidx.compose.foundation.contextmenu.s sVar, androidx.compose.foundation.contextmenu.u uVar, Function2<? super a0, ? super o6, Unit> function2, a0 a0Var, o6 o6Var, boolean z10) {
        if (z10) {
            androidx.compose.foundation.contextmenu.s.g(sVar, new s2.e(o6Var), null, false, null, new a(uVar, function2, a0Var, o6Var), 14, null);
        }
    }

    @qd.m
    public static final Object g(@qd.l final a0 a0Var, @qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function0<Unit> function0, @qd.l final Function0<Unit> function02, @qd.l Continuation<? super Unit> continuation) {
        Object objL = j5.l(n0Var, new b(jVar, a0Var, null), new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g0.h(function0, a0Var, function02, (o0.g) obj);
            }
        }, continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, a0 a0Var, Function0 function02, o0.g gVar) {
        function0.invoke();
        if (a0Var.o0() && a0Var.M0()) {
            if (!a0Var.w0()) {
                function02.invoke();
                if (a0Var.D0().w().length() > 0) {
                    a0Var.l1(true);
                }
            }
            a0Var.x1(r0.None);
            a0Var.Z0(e7.b(a0Var.F0(), a0Var.F0().b(gVar.B())));
        }
        return Unit.f107790a;
    }

    @qd.m
    public static final Object i(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l androidx.compose.foundation.text.selection.v vVar, @qd.l r6 r6Var, @qd.l Continuation<? super Unit> continuation) {
        Object objI = y1.i(n0Var, vVar, r6Var, continuation);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    private static final void j(Function0<String> function0) {
    }

    @qd.m
    public static final Function0<Unit> k(@qd.l a0 a0Var, boolean z10, @qd.l r0 r0Var, @qd.l Function0<Unit> function0) {
        if (z10) {
            return new c(function0, a0Var, r0Var);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j10) {
        return u4.b(t4.i(j10), (int) (j10 >> 32));
    }
}