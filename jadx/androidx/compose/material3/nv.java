package androidx.compose.material3;

import androidx.compose.foundation.interaction.l;
import androidx.compose.material3.internal.g0;
import androidx.compose.material3.nv;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\\\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ar\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0099\u0001\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0084\u0001\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020 2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0098\u0001\u0010&\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010$\u001a\u00020#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b&\u0010'\u001a\u008e\u0001\u0010(\u001a\u00020\u00032\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010$\u001a\u00020#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b(\u0010)\u001a9\u00100\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020*2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020-0,H\u0007¢\u0006\u0004\b0\u00101\u001a\u0090\u0002\u0010>\u001a\u00020\u00032\u0006\u00103\u001a\u0002022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00030\u001a2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u00106\u001a\u00020#2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00108\u001a\u00020#2\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b>\u0010?\u001a\u0086\u0002\u0010@\u001a\u00020\u00032\u0006\u00103\u001a\u0002022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00030\u001a2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u00106\u001a\u00020#2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u00108\u001a\u00020#2\u0015\b\u0002\u00109\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010:\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0007¢\u0006\u0004\b@\u0010A\u001aÄ\u0001\u0010L\u001a\u00020\u00032\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020C0B2\u0006\u0010F\u001a\u00020E2\u0014\u0010J\u001a\u0010\u0012\f\u0012\n\u0018\u00010Hj\u0004\u0018\u0001`I0G2\u0014\u0010K\u001a\u0010\u0012\f\u0012\n\u0018\u00010Hj\u0004\u0018\u0001`I0G2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0001¢\u0006\u0004\bL\u0010M\u001a¢\u0001\u0010O\u001a\u00020\u00032\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020C0B2\u0006\u0010F\u001a\u00020E2\u0014\u0010J\u001a\u0010\u0012\f\u0012\n\u0018\u00010Hj\u0004\u0018\u0001`I0G2\u0014\u0010K\u001a\u0010\u0012\f\u0012\n\u0018\u00010Hj\u0004\u0018\u0001`I0G2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010N\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\bO\u0010P\u001ap\u0010Q\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0003¢\u0006\u0004\bQ\u0010R\u001a\u0080\u0001\u0010U\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010T\u001a\u00020S2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a¢\u0006\u0002\b\u0004¢\u0006\u0002\b\u001cH\u0003¢\u0006\u0004\bU\u0010V\u001a\u0015\u0010X\u001a\u00020-*\u0004\u0018\u00010WH\u0002¢\u0006\u0004\bX\u0010Y\u001a%\u0010\\\u001a\u00020\u00032\u0006\u0010=\u001a\u00020Z2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\\\u0010]\u001a/\u0010_\u001a\u00020-2\u000e\u0010K\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I2\u0006\u0010^\u001a\u00020-2\u0006\u0010F\u001a\u00020-H\u0002¢\u0006\u0004\b_\u0010`\u001aG\u0010h\u001a\u00020c2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020c2\u000e\u0010K\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I2\u0006\u0010f\u001a\u00020e2\u0006\u0010^\u001a\u00020-2\u0006\u0010g\u001a\u00020-H\u0002¢\u0006\u0004\bh\u0010i\u001aW\u0010l\u001a\u00020c2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020c2\u000e\u0010K\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I2\u000e\u0010J\u001a\n\u0018\u00010Hj\u0004\u0018\u0001`I2\u0006\u0010j\u001a\u00020c2\u0006\u0010k\u001a\u00020c2\u0006\u0010g\u001a\u00020-H\u0002¢\u0006\u0004\bl\u0010m\"\u0014\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010p\"\u0014\u0010t\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\br\u0010s\"\u0014\u0010v\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010s\"\u0014\u0010x\u001a\u0002028\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010s\"\u001a\u0010|\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\by\u0010@\u001a\u0004\bz\u0010{\"\u001b\u0010\u0080\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b}\u0010@\u0012\u0004\b~\u0010\u007f\"\u001d\u0010\u0083\u0001\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010@\u001a\u0005\b\u0082\u0001\u0010{\"\u0016\u0010\u0085\u0001\u001a\u00020-8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010@\"\u001d\u0010\u0088\u0001\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010@\u001a\u0005\b\u0087\u0001\u0010{\"\u0016\u0010\u008a\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010@\"\u001d\u0010\u008d\u0001\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010@\u001a\u0005\b\u008c\u0001\u0010{\"\u0016\u0010\u008f\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010@\"\u0016\u0010\u0091\u0001\u001a\u00020-8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010@\"\u0016\u0010\u0093\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010@\"\u0016\u0010\u0095\u0001\u001a\u00020-8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010@\"\u0016\u0010\u0097\u0001\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010@\"\u0017\u0010\u009a\u0001\u001a\u00020c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0017\u0010\u009c\u0001\u001a\u00020c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0099\u0001\"\u0017\u0010\u009e\u0001\u001a\u00020c8\u0002X\u0082T¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0099\u0001\"\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001\"\u0018\u0010¤\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001\"\u001e\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020-0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001\"\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020-0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010§\u0001\"\u001e\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020-0¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010§\u0001\"\u001f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010§\u0001\"\u001f\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¥\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010§\u0001\"\u0018\u0010µ\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001\"\u0018\u0010¹\u0001\u001a\u00030¶\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001\"#\u0010¾\u0001\u001a\u00020#*\u00020\u00008BX\u0082\u0004¢\u0006\u0010\u0012\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"$\u0010Ã\u0001\u001a\u00030¿\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0010\u0012\u0006\bÂ\u0001\u0010½\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001¨\u0006È\u0001²\u0006\r\u0010Ä\u0001\u001a\u00020#8\nX\u008a\u0084\u0002²\u0006\r\u0010Å\u0001\u001a\u00020#8\nX\u008a\u0084\u0002²\u0006\u000e\u0010Ç\u0001\u001a\u00030Æ\u00018\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/xv;", "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "inputField", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/tt;", "colors", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "c0", "(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/tv;", "scrollBehavior", "r0", "(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/tv;Landroidx/compose/runtime/h0;II)V", "collapsedShape", "Landroidx/compose/ui/window/l;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "Q", "(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLkotlin/jvm/functions/Function2;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/window/w;", "M", "(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "expanded", "onExpandedChange", "b0", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "E", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/yv;", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpecForExpand", "animationSpecForCollapse", "Y0", "(Landroidx/compose/material3/yv;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/xv;", "", "query", "onQueryChange", "onSearch", "active", "onActiveChange", "enabled", "placeholder", "leadingIcon", "trailingIcon", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "a0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "F", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "animationProgress", "Landroidx/compose/runtime/b5;", "finalBackProgress", "Landroidx/compose/runtime/e5;", "Landroidx/activity/m;", "Landroidx/compose/material3/internal/BackEventCompat;", "firstBackEvent", "currentBackEvent", "d0", "(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "surface", "k0", "(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "G", "(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material3/internal/h3;", "predictiveBackState", "U", "(Landroidx/compose/material3/xv;Landroidx/compose/material3/internal/h3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material3/internal/g0$b;", "a1", "(Landroidx/compose/material3/internal/g0$b;)F", "Landroidx/compose/foundation/interaction/h;", "onClick", "C", "(Landroidx/compose/foundation/interaction/h;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "progress", "M0", "(Landroidx/activity/m;FF)F", "Landroidx/compose/ui/unit/c;", "constraints", "", "minMargin", "Landroidx/compose/ui/unit/x;", "layoutDirection", "predictiveBackMultiplier", "N0", "(JILandroidx/activity/m;Landroidx/compose/ui/unit/x;FF)I", "height", "maxOffsetY", "O0", "(JILandroidx/activity/m;Landroidx/activity/m;IIF)I", "Landroidx/compose/material3/j40;", "a", "Landroidx/compose/material3/j40;", "UnspecifiedTextFieldColors", "b", "Ljava/lang/String;", "LayoutIdInputField", "c", "LayoutIdSurface", "d", "LayoutIdSearchContent", "e", "S0", "()F", "SearchBarAsTopBarPadding", "f", "T0", "()V", "SearchBarCornerRadius", "g", "R0", "DockedExpandedTableMinHeight", "h", "DockedExpandedTableMaxHeightScreenRatio", "i", "U0", "SearchBarMinWidth", "j", "SearchBarMaxWidth", "k", "V0", "SearchBarVerticalPadding", "l", "SearchBarIconOffsetX", "m", "SearchBarPredictiveBackMinScale", "n", "SearchBarPredictiveBackMinMargin", "o", "SearchBarPredictiveBackMaxOffsetXRatio", "p", "SearchBarPredictiveBackMaxOffsetY", "q", "I", "AnimationEnterDurationMillis", "r", "AnimationExitDurationMillis", "s", "AnimationDelayMillis", "Landroidx/compose/animation/core/e0;", "t", "Landroidx/compose/animation/core/e0;", "AnimationEnterEasing", "u", "AnimationExitEasing", "Landroidx/compose/animation/core/z0;", "v", "Landroidx/compose/animation/core/z0;", "AnimationEnterFloatSpec", "w", "AnimationExitFloatSpec", "x", "AnimationPredictiveBackExitFloatSpec", "Landroidx/compose/ui/unit/v;", "y", "AnimationEnterSizeSpec", "z", "AnimationExitSizeSpec", "Landroidx/compose/animation/n0;", "A", "Landroidx/compose/animation/n0;", "DockedEnterTransition", "Landroidx/compose/animation/p0;", "B", "Landroidx/compose/animation/p0;", "DockedExitTransition", "W0", "(Landroidx/compose/material3/xv;)Z", "X0", "(Landroidx/compose/material3/xv;)V", "isExpanded", "Landroidx/compose/ui/unit/t;", "P0", "(Landroidx/compose/material3/xv;)Landroidx/compose/ui/unit/t;", "Q0", "collapsedBounds", "useFullScreenShape", "showContent", "Landroidx/compose/material3/internal/g0;", "backEvent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,3:2773\n1285#2,3:2777\n1282#2,6:2780\n1282#2,6:2786\n1282#2,3:2799\n1285#2,3:2803\n1282#2,6:2806\n1282#2,3:2819\n1285#2,3:2823\n1282#2,6:2826\n1282#2,6:2832\n1282#2,6:2838\n1282#2,6:2844\n1282#2,6:2850\n1282#2,6:2856\n1282#2,6:2862\n1282#2,6:2868\n1282#2,6:2874\n1282#2,6:2881\n1282#2,6:2887\n1282#2,6:2893\n1282#2,6:2899\n1282#2,6:2905\n1282#2,6:2911\n1282#2,3:3077\n1285#2,3:3081\n1282#2,6:3084\n1282#2,6:3090\n1282#2,6:3096\n1282#2,6:3102\n1282#2,6:3109\n1282#2,6:3115\n1282#2,6:3121\n1282#2,6:3127\n1282#2,6:3245\n1#3:2765\n607#4:2766\n604#4,6:2767\n607#4:2792\n604#4,6:2793\n607#4:2812\n604#4,6:2813\n607#4:3070\n604#4,6:3071\n605#5:2776\n605#5:2802\n605#5:2822\n605#5:3080\n75#6:2880\n75#6:3108\n79#7,6:2917\n86#7,3:2932\n89#7,2:2941\n79#7,6:2954\n86#7,3:2969\n89#7,2:2978\n93#7:2983\n79#7,6:2995\n86#7,3:3010\n89#7,2:3019\n93#7:3024\n79#7,6:3036\n86#7,3:3051\n89#7,2:3060\n93#7:3065\n93#7:3069\n79#7,6:3133\n86#7,3:3148\n89#7,2:3157\n79#7,6:3170\n86#7,3:3185\n89#7,2:3194\n93#7:3199\n79#7,6:3211\n86#7,3:3226\n89#7,2:3235\n93#7:3240\n93#7:3244\n347#8,9:2923\n356#8:2943\n347#8,9:2960\n356#8,3:2980\n347#8,9:3001\n356#8,3:3021\n347#8,9:3042\n356#8,3:3062\n357#8,2:3067\n347#8,9:3139\n356#8:3159\n347#8,9:3176\n356#8,3:3196\n347#8,9:3217\n356#8,3:3237\n357#8,2:3242\n4206#9,6:2935\n4206#9,6:2972\n4206#9,6:3013\n4206#9,6:3054\n4206#9,6:3151\n4206#9,6:3188\n4206#9,6:3229\n70#10:2944\n67#10,9:2945\n77#10:2984\n70#10:2985\n67#10,9:2986\n77#10:3025\n70#10:3026\n67#10,9:3027\n77#10:3066\n70#10:3160\n67#10,9:3161\n77#10:3200\n87#11:3201\n84#11,9:3202\n94#11:3241\n85#12:3251\n85#12:3257\n85#12:3258\n66#13:3252\n66#13:3259\n60#13:3265\n33#14:3253\n33#14:3260\n53#15,3:3254\n53#15,3:3261\n113#16:3264\n113#16:3266\n113#16:3267\n113#16:3268\n113#16:3269\n113#16:3270\n113#16:3271\n113#16:3272\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n*L\n235#1:2759,6\n357#1:2773,3\n357#1:2777,3\n360#1:2780,6\n440#1:2786,6\n451#1:2799,3\n451#1:2803,3\n455#1:2806,6\n546#1:2819,3\n546#1:2823,3\n547#1:2826,6\n548#1:2832,6\n549#1:2838,6\n550#1:2844,6\n552#1:2850,6\n568#1:2856,6\n569#1:2862,6\n687#1:2868,6\n830#1:2874,6\n2099#1:2881,6\n2103#1:2887,6\n2130#1:2893,6\n2172#1:2899,6\n2177#1:2905,6\n2192#1:2911,6\n2325#1:3077,3\n2325#1:3081,3\n2326#1:3084,6\n2400#1:3090,6\n2402#1:3096,6\n2411#1:3102,6\n2423#1:3109,6\n2448#1:3115,6\n2454#1:3121,6\n2485#1:3127,6\n2594#1:3245,6\n357#1:2766\n357#1:2767,6\n451#1:2792\n451#1:2793,6\n546#1:2812\n546#1:2813,6\n2325#1:3070\n2325#1:3071,6\n357#1:2776\n451#1:2802\n546#1:2822\n2325#1:3080\n2095#1:2880\n2420#1:3108\n2173#1:2917,6\n2173#1:2932,3\n2173#1:2941,2\n2182#1:2954,6\n2182#1:2969,3\n2182#1:2978,2\n2182#1:2983\n2183#1:2995,6\n2183#1:3010,3\n2183#1:3019,2\n2183#1:3024\n2187#1:3036,6\n2187#1:3051,3\n2187#1:3060,2\n2187#1:3065\n2173#1:3069\n2451#1:3133,6\n2451#1:3148,3\n2451#1:3157,2\n2459#1:3170,6\n2459#1:3185,3\n2459#1:3194,2\n2459#1:3199\n2478#1:3211,6\n2478#1:3226,3\n2478#1:3235,2\n2478#1:3240\n2451#1:3244\n2173#1:2923,9\n2173#1:2943\n2182#1:2960,9\n2182#1:2980,3\n2183#1:3001,9\n2183#1:3021,3\n2187#1:3042,9\n2187#1:3062,3\n2173#1:3067,2\n2451#1:3139,9\n2451#1:3159\n2459#1:3176,9\n2459#1:3196,3\n2478#1:3217,9\n2478#1:3237,3\n2451#1:3242,2\n2173#1:2935,6\n2182#1:2972,6\n2183#1:3013,6\n2187#1:3054,6\n2451#1:3151,6\n2459#1:3188,6\n2478#1:3229,6\n2182#1:2944\n2182#1:2945,9\n2182#1:2984\n2183#1:2985\n2183#1:2986,9\n2183#1:3025\n2187#1:3026\n2187#1:3027,9\n2187#1:3066\n2459#1:3160\n2459#1:3161,9\n2459#1:3200\n2478#1:3201\n2478#1:3202,9\n2478#1:3241\n2099#1:3251\n2130#1:3257\n2400#1:3258\n2110#1:3252\n2431#1:3259\n2709#1:3265\n2112#1:3253\n2436#1:3260\n2112#1:3254,3\n2436#1:3261,3\n2708#1:3264\n2710#1:3266\n2712#1:3267\n2713#1:3268\n2714#1:3269\n2716#1:3270\n2718#1:3271\n2720#1:3272\n*E\n"})
public final class nv {

    @qd.l
    private static final androidx.compose.animation.n0 A;

    @qd.l
    private static final androidx.compose.animation.p0 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final j40 f25290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f25291b = "InputField";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f25292c = "Surface";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f25293d = "Content";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f25294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f25295f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f25296g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f25297h = 0.6666667f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f25298i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f25299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f25300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f25301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f25302m = 0.9f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f25303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f25304o = 0.05f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f25305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f25306q = 600;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f25307r = 350;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f25308s = 100;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f25309t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f25310u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.z0<Float> f25311v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.z0<Float> f25312w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.z0<Float> f25313x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> f25314y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> f25315z;

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$DetectClickFromInteractionSource$1$1", f = "SearchBar.kt", i = {}, l = {2595}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f25318c;

