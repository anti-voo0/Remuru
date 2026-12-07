package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.input.p;
import androidx.compose.runtime.h0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicSecureTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\u001aÛ\u0001\u0010%\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r28\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u0010\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f¢\u0006\u0002\b\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&\u001a!\u0010(\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b(\u0010)\u001a\"\u0010,\u001a\u00020\u00162\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\u0002\b*H\u0003¢\u0006\u0004\b,\u0010-\u001aÇ\u0001\u0010.\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r28\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u0010\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f¢\u0006\u0002\b\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b.\u0010/\u001aÑ\u0001\u00100\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r28\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u0010\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f¢\u0006\u0002\b\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b0\u00101\"\u0014\u00105\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00108\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Landroidx/compose/foundation/text/input/q;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "Landroidx/compose/foundation/text/input/f;", "onKeyboardAction", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/x1;", "cursorBrush", "Landroidx/compose/foundation/text/input/o;", "decorator", "Landroidx/compose/foundation/text/input/u;", "textObfuscationMode", "", "textObfuscationCharacter", "Landroidx/compose/foundation/m6;", "scrollState", "j", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/o;ICLandroidx/compose/foundation/m6;Landroidx/compose/runtime/h0;III)V", "next", "s", "(Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/c;)Landroidx/compose/foundation/text/input/c;", "Landroidx/compose/runtime/q;", "content", "q", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "h", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/o;ICLandroidx/compose/runtime/h0;III)V", "i", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/text/input/c;Landroidx/compose/ui/text/v4;Landroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/foundation/text/input/o;ICLandroidx/compose/runtime/h0;III)V", "", "a", "J", "LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS", "b", "C", "DefaultObfuscationCharacter", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,425:1\n1047#2,6:426\n1047#2,6:432\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:456\n1047#2,6:463\n75#3:462\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/BasicSecureTextFieldKt\n*L\n142#1:426,6\n143#1:432,6\n156#1:438,6\n163#1:444,6\n177#1:450,6\n178#1:456,6\n315#1:463,6\n313#1:462\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f15894a = 1500;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f15895b = 8226;

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1", f = "BasicSecureTextField.kt", i = {}, l = {org.objectweb.asm.w.F2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g6 f15897b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g6 g6Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15897b = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15897b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15896a;
            if (i10 == 0) {
                ResultKt.n(obj);
                g6 g6Var = this.f15897b;
                this.f15896a = 1;
                if (g6Var.i(this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", f = "BasicSecureTextField.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g6 f15900c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z10, g6 g6Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15899b = z10;
            this.f15900c = g6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f15899b, this.f15900c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f15898a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (!this.f15899b) {
                this.f15900c.h().c();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15901a = new c();

        c() {
        }

        public final Boolean d(KeyEvent keyEvent) {
            b5 b5VarA = f5.a().a(keyEvent);
            return Boolean.valueOf(b5VarA == b5.COPY || b5VarA == b5.CUT);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    /* JADX INFO: compiled from: BasicSecureTextField.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001Jg\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJX\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/text/v$d", "Landroidx/compose/ui/platform/b5;", "Lo0/j;", "rect", "Lkotlin/Function0;", "", "onCopyRequested", "onPasteRequested", "onCutRequested", "onSelectAllRequested", "onAutofillRequested", "d", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "b", "(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "Landroidx/compose/ui/platform/d5;", "getStatus", "()Landroidx/compose/ui/platform/d5;", "status", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements androidx.compose.ui.platform.b5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ androidx.compose.ui.platform.b5 f15902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.b5 f15903b;

        d(androidx.compose.ui.platform.b5 b5Var) {
            this.f15903b = b5Var;
            this.f15902a = b5Var;
        }

        @Override // androidx.compose.ui.platform.b5
        public void b(o0.j jVar, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
            this.f15902a.b(jVar, function0, function02, function03, function04);
        }

        @Override // androidx.compose.ui.platform.b5
        public void c() {
            this.f15902a.c();
        }

        @Override // androidx.compose.ui.platform.b5
        public void d(o0.j jVar, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05) {
            this.f15903b.d(jVar, null, function02, null, function04, function05);
        }

        @Override // androidx.compose.ui.platform.b5
        public androidx.compose.ui.platform.d5 getStatus() {
            return this.f15902a.getStatus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    @androidx.compose.runtime.internal.k0(endOffset = 17625, key = 1399310985, startOffset = 16212)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the overload that takes in readOnly parameter.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.o oVar, int i10, char c10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        androidx.compose.foundation.text.input.q qVar2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z11;
        int i16;
        androidx.compose.foundation.text.input.c cVar2;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        androidx.compose.foundation.text.input.f fVar2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        final Function2 function22;
        final int i32;
        final boolean z12;
        final androidx.compose.foundation.text.input.c cVar3;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.text.input.f fVar3;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final androidx.compose.foundation.text.input.o oVar2;
        final char c11;
        androidx.compose.runtime.o7 o7VarC0;
        int i33;
        androidx.compose.ui.g0 g0Var4;
        int i34;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5VarB;
        androidx.compose.ui.graphics.x1 l5Var;
        int iB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1399310985);
        if ((i11 & 6) == 0) {
            qVar2 = qVar;
            i14 = (h0VarA0.M(qVar2) ? 4 : 2) | i11;
        } else {
            qVar2 = qVar;
            i14 = i11;
        }
        int i35 = i13 & 2;
        if (i35 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i14 |= h0VarA0.P(z11) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        cVar2 = cVar;
                        i14 |= h0VarA0.M(cVar2) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            v4Var2 = v4Var;
                            i14 |= h0VarA0.M(v4Var2) ? 16384 : 8192;
                        }
                        i18 = i13 & 32;
                        if (i18 != 0) {
                            i14 |= n.c.f61245m;
                            m5Var2 = m5Var;
                        } else {
                            m5Var2 = m5Var;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.M(m5Var2) ? 131072 : 65536;
                            }
                        }
                        i19 = i13 & 64;
                        if (i19 != 0) {
                            i14 |= 1572864;
                            fVar2 = fVar;
                        } else {
                            fVar2 = fVar;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(fVar2) ? 1048576 : 524288;
                            }
                        }
                        i20 = i13 & 128;
                        if (i20 != 0) {
                            i14 |= 12582912;
                        } else {
                            if ((i11 & 12582912) == 0) {
                                i21 = i20;
                                i14 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                            }
                            i22 = i13 & 256;
                            if (i22 == 0) {
                                i14 |= 100663296;
                            } else {
                                if ((i11 & 100663296) == 0) {
                                    i23 = i22;
                                    i14 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i24 = i13 & 512;
                                if (i24 == 0) {
                                    if ((i11 & 805306368) == 0) {
                                        i25 = i24;
                                        i14 |= h0VarA0.M(x1Var) ? 536870912 : 268435456;
                                    }
                                    i26 = i13 & 1024;
                                    if (i26 == 0) {
                                        i27 = i12 | 6;
                                    } else if ((i12 & 6) == 0) {
                                        i27 = i12 | ((i12 & 8) == 0 ? h0VarA0.M(oVar) : h0VarA0.t0(oVar) ? 4 : 2);
                                    } else {
                                        i27 = i12;
                                    }
                                    i28 = i13 & 2048;
                                    if (i28 == 0) {
                                        i27 |= 48;
                                        i29 = i28;
                                    } else if ((i12 & 48) == 0) {
                                        i29 = i28;
                                        i27 |= h0VarA0.T(i10) ? 32 : 16;
                                    } else {
                                        i29 = i28;
                                    }
                                    int i36 = i27;
                                    i30 = i13 & 4096;
                                    if (i30 == 0) {
                                        i31 = i36 | androidx.media3.exoplayer.i5.R0;
                                    } else if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                        i31 = i36 | (h0VarA0.W(c10) ? 256 : 128);
                                    } else {
                                        i31 = i36;
                                    }
                                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                                        h0Var2 = h0VarA0;
                                        h0Var2.E();
                                        function22 = function2;
                                        i32 = i10;
                                        z12 = z11;
                                        cVar3 = cVar2;
                                        v4Var3 = v4Var2;
                                        m5Var3 = m5Var2;
                                        g0Var3 = g0Var2;
                                        fVar3 = fVar2;
                                        jVar2 = jVar;
                                        x1Var2 = x1Var;
                                        oVar2 = oVar;
                                        c11 = c10;
                                    } else {
                                        if (i35 != 0) {
                                            g0Var4 = androidx.compose.ui.g0.O;
                                            i33 = i16;
                                        } else {
                                            i33 = i16;
                                            g0Var4 = g0Var2;
                                        }
                                        boolean z13 = i15 != 0 ? true : z11;
                                        DefaultConstructorMarker defaultConstructorMarker = null;
                                        androidx.compose.foundation.text.input.c cVar4 = i33 != 0 ? null : cVar2;
                                        if (i17 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                            i34 = i18;
                                        } else {
                                            i34 = i18;
                                            v4Var4 = v4Var2;
                                        }
                                        if (i34 != 0) {
                                            m5.f14781h.getClass();
                                            m5VarB = m5.b();
                                        } else {
                                            m5VarB = m5Var2;
                                        }
                                        androidx.compose.foundation.text.input.f fVar4 = i19 != 0 ? null : fVar2;
                                        Function2 function23 = i21 != 0 ? null : function2;
                                        androidx.compose.foundation.interaction.j jVar3 = i23 != 0 ? null : jVar;
                                        if (i25 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, defaultConstructorMarker);
                                        } else {
                                            l5Var = x1Var;
                                        }
                                        androidx.compose.foundation.text.input.o oVar3 = i26 != 0 ? null : oVar;
                                        if (i29 != 0) {
                                            androidx.compose.foundation.text.input.u.f14649b.getClass();
                                            iB = androidx.compose.foundation.text.input.u.b();
                                        } else {
                                            iB = i10;
                                        }
                                        char c12 = i30 != 0 ? (char) 8226 : c10;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(1399310985, i14, i31, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:363)");
                                        }
                                        int i37 = i14 << 3;
                                        int i38 = i31 << 3;
                                        h0Var2 = h0VarA0;
                                        j(qVar2, g0Var4, z13, false, cVar4, v4Var4, m5VarB, fVar4, function23, jVar3, l5Var, oVar3, iB, c12, null, h0Var2, (i14 & 14) | 3072 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (57344 & i37) | (458752 & i37) | (3670016 & i37) | (29360128 & i37) | (234881024 & i37) | (i37 & androidx.media3.common.z.J), ((i14 >> 27) & 14) | (i38 & org.objectweb.asm.w.Y1) | (i38 & 896) | (i38 & 7168), 16384);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        g0Var3 = g0Var4;
                                        z12 = z13;
                                        cVar3 = cVar4;
                                        v4Var3 = v4Var4;
                                        m5Var3 = m5VarB;
                                        fVar3 = fVar4;
                                        function22 = function23;
                                        jVar2 = jVar3;
                                        x1Var2 = l5Var;
                                        oVar2 = oVar3;
                                        i32 = iB;
                                        c11 = c12;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.q
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return v.k(qVar, g0Var3, z12, cVar3, v4Var3, m5Var3, fVar3, function22, jVar2, x1Var2, oVar2, i32, c11, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i14 |= 805306368;
                                i25 = i24;
                                i26 = i13 & 1024;
                                if (i26 == 0) {
                                }
                                i28 = i13 & 2048;
                                if (i28 == 0) {
                                }
                                int i362 = i27;
                                i30 = i13 & 4096;
                                if (i30 == 0) {
                                }
                                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i23 = i22;
                            i24 = i13 & 512;
                            if (i24 == 0) {
                            }
                            i25 = i24;
                            i26 = i13 & 1024;
                            if (i26 == 0) {
                            }
                            i28 = i13 & 2048;
                            if (i28 == 0) {
                            }
                            int i3622 = i27;
                            i30 = i13 & 4096;
                            if (i30 == 0) {
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        i21 = i20;
                        i22 = i13 & 256;
                        if (i22 == 0) {
                        }
                        i23 = i22;
                        i24 = i13 & 512;
                        if (i24 == 0) {
                        }
                        i25 = i24;
                        i26 = i13 & 1024;
                        if (i26 == 0) {
                        }
                        i28 = i13 & 2048;
                        if (i28 == 0) {
                        }
                        int i36222 = i27;
                        i30 = i13 & 4096;
                        if (i30 == 0) {
                        }
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    v4Var2 = v4Var;
                    i18 = i13 & 32;
                    if (i18 != 0) {
                    }
                    i19 = i13 & 64;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 128;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    i22 = i13 & 256;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    i24 = i13 & 512;
                    if (i24 == 0) {
                    }
                    i25 = i24;
                    i26 = i13 & 1024;
                    if (i26 == 0) {
                    }
                    i28 = i13 & 2048;
                    if (i28 == 0) {
                    }
                    int i362222 = i27;
                    i30 = i13 & 4096;
                    if (i30 == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                cVar2 = cVar;
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                v4Var2 = v4Var;
                i18 = i13 & 32;
                if (i18 != 0) {
                }
                i19 = i13 & 64;
                if (i19 != 0) {
                }
                i20 = i13 & 128;
                if (i20 != 0) {
                }
                i21 = i20;
                i22 = i13 & 256;
                if (i22 == 0) {
                }
                i23 = i22;
                i24 = i13 & 512;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i13 & 1024;
                if (i26 == 0) {
                }
                i28 = i13 & 2048;
                if (i28 == 0) {
                }
                int i3622222 = i27;
                i30 = i13 & 4096;
                if (i30 == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            cVar2 = cVar;
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            v4Var2 = v4Var;
            i18 = i13 & 32;
            if (i18 != 0) {
            }
            i19 = i13 & 64;
            if (i19 != 0) {
            }
            i20 = i13 & 128;
            if (i20 != 0) {
            }
            i21 = i20;
            i22 = i13 & 256;
            if (i22 == 0) {
            }
            i23 = i22;
            i24 = i13 & 512;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i13 & 1024;
            if (i26 == 0) {
            }
            i28 = i13 & 2048;
            if (i28 == 0) {
            }
            int i36222222 = i27;
            i30 = i13 & 4096;
            if (i30 == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        z11 = z10;
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        cVar2 = cVar;
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        v4Var2 = v4Var;
        i18 = i13 & 32;
        if (i18 != 0) {
        }
        i19 = i13 & 64;
        if (i19 != 0) {
        }
        i20 = i13 & 128;
        if (i20 != 0) {
        }
        i21 = i20;
        i22 = i13 & 256;
        if (i22 == 0) {
        }
        i23 = i22;
        i24 = i13 & 512;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i13 & 1024;
        if (i26 == 0) {
        }
        i28 = i13 & 2048;
        if (i28 == 0) {
        }
        int i362222222 = i27;
        i30 = i13 & 4096;
        if (i30 == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i31 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0123  */
    @androidx.compose.runtime.internal.k0(endOffset = 19305, key = -817513499, startOffset = 17816)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use the overload that takes in scrollState parameter.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.o oVar, int i10, char c10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        androidx.compose.foundation.text.input.q qVar2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        int i16;
        androidx.compose.foundation.text.input.c cVar2;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        m5 m5Var2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z13;
        final androidx.compose.foundation.text.input.f fVar2;
        final Function2 function22;
        final int i32;
        final char c11;
        final boolean z14;
        final androidx.compose.foundation.text.input.c cVar3;
        final androidx.compose.ui.text.v4 v4Var3;
        final m5 m5Var3;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final androidx.compose.foundation.text.input.o oVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i33;
        androidx.compose.ui.g0 g0Var4;
        int i34;
        androidx.compose.foundation.text.input.c cVar4;
        int i35;
        androidx.compose.ui.text.v4 v4Var4;
        m5 m5VarB;
        androidx.compose.ui.graphics.x1 l5Var;
        int iB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-817513499);
        if ((i11 & 6) == 0) {
            qVar2 = qVar;
            i14 = (h0VarA0.M(qVar2) ? 4 : 2) | i11;
        } else {
            qVar2 = qVar;
            i14 = i11;
        }
        int i36 = i13 & 2;
        if (i36 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i14 |= h0VarA0.P(z12) ? 256 : 128;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        cVar2 = cVar;
                        i14 |= h0VarA0.M(cVar2) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        v4Var2 = v4Var;
                    } else {
                        v4Var2 = v4Var;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        m5Var2 = m5Var;
                    } else {
                        m5Var2 = m5Var;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.M(m5Var2) ? 1048576 : 524288;
                        }
                    }
                    i19 = i13 & 128;
                    if (i19 == 0) {
                        i14 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 == 0) {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                            }
                            i24 = i13 & 1024;
                            if (i24 == 0) {
                                i26 = i12 | 6;
                                i25 = i24;
                            } else if ((i12 & 6) == 0) {
                                i25 = i24;
                                i26 = i12 | (h0VarA0.M(x1Var) ? 4 : 2);
                            } else {
                                i25 = i24;
                                i26 = i12;
                            }
                            i27 = i13 & 2048;
                            if (i27 == 0) {
                                i26 |= 48;
                            } else if ((i12 & 48) == 0) {
                                i26 |= (i12 & 64) == 0 ? h0VarA0.M(oVar) : h0VarA0.t0(oVar) ? 32 : 16;
                            }
                            int i37 = i26;
                            i28 = i13 & 4096;
                            if (i28 == 0) {
                                i29 = i37 | androidx.media3.exoplayer.i5.R0;
                            } else if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i29 = i37 | (h0VarA0.T(i10) ? 256 : 128);
                            } else {
                                i29 = i37;
                            }
                            i30 = i13 & 8192;
                            if (i30 == 0) {
                                i31 = i29 | 3072;
                            } else {
                                int i38 = i29;
                                if ((i12 & 3072) == 0) {
                                    i38 |= h0VarA0.W(c10) ? 2048 : 1024;
                                }
                                i31 = i38;
                            }
                            if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                z13 = z11;
                                fVar2 = fVar;
                                function22 = function2;
                                i32 = i10;
                                c11 = c10;
                                z14 = z12;
                                cVar3 = cVar2;
                                v4Var3 = v4Var2;
                                m5Var3 = m5Var2;
                                g0Var3 = g0Var2;
                                jVar2 = jVar;
                                x1Var2 = x1Var;
                                oVar2 = oVar;
                            } else {
                                if (i36 != 0) {
                                    g0Var4 = androidx.compose.ui.g0.O;
                                    i33 = i16;
                                } else {
                                    i33 = i16;
                                    g0Var4 = g0Var2;
                                }
                                boolean z15 = i15 != 0 ? true : z12;
                                boolean z16 = (i13 & 8) != 0 ? false : z11;
                                DefaultConstructorMarker defaultConstructorMarker = null;
                                if (i33 != 0) {
                                    i34 = i30;
                                    cVar4 = null;
                                } else {
                                    i34 = i30;
                                    cVar4 = cVar2;
                                }
                                if (i17 != 0) {
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                    i35 = i18;
                                } else {
                                    i35 = i18;
                                    v4Var4 = v4Var2;
                                }
                                if (i35 != 0) {
                                    m5.f14781h.getClass();
                                    m5VarB = m5.b();
                                } else {
                                    m5VarB = m5Var2;
                                }
                                androidx.compose.foundation.text.input.f fVar3 = i19 != 0 ? null : fVar;
                                Function2 function23 = i21 != 0 ? null : function2;
                                androidx.compose.foundation.interaction.j jVar3 = i23 != 0 ? null : jVar;
                                if (i25 != 0) {
                                    androidx.compose.ui.graphics.h2.f32494b.getClass();
                                    l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, defaultConstructorMarker);
                                } else {
                                    l5Var = x1Var;
                                }
                                androidx.compose.foundation.text.input.o oVar3 = i27 != 0 ? null : oVar;
                                if (i28 != 0) {
                                    androidx.compose.foundation.text.input.u.f14649b.getClass();
                                    iB = androidx.compose.foundation.text.input.u.b();
                                } else {
                                    iB = i10;
                                }
                                char c12 = i34 != 0 ? (char) 8226 : c10;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-817513499, i14, i31, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:405)");
                                }
                                h0Var2 = h0VarA0;
                                j(qVar2, g0Var4, z15, false, cVar4, v4Var4, m5VarB, fVar3, function23, jVar3, l5Var, oVar3, iB, c12, androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1), h0Var2, (i14 & 14) | 3072 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (1879048192 & i14), i31 & 8190, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                z13 = z16;
                                g0Var3 = g0Var4;
                                z14 = z15;
                                cVar3 = cVar4;
                                v4Var3 = v4Var4;
                                m5Var3 = m5VarB;
                                fVar2 = fVar3;
                                function22 = function23;
                                jVar2 = jVar3;
                                x1Var2 = l5Var;
                                oVar2 = oVar3;
                                i32 = iB;
                                c11 = c12;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.o
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return v.l(qVar, g0Var3, z14, z13, cVar3, v4Var3, m5Var3, fVar2, function22, jVar2, x1Var2, oVar2, i32, c11, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= 805306368;
                        i23 = i22;
                        i24 = i13 & 1024;
                        if (i24 == 0) {
                        }
                        i27 = i13 & 2048;
                        if (i27 == 0) {
                        }
                        int i372 = i26;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                        }
                        i30 = i13 & 8192;
                        if (i30 == 0) {
                        }
                        if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 512;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    i24 = i13 & 1024;
                    if (i24 == 0) {
                    }
                    i27 = i13 & 2048;
                    if (i27 == 0) {
                    }
                    int i3722 = i26;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    i30 = i13 & 8192;
                    if (i30 == 0) {
                    }
                    if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                cVar2 = cVar;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i19 = i13 & 128;
                if (i19 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                i24 = i13 & 1024;
                if (i24 == 0) {
                }
                i27 = i13 & 2048;
                if (i27 == 0) {
                }
                int i37222 = i26;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                i30 = i13 & 8192;
                if (i30 == 0) {
                }
                if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            cVar2 = cVar;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i19 = i13 & 128;
            if (i19 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            i24 = i13 & 1024;
            if (i24 == 0) {
            }
            i27 = i13 & 2048;
            if (i27 == 0) {
            }
            int i372222 = i26;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            i30 = i13 & 8192;
            if (i30 == 0) {
            }
            if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        z12 = z10;
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        cVar2 = cVar;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i19 = i13 & 128;
        if (i19 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        i24 = i13 & 1024;
        if (i24 == 0) {
        }
        i27 = i13 & 2048;
        if (i27 == 0) {
        }
        int i3722222 = i26;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        i30 = i13 & 8192;
        if (i30 == 0) {
        }
        if (h0VarA0.r((i14 & 306782355) == 306782354 || (i31 & 1171) != 1170, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    @androidx.compose.runtime.internal.k0(endOffset = 11260, key = 1568790509, startOffset = 7394)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m m5 m5Var, @qd.m androidx.compose.foundation.text.input.f fVar, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.x1 x1Var, @qd.m androidx.compose.foundation.text.input.o oVar, int i10, char c10, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        int i16;
        boolean z13;
        int i17;
        androidx.compose.foundation.text.input.c cVar2;
        int i18;
        androidx.compose.ui.text.v4 v4Var2;
        int i19;
        m5 m5VarB;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function22;
        final int i32;
        final char c11;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final boolean z15;
        final androidx.compose.foundation.text.input.c cVar3;
        final androidx.compose.ui.text.v4 v4Var3;
        final androidx.compose.ui.g0 g0Var3;
        final m5 m5Var2;
        final androidx.compose.foundation.text.input.f fVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final androidx.compose.foundation.text.input.o oVar2;
        final androidx.compose.foundation.m6 m6Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        boolean z16;
        boolean z17;
        androidx.compose.ui.graphics.x1 l5Var;
        int iA;
        final androidx.compose.foundation.m6 m6VarF;
        final androidx.compose.ui.graphics.x1 x1Var3;
        final androidx.compose.foundation.text.input.o oVar3;
        final androidx.compose.foundation.text.input.f fVar3;
        final Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function23;
        final androidx.compose.foundation.interaction.j jVar3;
        m5 m5Var3;
        char c12;
        final boolean z18;
        final boolean z19;
        int i33;
        h0.a aVar;
        final boolean z20;
        androidx.compose.foundation.text.input.internal.s sVarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1568790509);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(qVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i34 = i13 & 2;
        if (i34 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            int i35 = 128;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i14 |= h0VarA0.P(z12) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i11 & 3072) == 0) {
                        z13 = z11;
                        i14 |= h0VarA0.P(z13) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    int i36 = 8192;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i11 & 24576) == 0) {
                            cVar2 = cVar;
                            i14 |= h0VarA0.M(cVar2) ? 16384 : 8192;
                        }
                        i18 = i13 & 32;
                        if (i18 != 0) {
                            i14 |= n.c.f61245m;
                            v4Var2 = v4Var;
                        } else {
                            v4Var2 = v4Var;
                            if ((i11 & n.c.f61245m) == 0) {
                                i14 |= h0VarA0.M(v4Var2) ? 131072 : 65536;
                            }
                        }
                        i19 = i13 & 64;
                        if (i19 != 0) {
                            i14 |= 1572864;
                            m5VarB = m5Var;
                        } else {
                            m5VarB = m5Var;
                            if ((i11 & 1572864) == 0) {
                                i14 |= h0VarA0.M(m5VarB) ? 1048576 : 524288;
                            }
                        }
                        i20 = i13 & 128;
                        if (i20 != 0) {
                            i14 |= 12582912;
                        } else if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.M(fVar) ? 8388608 : 4194304;
                        }
                        i21 = i13 & 256;
                        if (i21 != 0) {
                            i14 |= 100663296;
                        } else {
                            if ((i11 & 100663296) == 0) {
                                i22 = i21;
                                i14 |= h0VarA0.t0(function2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i23 = i13 & 512;
                            if (i23 != 0) {
                                if ((i11 & 805306368) == 0) {
                                    i24 = i23;
                                    i14 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                                }
                                i25 = i13 & 1024;
                                if (i25 != 0) {
                                    i27 = i12 | 6;
                                    i26 = i25;
                                } else if ((i12 & 6) == 0) {
                                    i26 = i25;
                                    i27 = i12 | (h0VarA0.M(x1Var) ? 4 : 2);
                                } else {
                                    i26 = i25;
                                    i27 = i12;
                                }
                                i28 = i13 & 2048;
                                if (i28 != 0) {
                                    i27 |= 48;
                                } else if ((i12 & 48) == 0) {
                                    i27 |= (i12 & 64) == 0 ? h0VarA0.M(oVar) : h0VarA0.t0(oVar) ? 32 : 16;
                                }
                                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                    if ((i13 & 4096) == 0 && h0VarA0.T(i10)) {
                                        i35 = 256;
                                    }
                                    i27 |= i35;
                                }
                                int i37 = i27;
                                i29 = i13 & 8192;
                                if (i29 != 0) {
                                    i30 = i37 | 3072;
                                } else if ((i12 & 3072) == 0) {
                                    i30 = i37 | (h0VarA0.W(c10) ? 2048 : 1024);
                                } else {
                                    i30 = i37;
                                }
                                if ((i12 & 24576) == 0) {
                                    if ((i13 & 16384) == 0 && h0VarA0.M(m6Var)) {
                                        i36 = 16384;
                                    }
                                    i30 |= i36;
                                }
                                i31 = i30;
                                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
                                    h0VarA0.u0();
                                    DefaultConstructorMarker defaultConstructorMarker = null;
                                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                                        g0Var4 = i34 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if (i15 != 0) {
                                            z12 = true;
                                        }
                                        if (i16 != 0) {
                                            z13 = false;
                                        }
                                        if (i17 != 0) {
                                            cVar2 = null;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                        } else {
                                            v4Var4 = v4Var2;
                                        }
                                        if (i19 != 0) {
                                            m5.f14781h.getClass();
                                            m5VarB = m5.b();
                                        }
                                        androidx.compose.foundation.text.input.f fVar4 = i20 != 0 ? null : fVar;
                                        Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function24 = i22 != 0 ? null : function2;
                                        androidx.compose.foundation.interaction.j jVar4 = i24 != 0 ? null : jVar;
                                        if (i26 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            z16 = z12;
                                            z17 = z13;
                                            l5Var = new androidx.compose.ui.graphics.l5(androidx.compose.ui.graphics.h2.f32495c, defaultConstructorMarker);
                                        } else {
                                            z16 = z12;
                                            z17 = z13;
                                            l5Var = x1Var;
                                        }
                                        androidx.compose.foundation.text.input.o oVar4 = i28 != 0 ? null : oVar;
                                        if ((i13 & 4096) != 0) {
                                            iA = androidx.compose.foundation.text.input.v.a(androidx.compose.foundation.text.input.u.f14649b);
                                            i31 &= -897;
                                        } else {
                                            iA = i10;
                                        }
                                        char c13 = i29 != 0 ? (char) 8226 : c10;
                                        int i38 = i31;
                                        if ((i13 & 16384) != 0) {
                                            x1Var3 = l5Var;
                                            oVar3 = oVar4;
                                            function23 = function24;
                                            jVar3 = jVar4;
                                            c12 = c13;
                                            m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                            z19 = z17;
                                            i33 = i38 & (-57345);
                                            fVar3 = fVar4;
                                            m5Var3 = m5VarB;
                                            z18 = z16;
                                        } else {
                                            m6VarF = m6Var;
                                            x1Var3 = l5Var;
                                            oVar3 = oVar4;
                                            fVar3 = fVar4;
                                            function23 = function24;
                                            jVar3 = jVar4;
                                            m5Var3 = m5VarB;
                                            c12 = c13;
                                            z18 = z16;
                                            z19 = z17;
                                            i33 = i38;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i13 & 4096) != 0) {
                                            i31 &= -897;
                                        }
                                        if ((i13 & 16384) != 0) {
                                            i31 &= -57345;
                                        }
                                        fVar3 = fVar;
                                        function23 = function2;
                                        jVar3 = jVar;
                                        x1Var3 = x1Var;
                                        oVar3 = oVar;
                                        c12 = c10;
                                        m6VarF = m6Var;
                                        i33 = i31;
                                        z19 = z13;
                                        v4Var4 = v4Var2;
                                        g0Var4 = g0Var2;
                                        m5Var3 = m5VarB;
                                        iA = i10;
                                        z18 = z12;
                                    }
                                    final androidx.compose.foundation.text.input.c cVar4 = cVar2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1568790509, i14, i33, "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:139)");
                                    }
                                    final androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(Character.valueOf(c12), h0VarA0, (i33 >> 9) & 14);
                                    Object objR0 = h0VarA0.r0();
                                    h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
                                    if (objR0 == aVar2.a()) {
                                        objR0 = new g6(d9VarW);
                                        h0VarA0.h0(objR0);
                                    }
                                    final g6 g6Var = (g6) objR0;
                                    boolean zT0 = h0VarA0.t0(g6Var);
                                    Object objR02 = h0VarA0.r0();
                                    if (zT0 || objR02 == aVar2.a()) {
                                        objR02 = new a(g6Var, null);
                                        h0VarA0.h0(objR02);
                                    }
                                    androidx.compose.runtime.y1.i(g6Var, (Function2) objR02, h0VarA0, 0);
                                    androidx.compose.foundation.text.input.u.f14649b.getClass();
                                    if (iA == androidx.compose.foundation.text.input.u.b()) {
                                        h0VarA0.N(74207180);
                                        boolean zG = y.g(h0VarA0, 0);
                                        h0VarA0.J();
                                        aVar = aVar2;
                                        z20 = zG;
                                    } else {
                                        h0VarA0.N(-1994543479);
                                        h0VarA0.J();
                                        aVar = aVar2;
                                        z20 = false;
                                    }
                                    Boolean boolValueOf = Boolean.valueOf(z20);
                                    boolean zP = h0VarA0.P(z20) | h0VarA0.t0(g6Var);
                                    final m5 m5Var4 = m5Var3;
                                    Object objR03 = h0VarA0.r0();
                                    char c14 = c12;
                                    if (zP || objR03 == aVar.a()) {
                                        objR03 = new b(z20, g6Var, null);
                                        h0VarA0.h0(objR03);
                                    }
                                    androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR03, h0VarA0, 0);
                                    boolean z21 = (((i33 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.T(iA)) || (i33 & androidx.media3.exoplayer.i5.R0) == 256;
                                    Object objR04 = h0VarA0.r0();
                                    if (z21 || objR04 == aVar.a()) {
                                        if (iA == androidx.compose.foundation.text.input.u.b()) {
                                            sVarF = g6Var.f();
                                        } else {
                                            sVarF = iA == androidx.compose.foundation.text.input.u.a() ? new androidx.compose.foundation.text.input.internal.s() { // from class: androidx.compose.foundation.text.r
                                                @Override // androidx.compose.foundation.text.input.internal.s
                                                public final int a(int i39, int i40) {
                                                    return v.m(d9VarW, i39, i40);
                                                }
                                            } : null;
                                        }
                                        h0VarA0.h0(sVarF);
                                        objR04 = sVarF;
                                    }
                                    final androidx.compose.foundation.text.input.internal.s sVar = (androidx.compose.foundation.text.input.internal.s) objR04;
                                    Object objR05 = h0VarA0.r0();
                                    if (objR05 == aVar.a()) {
                                        objR05 = new s();
                                        h0VarA0.h0(objR05);
                                    }
                                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var4, false, (Function1) objR05, 1, null);
                                    Object objR06 = h0VarA0.r0();
                                    if (objR06 == aVar.a()) {
                                        objR06 = c.f15901a;
                                        h0VarA0.h0(objR06);
                                    }
                                    final androidx.compose.ui.g0 g0VarW3 = androidx.compose.ui.input.key.g.b(g0VarF, (Function1) objR06).w3(z20 ? g6Var.g() : androidx.compose.ui.g0.O);
                                    final androidx.compose.ui.text.v4 v4Var5 = v4Var4;
                                    q(androidx.compose.runtime.internal.a0.e(135148049, true, new Function2() { // from class: androidx.compose.foundation.text.t
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return v.o(z20, cVar4, g6Var, qVar, g0VarW3, z18, z19, v4Var5, m5Var4, fVar3, function23, jVar3, x1Var3, sVar, oVar3, m6VarF, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    }, h0VarA0, 54), h0VarA0, 6);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    c11 = c14;
                                    g0Var3 = g0Var4;
                                    h0Var2 = h0VarA0;
                                    i32 = iA;
                                    cVar3 = cVar4;
                                    z14 = z18;
                                    z15 = z19;
                                    v4Var3 = v4Var5;
                                    m5Var2 = m5Var4;
                                    fVar2 = fVar3;
                                    function22 = function23;
                                    jVar2 = jVar3;
                                    x1Var2 = x1Var3;
                                    oVar2 = oVar3;
                                    m6Var2 = m6VarF;
                                } else {
                                    h0VarA0.E();
                                    function22 = function2;
                                    i32 = i10;
                                    c11 = c10;
                                    h0Var2 = h0VarA0;
                                    z14 = z12;
                                    z15 = z13;
                                    cVar3 = cVar2;
                                    v4Var3 = v4Var2;
                                    g0Var3 = g0Var2;
                                    m5Var2 = m5VarB;
                                    fVar2 = fVar;
                                    jVar2 = jVar;
                                    x1Var2 = x1Var;
                                    oVar2 = oVar;
                                    m6Var2 = m6Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.u
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return v.p(qVar, g0Var3, z14, z15, cVar3, v4Var3, m5Var2, fVar2, function22, jVar2, x1Var2, oVar2, i32, c11, m6Var2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i14 |= 805306368;
                            i24 = i23;
                            i25 = i13 & 1024;
                            if (i25 != 0) {
                            }
                            i28 = i13 & 2048;
                            if (i28 != 0) {
                            }
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                            }
                            int i372 = i27;
                            i29 = i13 & 8192;
                            if (i29 != 0) {
                            }
                            if ((i12 & 24576) == 0) {
                            }
                            i31 = i30;
                            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i22 = i21;
                        i23 = i13 & 512;
                        if (i23 != 0) {
                        }
                        i24 = i23;
                        i25 = i13 & 1024;
                        if (i25 != 0) {
                        }
                        i28 = i13 & 2048;
                        if (i28 != 0) {
                        }
                        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                        }
                        int i3722 = i27;
                        i29 = i13 & 8192;
                        if (i29 != 0) {
                        }
                        if ((i12 & 24576) == 0) {
                        }
                        i31 = i30;
                        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    cVar2 = cVar;
                    i18 = i13 & 32;
                    if (i18 != 0) {
                    }
                    i19 = i13 & 64;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 128;
                    if (i20 != 0) {
                    }
                    i21 = i13 & 256;
                    if (i21 != 0) {
                    }
                    i22 = i21;
                    i23 = i13 & 512;
                    if (i23 != 0) {
                    }
                    i24 = i23;
                    i25 = i13 & 1024;
                    if (i25 != 0) {
                    }
                    i28 = i13 & 2048;
                    if (i28 != 0) {
                    }
                    if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    }
                    int i37222 = i27;
                    i29 = i13 & 8192;
                    if (i29 != 0) {
                    }
                    if ((i12 & 24576) == 0) {
                    }
                    i31 = i30;
                    if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z13 = z11;
                i17 = i13 & 16;
                int i362 = 8192;
                if (i17 == 0) {
                }
                cVar2 = cVar;
                i18 = i13 & 32;
                if (i18 != 0) {
                }
                i19 = i13 & 64;
                if (i19 != 0) {
                }
                i20 = i13 & 128;
                if (i20 != 0) {
                }
                i21 = i13 & 256;
                if (i21 != 0) {
                }
                i22 = i21;
                i23 = i13 & 512;
                if (i23 != 0) {
                }
                i24 = i23;
                i25 = i13 & 1024;
                if (i25 != 0) {
                }
                i28 = i13 & 2048;
                if (i28 != 0) {
                }
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                }
                int i372222 = i27;
                i29 = i13 & 8192;
                if (i29 != 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                i31 = i30;
                if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            z13 = z11;
            i17 = i13 & 16;
            int i3622 = 8192;
            if (i17 == 0) {
            }
            cVar2 = cVar;
            i18 = i13 & 32;
            if (i18 != 0) {
            }
            i19 = i13 & 64;
            if (i19 != 0) {
            }
            i20 = i13 & 128;
            if (i20 != 0) {
            }
            i21 = i13 & 256;
            if (i21 != 0) {
            }
            i22 = i21;
            i23 = i13 & 512;
            if (i23 != 0) {
            }
            i24 = i23;
            i25 = i13 & 1024;
            if (i25 != 0) {
            }
            i28 = i13 & 2048;
            if (i28 != 0) {
            }
            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            }
            int i3722222 = i27;
            i29 = i13 & 8192;
            if (i29 != 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            i31 = i30;
            if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        int i352 = 128;
        if (i15 == 0) {
        }
        z12 = z10;
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        z13 = z11;
        i17 = i13 & 16;
        int i36222 = 8192;
        if (i17 == 0) {
        }
        cVar2 = cVar;
        i18 = i13 & 32;
        if (i18 != 0) {
        }
        i19 = i13 & 64;
        if (i19 != 0) {
        }
        i20 = i13 & 128;
        if (i20 != 0) {
        }
        i21 = i13 & 256;
        if (i21 != 0) {
        }
        i22 = i21;
        i23 = i13 & 512;
        if (i23 != 0) {
        }
        i24 = i23;
        i25 = i13 & 1024;
        if (i25 != 0) {
        }
        i28 = i13 & 2048;
        if (i28 != 0) {
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        int i37222222 = i27;
        i29 = i13 & 8192;
        if (i29 != 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        i31 = i30;
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (i31 & 9363) == 9362) ? false : true, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.o oVar, int i10, char c10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        h(qVar, g0Var, z10, cVar, v4Var, m5Var, fVar, function2, jVar, x1Var, oVar, i10, c10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.o oVar, int i10, char c10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        i(qVar, g0Var, z10, z11, cVar, v4Var, m5Var, fVar, function2, jVar, x1Var, oVar, i10, c10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(androidx.compose.runtime.d9 d9Var, int i10, int i11) {
        return ((Character) d9Var.getValue()).charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.E1(k0Var, androidx.compose.ui.autofill.z.f31759a.t());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11258, key = 135148049, startOffset = 10367)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(boolean z10, androidx.compose.foundation.text.input.c cVar, g6 g6Var, androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.internal.s sVar, androidx.compose.foundation.text.input.o oVar, androidx.compose.foundation.m6 m6Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(135148049, i10, -1, "androidx.compose.foundation.text.BasicSecureTextField.<anonymous> (BasicSecureTextField.kt:192)");
            }
            b1.D(qVar, g0Var, z11, z12, z10 ? s(cVar, g6Var.h()) : cVar, v4Var, m5Var, fVar, p.c.f14630b, function2, jVar, x1Var, sVar, null, oVar, m6Var, true, h0Var, 100663296, 1572864, 8192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.foundation.text.input.q qVar, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.text.input.c cVar, androidx.compose.ui.text.v4 v4Var, m5 m5Var, androidx.compose.foundation.text.input.f fVar, Function2 function2, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.foundation.text.input.o oVar, int i10, char c10, androidx.compose.foundation.m6 m6Var, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        j(qVar, g0Var, z10, z11, cVar, v4Var, m5Var, fVar, function2, jVar, x1Var, oVar, i10, c10, m6Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 15872, key = 1141174275, startOffset = 14766)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    private static final void q(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1141174275);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1141174275, i11, -1, "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:311)");
            }
            androidx.compose.ui.platform.b5 b5Var = (androidx.compose.ui.platform.b5) h0VarA0.f0(androidx.compose.ui.platform.o1.E());
            boolean zM = h0VarA0.M(b5Var);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new d(b5Var);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y0.f(androidx.compose.ui.platform.o1.E().e((d) objR0), function2, h0VarA0, ((i11 << 3) & org.objectweb.asm.w.Y1) | androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return v.r(function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        q(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final androidx.compose.foundation.text.input.c s(androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.c cVar2) {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : androidx.compose.foundation.text.input.e.d(cVar, cVar2);
    }
}