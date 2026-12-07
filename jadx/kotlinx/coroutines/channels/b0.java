package kotlinx.coroutines.channels;

import androidx.camera.camera2.internal.y4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.j1;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Deprecated.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aE\u0010\u0007\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001d\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0002\b\u0005H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a4\u0010\u000b\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0003H\u0087H¢\u0006\u0004\b\u000b\u0010\f\u001aL\u0010\u0014\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\u00132\u001a\u0010\u000e\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\r\"\u0006\u0012\u0002\b\u00030\u0004H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a(\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0087@¢\u0006\u0004\b\u0018\u0010\u0019\u001a*\u0010\u001a\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0087@¢\u0006\u0004\b\u001a\u0010\u0019\u001a \u0010\u0000\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b\u0000\u0010\u001b\u001a\"\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b\u001c\u0010\u001b\u001a(\u0010\u001e\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001d\u001a\u00028\u0000H\u0087@¢\u0006\u0004\b\u001e\u0010\u001f\u001a \u0010 \u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b \u0010\u001b\u001a(\u0010!\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u001d\u001a\u00028\u0000H\u0087@¢\u0006\u0004\b!\u0010\u001f\u001a\"\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b\"\u0010\u001b\u001a \u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b#\u0010\u001b\u001a\"\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b$\u0010\u001b\u001a7\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010%\u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)\u001aS\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010.\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0007¢\u0006\u0004\b/\u00100\u001aS\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010.\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0001¢\u0006\u0004\b1\u00100\u001ah\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&27\u0010.\u001a3\b\u0001\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-02H\u0007¢\u0006\u0004\b3\u00104\u001aS\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010.\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0007¢\u0006\u0004\b5\u00100\u001a+\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0000*\u00020-*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0001¢\u0006\u0004\b6\u00107\u001a@\u00109\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020-\"\u0010\b\u0001\u00109*\n\u0012\u0006\b\u0000\u0012\u00028\u000008*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00042\u0006\u0010:\u001a\u00028\u0001H\u0087@¢\u0006\u0004\b9\u0010;\u001a>\u0010=\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020-\"\u000e\b\u0001\u00109*\b\u0012\u0004\u0012\u00028\u00000<*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00042\u0006\u0010:\u001a\u00028\u0001H\u0087@¢\u0006\u0004\b=\u0010>\u001a7\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010%\u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b?\u0010)\u001aS\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010.\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0007¢\u0006\u0004\b@\u00100\u001a8\u0010A\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u00109*\b\u0012\u0004\u0012\u00028\u00000<*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010:\u001a\u00028\u0001H\u0081@¢\u0006\u0004\bA\u0010>\u001a:\u0010B\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u00109*\n\u0012\u0006\b\u0000\u0012\u00028\u000008*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010:\u001a\u00028\u0001H\u0081@¢\u0006\u0004\bB\u0010;\u001a>\u0010F\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010E\"\u0004\b\u0000\u0010!\"\u0004\b\u0001\u0010C*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010D0\u0004H\u0087@¢\u0006\u0004\bF\u0010\u001b\u001aT\u0010I\u001a\u00028\u0002\"\u0004\b\u0000\u0010!\"\u0004\b\u0001\u0010C\"\u0018\b\u0002\u0010H*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010G*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010D0\u00042\u0006\u0010:\u001a\u00028\u0002H\u0081@¢\u0006\u0004\bI\u0010J\u001a&\u0010L\u001a\b\u0012\u0004\u0012\u00028\u00000K\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\bL\u0010\u001b\u001a&\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000M\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\bN\u0010\u001b\u001a_\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2(\u0010O\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0007¢\u0006\u0004\bP\u00100\u001aY\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010O\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0001¢\u0006\u0004\bH\u00100\u001an\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&27\u0010O\u001a3\b\u0001\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010+\u0012\u0006\u0012\u0004\u0018\u00010-02H\u0001¢\u0006\u0004\bQ\u00104\u001at\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00020-*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&29\u0010O\u001a5\b\u0001\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010-02H\u0007¢\u0006\u0004\bR\u00104\u001a_\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00020-*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2$\u0010O\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0007¢\u0006\u0004\bS\u00100\u001a5\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000T0\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\bU\u0010V\u001a%\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007¢\u0006\u0004\bW\u00107\u001aY\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010!*\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010'\u001a\u00020&2\"\u0010X\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010+\u0012\u0006\u0012\u0004\u0018\u00010-0*H\u0001¢\u0006\u0004\b%\u00100\u001a&\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000Y\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0081@¢\u0006\u0004\bZ\u0010\u001b\u001a \u0010[\u001a\u00020,\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b[\u0010\u001b\u001a \u0010\\\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\b\\\u0010\u001b\u001a>\u0010`\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\u0010_\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000]j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`^H\u0087@¢\u0006\u0004\b`\u0010a\u001a>\u0010C\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001a\u0010_\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000]j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`^H\u0087@¢\u0006\u0004\bC\u0010a\u001a \u0010b\u001a\u00020,\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0087@¢\u0006\u0004\bb\u0010\u001b\u001a+\u0010c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0000*\u00020-*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0007¢\u0006\u0004\bc\u00107\u001aF\u0010e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010D0\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0087\u0004¢\u0006\u0004\be\u0010f\u001a\u0081\u0001\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010C*\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010'\u001a\u00020&26\u0010O\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(g\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(h\u0012\u0004\u0012\u00028\u00020*H\u0001¢\u0006\u0004\bi\u0010j\u001a8\u0010k\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\u0013*\u0006\u0012\u0002\b\u00030\u0004H\u0001¢\u0006\u0004\bk\u0010l¨\u0006m"}, d2 = {"E", "R", "Lkotlinx/coroutines/channels/d;", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/l0;", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlinx/coroutines/channels/d;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "action", "f", "(Lkotlinx/coroutines/channels/d;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channels", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "j", "([Lkotlinx/coroutines/channels/l0;)Lkotlin/jvm/functions/Function1;", "", "index", "t", "(Lkotlinx/coroutines/channels/l0;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "element", "I", "(Lkotlinx/coroutines/channels/l0;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J", "K", "L", "Y", "Z", "n", "Lkotlin/coroutines/CoroutineContext;", "context", "p", "(Lkotlinx/coroutines/channels/l0;ILkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/channels/l0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "r", "(Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/l0;", "v", "Lkotlin/Function3;", "x", "(Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/channels/l0;", "z", "B", "(Lkotlinx/coroutines/channels/l0;)Lkotlinx/coroutines/channels/l0;", "", "C", "destination", "(Lkotlinx/coroutines/channels/l0;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/m0;", "D", "(Lkotlinx/coroutines/channels/l0;Lkotlinx/coroutines/channels/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "c0", "e0", "f0", "V", "Lkotlin/Pair;", "", "h0", "", "M", "g0", "(Lkotlinx/coroutines/channels/l0;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "i0", "", "k0", "transform", "G", "O", "Q", "S", "Lkotlin/collections/IndexedValue;", "l0", "(Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/channels/l0;", "m", "selector", "", "j0", "d", "l", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "U", "(Lkotlinx/coroutines/channels/l0;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "X", "other", "n0", "(Lkotlinx/coroutines/channels/l0;Lkotlinx/coroutines/channels/l0;)Lkotlinx/coroutines/channels/l0;", "a", "b", "o0", "(Lkotlinx/coroutines/channels/l0;Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/l0;", "h", "(Lkotlinx/coroutines/channels/l0;)Lkotlin/jvm/functions/Function1;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/channels/ChannelsKt")
@SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n24#1,5:510\n94#2,8:515\n94#2,8:523\n94#2,8:531\n94#2,8:539\n160#2:547\n94#2,3:548\n161#2:551\n101#2:552\n162#2:553\n97#2,3:554\n94#2,8:557\n160#2:565\n94#2,3:566\n161#2,2:569\n101#2:571\n97#2,3:572\n94#2,8:575\n94#2,8:583\n94#2,8:591\n160#2:599\n94#2,3:600\n161#2,2:603\n101#2:605\n97#2,3:606\n160#2:609\n94#2,3:610\n161#2,2:613\n101#2:615\n97#2,3:616\n160#2:619\n94#2,3:620\n161#2,2:623\n101#2:625\n97#2,3:626\n160#2:629\n94#2,3:630\n161#2,2:633\n101#2:635\n97#2,3:636\n160#2:639\n94#2,3:640\n161#2,2:643\n101#2:645\n97#2,3:646\n94#2,8:649\n160#2:657\n94#2,3:658\n161#2,2:661\n101#2:663\n97#2,3:664\n94#2,8:667\n94#2,8:675\n94#2,8:683\n1#3:691\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt\n*L\n40#1:510,5\n64#1:515,8\n79#1:523,8\n93#1:531,8\n103#1:539,8\n114#1:547\n114#1:548,3\n114#1:551\n114#1:552\n114#1:553\n114#1:554,3\n125#1:557,8\n140#1:565\n140#1:566,3\n140#1:569,2\n140#1:571\n140#1:572,3\n151#1:575,8\n164#1:583,8\n177#1:591,8\n262#1:599\n262#1:600,3\n262#1:603,2\n262#1:605\n262#1:606,3\n271#1:609\n271#1:610,3\n271#1:613,2\n271#1:615\n271#1:616,3\n307#1:619\n307#1:620,3\n307#1:623,2\n307#1:625\n307#1:626,3\n315#1:629\n315#1:630,3\n315#1:633,2\n315#1:635\n315#1:636,3\n328#1:639\n328#1:640,3\n328#1:643,2\n328#1:645\n328#1:646,3\n433#1:649,8\n441#1:657\n441#1:658,3\n441#1:661,2\n441#1:663\n441#1:664,3\n448#1:667,8\n462#1:675,8\n476#1:683,8\n*E\n"})
final /* synthetic */ class b0 {

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {434}, m = "any", n = {"$this$consume$iv"}, s = {"L$0"})
    static final class a<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f108959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f108960c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108959b = obj;
            this.f108960c |= Integer.MIN_VALUE;
            return b0.d(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0}, l = {477}, m = "none", n = {"$this$consume$iv"}, s = {"L$0"})
    static final class a0<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f108962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f108963c;

        a0(Continuation<? super a0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108962b = obj;
            this.f108963c |= Integer.MIN_VALUE;
            return b0.W(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {41}, m = "consumeEach", n = {"action", "channel$iv"}, s = {"L$0", "L$1"})
    static final class b<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f108967d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f108968e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108967d = obj;
            this.f108968e |= Integer.MIN_VALUE;
            return b0.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.b0$b0, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0001H\n"}, d2 = {"<anonymous>", "E", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$requireNoNulls$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C1159b0 extends SuspendLambda implements Function2<Object, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f108969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f108970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l0<Object> f108971c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1159b0(l0<Object> l0Var, Continuation<? super C1159b0> continuation) {
            super(2, continuation);
            this.f108971c = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1159b0 c1159b0 = new C1159b0(this.f108971c, continuation);
            c1159b0.f108970b = obj;
            return c1159b0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f108969a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Object obj2 = this.f108970b;
            if (obj2 != null) {
                return obj2;
            }
            throw new IllegalArgumentException("null element found in " + this.f108971c + org.apache.commons.io.j.f116242a);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation<Object> continuation) {
            return ((C1159b0) create(obj, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "count", n = {"count", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    static final class c<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f108975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f108976e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108975d = obj;
            this.f108976e |= Integer.MIN_VALUE;
            return b0.l(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117641a3, org.objectweb.asm.w.f117656d3}, m = "single", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class c0<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f108979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f108980d;

        c0(Continuation<? super c0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108979c = obj;
            this.f108980d |= Integer.MIN_VALUE;
            return b0.Y(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n"}, d2 = {"<anonymous>", "E", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinct$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<Object, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f108981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f108982b;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(2, continuation);
            dVar.f108982b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f108981a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return this.f108982b;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation<Object> continuation) {
            return ((d) create(obj, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.f117721q3}, m = "singleOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "single"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class d0<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f108985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f108986d;

        d0(Continuation<? super d0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f108985c = obj;
            this.f108986d |= Integer.MIN_VALUE;
            return b0.Z(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {HttpStatus.SC_EXPECTATION_FAILED, 418, 420}, m = "invokeSuspend", n = {"$this$produce", "keys", "$this$produce", "keys", "e", "$this$produce", "keys", "k"}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
    static final class e<E> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f108990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f108991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l0<E> f108992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<E, Continuation<? super K>, Object> f108993g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(l0<? extends E> l0Var, Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f108992f = l0Var;
            this.f108993g = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f108992f, this.f108993g, continuation);
            eVar.f108991e = obj;
            return eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0077 A[PHI: r1 r5 r6 r11
          0x0077: PHI (r1v5 kotlinx.coroutines.channels.r<E>) = (r1v6 kotlinx.coroutines.channels.r<E>), (r1v11 kotlinx.coroutines.channels.r<E>) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x0077: PHI (r5v6 ??) = (r5v18 ??), (r5v19 ??) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x0077: PHI (r6v3 ??) = (r6v19 ??), (r6v20 ??) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
          0x0077: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v19 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.HashSet] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v4 */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v6 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlinx.coroutines.channels.m0] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009f -> B:29:0x00b8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b2 -> B:28:0x00b4). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r52;
            kotlinx.coroutines.channels.r<E> it;
            ?? r62;
            ?? r72;
            ?? r63;
            Object obj2;
            boolean zContains;
            ?? r64;
            ?? r53;
            ?? r73;
            ?? r65;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f108990d;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f108991e;
                HashSet hashSet = new HashSet();
                r52 = hashSet;
                it = this.f108992f.iterator();
                r62 = j0Var;
                this.f108991e = r62;
                this.f108987a = r52;
                this.f108988b = it;
                this.f108989c = null;
                this.f108990d = 1;
                obj = it.c(this);
                r53 = r52;
                r64 = r62;
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    Object obj3 = this.f108989c;
                    kotlinx.coroutines.channels.r<E> rVar = (kotlinx.coroutines.channels.r) this.f108988b;
                    HashSet hashSet2 = (HashSet) this.f108987a;
                    kotlinx.coroutines.channels.j0 j0Var2 = (kotlinx.coroutines.channels.j0) this.f108991e;
                    ResultKt.n(obj);
                    obj2 = obj3;
                    it = rVar;
                    r63 = hashSet2;
                    r72 = j0Var2;
                    zContains = r63.contains(obj);
                    r65 = r63;
                    r73 = r72;
                    if (!zContains) {
                    }
                    r52 = r65;
                    r62 = r73;
                    this.f108991e = r62;
                    this.f108987a = r52;
                    this.f108988b = it;
                    this.f108989c = null;
                    this.f108990d = 1;
                    obj = it.c(this);
                    r53 = r52;
                    r64 = r62;
                    if (obj != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj4 = this.f108989c;
                kotlinx.coroutines.channels.r<E> rVar2 = (kotlinx.coroutines.channels.r) this.f108988b;
                HashSet hashSet3 = (HashSet) this.f108987a;
                kotlinx.coroutines.channels.j0 j0Var3 = (kotlinx.coroutines.channels.j0) this.f108991e;
                ResultKt.n(obj);
                ?? r66 = hashSet3;
                ?? r74 = j0Var3;
                r66.add(obj4);
                it = rVar2;
                r65 = r66;
                r73 = r74;
                r52 = r65;
                r62 = r73;
                this.f108991e = r62;
                this.f108987a = r52;
                this.f108988b = it;
                this.f108989c = null;
                this.f108990d = 1;
                obj = it.c(this);
                r53 = r52;
                r64 = r62;
                if (obj != coroutineSingletons) {
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    Function2 function2 = this.f108993g;
                    this.f108991e = r64;
                    this.f108987a = r53;
                    this.f108988b = it;
                    this.f108989c = next;
                    this.f108990d = 2;
                    Object objInvoke = function2.invoke(next, this);
                    if (objInvoke != coroutineSingletons) {
                        ?? r92 = r53;
                        obj2 = next;
                        obj = objInvoke;
                        r72 = r64;
                        r63 = r92;
                        zContains = r63.contains(obj);
                        r65 = r63;
                        r73 = r72;
                        if (!zContains) {
                            this.f108991e = r72;
                            this.f108987a = r63;
                            this.f108988b = it;
                            this.f108989c = obj;
                            this.f108990d = 3;
                            if (r72.r0(obj2, this) != coroutineSingletons) {
                                rVar2 = it;
                                obj4 = obj;
                                r66 = r63;
                                r74 = r72;
                                r66.add(obj4);
                                it = rVar2;
                                r65 = r66;
                                r73 = r74;
                            }
                        }
                        r52 = r65;
                        r62 = r73;
                        this.f108991e = r62;
                        this.f108987a = r52;
                        this.f108988b = it;
                        this.f108989c = null;
                        this.f108990d = 1;
                        obj = it.c(this);
                        r53 = r52;
                        r64 = r62;
                        if (obj != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            it = (kotlinx.coroutines.channels.r) this.f108988b;
            HashSet hashSet4 = (HashSet) this.f108987a;
            kotlinx.coroutines.channels.j0 j0Var4 = (kotlinx.coroutines.channels.j0) this.f108991e;
            ResultKt.n(obj);
            r53 = hashSet4;
            r64 = j0Var4;
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super E> j0Var, Continuation<? super Unit> continuation) {
            return ((e) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {284, 285}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "remaining"}, s = {"L$0", "I$0", "L$0", "I$0"})
    @SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$take$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
    static final class e0 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f108994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f108995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f108996c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f108997d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f108998e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l0<Object> f108999f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(int i10, l0<Object> l0Var, Continuation<? super e0> continuation) {
            super(2, continuation);
            this.f108998e = i10;
            this.f108999f = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e0 e0Var = new e0(this.f108998e, this.f108999f, continuation);
            e0Var.f108997d = obj;
            return e0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
        
            if (r5.r0(r8, r7) == r0) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0076 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.j0 j0Var;
            int i10;
            kotlinx.coroutines.channels.r<Object> it;
            kotlinx.coroutines.channels.j0 j0Var2;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f108996c;
            if (i11 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f108997d;
                i10 = this.f108998e;
                if (i10 == 0) {
                    return Unit.f107790a;
                }
                if (!(i10 >= 0)) {
                    throw new IllegalArgumentException(y4.a("Requested element count ", i10, " is less than zero.").toString());
                }
                it = this.f108999f.iterator();
                this.f108997d = j0Var;
                this.f108994a = it;
                this.f108995b = i10;
                this.f108996c = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f108995b;
                it = (kotlinx.coroutines.channels.r) this.f108994a;
                j0Var2 = (kotlinx.coroutines.channels.j0) this.f108997d;
                ResultKt.n(obj);
                j0Var = j0Var2;
                i10--;
                if (i10 == 0) {
                    return Unit.f107790a;
                }
                this.f108997d = j0Var;
                this.f108994a = it;
                this.f108995b = i10;
                this.f108996c = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                    j0Var2 = j0Var;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    this.f108997d = j0Var2;
                    this.f108994a = it;
                    this.f108995b = i10;
                    this.f108996c = 2;
                }
                return coroutineSingletons;
            }
            i10 = this.f108995b;
            it = (kotlinx.coroutines.channels.r) this.f108994a;
            j0Var2 = (kotlinx.coroutines.channels.j0) this.f108997d;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((e0) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", i = {0, 0, 1, 2}, l = {org.objectweb.asm.w.C3, 199, 200}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "$this$produce"}, s = {"L$0", "I$0", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$drop$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,509:1\n1#2:510\n*E\n"})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f109003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f109004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109005f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10, l0<Object> l0Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f109004e = i10;
            this.f109005f = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f109004e, this.f109005f, continuation);
            fVar.f109003d = obj;
            return fVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        
            if (r9 == r0) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
        
            if (r1 == 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
        
            if (r4.r0(r9, r8) == r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0063 -> B:23:0x0066). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a2 -> B:8:0x001a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.j0 j0Var;
            int i10;
            kotlinx.coroutines.channels.r<Object> it;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r<Object> it2;
            kotlinx.coroutines.channels.j0 j0Var3;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f109002c;
            if (i11 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f109003d;
                i10 = this.f109004e;
                if (!(i10 >= 0)) {
                    throw new IllegalArgumentException(y4.a("Requested element count ", i10, " is less than zero.").toString());
                }
                if (i10 > 0) {
                    it = this.f109005f.iterator();
                    j0Var2 = j0Var;
                    this.f109003d = j0Var2;
                    this.f109000a = it;
                    this.f109001b = i10;
                    this.f109002c = 1;
                    obj = it.c(this);
                }
                it2 = this.f109005f.iterator();
                this.f109003d = j0Var;
                this.f109000a = it2;
                this.f109002c = 2;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 == 1) {
                i10 = this.f109001b;
                it = (kotlinx.coroutines.channels.r) this.f109000a;
                j0Var2 = (kotlinx.coroutines.channels.j0) this.f109003d;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    it.next();
                    i10--;
                }
                j0Var = j0Var2;
                it2 = this.f109005f.iterator();
                this.f109003d = j0Var;
                this.f109000a = it2;
                this.f109002c = 2;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (kotlinx.coroutines.channels.r) this.f109000a;
                j0Var3 = (kotlinx.coroutines.channels.j0) this.f109003d;
                ResultKt.n(obj);
                j0Var = j0Var3;
                this.f109003d = j0Var;
                this.f109000a = it2;
                this.f109002c = 2;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                    j0Var3 = j0Var;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it2.next();
                    this.f109003d = j0Var3;
                    this.f109000a = it2;
                    this.f109002c = 3;
                }
                return coroutineSingletons;
            }
            it2 = (kotlinx.coroutines.channels.r) this.f109000a;
            j0Var3 = (kotlinx.coroutines.channels.j0) this.f109003d;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((f) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {299, 300, 301}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    static final class f0 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f109009d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109010e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<Object, Continuation<? super Boolean>, Object> f109011f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f0(l0<Object> l0Var, Function2<Object, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.f109010e = l0Var;
            this.f109011f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f0 f0Var = new f0(this.f109010e, this.f109011f, continuation);
            f0Var.f109009d = obj;
            return f0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0095 -> B:13:0x004b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.r<Object> it;
            kotlinx.coroutines.channels.j0 j0Var;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r<Object> rVar;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109008c;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var3 = (kotlinx.coroutines.channels.j0) this.f109009d;
                it = this.f109010e.iterator();
                j0Var = j0Var3;
            } else {
                if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f109006a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109009d;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    Function2<Object, Continuation<? super Boolean>, Object> function2 = this.f109011f;
                    this.f109009d = j0Var;
                    this.f109006a = it;
                    this.f109007b = next;
                    this.f109008c = 2;
                    Object objInvoke = function2.invoke(next, this);
                    if (objInvoke != coroutineSingletons) {
                        kotlinx.coroutines.channels.r<Object> rVar2 = it;
                        obj2 = next;
                        obj = objInvoke;
                        j0Var2 = j0Var;
                        rVar = rVar2;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 == 2) {
                    obj2 = this.f109007b;
                    rVar = (kotlinx.coroutines.channels.r) this.f109006a;
                    j0Var2 = (kotlinx.coroutines.channels.j0) this.f109009d;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    this.f109009d = j0Var2;
                    this.f109006a = rVar;
                    this.f109007b = null;
                    this.f109008c = 3;
                    if (j0Var2.r0(obj2, this) != coroutineSingletons) {
                        it = rVar;
                        j0Var = j0Var2;
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f109006a;
                j0Var = (kotlinx.coroutines.channels.j0) this.f109009d;
                ResultKt.n(obj);
            }
            this.f109009d = j0Var;
            this.f109006a = it;
            this.f109008c = 1;
            obj = it.c(this);
            if (obj != coroutineSingletons) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((f0) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", i = {0, 1, 1, 2, 3, 4}, l = {211, 212, 213, 217, 218}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0", "L$0", "L$0"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f109015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<Object, Continuation<? super Boolean>, Object> f109017f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(l0<Object> l0Var, Function2<Object, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f109016e = l0Var;
            this.f109017f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f109016e, this.f109017f, continuation);
            gVar.f109015d = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00eb, code lost:
        
            if (r4.r0(r12, r11) == r0) goto L45;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[PHI: r1 r8 r12
          0x005f: PHI (r1v3 kotlinx.coroutines.channels.r<java.lang.Object>) = (r1v5 kotlinx.coroutines.channels.r<java.lang.Object>), (r1v15 kotlinx.coroutines.channels.r<java.lang.Object>) binds: [B:21:0x007d, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x005f: PHI (r8v1 kotlinx.coroutines.channels.j0) = (r8v4 kotlinx.coroutines.channels.j0), (r8v8 kotlinx.coroutines.channels.j0) binds: [B:21:0x007d, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]
          0x005f: PHI (r12v3 java.lang.Object) = (r12v8 java.lang.Object), (r12v0 java.lang.Object) binds: [B:21:0x007d, B:17:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009e -> B:16:0x0052). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00eb -> B:10:0x0021). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.r<Object> it;
            kotlinx.coroutines.channels.j0 j0Var;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r<Object> it2;
            kotlinx.coroutines.channels.j0 j0Var3;
            kotlinx.coroutines.channels.r<Object> rVar;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109014c;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var4 = (kotlinx.coroutines.channels.j0) this.f109015d;
                it = this.f109016e.iterator();
                j0Var = j0Var4;
                this.f109015d = j0Var;
                this.f109012a = it;
                this.f109013b = null;
                this.f109014c = 1;
                obj = it.c(this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                it = (kotlinx.coroutines.channels.r) this.f109012a;
                j0Var = (kotlinx.coroutines.channels.j0) this.f109015d;
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var5 = j0Var;
                kotlinx.coroutines.channels.r<Object> rVar2 = it;
                j0Var2 = j0Var5;
                if (((Boolean) obj).booleanValue()) {
                }
                it2 = this.f109016e.iterator();
                this.f109015d = j0Var2;
                this.f109012a = it2;
                this.f109014c = 4;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 == 2) {
                Object obj2 = this.f109013b;
                kotlinx.coroutines.channels.r<Object> rVar3 = (kotlinx.coroutines.channels.r) this.f109012a;
                kotlinx.coroutines.channels.j0 j0Var6 = (kotlinx.coroutines.channels.j0) this.f109015d;
                ResultKt.n(obj);
                kotlinx.coroutines.channels.r<Object> rVar4 = rVar3;
                Object obj3 = obj2;
                it = rVar4;
                if (((Boolean) obj).booleanValue()) {
                    this.f109015d = j0Var6;
                    this.f109012a = null;
                    this.f109013b = null;
                    this.f109014c = 3;
                    if (j0Var6.r0(obj3, this) != coroutineSingletons) {
                        j0Var2 = j0Var6;
                        it2 = this.f109016e.iterator();
                        this.f109015d = j0Var2;
                        this.f109012a = it2;
                        this.f109014c = 4;
                        objC = it2.c(this);
                        if (objC != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                j0Var = j0Var6;
                this.f109015d = j0Var;
                this.f109012a = it;
                this.f109013b = null;
                this.f109014c = 1;
                obj = it.c(this);
                if (obj != coroutineSingletons) {
                    kotlinx.coroutines.channels.j0 j0Var52 = j0Var;
                    kotlinx.coroutines.channels.r<Object> rVar22 = it;
                    j0Var2 = j0Var52;
                    if (((Boolean) obj).booleanValue()) {
                        Object next = rVar22.next();
                        Function2<Object, Continuation<? super Boolean>, Object> function2 = this.f109017f;
                        this.f109015d = j0Var2;
                        this.f109012a = rVar22;
                        this.f109013b = next;
                        this.f109014c = 2;
                        Object objInvoke = function2.invoke(next, this);
                        if (objInvoke != coroutineSingletons) {
                            rVar4 = rVar22;
                            obj3 = next;
                            obj = objInvoke;
                            j0Var6 = j0Var2;
                            it = rVar4;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                    }
                    it2 = this.f109016e.iterator();
                    this.f109015d = j0Var2;
                    this.f109012a = it2;
                    this.f109014c = 4;
                    objC = it2.c(this);
                    if (objC != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i10 == 3) {
                j0Var2 = (kotlinx.coroutines.channels.j0) this.f109015d;
                ResultKt.n(obj);
                it2 = this.f109016e.iterator();
                this.f109015d = j0Var2;
                this.f109012a = it2;
                this.f109014c = 4;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (kotlinx.coroutines.channels.r) this.f109012a;
                j0Var3 = (kotlinx.coroutines.channels.j0) this.f109015d;
                ResultKt.n(obj);
                it2 = rVar;
                j0Var2 = j0Var3;
                this.f109015d = j0Var2;
                this.f109012a = it2;
                this.f109014c = 4;
                objC = it2.c(this);
                if (objC != coroutineSingletons) {
                    kotlinx.coroutines.channels.j0 j0Var7 = j0Var2;
                    rVar = it2;
                    obj = objC;
                    j0Var3 = j0Var7;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next2 = rVar.next();
                    this.f109015d = j0Var3;
                    this.f109012a = rVar;
                    this.f109014c = 5;
                }
                return coroutineSingletons;
            }
            rVar = (kotlinx.coroutines.channels.r) this.f109012a;
            j0Var3 = (kotlinx.coroutines.channels.j0) this.f109015d;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((g) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {514, 308}, m = "toChannel", n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class g0<E, C extends m0<? super E>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109022e;

        g0(Continuation<? super g0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109021d = obj;
            this.f109022e |= Integer.MIN_VALUE;
            return b0.e0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {org.objectweb.asm.d0.f117360p}, m = "elementAt", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    static final class h<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109028f;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109027e = obj;
            this.f109028f |= Integer.MIN_VALUE;
            return b0.t(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "toCollection", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    static final class h0<E, C extends Collection<? super E>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109033e;

        h0(Continuation<? super h0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109032d = obj;
            this.f109033e |= Integer.MIN_VALUE;
            return b0.f0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {org.objectweb.asm.w.f117744v1}, m = "elementAtOrNull", n = {"$this$consume$iv", "index", "count"}, s = {"L$0", "I$0", "I$1"})
    static final class i<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109037d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109038e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109039f;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109038e = obj;
            this.f109039f |= Integer.MIN_VALUE;
            return b0.u(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "toMap", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    static final class i0<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109044e;

        i0(Continuation<? super i0> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109043d = obj;
            this.f109044e |= Integer.MIN_VALUE;
            return b0.g0(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", i = {0, 1, 1, 2}, l = {228, 229, 229}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce"}, s = {"L$0", "L$0", "L$2", "L$0"})
    static final class j<E> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f109048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l0<E> f109049e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<E, Continuation<? super Boolean>, Object> f109050f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        j(l0<? extends E> l0Var, Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f109049e = l0Var;
            this.f109050f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f109049e, this.f109050f, continuation);
            jVar.f109048d = obj;
            return jVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x004f, code lost:
        
            r6 = r7;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v13, types: [kotlinx.coroutines.channels.j0] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3 */
        /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlinx.coroutines.channels.m0] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r8v0 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.r<E> it;
            ?? r62;
            ?? r72;
            Object obj2;
            ?? r63;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109047c;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f109048d;
                it = this.f109049e.iterator();
                r62 = j0Var;
            } else {
                if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f109045a;
                    kotlinx.coroutines.channels.j0 j0Var2 = (kotlinx.coroutines.channels.j0) this.f109048d;
                    ResultKt.n(obj);
                    r63 = j0Var2;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    E next = it.next();
                    Function2<E, Continuation<? super Boolean>, Object> function2 = this.f109050f;
                    this.f109048d = r63;
                    this.f109045a = it;
                    this.f109046b = next;
                    this.f109047c = 2;
                    Object objInvoke = function2.invoke(next, this);
                    if (objInvoke != coroutineSingletons) {
                        ?? r82 = r63;
                        obj2 = next;
                        obj = objInvoke;
                        r72 = r82;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 == 2) {
                    Object obj3 = this.f109046b;
                    kotlinx.coroutines.channels.r<E> rVar = (kotlinx.coroutines.channels.r) this.f109045a;
                    kotlinx.coroutines.channels.j0 j0Var3 = (kotlinx.coroutines.channels.j0) this.f109048d;
                    ResultKt.n(obj);
                    obj2 = obj3;
                    it = rVar;
                    r72 = j0Var3;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f109048d = r72;
                        this.f109045a = it;
                        this.f109046b = null;
                        this.f109047c = 3;
                        if (r72.r0(obj2, this) != coroutineSingletons) {
                            r62 = r72;
                        }
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (kotlinx.coroutines.channels.r) this.f109045a;
                    r62 = (kotlinx.coroutines.channels.j0) this.f109048d;
                    ResultKt.n(obj);
                }
            }
            this.f109048d = r62;
            this.f109045a = it;
            this.f109046b = null;
            this.f109047c = 1;
            obj = it.c(this);
            r63 = r62;
            if (obj != coroutineSingletons) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super E> j0Var, Continuation<? super Unit> continuation) {
            return ((j) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "Lkotlin/collections/IndexedValue;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {400, 401}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0"})
    static final class j0 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super IndexedValue<Object>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f109054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109055e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j0(l0<Object> l0Var, Continuation<? super j0> continuation) {
            super(2, continuation);
            this.f109055e = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j0 j0Var = new j0(this.f109055e, continuation);
            j0Var.f109054d = obj;
            return j0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0079 -> B:7:0x001c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.j0 j0Var;
            kotlinx.coroutines.channels.r<Object> it;
            int i10;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r<Object> rVar;
            int i11;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = this.f109053c;
            if (i12 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f109054d;
                it = this.f109055e.iterator();
                i10 = 0;
                this.f109054d = j0Var;
                this.f109051a = it;
                this.f109052b = i10;
                this.f109053c = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i13 = this.f109052b;
                kotlinx.coroutines.channels.r<Object> rVar2 = (kotlinx.coroutines.channels.r) this.f109051a;
                j0Var2 = (kotlinx.coroutines.channels.j0) this.f109054d;
                ResultKt.n(obj);
                i10 = i13;
                it = rVar2;
                j0Var = j0Var2;
                this.f109054d = j0Var;
                this.f109051a = it;
                this.f109052b = i10;
                this.f109053c = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                    j0Var2 = j0Var;
                    obj = objC;
                    int i14 = i10;
                    rVar = it;
                    i11 = i14;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    int i15 = i11 + 1;
                    IndexedValue indexedValue = new IndexedValue(i11, rVar.next());
                    this.f109054d = j0Var2;
                    this.f109051a = rVar;
                    this.f109052b = i15;
                    this.f109053c = 2;
                    if (j0Var2.r0(indexedValue, this) != coroutineSingletons) {
                        it = rVar;
                        i10 = i15;
                        j0Var = j0Var2;
                        this.f109054d = j0Var;
                        this.f109051a = it;
                        this.f109052b = i10;
                        this.f109053c = 1;
                        objC = it.c(this);
                        if (objC != coroutineSingletons) {
                        }
                    }
                }
                return coroutineSingletons;
            }
            i11 = this.f109052b;
            rVar = (kotlinx.coroutines.channels.r) this.f109051a;
            j0Var2 = (kotlinx.coroutines.channels.j0) this.f109054d;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super IndexedValue<Object>> j0Var, Continuation<? super Unit> continuation) {
            return ((j0) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {241, 242, 242}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "e", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"})
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f109060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<Integer, Object, Continuation<? super Boolean>, Object> f109062g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(l0<Object> l0Var, Function3<? super Integer, Object, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f109061f = l0Var;
            this.f109062g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f109061f, this.f109062g, continuation);
            kVar.f109060e = obj;
            return kVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
        
            r7 = r8;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.r<Object> it;
            int i10;
            kotlinx.coroutines.channels.j0 j0Var;
            kotlinx.coroutines.channels.j0 j0Var2;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f109059d;
            if (i11 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var3 = (kotlinx.coroutines.channels.j0) this.f109060e;
                it = this.f109061f.iterator();
                i10 = 0;
                j0Var = j0Var3;
            } else {
                if (i11 == 1) {
                    i10 = this.f109058c;
                    it = (kotlinx.coroutines.channels.r) this.f109056a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109060e;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    Function3<Integer, Object, Continuation<? super Boolean>, Object> function3 = this.f109062g;
                    int i12 = i10 + 1;
                    Integer num = new Integer(i10);
                    this.f109060e = j0Var;
                    this.f109056a = it;
                    this.f109057b = next;
                    this.f109058c = i12;
                    this.f109059d = 2;
                    Object objR = function3.r(num, next, this);
                    if (objR != coroutineSingletons) {
                        j0Var2 = j0Var;
                        obj2 = next;
                        obj = objR;
                        i10 = i12;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i11 == 2) {
                    i10 = this.f109058c;
                    Object obj3 = this.f109057b;
                    kotlinx.coroutines.channels.r<Object> rVar = (kotlinx.coroutines.channels.r) this.f109056a;
                    j0Var2 = (kotlinx.coroutines.channels.j0) this.f109060e;
                    ResultKt.n(obj);
                    obj2 = obj3;
                    it = rVar;
                    if (!((Boolean) obj).booleanValue()) {
                        this.f109060e = j0Var2;
                        this.f109056a = it;
                        this.f109057b = null;
                        this.f109058c = i10;
                        this.f109059d = 3;
                        if (j0Var2.r0(obj2, this) != coroutineSingletons) {
                            j0Var = j0Var2;
                        }
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f109058c;
                    it = (kotlinx.coroutines.channels.r) this.f109056a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109060e;
                    ResultKt.n(obj);
                }
            }
            this.f109060e = j0Var;
            this.f109056a = it;
            this.f109057b = null;
            this.f109058c = i10;
            this.f109059d = 1;
            obj = it.c(this);
            if (obj != coroutineSingletons) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((k) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"V", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {514, 499, 501}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consume$iv$iv", "$this$produce", "otherIterator", "$this$consume$iv$iv", "element1", "$this$produce", "otherIterator", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$5", "L$0", "L$1", "L$3"})
    @SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,509:1\n160#2:510\n94#2,3:511\n161#2,2:514\n101#2:516\n97#2,3:517\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$zip$2\n*L\n498#1:510\n498#1:511,3\n498#1:514,2\n498#1:516\n498#1:517,3\n*E\n"})
    static final class k0<V> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super V>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109064b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109066d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f109067e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109068f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f109069g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l0<R> f109070h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ l0<E> f109071i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<E, R, V> f109072j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k0(l0<? extends R> l0Var, l0<? extends E> l0Var2, Function2<? super E, ? super R, ? extends V> function2, Continuation<? super k0> continuation) {
            super(2, continuation);
            this.f109070h = l0Var;
            this.f109071i = l0Var2;
            this.f109072j = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k0 k0Var = new k0(this.f109070h, this.f109071i, this.f109072j, continuation);
            k0Var.f109069g = obj;
            return k0Var;
        }

        /* JADX WARN: Code restructure failed: missing block: B:52:0x0086, code lost:
        
            r6 = r7;
            r7 = r8;
            r8 = r9;
            r9 = r10;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:39:0x00ed, B:20:0x0069, B:23:0x007e), top: B:50:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00cb A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:33:0x00c3, B:35:0x00cb, B:15:0x0049), top: B:46:0x0049 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ed A[Catch: all -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:39:0x00ed, B:20:0x0069, B:23:0x007e), top: B:50:0x0008 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            l0 l0Var;
            Function2 function2;
            kotlinx.coroutines.channels.r rVar;
            kotlinx.coroutines.channels.r it;
            kotlinx.coroutines.channels.j0 j0Var;
            l0 l0Var2;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r rVar2;
            Function2 function22;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109068f;
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var3 = (kotlinx.coroutines.channels.j0) this.f109069g;
                kotlinx.coroutines.channels.r it2 = this.f109070h.iterator();
                l0Var = this.f109071i;
                function2 = this.f109072j;
                rVar = it2;
                it = l0Var.iterator();
                j0Var = j0Var3;
            } else {
                if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f109066d;
                    l0Var = (l0) this.f109065c;
                    function2 = (Function2) this.f109064b;
                    rVar = (kotlinx.coroutines.channels.r) this.f109063a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109069g;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f107790a;
                        kotlinx.coroutines.channels.x.a(l0Var, null);
                        return unit;
                    }
                    Object next = it.next();
                    this.f109069g = j0Var;
                    this.f109063a = rVar;
                    this.f109064b = function2;
                    this.f109065c = l0Var;
                    this.f109066d = it;
                    this.f109067e = next;
                    this.f109068f = 2;
                    Object objC = rVar.c(this);
                    if (objC != coroutineSingletons) {
                        l0 l0Var3 = l0Var;
                        obj2 = next;
                        obj = objC;
                        j0Var2 = j0Var;
                        rVar2 = rVar;
                        function22 = function2;
                        l0Var2 = l0Var3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                    return coroutineSingletons;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kotlinx.coroutines.channels.x.a(l0Var, th);
                        throw th2;
                    }
                }
                if (i10 == 2) {
                    Object obj3 = this.f109067e;
                    kotlinx.coroutines.channels.r rVar3 = (kotlinx.coroutines.channels.r) this.f109066d;
                    l0Var2 = (l0) this.f109065c;
                    function22 = (Function2) this.f109064b;
                    rVar2 = (kotlinx.coroutines.channels.r) this.f109063a;
                    j0Var2 = (kotlinx.coroutines.channels.j0) this.f109069g;
                    try {
                        ResultKt.n(obj);
                        obj2 = obj3;
                        it = rVar3;
                        if (!((Boolean) obj).booleanValue()) {
                            Object objInvoke = function22.invoke(obj2, rVar2.next());
                            this.f109069g = j0Var2;
                            this.f109063a = rVar2;
                            this.f109064b = function22;
                            this.f109065c = l0Var2;
                            this.f109066d = it;
                            this.f109067e = null;
                            this.f109068f = 3;
                            if (j0Var2.r0(objInvoke, this) != coroutineSingletons) {
                                l0Var = l0Var2;
                                function2 = function22;
                                rVar = rVar2;
                                j0Var = j0Var2;
                            }
                            return coroutineSingletons;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        l0Var = l0Var2;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (kotlinx.coroutines.channels.r) this.f109066d;
                    l0Var = (l0) this.f109065c;
                    function2 = (Function2) this.f109064b;
                    rVar = (kotlinx.coroutines.channels.r) this.f109063a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109069g;
                    ResultKt.n(obj);
                }
            }
            this.f109069g = j0Var;
            this.f109063a = rVar;
            this.f109064b = function2;
            this.f109065c = l0Var;
            this.f109066d = it;
            this.f109067e = null;
            this.f109068f = 1;
            obj = it.c(this);
            if (obj != coroutineSingletons) {
                if (((Boolean) obj).booleanValue()) {
                }
                throw th;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super V> j0Var, Continuation<? super Unit> continuation) {
            return ((k0) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, d2 = {"<anonymous>", "", "E", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNot$1", f = "Deprecated.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<Object, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Object, Continuation<? super Boolean>, Object> f109075c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        l(Function2<Object, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f109075c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f109075c, continuation);
            lVar.f109074b = obj;
            return lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109073a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Object obj2 = this.f109074b;
                Function2<Object, Continuation<? super Boolean>, Object> function2 = this.f109075c;
                this.f109073a = 1;
                obj = function2.invoke(obj2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Boolean.valueOf(!((Boolean) obj).booleanValue());
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
            return ((l) create(obj, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0002H\n"}, d2 = {"<anonymous>", "", "E", "", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNull$1", f = "Deprecated.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class m<E> extends SuspendLambda implements Function2<E, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f109076a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109077b;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = new m(2, continuation);
            mVar.f109077b = obj;
            return mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f109076a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(this.f109077b != null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(E e10, Continuation<? super Boolean> continuation) {
            return ((m) create(e10, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {514}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1"})
    static final class n<E, C extends Collection<? super E>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109082e;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109081d = obj;
            this.f109082e |= Integer.MIN_VALUE;
            return b0.C(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1}, l = {514, 272}, m = "filterNotNullTo", n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class o<E, C extends m0<? super E>> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109087e;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109086d = obj;
            this.f109087e |= Integer.MIN_VALUE;
            return b0.D(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {org.objectweb.asm.w.H1}, m = "first", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    static final class p<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109090c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109091d;

        p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109090c = obj;
            this.f109091d |= Integer.MIN_VALUE;
            return b0.E(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0}, l = {105}, m = "firstOrNull", n = {"$this$consume$iv", "iterator"}, s = {"L$0", "L$1"})
    static final class q<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109095d;

        q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109094c = obj;
            this.f109095d |= Integer.MIN_VALUE;
            return b0.F(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", i = {0, 1, 2}, l = {351, 352, 352}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
    static final class r extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f109098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l0<Object> f109099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<Object, Continuation<? super l0<Object>>, Object> f109100e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        r(l0<Object> l0Var, Function2<Object, ? super Continuation<? super l0<Object>>, ? extends Object> function2, Continuation<? super r> continuation) {
            super(2, continuation);
            this.f109099d = l0Var;
            this.f109100e = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            r rVar = new r(this.f109099d, this.f109100e, continuation);
            rVar.f109098c = obj;
            return rVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:13:0x0049). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.r<Object> it;
            kotlinx.coroutines.channels.j0 j0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109097b;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.channels.j0 j0Var2 = (kotlinx.coroutines.channels.j0) this.f109098c;
                it = this.f109099d.iterator();
                j0Var = j0Var2;
            } else {
                if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f109096a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109098c;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    Function2<Object, Continuation<? super l0<Object>>, Object> function2 = this.f109100e;
                    this.f109098c = j0Var;
                    this.f109096a = it;
                    this.f109097b = 2;
                    obj = function2.invoke(next, this);
                    if (obj != coroutineSingletons) {
                        this.f109098c = j0Var;
                        this.f109096a = it;
                        this.f109097b = 3;
                        if (b0.e0((l0) obj, j0Var, this) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 == 2) {
                    it = (kotlinx.coroutines.channels.r) this.f109096a;
                    j0Var = (kotlinx.coroutines.channels.j0) this.f109098c;
                    ResultKt.n(obj);
                    this.f109098c = j0Var;
                    this.f109096a = it;
                    this.f109097b = 3;
                    if (b0.e0((l0) obj, j0Var, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f109096a;
                j0Var = (kotlinx.coroutines.channels.j0) this.f109098c;
                ResultKt.n(obj);
            }
            this.f109098c = j0Var;
            this.f109096a = it;
            this.f109097b = 1;
            obj = it.c(this);
            if (obj != coroutineSingletons) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<Object> j0Var, Continuation<? super Unit> continuation) {
            return ((r) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0}, l = {514}, m = "indexOf", n = {"element", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class s<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109106f;

        s(Continuation<? super s> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109105e = obj;
            this.f109106f |= Integer.MIN_VALUE;
            return b0.I(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {127, 130}, m = "last", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class t<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109108b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109109c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109110d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109111e;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109110d = obj;
            this.f109111e |= Integer.MIN_VALUE;
            return b0.J(null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 0}, l = {514}, m = "lastIndexOf", n = {"element", "lastIndex", "index", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class u<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f109116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f109117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f109118g;

        u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109117f = obj;
            this.f109118g |= Integer.MIN_VALUE;
            return b0.K(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 1, 1, 1}, l = {153, org.objectweb.asm.w.Q2}, m = "lastOrNull", n = {"$this$consume$iv", "iterator", "$this$consume$iv", "iterator", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class v<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f109122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109123e;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109122d = obj;
            this.f109123e |= Integer.MIN_VALUE;
            return b0.L(null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {514, 363, 363}, m = "invokeSuspend", n = {"$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv", "$this$produce", "$this$consume$iv$iv"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2"})
    @SourceDebugExtension({"SMAP\nDeprecated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n+ 2 Channels.common.kt\nkotlinx/coroutines/channels/ChannelsKt__Channels_commonKt\n*L\n1#1,509:1\n160#2:510\n94#2,3:511\n161#2,2:514\n101#2:516\n97#2,3:517\n*S KotlinDebug\n*F\n+ 1 Deprecated.kt\nkotlinx/coroutines/channels/ChannelsKt__DeprecatedKt$map$1\n*L\n362#1:510\n362#1:511,3\n362#1:514,2\n362#1:516\n362#1:517,3\n*E\n"})
    static final class w<R> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109128e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f109129f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l0<E> f109130g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<E, Continuation<? super R>, Object> f109131h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        w(l0<? extends E> l0Var, Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super w> continuation) {
            super(2, continuation);
            this.f109130g = l0Var;
            this.f109131h = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            w wVar = new w(this.f109130g, this.f109131h, continuation);
            wVar.f109129f = obj;
            return wVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0020, B:24:0x0073, B:28:0x0087, B:30:0x008f, B:38:0x00c3, B:20:0x005d, B:23:0x006c), top: B:45:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00c3 A[Catch: all -> 0x0025, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:8:0x0020, B:24:0x0073, B:28:0x0087, B:30:0x008f, B:38:0x00c3, B:20:0x005d, B:23:0x006c), top: B:45:0x0008 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00be -> B:24:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            l0 l0Var;
            kotlinx.coroutines.channels.j0 j0Var;
            Function2 function2;
            kotlinx.coroutines.channels.r it;
            l0 l0Var2;
            kotlinx.coroutines.channels.j0 j0Var2;
            Function2 function22;
            kotlinx.coroutines.channels.r rVar;
            kotlinx.coroutines.channels.j0 j0Var3;
            kotlinx.coroutines.channels.j0 j0Var4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109128e;
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (i10 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f109129f;
                l0Var = this.f109130g;
                function2 = this.f109131h;
                it = l0Var.iterator();
            } else {
                if (i10 == 1) {
                    it = (kotlinx.coroutines.channels.r) this.f109126c;
                    l0Var = (l0) this.f109125b;
                    function2 = (Function2) this.f109124a;
                    j0Var4 = (kotlinx.coroutines.channels.j0) this.f109129f;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f107790a;
                        kotlinx.coroutines.channels.x.a(l0Var, null);
                        return unit;
                    }
                    Object next = it.next();
                    this.f109129f = j0Var4;
                    this.f109124a = function2;
                    this.f109125b = l0Var;
                    this.f109126c = it;
                    this.f109127d = j0Var4;
                    this.f109128e = 2;
                    obj = function2.invoke(next, this);
                    if (obj != coroutineSingletons) {
                        j0Var2 = j0Var4;
                        function22 = function2;
                        l0Var2 = l0Var;
                        rVar = it;
                        j0Var3 = j0Var2;
                        this.f109129f = j0Var2;
                        this.f109124a = function22;
                        this.f109125b = l0Var2;
                        this.f109126c = rVar;
                        this.f109127d = null;
                        this.f109128e = 3;
                        if (j0Var3.r0(obj, this) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        kotlinx.coroutines.channels.x.a(l0Var, th);
                        throw th2;
                    }
                }
                if (i10 == 2) {
                    j0Var3 = (kotlinx.coroutines.channels.j0) this.f109127d;
                    rVar = (kotlinx.coroutines.channels.r) this.f109126c;
                    l0Var2 = (l0) this.f109125b;
                    function22 = (Function2) this.f109124a;
                    j0Var2 = (kotlinx.coroutines.channels.j0) this.f109129f;
                    try {
                        ResultKt.n(obj);
                        this.f109129f = j0Var2;
                        this.f109124a = function22;
                        this.f109125b = l0Var2;
                        this.f109126c = rVar;
                        this.f109127d = null;
                        this.f109128e = 3;
                        if (j0Var3.r0(obj, this) != coroutineSingletons) {
                            it = rVar;
                            l0Var = l0Var2;
                            function2 = function22;
                            j0Var = j0Var2;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th3) {
                        th = th3;
                        l0Var = l0Var2;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (kotlinx.coroutines.channels.r) this.f109126c;
                    l0Var = (l0) this.f109125b;
                    function2 = (Function2) this.f109124a;
                    kotlinx.coroutines.channels.j0 j0Var5 = (kotlinx.coroutines.channels.j0) this.f109129f;
                    ResultKt.n(obj);
                    j0Var = j0Var5;
                }
            }
            this.f109129f = j0Var;
            this.f109124a = function2;
            this.f109125b = l0Var;
            this.f109126c = it;
            this.f109128e = 1;
            Object objC = it.c(this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            j0Var4 = j0Var;
            obj = objC;
            if (((Boolean) obj).booleanValue()) {
            }
            throw th;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super R> j0Var, Continuation<? super Unit> continuation) {
            return ((w) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", i = {0, 0, 1, 1, 2, 2}, l = {374, 375, 375}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "$this$produce", "index"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    static final class x<R> extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109133b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109135d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f109136e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ l0<E> f109137f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<Integer, E, Continuation<? super R>, Object> f109138g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        x(l0<? extends E> l0Var, Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super x> continuation) {
            super(2, continuation);
            this.f109137f = l0Var;
            this.f109138g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            x xVar = new x(this.f109137f, this.f109138g, continuation);
            xVar.f109136e = obj;
            return xVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00a8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a5 -> B:13:0x0057). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.channels.j0 j0Var;
            kotlinx.coroutines.channels.r it;
            int i10;
            kotlinx.coroutines.channels.j0 j0Var2;
            kotlinx.coroutines.channels.r rVar;
            kotlinx.coroutines.channels.j0 j0Var3;
            kotlinx.coroutines.channels.j0 j0Var4;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f109135d;
            if (i11 == 0) {
                ResultKt.n(obj);
                j0Var = (kotlinx.coroutines.channels.j0) this.f109136e;
                it = this.f109137f.iterator();
                i10 = 0;
            } else {
                if (i11 == 1) {
                    i10 = this.f109134c;
                    it = (kotlinx.coroutines.channels.r) this.f109132a;
                    j0Var4 = (kotlinx.coroutines.channels.j0) this.f109136e;
                    ResultKt.n(obj);
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    Object next = it.next();
                    Function3<Integer, E, Continuation<? super R>, Object> function3 = this.f109138g;
                    int i12 = i10 + 1;
                    Integer num = new Integer(i10);
                    this.f109136e = j0Var4;
                    this.f109132a = it;
                    this.f109133b = j0Var4;
                    this.f109134c = i12;
                    this.f109135d = 2;
                    obj = function3.r(num, next, this);
                    if (obj != coroutineSingletons) {
                        j0Var2 = j0Var4;
                        i10 = i12;
                        rVar = it;
                        j0Var3 = j0Var2;
                        this.f109136e = j0Var2;
                        this.f109132a = rVar;
                        this.f109133b = null;
                        this.f109134c = i10;
                        this.f109135d = 3;
                        if (j0Var3.r0(obj, this) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i11 == 2) {
                    i10 = this.f109134c;
                    j0Var3 = (kotlinx.coroutines.channels.j0) this.f109133b;
                    rVar = (kotlinx.coroutines.channels.r) this.f109132a;
                    j0Var2 = (kotlinx.coroutines.channels.j0) this.f109136e;
                    ResultKt.n(obj);
                    this.f109136e = j0Var2;
                    this.f109132a = rVar;
                    this.f109133b = null;
                    this.f109134c = i10;
                    this.f109135d = 3;
                    if (j0Var3.r0(obj, this) != coroutineSingletons) {
                        it = rVar;
                        j0Var = j0Var2;
                    }
                    return coroutineSingletons;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f109134c;
                it = (kotlinx.coroutines.channels.r) this.f109132a;
                kotlinx.coroutines.channels.j0 j0Var5 = (kotlinx.coroutines.channels.j0) this.f109136e;
                ResultKt.n(obj);
                j0Var = j0Var5;
            }
            this.f109136e = j0Var;
            this.f109132a = it;
            this.f109134c = i10;
            this.f109135d = 1;
            Object objC = it.c(this);
            if (objC != coroutineSingletons) {
                j0Var4 = j0Var;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super R> j0Var, Continuation<? super Unit> continuation) {
            return ((x) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {450, 452}, m = "maxWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "max"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class y<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109140b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109141c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109142d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109143e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109144f;

        y(Continuation<? super y> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109143e = obj;
            this.f109144f |= Integer.MIN_VALUE;
            return b0.U(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {464, 466}, m = "minWith", n = {"comparator", "$this$consume$iv", "iterator", "comparator", "$this$consume$iv", "iterator", "min"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class z<E> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f109147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f109148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f109149e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f109150f;

        z(Continuation<? super z> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109149e = obj;
            this.f109150f |= Integer.MIN_VALUE;
            return b0.V(null, null, this);
        }
    }

    public static /* synthetic */ l0 A(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return z(l0Var, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E> l0<E> B(@qd.l l0<? extends E> l0Var) {
        return w(l0Var, null, new m(2, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:29:0x0068, B:21:0x0048, B:31:0x006d), top: B:40:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:29:0x0068, B:21:0x0048, B:31:0x006d), top: B:40:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0057 -> B:25:0x005a). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object C(l0 l0Var, Collection collection, Continuation continuation) throws Throwable {
        n nVar;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        Collection collection2;
        Object objC;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i10 = nVar.f109082e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f109082e = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        }
        Object obj = nVar.f109081d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = nVar.f109082e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                collection2 = collection;
                nVar.f109078a = collection2;
                nVar.f109079b = l0Var2;
                nVar.f109080c = it;
                nVar.f109082e = 1;
                objC = it.c(nVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) nVar.f109080c;
            l0Var2 = (l0) nVar.f109079b;
            Collection collection3 = (Collection) nVar.f109078a;
            try {
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    Unit unit = Unit.f107790a;
                    kotlinx.coroutines.channels.x.a(l0Var2, null);
                    return collection3;
                }
                Object next = it.next();
                if (next != null) {
                    collection3.add(next);
                }
                collection2 = collection3;
                nVar.f109078a = collection2;
                nVar.f109079b = l0Var2;
                nVar.f109080c = it;
                nVar.f109082e = 1;
                objC = it.c(nVar);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                collection3 = collection2;
                obj = objC;
                if (!((Boolean) obj).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r8 == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0032, B:28:0x006c, B:30:0x0074, B:32:0x007a, B:36:0x008d, B:20:0x004d), top: B:47:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0032, B:28:0x006c, B:30:0x0074, B:32:0x007a, B:36:0x008d, B:20:0x004d), top: B:47:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.m0] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v0, types: [kotlinx.coroutines.channels.l0] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.m0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.l0] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.l0] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0078 -> B:35:0x0089). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:35:0x0089). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object D(l0 l0Var, m0 m0Var, Continuation continuation) throws Throwable {
        o oVar;
        kotlinx.coroutines.channels.r it;
        kotlinx.coroutines.channels.r rVar;
        ?? r22;
        ?? r72;
        Object objC;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i10 = oVar.f109087e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f109087e = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        }
        Object obj = oVar.f109086d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = oVar.f109087e;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i11 != 0) {
            if (i11 == 1) {
                rVar = (kotlinx.coroutines.channels.r) oVar.f109085c;
                l0 l0Var2 = (l0) oVar.f109084b;
                m0 m0Var2 = (m0) oVar.f109083a;
                ResultKt.n(obj);
                r22 = m0Var2;
                m0Var = l0Var2;
                if (((Boolean) obj).booleanValue()) {
                }
                throw th;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (kotlinx.coroutines.channels.r) oVar.f109085c;
            l0 l0Var3 = (l0) oVar.f109084b;
            m0 m0Var3 = (m0) oVar.f109083a;
            ResultKt.n(obj);
            ?? r23 = m0Var3;
            ?? r73 = l0Var3;
            it = rVar;
            l0Var = r73;
            r72 = r23;
            oVar.f109083a = r72;
            oVar.f109084b = l0Var;
            oVar.f109085c = it;
            oVar.f109087e = 1;
            objC = it.c(oVar);
            if (objC != coroutineSingletons) {
                ?? r52 = r72;
                m0Var = l0Var;
                rVar = it;
                obj = objC;
                r22 = r52;
                if (((Boolean) obj).booleanValue()) {
                    Unit unit = Unit.f107790a;
                    kotlinx.coroutines.channels.x.a(m0Var, null);
                    return r22;
                }
                Object next = rVar.next();
                r23 = r22;
                r73 = m0Var;
                if (next != null) {
                    oVar.f109083a = r22;
                    oVar.f109084b = m0Var;
                    oVar.f109085c = rVar;
                    oVar.f109087e = 2;
                    Object objR0 = r22.r0(next, oVar);
                    r23 = r22;
                    r73 = m0Var;
                }
                it = rVar;
                l0Var = r73;
                r72 = r23;
                oVar.f109083a = r72;
                oVar.f109084b = l0Var;
                oVar.f109085c = it;
                oVar.f109087e = 1;
                objC = it.c(oVar);
                if (objC != coroutineSingletons) {
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlinx.coroutines.channels.x.a(m0Var, th);
                    throw th2;
                }
            }
            return coroutineSingletons;
        }
        ResultKt.n(obj);
        try {
            it = l0Var.iterator();
            l0Var = l0Var;
            r72 = m0Var;
            oVar.f109083a = r72;
            oVar.f109084b = l0Var;
            oVar.f109085c = it;
            oVar.f109087e = 1;
            objC = it.c(oVar);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            m0Var = l0Var;
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #2 {all -> 0x002f, blocks: (B:12:0x002b, B:23:0x0051, B:25:0x0059, B:28:0x0062, B:29:0x0069), top: B:40:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[Catch: all -> 0x002f, TRY_ENTER, TryCatch #2 {all -> 0x002f, blocks: (B:12:0x002b, B:23:0x0051, B:25:0x0059, B:28:0x0062, B:29:0x0069), top: B:40:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object E(l0 l0Var, Continuation continuation) throws Throwable {
        p pVar;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r rVar;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i10 = pVar.f109091d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f109091d = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(continuation);
            }
        }
        Object obj = pVar.f109090c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = pVar.f109091d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (kotlinx.coroutines.channels.r) pVar.f109089b;
            l0Var2 = (l0) pVar.f109088a;
            try {
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = rVar.next();
                kotlinx.coroutines.channels.x.a(l0Var2, null);
                return next;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th3;
                }
            }
        }
        ResultKt.n(obj);
        try {
            kotlinx.coroutines.channels.r it = l0Var.iterator();
            pVar.f109088a = l0Var;
            pVar.f109089b = it;
            pVar.f109091d = 1;
            Object objC = it.c(pVar);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            l0Var2 = l0Var;
            rVar = it;
            obj = objC;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            l0Var2 = l0Var;
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object F(l0 l0Var, Continuation continuation) throws Throwable {
        q qVar;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r rVar;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i10 = qVar.f109095d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f109095d = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        }
        Object obj = qVar.f109094c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = qVar.f109095d;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                qVar.f109092a = l0Var;
                qVar.f109093b = it;
                qVar.f109095d = 1;
                Object objC = it.c(qVar);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                l0Var2 = l0Var;
                rVar = it;
                obj = objC;
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (kotlinx.coroutines.channels.r) qVar.f109093b;
            l0Var2 = (l0) qVar.f109092a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            kotlinx.coroutines.channels.x.a(l0Var2, null);
            return null;
        }
        Object next = rVar.next();
        kotlinx.coroutines.channels.x.a(l0Var2, null);
        return next;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 G(l0 l0Var, CoroutineContext coroutineContext, Function2 function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new r(l0Var, function2, null), 6, null);
    }

    public static /* synthetic */ l0 H(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return G(l0Var, coroutineContext, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0065, B:27:0x006e, B:29:0x0078, B:32:0x0083, B:21:0x0051, B:33:0x008a), top: B:42:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0065, B:27:0x006e, B:29:0x0078, B:32:0x0083, B:21:0x0051, B:33:0x008a), top: B:42:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0062 -> B:25:0x0065). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object I(l0 l0Var, Object obj, Continuation continuation) throws Throwable {
        s sVar;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        Ref.IntRef intRef;
        Object obj2;
        Object objC;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i10 = sVar.f109106f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f109106f = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(continuation);
            }
        }
        Object obj3 = sVar.f109105e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = sVar.f109106f;
        if (i11 == 0) {
            ResultKt.n(obj3);
            Ref.IntRef intRef2 = new Ref.IntRef();
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                intRef = intRef2;
                obj2 = obj;
                sVar.f109101a = obj2;
                sVar.f109102b = intRef;
                sVar.f109103c = l0Var2;
                sVar.f109104d = it;
                sVar.f109106f = 1;
                objC = it.c(sVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) sVar.f109104d;
            l0Var2 = (l0) sVar.f109103c;
            intRef = (Ref.IntRef) sVar.f109102b;
            Object obj4 = sVar.f109101a;
            try {
                ResultKt.n(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    Unit unit = Unit.f107790a;
                    kotlinx.coroutines.channels.x.a(l0Var2, null);
                    return new Integer(-1);
                }
                if (Intrinsics.g(obj4, it.next())) {
                    Integer num = new Integer(intRef.f108334a);
                    kotlinx.coroutines.channels.x.a(l0Var2, null);
                    return num;
                }
                intRef.f108334a++;
                obj2 = obj4;
                sVar.f109101a = obj2;
                sVar.f109102b = intRef;
                sVar.f109103c = l0Var2;
                sVar.f109104d = it;
                sVar.f109106f = 1;
                objC = it.c(sVar);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj4 = obj2;
                obj3 = objC;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        try {
            throw th;
        } catch (Throwable th4) {
            kotlinx.coroutines.channels.x.a(l0Var2, th);
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x0030, B:37:0x0089, B:39:0x0091), top: B:51:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0085 -> B:37:0x0089). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object J(l0 l0Var, Continuation continuation) throws Throwable {
        t tVar;
        l0 l0Var2;
        kotlinx.coroutines.channels.r rVar;
        Object next;
        kotlinx.coroutines.channels.r rVar2;
        Object objC;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i10 = tVar.f109111e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f109111e = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        }
        Object obj = tVar.f109110d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = tVar.f109111e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                tVar.f109107a = l0Var;
                tVar.f109108b = it;
                tVar.f109111e = 1;
                Object objC2 = it.c(tVar);
                if (objC2 != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj = objC2;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                l0Var2 = l0Var;
                th = th;
                throw th;
            }
        }
        if (i11 == 1) {
            rVar = (kotlinx.coroutines.channels.r) tVar.f109108b;
            l0Var2 = (l0) tVar.f109107a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = tVar.f109109c;
            rVar2 = (kotlinx.coroutines.channels.r) tVar.f109108b;
            l0 l0Var3 = (l0) tVar.f109107a;
            try {
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = rVar2.next();
                    l0Var = l0Var3;
                    tVar.f109107a = l0Var;
                    tVar.f109108b = rVar2;
                    tVar.f109109c = next;
                    tVar.f109111e = 2;
                    objC = rVar2.c(tVar);
                    if (objC != coroutineSingletons) {
                        l0Var3 = l0Var;
                        obj2 = next;
                        obj = objC;
                        if (!((Boolean) obj).booleanValue()) {
                            kotlinx.coroutines.channels.x.a(l0Var3, null);
                            return obj2;
                        }
                    }
                    return coroutineSingletons;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        next = rVar.next();
        l0 l0Var4 = l0Var2;
        rVar2 = rVar;
        l0Var = l0Var4;
        tVar.f109107a = l0Var;
        tVar.f109108b = rVar2;
        tVar.f109109c = next;
        tVar.f109111e = 2;
        objC = rVar2.c(tVar);
        if (objC != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0073, B:27:0x007b, B:29:0x0085, B:30:0x0089, B:21:0x005d, B:31:0x0090), top: B:42:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0073, B:27:0x007b, B:29:0x0085, B:30:0x0089, B:21:0x005d, B:31:0x0090), top: B:42:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0070 -> B:25:0x0073). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object K(l0 l0Var, Object obj, Continuation continuation) throws Throwable {
        u uVar;
        Ref.IntRef intRef;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        Ref.IntRef intRef2;
        Object obj2;
        Object objC;
        if (continuation instanceof u) {
            uVar = (u) continuation;
            int i10 = uVar.f109118g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f109118g = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(continuation);
            }
        }
        Object obj3 = uVar.f109117f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = uVar.f109118g;
        if (i11 == 0) {
            ResultKt.n(obj3);
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.f108334a = -1;
            intRef = new Ref.IntRef();
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                intRef2 = intRef3;
                obj2 = obj;
                uVar.f109112a = obj2;
                uVar.f109113b = intRef2;
                uVar.f109114c = intRef;
                uVar.f109115d = l0Var2;
                uVar.f109116e = it;
                uVar.f109118g = 1;
                objC = it.c(uVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) uVar.f109116e;
            l0Var2 = (l0) uVar.f109115d;
            intRef = (Ref.IntRef) uVar.f109114c;
            intRef2 = (Ref.IntRef) uVar.f109113b;
            Object obj4 = uVar.f109112a;
            try {
                ResultKt.n(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    Unit unit = Unit.f107790a;
                    kotlinx.coroutines.channels.x.a(l0Var2, null);
                    return new Integer(intRef2.f108334a);
                }
                if (Intrinsics.g(obj4, it.next())) {
                    intRef2.f108334a = intRef.f108334a;
                }
                intRef.f108334a++;
                obj2 = obj4;
                uVar.f109112a = obj2;
                uVar.f109113b = intRef2;
                uVar.f109114c = intRef;
                uVar.f109115d = l0Var2;
                uVar.f109116e = it;
                uVar.f109118g = 1;
                objC = it.c(uVar);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj4 = obj2;
                obj3 = objC;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0095 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0031, B:39:0x008d, B:41:0x0095), top: B:53:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0089 -> B:39:0x008d). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object L(l0 l0Var, Continuation continuation) throws Throwable {
        v vVar;
        l0 l0Var2;
        kotlinx.coroutines.channels.r rVar;
        Object next;
        kotlinx.coroutines.channels.r rVar2;
        Object objC;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i10 = vVar.f109123e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVar.f109123e = i10 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        }
        Object obj = vVar.f109122d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = vVar.f109123e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                vVar.f109119a = l0Var;
                vVar.f109120b = it;
                vVar.f109123e = 1;
                Object objC2 = it.c(vVar);
                if (objC2 != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj = objC2;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                l0Var2 = l0Var;
                th = th;
                throw th;
            }
        }
        if (i11 == 1) {
            rVar = (kotlinx.coroutines.channels.r) vVar.f109120b;
            l0Var2 = (l0) vVar.f109119a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = vVar.f109121c;
            rVar2 = (kotlinx.coroutines.channels.r) vVar.f109120b;
            l0 l0Var3 = (l0) vVar.f109119a;
            try {
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = rVar2.next();
                    l0Var = l0Var3;
                    vVar.f109119a = l0Var;
                    vVar.f109120b = rVar2;
                    vVar.f109121c = next;
                    vVar.f109123e = 2;
                    objC = rVar2.c(vVar);
                    if (objC != coroutineSingletons) {
                        l0Var3 = l0Var;
                        obj2 = next;
                        obj = objC;
                        if (!((Boolean) obj).booleanValue()) {
                            kotlinx.coroutines.channels.x.a(l0Var3, null);
                            return obj2;
                        }
                    }
                    return coroutineSingletons;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            kotlinx.coroutines.channels.x.a(l0Var2, null);
            return null;
        }
        next = rVar.next();
        l0 l0Var4 = l0Var2;
        rVar2 = rVar;
        l0Var = l0Var4;
        vVar.f109119a = l0Var;
        vVar.f109120b = rVar2;
        vVar.f109121c = next;
        vVar.f109123e = 2;
        objC = rVar2.c(vVar);
        if (objC != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    @qd.l
    @PublishedApi
    public static final <E, R> l0<R> M(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new w(l0Var, function2, null), 6, null);
    }

    public static l0 N(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return M(l0Var, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E, R> l0<R> O(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new x(l0Var, function3, null), 6, null);
    }

    public static l0 P(l0 l0Var, CoroutineContext coroutineContext, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return O(l0Var, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 Q(l0 l0Var, CoroutineContext coroutineContext, Function3 function3) {
        return B(O(l0Var, coroutineContext, function3));
    }

    public static /* synthetic */ l0 R(l0 l0Var, CoroutineContext coroutineContext, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return Q(l0Var, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 S(l0 l0Var, CoroutineContext coroutineContext, Function2 function2) {
        return B(M(l0Var, coroutineContext, function2));
    }

    public static /* synthetic */ l0 T(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return S(l0Var, coroutineContext, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #1 {all -> 0x00b7, blocks: (B:40:0x00a1, B:42:0x00a9, B:36:0x008c, B:26:0x0060), top: B:56:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009d -> B:15:0x003b). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object U(l0 l0Var, Comparator comparator, Continuation continuation) throws Throwable {
        y yVar;
        l0 l0Var2;
        kotlinx.coroutines.channels.r rVar;
        Comparator comparator2;
        Object next;
        kotlinx.coroutines.channels.r rVar2;
        Comparator comparator3;
        Object objC;
        if (continuation instanceof y) {
            yVar = (y) continuation;
            int i10 = yVar.f109144f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                yVar.f109144f = i10 - Integer.MIN_VALUE;
            } else {
                yVar = new y(continuation);
            }
        }
        Object obj = yVar.f109143e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = yVar.f109144f;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                yVar.f109139a = comparator;
                yVar.f109140b = l0Var;
                yVar.f109141c = it;
                yVar.f109144f = 1;
                Object objC2 = it.c(yVar);
                if (objC2 != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj = objC2;
                    comparator2 = comparator;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                l0Var2 = l0Var;
                th = th;
                throw th;
            }
        }
        if (i11 == 1) {
            rVar = (kotlinx.coroutines.channels.r) yVar.f109141c;
            l0Var2 = (l0) yVar.f109140b;
            comparator2 = (Comparator) yVar.f109139a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = yVar.f109142d;
            rVar2 = (kotlinx.coroutines.channels.r) yVar.f109141c;
            l0 l0Var3 = (l0) yVar.f109140b;
            comparator3 = (Comparator) yVar.f109139a;
            try {
                ResultKt.n(obj);
                y yVar2 = yVar;
                Object obj3 = obj2;
                l0Var = l0Var3;
                y yVar3 = yVar2;
                if (!((Boolean) obj).booleanValue()) {
                    next = rVar2.next();
                    if (comparator3.compare(obj3, next) >= 0) {
                        next = obj3;
                    }
                    yVar = yVar3;
                    yVar.f109139a = comparator3;
                    yVar.f109140b = l0Var;
                    yVar.f109141c = rVar2;
                    yVar.f109142d = next;
                    yVar.f109144f = 2;
                    objC = rVar2.c(yVar);
                    if (objC != coroutineSingletons) {
                        yVar2 = yVar;
                        obj3 = next;
                        obj = objC;
                        y yVar32 = yVar2;
                        if (!((Boolean) obj).booleanValue()) {
                            kotlinx.coroutines.channels.x.a(l0Var, null);
                            return obj3;
                        }
                    }
                    return coroutineSingletons;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            kotlinx.coroutines.channels.x.a(l0Var2, null);
            return null;
        }
        next = rVar.next();
        l0 l0Var4 = l0Var2;
        rVar2 = rVar;
        l0Var = l0Var4;
        comparator3 = comparator2;
        yVar.f109139a = comparator3;
        yVar.f109140b = l0Var;
        yVar.f109141c = rVar2;
        yVar.f109142d = next;
        yVar.f109144f = 2;
        objC = rVar2.c(yVar);
        if (objC != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #1 {all -> 0x00b7, blocks: (B:40:0x00a1, B:42:0x00a9, B:36:0x008c, B:26:0x0060), top: B:56:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009d -> B:15:0x003b). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object V(l0 l0Var, Comparator comparator, Continuation continuation) throws Throwable {
        z zVar;
        l0 l0Var2;
        kotlinx.coroutines.channels.r rVar;
        Comparator comparator2;
        Object next;
        kotlinx.coroutines.channels.r rVar2;
        Comparator comparator3;
        Object objC;
        if (continuation instanceof z) {
            zVar = (z) continuation;
            int i10 = zVar.f109150f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zVar.f109150f = i10 - Integer.MIN_VALUE;
            } else {
                zVar = new z(continuation);
            }
        }
        Object obj = zVar.f109149e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = zVar.f109150f;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                zVar.f109145a = comparator;
                zVar.f109146b = l0Var;
                zVar.f109147c = it;
                zVar.f109150f = 1;
                Object objC2 = it.c(zVar);
                if (objC2 != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj = objC2;
                    comparator2 = comparator;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                l0Var2 = l0Var;
                th = th;
                throw th;
            }
        }
        if (i11 == 1) {
            rVar = (kotlinx.coroutines.channels.r) zVar.f109147c;
            l0Var2 = (l0) zVar.f109146b;
            comparator2 = (Comparator) zVar.f109145a;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = zVar.f109148d;
            rVar2 = (kotlinx.coroutines.channels.r) zVar.f109147c;
            l0 l0Var3 = (l0) zVar.f109146b;
            comparator3 = (Comparator) zVar.f109145a;
            try {
                ResultKt.n(obj);
                z zVar2 = zVar;
                Object obj3 = obj2;
                l0Var = l0Var3;
                z zVar3 = zVar2;
                if (!((Boolean) obj).booleanValue()) {
                    next = rVar2.next();
                    if (comparator3.compare(obj3, next) <= 0) {
                        next = obj3;
                    }
                    zVar = zVar3;
                    zVar.f109145a = comparator3;
                    zVar.f109146b = l0Var;
                    zVar.f109147c = rVar2;
                    zVar.f109148d = next;
                    zVar.f109150f = 2;
                    objC = rVar2.c(zVar);
                    if (objC != coroutineSingletons) {
                        zVar2 = zVar;
                        obj3 = next;
                        obj = objC;
                        z zVar32 = zVar2;
                        if (!((Boolean) obj).booleanValue()) {
                            kotlinx.coroutines.channels.x.a(l0Var, null);
                            return obj3;
                        }
                    }
                    return coroutineSingletons;
                }
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            kotlinx.coroutines.channels.x.a(l0Var2, null);
            return null;
        }
        next = rVar.next();
        l0 l0Var4 = l0Var2;
        rVar2 = rVar;
        l0Var = l0Var4;
        comparator3 = comparator2;
        zVar.f109145a = comparator3;
        zVar.f109146b = l0Var;
        zVar.f109147c = rVar2;
        zVar.f109148d = next;
        zVar.f109150f = 2;
        objC = rVar2.c(zVar);
        if (objC != coroutineSingletons) {
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object W(l0 l0Var, Continuation continuation) throws Throwable {
        a0 a0Var;
        if (continuation instanceof a0) {
            a0Var = (a0) continuation;
            int i10 = a0Var.f108963c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                a0Var.f108963c = i10 - Integer.MIN_VALUE;
            } else {
                a0Var = new a0(continuation);
            }
        }
        Object objC = a0Var.f108962b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = a0Var.f108963c;
        try {
            if (i11 == 0) {
                ResultKt.n(objC);
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                a0Var.f108961a = l0Var;
                a0Var.f108963c = 1;
                objC = it.c(a0Var);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0Var = (l0) a0Var.f108961a;
                ResultKt.n(objC);
            }
            Boolean boolValueOf = Boolean.valueOf(!((Boolean) objC).booleanValue());
            kotlinx.coroutines.channels.x.a(l0Var, null);
            return boolValueOf;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #2 {all -> 0x0048, blocks: (B:20:0x0044, B:29:0x0062, B:31:0x006a, B:41:0x0094, B:42:0x009b), top: B:53:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008c A[Catch: all -> 0x0030, TRY_ENTER, TryCatch #1 {all -> 0x0030, blocks: (B:13:0x002c, B:35:0x007f, B:39:0x008c, B:40:0x0093), top: B:51:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #2 {all -> 0x0048, blocks: (B:20:0x0044, B:29:0x0062, B:31:0x006a, B:41:0x0094, B:42:0x009b), top: B:53:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Y(l0 l0Var, Continuation continuation) throws Throwable {
        c0 c0Var;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r rVar;
        Object obj;
        l0 l0Var3;
        if (continuation instanceof c0) {
            c0Var = (c0) continuation;
            int i10 = c0Var.f108980d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0Var.f108980d = i10 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(continuation);
            }
        }
        Object obj2 = c0Var.f108979c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0Var.f108980d;
        if (i11 == 0) {
            ResultKt.n(obj2);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                c0Var.f108977a = l0Var;
                c0Var.f108978b = it;
                c0Var.f108980d = 1;
                Object objC = it.c(c0Var);
                if (objC != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj2 = objC;
                    if (((Boolean) obj2).booleanValue()) {
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c0Var.f108978b;
            l0Var3 = (l0) c0Var.f108977a;
            try {
                ResultKt.n(obj2);
                if (!((Boolean) obj2).booleanValue()) {
                    throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                }
                kotlinx.coroutines.channels.x.a(l0Var3, null);
                return obj;
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        rVar = (kotlinx.coroutines.channels.r) c0Var.f108978b;
        l0Var2 = (l0) c0Var.f108977a;
        try {
            ResultKt.n(obj2);
            if (((Boolean) obj2).booleanValue()) {
                throw new NoSuchElementException("ReceiveChannel is empty.");
            }
            Object next = rVar.next();
            c0Var.f108977a = l0Var2;
            c0Var.f108978b = next;
            c0Var.f108980d = 2;
            Object objC2 = rVar.c(c0Var);
            if (objC2 != coroutineSingletons) {
                obj2 = objC2;
                obj = next;
                l0Var3 = l0Var2;
                if (!((Boolean) obj2).booleanValue()) {
                }
            }
            return coroutineSingletons;
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Z(l0 l0Var, Continuation continuation) throws Throwable {
        d0 d0Var;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r rVar;
        Object obj;
        l0 l0Var3;
        if (continuation instanceof d0) {
            d0Var = (d0) continuation;
            int i10 = d0Var.f108986d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d0Var.f108986d = i10 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(continuation);
            }
        }
        Object obj2 = d0Var.f108985c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = d0Var.f108986d;
        if (i11 == 0) {
            ResultKt.n(obj2);
            try {
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                d0Var.f108983a = l0Var;
                d0Var.f108984b = it;
                d0Var.f108986d = 1;
                Object objC = it.c(d0Var);
                if (objC != coroutineSingletons) {
                    l0Var2 = l0Var;
                    rVar = it;
                    obj2 = objC;
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = d0Var.f108984b;
            l0Var3 = (l0) d0Var.f108983a;
            try {
                ResultKt.n(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    kotlinx.coroutines.channels.x.a(l0Var3, null);
                    return obj;
                }
                kotlinx.coroutines.channels.x.a(l0Var3, null);
                return null;
            } catch (Throwable th3) {
                th = th3;
                l0Var2 = l0Var3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
        rVar = (kotlinx.coroutines.channels.r) d0Var.f108984b;
        l0Var2 = (l0) d0Var.f108983a;
        try {
            ResultKt.n(obj2);
        } catch (Throwable th5) {
            th = th5;
            throw th;
        }
        if (!((Boolean) obj2).booleanValue()) {
            kotlinx.coroutines.channels.x.a(l0Var2, null);
            return null;
        }
        Object next = rVar.next();
        d0Var.f108983a = l0Var2;
        d0Var.f108984b = next;
        d0Var.f108986d = 2;
        Object objC2 = rVar.c(d0Var);
        if (objC2 != coroutineSingletons) {
            obj2 = objC2;
            obj = next;
            l0Var3 = l0Var2;
            if (((Boolean) obj2).booleanValue()) {
            }
        }
        return coroutineSingletons;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 a0(l0 l0Var, int i10, CoroutineContext coroutineContext) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new e0(i10, l0Var, null), 6, null);
    }

    public static Unit b(l0 l0Var, Throwable th) {
        kotlinx.coroutines.channels.x.a(l0Var, th);
        return Unit.f107790a;
    }

    public static /* synthetic */ l0 b0(l0 l0Var, int i10, CoroutineContext coroutineContext, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            coroutineContext = j1.g();
        }
        return a0(l0Var, i10, coroutineContext);
    }

    public static Pair c(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 c0(l0 l0Var, CoroutineContext coroutineContext, Function2 function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new f0(l0Var, function2, null), 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(l0 l0Var, Continuation continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f108960c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f108960c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objC = aVar.f108959b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f108960c;
        try {
            if (i11 == 0) {
                ResultKt.n(objC);
                kotlinx.coroutines.channels.r it = l0Var.iterator();
                aVar.f108958a = l0Var;
                aVar.f108960c = 1;
                objC = it.c(aVar);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0Var = (l0) aVar.f108958a;
                ResultKt.n(objC);
            }
            kotlinx.coroutines.channels.x.a(l0Var, null);
            return objC;
        } finally {
        }
    }

    public static /* synthetic */ l0 d0(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return c0(l0Var, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @b3
    public static final <E, R> R e(@qd.l kotlinx.coroutines.channels.d<E> dVar, @qd.l Function1<? super l0<? extends E>, ? extends R> function1) {
        l0<E> l0VarL = dVar.l();
        try {
            return (R) function1.invoke(l0VarL);
        } finally {
            l0.a.b(l0VarL, null, 1, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0032, B:28:0x006e, B:30:0x0076, B:33:0x0089, B:20:0x004f), top: B:46:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:13:0x0032, B:28:0x006e, B:30:0x0076, B:33:0x0089, B:20:0x004f), top: B:46:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.m0] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends kotlinx.coroutines.channels.m0<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.l0] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.l0] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0086 -> B:14:0x0035). Please report as a decompilation issue!!! */
    @qd.m
    @PublishedApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends m0<? super E>> Object e0(@qd.l l0<? extends E> l0Var, @qd.l C c10, @qd.l Continuation<? super C> continuation) throws Throwable {
        g0 g0Var;
        kotlinx.coroutines.channels.r<? extends E> it;
        kotlinx.coroutines.channels.r<? extends E> rVar;
        ?? r22;
        ?? r72;
        Object objC;
        if (continuation instanceof g0) {
            g0Var = (g0) continuation;
            int i10 = g0Var.f109022e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                g0Var.f109022e = i10 - Integer.MIN_VALUE;
            } else {
                g0Var = new g0(continuation);
            }
        }
        Object obj = g0Var.f109021d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = g0Var.f109022e;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i11 != 0) {
            if (i11 == 1) {
                rVar = (kotlinx.coroutines.channels.r) g0Var.f109020c;
                boolean z10 = (C) ((l0) g0Var.f109019b);
                m0 m0Var = (m0) g0Var.f109018a;
                ResultKt.n(obj);
                r22 = m0Var;
                c10 = z10;
                if (((Boolean) obj).booleanValue()) {
                }
                throw th;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVar = (kotlinx.coroutines.channels.r) g0Var.f109020c;
            boolean z11 = (C) ((l0) g0Var.f109019b);
            m0 m0Var2 = (m0) g0Var.f109018a;
            ResultKt.n(obj);
            ?? r23 = m0Var2;
            ?? r73 = z11;
            it = rVar;
            l0Var = (l0<? extends E>) r73;
            r72 = (C) r23;
            g0Var.f109018a = r72;
            g0Var.f109019b = l0Var;
            g0Var.f109020c = it;
            g0Var.f109022e = 1;
            objC = it.c(g0Var);
            if (objC != coroutineSingletons) {
                ?? r52 = r72;
                boolean z12 = (C) l0Var;
                rVar = it;
                obj = objC;
                r22 = r52;
                c10 = z12;
                if (((Boolean) obj).booleanValue()) {
                    Unit unit = Unit.f107790a;
                    kotlinx.coroutines.channels.x.a((l0) c10, null);
                    return r22;
                }
                E next = rVar.next();
                g0Var.f109018a = r22;
                g0Var.f109019b = (Object) c10;
                g0Var.f109020c = rVar;
                g0Var.f109022e = 2;
                Object objR0 = r22.r0(next, g0Var);
                r23 = r22;
                r73 = c10;
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlinx.coroutines.channels.x.a(c10, th);
                    throw th2;
                }
            }
            return coroutineSingletons;
        }
        ResultKt.n(obj);
        try {
            it = l0Var.iterator();
            r72 = c10;
            g0Var.f109018a = r72;
            g0Var.f109019b = l0Var;
            g0Var.f109020c = it;
            g0Var.f109022e = 1;
            objC = it.c(g0Var);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            c10 = l0Var;
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: all -> 0x0075, TryCatch #1 {all -> 0x0075, blocks: (B:26:0x0063, B:28:0x006b, B:31:0x0078), top: B:42:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {all -> 0x0075, blocks: (B:26:0x0063, B:28:0x006b, B:31:0x0078), top: B:42:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005f -> B:14:0x0036). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object f(@qd.l kotlinx.coroutines.channels.d<E> dVar, @qd.l Function1<? super E, Unit> function1, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        l0<E> l0Var;
        Throwable th;
        l0<E> l0Var2;
        kotlinx.coroutines.channels.r it;
        Object objC;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f108968e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f108968e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f108967d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f108968e;
        if (i11 == 0) {
            ResultKt.n(obj);
            l0<E> l0VarL = dVar.l();
            try {
                l0Var2 = l0VarL;
                it = l0VarL.iterator();
                bVar.f108964a = function1;
                bVar.f108965b = l0Var2;
                bVar.f108966c = it;
                bVar.f108968e = 1;
                objC = it.c(bVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var = l0VarL;
                th = th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) bVar.f108966c;
            l0Var = (l0) bVar.f108965b;
            Function1<? super E, Unit> function12 = (Function1) bVar.f108964a;
            try {
                ResultKt.n(obj);
                b bVar2 = bVar;
                l0<E> l0Var3 = l0Var;
                function1 = function12;
                b bVar3 = bVar2;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        function1.invoke(it.next());
                        l0Var2 = l0Var3;
                        bVar = bVar3;
                        try {
                            bVar.f108964a = function1;
                            bVar.f108965b = l0Var2;
                            bVar.f108966c = it;
                            bVar.f108968e = 1;
                            objC = it.c(bVar);
                            if (objC != coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            bVar2 = bVar;
                            l0Var3 = l0Var2;
                            obj = objC;
                            b bVar32 = bVar2;
                            if (!((Boolean) obj).booleanValue()) {
                                Unit unit = Unit.f107790a;
                                l0.a.b(l0Var3, null, 1, null);
                                return unit;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            l0Var = l0Var2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    l0Var = l0Var3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        l0.a.b(l0Var, null, 1, null);
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x006b), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x006b), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0057 -> B:25:0x005a). Please report as a decompilation issue!!! */
    @qd.m
    @PublishedApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object f0(@qd.l l0<? extends E> l0Var, @qd.l C c10, @qd.l Continuation<? super C> continuation) throws Throwable {
        h0 h0Var;
        l0<? extends E> l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        ?? r72;
        Object objC;
        if (continuation instanceof h0) {
            h0Var = (h0) continuation;
            int i10 = h0Var.f109033e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h0Var.f109033e = i10 - Integer.MIN_VALUE;
            } else {
                h0Var = new h0(continuation);
            }
        }
        Object obj = h0Var.f109032d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = h0Var.f109033e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                r72 = c10;
                h0Var.f109029a = r72;
                h0Var.f109030b = l0Var2;
                h0Var.f109031c = it;
                h0Var.f109033e = 1;
                objC = it.c(h0Var);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) h0Var.f109031c;
            l0Var2 = (l0) h0Var.f109030b;
            Collection collection = (Collection) h0Var.f109029a;
            try {
                ResultKt.n(obj);
                ?? r22 = collection;
                if (!((Boolean) obj).booleanValue()) {
                    r22.add(it.next());
                    r72 = r22;
                    h0Var.f109029a = r72;
                    h0Var.f109030b = l0Var2;
                    h0Var.f109031c = it;
                    h0Var.f109033e = 1;
                    objC = it.c(h0Var);
                    if (objC != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r22 = r72;
                    obj = objC;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f107790a;
                        kotlinx.coroutines.channels.x.a(l0Var2, null);
                        return r22;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    private static final <E> Object g(kotlinx.coroutines.channels.d<E> dVar, Function1<? super E, Unit> function1, Continuation<? super Unit> continuation) {
        l0<E> l0VarL = dVar.l();
        try {
            kotlinx.coroutines.channels.r<E> it = l0VarL.iterator();
            while (((Boolean) it.c(null)).booleanValue()) {
                function1.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            l0.a.b(l0VarL, null, 1, null);
            return unit;
        } catch (Throwable th) {
            l0.a.b(l0VarL, null, 1, null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x0075), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005a, B:27:0x0062, B:21:0x0048, B:28:0x0075), top: B:39:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0057 -> B:25:0x005a). Please report as a decompilation issue!!! */
    @qd.m
    @PublishedApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <K, V, M extends Map<? super K, ? super V>> Object g0(@qd.l l0<? extends Pair<? extends K, ? extends V>> l0Var, @qd.l M m10, @qd.l Continuation<? super M> continuation) throws Throwable {
        i0 i0Var;
        l0<? extends Pair<? extends K, ? extends V>> l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        ?? r82;
        Object objC;
        if (continuation instanceof i0) {
            i0Var = (i0) continuation;
            int i10 = i0Var.f109044e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                i0Var.f109044e = i10 - Integer.MIN_VALUE;
            } else {
                i0Var = new i0(continuation);
            }
        }
        Object obj = i0Var.f109043d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = i0Var.f109044e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                l0Var2 = l0Var;
                it = l0Var.iterator();
                r82 = m10;
                i0Var.f109040a = r82;
                i0Var.f109041b = l0Var2;
                i0Var.f109042c = it;
                i0Var.f109044e = 1;
                objC = it.c(i0Var);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) i0Var.f109042c;
            l0Var2 = (l0) i0Var.f109041b;
            Map map = (Map) i0Var.f109040a;
            try {
                ResultKt.n(obj);
                ?? r22 = map;
                if (!((Boolean) obj).booleanValue()) {
                    Pair pair = (Pair) it.next();
                    r22.put(pair.e(), pair.f());
                    r82 = r22;
                    i0Var.f109040a = r82;
                    i0Var.f109041b = l0Var2;
                    i0Var.f109042c = it;
                    i0Var.f109044e = 1;
                    objC = it.c(i0Var);
                    if (objC != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r22 = r82;
                    obj = objC;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.f107790a;
                        kotlinx.coroutines.channels.x.a(l0Var2, null);
                        return r22;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    @qd.l
    @PublishedApi
    public static final Function1<Throwable, Unit> h(@qd.l l0<?> l0Var) {
        return new kotlinx.coroutines.channels.y(l0Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final Object h0(l0 l0Var, Continuation continuation) {
        return g0(l0Var, new LinkedHashMap(), continuation);
    }

    private static final Unit i(l0 l0Var, Throwable th) {
        kotlinx.coroutines.channels.x.a(l0Var, th);
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final Object i0(l0 l0Var, Continuation continuation) {
        return f0(l0Var, new ArrayList(), continuation);
    }

    @qd.l
    @PublishedApi
    public static final Function1<Throwable, Unit> j(@qd.l l0<?>... l0VarArr) {
        return new kotlinx.coroutines.channels.z(l0VarArr);
    }

    @qd.m
    @PublishedApi
    public static final <E> Object j0(@qd.l l0<? extends E> l0Var, @qd.l Continuation<? super Set<E>> continuation) {
        return f0(l0Var, new LinkedHashSet(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(l0[] l0VarArr, Throwable th) throws Throwable {
        Throwable th2 = null;
        for (l0 l0Var : l0VarArr) {
            try {
                kotlinx.coroutines.channels.x.a(l0Var, th);
            } catch (Throwable th3) {
                if (th2 == null) {
                    th2 = th3;
                } else {
                    ExceptionsKt.a(th2, th3);
                }
            }
        }
        if (th2 == null) {
            return Unit.f107790a;
        }
        throw th2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final Object k0(l0 l0Var, Continuation continuation) {
        return j0(l0Var, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005e, B:27:0x0066, B:28:0x0070), top: B:41:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:12:0x002f, B:25:0x005e, B:27:0x0066, B:28:0x0070), top: B:41:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005b -> B:25:0x005e). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(l0 l0Var, Continuation continuation) throws Throwable {
        c cVar;
        l0 l0Var2;
        Throwable th;
        Ref.IntRef intRef;
        l0 l0Var3;
        kotlinx.coroutines.channels.r it;
        Object objC;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f108976e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f108976e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f108975d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f108976e;
        if (i11 == 0) {
            ResultKt.n(obj);
            try {
                intRef = new Ref.IntRef();
                l0Var3 = l0Var;
                it = l0Var.iterator();
                cVar.f108972a = intRef;
                cVar.f108973b = l0Var3;
                cVar.f108974c = it;
                cVar.f108976e = 1;
                objC = it.c(cVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (kotlinx.coroutines.channels.r) cVar.f108974c;
            l0Var2 = (l0) cVar.f108973b;
            intRef = (Ref.IntRef) cVar.f108972a;
            try {
                ResultKt.n(obj);
                if (!((Boolean) obj).booleanValue()) {
                    it.next();
                    intRef.f108334a++;
                    l0Var3 = l0Var2;
                    try {
                        cVar.f108972a = intRef;
                        cVar.f108973b = l0Var3;
                        cVar.f108974c = it;
                        cVar.f108976e = 1;
                        objC = it.c(cVar);
                        if (objC != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        l0Var2 = l0Var3;
                        obj = objC;
                        if (!((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.f107790a;
                            kotlinx.coroutines.channels.x.a(l0Var2, null);
                            return new Integer(intRef.f108334a);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        l0Var2 = l0Var3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            kotlinx.coroutines.channels.x.a(l0Var2, th);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 l0(l0 l0Var, CoroutineContext coroutineContext) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new j0(l0Var, null), 6, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 m(l0 l0Var) {
        return o(l0Var, null, new d(2, null), 1, null);
    }

    public static /* synthetic */ l0 m0(l0 l0Var, CoroutineContext coroutineContext, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return l0(l0Var, coroutineContext);
    }

    @qd.l
    @PublishedApi
    public static final <E, K> l0<E> n(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new e(l0Var, function2, null), 6, null);
    }

    public static l0 o(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return n(l0Var, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E, R, V> l0<V> o0(@qd.l l0<? extends E> l0Var, @qd.l l0<? extends R> l0Var2, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super R, ? extends V> function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.z(new l0[]{l0Var, l0Var2}), new k0(l0Var2, l0Var, function2, null), 6, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 p(l0 l0Var, int i10, CoroutineContext coroutineContext) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new f(i10, l0Var, null), 6, null);
    }

    public static l0 p0(l0 l0Var, l0 l0Var2, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            coroutineContext = j1.g();
        }
        return o0(l0Var, l0Var2, coroutineContext, function2);
    }

    public static /* synthetic */ l0 q(l0 l0Var, int i10, CoroutineContext coroutineContext, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            coroutineContext = j1.g();
        }
        return p(l0Var, i10, coroutineContext);
    }

    private static final Pair q0(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 r(l0 l0Var, CoroutineContext coroutineContext, Function2 function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new g(l0Var, function2, null), 6, null);
    }

    public static /* synthetic */ l0 s(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return r(l0Var, coroutineContext, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0062, B:27:0x006a, B:33:0x007b, B:34:0x0092), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0062, B:27:0x006a, B:33:0x007b, B:34:0x0092), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0062). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t(l0 l0Var, int i10, Continuation continuation) throws Throwable {
        h hVar;
        l0 l0Var2;
        Throwable th;
        kotlinx.coroutines.channels.r it;
        int i11;
        Object objC;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i12 = hVar.f109028f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                hVar.f109028f = i12 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f109027e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = hVar.f109028f;
        try {
            if (i13 == 0) {
                ResultKt.n(obj);
                if (i10 < 0) {
                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i10 + org.apache.commons.io.j.f116242a);
                }
                it = l0Var.iterator();
                i11 = 0;
                hVar.f109025c = l0Var;
                hVar.f109026d = it;
                hVar.f109023a = i10;
                hVar.f109024b = i11;
                hVar.f109028f = 1;
                objC = it.c(hVar);
                if (objC != coroutineSingletons) {
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i14 = hVar.f109024b;
                i10 = hVar.f109023a;
                kotlinx.coroutines.channels.r rVar = (kotlinx.coroutines.channels.r) hVar.f109026d;
                l0Var2 = (l0) hVar.f109025c;
                try {
                    ResultKt.n(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = rVar.next();
                        int i15 = i14 + 1;
                        if (i10 == i14) {
                            kotlinx.coroutines.channels.x.a(l0Var2, null);
                            return next;
                        }
                        it = rVar;
                        l0Var = l0Var2;
                        i11 = i15;
                        hVar.f109025c = l0Var;
                        hVar.f109026d = it;
                        hVar.f109023a = i10;
                        hVar.f109024b = i11;
                        hVar.f109028f = 1;
                        objC = it.c(hVar);
                        if (objC != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        l0Var2 = l0Var;
                        i14 = i11;
                        rVar = it;
                        obj = objC;
                        if (!((Boolean) obj).booleanValue()) {
                            throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i10 + org.apache.commons.io.j.f116242a);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        kotlinx.coroutines.channels.x.a(l0Var2, th);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            l0Var2 = l0Var;
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #2 {all -> 0x007e, blocks: (B:27:0x0066, B:29:0x006e, B:23:0x0051, B:22:0x004c), top: B:47:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0062 -> B:27:0x0066). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object u(l0 l0Var, int i10, Continuation continuation) throws Throwable {
        i iVar;
        kotlinx.coroutines.channels.r it;
        int i11;
        Throwable th;
        l0 l0Var2;
        Object objC;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i12 = iVar.f109039f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                iVar.f109039f = i12 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        Object obj = iVar.f109038e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = iVar.f109039f;
        if (i13 == 0) {
            ResultKt.n(obj);
            if (i10 < 0) {
                kotlinx.coroutines.channels.x.a(l0Var, null);
                return null;
            }
            try {
                it = l0Var.iterator();
                i11 = 0;
                iVar.f109036c = l0Var;
                iVar.f109037d = it;
                iVar.f109034a = i10;
                iVar.f109035b = i11;
                iVar.f109039f = 1;
                objC = it.c(iVar);
                if (objC != coroutineSingletons) {
                }
            } catch (Throwable th2) {
                l0Var2 = l0Var;
                th = th2;
                throw th;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = iVar.f109035b;
            i10 = iVar.f109034a;
            kotlinx.coroutines.channels.r rVar = (kotlinx.coroutines.channels.r) iVar.f109037d;
            l0Var2 = (l0) iVar.f109036c;
            try {
                ResultKt.n(obj);
                i11 = i14;
                l0Var = l0Var2;
                i iVar2 = iVar;
                kotlinx.coroutines.channels.r rVar2 = rVar;
                if (!((Boolean) obj).booleanValue()) {
                    Object next = rVar2.next();
                    int i15 = i11 + 1;
                    if (i10 == i11) {
                        kotlinx.coroutines.channels.x.a(l0Var, null);
                        return next;
                    }
                    it = rVar2;
                    iVar = iVar2;
                    i11 = i15;
                    iVar.f109036c = l0Var;
                    iVar.f109037d = it;
                    iVar.f109034a = i10;
                    iVar.f109035b = i11;
                    iVar.f109039f = 1;
                    objC = it.c(iVar);
                    if (objC != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i iVar3 = iVar;
                    rVar2 = it;
                    obj = objC;
                    iVar2 = iVar3;
                    if (!((Boolean) obj).booleanValue()) {
                        kotlinx.coroutines.channels.x.a(l0Var, null);
                        return null;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    kotlinx.coroutines.channels.x.a(l0Var2, th);
                    throw th4;
                }
            }
        }
    }

    @qd.l
    @PublishedApi
    public static final <E> l0<E> v(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new j(l0Var, function2, null), 6, null);
    }

    public static l0 w(l0 l0Var, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return v(l0Var, coroutineContext, function2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 x(l0 l0Var, CoroutineContext coroutineContext, Function3 function3) {
        return kotlinx.coroutines.channels.h0.i(d2.f109322a, coroutineContext, 0, null, new kotlinx.coroutines.channels.y(l0Var), new k(l0Var, function3, null), 6, null);
    }

    public static /* synthetic */ l0 y(l0 l0Var, CoroutineContext coroutineContext, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = j1.g();
        }
        return x(l0Var, coroutineContext, function3);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final l0 z(l0 l0Var, CoroutineContext coroutineContext, Function2 function2) {
        return v(l0Var, coroutineContext, new l(function2, null));
    }
}