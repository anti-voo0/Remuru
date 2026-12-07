package androidx.compose.material3;

import androidx.compose.material3.q7;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.profileinstaller.n;
import java.util.Locale;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DateInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ap\u0010\u0014\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002#\u0010\u0007\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u009f\u0001\u0010&\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\t\u001a\u00020\b2\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\n\u0010%\u001a\u00060#j\u0002`$2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b&\u0010'\"\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064²\u0006\u000e\u00103\u001a\u0002028\n@\nX\u008a\u008e\u0002"}, d2 = {"", "selectedDateMillis", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "", "onDateSelectionChange", "Landroidx/compose/material3/internal/h1;", "calendarModel", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/b8;", "dateFormatter", "Landroidx/compose/material3/xw;", "selectableDates", "Landroidx/compose/material3/u7;", "colors", "Landroidx/compose/ui/focus/k0;", "focusRequester", "g", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "modifier", "initialDateMillis", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "label", "placeholder", "Landroidx/compose/material3/ui;", "inputIdentifier", "Landroidx/compose/material3/s7;", "dateInputValidator", "Landroidx/compose/material3/internal/t1;", "dateInputFormat", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "i", "(Landroidx/compose/ui/g0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/s7;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/g8;", "a", "Landroidx/compose/foundation/layout/g8;", "r", "()Landroidx/compose/foundation/layout/g8;", "InputTextFieldPadding", "Landroidx/compose/ui/unit/i;", "b", "F", "InputTextNonErroneousBottomPadding", "Landroidx/compose/ui/text/input/y0;", "text", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,446:1\n1282#2,6:447\n1282#2,6:456\n1282#2,6:463\n1282#2,6:469\n1282#2,6:477\n1282#2,6:483\n1282#2,6:489\n1282#2,6:495\n144#3:453\n147#3:454\n141#3:455\n132#3:462\n49#4:475\n52#4:476\n85#5:501\n117#5,2:502\n1069#6,2:504\n113#7:506\n113#7:507\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt\n*L\n71#1:447,6\n76#1:456,6\n131#1:463,6\n133#1:469,6\n165#1:477,6\n206#1:483,6\n229#1:489,6\n238#1:495,6\n72#1:453\n73#1:454\n74#1:455\n89#1:462\n161#1:475\n160#1:476\n131#1:501\n131#1:502,2\n168#1:504,2\n441#1:506\n445#1:507\n*E\n"})
public final class q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f26356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26357b = 16;

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$2\n*L\n96#1:447,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f26359b;

        a(String str, String str2) {
            this.f26358a = str;
            this.f26359b = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(String str, String str2, androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.D1(k0Var, str + ", " + str2);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-752164549, i10, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:93)");
            }
            String str = this.f26358a;
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(str) | h0Var.M(this.f26359b);
            final String str2 = this.f26358a;
            final String str3 = this.f26359b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.p7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return q7.a.h(str2, str3, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,446:1\n1282#2,6:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateInputKt$DateInputContent$3\n*L\n99#1:447,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26360a;

        b(String str) {
            this.f26360a = str;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1179434278, i10, -1, "androidx.compose.material3.DateInputContent.<anonymous> (DateInput.kt:98)");
            }
            String str = this.f26360a;
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new r7();
                h0Var.h0(objR0);
            }
            q50.t(str, androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262140);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<String> f26361a;

        c(androidx.compose.runtime.e5<String> e5Var) {
            this.f26361a = e5Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.runtime.h0 h0Var2 = h0Var;
            if (!h0Var2.r((i10 & 3) != 2, i10 & 1)) {
                h0Var2.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-357881838, i10, -1, "androidx.compose.material3.DateInputTextField.<anonymous> (DateInput.kt:215)");
            }
            if (StringsKt.O3(this.f26361a.getValue())) {
                h0Var2.N(-1548950640);
            } else {
                h0Var2.N(-327061465);
                q50.t(this.f26361a.getValue(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 0, 0, 262142);
                h0Var2 = h0Var;
            }
            h0Var2.J();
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

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$4$1", f = "DateInput.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k0 f26363b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.focus.k0 k0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f26363b = k0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f26363b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26362a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f26363b != null) {
                    this.f26362a = 1;
                    if (kotlinx.coroutines.c1.b(300L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.compose.ui.focus.k0.j(this.f26363b, 0, 1, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DateInputKt$DateInputTextField$5$1", f = "DateInput.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Long f26365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.h1 f26366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.t1 f26367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Locale f26368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> f26369f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Long l10, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.t1 t1Var, Locale locale, androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f26365b = l10;
            this.f26366c = h1Var;
            this.f26367d = t1Var;
            this.f26368e = locale;
            this.f26369f = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f26365b, this.f26366c, this.f26367d, this.f26368e, this.f26369f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jB;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f26364a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Long l10 = this.f26365b;
            if (l10 != null) {
                androidx.compose.material3.internal.h1 h1Var = this.f26366c;
                androidx.compose.material3.internal.t1 t1Var = this.f26367d;
                Locale locale = this.f26368e;
                androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var = this.f26369f;
                String strA = h1Var.a(l10.longValue(), t1Var.g(), locale);
                if (strA.length() == 0) {
                    androidx.compose.ui.text.t4.f37106b.getClass();
                    jB = androidx.compose.ui.text.t4.f37107c;
                } else {
                    jB = androidx.compose.ui.text.u4.b(strA.length(), strA.length());
                }
                q7.q(e5Var, new androidx.compose.ui.text.input.y0(strA, jB, (androidx.compose.ui.text.t4) null, 4, (DefaultConstructorMarker) null));
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        float f10 = 24;
        f26356a = androidx.compose.foundation.layout.d8.j(f10, 10, f10, 0.0f, 8, null);
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void g(@qd.m final Long l10, @qd.l final Function1<? super Long, Unit> function1, @qd.l final androidx.compose.material3.internal.h1 h1Var, @qd.l final IntRange intRange, @qd.l final b8 b8Var, @qd.l final xw xwVar, @qd.l final u7 u7Var, @qd.m final androidx.compose.ui.focus.k0 k0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        IntRange intRange2;
        xw xwVar2;
        androidx.compose.runtime.h0 h0Var2;
        Object s7Var;
        int i12;
        androidx.compose.material3.internal.t1 t1Var;
        int i13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-432341251);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(l10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(h1Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            intRange2 = intRange;
            i11 |= h0VarA0.t0(intRange2) ? 2048 : 1024;
        } else {
            intRange2 = intRange;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? h0VarA0.M(b8Var) : h0VarA0.t0(b8Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            xwVar2 = xwVar;
            i11 |= h0VarA0.M(xwVar2) ? 131072 : 65536;
        } else {
            xwVar2 = xwVar;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(u7Var) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.M(k0Var) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-432341251, i11, -1, "androidx.compose.material3.DateInputContent (DateInput.kt:67)");
            }
            boolean zM = h0VarA0.M(h1Var.l());
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = h1Var.g(h1Var.l());
                h0VarA0.h0(objR0);
            }
            androidx.compose.material3.internal.t1 t1Var2 = (androidx.compose.material3.internal.t1) objR0;
            String strB = androidx.compose.material3.internal.m3.b(qs.b.f26529h, h0VarA0, 0);
            String strB2 = androidx.compose.material3.internal.m3.b(qs.b.f26533j, h0VarA0, 0);
            String strB3 = androidx.compose.material3.internal.m3.b(qs.b.f26531i, h0VarA0, 0);
            boolean zM2 = h0VarA0.M(t1Var2) | ((i11 & 57344) == 16384 || ((i11 & 32768) != 0 && h0VarA0.M(b8Var)));
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                i12 = i11;
                t1Var = t1Var2;
                i13 = 0;
                s7Var = new s7(intRange2, xwVar2, t1Var, b8Var, strB, strB2, strB3, "");
                h0VarA0.h0(s7Var);
            } else {
                i12 = i11;
                s7Var = objR02;
                t1Var = t1Var2;
                i13 = 0;
            }
            s7 s7Var2 = (s7) s7Var;
            String upperCase = t1Var.f().toUpperCase(Locale.ROOT);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            String strB4 = androidx.compose.material3.internal.m3.b(qs.b.f26535k, h0VarA0, i13);
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), f26356a);
            ui.f27963b.getClass();
            int i14 = ui.f27964c;
            s7Var2.d(l10);
            int i15 = i12 << 3;
            androidx.compose.material3.internal.t1 t1Var3 = t1Var;
            h0Var2 = h0VarA0;
            i(g0VarQ, l10, function1, h1Var, androidx.compose.runtime.internal.a0.e(-752164549, true, new a(strB4, upperCase), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(-1179434278, true, new b(upperCase), h0VarA0, 54), i14, s7Var2, t1Var3, h1Var.l(), u7Var, k0Var, h0Var2, (i15 & 7168) | (i15 & org.objectweb.asm.w.Y1) | 1794054 | (i15 & 896), (i12 >> 18) & 126);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return q7.h(l10, function1, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Long l10, Function1 function1, androidx.compose.material3.internal.h1 h1Var, IntRange intRange, b8 b8Var, xw xwVar, u7 u7Var, androidx.compose.ui.focus.k0 k0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        g(l10, function1, h1Var, intRange, b8Var, xwVar, u7Var, k0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void i(@qd.l final androidx.compose.ui.g0 g0Var, @qd.m Long l10, @qd.l final Function1<? super Long, Unit> function1, @qd.l final androidx.compose.material3.internal.h1 h1Var, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final int i10, @qd.l final s7 s7Var, @qd.l final androidx.compose.material3.internal.t1 t1Var, @qd.l final Locale locale, @qd.l final u7 u7Var, @qd.m final androidx.compose.ui.focus.k0 k0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        Long l11;
        androidx.compose.runtime.h0 h0Var2;
        int i15;
        int i16;
        androidx.compose.runtime.e5 e5Var;
        float fD;
        char c10;
        Object obj;
        final androidx.compose.material3.internal.t1 t1Var2;
        int i17;
        Object eVar;
        final androidx.compose.material3.internal.h1 h1Var2 = h1Var;
        final Locale locale2 = locale;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1456309913);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(l10) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.t0(h1Var2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= h0VarA0.T(i10) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= h0VarA0.M(s7Var) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= h0VarA0.M(t1Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= h0VarA0.t0(locale2) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (h0VarA0.M(u7Var) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= h0VarA0.M(k0Var) ? 32 : 16;
        }
        int i18 = i14;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i18 & 19) == 18) ? false : true, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1456309913, i13, i18, "androidx.compose.material3.DateInputTextField (DateInput.kt:128)");
            }
            Object[] objArr = new Object[0];
            androidx.compose.ui.text.input.y0.f36793d.getClass();
            androidx.compose.runtime.saveable.d0 d0Var = androidx.compose.ui.text.input.y0.f36795f;
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            int i19 = i13;
            if (objR0 == aVar.a()) {
                objR0 = new k7();
                h0VarA0.h0(objR0);
            }
            final androidx.compose.runtime.e5 e5VarJ = androidx.compose.runtime.saveable.j.j(objArr, d0Var, (Function0) objR0, h0VarA0, androidx.media3.exoplayer.i5.R0);
            Object[] objArr2 = {(androidx.compose.ui.text.input.y0) e5VarJ.getValue()};
            int i20 = i19 & 29360128;
            int i21 = i19 & 234881024;
            int i22 = i19 & 3670016;
            boolean zM = h0VarA0.M(e5VarJ) | (i20 == 8388608) | h0VarA0.t0(h1Var2) | (i21 == 67108864) | h0VarA0.t0(locale2) | (i22 == 1048576);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == aVar.a()) {
                i15 = i19;
                i16 = i20;
                objR02 = new Function0() { // from class: androidx.compose.material3.l7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return q7.p(s7Var, h1Var2, t1Var, locale2, i10, e5VarJ);
                    }
                };
                e5Var = e5VarJ;
                h0VarA0.h0(objR02);
            } else {
                e5Var = e5VarJ;
                i15 = i19;
                i16 = i20;
            }
            final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) androidx.compose.runtime.saveable.j.m(objArr2, (Function0) objR02, h0VarA0, 0);
            if (StringsKt.O3((CharSequence) e5Var2.getValue())) {
                fD = f26357b;
            } else {
                androidx.compose.foundation.layout.k8 k8Var = (androidx.compose.foundation.layout.k8) n40.L(n40.f25086a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                fD = f26357b - (k8Var.d() + k8Var.a());
            }
            float f10 = fD;
            androidx.compose.ui.text.input.y0 y0Var = (androidx.compose.ui.text.input.y0) e5Var.getValue();
            boolean zM2 = (i22 == 1048576) | (i21 == 67108864) | h0VarA0.M(e5Var) | h0VarA0.M(e5Var2) | ((i15 & 896) == 256) | h0VarA0.t0(h1Var2) | h0VarA0.t0(locale2) | (i16 == 8388608);
            Object objR03 = h0VarA0.r0();
            if (zM2 || objR03 == aVar.a()) {
                c10 = 0;
                t1Var2 = t1Var;
                final androidx.compose.runtime.e5 e5Var3 = e5Var;
                i17 = i15;
                obj = new Function1() { // from class: androidx.compose.material3.m7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return q7.j(t1Var2, e5Var2, function1, h1Var2, locale2, s7Var, i10, e5Var3, (androidx.compose.ui.text.input.y0) obj2);
                    }
                };
                h1Var2 = h1Var2;
                locale2 = locale2;
                e5Var = e5Var3;
                h0VarA0.h0(obj);
            } else {
                c10 = 0;
                obj = objR03;
                i17 = i15;
                t1Var2 = t1Var;
            }
            Function1 function12 = (Function1) obj;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0Var, 0.0f, 0.0f, 0.0f, f10, 7, null);
            boolean zM3 = h0VarA0.M(e5Var2);
            Object objR04 = h0VarA0.r0();
            if (zM3 || objR04 == aVar.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material3.n7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return q7.k(e5Var2, (androidx.compose.ui.semantics.k0) obj2);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.ui.semantics.y.f(g0VarW, false, (Function1) objR04, 1, null).w3(k0Var != null ? androidx.compose.ui.focus.o0.a(androidx.compose.ui.g0.O, k0Var) : androidx.compose.ui.g0.O);
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-357881838, true, new c(e5Var2), h0VarA0, 54);
            boolean z10 = !StringsKt.O3((CharSequence) e5Var2.getValue());
            pb pbVar = new pb(t1Var2);
            Boolean bool = Boolean.FALSE;
            androidx.compose.ui.text.input.b0.f36631b.getClass();
            int i23 = androidx.compose.ui.text.input.b0.f36635f;
            androidx.compose.ui.text.input.t.f36758b.getClass();
            wq.h(y0Var, function12, g0VarW3, false, false, null, function2, function22, null, null, null, null, gVarE, z10, pbVar, new androidx.compose.foundation.text.m5(0, bool, i23, androidx.compose.ui.text.input.t.f36767k, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.Z1, (DefaultConstructorMarker) null), null, true, 0, 0, null, null, u7Var.i(), h0VarA0, (i17 << 6) & 33030144, 12779904, 0, 4001592);
            h0Var2 = h0VarA0;
            Unit unit = Unit.f107790a;
            boolean z11 = (i18 & org.objectweb.asm.w.Y1) == 32;
            Object objR05 = h0Var2.r0();
            if (z11 || objR05 == aVar.a()) {
                objR05 = new d(k0Var, null);
                h0Var2.h0(objR05);
            }
            androidx.compose.runtime.y1.i(unit, (Function2) objR05, h0Var2, 6);
            boolean zT0 = ((i17 & org.objectweb.asm.w.Y1) == 32) | h0Var2.t0(h1Var2) | (i21 == 67108864) | h0Var2.t0(locale2) | h0Var2.M(e5Var);
            Object objR06 = h0Var2.r0();
            if (zT0 || objR06 == aVar.a()) {
                l11 = l10;
                eVar = new e(l11, h1Var2, t1Var2, locale, e5Var, null);
                h0Var2.h0(eVar);
            } else {
                eVar = objR06;
                l11 = l10;
            }
            androidx.compose.runtime.y1.i(l11, (Function2) eVar, h0Var2, (i17 >> 3) & 14);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            l11 = l10;
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final Long l12 = l11;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return q7.l(g0Var, l12, function1, h1Var, function2, function22, i10, s7Var, t1Var, locale, u7Var, k0Var, i11, i12, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.material3.internal.t1 t1Var, androidx.compose.runtime.e5 e5Var, Function1 function1, androidx.compose.material3.internal.h1 h1Var, Locale locale, s7 s7Var, int i10, androidx.compose.runtime.e5 e5Var2, androidx.compose.ui.text.input.y0 y0Var) {
        if (y0Var.m().length() <= t1Var.g().length()) {
            String strM = y0Var.m();
            int i11 = 0;
            while (true) {
                if (i11 >= strM.length()) {
                    e5Var2.setValue(y0Var);
                    String string = StringsKt.b6(y0Var.m()).toString();
                    Long lValueOf = null;
                    if (string.length() != 0 && string.length() >= t1Var.g().length()) {
                        androidx.compose.material3.internal.g1 g1VarS = h1Var.s(string, t1Var.g(), locale);
                        e5Var.setValue(s7Var.e(g1VarS, i10, locale));
                        if (((CharSequence) e5Var.getValue()).length() == 0 && g1VarS != null) {
                            lValueOf = Long.valueOf(g1VarS.k());
                        }
                        function1.invoke(lValueOf);
                    } else {
                        e5Var.setValue("");
                        function1.invoke(null);
                    }
                } else {
                    if (!Character.isDigit(strM.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (!StringsKt.O3((CharSequence) e5Var.getValue())) {
            androidx.compose.ui.semantics.h0.q(k0Var, (String) e5Var.getValue());
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, Long l10, Function1 function1, androidx.compose.material3.internal.h1 h1Var, Function2 function2, Function2 function22, int i10, s7 s7Var, androidx.compose.material3.internal.t1 t1Var, Locale locale, u7 u7Var, androidx.compose.ui.focus.k0 k0Var, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        i(g0Var, l10, function1, h1Var, function2, function22, i10, s7Var, t1Var, locale, u7Var, k0Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.e5 m() {
        return androidx.compose.runtime.y8.g(new androidx.compose.ui.text.input.y0((String) null, 0L, (androidx.compose.ui.text.t4) null, 7, (DefaultConstructorMarker) null), null, 2, null);
    }

    private static final androidx.compose.ui.text.input.y0 n(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var) {
        return e5Var.getValue();
    }

    private static final void o(androidx.compose.runtime.e5<androidx.compose.ui.text.input.y0> e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.compose.runtime.e5 p(s7 s7Var, androidx.compose.material3.internal.h1 h1Var, androidx.compose.material3.internal.t1 t1Var, Locale locale, int i10, androidx.compose.runtime.e5 e5Var) {
        return androidx.compose.runtime.y8.g(((androidx.compose.ui.text.input.y0) e5Var.getValue()).m().length() > 0 ? s7Var.e(h1Var.s(((androidx.compose.ui.text.input.y0) e5Var.getValue()).m(), t1Var.g(), locale), i10, locale) : "", null, 2, null);
    }

    public static final void q(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.text.input.y0 y0Var) {
        e5Var.setValue(y0Var);
    }

    @qd.l
    public static final androidx.compose.foundation.layout.g8 r() {
        return f26356a;
    }
}