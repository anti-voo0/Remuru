package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.foundation.interaction.a;
import androidx.compose.material3.i00;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.i0;
import androidx.compose.ui.input.key.b;
import androidx.compose.ui.input.key.d;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u007f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aµ\u0001\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001au\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u007f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0019\b\u0002\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0016H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0081\u0001\u0010!\u001a\u00020\u00032\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\t\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b!\u0010\"\u001aæ\u0001\u0010(\u001a\u00020\u00032\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\t\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u00112\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\b\b\u0003\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b(\u0010)\u001a\u009a\u0001\u0010*\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020%2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u00112\u0019\b\u0002\u0010&\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0019\b\u0002\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0004\b*\u0010+\u001aa\u0010,\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0016H\u0003¢\u0006\u0004\b,\u0010-\u001ag\u00100\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00072\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rH\u0002¢\u0006\u0004\b0\u00101\u001a\u0082\u0001\u00102\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00162\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0016H\u0003¢\u0006\u0004\b2\u00103\u001a/\u00109\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020\u0000H\u0002¢\u0006\u0004\b9\u0010:\u001a2\u0010B\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u0000\u0018\u00010@*\u00020;2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010D\u001a\u0002052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010E\u001a7\u0010K\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u0000H\u0002¢\u0006\u0004\bK\u0010L\u001a?\u0010P\u001a\u00020N2\u0006\u0010M\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u00002\u0006\u0010O\u001a\u00020N2\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u0000H\u0002¢\u0006\u0004\bP\u0010Q\u001a'\u0010U\u001a\u00020\u00002\u0006\u0010R\u001a\u00020\u00002\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020\u0000H\u0002¢\u0006\u0004\bU\u0010V\u001a#\u0010W\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010X\u001a#\u0010Y\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bY\u0010Z\u001a#\u0010[\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020%2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b[\u0010Z\u001a\u0013\u0010]\u001a\u00020\\*\u00020\u0000H\u0002¢\u0006\u0004\b]\u0010^\u001a+\u0010_\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b_\u0010`\u001a3\u0010a\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020%2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\ba\u0010b\u001aE\u0010c\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0007¢\u0006\u0004\bc\u0010d\u001aO\u0010g\u001a\u00020%2\b\b\u0002\u0010e\u001a\u00020\u00002\b\b\u0002\u0010f\u001a\u00020\u00002\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0007¢\u0006\u0004\bg\u0010h\u001a\u001f\u0010k\u001a\u00020N2\u0006\u0010i\u001a\u00020\u00002\u0006\u0010j\u001a\u00020\u0000H\u0001¢\u0006\u0004\bk\u0010l\u001a\u001d\u0010n\u001a\u00020N2\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0001¢\u0006\u0004\bn\u0010o\"\u001a\u0010s\u001a\u00020p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u00102\u001a\u0004\bq\u0010r\"\u001a\u0010u\u001a\u00020p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u00102\u001a\u0004\bt\u0010r\"\u0014\u0010w\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u00102\"\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010z\"\u0014\u0010}\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010z\"\u0014\u0010\u007f\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u00102\"\u0016\u0010\u0081\u0001\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u00102\" \u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"#\u0010\u008c\u0001\u001a\u00020\u0007*\u00020N8@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008d\u0001"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/material3/jy;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "M", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/s00;", "Landroidx/compose/runtime/q;", "thumb", "track", "L", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/h0;III)V", "state", "N", "(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "reverseDirection", "W", "(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "z", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/runtime/h0;II)V", "startInteractionSource", "endInteractionSource", "Landroidx/compose/material3/ct;", "startThumb", "endThumb", "A", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;III)V", "y", "(Landroidx/compose/material3/ct;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "R", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/s00;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "onValueChangeState", "onValueChangeFinishedState", "E0", "(Landroidx/compose/ui/g0;ZILkotlin/ranges/ClosedFloatingPointRange;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "F", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/ct;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "current", "", "tickFractions", "minPx", "maxPx", "J0", "(F[FFF)F", "Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/e0;", "id", "Landroidx/compose/ui/input/pointer/t0;", "type", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/f0;", "i0", "(Landroidx/compose/ui/input/pointer/c;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K0", "(I)[F", "a1", "b1", "x1", "a2", "b2", "C0", "(FFFFF)F", "isStart", "Landroidx/compose/material3/o00;", "x", "D0", "(ZFFJFF)J", "a", "b", "pos", "k0", "(FFF)F", "F0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/s00;Z)Landroidx/compose/ui/g0;", "v0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/ct;Z)Landroidx/compose/ui/g0;", "r0", "", "l0", "(F)Ljava/lang/String;", "I0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/s00;Landroidx/compose/foundation/interaction/j;Z)Landroidx/compose/ui/g0;", "u0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/ct;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Z)Landroidx/compose/ui/g0;", "A0", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/s00;", "activeRangeStart", "activeRangeEnd", "y0", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/ct;", "start", "endInclusive", "U", "(FF)J", "range", "V", "(Lkotlin/ranges/ClosedFloatingPointRange;)J", "Landroidx/compose/ui/unit/i;", "o0", "()F", "TrackHeight", "n0", "ThumbWidth", "c", "ThumbHeight", "Landroidx/compose/ui/unit/m;", "d", "J", "ThumbSize", "e", "VerticalThumbSize", "f", "ThumbTrackGapSize", "g", "TrackInsideCornerSize", "Landroidx/compose/ui/layout/t3;", "h", "Landroidx/compose/ui/layout/t3;", "m0", "()Landroidx/compose/ui/layout/t3;", "CornerSizeAlignmentLine", "p0", "(J)Z", "q0", "(J)V", "isSpecified", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 10 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,3223:1\n1282#2,6:3224\n1282#2,6:3230\n1282#2,6:3236\n1282#2,6:3242\n1282#2,6:3249\n1282#2,6:3255\n1282#2,6:3261\n1282#2,6:3267\n1282#2,6:3273\n1282#2,6:3279\n1282#2,6:3285\n1282#2,6:3291\n1282#2,6:3297\n1282#2,6:3304\n1282#2,6:3310\n1282#2,6:3343\n1282#2,6:3437\n1282#2,6:3470\n1282#2,6:3476\n1282#2,6:3523\n1282#2,6:3529\n1282#2,6:3634\n1282#2,6:3640\n1#3:3248\n75#4:3303\n75#4:3434\n79#5,6:3316\n86#5,3:3331\n89#5,2:3340\n79#5,6:3359\n86#5,3:3374\n89#5,2:3383\n93#5:3388\n79#5,6:3400\n86#5,3:3415\n89#5,2:3424\n93#5:3429\n93#5:3433\n79#5,6:3443\n86#5,3:3458\n89#5,2:3467\n79#5,6:3492\n86#5,3:3507\n89#5,2:3516\n93#5:3521\n79#5,6:3545\n86#5,3:3560\n89#5,2:3569\n93#5:3574\n79#5,6:3586\n86#5,3:3601\n89#5,2:3610\n93#5:3615\n93#5:3619\n347#6,9:3322\n356#6:3342\n347#6,9:3365\n356#6,3:3385\n347#6,9:3406\n356#6,3:3426\n357#6,2:3431\n347#6,9:3449\n356#6:3469\n347#6,9:3498\n356#6,3:3518\n347#6,9:3551\n356#6,3:3571\n347#6,9:3592\n356#6,3:3612\n357#6,2:3617\n4206#7,6:3334\n4206#7,6:3377\n4206#7,6:3418\n4206#7,6:3461\n4206#7,6:3510\n4206#7,6:3563\n4206#7,6:3604\n70#8:3349\n67#8,9:3350\n77#8:3389\n70#8:3390\n67#8,9:3391\n77#8:3430\n70#8:3482\n67#8,9:3483\n77#8:3522\n70#8:3535\n67#8,9:3536\n77#8:3575\n70#8:3576\n67#8,9:3577\n77#8:3616\n57#9:3435\n60#9:3436\n16697#10,14:3620\n53#11,3:3646\n53#11,3:3649\n85#11:3653\n90#11:3655\n85#11:3657\n90#11:3659\n85#11:3661\n90#11:3663\n54#12:3652\n59#12:3654\n54#12:3656\n59#12:3658\n54#12:3660\n59#12:3662\n113#13:3664\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt\n*L\n191#1:3224,6\n280#1:3230,6\n295#1:3236,6\n361#1:3242,6\n421#1:3249,6\n500#1:3255,6\n501#1:3261,6\n601#1:3267,6\n602#1:3273,6\n627#1:3279,6\n638#1:3285,6\n704#1:3291,6\n705#1:3297,6\n763#1:3304,6\n807#1:3310,6\n778#1:3343,6\n1026#1:3437,6\n991#1:3470,6\n996#1:3476,6\n1007#1:3523,6\n1012#1:3529,6\n2913#1:3634,6\n3127#1:3640,6\n752#1:3303\n972#1:3434\n774#1:3316,6\n774#1:3331,3\n774#1:3340,2\n776#1:3359,6\n776#1:3374,3\n776#1:3383,2\n776#1:3388\n785#1:3400,6\n785#1:3415,3\n785#1:3424,2\n785#1:3429\n774#1:3433\n985#1:3443,6\n985#1:3458,3\n985#1:3467,2\n987#1:3492,6\n987#1:3507,3\n987#1:3516,2\n987#1:3521\n1003#1:3545,6\n1003#1:3560,3\n1003#1:3569,2\n1003#1:3574\n1019#1:3586,6\n1019#1:3601,3\n1019#1:3610,2\n1019#1:3615\n985#1:3619\n774#1:3322,9\n774#1:3342\n776#1:3365,9\n776#1:3385,3\n785#1:3406,9\n785#1:3426,3\n774#1:3431,2\n985#1:3449,9\n985#1:3469\n987#1:3498,9\n987#1:3518,3\n1003#1:3551,9\n1003#1:3571,3\n1019#1:3592,9\n1019#1:3612,3\n985#1:3617,2\n774#1:3334,6\n776#1:3377,6\n785#1:3418,6\n985#1:3461,6\n987#1:3510,6\n1003#1:3563,6\n1019#1:3604,6\n776#1:3349\n776#1:3350,9\n776#1:3389\n785#1:3390\n785#1:3391,9\n785#1:3430\n987#1:3482\n987#1:3483,9\n987#1:3522\n1003#1:3535\n1003#1:3536,9\n1003#1:3575\n1019#1:3576\n1019#1:3577,9\n1019#1:3616\n982#1:3435\n983#1:3436\n2175#1:3620,14\n3196#1:3646,3\n3214#1:3649,3\n779#1:3653\n780#1:3655\n992#1:3657\n993#1:3659\n1008#1:3661\n1009#1:3663\n779#1:3652\n780#1:3654\n992#1:3656\n993#1:3658\n1008#1:3660\n1009#1:3662\n2658#1:3664\n*E\n"})
public final class i00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f22653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f22654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f22655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f22656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f22657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f22658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f22659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.t3 f22660h;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22661a = new a();

        a() {
            super(2, MathKt.class, "min", "min(II)I", 1);
        }

        public final Integer i(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return i(num.intValue(), num2.intValue());
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22664c;

        b(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22662a = jVar;
            this.f22663b = jyVar;
            this.f22664c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1597255314, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:706)");
            }
            jz.f24009a.B(this.f22662a, null, this.f22663b, this.f22664c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22667c;

        c(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22665a = jVar;
            this.f22666b = jyVar;
            this.f22667c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1348023737, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:713)");
            }
            jz.f24009a.B(this.f22665a, null, this.f22666b, this.f22667c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22669b;

        d(boolean z10, jy jyVar) {
            this.f22668a = z10;
            this.f22669b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-453269015, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:720)");
            }
            jz.f24009a.M(ctVar, null, this.f22668a, this.f22669b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22672c;

        e(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22670a = jVar;
            this.f22671b = jyVar;
            this.f22672c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-811582901, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:513)");
            }
            jz.f24009a.B(this.f22670a, null, this.f22671b, this.f22672c, 0L, h0Var, 196614, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22675c;

        f(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22673a = jVar;
            this.f22674b = jyVar;
            this.f22675c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1832060001, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:520)");
            }
            jz.f24009a.B(this.f22673a, null, this.f22674b, this.f22675c, 0L, h0Var, 196614, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22677b;

        g(boolean z10, jy jyVar) {
            this.f22676a = z10;
            this.f22677b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(377064480, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:527)");
            }
            jz.f24009a.M(ctVar, null, this.f22676a, this.f22677b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22680c;

        h(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22678a = jVar;
            this.f22679b = jyVar;
            this.f22680c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-743960051, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:603)");
            }
            jz.f24009a.B(this.f22678a, null, this.f22679b, this.f22680c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22683c;

        i(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22681a = jVar;
            this.f22682b = jyVar;
            this.f22683c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1306751174, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:610)");
            }
            jz.f24009a.B(this.f22681a, null, this.f22682b, this.f22683c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function3<ct, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22685b;

        j(boolean z10, jy jyVar) {
            this.f22684a = z10;
            this.f22685b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(ct ctVar, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1234185578, i10, -1, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:617)");
            }
            jz.f24009a.M(ctVar, null, this.f22684a, this.f22685b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(ct ctVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(ctVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$RangeSliderImpl$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n563#2,2:3224\n34#2,6:3226\n565#2:3232\n563#2,2:3233\n34#2,6:3235\n565#2:3241\n563#2,2:3242\n34#2,6:3244\n565#2:3250\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$RangeSliderImpl$2$1\n*L\n1029#1:3224,2\n1029#1:3226,6\n1029#1:3232\n1034#1:3233,2\n1034#1:3235,6\n1034#1:3241\n1039#1:3242,2\n1039#1:3244,6\n1039#1:3250\n*E\n"})
    static final class k implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ct f22686a;

        k(ct ctVar) {
            this.f22686a = ctVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, int i13, androidx.compose.ui.layout.t2 t2Var3, int i14, int i15, t2.a aVar) {
            t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var2, i12, i13, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var3, i14, i15, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            long j11 = j10;
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i10);
                if (androidx.compose.ui.layout.n0.a(e1Var) == xs.STARTTHUMB) {
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j11);
                    List<? extends androidx.compose.ui.layout.e1> list2 = list;
                    int size2 = list2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                        if (androidx.compose.ui.layout.n0.a(e1Var2) == xs.ENDTHUMB) {
                            final androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(j11);
                            int size3 = list2.size();
                            int i12 = 0;
                            while (i12 < size3) {
                                androidx.compose.ui.layout.e1 e1Var3 = list.get(i12);
                                if (androidx.compose.ui.layout.n0.a(e1Var3) == xs.TRACK) {
                                    final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(j11, (-(t2VarZ02.w1() + t2VarZ0.w1())) / 2, 0, 2, null), 0, 0, 0, 0, 11, null));
                                    int iW1 = ((t2VarZ02.w1() + t2VarZ0.w1()) / 2) + t2VarZ03.w1();
                                    int iMax = Math.max(t2VarZ03.t1(), Math.max(t2VarZ0.t1(), t2VarZ02.t1()));
                                    this.f22686a.U(iW1);
                                    this.f22686a.V();
                                    float fH = this.f22686a.h();
                                    boolean z10 = true;
                                    boolean z11 = Intrinsics.b(fH, ArraysKt.zc(this.f22686a.w())) || Intrinsics.b(fH, ArraysKt.pi(this.f22686a.w()));
                                    float fG = this.f22686a.g();
                                    if (!Intrinsics.b(fG, ArraysKt.zc(this.f22686a.w())) && !Intrinsics.b(fG, ArraysKt.pi(this.f22686a.w()))) {
                                        z10 = false;
                                    }
                                    final int iW12 = t2VarZ0.w1() / 2;
                                    int iL = t2VarZ03.L(i00.m0());
                                    int i13 = iL != Integer.MIN_VALUE ? iL : 0;
                                    final int iL0 = (this.f22686a.v() <= 0 || z11) ? MathKt.L0(t2VarZ03.w1() * fH) : MathKt.L0((t2VarZ03.w1() - (i13 * 2)) * fH) + i13;
                                    int iA = androidx.compose.material.o3.a(t2VarZ02, t2VarZ0.w1(), 2);
                                    final int iL02 = (this.f22686a.v() <= 0 || z10) ? MathKt.L0((t2VarZ03.w1() * fG) + iA) : MathKt.L0(((t2VarZ03.w1() - (i13 * 2)) * fG) + iA) + i13;
                                    final int iA2 = androidx.compose.material.p3.a(t2VarZ03, iMax, 2);
                                    final int iA3 = androidx.compose.material.p3.a(t2VarZ0, iMax, 2);
                                    final int iA4 = androidx.compose.material.p3.a(t2VarZ02, iMax, 2);
                                    return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iMax, null, new Function1() { // from class: androidx.compose.material3.j00
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return i00.k.g(t2VarZ03, iW12, iA2, t2VarZ0, iL0, iA3, t2VarZ02, iL02, iA4, (t2.a) obj);
                                        }
                                    }, 4, null);
                                }
                                i12++;
                                j11 = j10;
                            }
                            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                        }
                        i11++;
                        j11 = j10;
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                i10++;
                j11 = j10;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22689c;

        l(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22687a = jVar;
            this.f22688b = jyVar;
            this.f22689c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2100927368, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:362)");
            }
            jz.f24009a.B(this.f22687a, null, this.f22688b, this.f22689c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class m implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22691b;

        m(boolean z10, jy jyVar) {
            this.f22690a = z10;
            this.f22691b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-81224541, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:369)");
            }
            jz.f24009a.N(s00Var, null, this.f22690a, this.f22691b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22694c;

        n(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22692a = jVar;
            this.f22693b = jyVar;
            this.f22694c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(308249025, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:202)");
            }
            jz.f24009a.B(this.f22692a, null, this.f22693b, this.f22694c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22696b;

        o(boolean z10, jy jyVar) {
            this.f22695a = z10;
            this.f22696b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1843234110, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:209)");
            }
            jz.f24009a.N(s00Var, null, this.f22695a, this.f22696b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22699c;

        p(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22697a = jVar;
            this.f22698b = jyVar;
            this.f22699c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1689130945, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:282)");
            }
            jz.f24009a.B(this.f22697a, null, this.f22698b, this.f22699c, 0L, h0Var, n.c.f61245m, 18);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22701b;

        q(boolean z10, jy jyVar) {
            this.f22700a = z10;
            this.f22701b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-294493388, i10, -1, "androidx.compose.material3.Slider.<anonymous> (Slider.kt:289)");
            }
            jz.f24009a.N(s00Var, null, this.f22700a, this.f22701b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 100663296, 242);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n563#2,2:3224\n34#2,6:3226\n565#2:3232\n563#2,2:3233\n34#2,6:3235\n565#2:3241\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$SliderImpl$2$1\n*L\n809#1:3224,2\n809#1:3226,6\n809#1:3232\n811#1:3233,2\n811#1:3235,6\n811#1:3241\n*E\n"})
    static final class r implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s00 f22702a;

        r(s00 s00Var) {
            this.f22702a = s00Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, Ref.IntRef intRef, t2.a aVar) {
            t2.a.e0(aVar, t2Var, i10, i11, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var2, i12, intRef.f108334a, 0.0f, 4, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            int iW1;
            int iMax;
            int iW12;
            final int iA;
            final int i10;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.ui.layout.e1 e1Var = list.get(i11);
                if (androidx.compose.ui.layout.n0.a(e1Var) == ky.THUMB) {
                    long j11 = j10;
                    final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j11);
                    int size2 = list.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
                        if (androidx.compose.ui.layout.n0.a(e1Var2) == ky.TRACK) {
                            androidx.compose.foundation.gestures.u3 u3VarN = this.f22702a.n();
                            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                            final androidx.compose.ui.layout.t2 t2VarZ02 = u3VarN == u3Var ? e1Var2.Z0(androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(j11, 0, -t2VarZ0.t1(), 1, null), 0, 0, 0, 0, 14, null)) : e1Var2.Z0(androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(j10, -t2VarZ0.w1(), 0, 2, null), 0, 0, 0, 0, 11, null));
                            final Ref.IntRef intRef = new Ref.IntRef();
                            float fJ = this.f22702a.j();
                            boolean z10 = Intrinsics.b(fJ, ArraysKt.zc(this.f22702a.u())) || Intrinsics.b(fJ, ArraysKt.pi(this.f22702a.u()));
                            int iL = t2VarZ02.L(i00.m0());
                            int i13 = iL != Integer.MIN_VALUE ? iL : 0;
                            if (this.f22702a.n() == u3Var) {
                                iW1 = Math.max(t2VarZ02.w1(), t2VarZ0.w1());
                                iMax = t2VarZ02.t1() + t2VarZ0.t1();
                                iW12 = androidx.compose.material.o3.a(t2VarZ02, iW1, 2);
                                iA = t2VarZ0.t1() / 2;
                                int iA2 = androidx.compose.material.o3.a(t2VarZ0, iW1, 2);
                                intRef.f108334a = (this.f22702a.r() <= 0 || z10) ? MathKt.L0(t2VarZ02.t1() * fJ) : MathKt.L0((t2VarZ02.t1() - (i13 * 2)) * fJ) + i13;
                                if (this.f22702a.q()) {
                                    intRef.f108334a = t2VarZ02.t1() - intRef.f108334a;
                                }
                                i10 = iA2;
                            } else {
                                iW1 = t2VarZ0.w1() + t2VarZ02.w1();
                                iMax = Math.max(t2VarZ02.t1(), t2VarZ0.t1());
                                iW12 = t2VarZ0.w1() / 2;
                                iA = androidx.compose.material.p3.a(t2VarZ02, iMax, 2);
                                int iL0 = (this.f22702a.r() <= 0 || z10) ? MathKt.L0(t2VarZ02.w1() * fJ) : MathKt.L0((t2VarZ02.w1() - (i13 * 2)) * fJ) + i13;
                                intRef.f108334a = androidx.compose.material.p3.a(t2VarZ0, iMax, 2);
                                i10 = iL0;
                            }
                            int i14 = iW1;
                            int i15 = iMax;
                            final int i16 = iW12;
                            this.f22702a.V(i14, i15);
                            return androidx.compose.ui.layout.h1.h8(h1Var, i14, i15, null, new Function1() { // from class: androidx.compose.material3.k00
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return i00.r.g(t2VarZ02, i16, iA, t2VarZ0, i10, intRef, (t2.a) obj);
                                }
                            }, 4, null);
                        }
                        i12++;
                        j11 = j10;
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderKt$SliderImpl$drag$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class s extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s00 f22704b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(s00 s00Var, Continuation<? super s> continuation) {
            super(3, continuation);
            this.f22704b = s00Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f22703a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f22704b.k().invoke();
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            return new s(this.f22704b, continuation).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class t implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22707c;

        t(androidx.compose.foundation.interaction.j jVar, jy jyVar, boolean z10) {
            this.f22705a = jVar;
            this.f22706b = jyVar;
            this.f22707c = z10;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1896624690, i10, -1, "androidx.compose.material3.VerticalSlider.<anonymous> (Slider.kt:422)");
            }
            jz.f24009a.C(this.f22705a, s00Var, null, this.f22706b, this.f22707c, i00.f22657e, h0Var, ((i10 << 3) & org.objectweb.asm.w.Y1) | 1769472, 4);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class u implements Function3<s00, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ jy f22709b;

        u(boolean z10, jy jyVar) {
            this.f22708a = z10;
            this.f22709b = jyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(s00 s00Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1702448035, i10, -1, "androidx.compose.material3.VerticalSlider.<anonymous> (Slider.kt:431)");
            }
            jz jzVar = jz.f24009a;
            androidx.compose.ui.unit.i.f37235b.getClass();
            jzVar.P(s00Var, androidx.compose.ui.unit.i.f37238e, null, this.f22708a, this.f22709b, null, null, 0.0f, 0.0f, h0Var, (i10 & 14) | 805306416, 484);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(s00 s00Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(s00Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.SliderKt", f = "Slider.kt", i = {0}, l = {2188}, m = "awaitSlop-8vUncbI", n = {"initialDelta"}, s = {"L$0"})
    static final class v extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f22710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f22711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f22712c;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f22711b = obj;
            this.f22712c |= Integer.MIN_VALUE;
            return i00.i0(null, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class w implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ct f22713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f22715c;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1", f = "Slider.kt", i = {}, l = {2437}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22716a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f22717b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f22718c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ct f22719d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ ys f22720e;

            /* JADX INFO: renamed from: androidx.compose.material3.i00$w$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Slider.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1", f = "Slider.kt", i = {0, 1, 1, 1, 1, 1, 2, 2}, l = {2438, 2450, 2473}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "event", "interaction", "posX", "draggingStart", "interaction", "draggingStart"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"})
            @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$rangeSliderPressDragModifier$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n65#2:3224\n65#2:3227\n65#2:3230\n60#3:3225\n60#3:3228\n60#3:3231\n22#4:3226\n22#4:3229\n22#4:3232\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderKt$rangeSliderPressDragModifier$1$1$1\n*L\n2441#1:3224\n2458#1:3227\n2474#1:3230\n2441#1:3225\n2458#1:3228\n2474#1:3231\n2441#1:3226\n2458#1:3229\n2474#1:3232\n*E\n"})
            static final class C0166a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f22721b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f22722c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f22723d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f22724e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f22725f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private /* synthetic */ Object f22726g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ ct f22727h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                final /* synthetic */ ys f22728i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f22729j;

                /* JADX INFO: renamed from: androidx.compose.material3.i00$w$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Slider.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.SliderKt$rangeSliderPressDragModifier$1$1$1$2", f = "Slider.kt", i = {}, l = {2493}, m = "invokeSuspend", n = {}, s = {})
                static final class C0167a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f22730a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ ys f22731b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ Ref.BooleanRef f22732c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ androidx.compose.foundation.interaction.a f22733d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0167a(ys ysVar, Ref.BooleanRef booleanRef, androidx.compose.foundation.interaction.a aVar, Continuation<? super C0167a> continuation) {
                        super(2, continuation);
                        this.f22731b = ysVar;
                        this.f22732c = booleanRef;
                        this.f22733d = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0167a(this.f22731b, this.f22732c, this.f22733d, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f22730a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            androidx.compose.foundation.interaction.j jVarA = this.f22731b.a(this.f22732c.f108329a);
                            androidx.compose.foundation.interaction.a aVar = this.f22733d;
                            this.f22730a = 1;
                            if (jVarA.b(aVar, this) == coroutineSingletons) {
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
                        return ((C0167a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0166a(ct ctVar, ys ysVar, kotlinx.coroutines.r0 r0Var, Continuation<? super C0166a> continuation) {
                    super(2, continuation);
                    this.f22727h = ctVar;
                    this.f22728i = ysVar;
                    this.f22729j = r0Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit n(ct ctVar, Ref.BooleanRef booleanRef, androidx.compose.ui.input.pointer.f0 f0Var) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k(f0Var) >> 32));
                    boolean z10 = booleanRef.f108329a;
                    if (ctVar.A()) {
                        fIntBitsToFloat = -fIntBitsToFloat;
                    }
                    ctVar.B(z10, fIntBitsToFloat);
                    return Unit.f107790a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0166a c0166a = new C0166a(this.f22727h, this.f22728i, this.f22729j, continuation);
                    c0166a.f22726g = obj;
                    return c0166a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:54:0x0179, code lost:
                
                    if (r1 != r6) goto L56;
                 */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.ui.input.pointer.c cVar;
                    Object objF;
                    Ref.FloatRef floatRef;
                    Object objI0;
                    androidx.compose.ui.input.pointer.c cVar2;
                    androidx.compose.ui.input.pointer.f0 f0Var;
                    a.b bVar;
                    final Ref.BooleanRef booleanRef;
                    Pair pair;
                    a.b bVar2;
                    Object objP0;
                    androidx.compose.foundation.interaction.a cVar3;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f22725f;
                    try {
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            cVar = (androidx.compose.ui.input.pointer.c) this.f22726g;
                            this.f22726g = cVar;
                            this.f22725f = 1;
                            objF = androidx.compose.foundation.gestures.j5.f(cVar, false, null, this, 2, null);
                            if (objF != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i10 == 1) {
                            cVar = (androidx.compose.ui.input.pointer.c) this.f22726g;
                            ResultKt.n(obj);
                            objF = obj;
                        } else {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                booleanRef = (Ref.BooleanRef) this.f22721b;
                                bVar2 = (a.b) this.f22726g;
                                try {
                                    ResultKt.n(obj);
                                    bVar = bVar2;
                                    objP0 = obj;
                                    cVar3 = ((Boolean) objP0).booleanValue() ? new a.c(bVar) : new a.C0069a(bVar);
                                } catch (CancellationException unused) {
                                    a.C0069a c0069a = new a.C0069a(bVar2);
                                    this.f22727h.I(false);
                                    cVar3 = c0069a;
                                }
                                this.f22727h.l().invoke(Boolean.valueOf(booleanRef.f108329a));
                                kotlinx.coroutines.k.f(this.f22729j, null, null, new C0167a(this.f22728i, booleanRef, cVar3, null), 3, null);
                                return Unit.f107790a;
                            }
                            booleanRef = (Ref.BooleanRef) this.f22724e;
                            floatRef = (Ref.FloatRef) this.f22723d;
                            a.b bVar3 = (a.b) this.f22722c;
                            androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) this.f22721b;
                            androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) this.f22726g;
                            ResultKt.n(obj);
                            cVar2 = cVar4;
                            f0Var = f0Var2;
                            bVar = bVar3;
                            objI0 = obj;
                            pair = (Pair) objI0;
                            if (pair != null) {
                                ct ctVar = this.f22727h;
                                float fD = androidx.compose.material3.internal.y1.d(cVar2.c(), f0Var.G());
                                if (Math.abs(ctVar.q() - floatRef.f108333a) < fD && Math.abs(ctVar.r() - floatRef.f108333a) < fD) {
                                    float fFloatValue = ((Number) pair.f()).floatValue();
                                    booleanRef.f108329a = !ctVar.A() ? fFloatValue >= 0.0f : fFloatValue < 0.0f;
                                    floatRef.f108333a = Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k((androidx.compose.ui.input.pointer.f0) pair.e()) >> 32)) + floatRef.f108333a;
                                }
                            }
                            this.f22728i.b(booleanRef.f108329a, floatRef.f108333a, bVar, this.f22729j);
                            try {
                                this.f22727h.I(true);
                                long jU = f0Var.u();
                                final ct ctVar2 = this.f22727h;
                                Function1 function1 = new Function1() { // from class: androidx.compose.material3.l00
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return i00.w.a.C0166a.n(ctVar2, booleanRef, (androidx.compose.ui.input.pointer.f0) obj2);
                                    }
                                };
                                this.f22726g = bVar;
                                this.f22721b = booleanRef;
                                this.f22722c = null;
                                this.f22723d = null;
                                this.f22724e = null;
                                this.f22725f = 3;
                                objP0 = androidx.compose.foundation.gestures.x1.p0(cVar2, jU, function1, this);
                            } catch (CancellationException unused2) {
                                bVar2 = bVar;
                                a.C0069a c0069a2 = new a.C0069a(bVar2);
                                this.f22727h.I(false);
                                cVar3 = c0069a2;
                            }
                        }
                        androidx.compose.ui.input.pointer.c cVar5 = cVar;
                        androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) objF;
                        a.b bVar4 = new a.b();
                        floatRef = new Ref.FloatRef();
                        float fX = this.f22727h.A() ? this.f22727h.x() - Float.intBitsToFloat((int) (f0Var3.x() >> 32)) : Float.intBitsToFloat((int) (f0Var3.x() >> 32));
                        floatRef.f108333a = fX;
                        int iC = this.f22728i.c(fX);
                        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        booleanRef2.f108329a = iC == 0 ? this.f22727h.r() > floatRef.f108333a : iC < 0;
                        long jU2 = f0Var3.u();
                        int iG = f0Var3.G();
                        this.f22726g = cVar5;
                        this.f22721b = f0Var3;
                        this.f22722c = bVar4;
                        this.f22723d = floatRef;
                        this.f22724e = booleanRef2;
                        this.f22725f = 2;
                        objI0 = i00.i0(cVar5, jU2, iG, this);
                        if (objI0 != coroutineSingletons) {
                            cVar2 = cVar5;
                            f0Var = f0Var3;
                            bVar = bVar4;
                            booleanRef = booleanRef2;
                            pair = (Pair) objI0;
                            if (pair != null) {
                            }
                            this.f22728i.b(booleanRef.f108329a, floatRef.f108333a, bVar, this.f22729j);
                            this.f22727h.I(true);
                            long jU3 = f0Var.u();
                            final ct ctVar22 = this.f22727h;
                            Function1 function12 = new Function1() { // from class: androidx.compose.material3.l00
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return i00.w.a.C0166a.n(ctVar22, booleanRef, (androidx.compose.ui.input.pointer.f0) obj2);
                                }
                            };
                            this.f22726g = bVar;
                            this.f22721b = booleanRef;
                            this.f22722c = null;
                            this.f22723d = null;
                            this.f22724e = null;
                            this.f22725f = 3;
                            objP0 = androidx.compose.foundation.gestures.x1.p0(cVar2, jU3, function12, this);
                        }
                        return coroutineSingletons;
                    } finally {
                        this.f22727h.I(false);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0166a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.input.pointer.n0 n0Var, ct ctVar, ys ysVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f22718c = n0Var;
                this.f22719d = ctVar;
                this.f22720e = ysVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f22718c, this.f22719d, this.f22720e, continuation);
                aVar.f22717b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f22716a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f22717b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f22718c;
                    C0166a c0166a = new C0166a(this.f22719d, this.f22720e, r0Var, null);
                    this.f22716a = 1;
                    if (androidx.compose.foundation.gestures.z2.e(n0Var, c0166a, this) == coroutineSingletons) {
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

        w(ct ctVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2) {
            this.f22713a = ctVar;
            this.f22714b = jVar;
            this.f22715c = jVar2;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            ct ctVar = this.f22713a;
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, ctVar, new ys(ctVar, this.f22714b, this.f22715c), null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class x implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f22734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f22735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f22736c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f22737d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f22738e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f22739f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f22740g;

        /* JADX WARN: Multi-variable type inference failed */
        x(boolean z10, Function1<? super Float, Unit> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10, boolean z11, float f10, Function0<Unit> function0) {
            this.f22734a = z10;
            this.f22735b = function1;
            this.f22736c = closedFloatingPointRange;
            this.f22737d = i10;
            this.f22738e = z11;
            this.f22739f = f10;
            this.f22740g = function0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x01e0, code lost:
        
            if (androidx.compose.ui.input.key.b.P4(r0, androidx.compose.ui.input.key.b.f33652p1) != false) goto L63;
         */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean d(KeyEvent keyEvent) {
            if (!this.f22734a) {
                return Boolean.FALSE;
            }
            if (this.f22735b == null) {
                return Boolean.FALSE;
            }
            int iB = androidx.compose.ui.input.key.e.b(keyEvent);
            d.a aVar = androidx.compose.ui.input.key.d.f33718b;
            aVar.getClass();
            boolean z10 = false;
            if (iB == androidx.compose.ui.input.key.d.f33721e) {
                float fAbs = Math.abs(this.f22736c.e().floatValue() - this.f22736c.B().floatValue());
                int i10 = this.f22737d;
                float f10 = fAbs / (i10 > 0 ? i10 + 1 : 100);
                int i11 = this.f22738e ? -1 : 1;
                long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                b.a aVar2 = androidx.compose.ui.input.key.b.f33566b;
                aVar2.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33674t)) {
                    this.f22735b.invoke((Float) RangesKt.N(Float.valueOf((i11 * f10) + this.f22739f), this.f22736c));
                } else {
                    aVar2.getClass();
                    if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33680u)) {
                        this.f22735b.invoke((Float) RangesKt.N(Float.valueOf(this.f22739f - (i11 * f10)), this.f22736c));
                    } else {
                        aVar2.getClass();
                        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33692w)) {
                            this.f22735b.invoke((Float) RangesKt.N(Float.valueOf((i11 * f10) + this.f22739f), this.f22736c));
                        } else {
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33686v)) {
                                this.f22735b.invoke((Float) RangesKt.N(Float.valueOf(this.f22739f - (i11 * f10)), this.f22736c));
                            } else {
                                aVar2.getClass();
                                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.U0)) {
                                    this.f22735b.invoke(this.f22736c.B());
                                } else {
                                    aVar2.getClass();
                                    if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.V0)) {
                                        this.f22735b.invoke(this.f22736c.e());
                                    } else {
                                        aVar2.getClass();
                                        if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33646o1)) {
                                            this.f22735b.invoke((Float) RangesKt.N(Float.valueOf(this.f22739f - (RangesKt.I(r1 / 10, 1, 10) * f10)), this.f22736c));
                                        } else {
                                            aVar2.getClass();
                                            if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33652p1)) {
                                                this.f22735b.invoke((Float) RangesKt.N(Float.valueOf((RangesKt.I(r1 / 10, 1, 10) * f10) + this.f22739f), this.f22736c));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                z10 = true;
            } else {
                aVar.getClass();
                if (iB == androidx.compose.ui.input.key.d.f33720d) {
                    long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                    b.a aVar3 = androidx.compose.ui.input.key.b.f33566b;
                    aVar3.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33674t)) {
                        aVar3.getClass();
                        if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u)) {
                            aVar3.getClass();
                            if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33692w)) {
                                aVar3.getClass();
                                if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33686v)) {
                                    aVar3.getClass();
                                    if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.U0)) {
                                        aVar3.getClass();
                                        if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.V0)) {
                                            aVar3.getClass();
                                            if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33646o1)) {
                                                aVar3.getClass();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Function0<Unit> function0 = this.f22740g;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z10 = true;
                }
            }
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class y implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s00 f22741a;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.v3, o0.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f22742a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ long f22743b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ s00 f22744c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s00 s00Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f22744c = s00Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f22742a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f22744c.C(this.f22743b);
                return Unit.f107790a;
            }

            public final Object j(androidx.compose.foundation.gestures.v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f22744c, continuation);
                aVar.f22743b = j10;
                return aVar.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(androidx.compose.foundation.gestures.v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                return j(v3Var, gVar.B(), continuation);
            }
        }

        y(s00 s00Var) {
            this.f22741a = s00Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(s00 s00Var, o0.g gVar) {
            s00Var.b(0.0f);
            s00Var.k().invoke();
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f22741a, null);
            final s00 s00Var = this.f22741a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, aVar, new Function1() { // from class: androidx.compose.material3.m00
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return i00.y.b(s00Var, (o0.g) obj);
                }
            }, continuation, 3, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    static {
        c0.m2 m2Var = c0.m2.f67505a;
        f22653a = m2Var.G();
        float fA = m2Var.A();
        f22654b = fA;
        float fY = m2Var.y();
        f22655c = fY;
        f22656d = androidx.compose.ui.unit.j.b(fA, fY);
        f22657e = androidx.compose.ui.unit.j.b(fY, fA);
        f22658f = m2Var.c();
        f22659g = 2;
        f22660h = new androidx.compose.ui.layout.t3(a.f22661a, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(@qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l final Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange2, @qd.m Function0<Unit> function0, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.interaction.j jVar2, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @androidx.annotation.g0(from = 0) int i10, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z11;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        int i16;
        Function0<Unit> function02;
        jy jyVarI0;
        int i17;
        androidx.compose.foundation.interaction.j jVar3;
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
        int i28;
        androidx.compose.runtime.h0 h0Var2;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final boolean z12;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        final jy jyVar2;
        final androidx.compose.foundation.interaction.j jVar4;
        final Function0<Unit> function03;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.interaction.j jVar5;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        final int i29;
        androidx.compose.runtime.o7 o7VarC0;
        Function0<Unit> function04;
        androidx.compose.foundation.interaction.j jVar6;
        androidx.compose.foundation.interaction.j jVar7;
        androidx.compose.ui.g0 g0Var4;
        boolean z13;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        androidx.compose.foundation.interaction.j jVar8;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E2;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E3;
        int i30;
        int i31;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function38;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function39;
        boolean z14;
        int i32;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1924256162);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = (h0VarA0.M(closedFloatingPointRange) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i33 = i13 & 4;
        if (i33 != 0) {
            i14 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    i14 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i13 & 16) == 0) {
                        closedFloatingPointRangeE = closedFloatingPointRange2;
                        int i34 = h0VarA0.M(closedFloatingPointRangeE) ? 16384 : 8192;
                        i14 |= i34;
                    } else {
                        closedFloatingPointRangeE = closedFloatingPointRange2;
                    }
                    i14 |= i34;
                } else {
                    closedFloatingPointRangeE = closedFloatingPointRange2;
                }
                i16 = i13 & 32;
                if (i16 != 0) {
                    i14 |= n.c.f61245m;
                    function02 = function0;
                } else {
                    function02 = function0;
                    if ((i11 & n.c.f61245m) == 0) {
                        i14 |= h0VarA0.t0(function02) ? 131072 : 65536;
                    }
                }
                if ((i11 & 1572864) == 0) {
                    jyVarI0 = jyVar;
                    i14 |= ((i13 & 64) == 0 && h0VarA0.M(jyVarI0)) ? 1048576 : 524288;
                } else {
                    jyVarI0 = jyVar;
                }
                i17 = i13 & 128;
                if (i17 != 0) {
                    i14 |= 12582912;
                    jVar3 = jVar;
                } else {
                    jVar3 = jVar;
                    if ((i11 & 12582912) == 0) {
                        i14 |= h0VarA0.M(jVar3) ? 8388608 : 4194304;
                    }
                }
                i18 = i13 & 256;
                if (i18 != 0) {
                    i14 |= 100663296;
                } else {
                    if ((i11 & 100663296) == 0) {
                        i19 = i18;
                        i14 |= h0VarA0.M(jVar2) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i20 = i13 & 512;
                    if (i20 == 0) {
                        i14 |= 805306368;
                    } else {
                        if ((i11 & 805306368) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                        }
                        i22 = i13 & 1024;
                        if (i22 != 0) {
                            i24 = i12 | 6;
                            i23 = i22;
                        } else if ((i12 & 6) == 0) {
                            i23 = i22;
                            i24 = i12 | (h0VarA0.t0(function32) ? 4 : 2);
                        } else {
                            i23 = i22;
                            i24 = i12;
                        }
                        i25 = i13 & 2048;
                        if (i25 != 0) {
                            i24 |= 48;
                            i26 = i25;
                        } else if ((i12 & 48) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.t0(function33) ? 32 : 16;
                        } else {
                            i26 = i25;
                        }
                        i27 = i24;
                        i28 = i13 & 4096;
                        if (i28 == 0) {
                            if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i27 |= h0VarA0.T(i10) ? 256 : 128;
                            }
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function34 = function3;
                                z12 = z11;
                                closedFloatingPointRange3 = closedFloatingPointRangeE;
                                jyVar2 = jyVarI0;
                                jVar4 = jVar3;
                                function03 = function02;
                                g0Var3 = g0Var2;
                                jVar5 = jVar2;
                                function35 = function32;
                                function36 = function33;
                                i29 = i10;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i33 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i15 != 0) {
                                        z11 = true;
                                    }
                                    if ((i13 & 16) != 0) {
                                        closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                                        i14 &= -57345;
                                    }
                                    function04 = i16 != 0 ? null : function02;
                                    if ((i13 & 64) != 0) {
                                        jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                        i14 = (-3670017) & i14;
                                    }
                                    if (i17 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar6 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        jVar6 = jVar3;
                                    }
                                    if (i19 != 0) {
                                        Object objR02 = h0VarA0.r0();
                                        if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR02);
                                        }
                                        jVar7 = (androidx.compose.foundation.interaction.j) objR02;
                                    } else {
                                        jVar7 = jVar2;
                                    }
                                    if (i21 != 0) {
                                        g0Var4 = g0Var5;
                                        z13 = true;
                                        function3E = androidx.compose.runtime.internal.a0.e(-743960051, true, new h(jVar6, jyVarI0, z11), h0VarA0, 54);
                                    } else {
                                        g0Var4 = g0Var5;
                                        z13 = true;
                                        function3E = function3;
                                    }
                                    if (i23 != 0) {
                                        jVar8 = jVar6;
                                        function3E2 = androidx.compose.runtime.internal.a0.e(1306751174, z13, new i(jVar7, jyVarI0, z11), h0VarA0, 54);
                                    } else {
                                        jVar8 = jVar6;
                                        function3E2 = function32;
                                    }
                                    if (i26 != 0) {
                                        function37 = function3E2;
                                        function3E3 = androidx.compose.runtime.internal.a0.e(-1234185578, z13, new j(z11, jyVarI0), h0VarA0, 54);
                                    } else {
                                        function37 = function3E2;
                                        function3E3 = function33;
                                    }
                                    g0Var2 = g0Var4;
                                    if (i28 != 0) {
                                        i31 = i14;
                                        i30 = 0;
                                    } else {
                                        i30 = i10;
                                        i31 = i14;
                                    }
                                    function38 = function3E3;
                                    function39 = function37;
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 16) != 0) {
                                        i14 &= -57345;
                                    }
                                    if ((i13 & 64) != 0) {
                                        i14 &= -3670017;
                                    }
                                    jVar7 = jVar2;
                                    function39 = function32;
                                    i31 = i14;
                                    jVar8 = jVar3;
                                    function04 = function02;
                                    function3E = function3;
                                    function38 = function33;
                                    i30 = i10;
                                }
                                h0VarA0.i0();
                                Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function310 = function39;
                                if (androidx.compose.runtime.j0.G()) {
                                    z14 = z11;
                                    androidx.compose.runtime.j0.Q(1924256162, i31, i27, "androidx.compose.material3.RangeSlider (Slider.kt:624)");
                                } else {
                                    z14 = z11;
                                }
                                int i35 = i27;
                                boolean z15 = ((((i31 & 57344) ^ 24576) > 16384 && h0VarA0.M(closedFloatingPointRangeE)) || (i31 & 24576) == 16384) | ((i27 & 896) == 256);
                                Object objR03 = h0VarA0.r0();
                                if (z15 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    int i36 = i30;
                                    objR03 = new ct(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue(), i36, function04, closedFloatingPointRangeE);
                                    i32 = i36;
                                    h0VarA0.h0(objR03);
                                } else {
                                    i32 = i30;
                                }
                                ct ctVar = (ct) objR03;
                                ctVar.O(function04);
                                boolean z16 = (i31 & org.objectweb.asm.w.Y1) == 32;
                                Object objR04 = h0VarA0.r0();
                                if (z16 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR04 = new Function1() { // from class: androidx.compose.material3.a00
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return i00.C(function1, (o00) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR04);
                                }
                                ctVar.N((Function1) objR04);
                                ctVar.G(closedFloatingPointRange.B().floatValue());
                                ctVar.E(closedFloatingPointRange.e().floatValue());
                                int i37 = (i31 >> 3) & 1008;
                                int i38 = i31 >> 9;
                                int i39 = (i38 & 3670016) | i37 | (i38 & 57344) | (458752 & i38);
                                int i40 = i35 << 21;
                                boolean z17 = z14;
                                Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function311 = function38;
                                y(ctVar, g0Var2, z17, null, jVar8, jVar7, function3E, function310, function311, h0VarA0, i39 | (29360128 & i40) | (i40 & 234881024), 8);
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                function35 = function310;
                                jyVar2 = jyVarI0;
                                jVar5 = jVar7;
                                function34 = function3E;
                                g0Var3 = g0Var2;
                                i29 = i32;
                                function36 = function311;
                                z12 = z17;
                                closedFloatingPointRange3 = closedFloatingPointRangeE;
                                function03 = function04;
                                jVar4 = jVar8;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.b00
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i00.D(closedFloatingPointRange, function1, g0Var3, z12, closedFloatingPointRange3, function03, jyVar2, jVar4, jVar5, function34, function35, function36, i29, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i27 |= androidx.media3.exoplayer.i5.R0;
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 1024;
                    if (i22 != 0) {
                    }
                    i25 = i13 & 2048;
                    if (i25 != 0) {
                    }
                    i27 = i24;
                    i28 = i13 & 4096;
                    if (i28 == 0) {
                    }
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i19 = i18;
                i20 = i13 & 512;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 1024;
                if (i22 != 0) {
                }
                i25 = i13 & 2048;
                if (i25 != 0) {
                }
                i27 = i24;
                i28 = i13 & 4096;
                if (i28 == 0) {
                }
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i11 & 24576) == 0) {
            }
            i16 = i13 & 32;
            if (i16 != 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            i17 = i13 & 128;
            if (i17 != 0) {
            }
            i18 = i13 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i13 & 512;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 1024;
            if (i22 != 0) {
            }
            i25 = i13 & 2048;
            if (i25 != 0) {
            }
            i27 = i24;
            i28 = i13 & 4096;
            if (i28 == 0) {
            }
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        z11 = z10;
        if ((i11 & 24576) == 0) {
        }
        i16 = i13 & 32;
        if (i16 != 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        i17 = i13 & 128;
        if (i17 != 0) {
        }
        i18 = i13 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i13 & 512;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 1024;
        if (i22 != 0) {
        }
        i25 = i13 & 2048;
        if (i25 != 0) {
        }
        i27 = i24;
        i28 = i13 & 4096;
        if (i28 == 0) {
        }
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i27 & org.objectweb.asm.w.H2) != 146, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final s00 A0(final float f10, @androidx.annotation.g0(from = 0) final int i10, @qd.m final Function0<Unit> function0, @qd.m final ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            function0 = null;
        }
        if ((i12 & 8) != 0) {
            closedFloatingPointRange = RangesKt.e(0.0f, 1.0f);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1193499219, i11, -1, "androidx.compose.material3.rememberSliderState (Slider.kt:2911)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<s00, ?> d0VarC = s00.f26917u.c(function0, closedFloatingPointRange);
        boolean z10 = true;
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && h0Var.R(f10)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i10)) || (i11 & 48) == 32) | ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(function0)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((i11 & 7168) ^ 3072) <= 2048 || !h0Var.M(closedFloatingPointRange)) && (i11 & 3072) != 2048) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.uz
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i00.t(f10, i10, function0, closedFloatingPointRange);
                }
            };
            h0Var.h0(objR0);
        }
        s00 s00Var = (s00) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s00Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, ClosedFloatingPointRange closedFloatingPointRange2, int i10, Function0 function0, jy jyVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        z(closedFloatingPointRange, function1, g0Var, z10, closedFloatingPointRange2, i10, function0, jyVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    private static final s00 B0(float f10, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        return new s00(f10, i10, function0, closedFloatingPointRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function1 function1, o00 o00Var) {
        function1.invoke(RangesKt.e(o00.j(o00Var.m()), o00.g(o00Var.m())));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C0(float f10, float f11, float f12, float f13, float f14) {
        return androidx.compose.ui.util.f.r(f13, f14, k0(f10, f11, f12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, ClosedFloatingPointRange closedFloatingPointRange2, Function0 function0, jy jyVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, Function3 function3, Function3 function32, Function3 function33, int i10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        A(closedFloatingPointRange, function1, g0Var, z10, closedFloatingPointRange2, function0, jyVar, jVar, jVar2, function3, function32, function33, i10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long D0(boolean z10, float f10, float f11, long j10, float f12, float f13) {
        float fC0 = C0(f10, f11, o00.j(j10), f12, f13);
        float fC02 = C0(f10, f11, o00.g(j10), f12, f13);
        if (z10) {
            if (fC0 > fC02) {
                fC0 = fC02;
            }
            return U(fC0, fC02);
        }
        if (fC02 < fC0) {
            fC02 = fC0;
        }
        return U(fC0, fC02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(ct ctVar, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, Function3 function3, Function3 function32, Function3 function33, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(ctVar, g0Var, z10, jyVar, jVar, jVar2, function3, function32, function33, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 E0(androidx.compose.ui.g0 g0Var, boolean z10, int i10, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f10, boolean z11, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
        if (i10 >= 0) {
            return androidx.compose.ui.input.key.g.a(g0Var, new x(z10, function1, closedFloatingPointRange, i10, z11, f10, function0));
        }
        throw new IllegalArgumentException("steps should be >= 0");
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void F(final androidx.compose.ui.g0 g0Var, final ct ctVar, final boolean z10, final androidx.compose.foundation.interaction.j jVar, final androidx.compose.foundation.interaction.j jVar2, final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.ui.g0 g0Var2;
        int i11;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function33;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-287468326);
        if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i11 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(ctVar) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(jVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(jVar2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function3) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function32) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.t0(function35) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((4793491 & i11) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-287468326, i11, -1, "androidx.compose.material3.RangeSliderImpl (Slider.kt:970)");
            }
            ctVar.R(h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl);
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarU0 = u0(aVar, ctVar, jVar, jVar2, z10);
            final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33548l, h0VarA0, 0);
            final String strB2 = androidx.compose.material3.internal.m3.b(i0.c.f33547k, h0VarA0, 0);
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.s(xi.j(g0Var2), f22654b, f22653a, 0.0f, 0.0f, 12, null).w3(g0VarU0);
            boolean zT0 = h0VarA0.t0(ctVar);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new k(ctVar);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            int i12 = i11;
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
            androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.u9.J(androidx.compose.ui.layout.n0.b(aVar, xs.STARTTHUMB), null, false, 3, null);
            boolean zT02 = h0VarA0.t0(ctVar);
            Object objR02 = h0VarA0.r0();
            if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.nz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i00.G(ctVar, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarV0 = v0(androidx.compose.ui.layout.h2.a(g0VarJ, (Function1) objR02), ctVar, z10);
            boolean zM = h0VarA0.M(strB);
            Object objR03 = h0VarA0.r0();
            if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.oz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i00.k(strB, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.b3.b(androidx.compose.ui.semantics.y.e(g0VarV0, true, (Function1) objR03), z10, jVar);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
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
            int i13 = (i12 >> 3) & 14;
            function3.r(ctVar, h0VarA0, Integer.valueOf(((i12 >> 12) & org.objectweb.asm.w.Y1) | i13));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarJ2 = androidx.compose.foundation.layout.u9.J(androidx.compose.ui.layout.n0.b(aVar, xs.ENDTHUMB), null, false, 3, null);
            boolean zT03 = h0VarA0.t0(ctVar);
            Object objR04 = h0VarA0.r0();
            if (zT03 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material3.pz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i00.I(ctVar, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarR0 = r0(androidx.compose.ui.layout.h2.a(g0VarJ2, (Function1) objR04), ctVar, z10);
            boolean zM2 = h0VarA0.M(strB2);
            Object objR05 = h0VarA0.r0();
            if (zM2 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                objR05 = new Function1() { // from class: androidx.compose.material3.qz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i00.l(strB2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR05);
            }
            androidx.compose.ui.g0 g0VarB2 = androidx.compose.foundation.b3.b(androidx.compose.ui.semantics.y.e(g0VarR0, true, (Function1) objR05), z10, jVar2);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB2);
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
            function34 = function32;
            function34.r(ctVar, h0VarA0, Integer.valueOf(((i12 >> 15) & org.objectweb.asm.w.Y1) | i13));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarB3 = androidx.compose.ui.layout.n0.b(aVar, xs.TRACK);
            androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, g0VarB3);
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
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar2.g());
            function35 = function33;
            function35.r(ctVar, h0VarA0, Integer.valueOf(((i12 >> 18) & org.objectweb.asm.w.Y1) | i13));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function34 = function32;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36 = function34;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i00.K(g0Var, ctVar, z10, jVar, jVar2, function3, function36, function35, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final androidx.compose.ui.g0 F0(androidx.compose.ui.g0 g0Var, final s00 s00Var, final boolean z10) {
        return androidx.compose.foundation.w5.d(androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material3.kz
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i00.G0(z10, s00Var, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null).w3(s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical ? androidx.compose.material3.internal.o.p() : androidx.compose.material3.internal.o.o()), s00Var.x(), RangesKt.e(s00Var.y().B().floatValue(), s00Var.y().e().floatValue()), s00Var.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(ct ctVar, androidx.compose.ui.unit.v vVar) {
        ctVar.T((int) (vVar.q() >> 32));
        ctVar.S((int) (vVar.q() & 4294967295L));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(boolean z10, final s00 s00Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (!z10) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        androidx.compose.ui.semantics.h0.b2(k0Var, l0(s00Var.x()));
        androidx.compose.ui.semantics.h0.S1(k0Var, null, new Function1() { // from class: androidx.compose.material3.f00
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i00.H0(s00Var, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final Unit H(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H0(s00 s00Var, float f10) {
        int iR;
        float fH = RangesKt.H(f10, s00Var.y().B().floatValue(), s00Var.y().e().floatValue());
        if (s00Var.r() > 0 && (iR = s00Var.r() + 1) >= 0) {
            float fAbs = fH;
            float f11 = fAbs;
            int i10 = 0;
            while (true) {
                float fR = androidx.compose.ui.util.f.r(s00Var.y().B().floatValue(), s00Var.y().e().floatValue(), i10 / (s00Var.r() + 1));
                float f12 = fR - fH;
                if (Math.abs(f12) <= fAbs) {
                    fAbs = Math.abs(f12);
                    f11 = fR;
                }
                if (i10 == iR) {
                    break;
                }
                i10++;
            }
            fH = f11;
        }
        if (fH == s00Var.x()) {
            return false;
        }
        if (fH != s00Var.x()) {
            if (s00Var.l() != null) {
                Function1<Float, Unit> function1L = s00Var.l();
                if (function1L != null) {
                    function1L.invoke(Float.valueOf(fH));
                }
            } else {
                s00Var.S(fH);
            }
        }
        Function0<Unit> function0M = s00Var.m();
        if (function0M != null) {
            function0M.invoke();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(ct ctVar, androidx.compose.ui.unit.v vVar) {
        ctVar.K((int) (vVar.q() >> 32));
        ctVar.J((int) (vVar.q() & 4294967295L));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    private static final androidx.compose.ui.g0 I0(androidx.compose.ui.g0 g0Var, s00 s00Var, androidx.compose.foundation.interaction.j jVar, boolean z10) {
        return z10 ? androidx.compose.ui.input.pointer.a1.f(g0Var, s00Var, jVar, new y(s00Var)) : g0Var;
    }

    private static final Unit J(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float J0(float f10, float[] fArr, float f11, float f12) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f13 = fArr[0];
            int iLe = ArraysKt.Le(fArr);
            if (iLe == 0) {
                fValueOf = Float.valueOf(f13);
            } else {
                float fAbs = Math.abs(androidx.compose.ui.util.f.r(f11, f12, f13) - f10);
                int i10 = 1;
                if (1 <= iLe) {
                    while (true) {
                        float f14 = fArr[i10];
                        float fAbs2 = Math.abs(androidx.compose.ui.util.f.r(f11, f12, f14) - f10);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f13 = f14;
                            fAbs = fAbs2;
                        }
                        if (i10 == iLe) {
                            break;
                        }
                        i10++;
                    }
                }
                fValueOf = Float.valueOf(f13);
            }
        }
        return fValueOf != null ? androidx.compose.ui.util.f.r(f11, f12, fValueOf.floatValue()) : f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.g0 g0Var, ct ctVar, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, Function3 function3, Function3 function32, Function3 function33, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        F(g0Var, ctVar, z10, jVar, jVar2, function3, function32, function33, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] K0(int i10) {
        if (i10 == 0) {
            return new float[0];
        }
        int i11 = i10 + 2;
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[i12] = i12 / (i10 + 1);
        }
        return fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(final float f10, @qd.l final Function1<? super Float, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function0<Unit> function0, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @androidx.annotation.g0(from = 0) int i10, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z11;
        int i16;
        Function0<Unit> function02;
        jy jyVarI0;
        int i17;
        androidx.compose.foundation.interaction.j jVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        androidx.compose.runtime.h0 h0Var2;
        final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        final boolean z12;
        final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.runtime.o7 o7VarC0;
        int i26;
        boolean z13;
        int i27;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E2;
        int i28;
        int i29;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(985901935);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = (h0VarA0.R(f10) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i30 = i13 & 4;
        if (i30 != 0) {
            i14 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    i14 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 != 0) {
                    i14 |= 24576;
                } else {
                    if ((i11 & 24576) == 0) {
                        function02 = function0;
                        i14 |= h0VarA0.t0(function02) ? 16384 : 8192;
                    }
                    if ((196608 & i11) != 0) {
                        if ((i13 & 32) == 0) {
                            jyVarI0 = jyVar;
                            int i31 = h0VarA0.M(jyVarI0) ? 131072 : 65536;
                            i14 |= i31;
                        } else {
                            jyVarI0 = jyVar;
                        }
                        i14 |= i31;
                    } else {
                        jyVarI0 = jyVar;
                    }
                    i17 = i13 & 64;
                    if (i17 == 0) {
                        i14 |= 1572864;
                        jVar2 = jVar;
                    } else {
                        jVar2 = jVar;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                        }
                    }
                    i18 = i13 & 128;
                    if (i18 == 0) {
                        i14 |= 12582912;
                        i19 = i10;
                    } else {
                        i19 = i10;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.T(i19) ? 8388608 : 4194304;
                        }
                    }
                    i20 = i13 & 256;
                    if (i20 == 0) {
                        i14 |= 100663296;
                    } else {
                        if ((i11 & 100663296) == 0) {
                            i21 = i20;
                            i14 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i22 = i13 & 512;
                        if (i22 == 0) {
                            if ((i11 & 805306368) == 0) {
                                i23 = i22;
                                i14 |= h0VarA0.t0(function32) ? 536870912 : 268435456;
                            }
                            if ((i12 & 6) != 0) {
                                i24 = i12 | (((i13 & 1024) == 0 && h0VarA0.M(closedFloatingPointRange)) ? 4 : 2);
                            } else {
                                i24 = i12;
                            }
                            i25 = i14;
                            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function3E = function3;
                                closedFloatingPointRange2 = closedFloatingPointRange;
                                z12 = z11;
                                function33 = function32;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i30 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i15 != 0) {
                                        z11 = true;
                                    }
                                    if (i16 != 0) {
                                        function02 = null;
                                    }
                                    if ((i13 & 32) != 0) {
                                        i26 = i25 & (-458753);
                                        jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                    } else {
                                        i26 = i25;
                                    }
                                    if (i17 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar2 = (androidx.compose.foundation.interaction.j) objR0;
                                    }
                                    if (i18 != 0) {
                                        i19 = 0;
                                    }
                                    if (i21 != 0) {
                                        z13 = true;
                                        function3E = androidx.compose.runtime.internal.a0.e(-1689130945, true, new p(jVar2, jyVarI0, z11), h0VarA0, 54);
                                    } else {
                                        z13 = true;
                                        function3E = function3;
                                    }
                                    if (i23 != 0) {
                                        i27 = i19;
                                        function3E2 = androidx.compose.runtime.internal.a0.e(-294493388, z13, new q(z11, jyVarI0), h0VarA0, 54);
                                    } else {
                                        i27 = i19;
                                        function3E2 = function32;
                                    }
                                    if ((i13 & 1024) != 0) {
                                        i28 = i26;
                                        i29 = i24 & (-15);
                                        closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                                        i19 = i27;
                                    } else {
                                        i19 = i27;
                                        i28 = i26;
                                        i29 = i24;
                                        closedFloatingPointRangeE = closedFloatingPointRange;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i13 & 32) != 0) {
                                        i25 &= -458753;
                                    }
                                    if ((i13 & 1024) != 0) {
                                        i24 &= -15;
                                    }
                                    function3E = function3;
                                    function3E2 = function32;
                                    closedFloatingPointRangeE = closedFloatingPointRange;
                                    i29 = i24;
                                    i28 = i25;
                                }
                                h0VarA0.i0();
                                Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34 = function3E2;
                                if (androidx.compose.runtime.j0.G()) {
                                    jVar3 = jVar2;
                                    androidx.compose.runtime.j0.Q(985901935, i28, i29, "androidx.compose.material3.Slider (Slider.kt:292)");
                                } else {
                                    jVar3 = jVar2;
                                }
                                boolean z14 = ((29360128 & i28) == 8388608) | ((((i29 & 14) ^ 6) > 4 && h0VarA0.M(closedFloatingPointRangeE)) || (i29 & 6) == 4);
                                Object objR02 = h0VarA0.r0();
                                if (z14 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new s00(f10, i19, function02, closedFloatingPointRangeE);
                                    h0VarA0.h0(objR02);
                                }
                                s00 s00Var = (s00) objR02;
                                s00Var.H(function02);
                                s00Var.G(function1);
                                s00Var.S(f10);
                                int i32 = ((i28 >> 3) & 1008) | ((i28 >> 6) & 57344);
                                int i33 = i28 >> 9;
                                N(s00Var, g0Var2, z11, null, jVar3, function3E, function34, h0VarA0, i32 | (458752 & i33) | (i33 & 3670016), 8);
                                jVar2 = jVar3;
                                h0Var2 = h0VarA0;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                closedFloatingPointRange2 = closedFloatingPointRangeE;
                                z12 = z11;
                                function33 = function34;
                            }
                            final androidx.compose.foundation.interaction.j jVar4 = jVar2;
                            final androidx.compose.ui.g0 g0Var3 = g0Var2;
                            final jy jyVar2 = jyVarI0;
                            final int i34 = i19;
                            final Function0<Unit> function03 = function02;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vz
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i00.P(f10, function1, g0Var3, z12, function03, jyVar2, jVar4, i34, function3E, function33, closedFloatingPointRange2, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= 805306368;
                        i23 = i22;
                        if ((i12 & 6) != 0) {
                        }
                        i25 = i14;
                        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
                        }
                        final androidx.compose.foundation.interaction.j jVar42 = jVar2;
                        final androidx.compose.ui.g0 g0Var32 = g0Var2;
                        final jy jyVar22 = jyVarI0;
                        final int i342 = i19;
                        final Function0 function032 = function02;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i21 = i20;
                    i22 = i13 & 512;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    if ((i12 & 6) != 0) {
                    }
                    i25 = i14;
                    if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
                    }
                    final androidx.compose.foundation.interaction.j jVar422 = jVar2;
                    final androidx.compose.ui.g0 g0Var322 = g0Var2;
                    final jy jyVar222 = jyVarI0;
                    final int i3422 = i19;
                    final Function0 function0322 = function02;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function02 = function0;
                if ((196608 & i11) != 0) {
                }
                i17 = i13 & 64;
                if (i17 == 0) {
                }
                i18 = i13 & 128;
                if (i18 == 0) {
                }
                i20 = i13 & 256;
                if (i20 == 0) {
                }
                i21 = i20;
                i22 = i13 & 512;
                if (i22 == 0) {
                }
                i23 = i22;
                if ((i12 & 6) != 0) {
                }
                i25 = i14;
                if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
                }
                final androidx.compose.foundation.interaction.j jVar4222 = jVar2;
                final androidx.compose.ui.g0 g0Var3222 = g0Var2;
                final jy jyVar2222 = jyVarI0;
                final int i34222 = i19;
                final Function0 function03222 = function02;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i16 = i13 & 16;
            if (i16 != 0) {
            }
            function02 = function0;
            if ((196608 & i11) != 0) {
            }
            i17 = i13 & 64;
            if (i17 == 0) {
            }
            i18 = i13 & 128;
            if (i18 == 0) {
            }
            i20 = i13 & 256;
            if (i20 == 0) {
            }
            i21 = i20;
            i22 = i13 & 512;
            if (i22 == 0) {
            }
            i23 = i22;
            if ((i12 & 6) != 0) {
            }
            i25 = i14;
            if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
            }
            final androidx.compose.foundation.interaction.j jVar42222 = jVar2;
            final androidx.compose.ui.g0 g0Var32222 = g0Var2;
            final jy jyVar22222 = jyVarI0;
            final int i342222 = i19;
            final Function0 function032222 = function02;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        z11 = z10;
        i16 = i13 & 16;
        if (i16 != 0) {
        }
        function02 = function0;
        if ((196608 & i11) != 0) {
        }
        i17 = i13 & 64;
        if (i17 == 0) {
        }
        i18 = i13 & 128;
        if (i18 == 0) {
        }
        i20 = i13 & 256;
        if (i20 == 0) {
        }
        i21 = i20;
        i22 = i13 & 512;
        if (i22 == 0) {
        }
        i23 = i22;
        if ((i12 & 6) != 0) {
        }
        i25 = i14;
        if (h0VarA0.r((i14 & 306783379) == 306783378 || (i24 & 3) != 2, i25 & 1)) {
        }
        final androidx.compose.foundation.interaction.j jVar422222 = jVar2;
        final androidx.compose.ui.g0 g0Var322222 = g0Var2;
        final jy jyVar222222 = jyVarI0;
        final int i3422222 = i19;
        final Function0 function0322222 = function02;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f6  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(final float f10, @qd.l final Function1<? super Float, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        float f11;
        int i13;
        Function1<? super Float, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        int i15;
        int i16;
        int i17;
        Function0<Unit> function02;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final jy jyVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        final int i21;
        final Function0<Unit> function03;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i22;
        jy jyVarI0;
        int i23;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0Var4;
        ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        int i24;
        Function0<Unit> function04;
        int i25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-202044027);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            f11 = f10;
        } else {
            f11 = f10;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.R(f11) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i26 = i12 & 4;
        if (i26 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        closedFloatingPointRangeE = closedFloatingPointRange;
                        int i27 = h0VarA0.M(closedFloatingPointRangeE) ? 16384 : 8192;
                        i13 |= i27;
                    } else {
                        closedFloatingPointRangeE = closedFloatingPointRange;
                    }
                    i13 |= i27;
                } else {
                    closedFloatingPointRangeE = closedFloatingPointRange;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                    } else {
                        if ((1572864 & i11) == 0) {
                            function02 = function0;
                            i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
                        }
                        if ((i11 & 12582912) == 0) {
                            i13 |= ((i12 & 128) == 0 && h0VarA0.M(jyVar)) ? 8388608 : 4194304;
                        }
                        i18 = i12 & 256;
                        if (i18 == 0) {
                            if ((i11 & 100663296) == 0) {
                                i19 = i18;
                                i13 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i20 = i13;
                            if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                jyVar2 = jyVar;
                                g0Var3 = g0Var2;
                                z12 = z11;
                                closedFloatingPointRange2 = closedFloatingPointRangeE;
                                i21 = i16;
                                function03 = function02;
                                jVar2 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i26 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i14 != 0) {
                                        z11 = true;
                                    }
                                    if ((i12 & 16) != 0) {
                                        i22 = i20 & (-57345);
                                        closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                                    } else {
                                        i22 = i20;
                                    }
                                    if (i15 != 0) {
                                        i16 = 0;
                                    }
                                    if (i17 != 0) {
                                        function02 = null;
                                    }
                                    if ((i12 & 128) != 0) {
                                        jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                        i23 = (-29360129) & i22;
                                    } else {
                                        jyVarI0 = jyVar;
                                        i23 = i22;
                                    }
                                    if (i19 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        jVar3 = jVar;
                                    }
                                    g0Var4 = g0Var2;
                                    closedFloatingPointRange3 = closedFloatingPointRangeE;
                                    i24 = i16;
                                    function04 = function02;
                                    i25 = -202044027;
                                } else {
                                    h0VarA0.E();
                                    int i28 = (i12 & 16) != 0 ? i20 & (-57345) : i20;
                                    if ((i12 & 128) != 0) {
                                        i28 &= -29360129;
                                    }
                                    jVar3 = jVar;
                                    i23 = i28;
                                    g0Var4 = g0Var2;
                                    closedFloatingPointRange3 = closedFloatingPointRangeE;
                                    i24 = i16;
                                    function04 = function02;
                                    i25 = -202044027;
                                    jyVarI0 = jyVar;
                                }
                                boolean z13 = z11;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(i25, i23, -1, "androidx.compose.material3.Slider (Slider.kt:191)");
                                }
                                int i29 = i23 >> 6;
                                jy jyVar3 = jyVarI0;
                                h0Var2 = h0VarA0;
                                androidx.compose.foundation.interaction.j jVar4 = jVar3;
                                L(f11, function12, g0Var4, z13, function04, jyVar3, jVar4, i24, androidx.compose.runtime.internal.a0.e(308249025, true, new n(jVar3, jyVarI0, z13), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(-1843234110, true, new o(z13, jyVarI0), h0VarA0, 54), closedFloatingPointRange3, h0Var2, (i23 & 14) | 905969664 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | (i23 & 7168) | (57344 & i29) | (458752 & i29) | (i29 & 3670016) | ((i23 << 6) & 29360128), (i23 >> 12) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                z12 = z13;
                                function03 = function04;
                                jyVar2 = jyVar3;
                                jVar2 = jVar4;
                                i21 = i24;
                                closedFloatingPointRange2 = closedFloatingPointRange3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.sz
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i00.O(f10, function1, g0Var3, z12, closedFloatingPointRange2, i21, function03, jyVar2, jVar2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 100663296;
                        i19 = i18;
                        i20 = i13;
                        if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function02 = function0;
                    if ((i11 & 12582912) == 0) {
                    }
                    i18 = i12 & 256;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    i20 = i13;
                    if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i16 = i10;
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                function02 = function0;
                if ((i11 & 12582912) == 0) {
                }
                i18 = i12 & 256;
                if (i18 == 0) {
                }
                i19 = i18;
                i20 = i13;
                if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i10;
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            function02 = function0;
            if ((i11 & 12582912) == 0) {
            }
            i18 = i12 & 256;
            if (i18 == 0) {
            }
            i19 = i18;
            i20 = i13;
            if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i10;
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        function02 = function0;
        if ((i11 & 12582912) == 0) {
        }
        i18 = i12 & 256;
        if (i18 == 0) {
        }
        i19 = i18;
        i20 = i13;
        if (h0VarA0.r((i13 & 38347923) == 38347922, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(@qd.l final s00 s00Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        s00 s00Var2;
        int i12;
        int i13;
        boolean z11;
        jy jyVarI0;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        int i15;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        int i16;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E2;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z12;
        final jy jyVar2;
        final androidx.compose.foundation.interaction.j jVar3;
        final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(409861960);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            s00Var2 = s00Var;
        } else {
            s00Var2 = s00Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(s00Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVarI0 = jyVar;
                        int i18 = h0VarA0.M(jyVarI0) ? 2048 : 1024;
                        i12 |= i18;
                    } else {
                        jyVarI0 = jyVar;
                    }
                    i12 |= i18;
                } else {
                    jyVarI0 = jyVar;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            function3E = function3;
                            i12 |= h0VarA0.t0(function3E) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 == 0) {
                            if ((1572864 & i10) == 0) {
                                function3E2 = function32;
                                i12 |= h0VarA0.t0(function3E2) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                                h0VarA0.E();
                                g0Var2 = g0Var;
                                z12 = z11;
                                jyVar2 = jyVarI0;
                                jVar3 = jVar2;
                                function33 = function3E;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                        jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                    }
                                    if (i14 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar2 = (androidx.compose.foundation.interaction.j) objR0;
                                    }
                                    if (i15 != 0) {
                                        function3E = androidx.compose.runtime.internal.a0.e(-2100927368, true, new l(jVar2, jyVarI0, z11), h0VarA0, 54);
                                    }
                                    if (i16 != 0) {
                                        function3E2 = androidx.compose.runtime.internal.a0.e(-81224541, true, new m(z11, jyVarI0), h0VarA0, 54);
                                    }
                                    z13 = z11;
                                    function34 = function3E;
                                    jVar4 = jVar2;
                                    g0Var3 = g0Var4;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 8) != 0) {
                                        i12 &= -7169;
                                    }
                                    z13 = z11;
                                    function34 = function3E;
                                    jVar4 = jVar2;
                                    g0Var3 = g0Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(409861960, i12, -1, "androidx.compose.material3.Slider (Slider.kt:371)");
                                }
                                if (s00Var2.r() < 0) {
                                    throw new IllegalArgumentException("steps should be >= 0");
                                }
                                int i19 = i12 >> 3;
                                R(g0Var3, s00Var2, z13, jVar4, function34, function3E2, h0VarA0, (i12 & 896) | (i19 & 14) | ((i12 << 3) & org.objectweb.asm.w.Y1) | (i19 & 7168) | (57344 & i19) | (i19 & org.objectweb.asm.w.f117652d));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                jyVar2 = jyVarI0;
                                g0Var2 = g0Var3;
                                z12 = z13;
                                jVar3 = jVar4;
                                function33 = function34;
                            }
                            final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function3E2;
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h00
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i00.Q(s00Var, g0Var2, z12, jyVar2, jVar3, function33, function35, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 1572864;
                        function3E2 = function32;
                        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        }
                        final Function3 function352 = function3E2;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    function3E = function3;
                    i16 = i11 & 64;
                    if (i16 == 0) {
                    }
                    function3E2 = function32;
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                    }
                    final Function3 function3522 = function3E2;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                jVar2 = jVar;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                function3E = function3;
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                function3E2 = function32;
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                final Function3 function35222 = function3E2;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            jVar2 = jVar;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            function3E = function3;
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            function3E2 = function32;
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            final Function3 function352222 = function3E2;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        jVar2 = jVar;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        function3E = function3;
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        function3E2 = function32;
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        final Function3 function3522222 = function3E2;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(float f10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, ClosedFloatingPointRange closedFloatingPointRange, int i10, Function0 function0, jy jyVar, androidx.compose.foundation.interaction.j jVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        M(f10, function1, g0Var, z10, closedFloatingPointRange, i10, function0, jyVar, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(float f10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, Function0 function0, jy jyVar, androidx.compose.foundation.interaction.j jVar, int i10, Function3 function3, Function3 function32, ClosedFloatingPointRange closedFloatingPointRange, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        L(f10, function1, g0Var, z10, function0, jyVar, jVar, i10, function3, function32, closedFloatingPointRange, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(s00 s00Var, androidx.compose.ui.g0 g0Var, boolean z10, jy jyVar, androidx.compose.foundation.interaction.j jVar, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        N(s00Var, g0Var, z10, jyVar, jVar, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void R(final androidx.compose.ui.g0 g0Var, s00 s00Var, final boolean z10, androidx.compose.foundation.interaction.j jVar, final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final s00 s00Var2;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(898172835);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(s00Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(jVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function3) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function32) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(898172835, i11, -1, "androidx.compose.material3.SliderImpl (Slider.kt:750)");
            }
            s00Var.M(h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl);
            boolean z11 = (s00Var.n() == androidx.compose.foundation.gestures.u3.Horizontal && s00Var.B()) || (s00Var.n() == androidx.compose.foundation.gestures.u3.Vertical && s00Var.q());
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarI0 = I0(aVar, s00Var, jVar, z10);
            int i12 = i11;
            androidx.compose.foundation.gestures.u3 u3VarN = s00Var.n();
            boolean z12 = z11;
            boolean zA = s00Var.A();
            boolean zT0 = h0VarA0.t0(s00Var);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new s(s00Var, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarG = androidx.compose.foundation.gestures.u2.g(aVar, s00Var, u3VarN, z10, jVar, zA, null, (Function3) objR0, z12, 32, null);
            jVar2 = jVar;
            s00Var2 = s00Var;
            androidx.compose.foundation.gestures.u3 u3VarN2 = s00Var2.n();
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
            androidx.compose.ui.g0 g0VarF = u3VarN2 == u3Var ? androidx.compose.foundation.layout.u9.F(androidx.compose.ui.layout.n0.b(aVar, ky.THUMB), null, false, 3, null) : androidx.compose.foundation.layout.u9.J(androidx.compose.ui.layout.n0.b(aVar, ky.THUMB), null, false, 3, null);
            androidx.compose.ui.g0 g0VarW3 = E0(androidx.compose.foundation.b3.b(F0(androidx.compose.foundation.layout.u9.s(xi.j(g0Var), s00Var2.n() == u3Var ? f22653a : f22654b, s00Var2.n() == u3Var ? f22654b : f22653a, 0.0f, 0.0f, 12, null), s00Var2, z10), z10, jVar2), z10, s00Var2.r(), s00Var2.y(), s00Var2.x(), z12, s00Var2.l(), s00Var2.m()).w3(g0VarI0).w3(g0VarG);
            boolean zT02 = h0VarA0.t0(s00Var2);
            Object objR02 = h0VarA0.r0();
            if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new r(s00Var2);
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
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
            boolean zT03 = h0VarA0.t0(s00Var2);
            Object objR03 = h0VarA0.r0();
            if (zT03 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.yz
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i00.S(s00Var2, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.h2.a(g0VarF, (Function1) objR03);
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarA);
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
            int i13 = (i12 >> 3) & 14;
            function3.r(s00Var2, h0VarA0, Integer.valueOf(((i12 >> 9) & org.objectweb.asm.w.Y1) | i13));
            h0VarA0.y();
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, ky.TRACK);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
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
            function32.r(s00Var2, h0VarA0, Integer.valueOf(i13 | ((i12 >> 12) & org.objectweb.asm.w.Y1)));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            s00Var2 = s00Var;
            jVar2 = jVar;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final s00 s00Var3 = s00Var2;
            final androidx.compose.foundation.interaction.j jVar3 = jVar2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i00.T(g0Var, s00Var3, z10, jVar3, function3, function32, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(s00 s00Var, androidx.compose.ui.unit.v vVar) {
        s00Var.P((int) (vVar.q() >> 32));
        s00Var.O((int) (vVar.q() & 4294967295L));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.ui.g0 g0Var, s00 s00Var, boolean z10, androidx.compose.foundation.interaction.j jVar, Function3 function3, Function3 function32, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        R(g0Var, s00Var, z10, jVar, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.a9
    public static final long U(float f10, float f11) {
        if ((Float.isNaN(f10) && Float.isNaN(f11)) || f10 <= f11) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
            o00.c(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }
        throw new IllegalArgumentException(("start(" + f10 + ") must be <= endInclusive(" + f11 + ')').toString());
    }

    @androidx.compose.runtime.a9
    public static final long V(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        float fFloatValue = closedFloatingPointRange.B().floatValue();
        float fFloatValue2 = closedFloatingPointRange.e().floatValue();
        if ((Float.isNaN(fFloatValue) && Float.isNaN(fFloatValue2)) || fFloatValue <= fFloatValue2) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L);
            o00.c(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }
        throw new IllegalArgumentException(("ClosedFloatingPointRange<Float>.start(" + fFloatValue + ") must be <= ClosedFloatingPoint.endInclusive(" + fFloatValue2 + ')').toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void W(@qd.l final s00 s00Var, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        jy jyVarI0;
        int i15;
        androidx.compose.foundation.interaction.j jVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final boolean z14;
        final Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.runtime.o7 o7VarC0;
        int i20;
        boolean z15;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1841025790);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(s00Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z12 = z10;
                    i12 |= h0VarA0.P(z12) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        i12 |= h0VarA0.P(z13) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            jyVarI0 = jyVar;
                            int i22 = h0VarA0.M(jyVarI0) ? 16384 : 8192;
                            i12 |= i22;
                        } else {
                            jyVarI0 = jyVar;
                        }
                        i12 |= i22;
                    } else {
                        jyVarI0 = jyVar;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            jVar2 = jVar;
                            i12 |= h0VarA0.M(jVar2) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        i17 = i11 & 128;
                        if (i17 == 0) {
                            if ((i10 & 12582912) == 0) {
                                i18 = i17;
                                i12 |= h0VarA0.t0(function32) ? 8388608 : 4194304;
                            }
                            i19 = i12;
                            if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                function33 = function32;
                                z14 = z12;
                                function34 = function3;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i21 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        z12 = true;
                                    }
                                    if (i14 != 0) {
                                        z13 = false;
                                    }
                                    if ((i11 & 16) != 0) {
                                        i20 = i19 & (-57345);
                                        jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                    } else {
                                        i20 = i19;
                                    }
                                    if (i15 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar2 = (androidx.compose.foundation.interaction.j) objR0;
                                    }
                                    if (i16 != 0) {
                                        z15 = true;
                                        function3E = androidx.compose.runtime.internal.a0.e(1896624690, true, new t(jVar2, jyVarI0, z12), h0VarA0, 54);
                                    } else {
                                        z15 = true;
                                        function3E = function3;
                                    }
                                    function3E2 = i18 != 0 ? androidx.compose.runtime.internal.a0.e(-1702448035, z15, new u(z12, jyVarI0), h0VarA0, 54) : function32;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1841025790, i20, -1, "androidx.compose.material3.VerticalSlider (Slider.kt:438)");
                                    }
                                    if (s00Var.r() < 0) {
                                        throw new IllegalArgumentException("steps should be >= 0");
                                    }
                                    s00Var.I(androidx.compose.foundation.gestures.u3.Vertical);
                                    s00Var.L(z13);
                                    int i23 = i20 >> 6;
                                    Function3<? super s00, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function3E2;
                                    R(g0Var2, s00Var, z12, jVar2, function3E, function35, h0VarA0, (i23 & org.objectweb.asm.w.f117652d) | (i23 & 7168) | ((i20 >> 3) & 14) | ((i20 << 3) & org.objectweb.asm.w.Y1) | (i20 & 896) | (57344 & i23));
                                    h0Var2 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function33 = function35;
                                    z14 = z12;
                                    function34 = function3E;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 16) != 0) {
                                        function3E = function3;
                                        i20 = i19 & (-57345);
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        if (s00Var.r() < 0) {
                                        }
                                    } else {
                                        function3E = function3;
                                        function3E2 = function32;
                                        i20 = i19;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        if (s00Var.r() < 0) {
                                        }
                                    }
                                }
                            }
                            final androidx.compose.ui.g0 g0Var3 = g0Var2;
                            final boolean z16 = z13;
                            final jy jyVar2 = jyVarI0;
                            final androidx.compose.foundation.interaction.j jVar3 = jVar2;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wz
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return i00.X(s00Var, g0Var3, z14, z16, jyVar2, jVar3, function34, function33, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i18 = i17;
                        i19 = i12;
                        if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
                        }
                        final androidx.compose.ui.g0 g0Var32 = g0Var2;
                        final boolean z162 = z13;
                        final jy jyVar22 = jyVarI0;
                        final androidx.compose.foundation.interaction.j jVar32 = jVar2;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    jVar2 = jVar;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    i17 = i11 & 128;
                    if (i17 == 0) {
                    }
                    i18 = i17;
                    i19 = i12;
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var322 = g0Var2;
                    final boolean z1622 = z13;
                    final jy jyVar222 = jyVarI0;
                    final androidx.compose.foundation.interaction.j jVar322 = jVar2;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z13 = z11;
                if ((i10 & 24576) != 0) {
                }
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                jVar2 = jVar;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                i17 = i11 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i12;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var3222 = g0Var2;
                final boolean z16222 = z13;
                final jy jyVar2222 = jyVarI0;
                final androidx.compose.foundation.interaction.j jVar3222 = jVar2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z10;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z13 = z11;
            if ((i10 & 24576) != 0) {
            }
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            jVar2 = jVar;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            i17 = i11 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var32222 = g0Var2;
            final boolean z162222 = z13;
            final jy jyVar22222 = jyVarI0;
            final androidx.compose.foundation.interaction.j jVar32222 = jVar2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z12 = z10;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z13 = z11;
        if ((i10 & 24576) != 0) {
        }
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        jVar2 = jVar;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i19 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var322222 = g0Var2;
        final boolean z1622222 = z13;
        final jy jyVar222222 = jyVarI0;
        final androidx.compose.foundation.interaction.j jVar322222 = jVar2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(s00 s00Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, jy jyVar, androidx.compose.foundation.interaction.j jVar, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        W(s00Var, g0Var, z10, z11, jyVar, jVar, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static ct e(float f10, float f11, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        return new ct(f10, f11, i10, function0, closedFloatingPointRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i0(androidx.compose.ui.input.pointer.c cVar, long j10, int i10, Continuation<? super Pair<androidx.compose.ui.input.pointer.f0, Float>> continuation) {
        v vVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i11 = vVar.f22712c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                vVar.f22712c = i11 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        }
        v vVar2 = vVar;
        Object obj = vVar2.f22711b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = vVar2.f22712c;
        if (i12 == 0) {
            ResultKt.n(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2 function2 = new Function2() { // from class: androidx.compose.material3.mz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return i00.j0(floatRef2, (androidx.compose.ui.input.pointer.f0) obj2, ((Float) obj3).floatValue());
                }
            };
            vVar2.f22710a = floatRef2;
            vVar2.f22712c = 1;
            Object objA = androidx.compose.material3.internal.y1.a(cVar, j10, i10, function2, vVar2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objA;
            floatRef = floatRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) vVar2.f22710a;
            ResultKt.n(obj);
        }
        androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) obj;
        if (f0Var != null) {
            return new Pair(f0Var, new Float(floatRef.f108333a));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(Ref.FloatRef floatRef, androidx.compose.ui.input.pointer.f0 f0Var, float f10) {
        f0Var.a();
        floatRef.f108333a = f10;
        return Unit.f107790a;
    }

    public static Unit k(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k0(float f10, float f11, float f12) {
        float f13 = f11 - f10;
        return RangesKt.H(f13 == 0.0f ? 0.0f : (f12 - f10) / f13, 0.0f, 1.0f);
    }

    public static Unit l(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    private static final String l0(float f10) {
        return String.valueOf(MathKt.L0(f10 * 100) / 100.0f);
    }

    @qd.l
    public static final androidx.compose.ui.layout.t3 m0() {
        return f22660h;
    }

    public static final float n0() {
        return f22654b;
    }

    public static final float o0() {
        return f22653a;
    }

    public static final boolean p0(long j10) {
        o00.f25478b.getClass();
        return j10 != o00.f25479c;
    }

    @androidx.compose.runtime.a9
    public static /* synthetic */ void q0(long j10) {
    }

    private static final androidx.compose.ui.g0 r0(androidx.compose.ui.g0 g0Var, final ct ctVar, final boolean z10) {
        final ClosedFloatingPointRange closedFloatingPointRangeE = RangesKt.e(ctVar.e(), ctVar.y().e().floatValue());
        return androidx.compose.foundation.w5.d(androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material3.c00
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i00.s0(z10, ctVar, closedFloatingPointRangeE, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null).w3(androidx.compose.material3.internal.o.o()), ctVar.c(), closedFloatingPointRangeE, ctVar.i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(boolean z10, final ct ctVar, final ClosedFloatingPointRange closedFloatingPointRange, androidx.compose.ui.semantics.k0 k0Var) {
        if (!z10) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        androidx.compose.ui.semantics.h0.b2(k0Var, l0(ctVar.c()));
        androidx.compose.ui.semantics.h0.S1(k0Var, null, new Function1() { // from class: androidx.compose.material3.tz
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i00.t0(closedFloatingPointRange, ctVar, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.f107790a;
    }

    public static s00 t(float f10, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        return new s00(f10, i10, function0, closedFloatingPointRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean t0(ClosedFloatingPointRange closedFloatingPointRange, ct ctVar, float f10) {
        int i10;
        float fH = RangesKt.H(f10, ((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue());
        if (ctVar.i() > 0 && (i10 = ctVar.i() + 1) >= 0) {
            float fAbs = fH;
            float f11 = fAbs;
            int i11 = 0;
            while (true) {
                float fR = androidx.compose.ui.util.f.r(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), i11 / (ctVar.i() + 1));
                float f12 = fR - fH;
                if (Math.abs(f12) <= fAbs) {
                    fAbs = Math.abs(f12);
                    f11 = fR;
                }
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
            fH = f11;
        }
        if (fH == ctVar.c()) {
            return false;
        }
        long jU = U(ctVar.e(), fH);
        if (!o00.e(jU, U(ctVar.e(), ctVar.c()))) {
            if (ctVar.o() != null) {
                Function1<o00, Unit> function1O = ctVar.o();
                if (function1O != null) {
                    function1O.invoke(o00.b(jU));
                }
            } else {
                ctVar.G(o00.j(jU));
                ctVar.E(o00.g(jU));
            }
        }
        Function0<Unit> function0P = ctVar.p();
        if (function0P != null) {
            function0P.invoke();
        }
        return true;
    }

    @androidx.compose.runtime.a9
    private static final androidx.compose.ui.g0 u0(androidx.compose.ui.g0 g0Var, ct ctVar, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, boolean z10) {
        return z10 ? androidx.compose.ui.input.pointer.a1.j(g0Var, new Object[]{jVar, jVar2, ctVar}, new w(ctVar, jVar, jVar2)) : g0Var;
    }

    private static final androidx.compose.ui.g0 v0(androidx.compose.ui.g0 g0Var, final ct ctVar, final boolean z10) {
        final ClosedFloatingPointRange closedFloatingPointRangeE = RangesKt.e(ctVar.y().B().floatValue(), ctVar.c());
        return androidx.compose.foundation.w5.d(androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material3.d00
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i00.w0(z10, ctVar, closedFloatingPointRangeE, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null).w3(androidx.compose.material3.internal.o.o()), ctVar.e(), closedFloatingPointRangeE, ctVar.s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(boolean z10, final ct ctVar, final ClosedFloatingPointRange closedFloatingPointRange, androidx.compose.ui.semantics.k0 k0Var) {
        if (!z10) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        androidx.compose.ui.semantics.h0.b2(k0Var, l0(ctVar.e()));
        androidx.compose.ui.semantics.h0.S1(k0Var, null, new Function1() { // from class: androidx.compose.material3.xz
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i00.x0(closedFloatingPointRange, ctVar, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean x0(ClosedFloatingPointRange closedFloatingPointRange, ct ctVar, float f10) {
        int iS;
        float fH = RangesKt.H(f10, ((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue());
        if (ctVar.s() > 0 && (iS = ctVar.s() + 1) >= 0) {
            float fAbs = fH;
            float f11 = fAbs;
            int i10 = 0;
            while (true) {
                float fR = androidx.compose.ui.util.f.r(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), i10 / (ctVar.s() + 1));
                float f12 = fR - fH;
                if (Math.abs(f12) <= fAbs) {
                    fAbs = Math.abs(f12);
                    f11 = fR;
                }
                if (i10 == iS) {
                    break;
                }
                i10++;
            }
            fH = f11;
        }
        if (fH == ctVar.e()) {
            return false;
        }
        long jU = U(fH, ctVar.c());
        if (!o00.e(jU, U(ctVar.e(), ctVar.c()))) {
            if (ctVar.o() != null) {
                Function1<o00, Unit> function1O = ctVar.o();
                if (function1O != null) {
                    function1O.invoke(o00.b(jU));
                }
            } else {
                ctVar.G(o00.j(jU));
                ctVar.E(o00.g(jU));
            }
        }
        Function0<Unit> function0P = ctVar.p();
        if (function0P != null) {
            function0P.invoke();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(@qd.l final ct ctVar, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m jy jyVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.interaction.j jVar2, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        ct ctVar2;
        int i12;
        int i13;
        boolean z11;
        jy jyVarI0;
        int i14;
        androidx.compose.foundation.interaction.j jVar3;
        int i15;
        androidx.compose.foundation.interaction.j jVar4;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final boolean z12;
        final jy jyVar2;
        final androidx.compose.foundation.interaction.j jVar5;
        final androidx.compose.foundation.interaction.j jVar6;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        final Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        androidx.compose.runtime.o7 o7VarC0;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        androidx.compose.ui.g0 g0Var3;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37;
        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function38;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-781154979);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            ctVar2 = ctVar;
        } else {
            ctVar2 = ctVar;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(ctVar2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i21 = i11 & 2;
        if (i21 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jyVarI0 = jyVar;
                        int i22 = h0VarA0.M(jyVarI0) ? 2048 : 1024;
                        i12 |= i22;
                    } else {
                        jyVarI0 = jyVar;
                    }
                    i12 |= i22;
                } else {
                    jyVarI0 = jyVar;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        jVar3 = jVar;
                        i12 |= h0VarA0.M(jVar3) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            jVar4 = jVar2;
                            i12 |= h0VarA0.M(jVar4) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                        }
                        i17 = i11 & 128;
                        if (i17 != 0) {
                            i12 |= 12582912;
                        } else {
                            if ((i10 & 12582912) == 0) {
                                i18 = i17;
                                i12 |= h0VarA0.t0(function32) ? 8388608 : 4194304;
                            }
                            i19 = i11 & 256;
                            if (i19 != 0) {
                                if ((i10 & 100663296) == 0) {
                                    i20 = i19;
                                    i12 |= h0VarA0.t0(function33) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i13 != 0) {
                                            z11 = true;
                                        }
                                        if ((i11 & 8) != 0) {
                                            i12 &= -7169;
                                            jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                        }
                                        if (i14 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = androidx.compose.foundation.interaction.i.a();
                                                h0VarA0.h0(objR0);
                                            }
                                            jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                                        }
                                        if (i15 != 0) {
                                            Object objR02 = h0VarA0.r0();
                                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR02 = androidx.compose.foundation.interaction.i.a();
                                                h0VarA0.h0(objR02);
                                            }
                                            jVar4 = (androidx.compose.foundation.interaction.j) objR02;
                                        }
                                        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E2 = i16 != 0 ? androidx.compose.runtime.internal.a0.e(1597255314, true, new b(jVar3, jyVarI0, z11), h0VarA0, 54) : function3;
                                        Function3<? super ct, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E3 = i18 != 0 ? androidx.compose.runtime.internal.a0.e(1348023737, true, new c(jVar4, jyVarI0, z11), h0VarA0, 54) : function32;
                                        if (i20 != 0) {
                                            g0Var3 = g0Var4;
                                            function3E = androidx.compose.runtime.internal.a0.e(-453269015, true, new d(z11, jyVarI0), h0VarA0, 54);
                                        } else {
                                            function3E = function33;
                                            g0Var3 = g0Var4;
                                        }
                                        function37 = function3E2;
                                        function38 = function3E3;
                                    } else {
                                        h0VarA0.E();
                                        if ((i11 & 8) != 0) {
                                            i12 &= -7169;
                                        }
                                        g0Var3 = g0Var;
                                        function37 = function3;
                                        function38 = function32;
                                        function3E = function33;
                                    }
                                    androidx.compose.foundation.interaction.j jVar7 = jVar3;
                                    androidx.compose.foundation.interaction.j jVar8 = jVar4;
                                    boolean z13 = z11;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-781154979, i12, -1, "androidx.compose.material3.RangeSlider (Slider.kt:726)");
                                    }
                                    if (ctVar2.v() < 0) {
                                        throw new IllegalArgumentException("steps should be >= 0");
                                    }
                                    int i23 = i12 >> 3;
                                    h0Var2 = h0VarA0;
                                    F(g0Var3, ctVar2, z13, jVar7, jVar8, function37, function38, function3E, h0Var2, (i12 & 896) | (i23 & 14) | ((i12 << 3) & org.objectweb.asm.w.Y1) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (i23 & 29360128));
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    jyVar2 = jyVarI0;
                                    g0Var2 = g0Var3;
                                    z12 = z13;
                                    jVar5 = jVar7;
                                    jVar6 = jVar8;
                                    function35 = function37;
                                    function34 = function38;
                                    function36 = function3E;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    function34 = function32;
                                    z12 = z11;
                                    jyVar2 = jyVarI0;
                                    jVar5 = jVar3;
                                    jVar6 = jVar4;
                                    function35 = function3;
                                    function36 = function33;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g00
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return i00.E(ctVar, g0Var2, z12, jyVar2, jVar5, jVar6, function35, function34, function36, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 |= 100663296;
                            i20 = i19;
                            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i18 = i17;
                        i19 = i11 & 256;
                        if (i19 != 0) {
                        }
                        i20 = i19;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    jVar4 = jVar2;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    i17 = i11 & 128;
                    if (i17 != 0) {
                    }
                    i18 = i17;
                    i19 = i11 & 256;
                    if (i19 != 0) {
                    }
                    i20 = i19;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                jVar3 = jVar;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                jVar4 = jVar2;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                i17 = i11 & 128;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i11 & 256;
                if (i19 != 0) {
                }
                i20 = i19;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            if ((i10 & 3072) == 0) {
            }
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            jVar3 = jVar;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            jVar4 = jVar2;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            i17 = i11 & 128;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i11 & 256;
            if (i19 != 0) {
            }
            i20 = i19;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 3072) == 0) {
        }
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        jVar3 = jVar;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        jVar4 = jVar2;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        i17 = i11 & 128;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i11 & 256;
        if (i19 != 0) {
        }
        i20 = i19;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final ct y0(float f10, float f11, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        final float f12 = (i12 & 1) != 0 ? 0.0f : f10;
        final float f13 = (i12 & 2) != 0 ? 1.0f : f11;
        final int i13 = (i12 & 4) != 0 ? 0 : i10;
        if ((i12 & 8) != 0) {
            function0 = null;
        }
        final Function0<Unit> function02 = function0;
        if ((i12 & 16) != 0) {
            closedFloatingPointRange = RangesKt.e(0.0f, 1.0f);
        }
        final ClosedFloatingPointRange<Float> closedFloatingPointRange2 = closedFloatingPointRange;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(756708139, i11, -1, "androidx.compose.material3.rememberRangeSliderState (Slider.kt:3125)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<ct, ?> d0VarC = ct.f21208t.c(function02, closedFloatingPointRange2);
        boolean z10 = true;
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && h0Var.R(f12)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f13)) || (i11 & 48) == 32) | ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.T(i13)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && h0Var.M(function02)) || (i11 & 3072) == 2048);
        if ((((57344 & i11) ^ 24576) <= 16384 || !h0Var.M(closedFloatingPointRange2)) && (i11 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            Function0 function03 = new Function0() { // from class: androidx.compose.material3.e00
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i00.e(f12, f13, i13, function02, closedFloatingPointRange2);
                }
            };
            h0Var.h0(function03);
            objR0 = function03;
        }
        ct ctVar = (ct) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ctVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z(@qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l final Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange2, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.m jy jyVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        int i13;
        Function1<? super ClosedFloatingPointRange<Float>, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        int i15;
        int i16;
        int i17;
        Function0<Unit> function02;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final jy jyVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange4;
        final int i19;
        final Function0<Unit> function03;
        androidx.compose.runtime.o7 o7VarC0;
        int i20;
        jy jyVarI0;
        boolean z13;
        int i21;
        Function0<Unit> function04;
        int i22;
        androidx.compose.ui.g0 g0Var4;
        int i23;
        ClosedFloatingPointRange<Float> closedFloatingPointRange5;
        Object objR0;
        h0.a aVar;
        Object objR02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-743091416);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            closedFloatingPointRange3 = closedFloatingPointRange;
        } else {
            closedFloatingPointRange3 = closedFloatingPointRange;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.M(closedFloatingPointRange3) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function12 = function1;
        } else {
            function12 = function1;
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.t0(function12) ? 32 : 16;
            }
        }
        int i24 = i12 & 4;
        if (i24 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        closedFloatingPointRangeE = closedFloatingPointRange2;
                        int i25 = h0VarA0.M(closedFloatingPointRangeE) ? 16384 : 8192;
                        i13 |= i25;
                    } else {
                        closedFloatingPointRangeE = closedFloatingPointRange2;
                    }
                    i13 |= i25;
                } else {
                    closedFloatingPointRangeE = closedFloatingPointRange2;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                    i17 = i12 & 64;
                    if (i17 != 0) {
                        if ((1572864 & i11) == 0) {
                            function02 = function0;
                            i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
                        }
                        if ((i11 & 12582912) == 0) {
                            i13 |= ((i12 & 128) == 0 && h0VarA0.M(jyVar)) ? 8388608 : 4194304;
                        }
                        i18 = i13;
                        if (h0VarA0.r((i13 & 4793491) != 4793490, i18 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    z11 = true;
                                }
                                if ((i12 & 16) != 0) {
                                    i20 = i18 & (-57345);
                                    closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                                } else {
                                    i20 = i18;
                                }
                                if (i15 != 0) {
                                    i16 = 0;
                                }
                                if (i17 != 0) {
                                    function02 = null;
                                }
                                if ((i12 & 128) != 0) {
                                    jyVarI0 = jz.f24009a.i0(h0VarA0, 6);
                                    z13 = z11;
                                    i21 = i16;
                                    function04 = function02;
                                    g0Var4 = g0Var5;
                                    i23 = (-29360129) & i20;
                                    closedFloatingPointRange5 = closedFloatingPointRangeE;
                                    i22 = -743091416;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(i22, i23, -1, "androidx.compose.material3.RangeSlider (Slider.kt:498)");
                                    }
                                    objR0 = h0VarA0.r0();
                                    aVar = androidx.compose.runtime.h0.f30440a;
                                    if (objR0 == aVar.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR0);
                                    }
                                    androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
                                    objR02 = h0VarA0.r0();
                                    if (objR02 == aVar.a()) {
                                        objR02 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR02);
                                    }
                                    androidx.compose.foundation.interaction.j jVar2 = (androidx.compose.foundation.interaction.j) objR02;
                                    h0Var2 = h0VarA0;
                                    A(closedFloatingPointRange3, function12, g0Var4, z13, closedFloatingPointRange5, function04, null, jVar, jVar2, androidx.compose.runtime.internal.a0.e(-811582901, true, new e(jVar, jyVarI0, z13), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(-1832060001, true, new f(jVar2, jyVarI0, z13), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(377064480, true, new g(z13, jyVarI0), h0VarA0, 54), i21, h0Var2, (i23 & 14) | 918552576 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | (i23 & 7168) | (57344 & i23) | ((i23 >> 3) & org.objectweb.asm.w.f117652d), ((i23 >> 9) & 896) | 54, 64);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    jyVar2 = jyVarI0;
                                    g0Var3 = g0Var4;
                                    z12 = z13;
                                    closedFloatingPointRange4 = closedFloatingPointRange5;
                                    function03 = function04;
                                    i19 = i21;
                                } else {
                                    jyVarI0 = jyVar;
                                    z13 = z11;
                                    i21 = i16;
                                    function04 = function02;
                                    i22 = -743091416;
                                    g0Var4 = g0Var5;
                                    i23 = i20;
                                }
                            } else {
                                h0VarA0.E();
                                i23 = (i12 & 16) != 0 ? i18 & (-57345) : i18;
                                if ((i12 & 128) != 0) {
                                    i23 &= -29360129;
                                }
                                jyVarI0 = jyVar;
                                z13 = z11;
                                i21 = i16;
                                function04 = function02;
                                i22 = -743091416;
                                g0Var4 = g0Var2;
                            }
                            closedFloatingPointRange5 = closedFloatingPointRangeE;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            objR0 = h0VarA0.r0();
                            aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR0 == aVar.a()) {
                            }
                            androidx.compose.foundation.interaction.j jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                            objR02 = h0VarA0.r0();
                            if (objR02 == aVar.a()) {
                            }
                            androidx.compose.foundation.interaction.j jVar22 = (androidx.compose.foundation.interaction.j) objR02;
                            h0Var2 = h0VarA0;
                            A(closedFloatingPointRange3, function12, g0Var4, z13, closedFloatingPointRange5, function04, null, jVar3, jVar22, androidx.compose.runtime.internal.a0.e(-811582901, true, new e(jVar3, jyVarI0, z13), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(-1832060001, true, new f(jVar22, jyVarI0, z13), h0VarA0, 54), androidx.compose.runtime.internal.a0.e(377064480, true, new g(z13, jyVarI0), h0VarA0, 54), i21, h0Var2, (i23 & 14) | 918552576 | (i23 & org.objectweb.asm.w.Y1) | (i23 & 896) | (i23 & 7168) | (57344 & i23) | ((i23 >> 3) & org.objectweb.asm.w.f117652d), ((i23 >> 9) & 896) | 54, 64);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            jyVar2 = jyVarI0;
                            g0Var3 = g0Var4;
                            z12 = z13;
                            closedFloatingPointRange4 = closedFloatingPointRange5;
                            function03 = function04;
                            i19 = i21;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            jyVar2 = jyVar;
                            g0Var3 = g0Var2;
                            z12 = z11;
                            closedFloatingPointRange4 = closedFloatingPointRangeE;
                            i19 = i16;
                            function03 = function02;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.lz
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return i00.B(closedFloatingPointRange, function1, g0Var3, z12, closedFloatingPointRange4, i19, function03, jyVar2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 1572864;
                    function02 = function0;
                    if ((i11 & 12582912) == 0) {
                    }
                    i18 = i13;
                    if (h0VarA0.r((i13 & 4793491) != 4793490, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i16 = i10;
                i17 = i12 & 64;
                if (i17 != 0) {
                }
                function02 = function0;
                if ((i11 & 12582912) == 0) {
                }
                i18 = i13;
                if (h0VarA0.r((i13 & 4793491) != 4793490, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i10;
            i17 = i12 & 64;
            if (i17 != 0) {
            }
            function02 = function0;
            if ((i11 & 12582912) == 0) {
            }
            i18 = i13;
            if (h0VarA0.r((i13 & 4793491) != 4793490, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i10;
        i17 = i12 & 64;
        if (i17 != 0) {
        }
        function02 = function0;
        if ((i11 & 12582912) == 0) {
        }
        i18 = i13;
        if (h0VarA0.r((i13 & 4793491) != 4793490, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final ct z0(float f10, float f11, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange) {
        return new ct(f10, f11, i10, function0, closedFloatingPointRange);
    }
}