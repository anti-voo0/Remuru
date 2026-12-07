package androidx.compose.runtime;

import android.os.Trace;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.snapshots.n;
import androidx.compose.runtime.w6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.y;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.n;

/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ý\u00012\u00020\u0001:\u0007\u0014\u0094\u0001i\u0080\u0001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001c\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u000bJ\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010%J\u0011\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u000bJ\u0017\u0010-\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010%J\u0010\u0010.\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b.\u0010/JN\u00109\u001a\u00020\u00072<\u0010\u001b\u001a8\b\u0001\u0012\u0004\u0012\u000201\u0012\u0013\u0012\u001102¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000706\u0012\u0006\u0012\u0004\u0018\u00010700¢\u0006\u0002\b8H\u0082@¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b;\u0010%J)\u0010>\u001a\u0004\u0018\u00010\u00152\u0006\u0010#\u001a\u00020\u00152\u000e\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?J3\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001e2\u000e\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010<H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010\u000bJ#\u0010F\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00070E2\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\bF\u0010GJ3\u0010H\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u00070E2\u0006\u0010#\u001a\u00020\u00152\u000e\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010<H\u0002¢\u0006\u0004\bH\u0010IJ<\u0010K\u001a\u00028\u0000\"\u0004\b\u0000\u0010J2\u0006\u0010#\u001a\u00020\u00152\u000e\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010<2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0082\b¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00072\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\r\u0010R\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bT\u0010/J\u0017\u0010X\u001a\u00020W2\u0006\u0010V\u001a\u00020UH\u0000¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010\u000bJ\r\u0010[\u001a\u00020\u0007¢\u0006\u0004\b[\u0010\u000bJ\u0010\u0010\\\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\\\u0010/J\u001d\u0010_\u001a\u00020^2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aH\u0016¢\u0006\u0004\b_\u0010`J*\u0010c\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00152\u0011\u0010b\u001a\r\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\baH\u0011¢\u0006\u0004\bc\u0010dJ8\u0010i\u001a\b\u0012\u0004\u0012\u00020h0g2\u0006\u0010#\u001a\u00020\u00152\u0006\u0010f\u001a\u00020e2\u0011\u0010b\u001a\r\u0012\u0004\u0012\u00020\u00070\u001a¢\u0006\u0002\baH\u0011¢\u0006\u0004\bi\u0010jJ3\u0010l\u001a\b\u0012\u0004\u0012\u00020h0g2\u0006\u0010#\u001a\u00020\u00152\u0006\u0010f\u001a\u00020e2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020h0gH\u0010¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00072\u0006\u0010n\u001a\u00020hH\u0010¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bq\u0010/J\r\u0010r\u001a\u00020\u0007¢\u0006\u0004\br\u0010\u000bJ\r\u0010s\u001a\u00020\u0007¢\u0006\u0004\bs\u0010\u000bJ\u001d\u0010w\u001a\u00020\u00072\f\u0010v\u001a\b\u0012\u0004\u0012\u00020u0tH\u0010¢\u0006\u0004\bw\u0010xJ\u0017\u0010y\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0010¢\u0006\u0004\by\u0010%J\u0017\u0010z\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0010¢\u0006\u0004\bz\u0010%J\u0017\u0010{\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0010¢\u0006\u0004\b{\u0010%J\u0017\u0010|\u001a\u00020\u00072\u0006\u0010n\u001a\u00020hH\u0010¢\u0006\u0004\b|\u0010pJ\u0017\u0010~\u001a\u00020\u00072\u0006\u0010}\u001a\u00020@H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0080\u0001\u001a\u00020\u00072\u0006\u0010}\u001a\u00020@H\u0010¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ2\u0010\u0085\u0001\u001a\u00020\u00072\u0006\u0010}\u001a\u00020@2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\f\u0010\u0084\u0001\u001a\u0007\u0012\u0002\b\u00030\u0083\u0001H\u0010¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0019\u0010\u0087\u0001\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0015H\u0010¢\u0006\u0005\b\u0087\u0001\u0010%J\u001d\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0006\u0010}\u001a\u00020@H\u0010¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001R+\u0010\u008f\u0001\u001a\u00030\u008a\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bi\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u0099\u0001\u001a\u000707j\u0003`\u0097\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u0098\u0001R\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R!\u0010¥\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001R\u001f\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u0002070<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001e\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¢\u0001R\u001e\u0010°\u0001\u001a\t\u0012\u0004\u0012\u00020@0 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010¢\u0001R,\u0010´\u0001\u001a\u0018\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u0001070²\u0001\u0012\u0004\u0012\u00020@0±\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b~\u0010³\u0001R\u0017\u0010·\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b{\u0010¶\u0001R$\u0010¹\u0001\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0005\u0012\u00030\u0081\u00010¸\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010³\u0001R$\u0010º\u0001\u001a\u000f\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010³\u0001R\"\u0010»\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0015\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010¢\u0001R \u0010¼\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bl\u0010§\u0001R \u0010¾\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bw\u0010½\u0001R\u001a\u0010Â\u0001\u001a\u00030¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\by\u0010Ã\u0001R!\u0010Ç\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010)0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bo\u0010Æ\u0001R\u0019\u0010È\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010Ã\u0001R\u001e\u0010Ê\u0001\u001a\n\u0012\u0005\u0012\u00030É\u00010Å\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010Æ\u0001R&\u0010Î\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020h\u0018\u00010<0Ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bz\u0010Ó\u0001\u001a\u0006\bª\u0001\u0010Ô\u0001R)\u0010Ù\u0001\u001a\u000b\u0012\u0004\u0012\u00020U\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\bÖ\u0001\u0010×\u0001\u0012\u0005\bØ\u0001\u0010\u000bR\u001c\u0010Ý\u0001\u001a\u00070Ú\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0016\u0010ß\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÞ\u0001\u0010\u000eR\u0016\u0010á\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bà\u0001\u0010\u000eR\u0016\u0010ã\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010\u000eR\u0016\u0010å\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bä\u0001\u0010\u000eR&\u0010ê\u0001\u001a\n\u0012\u0005\u0012\u00030É\u00010æ\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\bé\u0001\u0010\u000b\u001a\u0006\bç\u0001\u0010è\u0001R\u0016\u0010ì\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u0010\u000eR\u0016\u0010î\u0001\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bí\u0001\u0010\u000eR\u001c\u0010ò\u0001\u001a\n\u0012\u0005\u0012\u00030É\u00010ï\u00018F¢\u0006\b\u001a\u0006\bð\u0001\u0010ñ\u0001R\u0013\u0010ô\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\bó\u0001\u0010\u000eR\u001d\u0010ö\u0001\u001a\b0\u008a\u0001j\u0003`õ\u00018PX\u0090\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u008e\u0001R\u0015\u0010÷\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u0016\u0010ø\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u000eR\u0016\u0010ù\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u000eR\u0016\u0010ú\u0001\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u000eR\u0019\u0010#\u001a\u0005\u0018\u00010û\u00018PX\u0090\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010ü\u0001¨\u0006þ\u0001"}, d2 = {"Landroidx/compose/runtime/w6;", "Landroidx/compose/runtime/m0;", "Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/n;", "", "C0", "()Lkotlinx/coroutines/n;", "W0", "()V", "", "i1", "()Z", "Lkotlinx/coroutines/m2;", "callingJob", "l1", "(Lkotlinx/coroutines/m2;)V", "", "e", "Landroidx/compose/runtime/j1;", "failedInitialComposition", "recoverable", "d1", "(Ljava/lang/Throwable;Landroidx/compose/runtime/j1;Z)V", "Lkotlin/Function0;", "block", "s1", "(Lkotlin/jvm/functions/Function0;)V", "", "T0", "()Ljava/util/List;", "U0", "y0", "composition", "m1", "(Landroidx/compose/runtime/j1;)V", "r0", "k1", "r1", "Landroidx/compose/runtime/w6$c;", "n1", "()Landroidx/compose/runtime/w6$c;", "p1", "j1", "v0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Lkotlinx/coroutines/r0;", "Landroidx/compose/runtime/a4;", "Lkotlin/ParameterName;", "name", "parentFrameClock", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "h1", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Y0", "Landroidx/collection/s2;", "modifiedValues", "b1", "(Landroidx/compose/runtime/j1;Landroidx/collection/s2;)Landroidx/compose/runtime/j1;", "Landroidx/compose/runtime/v4;", "references", "a1", "(Ljava/util/List;Landroidx/collection/s2;)Ljava/util/List;", "D0", "Lkotlin/Function1;", "f1", "(Landroidx/compose/runtime/j1;)Lkotlin/jvm/functions/Function1;", "t1", "(Landroidx/compose/runtime/j1;Landroidx/collection/s2;)Lkotlin/jvm/functions/Function1;", "T", "A0", "(Landroidx/compose/runtime/j1;Landroidx/collection/s2;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroidx/compose/runtime/snapshots/e;", "snapshot", "s0", "(Landroidx/compose/runtime/snapshots/e;)V", "Landroidx/compose/runtime/b7;", "t0", "()Landroidx/compose/runtime/b7;", "q1", "Landroidx/compose/runtime/tooling/v;", "observer", "Landroidx/compose/runtime/tooling/t;", "q0", "(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;", "x0", "z0", "S0", "action", "Landroidx/compose/runtime/m;", "y", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/runtime/j1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/p7;", "shouldPause", "Landroidx/collection/j3;", "Landroidx/compose/runtime/m6;", "b", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Lkotlin/jvm/functions/Function2;)Landroidx/collection/j3;", "invalidScopes", "s", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/p7;Landroidx/collection/j3;)Landroidx/collection/j3;", "scope", "w", "(Landroidx/compose/runtime/m6;)V", "u0", "X0", "o1", "", "Landroidx/compose/runtime/tooling/j;", "table", "t", "(Ljava/util/Set;)V", "v", "B", "o", "p", "reference", "n", "(Landroidx/compose/runtime/v4;)V", "c", "Landroidx/compose/runtime/u4;", "data", "Landroidx/compose/runtime/h;", "applier", "q", "(Landroidx/compose/runtime/v4;Landroidx/compose/runtime/u4;Landroidx/compose/runtime/h;)V", "x", "r", "(Landroidx/compose/runtime/v4;)Landroidx/compose/runtime/u4;", "", "value", "J", "G0", "()J", "changeCount", "Landroidx/compose/runtime/k;", "Landroidx/compose/runtime/k;", "broadcastFrameClock", "Landroidx/compose/runtime/l5;", "d", "Landroidx/compose/runtime/l5;", "nextFrameEndCallbackQueue", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "stateLock", "f", "Lkotlinx/coroutines/m2;", "runnerJob", "g", "Ljava/lang/Throwable;", "closeCause", "", "h", "Ljava/util/List;", "_knownCompositions", "i", "_knownCompositionsCache", "j", "Landroidx/collection/s2;", "snapshotInvalidations", "Landroidx/compose/runtime/collection/d;", "k", "Landroidx/compose/runtime/collection/d;", "compositionInvalidations", "l", "compositionsAwaitingApply", "m", "movableContentAwaitingInsert", "Landroidx/compose/runtime/collection/c;", "Landroidx/compose/runtime/c4;", "Landroidx/collection/r2;", "movableContentRemoved", "Landroidx/compose/runtime/g5;", "Landroidx/compose/runtime/g5;", "movableContentNestedStatesAvailable", "Landroidx/collection/r2;", "movableContentStatesAvailable", "movableContentNestedExtractionsPending", "failedCompositions", "compositionsRemoved", "Lkotlinx/coroutines/n;", "workContinuation", "", "u", "I", "concurrentCompositionsOutstanding", "Z", "isClosed", "Lkotlinx/coroutines/flow/i0;", "Lkotlinx/coroutines/flow/i0;", "errorState", "frameClockPaused", "Landroidx/compose/runtime/w6$e;", "_state", "Landroidx/compose/runtime/internal/w0;", "z", "Landroidx/compose/runtime/internal/w0;", "pausedScopes", "Lkotlinx/coroutines/a0;", "A", "Lkotlinx/coroutines/a0;", "effectJob", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/collection/n2;", "C", "Landroidx/collection/n2;", "O0", "registrationObservers", "Landroidx/compose/runtime/w6$d;", "D", "Landroidx/compose/runtime/w6$d;", "recomposerInfo", "J0", "hasBroadcastFrameClockAwaitersLocked", "L0", "hasNextFrameEndAwaitersLocked", "I0", "hasBroadcastFrameClockAwaiters", "P0", "shouldKeepRecomposing", "Lkotlinx/coroutines/flow/i;", "Q0", "()Lkotlinx/coroutines/flow/i;", "R0", "state", "N0", "hasSchedulingWork", "K0", "hasFrameWorkLocked", "Lkotlinx/coroutines/flow/x0;", "H0", "()Lkotlinx/coroutines/flow/x0;", "currentState", "M0", "hasPendingWork", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "collectingCallByInformation", "collectingParameterInformation", "collectingSourceInformation", "stackTraceEnabled", "Landroidx/compose/runtime/l0;", "()Landroidx/compose/runtime/l0;", "E", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 11 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 12 Composition.kt\nandroidx/compose/runtime/CompositionKt\n+ 13 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 14 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 15 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 16 Recomposer.kt\nandroidx/compose/runtime/RecomposerKt\n+ 17 CompositeKeyHashCode.jvmAndAndroid.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 18 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 19 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 20 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,1853:1\n1454#1,3:1935\n1453#1,7:1938\n1461#1:1950\n1454#1,3:1973\n1453#1,7:1976\n1461#1:1988\n1454#1,3:2012\n1453#1,7:2015\n1461#1:2081\n26#2,4:1854\n33#2:1861\n33#2:1864\n33#2:1865\n33#2:1868\n33#2:1874\n33#2:1875\n33#2:1876\n33#2:1877\n33#2:1878\n33#2:1884\n33#2:1902\n33#2:1910\n33#2:1911\n33#2:1912\n33#2:1918\n33#2:1929\n33#2:1932\n33#2:1933\n33#2:1934\n33#2:1951\n33#2:1952\n33#2:1965\n33#2:2025\n33#2:2071\n33#2:2082\n33#2:2104\n33#2:2107\n33#2:2108\n33#2:2111\n33#2:2114\n33#2:2117\n33#2:2118\n33#2:2119\n33#2:2120\n33#2:2146\n33#2:2147\n33#2:2148\n33#2:2149\n33#2:2150\n1107#3:1858\n1085#3,2:1859\n519#4:1862\n519#4:1919\n519#4:2105\n519#4:2106\n648#4,2:2112\n643#4,2:2115\n1#5:1863\n1#5:2068\n1255#6,2:1866\n35#7,5:1869\n35#7,5:1885\n35#7,5:1905\n35#7,5:1913\n106#7:1966\n35#7,5:1967\n107#7:1972\n137#7,2:1989\n35#7,3:1991\n139#7,2:1994\n141#7,2:2003\n39#7:2005\n143#7:2006\n97#7,2:2026\n35#7,5:2028\n99#7:2033\n106#7:2034\n35#7,5:2035\n107#7:2040\n97#7,2:2041\n35#7,5:2043\n99#7:2048\n129#7:2049\n35#7,5:2050\n130#7:2055\n129#7:2056\n35#7,5:2057\n130#7:2062\n227#7,2:2063\n35#7,3:2065\n39#7:2069\n229#7:2070\n246#7,2:2072\n79#7,5:2074\n248#7:2079\n35#7,5:2176\n150#8,5:1879\n150#8,5:1945\n150#8,5:1983\n150#8,3:2022\n154#8:2080\n150#8,5:2099\n287#9,6:1890\n287#9,6:1896\n287#9,4:2085\n292#9:2091\n287#9,6:2093\n919#10,2:1903\n919#10,2:2089\n351#11,9:1920\n360#11,2:1930\n322#12,6:1953\n322#12,6:1959\n384#13,7:1996\n1416#14:2007\n1395#14,4:2008\n23#15,2:2083\n25#15:2092\n86#16:2109\n31#17:2110\n357#18,4:2121\n329#18,6:2125\n339#18,3:2132\n342#18,9:2136\n361#18:2145\n1399#19:2131\n1270#19:2135\n1399#19:2161\n1270#19:2165\n231#20,3:2151\n200#20,7:2154\n211#20,3:2162\n214#20,9:2166\n234#20:2175\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n*L\n1178#1:1935,3\n1178#1:1938,7\n1178#1:1950\n1310#1:1973,3\n1310#1:1976,7\n1310#1:1988\n1333#1:2012,3\n1333#1:2015,7\n1333#1:2081\n250#1:1854,4\n344#1:1861\n397#1:1864\n411#1:1865\n507#1:1868\n531#1:1874\n534#1:1875\n543#1:1876\n803#1:1877\n834#1:1878\n882#1:1884\n938#1:1902\n962#1:1910\n977#1:1911\n993#1:1912\n1013#1:1918\n1026#1:1929\n1115#1:1932\n1130#1:1933\n1165#1:1934\n1181#1:1951\n1188#1:1952\n1274#1:1965\n1337#1:2025\n1393#1:2071\n1415#1:2082\n1485#1:2104\n1525#1:2107\n1538#1:2108\n1574#1:2111\n1582#1:2114\n1592#1:2117\n1600#1:2118\n1608#1:2119\n1633#1:2120\n1646#1:2146\n1659#1:2147\n314#1:2148\n298#1:2149\n1280#1:2150\n258#1:1858\n258#1:1859,2\n379#1:1862\n1015#1:1919\n1487#1:2105\n1497#1:2106\n1576#1:2112,2\n1584#1:2115,2\n1390#1:2068\n411#1:1866,2\n517#1:1869,5\n897#1:1885,5\n946#1:1905,5\n994#1:1913,5\n1275#1:1966\n1275#1:1967,5\n1275#1:1972\n1330#1:1989,2\n1330#1:1991,3\n1330#1:1994,2\n1330#1:2003,2\n1330#1:2005\n1330#1:2006\n1339#1:2026,2\n1339#1:2028,5\n1339#1:2033\n1350#1:2034\n1350#1:2035,5\n1350#1:2040\n1358#1:2041,2\n1358#1:2043,5\n1358#1:2048\n1382#1:2049\n1382#1:2050,5\n1382#1:2055\n1382#1:2056\n1382#1:2057,5\n1382#1:2062\n1390#1:2063,2\n1390#1:2065,3\n1390#1:2069\n1390#1:2070\n1396#1:2072,2\n1396#1:2074,5\n1396#1:2079\n1613#1:2176,5\n871#1:1879,5\n1178#1:1945,5\n1310#1:1983,5\n1333#1:2022,3\n1333#1:2080\n1459#1:2099,5\n918#1:1890,6\n927#1:1896,6\n1422#1:2085,4\n1422#1:2091\n1427#1:2093,6\n945#1:1903,2\n1422#1:2089,2\n1025#1:1920,9\n1025#1:1930,2\n1231#1:1953,6\n1248#1:1959,6\n1330#1:1996,7\n1332#1:2007\n1332#1:2008,4\n1422#1:2083,2\n1422#1:2092\n1549#1:2109\n1549#1:2110\n1638#1:2121,4\n1638#1:2125,6\n1638#1:2132,3\n1638#1:2136,9\n1638#1:2145\n1638#1:2131\n1638#1:2135\n1315#1:2161\n1315#1:2165\n1315#1:2151,3\n1315#1:2154,7\n1315#1:2162,3\n1315#1:2166,9\n1315#1:2175\n*E\n"})
public final class w6 extends m0 {
    public static final int F = 8;

