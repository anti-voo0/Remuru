package kotlinx.coroutines.debug.internal;

import androidx.compose.foundation.layout.bc;
import androidx.compose.material3.ob;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$sortedWith$1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.d;
import kotlinx.coroutines.internal.t0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s2;

/* JADX INFO: compiled from: DebugProbesImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0098\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J;\u0010\u0014\u001a\u00020\u0006*\u00020\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\f2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J@\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a\"\b\b\u0000\u0010\t*\u00020\u00012\u001e\b\u0004\u0010\u0019\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00000\u0016H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0012*\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\b'\u0010(J5\u0010-\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\u0006\u0010)\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\b-\u0010.J?\u00104\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/032\u0006\u00100\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020%012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\b4\u00105J3\u00107\u001a\u00020/2\u0006\u00106\u001a\u00020/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020%012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\b7\u00108J#\u0010;\u001a\u00020\u00062\n\u0010:\u001a\u0006\u0012\u0002\b\u0003092\u0006\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00062\u0006\u0010:\u001a\u00020=2\u0006\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010?J\u0016\u0010@\u001a\u0004\u0018\u00010=*\u00020=H\u0082\u0010¢\u0006\u0004\b@\u0010AJ/\u0010C\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030\u00172\n\u0010:\u001a\u0006\u0012\u0002\b\u0003092\u0006\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\bC\u0010DJ\u001d\u0010E\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017*\u0006\u0012\u0002\b\u000309H\u0002¢\u0006\u0004\bE\u0010FJ\u001a\u0010G\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017*\u00020=H\u0082\u0010¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I*\b\u0012\u0004\u0012\u00020%0\u001aH\u0002¢\u0006\u0004\bJ\u0010KJ3\u0010M\u001a\b\u0012\u0004\u0012\u00028\u000009\"\u0004\b\u0000\u0010\n2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u0000092\b\u0010:\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010O\u001a\u00020\u00062\n\u0010B\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002¢\u0006\u0004\bO\u0010PJ'\u0010S\u001a\b\u0012\u0004\u0012\u00020%0\u001a\"\b\b\u0000\u0010\n*\u00020Q2\u0006\u0010R\u001a\u00028\u0000H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0006H\u0000¢\u0006\u0004\bU\u0010\u0003J\u000f\u0010V\u001a\u00020\u0006H\u0000¢\u0006\u0004\bV\u0010\u0003J\u0017\u0010X\u001a\u00020\u00122\u0006\u0010W\u001a\u00020\u000bH\u0000¢\u0006\u0004\bX\u0010YJ\u0013\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000101¢\u0006\u0004\bZ\u0010[J\u0015\u0010^\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\u0013\u0010`\u001a\b\u0012\u0004\u0012\u00020\\0\u001a¢\u0006\u0004\b`\u0010aJ\u0013\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u001a¢\u0006\u0004\bc\u0010aJ\u0017\u0010d\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\bd\u0010$J)\u0010e\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\u0006\u0010]\u001a\u00020\\2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020%0\u001a¢\u0006\u0004\be\u0010fJ\u001b\u0010g\u001a\u00020\u00062\n\u0010:\u001a\u0006\u0012\u0002\b\u000309H\u0000¢\u0006\u0004\bg\u0010hJ\u001b\u0010i\u001a\u00020\u00062\n\u0010:\u001a\u0006\u0012\u0002\b\u000309H\u0000¢\u0006\u0004\bi\u0010hJ)\u0010j\u001a\b\u0012\u0004\u0012\u00028\u000009\"\u0004\b\u0000\u0010\n2\f\u0010L\u001a\b\u0012\u0004\u0012\u00028\u000009H\u0000¢\u0006\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010u\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010x\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0012\u0004\u0012\u00020\u00050v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010wR\"\u0010}\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010C\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R#\u0010\u0080\u0001\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010C\u001a\u0004\b~\u0010z\"\u0004\b\u007f\u0010|R%\u0010\u0083\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b`\u0010C\u001a\u0005\b\u0081\u0001\u0010z\"\u0005\b\u0082\u0001\u0010|R$\u0010\u0085\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u0084\u0001R!\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\r0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010wR\"\u0010\u008a\u0001\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0087\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\"\u0010\u008e\u0001\u001a\u00020\u0012*\u00020\u000b8BX\u0082\u0004¢\u0006\u000f\u0012\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u008b\u0001\u0010YR\u001b\u0010\u0091\u0001\u001a\u00020\u0005*\u00020%8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0013\u0010\u0093\u0001\u001a\u00020\u00058G¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010zR\r\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004R\r\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¨\u0006\u0099\u0001"}, d2 = {"Lkotlinx/coroutines/debug/internal/k;", "", "<init>", "()V", "Lkotlin/Function1;", "", "", "w", "()Lkotlin/jvm/functions/Function1;", "R", "T", "Lkotlinx/coroutines/m2;", "", "Lkotlinx/coroutines/debug/internal/g;", "map", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "", "indent", "e", "(Lkotlinx/coroutines/m2;Ljava/util/Map;Ljava/lang/StringBuilder;Ljava/lang/String;)V", "Lkotlin/Function2;", "Lkotlinx/coroutines/debug/internal/k$a;", "Lkotlin/coroutines/CoroutineContext;", "create", "", "j", "(Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "V", "(Ljava/lang/Object;)Ljava/lang/String;", "C", "(Lkotlinx/coroutines/debug/internal/k$a;)Z", "Ljava/io/PrintStream;", "out", "k", "(Ljava/io/PrintStream;)V", "Ljava/lang/StackTraceElement;", "frames", "H", "(Ljava/io/PrintStream;Ljava/util/List;)V", "state", "Ljava/lang/Thread;", "thread", "coroutineTrace", "p", "(Ljava/lang/String;Ljava/lang/Thread;Ljava/util/List;)Ljava/util/List;", "", "indexOfResumeWith", "", "actualTrace", "Lkotlin/Pair;", "q", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)Lkotlin/Pair;", "frameIndex", "r", "(I[Ljava/lang/StackTraceElement;Ljava/util/List;)I", "Lkotlin/coroutines/Continuation;", "frame", "Y", "(Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "X", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Ljava/lang/String;)V", "M", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "owner", "Z", "(Lkotlinx/coroutines/debug/internal/k$a;Lkotlin/coroutines/Continuation;Ljava/lang/String;)V", "F", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/debug/internal/k$a;", "G", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Lkotlinx/coroutines/debug/internal/k$a;", "Lkotlinx/coroutines/debug/internal/q;", "U", "(Ljava/util/List;)Lkotlinx/coroutines/debug/internal/q;", "completion", "f", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/q;)Lkotlin/coroutines/Continuation;", "I", "(Lkotlinx/coroutines/debug/internal/k$a;)V", "", "throwable", "N", "(Ljava/lang/Throwable;)Ljava/util/List;", "B", "W", "job", "A", "(Lkotlinx/coroutines/m2;)Ljava/lang/String;", "i", "()[Ljava/lang/Object;", "Lkotlinx/coroutines/debug/internal/f;", "info", "o", "(Lkotlinx/coroutines/debug/internal/f;)Ljava/lang/String;", "h", "()Ljava/util/List;", "Lkotlinx/coroutines/debug/internal/n;", "m", "g", "n", "(Lkotlinx/coroutines/debug/internal/f;Ljava/util/List;)Ljava/util/List;", "K", "(Lkotlin/coroutines/Continuation;)V", "L", "J", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "b", "Ljava/lang/StackTraceElement;", "ARTIFICIAL_FRAME", "Ljava/text/SimpleDateFormat;", "c", "Ljava/text/SimpleDateFormat;", "dateFormat", "d", "Ljava/lang/Thread;", "weakRefCleanerThread", "Lkotlinx/coroutines/debug/internal/d;", "Lkotlinx/coroutines/debug/internal/d;", "capturedCoroutinesMap", "z", "()Z", "Q", "(Z)V", "sanitizeStackTraces", "x", "O", "enableCreationStackTraces", "y", "P", "ignoreCoroutinesWithEmptyContext", "Lkotlin/jvm/functions/Function1;", "dynamicAttach", "callerInfoCache", "", "s", "()Ljava/util/Set;", "capturedCoroutines", "u", "v", "(Lkotlinx/coroutines/m2;)V", "debugString", "E", "(Ljava/lang/StackTraceElement;)Z", "isInternalMethod", "D", "isInstalled", "Lkotlinx/atomicfu/AtomicInt;", "installations", "Lkotlinx/atomicfu/AtomicLong;", "sequenceNumber", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,616:1\n146#1:634\n147#1,4:636\n152#1,5:641\n146#1:646\n147#1,4:648\n152#1,5:653\n1#2:617\n1#2:635\n1#2:647\n774#3:618\n865#3,2:619\n1216#3,2:621\n1246#3,4:623\n1863#3,2:661\n360#3,7:669\n1827#3,8:676\n607#4:627\n607#4:640\n607#4:652\n607#4:658\n1317#4,2:659\n37#5,2:628\n37#5,2:630\n37#5,2:632\n1682#6,6:663\n1790#6,6:684\n*S KotlinDebug\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n241#1:634\n241#1:636,4\n241#1:641,5\n248#1:646\n248#1:648,4\n248#1:653,5\n241#1:635\n248#1:647\n106#1:618\n106#1:619,2\n107#1:621,2\n107#1:623,4\n303#1:661,2\n412#1:669,7\n502#1:676,8\n150#1:627\n241#1:640\n248#1:652\n283#1:658\n284#1:659,2\n207#1:628,2\n208#1:630,2\n209#1:632,2\n351#1:663,6\n554#1:684,6\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f109375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final StackTraceElement f109376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final SimpleDateFormat f109377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private static Thread f109378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.debug.internal.d<a<?>, Boolean> f109379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f109380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f109381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f109382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private static final Function1<Boolean, Unit> f109383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.debug.internal.d<CoroutineStackFrame, kotlinx.coroutines.debug.internal.g> f109384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ b f109385k;

    /* JADX INFO: compiled from: DebugProbesImpl.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000b\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0005¨\u0006 "}, d2 = {"Lkotlinx/coroutines/debug/internal/k$a;", "T", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "delegate", "Lkotlinx/coroutines/debug/internal/g;", "info", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/debug/internal/g;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/Result;", "result", "", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/coroutines/Continuation;", "b", "Lkotlinx/coroutines/debug/internal/g;", "Lkotlinx/coroutines/debug/internal/q;", "()Lkotlinx/coroutines/debug/internal/q;", "frame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<T> implements Continuation<T>, CoroutineStackFrame {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final Continuation<T> f109386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public final kotlinx.coroutines.debug.internal.g f109387b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Continuation<? super T> continuation, @qd.l kotlinx.coroutines.debug.internal.g gVar) {
            this.f109386a = continuation;
            this.f109387b = gVar;
        }

        private final q a() {
            return this.f109387b.d();
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        @qd.m
        public CoroutineStackFrame getCallerFrame() {
            q qVarD = this.f109387b.d();
            if (qVarD != null) {
                return qVarD.getCallerFrame();
            }
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        @qd.l
        public CoroutineContext getContext() {
            return this.f109386a.getContext();
        }

        @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
        @qd.m
        public StackTraceElement getStackTraceElement() {
            q qVarD = this.f109387b.d();
            if (qVarD != null) {
                return qVarD.getStackTraceElement();
            }
            return null;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@qd.l Object obj) {
            k.f109375a.I(this);
            this.f109386a.resumeWith(obj);
        }

        @qd.l
        public String toString() {
            return this.f109386a.toString();
        }
    }

    /* JADX INFO: compiled from: DebugProbesImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    private /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f109388a = AtomicIntegerFieldUpdater.newUpdater(b.class, "installations$volatile");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicLongFieldUpdater f109389b = AtomicLongFieldUpdater.newUpdater(b.class, "sequenceNumber$volatile");
        private volatile /* synthetic */ int installations$volatile;
        private volatile /* synthetic */ long sequenceNumber$volatile;

        private b() {
        }

        private final /* synthetic */ int c() {
            return this.installations$volatile;
        }

        private final /* synthetic */ long e() {
            return this.sequenceNumber$volatile;
        }

        private final /* synthetic */ void g(int i10) {
            this.installations$volatile = i10;
        }

        private final /* synthetic */ void h(long j10) {
            this.sequenceNumber$volatile = j10;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DebugProbesImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,616:1\n1#2:617\n241#3:618\n*E\n"})
    public static final class c implements Function1<a<?>, kotlinx.coroutines.debug.internal.f> {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final kotlinx.coroutines.debug.internal.f invoke(a<?> aVar) {
            CoroutineContext coroutineContextC;
            if (k.f109375a.C(aVar) || (coroutineContextC = aVar.f109387b.c()) == null) {
                return null;
            }
            return new kotlinx.coroutines.debug.internal.f(aVar.f109387b, coroutineContextC);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,102:1\n150#2:103\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Long.valueOf(((a) t10).f109387b.f109359b), Long.valueOf(((a) t11).f109387b.f109359b));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DebugProbesImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,616:1\n1#2:617\n*E\n"})
    public static final class e<R> implements Function1<a<?>, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<a<?>, CoroutineContext, R> f109390a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super a<?>, ? super CoroutineContext, ? extends R> function2) {
            this.f109390a = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final R invoke(a<?> aVar) {
            CoroutineContext coroutineContextC;
            if (k.f109375a.C(aVar) || (coroutineContextC = aVar.f109387b.c()) == null) {
                return null;
            }
            return (R) this.f109390a.invoke(aVar, coroutineContextC);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,102:1\n283#2:103\n*E\n"})
    public static final class f<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Long.valueOf(((a) t10).f109387b.f109359b), Long.valueOf(((a) t11).f109387b.f109359b));
        }
    }

    /* JADX INFO: compiled from: DebugProbesImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl$dumpCoroutinesInfoImpl$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n1#1,616:1\n1#2:617\n248#3:618\n*E\n"})
    public static final class g implements Function1<a<?>, n> {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final n invoke(a<?> aVar) {
            CoroutineContext coroutineContextC;
            if (k.f109375a.C(aVar) || (coroutineContextC = aVar.f109387b.c()) == null) {
                return null;
            }
            return new n(aVar.f109387b, coroutineContextC);
        }
    }

    static {
        k kVar = new k();
        f109375a = kVar;
        f109376b = new _COROUTINE.a().b();
        f109377c = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        f109379e = new kotlinx.coroutines.debug.internal.d<>(false, 1, null);
        f109380f = true;
        f109382h = true;
        f109383i = kVar.w();
        f109384j = new kotlinx.coroutines.debug.internal.d<>(true);
        f109385k = new b(null);
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean C(a<?> aVar) {
        m2 m2Var;
        CoroutineContext coroutineContextC = aVar.f109387b.c();
        if (coroutineContextC == null || (m2Var = (m2) coroutineContextC.e(m2.Z1)) == null || !m2Var.o()) {
            return false;
        }
        f109379e.remove(aVar);
        return true;
    }

    private final boolean E(StackTraceElement stackTraceElement) {
        return StringsKt.J2(stackTraceElement.getClassName(), "kotlinx.coroutines", false, 2, null);
    }

    private final a<?> F(Continuation<?> continuation) {
        CoroutineStackFrame coroutineStackFrame = continuation instanceof CoroutineStackFrame ? (CoroutineStackFrame) continuation : null;
        if (coroutineStackFrame != null) {
            return G(coroutineStackFrame);
        }
        return null;
    }

    private final a<?> G(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof a)) {
            coroutineStackFrame = coroutineStackFrame.getCallerFrame();
            if (coroutineStackFrame == null) {
                return null;
            }
        }
        return (a) coroutineStackFrame;
    }

    private final void H(PrintStream printStream, List<StackTraceElement> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            printStream.print("\n\tat " + ((StackTraceElement) it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(a<?> aVar) {
        CoroutineStackFrame coroutineStackFrameM;
        f109379e.remove(aVar);
        CoroutineStackFrame coroutineStackFrameF = aVar.f109387b.f();
        if (coroutineStackFrameF == null || (coroutineStackFrameM = M(coroutineStackFrameF)) == null) {
            return;
        }
        f109384j.remove(coroutineStackFrameM);
    }

    private final CoroutineStackFrame M(CoroutineStackFrame coroutineStackFrame) {
        do {
            coroutineStackFrame = coroutineStackFrame.getCallerFrame();
            if (coroutineStackFrame == null) {
                return null;
            }
        } while (coroutineStackFrame.getStackTraceElement() == null);
        return coroutineStackFrame;
    }

    private final <T extends Throwable> List<StackTraceElement> N(T t10) {
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i11 = length2 - 1;
                if (Intrinsics.g(stackTrace[length2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                    i10 = length2;
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length2 = i11;
            }
        }
        int i12 = i10 + 1;
        if (!f109380f) {
            int i13 = length - i12;
            ArrayList arrayList = new ArrayList(i13);
            for (int i14 = 0; i14 < i13; i14++) {
                arrayList.add(stackTrace[i14 + i12]);
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList((length - i12) + 1);
        while (i12 < length) {
            if (E(stackTrace[i12])) {
                arrayList2.add(stackTrace[i12]);
                int i15 = i12 + 1;
                while (i15 < length && E(stackTrace[i15])) {
                    i15++;
                }
                int i16 = i15 - 1;
                int i17 = i16;
                while (i17 > i12 && stackTrace[i17].getFileName() == null) {
                    i17--;
                }
                if (i17 > i12 && i17 < i16) {
                    arrayList2.add(stackTrace[i17]);
                }
                arrayList2.add(stackTrace[i16]);
                i12 = i15;
            } else {
                arrayList2.add(stackTrace[i12]);
                i12++;
            }
        }
        return arrayList2;
    }

    private final void R() {
        f109378d = ThreadsKt.c(false, true, null, "Coroutines Debugger Cleaner", 0, new j(), 21, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S() {
        f109384j.u();
        return Unit.f107790a;
    }

    private final void T() throws InterruptedException {
        Thread thread = f109378d;
        if (thread == null) {
            return;
        }
        f109378d = null;
        thread.interrupt();
        thread.join();
    }

    private final q U(List<StackTraceElement> list) {
        q qVar = null;
        if (!list.isEmpty()) {
            ListIterator<StackTraceElement> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                qVar = new q(qVar, listIterator.previous());
            }
        }
        return new q(qVar, f109376b);
    }

    private final String V(Object obj) {
        return l.b(obj.toString());
    }

    private final void X(CoroutineStackFrame coroutineStackFrame, String str) {
        boolean z10;
        if (D()) {
            kotlinx.coroutines.debug.internal.d<CoroutineStackFrame, kotlinx.coroutines.debug.internal.g> dVar = f109384j;
            kotlinx.coroutines.debug.internal.g gVar = (kotlinx.coroutines.debug.internal.g) dVar.remove(coroutineStackFrame);
            if (gVar != null) {
                z10 = false;
            } else {
                a<?> aVarG = G(coroutineStackFrame);
                if (aVarG == null || (gVar = aVarG.f109387b) == null) {
                    return;
                }
                CoroutineStackFrame coroutineStackFrameF = gVar.f();
                CoroutineStackFrame coroutineStackFrameM = coroutineStackFrameF != null ? M(coroutineStackFrameF) : null;
                if (coroutineStackFrameM != null) {
                    dVar.remove(coroutineStackFrameM);
                }
                z10 = true;
            }
            Intrinsics.n(coroutineStackFrame, "null cannot be cast to non-null type kotlin.coroutines.Continuation<*>");
            gVar.j(str, (Continuation) coroutineStackFrame, z10);
            CoroutineStackFrame coroutineStackFrameM2 = M(coroutineStackFrame);
            if (coroutineStackFrameM2 == null) {
                return;
            }
            dVar.put(coroutineStackFrameM2, gVar);
        }
    }

    private final void Y(Continuation<?> continuation, String str) {
        if (D()) {
            if (f109382h && continuation.getContext() == EmptyCoroutineContext.f108033a) {
                return;
            }
            if (Intrinsics.g(str, "RUNNING")) {
                CoroutineStackFrame coroutineStackFrame = continuation instanceof CoroutineStackFrame ? (CoroutineStackFrame) continuation : null;
                if (coroutineStackFrame == null) {
                    return;
                }
                X(coroutineStackFrame, str);
                return;
            }
            a<?> aVarF = F(continuation);
            if (aVarF == null) {
                return;
            }
            Z(aVarF, continuation, str);
        }
    }

    private final void Z(a<?> aVar, Continuation<?> continuation, String str) {
        if (D()) {
            aVar.f109387b.j(str, continuation, true);
        }
    }

    private final void e(m2 m2Var, Map<m2, kotlinx.coroutines.debug.internal.g> map, StringBuilder sb2, String str) {
        kotlinx.coroutines.debug.internal.g gVar = map.get(m2Var);
        if (gVar != null) {
            StackTraceElement stackTraceElement = (StackTraceElement) CollectionsKt.L2(gVar.h());
            String str2 = gVar._state;
            StringBuilder sbA = ob.a(str);
            androidx.constraintlayout.core.dsl.p.a(sbA, u(m2Var), ", continuation is ", str2, " at line ");
            sbA.append(stackTraceElement);
            sbA.append('\n');
            sb2.append(sbA.toString());
            str = str + '\t';
        } else if (!(m2Var instanceof t0)) {
            StringBuilder sbA2 = ob.a(str);
            sbA2.append(u(m2Var));
            sbA2.append('\n');
            sb2.append(sbA2.toString());
            str = str + '\t';
        }
        Iterator it = m2Var.b0().iterator();
        while (it.hasNext()) {
            e((m2) it.next(), map, sb2, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> Continuation<T> f(Continuation<? super T> continuation, q qVar) {
        if (!D()) {
            return continuation;
        }
        a aVar = new a(continuation, new kotlinx.coroutines.debug.internal.g(continuation.getContext(), qVar, b.f109389b.incrementAndGet(f109385k)));
        kotlinx.coroutines.debug.internal.d<a<?>, Boolean> dVar = f109379e;
        dVar.put(aVar, Boolean.TRUE);
        if (!D()) {
            dVar.clear();
        }
        return aVar;
    }

    private final <R> List<R> j(Function2<? super a<?>, ? super CoroutineContext, ? extends R> function2) {
        if (D()) {
            return SequencesKt.I3(SequencesKt.S1(SequencesKt.q3(CollectionsKt.E1(f109379e.b()), new d()), new e(function2)));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    private final void k(PrintStream printStream) {
        if (!D()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        printStream.print("Coroutines dump " + f109377c.format(Long.valueOf(System.currentTimeMillis())));
        for (a aVar : (SequencesKt___SequencesKt$sortedWith$1) SequencesKt.q3(SequencesKt.P0(CollectionsKt.E1(f109379e.b()), new i()), new f())) {
            kotlinx.coroutines.debug.internal.g gVar = aVar.f109387b;
            List<StackTraceElement> listH = gVar.h();
            k kVar = f109375a;
            List<StackTraceElement> listP = kVar.p(gVar._state, gVar.lastObservedThread, listH);
            printStream.print("\n\nCoroutine " + aVar.f109386a + ", state: " + ((Intrinsics.g(gVar._state, "RUNNING") && listP == listH) ? android.support.v4.media.c.a(new StringBuilder(), gVar._state, " (Last suspension stacktrace, not an actual stacktrace)") : gVar._state));
            if (listH.isEmpty()) {
                printStream.print("\n\tat " + f109376b);
                kVar.H(printStream, gVar.e());
            } else {
                kVar.H(printStream, listP);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(a aVar) {
        return !f109375a.C(aVar);
    }

    private final List<StackTraceElement> p(String str, Thread thread, List<StackTraceElement> list) {
        Object objA;
        if (Intrinsics.g(str, "RUNNING") && thread != null) {
            try {
                Result.Companion companion = Result.f107742b;
                objA = thread.getStackTrace();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.f107742b;
                objA = ResultKt.a(th);
            }
            if (Result.i(objA)) {
                objA = null;
            }
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) objA;
            if (stackTraceElementArr != null) {
                int length = stackTraceElementArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTraceElementArr[i10];
                    if (Intrinsics.g(stackTraceElement.getClassName(), "kotlin.coroutines.jvm.internal.BaseContinuationImpl") && Intrinsics.g(stackTraceElement.getMethodName(), "resumeWith") && Intrinsics.g(stackTraceElement.getFileName(), "ContinuationImpl.kt")) {
                        break;
                    }
                    i10++;
                }
                Pair<Integer, Integer> pairQ = q(i10, stackTraceElementArr, list);
                int iIntValue = ((Number) pairQ.a()).intValue();
                int iIntValue2 = ((Number) pairQ.b()).intValue();
                if (iIntValue != -1) {
                    ArrayList arrayList = new ArrayList((((list.size() + i10) - iIntValue) - 1) - iIntValue2);
                    int i11 = i10 - iIntValue2;
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayList.add(stackTraceElementArr[i12]);
                    }
                    int size = list.size();
                    for (int i13 = iIntValue + 1; i13 < size; i13++) {
                        arrayList.add(list.get(i13));
                    }
                    return arrayList;
                }
            }
        }
        return list;
    }

    private final Pair<Integer, Integer> q(int i10, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        for (int i11 = 0; i11 < 3; i11++) {
            int iR = f109375a.r((i10 - 1) - i11, stackTraceElementArr, list);
            if (iR != -1) {
                return new Pair<>(Integer.valueOf(iR), Integer.valueOf(i11));
            }
        }
        return new Pair<>(-1, 0);
    }

    private final int r(int i10, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt.hf(stackTraceElementArr, i10);
        if (stackTraceElement == null) {
            return -1;
        }
        int i11 = 0;
        for (StackTraceElement stackTraceElement2 : list) {
            if (Intrinsics.g(stackTraceElement2.getFileName(), stackTraceElement.getFileName()) && Intrinsics.g(stackTraceElement2.getClassName(), stackTraceElement.getClassName()) && Intrinsics.g(stackTraceElement2.getMethodName(), stackTraceElement.getMethodName())) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    private final Set<a<?>> s() {
        return f109379e.b();
    }

    private final String u(m2 m2Var) {
        return m2Var instanceof s2 ? ((s2) m2Var).T1() : m2Var.toString();
    }

    private static /* synthetic */ void v(m2 m2Var) {
    }

    private final Function1<Boolean, Unit> w() {
        Object objA;
        try {
            Result.Companion companion = Result.f107742b;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            Intrinsics.n(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            TypeIntrinsics.q(objNewInstance, 1);
            objA = (Function1) objNewInstance;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.f107742b;
            objA = ResultKt.a(th);
        }
        return (Function1) (Result.i(objA) ? null : objA);
    }

    @qd.l
    public final String A(@qd.l m2 m2Var) {
        if (!D()) {
            throw new IllegalStateException("Debug probes are not installed");
        }
        Set setB = f109379e.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : (d.c) setB) {
            if (((a) obj).f109386a.getContext().e(m2.Z1) != null) {
                arrayList.add(obj);
            }
        }
        int iJ = MapsKt.j(CollectionsKt.d0(arrayList, 10));
        if (iJ < 16) {
            iJ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            a aVar = (a) obj2;
            linkedHashMap.put(o2.A(aVar.f109386a.getContext()), aVar.f109387b);
        }
        StringBuilder sb2 = new StringBuilder();
        f109375a.e(m2Var, linkedHashMap, sb2, "");
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final void B() {
        Function1<Boolean, Unit> function1;
        if (b.f109388a.incrementAndGet(f109385k) > 1) {
            return;
        }
        R();
        if (kotlinx.coroutines.debug.internal.a.f109324a.a() || (function1 = f109383i) == null) {
            return;
        }
        function1.invoke(Boolean.TRUE);
    }

    @JvmName(name = "isInstalled$kotlinx_coroutines_debug")
    public final boolean D() {
        return b.f109388a.get(f109385k) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final <T> Continuation<T> J(@qd.l Continuation<? super T> continuation) {
        if (D() && (!(f109382h && continuation.getContext() == EmptyCoroutineContext.f108033a) && F(continuation) == null)) {
            return f(continuation, f109381g ? U(N(new Exception())) : null);
        }
        return continuation;
    }

    public final void K(@qd.l Continuation<?> continuation) {
        Y(continuation, "RUNNING");
    }

    public final void L(@qd.l Continuation<?> continuation) {
        Y(continuation, "SUSPENDED");
    }

    public final void O(boolean z10) {
        f109381g = z10;
    }

    public final void P(boolean z10) {
        f109382h = z10;
    }

    public final void Q(boolean z10) {
        f109380f = z10;
    }

    public final void W() throws InterruptedException {
        Function1<Boolean, Unit> function1;
        if (!D()) {
            throw new IllegalStateException("Agent was not installed");
        }
        if (b.f109388a.decrementAndGet(f109385k) != 0) {
            return;
        }
        T();
        f109379e.clear();
        f109384j.clear();
        if (kotlinx.coroutines.debug.internal.a.f109324a.a() || (function1 = f109383i) == null) {
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    @JvmName(name = "dumpCoroutines")
    public final void g(@qd.l PrintStream printStream) {
        synchronized (printStream) {
            f109375a.k(printStream);
            Unit unit = Unit.f107790a;
        }
    }

    @qd.l
    public final List<kotlinx.coroutines.debug.internal.f> h() {
        if (D()) {
            return SequencesKt.I3(SequencesKt.S1(SequencesKt.q3(CollectionsKt.E1(f109379e.b()), new d()), new c()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @qd.l
    public final Object[] i() {
        String strK0;
        List<kotlinx.coroutines.debug.internal.f> listH = h();
        int size = listH.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        ArrayList arrayList3 = new ArrayList(size);
        for (kotlinx.coroutines.debug.internal.f fVar : listH) {
            CoroutineContext coroutineContextA = fVar.a();
            q0 q0Var = (q0) coroutineContextA.e(q0.f110559c);
            Long lValueOf = null;
            String strB = (q0Var == null || (strK0 = q0Var.K0()) == null) ? null : l.b(strK0.toString());
            m0 m0Var = (m0) coroutineContextA.e(m0.f110534b);
            String strB2 = m0Var != null ? l.b(m0Var.toString()) : null;
            StringBuilder sbA = androidx.appcompat.view.g.a("\n                {\n                    \"name\": ", strB, ",\n                    \"id\": ");
            p0 p0Var = (p0) coroutineContextA.e(p0.f110547c);
            if (p0Var != null) {
                lValueOf = Long.valueOf(p0Var.K0());
            }
            sbA.append(lValueOf);
            sbA.append(",\n                    \"dispatcher\": ");
            sbA.append(strB2);
            sbA.append(",\n                    \"sequenceNumber\": ");
            sbA.append(fVar.f());
            sbA.append(",\n                    \"state\": \"");
            sbA.append(fVar.g());
            sbA.append("\"\n                } \n                ");
            arrayList3.add(StringsKt.v(sbA.toString()));
            arrayList2.add(fVar.d());
            arrayList.add(fVar.e());
        }
        return new Object[]{bc.a(new StringBuilder("["), CollectionsKt.r3(arrayList3, null, null, null, 0, null, null, 63, null), ']'), arrayList.toArray(new Thread[0]), arrayList2.toArray(new CoroutineStackFrame[0]), listH.toArray(new kotlinx.coroutines.debug.internal.f[0])};
    }

    @qd.l
    public final List<n> m() {
        if (D()) {
            return SequencesKt.I3(SequencesKt.S1(SequencesKt.q3(CollectionsKt.E1(f109379e.b()), new d()), new g()));
        }
        throw new IllegalStateException("Debug probes are not installed");
    }

    @qd.l
    public final List<StackTraceElement> n(@qd.l kotlinx.coroutines.debug.internal.f fVar, @qd.l List<StackTraceElement> list) {
        return p(fVar.g(), fVar.e(), list);
    }

    @qd.l
    public final String o(@qd.l kotlinx.coroutines.debug.internal.f fVar) {
        List<StackTraceElement> listP = p(fVar.g(), fVar.e(), fVar.h());
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : listP) {
            StringBuilder sb2 = new StringBuilder("\n                {\n                    \"declaringClass\": \"");
            sb2.append(stackTraceElement.getClassName());
            sb2.append("\",\n                    \"methodName\": \"");
            sb2.append(stackTraceElement.getMethodName());
            sb2.append("\",\n                    \"fileName\": ");
            String fileName = stackTraceElement.getFileName();
            sb2.append(fileName != null ? l.b(fileName.toString()) : null);
            sb2.append(",\n                    \"lineNumber\": ");
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append("\n                }\n                ");
            arrayList.add(StringsKt.v(sb2.toString()));
        }
        return bc.a(new StringBuilder("["), CollectionsKt.r3(arrayList, null, null, null, 0, null, null, 63, null), ']');
    }

    public final boolean x() {
        return f109381g;
    }

    public final boolean y() {
        return f109382h;
    }

    public final boolean z() {
        return f109380f;
    }
}