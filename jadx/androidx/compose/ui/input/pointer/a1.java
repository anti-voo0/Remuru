package androidx.compose.ui.input.pointer;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a<\u0010\b\u001a\u00020\u0000*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001aP\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014\u001aT\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0015\"\u0004\u0018\u00010\u00052'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0015\"\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001a\u001a8\u0010\u001d\u001a\u00020\u001c2'\u0010\u001b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b \u0010!\"\u001a\u0010&\u001a\u00020\"8\u0002X\u0082T¢\u0006\f\n\u0004\b \u0010#\u0012\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(\"\u0014\u0010-\u001a\u00020*8\u0000X\u0080T¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/n0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "key1", "h", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/PointerInputEventHandler;", "e", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;", "key2", "g", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "f", "(Landroidx/compose/ui/g0;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;", "", "keys", "k", "(Landroidx/compose/ui/g0;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "j", "(Landroidx/compose/ui/g0;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;", "pointerInputHandler", "Landroidx/compose/ui/input/pointer/c1;", "b", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/input/pointer/c1;", "pointerInputEventHandler", "a", "(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/input/pointer/c1;", "", "Ljava/lang/String;", "d", "()V", "PointerInputModifierNoParamError", "Landroidx/compose/ui/input/pointer/s;", "Landroidx/compose/ui/input/pointer/s;", "EmptyPointerEvent", "", "c", "J", "WITH_TIMEOUT_MICRO_DELAY_MILLIS", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f33779a = "Modifier.pointerInput must provide one or more 'key' parameters that define the identity of the modifier and determine when its previous input processing coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final s f33780b = new s(EmptyList.f107855a, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f33781c = 8;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements PointerInputEventHandler, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function2<Object, Continuation<Object>, Object> f33782a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<Object, ? super Continuation<Object>, ? extends Object> function2) {
            this.f33782a = function2;
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof PointerInputEventHandler) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f33782a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final /* synthetic */ Object invoke(n0 n0Var, Continuation continuation) {
            return this.f33782a.invoke(n0Var, continuation);
        }
    }

    @qd.l
    public static final c1 a(@qd.l PointerInputEventHandler pointerInputEventHandler) {
        return new d1((Object) null, (Object) null, (Object[]) null, pointerInputEventHandler);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This function is deprecated. Use 'SuspendingPointerInputModifierNode' with thePointerInputEventHandler instead.", replaceWith = @ReplaceWith(expression = "SuspendingPointerInputModifierNode { pointerInputEventHandler }", imports = {"androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode"}))
    public static final /* synthetic */ c1 b(Function2 function2) {
        return new d1((Object) null, (Object) null, (Object[]) null, (Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    private static /* synthetic */ void d() {
    }

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.m Object obj, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        return g0Var.w3(new z0(obj, null, null, pointerInputEventHandler, 6, null));
    }

    @qd.l
    public static final androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @qd.m Object obj, @qd.m Object obj2, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        return g0Var.w3(new z0(obj, obj2, null, pointerInputEventHandler, 4, null));
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Modifier.pointerInput must provide one or more 'key' parameters that define the identity of the modifier and determine when its previous input processing coroutine should be cancelled and a new effect launched for the new key.")
    @qd.l
    public static final androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        throw new IllegalStateException("Modifier.pointerInput must provide one or more 'key' parameters that define the identity of the modifier and determine when its previous input processing coroutine should be cancelled and a new effect launched for the new key.");
    }

    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Object[] objArr, @qd.l PointerInputEventHandler pointerInputEventHandler) {
        return g0Var.w3(new z0(null, null, objArr, pointerInputEventHandler, 3, null));
    }
}