    @qd.l
    private final kotlinx.coroutines.a0 A;

    @qd.l
    private final CoroutineContext B;

    @qd.m
    private androidx.collection.n2<androidx.compose.runtime.tooling.v> C;

    @qd.l
    private final d D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f31539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k f31540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final l5 f31541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f31542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f31543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Throwable f31544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<j1> f31545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private List<? extends j1> f31546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private androidx.collection.s2<Object> f31547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<j1> f31548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final List<j1> f31549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final List<v4> f31550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f31551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final g5 f31552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<v4, u4> f31553p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, Object> f31554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private List<j1> f31555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.collection.s2<j1> f31556s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.n<? super Unit> f31557t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f31558u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f31559v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private kotlinx.coroutines.flow.i0<c> f31560w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f31561x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<e> f31562y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.w0<androidx.collection.s2<m6>> f31563z;

    @qd.l
    public static final a E = new a();

    @qd.l
    private static final kotlinx.coroutines.flow.i0<androidx.compose.runtime.external.kotlinx.collections.immutable.i<d>> G = kotlinx.coroutines.flow.z0.a(androidx.compose.runtime.external.kotlinx.collections.immutable.a.K());

    @qd.l
    private static final AtomicReference<Boolean> H = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001e\u0010\u0003R\u001d\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R$\u0010'\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004R\u00020\u00050&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u000b0)j\b\u0012\u0004\u0012\u00020\u000b`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/runtime/w6$a;", "", "<init>", "()V", "Landroidx/compose/runtime/w6$d;", "Landroidx/compose/runtime/w6;", "info", "", "c", "(Landroidx/compose/runtime/w6$d;)V", "j", "", "value", "l", "(Z)V", "k", "()Ljava/lang/Object;", "token", "i", "(Ljava/lang/Object;)V", "", "key", "h", "(I)V", "", "Landroidx/compose/runtime/z6;", "e", "()Ljava/util/List;", "Landroidx/compose/runtime/a7;", "f", "d", "Lkotlinx/coroutines/flow/x0;", "", "Landroidx/compose/runtime/b7;", "g", "()Lkotlinx/coroutines/flow/x0;", "runningRecomposers", "Lkotlinx/coroutines/flow/i0;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;", "_runningRecomposers", "Lkotlinx/coroutines/flow/i0;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1853:1\n1374#2:1854\n1460#2,5:1855\n1869#2,2:1860\n1869#2,2:1872\n1869#2,2:1874\n1617#2,9:1876\n1869#2:1885\n1870#2:1887\n1626#2:1888\n1617#2,9:1889\n1869#2:1898\n1870#2:1900\n1626#2:1901\n1617#2,9:1902\n1869#2:1911\n1870#2:1913\n1626#2:1914\n35#3,5:1862\n35#3,5:1867\n1#4:1886\n1#4:1899\n1#4:1912\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n*L\n1709#1:1854\n1709#1:1855,5\n1717#1:1860,2\n1723#1:1872,2\n1729#1:1874,2\n1745#1:1876,9\n1745#1:1885\n1745#1:1887\n1745#1:1888\n1749#1:1889,9\n1749#1:1898\n1749#1:1900\n1749#1:1901\n1752#1:1902,9\n1752#1:1911\n1752#1:1913\n1752#1:1914\n1720#1:1862,5\n1721#1:1867,5\n1745#1:1886\n1749#1:1899\n1752#1:1912\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(d dVar) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVar;
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarAdd;
            do {
                iVar = (androidx.compose.runtime.external.kotlinx.collections.immutable.i) w6.G.getValue();
                iVarAdd = iVar.add(dVar);
                if (iVar == iVarAdd) {
                    return;
                }
            } while (!w6.G.compareAndSet(iVar, iVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(d dVar) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVar;
            androidx.compose.runtime.external.kotlinx.collections.immutable.i iVarRemove;
            do {
                iVar = (androidx.compose.runtime.external.kotlinx.collections.immutable.i) w6.G.getValue();
                iVarRemove = iVar.remove(dVar);
                if (iVar == iVarRemove) {
                    return;
                }
            } while (!w6.G.compareAndSet(iVar, iVarRemove));
        }

        public final void d() {
            Iterable iterable = (Iterable) w6.G.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                c cVarN1 = w6.this.n1();
                if (cVarN1 != null) {
                    arrayList.add(cVarN1);
                }
            }
        }