        /* JADX INFO: renamed from: androidx.compose.material3.nv$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0193a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f25319a;

            C0193a(Function0<Unit> function0) {
                this.f25319a = function0;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.c) {
                    this.f25319a.invoke();
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25317b = hVar;
            this.f25318c = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25317b, this.f25318c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25316a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f25317b.c();
                C0193a c0193a = new C0193a(this.f25318c);
                this.f25316a = 1;
                if (iVarC.collect(c0193a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n87#2:2759\n83#2,10:2760\n94#2:2800\n79#3,6:2770\n86#3,3:2785\n89#3,2:2794\n93#3:2799\n347#4,9:2776\n356#4,3:2796\n4206#5,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1\n*L\n667#1:2759\n667#1:2760,10\n667#1:2800\n667#1:2770,6\n667#1:2785,3\n667#1:2794,2\n667#1:2799\n667#1:2776,9\n667#1:2796,3\n667#1:2788,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ tt f25322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25323d;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n66#2:2759\n87#3:2760\n84#3,9:2761\n94#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBar$1$1$1\n*L\n676#1:2759\n679#1:2760\n679#1:2761,9\n679#1:2800\n679#1:2770,6\n679#1:2785,3\n679#1:2794,2\n679#1:2799\n679#1:2776,9\n679#1:2796,3\n679#1:2788,6\n*E\n"})
        static final class a implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ tt f25324a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25325b;

            /* JADX WARN: Multi-variable type inference failed */
            a(tt ttVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
                this.f25324a = ttVar;
                this.f25325b = function3;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1224554113, i10, -1, "androidx.compose.material3.DockedSearchBar.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:674)");
                }
                float fA = zv.a(h0Var, 0) * nv.f25297h;
                androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.u9.j(androidx.compose.ui.g0.O, ((androidx.compose.ui.unit.i) RangesKt.D(androidx.compose.ui.unit.i.d(nv.R0()), androidx.compose.ui.unit.i.d(fA))).u(), fA);
                tt ttVar = this.f25324a;
                Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25325b;
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarJ);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
                androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
                od.h(null, 0.0f, ttVar.b(), h0Var, 0, 3);
                if (androidx.compose.foundation.contextmenu.e0.a(6, function3, u0Var, h0Var)) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(qVar, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, tt ttVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25320a = function2;
            this.f25321b = z10;
            this.f25322c = ttVar;
            this.f25323d = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(401953073, i10, -1, "androidx.compose.material3.DockedSearchBar.<anonymous> (SearchBar.kt:666)");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f25320a;
            boolean z10 = this.f25321b;
            tt ttVar = this.f25322c;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25323d;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            function2.invoke(h0Var, 0);
            androidx.compose.animation.p.g(u0Var, z10, null, nv.A, nv.B, null, androidx.compose.runtime.internal.a0.e(-1224554113, true, new a(ttVar, function3), h0Var, 54), h0Var, 1600518, 18);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tt f25326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f25328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f25329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f25330e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f25331f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f25332g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25333h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25334i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25335j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f25336k;

        /* JADX WARN: Multi-variable type inference failed */
        c(tt ttVar, String str, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, boolean z10, Function1<? super Boolean, Unit> function13, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.foundation.interaction.j jVar) {
            this.f25326a = ttVar;
            this.f25327b = str;
            this.f25328c = function1;
            this.f25329d = function12;
            this.f25330e = z10;
            this.f25331f = function13;
            this.f25332g = z11;
            this.f25333h = function2;
            this.f25334i = function22;
            this.f25335j = function23;
            this.f25336k = jVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1275782414, i10, -1, "androidx.compose.material3.DockedSearchBar.<anonymous> (SearchBar.kt:2049)");
            }
            ju.f23917a.r(this.f25327b, this.f25328c, this.f25329d, this.f25330e, this.f25331f, androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f25332g, this.f25333h, this.f25334i, this.f25335j, this.f25326a.c(), this.f25336k, h0Var, n.c.f61245m, androidx.media3.exoplayer.i5.R0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$DockedSearchBarLayout$1$1$1", f = "SearchBar.kt", i = {}, l = {2326}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f25338b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(xv xvVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f25338b = xvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f25338b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25337a;
            if (i10 == 0) {
                ResultKt.n(obj);
                xv xvVar = this.f25338b;
                this.f25337a = 1;
                if (xvVar.b(this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n66#2:2759\n1282#3,6:2760\n1247#3,6:2774\n165#4:2766\n163#4,7:2767\n79#4,6:2780\n86#4,3:2795\n89#4,2:2804\n93#4:2809\n171#4:2810\n347#5,9:2786\n356#5,3:2806\n4206#6,6:2798\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2\n*L\n2337#1:2759\n2351#1:2760,6\n2340#1:2774,6\n2340#1:2766\n2340#1:2767,7\n2340#1:2780,6\n2340#1:2795,3\n2340#1:2804,2\n2340#1:2809\n2340#1:2810\n2340#1:2786,9\n2340#1:2806,3\n2340#1:2798,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f25340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ tt f25341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25342d;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n87#2:2759\n83#2,10:2760\n94#2:2800\n79#3,6:2770\n86#3,3:2785\n89#3,2:2794\n93#3:2799\n347#4,9:2776\n356#4,3:2796\n4206#5,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$1\n*L\n2345#1:2759\n2345#1:2760,10\n2345#1:2800\n2345#1:2770,6\n2345#1:2785,3\n2345#1:2794,2\n2345#1:2799\n2345#1:2776,9\n2345#1:2796,3\n2345#1:2788,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ tt f25343a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25344b;

            /* JADX WARN: Multi-variable type inference failed */
            a(tt ttVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
                this.f25343a = ttVar;
                this.f25344b = function3;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1776541672, i10, -1, "androidx.compose.material3.DockedSearchBarLayout.<anonymous>.<anonymous> (SearchBar.kt:2344)");
                }
                tt ttVar = this.f25343a;
                Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25344b;
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
                od.h(null, 0.0f, ttVar.b(), h0Var, 0, 3);
                if (androidx.compose.foundation.contextmenu.e0.a(6, function3, u0Var, h0Var)) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n150#2,3:2759\n34#2,6:2762\n153#2:2768\n320#2,8:2769\n320#2,8:2777\n150#2,3:2785\n34#2,6:2788\n153#2:2794\n320#2,8:2795\n320#2,8:2803\n34#2,6:2811\n34#2,6:2817\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$DockedSearchBarLayout$2$2$1\n*L\n2365#1:2759,3\n2365#1:2762,6\n2365#1:2768\n2366#1:2769,8\n2367#1:2777,8\n2373#1:2785,3\n2373#1:2788,6\n2373#1:2794\n2375#1:2795,8\n2376#1:2803,8\n2379#1:2811,6\n2380#1:2817,6\n*E\n"})
        static final class b implements androidx.compose.ui.layout.m1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ xv f25345a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ float f25346b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ float f25347c;

            b(xv xvVar, float f10, float f11) {
                this.f25345a = xvVar;
                this.f25346b = f10;
                this.f25347c = f11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit g(List list, List list2, int i10, t2.a aVar) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(i11), 0, 0, 0.0f, 4, null);
                }
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    t2.a.P(aVar, (androidx.compose.ui.layout.t2) list2.get(i12), 0, i10, 0.0f, 4, null);
                }
                return Unit.f107790a;
            }

            @Override // androidx.compose.ui.layout.m1
            public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
                int i10 = 1;
                List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
                int iS = androidx.compose.ui.util.f.s(nv.P0(this.f25345a).r(), h1Var.f8(this.f25346b), this.f25345a.g());
                int iF8 = h1Var.f8(this.f25347c);
                long jG = androidx.compose.ui.unit.d.g(j10, androidx.compose.ui.unit.d.b(0, 0, iF8 > iS ? iS : iF8, iS, 3, null));
                long jD = androidx.compose.ui.unit.c.d(jG, 0, 0, 0, 0, 10, null);
                final ArrayList arrayList = new ArrayList(list2.size());
                int size = list2.size();
                int iA = 0;
                while (iA < size) {
                    long j11 = jD;
                    iA = androidx.compose.foundation.lazy.layout.h1.a(list2.get(iA), j11, arrayList, iA, 1);
                    jD = j11;
                }
                Integer numValueOf4 = null;
                if (arrayList.isEmpty()) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).w1());
                    int iL = CollectionsKt.L(arrayList);
                    if (1 <= iL) {
                        int i11 = 1;
                        while (true) {
                            Integer numValueOf5 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i11)).w1());
                            if (numValueOf5.compareTo(numValueOf) > 0) {
                                numValueOf = numValueOf5;
                            }
                            if (i11 == iL) {
                                break;
                            }
                            i11++;
                        }
                    }
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                if (arrayList.isEmpty()) {
                    numValueOf2 = null;
                } else {
                    numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).t1());
                    int iL2 = CollectionsKt.L(arrayList);
                    if (1 <= iL2) {
                        int i12 = 1;
                        while (true) {
                            Integer numValueOf6 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i12)).t1());
                            if (numValueOf6.compareTo(numValueOf2) > 0) {
                                numValueOf2 = numValueOf6;
                            }
                            if (i12 == iL2) {
                                break;
                            }
                            i12++;
                        }
                    }
                }
                final int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                long jD2 = androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(jD, 0, -iIntValue2, 1, null), 0, iIntValue, 0, 0, 13, null);
                final ArrayList arrayList2 = new ArrayList(list3.size());
                int iA2 = 0;
                for (int size2 = list3.size(); iA2 < size2; size2 = size2) {
                    iA2 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA2), jD2, arrayList2, iA2, 1);
                }
                if (arrayList2.isEmpty()) {
                    numValueOf3 = null;
                } else {
                    numValueOf3 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).t1());
                    int iL3 = CollectionsKt.L(arrayList2);
                    if (1 <= iL3) {
                        int i13 = 1;
                        while (true) {
                            Integer numValueOf7 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i13)).t1());
                            if (numValueOf7.compareTo(numValueOf3) > 0) {
                                numValueOf3 = numValueOf7;
                            }
                            if (i13 == iL3) {
                                break;
                            }
                            i13++;
                        }
                    }
                }
                int iIntValue3 = (numValueOf3 != null ? numValueOf3.intValue() : 0) + iIntValue2;
                if (!arrayList2.isEmpty()) {
                    numValueOf4 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).w1());
                    int iL4 = CollectionsKt.L(arrayList2);
                    if (1 <= iL4) {
                        while (true) {
                            Integer numValueOf8 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i10)).w1());
                            if (numValueOf8.compareTo(numValueOf4) > 0) {
                                numValueOf4 = numValueOf8;
                            }
                            if (i10 == iL4) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
                return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(jG, Math.max(iIntValue, numValueOf4 != null ? numValueOf4.intValue() : 0)), androidx.compose.ui.unit.d.h(jG, iIntValue3), null, new Function1() { // from class: androidx.compose.material3.ov
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return nv.e.b.g(arrayList, arrayList2, iIntValue2, (t2.a) obj);
                    }
                }, 4, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, xv xvVar, tt ttVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25339a = function2;
            this.f25340b = xvVar;
            this.f25341c = ttVar;
            this.f25342d = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-956905210, i10, -1, "androidx.compose.material3.DockedSearchBarLayout.<anonymous> (SearchBar.kt:2335)");
            }
            float fA = zv.a(h0Var, 0) * nv.f25297h;
            float fU = ((androidx.compose.ui.unit.i) RangesKt.D(androidx.compose.ui.unit.i.d(nv.R0()), androidx.compose.ui.unit.i.d(fA))).u();
            List listQ = CollectionsKt.Q(this.f25339a, androidx.compose.runtime.internal.a0.e(-1776541672, true, new a(this.f25341c, this.f25342d), h0Var, 54));
            boolean zM = h0Var.M(this.f25340b) | h0Var.R(fA) | h0Var.R(fU);
            xv xvVar = this.f25340b;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new b(xvVar, fA, fU);
                h0Var.h0(objR0);
            }
            androidx.compose.ui.layout.m1 m1Var = (androidx.compose.ui.layout.m1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            boolean zM2 = h0Var.M(m1Var);
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new androidx.compose.ui.layout.n1(m1Var);
                h0Var.h0(objR02);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1Var, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0));
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedDockedSearchBar$2$1$1", f = "SearchBar.kt", i = {}, l = {455}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f25349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(xv xvVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f25349b = xvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f25349b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25348a;
            if (i10 == 0) {
                ResultKt.n(obj);
                xv xvVar = this.f25349b;
                this.f25348a = 1;
                if (xvVar.b(this) == coroutineSingletons) {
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedDockedSearchBar$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2772\n75#3:2771\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedDockedSearchBar$3\n*L\n458#1:2759,6\n480#1:2765,6\n485#1:2772,6\n484#1:2771\n*E\n"})
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xv f25350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f25351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f25352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ tt f25353d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f25354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f25355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25357h;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedDockedSearchBar$3$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedDockedSearchBar$3$1\n*L\n463#1:2759\n463#1:2760,9\n463#1:2799\n463#1:2769,6\n463#1:2784,3\n463#1:2793,2\n463#1:2798\n463#1:2775,9\n463#1:2795,3\n463#1:2787,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.k0 f25358a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25359b;

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.ui.focus.k0 k0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f25358a = k0Var;
                this.f25359b = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(2123999554, i10, -1, "androidx.compose.material3.ExpandedDockedSearchBar.<anonymous>.<anonymous> (SearchBar.kt:462)");
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(androidx.compose.ui.g0.O, this.f25358a);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f25359b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedDockedSearchBar$3$2$1", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25360a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.k0 f25361b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.focus.k0 k0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f25361b = k0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f25361b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f25360a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                androidx.compose.ui.focus.k0.j(this.f25361b, 0, 1, null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedDockedSearchBar$3$3$1", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25362a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ xv f25363b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.v4 f25364c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(xv xvVar, androidx.compose.ui.platform.v4 v4Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f25363b = xvVar;
                this.f25364c = v4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f25363b, this.f25364c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.compose.ui.platform.v4 v4Var;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f25362a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                if (this.f25363b.h() == yv.Collapsed && (v4Var = this.f25364c) != null) {
                    v4Var.c();
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        g(xv xvVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f25350a = xvVar;
            this.f25351b = g0Var;
            this.f25352c = j5Var;
            this.f25353d = ttVar;
            this.f25354e = f10;
            this.f25355f = f11;
            this.f25356g = function3;
            this.f25357h = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-363177991, i10, -1, "androidx.compose.material3.ExpandedDockedSearchBar.<anonymous> (SearchBar.kt:457)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new androidx.compose.ui.focus.k0();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR0;
            nv.G(this.f25350a, androidx.compose.runtime.internal.a0.e(2123999554, true, new a(k0Var, this.f25357h), h0Var, 54), this.f25351b, this.f25352c, this.f25353d, this.f25354e, this.f25355f, this.f25356g, h0Var, 48);
            Unit unit = Unit.f107790a;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new b(k0Var, null);
                h0Var.h0(objR02);
            }
            androidx.compose.runtime.y1.i(unit, (Function2) objR02, h0Var, 6);
            androidx.compose.ui.platform.v4 v4Var = (androidx.compose.ui.platform.v4) h0Var.f0(androidx.compose.ui.platform.o1.B());
            yv yvVarH = this.f25350a.h();
            boolean zM = h0Var.M(this.f25350a) | h0Var.M(v4Var);
            xv xvVar = this.f25350a;
            Object objR03 = h0Var.r0();
            if (zM || objR03 == aVar.a()) {
                objR03 = new c(xvVar, v4Var, null);
                h0Var.h0(objR03);
            }
            androidx.compose.runtime.y1.i(yvVarH, (Function2) objR03, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/material3/nv$h", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h implements androidx.compose.ui.window.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xv f25365a;

        h(xv xvVar) {
            this.f25365a = xvVar;
        }

        @Override // androidx.compose.ui.window.v
        public long a(androidx.compose.ui.unit.t tVar, long j10, androidx.compose.ui.unit.x xVar, long j11) {
            return nv.P0(this.f25365a).E();
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f25366a = new i();

        i() {
        }

        @androidx.compose.runtime.q
        public final androidx.compose.foundation.layout.qa d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-2028768625);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2028768625, i10, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar.<anonymous> (SearchBar.kt:350)");
            }
            androidx.compose.foundation.layout.qa qaVarQ = ju.f23917a.Q(h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return qaVarQ;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.qa invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedFullScreenSearchBar$3$1$1", f = "SearchBar.kt", i = {}, l = {360}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f25368b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(xv xvVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f25368b = xvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f25368b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25367a;
            if (i10 == 0) {
                ResultKt.n(obj);
                xv xvVar = this.f25368b;
                this.f25367a = 1;
                if (xvVar.b(this) == coroutineSingletons) {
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
            return ((j) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedFullScreenSearchBar$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2772\n75#3:2771\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedFullScreenSearchBar$4\n*L\n363#1:2759,6\n386#1:2765,6\n391#1:2772,6\n390#1:2771\n*E\n"})
    static final class k implements Function3<androidx.compose.material3.internal.h3, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xv f25369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f25370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f25371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ tt f25372d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f25373e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f25374f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> f25375g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25376h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25377i;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedFullScreenSearchBar$4$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$ExpandedFullScreenSearchBar$4$1\n*L\n368#1:2759\n368#1:2760,9\n368#1:2799\n368#1:2769,6\n368#1:2784,3\n368#1:2793,2\n368#1:2798\n368#1:2775,9\n368#1:2795,3\n368#1:2787,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.k0 f25378a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25379b;

            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.ui.focus.k0 k0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f25378a = k0Var;
                this.f25379b = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-2142632188, i10, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar.<anonymous>.<anonymous> (SearchBar.kt:367)");
                }
                androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(androidx.compose.ui.g0.O, this.f25378a);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f25379b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedFullScreenSearchBar$4$2$1", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25380a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.k0 f25381b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.focus.k0 k0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f25381b = k0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f25381b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f25380a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                androidx.compose.ui.focus.k0.j(this.f25381b, 0, 1, null);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$ExpandedFullScreenSearchBar$4$3$1", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25382a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ xv f25383b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.platform.v4 f25384c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(xv xvVar, androidx.compose.ui.platform.v4 v4Var, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f25383b = xvVar;
                this.f25384c = v4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f25383b, this.f25384c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.compose.ui.platform.v4 v4Var;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f25382a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                if (this.f25383b.h() == yv.Collapsed && (v4Var = this.f25384c) != null) {
                    v4Var.c();
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        k(xv xvVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function2, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f25369a = xvVar;
            this.f25370b = g0Var;
            this.f25371c = j5Var;
            this.f25372d = ttVar;
            this.f25373e = f10;
            this.f25374f = f11;
            this.f25375g = function2;
            this.f25376h = function3;
            this.f25377i = function22;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.material3.internal.h3 h3Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | ((i10 & 8) == 0 ? h0Var.M(h3Var) : h0Var.t0(h3Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(625093617, i11, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar.<anonymous> (SearchBar.kt:362)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new androidx.compose.ui.focus.k0();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR0;
            nv.U(this.f25369a, h3Var, androidx.compose.runtime.internal.a0.e(-2142632188, true, new a(k0Var, this.f25377i), h0Var, 54), this.f25370b, this.f25371c, this.f25372d, this.f25373e, this.f25374f, this.f25375g.invoke(h0Var, 0), this.f25376h, h0Var, ((i11 << 3) & org.objectweb.asm.w.Y1) | androidx.media3.exoplayer.i5.R0);
            Unit unit = Unit.f107790a;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new b(k0Var, null);
                h0Var.h0(objR02);
            }
            androidx.compose.runtime.y1.i(unit, (Function2) objR02, h0Var, 6);
            androidx.compose.ui.platform.v4 v4Var = (androidx.compose.ui.platform.v4) h0Var.f0(androidx.compose.ui.platform.o1.B());
            yv yvVarH = this.f25369a.h();
            boolean zM = h0Var.M(this.f25369a) | h0Var.M(v4Var);
            xv xvVar = this.f25369a;
            Object objR03 = h0Var.r0();
            if (zM || objR03 == aVar.a()) {
                objR03 = new c(xvVar, v4Var, null);
                h0Var.h0(objR03);
            }
            androidx.compose.runtime.y1.i(yvVarH, (Function2) objR03, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.material3.internal.h3 h3Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h3Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$FullScreenSearchBarLayout$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n1#2:2759\n563#3,2:2760\n34#3,6:2762\n565#3:2768\n563#3,2:2769\n34#3,6:2771\n565#3:2777\n563#3,2:2778\n34#3,6:2780\n565#3:2786\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$FullScreenSearchBarLayout$2$1\n*L\n2505#1:2760,2\n2505#1:2762,6\n2505#1:2768\n2508#1:2769,2\n2508#1:2771,6\n2508#1:2777\n2520#1:2778,2\n2520#1:2780,6\n2520#1:2786\n*E\n"})
    static final class l implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<g0.b> f25385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f25386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.b3 f25387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<g0.b> f25388d;

        l(androidx.compose.runtime.e5<g0.b> e5Var, xv xvVar, androidx.compose.material3.internal.b3 b3Var, androidx.compose.runtime.e5<g0.b> e5Var2) {
            this.f25385a = e5Var;
            this.f25386b = xvVar;
            this.f25387c = b3Var;
            this.f25388d = e5Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.runtime.e5 e5Var, float f10, final xv xvVar, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, int i10, androidx.compose.ui.layout.t2 t2Var3, int i11, long j10, androidx.compose.ui.layout.h1 h1Var, int i12, androidx.compose.runtime.e5 e5Var2, int i13, int i14, t2.a aVar) {
            g0.b bVar = (g0.b) e5Var.getValue();
            int iS = androidx.compose.ui.util.f.s(0, bVar != null ? i(bVar, j10, h1Var, i12, xvVar) : 0, f10);
            g0.b bVar2 = (g0.b) e5Var.getValue();
            int iS2 = androidx.compose.ui.util.f.s(0, bVar2 != null ? j(bVar2, e5Var2, j10, i13, h1Var, i14, xvVar) : 0, f10);
            int iS3 = androidx.compose.ui.util.f.s(nv.P0(xvVar).t(), iS, xvVar.g());
            int iS4 = androidx.compose.ui.util.f.s(nv.P0(xvVar).B(), iS2, xvVar.g());
            t2.a.P(aVar, t2Var, iS3, iS4, 0.0f, 4, null);
            int i15 = iS4 + i10;
            t2.a.P(aVar, t2Var2, iS3, i15, 0.0f, 4, null);
            t2.a.F0(aVar, t2Var3, iS3, t2Var2.t1() + i15 + i11, 0.0f, new Function1() { // from class: androidx.compose.material3.pv
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nv.l.k(xvVar, (androidx.compose.ui.graphics.j3) obj);
                }
            }, 4, null);
            return Unit.f107790a;
        }

        private static final int i(g0.b bVar, long j10, androidx.compose.ui.layout.h1 h1Var, int i10, xv xvVar) {
            int iP = bVar.h() == androidx.compose.material3.internal.n3.Left ? (androidx.compose.ui.unit.c.p(j10) - h1Var.f8(nv.f25303n)) - i10 : h1Var.f8(nv.f25303n);
            int iX = nv.P0(xvVar).x() - i10;
            if (iP < iX) {
                iP = iX;
            }
            int iT = nv.P0(xvVar).t();
            return iP > iT ? iT : iP;
        }

        private static final int j(g0.b bVar, androidx.compose.runtime.e5<g0.b> e5Var, long j10, int i10, androidx.compose.ui.layout.h1 h1Var, int i11, xv xvVar) {
            float fJ = bVar.j();
            g0.b value = e5Var.getValue();
            if (value == null) {
                return 0;
            }
            float fJ2 = fJ - value.j();
            float fAbs = Math.abs(fJ2) / androidx.compose.ui.unit.c.o(j10);
            int iO = ((androidx.compose.ui.unit.c.o(j10) - i10) / 2) - h1Var.f8(nv.f25303n);
            if (iO < 0) {
                iO = 0;
            }
            int iS = (androidx.compose.ui.util.f.s(0, Math.min(iO, h1Var.f8(nv.f25305p)), fAbs) * ((int) Math.signum(fJ2))) + i11;
            int iB = nv.P0(xvVar).B();
            return iS > iB ? iB : iS;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(xv xvVar, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(xvVar.g());
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            final androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            final long j11 = j10;
            float fA1 = nv.a1(this.f25385a.getValue());
            int iG = nv.P0(this.f25386b).G();
            Integer numValueOf = Integer.valueOf(iG);
            if (iG == 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : h1Var2.f8(nv.U0());
            int iR = nv.P0(this.f25386b).r();
            Integer numValueOf2 = iR != 0 ? Integer.valueOf(iR) : null;
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : h1Var2.f8(ju.f23917a.R());
            int iL0 = MathKt.L0(androidx.compose.ui.unit.c.p(j11) * nv.f25302m);
            final int i10 = iL0 < iIntValue ? iIntValue : iL0;
            int iL02 = MathKt.L0(androidx.compose.ui.unit.c.o(j11) * nv.f25302m);
            final int i11 = iL02 < iIntValue2 ? iIntValue2 : iL02;
            int iS = androidx.compose.ui.util.f.s(androidx.compose.ui.unit.c.p(j11), i10, fA1);
            int iS2 = androidx.compose.ui.util.f.s(androidx.compose.ui.unit.c.o(j11), i11, fA1);
            int i12 = androidx.compose.ui.unit.d.i(j11, androidx.compose.ui.util.f.s(iIntValue, iS, this.f25386b.g()));
            int iH = androidx.compose.ui.unit.d.h(j11, androidx.compose.ui.util.f.s(iIntValue2, iS2, this.f25386b.g()));
            int size = list2.size();
            int i13 = 0;
            while (i13 < size) {
                androidx.compose.ui.layout.e1 e1Var = list2.get(i13);
                final float f10 = fA1;
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Surface")) {
                    androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(i12, iH));
                    List<? extends androidx.compose.ui.layout.e1> list3 = list2;
                    int size2 = list3.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        androidx.compose.ui.layout.e1 e1Var2 = list2.get(i14);
                        final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
                        int i15 = iH;
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "InputField")) {
                            androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.c.f37204b.c(i12, iIntValue2));
                            final int iF8 = h1Var2.f8(nv.V0()) + this.f25387c.a(h1Var2);
                            int iF82 = h1Var2.f8(nv.V0());
                            final int iS3 = androidx.compose.ui.util.f.s(0, iF8, Math.min(this.f25386b.g(), 1 - f10));
                            int iS4 = androidx.compose.ui.util.f.s(0, iF82, this.f25386b.g());
                            int iT1 = t2VarZ02.t1() + iS3 + iS4;
                            int size3 = list3.size();
                            int i16 = 0;
                            while (i16 < size3) {
                                androidx.compose.ui.layout.e1 e1Var3 = list2.get(i16);
                                final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ02;
                                final int i17 = iS4;
                                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "Content")) {
                                    int i18 = i15 - iT1;
                                    if (i18 < 0) {
                                        i18 = 0;
                                    }
                                    final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.d.a(i12, i12, 0, i18));
                                    int iP = androidx.compose.ui.unit.c.p(j11);
                                    int iO = androidx.compose.ui.unit.c.o(j11);
                                    final androidx.compose.runtime.e5<g0.b> e5Var = this.f25385a;
                                    final xv xvVar = this.f25386b;
                                    final androidx.compose.runtime.e5<g0.b> e5Var2 = this.f25388d;
                                    return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.material3.qv
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return nv.l.h(e5Var, f10, xvVar, t2Var, t2Var2, iS3, t2VarZ03, i17, j11, h1Var2, i10, e5Var2, i11, iF8, (t2.a) obj);
                                        }
                                    }, 4, null);
                                }
                                i16++;
                                h1Var2 = h1Var;
                                list2 = list;
                                j11 = j10;
                                t2VarZ02 = t2Var2;
                                iS4 = i17;
                            }
                            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                        }
                        i14++;
                        h1Var2 = h1Var;
                        list2 = list;
                        j11 = j10;
                        t2VarZ0 = t2Var;
                        iH = i15;
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                i13++;
                h1Var2 = h1Var;
                list2 = list;
                j11 = j10;
                fA1 = f10;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$3$1", f = "SearchBar.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f25392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25394f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, boolean z10, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f25390b = cVar;
            this.f25391c = z10;
            this.f25392d = b5Var;
            this.f25393e = e5Var;
            this.f25394f = e5Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f25390b, this.f25391c, this.f25392d, this.f25393e, this.f25394f, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            m mVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25389a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.z0 z0Var = (((Number) this.f25390b.v()).floatValue() <= 0.0f || ((Number) this.f25390b.v()).floatValue() >= 1.0f) ? this.f25391c ? nv.f25311v : nv.f25312w : nv.f25313x;
                float f10 = this.f25391c ? 1.0f : 0.0f;
                if (((Number) this.f25390b.v()).floatValue() != f10) {
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f25390b;
                    Float f11 = new Float(f10);
                    this.f25389a = 1;
                    mVar = this;
                    if (androidx.compose.animation.core.c.i(cVar, f11, z0Var, null, null, mVar, 12, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (!mVar.f25391c) {
                    mVar.f25392d.A(Float.NaN);
                    mVar.f25393e.setValue(null);
                    mVar.f25394f.setValue(null);
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            mVar = this;
            if (!mVar.f25391c) {
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Landroidx/compose/material3/internal/BackEventCompat;", "progress", "", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1", f = "SearchBar.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.flow.i<? extends androidx.activity.m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.a5 f25397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f25398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f25400f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f25401g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25402h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25403i;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1", f = "SearchBar.kt", i = {}, l = {573}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25404a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.b5 f25405b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<androidx.activity.m> f25406c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25407d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f25408e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f25409f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25410g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25411h;

            /* JADX INFO: renamed from: androidx.compose.material3.nv$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SearchBar.kt */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0194a<T> implements kotlinx.coroutines.flow.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25412a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25413b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25414c;

                C0194a(androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar) {
                    this.f25412a = e5Var;
                    this.f25413b = e5Var2;
                    this.f25414c = cVar;
                }

                @Override // kotlinx.coroutines.flow.j
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(androidx.activity.m mVar, Continuation<? super Unit> continuation) {
                    if (this.f25412a.getValue() == null) {
                        this.f25412a.setValue(mVar);
                    }
                    this.f25413b.setValue(mVar);
                    Object objC = this.f25414c.C(new Float(1 - androidx.compose.material3.internal.g3.f23266a.a(mVar.b())), continuation);
                    return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
                }
            }

            /* JADX INFO: compiled from: SearchBar.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1$2", f = "SearchBar.kt", i = {}, l = {585}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f25415a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25416b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.b5 f25417c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25418d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25419e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f25416b = cVar;
                    this.f25417c = b5Var;
                    this.f25418d = e5Var;
                    this.f25419e = e5Var2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f25416b, this.f25417c, this.f25418d, this.f25419e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    b bVar;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f25415a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f25416b;
                        Float f10 = new Float(1.0f);
                        androidx.compose.animation.core.z0 z0Var = nv.f25313x;
                        this.f25415a = 1;
                        bVar = this;
                        if (androidx.compose.animation.core.c.i(cVar, f10, z0Var, null, null, bVar, 12, null) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        bVar = this;
                    }
                    bVar.f25417c.A(Float.NaN);
                    bVar.f25418d.setValue(null);
                    bVar.f25419e.setValue(null);
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.runtime.b5 b5Var, kotlinx.coroutines.flow.i<androidx.activity.m> iVar, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, Function1<? super Boolean, Unit> function1, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f25405b = b5Var;
                this.f25406c = iVar;
                this.f25407d = cVar;
                this.f25408e = function1;
                this.f25409f = r0Var;
                this.f25410g = e5Var;
                this.f25411h = e5Var2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f25405b, this.f25406c, this.f25407d, this.f25408e, this.f25409f, this.f25410g, this.f25411h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f25404a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        this.f25405b.A(Float.NaN);
                        kotlinx.coroutines.flow.i<androidx.activity.m> iVar = this.f25406c;
                        C0194a c0194a = new C0194a(this.f25410g, this.f25411h, this.f25407d);
                        this.f25404a = 1;
                        if (iVar.collect(c0194a, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f25405b.A(((Number) this.f25407d.v()).floatValue());
                    this.f25408e.invoke(Boolean.FALSE);
                } catch (CancellationException unused) {
                    kotlinx.coroutines.k.f(this.f25409f, null, null, new b(this.f25407d, this.f25405b, this.f25410g, this.f25411h, null), 3, null);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(androidx.compose.foundation.a5 a5Var, androidx.compose.runtime.b5 b5Var, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, Function1<? super Boolean, Unit> function1, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f25397c = a5Var;
            this.f25398d = b5Var;
            this.f25399e = cVar;
            this.f25400f = function1;
            this.f25401g = r0Var;
            this.f25402h = e5Var;
            this.f25403i = e5Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = new n(this.f25397c, this.f25398d, this.f25399e, this.f25400f, this.f25401g, this.f25402h, this.f25403i, continuation);
            nVar.f25396b = obj;
            return nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25395a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVar = (kotlinx.coroutines.flow.i) this.f25396b;
                androidx.compose.foundation.a5 a5Var = this.f25397c;
                a aVar = new a(this.f25398d, iVar, this.f25399e, this.f25400f, this.f25401g, this.f25402h, this.f25403i, null);
                this.f25395a = 1;
                if (androidx.compose.foundation.a5.e(a5Var, null, aVar, this, 1, null) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.flow.i<androidx.activity.m> iVar, Continuation<? super Unit> continuation) {
            return ((n) create(iVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tt f25420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f25422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<String, Unit> f25423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f25424e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f25425f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f25426g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25427h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25428i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25429j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f25430k;

        /* JADX WARN: Multi-variable type inference failed */
        o(tt ttVar, String str, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, boolean z10, Function1<? super Boolean, Unit> function13, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.foundation.interaction.j jVar) {
            this.f25420a = ttVar;
            this.f25421b = str;
            this.f25422c = function1;
            this.f25423d = function12;
            this.f25424e = z10;
            this.f25425f = function13;
            this.f25426g = z11;
            this.f25427h = function2;
            this.f25428i = function22;
            this.f25429j = function23;
            this.f25430k = jVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1597173218, i10, -1, "androidx.compose.material3.SearchBar.<anonymous> (SearchBar.kt:1969)");
            }
            ju.f23917a.r(this.f25421b, this.f25422c, this.f25423d, this.f25424e, this.f25425f, androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f25426g, this.f25427h, this.f25428i, this.f25429j, this.f25420a.c(), this.f25430k, h0Var, n.c.f61245m, androidx.media3.exoplayer.i5.R0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f25431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tt f25432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f25433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f25434d;

        p(androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11) {
            this.f25431a = j5Var;
            this.f25432b = ttVar;
            this.f25433c = f10;
            this.f25434d = f11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1304392981, i10, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2119)");
            }
            t10.c(null, this.f25431a, this.f25432b.a(), r6.g(this.f25432b.a(), h0Var, 0), this.f25433c, this.f25434d, null, y6.f29114a.b(), h0Var, 12582912, 65);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n1282#2,6:2759\n87#3:2765\n84#3,9:2766\n94#3:2805\n79#4,6:2775\n86#4,3:2790\n89#4,2:2799\n93#4:2804\n347#5,9:2781\n356#5,3:2801\n4206#6,6:2793\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n*L\n2136#1:2759,6\n2136#1:2765\n2136#1:2766,9\n2136#1:2805\n2136#1:2775,6\n2136#1:2790,3\n2136#1:2799,2\n2136#1:2804\n2136#1:2781,9\n2136#1:2801,3\n2136#1:2793,6\n*E\n"})
    static final class q implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tt f25436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25437c;

        /* JADX WARN: Multi-variable type inference failed */
        q(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, tt ttVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25435a = cVar;
            this.f25436b = ttVar;
            this.f25437c = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.animation.core.c cVar, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) cVar.v()).floatValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1831594093, i10, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2135)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zT0 = h0Var.t0(this.f25435a);
            final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f25435a;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.rv
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return nv.q.h(cVar, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0);
            tt ttVar = this.f25436b;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25437c;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            od.h(null, 0.0f, ttVar.b(), h0Var, 0, 3);
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, u0Var, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n563#2,2:2759\n34#2,6:2761\n565#2:2767\n563#2,2:2768\n34#2,6:2770\n565#2:2776\n117#2,2:2777\n34#2,6:2779\n119#2:2785\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n*L\n2195#1:2759,2\n2195#1:2761,6\n2195#1:2767\n2196#1:2768,2\n2196#1:2770,6\n2196#1:2776\n2197#1:2777,2\n2197#1:2779,6\n2197#1:2785\n*E\n"})
    static final class r implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f25438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.b3 f25439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f25441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.activity.m> f25442e;

        r(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.material3.internal.b3 b3Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.e5<androidx.activity.m> e5Var2) {
            this.f25438a = cVar;
            this.f25439b = b3Var;
            this.f25440c = e5Var;
            this.f25441d = b5Var;
            this.f25442e = e5Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.h1 h1Var, long j10, androidx.compose.runtime.e5 e5Var, float f10, float f11, androidx.compose.runtime.e5 e5Var2, int i10, androidx.compose.ui.layout.t2 t2Var, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, androidx.compose.ui.layout.t2 t2Var3, int i13, t2.a aVar) {
            int iF8 = h1Var.f8(nv.f25303n);
            int iN0 = nv.N0(j10, iF8, (androidx.activity.m) e5Var.getValue(), h1Var.getLayoutDirection(), f10, f11);
            int iO0 = nv.O0(j10, iF8, (androidx.activity.m) e5Var.getValue(), (androidx.activity.m) e5Var2.getValue(), i10, h1Var.f8(nv.f25305p), f11);
            t2.a.e0(aVar, t2Var, iN0, iO0 + i11, 0.0f, 4, null);
            int i14 = iO0 + i12;
            t2.a.e0(aVar, t2Var2, iN0, i14, 0.0f, 4, null);
            if (t2Var3 != null) {
                t2.a.e0(aVar, t2Var3, iN0, t2Var2.t1() + i14 + i13, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, final long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            final androidx.compose.ui.layout.t2 t2VarZ0;
            int iO;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            long j11 = j10;
            final float fFloatValue = ((Number) this.f25438a.v()).floatValue();
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.compose.ui.layout.e1 e1Var2 = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "InputField")) {
                    List<? extends androidx.compose.ui.layout.e1> list2 = list;
                    int size2 = list2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        androidx.compose.ui.layout.e1 e1Var3 = list.get(i11);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "Surface")) {
                            int size3 = list2.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    e1Var = null;
                                    break;
                                }
                                e1Var = list.get(i12);
                                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Content")) {
                                    break;
                                }
                                i12++;
                            }
                            androidx.compose.ui.layout.e1 e1Var4 = e1Var;
                            final int iF8 = h1Var2.f8(nv.V0()) + this.f25439b.a(h1Var2);
                            int iF82 = h1Var2.f8(nv.V0());
                            int i13 = androidx.compose.ui.unit.d.i(j11, e1Var2.Y0(androidx.compose.ui.unit.c.o(j11)));
                            int iH = androidx.compose.ui.unit.d.h(j11, e1Var2.K0(androidx.compose.ui.unit.c.p(j11)));
                            int iL0 = MathKt.L0(androidx.compose.ui.unit.c.p(j11) * nv.f25302m);
                            int iL02 = MathKt.L0(androidx.compose.ui.unit.c.o(j11) * nv.f25302m);
                            final float fM0 = nv.M0(this.f25440c.getValue(), fFloatValue, this.f25441d.d());
                            int iS = androidx.compose.ui.util.f.s(i13, iL0, fM0);
                            int i14 = iF8 + iH;
                            int iS2 = androidx.compose.ui.util.f.s(i14, iL02, fM0);
                            int iP = androidx.compose.ui.unit.c.p(j11);
                            int iO2 = androidx.compose.ui.unit.c.o(j11);
                            int iS3 = androidx.compose.ui.util.f.s(iS, iP, fFloatValue);
                            final int iS4 = androidx.compose.ui.util.f.s(iS2, iO2, fFloatValue);
                            final int iS5 = androidx.compose.ui.util.f.s(iF8, 0, fFloatValue);
                            final int iS6 = androidx.compose.ui.util.f.s(0, iF82, fFloatValue);
                            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.d.a(iS3, iP, iH, iH));
                            int iW1 = t2VarZ02.w1();
                            final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.c.f37204b.c(iW1, iS4 - iS5));
                            if (e1Var4 != null) {
                                if (androidx.compose.ui.unit.c.i(j10)) {
                                    iO = androidx.compose.ui.unit.c.o(j10) - (i14 + iF82);
                                    if (iO < 0) {
                                        iO = 0;
                                    }
                                } else {
                                    iO = androidx.compose.ui.unit.c.o(j10);
                                }
                                t2VarZ0 = e1Var4.Z0(androidx.compose.ui.unit.d.a(iW1, iW1, 0, iO));
                            } else {
                                t2VarZ0 = null;
                            }
                            final androidx.compose.runtime.e5<androidx.activity.m> e5Var = this.f25440c;
                            final androidx.compose.runtime.e5<androidx.activity.m> e5Var2 = this.f25442e;
                            return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iS4, null, new Function1() { // from class: androidx.compose.material3.sv
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return nv.r.g(h1Var, j10, e5Var, fFloatValue, fM0, e5Var2, iS4, t2VarZ03, iS5, t2VarZ02, iF8, t2VarZ0, iS6, (t2.a) obj);
                                }
                            }, 4, null);
                        }
                        i11++;
                        h1Var2 = h1Var;
                        j11 = j10;
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                i10++;
                h1Var2 = h1Var;
                j11 = j10;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements androidx.compose.ui.graphics.o2, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f25443a;

        s(Function0 function0) {
            this.f25443a = function0;
        }

        @Override // androidx.compose.ui.graphics.o2
        public final /* synthetic */ long a() {
            return ((androidx.compose.ui.graphics.h2) this.f25443a.invoke()).M();
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof androidx.compose.ui.graphics.o2) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f25443a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    static {
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        long jA = n6.a(aVar);
        long j10 = androidx.compose.ui.graphics.h2.f32507o;
        long jA2 = n6.a(aVar);
        long j11 = androidx.compose.ui.graphics.h2.f32507o;
        long jA3 = n6.a(aVar);
        long j12 = androidx.compose.ui.graphics.h2.f32507o;
        long jA4 = n6.a(aVar);
        long j13 = androidx.compose.ui.graphics.h2.f32507o;
        long jA5 = n6.a(aVar);
        long j14 = androidx.compose.ui.graphics.h2.f32507o;
        aVar.getClass();
        long j15 = androidx.compose.ui.graphics.h2.f32507o;
        aVar.getClass();
        f25290a = new j40(jA, j10, jA2, j11, jA3, j12, jA4, j13, jA5, j14, new androidx.compose.foundation.text.selection.v5(j15, androidx.compose.ui.graphics.h2.f32507o, null), n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, n6.a(aVar), androidx.compose.ui.graphics.h2.f32507o, null);
        float f10 = 8;
        f25294e = f10;
        f25295f = ju.f23917a.R() / 2;
        f25296g = androidx.media3.extractor.ts.c0.A;
        f25298i = 360;
        f25299j = 720;
        f25300k = f10;
        f25301l = 4;
        f25303n = f10;
        f25305p = 24;
        androidx.compose.animation.core.e0 e0VarC = c0.i1.f67275a.c();
        f25309t = e0VarC;
        androidx.compose.animation.core.e0 e0Var = new androidx.compose.animation.core.e0(0.0f, 1.0f, 0.0f, 1.0f);
        f25310u = e0Var;
        androidx.compose.animation.core.a4 a4Var = new androidx.compose.animation.core.a4(600, 100, e0VarC);
        f25311v = a4Var;
        androidx.compose.animation.core.a4 a4Var2 = new androidx.compose.animation.core.a4(f25307r, 100, e0Var);
        f25312w = a4Var2;
        f25313x = androidx.compose.animation.core.o.t(f25307r, 0, e0Var, 2, null);
        androidx.compose.animation.core.a4 a4Var3 = new androidx.compose.animation.core.a4(600, 100, e0VarC);
        f25314y = a4Var3;
        androidx.compose.animation.core.a4 a4Var4 = new androidx.compose.animation.core.a4(f25307r, 100, e0Var);
        f25315z = a4Var4;
        A = androidx.compose.animation.l0.p(a4Var, 0.0f, 2, null).c(androidx.compose.animation.l0.n(a4Var3, null, false, null, 14, null));
        B = androidx.compose.animation.l0.r(a4Var2, 0.0f, 2, null).d(androidx.compose.animation.l0.D(a4Var4, null, false, null, 14, null));
    }

    public static Unit B(xv xvVar, androidx.compose.ui.layout.j0 j0Var) {
        xvVar.j(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final void C(final androidx.compose.foundation.interaction.h hVar, final Function0<Unit> function0, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-652650823);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-652650823, i11, -1, "androidx.compose.material3.DetectClickFromInteractionSource (SearchBar.kt:2592)");
            }
            int i12 = i11 & 14;
            boolean z10 = (i12 == 4) | ((i11 & org.objectweb.asm.w.Y1) == 32);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(hVar, function0, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.y1.i(hVar, (Function2) objR0, h0VarA0, i12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.nu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nv.D(hVar, function0, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.foundation.interaction.h hVar, Function0 function0, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        C(hVar, function0, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0108  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void E(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i13;
        int i14;
        float f12;
        androidx.compose.runtime.h0 h0Var2;
        final tt ttVar2;
        final androidx.compose.ui.g0 g0Var3;
        final float f13;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarM;
        androidx.compose.runtime.h0 h0Var3;
        int i15;
        int i16;
        tt ttVarH;
        tt ttVar3;
        float fT;
        float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2008777812);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        int i17 = i11 & 8;
        if (i17 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    j5Var2 = j5Var;
                    int i18 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                    i12 |= i18;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i18;
            } else {
                j5Var2 = j5Var;
            }
            if ((196608 & i10) == 0) {
                i12 |= ((i11 & 32) == 0 && h0VarA0.M(ttVar)) ? 131072 : 65536;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                if ((1572864 & i10) == 0) {
                    i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                }
                i14 = i11 & 128;
                if (i14 != 0) {
                    i12 |= 12582912;
                    f12 = f11;
                } else {
                    f12 = f11;
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.R(f12) ? 8388608 : 4194304;
                    }
                }
                if ((i11 & 256) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i17 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i11 & 16) != 0) {
                            j5VarM = ju.f23917a.M(h0VarA0, 6);
                            i12 &= -57345;
                        } else {
                            j5VarM = j5Var2;
                        }
                        if ((i11 & 32) != 0) {
                            i16 = i14;
                            i15 = 0;
                            ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                            h0Var3 = h0VarA0;
                            i12 &= -458753;
                        } else {
                            h0Var3 = h0VarA0;
                            i15 = 0;
                            i16 = i14;
                            ttVarH = ttVar;
                        }
                        float fU = i13 != 0 ? ju.f23917a.U() : f10;
                        if (i16 != 0) {
                            tt ttVar4 = ttVarH;
                            j5Var2 = j5VarM;
                            ttVar3 = ttVar4;
                            fT = ju.f23917a.T();
                        } else {
                            tt ttVar5 = ttVarH;
                            j5Var2 = j5VarM;
                            ttVar3 = ttVar5;
                            fT = f12;
                        }
                        f15 = fU;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        ttVar3 = ttVar;
                        f15 = f10;
                        h0Var3 = h0VarA0;
                        fT = f12;
                        i15 = 0;
                    }
                    h0Var3.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-2008777812, i12, -1, "androidx.compose.material3.DockedSearchBar (SearchBar.kt:657)");
                    }
                    long jA = ttVar3.a();
                    long jG = r6.g(ttVar3.a(), h0Var3, i15);
                    tt ttVar6 = ttVar3;
                    int i19 = i12 >> 6;
                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                    androidx.compose.ui.graphics.j5 j5Var3 = j5Var2;
                    t10.c(androidx.compose.foundation.layout.u9.B(androidx.compose.ui.q0.a(g0Var2, 1.0f), f25298i), j5Var3, jA, jG, f15, fT, null, androidx.compose.runtime.internal.a0.e(401953073, true, new b(function2, z10, ttVar3, function3), h0Var3, 54), h0Var4, ((i12 >> 9) & org.objectweb.asm.w.Y1) | 12582912 | (57344 & i19) | (i19 & org.objectweb.asm.w.f117652d), 64);
                    j5Var2 = j5Var3;
                    h0Var2 = h0Var4;
                    boolean z11 = (i12 & 896) == 256;
                    Object objR0 = h0Var2.r0();
                    if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new Function0() { // from class: androidx.compose.material3.dv
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return nv.J(function1);
                            }
                        };
                        h0Var2.h0(objR0);
                    }
                    androidx.compose.material3.internal.k0.c(z10, (Function0) objR0, h0Var2, (i12 >> 3) & 14, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    ttVar2 = ttVar6;
                    g0Var3 = g0Var2;
                    f14 = f15;
                    f13 = fT;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    ttVar2 = ttVar;
                    g0Var3 = g0Var2;
                    f13 = f12;
                    f14 = f10;
                }
                final androidx.compose.ui.graphics.j5 j5Var4 = j5Var2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ev
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return nv.K(function2, z10, function1, g0Var3, j5Var4, ttVar2, f14, f13, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 1572864;
            i14 = i11 & 128;
            if (i14 != 0) {
            }
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
            }
            final androidx.compose.ui.graphics.j5 j5Var42 = j5Var2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) == 0) {
        }
        i13 = i11 & 64;
        if (i13 != 0) {
        }
        i14 = i11 & 128;
        if (i14 != 0) {
        }
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((38347923 & i12) != 38347922, i12 & 1)) {
        }
        final androidx.compose.ui.graphics.j5 j5Var422 = j5Var2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(message = "Use overload which takes inputField as a parameter", replaceWith = @ReplaceWith(expression = "DockedSearchBar(\n    inputField = {\n        SearchBarDefaults.InputField(\n            query = query,\n            onQueryChange = onQueryChange,\n            onSearch = onSearch,\n            expanded = active,\n            onExpandedChange = onActiveChange,\n            enabled = enabled,\n            placeholder = placeholder,\n            leadingIcon = leadingIcon,\n            trailingIcon = trailingIcon,\n            colors = colors.inputFieldColors,\n            interactionSource = interactionSource,\n        )\n    },\n    expanded = active,\n    onExpandedChange = onActiveChange,\n    modifier = modifier,\n    shape = shape,\n    colors = colors,\n    tonalElevation = tonalElevation,\n    shadowElevation = shadowElevation,\n    content = content,\n)", imports = {}))
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.l final Function1<? super String, Unit> function12, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function13, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function1<? super String, Unit> function14;
        int i14;
        final androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final tt ttVar2;
        final float f12;
        final androidx.compose.foundation.interaction.j jVar2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final boolean z13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        int i28;
        androidx.compose.ui.graphics.j5 j5VarM;
        boolean z14;
        androidx.compose.runtime.h0 h0Var3;
        int i29;
        tt ttVarH;
        int i30;
        float fU;
        androidx.compose.foundation.interaction.j jVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        tt ttVar3;
        float f14;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        androidx.compose.ui.g0 g0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        boolean z15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1929583712);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(str) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function14 = function1;
        } else {
            function14 = function1;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function14) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function12) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.t0(function13) ? 16384 : 8192;
                    }
                    i14 = i12 & 32;
                    if (i14 == 0) {
                        i13 |= n.c.f61245m;
                        g0Var2 = g0Var;
                    } else {
                        g0Var2 = g0Var;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
                        }
                    }
                    i15 = i12 & 64;
                    if (i15 == 0) {
                        i13 |= 1572864;
                        z12 = z11;
                    } else {
                        z12 = z11;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.P(z12) ? 1048576 : 524288;
                        }
                    }
                    i16 = i12 & 128;
                    if (i16 == 0) {
                        i13 |= 12582912;
                        function24 = function2;
                    } else {
                        function24 = function2;
                        if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                        i13 |= 100663296;
                        function25 = function22;
                    } else {
                        function25 = function22;
                        if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function25) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                    }
                    i18 = i12 & 512;
                    if (i18 == 0) {
                        i13 |= 805306368;
                    } else {
                        if ((i10 & 805306368) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i20 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(j5Var)) ? 4 : 2);
                        } else {
                            i20 = i11;
                        }
                        if ((i11 & 48) == 0) {
                            i20 |= ((i12 & 2048) == 0 && h0VarA0.M(ttVar)) ? 32 : 16;
                        }
                        int i31 = i20;
                        i21 = i12 & 4096;
                        if (i21 != 0) {
                            i22 = i31 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i32 = i31;
                            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i32 |= h0VarA0.R(f10) ? 256 : 128;
                            }
                            i22 = i32;
                        }
                        i23 = i12 & 8192;
                        if (i23 != 0) {
                            i24 = i22 | 3072;
                        } else {
                            int i33 = i22;
                            if ((i11 & 3072) == 0) {
                                i24 = i33 | (h0VarA0.R(f11) ? 2048 : 1024);
                            } else {
                                i24 = i33;
                            }
                        }
                        i25 = i12 & 16384;
                        if (i25 != 0) {
                            i26 = i24 | 24576;
                        } else {
                            i26 = i24;
                            if ((i11 & 24576) == 0) {
                                i26 |= h0VarA0.M(jVar) ? 16384 : 8192;
                            }
                            if ((i12 & 32768) != 0) {
                                if ((i11 & n.c.f61245m) == 0) {
                                    i27 = i25;
                                    i26 |= h0VarA0.t0(function3) ? 131072 : 65536;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z16 = i15 != 0 ? true : z12;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = i16 != 0 ? null : function24;
                                        if (i17 != 0) {
                                            function25 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = i19 != 0 ? null : function23;
                                        if ((i12 & 1024) != 0) {
                                            i28 = i26 & (-15);
                                            j5VarM = ju.f23917a.M(h0VarA0, 6);
                                        } else {
                                            i28 = i26;
                                            j5VarM = j5Var;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i29 = i13;
                                            h0Var3 = h0VarA0;
                                            z14 = true;
                                            ttVarH = ju.f23917a.H(0L, 0L, null, h0Var3, 3072, 7);
                                            i30 = i28 & (-113);
                                        } else {
                                            z14 = true;
                                            h0Var3 = h0VarA0;
                                            i29 = i13;
                                            ttVarH = ttVar;
                                            i30 = i28;
                                        }
                                        fU = i21 != 0 ? ju.f23917a.U() : f10;
                                        float fT = i23 != 0 ? ju.f23917a.T() : f11;
                                        if (i27 != 0) {
                                            function29 = function25;
                                            ttVar3 = ttVarH;
                                            f14 = fT;
                                            j5Var3 = j5VarM;
                                            jVar3 = null;
                                        } else {
                                            jVar3 = jVar;
                                            function29 = function25;
                                            ttVar3 = ttVarH;
                                            f14 = fT;
                                            j5Var3 = j5VarM;
                                        }
                                        function210 = function213;
                                        g0Var3 = g0Var4;
                                        function211 = function212;
                                        z15 = z16;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 1024) != 0) {
                                            i26 &= -15;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i26 &= -113;
                                        }
                                        function210 = function23;
                                        ttVar3 = ttVar;
                                        f14 = f11;
                                        jVar3 = jVar;
                                        function29 = function25;
                                        z14 = true;
                                        g0Var3 = g0Var2;
                                        z15 = z12;
                                        function211 = function24;
                                        h0Var3 = h0VarA0;
                                        i30 = i26;
                                        j5Var3 = j5Var;
                                        fU = f10;
                                        i29 = i13;
                                    }
                                    h0Var3.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1929583712, i29, i30, "androidx.compose.material3.DockedSearchBar (SearchBar.kt:2047)");
                                    }
                                    int i34 = i29 >> 6;
                                    int i35 = i30 << 12;
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    float f15 = fU;
                                    E(androidx.compose.runtime.internal.a0.e(-1275782414, z14, new c(ttVar3, str, function14, function12, z10, function13, z15, function211, function29, function210, jVar3), h0Var3, 54), z10, function13, g0Var3, j5Var3, ttVar3, f15, f14, function3, h0Var4, (i34 & 7168) | (i34 & org.objectweb.asm.w.Y1) | 6 | (i34 & 896) | (57344 & i35) | (458752 & i35) | (3670016 & i35) | (i35 & 29360128) | ((i30 << 9) & 234881024), 0);
                                    tt ttVar4 = ttVar3;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    f12 = f14;
                                    h0Var2 = h0Var4;
                                    ttVar2 = ttVar4;
                                    z13 = z15;
                                    function26 = function29;
                                    jVar2 = jVar3;
                                    j5Var2 = j5Var3;
                                    f13 = f15;
                                    function27 = function211;
                                    function28 = function210;
                                } else {
                                    h0VarA0.E();
                                    j5Var2 = j5Var;
                                    ttVar2 = ttVar;
                                    f12 = f11;
                                    jVar2 = jVar;
                                    function26 = function25;
                                    z13 = z12;
                                    function27 = function24;
                                    h0Var2 = h0VarA0;
                                    function28 = function23;
                                    f13 = f10;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pu
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return nv.L(str, function1, function12, z10, function13, g0Var2, z13, function27, function26, function28, j5Var2, ttVar2, f13, f12, jVar2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i26 |= n.c.f61245m;
                            i27 = i25;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i12 & 32768) != 0) {
                        }
                        i27 = i25;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i19 = i18;
                    if ((i11 & 6) == 0) {
                    }
                    if ((i11 & 48) == 0) {
                    }
                    int i312 = i20;
                    i21 = i12 & 4096;
                    if (i21 != 0) {
                    }
                    i23 = i12 & 8192;
                    if (i23 != 0) {
                    }
                    i25 = i12 & 16384;
                    if (i25 != 0) {
                    }
                    if ((i12 & 32768) != 0) {
                    }
                    i27 = i25;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i14 = i12 & 32;
                if (i14 == 0) {
                }
                i15 = i12 & 64;
                if (i15 == 0) {
                }
                i16 = i12 & 128;
                if (i16 == 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i12 & 512;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i11 & 6) == 0) {
                }
                if ((i11 & 48) == 0) {
                }
                int i3122 = i20;
                i21 = i12 & 4096;
                if (i21 != 0) {
                }
                i23 = i12 & 8192;
                if (i23 != 0) {
                }
                i25 = i12 & 16384;
                if (i25 != 0) {
                }
                if ((i12 & 32768) != 0) {
                }
                i27 = i25;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            if ((i12 & 16) != 0) {
            }
            i14 = i12 & 32;
            if (i14 == 0) {
            }
            i15 = i12 & 64;
            if (i15 == 0) {
            }
            i16 = i12 & 128;
            if (i16 == 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i12 & 512;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i11 & 6) == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            int i31222 = i20;
            i21 = i12 & 4096;
            if (i21 != 0) {
            }
            i23 = i12 & 8192;
            if (i23 != 0) {
            }
            i25 = i12 & 16384;
            if (i25 != 0) {
            }
            if ((i12 & 32768) != 0) {
            }
            i27 = i25;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 8) == 0) {
        }
        if ((i12 & 16) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i12 & 512;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i11 & 6) == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        int i312222 = i20;
        i21 = i12 & 4096;
        if (i21 != 0) {
        }
        i23 = i12 & 8192;
        if (i23 != 0) {
        }
        i25 = i12 & 16384;
        if (i25 != 0) {
        }
        if ((i12 & 32768) != 0) {
        }
        i27 = i25;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i26 & 74899) == 74898) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void G(final xv xvVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.g0 g0Var, final androidx.compose.ui.graphics.j5 j5Var, final tt ttVar, final float f10, final float f11, final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1402423467);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(xvVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            g0Var2 = g0Var;
            i11 |= h0VarA0.M(g0Var2) ? 256 : 128;
        } else {
            g0Var2 = g0Var;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(ttVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.R(f11) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1402423467, i11, -1, "androidx.compose.material3.DockedSearchBarLayout (SearchBar.kt:2323)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR0);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            boolean zW0 = W0(xvVar);
            boolean zT0 = h0VarA0.t0(r0Var) | ((i11 & 14) == 4);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == aVar.a()) {
                objR02 = new Function0() { // from class: androidx.compose.material3.xu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return nv.H(r0Var, xvVar);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.material3.internal.k0.c(zW0, (Function0) objR02, h0VarA0, 0, 0);
            int i12 = i11 >> 3;
            h0Var2 = h0VarA0;
            t10.c(androidx.compose.foundation.layout.ac.r(g0Var2), j5Var, ttVar.a(), r6.g(ttVar.a(), h0VarA0, 0), f10, f11, null, androidx.compose.runtime.internal.a0.e(-956905210, true, new e(function2, xvVar, ttVar, function3), h0VarA0, 54), h0Var2, ((i11 >> 6) & org.objectweb.asm.w.Y1) | 12582912 | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 64);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.g0 g0Var3 = g0Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nv.I(xvVar, function2, g0Var3, j5Var, ttVar, f10, f11, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(kotlinx.coroutines.r0 r0Var, xv xvVar) {
        kotlinx.coroutines.k.f(r0Var, null, null, new d(xvVar, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        G(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(Function2 function2, boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        E(function2, z10, function1, g0Var, j5Var, ttVar, f10, f11, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(String str, Function1 function1, Function1 function12, boolean z10, Function1 function13, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function2, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        F(str, function1, function12, z10, function13, g0Var, z11, function2, function22, function23, j5Var, ttVar, f10, f11, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ef  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(@qd.l final xv xvVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.ui.window.w wVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5VarM;
        tt ttVar2;
        int i13;
        float f12;
        int i14;
        int i15;
        androidx.compose.ui.window.w wVar2;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final androidx.compose.ui.window.w wVar3;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final tt ttVar3;
        final float f13;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0Var3;
        int i16;
        boolean z10;
        final tt ttVarH;
        int i17;
        androidx.compose.ui.g0 g0Var4;
        final float f15;
        final androidx.compose.ui.window.w wVar4;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1121062437);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(xvVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j5VarM = j5Var;
                    int i19 = h0VarA0.M(j5VarM) ? 2048 : 1024;
                    i12 |= i19;
                } else {
                    j5VarM = j5Var;
                }
                i12 |= i19;
            } else {
                j5VarM = j5Var;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    ttVar2 = ttVar;
                    int i20 = h0VarA0.M(ttVar2) ? 16384 : 8192;
                    i12 |= i20;
                } else {
                    ttVar2 = ttVar;
                }
                i12 |= i20;
            } else {
                ttVar2 = ttVar;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((196608 & i10) == 0) {
                    f12 = f10;
                    i12 |= h0VarA0.R(f12) ? 131072 : 65536;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        i12 |= h0VarA0.R(f11) ? 1048576 : 524288;
                    }
                    i15 = i11 & 128;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else {
                        if ((12582912 & i10) == 0) {
                            wVar2 = wVar;
                            i12 |= h0VarA0.M(wVar2) ? 8388608 : 4194304;
                        }
                        if ((i11 & 256) == 0) {
                            if ((i10 & 100663296) == 0) {
                                function32 = function3;
                                i12 |= h0VarA0.t0(function32) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                                h0VarA0.E();
                                wVar3 = wVar;
                                h0Var2 = h0VarA0;
                                g0Var3 = g0Var2;
                                j5Var2 = j5VarM;
                                ttVar3 = ttVar2;
                                f13 = f10;
                                f14 = f11;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i18 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                        j5VarM = ju.f23917a.M(h0VarA0, 6);
                                    }
                                    if ((i11 & 16) != 0) {
                                        z10 = true;
                                        i16 = i15;
                                        ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                                        h0Var3 = h0VarA0;
                                        i12 &= -57345;
                                    } else {
                                        h0Var3 = h0VarA0;
                                        i16 = i15;
                                        z10 = true;
                                        ttVarH = ttVar2;
                                    }
                                    float fU = i13 != 0 ? ju.f23917a.U() : f10;
                                    float fT = i14 != 0 ? ju.f23917a.T() : f11;
                                    if (i16 != 0) {
                                        float f17 = fU;
                                        i17 = i12;
                                        g0Var4 = g0Var2;
                                        f15 = f17;
                                        j5Var3 = j5VarM;
                                        f16 = fT;
                                        wVar4 = new androidx.compose.ui.window.w(true, false, false, false, 6, (DefaultConstructorMarker) null);
                                    } else {
                                        float f18 = fU;
                                        i17 = i12;
                                        g0Var4 = g0Var2;
                                        f15 = f18;
                                        wVar4 = wVar;
                                        j5Var3 = j5VarM;
                                        f16 = fT;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i12 &= -57345;
                                    }
                                    tt ttVar4 = ttVar2;
                                    i17 = i12;
                                    g0Var4 = g0Var2;
                                    f15 = f12;
                                    h0Var3 = h0VarA0;
                                    ttVarH = ttVar4;
                                    j5Var3 = j5VarM;
                                    wVar4 = wVar2;
                                    z10 = true;
                                    f16 = f11;
                                }
                                h0Var3.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1121062437, i17, -1, "androidx.compose.material3.ExpandedDockedSearchBar (SearchBar.kt:435)");
                                }
                                if (!W0(xvVar)) {
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    o7VarC0 = h0Var3.c0();
                                    if (o7VarC0 != null) {
                                        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33 = function32;
                                        final androidx.compose.ui.g0 g0Var5 = g0Var4;
                                        function22 = new Function2() { // from class: androidx.compose.material3.iv
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return nv.N(xvVar, function2, g0Var5, j5Var3, ttVarH, f15, f16, wVar4, function33, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        };
                                        ((androidx.compose.runtime.m6) o7VarC0).a(function22);
                                        return;
                                    }
                                    return;
                                }
                                androidx.compose.ui.window.w wVar5 = wVar4;
                                int i21 = i17 & 14;
                                boolean z11 = i21 == 4 ? z10 : false;
                                Object objR0 = h0Var3.r0();
                                if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new h(xvVar);
                                    h0Var3.h0(objR0);
                                }
                                h hVar = (h) objR0;
                                Object objR02 = h0Var3.r0();
                                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR02 == aVar.a()) {
                                    objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var3);
                                    h0Var3.h0(objR02);
                                }
                                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
                                boolean zT0 = h0Var3.t0(r0Var) | (i21 == 4 ? z10 : false);
                                Object objR03 = h0Var3.r0();
                                if (zT0 || objR03 == aVar.a()) {
                                    objR03 = new Function0() { // from class: androidx.compose.material3.jv
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return nv.O(r0Var, xvVar);
                                        }
                                    };
                                    h0Var3.h0(objR03);
                                }
                                androidx.compose.ui.graphics.j5 j5Var4 = j5Var3;
                                tt ttVar5 = ttVarH;
                                float f19 = f15;
                                float f20 = f16;
                                androidx.compose.ui.g0 g0Var6 = g0Var4;
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                androidx.compose.ui.window.c.a(hVar, (Function0) objR03, wVar5, androidx.compose.runtime.internal.a0.e(-363177991, z10, new g(xvVar, g0Var4, j5Var4, ttVar5, f19, f20, function3, function2), h0Var3, 54), h0Var4, ((i17 >> 15) & 896) | 3072, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var6;
                                h0Var2 = h0Var4;
                                j5Var2 = j5Var4;
                                ttVar3 = ttVar5;
                                wVar3 = wVar5;
                                f13 = f19;
                                f14 = f20;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                function22 = new Function2() { // from class: androidx.compose.material3.kv
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return nv.P(xvVar, function2, g0Var3, j5Var2, ttVar3, f13, f14, wVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                };
                                ((androidx.compose.runtime.m6) o7VarC0).a(function22);
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        function32 = function3;
                        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    wVar2 = wVar;
                    if ((i11 & 256) == 0) {
                    }
                    function32 = function3;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i15 = i11 & 128;
                if (i15 == 0) {
                }
                wVar2 = wVar;
                if ((i11 & 256) == 0) {
                }
                function32 = function3;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f12 = f10;
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            i15 = i11 & 128;
            if (i15 == 0) {
            }
            wVar2 = wVar;
            if ((i11 & 256) == 0) {
            }
            function32 = function3;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        f12 = f10;
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        i15 = i11 & 128;
        if (i15 == 0) {
        }
        wVar2 = wVar;
        if ((i11 & 256) == 0) {
        }
        function32 = function3;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float M0(androidx.activity.m mVar, float f10, float f11) {
        if (mVar == null) {
            return 0.0f;
        }
        if (Float.isNaN(f11)) {
            return 1.0f;
        }
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        return f10 / f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        M(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N0(long j10, int i10, androidx.activity.m mVar, androidx.compose.ui.unit.x xVar, float f10, float f11) {
        if (mVar == null || f11 == 0.0f) {
            return 0;
        }
        return MathKt.L0((1 - f10) * ((androidx.compose.ui.unit.c.p(j10) * f25304o) - i10) * f11 * (mVar.c() == 0 ? 1 : -1) * (xVar == androidx.compose.ui.unit.x.Ltr ? 1 : -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(kotlinx.coroutines.r0 r0Var, xv xvVar) {
        kotlinx.coroutines.k.f(r0Var, null, null, new f(xvVar, null), 3, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int O0(long j10, int i10, androidx.activity.m mVar, androidx.activity.m mVar2, int i11, int i12, float f10) {
        if (mVar2 == null || mVar == null || f10 == 0.0f) {
            return 0;
        }
        int iMin = Math.min(Math.max(0, ((androidx.compose.ui.unit.c.o(j10) - i11) / 2) - i10), i12);
        float fE = mVar.e() - mVar2.e();
        float fAbs = Math.abs(fE) / androidx.compose.ui.unit.c.o(j10);
        return MathKt.L0(androidx.compose.ui.util.f.s(0, iMin, fAbs) * f10 * Math.signum(fE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.ui.window.w wVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        M(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, wVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.t P0(xv xvVar) {
        androidx.compose.ui.layout.j0 j0VarE = xvVar.e();
        if (j0VarE != null) {
            return androidx.compose.ui.unit.u.b(androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.i(j0VarE)), j0VarE.b());
        }
        androidx.compose.ui.unit.t.f37259e.getClass();
        return androidx.compose.ui.unit.t.f37261g;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f2  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Q(@qd.l final xv xvVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function22, @qd.m androidx.compose.ui.window.l lVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        tt ttVarH;
        int i13;
        float f12;
        int i14;
        float f13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function24;
        int i15;
        final float f14;
        final androidx.compose.ui.window.l lVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final tt ttVar2;
        androidx.compose.runtime.h0 h0Var2;
        final float f15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function25;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.ui.graphics.j5 j5VarS;
        androidx.compose.runtime.h0 h0Var3;
        boolean z10;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function27;
        int i16;
        final androidx.compose.ui.window.l lVar3;
        final float f16;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function28;
        int i17;
        final tt ttVar3;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final androidx.compose.ui.g0 g0Var4;
        final float f17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-909632031);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(xvVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j5Var2 = j5Var;
                    int i19 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                    i12 |= i19;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i19;
            } else {
                j5Var2 = j5Var;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    ttVarH = ttVar;
                    int i20 = h0VarA0.M(ttVarH) ? 16384 : 8192;
                    i12 |= i20;
                } else {
                    ttVarH = ttVar;
                }
                i12 |= i20;
            } else {
                ttVarH = ttVar;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((i10 & n.c.f61245m) == 0) {
                    f12 = f10;
                    i12 |= h0VarA0.R(f12) ? 131072 : 65536;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else {
                    if ((1572864 & i10) == 0) {
                        f13 = f11;
                        i12 |= h0VarA0.R(f13) ? 1048576 : 524288;
                    }
                    if ((12582912 & i10) != 0) {
                        if ((i11 & 128) == 0) {
                            function24 = function22;
                            int i21 = h0VarA0.t0(function24) ? 8388608 : 4194304;
                            i12 |= i21;
                        } else {
                            function24 = function22;
                        }
                        i12 |= i21;
                    } else {
                        function24 = function22;
                    }
                    i15 = i11 & 256;
                    if (i15 == 0) {
                        i12 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i12 |= h0VarA0.M(lVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i11 & 512) != 0) {
                        if ((i10 & 805306368) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarS = ju.f23917a.S(h0VarA0, 6);
                                } else {
                                    j5VarS = j5Var2;
                                }
                                int i22 = i12;
                                if ((i11 & 16) != 0) {
                                    z10 = true;
                                    h0Var3 = h0VarA0;
                                    i22 &= -57345;
                                    ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                                } else {
                                    h0Var3 = h0VarA0;
                                    z10 = true;
                                }
                                float fU = i13 != 0 ? ju.f23917a.U() : f10;
                                float fT = i14 != 0 ? ju.f23917a.T() : f11;
                                if ((i11 & 128) != 0) {
                                    function27 = i.f25366a;
                                    i16 = i22 & (-29360129);
                                } else {
                                    function27 = function22;
                                    i16 = i22;
                                }
                                if (i15 != 0) {
                                    function28 = function27;
                                    i17 = i16;
                                    ttVar3 = ttVarH;
                                    lVar3 = new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null);
                                    j5Var4 = j5VarS;
                                    f17 = fU;
                                    f16 = fT;
                                    g0Var4 = g0Var5;
                                } else {
                                    lVar3 = lVar;
                                    f16 = fT;
                                    function28 = function27;
                                    i17 = i16;
                                    ttVar3 = ttVarH;
                                    j5Var4 = j5VarS;
                                    g0Var4 = g0Var5;
                                    f17 = fU;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 128) != 0) {
                                    i12 &= -29360129;
                                }
                                i17 = i12;
                                g0Var4 = g0Var2;
                                j5Var4 = j5Var2;
                                ttVar3 = ttVarH;
                                f17 = f12;
                                function28 = function24;
                                z10 = true;
                                h0Var3 = h0VarA0;
                                f16 = f13;
                                lVar3 = lVar;
                            }
                            h0Var3.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-909632031, i17, -1, "androidx.compose.material3.ExpandedFullScreenSearchBar (SearchBar.kt:353)");
                            }
                            if (!W0(xvVar)) {
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                o7VarC0 = h0Var3.c0();
                                if (o7VarC0 != null) {
                                    final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29 = function23;
                                    function26 = new Function2() { // from class: androidx.compose.material3.av
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return nv.R(xvVar, function29, g0Var4, j5Var4, ttVar3, f17, f16, function28, lVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                    ((androidx.compose.runtime.m6) o7VarC0).a(function26);
                                    return;
                                }
                                return;
                            }
                            androidx.compose.ui.window.l lVar4 = lVar3;
                            Object objR0 = h0Var3.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var3);
                                h0Var3.h0(objR0);
                            }
                            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                            boolean zT0 = h0Var3.t0(r0Var) | ((i17 & 14) == 4 ? z10 : false);
                            Object objR02 = h0Var3.r0();
                            if (zT0 || objR02 == aVar.a()) {
                                objR02 = new Function0() { // from class: androidx.compose.material3.bv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return nv.S(r0Var, xvVar);
                                    }
                                };
                                h0Var3.h0(objR02);
                            }
                            androidx.compose.ui.g0 g0Var6 = g0Var4;
                            androidx.compose.ui.graphics.j5 j5Var5 = j5Var4;
                            tt ttVar4 = ttVar3;
                            float f18 = f17;
                            float f19 = f16;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function210 = function28;
                            androidx.compose.runtime.h0 h0Var4 = h0Var3;
                            androidx.compose.material3.internal.s0.e((Function0) objR02, null, lVar4, false, false, androidx.compose.runtime.internal.a0.e(625093617, z10, new k(xvVar, g0Var6, j5Var5, ttVar4, f18, f19, function210, function3, function2), h0Var3, 54), h0Var4, ((i17 >> 18) & 896) | n.c.f61245m, 26);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            lVar2 = lVar4;
                            h0Var2 = h0Var4;
                            ttVar2 = ttVar4;
                            f15 = f18;
                            f14 = f19;
                            j5Var3 = j5Var5;
                            function25 = function210;
                            g0Var3 = g0Var6;
                        } else {
                            h0VarA0.E();
                            f14 = f11;
                            lVar2 = lVar;
                            g0Var3 = g0Var2;
                            j5Var3 = j5Var2;
                            ttVar2 = ttVarH;
                            h0Var2 = h0VarA0;
                            f15 = f10;
                            function25 = function22;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            function26 = new Function2() { // from class: androidx.compose.material3.cv
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return nv.T(xvVar, function2, g0Var3, j5Var3, ttVar2, f15, f14, function25, lVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            };
                            ((androidx.compose.runtime.m6) o7VarC0).a(function26);
                            return;
                        }
                        return;
                    }
                    i12 |= 805306368;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                f13 = f11;
                if ((12582912 & i10) != 0) {
                }
                i15 = i11 & 256;
                if (i15 == 0) {
                }
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f12 = f10;
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            f13 = f11;
            if ((12582912 & i10) != 0) {
            }
            i15 = i11 & 256;
            if (i15 == 0) {
            }
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        f12 = f10;
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        f13 = f11;
        if ((12582912 & i10) != 0) {
        }
        i15 = i11 & 256;
        if (i15 == 0) {
        }
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static /* synthetic */ void Q0(xv xvVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function2 function22, androidx.compose.ui.window.l lVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        Q(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, function22, lVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float R0() {
        return f25296g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(kotlinx.coroutines.r0 r0Var, xv xvVar) {
        kotlinx.coroutines.k.f(r0Var, null, null, new j(xvVar, null), 3, null);
        return Unit.f107790a;
    }

    public static final float S0() {
        return f25294e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, Function2 function22, androidx.compose.ui.window.l lVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        Q(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, function22, lVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static /* synthetic */ void T0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0401  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void U(final xv xvVar, final androidx.compose.material3.internal.h3 h3Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.g0 g0Var, final androidx.compose.ui.graphics.j5 j5Var, final tt ttVar, final float f10, final float f11, final androidx.compose.foundation.layout.qa qaVar, final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.e5 e5Var;
        androidx.compose.ui.unit.e eVar;
        int i12;
        androidx.compose.runtime.e5 e5Var2;
        final androidx.compose.runtime.e5 e5Var3;
        int i13;
        Object objR0;
        final androidx.compose.material3.internal.b3 b3Var;
        int i14;
        Object objR02;
        androidx.compose.runtime.e5 e5Var4;
        boolean zM;
        Object objR03;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-740838201);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(xvVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(h3Var) : h0VarA0.t0(h3Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(ttVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.R(f11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= h0VarA0.M(qaVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-740838201, i11, -1, "androidx.compose.material3.FullScreenSearchBarLayout (SearchBar.kt:2398)");
            }
            Object objR04 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR04 == aVar.a()) {
                objR04 = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material3.qu
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return nv.x(h3Var);
                    }
                });
                h0VarA0.h0(objR04);
            }
            androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR04;
            Object objR05 = h0VarA0.r0();
            if (objR05 == aVar.a()) {
                objR05 = androidx.compose.runtime.y8.g(null, null, 2, null);
                h0VarA0.h0(objR05);
            }
            androidx.compose.runtime.e5 e5Var5 = (androidx.compose.runtime.e5) objR05;
            androidx.compose.material3.internal.g0 g0Var2 = (androidx.compose.material3.internal.g0) d9Var.getValue();
            if (g0Var2 instanceof g0.b) {
                if (e5Var5.getValue() == null) {
                    e5Var5.setValue(g0Var2);
                }
            } else if (Intrinsics.g(g0Var2, g0.c.f23255a)) {
                e5Var5.setValue(null);
            } else if (!Intrinsics.g(g0Var2, g0.a.f23248a)) {
                throw new NoWhenBranchMatchedException();
            }
            Object objR06 = h0VarA0.r0();
            if (objR06 == aVar.a()) {
                e5Var = e5Var5;
                objR06 = androidx.compose.runtime.y8.g(null, null, 2, null);
                h0VarA0.h0(objR06);
            } else {
                e5Var = e5Var5;
            }
            androidx.compose.runtime.e5 e5Var6 = (androidx.compose.runtime.e5) objR06;
            androidx.compose.material3.internal.g0 g0Var3 = (androidx.compose.material3.internal.g0) d9Var.getValue();
            if (g0Var3 instanceof g0.b) {
                e5Var6.setValue(g0Var3);
            } else if (Intrinsics.g(g0Var3, g0.c.f23255a)) {
                e5Var6.setValue(null);
            } else if (!Intrinsics.g(g0Var3, g0.a.f23248a)) {
                throw new NoWhenBranchMatchedException();
            }
            androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            final androidx.compose.ui.graphics.j5 j5VarP = ju.f23917a.P(h0VarA0, 6);
            boolean zM2 = h0VarA0.M(eVar2) | h0VarA0.M(j5VarP);
            Object objR07 = h0VarA0.r0();
            if (zM2) {
                eVar = eVar2;
            } else {
                eVar = eVar2;
                if (objR07 != aVar.a()) {
                    i12 = i11;
                    e5Var3 = e5Var6;
                    e5Var2 = e5Var;
                    i13 = 1;
                }
                androidx.compose.foundation.shape.k kVar = (androidx.compose.foundation.shape.k) objR07;
                objR0 = h0VarA0.r0();
                if (objR0 == aVar.a()) {
                    objR0 = new androidx.compose.material3.internal.b3(null, i13, null);
                    h0VarA0.h0(objR0);
                }
                b3Var = (androidx.compose.material3.internal.b3) objR0;
                androidx.compose.foundation.layout.qa qaVarE = b3Var.e();
                androidx.compose.foundation.layout.cc.f9823b.getClass();
                androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarE, androidx.compose.foundation.layout.cc.g() | androidx.compose.foundation.layout.cc.e());
                i14 = (i12 & 234881024) != 67108864 ? i13 : 0;
                objR02 = h0VarA0.r0();
                if (i14 == 0 || objR02 == aVar.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.su
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return nv.Y(b3Var, qaVar, (androidx.compose.foundation.layout.qa) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.nb.b(androidx.compose.foundation.layout.nb.c(g0Var, (Function1) objR02), qaVar);
                e5Var4 = e5Var2;
                zM = h0VarA0.M(e5Var3) | ((i12 & 14) != 4) | h0VarA0.M(e5Var4);
                objR03 = h0VarA0.r0();
                if (!zM || objR03 == aVar.a()) {
                    objR03 = new l(e5Var3, xvVar, b3Var, e5Var4);
                    h0VarA0.h0(objR03);
                }
                androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0VarA0.b0() != null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                g0.a aVar3 = androidx.compose.ui.g0.O;
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.layout.n0.b(aVar3, "InputField"), androidx.compose.foundation.layout.ya.h(androidx.compose.foundation.layout.ya.k(qaVarK, androidx.compose.foundation.layout.cc.g()), h0VarA0, 0));
                e.a aVar4 = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar4.C(), true);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
                int i15 = i12 >> 6;
                function2.invoke(h0VarA0, Integer.valueOf(i15 & 14));
                h0VarA0.y();
                t10.c(androidx.compose.ui.layout.n0.b(aVar3, "Surface"), kVar, ttVar.a(), r6.g(ttVar.a(), h0VarA0, 0), f10, f11, null, y6.f29114a.a(), h0VarA0, (57344 & i15) | 12582918 | (i15 & org.objectweb.asm.w.f117652d), 64);
                h0Var2 = h0VarA0;
                androidx.compose.ui.g0 g0VarQ2 = androidx.compose.foundation.layout.d8.q(androidx.compose.ui.layout.n0.b(aVar3, "Content"), androidx.compose.foundation.layout.ya.h(qaVarK, h0Var2, 0));
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), aVar4.u(), h0Var2, 0);
                int iJ3 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var2, g0VarQ2);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B3);
                } else {
                    h0Var2.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0Var2, f1VarB, h0Var2, z0VarU3);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0Var2, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN3, aVar2.g());
                androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
                od.h(null, 0.0f, ttVar.b(), h0Var2, 0, 3);
                function3.r(u0Var, h0Var2, Integer.valueOf(6 | ((i12 >> 24) & org.objectweb.asm.w.Y1)));
                h0Var2.y();
                h0Var2.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            i12 = i11;
            e5Var2 = e5Var;
            final androidx.compose.ui.unit.e eVar3 = eVar;
            e5Var3 = e5Var6;
            i13 = 1;
            objR07 = new androidx.compose.foundation.shape.k(new Function3() { // from class: androidx.compose.material3.ru
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return nv.X(j5Var, j5VarP, eVar3, xvVar, e5Var3, (androidx.compose.ui.graphics.d4) obj, (o0.n) obj2, (androidx.compose.ui.unit.x) obj3);
                }
            });
            h0VarA0.h0(objR07);
            androidx.compose.foundation.shape.k kVar2 = (androidx.compose.foundation.shape.k) objR07;
            objR0 = h0VarA0.r0();
            if (objR0 == aVar.a()) {
            }
            b3Var = (androidx.compose.material3.internal.b3) objR0;
            androidx.compose.foundation.layout.qa qaVarE2 = b3Var.e();
            androidx.compose.foundation.layout.cc.f9823b.getClass();
            androidx.compose.foundation.layout.qa qaVarK2 = androidx.compose.foundation.layout.ya.k(qaVarE2, androidx.compose.foundation.layout.cc.g() | androidx.compose.foundation.layout.cc.e());
            if ((i12 & 234881024) != 67108864) {
            }
            objR02 = h0VarA0.r0();
            if (i14 == 0) {
                objR02 = new Function1() { // from class: androidx.compose.material3.su
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return nv.Y(b3Var, qaVar, (androidx.compose.foundation.layout.qa) obj);
                    }
                };
                h0VarA0.h0(objR02);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.foundation.layout.nb.b(androidx.compose.foundation.layout.nb.c(g0Var, (Function1) objR02), qaVar);
                e5Var4 = e5Var2;
                zM = h0VarA0.M(e5Var3) | ((i12 & 14) != 4) | h0VarA0.M(e5Var4);
                objR03 = h0VarA0.r0();
                if (!zM) {
                    objR03 = new l(e5Var3, xvVar, b3Var, e5Var4);
                    h0VarA0.h0(objR03);
                    androidx.compose.ui.layout.f1 f1Var2 = (androidx.compose.ui.layout.f1) objR03;
                    int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
                    g.a aVar22 = androidx.compose.ui.node.g.S;
                    Function0<androidx.compose.ui.node.g> function0B4 = aVar22.b();
                    if (h0VarA0.b0() != null) {
                    }
                }
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.tu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nv.Z(xvVar, h3Var, function2, g0Var, j5Var, ttVar, f10, f11, qaVar, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float U0() {
        return f25298i;
    }

    private static final androidx.compose.material3.internal.g0 V(androidx.compose.material3.internal.h3 h3Var) {
        return h3Var.getValue();
    }

    public static final float V0() {
        return f25300k;
    }

    private static final androidx.compose.material3.internal.g0 W(androidx.compose.runtime.d9<? extends androidx.compose.material3.internal.g0> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W0(xv xvVar) {
        return xvVar.f() == yv.Expanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j5 j5Var2, androidx.compose.ui.unit.e eVar, xv xvVar, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.graphics.d4 d4Var, o0.n nVar, androidx.compose.ui.unit.x xVar) {
        if (j5Var == androidx.compose.foundation.shape.o.k() && j5Var2 == androidx.compose.ui.graphics.w4.a()) {
            float fVa = eVar.va(f25295f * Math.max(1 - xvVar.g(), a1((g0.b) e5Var.getValue())));
            if (fVa < 0.001d) {
                androidx.compose.ui.graphics.d4.s(d4Var, o0.o.m(nVar.y()), null, 2, null);
            } else {
                androidx.compose.ui.graphics.d4.A(d4Var, o0.m.f(o0.o.m(nVar.y()), (((long) Float.floatToRawIntBits(fVa)) << 32) | (((long) Float.floatToRawIntBits(fVa)) & 4294967295L)), null, 2, null);
            }
        } else {
            if (xvVar.g() >= 0.5f) {
                j5Var = j5Var2;
            }
            androidx.compose.ui.graphics.z3.a(d4Var, j5Var.a(nVar.y(), xVar, eVar));
        }
        return Unit.f107790a;
    }

    private static /* synthetic */ void X0(xv xvVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(androidx.compose.material3.internal.b3 b3Var, androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.layout.qa qaVar2) {
        b3Var.f(androidx.compose.foundation.layout.ya.j(qaVar, qaVar2));
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final xv Y0(@qd.m final yv yvVar, @qd.m final androidx.compose.animation.core.n<Float> nVar, @qd.m final androidx.compose.animation.core.n<Float> nVar2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            yvVar = yv.Collapsed;
        }
        if ((i11 & 2) != 0) {
            nVar = jm.b(c0.h1.SlowSpatial, h0Var, 6);
        }
        if ((i11 & 4) != 0) {
            nVar2 = jm.b(c0.h1.DefaultSpatial, h0Var, 6);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-546016819, i10, -1, "androidx.compose.material3.rememberSearchBarState (SearchBar.kt:819)");
        }
        Object[] objArr = {yvVar, nVar, nVar2};
        androidx.compose.runtime.saveable.d0<xv, ?> d0VarC = xv.f28979f.c(nVar, nVar2);
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.T(yvVar.ordinal())) || (i10 & 6) == 4) | h0Var.t0(nVar) | h0Var.t0(nVar2);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.hv
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return nv.v(yvVar, nVar, nVar2);
                }
            };
            h0Var.h0(objR0);
        }
        xv xvVar = (xv) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return xvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(xv xvVar, androidx.compose.material3.internal.h3 h3Var, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        U(xvVar, h3Var, function2, g0Var, j5Var, ttVar, f10, f11, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final xv Z0(yv yvVar, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2) {
        return new xv(yvVar, (androidx.compose.animation.core.n<Float>) nVar, (androidx.compose.animation.core.n<Float>) nVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(message = "Use overload which takes inputField as a parameter", replaceWith = @ReplaceWith(expression = "SearchBar(\n    inputField = {\n        SearchBarDefaults.InputField(\n            query = query,\n            onQueryChange = onQueryChange,\n            onSearch = onSearch,\n            expanded = active,\n            onExpandedChange = onActiveChange,\n            enabled = enabled,\n            placeholder = placeholder,\n            leadingIcon = leadingIcon,\n            trailingIcon = trailingIcon,\n            colors = colors.inputFieldColors,\n            interactionSource = interactionSource,\n        )\n    },\n    expanded = active,\n    onExpandedChange = onActiveChange,\n    modifier = modifier,\n    shape = shape,\n    colors = colors,\n    tonalElevation = tonalElevation,\n    shadowElevation = shadowElevation,\n    windowInsets = windowInsets,\n    content = content,\n)", imports = {}))
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a0(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.l final Function1<? super String, Unit> function12, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function13, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        String str2;
        int i13;
        int i14;
        final androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z12;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final tt ttVar2;
        final float f12;
        final androidx.compose.foundation.layout.qa qaVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final boolean z13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarS;
        androidx.compose.runtime.h0 h0Var3;
        int i27;
        tt ttVarH;
        float fU;
        androidx.compose.foundation.layout.qa qaVarV;
        androidx.compose.foundation.interaction.j jVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        tt ttVar3;
        float f14;
        androidx.compose.foundation.layout.qa qaVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.ui.g0 g0Var3;
        boolean z14;
        int i28;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1506988286);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i10 & 6) == 0) {
                i13 = (h0VarA0.M(str2) ? 4 : 2) | i10;
            } else {
                i13 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function12) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                int i29 = 8192;
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.t0(function13) ? 16384 : 8192;
                    }
                    i14 = i12 & 32;
                    if (i14 == 0) {
                        i13 |= n.c.f61245m;
                        g0Var2 = g0Var;
                    } else {
                        g0Var2 = g0Var;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
                        }
                    }
                    i15 = i12 & 64;
                    if (i15 == 0) {
                        i13 |= 1572864;
                        z12 = z11;
                    } else {
                        z12 = z11;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.P(z12) ? 1048576 : 524288;
                        }
                    }
                    i16 = i12 & 128;
                    if (i16 == 0) {
                        i13 |= 12582912;
                        function24 = function2;
                    } else {
                        function24 = function2;
                        if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                        }
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                        i13 |= 100663296;
                        function25 = function22;
                    } else {
                        function25 = function22;
                        if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function25) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                    }
                    i18 = i12 & 512;
                    if (i18 == 0) {
                        i13 |= 805306368;
                    } else {
                        if ((i10 & 805306368) == 0) {
                            i19 = i18;
                            i13 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i20 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(j5Var)) ? 4 : 2);
                        } else {
                            i20 = i11;
                        }
                        if ((i11 & 48) == 0) {
                            i20 |= ((i12 & 2048) == 0 && h0VarA0.M(ttVar)) ? 32 : 16;
                        }
                        int i30 = i20;
                        i21 = i12 & 4096;
                        if (i21 != 0) {
                            i22 = i30 | androidx.media3.exoplayer.i5.R0;
                        } else {
                            int i31 = i30;
                            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i31 |= h0VarA0.R(f10) ? 256 : 128;
                            }
                            i22 = i31;
                        }
                        i23 = i12 & 8192;
                        if (i23 != 0) {
                            i24 = i22 | 3072;
                        } else {
                            i24 = i22;
                            if ((i11 & 3072) == 0) {
                                i24 |= h0VarA0.R(f11) ? 2048 : 1024;
                            }
                            if ((i11 & 24576) == 0) {
                                if ((i12 & 16384) == 0 && h0VarA0.M(qaVar)) {
                                    i29 = 16384;
                                }
                                i24 |= i29;
                            }
                            i25 = i12 & 32768;
                            if (i25 != 0) {
                                if ((i11 & n.c.f61245m) == 0) {
                                    i26 = i23;
                                    i24 |= h0VarA0.M(jVar) ? 131072 : 65536;
                                }
                                if ((i12 & 65536) != 0) {
                                    i24 |= 1572864;
                                } else if ((i11 & 1572864) == 0) {
                                    i24 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        boolean z15 = i15 != 0 ? true : z12;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = i16 != 0 ? null : function24;
                                        if (i17 != 0) {
                                            function25 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = i19 != 0 ? null : function23;
                                        if ((i12 & 1024) != 0) {
                                            i24 &= -15;
                                            j5VarS = ju.f23917a.S(h0VarA0, 6);
                                        } else {
                                            j5VarS = j5Var;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i27 = i13;
                                            h0Var3 = h0VarA0;
                                            ttVarH = ju.f23917a.H(0L, 0L, null, h0Var3, 3072, 7);
                                            i24 &= -113;
                                        } else {
                                            h0Var3 = h0VarA0;
                                            i27 = i13;
                                            ttVarH = ttVar;
                                        }
                                        fU = i21 != 0 ? ju.f23917a.U() : f10;
                                        float fT = i26 != 0 ? ju.f23917a.T() : f11;
                                        if ((i12 & 16384) != 0) {
                                            qaVarV = ju.f23917a.V(h0Var3, 6);
                                            i24 &= -57345;
                                        } else {
                                            qaVarV = qaVar;
                                        }
                                        if (i25 != 0) {
                                            function29 = function25;
                                            ttVar3 = ttVarH;
                                            f14 = fT;
                                            qaVar3 = qaVarV;
                                            jVar3 = null;
                                        } else {
                                            jVar3 = jVar;
                                            function29 = function25;
                                            ttVar3 = ttVarH;
                                            f14 = fT;
                                            qaVar3 = qaVarV;
                                        }
                                        function210 = function212;
                                        function211 = function213;
                                        j5Var3 = j5VarS;
                                        g0Var3 = g0Var4;
                                        z14 = z15;
                                        i28 = i24;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 1024) != 0) {
                                            i24 &= -15;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i24 &= -113;
                                        }
                                        if ((i12 & 16384) != 0) {
                                            i24 &= -57345;
                                        }
                                        function211 = function23;
                                        ttVar3 = ttVar;
                                        fU = f10;
                                        f14 = f11;
                                        qaVar3 = qaVar;
                                        jVar3 = jVar;
                                        function29 = function25;
                                        g0Var3 = g0Var2;
                                        z14 = z12;
                                        function210 = function24;
                                        h0Var3 = h0VarA0;
                                        i28 = i24;
                                        j5Var3 = j5Var;
                                        i27 = i13;
                                    }
                                    h0Var3.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1506988286, i27, i28, "androidx.compose.material3.SearchBar (SearchBar.kt:1967)");
                                    }
                                    androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1597173218, true, new o(ttVar3, str2, function1, function12, z10, function13, z14, function210, function29, function211, jVar3), h0Var3, 54);
                                    int i32 = i27 >> 6;
                                    int i33 = 6 | (i32 & org.objectweb.asm.w.Y1) | (i32 & 896) | (i32 & 7168);
                                    int i34 = i28 << 12;
                                    tt ttVar4 = ttVar3;
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    float f15 = fU;
                                    b0(gVarE, z10, function13, g0Var3, j5Var3, ttVar4, f15, f14, qaVar3, function3, h0Var4, i33 | (57344 & i34) | (458752 & i34) | (3670016 & i34) | (29360128 & i34) | (i34 & 234881024) | ((i28 << 9) & androidx.media3.common.z.J), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    f12 = f15;
                                    qaVar2 = qaVar3;
                                    h0Var2 = h0Var4;
                                    ttVar2 = ttVar4;
                                    z13 = z14;
                                    function26 = function29;
                                    function28 = function211;
                                    jVar2 = jVar3;
                                    f13 = f14;
                                    j5Var2 = j5Var3;
                                    function27 = function210;
                                } else {
                                    h0VarA0.E();
                                    j5Var2 = j5Var;
                                    ttVar2 = ttVar;
                                    f12 = f10;
                                    qaVar2 = qaVar;
                                    jVar2 = jVar;
                                    function26 = function25;
                                    z13 = z12;
                                    function27 = function24;
                                    h0Var2 = h0VarA0;
                                    function28 = function23;
                                    f13 = f11;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ou
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return nv.n0(str, function1, function12, z10, function13, g0Var2, z13, function27, function26, function28, j5Var2, ttVar2, f12, f13, qaVar2, jVar2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i24 |= n.c.f61245m;
                            i26 = i23;
                            if ((i12 & 65536) != 0) {
                            }
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        if ((i11 & 24576) == 0) {
                        }
                        i25 = i12 & 32768;
                        if (i25 != 0) {
                        }
                        i26 = i23;
                        if ((i12 & 65536) != 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i19 = i18;
                    if ((i11 & 6) == 0) {
                    }
                    if ((i11 & 48) == 0) {
                    }
                    int i302 = i20;
                    i21 = i12 & 4096;
                    if (i21 != 0) {
                    }
                    i23 = i12 & 8192;
                    if (i23 != 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    i25 = i12 & 32768;
                    if (i25 != 0) {
                    }
                    i26 = i23;
                    if ((i12 & 65536) != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i14 = i12 & 32;
                if (i14 == 0) {
                }
                i15 = i12 & 64;
                if (i15 == 0) {
                }
                i16 = i12 & 128;
                if (i16 == 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i12 & 512;
                if (i18 == 0) {
                }
                i19 = i18;
                if ((i11 & 6) == 0) {
                }
                if ((i11 & 48) == 0) {
                }
                int i3022 = i20;
                i21 = i12 & 4096;
                if (i21 != 0) {
                }
                i23 = i12 & 8192;
                if (i23 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                i25 = i12 & 32768;
                if (i25 != 0) {
                }
                i26 = i23;
                if ((i12 & 65536) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            int i292 = 8192;
            if ((i12 & 16) != 0) {
            }
            i14 = i12 & 32;
            if (i14 == 0) {
            }
            i15 = i12 & 64;
            if (i15 == 0) {
            }
            i16 = i12 & 128;
            if (i16 == 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i12 & 512;
            if (i18 == 0) {
            }
            i19 = i18;
            if ((i11 & 6) == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            int i30222 = i20;
            i21 = i12 & 4096;
            if (i21 != 0) {
            }
            i23 = i12 & 8192;
            if (i23 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            i25 = i12 & 32768;
            if (i25 != 0) {
            }
            i26 = i23;
            if ((i12 & 65536) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 8) == 0) {
        }
        int i2922 = 8192;
        if ((i12 & 16) != 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i12 & 512;
        if (i18 == 0) {
        }
        i19 = i18;
        if ((i11 & 6) == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        int i302222 = i20;
        i21 = i12 & 4096;
        if (i21 != 0) {
        }
        i23 = i12 & 8192;
        if (i23 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        i25 = i12 & 32768;
        if (i25 != 0) {
        }
        i26 = i23;
        if ((i12 & 65536) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & 599187) == 599186) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float a1(g0.b bVar) {
        if (bVar == null) {
            return 0.0f;
        }
        return androidx.compose.material3.internal.g3.f23266a.a(bVar.g());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0104  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function1<? super Boolean, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        tt ttVarH;
        int i13;
        float f12;
        int i14;
        androidx.compose.foundation.layout.qa qaVarV;
        final boolean z11;
        androidx.compose.runtime.h0 h0Var2;
        final float f13;
        final float f14;
        final androidx.compose.foundation.layout.qa qaVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final tt ttVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarS;
        androidx.compose.runtime.h0 h0Var3;
        float f15;
        androidx.compose.foundation.layout.qa qaVar3;
        float f16;
        tt ttVar3;
        androidx.compose.ui.graphics.j5 j5Var4;
        int i15;
        int i16;
        androidx.compose.ui.graphics.j5 j5Var5;
        kotlinx.coroutines.r0 r0Var;
        Boolean bool;
        androidx.compose.runtime.b5 b5Var;
        androidx.compose.animation.core.c cVar;
        int i17;
        androidx.compose.runtime.h0 h0Var4;
        androidx.compose.runtime.b5 b5Var2;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1451547856);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function12) ? 256 : 128;
            }
        }
        int i19 = i11 & 8;
        if (i19 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    j5Var2 = j5Var;
                    int i20 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                    i12 |= i20;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i20;
            } else {
                j5Var2 = j5Var;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    ttVarH = ttVar;
                    int i21 = h0VarA0.M(ttVarH) ? 131072 : 65536;
                    i12 |= i21;
                } else {
                    ttVarH = ttVar;
                }
                i12 |= i21;
            } else {
                ttVarH = ttVar;
            }
            i13 = i11 & 64;
            if (i13 == 0) {
                i12 |= 1572864;
            } else {
                if ((1572864 & i10) == 0) {
                    f12 = f10;
                    i12 |= h0VarA0.R(f12) ? 1048576 : 524288;
                }
                i14 = i11 & 128;
                if (i14 != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                if ((i10 & 100663296) == 0) {
                    if ((i11 & 256) == 0) {
                        qaVarV = qaVar;
                        if (h0VarA0.M(qaVarV)) {
                            i18 = 67108864;
                        }
                        i12 |= i18;
                    } else {
                        qaVarV = qaVar;
                    }
                    i18 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    i12 |= i18;
                } else {
                    qaVarV = qaVar;
                }
                if ((i11 & 512) == 0) {
                    if ((i10 & 805306368) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        z11 = z10;
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        f13 = f10;
                        f14 = f11;
                        qaVar2 = qaVarV;
                        g0Var3 = g0Var2;
                        j5Var3 = j5Var2;
                        ttVar2 = ttVarH;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i19 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i11 & 16) != 0) {
                                j5VarS = ju.f23917a.S(h0VarA0, 6);
                                i12 &= -57345;
                            } else {
                                j5VarS = j5Var2;
                            }
                            if ((i11 & 32) != 0) {
                                h0Var3 = h0VarA0;
                                i12 &= -458753;
                                ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                            } else {
                                h0Var3 = h0VarA0;
                            }
                            float fU = i13 != 0 ? ju.f23917a.U() : f10;
                            float fT = i14 != 0 ? ju.f23917a.T() : f11;
                            if ((i11 & 256) != 0) {
                                qaVarV = ju.f23917a.V(h0Var3, 6);
                                i12 &= -234881025;
                            }
                            f15 = fU;
                            qaVar3 = qaVarV;
                            f16 = fT;
                            ttVar3 = ttVarH;
                            j5Var4 = j5VarS;
                            i15 = i12;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            if ((i11 & 256) != 0) {
                                i12 &= -234881025;
                            }
                            f16 = f11;
                            qaVar3 = qaVarV;
                            j5Var4 = j5Var2;
                            ttVar3 = ttVarH;
                            f15 = f12;
                            h0Var3 = h0VarA0;
                            i15 = i12;
                        }
                        h0Var3.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1451547856, i15, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                        }
                        Object objR0 = h0Var3.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var3);
                            h0Var3.h0(objR0);
                        }
                        kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR0;
                        Object objR02 = h0Var3.r0();
                        if (objR02 == aVar.a()) {
                            objR02 = androidx.compose.animation.core.d.b(z10 ? 1.0f : 0.0f, 0.0f, 2, null);
                            h0Var3.h0(objR02);
                        }
                        androidx.compose.animation.core.c cVar2 = (androidx.compose.animation.core.c) objR02;
                        Object objR03 = h0Var3.r0();
                        if (objR03 == aVar.a()) {
                            objR03 = androidx.compose.runtime.a6.b(Float.NaN);
                            h0Var3.h0(objR03);
                        }
                        androidx.compose.runtime.b5 b5Var3 = (androidx.compose.runtime.b5) objR03;
                        Object objR04 = h0Var3.r0();
                        if (objR04 == aVar.a()) {
                            i16 = 2;
                            objR04 = androidx.compose.runtime.y8.g(null, null, 2, null);
                            h0Var3.h0(objR04);
                        } else {
                            i16 = 2;
                        }
                        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR04;
                        Object objR05 = h0Var3.r0();
                        if (objR05 == aVar.a()) {
                            objR05 = androidx.compose.runtime.y8.g(null, null, i16, null);
                            h0Var3.h0(objR05);
                        }
                        androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR05;
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        boolean zT0 = h0Var3.t0(cVar2) | ((i15 & org.objectweb.asm.w.Y1) == 32);
                        Object objR06 = h0Var3.r0();
                        if (zT0 || objR06 == aVar.a()) {
                            j5Var5 = j5Var4;
                            r0Var = r0Var2;
                            bool = boolValueOf;
                            b5Var = b5Var3;
                            z11 = z10;
                            m mVar = new m(cVar2, z11, b5Var, e5Var, e5Var2, null);
                            h0Var3.h0(mVar);
                            objR06 = mVar;
                        } else {
                            b5Var = b5Var3;
                            j5Var5 = j5Var4;
                            r0Var = r0Var2;
                            z11 = z10;
                            bool = boolValueOf;
                        }
                        int i22 = (i15 >> 3) & 14;
                        androidx.compose.runtime.y1.i(bool, (Function2) objR06, h0Var3, i22);
                        Object objR07 = h0Var3.r0();
                        if (objR07 == aVar.a()) {
                            objR07 = new androidx.compose.foundation.a5();
                            h0Var3.h0(objR07);
                        }
                        androidx.compose.foundation.a5 a5Var = (androidx.compose.foundation.a5) objR07;
                        boolean zT02 = h0Var3.t0(cVar2) | ((i15 & 896) == 256) | h0Var3.t0(r0Var);
                        Object objR08 = h0Var3.r0();
                        if (zT02 || objR08 == aVar.a()) {
                            cVar = cVar2;
                            androidx.compose.runtime.b5 b5Var4 = b5Var;
                            i17 = i15;
                            h0Var4 = h0Var3;
                            n nVar = new n(a5Var, b5Var4, cVar, function12, r0Var, e5Var, e5Var2, null);
                            b5Var2 = b5Var4;
                            h0Var4.h0(nVar);
                            objR08 = nVar;
                        } else {
                            int i23 = i15;
                            b5Var2 = b5Var;
                            i17 = i23;
                            cVar = cVar2;
                            h0Var4 = h0Var3;
                        }
                        androidx.compose.material3.internal.k0.e(z11, (Function2) objR08, h0Var4, i22, 0);
                        int i24 = i17 << 6;
                        tt ttVar4 = ttVar3;
                        float f17 = f16;
                        h0Var2 = h0Var4;
                        androidx.compose.ui.g0 g0Var4 = g0Var2;
                        float f18 = f15;
                        androidx.compose.ui.graphics.j5 j5Var6 = j5Var5;
                        d0(cVar, b5Var2, e5Var, e5Var2, g0Var4, function2, j5Var6, ttVar4, f18, f17, qaVar3, function3, h0Var2, androidx.compose.animation.core.c.f6461o | 3504 | (57344 & (i17 << 3)) | ((i17 << 15) & org.objectweb.asm.w.f117652d) | (3670016 & i24) | (29360128 & i24) | (234881024 & i24) | (i24 & androidx.media3.common.z.J), (i17 >> 24) & 126, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j5Var3 = j5Var6;
                        ttVar2 = ttVar4;
                        f13 = f18;
                        f14 = f17;
                        qaVar2 = qaVar3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lv
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return nv.o0(function2, z11, function1, g0Var3, j5Var3, ttVar2, f13, f14, qaVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 805306368;
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f12 = f10;
            i14 = i11 & 128;
            if (i14 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i13 = i11 & 64;
        if (i13 == 0) {
        }
        f12 = f10;
        i14 = i11 & 128;
        if (i14 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c0(@qd.l final xv xvVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5VarS;
        tt ttVarH;
        int i14;
        float f12;
        int i15;
        float f13;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final tt ttVar2;
        final float f14;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        int i17;
        tt ttVar3;
        androidx.compose.ui.graphics.j5 j5Var3;
        float f16;
        float fT;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1234122643);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(xvVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function22 = function2;
                i12 |= h0VarA0.t0(function22) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarS = j5Var;
                        int i18 = h0VarA0.M(j5VarS) ? 2048 : 1024;
                        i12 |= i18;
                    } else {
                        j5VarS = j5Var;
                    }
                    i12 |= i18;
                } else {
                    j5VarS = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        ttVarH = ttVar;
                        int i19 = h0VarA0.M(ttVarH) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        ttVarH = ttVar;
                    }
                    i12 |= i19;
                } else {
                    ttVarH = ttVar;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        f12 = f10;
                        i12 |= h0VarA0.R(f12) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            f13 = f11;
                            i12 |= h0VarA0.R(f13) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                    j5VarS = ju.f23917a.S(h0VarA0, 6);
                                }
                                if ((i11 & 16) != 0) {
                                    i16 = 0;
                                    ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                                    i12 &= -57345;
                                } else {
                                    i16 = 0;
                                }
                                float fU = i14 != 0 ? ju.f23917a.U() : f10;
                                if (i15 != 0) {
                                    tt ttVar4 = ttVarH;
                                    i17 = i12;
                                    ttVar3 = ttVar4;
                                    float f17 = fU;
                                    j5Var3 = j5VarS;
                                    f16 = f17;
                                    fT = ju.f23917a.T();
                                } else {
                                    tt ttVar5 = ttVarH;
                                    i17 = i12;
                                    ttVar3 = ttVar5;
                                    float f18 = fU;
                                    j5Var3 = j5VarS;
                                    f16 = f18;
                                    fT = f11;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                tt ttVar6 = ttVarH;
                                i17 = i12;
                                ttVar3 = ttVar6;
                                float f19 = f12;
                                j5Var3 = j5VarS;
                                f16 = f19;
                                fT = f13;
                                i16 = 0;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1234122643, i17, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:232)");
                            }
                            int i20 = (i17 & 14) != 4 ? i16 : 1;
                            Object objR0 = h0VarA0.r0();
                            if (i20 != 0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function1() { // from class: androidx.compose.material3.uu
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return nv.B(xvVar, (androidx.compose.ui.layout.j0) obj);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.x1.a(g0Var2, (Function1) objR0);
                            long jA = ttVar3.a();
                            long jG = r6.g(ttVar3.a(), h0VarA0, i16);
                            int i21 = i17 >> 3;
                            float f20 = f16;
                            t10.c(g0VarA, j5Var3, jA, jG, f20, fT, null, function22, h0VarA0, ((i17 >> 6) & org.objectweb.asm.w.Y1) | (i21 & 57344) | (i21 & org.objectweb.asm.w.f117652d) | ((i17 << 18) & 29360128), 64);
                            h0VarA0 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            ttVar2 = ttVar3;
                            g0Var3 = g0Var2;
                            j5Var2 = j5Var3;
                            f15 = fT;
                            f14 = f20;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            j5Var2 = j5VarS;
                            ttVar2 = ttVarH;
                            f14 = f10;
                            f15 = f11;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vu
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return nv.q0(xvVar, function2, g0Var3, j5Var2, ttVar2, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    f13 = f11;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                f12 = f10;
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                f13 = f11;
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            f12 = f10;
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            f13 = f11;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function22 = function2;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        f12 = f10;
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        f13 = f11;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d0(@qd.l final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, @qd.l final androidx.compose.runtime.b5 b5Var, @qd.l final androidx.compose.runtime.e5<androidx.activity.m> e5Var, @qd.l final androidx.compose.runtime.e5<androidx.activity.m> e5Var2, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.runtime.b5 b5Var2;
        androidx.compose.runtime.e5<androidx.activity.m> e5Var3;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        tt ttVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        androidx.compose.foundation.layout.qa qaVar2;
        int i19;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f12;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final float f13;
        final tt ttVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarS;
        androidx.compose.ui.g0 g0Var4;
        int i20;
        tt ttVarH;
        int i21;
        androidx.compose.foundation.layout.qa qaVarV;
        int i22;
        float f14;
        int i23;
        tt ttVar4;
        float f15;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.ui.g0 g0Var6;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(501752896);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = ((i10 & 8) == 0 ? h0VarA0.M(cVar) : h0VarA0.t0(cVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            b5Var2 = b5Var;
        } else {
            b5Var2 = b5Var;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.M(b5Var2) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
            e5Var3 = e5Var;
        } else {
            e5Var3 = e5Var;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.M(e5Var3) ? 256 : 128;
            }
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                i13 |= h0VarA0.M(e5Var2) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
                }
                if ((i12 & 32) != 0) {
                    i13 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.t0(function2) ? 131072 : 65536;
                }
                if ((i10 & 1572864) == 0) {
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                }
                if ((i10 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        ttVar2 = ttVar;
                        int i24 = h0VarA0.M(ttVar2) ? 8388608 : 4194304;
                        i13 |= i24;
                    } else {
                        ttVar2 = ttVar;
                    }
                    i13 |= i24;
                } else {
                    ttVar2 = ttVar;
                }
                i15 = i12 & 256;
                if (i15 != 0) {
                    i13 |= 100663296;
                } else {
                    if ((i10 & 100663296) == 0) {
                        i16 = i15;
                        i13 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i17 = i12 & 512;
                    if (i17 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.R(f11) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            if ((i12 & 1024) == 0) {
                                qaVar2 = qaVar;
                                int i25 = h0VarA0.M(qaVar2) ? 4 : 2;
                                i19 = i11 | i25;
                            } else {
                                qaVar2 = qaVar;
                            }
                            i19 = i11 | i25;
                        } else {
                            qaVar2 = qaVar;
                            i19 = i11;
                        }
                        if ((i12 & 2048) != 0) {
                            i19 |= 48;
                        } else if ((i11 & 48) == 0) {
                            i19 |= h0VarA0.t0(function3) ? 32 : 16;
                        }
                        if (h0VarA0.r(((306783379 & i13) == 306783378 && (i19 & 19) == 18) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var7 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                    j5VarS = ju.f23917a.S(h0VarA0, 6);
                                } else {
                                    j5VarS = j5Var;
                                }
                                int i26 = i13;
                                if ((i12 & 128) != 0) {
                                    g0Var4 = g0Var7;
                                    i20 = 6;
                                    ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                                    i21 = i26 & (-29360129);
                                } else {
                                    g0Var4 = g0Var7;
                                    i20 = 6;
                                    ttVarH = ttVar2;
                                    i21 = i26;
                                }
                                float fU = i16 != 0 ? ju.f23917a.U() : f10;
                                float fT = i18 != 0 ? ju.f23917a.T() : f11;
                                if ((i12 & 1024) != 0) {
                                    i22 = i21;
                                    qaVarV = ju.f23917a.V(h0VarA0, i20);
                                    i23 = i19 & (-15);
                                    ttVar4 = ttVarH;
                                    f14 = fT;
                                    j5Var3 = j5VarS;
                                    f15 = fU;
                                } else {
                                    qaVarV = qaVar;
                                    i22 = i21;
                                    f14 = fT;
                                    i23 = i19;
                                    ttVar4 = ttVarH;
                                    f15 = fU;
                                    j5Var3 = j5VarS;
                                }
                                g0Var5 = g0Var4;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 1024) != 0) {
                                    i19 &= -15;
                                }
                                f15 = f10;
                                i22 = i13;
                                ttVar4 = ttVar2;
                                qaVarV = qaVar2;
                                g0Var5 = g0Var2;
                                i23 = i19;
                                j5Var3 = j5Var;
                                f14 = f11;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                g0Var6 = g0Var5;
                                androidx.compose.runtime.j0.Q(501752896, i22, i23, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                            } else {
                                g0Var6 = g0Var5;
                            }
                            final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                            ju juVar = ju.f23917a;
                            androidx.compose.foundation.layout.qa qaVar4 = qaVarV;
                            int i27 = i23;
                            androidx.compose.ui.graphics.j5 j5VarS2 = juVar.S(h0VarA0, 6);
                            androidx.compose.ui.graphics.j5 j5VarP = juVar.P(h0VarA0, 6);
                            Object objR0 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = androidx.compose.runtime.t8.d(androidx.compose.runtime.t8.A(), new Function0() { // from class: androidx.compose.material3.lu
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(nv.e0(cVar));
                                    }
                                });
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR0;
                            boolean zP = h0VarA0.P(f0(d9Var)) | ((((i22 & 3670016) ^ 1572864) > 1048576 && h0VarA0.M(j5Var3)) || (i22 & 1572864) == 1048576);
                            Object objR02 = h0VarA0.r0();
                            if (zP || objR02 == aVar.a()) {
                                androidx.compose.ui.graphics.j5 kVar = Intrinsics.g(j5Var3, j5VarS2) ? new androidx.compose.foundation.shape.k(new Function3() { // from class: androidx.compose.material3.wu
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object r(Object obj, Object obj2, Object obj3) {
                                        return nv.g0(eVar, cVar, (androidx.compose.ui.graphics.d4) obj, (o0.n) obj2, (androidx.compose.ui.unit.x) obj3);
                                    }
                                }) : ((Boolean) d9Var.getValue()).booleanValue() ? j5VarP : j5Var3;
                                h0VarA0.h0(kVar);
                                objR02 = kVar;
                            }
                            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-1304392981, true, new p((androidx.compose.ui.graphics.j5) objR02, ttVar4, f15, f14), h0VarA0, 54);
                            Object objR03 = h0VarA0.r0();
                            if (objR03 == aVar.a()) {
                                objR03 = androidx.compose.runtime.t8.d(androidx.compose.runtime.t8.A(), new Function0() { // from class: androidx.compose.material3.fv
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Boolean.valueOf(nv.h0(cVar));
                                    }
                                });
                                h0VarA0.h0(objR03);
                            }
                            if (i0((androidx.compose.runtime.d9) objR03)) {
                                h0VarA0.N(1236615731);
                                gVarE = androidx.compose.runtime.internal.a0.e(1831594093, true, new q(cVar, ttVar4, function3), h0VarA0, 54);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(1236851485);
                                h0VarA0.J();
                                gVarE = null;
                            }
                            int i28 = androidx.compose.animation.core.c.f6461o | 12582912 | (i22 & 14) | (i22 & org.objectweb.asm.w.Y1) | (i22 & 896) | (i22 & 7168) | (57344 & i22) | ((i27 << 15) & org.objectweb.asm.w.f117652d) | ((i22 << 3) & 3670016);
                            androidx.compose.ui.g0 g0Var8 = g0Var6;
                            androidx.compose.ui.graphics.j5 j5Var4 = j5Var3;
                            float f16 = f14;
                            tt ttVar5 = ttVar4;
                            float f17 = f15;
                            k0(cVar, b5Var2, e5Var3, e5Var2, g0Var8, qaVar4, function2, gVarE2, gVarE, h0VarA0, i28);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            ttVar3 = ttVar5;
                            f12 = f17;
                            f13 = f16;
                            j5Var2 = j5Var4;
                            qaVar3 = qaVar4;
                            g0Var3 = g0Var8;
                        } else {
                            h0VarA0.E();
                            j5Var2 = j5Var;
                            f12 = f10;
                            qaVar3 = qaVar;
                            h0Var2 = h0VarA0;
                            g0Var3 = g0Var2;
                            f13 = f11;
                            ttVar3 = ttVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.gv
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return nv.j0(cVar, b5Var, e5Var, e5Var2, g0Var3, function2, j5Var2, ttVar3, f12, f13, qaVar3, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i18 = i17;
                    if ((i11 & 6) == 0) {
                    }
                    if ((i12 & 2048) != 0) {
                    }
                    if (h0VarA0.r(((306783379 & i13) == 306783378 && (i19 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i16 = i15;
                i17 = i12 & 512;
                if (i17 != 0) {
                }
                i18 = i17;
                if ((i11 & 6) == 0) {
                }
                if ((i12 & 2048) != 0) {
                }
                if (h0VarA0.r(((306783379 & i13) == 306783378 && (i19 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            if ((i12 & 32) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i15 = i12 & 256;
            if (i15 != 0) {
            }
            i16 = i15;
            i17 = i12 & 512;
            if (i17 != 0) {
            }
            i18 = i17;
            if ((i11 & 6) == 0) {
            }
            if ((i12 & 2048) != 0) {
            }
            if (h0VarA0.r(((306783379 & i13) == 306783378 && (i19 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        if ((i12 & 32) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i15 = i12 & 256;
        if (i15 != 0) {
        }
        i16 = i15;
        i17 = i12 & 512;
        if (i17 != 0) {
        }
        i18 = i17;
        if ((i11 & 6) == 0) {
        }
        if ((i12 & 2048) != 0) {
        }
        if (h0VarA0.r(((306783379 & i13) == 306783378 && (i19 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e0(androidx.compose.animation.core.c cVar) {
        return ((Number) cVar.v()).floatValue() == 1.0f;
    }

    private static final boolean f0(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.c cVar, androidx.compose.ui.graphics.d4 d4Var, o0.n nVar, androidx.compose.ui.unit.x xVar) {
        float fVa = eVar.va((1 - ((Number) cVar.v()).floatValue()) * f25295f);
        androidx.compose.ui.graphics.d4.A(d4Var, o0.m.f(o0.o.m(nVar.y()), (((long) Float.floatToRawIntBits(fVa)) << 32) | (((long) Float.floatToRawIntBits(fVa)) & 4294967295L)), null, 2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h0(androidx.compose.animation.core.c cVar) {
        return ((Number) cVar.v()).floatValue() > 0.0f;
    }

    private static final boolean i0(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(androidx.compose.animation.core.c cVar, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2, androidx.compose.ui.g0 g0Var, Function2 function2, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        d0(cVar, b5Var, e5Var, e5Var2, g0Var, function2, j5Var, ttVar, f10, f11, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void k0(final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, final androidx.compose.runtime.b5 b5Var, final androidx.compose.runtime.e5<androidx.activity.m> e5Var, final androidx.compose.runtime.e5<androidx.activity.m> e5Var2, final androidx.compose.ui.g0 g0Var, final androidx.compose.foundation.layout.qa qaVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.b5 b5Var2;
        androidx.compose.runtime.e5<androidx.activity.m> e5Var3;
        androidx.compose.runtime.e5<androidx.activity.m> e5Var4;
        boolean z10;
        int i12;
        int i13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1217602934);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(cVar) : h0VarA0.t0(cVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            b5Var2 = b5Var;
            i11 |= h0VarA0.M(b5Var2) ? 32 : 16;
        } else {
            b5Var2 = b5Var;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            e5Var3 = e5Var;
            i11 |= h0VarA0.M(e5Var3) ? 256 : 128;
        } else {
            e5Var3 = e5Var;
        }
        if ((i10 & 3072) == 0) {
            e5Var4 = e5Var2;
            i11 |= h0VarA0.M(e5Var4) ? 2048 : 1024;
        } else {
            e5Var4 = e5Var2;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(qaVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1217602934, i11, -1, "androidx.compose.material3.SearchBarLayout (SearchBar.kt:2167)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new androidx.compose.material3.internal.b3(null, 1, null);
                h0VarA0.h0(objR0);
            }
            final androidx.compose.material3.internal.b3 b3Var = (androidx.compose.material3.internal.b3) objR0;
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.q0.a(g0Var, 1.0f);
            boolean z11 = (i11 & org.objectweb.asm.w.f117652d) == 131072;
            Object objR02 = h0VarA0.r0();
            if (z11 || objR02 == aVar.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.mv
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return nv.l0(b3Var, qaVar, (androidx.compose.foundation.layout.qa) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.layout.nb.b(androidx.compose.foundation.layout.nb.c(g0VarA, (Function1) objR02), qaVar);
            boolean z12 = ((i11 & 7168) == 2048) | ((i11 & 14) == 4 || ((i11 & 8) != 0 && h0VarA0.t0(cVar))) | ((i11 & org.objectweb.asm.w.Y1) == 32) | ((i11 & 896) == 256);
            Object objR03 = h0VarA0.r0();
            if (z12 || objR03 == aVar.a()) {
                androidx.compose.runtime.e5<androidx.activity.m> e5Var5 = e5Var3;
                androidx.compose.runtime.e5<androidx.activity.m> e5Var6 = e5Var4;
                z10 = true;
                i12 = 0;
                i13 = i11;
                r rVar = new r(cVar, b3Var, e5Var6, b5Var2, e5Var5);
                h0VarA0.h0(rVar);
                objR03 = rVar;
            } else {
                i13 = i11;
                z10 = true;
                i12 = 0;
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, i12);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarB);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar3, "Surface");
            e.a aVar4 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar4.C(), z10);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, i12);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B2);
            } else {
                h0VarA0.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            function22.invoke(h0VarA0, Integer.valueOf((i13 >> 21) & 14));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarB3 = androidx.compose.ui.layout.n0.b(aVar3, "InputField");
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar4.C(), z10);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB3);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B3);
            } else {
                h0VarA0.v();
            }
            Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
            function2.invoke(h0VarA0, Integer.valueOf((i13 >> 18) & 14));
            h0VarA0.y();
            if (function23 == null) {
                h0VarA0.N(2058820276);
            } else {
                h0VarA0.N(2058820277);
                androidx.compose.ui.g0 g0VarB4 = androidx.compose.ui.layout.n0.b(aVar3, "Content");
                androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar4.C(), z10);
                int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarB4);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B4);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A4 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK3, h0VarA0, z0VarU4);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0VarA0, iJ4, function2A4);
                }
                function23.invoke(h0VarA0, androidx.compose.material.j.a(aVar2, h0VarA0, g0VarN4, 0));
                h0VarA0.y();
                Unit unit = Unit.f107790a;
            }
            h0VarA0.J();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.mu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return nv.m0(cVar, b5Var, e5Var, e5Var2, g0Var, qaVar, function2, function22, function23, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(androidx.compose.material3.internal.b3 b3Var, androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.layout.qa qaVar2) {
        b3Var.f(androidx.compose.foundation.layout.ya.j(qaVar, qaVar2));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(androidx.compose.animation.core.c cVar, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.e5 e5Var2, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.layout.qa qaVar, Function2 function2, Function2 function22, Function2 function23, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k0(cVar, b5Var, e5Var, e5Var2, g0Var, qaVar, function2, function22, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(String str, Function1 function1, Function1 function12, boolean z10, Function1 function13, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function2, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, androidx.compose.foundation.interaction.j jVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        a0(str, function1, function12, z10, function13, g0Var, z11, function2, function22, function23, j5Var, ttVar, f10, f11, qaVar, jVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(Function2 function2, boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b0(function2, z10, function1, g0Var, j5Var, ttVar, f10, f11, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit p0(xv xvVar, androidx.compose.ui.layout.j0 j0Var) {
        xvVar.j(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c0(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v37, types: [androidx.compose.material3.tv] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.material3.tv] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r0(@qd.l final xv xvVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m tt ttVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m tv tvVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        xv xvVar2;
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final androidx.compose.ui.graphics.j5 j5VarS;
        final tt ttVarH;
        int i13;
        float fU;
        int i14;
        float f12;
        final androidx.compose.foundation.layout.qa qaVar2;
        int i15;
        final androidx.compose.ui.g0 g0Var2;
        final ?? r92;
        androidx.compose.runtime.h0 h0Var2;
        final float f13;
        final float f14;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        int i16;
        int i17;
        e.b bVar;
        androidx.compose.foundation.layout.qa qaVarV;
        float f15;
        tt ttVar2;
        float f16;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i18;
        int i19;
        int i20;
        androidx.compose.ui.g0 g0Var4;
        ?? r12;
        androidx.compose.ui.g0 g0VarD;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(782822734);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            xvVar2 = xvVar;
        } else {
            xvVar2 = xvVar;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.M(xvVar2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function22 = function2;
        } else {
            function22 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function22) ? 32 : 16;
            }
        }
        int i21 = i11 & 4;
        if (i21 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    j5VarS = j5Var;
                    int i22 = h0VarA0.M(j5VarS) ? 2048 : 1024;
                    i12 |= i22;
                } else {
                    j5VarS = j5Var;
                }
                i12 |= i22;
            } else {
                j5VarS = j5Var;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    ttVarH = ttVar;
                    int i23 = h0VarA0.M(ttVarH) ? 16384 : 8192;
                    i12 |= i23;
                } else {
                    ttVarH = ttVar;
                }
                i12 |= i23;
            } else {
                ttVarH = ttVar;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
                fU = f10;
            } else {
                fU = f10;
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.R(fU) ? 131072 : 65536;
                }
            }
            i14 = i11 & 64;
            if (i14 != 0) {
                if ((1572864 & i10) == 0) {
                    f12 = f11;
                    i12 |= h0VarA0.R(f12) ? 1048576 : 524288;
                }
                if ((12582912 & i10) == 0) {
                    if ((i11 & 128) == 0) {
                        qaVar2 = qaVar;
                        int i24 = h0VarA0.M(qaVar2) ? 8388608 : 4194304;
                        i12 |= i24;
                    } else {
                        qaVar2 = qaVar;
                    }
                    i12 |= i24;
                } else {
                    qaVar2 = qaVar;
                }
                i15 = i11 & 256;
                if (i15 != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i12 |= h0VarA0.M(tvVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var;
                        if ((i11 & 8) != 0) {
                            j5VarS = ju.f23917a.S(h0VarA0, 6);
                            i12 &= -7169;
                        }
                        int i25 = i12;
                        androidx.compose.ui.graphics.j5 j5Var3 = j5VarS;
                        if ((i11 & 16) != 0) {
                            i17 = i15;
                            g0Var3 = g0Var5;
                            i16 = 6;
                            bVar = null;
                            i25 &= -57345;
                            ttVarH = ju.f23917a.H(0L, 0L, null, h0VarA0, 3072, 7);
                        } else {
                            g0Var3 = g0Var5;
                            i16 = 6;
                            i17 = i15;
                            bVar = null;
                        }
                        if (i13 != 0) {
                            fU = ju.f23917a.U();
                        }
                        float fT = i14 != 0 ? ju.f23917a.T() : f11;
                        if ((i11 & 128) != 0) {
                            qaVarV = ju.f23917a.V(h0VarA0, i16);
                            i25 &= -29360129;
                        } else {
                            qaVarV = qaVar;
                        }
                        qaVar2 = qaVarV;
                        f15 = fT;
                        ttVar2 = ttVarH;
                        if (i17 != 0) {
                            r12 = bVar;
                            f16 = fU;
                            j5Var2 = j5Var3;
                            i18 = i25;
                            i19 = 782822734;
                            i20 = 1;
                            g0Var4 = g0Var3;
                        } else {
                            f16 = fU;
                            j5Var2 = j5Var3;
                            i18 = i25;
                            i19 = 782822734;
                            i20 = 1;
                            g0Var4 = g0Var3;
                            r12 = tvVar;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 128) != 0) {
                            i12 &= -29360129;
                        }
                        g0Var4 = g0Var;
                        i18 = i12;
                        ttVar2 = ttVarH;
                        f15 = f12;
                        f16 = fU;
                        i19 = 782822734;
                        bVar = null;
                        r12 = tvVar;
                        j5Var2 = j5VarS;
                        i20 = 1;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(i19, i18, -1, "androidx.compose.material3.TopSearchBar (SearchBar.kt:292)");
                    }
                    if (r12 == 0 || (g0VarD = r12.d(androidx.compose.ui.g0.O)) == null) {
                        g0VarD = androidx.compose.ui.g0.O;
                    }
                    c0(xvVar2, function22, androidx.compose.foundation.layout.u9.J(androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.nb.e(g0Var4.w3(g0VarD), qaVar2), f25294e), 0.0f, i20, bVar), bVar, false, 3, bVar), j5Var2, ttVar2, f16, f15, h0VarA0, i18 & 4193406, 0);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var2 = g0Var4;
                    r92 = r12;
                    h0Var2 = h0VarA0;
                    j5VarS = j5Var2;
                    ttVarH = ttVar2;
                    f13 = f16;
                    f14 = f15;
                } else {
                    h0VarA0.E();
                    g0Var2 = g0Var;
                    qaVar2 = qaVar;
                    r92 = tvVar;
                    h0Var2 = h0VarA0;
                    f13 = fU;
                    f14 = f11;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zu
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return nv.s0(xvVar, function2, g0Var2, j5VarS, ttVarH, f13, f14, qaVar2, r92, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 1572864;
            f12 = f11;
            if ((12582912 & i10) == 0) {
            }
            i15 = i11 & 256;
            if (i15 != 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        f12 = f11;
        if ((12582912 & i10) == 0) {
        }
        i15 = i11 & 256;
        if (i15 != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(xv xvVar, Function2 function2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, tt ttVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, tv tvVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r0(xvVar, function2, g0Var, j5Var, ttVar, f10, f11, qaVar, tvVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static xv v(yv yvVar, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.n nVar2) {
        return new xv(yvVar, (androidx.compose.animation.core.n<Float>) nVar, (androidx.compose.animation.core.n<Float>) nVar2);
    }

    public static androidx.compose.material3.internal.g0 x(androidx.compose.material3.internal.h3 h3Var) {
        return h3Var.getValue();
    }
}