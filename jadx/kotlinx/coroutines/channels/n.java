package kotlinx.coroutines.channels;

import androidx.camera.camera2.internal.y4;
import androidx.compose.foundation.lazy.layout.l3;
import androidx.compose.runtime.c6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.channels.r;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.u0;
import kotlinx.coroutines.internal.v0;
import kotlinx.coroutines.internal.w0;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003PÈ\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJì\u0001\u0010*\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u001c2\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u001f2<\u0010&\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0004\u0012\u00028\u00010!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f2h\b\u0002\u0010)\u001ab\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010(H\u0082\b¢\u0006\u0004\b*\u0010+JZ\u0010,\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u001fH\u0082\b¢\u0006\u0004\b,\u0010-JG\u00100\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101JG\u00102\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00101J\u0017\u00104\u001a\u00020.2\u0006\u00103\u001a\u00020\u0011H\u0003¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020.2\u0006\u00106\u001a\u00020\u0011H\u0002¢\u0006\u0004\b7\u00105J\u001b\u00108\u001a\u00020.*\u00020\u001d2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b8\u00109J=\u0010;\u001a\u00118\u0000¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b;\u0010<J)\u0010=\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010\u0017J\u001d\u0010>\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b>\u0010?J4\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000@2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0011H\u0082@¢\u0006\u0004\bA\u0010<J#\u0010B\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@0\u0018H\u0002¢\u0006\u0004\bB\u0010?Jù\u0001\u0010E\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2!\u0010C\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00010\u00052Q\u0010&\u001aM\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(:\u0012\u0004\u0012\u00028\u00010D2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f2S\b\u0002\u0010)\u001aM\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(:\u0012\u0004\u0012\u00028\u00010DH\u0082\b¢\u0006\u0004\bE\u0010FJg\u0010G\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152!\u0010C\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u001fH\u0082\b¢\u0006\u0004\bG\u0010HJ9\u0010I\u001a\u0004\u0018\u00010\u001d2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bI\u0010JJ9\u0010K\u001a\u0004\u0018\u00010\u001d2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bK\u0010JJ)\u0010L\u001a\u00020.*\u00020\u001d2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ-\u0010Q\u001a\u00020.2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bQ\u0010RJ-\u0010S\u001a\u00020.2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010RJ\u0019\u0010U\u001a\u00020\u00062\b\b\u0002\u0010T\u001a\u00020\u0011H\u0002¢\u0006\u0004\bU\u0010VJ#\u0010Y\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\n\u0010X\u001a\u0006\u0012\u0002\b\u00030WH\u0002¢\u0006\u0004\bY\u0010ZJ%\u0010]\u001a\u0004\u0018\u00010\u001d2\b\u0010[\u001a\u0004\u0018\u00010\u001d2\b\u0010\\\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b]\u0010^J%\u0010_\u001a\u00020\u00062\n\u0010X\u001a\u0006\u0012\u0002\b\u00030W2\b\u0010[\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b_\u0010`J\u001b\u0010a\u001a\u00020\u00062\n\u0010X\u001a\u0006\u0012\u0002\b\u00030WH\u0002¢\u0006\u0004\ba\u0010bJ%\u0010c\u001a\u0004\u0018\u00010\u001d2\b\u0010[\u001a\u0004\u0018\u00010\u001d2\b\u0010\\\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bc\u0010^J%\u0010d\u001a\u0004\u0018\u00010\u001d2\b\u0010[\u001a\u0004\u0018\u00010\u001d2\b\u0010\\\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bd\u0010^J%\u0010e\u001a\u0004\u0018\u00010\u001d2\b\u0010[\u001a\u0004\u0018\u00010\u001d2\b\u0010\\\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\be\u0010^J\u000f\u0010f\u001a\u00020\u0006H\u0002¢\u0006\u0004\bf\u0010OJ\u000f\u0010g\u001a\u00020\u0006H\u0002¢\u0006\u0004\bg\u0010OJ\u000f\u0010h\u001a\u00020\u0006H\u0002¢\u0006\u0004\bh\u0010OJ\u000f\u0010i\u001a\u00020\u0006H\u0002¢\u0006\u0004\bi\u0010OJ\u000f\u0010j\u001a\u00020\u0006H\u0002¢\u0006\u0004\bj\u0010OJ\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010k\u001a\u00020\u0011H\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u0011H\u0002¢\u0006\u0004\bn\u0010VJ\u0015\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bo\u0010pJ\u001d\u0010r\u001a\u00020\u00112\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\u00020\u00062\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bt\u0010uJ%\u0010w\u001a\u00020\u00062\f\u0010q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010v\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010xJ\u0013\u0010y\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\by\u0010zJ\u0013\u0010{\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b{\u0010zJ\u001b\u0010}\u001a\u00020\u0006*\u00020\u00152\u0006\u0010|\u001a\u00020.H\u0002¢\u0006\u0004\b}\u0010~J#\u0010\u0081\u0001\u001a\u00020.2\u0006\u0010\u007f\u001a\u00020\u00112\u0007\u0010\u0080\u0001\u001a\u00020.H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J0\u0010\u0084\u0001\u001a\u00020.2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0007\u0010\u0083\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0084\u0001\u0010RJ2\u0010\u0087\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0007\u0010\u0085\u0001\u001a\u00020\u00112\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J2\u0010\u0089\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0007\u0010\u0085\u0001\u001a\u00020\u00112\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u0088\u0001J;\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0007\u0010\u0085\u0001\u001a\u00020\u00112\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J*\u0010\u008d\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\u00112\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001a\u0010\u0090\u0001\u001a\u00020\u00062\u0007\u0010\u008f\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0090\u0001\u0010VJ\u001a\u0010\u0091\u0001\u001a\u00020\u00062\u0007\u0010\u008f\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b\u0091\u0001\u0010VJM\u0010\u0095\u0001\u001a#\u0012\u0005\u0012\u00030\u0093\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020\u00060\u0092\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J4\u0010\u0099\u0001\u001a\u00020\u00062\b\u0010\u0097\u0001\u001a\u00030\u0093\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000@2\b\u0010\u0098\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001JP\u0010\u009b\u0001\u001a\u001e\u0012\u0005\u0012\u00030\u0093\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020\u00060D*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001JG\u0010\u009d\u0001\u001a\u001d\u0012\u0005\u0012\u00030\u0093\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020\u00060\u0092\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u0096\u0001J.\u0010\u009e\u0001\u001a\u00020\u00062\b\u0010\u0097\u0001\u001a\u00030\u0093\u00012\u0006\u0010\u000b\u001a\u00028\u00002\b\u0010\u0098\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009a\u0001J\u001a\u0010\u009f\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u009f\u0001\u0010\rJ \u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00060@2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001a\u0010¢\u0001\u001a\u00020.2\u0006\u0010\u000b\u001a\u00028\u0000H\u0090@¢\u0006\u0005\b¢\u0001\u0010\rJ \u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060@2\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b£\u0001\u0010¡\u0001J\u0012\u0010¤\u0001\u001a\u00020.H\u0010¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0011\u0010¦\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b¦\u0001\u0010OJ\u0011\u0010§\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b§\u0001\u0010OJ\u0013\u0010¨\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000@H\u0096@¢\u0006\u0006\bª\u0001\u0010©\u0001J\u0018\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000@H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001a\u0010®\u0001\u001a\u00020\u00062\u0007\u0010\u00ad\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b®\u0001\u0010VJ\u001a\u0010¯\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0005\b¯\u0001\u0010VJ'\u0010°\u0001\u001a\u00020\u00062\n\u0010X\u001a\u0006\u0012\u0002\b\u00030W2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0005\b°\u0001\u0010`J\u001a\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000±\u0001H\u0096\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0011\u0010´\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b´\u0001\u0010OJ\u001e\u0010µ\u0001\u001a\u00020.2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001a\u0010%\u001a\u00020.2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u0001¢\u0006\u0005\b%\u0010¶\u0001J\u000f\u0010·\u0001\u001a\u00020\u0006¢\u0006\u0005\b·\u0001\u0010OJ#\u0010º\u0001\u001a\u00020\u00062\u0011\u0010\u0097\u0001\u001a\f\u0018\u00010¸\u0001j\u0005\u0018\u0001`¹\u0001¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001e\u0010¼\u0001\u001a\u00020.2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u0001H\u0010¢\u0006\u0006\b¼\u0001\u0010¶\u0001J'\u0010½\u0001\u001a\u00020.2\n\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0093\u00012\u0007\u0010·\u0001\u001a\u00020.H\u0014¢\u0006\u0006\b½\u0001\u0010¾\u0001J:\u0010À\u0001\u001a\u00020\u00062&\u0010¿\u0001\u001a!\u0012\u0017\u0012\u0015\u0018\u00010\u0093\u0001¢\u0006\r\b\"\u0012\t\b#\u0012\u0005\b\b(\u0097\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0012\u0010Â\u0001\u001a\u00020.H\u0000¢\u0006\u0006\bÂ\u0001\u0010¥\u0001J\u0013\u0010Ä\u0001\u001a\u00030Ã\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0013\u0010Æ\u0001\u001a\u00030Ã\u0001H\u0000¢\u0006\u0006\bÆ\u0001\u0010Å\u0001J\u000f\u0010Ç\u0001\u001a\u00020\u0006¢\u0006\u0005\bÇ\u0001\u0010OR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\bP\u0010Ê\u0001R\u0092\u0001\u0010Ñ\u0001\u001av\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030W¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(X\u0012\u0016\u0012\u0014\u0018\u00010\u001d¢\u0006\r\b\"\u0012\t\b#\u0012\u0005\b\b(Ë\u0001\u0012\u0016\u0012\u0014\u0018\u00010\u001d¢\u0006\r\b\"\u0012\t\b#\u0012\u0005\b\b(Ì\u0001\u0012 \u0012\u001e\u0012\u0005\u0012\u00030\u0093\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0005\u0012\u00030\u0094\u0001\u0012\u0004\u0012\u00020\u00060D\u0018\u00010Dj\u0005\u0018\u0001`Í\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\bÎ\u0001\u0010Ï\u0001\u0012\u0005\bÐ\u0001\u0010OR\u0017\u0010Ô\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\u0017\u0010Ö\u0001\u001a\u00020.8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010¥\u0001R1\u0010Û\u0001\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000×\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÚ\u0001\u0010O\u001a\u0006\bØ\u0001\u0010Ù\u0001R%\u0010à\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000Ü\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bß\u0001\u0010O\u001a\u0006\bÝ\u0001\u0010Þ\u0001R+\u0010ã\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@0Ü\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bâ\u0001\u0010O\u001a\u0006\bá\u0001\u0010Þ\u0001R&\u0010å\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000Ü\u00018VX\u0096\u0004¢\u0006\u000e\u0012\u0005\bä\u0001\u0010O\u001a\u0005\b\u0012\u0010Þ\u0001R\u0018\u0010è\u0001\u001a\u00030\u0093\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bæ\u0001\u0010ç\u0001R\u001e\u0010ê\u0001\u001a\u00020.8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bé\u0001\u0010O\u001a\u0006\bÉ\u0001\u0010¥\u0001R\u001a\u0010ì\u0001\u001a\u00020.*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bë\u0001\u00105R\u001e\u0010\u0080\u0001\u001a\u00020.8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bî\u0001\u0010O\u001a\u0006\bí\u0001\u0010¥\u0001R\u001a\u0010ð\u0001\u001a\u00020.*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bï\u0001\u00105R\u001e\u0010ñ\u0001\u001a\u00020.8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bò\u0001\u0010O\u001a\u0006\bñ\u0001\u0010¥\u0001R\u0016\u0010v\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bó\u0001\u0010Ó\u0001R\u0017\u0010õ\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010Ó\u0001R\u001a\u0010÷\u0001\u001a\u0005\u0018\u00010\u0093\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\bö\u0001\u0010ç\u0001R\u0018\u0010ù\u0001\u001a\u00030\u0093\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\bø\u0001\u0010ç\u0001R\u0017\u0010û\u0001\u001a\u00020.8TX\u0094\u0004¢\u0006\b\u001a\u0006\bú\u0001\u0010¥\u0001R\r\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004R\r\u0010þ\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004R\r\u0010ÿ\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004R\r\u0010\u0080\u0002\u001a\u00030ü\u00018\u0002X\u0082\u0004R\u0019\u0010\u0082\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0081\u00028\u0002X\u0082\u0004R\u0019\u0010\u0083\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0081\u00028\u0002X\u0082\u0004R\u0019\u0010\u0084\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0081\u00028\u0002X\u0082\u0004R\u0015\u0010\u0085\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0081\u00028\u0002X\u0082\u0004R\u0015\u0010\u0086\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0081\u00028\u0002X\u0082\u0004¨\u0006\u0087\u0002"}, d2 = {"Lkotlinx/coroutines/channels/n;", "E", "Lkotlinx/coroutines/channels/p;", "", "capacity", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "element", "w1", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/u;", "segment", "index", "", "s", "b2", "(Lkotlinx/coroutines/channels/u;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/a4;", "D1", "(Lkotlinx/coroutines/a4;Lkotlinx/coroutines/channels/u;I)V", "Lkotlinx/coroutines/n;", "cont", "x1", "(Ljava/lang/Object;Lkotlinx/coroutines/n;)V", "R", "", "waiter", "Lkotlin/Function0;", "onRendezvousOrBuffered", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "segm", "i", "onSuspend", "onClosed", "Lkotlin/Function4;", "onNoWaiterSuspend", "Y1", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "a2", "(Lkotlinx/coroutines/channels/u;ILjava/lang/Object;JLkotlinx/coroutines/a4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "closed", "w2", "(Lkotlinx/coroutines/channels/u;ILjava/lang/Object;JLjava/lang/Object;Z)I", "x2", "curSendersAndCloseStatus", "l2", "(J)Z", "curSenders", "a0", "o2", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "O1", "(Lkotlinx/coroutines/channels/u;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C1", "t1", "(Lkotlinx/coroutines/n;)V", "Lkotlinx/coroutines/channels/t;", "K1", "s1", "onElementRetrieved", "Lkotlin/Function3;", "L1", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "N1", "(Lkotlinx/coroutines/channels/u;IJLkotlinx/coroutines/a4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "u2", "(Lkotlinx/coroutines/channels/u;IJLjava/lang/Object;)Ljava/lang/Object;", "v2", "p2", "(Ljava/lang/Object;Lkotlinx/coroutines/channels/u;I)Z", "m0", "()V", "b", "s2", "(Lkotlinx/coroutines/channels/u;IJ)Z", "t2", "nAttempts", "W0", "(J)V", "Lkotlinx/coroutines/selects/m;", "select", "v1", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/m;)V", "ignoredParam", "selectResult", "H1", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "P1", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "u1", "(Lkotlinx/coroutines/selects/m;)V", "E1", "G1", "F1", "Y0", "n1", "m1", "l1", "j0", "sendersCur", "h0", "(J)Lkotlinx/coroutines/channels/u;", "g0", "e0", "()Lkotlinx/coroutines/channels/u;", "lastSegment", "k1", "(Lkotlinx/coroutines/channels/u;)J", "R1", "(Lkotlinx/coroutines/channels/u;)V", "sendersCounter", "c0", "(Lkotlinx/coroutines/channels/u;J)V", "S1", "(Lkotlinx/coroutines/a4;)V", "T1", "receiver", "U1", "(Lkotlinx/coroutines/a4;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "a1", "(JZ)Z", "globalIndex", "Z0", "id", "startFrom", "p0", "(JLkotlinx/coroutines/channels/u;)Lkotlinx/coroutines/channels/u;", "o0", "currentBufferEndCounter", "n0", "(JLkotlinx/coroutines/channels/u;J)Lkotlinx/coroutines/channels/u;", "o1", "(JLkotlinx/coroutines/channels/u;)V", "value", "z2", "y2", "Lkotlin/reflect/KFunction3;", "", "Lkotlin/coroutines/CoroutineContext;", "Z", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/KFunction;", "cause", "context", "p1", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "V", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "W", "q1", "r0", "n", "(Ljava/lang/Object;)Ljava/lang/Object;", "W1", "q2", "m2", "()Z", "z1", "y1", "X", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "B", "()Ljava/lang/Object;", "globalCellIndex", "k0", "A2", "Q1", "Lkotlinx/coroutines/channels/r;", "iterator", "()Lkotlinx/coroutines/channels/r;", "r1", "i0", "(Ljava/lang/Throwable;)Z", "cancel", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "d", "(Ljava/util/concurrent/CancellationException;)V", "b0", "f0", "(Ljava/lang/Throwable;Z)Z", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "V0", "", "toString", "()Ljava/lang/String;", "n2", "d0", "a", "I", "Lkotlin/jvm/functions/Function1;", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "c", "Lkotlin/jvm/functions/Function3;", "G0", "onUndeliveredElementReceiveCancellationConstructor", "u0", "()J", "bufferEndCounter", "h1", "isRendezvousOrUnlimited", "Lkotlinx/coroutines/selects/i;", "j", "()Lkotlinx/coroutines/selects/i;", "F0", "onSend", "Lkotlinx/coroutines/selects/g;", "U", "()Lkotlinx/coroutines/selects/g;", "C0", "onReceive", "q", "D0", "onReceiveCatching", "E0", "onReceiveOrNull", "H0", "()Ljava/lang/Throwable;", "receiveException", "d1", "isClosedForSend", "e1", "isClosedForSend0", "J", "b1", "c1", "isClosedForReceive0", "isEmpty", "g1", "S0", "M0", "receiversCounter", "x0", "closeCause", "N0", "sendException", "f1", "isConflatedDropOldest", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3116:1\n270#1,6:3119\n277#1,68:3126\n394#1,18:3217\n241#1:3235\n266#1,10:3236\n277#1,48:3247\n415#1:3295\n331#1,14:3296\n419#1,3:3311\n241#1:3324\n266#1,10:3325\n277#1,68:3336\n241#1:3414\n266#1,10:3415\n277#1,68:3426\n241#1:3498\n266#1,10:3499\n277#1,68:3510\n241#1:3579\n266#1,10:3580\n277#1,68:3591\n906#1,52:3661\n984#1,8:3717\n878#1:3725\n902#1,33:3726\n994#1:3759\n936#1,14:3760\n955#1,3:3775\n999#1,6:3778\n906#1,52:3792\n984#1,8:3848\n878#1:3856\n902#1,33:3857\n994#1:3890\n936#1,14:3891\n955#1,3:3906\n999#1,6:3909\n878#1:3924\n902#1,48:3925\n955#1,3:3974\n878#1:3977\n902#1,48:3978\n955#1,3:4027\n241#1:4039\n266#1,10:4040\n277#1,68:4051\n878#1:4120\n902#1,48:4121\n955#1,3:4170\n1#2:3117\n3099#3:3118\n3099#3:3125\n3099#3:3246\n3099#3:3335\n3099#3:3425\n3099#3:3497\n3099#3:3509\n3099#3:3590\n3099#3:3660\n3099#3:3923\n3099#3:4030\n3099#3:4031\n3113#3:4032\n3113#3:4033\n3112#3:4034\n3112#3:4035\n3112#3:4036\n3113#3:4037\n3112#3:4038\n3099#3:4050\n3100#3:4173\n3099#3:4174\n3099#3:4175\n3099#3:4176\n3100#3:4177\n3099#3:4178\n3100#3:4201\n3099#3:4202\n3099#3:4203\n3100#3:4204\n3099#3:4254\n3100#3:4255\n3100#3:4256\n3100#3:4274\n3100#3:4275\n351#4,9:3194\n360#4,2:3211\n369#4,4:3213\n373#4,8:3314\n351#4,9:3405\n360#4,2:3495\n369#4,4:3713\n373#4,8:3784\n369#4,4:3844\n373#4,8:3915\n206#5:3203\n207#5:3206\n206#5:3207\n207#5:3210\n57#6,2:3204\n57#6,2:3208\n57#6,2:3322\n266#7:3310\n266#7:3404\n266#7:3494\n266#7:3578\n266#7:3659\n266#7:4119\n902#8:3774\n902#8:3905\n902#8:3973\n902#8:4026\n902#8:4169\n33#9,11:4179\n33#9,11:4190\n68#10,3:4205\n42#10,8:4208\n68#10,3:4216\n42#10,8:4219\n42#10,8:4227\n68#10,3:4235\n42#10,8:4238\n42#10,8:4246\n774#11:4257\n865#11,2:4258\n2318#11,14:4260\n774#11:4276\n865#11,2:4277\n2318#11,14:4279\n774#11:4293\n865#11,2:4294\n2318#11,14:4296\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n110#1:3119,6\n110#1:3126,68\n151#1:3217,18\n151#1:3235\n151#1:3236,10\n151#1:3247,48\n151#1:3295\n151#1:3296,14\n151#1:3311,3\n191#1:3324\n191#1:3325,10\n191#1:3336,68\n222#1:3414\n222#1:3415,10\n222#1:3426,68\n353#1:3498\n353#1:3499,10\n353#1:3510,68\n411#1:3579\n411#1:3580,10\n411#1:3591,68\n687#1:3661,52\n716#1:3717,8\n716#1:3725\n716#1:3726,33\n716#1:3759\n716#1:3760,14\n716#1:3775,3\n716#1:3778,6\n752#1:3792,52\n768#1:3848,8\n768#1:3856\n768#1:3857,33\n768#1:3890\n768#1:3891,14\n768#1:3906,3\n768#1:3909,6\n801#1:3924\n801#1:3925,48\n801#1:3974,3\n991#1:3977\n991#1:3978,48\n991#1:4027,3\n1484#1:4039\n1484#1:4040,10\n1484#1:4051,68\n1532#1:4120\n1532#1:4121,48\n1532#1:4170,3\n67#1:3118\n110#1:3125\n151#1:3246\n191#1:3335\n222#1:3425\n275#1:3497\n353#1:3509\n411#1:3590\n626#1:3660\n791#1:3923\n1027#1:4030\n1076#1:4031\n1394#1:4032\n1396#1:4033\n1426#1:4034\n1436#1:4035\n1445#1:4036\n1446#1:4037\n1453#1:4038\n1484#1:4050\n1898#1:4173\n1900#1:4174\n1902#1:4175\n1915#1:4176\n1926#1:4177\n1927#1:4178\n2229#1:4201\n2242#1:4202\n2252#1:4203\n2255#1:4204\n2572#1:4254\n2574#1:4255\n2599#1:4256\n2661#1:4274\n2662#1:4275\n131#1:3194,9\n131#1:3211,2\n150#1:3213,4\n150#1:3314,8\n218#1:3405,9\n218#1:3495,2\n715#1:3713,4\n715#1:3784,8\n766#1:3844,4\n766#1:3915,8\n135#1:3203\n135#1:3206\n138#1:3207\n138#1:3210\n135#1:3204,2\n138#1:3208,2\n180#1:3322,2\n151#1:3310\n191#1:3404\n222#1:3494\n353#1:3578\n411#1:3659\n1484#1:4119\n716#1:3774\n768#1:3905\n801#1:3973\n991#1:4026\n1532#1:4169\n2131#1:4179,11\n2186#1:4190,11\n2394#1:4205,3\n2394#1:4208,8\n2449#1:4216,3\n2449#1:4219,8\n2468#1:4227,8\n2498#1:4235,3\n2498#1:4238,8\n2559#1:4246,8\n2608#1:4257\n2608#1:4258,2\n2609#1:4260,14\n2673#1:4276\n2673#1:4277,2\n2674#1:4279,14\n2714#1:4293\n2714#1:4294,2\n2715#1:4296,14\n*E\n"})
public class n<E> implements kotlinx.coroutines.channels.p<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f109195d = AtomicLongFieldUpdater.newUpdater(n.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f109196e = AtomicLongFieldUpdater.newUpdater(n.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f109197f = AtomicLongFieldUpdater.newUpdater(n.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f109198g = AtomicLongFieldUpdater.newUpdater(n.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109199h = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109200i = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109201j = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109202k = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109203l = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f109204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Function1<E, Unit> f109205b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function3<kotlinx.coroutines.selects.m<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> f109206c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#¨\u0006%"}, d2 = {"Lkotlinx/coroutines/channels/n$a;", "Lkotlinx/coroutines/channels/r;", "Lkotlinx/coroutines/a4;", "<init>", "(Lkotlinx/coroutines/channels/n;)V", "", "i", "()Z", "Lkotlinx/coroutines/channels/u;", "segment", "", "index", "", "r", "h", "(Lkotlinx/coroutines/channels/u;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "()V", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/u0;", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "next", "()Ljava/lang/Object;", "element", "k", "(Ljava/lang/Object;)Z", "l", "", "a", "Ljava/lang/Object;", "receiveResult", "Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/p;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n906#2,52:3117\n984#2,8:3173\n878#2:3181\n902#2,33:3182\n994#2:3215\n936#2,14:3216\n955#2,3:3231\n999#2,6:3234\n369#3,4:3169\n373#3,8:3240\n902#4:3230\n57#5,2:3248\n57#5,2:3251\n1#6:3250\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1619#1:3117,52\n1657#1:3173,8\n1657#1:3181\n1657#1:3182,33\n1657#1:3215\n1657#1:3216,14\n1657#1:3231,3\n1657#1:3234,6\n1655#1:3169,4\n1655#1:3240,8\n1657#1:3230\n1693#1:3248,2\n1741#1:3251,2\n*E\n"})
    private final class a implements r<E>, a4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private Object f109207a = kotlinx.coroutines.channels.o.f109270x;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.p<? super Boolean> f109208b;

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object h(u<E> uVar, int i10, long j10, Continuation<? super Boolean> continuation) throws Throwable {
            Boolean bool;
            u uVar2;
            n<E> nVar = n.this;
            kotlinx.coroutines.p<? super Boolean> pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.e(continuation));
            try {
                this.f109208b = pVarB;
            } catch (Throwable th) {
                th = th;
            }
            try {
                Object objU2 = nVar.u2(uVar, i10, j10, this);
                if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                    n.G(nVar, this, uVar, i10);
                } else {
                    kotlinx.coroutines.channels.m mVar = null;
                    if (objU2 == kotlinx.coroutines.channels.o.f109263q) {
                        if (j10 < nVar.S0()) {
                            uVar.b();
                        }
                        u uVar3 = (u) n.f109200i.get(nVar);
                        while (true) {
                            if (nVar.J()) {
                                j();
                                break;
                            }
                            long andIncrement = n.f109196e.getAndIncrement(nVar);
                            int i11 = kotlinx.coroutines.channels.o.f109248b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (uVar3.f110494c != j11) {
                                u uVarO0 = nVar.o0(j11, uVar3);
                                if (uVarO0 != null) {
                                    uVar2 = uVarO0;
                                }
                            } else {
                                uVar2 = uVar3;
                            }
                            Object objU22 = nVar.u2(uVar2, i12, andIncrement, this);
                            u uVar4 = uVar2;
                            if (objU22 == kotlinx.coroutines.channels.o.f109261o) {
                                n.G(nVar, this, uVar4, i12);
                                break;
                            }
                            if (objU22 == kotlinx.coroutines.channels.o.f109263q) {
                                if (andIncrement < nVar.S0()) {
                                    uVar4.b();
                                }
                                uVar3 = uVar4;
                            } else {
                                if (objU22 == kotlinx.coroutines.channels.o.f109262p) {
                                    throw new IllegalStateException("unexpected");
                                }
                                uVar4.b();
                                this.f109207a = objU22;
                                this.f109208b = null;
                                bool = Boolean.TRUE;
                                Function1<E, Unit> function1 = nVar.f109205b;
                                if (function1 != null) {
                                    mVar = new kotlinx.coroutines.channels.m(function1, objU22);
                                }
                            }
                        }
                    } else {
                        uVar.b();
                        this.f109207a = objU2;
                        this.f109208b = null;
                        bool = Boolean.TRUE;
                        Function1<E, Unit> function12 = nVar.f109205b;
                        if (function12 != null) {
                            mVar = new kotlinx.coroutines.channels.m(function12, objU2);
                        }
                    }
                    pVarB.M(bool, mVar);
                }
                Object objX = pVarB.x();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return objX;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                pVarB.a0();
                throw th3;
            }
        }

        private final boolean i() throws Throwable {
            this.f109207a = kotlinx.coroutines.channels.o.z();
            Throwable thX0 = n.this.x0();
            if (thX0 == null) {
                return false;
            }
            w0.o(thX0);
            throw thX0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j() {
            kotlinx.coroutines.p<? super Boolean> pVar = this.f109208b;
            Intrinsics.m(pVar);
            this.f109208b = null;
            this.f109207a = kotlinx.coroutines.channels.o.z();
            Throwable thX0 = n.this.x0();
            if (thX0 == null) {
                Result.Companion companion = Result.f107742b;
                pVar.resumeWith(Boolean.FALSE);
            } else {
                Result.Companion companion2 = Result.f107742b;
                pVar.resumeWith(ResultKt.a(thX0));
            }
        }

        @Override // kotlinx.coroutines.channels.r
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        public /* synthetic */ Object a(Continuation continuation) {
            return r.a.a(this, continuation);
        }

        @Override // kotlinx.coroutines.a4
        public void b(@qd.l u0<?> u0Var, int i10) {
            kotlinx.coroutines.p<? super Boolean> pVar = this.f109208b;
            if (pVar != null) {
                pVar.b(u0Var, i10);
            }
        }

        @Override // kotlinx.coroutines.channels.r
        @qd.m
        public Object c(@qd.l Continuation<? super Boolean> continuation) throws Throwable {
            u<E> uVarO0;
            boolean z10 = true;
            if (this.f109207a == kotlinx.coroutines.channels.o.f109270x || this.f109207a == kotlinx.coroutines.channels.o.z()) {
                n<E> nVar = n.this;
                u<E> uVar = (u) n.f109200i.get(nVar);
                while (!nVar.J()) {
                    long andIncrement = n.f109196e.getAndIncrement(nVar);
                    int i10 = kotlinx.coroutines.channels.o.f109248b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (uVar.f110494c != j10) {
                        uVarO0 = nVar.o0(j10, uVar);
                        if (uVarO0 == null) {
                            continue;
                        }
                    } else {
                        uVarO0 = uVar;
                    }
                    Object objU2 = nVar.u2(uVarO0, i11, andIncrement, null);
                    if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objU2 == kotlinx.coroutines.channels.o.f109263q) {
                        if (andIncrement < nVar.S0()) {
                            uVarO0.b();
                        }
                        uVar = uVarO0;
                    } else {
                        if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                            return h(uVarO0, i11, andIncrement, continuation);
                        }
                        uVarO0.b();
                        this.f109207a = objU2;
                    }
                }
                i();
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }

        public final boolean k(E e10) {
            kotlinx.coroutines.p<? super Boolean> pVar = this.f109208b;
            Intrinsics.m(pVar);
            this.f109208b = null;
            this.f109207a = e10;
            Boolean bool = Boolean.TRUE;
            n<E> nVar = n.this;
            Function1<E, Unit> function1 = nVar.f109205b;
            return kotlinx.coroutines.channels.o.F(pVar, bool, function1 != null ? n.f(nVar, function1, e10) : null);
        }

        public final void l() {
            kotlinx.coroutines.p<? super Boolean> pVar = this.f109208b;
            Intrinsics.m(pVar);
            this.f109208b = null;
            this.f109207a = kotlinx.coroutines.channels.o.z();
            Throwable thX0 = n.this.x0();
            if (thX0 == null) {
                Result.Companion companion = Result.f107742b;
                pVar.resumeWith(Boolean.FALSE);
            } else {
                Result.Companion companion2 = Result.f107742b;
                pVar.resumeWith(ResultKt.a(thX0));
            }
        }

        @Override // kotlinx.coroutines.channels.r
        public E next() throws Throwable {
            E e10 = (E) this.f109207a;
            if (e10 == kotlinx.coroutines.channels.o.f109270x) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f109207a = kotlinx.coroutines.channels.o.f109270x;
            if (e10 != kotlinx.coroutines.channels.o.z()) {
                return e10;
            }
            Throwable thH0 = n.this.H0();
            w0.o(thH0);
            throw thH0;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/channels/n$b;", "Lkotlinx/coroutines/a4;", "Lkotlinx/coroutines/n;", "", "cont", "<init>", "(Lkotlinx/coroutines/n;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "", "index", "", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "Lkotlinx/coroutines/n;", "a", "()Lkotlinx/coroutines/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements a4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ kotlinx.coroutines.p<Boolean> f109210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.n<Boolean> f109211b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l kotlinx.coroutines.n<? super Boolean> nVar) {
            Intrinsics.n(nVar, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f109210a = (kotlinx.coroutines.p) nVar;
            this.f109211b = nVar;
        }

        @qd.l
        public final kotlinx.coroutines.n<Boolean> a() {
            return this.f109211b;
        }

        @Override // kotlinx.coroutines.a4
        public void b(@qd.l u0<?> u0Var, int i10) {
            this.f109210a.b(u0Var, i10);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class c extends FunctionReferenceImpl implements Function3<Throwable, E, CoroutineContext, Unit> {
        c(Object obj) {
            super(3, obj, n.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void i(Throwable th, E e10, CoroutineContext coroutineContext) {
            ((n) this.receiver).q1(th, e10, coroutineContext);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Throwable th, Object obj, CoroutineContext coroutineContext) {
            i(th, obj, coroutineContext);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function3<Throwable, t<? extends E>, CoroutineContext, Unit> {
        d(Object obj) {
            super(3, obj, n.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void i(Throwable th, Object obj, CoroutineContext coroutineContext) {
            ((n) this.receiver).p1(th, obj, coroutineContext);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Throwable th, Object obj, CoroutineContext coroutineContext) {
            i(th, ((t) obj).o(), coroutineContext);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class e extends FunctionReferenceImpl implements Function3<n<?>, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f109212a = new e();

        e() {
            super(3, n.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class f extends FunctionReferenceImpl implements Function3<n<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f109213a = new f();

        f() {
            super(3, n.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(n<?> nVar, Object obj, Object obj2) throws Throwable {
            n.K(nVar, obj, obj2);
            return obj2;
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(n<?> nVar, Object obj, Object obj2) throws Throwable {
            n.K(nVar, obj, obj2);
            return obj2;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class g extends FunctionReferenceImpl implements Function3<n<?>, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f109214a = new g();

        g() {
            super(3, n.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class h extends FunctionReferenceImpl implements Function3<n<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f109215a = new h();

        h() {
            super(3, n.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(n<?> nVar, Object obj, Object obj2) {
            return nVar.F1(obj, obj2);
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(n<?> nVar, Object obj, Object obj2) {
            return nVar.F1(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class i extends FunctionReferenceImpl implements Function3<n<?>, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f109216a = new i();

        i() {
            super(3, n.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.P1(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class j extends FunctionReferenceImpl implements Function3<n<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f109217a = new j();

        j() {
            super(3, n.class, "processResultSelectReceiveOrNull", "processResultSelectReceiveOrNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(n<?> nVar, Object obj, Object obj2) {
            return nVar.G1(obj, obj2);
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(n<?> nVar, Object obj, Object obj2) {
            return nVar.G1(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class k extends FunctionReferenceImpl implements Function3<n<?>, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f109218a = new k();

        k() {
            super(3, n.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.Q1(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(n<?> nVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            nVar.Q1(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class l extends FunctionReferenceImpl implements Function3<n<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f109219a = new l();

        l() {
            super(3, n.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(n<?> nVar, Object obj, Object obj2) throws Throwable {
            n.N(nVar, obj, obj2);
            return nVar;
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(n<?> nVar, Object obj, Object obj2) throws Throwable {
            n<?> nVar2 = nVar;
            n.N(nVar2, obj, obj2);
            return nVar2;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {}, l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl", n = {}, s = {})
    static final class m<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f109220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<E> f109221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109222c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(n<E> nVar, Continuation<? super m> continuation) {
            super(continuation);
            this.f109221b = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) throws Throwable {
            this.f109220a = obj;
            this.f109222c |= Integer.MIN_VALUE;
            Object objJ1 = n.J1(this.f109221b, this);
            return objJ1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ1 : t.b(objJ1);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.n$n, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {0, 0, 0, 0}, l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"this", "segment", "index", "r"}, s = {"L$0", "L$1", "I$0", "J$0"})
    static final class C1161n extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f109226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n<E> f109228f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f109229g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1161n(n<E> nVar, Continuation<? super C1161n> continuation) {
            super(continuation);
            this.f109228f = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) throws Throwable {
            this.f109227e = obj;
            this.f109229g |= Integer.MIN_VALUE;
            Object objK1 = this.f109228f.K1(null, 0, 0L, this);
            return objK1 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK1 : t.b(objK1);
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class o implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f109230a = new o();

        public final Void d(u<E> uVar, int i10, long j10) {
            throw new IllegalStateException("unexpected");
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            d((u) obj, ((Number) obj2).intValue(), ((Number) obj3).longValue());
            throw null;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class p implements Function4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f109231a = new p();

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object H(Object obj, Object obj2, Object obj3, Object obj4) {
            d((u) obj, ((Number) obj2).intValue(), obj3, ((Number) obj4).longValue());
            throw null;
        }

        public final Void d(u<E> uVar, int i10, E e10, long j10) {
            throw new IllegalStateException("unexpected");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(int i10, @qd.m Function1<? super E, Unit> function1) {
        this.f109204a = i10;
        this.f109205b = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(y4.a("Invalid channel capacity: ", i10, ", should be >=0").toString());
        }
        this.bufferEnd$volatile = kotlinx.coroutines.channels.o.E(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = f109197f.get(this);
        u uVar = new u(0L, null, this, 3);
        this.sendSegment$volatile = uVar;
        this.receiveSegment$volatile = uVar;
        if (h1()) {
            uVar = kotlinx.coroutines.channels.o.f109247a;
            Intrinsics.n(uVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = uVar;
        this.f109206c = function1 != 0 ? new Function3() { // from class: kotlinx.coroutines.channels.l
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return n.b(this.f109190a, (kotlinx.coroutines.selects.m) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = kotlinx.coroutines.channels.o.A;
    }

    private final /* synthetic */ long A0() {
        return this.completedExpandBuffersAndPauseFlag$volatile;
    }

    private static final Function3 A1(n nVar, kotlinx.coroutines.selects.m mVar, Object obj, Object obj2) {
        return new kotlinx.coroutines.channels.k(obj2, nVar, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B1(Object obj, n nVar, kotlinx.coroutines.selects.m mVar, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != kotlinx.coroutines.channels.o.z()) {
            kotlinx.coroutines.internal.p0.a(nVar.f109205b, obj, mVar.getContext());
        }
        return Unit.f107790a;
    }

    public static /* synthetic */ void C0() {
    }

    private final void C1(a4 a4Var, u<E> uVar, int i10) {
        a4Var.b(uVar, i10);
    }

    public static /* synthetic */ void D0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D1(a4 a4Var, u<E> uVar, int i10) {
        a4Var.b(uVar, i10 + kotlinx.coroutines.channels.o.f109248b);
    }

    public static /* synthetic */ void E0() {
    }

    private final Object E1(Object obj, Object obj2) throws Throwable {
        if (obj2 != kotlinx.coroutines.channels.o.z()) {
            return obj2;
        }
        throw H0();
    }

    public static /* synthetic */ void F0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object F1(Object obj, Object obj2) {
        if (obj2 == kotlinx.coroutines.channels.o.z()) {
            t.b bVar = t.f109294b;
            Throwable thX0 = x0();
            bVar.getClass();
            obj2 = new t.a(thX0);
        } else {
            t.f109294b.getClass();
        }
        return t.b(obj2);
    }

    public static final void G(n nVar, a4 a4Var, u uVar, int i10) {
        nVar.getClass();
        a4Var.b(uVar, i10);
    }

    private static /* synthetic */ void G0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object G1(Object obj, Object obj2) throws Throwable {
        if (obj2 != kotlinx.coroutines.channels.o.z()) {
            return obj2;
        }
        if (x0() == null) {
            return null;
        }
        throw H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable H0() {
        Throwable thX0 = x0();
        return thX0 == null ? new ClosedReceiveChannelException("Channel was closed") : thX0;
    }

    private final Object H1(Object obj, Object obj2) throws Throwable {
        if (obj2 != kotlinx.coroutines.channels.o.z()) {
            return this;
        }
        throw N0();
    }

    private final /* synthetic */ Object I0() {
        return this.receiveSegment$volatile;
    }

    static /* synthetic */ <E> Object I1(n<E> nVar, Continuation<? super E> continuation) throws Throwable {
        u<E> uVar;
        u<E> uVar2 = (u) f109200i.get(nVar);
        while (!nVar.J()) {
            long andIncrement = f109196e.getAndIncrement(nVar);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (uVar2.f110494c != j10) {
                u<E> uVarO0 = nVar.o0(j10, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                }
            } else {
                uVar = uVar2;
            }
            n<E> nVar2 = nVar;
            Object objU2 = nVar2.u2(uVar, i11, andIncrement, null);
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                throw new IllegalStateException("unexpected");
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    return nVar2.O1(uVar, i11, andIncrement, continuation);
                }
                uVar.b();
                return objU2;
            }
            if (andIncrement < nVar2.S0()) {
                uVar.b();
            }
            nVar = nVar2;
            uVar2 = uVar;
        }
        Throwable thH0 = nVar.H0();
        w0.o(thH0);
        throw thH0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <E> Object J1(n<E> nVar, Continuation<? super t<? extends E>> continuation) throws Throwable {
        m mVar;
        u<E> uVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i10 = mVar.f109222c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f109222c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(nVar, continuation);
            }
        }
        m mVar2 = mVar;
        Object obj = mVar2.f109220a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = mVar2.f109222c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return ((t) obj).o();
        }
        ResultKt.n(obj);
        u<E> uVar2 = (u) f109200i.get(nVar);
        while (!nVar.J()) {
            long andIncrement = f109196e.getAndIncrement(nVar);
            int i12 = kotlinx.coroutines.channels.o.f109248b;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (uVar2.f110494c != j10) {
                u<E> uVarO0 = nVar.o0(j10, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                }
            } else {
                uVar = uVar2;
            }
            n<E> nVar2 = nVar;
            Object objU2 = nVar2.u2(uVar, i13, andIncrement, null);
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                throw new IllegalStateException("unexpected");
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    mVar2.f109222c = 1;
                    Object objK1 = nVar2.K1(uVar, i13, andIncrement, mVar2);
                    return objK1 == coroutineSingletons ? coroutineSingletons : objK1;
                }
                uVar.b();
                t.f109294b.getClass();
                return objU2;
            }
            if (andIncrement < nVar2.S0()) {
                uVar.b();
            }
            nVar = nVar2;
            uVar2 = uVar;
        }
        t.b bVar = t.f109294b;
        Throwable thX0 = nVar.x0();
        bVar.getClass();
        return new t.a(thX0);
    }

    public static final /* synthetic */ Object K(n nVar, Object obj, Object obj2) throws Throwable {
        nVar.E1(obj, obj2);
        return obj2;
    }

    private final /* synthetic */ long K0() {
        return this.receivers$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object K1(u<E> uVar, int i10, long j10, Continuation<? super t<? extends E>> continuation) throws Throwable {
        C1161n c1161n;
        t tVarB;
        u<E> uVar2;
        if (continuation instanceof C1161n) {
            c1161n = (C1161n) continuation;
            int i11 = c1161n.f109229g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1161n.f109229g = i11 - Integer.MIN_VALUE;
            } else {
                c1161n = new C1161n(this, continuation);
            }
        }
        Object objX = c1161n.f109227e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c1161n.f109229g;
        if (i12 == 0) {
            ResultKt.n(objX);
            c1161n.f109223a = this;
            c1161n.f109224b = uVar;
            c1161n.f109225c = i10;
            c1161n.f109226d = j10;
            c1161n.f109229g = 1;
            kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.e(c1161n));
            try {
                k0 k0Var = new k0(pVarB);
                Object objU2 = u2(uVar, i10, j10, k0Var);
                if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                    k0Var.b(uVar, i10);
                } else {
                    d dVar = null;
                    if (objU2 == kotlinx.coroutines.channels.o.f109263q) {
                        if (j10 < S0()) {
                            uVar.b();
                        }
                        u<E> uVar3 = (u) f109200i.get(this);
                        while (true) {
                            if (J()) {
                                s1(pVarB);
                                break;
                            }
                            long andIncrement = f109196e.getAndIncrement(this);
                            long j11 = kotlinx.coroutines.channels.o.f109248b;
                            long j12 = andIncrement / j11;
                            int i13 = (int) (andIncrement % j11);
                            if (uVar3.f110494c != j12) {
                                u<E> uVarO0 = o0(j12, uVar3);
                                if (uVarO0 != null) {
                                    uVar2 = uVarO0;
                                }
                            } else {
                                uVar2 = uVar3;
                            }
                            Object objU22 = u2(uVar2, i13, andIncrement, k0Var);
                            u<E> uVar4 = uVar2;
                            if (objU22 == kotlinx.coroutines.channels.o.f109261o) {
                                k0Var.b(uVar4, i13);
                                break;
                            }
                            if (objU22 == kotlinx.coroutines.channels.o.f109263q) {
                                if (andIncrement < S0()) {
                                    uVar4.b();
                                }
                                uVar3 = uVar4;
                            } else {
                                if (objU22 == kotlinx.coroutines.channels.o.f109262p) {
                                    throw new IllegalStateException("unexpected");
                                }
                                uVar4.b();
                                t.f109294b.getClass();
                                tVarB = t.b(objU22);
                                if (this.f109205b != null) {
                                    dVar = new d(this);
                                }
                            }
                        }
                    } else {
                        uVar.b();
                        t.f109294b.getClass();
                        tVarB = t.b(objU2);
                        if (this.f109205b != null) {
                            dVar = new d(this);
                        }
                    }
                    pVarB.M(tVarB, dVar);
                }
                objX = pVarB.x();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objX == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                pVarB.a0();
                throw th;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objX);
        }
        return ((t) objX).o();
    }

    private final <R> R L1(Object obj, Function1<? super E, ? extends R> function1, Function3<? super u<E>, ? super Integer, ? super Long, ? extends R> function3, Function0<? extends R> function0, Function3<? super u<E>, ? super Integer, ? super Long, ? extends R> function32) {
        u<E> uVar;
        n<E> nVar;
        Object obj2;
        int i10;
        u<E> uVar2 = (u) f109200i.get(this);
        while (!J()) {
            long andIncrement = f109196e.getAndIncrement(this);
            long j10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = andIncrement / j10;
            int i11 = (int) (andIncrement % j10);
            if (uVar2.f110494c != j11) {
                u<E> uVarO0 = o0(j11, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                    obj2 = obj;
                    i10 = i11;
                    nVar = this;
                }
            } else {
                uVar = uVar2;
                nVar = this;
                obj2 = obj;
                i10 = i11;
            }
            Object objU2 = nVar.u2(uVar, i10, andIncrement, obj2);
            uVar2 = uVar;
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                a4 a4Var = obj2 instanceof a4 ? (a4) obj2 : null;
                if (a4Var != null) {
                    a4Var.b(uVar2, i10);
                }
                return (R) function3.r(uVar2, Integer.valueOf(i10), Long.valueOf(andIncrement));
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    return (R) function32.r(uVar2, Integer.valueOf(i10), Long.valueOf(andIncrement));
                }
                uVar2.b();
                return (R) function1.invoke(objU2);
            }
            if (andIncrement < S0()) {
                uVar2.b();
            }
            obj = obj2;
        }
        return (R) function0.invoke();
    }

    static Object M1(n nVar, Object obj, Function1 function1, Function3 function3, Function0 function0, Function3 function32, int i10, Object obj2) {
        u<E> uVar;
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: receiveImpl");
        }
        if ((i10 & 16) != 0) {
            function32 = o.f109230a;
        }
        u<E> uVar2 = (u) f109200i.get(nVar);
        while (!nVar.J()) {
            long andIncrement = f109196e.getAndIncrement(nVar);
            long j10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = andIncrement / j10;
            int i11 = (int) (andIncrement % j10);
            if (uVar2.f110494c != j11) {
                u<E> uVarO0 = nVar.o0(j11, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                }
            } else {
                uVar = uVar2;
            }
            n nVar2 = nVar;
            Object obj3 = obj;
            Object objU2 = nVar2.u2(uVar, i11, andIncrement, obj3);
            uVar2 = uVar;
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                a4 a4Var = obj3 instanceof a4 ? (a4) obj3 : null;
                if (a4Var != null) {
                    a4Var.b(uVar2, i11);
                }
                return function3.r(uVar2, Integer.valueOf(i11), Long.valueOf(andIncrement));
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    return function32.r(uVar2, Integer.valueOf(i11), Long.valueOf(andIncrement));
                }
                uVar2.b();
                return function1.invoke(objU2);
            }
            if (andIncrement < nVar2.S0()) {
                uVar2.b();
            }
            nVar = nVar2;
            obj = obj3;
        }
        return function0.invoke();
    }

    public static final /* synthetic */ Object N(n nVar, Object obj, Object obj2) throws Throwable {
        nVar.H1(obj, obj2);
        return nVar;
    }

    private final void N1(u<E> uVar, int i10, long j10, a4 a4Var, Function1<? super E, Unit> function1, Function0<Unit> function0) {
        u<E> uVar2;
        Object objU2 = u2(uVar, i10, j10, a4Var);
        n<E> nVar = this;
        if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
            a4Var.b(uVar, i10);
            return;
        }
        if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
            uVar.b();
            function1.invoke(objU2);
            return;
        }
        if (j10 < S0()) {
            uVar.b();
        }
        u<E> uVar3 = (u) f109200i.get(this);
        while (!J()) {
            long andIncrement = f109196e.getAndIncrement(this);
            long j11 = kotlinx.coroutines.channels.o.f109248b;
            long j12 = andIncrement / j11;
            int i11 = (int) (andIncrement % j11);
            if (uVar3.f110494c != j12) {
                u<E> uVarO0 = o0(j12, uVar3);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar2 = uVarO0;
                }
            } else {
                uVar2 = uVar3;
            }
            Object objU22 = nVar.u2(uVar2, i11, andIncrement, a4Var);
            uVar3 = uVar2;
            if (objU22 == kotlinx.coroutines.channels.o.f109261o) {
                a4 a4Var2 = a4Var != null ? a4Var : null;
                if (a4Var2 != null) {
                    a4Var2.b(uVar3, i11);
                }
                Unit unit = Unit.f107790a;
                return;
            }
            if (objU22 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU22 == kotlinx.coroutines.channels.o.f109262p) {
                    throw new IllegalStateException("unexpected");
                }
                uVar3.b();
                function1.invoke(objU22);
                return;
            }
            if (andIncrement < S0()) {
                uVar3.b();
            }
            nVar = this;
        }
        function0.invoke();
    }

    private final /* synthetic */ Object O0() {
        return this.sendSegment$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object O1(u<E> uVar, int i10, long j10, Continuation<? super E> continuation) {
        u<E> uVar2;
        kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.e(continuation));
        try {
            Object objU2 = u2(uVar, i10, j10, pVarB);
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                pVarB.b(uVar, i10);
            } else {
                c cVar = null;
                if (objU2 == kotlinx.coroutines.channels.o.f109263q) {
                    if (j10 < S0()) {
                        uVar.b();
                    }
                    u<E> uVar3 = (u) f109200i.get(this);
                    while (true) {
                        if (J()) {
                            t1(pVarB);
                            break;
                        }
                        long andIncrement = f109196e.getAndIncrement(this);
                        long j11 = kotlinx.coroutines.channels.o.f109248b;
                        long j12 = andIncrement / j11;
                        int i11 = (int) (andIncrement % j11);
                        if (uVar3.f110494c != j12) {
                            u<E> uVarO0 = o0(j12, uVar3);
                            if (uVarO0 != null) {
                                uVar2 = uVarO0;
                            }
                        } else {
                            uVar2 = uVar3;
                        }
                        objU2 = u2(uVar2, i11, andIncrement, pVarB);
                        u<E> uVar4 = uVar2;
                        if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                            pVarB.b(uVar4, i11);
                            break;
                        }
                        if (objU2 == kotlinx.coroutines.channels.o.f109263q) {
                            if (andIncrement < S0()) {
                                uVar4.b();
                            }
                            uVar3 = uVar4;
                        } else {
                            if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                                throw new IllegalStateException("unexpected");
                            }
                            uVar4.b();
                            if (this.f109205b != null) {
                                cVar = new c(this);
                            }
                        }
                    }
                } else {
                    uVar.b();
                    if (this.f109205b != null) {
                        cVar = new c(this);
                    }
                }
                pVarB.M(objU2, cVar);
            }
            Object objX = pVarB.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P1(kotlinx.coroutines.selects.m<?> mVar, Object obj) {
        u<E> uVar;
        n<E> nVar;
        kotlinx.coroutines.selects.m<?> mVar2;
        int i10;
        u<E> uVar2 = (u) f109200i.get(this);
        while (!J()) {
            long andIncrement = f109196e.getAndIncrement(this);
            long j10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = andIncrement / j10;
            int i11 = (int) (andIncrement % j10);
            if (uVar2.f110494c != j11) {
                u<E> uVarO0 = o0(j11, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                    mVar2 = mVar;
                    i10 = i11;
                    nVar = this;
                }
            } else {
                uVar = uVar2;
                nVar = this;
                mVar2 = mVar;
                i10 = i11;
            }
            Object objU2 = nVar.u2(uVar, i10, andIncrement, mVar2);
            uVar2 = uVar;
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                a4 a4Var = mVar2 instanceof a4 ? (a4) mVar2 : null;
                if (a4Var != null) {
                    a4Var.b(uVar2, i10);
                    return;
                }
                return;
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    throw new IllegalStateException("unexpected");
                }
                uVar2.b();
                mVar2.f(objU2);
                return;
            }
            if (andIncrement < S0()) {
                uVar2.b();
            }
            mVar = mVar2;
        }
        u1(mVar);
    }

    private final /* synthetic */ long Q0() {
        return this.sendersAndCloseStatus$volatile;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b7, code lost:
    
        r12 = (kotlinx.coroutines.channels.u) r12.h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void R1(u<E> uVar) {
        Function1<E, Unit> function1 = this.f109205b;
        UndeliveredElementException undeliveredElementExceptionB = null;
        Object objC = kotlinx.coroutines.internal.v.c(null, 1, null);
        loop0: do {
            int i10 = kotlinx.coroutines.channels.o.f109248b - 1;
            while (true) {
                if (-1 >= i10) {
                    break;
                }
                long j10 = (uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b)) + ((long) i10);
                while (true) {
                    Object objJ = uVar.J(i10);
                    if (objJ == kotlinx.coroutines.channels.o.f109257k) {
                        break loop0;
                    }
                    if (objJ != kotlinx.coroutines.channels.o.f109252f) {
                        if (objJ != kotlinx.coroutines.channels.o.f109253g && objJ != null) {
                            if (!(objJ instanceof a4) && !(objJ instanceof p0)) {
                                if (objJ != kotlinx.coroutines.channels.o.f109255i && objJ != kotlinx.coroutines.channels.o.f109254h) {
                                    if (objJ != kotlinx.coroutines.channels.o.f109255i) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < f109196e.get(this)) {
                                    break loop0;
                                }
                                a4 a4Var = objJ instanceof p0 ? ((p0) objJ).f109289a : (a4) objJ;
                                if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                                    if (function1 != null) {
                                        undeliveredElementExceptionB = kotlinx.coroutines.internal.p0.b(function1, uVar.I(i10), undeliveredElementExceptionB);
                                    }
                                    objC = kotlinx.coroutines.internal.v.h(objC, a4Var);
                                    uVar.E(i10);
                                    uVar.A();
                                }
                            }
                        } else {
                            if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                                uVar.A();
                                break;
                            }
                        }
                    } else {
                        if (j10 < f109196e.get(this)) {
                            break loop0;
                        }
                        if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                            if (function1 != null) {
                                undeliveredElementExceptionB = kotlinx.coroutines.internal.p0.b(function1, uVar.I(i10), undeliveredElementExceptionB);
                            }
                            uVar.E(i10);
                            uVar.A();
                        }
                    }
                }
                i10--;
            }
        } while (uVar != null);
        if (objC != null) {
            if (objC instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objC;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    U1((a4) arrayList.get(size), false);
                }
            } else {
                U1((a4) objC, false);
            }
        }
        if (undeliveredElementExceptionB != null) {
            throw undeliveredElementExceptionB;
        }
    }

    private final void S1(a4 a4Var) {
        U1(a4Var, true);
    }

    private final /* synthetic */ Object T0() {
        return this._closeCause$volatile;
    }

    private final void T1(a4 a4Var) {
        U1(a4Var, false);
    }

    private final void U1(a4 a4Var, boolean z10) {
        if (a4Var instanceof b) {
            kotlinx.coroutines.n<Boolean> nVarA = ((b) a4Var).a();
            Result.Companion companion = Result.f107742b;
            nVarA.resumeWith(Boolean.FALSE);
            return;
        }
        if (a4Var instanceof kotlinx.coroutines.n) {
            Continuation continuation = (Continuation) a4Var;
            Result.Companion companion2 = Result.f107742b;
            continuation.resumeWith(ResultKt.a(z10 ? H0() : N0()));
            return;
        }
        if (a4Var instanceof k0) {
            kotlinx.coroutines.p<t<? extends E>> pVar = ((k0) a4Var).f109189a;
            Result.Companion companion3 = Result.f107742b;
            t.b bVar = t.f109294b;
            Throwable thX0 = x0();
            bVar.getClass();
            pVar.resumeWith(t.b(new t.a(thX0)));
            return;
        }
        if (a4Var instanceof a) {
            ((a) a4Var).l();
        } else if (a4Var instanceof kotlinx.coroutines.selects.m) {
            ((kotlinx.coroutines.selects.m) a4Var).i(this, kotlinx.coroutines.channels.o.z());
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + a4Var).toString());
        }
    }

    private final Function3<Throwable, Object, CoroutineContext, Unit> V(Function1<? super E, Unit> function1, E e10) {
        return new kotlinx.coroutines.channels.m(function1, e10);
    }

    static <E> Object V1(n<E> nVar, E e10, Continuation<? super Unit> continuation) {
        u<E> uVar;
        u<E> uVar2 = (u) f109199h.get(nVar);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(nVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zA1 = nVar.a1(andIncrement, false);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (uVar2.f110494c != j11) {
                u<E> uVarP0 = nVar.p0(j11, uVar2);
                if (uVarP0 != null) {
                    uVar = uVarP0;
                } else if (zA1) {
                    Object objW1 = nVar.w1(e10, continuation);
                    if (objW1 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return objW1;
                    }
                }
            } else {
                uVar = uVar2;
            }
            n<E> nVar2 = nVar;
            E e11 = e10;
            int iW2 = nVar2.w2(uVar, i11, e11, j10, null, zA1);
            if (iW2 == 0) {
                uVar.b();
                break;
            }
            if (iW2 == 1) {
                break;
            }
            if (iW2 != 2) {
                if (iW2 == 3) {
                    Object objB2 = nVar2.b2(uVar, i11, e11, j10, continuation);
                    if (objB2 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return objB2;
                    }
                } else if (iW2 != 4) {
                    if (iW2 == 5) {
                        uVar.b();
                    }
                    nVar = nVar2;
                    uVar2 = uVar;
                    e10 = e11;
                } else {
                    if (j10 < f109196e.get(nVar2)) {
                        uVar.b();
                    }
                    Object objW12 = nVar2.w1(e11, continuation);
                    if (objW12 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return objW12;
                    }
                }
            } else if (zA1) {
                uVar.A();
                Object objW13 = nVar2.w1(e11, continuation);
                if (objW13 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objW13;
                }
            }
        }
        return Unit.f107790a;
    }

    private final KFunction<Unit> W(Function1<? super E, Unit> function1) {
        return new c(this);
    }

    private final void W0(long j10) {
        if ((f109198g.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f109198g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void X0(n nVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        nVar.W0(j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        r0.resumeWith(java.lang.Boolean.TRUE);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <E> Object X1(n<E> nVar, E e10, Continuation<? super Boolean> continuation) {
        u<E> uVarP0;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        if (nVar.f109205b != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        b bVar = new b(pVar);
        u<E> uVar = (u) f109199h.get(nVar);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(nVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zA1 = nVar.a1(andIncrement, false);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (uVar.f110494c != j11) {
                uVarP0 = nVar.p0(j11, uVar);
                if (uVarP0 == null) {
                    if (zA1) {
                        Result.Companion companion = Result.f107742b;
                        break;
                    }
                }
            } else {
                uVarP0 = uVar;
            }
            E e11 = e10;
            n<E> nVar2 = nVar;
            int iW2 = nVar2.w2(uVarP0, i11, e11, j10, bVar, zA1);
            uVar = uVarP0;
            if (iW2 == 0) {
                uVar.b();
                Result.Companion companion2 = Result.f107742b;
                break;
            }
            if (iW2 == 1) {
                Result.Companion companion3 = Result.f107742b;
                break;
            }
            if (iW2 != 2) {
                if (iW2 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iW2 != 4) {
                    if (iW2 == 5) {
                        uVar.b();
                    }
                    nVar = nVar2;
                    e10 = e11;
                } else {
                    if (j10 < f109196e.get(nVar2)) {
                        uVar.b();
                    }
                    Result.Companion companion4 = Result.f107742b;
                }
            } else if (zA1) {
                uVar.A();
                Result.Companion companion5 = Result.f107742b;
            } else {
                nVar2.D1(bVar, uVar, i11);
            }
        }
        pVar.resumeWith(Boolean.FALSE);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    private static final Unit Y(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        kotlinx.coroutines.internal.p0.a(function1, obj, coroutineContext);
        return Unit.f107790a;
    }

    private final void Y0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109203l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, obj == null ? kotlinx.coroutines.channels.o.f109271y : kotlinx.coroutines.channels.o.f109272z));
        if (obj == null) {
            return;
        }
        TypeIntrinsics.q(obj, 1);
        ((Function1) obj).invoke(x0());
    }

    private final <R> R Y1(E e10, Object obj, Function0<? extends R> function0, Function2<? super u<E>, ? super Integer, ? extends R> function2, Function0<? extends R> function02, Function4<? super u<E>, ? super Integer, ? super E, ? super Long, ? extends R> function4) {
        n<E> nVar;
        E e11;
        Object obj2;
        u<E> uVar = (u) f109199h.get(this);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(this);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zA1 = a1(andIncrement, false);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (uVar.f110494c != j11) {
                u<E> uVarP0 = p0(j11, uVar);
                if (uVarP0 != null) {
                    uVar = uVarP0;
                    nVar = this;
                    obj2 = obj;
                    e11 = e10;
                } else if (zA1) {
                    return (R) function02.invoke();
                }
            } else {
                nVar = this;
                e11 = e10;
                obj2 = obj;
            }
            int iW2 = nVar.w2(uVar, i11, e11, j10, obj2, zA1);
            if (iW2 == 0) {
                uVar.b();
                return (R) function0.invoke();
            }
            if (iW2 == 1) {
                return (R) function0.invoke();
            }
            if (iW2 == 2) {
                if (zA1) {
                    uVar.A();
                    return (R) function02.invoke();
                }
                a4 a4Var = obj instanceof a4 ? (a4) obj : null;
                if (a4Var != null) {
                    D1(a4Var, uVar, i11);
                }
                return (R) function2.invoke(uVar, Integer.valueOf(i11));
            }
            if (iW2 == 3) {
                return (R) function4.H(uVar, Integer.valueOf(i11), e10, Long.valueOf(j10));
            }
            if (iW2 == 4) {
                if (j10 < f109196e.get(this)) {
                    uVar.b();
                }
                return (R) function02.invoke();
            }
            if (iW2 == 5) {
                uVar.b();
            }
        }
    }

    private final KFunction<Unit> Z(Function1<? super E, Unit> function1) {
        return new d(this);
    }

    private final boolean Z0(u<E> uVar, int i10, long j10) {
        Object objJ;
        do {
            objJ = uVar.J(i10);
            if (objJ != null && objJ != kotlinx.coroutines.channels.o.f109253g) {
                if (objJ == kotlinx.coroutines.channels.o.f109252f) {
                    return true;
                }
                if (objJ == kotlinx.coroutines.channels.o.f109258l || objJ == kotlinx.coroutines.channels.o.z() || objJ == kotlinx.coroutines.channels.o.f109257k || objJ == kotlinx.coroutines.channels.o.f109256j) {
                    return false;
                }
                if (objJ == kotlinx.coroutines.channels.o.f109255i) {
                    return true;
                }
                return objJ != kotlinx.coroutines.channels.o.f109254h && j10 == f109196e.get(this);
            }
        } while (!uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109256j));
        m0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object Z1(n nVar, Object obj, Object obj2, Function0 function0, Function2 function2, Function0 function02, Function4 function4, int i10, Object obj3) {
        n nVar2;
        Object obj4;
        Object obj5;
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendImpl");
        }
        Function4 function42 = (i10 & 32) != 0 ? p.f109231a : function4;
        u<E> uVar = (u) f109199h.get(nVar);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(nVar);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zA1 = nVar.a1(andIncrement, false);
            int i11 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i11);
            int i12 = (int) (j10 % ((long) i11));
            if (uVar.f110494c != j11) {
                u<E> uVarP0 = nVar.p0(j11, uVar);
                if (uVarP0 != null) {
                    uVar = uVarP0;
                    nVar2 = nVar;
                    obj5 = obj2;
                    obj4 = obj;
                } else if (zA1) {
                    return function02.invoke();
                }
            } else {
                nVar2 = nVar;
                obj4 = obj;
                obj5 = obj2;
            }
            int iW2 = nVar2.w2(uVar, i12, obj4, j10, obj5, zA1);
            if (iW2 == 0) {
                uVar.b();
                return function0.invoke();
            }
            if (iW2 == 1) {
                return function0.invoke();
            }
            if (iW2 == 2) {
                if (zA1) {
                    uVar.A();
                    return function02.invoke();
                }
                a4 a4Var = obj2 instanceof a4 ? (a4) obj2 : null;
                if (a4Var != null) {
                    nVar.D1(a4Var, uVar, i12);
                }
                return function2.invoke(uVar, Integer.valueOf(i12));
            }
            if (iW2 == 3) {
                return function42.H(uVar, Integer.valueOf(i12), obj, Long.valueOf(j10));
            }
            if (iW2 == 4) {
                if (j10 < f109196e.get(nVar)) {
                    uVar.b();
                }
                return function02.invoke();
            }
            if (iW2 == 5) {
                uVar.b();
            }
        }
    }

    private final boolean a0(long j10) {
        return j10 < f109197f.get(this) || j10 < f109196e.get(this) + ((long) this.f109204a);
    }

    private final boolean a1(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            h0(j10 & 1152921504606846975L);
            return (z10 && V0()) ? false : true;
        }
        if (i10 != 3) {
            throw new IllegalStateException(android.support.v4.media.a.a("unexpected close status: ", i10).toString());
        }
        g0(j10 & 1152921504606846975L);
        return true;
    }

    private final void a2(u<E> uVar, int i10, E e10, long j10, a4 a4Var, Function0<Unit> function0, Function0<Unit> function02) {
        n<E> nVar;
        E e11;
        a4 a4Var2;
        Object objInvoke;
        int iW2 = w2(uVar, i10, e10, j10, a4Var, false);
        if (iW2 == 0) {
            uVar.b();
            function0.invoke();
            return;
        }
        if (iW2 == 1) {
            function0.invoke();
            return;
        }
        if (iW2 == 2) {
            D1(a4Var, uVar, i10);
            return;
        }
        if (iW2 == 4) {
            if (j10 < f109196e.get(this)) {
                uVar.b();
            }
            function02.invoke();
            return;
        }
        String str = "unexpected";
        if (iW2 != 5) {
            throw new IllegalStateException("unexpected");
        }
        uVar.b();
        u<E> uVar2 = (u) f109199h.get(this);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(this);
            long j11 = 1152921504606846975L & andIncrement;
            boolean zA1 = a1(andIncrement, false);
            int i11 = kotlinx.coroutines.channels.o.f109248b;
            long j12 = j11 / ((long) i11);
            int i12 = (int) (j11 % ((long) i11));
            String str2 = str;
            if (uVar2.f110494c != j12) {
                u<E> uVarP0 = p0(j12, uVar2);
                if (uVarP0 != null) {
                    uVar2 = uVarP0;
                    nVar = this;
                    a4Var2 = a4Var;
                    e11 = e10;
                } else {
                    if (zA1) {
                        objInvoke = function02.invoke();
                        break;
                    }
                    str = str2;
                }
            } else {
                nVar = this;
                e11 = e10;
                a4Var2 = a4Var;
            }
            int iW22 = nVar.w2(uVar2, i12, e11, j11, a4Var2, zA1);
            if (iW22 == 0) {
                uVar2.b();
                objInvoke = function0.invoke();
                break;
            }
            if (iW22 == 1) {
                objInvoke = function0.invoke();
                break;
            }
            if (iW22 != 2) {
                if (iW22 == 3) {
                    throw new IllegalStateException(str2);
                }
                if (iW22 != 4) {
                    if (iW22 == 5) {
                        uVar2.b();
                    }
                    str = str2;
                } else {
                    if (j11 < f109196e.get(this)) {
                        uVar2.b();
                    }
                    objInvoke = function02.invoke();
                }
            } else if (zA1) {
                uVar2.A();
                objInvoke = function02.invoke();
            } else {
                a4 a4Var3 = a4Var2 != null ? a4Var2 : null;
                if (a4Var3 != null) {
                    D1(a4Var3, uVar2, i12);
                }
                objInvoke = Unit.f107790a;
            }
        }
    }

    public static Function3 b(n nVar, kotlinx.coroutines.selects.m mVar, Object obj, Object obj2) {
        return new kotlinx.coroutines.channels.k(obj2, nVar, mVar);
    }

    @a2
    public static /* synthetic */ void b1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b2(u<E> uVar, int i10, E e10, long j10, Continuation<? super Unit> continuation) {
        Unit unit;
        u<E> uVarP0;
        kotlinx.coroutines.p pVarB = kotlinx.coroutines.r.b(IntrinsicsKt.e(continuation));
        try {
            int iW2 = w2(uVar, i10, e10, j10, pVarB, false);
            if (iW2 == 0) {
                uVar.b();
                Result.Companion companion = Result.f107742b;
                unit = Unit.f107790a;
            } else {
                if (iW2 != 1) {
                    if (iW2 != 2) {
                        if (iW2 != 4) {
                            String str = "unexpected";
                            if (iW2 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            uVar.b();
                            u<E> uVar2 = (u) f109199h.get(this);
                            while (true) {
                                long andIncrement = f109195d.getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zA1 = a1(andIncrement, false);
                                int i11 = kotlinx.coroutines.channels.o.f109248b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                String str2 = str;
                                if (uVar2.f110494c != j12) {
                                    uVarP0 = p0(j12, uVar2);
                                    if (uVarP0 == null) {
                                        if (zA1) {
                                            break;
                                        }
                                        str = str2;
                                    }
                                } else {
                                    uVarP0 = uVar2;
                                }
                                int iW22 = w2(uVarP0, i12, e10, j11, pVarB, zA1);
                                if (iW22 == 0) {
                                    uVarP0.b();
                                    Result.Companion companion2 = Result.f107742b;
                                    unit = Unit.f107790a;
                                    break;
                                }
                                if (iW22 == 1) {
                                    Result.Companion companion3 = Result.f107742b;
                                    unit = Unit.f107790a;
                                    break;
                                }
                                if (iW22 != 2) {
                                    if (iW22 == 3) {
                                        throw new IllegalStateException(str2);
                                    }
                                    if (iW22 != 4) {
                                        if (iW22 == 5) {
                                            uVarP0.b();
                                        }
                                        str = str2;
                                        uVar2 = uVarP0;
                                    } else if (j11 < f109196e.get(this)) {
                                        uVarP0.b();
                                    }
                                } else if (zA1) {
                                    uVarP0.A();
                                } else {
                                    D1(pVarB, uVarP0, i12);
                                }
                            }
                        } else if (j10 < f109196e.get(this)) {
                            uVar.b();
                        }
                        x1(e10, pVarB);
                    } else {
                        D1(pVarB, uVar, i10);
                    }
                    Object objX = pVarB.x();
                    return objX != CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
                }
                Result.Companion companion4 = Result.f107742b;
                unit = Unit.f107790a;
            }
            pVarB.resumeWith(unit);
            Object objX2 = pVarB.x();
            if (objX2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
            }
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c0(u<E> uVar, long j10) {
        Object objC = kotlinx.coroutines.internal.v.c(null, 1, null);
        loop0: while (uVar != null) {
            for (int i10 = kotlinx.coroutines.channels.o.f109248b - 1; -1 < i10; i10--) {
                if ((uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objJ = uVar.J(i10);
                    if (objJ != null && objJ != kotlinx.coroutines.channels.o.f109253g) {
                        if (!(objJ instanceof p0)) {
                            if (!(objJ instanceof a4)) {
                                break;
                            }
                            if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                                objC = kotlinx.coroutines.internal.v.h(objC, objJ);
                                uVar.K(i10, true);
                                break;
                            }
                        } else {
                            if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                                objC = kotlinx.coroutines.internal.v.h(objC, ((p0) objJ).f109289a);
                                uVar.K(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                            uVar.A();
                            break;
                        }
                    }
                }
            }
            uVar = (u) uVar.h();
        }
        if (objC != null) {
            if (!(objC instanceof ArrayList)) {
                U1((a4) objC, true);
                return;
            }
            ArrayList arrayList = (ArrayList) objC;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                U1((a4) arrayList.get(size), true);
            }
        }
    }

    private final boolean c1(long j10) {
        return a1(j10, true);
    }

    private final /* synthetic */ void c2(long j10) {
        this.bufferEnd$volatile = j10;
    }

    @a2
    public static /* synthetic */ void d1() {
    }

    private final /* synthetic */ void d2(Object obj) {
        this.bufferEndSegment$volatile = obj;
    }

    public static Unit e(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        kotlinx.coroutines.internal.p0.a(function1, obj, coroutineContext);
        return Unit.f107790a;
    }

    private final u<E> e0() {
        Object obj = f109201j.get(this);
        u uVar = (u) f109199h.get(this);
        if (uVar.f110494c > ((u) obj).f110494c) {
            obj = uVar;
        }
        u uVar2 = (u) f109200i.get(this);
        if (uVar2.f110494c > ((u) obj).f110494c) {
            obj = uVar2;
        }
        return (u) kotlinx.coroutines.internal.e.d((kotlinx.coroutines.internal.f) obj);
    }

    private final boolean e1(long j10) {
        return a1(j10, false);
    }

    private final /* synthetic */ void e2(Object obj) {
        this.closeHandler$volatile = obj;
    }

    public static final Function3 f(n nVar, Function1 function1, Object obj) {
        nVar.getClass();
        return new kotlinx.coroutines.channels.m(function1, obj);
    }

    private final /* synthetic */ void f2(long j10) {
        this.completedExpandBuffersAndPauseFlag$volatile = j10;
    }

    public static final KFunction g(n nVar, Function1 function1) {
        nVar.getClass();
        return new c(nVar);
    }

    private final void g0(long j10) {
        R1(h0(j10));
    }

    @a2
    public static /* synthetic */ void g1() {
    }

    private final /* synthetic */ void g2(Object obj) {
        this.receiveSegment$volatile = obj;
    }

    public static final KFunction h(n nVar, Function1 function1) {
        nVar.getClass();
        return new d(nVar);
    }

    private final u<E> h0(long j10) {
        u<E> uVarE0 = e0();
        if (f1()) {
            long jK1 = k1(uVarE0);
            if (jK1 != -1) {
                k0(jK1);
            }
        }
        c0(uVarE0, j10);
        return uVarE0;
    }

    private final boolean h1() {
        long j10 = f109197f.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    private final /* synthetic */ void h2(long j10) {
        this.receivers$volatile = j10;
    }

    private final /* synthetic */ void i1(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Unit> function1) {
        while (true) {
            function1.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void i2(Object obj) {
        this.sendSegment$volatile = obj;
    }

    private final void j0() {
        I();
    }

    private final /* synthetic */ void j1(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final /* synthetic */ void j2(long j10) {
        this.sendersAndCloseStatus$volatile = j10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r8 = (kotlinx.coroutines.channels.u) r8.h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long k1(u<E> uVar) {
        do {
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            while (true) {
                i10--;
                if (-1 >= i10) {
                    break;
                }
                long j10 = (uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b)) + ((long) i10);
                if (j10 < f109196e.get(this)) {
                    return -1L;
                }
                while (true) {
                    Object objJ = uVar.J(i10);
                    if (objJ == null || objJ == kotlinx.coroutines.channels.o.f109253g) {
                        if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.z())) {
                            uVar.A();
                            break;
                        }
                    } else if (objJ == kotlinx.coroutines.channels.o.f109252f) {
                        return j10;
                    }
                }
            }
        } while (uVar != null);
        return -1L;
    }

    private final /* synthetic */ void k2(Object obj) {
        this._closeCause$volatile = obj;
    }

    private final void l1() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109195d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, kotlinx.coroutines.channels.o.w(1152921504606846975L & j10, 1)));
    }

    private final boolean l2(long j10) {
        if (a1(j10, false)) {
            return false;
        }
        return !a0(j10 & 1152921504606846975L);
    }

    private final void m0() {
        if (h1()) {
            return;
        }
        u<E> uVar = (u) f109201j.get(this);
        while (true) {
            long andIncrement = f109197f.getAndIncrement(this);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j10 = andIncrement / ((long) i10);
            if (S0() <= andIncrement) {
                if (uVar.f110494c < j10 && uVar.f() != 0) {
                    o1(j10, uVar);
                }
                X0(this, 0L, 1, null);
                return;
            }
            if (uVar.f110494c != j10) {
                u<E> uVarN0 = n0(j10, uVar, andIncrement);
                if (uVarN0 == null) {
                    continue;
                } else {
                    uVar = uVarN0;
                }
            }
            if (s2(uVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                X0(this, 0L, 1, null);
                return;
            }
            X0(this, 0L, 1, null);
        }
    }

    private final void m1() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109195d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, kotlinx.coroutines.channels.o.w(1152921504606846975L & j10, 3)));
    }

    private final u<E> n0(long j10, u<E> uVar, long j11) {
        Object objG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109201j;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.o.y();
        loop0: while (true) {
            objG = kotlinx.coroutines.internal.e.g(uVar, j10, function2);
            if (!v0.h(objG)) {
                u0 u0VarF = v0.f(objG);
                while (true) {
                    u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                    if (u0Var.f110494c >= u0VarF.f110494c) {
                        break loop0;
                    }
                    if (!u0VarF.C()) {
                        break;
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, u0VarF)) {
                        if (u0Var.v()) {
                            u0Var.q();
                        }
                    } else if (u0VarF.v()) {
                        u0VarF.q();
                    }
                }
            } else {
                break;
            }
        }
        if (v0.h(objG)) {
            j0();
            o1(j10, uVar);
            X0(this, 0L, 1, null);
            return null;
        }
        u<E> uVar2 = (u) v0.f(objG);
        long j12 = uVar2.f110494c;
        if (j12 <= j10) {
            return uVar2;
        }
        int i10 = kotlinx.coroutines.channels.o.f109248b;
        if (f109197f.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            W0((uVar2.f110494c * ((long) i10)) - j11);
        } else {
            X0(this, 0L, 1, null);
        }
        return null;
    }

    private final void n1() {
        long j10;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109195d;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = kotlinx.coroutines.channels.o.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = kotlinx.coroutines.channels.o.w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jW));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u<E> o0(long j10, u<E> uVar) {
        Object objG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109200i;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.o.y();
        loop0: while (true) {
            objG = kotlinx.coroutines.internal.e.g(uVar, j10, function2);
            if (!v0.h(objG)) {
                u0 u0VarF = v0.f(objG);
                while (true) {
                    u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                    if (u0Var.f110494c >= u0VarF.f110494c) {
                        break loop0;
                    }
                    if (!u0VarF.C()) {
                        break;
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, u0VarF)) {
                        if (u0Var.v()) {
                            u0Var.q();
                        }
                    } else if (u0VarF.v()) {
                        u0VarF.q();
                    }
                }
            } else {
                break;
            }
        }
        if (v0.h(objG)) {
            j0();
            if (uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b) < S0()) {
                uVar.b();
            }
            return null;
        }
        u<E> uVar2 = (u) v0.f(objG);
        if (!h1() && j10 <= f109197f.get(this) / ((long) kotlinx.coroutines.channels.o.f109248b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f109201j;
            while (true) {
                u0 u0Var2 = (u0) atomicReferenceFieldUpdater2.get(this);
                if (u0Var2.f110494c >= uVar2.f110494c || !uVar2.C()) {
                    break;
                }
                if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater2, this, u0Var2, uVar2)) {
                    if (u0Var2.v()) {
                        u0Var2.q();
                    }
                } else if (uVar2.v()) {
                    uVar2.q();
                }
            }
        }
        long j11 = uVar2.f110494c;
        if (j11 <= j10) {
            return uVar2;
        }
        int i10 = kotlinx.coroutines.channels.o.f109248b;
        y2(j11 * ((long) i10));
        if (uVar2.f110494c * ((long) i10) < S0()) {
            uVar2.b();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void o1(long j10, u<E> uVar) {
        u<E> uVar2;
        u<E> uVar3;
        while (uVar.f110494c < j10 && (uVar3 = (u) uVar.f()) != null) {
            uVar = uVar3;
        }
        while (true) {
            if (!uVar.m() || (uVar2 = (u) uVar.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109201j;
                while (true) {
                    u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                    if (u0Var.f110494c >= uVar.f110494c) {
                        return;
                    }
                    if (!uVar.C()) {
                        break;
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, uVar)) {
                        if (u0Var.v()) {
                            u0Var.q();
                            return;
                        }
                        return;
                    } else if (uVar.v()) {
                        uVar.q();
                    }
                }
            } else {
                uVar = uVar2;
            }
        }
    }

    private final boolean o2(Object obj, E e10) {
        if (obj instanceof kotlinx.coroutines.selects.m) {
            return ((kotlinx.coroutines.selects.m) obj).i(this, e10);
        }
        if (obj instanceof k0) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.p<t<? extends E>> pVar = ((k0) obj).f109189a;
            t.f109294b.getClass();
            return kotlinx.coroutines.channels.o.F(pVar, t.b(e10), this.f109205b != null ? new d(this) : null);
        }
        if (obj instanceof a) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).k(e10);
        }
        if (!(obj instanceof kotlinx.coroutines.n)) {
            throw new IllegalStateException(c6.a("Unexpected receiver type: ", obj));
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        return kotlinx.coroutines.channels.o.F((kotlinx.coroutines.n) obj, e10, this.f109205b != null ? new c(this) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u<E> p0(long j10, u<E> uVar) {
        Object objG;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109199h;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.o.y();
        loop0: while (true) {
            objG = kotlinx.coroutines.internal.e.g(uVar, j10, function2);
            if (!v0.h(objG)) {
                u0 u0VarF = v0.f(objG);
                while (true) {
                    u0 u0Var = (u0) atomicReferenceFieldUpdater.get(this);
                    if (u0Var.f110494c >= u0VarF.f110494c) {
                        break loop0;
                    }
                    if (!u0VarF.C()) {
                        break;
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, u0Var, u0VarF)) {
                        if (u0Var.v()) {
                            u0Var.q();
                        }
                    } else if (u0VarF.v()) {
                        u0VarF.q();
                    }
                }
            } else {
                break;
            }
        }
        if (v0.h(objG)) {
            I();
            if (uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b) < f109196e.get(this)) {
                uVar.b();
            }
            return null;
        }
        u<E> uVar2 = (u) v0.f(objG);
        long j11 = uVar2.f110494c;
        if (j11 <= j10) {
            return uVar2;
        }
        int i10 = kotlinx.coroutines.channels.o.f109248b;
        z2(j11 * ((long) i10));
        if (uVar2.f110494c * ((long) i10) < f109196e.get(this)) {
            uVar2.b();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p1(Throwable th, Object obj, CoroutineContext coroutineContext) {
        Function1<E, Unit> function1 = this.f109205b;
        Intrinsics.m(function1);
        Object objH = t.h(obj);
        Intrinsics.m(objH);
        kotlinx.coroutines.internal.p0.a(function1, objH, coroutineContext);
    }

    private final boolean p2(Object obj, u<E> uVar, int i10) {
        if (obj instanceof kotlinx.coroutines.n) {
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return kotlinx.coroutines.channels.o.G((kotlinx.coroutines.n) obj, Unit.f107790a, null, 2, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.m)) {
            if (obj instanceof b) {
                return kotlinx.coroutines.channels.o.G(((b) obj).a(), Boolean.TRUE, null, 2, null);
            }
            throw new IllegalStateException(c6.a("Unexpected waiter: ", obj));
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        kotlinx.coroutines.selects.r rVarL = ((kotlinx.coroutines.selects.l) obj).L(this, Unit.f107790a);
        if (rVarL == kotlinx.coroutines.selects.r.REREGISTER) {
            uVar.E(i10);
        }
        return rVarL == kotlinx.coroutines.selects.r.SUCCESSFUL;
    }

    private final /* synthetic */ Object q0(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, ? extends Object> function1) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, obj2, function1.invoke(obj2)));
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q1(Throwable th, E e10, CoroutineContext coroutineContext) {
        Function1<E, Unit> function1 = this.f109205b;
        Intrinsics.m(function1);
        kotlinx.coroutines.internal.p0.a(function1, e10, coroutineContext);
    }

    private final /* synthetic */ void r2(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, Function1<? super Long, Long> function1) {
        while (true) {
            long j10 = atomicLongFieldUpdater.get(obj);
            Object obj2 = obj;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            if (atomicLongFieldUpdater2.compareAndSet(obj2, j10, ((Number) function1.invoke(Long.valueOf(j10))).longValue())) {
                return;
            }
            atomicLongFieldUpdater = atomicLongFieldUpdater2;
            obj = obj2;
        }
    }

    private final /* synthetic */ long s0() {
        return this.bufferEnd$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s1(kotlinx.coroutines.n<? super t<? extends E>> nVar) {
        Result.Companion companion = Result.f107742b;
        t.b bVar = t.f109294b;
        Throwable thX0 = x0();
        bVar.getClass();
        nVar.resumeWith(t.b(new t.a(thX0)));
    }

    private final boolean s2(u<E> uVar, int i10, long j10) {
        Object objJ = uVar.J(i10);
        if (!(objJ instanceof a4) || j10 < f109196e.get(this) || !uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109255i)) {
            return t2(uVar, i10, j10);
        }
        if (p2(objJ, uVar, i10)) {
            uVar.N(i10, kotlinx.coroutines.channels.o.f109252f);
            return true;
        }
        uVar.N(i10, kotlinx.coroutines.channels.o.f109258l);
        uVar.K(i10, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t1(kotlinx.coroutines.n<? super E> nVar) {
        Result.Companion companion = Result.f107742b;
        nVar.resumeWith(ResultKt.a(H0()));
    }

    private final boolean t2(u<E> uVar, int i10, long j10) {
        while (true) {
            Object objJ = uVar.J(i10);
            if (objJ instanceof a4) {
                if (j10 < f109196e.get(this)) {
                    if (uVar.D(i10, objJ, new p0((a4) objJ))) {
                        return true;
                    }
                } else if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109255i)) {
                    if (p2(objJ, uVar, i10)) {
                        uVar.N(i10, kotlinx.coroutines.channels.o.f109252f);
                        return true;
                    }
                    uVar.N(i10, kotlinx.coroutines.channels.o.f109258l);
                    uVar.K(i10, false);
                    return false;
                }
            } else {
                if (objJ == kotlinx.coroutines.channels.o.f109258l) {
                    return false;
                }
                if (objJ == null) {
                    if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109253g)) {
                        return true;
                    }
                } else {
                    if (objJ == kotlinx.coroutines.channels.o.f109252f || objJ == kotlinx.coroutines.channels.o.f109256j || objJ == kotlinx.coroutines.channels.o.f109257k || objJ == kotlinx.coroutines.channels.o.f109259m || objJ == kotlinx.coroutines.channels.o.z()) {
                        return true;
                    }
                    if (objJ != kotlinx.coroutines.channels.o.f109254h) {
                        throw new IllegalStateException(c6.a("Unexpected cell state: ", objJ));
                    }
                }
            }
        }
    }

    private final long u0() {
        return f109197f.get(this);
    }

    private final void u1(kotlinx.coroutines.selects.m<?> mVar) {
        mVar.f(kotlinx.coroutines.channels.o.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object u2(u<E> uVar, int i10, long j10, Object obj) {
        Object objJ = uVar.J(i10);
        if (objJ == null) {
            if (j10 >= (f109195d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return kotlinx.coroutines.channels.o.f109262p;
                }
                if (uVar.D(i10, objJ, obj)) {
                    m0();
                    return kotlinx.coroutines.channels.o.f109261o;
                }
            }
        } else if (objJ == kotlinx.coroutines.channels.o.f109252f && uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109257k)) {
            m0();
            return uVar.L(i10);
        }
        return v2(uVar, i10, j10, obj);
    }

    private final /* synthetic */ Object v0() {
        return this.bufferEndSegment$volatile;
    }

    private final void v1(E e10, kotlinx.coroutines.selects.m<?> mVar) {
        Function1<E, Unit> function1 = this.f109205b;
        if (function1 != null) {
            kotlinx.coroutines.internal.p0.a(function1, e10, mVar.getContext());
        }
        mVar.f(kotlinx.coroutines.channels.o.z());
    }

    private final Object v2(u<E> uVar, int i10, long j10, Object obj) {
        while (true) {
            Object objJ = uVar.J(i10);
            if (objJ == null || objJ == kotlinx.coroutines.channels.o.f109253g) {
                if (j10 < (f109195d.get(this) & 1152921504606846975L)) {
                    if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109256j)) {
                        m0();
                        return kotlinx.coroutines.channels.o.f109263q;
                    }
                } else {
                    if (obj == null) {
                        return kotlinx.coroutines.channels.o.f109262p;
                    }
                    if (uVar.D(i10, objJ, obj)) {
                        m0();
                        return kotlinx.coroutines.channels.o.f109261o;
                    }
                }
            } else {
                if (objJ != kotlinx.coroutines.channels.o.f109252f) {
                    if (objJ != kotlinx.coroutines.channels.o.f109258l && objJ != kotlinx.coroutines.channels.o.f109256j) {
                        if (objJ == kotlinx.coroutines.channels.o.z()) {
                            m0();
                            return kotlinx.coroutines.channels.o.f109263q;
                        }
                        if (objJ != kotlinx.coroutines.channels.o.f109255i && uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109254h)) {
                            boolean z10 = objJ instanceof p0;
                            if (z10) {
                                objJ = ((p0) objJ).f109289a;
                            }
                            if (p2(objJ, uVar, i10)) {
                                uVar.N(i10, kotlinx.coroutines.channels.o.f109257k);
                                m0();
                                return uVar.L(i10);
                            }
                            uVar.N(i10, kotlinx.coroutines.channels.o.f109258l);
                            uVar.K(i10, false);
                            if (z10) {
                                m0();
                            }
                            return kotlinx.coroutines.channels.o.f109263q;
                        }
                    }
                    return kotlinx.coroutines.channels.o.f109263q;
                }
                if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109257k)) {
                    m0();
                    return uVar.L(i10);
                }
            }
        }
    }

    public static final boolean w(n nVar, long j10) {
        return nVar.a1(j10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object w1(E e10, Continuation<? super Unit> continuation) {
        UndeliveredElementException undeliveredElementExceptionC;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        Function1<E, Unit> function1 = this.f109205b;
        if (function1 == null || (undeliveredElementExceptionC = kotlinx.coroutines.internal.p0.c(function1, e10, null, 2, null)) == null) {
            Throwable thN0 = N0();
            Result.Companion companion = Result.f107742b;
            pVar.resumeWith(ResultKt.a(thN0));
        } else {
            ExceptionsKt.a(undeliveredElementExceptionC, N0());
            Result.Companion companion2 = Result.f107742b;
            pVar.resumeWith(ResultKt.a(undeliveredElementExceptionC));
        }
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w2(u<E> uVar, int i10, E e10, long j10, Object obj, boolean z10) {
        uVar.O(i10, e10);
        if (z10) {
            return x2(uVar, i10, e10, j10, obj, z10);
        }
        Object objJ = uVar.J(i10);
        if (objJ == null) {
            if (a0(j10)) {
                if (uVar.D(i10, null, kotlinx.coroutines.channels.o.f109252f)) {
                    return 1;
                }
            } else {
                if (obj == null) {
                    return 3;
                }
                if (uVar.D(i10, null, obj)) {
                    return 2;
                }
            }
        } else if (objJ instanceof a4) {
            uVar.E(i10);
            if (o2(objJ, e10)) {
                uVar.N(i10, kotlinx.coroutines.channels.o.f109257k);
                return 0;
            }
            if (uVar.F(i10, kotlinx.coroutines.channels.o.f109259m) == kotlinx.coroutines.channels.o.f109259m) {
                return 5;
            }
            uVar.K(i10, true);
            return 5;
        }
        return x2(uVar, i10, e10, j10, obj, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x1(E e10, kotlinx.coroutines.n<? super Unit> nVar) {
        Function1<E, Unit> function1 = this.f109205b;
        if (function1 != null) {
            kotlinx.coroutines.internal.p0.a(function1, e10, nVar.getContext());
        }
        Throwable thN0 = N0();
        Result.Companion companion = Result.f107742b;
        nVar.resumeWith(ResultKt.a(thN0));
    }

    private final int x2(u<E> uVar, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object objJ = uVar.J(i10);
            if (objJ == null) {
                if (!a0(j10) || z10) {
                    if (z10) {
                        if (uVar.D(i10, null, kotlinx.coroutines.channels.o.f109258l)) {
                            uVar.K(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (uVar.D(i10, null, obj)) {
                            return 2;
                        }
                    }
                } else if (uVar.D(i10, null, kotlinx.coroutines.channels.o.f109252f)) {
                    break;
                }
            } else {
                if (objJ != kotlinx.coroutines.channels.o.f109253g) {
                    if (objJ == kotlinx.coroutines.channels.o.f109259m) {
                        uVar.E(i10);
                        return 5;
                    }
                    if (objJ == kotlinx.coroutines.channels.o.f109256j) {
                        uVar.E(i10);
                        return 5;
                    }
                    if (objJ == kotlinx.coroutines.channels.o.z()) {
                        uVar.E(i10);
                        I();
                        return 4;
                    }
                    uVar.E(i10);
                    if (objJ instanceof p0) {
                        objJ = ((p0) objJ).f109289a;
                    }
                    if (o2(objJ, e10)) {
                        uVar.N(i10, kotlinx.coroutines.channels.o.f109257k);
                        return 0;
                    }
                    if (uVar.F(i10, kotlinx.coroutines.channels.o.f109259m) != kotlinx.coroutines.channels.o.f109259m) {
                        uVar.K(i10, true);
                    }
                    return 5;
                }
                if (uVar.D(i10, objJ, kotlinx.coroutines.channels.o.f109252f)) {
                    break;
                }
            }
        }
        return 1;
    }

    private final /* synthetic */ Object y0() {
        return this.closeHandler$volatile;
    }

    private final void y2(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109196e;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f109196e.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    private final void z2(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109195d;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f109195d.compareAndSet(this, j11, kotlinx.coroutines.channels.o.w(j12, (int) (j11 >> 60))));
    }

    public final void A2(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        n<E> nVar = this;
        if (nVar.h1()) {
            return;
        }
        while (f109197f.get(nVar) <= j10) {
            nVar = this;
        }
        int i10 = kotlinx.coroutines.channels.o.f109249c;
        for (int i11 = 0; i11 < i10; i11++) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f109197f;
            long j11 = atomicLongFieldUpdater2.get(nVar);
            if (j11 == (4611686018427387903L & f109198g.get(nVar)) && j11 == atomicLongFieldUpdater2.get(nVar)) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = f109198g;
        while (true) {
            long j12 = atomicLongFieldUpdater3.get(nVar);
            if (atomicLongFieldUpdater3.compareAndSet(nVar, j12, kotlinx.coroutines.channels.o.v(j12 & 4611686018427387903L, true))) {
                break;
            } else {
                nVar = this;
            }
        }
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater4 = f109197f;
            long j13 = atomicLongFieldUpdater4.get(nVar);
            atomicLongFieldUpdater = f109198g;
            long j14 = atomicLongFieldUpdater.get(nVar);
            long j15 = j14 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j14) != 0;
            if (j13 == j15 && j13 == atomicLongFieldUpdater4.get(nVar)) {
                break;
            }
            if (z10) {
                nVar = this;
            } else {
                nVar = this;
                atomicLongFieldUpdater.compareAndSet(nVar, j14, kotlinx.coroutines.channels.o.v(j15, true));
            }
        }
        while (true) {
            long j16 = atomicLongFieldUpdater.get(nVar);
            AtomicLongFieldUpdater atomicLongFieldUpdater5 = atomicLongFieldUpdater;
            if (atomicLongFieldUpdater5.compareAndSet(nVar, j16, kotlinx.coroutines.channels.o.v(j16 & 4611686018427387903L, false))) {
                return;
            }
            nVar = this;
            atomicLongFieldUpdater = atomicLongFieldUpdater5;
        }
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public Object B() {
        u<E> uVar;
        long j10 = f109196e.get(this);
        long j11 = f109195d.get(this);
        if (a1(j11, true)) {
            t.b bVar = t.f109294b;
            Throwable thX0 = x0();
            bVar.getClass();
            return new t.a(thX0);
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            t.f109294b.getClass();
            return t.f109295c;
        }
        Object obj = kotlinx.coroutines.channels.o.f109259m;
        u<E> uVar2 = (u) f109200i.get(this);
        while (!J()) {
            long andIncrement = f109196e.getAndIncrement(this);
            long j12 = kotlinx.coroutines.channels.o.f109248b;
            long j13 = andIncrement / j12;
            int i10 = (int) (andIncrement % j12);
            if (uVar2.f110494c != j13) {
                u<E> uVarO0 = o0(j13, uVar2);
                if (uVarO0 == null) {
                    continue;
                } else {
                    uVar = uVarO0;
                }
            } else {
                uVar = uVar2;
            }
            Object objU2 = u2(uVar, i10, andIncrement, obj);
            u<E> uVar3 = uVar;
            if (objU2 == kotlinx.coroutines.channels.o.f109261o) {
                a4 a4Var = obj instanceof a4 ? (a4) obj : null;
                if (a4Var != null) {
                    a4Var.b(uVar3, i10);
                }
                A2(andIncrement);
                uVar3.A();
                t.f109294b.getClass();
                return t.f109295c;
            }
            if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                if (objU2 == kotlinx.coroutines.channels.o.f109262p) {
                    throw new IllegalStateException("unexpected");
                }
                uVar3.b();
                t.f109294b.getClass();
                return objU2;
            }
            if (andIncrement < S0()) {
                uVar3.b();
            }
            uVar2 = uVar3;
        }
        t.b bVar2 = t.f109294b;
        Throwable thX02 = x0();
        bVar2.getClass();
        return new t.a(thX02);
    }

    @Override // kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    @LowPriorityInOverloadResolution
    @qd.m
    public Object E(@qd.l Continuation<? super E> continuation) {
        return l0.a.i(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.m
    public Object F(@qd.l Continuation<? super t<? extends E>> continuation) {
        return J1(this, continuation);
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean I() {
        return a1(f109195d.get(this), false);
    }

    @Override // kotlinx.coroutines.channels.l0
    public boolean J() {
        return a1(f109195d.get(this), true);
    }

    public final long M0() {
        return f109196e.get(this);
    }

    @qd.l
    protected final Throwable N0() {
        Throwable thX0 = x0();
        return thX0 == null ? new ClosedSendChannelException("Channel was closed") : thX0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void Q1(@qd.l kotlinx.coroutines.selects.m<?> mVar, @qd.m Object obj) {
        u uVar;
        u uVar2 = (u) f109199h.get(this);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zA1 = a1(andIncrement, false);
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (uVar2.f110494c != j11) {
                u uVarP0 = p0(j11, uVar2);
                if (uVarP0 != null) {
                    uVar = uVarP0;
                } else if (zA1) {
                    v1(obj, mVar);
                    return;
                }
            } else {
                uVar = uVar2;
            }
            kotlinx.coroutines.selects.m<?> mVar2 = mVar;
            Object obj2 = obj;
            int iW2 = w2(uVar, i11, obj2, j10, mVar2, zA1);
            uVar2 = uVar;
            if (iW2 == 0) {
                uVar2.b();
                mVar2.f(Unit.f107790a);
                return;
            }
            if (iW2 == 1) {
                mVar2.f(Unit.f107790a);
                return;
            }
            if (iW2 == 2) {
                if (zA1) {
                    uVar2.A();
                    v1(obj2, mVar2);
                    return;
                } else {
                    a4 a4Var = mVar2 instanceof a4 ? (a4) mVar2 : null;
                    if (a4Var != null) {
                        D1(a4Var, uVar2, i11);
                        return;
                    }
                    return;
                }
            }
            if (iW2 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iW2 == 4) {
                if (j10 < f109196e.get(this)) {
                    uVar2.b();
                }
                v1(obj2, mVar2);
                return;
            } else {
                if (iW2 == 5) {
                    uVar2.b();
                }
                obj = obj2;
                mVar = mVar2;
            }
        }
    }

    public final long S0() {
        return f109195d.get(this) & 1152921504606846975L;
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<E> U() {
        e eVar = e.f109212a;
        Intrinsics.n(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(eVar, 3);
        f fVar = f.f109213a;
        Intrinsics.n(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(fVar, 3);
        return new kotlinx.coroutines.selects.h(this, eVar, fVar, this.f109206c);
    }

    public final boolean V0() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109200i;
            u<E> uVarO0 = (u) atomicReferenceFieldUpdater.get(this);
            AtomicLongFieldUpdater atomicLongFieldUpdater = f109196e;
            long j10 = atomicLongFieldUpdater.get(this);
            if (S0() <= j10) {
                return false;
            }
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i10);
            if (uVarO0.f110494c == j11 || (uVarO0 = o0(j11, uVarO0)) != null) {
                uVarO0.b();
                if (Z0(uVarO0, (int) (j10 % ((long) i10)), j10)) {
                    return true;
                }
                atomicLongFieldUpdater.compareAndSet(this, j10, j10 + 1);
            } else if (((u) atomicReferenceFieldUpdater.get(this)).f110494c < j11) {
                return false;
            }
        }
    }

    @qd.m
    public Object W1(E e10, @qd.l Continuation<? super Boolean> continuation) {
        return X1(this, e10, continuation);
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.m
    public Object X(@qd.l Continuation<? super E> continuation) {
        return I1(this, continuation);
    }

    public boolean b0(@qd.m Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return f0(th, true);
    }

    @Override // kotlinx.coroutines.channels.l0
    public final void cancel() {
        b0(null);
    }

    @Override // kotlinx.coroutines.channels.l0
    public final void d(@qd.m CancellationException cancellationException) {
        b0(cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        if (h1()) {
            if (f109201j.get(this) != kotlinx.coroutines.channels.o.f109247a) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        } else if (((u) f109200i.get(this)).f110494c > ((u) f109201j.get(this)).f110494c) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        List listQ = CollectionsKt.Q(f109200i.get(this), f109199h.get(this), f109201j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((u) obj) != kotlinx.coroutines.channels.o.f109247a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((u) next).f110494c;
            do {
                Object next2 = it.next();
                long j11 = ((u) next2).f110494c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        u uVar = (u) next;
        if (uVar.h() != 0) {
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        while (uVar.f() != 0) {
            S sF = uVar.f();
            Intrinsics.m(sF);
            if (((u) sF).h() != 0) {
                S sF2 = uVar.f();
                Intrinsics.m(sF2);
                if (((u) sF2).h() != uVar) {
                    throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                }
            }
            int i10 = kotlinx.coroutines.channels.o.f109248b;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object objJ = uVar.J(i12);
                if (!Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109252f) && !(objJ instanceof a4)) {
                    if (Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109259m) || Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109258l) || Intrinsics.g(objJ, kotlinx.coroutines.channels.o.z())) {
                        if (uVar.I(i12) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i11++;
                    } else {
                        if (!Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109256j) && !Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109257k)) {
                            throw new IllegalStateException(("Unexpected segment cell state: " + objJ + ".\nChannel state: " + this).toString());
                        }
                        if (uVar.I(i12) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                }
            }
            if (i11 == kotlinx.coroutines.channels.o.f109248b && uVar != f109200i.get(this) && uVar != f109199h.get(this) && uVar != f109201j.get(this)) {
                throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
            }
            S sF3 = uVar.f();
            Intrinsics.m(sF3);
            uVar = (u) sF3;
        }
    }

    protected boolean f0(@qd.m Throwable th, boolean z10) {
        if (z10) {
            l1();
        }
        boolean zA = androidx.concurrent.futures.c.a(f109202k, this, kotlinx.coroutines.channels.o.A, th);
        if (z10) {
            m1();
        } else {
            n1();
        }
        I();
        if (zA) {
            Y0();
        }
        return zA;
    }

    protected boolean f1() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.l0
    public final boolean i(@qd.m Throwable th) {
        return b0(th);
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        return f0(th, false);
    }

    @Override // kotlinx.coroutines.channels.l0
    public boolean isEmpty() {
        if (J() || V0()) {
            return false;
        }
        return !J();
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public r<E> iterator() {
        return new a();
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public kotlinx.coroutines.selects.i<E, n<E>> j() {
        k kVar = k.f109218a;
        Intrinsics.n(kVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(kVar, 3);
        l lVar = l.f109219a;
        Intrinsics.n(lVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(lVar, 3);
        return new kotlinx.coroutines.selects.j(this, kVar, lVar, null, 8, null);
    }

    protected final void k0(long j10) {
        UndeliveredElementException undeliveredElementExceptionC;
        u<E> uVar = (u) f109200i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f109196e;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f109204a) + j11, f109197f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, 1 + j11)) {
                int i10 = kotlinx.coroutines.channels.o.f109248b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (uVar.f110494c != j12) {
                    u<E> uVarO0 = o0(j12, uVar);
                    if (uVarO0 == null) {
                        continue;
                    } else {
                        uVar = uVarO0;
                    }
                }
                u<E> uVar2 = uVar;
                Object objU2 = u2(uVar2, i11, j11, null);
                if (objU2 != kotlinx.coroutines.channels.o.f109263q) {
                    uVar2.b();
                    Function1<E, Unit> function1 = this.f109205b;
                    if (function1 != null && (undeliveredElementExceptionC = kotlinx.coroutines.internal.p0.c(function1, objU2, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j11 < S0()) {
                    uVar2.b();
                }
                uVar = uVar2;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.m0
    public void m(@qd.l Function1<? super Throwable, Unit> function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109203l;
        if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, null, function1)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != kotlinx.coroutines.channels.o.f109271y) {
                if (obj != kotlinx.coroutines.channels.o.f109272z) {
                    throw new IllegalStateException(c6.a("Another handler is already registered: ", obj));
                }
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            }
        } while (!androidx.concurrent.futures.c.a(f109203l, this, kotlinx.coroutines.channels.o.f109271y, kotlinx.coroutines.channels.o.f109272z));
        function1.invoke(x0());
    }

    public boolean m2() {
        return l2(f109195d.get(this));
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        E e11;
        int i10;
        u<E> uVar;
        n<E> nVar;
        if (l2(f109195d.get(this))) {
            t.f109294b.getClass();
            return t.f109295c;
        }
        Object obj = kotlinx.coroutines.channels.o.f109258l;
        u<E> uVar2 = (u) f109199h.get(this);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zA1 = a1(andIncrement, false);
            int i11 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i11);
            int i12 = (int) (j10 % ((long) i11));
            if (uVar2.f110494c != j11) {
                u<E> uVarP0 = p0(j11, uVar2);
                if (uVarP0 != null) {
                    i10 = i12;
                    uVar = uVarP0;
                    nVar = this;
                    e11 = e10;
                } else if (zA1) {
                    t.b bVar = t.f109294b;
                    Throwable thN0 = N0();
                    bVar.getClass();
                    return new t.a(thN0);
                }
            } else {
                e11 = e10;
                i10 = i12;
                uVar = uVar2;
                nVar = this;
            }
            int iW2 = nVar.w2(uVar, i10, e11, j10, obj, zA1);
            uVar2 = uVar;
            if (iW2 == 0) {
                uVar2.b();
                t.b bVar2 = t.f109294b;
                Unit unit = Unit.f107790a;
                bVar2.getClass();
                return unit;
            }
            if (iW2 == 1) {
                t.b bVar3 = t.f109294b;
                Unit unit2 = Unit.f107790a;
                bVar3.getClass();
                return unit2;
            }
            if (iW2 == 2) {
                if (zA1) {
                    uVar2.A();
                    t.b bVar4 = t.f109294b;
                    Throwable thN02 = N0();
                    bVar4.getClass();
                    return new t.a(thN02);
                }
                a4 a4Var = obj instanceof a4 ? (a4) obj : null;
                if (a4Var != null) {
                    D1(a4Var, uVar2, i10);
                }
                uVar2.A();
                t.f109294b.getClass();
                return t.f109295c;
            }
            if (iW2 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iW2 == 4) {
                if (j10 < f109196e.get(this)) {
                    uVar2.b();
                }
                t.b bVar5 = t.f109294b;
                Throwable thN03 = N0();
                bVar5.getClass();
                return new t.a(thN03);
            }
            if (iW2 == 5) {
                uVar2.b();
            }
            e10 = e11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final String n2() {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder("S=");
        sb3.append(S0());
        sb3.append(",R=");
        sb3.append(f109196e.get(this));
        sb3.append(",B=");
        sb3.append(f109197f.get(this));
        sb3.append(",B'=");
        sb3.append(f109198g.get(this));
        sb3.append(",C=");
        AtomicLongFieldUpdater atomicLongFieldUpdater = f109195d;
        sb3.append((int) (atomicLongFieldUpdater.get(this) >> 60));
        sb3.append(',');
        sb2.append(sb3.toString());
        int i10 = (int) (atomicLongFieldUpdater.get(this) >> 60);
        if (i10 == 1) {
            sb2.append("CANCELLATION_STARTED,");
        } else if (i10 == 2) {
            sb2.append("CLOSED,");
        } else if (i10 == 3) {
            sb2.append("CANCELLED,");
        }
        StringBuilder sb4 = new StringBuilder("SEND_SEGM=");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109199h;
        sb4.append(kotlinx.coroutines.w0.b(atomicReferenceFieldUpdater.get(this)));
        sb4.append(",RCV_SEGM=");
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f109200i;
        sb4.append(kotlinx.coroutines.w0.b(atomicReferenceFieldUpdater2.get(this)));
        sb2.append(sb4.toString());
        if (!h1()) {
            sb2.append(",EB_SEGM=" + kotlinx.coroutines.w0.b(f109201j.get(this)));
        }
        sb2.append("  ");
        List listQ = CollectionsKt.Q(atomicReferenceFieldUpdater2.get(this), atomicReferenceFieldUpdater.get(this), f109201j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((u) obj) != kotlinx.coroutines.channels.o.f109247a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((u) next).f110494c;
            do {
                Object next2 = it.next();
                long j11 = ((u) next2).f110494c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        u uVar = (u) next;
        do {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(kotlinx.coroutines.w0.b(uVar));
            sb5.append("=[");
            sb5.append(uVar.m() ? "*" : "");
            sb5.append(uVar.f110494c);
            sb5.append(",prev=");
            u uVar2 = (u) uVar.h();
            sb5.append(uVar2 != null ? kotlinx.coroutines.w0.b(uVar2) : null);
            sb5.append(',');
            sb2.append(sb5.toString());
            int i11 = kotlinx.coroutines.channels.o.f109248b;
            for (int i12 = 0; i12 < i11; i12++) {
                Object objJ = uVar.J(i12);
                Object objI = uVar.I(i12);
                sb2.append("[" + i12 + "]=(" + (objJ instanceof kotlinx.coroutines.n ? "cont" : objJ instanceof kotlinx.coroutines.selects.m ? "select" : objJ instanceof k0 ? "receiveCatching" : objJ instanceof b ? "send(broadcast)" : objJ instanceof p0 ? l3.a("EB(", objJ, ')') : String.valueOf(objJ)) + ',' + objI + "),");
            }
            StringBuilder sb6 = new StringBuilder("next=");
            u uVar3 = (u) uVar.f();
            sb6.append(uVar3 != null ? kotlinx.coroutines.w0.b(uVar3) : null);
            sb6.append("]  ");
            sb2.append(sb6.toString());
            uVar = (u) uVar.f();
        } while (uVar != null);
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.channels.m0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e10) {
        return m0.a.c(this, e10);
    }

    @Override // kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    @qd.m
    public E poll() {
        return (E) l0.a.h(this);
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<t<E>> q() {
        g gVar = g.f109214a;
        Intrinsics.n(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(gVar, 3);
        h hVar = h.f109215a;
        Intrinsics.n(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(hVar, 3);
        return new kotlinx.coroutines.selects.h(this, gVar, hVar, this.f109206c);
    }

    @qd.l
    protected final Object q2(E e10) {
        u<E> uVarP0;
        int i10;
        n<E> nVar;
        Object obj = kotlinx.coroutines.channels.o.f109252f;
        u<E> uVar = (u) f109199h.get(this);
        while (true) {
            long andIncrement = f109195d.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zA1 = a1(andIncrement, false);
            int i11 = kotlinx.coroutines.channels.o.f109248b;
            long j11 = j10 / ((long) i11);
            int i12 = (int) (j10 % ((long) i11));
            if (uVar.f110494c != j11) {
                uVarP0 = p0(j11, uVar);
                if (uVarP0 != null) {
                    nVar = this;
                    i10 = i12;
                } else if (zA1) {
                    t.b bVar = t.f109294b;
                    Throwable thN0 = N0();
                    bVar.getClass();
                    return new t.a(thN0);
                }
            } else {
                uVarP0 = uVar;
                i10 = i12;
                nVar = this;
            }
            E e11 = e10;
            int iW2 = nVar.w2(uVarP0, i10, e11, j10, obj, zA1);
            uVar = uVarP0;
            if (iW2 == 0) {
                uVar.b();
                t.b bVar2 = t.f109294b;
                Unit unit = Unit.f107790a;
                bVar2.getClass();
                return unit;
            }
            if (iW2 == 1) {
                t.b bVar3 = t.f109294b;
                Unit unit2 = Unit.f107790a;
                bVar3.getClass();
                return unit2;
            }
            if (iW2 == 2) {
                if (zA1) {
                    uVar.A();
                    t.b bVar4 = t.f109294b;
                    Throwable thN02 = N0();
                    bVar4.getClass();
                    return new t.a(thN02);
                }
                a4 a4Var = obj instanceof a4 ? (a4) obj : null;
                if (a4Var != null) {
                    D1(a4Var, uVar, i10);
                }
                k0((uVar.f110494c * ((long) i11)) + ((long) i10));
                t.b bVar5 = t.f109294b;
                Unit unit3 = Unit.f107790a;
                bVar5.getClass();
                return unit3;
            }
            if (iW2 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iW2 == 4) {
                if (j10 < f109196e.get(this)) {
                    uVar.b();
                }
                t.b bVar6 = t.f109294b;
                Throwable thN03 = N0();
                bVar6.getClass();
                return new t.a(thN03);
            }
            if (iW2 == 5) {
                uVar.b();
            }
            e10 = e11;
        }
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        return V1(this, e10, continuation);
    }

    protected void r1() {
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<E> s() {
        i iVar = i.f109216a;
        Intrinsics.n(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(iVar, 3);
        j jVar = j.f109217a;
        Intrinsics.n(jVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(jVar, 3);
        return new kotlinx.coroutines.selects.h(this, iVar, jVar, this.f109206c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c4, code lost:
    
        r16 = r7;
        r3 = (kotlinx.coroutines.channels.u) r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cd, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z10;
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f109195d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f109204a + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z11 = true;
        List listQ = CollectionsKt.Q(f109200i.get(this), f109199h.get(this), f109201j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((u) obj) != kotlinx.coroutines.channels.o.f109247a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((u) next).f110494c;
            do {
                Object next2 = it.next();
                long j11 = ((u) next2).f110494c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        u uVar = (u) next;
        long j12 = f109196e.get(this);
        long jS0 = S0();
        loop2: while (true) {
            int i12 = kotlinx.coroutines.channels.o.f109248b;
            int i13 = i11;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                long j13 = (uVar.f110494c * ((long) kotlinx.coroutines.channels.o.f109248b)) + ((long) i13);
                if (j13 >= jS0 && j13 >= j12) {
                    break loop2;
                }
                Object objJ = uVar.J(i13);
                Object objI = uVar.I(i13);
                boolean z12 = z11;
                if (objJ instanceof kotlinx.coroutines.n) {
                    string = (j13 >= j12 || j13 < jS0) ? (j13 >= jS0 || j13 < j12) ? "cont" : "send" : "receive";
                } else if (objJ instanceof kotlinx.coroutines.selects.m) {
                    string = (j13 >= j12 || j13 < jS0) ? (j13 >= jS0 || j13 < j12) ? "select" : "onSend" : "onReceive";
                } else if (objJ instanceof k0) {
                    string = "receiveCatching";
                } else if (objJ instanceof b) {
                    string = "sendBroadcast";
                } else if (objJ instanceof p0) {
                    string = l3.a("EB(", objJ, ')');
                } else if (Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109254h) || Intrinsics.g(objJ, kotlinx.coroutines.channels.o.f109255i)) {
                    string = "resuming_sender";
                } else if (objJ == null || objJ.equals(kotlinx.coroutines.channels.o.f109253g) || objJ.equals(kotlinx.coroutines.channels.o.f109257k) || objJ.equals(kotlinx.coroutines.channels.o.f109256j) || objJ.equals(kotlinx.coroutines.channels.o.f109259m) || objJ.equals(kotlinx.coroutines.channels.o.f109258l) || objJ.equals(kotlinx.coroutines.channels.o.z())) {
                    i13++;
                    z11 = z12;
                } else {
                    string = objJ.toString();
                }
                if (objI != null) {
                    sb2.append("(" + string + ',' + objI + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z11 = z12;
            }
            z11 = z10;
            i11 = 0;
        }
        if (StringsKt.W7(sb2) == ',') {
            Intrinsics.o(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    @qd.m
    protected final Throwable x0() {
        return (Throwable) f109202k.get(this);
    }

    protected void y1() {
    }

    protected void z1() {
    }

    public /* synthetic */ n(int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : function1);
    }
}