        @qd.l
        public final List<z6> e() {
            Iterable iterable = (Iterable) w6.G.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a7 a7VarF = ((d) it.next()).f();
                z6 z6Var = a7VarF != null ? (z6) a7VarF : null;
                if (z6Var != null) {
                    arrayList.add(z6Var);
                }
            }
            return arrayList;
        }

        @qd.l
        public final List<a7> f() {
            Iterable iterable = (Iterable) w6.G.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a7 a7VarF = ((d) it.next()).f();
                if (a7VarF != null) {
                    arrayList.add(a7VarF);
                }
            }
            return arrayList;
        }

        @qd.l
        public final kotlinx.coroutines.flow.x0<Set<b7>> g() {
            return w6.G;
        }

        public final void h(int i10) {
            w6.H.set(Boolean.TRUE);
            for (d dVar : (Iterable) w6.G.getValue()) {
                a7 a7VarF = dVar.f();
                if (a7VarF == null || ((c) a7VarF).b()) {
                    dVar.i();
                    dVar.h(i10);
                    dVar.j();
                }
            }
        }

        public final void i(@qd.l Object obj) {
            w6.H.set(Boolean.TRUE);
            Iterator it = ((Iterable) w6.G.getValue()).iterator();
            while (it.hasNext()) {
                ((d) it.next()).i();
            }
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.runtime.Recomposer.HotReloadable>");
            List list = (List) obj;
            List list2 = list;
            int size = list2.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((b) list.get(i10)).c();
            }
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((b) list.get(i11)).b();
            }
            Iterator it2 = ((Iterable) w6.G.getValue()).iterator();
            while (it2.hasNext()) {
                ((d) it2.next()).j();
            }
        }

        @qd.l
        public final Object k() {
            w6.H.set(Boolean.TRUE);
            Iterable iterable = (Iterable) w6.G.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                CollectionsKt.s0(arrayList, ((d) it.next()).k());
            }
            return arrayList;
        }

        public final void l(boolean z10) {
            w6.H.set(Boolean.valueOf(z10));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000bR!\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0002\b\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/w6$b;", "", "Landroidx/compose/runtime/p0;", "composition", "<init>", "(Landroidx/compose/runtime/p0;)V", "", "a", "()V", "c", "b", "Landroidx/compose/runtime/p0;", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "Lkotlin/jvm/functions/Function2;", "composable", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final p0 f31564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private Function2<? super h0, ? super Integer, Unit> f31565b;

        public b(@qd.l p0 p0Var) {
            this.f31564a = p0Var;
            this.f31565b = p0Var.H();
        }

        public final void a() {
            if (this.f31564a.X()) {
                this.f31564a.c(x.f31612a.b());
            }
        }

        public final void b() {
            if (this.f31564a.X()) {
                this.f31564a.c(this.f31565b);
            }
        }

        public final void c() {
            this.f31564a.c0(this.f31565b);
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/w6$c;", "Landroidx/compose/runtime/z6;", "Landroidx/compose/runtime/a7;", "", "cause", "", "isRecoverable", "<init>", "(Ljava/lang/Throwable;Z)V", "a", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "b", "Z", "()Z", "recoverable", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements z6, a7 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Throwable f31566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f31567b;

        public c(@qd.l Throwable th, boolean z10) {
            this.f31566a = th;
            this.f31567b = z10;
        }

        @Override // androidx.compose.runtime.z6
        public boolean a() {
            return this.f31567b;
        }

        @Override // androidx.compose.runtime.a7
        public boolean b() {
            return this.f31567b;
        }

        @Override // androidx.compose.runtime.z6, androidx.compose.runtime.a7
        @qd.l
        public Throwable getCause() {
            return this.f31566a;
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00178VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010 \u001a\u0004\u0018\u00010\u00188FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/runtime/w6$d;", "Landroidx/compose/runtime/b7;", "<init>", "(Landroidx/compose/runtime/w6;)V", "Landroidx/compose/runtime/tooling/v;", "observer", "Landroidx/compose/runtime/tooling/t;", "d", "(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;", "", "key", "", "h", "(I)V", "", "Landroidx/compose/runtime/w6$b;", "k", "()Ljava/util/List;", "Landroidx/compose/runtime/w6$c;", "i", "()Landroidx/compose/runtime/w6$c;", "j", "()V", "Lkotlinx/coroutines/flow/x0;", "Landroidx/compose/runtime/a7;", "c", "()Lkotlinx/coroutines/flow/x0;", "b", "errorState", "f", "()Landroidx/compose/runtime/a7;", "g", "currentError", "Lkotlinx/coroutines/flow/i;", "Landroidx/compose/runtime/w6$e;", "getState", "()Lkotlinx/coroutines/flow/i;", "state", "", "e", "()Z", "hasPendingWork", "", "a", "()J", "changeCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1853:1\n33#2:1854\n227#3,2:1855\n35#3,3:1857\n39#3:1861\n229#3:1862\n35#3,5:1863\n227#3,2:1868\n35#3,3:1870\n39#3:1874\n229#3:1875\n97#3,2:1876\n35#3,3:1878\n39#3:1882\n99#3:1883\n1#4:1860\n1#4:1873\n1#4:1881\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n*L\n440#1:1854\n449#1:1855,2\n449#1:1857,3\n449#1:1861\n449#1:1862\n450#1:1863,5\n456#1:1868,2\n456#1:1870,3\n456#1:1874\n456#1:1875\n457#1:1876,2\n457#1:1878,3\n457#1:1882\n457#1:1883\n449#1:1860\n456#1:1873\n*E\n"})
    private final class d implements b7 {
        public d() {
        }

        @androidx.compose.runtime.tooling.g
        public static /* synthetic */ void b() {
        }

        @androidx.compose.runtime.tooling.g
        public static /* synthetic */ void g() {
        }

        @Override // androidx.compose.runtime.b7
        public long a() {
            return w6.this.G0();
        }

        @Override // androidx.compose.runtime.b7
        @qd.l
        public kotlinx.coroutines.flow.x0<a7> c() {
            return w6.this.f31560w;
        }

        @Override // androidx.compose.runtime.b7
        @qd.l
        public androidx.compose.runtime.tooling.t d(@qd.l androidx.compose.runtime.tooling.v vVar) {
            return w6.this.q0(vVar);
        }

        @Override // androidx.compose.runtime.b7
        public boolean e() {
            return w6.this.M0();
        }

        @qd.m
        public final a7 f() {
            c cVar;
            Object obj = w6.this.f31542e;
            w6 w6Var = w6.this;
            synchronized (obj) {
                cVar = (c) w6Var.f31560w.getValue();
            }
            return cVar;
        }

        @Override // androidx.compose.runtime.b7
        @qd.l
        public kotlinx.coroutines.flow.i<e> getState() {
            return w6.this.H0();
        }

        public final void h(int i10) {
            List listT0 = w6.this.T0();
            ArrayList arrayList = new ArrayList(listT0.size());
            int size = listT0.size();
            for (int i11 = 0; i11 < size; i11++) {
                j1 j1Var = (j1) listT0.get(i11);
                p0 p0Var = j1Var instanceof p0 ? (p0) j1Var : null;
                if (p0Var != null) {
                    arrayList.add(p0Var);
                }
            }
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                ((p0) arrayList.get(i12)).V(i10);
            }
        }

        @qd.m
        public final c i() {
            return w6.this.n1();
        }

        public final void j() {
            w6.this.p1();
        }

        @qd.l
        public final List<b> k() {
            List listT0 = w6.this.T0();
            ArrayList arrayList = new ArrayList(listT0.size());
            int size = listT0.size();
            for (int i10 = 0; i10 < size; i10++) {
                j1 j1Var = (j1) listT0.get(i10);
                p0 p0Var = j1Var instanceof p0 ? (p0) j1Var : null;
                if (p0Var != null) {
                    arrayList.add(p0Var);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                b bVar = new b((p0) arrayList.get(i11));
                bVar.a();
                arrayList2.add(bVar);
            }
            return arrayList2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/w6$e;", "", "<init>", "(Ljava/lang/String;I)V", "ShutDown", "ShuttingDown", "Inactive", "InactivePendingWork", "Idle", "PendingWork", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e ShutDown = new e("ShutDown", 0);
        public static final e ShuttingDown = new e("ShuttingDown", 1);
        public static final e Inactive = new e("Inactive", 2);
        public static final e InactivePendingWork = new e("InactivePendingWork", 3);
        public static final e Idle = new e("Idle", 4);
        public static final e PendingWork = new e("PendingWork", 5);

        static {
            e[] eVarArrA = a();
            $VALUES = eVarArrA;
            $ENTRIES = EnumEntriesKt.c(eVarArrA);
        }

        private e(String str, int i10) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{ShutDown, ShuttingDown, Inactive, InactivePendingWork, Idle, PendingWork};
        }

        @qd.l
        public static EnumEntries<e> b() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/w6$f", "Landroidx/compose/runtime/tooling/t;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$addCompositionRegistrationObserver$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,1853:1\n33#2:1854\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$addCompositionRegistrationObserver$2\n*L\n955#1:1854\n*E\n"})
    public static final class f implements androidx.compose.runtime.tooling.t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.tooling.v f31570b;

        f(androidx.compose.runtime.tooling.v vVar) {
            this.f31570b = vVar;
        }

        @Override // androidx.compose.runtime.tooling.t
        public void dispose() {
            Object obj = w6.this.f31542e;
            w6 w6Var = w6.this;
            androidx.compose.runtime.tooling.v vVar = this.f31570b;
            synchronized (obj) {
                androidx.collection.n2 n2Var = w6Var.C;
                if (n2Var != null) {
                    n2Var.C0(vVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/w6$e;", "it", "", "<anonymous>", "(Landroidx/compose/runtime/w6$e;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$awaitIdle$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<e, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31572b;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(2, continuation);
            gVar.f31572b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f31571a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(((e) this.f31572b).compareTo(e.Idle) > 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e eVar, Continuation<? super Boolean> continuation) {
            return ((g) create(eVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/w6$e;", "it", "", "<anonymous>", "(Landroidx/compose/runtime/w6$e;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$join$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<e, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f31573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f31574b;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(2, continuation);
            hVar.f31574b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f31573a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(((e) this.f31574b) == e.ShutDown);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e eVar, Continuation<? super Boolean> continuation) {
            return ((h) create(eVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1081}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1853:1\n35#2,5:1854\n33#3:1859\n33#3:1860\n41#4,3:1861\n46#4:1889\n48#4:1892\n231#5,3:1864\n200#5,7:1867\n211#5,3:1875\n214#5,2:1879\n217#5,6:1882\n234#5:1888\n1399#6:1874\n1270#6:1878\n54#7:1881\n1869#8,2:1890\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n*L\n1079#1:1854,5\n1084#1:1859\n1054#1:1860\n1057#1:1861,3\n1057#1:1889\n1057#1:1892\n1057#1:1864,3\n1057#1:1867,7\n1057#1:1875,3\n1057#1:1879,2\n1057#1:1882,6\n1057#1:1888\n1057#1:1874\n1057#1:1878\n1060#1:1881\n1057#1:1890,2\n*E\n"})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f31575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f31576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f31577c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<kotlinx.coroutines.r0, a4, Continuation<? super Unit>, Object> f31579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a4 f31580f;

        /* JADX INFO: compiled from: Recomposer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", i = {}, l = {1081}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f31581a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f31582b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function3<kotlinx.coroutines.r0, a4, Continuation<? super Unit>, Object> f31583c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a4 f31584d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super kotlinx.coroutines.r0, ? super a4, ? super Continuation<? super Unit>, ? extends Object> function3, a4 a4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f31583c = function3;
                this.f31584d = a4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f31583c, this.f31584d, continuation);
                aVar.f31582b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f31581a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f31582b;
                    Function3<kotlinx.coroutines.r0, a4, Continuation<? super Unit>, Object> function3 = this.f31583c;
                    a4 a4Var = this.f31584d;
                    this.f31581a = 1;
                    if (function3.r(r0Var, a4Var, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(Function3<? super kotlinx.coroutines.r0, ? super a4, ? super Continuation<? super Unit>, ? extends Object> function3, a4 a4Var, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f31579e = function3;
            this.f31580f = a4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Unit n(w6 w6Var, Set set, androidx.compose.runtime.snapshots.m mVar) {
            kotlinx.coroutines.n nVarC0;
            synchronized (w6Var.f31542e) {
                try {
                    if (((e) w6Var.f31562y.getValue()).compareTo(e.Idle) >= 0) {
                        androidx.collection.s2 s2Var = w6Var.f31547j;
                        if (set instanceof androidx.compose.runtime.collection.g) {
                            androidx.collection.j3 j3VarB = ((androidx.compose.runtime.collection.g) set).b();
                            Object[] objArr = j3VarB.f6033b;
                            long[] jArr = j3VarB.f6032a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j10 = jArr[i10];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                                        for (int i12 = 0; i12 < i11; i12++) {
                                            if ((255 & j10) < 128) {
                                                Object obj = objArr[(i10 << 3) + i12];
                                                if (!(obj instanceof androidx.compose.runtime.snapshots.d1) || ((androidx.compose.runtime.snapshots.d1) obj).X(1)) {
                                                    s2Var.C(obj);
                                                }
                                            }
                                            j10 >>= 8;
                                        }
                                        if (i11 != 8) {
                                            break;
                                        }
                                        if (i10 == length) {
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            for (Object obj2 : set) {
                                if (!(obj2 instanceof androidx.compose.runtime.snapshots.d1) || ((androidx.compose.runtime.snapshots.d1) obj2).X(1)) {
                                    s2Var.C(obj2);
                                }
                            }
                        }
                        nVarC0 = w6Var.C0();
                    } else {
                        nVarC0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (nVarC0 != null) {
                Result.Companion companion = Result.f107742b;
                nVarC0.resumeWith(Unit.f107790a);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = w6.this.new i(this.f31579e, this.f31580f, continuation);
            iVar.f31577c = obj;
            return iVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.m2 m2VarA;
            androidx.compose.runtime.snapshots.h hVar;
            Throwable th;
            Object obj2;
            Object obj3;
            Unit unit;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f31576b;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (androidx.compose.runtime.snapshots.h) this.f31575a;
                m2VarA = (kotlinx.coroutines.m2) this.f31577c;
                try {
                    ResultKt.n(obj);
                    hVar.dispose();
                    obj3 = w6.this.f31542e;
                    w6 w6Var = w6.this;
                    synchronized (obj3) {
                        try {
                            if (w6Var.f31543f == m2VarA) {
                                w6Var.f31543f = null;
                            }
                            if (w6Var.C0() != null) {
                                j0.d("called outside of runRecomposeAndApplyChanges");
                            }
                            unit = Unit.f107790a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    w6.E.j(w6.this.D);
                    return unit;
                } catch (Throwable th3) {
                    th = th3;
                    hVar.dispose();
                    obj2 = w6.this.f31542e;
                    w6 w6Var2 = w6.this;
                    synchronized (obj2) {
                        try {
                            if (w6Var2.f31543f == m2VarA) {
                                w6Var2.f31543f = null;
                            }
                            if (w6Var2.C0() != null) {
                                j0.d("called outside of runRecomposeAndApplyChanges");
                            }
                            Unit unit2 = Unit.f107790a;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    w6.E.j(w6.this.D);
                    throw th;
                }
            }
            ResultKt.n(obj);
            m2VarA = kotlinx.coroutines.o2.A(((kotlinx.coroutines.r0) this.f31577c).getCoroutineContext());
            w6.this.l1(m2VarA);
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            final w6 w6Var3 = w6.this;
            androidx.compose.runtime.snapshots.h hVarT = aVar.t(new Function2() { // from class: androidx.compose.runtime.x6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return w6.i.n(w6Var3, (Set) obj4, (androidx.compose.runtime.snapshots.m) obj5);
                }
            });
            w6.E.c(w6.this.D);
            try {
                List listT0 = w6.this.T0();
                int size = listT0.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((j1) listT0.get(i11)).q0();
                }
                a aVar2 = new a(this.f31579e, this.f31580f, null);
                this.f31577c = m2VarA;
                this.f31575a = hVarT;
                this.f31576b = 1;
                if (kotlinx.coroutines.s0.g(aVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                hVar = hVarT;
                hVar.dispose();
                obj3 = w6.this.f31542e;
                w6 w6Var4 = w6.this;
                synchronized (obj3) {
                }
            } catch (Throwable th5) {
                hVar = hVarT;
                th = th5;
                hVar.dispose();
                obj2 = w6.this.f31542e;
                w6 w6Var22 = w6.this;
                synchronized (obj2) {
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/compose/runtime/a4;", "parentFrameClock", "", "<anonymous>", "(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/a4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {615, 626}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, v = 1)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 9 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1853:1\n33#2:1854\n33#2:1935\n33#2:1949\n33#2:1965\n33#2:2074\n35#3,5:1855\n35#3,5:1936\n35#3,5:1958\n35#3,5:1966\n35#3,5:2010\n35#3,5:2015\n231#4,3:1860\n200#4,7:1863\n211#4,3:1871\n214#4,9:1875\n234#4:1884\n231#4,3:1885\n200#4,7:1888\n211#4,3:1896\n214#4,9:1900\n234#4:1909\n231#4,3:1910\n200#4,7:1913\n211#4,3:1921\n214#4,9:1925\n234#4:1934\n231#4,3:2022\n200#4,7:2025\n211#4,3:2033\n214#4,9:2037\n234#4:2046\n231#4,3:2047\n200#4,7:2050\n211#4,3:2058\n214#4,9:2062\n234#4:2071\n1399#5:1870\n1270#5:1874\n1399#5:1895\n1270#5:1899\n1399#5:1920\n1270#5:1924\n1399#5:2032\n1270#5:2036\n1399#5:2057\n1270#5:2061\n45#6,5:1941\n45#6,3:1946\n49#6:1963\n424#7,8:1950\n519#7:1964\n742#7,15:1971\n851#8,21:1986\n873#8:2021\n874#8,2:2072\n150#9,3:2007\n154#9:2020\n1395#10,4:2075\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n*L\n577#1:1854\n608#1:1935\n644#1:1949\n675#1:1965\n774#1:2074\n581#1:1855,5\n609#1:1936,5\n654#1:1958,5\n676#1:1966,5\n729#1:2010,5\n732#1:2015,5\n587#1:1860,3\n587#1:1863,7\n587#1:1871,3\n587#1:1875,9\n587#1:1884\n593#1:1885,3\n593#1:1888,7\n593#1:1896,3\n593#1:1900,9\n593#1:1909\n598#1:1910,3\n598#1:1913,7\n598#1:1921,3\n598#1:1925,9\n598#1:1934\n747#1:2022,3\n747#1:2025,7\n747#1:2033,3\n747#1:2037,9\n747#1:2046\n761#1:2047,3\n761#1:2050,7\n761#1:2058,3\n761#1:2062,9\n761#1:2071\n587#1:1870\n587#1:1874\n593#1:1895\n593#1:1899\n598#1:1920\n598#1:1924\n747#1:2032\n747#1:2036\n761#1:2057\n761#1:2061\n630#1:1941,5\n640#1:1946,3\n640#1:1963\n645#1:1950,8\n673#1:1964\n689#1:1971,15\n719#1:1986,21\n719#1:2021\n719#1:2072,2\n719#1:2007,3\n719#1:2020\n775#1:2075,4\n*E\n"})
    static final class j extends SuspendLambda implements Function3<kotlinx.coroutines.r0, a4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f31585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f31586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f31587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f31588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f31589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f31590f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f31591g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f31592h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f31593i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f31594j;

        j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static final void n(w6 w6Var, List<j1> list, List<v4> list2, List<j1> list3, androidx.collection.s2<j1> s2Var, androidx.collection.s2<j1> s2Var2, androidx.collection.s2<Object> s2Var3, androidx.collection.s2<j1> s2Var4) {
            char c10;
            long j10;
            long j11;
            synchronized (w6Var.f31542e) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        j1 j1Var = list3.get(i10);
                        j1Var.H0();
                        w6Var.j1(j1Var);
                    }
                    list3.clear();
                    Object[] objArr = s2Var.f6033b;
                    long[] jArr = s2Var.f6032a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        j10 = 255;
                        while (true) {
                            long j12 = jArr[i11];
                            c10 = 7;
                            j11 = -9187201950435737472L;
                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((j12 & 255) < 128) {
                                        j1 j1Var2 = (j1) objArr[(i11 << 3) + i13];
                                        j1Var2.H0();
                                        w6Var.j1(j1Var2);
                                    }
                                    j12 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                } else if (i11 == length) {
                                    break;
                                } else {
                                    i11++;
                                }
                            }
                        }
                    } else {
                        c10 = 7;
                        j10 = 255;
                        j11 = -9187201950435737472L;
                    }
                    s2Var.L();
                    Object[] objArr2 = s2Var2.f6033b;
                    long[] jArr2 = s2Var2.f6032a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j13 = jArr2[i14];
                            if ((((~j13) << c10) & j13 & j11) != j11) {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j13 & j10) < 128) {
                                        ((j1) objArr2[(i14 << 3) + i16]).t0();
                                    }
                                    j13 >>= 8;
                                }
                                if (i15 != 8) {
                                    break;
                                } else if (i14 == length2) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    s2Var2.L();
                    s2Var3.L();
                    Object[] objArr3 = s2Var4.f6033b;
                    long[] jArr3 = s2Var4.f6032a;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i17 = 0;
                        while (true) {
                            long j14 = jArr3[i17];
                            if ((((~j14) << c10) & j14 & j11) != j11) {
                                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if ((j14 & j10) < 128) {
                                        j1 j1Var3 = (j1) objArr3[(i17 << 3) + i19];
                                        j1Var3.H0();
                                        w6Var.j1(j1Var3);
                                    }
                                    j14 >>= 8;
                                }
                                if (i18 != 8) {
                                    break;
                                } else if (i17 == length3) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                        }
                    }
                    s2Var4.L();
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static final void q(List<v4> list, w6 w6Var) {
            list.clear();
            synchronized (w6Var.f31542e) {
                try {
                    List list2 = w6Var.f31550m;
                    int size = list2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        list.add((v4) list2.get(i10));
                    }
                    w6Var.f31550m.clear();
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:110:0x020d  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x018d  */
        /* JADX WARN: Type inference failed for: r0v39 */
        /* JADX WARN: Type inference failed for: r0v57 */
        /* JADX WARN: Type inference failed for: r0v60 */
        /* JADX WARN: Type inference failed for: r24v0, types: [androidx.collection.j3, androidx.collection.s2] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20, types: [int] */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v22, types: [int] */
        /* JADX WARN: Type inference failed for: r3v25 */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r4v15, types: [int] */
        /* JADX WARN: Type inference failed for: r4v27, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29 */
        /* JADX WARN: Type inference failed for: r5v8, types: [T[], java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static final Unit z(w6 w6Var, androidx.collection.s2 s2Var, androidx.collection.s2 s2Var2, List list, List list2, androidx.collection.s2 s2Var3, List list3, androidx.collection.s2 s2Var4, Set set, long j10) {
            boolean z10;
            char c10;
            long j11;
            w6 w6Var2 = w6Var;
            ?? r72 = list3;
            androidx.collection.s2 s2Var5 = s2Var4;
            if (w6Var2.I0()) {
                androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
                d1Var.getClass();
                Trace.beginSection("Recomposer:animation");
                try {
                    w6Var2.f31540c.q(j10);
                    androidx.compose.runtime.snapshots.m.f31262e.A();
                    Unit unit = Unit.f107790a;
                    d1Var.getClass();
                    Trace.endSection();
                } finally {
                    androidx.compose.runtime.internal.d1.f30517a.getClass();
                    Trace.endSection();
                }
            }
            androidx.compose.runtime.internal.d1.f30517a.getClass();
            Trace.beginSection("Recomposer:recompose");
            try {
                w6Var2.i1();
                synchronized (w6Var2.f31542e) {
                    try {
                        androidx.compose.runtime.collection.d dVar = w6Var2.f31548k;
                        Object[] objArr = dVar.f29587a;
                        int iJ = dVar.J();
                        z10 = false;
                        for (int i10 = 0; i10 < iJ; i10++) {
                            list.add((j1) objArr[i10]);
                        }
                        w6Var2.f31548k.clear();
                        Unit unit2 = Unit.f107790a;
                    } finally {
                    }
                }
                s2Var.L();
                s2Var2.L();
            } catch (Throwable th) {
                throw th;
            }
            while (true) {
                if (list.isEmpty() && list2.isEmpty()) {
                    break;
                }
                try {
                    int size = list.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        j1 j1Var = (j1) list.get(i11);
                        j1 j1VarB1 = w6Var2.b1(j1Var, s2Var);
                        if (j1VarB1 != null) {
                            list3.add(j1VarB1);
                            Unit unit3 = Unit.f107790a;
                        }
                        s2Var2.C(j1Var);
                    }
                    list.clear();
                    if (s2Var.s() || w6Var2.f31548k.J() != 0) {
                        synchronized (w6Var2.f31542e) {
                            try {
                                List listU0 = w6Var2.U0();
                                int size2 = listU0.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    j1 j1Var2 = (j1) listU0.get(i12);
                                    if (!s2Var2.e(j1Var2) && j1Var2.s0(set)) {
                                        list.add(j1Var2);
                                    }
                                }
                                androidx.compose.runtime.collection.d dVar2 = w6Var2.f31548k;
                                int iJ2 = dVar2.J();
                                int i13 = 0;
                                for (int i14 = 0; i14 < iJ2; i14++) {
                                    j1 j1Var3 = (j1) dVar2.f29587a[i14];
                                    if (!s2Var2.e(j1Var3) && !list.contains(j1Var3)) {
                                        list.add(j1Var3);
                                        i13++;
                                    } else if (i13 > 0) {
                                        Object[] objArr2 = dVar2.f29587a;
                                        objArr2[i14 - i13] = objArr2[i14];
                                    }
                                }
                                int i15 = iJ2 - i13;
                                ArraysKt.M1(dVar2.f29587a, null, i15, iJ2);
                                dVar2.l0(i15);
                                Unit unit4 = Unit.f107790a;
                            } finally {
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        try {
                            q(list2, w6Var2);
                            while (!list2.isEmpty()) {
                                s2Var3.c0(w6Var2.a1(list2, s2Var));
                                q(list2, w6Var2);
                            }
                        } catch (Throwable th2) {
                            w6.e1(w6Var2, th2, null, true, 2, null);
                            n(w6Var, list, list2, list3, s2Var3, s2Var4, s2Var, s2Var2);
                            return Unit.f107790a;
                        }
                    } else {
                        w6Var2 = w6Var;
                    }
                    r72 = list3;
                    s2Var5 = s2Var4;
                    z10 = false;
                } catch (Throwable th3) {
                    try {
                        w6.e1(w6Var, th3, null, true, 2, null);
                        n(w6Var, list, list2, list3, s2Var3, s2Var4, s2Var, s2Var2);
                        return Unit.f107790a;
                    } finally {
                        list.clear();
                    }
                }
                throw th;
            }
            androidx.compose.runtime.snapshots.m.f31262e.getClass();
            androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
            androidx.compose.runtime.snapshots.m i1Var = mVarL instanceof androidx.compose.runtime.snapshots.e ? new androidx.compose.runtime.snapshots.i1((androidx.compose.runtime.snapshots.e) mVarL, null, null, true, false) : new androidx.compose.runtime.snapshots.j1(mVarL, null, true, z10);
            try {
                androidx.compose.runtime.snapshots.m mVarU = i1Var.u();
                try {
                    if (!((Collection) r72).isEmpty()) {
                        w6Var2.f31539b = w6Var2.G0() + 1;
                        try {
                            int size3 = ((Collection) r72).size();
                            for (?? r32 = z10; r32 < size3; r32++) {
                                s2Var5.C((j1) r72.get(r32));
                            }
                            int size4 = ((Collection) r72).size();
                            for (?? r33 = z10; r33 < size4; r33++) {
                                ((j1) r72.get(r33)).E0();
                            }
                            r72.clear();
                        } catch (Throwable th4) {
                            try {
                                w6.e1(w6Var2, th4, null, false, 6, null);
                                n(w6Var, list, list2, r72, s2Var3, s2Var5, s2Var, s2Var2);
                                Unit unit5 = Unit.f107790a;
                                i1Var.B(mVarU);
                                return unit5;
                            } finally {
                                list3.clear();
                            }
                        }
                    }
                    if (s2Var3.s()) {
                        try {
                            s2Var5.b0(s2Var3);
                            Object[] objArr3 = s2Var3.f6033b;
                            long[] jArr = s2Var3.f6032a;
                            c10 = 7;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                ?? r42 = z10;
                                while (true) {
                                    long j12 = jArr[r42];
                                    j11 = 128;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i16 = 8 - ((~(r42 - length)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j12 & 255) < 128) {
                                                ((j1) objArr3[(r42 << 3) + i17]).v0();
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        }
                                        if (r42 == length) {
                                            break;
                                        }
                                        r42++;
                                    }
                                }
                            } else {
                                j11 = 128;
                            }
                        } catch (Throwable th5) {
                            try {
                                w6.e1(w6Var, th5, null, false, 6, null);
                                n(w6Var, list, list2, list3, s2Var3, s2Var5, s2Var, s2Var2);
                                Unit unit6 = Unit.f107790a;
                                i1Var.B(mVarU);
                                return unit6;
                            } finally {
                                s2Var3.L();
                            }
                        }
                    } else {
                        c10 = 7;
                        j11 = 128;
                    }
                    if (s2Var5.s()) {
                        try {
                            Object[] objArr4 = s2Var5.f6033b;
                            long[] jArr2 = s2Var5.f6032a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i18 = 0;
                                while (true) {
                                    long j13 = jArr2[i18];
                                    if ((((~j13) << c10) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j13 & 255) < j11) {
                                                ((j1) objArr4[(i18 << 3) + i20]).t0();
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i19 != 8) {
                                            break;
                                        }
                                        if (i18 == length2) {
                                            break;
                                        }
                                        i18++;
                                    }
                                }
                            }
                            s2Var5.L();
                        } catch (Throwable th6) {
                            try {
                                w6.e1(w6Var, th6, null, false, 6, null);
                                n(w6Var, list, list2, list3, s2Var3, s2Var5, s2Var, s2Var2);
                                Unit unit7 = Unit.f107790a;
                                i1Var.B(mVarU);
                                return unit7;
                            } finally {
                                s2Var4.L();
                            }
                        }
                    }
                    Unit unit8 = Unit.f107790a;
                    i1Var.B(mVarU);
                    i1Var.d();
                    synchronized (w6Var.f31542e) {
                        if (!(w6Var.C0() == null)) {
                            j0.d("unexpected to get continuation here");
                        }
                    }
                    androidx.compose.runtime.snapshots.m.f31262e.n();
                    s2Var2.L();
                    s2Var.L();
                    w6Var.f31556s = null;
                    return unit8;
                } catch (Throwable th7) {
                    i1Var.B(mVarU);
                    throw th7;
                }
            } finally {
                i1Var.d();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0120  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0100 -> B:24:0x0108). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0117 -> B:12:0x00ab). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a4 a4Var;
            androidx.collection.s2 s2VarB;
            androidx.collection.s2 s2VarB2;
            List list;
            Set set;
            final List list2;
            androidx.collection.s2 s2Var;
            List list3;
            androidx.collection.s2 s2Var2;
            final List list4;
            final androidx.collection.s2 s2Var3;
            final List list5;
            final androidx.collection.s2 s2Var4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f31593i;
            if (i10 == 0) {
                ResultKt.n(obj);
                a4Var = (a4) this.f31594j;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                s2VarB = androidx.collection.k3.b();
                androidx.collection.s2 s2VarB3 = androidx.collection.k3.b();
                androidx.collection.s2 s2Var5 = new androidx.collection.s2(0, 1, null);
                androidx.compose.runtime.collection.g gVar = new androidx.compose.runtime.collection.g(s2Var5);
                s2VarB2 = androidx.collection.k3.b();
                list = arrayList;
                set = gVar;
                list2 = arrayList2;
                s2Var = s2Var5;
                list3 = arrayList3;
                s2Var2 = s2VarB3;
                if (!w6.this.P0()) {
                }
            } else if (i10 == 1) {
                androidx.collection.s2 s2Var6 = (androidx.collection.s2) this.f31592h;
                set = (Set) this.f31591g;
                s2Var = (androidx.collection.s2) this.f31590f;
                s2Var2 = (androidx.collection.s2) this.f31589e;
                androidx.collection.s2 s2Var7 = (androidx.collection.s2) this.f31588d;
                List list6 = (List) this.f31587c;
                list2 = (List) this.f31586b;
                List list7 = (List) this.f31585a;
                a4 a4Var2 = (a4) this.f31594j;
                ResultKt.n(obj);
                s2Var4 = s2Var6;
                a4Var = a4Var2;
                list4 = list6;
                list5 = list7;
                s2Var3 = s2Var7;
                final Set set2 = set;
                final androidx.collection.s2 s2Var8 = s2Var2;
                final androidx.collection.s2 s2Var9 = s2Var;
                if (w6.this.i1()) {
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                androidx.collection.s2 s2Var10 = (androidx.collection.s2) this.f31592h;
                set = (Set) this.f31591g;
                s2Var = (androidx.collection.s2) this.f31590f;
                s2Var2 = (androidx.collection.s2) this.f31589e;
                s2VarB = (androidx.collection.s2) this.f31588d;
                list3 = (List) this.f31587c;
                list2 = (List) this.f31586b;
                list = (List) this.f31585a;
                a4 a4Var3 = (a4) this.f31594j;
                ResultKt.n(obj);
                s2VarB2 = s2Var10;
                a4Var = a4Var3;
                w6.this.D0();
                w6.this.f31541d.f();
                if (!w6.this.P0()) {
                    w6 w6Var = w6.this;
                    this.f31594j = a4Var;
                    this.f31585a = list;
                    this.f31586b = list2;
                    this.f31587c = list3;
                    this.f31588d = s2VarB;
                    this.f31589e = s2Var2;
                    this.f31590f = s2Var;
                    this.f31591g = set;
                    this.f31592h = s2VarB2;
                    this.f31593i = 1;
                    if (w6Var.v0(this) != coroutineSingletons) {
                        List list8 = list;
                        s2Var3 = s2VarB;
                        s2Var4 = s2VarB2;
                        list4 = list3;
                        list5 = list8;
                        final Set set22 = set;
                        final androidx.collection.s2 s2Var82 = s2Var2;
                        final androidx.collection.s2 s2Var92 = s2Var;
                        if (w6.this.i1()) {
                            List list9 = list4;
                            s2VarB2 = s2Var4;
                            s2VarB = s2Var3;
                            list = list5;
                            list3 = list9;
                            s2Var = s2Var92;
                            s2Var2 = s2Var82;
                            set = set22;
                            if (!w6.this.P0()) {
                            }
                        } else {
                            final w6 w6Var2 = w6.this;
                            Function1 function1 = new Function1() { // from class: androidx.compose.runtime.y6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return w6.j.z(w6Var2, s2Var92, s2Var4, list5, list2, s2Var3, list4, s2Var82, set22, ((Long) obj2).longValue());
                                }
                            };
                            this.f31594j = a4Var;
                            this.f31585a = list5;
                            this.f31586b = list2;
                            this.f31587c = list4;
                            this.f31588d = s2Var3;
                            this.f31589e = s2Var82;
                            this.f31590f = s2Var92;
                            this.f31591g = set22;
                            this.f31592h = s2Var4;
                            this.f31593i = 2;
                            if (a4Var.z(function1, this) != coroutineSingletons) {
                                List list10 = list4;
                                s2VarB2 = s2Var4;
                                s2VarB = s2Var3;
                                list = list5;
                                list3 = list10;
                                s2Var = s2Var92;
                                s2Var2 = s2Var82;
                                set = set22;
                                w6.this.D0();
                                w6.this.f31541d.f();
                                if (!w6.this.P0()) {
                                    return Unit.f107790a;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.r0 r0Var, a4 a4Var, Continuation<? super Unit> continuation) {
            j jVar = w6.this.new j(continuation);
            jVar.f31594j = a4Var;
            return jVar.invokeSuspend(Unit.f107790a);
        }
    }

    public w6(@qd.l CoroutineContext coroutineContext) {
        k kVar = new k(new Function0() { // from class: androidx.compose.runtime.r6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return w6.G(this.f31044a);
            }
        });
        this.f31540c = kVar;
        this.f31541d = new l5(new Function0() { // from class: androidx.compose.runtime.s6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return w6.C(this.f31099a);
            }
        });
        this.f31542e = new Object();
        this.f31545h = new ArrayList();
        this.f31547j = new androidx.collection.s2<>(0, 1, null);
        this.f31548k = new androidx.compose.runtime.collection.d<>(new j1[16], 0);
        this.f31549l = new ArrayList();
        this.f31550m = new ArrayList();
        this.f31551n = androidx.compose.runtime.collection.c.e(null, 1, null);
        this.f31552o = new g5();
        this.f31553p = androidx.collection.i3.u();
        this.f31554q = androidx.compose.runtime.collection.c.e(null, 1, null);
        this.f31560w = kotlinx.coroutines.flow.z0.a(null);
        this.f31562y = kotlinx.coroutines.flow.z0.a(e.Inactive);
        this.f31563z = new androidx.compose.runtime.internal.w0<>();
        kotlinx.coroutines.n2 n2Var = new kotlinx.coroutines.n2((kotlinx.coroutines.m2) coroutineContext.e(kotlinx.coroutines.m2.Z1));
        n2Var.A(new Function1() { // from class: androidx.compose.runtime.t6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w6.E0(this.f31365a, (Throwable) obj);
            }
        });
        this.A = n2Var;
        this.B = coroutineContext.P(kVar).P(n2Var);
        this.D = new d();
    }

    private final <T> T A0(j1 j1Var, androidx.collection.s2<Object> s2Var, Function0<? extends T> function0) {
        androidx.compose.runtime.snapshots.e eVarB = androidx.compose.runtime.snapshots.m.f31262e.B(new q6(j1Var), new u6(j1Var, s2Var));
        try {
            androidx.compose.runtime.snapshots.m mVarU = eVarB.u();
            try {
                return function0.invoke();
            } finally {
                eVarB.B(mVarU);
            }
        } finally {
            s0(eVarB);
        }
    }

    private static final void B0(w6 w6Var, v4 v4Var, v4 v4Var2) {
        List<v4> listF = v4Var2.f();
        if (listF != null) {
            int size = listF.size();
            for (int i10 = 0; i10 < size; i10++) {
                v4 v4Var3 = listF.get(i10);
                w6Var.f31552o.b(v4Var3.c(), new h5(v4Var3, v4Var));
                B0(w6Var, v4Var, v4Var3);
            }
        }
    }

    public static Unit C(w6 w6Var) {
        w6Var.W0();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.n<Unit> C0() {
        e eVar;
        if (this.f31562y.getValue().compareTo(e.ShuttingDown) <= 0) {
            y0();
            this.f31547j = new androidx.collection.s2<>(0, 1, null);
            this.f31548k.clear();
            this.f31549l.clear();
            this.f31550m.clear();
            this.f31555r = null;
            kotlinx.coroutines.n<? super Unit> nVar = this.f31557t;
            if (nVar != null) {
                n.a.a(nVar, null, 1, null);
            }
            this.f31557t = null;
            this.f31560w.setValue(null);
            return null;
        }
        if (this.f31560w.getValue() != null) {
            eVar = e.Inactive;
        } else if (this.f31543f == null) {
            this.f31547j = new androidx.collection.s2<>(0, 1, null);
            this.f31548k.clear();
            eVar = (J0() || L0()) ? e.InactivePendingWork : e.Inactive;
        } else {
            eVar = (this.f31548k.J() == 0 && !this.f31547j.s() && this.f31549l.isEmpty() && this.f31550m.isEmpty() && this.f31558u <= 0 && !J0() && !L0() && !this.f31551n.y()) ? e.Idle : e.PendingWork;
        }
        this.f31562y.setValue(eVar);
        if (eVar != e.PendingWork) {
            return null;
        }
        kotlinx.coroutines.n nVar2 = this.f31557t;
        this.f31557t = null;
        return nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0() {
        int i10;
        androidx.collection.z2 z2VarF;
        synchronized (this.f31542e) {
            try {
                if (this.f31551n.y()) {
                    androidx.collection.z2 z2VarT = androidx.compose.runtime.collection.c.t(this.f31551n);
                    this.f31551n.K();
                    this.f31552o.c();
                    this.f31554q.K();
                    androidx.collection.n2 n2Var = new androidx.collection.n2(z2VarT.f6298b, null);
                    Object[] objArr = z2VarT.f6297a;
                    int i11 = z2VarT.f6298b;
                    for (int i12 = 0; i12 < i11; i12++) {
                        v4 v4Var = (v4) objArr[i12];
                        n2Var.a0(new Pair(v4Var, this.f31553p.p(v4Var)));
                    }
                    this.f31553p.K();
                    z2VarF = n2Var;
                } else {
                    z2VarF = androidx.collection.a3.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object[] objArr2 = z2VarF.f6297a;
        int i13 = z2VarF.f6298b;
        for (i10 = 0; i10 < i13; i10++) {
            Pair pair = (Pair) objArr2[i10];
            v4 v4Var2 = (v4) pair.a();
            u4 u4Var = (u4) pair.b();
            if (u4Var != null) {
                v4Var2.b().r0(u4Var);
            }
        }
    }

    public static Unit E(j1 j1Var, Object obj) {
        j1Var.a(obj);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(final w6 w6Var, final Throwable th) {
        kotlinx.coroutines.n<? super Unit> nVar;
        kotlinx.coroutines.n<? super Unit> nVar2;
        CancellationException cancellationExceptionA = kotlinx.coroutines.v1.a("Recomposer effect job completed", th);
        synchronized (w6Var.f31542e) {
            try {
                kotlinx.coroutines.m2 m2Var = w6Var.f31543f;
                nVar = null;
                if (m2Var != null) {
                    w6Var.f31562y.setValue(e.ShuttingDown);
                    if (w6Var.f31559v) {
                        nVar2 = w6Var.f31557t;
                        if (nVar2 != null) {
                        }
                        w6Var.f31557t = null;
                        m2Var.A(new Function1() { // from class: androidx.compose.runtime.p6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return w6.F0(this.f31004a, th, (Throwable) obj);
                            }
                        });
                        nVar = nVar2;
                    } else {
                        m2Var.d(cancellationExceptionA);
                    }
                    nVar2 = null;
                    w6Var.f31557t = null;
                    m2Var.A(new Function1() { // from class: androidx.compose.runtime.p6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return w6.F0(this.f31004a, th, (Throwable) obj);
                        }
                    });
                    nVar = nVar2;
                } else {
                    w6Var.f31544g = cancellationExceptionA;
                    w6Var.f31562y.setValue(e.ShutDown);
                    Unit unit = Unit.f107790a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (nVar != null) {
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(Unit.f107790a);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(w6 w6Var, Throwable th, Throwable th2) {
        Unit unit;
        synchronized (w6Var.f31542e) {
            if (th == null) {
                th = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        ExceptionsKt.a(th, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            w6Var.f31544g = th;
            w6Var.f31562y.setValue(e.ShutDown);
            unit = Unit.f107790a;
        }
        return unit;
    }

    public static Unit G(w6 w6Var) {
        w6Var.W0();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I0() {
        boolean zJ0;
        synchronized (this.f31542e) {
            zJ0 = J0();
        }
        return zJ0;
    }

    private final boolean J0() {
        return !this.f31561x && this.f31540c.n();
    }

    private final boolean K0() {
        return this.f31548k.J() != 0 || J0() || L0() || this.f31551n.y();
    }

    private final boolean L0() {
        return !this.f31561x && this.f31541d.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0() {
        boolean z10;
        synchronized (this.f31542e) {
            if (this.f31547j.s() || this.f31548k.J() != 0 || J0()) {
                z10 = true;
            } else if (!L0()) {
                z10 = false;
            }
        }
        return z10;
    }

    private static /* synthetic */ void O0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P0() {
        boolean z10;
        synchronized (this.f31542e) {
            z10 = this.f31559v;
        }
        if (!z10) {
            return true;
        }
        Iterator<kotlinx.coroutines.m2> it = this.A.b0().iterator();
        while (it.hasNext()) {
            if (it.next().isActive()) {
                return true;
            }
        }
        return false;
    }

    @Deprecated(message = "Replaced by currentState as a StateFlow", replaceWith = @ReplaceWith(expression = "currentState", imports = {}))
    public static /* synthetic */ void R0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<j1> T0() {
        List<j1> listU0;
        synchronized (this.f31542e) {
            listU0 = U0();
        }
        return listU0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<j1> U0() {
        List list = this.f31546i;
        if (list != null) {
            return list;
        }
        List<j1> list2 = this.f31545h;
        List<j1> arrayList = list2.isEmpty() ? EmptyList.f107855a : new ArrayList(list2);
        this.f31546i = arrayList;
        return arrayList;
    }

    private static final Unit V0(w6 w6Var) {
        w6Var.W0();
        return Unit.f107790a;
    }

    private final void W0() {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            nVarC0 = C0();
            if (this.f31562y.getValue().compareTo(e.ShuttingDown) <= 0) {
                throw kotlinx.coroutines.v1.a("Recomposer shutdown; frame clock awaiter will never resume", this.f31544g);
            }
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    private final void Y0(j1 j1Var) {
        synchronized (this.f31542e) {
            List<v4> list = this.f31550m;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (Intrinsics.g(list.get(i10).b(), j1Var)) {
                    Unit unit = Unit.f107790a;
                    ArrayList arrayList = new ArrayList();
                    Z0(arrayList, this, j1Var);
                    while (!arrayList.isEmpty()) {
                        a1(arrayList, null);
                        Z0(arrayList, this, j1Var);
                    }
                    return;
                }
            }
        }
    }

    private static final void Z0(List<v4> list, w6 w6Var, j1 j1Var) {
        list.clear();
        synchronized (w6Var.f31542e) {
            try {
                Iterator<v4> it = w6Var.f31550m.iterator();
                while (it.hasNext()) {
                    v4 next = it.next();
                    if (Intrinsics.g(next.b(), j1Var)) {
                        list.add(next);
                        it.remove();
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x014a, code lost:
    
        if (r4 >= r3) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0156, code lost:
    
        if (((kotlin.Pair) r10.get(r4)).f() == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0158, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015b, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0169, code lost:
    
        if (r8 >= r4) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x016b, code lost:
    
        r11 = (kotlin.Pair) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0175, code lost:
    
        if (r11.f() != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0177, code lost:
    
        r11 = (androidx.compose.runtime.v4) r11.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0180, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0181, code lost:
    
        if (r11 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0183, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0186, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0189, code lost:
    
        r4 = r16.f31542e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018c, code lost:
    
        kotlin.collections.CollectionsKt.s0(r16.f31550m, r3);
        r3 = kotlin.Unit.f107790a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0195, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0196, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a4, code lost:
    
        if (r8 >= r4) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a6, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b1, code lost:
    
        if (((kotlin.Pair) r11).f() == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b3, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b6, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b9, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<j1> a1(List<v4> list, androidx.collection.s2<Object> s2Var) {
        ArrayList arrayList;
        h5 h5VarE;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            v4 v4Var = list.get(i10);
            j1 j1VarB = v4Var.b();
            Object arrayList2 = map.get(j1VarB);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(j1VarB, arrayList2);
            }
            ((ArrayList) arrayList2).add(v4Var);
        }
        for (Map.Entry entry : map.entrySet()) {
            j1 j1Var = (j1) entry.getKey();
            List list2 = (List) entry.getValue();
            if (j1Var.F0()) {
                j0.d("Check failed");
            }
            androidx.compose.runtime.snapshots.e eVarB = androidx.compose.runtime.snapshots.m.f31262e.B(new q6(j1Var), new u6(j1Var, s2Var));
            try {
                androidx.compose.runtime.snapshots.m mVarU = eVarB.u();
                try {
                    synchronized (this.f31542e) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                v4 v4Var2 = (v4) list2.get(i11);
                                Object objP = androidx.compose.runtime.collection.c.p(this.f31551n, v4Var2.c());
                                v4 v4Var3 = (v4) objP;
                                if (v4Var3 != null) {
                                    this.f31552o.f(v4Var3);
                                }
                                arrayList.add(new Pair(v4Var2, objP));
                            }
                            int size3 = arrayList.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    break;
                                }
                                Pair pair = (Pair) arrayList.get(i12);
                                if (pair.f() == null && this.f31552o.d(((v4) pair.e()).c())) {
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size4 = arrayList.size();
                                    for (int i13 = 0; i13 < size4; i13++) {
                                        Pair pair2 = (Pair) arrayList.get(i13);
                                        if (pair2.f() == null && (h5VarE = this.f31552o.e(((v4) pair2.e()).c())) != null) {
                                            v4 v4VarB = h5VarE.b();
                                            androidx.compose.runtime.collection.c.a(this.f31554q, h5VarE.a(), v4VarB);
                                            pair2 = new Pair(pair2.e(), v4VarB);
                                        }
                                        arrayList3.add(pair2);
                                    }
                                    arrayList = arrayList3;
                                } else {
                                    i12++;
                                }
                            }
                        } finally {
                        }
                    }
                    int size5 = arrayList.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size5) {
                            break;
                        }
                        if (((Pair) arrayList.get(i14)).f() != null) {
                            break;
                        }
                        i14++;
                    }
                    j1Var.w0(arrayList);
                    Unit unit = Unit.f107790a;
                    eVarB.B(mVarU);
                } catch (Throwable th) {
                    eVarB.B(mVarU);
                    throw th;
                }
            } finally {
                s0(eVarB);
            }
        }
        return CollectionsKt.a6(map.keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j1 b1(final j1 j1Var, final androidx.collection.s2<Object> s2Var) {
        if (j1Var.F0() || j1Var.isDisposed()) {
            return null;
        }
        androidx.collection.s2<j1> s2Var2 = this.f31556s;
        if (s2Var2 != null && s2Var2.e(j1Var)) {
            return null;
        }
        androidx.compose.runtime.snapshots.e eVarB = androidx.compose.runtime.snapshots.m.f31262e.B(new q6(j1Var), new u6(j1Var, s2Var));
        try {
            androidx.compose.runtime.snapshots.m mVarU = eVarB.u();
            if (s2Var != null) {
                try {
                    if (s2Var.s()) {
                        j1Var.C0(new Function0() { // from class: androidx.compose.runtime.v6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return w6.c1(s2Var, j1Var);
                            }
                        });
                    }
                } catch (Throwable th) {
                    eVarB.B(mVarU);
                    throw th;
                }
            }
            boolean zA0 = j1Var.A0();
            eVarB.B(mVarU);
            if (zA0) {
                return j1Var;
            }
            return null;
        } finally {
            s0(eVarB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit c1(androidx.collection.s2 s2Var, j1 j1Var) {
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            j1Var.G0(objArr[(i10 << 3) + i12]);
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return Unit.f107790a;
    }

    private final void d1(Throwable th, j1 j1Var, boolean z10) throws Throwable {
        if (!H.get().booleanValue() || (th instanceof ComposeRuntimeError)) {
            synchronized (this.f31542e) {
                c value = this.f31560w.getValue();
                if (value != null) {
                    throw value.getCause();
                }
                this.f31560w.setValue(new c(th, false));
                Unit unit = Unit.f107790a;
            }
            throw th;
        }
        synchronized (this.f31542e) {
            try {
                this.f31549l.clear();
                this.f31548k.clear();
                this.f31547j = new androidx.collection.s2<>(0, 1, null);
                this.f31550m.clear();
                this.f31551n.K();
                this.f31553p.K();
                this.f31560w.setValue(new c(th, z10));
                if (j1Var != null) {
                    j1(j1Var);
                }
                if (C0() != null) {
                    j0.d("expected to go to inactive state due to composition error");
                }
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static /* synthetic */ void e1(w6 w6Var, Throwable th, j1 j1Var, boolean z10, int i10, Object obj) throws Throwable {
        if ((i10 & 2) != 0) {
            j1Var = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        w6Var.d1(th, j1Var, z10);
    }

    private final Function1<Object, Unit> f1(j1 j1Var) {
        return new q6(j1Var);
    }

    private static final Unit g1(j1 j1Var, Object obj) {
        j1Var.a(obj);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h1(Function3<? super kotlinx.coroutines.r0, ? super a4, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        Object objH = kotlinx.coroutines.i.h(this.f31540c, new i(function3, b4.a(continuation.getContext()), null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i1() {
        boolean zK0;
        EmptyList emptyList = EmptyList.f107855a;
        synchronized (this.f31542e) {
            if (this.f31547j.r()) {
                return K0();
            }
            List<j1> listU0 = U0();
            androidx.compose.runtime.collection.g gVar = new androidx.compose.runtime.collection.g(this.f31547j);
            this.f31547j = new androidx.collection.s2<>(0, 1, null);
            try {
                int size = listU0.size();
                for (int i10 = 0; i10 < size; i10++) {
                    listU0.get(i10).D0(gVar);
                    if (this.f31562y.getValue().compareTo(e.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f31542e) {
                    if (C0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zK0 = K0();
                }
                return zK0;
            } catch (Throwable th) {
                synchronized (this.f31542e) {
                    this.f31547j.G(gVar);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1(j1 j1Var) {
        List arrayList = this.f31555r;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f31555r = arrayList;
        }
        if (!arrayList.contains(j1Var)) {
            arrayList.add(j1Var);
        }
        m1(j1Var);
    }

    private final void k1(j1 j1Var) {
        androidx.collection.n2<androidx.compose.runtime.tooling.v> n2Var = this.C;
        if (n2Var != null) {
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                androidx.compose.runtime.tooling.v vVar = (androidx.compose.runtime.tooling.v) objArr[i11];
                if (j1Var instanceof androidx.compose.runtime.tooling.b0) {
                    vVar.b((androidx.compose.runtime.tooling.b0) j1Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l1(kotlinx.coroutines.m2 m2Var) {
        synchronized (this.f31542e) {
            try {
                Throwable th = this.f31544g;
                if (th != null) {
                    throw th;
                }
                if (this.f31562y.getValue().compareTo(e.ShuttingDown) <= 0) {
                    throw new IllegalStateException("Recomposer shut down");
                }
                if (this.f31543f != null) {
                    throw new IllegalStateException("Recomposer already running");
                }
                this.f31543f = m2Var;
                if (C0() != null) {
                    j0.d("called outside of runRecomposeAndApplyChanges");
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void m1(j1 j1Var) {
        if (this.f31545h.remove(j1Var)) {
            this.f31546i = null;
            r1(j1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c n1() {
        c value;
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            value = this.f31560w.getValue();
            nVarC0 = null;
            if (value != null) {
                this.f31560w.setValue(null);
                nVarC0 = C0();
            }
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
        return value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1() {
        List<j1> list;
        int i10;
        synchronized (this.f31542e) {
            list = this.f31555r;
            this.f31555r = null;
        }
        if (list == null) {
            return;
        }
        while (true) {
            i10 = 0;
            try {
                if (list.isEmpty()) {
                    break;
                }
                j1 j1Var = (j1) CollectionsKt.Q0(list);
                if (j1Var instanceof p0) {
                    ((p0) j1Var).q0();
                    ((p0) j1Var).c(((p0) j1Var).H());
                    if (this.f31560w.getValue() != null) {
                        break;
                    }
                }
            } catch (Throwable th) {
                if (!list.isEmpty()) {
                    synchronized (this.f31542e) {
                        try {
                            int size = list.size();
                            while (i10 < size) {
                                j1(list.get(i10));
                                i10++;
                            }
                            Unit unit = Unit.f107790a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                throw th;
            }
        }
        if (list.isEmpty()) {
            return;
        }
        synchronized (this.f31542e) {
            try {
                int size2 = list.size();
                while (i10 < size2) {
                    j1(list.get(i10));
                    i10++;
                }
                Unit unit2 = Unit.f107790a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    private final void r0(j1 j1Var) {
        this.f31545h.add(j1Var);
        this.f31546i = null;
    }

    private final void r1(j1 j1Var) {
        androidx.collection.n2<androidx.compose.runtime.tooling.v> n2Var = this.C;
        if (n2Var != null) {
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                androidx.compose.runtime.tooling.v vVar = (androidx.compose.runtime.tooling.v) objArr[i11];
                if (j1Var instanceof androidx.compose.runtime.tooling.b0) {
                    vVar.a((androidx.compose.runtime.tooling.b0) j1Var);
                }
            }
        }
    }

    private final void s0(androidx.compose.runtime.snapshots.e eVar) {
        try {
            if (eVar.P() instanceof n.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            eVar.d();
        }
    }

    private final void s1(Function0<Unit> function0) {
        androidx.compose.runtime.snapshots.m.f31262e.getClass();
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        androidx.compose.runtime.snapshots.m i1Var = mVarL instanceof androidx.compose.runtime.snapshots.e ? new androidx.compose.runtime.snapshots.i1((androidx.compose.runtime.snapshots.e) mVarL, null, null, true, false) : new androidx.compose.runtime.snapshots.j1(mVarL, null, true, false);
        try {
            androidx.compose.runtime.snapshots.m mVarU = i1Var.u();
            try {
                function0.invoke();
                i1Var.B(mVarU);
                i1Var.d();
            } catch (Throwable th) {
                i1Var.B(mVarU);
                throw th;
            }
        } catch (Throwable th2) {
            i1Var.d();
            throw th2;
        }
    }

    private final Function1<Object, Unit> t1(j1 j1Var, androidx.collection.s2<Object> s2Var) {
        return new u6(j1Var, s2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u1(j1 j1Var, androidx.collection.s2 s2Var, Object obj) {
        j1Var.G0(obj);
        if (s2Var != null) {
            s2Var.C(obj);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v0(Continuation<? super Unit> continuation) {
        kotlinx.coroutines.p pVar;
        if (N0()) {
            return Unit.f107790a;
        }
        kotlinx.coroutines.p pVar2 = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar2.j0();
        synchronized (this.f31542e) {
            if (N0()) {
                pVar = pVar2;
            } else {
                this.f31557t = pVar2;
                pVar = null;
            }
        }
        if (pVar != null) {
            Result.Companion companion = Result.f107742b;
            pVar.resumeWith(Unit.f107790a);
        }
        Object objX = pVar2.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    private static final Unit w0(w6 w6Var) {
        w6Var.W0();
        return Unit.f107790a;
    }

    private final void y0() {
        List<j1> listU0 = U0();
        int size = listU0.size();
        for (int i10 = 0; i10 < size; i10++) {
            r1(listU0.get(i10));
        }
        this.f31545h.clear();
        this.f31546i = EmptyList.f107855a;
    }

    @Override // androidx.compose.runtime.m0
    public void B(@qd.l j1 j1Var) {
        synchronized (this.f31542e) {
            m1(j1Var);
            this.f31548k.remove(j1Var);
            this.f31549l.remove(j1Var);
            Unit unit = Unit.f107790a;
        }
    }

    public final long G0() {
        return this.f31539b;
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<e> H0() {
        return this.f31562y;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M0() {
        boolean z10;
        synchronized (this.f31542e) {
            if (this.f31547j.s() || this.f31548k.J() != 0 || this.f31558u > 0 || !this.f31549l.isEmpty() || J0() || L0()) {
                z10 = true;
            } else if (!this.f31551n.y()) {
                z10 = false;
            }
        }
        return z10;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<e> Q0() {
        return this.f31562y;
    }

    @qd.m
    public final Object S0(@qd.l Continuation<? super Unit> continuation) {
        Object objV0 = kotlinx.coroutines.flow.k.v0(this.f31562y, new h(2, null), continuation);
        return objV0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objV0 : Unit.f107790a;
    }

    public final void X0() {
        synchronized (this.f31542e) {
            this.f31561x = true;
            Unit unit = Unit.f107790a;
        }
    }

    @Override // androidx.compose.runtime.m0
    @r(scheme = "[0[0]]")
    public void a(@qd.l j1 j1Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) throws Throwable {
        Throwable th;
        boolean z10;
        w6 w6Var;
        Throwable th2;
        boolean zF0 = j1Var.F0();
        synchronized (this.f31542e) {
            try {
                e value = this.f31562y.getValue();
                e eVar = e.ShuttingDown;
                if (value.compareTo(eVar) > 0) {
                    try {
                        boolean zContains = U0().contains(j1Var);
                        z10 = !zContains;
                        if (!zContains) {
                            k1(j1Var);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else {
                    z10 = true;
                }
                try {
                    m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
                    androidx.compose.runtime.snapshots.e eVarB = aVar.B(new q6(j1Var), new u6(j1Var, null));
                    try {
                        androidx.compose.runtime.snapshots.m mVarU = eVarB.u();
                        try {
                            j1Var.u0(function2);
                            Unit unit = Unit.f107790a;
                            eVarB.B(mVarU);
                            s0(eVarB);
                            synchronized (this.f31542e) {
                                try {
                                    if (this.f31562y.getValue().compareTo(eVar) > 0) {
                                        try {
                                            if (!U0().contains(j1Var)) {
                                                r0(j1Var);
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            throw th2;
                                        }
                                    } else {
                                        r1(j1Var);
                                    }
                                    if (!zF0) {
                                        aVar.n();
                                    }
                                    try {
                                        Y0(j1Var);
                                        try {
                                            j1Var.E0();
                                            j1Var.v0();
                                            if (zF0) {
                                                return;
                                            }
                                            aVar.n();
                                        } catch (Throwable th5) {
                                            e1(this, th5, null, false, 6, null);
                                        }
                                    } catch (Throwable th6) {
                                        d1(th6, j1Var, true);
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            }
                        } catch (Throwable th8) {
                            w6Var = this;
                            try {
                                eVarB.B(mVarU);
                                throw th8;
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th10 = th;
                                try {
                                    s0(eVarB);
                                    throw th10;
                                } catch (Throwable th11) {
                                    th = th11;
                                    Throwable th12 = th;
                                    if (z10) {
                                        synchronized (w6Var.f31542e) {
                                            r1(j1Var);
                                            Unit unit2 = Unit.f107790a;
                                        }
                                    }
                                    d1(th12, j1Var, true);
                                }
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        w6Var = this;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    w6Var = this;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        }
    }

    @Override // androidx.compose.runtime.m0
    @r(scheme = "[0[0]]")
    @qd.l
    public androidx.collection.j3<m6> b(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        try {
            p7 p7VarX0 = j1Var.x0(p7Var);
            try {
                a(j1Var, function2);
                androidx.collection.j3<m6> j3VarA = (androidx.collection.s2) this.f31563z.a();
                if (j3VarA == null) {
                    j3VarA = androidx.collection.k3.a();
                }
                return j3VarA;
            } finally {
                j1Var.x0(p7VarX0);
            }
        } finally {
            this.f31563z.b(null);
        }
    }

    @Override // androidx.compose.runtime.m0
    public void c(@qd.l v4 v4Var) {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            try {
                androidx.compose.runtime.collection.c.a(this.f31551n, v4Var.c(), v4Var);
                if (v4Var.f() != null) {
                    B0(this, v4Var, v4Var);
                }
                nVarC0 = C0();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    @Override // androidx.compose.runtime.m0
    public boolean e() {
        return H.get().booleanValue();
    }

    @Override // androidx.compose.runtime.m0
    public boolean f() {
        return false;
    }

    @Override // androidx.compose.runtime.m0
    public boolean g() {
        int i10 = j0.i();
        androidx.compose.runtime.tooling.f.f31390b.getClass();
        return i10 == androidx.compose.runtime.tooling.f.f31393e;
    }

    @Override // androidx.compose.runtime.m0
    public long h() {
        return 1000;
    }

    @Override // androidx.compose.runtime.m0
    @qd.m
    public l0 i() {
        return null;
    }

    @Override // androidx.compose.runtime.m0
    @qd.l
    public CoroutineContext k() {
        return this.B;
    }

    @Override // androidx.compose.runtime.m0
    public boolean m() {
        int i10 = j0.i();
        androidx.compose.runtime.tooling.f.f31390b.getClass();
        return !(i10 == androidx.compose.runtime.tooling.f.f31391c);
    }

    @Override // androidx.compose.runtime.m0
    public void n(@qd.l v4 v4Var) {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            this.f31550m.add(v4Var);
            nVarC0 = C0();
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    @Override // androidx.compose.runtime.m0
    public void o(@qd.l j1 j1Var) {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            if (this.f31548k.contains(j1Var)) {
                nVarC0 = null;
            } else {
                this.f31548k.add(j1Var);
                nVarC0 = C0();
            }
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    public final void o1() {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            if (this.f31561x) {
                this.f31561x = false;
                nVarC0 = C0();
            } else {
                nVarC0 = null;
            }
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    @Override // androidx.compose.runtime.m0
    public void p(@qd.l m6 m6Var) {
        kotlinx.coroutines.n<Unit> nVarC0;
        synchronized (this.f31542e) {
            this.f31547j.C(m6Var);
            nVarC0 = C0();
        }
        if (nVarC0 != null) {
            Result.Companion companion = Result.f107742b;
            nVarC0.resumeWith(Unit.f107790a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // androidx.compose.runtime.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(@qd.l v4 v4Var, @qd.l u4 u4Var, @qd.l androidx.compose.runtime.h<?> hVar) {
        synchronized (this.f31542e) {
            try {
                this.f31553p.q0(v4Var, u4Var);
                androidx.collection.z2<v4> z2VarK = androidx.compose.runtime.collection.c.k(this.f31554q, v4Var);
                if (z2VarK.I()) {
                    androidx.collection.h3<v4, u4> h3VarF = u4Var.b().F(hVar, z2VarK);
                    Object[] objArr = h3VarF.f6001b;
                    Object[] objArr2 = h3VarF.f6002c;
                    long[] jArr = h3VarF.f6000a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((255 & j10) < 128) {
                                        int i13 = (i10 << 3) + i12;
                                        Object obj = objArr[i13];
                                        this.f31553p.q0((v4) obj, (u4) objArr2[i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i11 != 8) {
                                    break;
                                } else if (i10 == length) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @qd.l
    public final androidx.compose.runtime.tooling.t q0(@qd.l androidx.compose.runtime.tooling.v vVar) {
        synchronized (this.f31542e) {
            try {
                androidx.collection.n2<androidx.compose.runtime.tooling.v> n2Var = this.C;
                if (n2Var == null) {
                    n2Var = new androidx.collection.n2<>(0, 1, null);
                    this.C = n2Var;
                }
                n2Var.a0(vVar);
                List<j1> list = this.f31545h;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    j1 j1Var = list.get(i10);
                    if (j1Var instanceof androidx.compose.runtime.tooling.b0) {
                        vVar.b((androidx.compose.runtime.tooling.b0) j1Var);
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new f(vVar);
    }

    @qd.m
    public final Object q1(@qd.l Continuation<? super Unit> continuation) {
        Object objH1 = h1(new j(null), continuation);
        return objH1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objH1 : Unit.f107790a;
    }

    @Override // androidx.compose.runtime.m0
    @qd.m
    public u4 r(@qd.l v4 v4Var) {
        u4 u4Var;
        synchronized (this.f31542e) {
            u4Var = (u4) this.f31553p.l0(v4Var);
        }
        return u4Var;
    }

    @Override // androidx.compose.runtime.m0
    @qd.l
    public androidx.collection.j3<m6> s(@qd.l j1 j1Var, @qd.l p7 p7Var, @qd.l androidx.collection.j3<m6> j3Var) {
        try {
            i1();
            j1Var.D0(new androidx.compose.runtime.collection.g(j3Var));
            p7 p7VarX0 = j1Var.x0(p7Var);
            try {
                j1 j1VarB1 = b1(j1Var, null);
                if (j1VarB1 != null) {
                    Y0(j1Var);
                    j1VarB1.E0();
                    j1VarB1.v0();
                }
                androidx.collection.j3<m6> j3VarA = (androidx.collection.s2) this.f31563z.a();
                if (j3VarA == null) {
                    j3VarA = androidx.collection.k3.a();
                }
                return j3VarA;
            } finally {
                j1Var.x0(p7VarX0);
            }
        } finally {
            this.f31563z.b(null);
        }
    }

    @Override // androidx.compose.runtime.m0
    public void t(@qd.l Set<androidx.compose.runtime.tooling.j> set) {
    }

    @qd.l
    public final b7 t0() {
        return this.D;
    }

    @qd.m
    public final Object u0(@qd.l Continuation<? super Unit> continuation) {
        Object objX = kotlinx.coroutines.flow.k.x(new y.j(this.f31562y, new g(2, null)), continuation);
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    @Override // androidx.compose.runtime.m0
    public void v(@qd.l j1 j1Var) {
    }

    @Override // androidx.compose.runtime.m0
    public void w(@qd.l m6 m6Var) {
        androidx.collection.s2<m6> s2VarA = this.f31563z.a();
        if (s2VarA == null) {
            s2VarA = androidx.collection.k3.b();
            this.f31563z.b(s2VarA);
        }
        s2VarA.C(m6Var);
    }

    @Override // androidx.compose.runtime.m0
    public void x(@qd.l j1 j1Var) {
        synchronized (this.f31542e) {
            try {
                androidx.collection.s2<j1> s2VarB = this.f31556s;
                if (s2VarB == null) {
                    s2VarB = androidx.collection.k3.b();
                    this.f31556s = s2VarB;
                }
                s2VarB.C(j1Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x0() {
        synchronized (this.f31542e) {
            try {
                if (this.f31562y.getValue().compareTo(e.Idle) >= 0) {
                    this.f31562y.setValue(e.ShuttingDown);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        m2.a.b(this.A, null, 1, null);
    }

    @Override // androidx.compose.runtime.m0
    @qd.l
    public m y(@qd.l Function0<Unit> function0) {
        return this.f31541d.j(function0);
    }

    public final void z0() {
        if (this.A.b()) {
            synchronized (this.f31542e) {
                this.f31559v = true;
                Unit unit = Unit.f107790a;
            }
        }
    }
}