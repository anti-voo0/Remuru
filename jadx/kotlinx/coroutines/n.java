package kotlinx.coroutines;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SubclassOptInRequired;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002J%\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\u0006\u0010\u0007J|\u0010\u0012\u001a\u0004\u0018\u00010\u0004\"\b\b\u0001\u0010\b*\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042M\u0010\u0011\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tH'¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\nH'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0004H'¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010\"\u001a\u00020\u00102'\u0010!\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00100\u001fj\u0002` H&¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u0010*\u00020$2\u0006\u0010\u0003\u001a\u00028\u0000H'¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u0010*\u00020$2\u0006\u0010\u0014\u001a\u00020\nH'¢\u0006\u0004\b'\u0010(J<\u0010)\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00028\u00002#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001fH'¢\u0006\u0004\b)\u0010*Jp\u0010+\u001a\u00020\u0010\"\b\b\u0001\u0010\b*\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012M\u0010\u0011\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tH&¢\u0006\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010.R\u0014\u00101\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.¨\u00062"}, d2 = {"Lkotlinx/coroutines/n;", "T", "Lkotlin/coroutines/Continuation;", "value", "", "idempotent", "S", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "R", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "q0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "exception", "c0", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "O", "(Ljava/lang/Object;)V", "j0", "()V", "", "i", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Y", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/m0;", "h0", "(Lkotlinx/coroutines/m0;Ljava/lang/Object;)V", "w", "(Lkotlinx/coroutines/m0;Ljava/lang/Throwable;)V", "G", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "isActive", "()Z", "o", "isCompleted", "isCancelled", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SubclassOptInRequired(markerClass = i2.class)
public interface n<T> extends Continuation<T> {

    /* JADX INFO: compiled from: CancellableContinuation.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ boolean a(n nVar, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return nVar.i(th);
        }

        public static /* synthetic */ Object b(n nVar, Object obj, Object obj2, int i10, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i10 & 2) != 0) {
                obj2 = null;
            }
            return nVar.S(obj, obj2);
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the overload that also accepts the `value` and the coroutine context in lambda", replaceWith = @ReplaceWith(expression = "resume(value) { cause, _, _ -> onCancellation(cause) }", imports = {}))
    void G(T t10, @qd.m Function1<? super Throwable, Unit> function1);

    <R extends T> void M(R r10, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3);

    @h2
    void O(@qd.l Object obj);

    @h2
    @qd.m
    Object S(T t10, @qd.m Object obj);

    void Y(@qd.l Function1<? super Throwable, Unit> function1);

    @h2
    @qd.m
    Object c0(@qd.l Throwable th);

    @a2
    void h0(@qd.l m0 m0Var, T t10);

    boolean i(@qd.m Throwable th);

    boolean isActive();

    boolean isCancelled();

    @h2
    void j0();

    boolean o();

    @h2
    @qd.m
    <R extends T> Object q0(R r10, @qd.m Object obj, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3);

    @a2
    void w(@qd.l m0 m0Var, @qd.l Throwable th);
}