package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.c1;
import androidx.compose.foundation.gestures.d1;
import androidx.compose.foundation.interaction.a;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B7\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\"H\u0082@¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b%\u0010&J\u001f\u0010+\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010\u001dJ3\u00105\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u001b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001bH\u0002¢\u0006\u0004\b9\u0010\u001dJ'\u0010;\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J'\u0010?\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J'\u0010B\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ'\u0010E\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ'\u0010H\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010>\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ'\u0010M\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020.2\u0006\u0010K\u001a\u00020.2\u0006\u0010L\u001a\u000202H\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010Q\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020.2\u0006\u0010P\u001a\u000202H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u001b2\u0006\u0010O\u001a\u00020.H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u001bH\u0002¢\u0006\u0004\bU\u0010\u001dJO\u0010^\u001a\u00020\u001b2=\u0010]\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110W¢\u0006\f\bX\u0012\b\bY\u0012\u0004\b\b(Z\u0012\u0004\u0012\u00020\u001b0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0[\u0012\u0006\u0012\u0004\u0018\u00010\\0VH¦@¢\u0006\u0004\b^\u0010_J\u0017\u0010a\u001a\u00020\u001b2\u0006\u0010`\u001a\u000202H&¢\u0006\u0004\ba\u00108J\u0017\u0010b\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\"H&¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\bH&¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u001bH\u0016¢\u0006\u0004\bf\u0010\u001dJ\u000f\u0010g\u001a\u00020\u001bH\u0004¢\u0006\u0004\bg\u0010\u001dJ\u0017\u0010i\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020hH\u0016¢\u0006\u0004\bi\u0010jJ'\u0010m\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bm\u0010nJ\u001f\u0010p\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020o2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\u001bH\u0016¢\u0006\u0004\br\u0010\u001dJ\u0017\u0010s\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020.H\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u001bH\u0016¢\u0006\u0004\bu\u0010\u001dJ\r\u0010v\u001a\u00020\u001b¢\u0006\u0004\bv\u0010\u001dJO\u0010x\u001a\u00020\u001b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010w\u001a\u00020\b¢\u0006\u0004\bx\u0010yJ\u0015\u0010z\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\bz\u0010{R&\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001RA\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0013\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\n\u001a\u00020\b2\u0007\u0010\u0082\u0001\u001a\u00020\b8\u0004@BX\u0084\u000e¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010eR-\u0010\f\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R#\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0084\u0001R!\u0010\u0096\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u009f\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u0088\u0001\u001a\u0005\b\u009c\u0001\u0010e\"\u0006\b\u009d\u0001\u0010\u009e\u0001R(\u0010£\u0001\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010\u0088\u0001\u001a\u0005\b¡\u0001\u0010e\"\u0006\b¢\u0001\u0010\u009e\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0019\u0010¹\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010:\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u0019\u0010Á\u0001\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010¸\u0001R\u0017\u0010Ä\u0001\u001a\u00020=8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0017\u0010Ç\u0001\u001a\u00020G8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0017\u0010Ê\u0001\u001a\u00020A8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u0017\u0010Í\u0001\u001a\u00020D8BX\u0082\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001¨\u0006Î\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/e2;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Ls0/g;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/i3;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/t0;", "", "canDrag", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/u3;", "orientationLock", "<init>", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;)V", "Lt0/h;", "cd", "()Lt0/h;", "Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/d1;", "ad", "()Lkotlinx/coroutines/channels/p;", "Landroidx/compose/foundation/gestures/o5;", "bd", "()Landroidx/compose/foundation/gestures/o5;", "", "md", "()V", "Landroidx/compose/foundation/gestures/d1$c;", "event", "Vc", "(Landroidx/compose/foundation/gestures/d1$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/d1$d;", "Wc", "(Landroidx/compose/foundation/gestures/d1$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Uc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Zc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;)V", "dd", "Landroidx/compose/ui/input/pointer/f0;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Lo0/g;", "initialTouchSlopPositionChange", "verifyConsumptionInFinalPass", "Mc", "(Landroidx/compose/ui/input/pointer/f0;JJZ)V", "Oc", "(J)V", "Kc", "touchSlopDetector", "Lc", "(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;)V", "Landroidx/compose/foundation/gestures/c1$a;", "state", "Yc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$a;)V", "Landroidx/compose/foundation/gestures/c1$c;", "Tc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$c;)V", "Landroidx/compose/foundation/gestures/c1$b;", "Sc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$b;)V", "Landroidx/compose/foundation/gestures/c1$d;", "Xc", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;Landroidx/compose/foundation/gestures/c1$d;)V", "down", "slopTriggerChange", "overSlopOffset", "gd", "(Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;J)V", "change", "dragAmount", "fd", "(Landroidx/compose/ui/input/pointer/f0;J)V", "hd", "(Landroidx/compose/ui/input/pointer/f0;)V", "ed", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d1$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "yc", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startedPosition", "Qc", "Rc", "(Landroidx/compose/foundation/gestures/d1$d;)V", "ld", "()Z", "Qb", "Hc", "Ls0/f;", "Y5", "(Ls0/f;)Z", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "Ls0/c;", "v8", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V", "Ba", "t7", "(Landroidx/compose/ui/input/pointer/f0;)Z", "s4", "xc", "shouldResetPointerInputHandling", "nd", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/u3;Z)V", "Pc", "(Landroidx/compose/foundation/gestures/d1;)V", "s", "Landroidx/compose/foundation/gestures/u3;", "Gc", "()Landroidx/compose/foundation/gestures/u3;", "kd", "(Landroidx/compose/foundation/gestures/u3;)V", "value", "t", "Lkotlin/jvm/functions/Function1;", "Cc", "()Lkotlin/jvm/functions/Function1;", "u", "Z", "Ec", "v", "Landroidx/compose/foundation/interaction/j;", "Fc", "()Landroidx/compose/foundation/interaction/j;", "Landroidx/compose/ui/node/j;", "w", "Landroidx/compose/ui/node/j;", "gestureNode", "x", "_canDrag", "y", "Lkotlinx/coroutines/channels/p;", "channel", "Landroidx/compose/foundation/interaction/a$b;", "z", "Landroidx/compose/foundation/interaction/a$b;", "dragInteraction", "A", "Ic", "id", "(Z)V", "isListeningForEvents", "B", "Jc", "jd", "isListeningForPointerInputEvents", "C", "Landroidx/compose/foundation/gestures/c1$a;", "_awaitDownState", "D", "Landroidx/compose/foundation/gestures/c1$d;", "_draggingState", "E", "Landroidx/compose/foundation/gestures/c1$c;", "_awaitTouchSlopState", "F", "Landroidx/compose/foundation/gestures/c1$b;", "_awaitGesturePickupState", "Landroidx/compose/foundation/gestures/c1;", "G", "Landroidx/compose/foundation/gestures/c1;", "currentDragState", "H", "Lt0/h;", "velocityTracker", "I", "J", "previousPositionOnScreen", "L", "Landroidx/compose/foundation/gestures/o5;", "Landroidx/compose/foundation/gestures/a3;", "M", "Landroidx/compose/foundation/gestures/a3;", "indirectPointerInputDragCycleDetector", "Q", "nodeOffset", "zc", "()Landroidx/compose/foundation/gestures/c1$a;", "awaitDownState", "Dc", "()Landroidx/compose/foundation/gestures/c1$d;", "draggingState", "Bc", "()Landroidx/compose/foundation/gestures/c1$c;", "awaitTouchSlopState", "Ac", "()Landroidx/compose/foundation/gestures/c1$b;", "awaitGesturePickupState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1162:1\n1#2:1163\n118#3:1164\n35#3,5:1165\n119#3:1170\n118#3:1171\n35#3,5:1172\n119#3:1177\n118#3:1178\n35#3,5:1179\n119#3:1184\n88#3:1187\n35#3,5:1188\n89#3:1193\n103#3:1194\n35#3,5:1195\n104#3:1200\n118#3:1201\n35#3,5:1202\n119#3:1207\n118#3:1208\n35#3,5:1209\n119#3:1214\n273#4:1185\n273#4:1186\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DragGestureNode\n*L\n805#1:1164\n805#1:1165,5\n805#1:1170\n814#1:1171\n814#1:1172,5\n814#1:1177\n836#1:1178\n836#1:1179,5\n836#1:1184\n948#1:1187\n948#1:1188,5\n948#1:1193\n949#1:1194\n949#1:1195,5\n949#1:1200\n980#1:1201\n980#1:1202,5\n980#1:1207\n982#1:1208\n982#1:1209,5\n982#1:1214\n866#1:1185\n882#1:1186\n*E\n"})
public abstract class e2 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.f2, s0.g, androidx.compose.ui.node.h, androidx.compose.foundation.i3 {
    public static final int X = 8;
    private boolean A;
    private boolean B;

