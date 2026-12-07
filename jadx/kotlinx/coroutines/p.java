package kotlinx.coroutines;

import androidx.compose.runtime.c6;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0017\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001b\u001a\u00020\u00152\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u000fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J\u0088\u0001\u00107\u001a\u0004\u0018\u00010\"\"\u0004\b\u0001\u0010,2\u0006\u0010&\u001a\u00020-2\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2M\u00105\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0015\u0018\u00010/2\b\u00106\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b7\u00108Jx\u0010:\u001a\u0004\u0018\u000109\"\u0004\b\u0001\u0010,2\u0006\u0010.\u001a\u00028\u00012\b\u00106\u001a\u0004\u0018\u00010\"2M\u00105\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0015\u0018\u00010/H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020<2\b\u0010.\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0015H\u0016¢\u0006\u0004\bA\u0010@J\u000f\u0010B\u001a\u00020\rH\u0001¢\u0006\u0004\bB\u0010\u000fJ\u0017\u0010E\u001a\n\u0018\u00010Cj\u0004\u0018\u0001`DH\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\"H\u0010¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\u00020\u00152\b\u0010I\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bL\u0010\u0013J\u0017\u0010M\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u00152\u0006\u0010#\u001a\u00020O2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bP\u0010QJp\u0010R\u001a\u00020\u0015\"\u0004\b\u0001\u0010,2K\u00105\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u00150/2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00102\u001a\u00028\u0001¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WJ\u0011\u0010X\u001a\u0004\u0018\u00010\"H\u0001¢\u0006\u0004\bX\u0010HJ\u000f\u0010Y\u001a\u00020\u0015H\u0000¢\u0006\u0004\bY\u0010@J\u001d\u0010\\\u001a\u00020\u00152\f\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000ZH\u0016¢\u0006\u0004\b\\\u0010%J<\u0010^\u001a\u00020\u00152\u0006\u00102\u001a\u00028\u00002#\u00105\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010]H\u0016¢\u0006\u0004\b^\u0010_Jp\u0010`\u001a\u00020\u0015\"\b\b\u0001\u0010,*\u00028\u00002\u0006\u00102\u001a\u00028\u00012M\u00105\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0015\u0018\u00010/H\u0016¢\u0006\u0004\b`\u0010aJ#\u0010c\u001a\u00020\u00152\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010b\u001a\u00020\tH\u0016¢\u0006\u0004\bc\u0010dJ8\u0010f\u001a\u00020\u00152'\u0010#\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00150]j\u0002`eH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u00152\u0006\u0010#\u001a\u00020OH\u0000¢\u0006\u0004\bh\u0010iJv\u0010j\u001a\u00020\u0015\"\u0004\b\u0001\u0010,2\u0006\u0010.\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2O\b\u0002\u00105\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0015\u0018\u00010/H\u0000¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u0015H\u0000¢\u0006\u0004\bl\u0010@J#\u0010m\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u00028\u00002\b\u00106\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bm\u0010nJ|\u0010o\u001a\u0004\u0018\u00010\"\"\b\b\u0001\u0010,*\u00028\u00002\u0006\u00102\u001a\u00028\u00012\b\u00106\u001a\u0004\u0018\u00010\"2M\u00105\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(2\u0012\u0013\u0012\u001103¢\u0006\f\b0\u0012\b\b1\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0015\u0018\u00010/H\u0016¢\u0006\u0004\bo\u0010pJ\u0019\u0010r\u001a\u0004\u0018\u00010\"2\u0006\u0010q\u001a\u00020\u0010H\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\"H\u0016¢\u0006\u0004\bu\u0010%J\u001b\u0010w\u001a\u00020\u0015*\u00020v2\u0006\u00102\u001a\u00028\u0000H\u0016¢\u0006\u0004\bw\u0010xJ\u001b\u0010y\u001a\u00020\u0015*\u00020v2\u0006\u0010q\u001a\u00020\u0010H\u0016¢\u0006\u0004\by\u0010zJ\u001f\u0010{\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010&\u001a\u0004\u0018\u00010\"H\u0010¢\u0006\u0004\b{\u0010|J\u001b\u0010}\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\"H\u0010¢\u0006\u0004\b}\u0010~J\u0012\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0012\u0010\u0082\u0001\u001a\u00020\u007fH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001R#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b}\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001d\u00104\u001a\u0002038\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b{\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010!R\u0017\u0010\u008c\u0001\u001a\u00020\u007f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0081\u0001R\u0017\u0010&\u001a\u0004\u0018\u00010\"8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010HR\u0016\u0010\u008e\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u000fR\u0016\u0010\u0090\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u000fR\u0016\u0010\u0091\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u000fR\u001f\u0010\u0094\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\r\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004R\u0015\u0010\u0098\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0097\u00018\u0002X\u0082\u0004R\u0015\u0010\u0099\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0097\u00018\u0002X\u0082\u0004¨\u0006\u009a\u0001"}, d2 = {"Lkotlinx/coroutines/p;", "T", "Lkotlinx/coroutines/g1;", "Lkotlinx/coroutines/n;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/a4;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "Q", "()Z", "", "cause", "p", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function0;", "", "block", "l", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "n", "(Lkotlinx/coroutines/internal/u0;Ljava/lang/Throwable;)V", "o0", "m0", "Lkotlinx/coroutines/m1;", "J", "()Lkotlinx/coroutines/m1;", "", "handler", "L", "(Ljava/lang/Object;)V", "state", "U", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "s", "(I)V", "R", "Lkotlinx/coroutines/a3;", "proposedUpdate", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "idempotent", "g0", "(Lkotlinx/coroutines/a3;Ljava/lang/Object;ILkotlin/jvm/functions/Function3;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/x0;", "n0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/internal/x0;", "", "j", "(Ljava/lang/Object;)Ljava/lang/Void;", "r", "()V", "j0", "b0", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "g", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "i", "X", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/m;", "k", "(Lkotlinx/coroutines/m;Ljava/lang/Throwable;)V", "m", "(Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lkotlinx/coroutines/m2;", "parent", "t", "(Lkotlinx/coroutines/m2;)Ljava/lang/Throwable;", "x", "a0", "Lkotlin/Result;", "result", "resumeWith", "Lkotlin/Function1;", "G", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "index", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "Lkotlinx/coroutines/CompletionHandler;", "Y", "(Lkotlin/jvm/functions/Function1;)V", "P", "(Lkotlinx/coroutines/m;)V", "e0", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function3;)V", "q", "S", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "q0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "exception", "c0", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "O", "Lkotlinx/coroutines/m0;", "h0", "(Lkotlinx/coroutines/m0;Ljava/lang/Object;)V", "w", "(Lkotlinx/coroutines/m0;Ljava/lang/Throwable;)V", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "W", "Lkotlin/coroutines/Continuation;", "c", "()Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "u", "parentHandle", "A", "stateDebugRepresentation", "z", "isActive", "o", "isCompleted", "isCancelled", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,701:1\n227#1,10:705\n227#1,10:716\n1#2:702\n20#3:703\n20#3:704\n18#3:715\n17#3:726\n18#3,3:727\n17#3:730\n18#3,3:731\n18#3:738\n17#3,4:739\n57#4,2:734\n57#4,2:736\n57#4,2:743\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n239#1:705,10\n244#1:716,10\n69#1:703\n155#1:704\n242#1:715\n271#1:726\n272#1:727,3\n281#1:730\n282#1:731,3\n387#1:738\n390#1:739,4\n323#1:734,2\n333#1:736,2\n614#1:743,2\n*E\n"})
public class p<T> extends g1<T> implements n<T>, CoroutineStackFrame, a4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f110542f = AtomicIntegerFieldUpdater.newUpdater(p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110543g = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110544h = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Continuation<T> f110545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f110546e;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@qd.l Continuation<? super T> continuation, int i10) {
        super(i10);
        this.f110545d = continuation;
        this.f110546e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f109321a;
    }

    private final String A() {
        Object obj = f110543g.get(this);
        return obj instanceof a3 ? "Active" : obj instanceof s ? "Cancelled" : "Completed";
    }

    private final /* synthetic */ int B() {
        return this._decisionAndIndex$volatile;
    }

    private final /* synthetic */ Object D() {
        return this._parentHandle$volatile;
    }

    private final /* synthetic */ Object F() {
        return this._state$volatile;
    }

    private final m1 J() {
        m2 m2Var = (m2) getContext().e(m2.Z1);
        if (m2Var == null) {
            return null;
        }
        m1 m1VarB = q2.B(m2Var, false, new t(this), 1, null);
        androidx.concurrent.futures.c.a(f110544h, this, null, m1VarB);
        return m1VarB;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00aa, code lost:
    
        U(r14, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void L(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof d)) {
                if ((obj2 instanceof m) || (obj2 instanceof kotlinx.coroutines.internal.u0)) {
                    break;
                }
                if (obj2 instanceof c0) {
                    c0 c0Var = (c0) obj2;
                    if (!c0Var.d()) {
                        U(obj, obj2);
                        throw null;
                    }
                    if (obj2 instanceof s) {
                        if (obj2 == null) {
                            c0Var = null;
                        }
                        Throwable th = c0Var != null ? c0Var.f108955a : null;
                        if (obj instanceof m) {
                            k((m) obj, th);
                            return;
                        } else {
                            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            n((kotlinx.coroutines.internal.u0) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof b0) {
                    b0 b0Var = (b0) obj2;
                    if (b0Var.f108947b != null) {
                        U(obj, obj2);
                        throw null;
                    }
                    if (obj instanceof kotlinx.coroutines.internal.u0) {
                        return;
                    }
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    m mVar = (m) obj;
                    if (b0Var.h()) {
                        k(mVar, b0Var.f108950e);
                        return;
                    } else {
                        if (androidx.concurrent.futures.c.a(f110543g, this, obj2, b0.g(b0Var, null, mVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof kotlinx.coroutines.internal.u0) {
                        return;
                    }
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.c.a(f110543g, this, obj2, new b0(obj2, (m) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            } else if (androidx.concurrent.futures.c.a(f110543g, this, obj2, obj)) {
                return;
            }
        }
    }

    private final boolean Q() {
        if (!h1.d(this.f110387c)) {
            return false;
        }
        Continuation<T> continuation = this.f110545d;
        Intrinsics.n(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((kotlinx.coroutines.internal.l) continuation).q();
    }

    private final /* synthetic */ void R(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, Function1<? super Integer, Unit> function1) {
        while (true) {
            function1.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void T(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final void U(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private static final Unit d0(Function1 function1, Throwable th, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th);
        return Unit.f107790a;
    }

    public static /* synthetic */ void f0(p pVar, Object obj, int i10, Function3 function3, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            function3 = null;
        }
        pVar.e0(obj, i10, function3);
    }

    private final <R> Object g0(a3 a3Var, R r10, int i10, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3, Object obj) {
        if (r10 instanceof c0) {
            return r10;
        }
        if ((h1.c(i10) || obj != null) && !(function3 == null && !(a3Var instanceof m) && obj == null)) {
            return new b0(r10, a3Var instanceof m ? (m) a3Var : null, function3, obj, null, 16, null);
        }
        return r10;
    }

    public static Unit h(Function1 function1, Throwable th, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th);
        return Unit.f107790a;
    }

    private final /* synthetic */ void i0(int i10) {
        this._decisionAndIndex$volatile = i10;
    }

    private final Void j(Object obj) {
        throw new IllegalStateException(c6.a("Already resumed, but proposed with update ", obj));
    }

    private final /* synthetic */ void k0(Object obj) {
        this._parentHandle$volatile = obj;
    }

    private final void l(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            o0.b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final /* synthetic */ void l0(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean m0() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110542f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f110542f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final void n(kotlinx.coroutines.internal.u0<?> u0Var, Throwable th) {
        int i10 = f110542f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            u0Var.z(i10, th, getContext());
        } catch (Throwable th2) {
            o0.b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final <R> kotlinx.coroutines.internal.x0 n0(R r10, Object obj, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof a3)) {
                Object obj3 = obj;
                if ((obj2 instanceof b0) && obj3 != null && ((b0) obj2).f108949d == obj3) {
                    return q.f110558g;
                }
                return null;
            }
            R r11 = r10;
            Object obj4 = obj;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function32 = function3;
            if (androidx.concurrent.futures.c.a(f110543g, this, obj2, g0((a3) obj2, r11, this.f110387c, function32, obj4))) {
                r();
                return q.f110558g;
            }
            r10 = r11;
            function3 = function32;
            obj = obj4;
        }
    }

    private final boolean o0() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110542f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f110542f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final boolean p(Throwable th) {
        if (!Q()) {
            return false;
        }
        Continuation<T> continuation = this.f110545d;
        Intrinsics.n(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((kotlinx.coroutines.internal.l) continuation).s(th);
    }

    private final /* synthetic */ void p0(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, Function1<? super Integer, Integer> function1) {
        int i10;
        do {
            i10 = atomicIntegerFieldUpdater.get(obj);
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i10, ((Number) function1.invoke(Integer.valueOf(i10))).intValue()));
    }

    private final void r() {
        if (Q()) {
            return;
        }
        q();
    }

    private final void s(int i10) {
        if (m0()) {
            return;
        }
        h1.a(this, i10);
    }

    private final m1 u() {
        return (m1) f110544h.get(this);
    }

    @Override // kotlinx.coroutines.n
    public void G(T t10, @qd.m final Function1<? super Throwable, Unit> function1) {
        e0(t10, this.f110387c, function1 != null ? new Function3() { // from class: kotlinx.coroutines.o
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p.h(function1, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }

    @Override // kotlinx.coroutines.n
    public <R extends T> void M(R r10, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
        e0(r10, this.f110387c, function3);
    }

    @Override // kotlinx.coroutines.n
    public void O(@qd.l Object obj) {
        s(this.f110387c);
    }

    public final void P(@qd.l m mVar) {
        L(mVar);
    }

    @Override // kotlinx.coroutines.n
    @qd.m
    public Object S(T t10, @qd.m Object obj) {
        return n0(t10, obj, null);
    }

    @qd.l
    protected String W() {
        return "CancellableContinuation";
    }

    public final void X(@qd.l Throwable th) {
        if (p(th)) {
            return;
        }
        i(th);
        r();
    }

    @Override // kotlinx.coroutines.n
    public void Y(@qd.l Function1<? super Throwable, Unit> function1) {
        r.c(this, new m.a(function1));
    }

    @Override // kotlinx.coroutines.g1
    public void a(@qd.m Object obj, @qd.l Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof a3) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof c0) {
                return;
            }
            if (obj2 instanceof b0) {
                b0 b0Var = (b0) obj2;
                if (b0Var.h()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (androidx.concurrent.futures.c.a(f110543g, this, obj2, b0.g(b0Var, null, null, null, null, th3, 15, null))) {
                    b0Var.i(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (androidx.concurrent.futures.c.a(f110543g, this, obj2, new b0(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    public final void a0() {
        Throwable thB;
        Continuation<T> continuation = this.f110545d;
        kotlinx.coroutines.internal.l lVar = continuation instanceof kotlinx.coroutines.internal.l ? (kotlinx.coroutines.internal.l) continuation : null;
        if (lVar == null || (thB = lVar.B(this)) == null) {
            return;
        }
        q();
        i(thB);
    }

    @Override // kotlinx.coroutines.a4
    public void b(@qd.l kotlinx.coroutines.internal.u0<?> u0Var, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f110542f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        L(u0Var);
    }

    @JvmName(name = "resetStateReusable")
    public final boolean b0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if ((obj instanceof b0) && ((b0) obj).f108949d != null) {
            q();
            return false;
        }
        f110542f.set(this, 536870911);
        atomicReferenceFieldUpdater.set(this, d.f109321a);
        return true;
    }

    @Override // kotlinx.coroutines.g1
    @qd.l
    public final Continuation<T> c() {
        return this.f110545d;
    }

    @Override // kotlinx.coroutines.n
    @qd.m
    public Object c0(@qd.l Throwable th) {
        return n0(new c0(th, false, 2, null), null, null);
    }

    @Override // kotlinx.coroutines.g1
    @qd.m
    public Throwable d(@qd.m Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.g1
    public <T> T e(@qd.m Object obj) {
        return obj instanceof b0 ? (T) ((b0) obj).f108946a : obj;
    }

    public final <R> void e0(R r10, int i10, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a3)) {
                R r11 = r10;
                Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function32 = function3;
                if (obj instanceof s) {
                    s sVar = (s) obj;
                    if (sVar.h()) {
                        if (function32 != null) {
                            m(function32, sVar.f108955a, r11);
                            return;
                        }
                        return;
                    }
                }
                j(r11);
                throw null;
            }
            R r12 = r10;
            int i11 = i10;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function33 = function3;
            if (androidx.concurrent.futures.c.a(f110543g, this, obj, g0((a3) obj, r12, i11, function33, null))) {
                r();
                s(i11);
                return;
            } else {
                r10 = r12;
                i10 = i11;
                function3 = function33;
            }
        }
    }

    @Override // kotlinx.coroutines.g1
    @qd.m
    public Object g() {
        return f110543g.get(this);
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @qd.m
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.f110545d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    @qd.l
    public CoroutineContext getContext() {
        return this.f110546e;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @qd.m
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.n
    public void h0(@qd.l m0 m0Var, T t10) {
        Continuation<T> continuation = this.f110545d;
        kotlinx.coroutines.internal.l lVar = continuation instanceof kotlinx.coroutines.internal.l ? (kotlinx.coroutines.internal.l) continuation : null;
        f0(this, t10, (lVar != null ? lVar.f110458d : null) == m0Var ? 4 : this.f110387c, null, 4, null);
    }

    @Override // kotlinx.coroutines.n
    public boolean i(@qd.m Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110543g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof a3)) {
                return false;
            }
        } while (!androidx.concurrent.futures.c.a(f110543g, this, obj, new s(this, th, (obj instanceof m) || (obj instanceof kotlinx.coroutines.internal.u0))));
        a3 a3Var = (a3) obj;
        if (a3Var instanceof m) {
            k((m) obj, th);
        } else if (a3Var instanceof kotlinx.coroutines.internal.u0) {
            n((kotlinx.coroutines.internal.u0) obj, th);
        }
        r();
        s(this.f110387c);
        return true;
    }

    @Override // kotlinx.coroutines.n
    public boolean isActive() {
        return f110543g.get(this) instanceof a3;
    }

    @Override // kotlinx.coroutines.n
    public boolean isCancelled() {
        return f110543g.get(this) instanceof s;
    }

    @Override // kotlinx.coroutines.n
    public void j0() {
        m1 m1VarJ = J();
        if (m1VarJ != null && o()) {
            m1VarJ.dispose();
            f110544h.set(this, z2.f110858a);
        }
    }

    public final void k(@qd.l m mVar, @qd.m Throwable th) {
        try {
            mVar.e(th);
        } catch (Throwable th2) {
            o0.b(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final <R> void m(@qd.l Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3, @qd.l Throwable th, R r10) {
        try {
            function3.r(th, r10, getContext());
        } catch (Throwable th2) {
            o0.b(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // kotlinx.coroutines.n
    public boolean o() {
        return !(f110543g.get(this) instanceof a3);
    }

    public final void q() {
        m1 m1VarU = u();
        if (m1VarU == null) {
            return;
        }
        m1VarU.dispose();
        f110544h.set(this, z2.f110858a);
    }

    @Override // kotlinx.coroutines.n
    @qd.m
    public <R extends T> Object q0(R r10, @qd.m Object obj, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
        return n0(r10, obj, function3);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@qd.l Object obj) {
        f0(this, e0.c(obj, this), this.f110387c, null, 4, null);
    }

    @qd.l
    public Throwable t(@qd.l m2 m2Var) {
        return m2Var.f0();
    }

    @qd.l
    public String toString() {
        return W() + '(' + w0.c(this.f110545d) + "){" + A() + "}@" + w0.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.n
    public void w(@qd.l m0 m0Var, @qd.l Throwable th) {
        Continuation<T> continuation = this.f110545d;
        Object[] objArr = 0;
        kotlinx.coroutines.internal.l lVar = continuation instanceof kotlinx.coroutines.internal.l ? (kotlinx.coroutines.internal.l) continuation : null;
        f0(this, new c0(th, false, 2, objArr == true ? 1 : 0), (lVar != null ? lVar.f110458d : null) == m0Var ? 4 : this.f110387c, null, 4, null);
    }

    @qd.m
    @PublishedApi
    public final Object x() {
        m2 m2Var;
        boolean zQ = Q();
        if (o0()) {
            if (u() == null) {
                J();
            }
            if (zQ) {
                a0();
            }
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        if (zQ) {
            a0();
        }
        Object obj = f110543g.get(this);
        if (obj instanceof c0) {
            throw ((c0) obj).f108955a;
        }
        if (!h1.c(this.f110387c) || (m2Var = (m2) getContext().e(m2.Z1)) == null || m2Var.isActive()) {
            return e(obj);
        }
        CancellationException cancellationExceptionF0 = m2Var.f0();
        a(obj, cancellationExceptionF0);
        throw cancellationExceptionF0;
    }

    @qd.m
    public final Object z() {
        return f110543g.get(this);
    }
}