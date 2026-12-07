package kotlinx.coroutines;

import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.c6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\t×\u0001Ø\u0001Ù\u0001Ú\u0001~B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\f2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\bH\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\n*\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010&J6\u0010,\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u00152\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00040\bH\u0082\b¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020.2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b/\u00100J2\u00104\u001a\u00020\u00042\u0006\u00101\u001a\u00020*2\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000402H\u0082\b¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u0010\u0010\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020*H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0002¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\nH\u0082@¢\u0006\u0004\b=\u0010>J%\u0010B\u001a\u00020\n2\n\u0010@\u001a\u0006\u0012\u0002\b\u00030?2\b\u0010A\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010D\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bH\u0010EJ\u0019\u0010I\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0010\u001a\u00020\u001cH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bM\u0010NJ#\u0010O\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bO\u0010PJ*\u0010S\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020Q2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0082\u0010¢\u0006\u0004\bS\u0010TJ)\u0010V\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020Q2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u0004\u0018\u00010Q*\u00020XH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020[2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\\\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b^\u0010>J%\u0010_\u001a\u00020\n2\n\u0010@\u001a\u0006\u0012\u0002\b\u00030?2\b\u0010A\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b_\u0010CJ%\u0010a\u001a\u0004\u0018\u00010\t2\b\u0010A\u001a\u0004\u0018\u00010\t2\b\u0010`\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\ba\u0010NJ\u0019\u0010c\u001a\u00020\n2\b\u0010b\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\u0004¢\u0006\u0004\be\u0010<J\u000f\u0010f\u001a\u00020\nH\u0014¢\u0006\u0004\bf\u0010gJ\u0011\u0010j\u001a\u00060hj\u0002`i¢\u0006\u0004\bj\u0010kJ#\u0010m\u001a\u00060hj\u0002`i*\u00020\u00152\n\b\u0002\u0010l\u001a\u0004\u0018\u00010[H\u0004¢\u0006\u0004\bm\u0010nJ6\u0010t\u001a\u00020s2'\u0010r\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\bo\u0012\b\bp\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0\bj\u0002`q¢\u0006\u0004\bt\u0010uJF\u0010x\u001a\u00020s2\u0006\u0010v\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u00042'\u0010r\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\bo\u0012\b\bp\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0\bj\u0002`q¢\u0006\u0004\bx\u0010yJ\u001f\u0010z\u001a\u00020s2\u0006\u0010w\u001a\u00020\u00042\u0006\u00101\u001a\u00020*H\u0000¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020\nH\u0086@¢\u0006\u0004\b|\u0010>J\u0017\u0010}\u001a\u00020\n2\u0006\u00101\u001a\u00020*H\u0000¢\u0006\u0004\b}\u0010:J\u001f\u0010~\u001a\u00020\n2\u000e\u0010$\u001a\n\u0018\u00010hj\u0004\u0018\u0001`iH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020[H\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0005\b\u0082\u0001\u0010(J\u001a\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0019\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0085\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0019\u0010\u0088\u0001\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0015H\u0016¢\u0006\u0005\b\u0088\u0001\u0010(J\u0019\u0010\u0089\u0001\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0015¢\u0006\u0005\b\u0089\u0001\u0010(J\u001c\u0010\u008a\u0001\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J,\u0010\u008d\u0001\u001a\u00030\u008c\u00012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010[2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0015H\u0080\b¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0015\u0010\u008f\u0001\u001a\u00060hj\u0002`iH\u0016¢\u0006\u0005\b\u008f\u0001\u0010kJ\u001c\u0010\u0090\u0001\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u008b\u0001J\u001d\u0010\u0091\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0005\b\u0091\u0001\u0010EJ\u0019\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0006\u0010R\u001a\u00020\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001b\u0010\u0096\u0001\u001a\u00020\n2\u0007\u0010\u0095\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0006\b\u0096\u0001\u0010\u0084\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0006\b\u0097\u0001\u0010\u0084\u0001J\u001a\u0010\u0098\u0001\u001a\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020\u0015H\u0014¢\u0006\u0005\b\u0098\u0001\u0010(J\u001c\u0010\u0099\u0001\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001c\u0010\u009b\u0001\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0006\b\u009b\u0001\u0010\u009a\u0001J\u0012\u0010\u009c\u0001\u001a\u00020[H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u0081\u0001J\u0012\u0010\u009d\u0001\u001a\u00020[H\u0007¢\u0006\u0006\b\u009d\u0001\u0010\u0081\u0001J\u0012\u0010\u009e\u0001\u001a\u00020[H\u0010¢\u0006\u0006\b\u009e\u0001\u0010\u0081\u0001J\u0012\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0015¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0014\u0010¡\u0001\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0014\u0010£\u0001\u001a\u0004\u0018\u00010\tH\u0084@¢\u0006\u0005\b£\u0001\u0010>R\u001c\u0010¨\u0001\u001a\u00030¤\u00018F¢\u0006\u000f\u0012\u0005\b§\u0001\u0010g\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001e\u0010ª\u0001\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010GR\u001b\u0010\u00ad\u0001\u001a\u00020\u0004*\u00020\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R#\u0010²\u0001\u001a\u0007\u0012\u0002\b\u00030®\u00018DX\u0084\u0004¢\u0006\u000f\u0012\u0005\b±\u0001\u0010g\u001a\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010¶\u0001\u001a\u0007\u0012\u0002\b\u00030³\u00018F¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R0\u0010¼\u0001\u001a\u0005\u0018\u00010\u0092\u00012\n\u0010·\u0001\u001a\u0005\u0018\u00010\u0092\u00018@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u0018\u0010b\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010¢\u0001R\u0016\u0010À\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010<R\u0013\u0010Â\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010<R\u0013\u0010Ã\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010<R\u0019\u0010Å\u0001\u001a\u0004\u0018\u00010\u00158DX\u0084\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010 \u0001R\u0016\u0010Ç\u0001\u001a\u00020\u00048DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010<R\u0016\u0010É\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010<R\u001b\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010Ê\u00018F¢\u0006\b\u001a\u0006\bË\u0001\u0010Ì\u0001R\u0016\u0010Ï\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010<R\u0016\u0010Ñ\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010<R\u0013\u0010Ó\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010<R\u0015\u0010Õ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\t0Ô\u00018\u0002X\u0082\u0004R\u0016\u0010Ö\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0092\u00010Ô\u00018\u0002X\u0082\u0004¨\u0006Û\u0001"}, d2 = {"Lkotlinx/coroutines/s2;", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/w;", "Lkotlinx/coroutines/c3;", "", "active", "<init>", "(Z)V", "Lkotlin/Function1;", "", "", "block", "", "u1", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "Lkotlinx/coroutines/s2$c;", "state", "proposedUpdate", "T0", "(Lkotlinx/coroutines/s2$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "Y0", "(Lkotlinx/coroutines/s2$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "B0", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lkotlinx/coroutines/f2;", "update", "U1", "(Lkotlinx/coroutines/f2;Ljava/lang/Object;)Z", "N0", "(Lkotlinx/coroutines/f2;Ljava/lang/Object;)V", "Lkotlinx/coroutines/x2;", "list", "cause", "A1", "(Lkotlinx/coroutines/x2;Ljava/lang/Throwable;)V", "K0", "(Ljava/lang/Throwable;)Z", "B1", "Lkotlinx/coroutines/r2;", "predicate", "C1", "(Lkotlinx/coroutines/x2;Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "", "P1", "(Ljava/lang/Object;)I", "node", "Lkotlin/Function2;", "tryAdd", "Y1", "(Lkotlinx/coroutines/r2;Lkotlin/jvm/functions/Function2;)Z", "Lkotlinx/coroutines/p1;", "I1", "(Lkotlinx/coroutines/p1;)V", "J1", "(Lkotlinx/coroutines/r2;)V", "s1", "()Z", "t1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/m;", "select", "ignoredParam", "K1", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "J0", "(Ljava/lang/Object;)Ljava/lang/Object;", "P0", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "v1", "e1", "(Lkotlinx/coroutines/f2;)Lkotlinx/coroutines/x2;", "V1", "(Lkotlinx/coroutines/f2;Ljava/lang/Throwable;)Z", "W1", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "X1", "(Lkotlinx/coroutines/f2;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/v;", "child", "Z1", "(Lkotlinx/coroutines/s2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)Z", "lastChild", "O0", "(Lkotlinx/coroutines/s2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)V", "Lkotlinx/coroutines/internal/d0;", "z1", "(Lkotlinx/coroutines/internal/d0;)Lkotlinx/coroutines/v;", "", "Q1", "(Ljava/lang/Object;)Ljava/lang/String;", "F0", "E1", "result", "D1", "parent", "n1", "(Lkotlinx/coroutines/m2;)V", "start", "H1", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "f0", "()Ljava/util/concurrent/CancellationException;", "message", "R1", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/m1;", "A", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "onCancelling", "invokeImmediately", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "o1", "(ZLkotlinx/coroutines/r2;)Lkotlinx/coroutines/m1;", "o0", "L1", "d", "(Ljava/util/concurrent/CancellationException;)V", "L0", "()Ljava/lang/String;", "i", "I0", "(Ljava/lang/Throwable;)V", "parentJob", "u", "(Lkotlinx/coroutines/c3;)V", "M0", "G0", "H0", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/JobCancellationException;", "Q0", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "m0", "w1", "x1", "Lkotlinx/coroutines/u;", "W", "(Lkotlinx/coroutines/w;)Lkotlinx/coroutines/u;", "exception", "m1", "F1", "l1", "G1", "(Ljava/lang/Object;)V", "C0", "toString", "T1", "y1", "d0", "()Ljava/lang/Throwable;", "U0", "()Ljava/lang/Object;", "D0", "Lkotlinx/coroutines/selects/e;", "R", "()Lkotlinx/coroutines/selects/e;", "d1", "onJoin", "X0", "exceptionOrNull", "p1", "(Lkotlinx/coroutines/f2;)Z", "isCancelling", "Lkotlinx/coroutines/selects/g;", "a1", "()Lkotlinx/coroutines/selects/g;", "b1", "onAwaitInternal", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "value", "f1", "()Lkotlinx/coroutines/u;", "M1", "(Lkotlinx/coroutines/u;)V", "parentHandle", "getParent", "()Lkotlinx/coroutines/m2;", "g1", "isActive", "o", "isCompleted", "isCancelled", "V0", "completionCause", "W0", "completionCauseHandled", "c1", "onCancelComplete", "Lkotlin/sequences/Sequence;", "b0", "()Lkotlin/sequences/Sequence;", "children", "r1", "isScopedCoroutine", "Z0", "handlesException", "q1", "isCompletedExceptionally", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "e", "c", "b", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 7 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 8 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n+ 9 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1583:1\n732#1,3:1587\n361#1,2:1597\n363#1,5:1602\n368#1,5:1608\n373#1,2:1616\n361#1,2:1618\n363#1,5:1623\n368#1,5:1629\n373#1,2:1637\n169#1,2:1645\n734#1:1647\n536#1:1648\n169#1,2:1649\n537#1,15:1651\n169#1,2:1666\n169#1,2:1668\n169#1,2:1681\n732#1,3:1683\n732#1,3:1686\n169#1,2:1689\n732#1,3:1691\n169#1,2:1694\n169#1,2:1698\n169#1,2:1700\n536#1:1704\n169#1,2:1705\n537#1,15:1707\n1#2:1584\n1#2:1607\n1#2:1628\n27#3:1585\n27#3:1696\n27#3:1702\n16#4:1586\n16#4:1697\n16#4:1703\n295#5,2:1590\n295#5,2:1592\n22#6:1594\n159#7:1595\n159#7:1596\n149#7,4:1722\n275#8,3:1599\n278#8,3:1613\n275#8,3:1620\n278#8,3:1634\n275#8,6:1639\n351#9,11:1670\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n241#1:1587,3\n324#1:1597,2\n324#1:1602,5\n324#1:1608,5\n324#1:1616,2\n357#1:1618,2\n357#1:1623,5\n357#1:1629,5\n357#1:1637,2\n377#1:1645,2\n422#1:1647\n468#1:1648\n468#1:1649,2\n468#1:1651,15\n536#1:1666,2\n579#1:1668,2\n621#1:1681,2\n648#1:1683,3\n657#1:1686,3\n721#1:1689,2\n750#1:1691,3\n763#1:1694,2\n836#1:1698,2\n858#1:1700,2\n1023#1:1704\n1023#1:1705,2\n1023#1:1707,15\n324#1:1607\n357#1:1628\n204#1:1585\n766#1:1696\n911#1:1702\n204#1:1586\n766#1:1697\n911#1:1703\n252#1:1590,2\n256#1:1592,2\n264#1:1594\n270#1:1595\n272#1:1596\n1327#1:1722,4\n324#1:1599,3\n324#1:1613,3\n357#1:1620,3\n357#1:1634,3\n362#1:1639,6\n585#1:1670,11\n*E\n"})
public class s2 implements m2, w, c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110575a = AtomicReferenceFieldUpdater.newUpdater(s2.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110576b = AtomicReferenceFieldUpdater.newUpdater(s2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/s2$a;", "T", "Lkotlinx/coroutines/p;", "Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/s2;", "job", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/s2;)V", "Lkotlinx/coroutines/m2;", "parent", "", "t", "(Lkotlinx/coroutines/m2;)Ljava/lang/Throwable;", "", "W", "()Ljava/lang/String;", "i", "Lkotlinx/coroutines/s2;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$AwaitContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    private static final class a<T> extends p<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final s2 f110577i;

        public a(@qd.l Continuation<? super T> continuation, @qd.l s2 s2Var) {
            super(continuation, 1);
            this.f110577i = s2Var;
        }

        @Override // kotlinx.coroutines.p
        @qd.l
        protected String W() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.p
        @qd.l
        public Throwable t(@qd.l m2 m2Var) {
            Throwable thE;
            Object objG1 = this.f110577i.g1();
            return (!(objG1 instanceof c) || (thE = ((c) objG1).e()) == null) ? objG1 instanceof c0 ? ((c0) objG1).f108955a : m2Var.f0() : thE;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/s2$b;", "Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/s2;", "parent", "Lkotlinx/coroutines/s2$c;", "state", "Lkotlinx/coroutines/v;", "child", "", "proposedUpdate", "<init>", "(Lkotlinx/coroutines/s2;Lkotlinx/coroutines/s2$c;Lkotlinx/coroutines/v;Ljava/lang/Object;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/s2;", "f", "Lkotlinx/coroutines/s2$c;", "g", "Lkotlinx/coroutines/v;", "h", "Ljava/lang/Object;", "", "C", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b extends r2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final s2 f110578e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final c f110579f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final v f110580g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private final Object f110581h;

        public b(@qd.l s2 s2Var, @qd.l c cVar, @qd.l v vVar, @qd.m Object obj) {
            this.f110578e = s2Var;
            this.f110579f = cVar;
            this.f110580g = vVar;
            this.f110581h = obj;
        }

        @Override // kotlinx.coroutines.r2
        public boolean C() {
            return false;
        }

        @Override // kotlinx.coroutines.r2
        public void D(@qd.m Throwable th) {
            this.f110578e.O0(this.f110579f, this.f110580g, this.f110581h);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR(\u0010\"\u001a\u0004\u0018\u00010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\u0016R\u0011\u0010+\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010$R\u0014\u0010.\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010$R\u000b\u00100\u001a\u00020/8\u0002X\u0082\u0004R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b018\u0002X\u0082\u0004R\u0013\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001018\u0002X\u0082\u0004¨\u00064"}, d2 = {"Lkotlinx/coroutines/s2$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/x2;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lkotlinx/coroutines/x2;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "proposedException", "", "o", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/x2;", "()Lkotlinx/coroutines/x2;", "value", "d", "()Ljava/lang/Object;", "q", "(Ljava/lang/Object;)V", "exceptionsHolder", "m", "()Z", "p", "(Z)V", "e", "()Ljava/lang/Throwable;", "r", "n", "isSealed", "l", "isCancelling", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$Finishing\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    private static final class c implements f2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f110582b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f110583c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f110584d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final x2 f110585a;

        public c(@qd.l x2 x2Var, boolean z10, @qd.m Throwable th) {
            this.f110585a = x2Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList<>(4);
        }

        private final Object d() {
            return f110584d.get(this);
        }

        private final /* synthetic */ Object f() {
            return this._exceptionsHolder$volatile;
        }

        private final /* synthetic */ int h() {
            return this._isCompleting$volatile;
        }

        private final /* synthetic */ Object j() {
            return this._rootCause$volatile;
        }

        private final void q(Object obj) {
            f110584d.set(this, obj);
        }

        private final /* synthetic */ void s(Object obj) {
            this._exceptionsHolder$volatile = obj;
        }

        private final /* synthetic */ void t(int i10) {
            this._isCompleting$volatile = i10;
        }

        private final /* synthetic */ void u(Object obj) {
            this._rootCause$volatile = obj;
        }

        @Override // kotlinx.coroutines.f2
        @qd.l
        public x2 a() {
            return this.f110585a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(@qd.l Throwable th) {
            Throwable thE = e();
            if (thE == null) {
                r(th);
                return;
            }
            if (th == thE) {
                return;
            }
            Object obj = f110584d.get(this);
            if (obj == null) {
                q(th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(c6.a("State is ", obj));
                }
                ((ArrayList) obj).add(th);
            } else {
                if (th == obj) {
                    return;
                }
                ArrayList<Throwable> arrayListC = c();
                arrayListC.add(obj);
                arrayListC.add(th);
                q(arrayListC);
            }
        }

        @qd.m
        public final Throwable e() {
            return (Throwable) f110583c.get(this);
        }

        @Override // kotlinx.coroutines.f2
        public boolean isActive() {
            return e() == null;
        }

        public final boolean l() {
            return e() != null;
        }

        public final boolean m() {
            return f110582b.get(this) != 0;
        }

        public final boolean n() {
            return f110584d.get(this) == t2.f110797h;
        }

        @qd.l
        public final List<Throwable> o(@qd.m Throwable th) {
            ArrayList arrayListC;
            Object obj = f110584d.get(this);
            if (obj == null) {
                arrayListC = c();
            } else if (obj instanceof Throwable) {
                ArrayList arrayListC2 = c();
                arrayListC2.add(obj);
                arrayListC = arrayListC2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(c6.a("State is ", obj));
                }
                arrayListC = (ArrayList) obj;
            }
            Throwable thE = e();
            if (thE != null) {
                arrayListC.add(0, thE);
            }
            if (th != null && !th.equals(thE)) {
                arrayListC.add(th);
            }
            q(t2.f110797h);
            return arrayListC;
        }

        public final void p(boolean z10) {
            f110582b.set(this, z10 ? 1 : 0);
        }

        public final void r(@qd.m Throwable th) {
            f110583c.set(this, th);
        }

        @qd.l
        public String toString() {
            return "Finishing[cancelling=" + l() + ", completing=" + m() + ", rootCause=" + e() + ", exceptions=" + f110584d.get(this) + ", list=" + this.f110585a + ']';
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/s2$d;", "Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/selects/m;", "select", "<init>", "(Lkotlinx/coroutines/s2;Lkotlinx/coroutines/selects/m;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/selects/m;", "", "C", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class d extends r2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.selects.m<?> f110586e;

        public d(@qd.l kotlinx.coroutines.selects.m<?> mVar) {
            this.f110586e = mVar;
        }

        @Override // kotlinx.coroutines.r2
        public boolean C() {
            return false;
        }

        @Override // kotlinx.coroutines.r2
        public void D(@qd.m Throwable th) {
            Object objG1 = s2.this.g1();
            if (!(objG1 instanceof c0)) {
                objG1 = t2.h(objG1);
            }
            this.f110586e.i(s2.this, objG1);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/s2$e;", "Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/selects/m;", "select", "<init>", "(Lkotlinx/coroutines/s2;Lkotlinx/coroutines/selects/m;)V", "", "cause", "", "D", "(Ljava/lang/Throwable;)V", "e", "Lkotlinx/coroutines/selects/m;", "", "C", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class e extends r2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.selects.m<?> f110588e;

        public e(@qd.l kotlinx.coroutines.selects.m<?> mVar) {
            this.f110588e = mVar;
        }

        @Override // kotlinx.coroutines.r2
        public boolean C() {
            return false;
        }

        @Override // kotlinx.coroutines.r2
        public void D(@qd.m Throwable th) {
            this.f110588e.i(s2.this, Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/m2;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {1003, 1005}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1583:1\n275#2,6:1584\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n*L\n1005#1:1584,6\n*E\n"})
    static final class f extends RestrictedSuspendLambda implements Function2<SequenceScope<? super m2>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f110592d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f110593e;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = s2.this.new f(continuation);
            fVar.f110593e = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            if (r6.a(r1, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        
            if (r4.a(r6, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:27:0x007f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            x2 x2VarA;
            kotlinx.coroutines.internal.b0 b0Var;
            kotlinx.coroutines.internal.d0 d0VarK;
            SequenceScope sequenceScope;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f110592d;
            if (i10 == 0) {
                ResultKt.n(obj);
                SequenceScope sequenceScope2 = (SequenceScope) this.f110593e;
                Object objG1 = s2.this.g1();
                if (objG1 instanceof v) {
                    w wVar = ((v) objG1).f110824e;
                    this.f110592d = 1;
                } else if ((objG1 instanceof f2) && (x2VarA = ((f2) objG1).a()) != null) {
                    Object objJ = x2VarA.j();
                    Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                    kotlinx.coroutines.internal.d0 d0Var = (kotlinx.coroutines.internal.d0) objJ;
                    b0Var = x2VarA;
                    d0VarK = d0Var;
                    sequenceScope = sequenceScope2;
                    if (!d0VarK.equals(b0Var)) {
                    }
                }
            } else if (i10 == 1) {
                ResultKt.n(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d0VarK = (kotlinx.coroutines.internal.d0) this.f110591c;
                b0Var = (kotlinx.coroutines.internal.b0) this.f110590b;
                sequenceScope = (SequenceScope) this.f110593e;
                ResultKt.n(obj);
                d0VarK = d0VarK.k();
                if (!d0VarK.equals(b0Var)) {
                    if (d0VarK instanceof v) {
                        w wVar2 = ((v) d0VarK).f110824e;
                        this.f110593e = sequenceScope;
                        this.f110590b = b0Var;
                        this.f110591c = d0VarK;
                        this.f110592d = 2;
                    }
                    d0VarK = d0VarK.k();
                    if (!d0VarK.equals(b0Var)) {
                    }
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super m2> sequenceScope, Continuation<? super Unit> continuation) {
            return ((f) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function3<s2, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f110595a = new g();

        g() {
            super(3, s2.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(s2 s2Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            s2Var.E1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(s2 s2Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            s2Var.E1(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class h extends FunctionReferenceImpl implements Function3<s2, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f110596a = new h();

        h() {
            super(3, s2.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(s2 s2Var, Object obj, Object obj2) throws Throwable {
            s2.y0(s2Var, obj, obj2);
            return obj2;
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(s2 s2Var, Object obj, Object obj2) throws Throwable {
            s2.y0(s2Var, obj, obj2);
            return obj2;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class i extends FunctionReferenceImpl implements Function3<s2, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f110597a = new i();

        i() {
            super(3, s2.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(s2 s2Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            s2Var.K1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(s2 s2Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            s2Var.K1(mVar, obj);
            return Unit.f107790a;
        }
    }

    public s2(boolean z10) {
        this._state$volatile = z10 ? t2.f110799j : t2.f110798i;
    }

    private final void A1(x2 x2Var, Throwable th) throws Throwable {
        F1(th);
        x2Var.f(4);
        Object objJ = x2Var.j();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.d0 d0VarK = (kotlinx.coroutines.internal.d0) objJ; !d0VarK.equals(x2Var); d0VarK = d0VarK.k()) {
            if ((d0VarK instanceof r2) && ((r2) d0VarK).C()) {
                try {
                    ((r2) d0VarK).D(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        ExceptionsKt.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + d0VarK + " for " + this, th2);
                        Unit unit = Unit.f107790a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            m1(completionHandlerException);
        }
        K0(th);
    }

    private final void B0(Throwable th, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                ExceptionsKt.a(th, th2);
            }
        }
    }

    private final void B1(x2 x2Var, Throwable th) throws Throwable {
        x2Var.f(1);
        Object objJ = x2Var.j();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.d0 d0VarK = (kotlinx.coroutines.internal.d0) objJ; !d0VarK.equals(x2Var); d0VarK = d0VarK.k()) {
            if (d0VarK instanceof r2) {
                try {
                    ((r2) d0VarK).D(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        ExceptionsKt.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + d0VarK + " for " + this, th2);
                        Unit unit = Unit.f107790a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            m1(completionHandlerException);
        }
    }

    private final void C1(x2 x2Var, Throwable th, Function1<? super r2, Boolean> function1) throws Throwable {
        Object objJ = x2Var.j();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (kotlinx.coroutines.internal.d0 d0VarK = (kotlinx.coroutines.internal.d0) objJ; !d0VarK.equals(x2Var); d0VarK = d0VarK.k()) {
            if ((d0VarK instanceof r2) && ((Boolean) function1.invoke(d0VarK)).booleanValue()) {
                try {
                    ((r2) d0VarK).D(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        ExceptionsKt.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + d0VarK + " for " + this, th2);
                        Unit unit = Unit.f107790a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            m1(completionHandlerException);
        }
    }

    private final Object D1(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof c0) {
            throw ((c0) obj2).f108955a;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E1(kotlinx.coroutines.selects.m<?> mVar, Object obj) {
        Object objH;
        do {
            objH = f110575a.get(this);
            if (!(objH instanceof f2)) {
                if (!(objH instanceof c0)) {
                    objH = t2.h(objH);
                }
                mVar.f(objH);
                return;
            }
        } while (P1(objH) < 0);
        mVar.g(q2.B(this, false, new d(mVar), 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object F0(Continuation<Object> continuation) {
        a aVar = new a(IntrinsicsKt.e(continuation), this);
        aVar.j0();
        r.a(aVar, q2.B(this, false, new e3(aVar), 1, null));
        Object objX = aVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    private final void I1(p1 p1Var) {
        x2 x2Var = new x2();
        Object e2Var = x2Var;
        if (!p1Var.isActive()) {
            e2Var = new e2(x2Var);
        }
        androidx.concurrent.futures.c.a(f110575a, this, p1Var, e2Var);
    }

    private final Object J0(Object obj) {
        Object objW1;
        do {
            Object obj2 = f110575a.get(this);
            if (!(obj2 instanceof f2) || ((obj2 instanceof c) && ((c) obj2).m())) {
                return t2.f110790a;
            }
            objW1 = W1(obj2, new c0(P0(obj), false, 2, null));
        } while (objW1 == t2.f110792c);
        return objW1;
    }

    private final void J1(r2 r2Var) {
        r2Var.e(new x2());
        androidx.concurrent.futures.c.a(f110575a, this, r2Var, r2Var.k());
    }

    private final boolean K0(Throwable th) {
        if (!r1()) {
            boolean z10 = th instanceof CancellationException;
            u uVarF1 = f1();
            return (uVarF1 == null || uVarF1 == z2.f110858a) ? z10 : uVarF1.b(th) || z10;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K1(kotlinx.coroutines.selects.m<?> mVar, Object obj) {
        if (s1()) {
            mVar.g(q2.B(this, false, new e(mVar), 1, null));
        } else {
            mVar.f(Unit.f107790a);
        }
    }

    private final void N0(f2 f2Var, Object obj) throws Throwable {
        u uVarF1 = f1();
        if (uVarF1 != null) {
            uVarF1.dispose();
            M1(z2.f110858a);
        }
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        Throwable th = c0Var != null ? c0Var.f108955a : null;
        if (!(f2Var instanceof r2)) {
            x2 x2VarA = f2Var.a();
            if (x2VarA != null) {
                B1(x2VarA, th);
                return;
            }
            return;
        }
        try {
            ((r2) f2Var).D(th);
        } catch (Throwable th2) {
            m1(new CompletionHandlerException("Exception in completion handler " + f2Var + " for " + this, th2));
        }
    }

    private final /* synthetic */ void N1(Object obj) {
        this._parentHandle$volatile = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0(c cVar, v vVar, Object obj) {
        v vVarZ1 = z1(vVar);
        if (vVarZ1 == null || !Z1(cVar, vVarZ1, obj)) {
            cVar.a().f(2);
            v vVarZ12 = z1(vVar);
            if (vVarZ12 == null || !Z1(cVar, vVarZ12, obj)) {
                C0(T0(cVar, obj));
            }
        }
    }

    private final /* synthetic */ void O1(Object obj) {
        this._state$volatile = obj;
    }

    private final Throwable P0(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(L0(), null, this) : th;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((c3) obj).m0();
    }

    private final int P1(Object obj) {
        if (obj instanceof p1) {
            if (((p1) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.c.a(f110575a, this, obj, t2.f110799j)) {
                return -1;
            }
            H1();
            return 1;
        }
        if (!(obj instanceof e2)) {
            return 0;
        }
        if (!androidx.concurrent.futures.c.a(f110575a, this, obj, ((e2) obj).a())) {
            return -1;
        }
        H1();
        return 1;
    }

    private final String Q1(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof f2 ? ((f2) obj).isActive() ? "Active" : "New" : obj instanceof c0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.l() ? "Cancelling" : cVar.m() ? "Completing" : "Active";
    }

    public static /* synthetic */ JobCancellationException R0(s2 s2Var, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        if (str == null) {
            str = s2Var.L0();
        }
        return new JobCancellationException(str, th, s2Var);
    }

    public static /* synthetic */ CancellationException S1(s2 s2Var, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return s2Var.R1(th, str);
    }

    private final Object T0(c cVar, Object obj) throws Throwable {
        boolean zL;
        Throwable thY0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        Throwable th = c0Var != null ? c0Var.f108955a : null;
        synchronized (cVar) {
            zL = cVar.l();
            List<Throwable> listO = cVar.o(th);
            thY0 = Y0(cVar, listO);
            if (thY0 != null) {
                B0(thY0, listO);
            }
        }
        if (thY0 != null && thY0 != th) {
            obj = new c0(thY0, false, 2, defaultConstructorMarker);
        }
        if (thY0 != null && (K0(thY0) || l1(thY0))) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((c0) obj).d();
        }
        if (!zL) {
            F1(thY0);
        }
        G1(obj);
        androidx.concurrent.futures.c.a(f110575a, this, cVar, t2.g(obj));
        N0(cVar, obj);
        return obj;
    }

    private final boolean U1(f2 f2Var, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.c.a(f110575a, this, f2Var, t2.g(obj))) {
            return false;
        }
        F1(null);
        G1(obj);
        N0(f2Var, obj);
        return true;
    }

    private final boolean V1(f2 f2Var, Throwable th) throws Throwable {
        x2 x2VarE1 = e1(f2Var);
        if (x2VarE1 == null) {
            return false;
        }
        if (!androidx.concurrent.futures.c.a(f110575a, this, f2Var, new c(x2VarE1, false, th))) {
            return false;
        }
        A1(x2VarE1, th);
        return true;
    }

    private final Object W1(Object obj, Object obj2) {
        return !(obj instanceof f2) ? t2.f110790a : ((!(obj instanceof p1) && !(obj instanceof r2)) || (obj instanceof v) || (obj2 instanceof c0)) ? X1((f2) obj, obj2) : U1((f2) obj, obj2) ? obj2 : t2.f110792c;
    }

    private final Throwable X0(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var.f108955a;
        }
        return null;
    }

    private final Object X1(f2 f2Var, Object obj) throws Throwable {
        x2 x2VarE1 = e1(f2Var);
        if (x2VarE1 == null) {
            return t2.f110792c;
        }
        c cVar = f2Var instanceof c ? (c) f2Var : null;
        if (cVar == null) {
            cVar = new c(x2VarE1, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (cVar) {
            if (cVar.m()) {
                return t2.f110790a;
            }
            cVar.p(true);
            if (cVar != f2Var && !androidx.concurrent.futures.c.a(f110575a, this, f2Var, cVar)) {
                return t2.f110792c;
            }
            boolean zL = cVar.l();
            c0 c0Var = obj instanceof c0 ? (c0) obj : null;
            if (c0Var != null) {
                cVar.b(c0Var.f108955a);
            }
            Throwable thE = zL ? null : cVar.e();
            objectRef.f108336a = thE;
            Unit unit = Unit.f107790a;
            if (thE != null) {
                A1(x2VarE1, thE);
            }
            v vVarZ1 = z1(x2VarE1);
            if (vVarZ1 != null && Z1(cVar, vVarZ1, obj)) {
                return t2.f110791b;
            }
            x2VarE1.f(2);
            v vVarZ12 = z1(x2VarE1);
            return (vVarZ12 == null || !Z1(cVar, vVarZ12, obj)) ? T0(cVar, obj) : t2.f110791b;
        }
    }

    private final Throwable Y0(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.l()) {
                return new JobCancellationException(L0(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th3 = (Throwable) next2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final boolean Y1(r2 r2Var, Function2<? super f2, ? super x2, Boolean> function2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110575a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof p1) {
                p1 p1Var = (p1) obj;
                if (!p1Var.isActive()) {
                    I1(p1Var);
                } else if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, r2Var)) {
                    return true;
                }
            } else {
                if (!(obj instanceof f2)) {
                    return false;
                }
                x2 x2VarA = ((f2) obj).a();
                if (x2VarA == null) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    J1((r2) obj);
                } else if (((Boolean) function2.invoke(obj, x2VarA)).booleanValue()) {
                    return true;
                }
            }
        }
    }

    private final boolean Z1(c cVar, v vVar, Object obj) {
        while (q2.A(vVar.f110824e, false, new b(this, cVar, vVar, obj)) == z2.f110858a) {
            vVar = z1(vVar);
            if (vVar == null) {
                return false;
            }
        }
        return true;
    }

    protected static /* synthetic */ void b1() {
    }

    public static /* synthetic */ void d1() {
    }

    private final x2 e1(f2 f2Var) {
        x2 x2VarA = f2Var.a();
        if (x2VarA != null) {
            return x2VarA;
        }
        if (f2Var instanceof p1) {
            return new x2();
        }
        if (f2Var instanceof r2) {
            J1((r2) f2Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + f2Var).toString());
    }

    private final /* synthetic */ Object h1() {
        return this._parentHandle$volatile;
    }

    private final /* synthetic */ Object j1() {
        return this._state$volatile;
    }

    private final boolean p1(f2 f2Var) {
        return (f2Var instanceof c) && ((c) f2Var).l();
    }

    private final boolean s1() {
        Object obj;
        do {
            obj = f110575a.get(this);
            if (!(obj instanceof f2)) {
                return false;
            }
        } while (P1(obj) < 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object t1(Continuation<? super Unit> continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        r.a(pVar, q2.B(this, false, new f3(pVar), 1, null));
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    private final Void u1(Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(f110575a.get(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object v1(Object obj) throws Throwable {
        Object[] objArr = 0;
        Throwable thP0 = null;
        while (true) {
            Object obj2 = f110575a.get(this);
            if (obj2 instanceof c) {
                synchronized (obj2) {
                    if (((c) obj2).n()) {
                        return t2.f110793d;
                    }
                    boolean zL = ((c) obj2).l();
                    if (obj != null || !zL) {
                        if (thP0 == null) {
                            thP0 = P0(obj);
                        }
                        ((c) obj2).b(thP0);
                    }
                    Throwable thE = zL ? null : ((c) obj2).e();
                    if (thE != null) {
                        A1(((c) obj2).a(), thE);
                    }
                    return t2.f110790a;
                }
            }
            if (!(obj2 instanceof f2)) {
                return t2.f110793d;
            }
            if (thP0 == null) {
                thP0 = P0(obj);
            }
            f2 f2Var = (f2) obj2;
            if (!f2Var.isActive()) {
                Object objW1 = W1(obj2, new c0(thP0, false, 2, objArr == true ? 1 : 0));
                if (objW1 == t2.f110790a) {
                    throw new IllegalStateException(c6.a("Cannot happen in ", obj2));
                }
                if (objW1 != t2.f110792c) {
                    return objW1;
                }
            } else if (V1(f2Var, thP0)) {
                return t2.f110790a;
            }
        }
    }

    public static final /* synthetic */ Object y0(s2 s2Var, Object obj, Object obj2) throws Throwable {
        s2Var.D1(obj, obj2);
        return obj2;
    }

    private final v z1(kotlinx.coroutines.internal.d0 d0Var) {
        while (d0Var.s()) {
            d0Var = d0Var.l();
        }
        while (true) {
            d0Var = d0Var.k();
            if (!d0Var.s()) {
                if (d0Var instanceof v) {
                    return (v) d0Var;
                }
                if (d0Var instanceof x2) {
                    return null;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final m1 A(@qd.l Function1<? super Throwable, Unit> function1) {
        return o1(true, new l2(function1));
    }

    protected void C0(@qd.m Object obj) {
    }

    @qd.m
    protected final Object D0(@qd.l Continuation<Object> continuation) throws Throwable {
        Object obj;
        do {
            obj = f110575a.get(this);
            if (!(obj instanceof f2)) {
                if (obj instanceof c0) {
                    throw ((c0) obj).f108955a;
                }
                return t2.h(obj);
            }
        } while (P1(obj) < 0);
        return F0(continuation);
    }

    protected void F1(@qd.m Throwable th) {
    }

    public final boolean G0(@qd.m Throwable th) {
        return H0(th);
    }

    protected void G1(@qd.m Object obj) {
    }

    public final boolean H0(@qd.m Object obj) throws Throwable {
        Object objV1 = t2.f110790a;
        if (!c1() || (objV1 = J0(obj)) != t2.f110791b) {
            if (objV1 == t2.f110790a) {
                objV1 = v1(obj);
            }
            if (objV1 != t2.f110790a && objV1 != t2.f110791b) {
                if (objV1 == t2.f110793d) {
                    return false;
                }
                C0(objV1);
                return true;
            }
        }
        return true;
    }

    protected void H1() {
    }

    public void I0(@qd.l Throwable th) throws Throwable {
        H0(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @qd.l
    public String L0() {
        return "Job was cancelled";
    }

    public final void L1(@qd.l r2 r2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f110575a;
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof r2)) {
                if (!(obj instanceof f2) || ((f2) obj).a() == null) {
                    return;
                }
                r2Var.u();
                return;
            }
            if (obj != r2Var) {
                return;
            }
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, t2.f110799j));
    }

    public boolean M0(@qd.l Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return H0(th) && Z0();
    }

    public final void M1(@qd.m u uVar) {
        f110576b.set(this, uVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @qd.l
    public final JobCancellationException Q0(@qd.m String str, @qd.m Throwable th) {
        if (str == null) {
            str = L0();
        }
        return new JobCancellationException(str, th, this);
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final kotlinx.coroutines.selects.e R() {
        i iVar = i.f110597a;
        Intrinsics.n(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(iVar, 3);
        return new kotlinx.coroutines.selects.f(this, iVar, null, 4, null);
    }

    @qd.l
    protected final CancellationException R1(@qd.l Throwable th, @qd.m String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = L0();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    @h2
    @qd.l
    public final String T1() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y1());
        sb2.append('{');
        return bc.a(sb2, Q1(f110575a.get(this)), '}');
    }

    @qd.m
    public final Object U0() throws Throwable {
        Object obj = f110575a.get(this);
        if (obj instanceof f2) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof c0) {
            throw ((c0) obj).f108955a;
        }
        return t2.h(obj);
    }

    @qd.m
    protected final Throwable V0() {
        Object obj = f110575a.get(this);
        if (obj instanceof c) {
            Throwable thE = ((c) obj).e();
            if (thE != null) {
                return thE;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (obj instanceof f2) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (obj instanceof c0) {
            return ((c0) obj).f108955a;
        }
        return null;
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final u W(@qd.l w wVar) {
        v vVar = new v(wVar);
        vVar.f110573d = this;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110575a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof p1) {
                p1 p1Var = (p1) obj;
                if (!p1Var.isActive()) {
                    I1(p1Var);
                } else if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, vVar)) {
                    break;
                }
            } else {
                if (!(obj instanceof f2)) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    c0 c0Var = obj2 instanceof c0 ? (c0) obj2 : null;
                    vVar.D(c0Var != null ? c0Var.f108955a : null);
                    return z2.f110858a;
                }
                x2 x2VarA = ((f2) obj).a();
                if (x2VarA == null) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    J1((r2) obj);
                } else if (!x2VarA.c(vVar, 7)) {
                    boolean zC = x2VarA.c(vVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof c) {
                        thE = ((c) obj3).e();
                    } else {
                        c0 c0Var2 = obj3 instanceof c0 ? (c0) obj3 : null;
                        if (c0Var2 != null) {
                            thE = c0Var2.f108955a;
                        }
                    }
                    vVar.D(thE);
                    if (!zC) {
                        return z2.f110858a;
                    }
                }
            }
        }
        return vVar;
    }

    protected final boolean W0() {
        Object obj = f110575a.get(this);
        return (obj instanceof c0) && ((c0) obj).a();
    }

    public boolean Z0() {
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @qd.l
    protected final kotlinx.coroutines.selects.g<?> a1() {
        g gVar = g.f110595a;
        Intrinsics.n(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(gVar, 3);
        h hVar = h.f110596a;
        Intrinsics.n(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(hVar, 3);
        return new kotlinx.coroutines.selects.h(this, gVar, hVar, null, 8, null);
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final Sequence<m2> b0() {
        return SequencesKt.b(new f(null));
    }

    public boolean c1() {
        return this instanceof y;
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        d(null);
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    public void d(@qd.m CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(L0(), null, this);
        }
        I0(cancellationException);
    }

    @qd.m
    public final Throwable d0() {
        Object obj = f110575a.get(this);
        if (obj instanceof f2) {
            throw new IllegalStateException("This job has not completed yet");
        }
        return X0(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final m1 e0(boolean z10, boolean z11, @qd.l Function1<? super Throwable, Unit> function1) {
        return o1(z11, z10 ? new k2(function1) : new l2(function1));
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public final CancellationException f0() {
        Object obj = f110575a.get(this);
        if (!(obj instanceof c)) {
            if (!(obj instanceof f2)) {
                return obj instanceof c0 ? S1(this, ((c0) obj).f108955a, null, 1, null) : new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        Throwable thE = ((c) obj).e();
        if (thE != null) {
            return R1(thE, getClass().getSimpleName().concat(" is cancelling"));
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @qd.m
    public final u f1() {
        return (u) f110576b.get(this);
    }

    @qd.m
    public final Object g1() {
        return f110575a.get(this);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    public final CoroutineContext.Key<?> getKey() {
        return m2.Z1;
    }

    @Override // kotlinx.coroutines.m2
    @qd.m
    public m2 getParent() {
        u uVarF1 = f1();
        if (uVarF1 != null) {
            return uVarF1.getParent();
        }
        return null;
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean i(Throwable th) throws Throwable {
        I0(th != null ? S1(this, th, null, 1, null) : new JobCancellationException(L0(), null, this));
        return true;
    }

    @Override // kotlinx.coroutines.m2
    public boolean isActive() {
        Object obj = f110575a.get(this);
        return (obj instanceof f2) && ((f2) obj).isActive();
    }

    @Override // kotlinx.coroutines.m2
    public final boolean isCancelled() {
        Object obj = f110575a.get(this);
        if (obj instanceof c0) {
            return true;
        }
        return (obj instanceof c) && ((c) obj).l();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }

    protected boolean l1(@qd.l Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.c3
    @qd.l
    public CancellationException m0() {
        Throwable thE;
        Object obj = f110575a.get(this);
        if (obj instanceof c) {
            thE = ((c) obj).e();
        } else if (obj instanceof c0) {
            thE = ((c0) obj).f108955a;
        } else {
            if (obj instanceof f2) {
                throw new IllegalStateException(c6.a("Cannot be cancelling child in this state: ", obj));
            }
            thE = null;
        }
        CancellationException cancellationException = thE instanceof CancellationException ? (CancellationException) thE : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(Q1(obj)), thE, this) : cancellationException;
    }

    public void m1(@qd.l Throwable th) throws Throwable {
        throw th;
    }

    protected final void n1(@qd.m m2 m2Var) {
        if (m2Var == null) {
            M1(z2.f110858a);
            return;
        }
        m2Var.start();
        u uVarW = m2Var.W(this);
        M1(uVarW);
        if (o()) {
            uVarW.dispose();
            M1(z2.f110858a);
        }
    }

    @Override // kotlinx.coroutines.m2
    public final boolean o() {
        return !(f110575a.get(this) instanceof f2);
    }

    @Override // kotlinx.coroutines.m2
    @qd.m
    public final Object o0(@qd.l Continuation<? super Unit> continuation) {
        if (s1()) {
            Object objT1 = t1(continuation);
            return objT1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objT1 : Unit.f107790a;
        }
        q2.x(continuation.getContext());
        return Unit.f107790a;
    }

    @qd.l
    public final m1 o1(boolean z10, @qd.l r2 r2Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z11;
        boolean zC;
        r2Var.f110573d = this;
        while (true) {
            atomicReferenceFieldUpdater = f110575a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            z11 = true;
            if (!(obj instanceof p1)) {
                if (!(obj instanceof f2)) {
                    z11 = false;
                    break;
                }
                f2 f2Var = (f2) obj;
                x2 x2VarA = f2Var.a();
                if (x2VarA == null) {
                    Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    J1((r2) obj);
                } else {
                    if (r2Var.C()) {
                        c cVar = f2Var instanceof c ? (c) f2Var : null;
                        Throwable thE = cVar != null ? cVar.e() : null;
                        if (thE != null) {
                            if (z10) {
                                r2Var.D(thE);
                            }
                            return z2.f110858a;
                        }
                        zC = x2VarA.c(r2Var, 5);
                    } else {
                        zC = x2VarA.c(r2Var, 1);
                    }
                    if (zC) {
                        break;
                    }
                }
            } else {
                p1 p1Var = (p1) obj;
                if (!p1Var.isActive()) {
                    I1(p1Var);
                } else if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, r2Var)) {
                    break;
                }
            }
        }
        if (z11) {
            return r2Var;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            c0 c0Var = obj2 instanceof c0 ? (c0) obj2 : null;
            r2Var.D(c0Var != null ? c0Var.f108955a : null);
        }
        return z2.f110858a;
    }

    public final boolean q1() {
        return f110575a.get(this) instanceof c0;
    }

    protected boolean r1() {
        return this instanceof kotlinx.coroutines.g;
    }

    @Override // kotlinx.coroutines.m2
    public final boolean start() {
        int iP1;
        do {
            iP1 = P1(f110575a.get(this));
            if (iP1 == 0) {
                return false;
            }
        } while (iP1 != 1);
        return true;
    }

    @qd.l
    public String toString() {
        return T1() + '@' + w0.b(this);
    }

    @Override // kotlinx.coroutines.w
    public final void u(@qd.l c3 c3Var) throws Throwable {
        H0(c3Var);
    }

    public final boolean w1(@qd.m Object obj) {
        Object objW1;
        do {
            objW1 = W1(f110575a.get(this), obj);
            if (objW1 == t2.f110790a) {
                return false;
            }
            if (objW1 == t2.f110791b) {
                return true;
            }
        } while (objW1 == t2.f110792c);
        C0(objW1);
        return true;
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @qd.l
    public m2 x(@qd.l m2 m2Var) {
        return m2Var;
    }

    @qd.m
    public final Object x1(@qd.m Object obj) {
        Object objW1;
        do {
            objW1 = W1(f110575a.get(this), obj);
            if (objW1 == t2.f110790a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, X0(obj));
            }
        } while (objW1 == t2.f110792c);
        return objW1;
    }

    @qd.l
    public String y1() {
        return getClass().getSimpleName();
    }
}