    @qd.m
    private c1.a C;

    @qd.m
    private c1.d D;

    @qd.m
    private c1.c E;

    @qd.m
    private c1.b F;

    @qd.m
    private c1 G;

    @qd.m
    private t0.h H;
    private long I;

    @qd.m
    private o5 L;

    @qd.m
    private a3 M;
    private long Q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private u3 f8399s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.input.pointer.t0, Boolean> f8400t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f8401u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.j f8402v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.node.j f8403w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f8404x = new Function1() { // from class: androidx.compose.foundation.gestures.d2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(e2.sc(this.f8397a, (androidx.compose.ui.input.pointer.t0) obj));
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.channels.p<d1> f8405y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private a.b f8406z;

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8407a;

        static {
            int[] iArr = new int[c1.a.EnumC0060a.values().length];
            try {
                iArr[c1.a.EnumC0060a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f8407a = iArr;
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {}, l = {634}, m = "processDragCancel", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8408a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8410c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8408a = obj;
            this.f8410c |= Integer.MIN_VALUE;
            return e2.this.Uc(this);
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0, 1, 1}, l = {616, 619}, m = "processDragStart", n = {"event", "event", "interaction"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8413c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8415e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8413c = obj;
            this.f8415e |= Integer.MIN_VALUE;
            return e2.this.Vc(null, this);
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", i = {0}, l = {626}, m = "processDragStop", n = {"event"}, s = {"L$0"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f8417b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8419d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8417b = obj;
            this.f8419d |= Integer.MIN_VALUE;
            return e2.this.Wc(null, this);
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", f = "Draggable.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5}, l = {v.g.f39486p, v.g.f39488r, 512, 519, 521, 524}, m = "invokeSuspend", n = {"$this$launch", "event", "$this$launch", "event", "$this$launch", "event", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f8420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f8423d;

        /* JADX INFO: compiled from: Draggable.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0002\u0012\b\b\u0003\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00050\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/d1$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "processDelta", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", f = "Draggable.kt", i = {0}, l = {515}, m = "invokeSuspend", n = {"processDelta"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<Function1<? super d1.b, ? extends Unit>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f8425a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f8426b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f8427c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<d1> f8428d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e2 f8429e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.ObjectRef<d1> objectRef, e2 e2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8428d = objectRef;
                this.f8429e = e2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8428d, this.f8429e, continuation);
                aVar.f8427c = obj;
                return aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0047 -> B:25:0x0059). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0053 -> B:24:0x0056). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Function1 function1;
                d1 d1Var;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8426b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    function1 = (Function1) this.f8427c;
                    d1Var = this.f8428d.f108336a;
                    if (d1Var instanceof d1.d) {
                    }
                    return Unit.f107790a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.ObjectRef<d1> objectRef = (Ref.ObjectRef) this.f8425a;
                function1 = (Function1) this.f8427c;
                ResultKt.n(obj);
                T t10 = (d1) obj;
                objectRef.f108336a = t10;
                d1Var = this.f8428d.f108336a;
                if (!(d1Var instanceof d1.d) || (d1Var instanceof d1.a)) {
                    return Unit.f107790a;
                }
                t10 = 0;
                d1.b bVar = d1Var instanceof d1.b ? (d1.b) d1Var : null;
                if (bVar != null) {
                    function1.invoke(bVar);
                }
                objectRef = this.f8428d;
                kotlinx.coroutines.channels.p pVar = this.f8429e.f8405y;
                if (pVar != null) {
                    this.f8427c = function1;
                    this.f8425a = objectRef;
                    this.f8426b = 1;
                    obj = pVar.X(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    T t102 = (d1) obj;
                }
                objectRef.f108336a = t102;
                d1Var = this.f8428d.f108336a;
                if (d1Var instanceof d1.d) {
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Function1<? super d1.b, Unit> function1, Continuation<? super Unit> continuation) {
                return ((a) create(function1, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = e2.this.new e(continuation);
            eVar.f8423d = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
        
            if (r7.Uc(r6) != r0) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Path cross not found for [B:44:0x00d8, B:40:0x00bf], limit reached: 56 */
        /* JADX WARN: Path cross not found for [B:46:0x00dc, B:19:0x005c], limit reached: 56 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[PHI: r1 r3
          0x0032: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x002f, B:36:0x00b6] A[DONT_GENERATE, DONT_INLINE]
          0x0032: PHI (r3v8 kotlinx.coroutines.r0) = (r3v5 kotlinx.coroutines.r0), (r3v11 kotlinx.coroutines.r0) binds: [B:13:0x002f, B:36:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[PHI: r4
          0x005c: PHI (r4v7 kotlinx.coroutines.r0) = 
          (r4v0 kotlinx.coroutines.r0)
          (r4v3 kotlinx.coroutines.r0)
          (r4v3 kotlinx.coroutines.r0)
          (r4v3 kotlinx.coroutines.r0)
          (r4v5 kotlinx.coroutines.r0)
          (r4v8 kotlinx.coroutines.r0)
         binds: [B:18:0x0054, B:45:0x00da, B:47:0x00e9, B:41:0x00d3, B:30:0x008c, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00bf A[Catch: CancellationException -> 0x00d6, TryCatch #2 {CancellationException -> 0x00d6, blocks: (B:38:0x00b9, B:40:0x00bf, B:44:0x00d8, B:46:0x00dc), top: B:59:0x00b9 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00d8 A[Catch: CancellationException -> 0x00d6, TryCatch #2 {CancellationException -> 0x00d6, blocks: (B:38:0x00b9, B:40:0x00bf, B:44:0x00d8, B:46:0x00dc), top: B:59:0x00b9 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008c -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d3 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00da -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00e9 -> B:19:0x005c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f9 -> B:11:0x0025). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.r0 r0Var;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Ref.ObjectRef objectRef3;
            kotlinx.coroutines.r0 r0Var2;
            kotlinx.coroutines.r0 r0Var3;
            T t10;
            e2 e2Var;
            a aVar;
            T t11;
            T t12;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (this.f8422c) {
                case 0:
                    ResultKt.n(obj);
                    r0Var = (kotlinx.coroutines.r0) this.f8423d;
                    if (!kotlinx.coroutines.s0.k(r0Var)) {
                        objectRef = new Ref.ObjectRef();
                        kotlinx.coroutines.channels.p pVar = e2.this.f8405y;
                        if (pVar == null) {
                            objectRef2 = objectRef;
                            t11 = 0;
                            objectRef.f108336a = t11;
                            t12 = objectRef2.f108336a;
                            if (t12 instanceof d1.c) {
                            }
                            return coroutineSingletons;
                        }
                        this.f8423d = r0Var;
                        this.f8420a = objectRef;
                        this.f8421b = objectRef;
                        this.f8422c = 1;
                        obj = pVar.X(this);
                        if (obj != coroutineSingletons) {
                            objectRef2 = objectRef;
                            t11 = (d1) obj;
                            objectRef.f108336a = t11;
                            t12 = objectRef2.f108336a;
                            if (t12 instanceof d1.c) {
                                this.f8423d = r0Var;
                                this.f8420a = objectRef2;
                                this.f8421b = null;
                                this.f8422c = 2;
                                if (e2.this.Vc((d1.c) t12, this) != coroutineSingletons) {
                                    objectRef3 = objectRef2;
                                    r0Var2 = r0Var;
                                    e2Var = e2.this;
                                    aVar = new a(objectRef3, e2Var, null);
                                    this.f8423d = r0Var2;
                                    this.f8420a = objectRef3;
                                    this.f8422c = 3;
                                    if (e2Var.yc(aVar, this) != coroutineSingletons) {
                                        r0Var = r0Var2;
                                        try {
                                        } catch (CancellationException unused) {
                                            r0Var3 = r0Var;
                                            e2 e2Var2 = e2.this;
                                            this.f8423d = r0Var3;
                                            this.f8420a = null;
                                            this.f8422c = 6;
                                            break;
                                        }
                                        t10 = objectRef3.f108336a;
                                        if (t10 instanceof d1.d) {
                                            e2 e2Var3 = e2.this;
                                            Intrinsics.n(t10, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");
                                            this.f8423d = r0Var;
                                            this.f8420a = null;
                                            this.f8422c = 4;
                                            if (e2Var3.Wc((d1.d) t10, this) != coroutineSingletons) {
                                                if (!kotlinx.coroutines.s0.k(r0Var)) {
                                                }
                                            }
                                        } else {
                                            if (t10 instanceof d1.a) {
                                                e2 e2Var4 = e2.this;
                                                this.f8423d = r0Var;
                                                this.f8420a = null;
                                                this.f8422c = 5;
                                                if (e2Var4.Uc(this) != coroutineSingletons) {
                                                }
                                            }
                                            if (!kotlinx.coroutines.s0.k(r0Var)) {
                                                return Unit.f107790a;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    break;
                case 1:
                    objectRef = (Ref.ObjectRef) this.f8421b;
                    objectRef2 = (Ref.ObjectRef) this.f8420a;
                    r0Var = (kotlinx.coroutines.r0) this.f8423d;
                    ResultKt.n(obj);
                    t11 = (d1) obj;
                    objectRef.f108336a = t11;
                    t12 = objectRef2.f108336a;
                    if (t12 instanceof d1.c) {
                    }
                    return coroutineSingletons;
                case 2:
                    objectRef3 = (Ref.ObjectRef) this.f8420a;
                    r0Var2 = (kotlinx.coroutines.r0) this.f8423d;
                    ResultKt.n(obj);
                    e2Var = e2.this;
                    aVar = new a(objectRef3, e2Var, null);
                    this.f8423d = r0Var2;
                    this.f8420a = objectRef3;
                    this.f8422c = 3;
                    if (e2Var.yc(aVar, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                case 3:
                    objectRef3 = (Ref.ObjectRef) this.f8420a;
                    r0Var2 = (kotlinx.coroutines.r0) this.f8423d;
                    try {
                        ResultKt.n(obj);
                    } catch (CancellationException unused2) {
                        r0Var3 = r0Var2;
                        e2 e2Var22 = e2.this;
                        this.f8423d = r0Var3;
                        this.f8420a = null;
                        this.f8422c = 6;
                    }
                    r0Var = r0Var2;
                    t10 = objectRef3.f108336a;
                    if (t10 instanceof d1.d) {
                    }
                    break;
                case 4:
                    r0Var3 = (kotlinx.coroutines.r0) this.f8423d;
                    try {
                        ResultKt.n(obj);
                    } catch (CancellationException unused3) {
                        e2 e2Var222 = e2.this;
                        this.f8423d = r0Var3;
                        this.f8420a = null;
                        this.f8422c = 6;
                    }
                    r0Var = r0Var3;
                    if (!kotlinx.coroutines.s0.k(r0Var)) {
                    }
                    break;
                case 5:
                    r0Var3 = (kotlinx.coroutines.r0) this.f8423d;
                    ResultKt.n(obj);
                    r0Var = r0Var3;
                    if (!kotlinx.coroutines.s0.k(r0Var)) {
                    }
                    break;
                case 6:
                    r0Var3 = (kotlinx.coroutines.r0) this.f8423d;
                    ResultKt.n(obj);
                    r0Var = r0Var3;
                    if (!kotlinx.coroutines.s0.k(r0Var)) {
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public e2(@qd.l Function1<? super androidx.compose.ui.input.pointer.t0, Boolean> function1, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m u3 u3Var) {
        this.f8399s = u3Var;
        this.f8400t = function1;
        this.f8401u = z10;
        this.f8402v = jVar;
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.I = o0.g.f114493e;
        aVar.getClass();
        this.Q = o0.g.f114491c;
    }

    private final c1.b Ac() {
        c1.b bVar = this.F;
        if (bVar != null) {
            return bVar;
        }
        c1.b bVar2 = new c1.b(null, 0L, null, 7, null);
        this.F = bVar2;
        return bVar2;
    }

    private final c1.c Bc() {
        c1.c cVar = this.E;
        if (cVar != null) {
            return cVar;
        }
        c1.c cVar2 = new c1.c(null, 0L, false, 7, null);
        this.E = cVar2;
        return cVar2;
    }

    private final c1.d Dc() {
        c1.d dVar = this.D;
        if (dVar != null) {
            return dVar;
        }
        c1.d dVar2 = new c1.d(0L, 1, null);
        this.D = dVar2;
        return dVar2;
    }

    private final void Kc() {
        c1.a aVarZc = zc();
        aVarZc.c(c1.a.EnumC0060a.NotInitialized);
        aVarZc.d(false);
        this.G = aVarZc;
    }

    private final void Lc(androidx.compose.ui.input.pointer.f0 f0Var, long j10, o5 o5Var) {
        c1.b bVarAc = Ac();
        bVarAc.d(f0Var);
        bVarAc.e(j10);
        o5.i(o5Var, 0L, 1, null);
        bVarAc.f(o5Var);
        this.G = bVarAc;
    }

    private final void Mc(androidx.compose.ui.input.pointer.f0 f0Var, long j10, long j11, boolean z10) {
        c1.c cVarBc = Bc();
        cVarBc.d(f0Var);
        cVarBc.e(j10);
        o5 o5Var = this.L;
        if (o5Var == null) {
            this.L = new o5(this.f8399s, 0L, 2, null);
        } else {
            if (o5Var != null) {
                o5Var.j(this.f8399s);
            }
            o5 o5Var2 = this.L;
            if (o5Var2 != null) {
                o5Var2.h(j11);
            }
        }
        cVarBc.f(z10);
        this.G = cVarBc;
    }

    static void Nc(e2 e2Var, androidx.compose.ui.input.pointer.f0 f0Var, long j10, long j11, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveToAwaitTouchSlopState-aWI9W7U");
        }
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        }
        long j12 = j11;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        e2Var.Mc(f0Var, j10, j12, z10);
    }

    private final void Oc(long j10) {
        c1.d dVarDc = Dc();
        dVarDc.b(j10);
        this.G = dVarDc;
    }

    private final void Sc(androidx.compose.ui.input.pointer.s sVar, androidx.compose.ui.input.pointer.u uVar, c1.b bVar) {
        boolean z10;
        if (uVar != androidx.compose.ui.input.pointer.u.Final) {
            return;
        }
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z10 = true;
                break;
            } else {
                if (listE.get(i11).J()) {
                    z10 = false;
                    break;
                }
                i11++;
            }
        }
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
        int size2 = listE2.size();
        while (true) {
            if (i10 >= size2) {
                break;
            }
            if (!listE2.get(i10).z()) {
                i10++;
            } else if (!sVar.e().isEmpty()) {
                if (z10) {
                    long jX = ((androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e())).x();
                    androidx.compose.ui.input.pointer.f0 f0VarA = bVar.a();
                    Intrinsics.m(f0VarA);
                    long jV = o0.g.v(jX, f0VarA.x());
                    androidx.compose.ui.input.pointer.f0 f0VarA2 = bVar.a();
                    if (f0VarA2 == null) {
                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                    }
                    Nc(this, f0VarA2, bVar.b(), jV, false, 8, null);
                    return;
                }
                return;
            }
        }
        Kc();
    }

    private final void Tc(androidx.compose.ui.input.pointer.s sVar, androidx.compose.ui.input.pointer.u uVar, c1.c cVar) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        if (uVar == androidx.compose.ui.input.pointer.u.Initial) {
            return;
        }
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        while (true) {
            f0Var = null;
            if (i10 >= size) {
                f0Var2 = null;
                break;
            }
            f0Var2 = listE.get(i10);
            if (androidx.compose.ui.input.pointer.e0.d(f0Var2.u(), cVar.b())) {
                break;
            } else {
                i10++;
            }
        }
        androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
        if (f0Var4 == null) {
            List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
            int size2 = listE2.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    f0Var3 = null;
                    break;
                }
                f0Var3 = listE2.get(i11);
                if (f0Var3.z()) {
                    break;
                } else {
                    i11++;
                }
            }
            f0Var4 = f0Var3;
            if (f0Var4 == null) {
                Kc();
                return;
            }
            cVar.e(f0Var4.u());
        }
        if (uVar == androidx.compose.ui.input.pointer.u.Main) {
            if (f0Var4.J()) {
                androidx.compose.ui.input.pointer.f0 f0VarA = cVar.a();
                if (f0VarA == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                }
                long jB = cVar.b();
                o5 o5Var = this.L;
                if (o5Var == null) {
                    throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                }
                Lc(f0VarA, jB, o5Var);
            } else if (androidx.compose.ui.input.pointer.t.e(f0Var4)) {
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar.e();
                int size3 = listE3.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size3) {
                        break;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var5 = listE3.get(i12);
                    if (f0Var5.z()) {
                        f0Var = f0Var5;
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var6 = f0Var;
                if (f0Var6 == null) {
                    Kc();
                } else {
                    cVar.e(f0Var6.u());
                }
            } else {
                long jE = o5.e(bd(), androidx.compose.ui.input.pointer.t.m(f0Var4), x1.r0((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G()), f0Var4.G()), false, 4, null);
                if (androidx.compose.foundation.k2.f9700l) {
                    if ((9223372034707292159L & jE) != o0.d.f114479d) {
                        boolean zT7 = t7(f0Var4);
                        androidx.compose.foundation.i3 i3VarC = androidx.compose.foundation.l3.c(this);
                        boolean z10 = i3VarC != null && i3VarC.t7(f0Var4);
                        if (zT7 || !z10) {
                            f0Var4.a();
                            androidx.compose.ui.input.pointer.f0 f0VarA2 = cVar.a();
                            Intrinsics.m(f0VarA2);
                            gd(f0VarA2, f0Var4, jE);
                            fd(f0Var4, jE);
                            Oc(f0Var4.u());
                        } else {
                            cVar.f(true);
                        }
                    } else {
                        cVar.f(true);
                    }
                } else if ((9223372034707292159L & jE) != o0.d.f114479d) {
                    f0Var4.a();
                    androidx.compose.ui.input.pointer.f0 f0VarA3 = cVar.a();
                    Intrinsics.m(f0VarA3);
                    gd(f0VarA3, f0Var4, jE);
                    fd(f0Var4, jE);
                    Oc(f0Var4.u());
                } else {
                    cVar.f(true);
                }
            }
        }
        if (uVar == androidx.compose.ui.input.pointer.u.Final && cVar.c()) {
            if (!f0Var4.J()) {
                cVar.f(false);
                return;
            }
            androidx.compose.ui.input.pointer.f0 f0VarA4 = cVar.a();
            if (f0VarA4 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
            }
            long jB2 = cVar.b();
            o5 o5Var2 = this.L;
            if (o5Var2 == null) {
                throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
            }
            Lc(f0VarA4, jB2, o5Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Uc(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f8410c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8410c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f8408a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f8410c;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (i11 == 0) {
            ResultKt.n(obj);
            a.b bVar2 = this.f8406z;
            if (bVar2 != null) {
                androidx.compose.foundation.interaction.j jVar = this.f8402v;
                if (jVar != null) {
                    a.C0069a c0069a = new a.C0069a(bVar2);
                    bVar.f8410c = 1;
                    if (jVar.b(c0069a, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            androidx.compose.ui.unit.d0.f37227b.getClass();
            Rc(new d1.d(androidx.compose.ui.unit.d0.f37228c, false, defaultConstructorMarker));
            return Unit.f107790a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.n(obj);
        this.f8406z = null;
        androidx.compose.ui.unit.d0.f37227b.getClass();
        Rc(new d1.d(androidx.compose.ui.unit.d0.f37228c, false, defaultConstructorMarker));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Vc(d1.c cVar, Continuation<? super Unit> continuation) {
        c cVar2;
        androidx.compose.foundation.interaction.j jVar;
        a.b bVar;
        d1.c cVar3;
        a.b bVar2;
        if (continuation instanceof c) {
            cVar2 = (c) continuation;
            int i10 = cVar2.f8415e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f8415e = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(continuation);
            }
        }
        Object obj = cVar2.f8413c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f8415e;
        if (i11 == 0) {
            ResultKt.n(obj);
            a.b bVar3 = this.f8406z;
            if (bVar3 != null && (jVar = this.f8402v) != null) {
                a.C0069a c0069a = new a.C0069a(bVar3);
                cVar2.f8411a = cVar;
                cVar2.f8415e = 1;
                if (jVar.b(c0069a, cVar2) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            this.f8406z = bVar;
            Qc(cVar.a());
            return Unit.f107790a;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (a.b) cVar2.f8412b;
            cVar3 = (d1.c) cVar2.f8411a;
            ResultKt.n(obj);
            bVar = bVar2;
            cVar = cVar3;
            this.f8406z = bVar;
            Qc(cVar.a());
            return Unit.f107790a;
        }
        cVar = (d1.c) cVar2.f8411a;
        ResultKt.n(obj);
        bVar = new a.b();
        androidx.compose.foundation.interaction.j jVar2 = this.f8402v;
        if (jVar2 != null) {
            cVar2.f8411a = cVar;
            cVar2.f8412b = bVar;
            cVar2.f8415e = 2;
            if (jVar2.b(bVar, cVar2) != coroutineSingletons) {
                cVar3 = cVar;
                bVar2 = bVar;
                bVar = bVar2;
                cVar = cVar3;
            }
            return coroutineSingletons;
        }
        this.f8406z = bVar;
        Qc(cVar.a());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Wc(d1.d dVar, Continuation<? super Unit> continuation) {
        d dVar2;
        if (continuation instanceof d) {
            dVar2 = (d) continuation;
            int i10 = dVar2.f8419d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar2.f8419d = i10 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(continuation);
            }
        }
        Object obj = dVar2.f8417b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f8419d;
        if (i11 == 0) {
            ResultKt.n(obj);
            a.b bVar = this.f8406z;
            if (bVar != null) {
                androidx.compose.foundation.interaction.j jVar = this.f8402v;
                if (jVar != null) {
                    a.c cVar = new a.c(bVar);
                    dVar2.f8416a = dVar;
                    dVar2.f8419d = 1;
                    if (jVar.b(cVar, dVar2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            Rc(dVar);
            return Unit.f107790a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (d1.d) dVar2.f8416a;
        ResultKt.n(obj);
        this.f8406z = null;
        Rc(dVar);
        return Unit.f107790a;
    }

    private final void Xc(androidx.compose.ui.input.pointer.s sVar, androidx.compose.ui.input.pointer.u uVar, c1.d dVar) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            return;
        }
        long jA = dVar.a();
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            f0Var = null;
            if (i11 >= size) {
                f0Var2 = null;
                break;
            }
            f0Var2 = listE.get(i11);
            if (androidx.compose.ui.input.pointer.e0.d(f0Var2.u(), jA)) {
                break;
            } else {
                i11++;
            }
        }
        androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var2;
        if (f0Var3 == null) {
            return;
        }
        if (!androidx.compose.ui.input.pointer.t.e(f0Var3)) {
            if (f0Var3.J()) {
                ed();
                return;
            } else {
                if (o0.g.m(androidx.compose.ui.input.pointer.t.m(f0Var3)) == 0.0f) {
                    return;
                }
                fd(f0Var3, androidx.compose.ui.input.pointer.t.k(f0Var3));
                f0Var3.a();
                return;
            }
        }
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
        int size2 = listE2.size();
        while (true) {
            if (i10 >= size2) {
                break;
            }
            androidx.compose.ui.input.pointer.f0 f0Var4 = listE2.get(i10);
            if (f0Var4.z()) {
                f0Var = f0Var4;
                break;
            }
            i10++;
        }
        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var;
        if (f0Var5 != null) {
            dVar.b(f0Var5.u());
            return;
        }
        if (f0Var3.J() || !androidx.compose.ui.input.pointer.t.e(f0Var3)) {
            ed();
        } else {
            hd(f0Var3);
        }
        Kc();
    }

    private final void Yc(androidx.compose.ui.input.pointer.s sVar, androidx.compose.ui.input.pointer.u uVar, c1.a aVar) {
        if (!sVar.e().isEmpty() && j5.q(sVar, false, false, 2, null)) {
            androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e());
            c1.a.EnumC0060a enumC0060aA = a.f8407a[aVar.a().ordinal()] == 1 ? !ld() ? c1.a.EnumC0060a.Yes : c1.a.EnumC0060a.No : aVar.a();
            aVar.c(enumC0060aA);
            if (uVar == androidx.compose.ui.input.pointer.u.Initial && enumC0060aA == c1.a.EnumC0060a.No) {
                f0Var.a();
                aVar.d(true);
            }
            if (uVar == androidx.compose.ui.input.pointer.u.Main) {
                if (enumC0060aA == c1.a.EnumC0060a.Yes) {
                    Nc(this, f0Var, f0Var.u(), 0L, false, 12, null);
                    return;
                }
                if (aVar.b()) {
                    g.a aVar2 = o0.g.f114490b;
                    aVar2.getClass();
                    gd(f0Var, f0Var, o0.g.f114491c);
                    aVar2.getClass();
                    fd(f0Var, o0.g.f114491c);
                    Oc(f0Var.u());
                }
            }
        }
    }

    private final void Zc(androidx.compose.ui.input.pointer.s sVar, androidx.compose.ui.input.pointer.u uVar) {
        c1 c1Var = this.G;
        if (c1Var == null) {
            throw new IllegalArgumentException("currentDragState should not be null");
        }
        if (c1Var instanceof c1.a) {
            Yc(sVar, uVar, (c1.a) c1Var);
            return;
        }
        if (c1Var instanceof c1.c) {
            Tc(sVar, uVar, (c1.c) c1Var);
        } else if (c1Var instanceof c1.b) {
            Sc(sVar, uVar, (c1.b) c1Var);
        } else {
            if (!(c1Var instanceof c1.d)) {
                throw new NoWhenBranchMatchedException();
            }
            Xc(sVar, uVar, (c1.d) c1Var);
        }
    }

    private final kotlinx.coroutines.channels.p<d1> ad() {
        kotlinx.coroutines.channels.p<d1> pVar = this.f8405y;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalArgumentException("Events channel not initialized.");
    }

    private final o5 bd() {
        o5 o5Var = this.L;
        if (o5Var != null) {
            return o5Var;
        }
        throw new IllegalArgumentException("Touch slop detector not initialized.");
    }

    private final t0.h cd() {
        t0.h hVar = this.H;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    private final void dd() {
        Kc();
        if (this.A) {
            ed();
        }
        this.H = null;
    }

    private final void ed() {
        ad().n(d1.a.f8387b);
    }

    private final void fd(androidx.compose.ui.input.pointer.f0 f0Var, long j10) {
        long j11 = androidx.compose.ui.layout.k0.j(androidx.compose.ui.node.k.x(z()));
        long j12 = this.I;
        o0.g.f114490b.getClass();
        if (!o0.g.l(j12, o0.g.f114493e) && !o0.g.l(j11, this.I)) {
            this.Q = o0.g.w(this.Q, o0.g.v(j11, this.I));
        }
        this.I = j11;
        t0.h hVarCd = cd();
        hVarCd.d().c(f0Var, this.Q);
        ad().n(new d1.b(j10, false, null));
    }

    private final void gd(androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.f0 f0Var2, long j10) {
        if (this.H == null) {
            this.H = new t0.h();
        }
        t0.i.d(cd(), f0Var);
        long jV = o0.g.v(f0Var2.x(), j10);
        o0.g.f114490b.getClass();
        this.Q = o0.g.f114491c;
        if (this.f8400t.invoke(androidx.compose.ui.input.pointer.t0.f(f0Var.G())).booleanValue()) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!this.A) {
                if (this.f8405y == null) {
                    this.f8405y = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);
                }
                md();
            }
            this.I = androidx.compose.ui.layout.k0.j(androidx.compose.ui.node.k.x(this));
            ad().n(new d1.c(jV, defaultConstructorMarker));
        }
    }

    private final void hd(androidx.compose.ui.input.pointer.f0 f0Var) {
        t0.i.d(cd(), f0Var);
        float fM = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).m();
        long jC = cd().c(androidx.compose.ui.unit.e0.a(fM, fM));
        cd().e();
        ad().n(new d1.d(u2.l(jC), false, null));
        this.B = false;
    }

    private final void md() {
        this.A = true;
        if (this.f8405y == null) {
            this.f8405y = kotlinx.coroutines.channels.s.d(Integer.MAX_VALUE, null, null, 6, null);
        }
        kotlinx.coroutines.k.f(Bb(), null, null, new e(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void od(e2 e2Var, Function1 function1, boolean z10, androidx.compose.foundation.interaction.j jVar, u3 u3Var, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i10 & 1) != 0) {
            function1 = e2Var.f8400t;
        }
        if ((i10 & 2) != 0) {
            z10 = e2Var.f8401u;
        }
        if ((i10 & 4) != 0) {
            jVar = e2Var.f8402v;
        }
        if ((i10 & 8) != 0) {
            u3Var = e2Var.f8399s;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        androidx.compose.foundation.interaction.j jVar2 = jVar;
        Function1 function12 = function1;
        e2Var.nd(function12, z10, jVar2, u3Var, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sc(e2 e2Var, androidx.compose.ui.input.pointer.t0 t0Var) {
        return e2Var.f8400t.invoke(t0Var).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final c1.a zc() {
        c1.a aVar = this.C;
        if (aVar != null) {
            return aVar;
        }
        c1.a aVar2 = new c1.a(null, false, 3, 0 == true ? 1 : 0);
        this.C = aVar2;
        return aVar2;
    }

    @Override // s0.g
    public void Ba() {
        a3 a3Var = this.M;
        if (a3Var != null) {
            a3Var.r();
        }
    }

    @qd.l
    public final Function1<androidx.compose.ui.input.pointer.t0, Boolean> Cc() {
        return this.f8400t;
    }

    protected final boolean Ec() {
        return this.f8401u;
    }

    @qd.m
    protected final androidx.compose.foundation.interaction.j Fc() {
        return this.f8402v;
    }

    @qd.m
    public final u3 Gc() {
        return this.f8399s;
    }

    protected final void Hc() {
        if (androidx.compose.foundation.k2.f9698j && this.f8403w == null) {
            androidx.compose.ui.node.j jVarB = androidx.compose.foundation.l3.b(this);
            gc(jVarB);
            this.f8403w = jVarB;
        }
    }

    public final boolean Ic() {
        return this.A;
    }

    public final boolean Jc() {
        return this.B;
    }

    public final void Pc(@qd.l d1 d1Var) {
        if ((d1Var instanceof d1.c) && !this.A) {
            this.A = true;
            md();
        }
        ad().n(d1Var);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.A = false;
        xc();
        o0.g.f114490b.getClass();
        this.Q = o0.g.f114491c;
        androidx.compose.ui.node.j jVar = this.f8403w;
        if (jVar != null) {
            nc(jVar);
        }
        this.f8403w = null;
    }

    public abstract void Qc(long j10);

    public abstract void Rc(@qd.l d1.d dVar);

    @Override // androidx.compose.foundation.i3
    public boolean Y5(@qd.l s0.f fVar) {
        return b3.h(fVar) && this.f8401u;
    }

    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        this.B = true;
        Hc();
        if (this.f8401u) {
            if (this.G == null) {
                this.G = zc();
            }
            Zc(sVar, uVar);
        }
    }

    public final void id(boolean z10) {
        this.A = z10;
    }

    public final void jd(boolean z10) {
        this.B = z10;
    }

    public final void kd(@qd.m u3 u3Var) {
        this.f8399s = u3Var;
    }

    public abstract boolean ld();

    public final void nd(@qd.l Function1<? super androidx.compose.ui.input.pointer.t0, Boolean> function1, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m u3 u3Var, boolean z11) {
        this.f8400t = function1;
        boolean z12 = true;
        if (this.f8401u != z10) {
            this.f8401u = z10;
            if (!z10) {
                xc();
                this.M = null;
            }
            z11 = true;
        }
        if (!Intrinsics.g(this.f8402v, jVar)) {
            xc();
            this.f8402v = jVar;
        }
        if (this.f8399s != u3Var) {
            this.f8399s = u3Var;
        } else {
            z12 = z11;
        }
        if (z12) {
            if (this.B) {
                dd();
            }
            a3 a3Var = this.M;
            if (a3Var != null) {
                a3Var.r();
            }
        }
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        if (this.B) {
            dd();
        }
        this.B = false;
    }

    @Override // androidx.compose.foundation.i3
    public boolean t7(@qd.l androidx.compose.ui.input.pointer.f0 f0Var) {
        if (androidx.compose.ui.input.pointer.t.c(f0Var)) {
            return this.f8401u;
        }
        if (!androidx.compose.foundation.k2.f9700l || androidx.compose.ui.input.pointer.t.e(f0Var)) {
            return false;
        }
        if (this.L == null) {
            this.L = new o5(this.f8399s, 0L, 2, null);
        }
        float fG = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).g();
        long jK = androidx.compose.ui.input.pointer.t.k(f0Var);
        o5 o5VarBd = bd();
        long jD = o5VarBd.d(jK, fG, false);
        o0.g.f114490b.getClass();
        return !o0.g.l(jD, o0.g.f114493e) && o5VarBd.f(jK);
    }

    @Override // s0.g
    public void v8(@qd.l s0.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar) {
        Hc();
        if (this.f8401u) {
            if (this.M == null) {
                this.M = new a3(this);
            }
            a3 a3Var = this.M;
            if (a3Var != null) {
                a3Var.n(cVar, uVar);
            }
        }
    }

    public final void xc() {
        a.b bVar = this.f8406z;
        if (bVar != null) {
            androidx.compose.foundation.interaction.j jVar = this.f8402v;
            if (jVar != null) {
                jVar.a(new a.C0069a(bVar));
            }
            this.f8406z = null;
        }
    }

    @qd.m
    public abstract Object yc(@qd.l Function2<? super Function1<? super d1.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation);
}